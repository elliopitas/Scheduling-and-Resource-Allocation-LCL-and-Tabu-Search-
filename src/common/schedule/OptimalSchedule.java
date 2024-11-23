package common.schedule;

import common.utilities;
import org.nocrala.tools.texttablefmt.Table;

public record OptimalSchedule(Schedule schedule, int cost) {
    @Override
    public String toString() {
        return String.format("Optimal schedule: %s, cost: %d\n", utilities.arrayToString(schedule.schedule), cost);
    }
}
