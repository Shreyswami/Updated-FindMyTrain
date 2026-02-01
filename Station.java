package FindMyTrain;

import java.util.ArrayList;
import java.util.List;

public class Station {
    private String stationname;
    private String stationID;
    private List<Platform>platformlist;

    public Station(String stationID, String stationname ) {
        this.stationID = stationID;
        this.stationname = stationname;
        this.platformlist = new ArrayList<>();
    }

    public String getStationname() {
        return stationname;
    }

    public void setStationname(String stationname) {
        this.stationname = stationname;
    }

    public String getStationID() {
        return stationID;
    }

    public void setStationID(String stationID) {
        this.stationID = stationID;
    }

    public List<Platform> getPlatformlist() {
        return platformlist;
    }

    public void setPlatformlist(List<Platform> platformlist) {
        this.platformlist = platformlist;
    }

    @Override
    public String toString() {
        return "Station{" +
                "stationname='" + stationname + '\'' +
                ", stationID='" + stationID + '\'' +
                ", platformlist=" + platformlist +
                '}';
    }
}
