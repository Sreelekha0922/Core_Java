package Flight_Program;

public class FlightValidation {
	  public static boolean verifyAirlineNames(String airlineName) {
	        String[] allAirlineNames = {"AIR INDIA", "INDIGO", "KINGFISHER","QATAR AIRWAYS"};
	        boolean isPresent = false;
	        for (int i = 0; i <= allAirlineNames.length - 1; i++) {
	            if (airlineName.equalsIgnoreCase(allAirlineNames[i])) {
	                isPresent = true;
	                break;
	            }
	        }
	        return isPresent;
	    }

	    public static boolean verifyDestinationPoint(String destinationPoint) {
	        String[] allDestinationPoints = {"BANGALORE", "CHENNAI", "MUMBAI", "DELHI"};
	        boolean isPresent = false;
	        for (int i = 0; i <= allDestinationPoints.length - 1; i++) {
	            if (destinationPoint.equalsIgnoreCase(allDestinationPoints[i])) {
	                isPresent = true;
	                break;
	            }
	        }
	        return isPresent;
	    }

	    public static boolean verifyFlightNo(String givenFlightNo, String bp, String dp) {
	        String checkFirst3charsStatus = checkFirst3Char(bp);   
	        int checkLast3CharsStatus = checkLast3Char(dp);       
	        String generatedFlightNo = checkFirst3charsStatus + checkLast3CharsStatus;

	        boolean checkLengthStatus = checkLengthFlightNo(givenFlightNo);
	        boolean compareFlightNoStatus = compareFlightNo(givenFlightNo, generatedFlightNo);

	        return checkLengthStatus && compareFlightNoStatus;
	    }

	    public static boolean checkLengthFlightNo(String flightNo) {
	        return flightNo.length() == 6; 
	    }

	    public static String checkFirst3Char(String bp) {
	    	return bp.substring(0, 3);
	    }

	    public static int checkLast3Char(String destinationPoint) {
	        int mul = 1;
	        if (destinationPoint.length() >= 3) {
	            String lastChars = destinationPoint.substring(destinationPoint.length() - 3);
	            for (int i = 0; i < lastChars.length(); i++) {
	                char ch = lastChars.charAt(i);
	                mul *= (int) ch;
	            }
	        }
	        // Ensure it is 3 digits
	        while (mul > 999) {
	            mul /= 10;
	        }
	        return mul;
	    }

	    public static boolean compareFlightNo(String generatedFlightNo, String givenFlightNo) {
	        return givenFlightNo.equalsIgnoreCase(generatedFlightNo);
	    }

	    public static boolean verifyAvgSpeed(double avgSpeed) {
	        return avgSpeed >= 500 && avgSpeed <= 600;
	    }

	    public static boolean verifyDistance(String destinationPoint) {
	        int distance = checkDistance(destinationPoint);
	        return distance > 0;
	    }

	    public static int checkDistance(String destinationPoint) {
	        if (destinationPoint.equalsIgnoreCase("BANGALORE")) {
	            return 500;
	        } else if (destinationPoint.equalsIgnoreCase("CHENNAI")) {
	            return 630;
	        } else if (destinationPoint.equalsIgnoreCase("MUMBAI")) {
	            return 710;
	        } else if (destinationPoint.equalsIgnoreCase("DELHI")) {
	            return 1550;
	        } else {
	            return 0;
	        }
	    }
	}
	
		
	

