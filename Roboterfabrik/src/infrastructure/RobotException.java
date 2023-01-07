package infrastructure;

@SuppressWarnings("serial")
public class RobotException extends Exception {
	// Exceptions
	// 1. Throw Exception when number is not met with the Limitation rules
	// R2D2 0–9999, die der C3PO-Modelle von 10000–19999.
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
