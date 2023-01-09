package infrastructure;

/**
 * A RobotException to be thrown, if the amount of valid serial numbers of a given RobotType does not suffice
 * @author Shahed Ahmad
 *
 */

@SuppressWarnings("serial")
public class RobotIdOutOfBoundsException extends RobotException {

	public RobotIdOutOfBoundsException(RobotException re, String robotName) {
		super(re, robotName);
	}
	
	public RobotIdOutOfBoundsException(String message, String robotName) {
		super(message, robotName);
	}
	
}
