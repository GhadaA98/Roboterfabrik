package Infrastructure;

public class RobotException extends Exception{
	//Exceptions
	//1. Throw Exception when number is not met with the Limitation rules
	//R2D2 0–9999, die der C3PO-Modelle von 10000–19999.
	private static RobotException lastException;
	
	public static RobotException lastException()
	{
		return lastException;
	}
	public static void setLastException(Exception lastExceptiony)
	{
		lastException = (RobotException) lastExceptiony;
	}
	
	 public RobotException() {
	     
	    }
	 public RobotException(Exception x) {
	        super(x);
	    }
	 public RobotException(String x) {
	        super(x);
	    }
	 public RobotException(String message,String name)
	 {
		 super(message + ", Name: " + name);
	 }
}
