package FindMyTrain;
import java.util.*;

import java.util.ArrayList;


public class findmytrainapp {
    public static void main(String[] args) {
        TrainSystem system = new TrainSystem();
        Station station1=new Station("ST01","Meerut");
        Station station2=new Station("ST02","Delhi");
        Station station3=new Station("ST03","Sahanpur");
        Train train1=new Train("TR01","Vande Bharat","Express");
        Train train2=new Train("TR02","Rajdhani Express","Express");
        Train train3=new Train("TR03","Intercity","Passenger");
        Platform p11=new Platform(1);
        Platform p12=new Platform(2);
        Platform p13=new Platform(3);
        Platform p21=new Platform(1);
        Platform p22=new Platform(2);
        Platform p23=new Platform(3);
        Platform p31=new Platform(1);
        Platform p32=new Platform(2);
        Platform p33=new Platform(3);
        List<Platform> platformlist1=new ArrayList<>();
        List<Platform> platformlist2=new ArrayList<>();
        List<Platform> platformlist3=new ArrayList<>();
        platformlist1.add(p11);
        platformlist1.add(p12);
        platformlist1.add(p13);
        platformlist2.add(p21);
        platformlist2.add(p22);
        platformlist2.add(p23);
        platformlist3.add(p31);
        platformlist3.add(p32);
        platformlist3.add(p33);


        station1.setPlatformlist(platformlist1);
        station2.setPlatformlist(platformlist2);
        station3.setPlatformlist(platformlist3);
        Schedule s1 = new Schedule(train1,station1,p11,"9:00AM","9:10AM");
        Schedule s2=new Schedule(train1,station2,p22,"2:00PM","2:15PM");
        Schedule s3 = new Schedule(train2,station2,p21,"10:00AM","10:10AM");
        Schedule s4 = new Schedule(train3,station1,p31,"10:30AM","10:40AM");
        system.addstations(station1);
        system.addstations(station2);
        system.addstations(station3);
        system.addschedule(s1);
        system.addschedule(s2);
        system.addschedule(s3);
        system.addtrains(train1);
        system.addtrains(train2);
        system.addtrains(train3);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Train source: ");
        String source=sc.nextLine();
        System.out.println("Enter Train destination: ");
        String destination=sc.nextLine();
        Map<Train, List<Schedule>> result =
                system.getMyTrain(source, destination);

        if (result.isEmpty()) {
            System.out.println("No trains found");
            return;
        }

        for (Train train : result.keySet()) {

            System.out.println("Train: " + train.getTrainName());

            List<Schedule> scheduleList = result.get(train);

            for (Schedule s : scheduleList) {
                System.out.println(
                        "  Station: " + s.getStation().getStationname() +
                                " | Arrival: " + s.getArrivaltime() +
                                " | Departure: " + s.getDeparturetime() +
                                " | Platform: " + s.getPlatform().getPlatformnumber()
                );
            }

            System.out.println();
        }
    }
}
