package common.workflow;

import common.workflow.jobTypes.JobTypeInformation;

import java.util.*;

public class Workflow<JobTypeInfo extends JobTypeInformation>{
//    public boolean[][] graph;
    private final ArrayList<HashSet<Node>> graph;   //reverse adjacency list
    private final Node[] nodes;
    private final HashMap<String, JobTypeInfo> jobTypes = new HashMap<>();//jobType -> processingTime or processingTimeWeight
    public static class Node{
        private final int id;
        public String jobType;
        public int dueDate=0;
        public Node(int id){
            this.id = id;
        }

        public int getId() {
            return id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return id == node.id;
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(id);
        }
    }

    public Workflow(int nodes_num) {
        this.graph = new ArrayList<>(nodes_num);
        this.nodes = new Node[nodes_num];
        for (int i = 0; i < nodes_num; i++) {
            this.graph.add(new HashSet<>());
            this.nodes[i] = new Node(i+1);
        }
    }
    /**
     * get the number of nodes in the graph
     * @return the number of nodes in the graph
     */
    public int size(){
        return this.nodes.length;
    }
    /**
     * add an edge to the graph
     * @param from
     * @param to
     */
    public void addEdge(int from, int to){
//        this.graph.get(from-1).add(this.nodes[to-1]);
        this.graph.get(to-1).add(this.nodes[from-1]);
    }
    /**
     * remove an edge from the graph
     * @param from
     * @param to
     */
    public void removeEdge(int from, int to){
        this.graph.get(from-1).remove(this.nodes[to-1]);
    }
    /**
     * check if there is an edge between two nodes
     * @param from
     * @param to
     * @return true if there is an edge between the two nodes, false otherwise
     */
    public boolean hasEdge(int from, int to){
        return this.graph.get(from-1).contains(this.nodes[to-1]);
    }
    /**
     * get the predecessors of the node
     * @param node
     * @return the predecessors of the node
     */
    public Set<Node> getPredecessors(int node){
        return this.graph.get(node-1);
    }
    /**
     * get all predecessors of the node
     * @param node
     * @return all predecessors of the node
     */
    public Set<Integer> getAllPredecessors(int node){
        HashSet<Integer> predecessors = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(nodes[node-1]);
        while(!queue.isEmpty()){
            Node current = queue.poll();
            for(Node predecessor: graph.get(current.id-1)){
                if(predecessors.add(predecessor.id))
                    queue.add(predecessor);
            }
        }
        return predecessors;
    }
    /**
     * get the successors of the node
     * @param node
     * @return the successors of the node
     */
    public Set<Integer> getSuccessors(int node){
        node=node-1;
        HashSet<Integer> successors = new HashSet<>();
        for (int i = 0; i < graph.size(); ++i) {
            if(graph.get(i).contains(nodes[node]))
                successors.add(i+1);
        }
        return successors;
    }


    /**
     * add or replace a job type for nodes
     * @param jobTypeInfo job type name
     */
    public void addOrReplaceJobType(String jobTypeName, JobTypeInfo jobTypeInfo){
        this.jobTypes.put(jobTypeName, jobTypeInfo);
    }
    /**
     * remove a job type for nodes
     * @param jobType job type name
     */
    public void removeJobType(String jobType){
        this.jobTypes.remove(jobType);
    }
    /**
     * get the job type of the node
     * @param node node id
     * @return job type of the node
     */
    public String getJobType(int node){
        return this.nodes[node-1].jobType;
    }
    /**
     * set the job type of the node
     * @param node node id
     * @param jobType
     */
    public void setJobType(int node, String jobType){
        this.nodes[node-1].jobType = jobType;
    }
    public JobTypeInfo getJobTypeInfo(int node){
        return this.jobTypes.get(this.nodes[node-1].jobType);
    }

    /**
     * set the due date of the node
     * @param node node id
     * @param dueDate
     */
    public void setDueDate(int node, int dueDate){
        this.nodes[node-1].dueDate = dueDate;
    }

    /**
     * get the due date of the node
     * @param node node id
     * @return
     */
    public int getDueDate(int node){
        return this.nodes[node-1].dueDate;
    }
    /**
     * generate an initial schedule
     * @return an initial schedule
     */
    public int[] generateInitialSchedule() {
        Map<Integer, Integer> inDegree = new HashMap<>(nodes.length);//number of dependecies of each node
        for (Node node : nodes) {// find initial dependencies of each node
            inDegree.put(node.getId(), getPredecessors(node.getId()).size());
        }
        Queue<Integer> queue = new LinkedList<>();//nodes with no dependencies
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {//find nodes with no dependencies
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }
        int[] topologicalSort = new int[nodes.length];
        int currentTopologicalSortIndex = 0;
        while (!queue.isEmpty()) {
            topologicalSort[++currentTopologicalSortIndex]=queue.poll();
            for (Node predecessor : getPredecessors(topologicalSort[currentTopologicalSortIndex])) {
                inDegree.put(predecessor.getId(), inDegree.get(predecessor.getId()) - 1);   //decrease the number of dependencies
                if (inDegree.get(predecessor.getId()) == 0)//add to queue if no dependencies
                    queue.add(predecessor.getId());
            }
        }
        if( currentTopologicalSortIndex != nodes.length)
            throw new IllegalArgumentException("No valid Initial schedule is possible");
        else
            return topologicalSort;
    }
    /**
     * get set of all nodes
     * @return all nodes
     */
    public Set<Integer> getNodes(){
        HashSet<Integer> nodes = new HashSet<>();
        for (int i = 0; i < this.nodes.length; i++) {
            nodes.add(i+1);
        }
        return nodes;
    }

    public static void main(String[] args) {
        Workflow workflow = WorkflowFactory.assignmentWorkflow();
        System.out.printf("2:%s", workflow.getSuccessors(5));
        System.out.print("Hello and welcome!");

    }
}
