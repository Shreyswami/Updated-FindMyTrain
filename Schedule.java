package FindMyTrain;

import java.time.LocalDateTime;

public class Schedule {
    private Train train;
    private Station station;
    private Platform platform;
    private String arrivaltime;
    private String departuretime;

    public Schedule(Train train, Station station, Platform platform, String arrivaltime, String departuretime) {
        this.train = train;
        this.station = station;
        this.platform = platform;
        this.arrivaltime = arrivaltime;
        this.departuretime = departuretime;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public Station getStation() {
        return station;
    }

    public void setStation(Station station) {
        this.station = station;
    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public String getArrivaltime() {
        return arrivaltime;
    }

    public void setArrivaltime(String arrivaltime) {
        this.arrivaltime = arrivaltime;
    }

    public String getDeparturetime() {
        return departuretime;
    }

    public void setDeparturetime(String departuretime) {
        this.departuretime = departuretime;
    }

    @Override
    public String toString() {
        return "Schedule{" +
                "train=" + train +
                ", station=" + station +
                ", platform=" + platform +
                ", arrivaltime=" + arrivaltime +
                ", departuretime=" + departuretime +
                '}';
    }
}
