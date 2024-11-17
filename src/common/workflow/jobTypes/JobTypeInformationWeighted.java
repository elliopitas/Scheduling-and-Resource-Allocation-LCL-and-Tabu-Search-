package common.workflow.jobTypes;

//public record processingTimeWeight(int processingTime, int weight) {
//    public processingTimeWeight {
//        if (processingTime < 0) {
//            throw new IllegalArgumentException("Processing time must be non-negative");
//        }
//        if (weight < 0) {
//            throw new IllegalArgumentException("Weight must be non-negative");
//        }
//    }
//}

public class JobTypeInformationWeighted extends JobTypeInformation {
    public int weight;

    public JobTypeInformationWeighted(int processingTime, int weight) {
        super(processingTime);
        this.weight = weight;
    }
}