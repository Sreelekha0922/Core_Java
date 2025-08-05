package Flight_Program;


public class FlightMainClass {
	public static void main(String[] args)
	{
		Flight f1=new Flight("QATAR AIRWAYS","BANGALORE",578.77);
		Flight f2=new Flight("AIR INDIA","CHENNAI",508.99);
		
		
		System.out.println("----------Flight 1 Details------------");
		f1.displayFlight();
		System.out.println("----------Flight 2 Details------------");
		f2.displayFlight();
	}

}
