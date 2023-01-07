package infrastructure;

@SuppressWarnings("serial")
public class RobotMagicValueException extends RobotException {

	public RobotMagicValueException(RobotException re, String robotName) {
		super(re, robotName);
	}

	public RobotMagicValueException(String message, String robotName) {
		super(message, robotName);
	}

}
