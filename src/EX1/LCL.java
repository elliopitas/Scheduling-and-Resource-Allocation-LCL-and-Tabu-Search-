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
        List<Integer> scheduleReversed = new ArrayList<>(workflow.size());
        List<Integer> scheduleTardinessReversed = new ArrayList<>();

        // obtain set of jobs in workflow
        Set<Integer> jobSet = workflow.getNodes();

        // loop over all jobs in job set until job empty
        while(!jobSet.isEmpty()) {
            System.out.printf("# Iter %s\n", iterCounter);

            System.out.printf("Jobs remaining to schedule: %s\n",jobSet);
            // get jobs with no successors or jobs where successors are already in schedule
            Set<Integer> jobsNoSucc = new HashSet<>();
            for (Integer job : jobSet) {
                Set<Integer> successors = workflow.getSuccessors(job);
                if (successors.isEmpty() || new HashSet<>(scheduleReversed).containsAll(successors)) {
                    jobsNoSucc.add(job);
                }
            }
            System.out.printf("Candidate last jobs: %s\n", jobsNoSucc);

            // find job l with minimum tardiness when scheduled last
            int bestLastJob = -1;
            double minTardiness = Double.POSITIVE_INFINITY;
            int completionTimeOfLastJob = sumProcessingTimes(workflow, jobSet);
            for (int job : jobsNoSucc) {
                int tardiness = Math.max(completionTimeOfLastJob - workflow.getDueDate(job), 0);
                if (tardiness <= minTardiness) {
                    bestLastJob = job;
                    minTardiness = tardiness;
                }
                System.out.printf("\tCandidate last job: %d\n\tCompletion time:%d\n\tDue date:%d\n\tTardiness:%d\n", job, completionTimeOfLastJob, workflow.getDueDate(job), tardiness);
            }
            System.out.printf("Best candidate last job: %d\n\tTardiness: %f\n", bestLastJob, minTardiness);

            // add job l to end of schedule
            scheduleReversed.add(bestLastJob);
            scheduleTardinessReversed.add((int) Math.ceil(minTardiness));
            jobSet.remove(bestLastJob);

            // print iteration info
            System.out.printf("Current partial schedule (reversed): %s\nJob tardiness in current partial schedule (reversed): %s\n--------\n", scheduleReversed, scheduleTardinessReversed);
            iterCounter++;
        }

        // reverse to obtain the non-reversed schedule
        Collections.reverse(scheduleReversed);
        Collections.reverse(scheduleTardinessReversed);
        System.out.printf("== LCL END ==\nOptimal schedule: %s\nOptimal schedule tardiness: %s\nMax tardiness overall: %d\n", scheduleReversed, scheduleTardinessReversed, Collections.max(scheduleTardinessReversed));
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
        Workflow<JobTypeInformation> assignmentWorkflow = WorkflowFactory.assignmentWorkflow();
        List<Integer> optimalSched = lcl(assignmentWorkflow);
        ScheduleTardiness schedule = new ScheduleTardiness(assignmentWorkflow, optimalSched.stream().mapToInt(Integer::intValue).toArray());
        System.out.println("Is schedule valid: " + schedule.isScheduleValid());

//        Workflow lclToyWorkflow = WorkflowFactory.lclToyDag();
//        List<Integer> optimalSched2 = lcl(lclToyWorkflow);
//        ScheduleTardiness schedule2 = new ScheduleTardiness(lclToyWorkflow, optimalSched2.stream().mapToInt(Integer::intValue).toArray());
//        System.out.println(optimalSched2);
//        System.out.println(schedule2.isScheduleValid());
    }

}
