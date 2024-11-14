package EX2;

import common.Schedule.Schedule;
import common.Schedule.ScheduleTardiness;
import common.WorkflowFactory;
import common.utilities;

public class TabuSearch {

    public TabuSearch() {
    }

    public record OptimalSchedule(Schedule schedule, int cost) {}

    public static OptimalSchedule tabuSearch(Schedule initialSchedule, int L, int g, int maxIterations){
        TabuList tabuList = new TabuList(L);
        int currentCost;
        int bestCost = initialSchedule.getCost();
        int[] bestSchedule = initialSchedule.schedule.clone();
        System.out.printf("Initial schedule: %s, cost: %d\n", utilities.arrayToString(initialSchedule.schedule), bestCost);
        for (int iteration=1;iteration < maxIterations;++iteration){
            initialSchedule.setStartIndex();
            currentCost = initialSchedule.getCost();
            int neighborCost=0;
            while (initialSchedule.changeToNextNeighbour()) {//for each neighbor of current iteration schedule
                if (tabuList.isIn(initialSchedule.getLastPairSwapped()))//skip neighbor if in tabu list
                    continue;
                neighborCost = initialSchedule.getCost();
                if (neighborCost < bestCost) {
                    bestCost = neighborCost;
                    bestSchedule = initialSchedule.schedule.clone();
                    tabuList.addTabu(initialSchedule.getLastPairSwapped());
                    break;
                }else if ((currentCost-neighborCost) > -g){ //not the best but accepted for this iteration
                    tabuList.addTabu(initialSchedule.getLastPairSwapped());
                    break;
                }

            }
            System.out.printf("Iteration %d: schedule:%s, cost: %d, tabu:%s, best schedule: %s, best cost: %d\n", iteration+1, utilities.arrayToString(initialSchedule.schedule), neighborCost, tabuList.toString(), utilities.arrayToString(bestSchedule) , bestCost);
        }
        initialSchedule.schedule = bestSchedule;
        return new OptimalSchedule(initialSchedule, bestCost);

    }

    public static void main(String[] args) {
        ScheduleTardiness schedule=new ScheduleTardiness(WorkflowFactory.assignmentWorkflow(),new int[]{30, 29, 23, 10, 9, 14, 13, 12, 4, 20, 22, 3, 27, 28, 8, 7, 19, 21, 26, 18, 25, 17, 15, 6, 24, 16, 5, 11, 2, 1, 31});
        System.out.printf("is initial schedule valid?: %b\n", schedule.isScheduleValid());
        OptimalSchedule optimalSchedule = tabuSearch(schedule, 20, 10, 10);
        System.out.printf("Optimal schedule: %s, cost: %d\n", utilities.arrayToString(optimalSchedule.schedule.schedule), optimalSchedule.cost);
    }
}
