package com.myorg;

import software.amazon.awscdk.services.s3.Bucket;
import software.amazon.awscdk.services.s3.BucketProps;
import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.RemovalPolicy;

// import software.amazon.awscdk.Duration;
// import software.amazon.awscdk.services.sqs.Queue;

public class InfraStack extends Stack {
    public InfraStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public InfraStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        // The code that defines your stack goes here
        BucketProps bucketProps = BucketProps.builder()
                .bucketName("demos3bucket-508266022495-2026")
                .versioned(false)
                .publicReadAccess(false)
                .removalPolicy(RemovalPolicy.DESTROY)
                .build();
        Bucket bucket = new Bucket(this, "MyFirstBucketFromCdk2", bucketProps);
        // example resource
        // final Queue queue = Queue.Builder.create(this, "InfraQueue")
        //         .visibilityTimeout(Duration.seconds(300))
        //         .build();
    }
}
