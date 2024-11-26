package common.schedule;

import EX2.TabuList;
import common.workflow.Workflow;

import java.util.HashSet;

abstract public class Schedule implements Cloneable {
    protected Workflow workflow;
    public int[] schedule;

    /**
     * Create a schedule with a generated initial schedule or empty schedule
     * @param workflow the workflow of the schedule
     * @param generateInitialSchedule whether to generate an initial schedule
     */
    protected Schedule(Workflow workflow, boolean generateInitialSchedule) {
        this.workflow = workflow;
        if(generateInitialSchedule)
            this.schedule = workflow.generateInitialSchedule();
    }
    /**
     * Create a schedule with a given initial schedule
     * @param workflow the workflow of the schedule
     * @param initialSchedule the initial schedule
     */
    protected Schedule(Workflow workflow, int[] initialSchedule) {
        this.workflow = workflow;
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
    private boolean notFirstTime = false;

    /**
     * Set the start index for the neighbour search to know when no new neighbours are available
     */
    public void setStartIndex() {
        startIndex=swapIndex;
        notFirstTime =false;
    }
    /**
     * Swap two jobs in the schedule
     * @param i the index of the first job to be swapped with i+1 job
     */
    private void swapSchedule(int i){
        int temp = schedule[i];
        schedule[i] = schedule[i+1];
        schedule[i+1] = temp;
    }
    /**
     * Change the schedule to the next neighbour
     * @return true if the schedule is changed to the next neighbour, false otherwise when it runs out of neighbours
     */
    public boolean changeToNextNeighbour(){
        return changeToNextNeighbour(true);
    }
    /**
     * Change the schedule to the next neighbour
     * @param checkScheduleValidity whether to check if the schedule is valid when the swap is made
     * @return true if the schedule is changed to the next neighbour, false otherwise when it runs out of neighbours
     */
    public boolean changeToNextNeighbour(boolean checkScheduleValidity){
        do{
            if(notFirstTime){
                revertNeighbourChange();
                if(swapIndex==startIndex)
                    return false;
            }else
                notFirstTime = true;
            swapSchedule(swapIndex);
            swapIndex=scheduleIndexPlus();
        }while(checkScheduleValidity && !isScheduleValid());
        return true;
    }
    /**
     * Get the index of the previous job to be swapped
     * @return the index of the previous job to be swapped
     */
    private int scheduleIndexMinus(){
        if (swapIndex == 0)
            return schedule.length - 2;
        else
            return swapIndex - 1;
    }
    /**
     * Get the index of the next job to be swapped
     * @return the index of the next job to be swapped
     */
    private int scheduleIndexPlus(){
        if (swapIndex == schedule.length - 2)
            return 0;
        else
            return swapIndex + 1;
    }
    /**
     * Revert the latest neighbour change
     */
    public void revertNeighbourChange(){
        swapSchedule(scheduleIndexMinus());
    }
    public TabuList.TabuPair getLastPairSwapped(){
            int previousIndex=scheduleIndexMinus();
            return new TabuList.TabuPair(schedule[previousIndex], schedule[previousIndex+1]);
    }
    /**
     * Check if the schedule is valid
     * @return true if the schedule is valid, false otherwise
     */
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
            currentTime += workflow.getJobTypeInfo(schedule[i]).processingTime;
            completionTimes[i] = currentTime;
        }
        return completionTimes;
    }


    /**
     * Calculate the cost of the schedule
     * @return the cost of the schedule
     */
    abstract public int getCost();

    @Override
    public Schedule clone() {//only clone the schedule since it's the only thing changing in place during tabu search
        try {
            Schedule clone = (Schedule) super.clone();
            clone.schedule = schedule.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
