package EX1;

import common.Schedule.Schedule;
import common.Schedule.ScheduleTardiness;
import common.WorkflowFactory;
import common.utilities;

public class LCL {

    /*
    * LCL finds the optimal schedule in backward order, from the last processed job to the first one.
    * At each step, we look at the set of jobs V such that their successors, if they exist, have all been already added to the scehdule.
    * Within the set V, we choose the job l incurring the minimum cost g_l(C_l). Cost function is tardiness.
    * Ties are broken arbitrarily.
    */

    public LCL() {
        // TODO
    }

    public static OptimalSchedule lclAlgo(Schedule schedule, int L, int g, int maxIterations){

        // get set of jobs in schedule


        // iterate over jobs set until empty

            // find jobs that have successors (if they exist) already added to schedule

            // choose job l with the minimum tardiness (break ties aribitrarily) and add to the back of the schedule

            // remove job l from set.

    }

    public static void main(String[] args) {
        ScheduleTardiness schedule=new ScheduleTardiness(WorkflowFactory.assignmentWorkflow(),new int[]{30, 29, 23, 10, 9, 14, 13, 12, 4, 20, 22, 3, 27, 28, 8, 7, 19, 21, 26, 18, 25, 17, 15, 6, 24, 16, 5, 11, 2, 1, 31});



    }
}
