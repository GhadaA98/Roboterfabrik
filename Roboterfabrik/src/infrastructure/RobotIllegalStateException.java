package infrastructure;

/**
 * @see domain.RobotInstructions
 * @author Shahed Ahmad
 *
 */

@SuppressWarnings("serial")
public class RobotIllegalStateException extends RobotException {

	public RobotIllegalStateException(RobotException re, String robotName) {
		super(re, robotName);
	}
	
	public RobotIllegalStateException(String message, String robotName) {
		super(message, robotName);
	}

}
