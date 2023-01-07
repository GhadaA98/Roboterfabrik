package infrastructure;

public class RobotIdOutOfBoundsException extends RobotException {

	public RobotIdOutOfBoundsException(RobotException re, String robotName) {
		super(re, robotName);
	}
	
	public RobotIdOutOfBoundsException(String message, String robotName) {
		super(message, robotName);
	}
	
}
