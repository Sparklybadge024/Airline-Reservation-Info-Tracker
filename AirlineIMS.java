class AirlineInfo{
    String flightNumber;
    String airlineName;
    short passengerCapacity;
    double ticketPrice;
    boolean isFlightActive;

    AirlineInfo(String fNumber,String aName,short pCapacity,double tPrice,boolean isActive){
        flightNumber=fNumber;
        airlineName=aName;
        passengerCapacity=pCapacity;
        ticketPrice=tPrice;
        isFlightActive=isActive;
    }
    void flightDetails(){
        System.out.println("Flight Number: "+flightNumber);
        System.out.println("Airline Name: "+airlineName);
        System.out.println("Passenger Capacity: "+passengerCapacity);
        System.out.println("Ticket Price: "+ticketPrice);
        System.out.println("Flight status: "+isFlightActive);
    }




    }

    class PassengerInfo{
    String passengerName;
    short passengerAge;
    short seatNumber;
    short ticketQuantity;
    int ticketCost;
    int totalCost;

    PassengerInfo(String pName,short pAge,short sNumber,short tQuantity,int tCost){
        passengerName=pName;
        passengerAge=pAge;
        seatNumber=sNumber;
        ticketQuantity=tQuantity;
        ticketCost=tCost;
        totalCost=tCost*ticketQuantity;
    }

    void passengerDetails(){
        System.out.println("Passenger Name: "+passengerName);
        System.out.println("Passenger Age: "+passengerAge);
        System.out.println("Seat Number: "+seatNumber);
        System.out.println("Number of Tickets: "+ticketQuantity);
        System.out.println("Ticket Price: "+ticketCost);
        System.out.println("Total Cost: "+totalCost);
    }
    

    }
public class AirlineIMS {
    public static void main(String[] args){
AirlineInfo airInfo=new AirlineInfo("AI187", "Air India", (short)400, 40000, true);
// Below Commented code is just for testing
// System.out.println(airInfo.flightNumber);
// System.out.println(airInfo.airlineName);
// System.out.println(airInfo.passengerCapacity);
// System.out.println(airInfo.ticketPrice);
// System.out.println(airInfo.isFlightActive);  

PassengerInfo passInfo=new PassengerInfo("Chuck lorry", (short)40, (short)16, (short)2, 40000);
// Below Commented code is just for testing
// System.out.println(passInfo.passengerName);
// System.out.println(passInfo.passengerAge);
// System.out.println(passInfo.seatNumber);
// System.out.println(passInfo.ticketQuantity);
// System.out.println(passInfo.ticketCost);
// System.out.println(passInfo.totalCost);

airInfo.flightDetails();
passInfo.passengerDetails();
    }
}
