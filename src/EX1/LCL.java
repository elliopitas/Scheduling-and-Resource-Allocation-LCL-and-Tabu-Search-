package EX1;

import common.schedule.ScheduleTardiness;
import common.workflow.Workflow;
import common.workflow.WorkflowFactory;
import common.workflow.jobTypes.JobTypeInformation;

import java.util.*;

public class LCL {

    public LCL() {}

    public static List<Integer> lcl(Workflow<JobTypeInformation> workflow) {
        int iterCounter = 1;
        List<Integer> scheduleReversed = new ArrayList();
        Double maxTardinessOverall = 0.0;

        // obtain set of jobs in workflow
        Set<Integer> jobSet = workflow.getNodes();

        // loop over all jobs in job set until job empty
        while(!jobSet.isEmpty()) {
            System.out.println("# Iter " + iterCounter);

            System.out.println("Jobs remaining to schedule: " + jobSet);
            // get jobs with no successors or jobs where successors are already in schedule
            Set<Integer> jobsNoSucc = new HashSet<>();
            for (Integer job : jobSet) {
                // TODO: do we need to consider only immediate successors? Or do we need all successors?
                Set<Integer> successors = workflow.getSuccessors(job);
                if (successors.isEmpty() || scheduleReversed.containsAll(successors)) {
                    jobsNoSucc.add(job);
                }
            }
            System.out.println("Candidate last jobs: " + jobsNoSucc);

            // find job l with minimum tardiness when scheduled last
            int bestLastJob = -1;
            Double minTardiness = Double.POSITIVE_INFINITY;
            int completionTimeOfLastJob = sumProcessingTimes(workflow, jobSet);
            for (Integer job : jobsNoSucc) {
                int tardiness = Math.max(completionTimeOfLastJob - workflow.getDueDate(job), 0);
                if (tardiness <= minTardiness) {
                    bestLastJob = job;
                    minTardiness = (double) tardiness;
                }
                System.out.println("    Candidate last job: " + job);
                System.out.println("        completion time: " + completionTimeOfLastJob);
                System.out.println("        due date: " + workflow.getDueDate(job));
                System.out.println("        tardiness: " + tardiness);
            }
            System.out.println("Best candidate last job: " + bestLastJob);
            System.out.println("    tardiness: " + minTardiness);

            // add job l to end of schedule
            scheduleReversed.add(bestLastJob);
            jobSet.remove(bestLastJob);

            // print iteration info
            System.out.println("Current schedule (reversed): " + scheduleReversed);
            System.out.println("--------");
            iterCounter++;

            maxTardinessOverall = Math.max(maxTardinessOverall, minTardiness);
        }

        System.out.println("== LCL END ==");
        System.out.println("Max tardiness overall: " + maxTardinessOverall);
        Collections.reverse(scheduleReversed);
        return scheduleReversed;
    }

    private static int sumProcessingTimes(Workflow<JobTypeInformation> workflow, Set<Integer> jobs) {
        int sum = 0;
        for (Integer job : jobs) {
            sum += workflow.getJobTypeInfo(job).processingTime;
        }
        return sum;
    }

    public static void main(String[] args) {
        Workflow assignmentWorkflow = WorkflowFactory.assignmentWorkflow();
        List<Integer> optimalSched = lcl(assignmentWorkflow);
        ScheduleTardiness schedule = new ScheduleTardiness(assignmentWorkflow, optimalSched.stream().mapToInt(Integer::intValue).toArray());
        System.out.println("Optimal schedule: " + optimalSched);
        System.out.println("Is schedule value: " + schedule.isScheduleValid());

//        Workflow lclToyWorkflow = WorkflowFactory.lclToyDag();
//        List<Integer> optimalSched2 = lcl(lclToyWorkflow);
//        ScheduleTardiness schedule2 = new ScheduleTardiness(lclToyWorkflow, optimalSched2.stream().mapToInt(Integer::intValue).toArray());
//        System.out.println(optimalSched2);
//        System.out.println(schedule2.isScheduleValid());
    }

}
