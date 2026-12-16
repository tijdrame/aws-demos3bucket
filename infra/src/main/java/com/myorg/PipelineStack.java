package com.myorg;

import software.amazon.awscdk.Environment;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.StageProps;
import software.amazon.awscdk.pipelines.*;
import software.amazon.awscdk.services.codebuild.BuildEnvironment;
import software.amazon.awscdk.services.codebuild.LinuxBuildImage;
import software.constructs.Construct;

import java.util.List;

public class PipelineStack extends Stack {
    public PipelineStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);
//---
        CodePipeline pipeline = CodePipeline.Builder.create(this, "Pipeline")
                .pipelineName("MonPipelineJava2")
                .synthCodeBuildDefaults(CodeBuildOptions.builder()
                        .buildEnvironment(BuildEnvironment.builder()
                                .buildImage(LinuxBuildImage.STANDARD_7_0)
                                .build())
                        .build())

                .synth(ShellStep.Builder.create("Synth")
                        .input(CodePipelineSource.connection("tijdrame/aws-demos3bucket", "main",
                                ConnectionSourceOptions.builder()
                                        //on le trouve dans aws codepipeline - Parametre connexion - cree un connection-
                                        // github - donner un nom - Seconnecter à Github - autoriser - enregistrer
                                        .connectionArn("arn:aws:codeconnections:us-east-1:508266022496:connection/6deeecb8-e903-46df-8e7d-dc5f547e8015")
                                        .build()))
                        .commands(List.of(
                                "cd infra",
                                "mvn -B clean package",
                                "npx cdk synth"
                        ))
                        .primaryOutputDirectory("infra/cdk.out")
                        .build())
                .build();

        // 1. Définir l'étape d'approbation manuelle
        ManualApprovalStep approvalStep = ManualApprovalStep.Builder.create("ApprobationProd")
                .comment("Veuillez valider le déploiement vers l'environnement de Production.")
                .build();

        // 2. Ajouter le Stage Prod avec l'étape d'approbation en pré-requis (.pre)
        /*pipeline.addStage(new PipelineAppStage(this, "Test", StageProps.builder()
                .env(Environment.builder()
                        .account("508266022496")
                        .region("us-east-1")
                        .build())
                .build());*/
        pipeline
                .addStage(
                new PipelineAppStage(this, "Prod", StageProps.builder()
                        .env(Environment.builder()
                                .account("508266022496")
                                .region("us-east-1")
                                .build())
                        .build()),
                AddStageOpts.builder()
                        .pre(List.of(approvalStep))
                        .build()
        );
    }
}
