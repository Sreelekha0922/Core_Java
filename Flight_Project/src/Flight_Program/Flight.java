package Flight_Program;

public class Flight {
    private static String boardingPoint = "HYDERABAD";  
    private String airlineName;
    private String destinationPoint;
    private String flightNo;
    private double avgSpeed;
    private double distance;

    public Flight(String airlineName, String destinationPoint, double avgSpeed) {
        boolean airlineNameStatus = FlightValidation.verifyAirlineNames(airlineName);
        boolean destinationPointStatus = FlightValidation.verifyDestinationPoint(destinationPoint);
        boolean avgSpeedStatus = FlightValidation.verifyAvgSpeed(avgSpeed);
        int distanceValue = FlightValidation.checkDistance(destinationPoint);
        boolean distanceStatus = distanceValue > 0;

        String first3Chars = FlightValidation.checkFirst3Char(boardingPoint); 
        int last3Chars = FlightValidation.checkLast3Char(destinationPoint);   
        String generatedFlightNo = first3Chars + last3Chars;
        boolean flightNoStatus = FlightValidation.verifyFlightNo(generatedFlightNo, boardingPoint, destinationPoint);
        boolean flightNoLengthStatus = FlightValidation.checkLengthFlightNo(generatedFlightNo);
        boolean compareFlightNoStatus = FlightValidation.compareFlightNo(generatedFlightNo, generatedFlightNo);

        if (airlineNameStatus) {
            this.airlineName = airlineName;
        } else {
            System.err.println("Invalid Airline Name");
        }

        if (destinationPointStatus) {
            this.destinationPoint = destinationPoint;
        } else {
            System.err.println("Invalid Destination Point");
        }

        if (flightNoStatus && flightNoLengthStatus && compareFlightNoStatus) {
            this.flightNo = generatedFlightNo;
        } else {
            System.err.println("Invalid or Mismatched Flight Number");
        }

        if (avgSpeedStatus) {
            this.avgSpeed = avgSpeed;
        } else {
            System.err.println("Invalid Average Speed");
        }

        if (distanceStatus) {
            this.distance = distanceValue;
        } else {
            System.err.println("Distance not found for destination");
        }
    }

    public double convertAvgSpeed() {
        return avgSpeed * 1.60934;
    }

    public double calculateTime() {
        double timeInHours = distance / convertAvgSpeed();
        return timeInHours * 3600;
    }

    public void displayFlight() {
        System.out.println("Airline Name: " + airlineName);
        System.out.println("Flight No. : " + flightNo);
        System.out.println("Boarding Point: " + boardingPoint);
        System.out.println("Destination Point: " + destinationPoint);
        System.out.println("Average Speed in KM/HR: " + convertAvgSpeed() + " KM/HR");
        System.out.println("Distance: " + distance + " KM");
        System.out.println("Time taken to travel: " + calculateTime() + " sec");
    }
}


