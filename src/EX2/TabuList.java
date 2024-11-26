package EX2;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class TabuList {

    /**
     * A pair of indexes saved in the tabu list that are saved in ascending order to avoid duplicates
     */
    public static class TabuPair{
        final int first, second;

        @Override
        public String toString() {
            return String.format("{%d,%d}",first, second);
        }

        /**
         * create a pair of integers making sure to save them in ascending order to avoid duplicates
         * @param first
         * @param second
         */
        public TabuPair(int first, int second) {
            if (first <= second){
                this.first = first;
                this.second = second;
            }
            else{
                this.first = second;
                this.second = first;
            }
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TabuPair tabuPair = (TabuPair) o;
//            return (first == tabuPair.first && second == tabuPair.second)||(first == tabuPair.second && second == tabuPair.first);    //do in constructor instead
            return (first == tabuPair.first && second == tabuPair.second);
        }

        @Override
        public int hashCode() {
           /* if (first <= second)  //do in constructor instead
                return Objects.hash(first, second);
            else
                return Objects.hash(second, first);*/
            return Objects.hash(first, second);
        }
    }
    final private int size;
    private final Queue<TabuPair> removalQueue = new LinkedList<>();
    private final HashSet<TabuPair> tabuSet = new HashSet<>();
    public TabuList(int L){
        this.size = L;
    }

    /**
     *
     * @param tabuPair
     * @return true if the pair is added to the tabu list, false otherwise
     */
    public boolean addTabu(TabuPair tabuPair){
        if(size<=0)
            return false;
        if(tabuSet.contains(tabuPair))
//            return false; //if already in tabu list don't add it again
            removalQueue.remove(tabuPair);  //if already in tabu list remove it from the queue and add it again at the end
        if(removalQueue.size() == size)
            tabuSet.remove(removalQueue.poll());
        removalQueue.add(tabuPair);
        tabuSet.add(tabuPair);
        return true;
    }
    /**
     *
     * @param first
     * @param second
     * @return true if the pair is added to the tabu list, false otherwise
     */
    public boolean addTabu(int first, int second){
       return addTabu(new TabuPair(first, second));
    }

    /**
     * check if the pair is in the tabu list
     * @param tabuPair
     * @return true if the pair is in the tabu list, false otherwise
     */
    public boolean isIn(TabuPair tabuPair){
        return tabuSet.contains(tabuPair);
    }
    /**
     * check if the pair is in the tabu list
     * @param first
     * @param second
     * @return true if the pair is in the tabu list, false otherwise
     */
    public boolean isIn(int first, int second){
        return isIn(new TabuPair(first, second));
    }

    @Override
    public String toString() {
        return tabuSet.toString();
    }

    /**
     * test the Tabu class
     * @param args
     */
    public static void main(String[] args) {
        TabuList tabuList = new TabuList(3);
        System.out.println(tabuList.isIn(2,1));//false
        System.out.println(tabuList.addTabu(1, 2));//true
        System.out.println(tabuList.isIn(2,1));//true
        System.out.println(tabuList.isIn(1, 2));//true
        System.out.println(tabuList.addTabu(1, 3));//true
        System.out.println(tabuList.addTabu(1, 5));//true
        System.out.println(tabuList.isIn(2,1));//true
        System.out.println(tabuList.addTabu(1, 6));//true
        System.out.println(tabuList.isIn(2,1));//false

    }
}
