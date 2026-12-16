package com.myorg;

import software.constructs.Construct;
import software.amazon.awscdk.Stage;
import software.amazon.awscdk.StageProps;

public class PipelineAppStage extends Stage {

    public PipelineAppStage(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public PipelineAppStage(final Construct scope, final String id, final StageProps props) {
        super(scope, id, props);

        LambdaStack demoLambdaStack = new LambdaStack(this, "LambdaStack");
    }
}
