package EX2;

import common.schedule.OptimalSchedule;
import common.schedule.Schedule;
import common.schedule.ScheduleTardiness;
import common.schedule.ScheduleWeightedTardiness;
import common.workflow.WorkflowFactory;
import common.utilities;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;
import org.nocrala.tools.texttablefmt.ShownBorders;

import java.util.ArrayList;

public class TabuSearch {

    public TabuSearch() {
    }


    public static void add_blank_table_row(Table table){
        for (int i = 0; i < 6; i++) {
            table.addCell("");
        }
    }

    public static OptimalSchedule tabuSearch(Schedule schedule, int L, int g, int maxIterations){
        TabuList tabuList = new TabuList(L);
        int currentCost;
        int bestCost = schedule.getCost();
        int[] bestSchedule = schedule.schedule.clone();
        boolean outOfNeighbours = false;
        ArrayList<Integer> notableIterations = new ArrayList<>();

        /*System.out.printf("Solution Candidates\tP\tg\tT\tgbest\tTabu?\n");
        System.out.printf("0\t%s\t%d\t∅\t%d\n", utilities.arrayToString(schedule.schedule), bestCost, bestCost);*/
        Table table = new Table(6, BorderStyle.UNICODE_BOX_HEAVY_BORDER_WIDE, ShownBorders.ALL);
        table.addCell("Solution Candidates");
        table.addCell("P");
        table.addCell("g");
        table.addCell("T");
        table.addCell("gbest");
        table.addCell("Tabu?");
        table.addCell("0");
        table.addCell(utilities.arrayToString(schedule.schedule));
        table.addCell(String.valueOf(bestCost));
        table.addCell("∅");
        table.addCell(String.valueOf(bestCost));
        table.addCell("");
        add_blank_table_row(table);





//        ArrayList<String[]> tableData = new ArrayList<>();
//        tableData.add(new String[]{"0", utilities.arrayToString(schedule.schedule), String.valueOf(bestCost), "∅", String.valueOf(bestCost), ""});
        for (int iteration=1;iteration <= maxIterations;++iteration){
            schedule.setStartIndex();
            currentCost = schedule.getCost();
            int neighborCost=0;
            String tabuListString = tabuList.toString();
            while (true) {//for each neighbor of the current iteration schedule
                if(!schedule.changeToNextNeighbour()){
                    outOfNeighbours=true;
                    break;
                }
                if (tabuList.isIn(schedule.getLastPairSwapped())){//skip neighbor if in tabu list
//                    System.out.printf("\t%s\t%d\t%s\t%d\t✓\n", utilities.arrayToString(schedule.schedule), schedule.getCost(), tabuListString, bestCost);
                    table.addCell("");
                    table.addCell(schedule.schedule.length==0?"∅":utilities.arrayToString(schedule.schedule));
                    table.addCell(String.valueOf(schedule.getCost()));
                    table.addCell(tabuListString);
                    table.addCell(String.valueOf(bestCost));
                    table.addCell("✓");
                    continue;
                }
                neighborCost = schedule.getCost();
                if (neighborCost < bestCost) {
                    bestCost = neighborCost;
                    bestSchedule = schedule.schedule.clone();
                    tabuList.addTabu(schedule.getLastPairSwapped());
                    notableIterations.add(iteration);
                    break;
                }else if ((currentCost-neighborCost) > -g){ //not the best but accepted for this iteration
                    tabuList.addTabu(schedule.getLastPairSwapped());
                    break;
                }
//                System.out.printf("\t%s\t%d\t%s\t%d\n", utilities.arrayToString(schedule.schedule), neighborCost, tabuListString, bestCost);
                table.addCell("");
                table.addCell(schedule.schedule.length==0?"∅":utilities.arrayToString(schedule.schedule));
                table.addCell(String.valueOf(neighborCost));
                table.addCell(tabuListString);
                table.addCell(String.valueOf(bestCost));
                table.addCell("");
            }
            if(outOfNeighbours)
                break;
//            System.out.printf("%d\t%s\t%d\t%s\t%d\n", iteration, utilities.arrayToString(schedule.schedule), neighborCost, tabuListString, bestCost);
            table.addCell(String.valueOf(iteration));
            table.addCell(schedule.schedule.length==0?"∅":utilities.arrayToString(schedule.schedule));
            table.addCell(String.valueOf(neighborCost));
            table.addCell(tabuListString);
            table.addCell(String.valueOf(bestCost));
            table.addCell("");
            add_blank_table_row(table);
        }
        System.out.println(table.render());
        schedule.schedule = bestSchedule;
        System.out.printf("Notable iterations: %s\n", notableIterations);
        return new OptimalSchedule(schedule, bestCost);

    }

    public static void main(String[] args) {
        ScheduleTardiness schedule=new ScheduleTardiness(WorkflowFactory.assignmentWorkflow(),new int[]{30, 29, 23, 10, 9, 14, 13, 12, 4, 20, 22, 3, 27, 28, 8, 7, 19, 21, 26, 18, 25, 17, 15, 6, 24, 16, 5, 11, 2, 1, 31});
        System.out.printf("Assignment Workflow initial schedule: %s, L=20, γ=10, κ=10\n", utilities.arrayToString(schedule.schedule));
        System.out.printf("is initial schedule valid?: %b\n", schedule.isScheduleValid());
//        tryDifferentGammaAndL(schedule, 50, 200);
        OptimalSchedule optimalSchedule = tabuSearch(schedule.clone(), 20, 10, 10);
        System.out.print(optimalSchedule);
        System.out.printf("Assignment Workflow initial schedule: %s, L=20, γ=10, κ=100\n", utilities.arrayToString(schedule.schedule));
        optimalSchedule = tabuSearch(schedule.clone(), 20, 10, 100);
        System.out.print(optimalSchedule);
        System.out.printf("Assignment Workflow initial schedule: %s, L=20, γ=10, κ=1000\n", utilities.arrayToString(schedule.schedule));
        optimalSchedule = tabuSearch(schedule.clone(), 20, 10, 1000);
        System.out.print(optimalSchedule);

        System.out.printf("Tutorial 3 problem 7 Workflow initial schedule: %s, L=2, γ=100, κ=4\n", utilities.arrayToString(schedule.schedule));
        ScheduleWeightedTardiness scheduleT3P7 = new ScheduleWeightedTardiness(WorkflowFactory.t3p7(), new int[]{2, 1, 4, 3});
//        System.out.printf("Is initial schedule valid?: %b\n", scheduleT3P7.isScheduleValid());
        OptimalSchedule optimalScheduleT3P7 = tabuSearch(scheduleT3P7, 2, 100, 4);
        System.out.println(optimalScheduleT3P7);

        System.out.printf("Tutorial 3 problem 8 Workflow initial schedule: %s, L=2, γ=20, κ=5\n", utilities.arrayToString(schedule.schedule));
        ScheduleWeightedTardiness scheduleT3P8 = new ScheduleWeightedTardiness(WorkflowFactory.t3p8(), new int[]{4, 2, 1, 3});
//        System.out.printf("Is initial schedule valid?: %b\n", scheduleT3P8.isScheduleValid());
        OptimalSchedule optimalScheduleT3P8 = tabuSearch(scheduleT3P8, 2, 20, 5);
        System.out.println(optimalScheduleT3P8);

    }
}
