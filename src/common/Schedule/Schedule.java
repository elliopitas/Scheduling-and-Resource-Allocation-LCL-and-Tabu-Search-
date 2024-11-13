package common.Schedule;

import common.Workflow;

abstract public class Schedule {
    protected Workflow workflow;
    public int[] schedule;

    protected Schedule(Workflow workflow, int[] initialSchedule) {
        this.workflow = workflow;
//        this.schedule = new int[workflow.size()];
        this.schedule = initialSchedule;
    }

    public Workflow getWorkflow() {
        return workflow;
    }

    public void changeWorkflow(Workflow workflow) {
        this.workflow = workflow;
    }

//    public int[] getSchedule() {
//        return schedule;
//    }
//    public void setSchedule(int[] schedule) {
//        this.schedule = schedule;
//    }

    /**
     * Calculate the completion times of the schedule
     * @return completion times of the schedule
     */
    public int[] getCompletionTimes(){
        int[] completionTimes = new int[workflow.size()];
        int currentTime = 0;
        for (int i = 0; i < workflow.size(); i++) {
            currentTime += workflow.getProcessingTime(schedule[i]);
            completionTimes[i] = currentTime;
        }
        return completionTimes;
    }

    abstract public int getCost();


}
