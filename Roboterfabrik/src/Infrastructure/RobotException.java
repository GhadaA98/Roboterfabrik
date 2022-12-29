package Infrastructure;

public class RobotException extends Exception{
	//Exceptions
	//1. Throw Exception when number is not met with the Limitation rules
	//R2D2 0–9999, die der C3PO-Modelle von 10000–19999.
	
	

	 public RobotException(String message) {
	        super(message);
	    }
	 public RobotException(String message,String name)
	 {
		 super(message + ", Name: " + name);
	 }
}
