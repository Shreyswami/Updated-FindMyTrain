package FindMyTrain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrainSystem {
    private Map<String,Station> stations=new HashMap<>();
    private Map<String,Train> trains=new HashMap<>();
    private List<Schedule> schedules=new ArrayList<>();

public void addstations(Station station){
    stations.put(station.getStationID(),station);
}
public void addtrains(Train train){
    trains.put(train.getTrainID(),train);
}
public void addschedule(Schedule schedule){
    schedules.add(schedule);
}
    public Map<Train, List<Schedule>> getMyTrain(String source, String destination) {

        Map<Train, List<Schedule>> result = new HashMap<>();

        for (Train train : trains.values()) {

            List<Schedule> trainScheduleList = new ArrayList<>();
            boolean sourceFound = false;
            boolean destinationFound = false;

            for (Schedule s : schedules) {

                if (s.getTrain().equals(train)) {
                    trainScheduleList.add(s);

                    if (s.getStation().getStationname().equalsIgnoreCase(source)) {
                        sourceFound = true;
                    }

                    if (s.getStation().getStationname().equalsIgnoreCase(destination)) {
                        destinationFound = true;
                    }
                }
            }

            if (sourceFound && destinationFound) {
                result.put(train, trainScheduleList);
            }
        }

        return result;
    }}
