package common.Schedule;

import common.Workflow;

public class ScheduleTardiness extends Schedule{
    public ScheduleTardiness(Workflow workflow, int[] initialSchedule) {
        super(workflow, initialSchedule);
    }

    /**
     * Calculate the sum tardiness of the schedule
     * @return the sum tardiness of the schedule
     */
    @Override
    public int getCost() {
        int tardiness = 0;
        int[] completionTimes= getCompletionTimes();
        for (int i = 0; i < workflow.size(); i++)
            tardiness += Math.max(0, completionTimes[i] - workflow.getDueDate(schedule[i]));
        return tardiness;
    }

    public static void main(String[] args) {
        Workflow workflow = new Workflow(5);


        workflow.addOrReplaceJobType("A", 1);
        workflow.setJobType(1, "A");
        workflow.setDueDate(1, 1);

        workflow.addOrReplaceJobType("B", 2);
        workflow.setJobType(2, "B");
        workflow.setDueDate(2, 2);

        workflow.addOrReplaceJobType("C", 3);
        workflow.setJobType(3, "C");
        workflow.setDueDate(3, 3);

        workflow.addOrReplaceJobType("D", 4);
        workflow.setJobType(4, "D");
        workflow.setDueDate(4, 4);

        workflow.addOrReplaceJobType("E", 5);
        workflow.setJobType(5, "E");
        workflow.setDueDate(5, 5);

        ScheduleTardiness scheduleTardiness = new ScheduleTardiness(workflow, new int[]{1, 2, 3, 4, 5});
        System.out.println(scheduleTardiness.getCost());//20
        scheduleTardiness.schedule = new int[]{5, 4, 3, 2, 1};
        System.out.println(scheduleTardiness.getCost());//40
    }
}
