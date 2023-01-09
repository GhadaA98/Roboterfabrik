package infrastructure;

/**
 * The base class for the two Exceptions defined in @see domain.RobotInstructions.
 * @author Shahed Ahmad
 *
 */

@SuppressWarnings("serial")
public class RobotException extends Exception {
	/**
	 * The name of the robot that invoked the Exception.
	 */
	private String robotName;

	public String getRobotName() {
		return robotName;
	}

	public RobotException(RobotException re, String robotName) {
		super(re);
		this.robotName = robotName;
	}

	public RobotException(String message, String robotName) {
		super(message);
		this.robotName = robotName;
	}
}
