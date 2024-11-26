package common.schedule;

import common.workflow.Workflow;
import common.workflow.jobTypes.JobTypeInformation;

/**
 * A schedule that has a cost function the sum tardiness of the schedule
 */
public class ScheduleTardiness extends Schedule{
    public ScheduleTardiness(Workflow<JobTypeInformation> workflow, int[] initialSchedule) {
        super(workflow, initialSchedule);
    }

    public ScheduleTardiness(Workflow workflow, boolean generateInitialSchedule) {
        super(workflow, generateInitialSchedule);
    }

    /**
     * Calculate the sum tardiness of the schedule
     * @return the sum tardiness of the schedule
     */
    @Override
    public int getCost() {
        int tardiness = 0;
        int[] completionTimes = getCompletionTimes();
        for (int i = 0; i < workflow.size(); i++)
            tardiness += Math.max(0, completionTimes[i] - workflow.getDueDate(schedule[i]));
        return tardiness;
    }

    public static void main(String[] args) {
        Workflow workflow = new Workflow(5);

        workflow.addOrReplaceJobType("A", new JobTypeInformation(1));
        workflow.setJobType(1, "A");
        workflow.setDueDate(1, 1);

        workflow.addOrReplaceJobType("B", new JobTypeInformation(2));
        workflow.setJobType(2, "B");
        workflow.setDueDate(2, 2);

        workflow.addOrReplaceJobType("C", new JobTypeInformation(3));
        workflow.setJobType(3, "C");
        workflow.setDueDate(3, 3);

        workflow.addOrReplaceJobType("D", new JobTypeInformation(4));
        workflow.setJobType(4, "D");
        workflow.setDueDate(4, 4);

        workflow.addOrReplaceJobType("E", new JobTypeInformation(5));
        workflow.setJobType(5, "E");
        workflow.setDueDate(5, 5);

        ScheduleTardiness scheduleTardiness = new ScheduleTardiness(workflow, new int[]{1, 2, 3, 4, 5});
        System.out.println(scheduleTardiness.getCost());//20
        scheduleTardiness.schedule = new int[]{5, 4, 3, 2, 1};
        System.out.println(scheduleTardiness.getCost());//40
    }
}
