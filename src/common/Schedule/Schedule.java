package common.Schedule;

import EX2.TabuList;
import common.Workflow;

import java.util.HashSet;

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

    private int swapIndex=0;
    private int startIndex;

    public void setStartIndex() {
        startIndex=swapIndex;
    }
    private void swapSchedule(int i){
        int temp = schedule[i];
        schedule[i] = schedule[i+1];
        schedule[i+1] = temp;
    }
    public boolean changeToNextNeighbour(){
        return changeToNextNeighbour(true);
    }
    public boolean changeToNextNeighbour(boolean checkScheduleValidity){
        do{
            if(swapIndex==startIndex)
                return false;
            swapSchedule(swapIndex);
            swapIndex=scheduleIndexPlus();
        }while(checkScheduleValidity && !isScheduleValid());
        return true;
    }
    private int scheduleIndexMinus(){
        if (swapIndex == 0)
            return schedule.length - 2;
        else
            return swapIndex - 1;
    }
    private int scheduleIndexPlus(){
        if (swapIndex == schedule.length - 2)
            return 0;
        else
            return swapIndex + 1;
    }
    public void revertNeighbourChange(){
        swapSchedule(scheduleIndexMinus());
    }
    public TabuList.TabuPair getLastPairSwapped(){
            return new TabuList.TabuPair(schedule[startIndex-1], schedule[startIndex]);
    }
    public boolean isScheduleValid(){
        HashSet<Integer> encountered = new HashSet<>(schedule.length);
        for (int j : schedule) {
            encountered.add(j);
            if (!encountered.containsAll(workflow.getAllPredecessors(j)))
                return false;
        }
        return true;
    }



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
