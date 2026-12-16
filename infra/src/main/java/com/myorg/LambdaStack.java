package com.myorg;

import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.services.lambda.Code;
import software.amazon.awscdk.services.lambda.Function;
import software.amazon.awscdk.services.lambda.Runtime;

public class LambdaStack extends Stack {

    public LambdaStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public LambdaStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        Function demoLambda = Function.Builder.create(this, "LambdaFunctionAvecPipeline")
                .runtime(Runtime.NODEJS_22_X)
                .handler("index.handler")
                .code(Code.fromInline("exports.handler = _ => \"Hello, CDK\";"))
                .build();
    }
}
