package robot;
//This code was provided from GeeksforGeeks!!!!

import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;

public class Nexus6 extends Android implements Robot {

	protected final String name = "Pris";
	private RobotException lastException;
	// Static variable single_instance of type Singleton
	private static Nexus6 singleInstance = null;

	// Constructor of this class
	// Here private constructor is used to
	// restricted to this class itself
	protected Nexus6() {
		super.id = 19281982;
	}

	// Method
	// Static method to create instance of Singleton class
	public static Nexus6 getInstance() {
		// To ensure only one instance is created
		if (singleInstance == null) {
			singleInstance = new Nexus6();
		}
		return singleInstance;
	}

	@Override
	public int getId() {
		return super.id;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public void triggerPowerSwitch() {

	}

	@Override
	public boolean isPowerOn() {
		return super.state == true;
	}

	@Override
	public RobotException getLastException() {
		return lastException;
	}

	@Override
	public String speak(int[] zahlen) throws RobotException {
		// RobotException
		RobotIllegalStateException rise = new RobotIllegalStateException("Robot defect", name);
		lastException = rise;
		throw rise;
	}

	@Override
	public int[] think(int[] zahlen) throws RobotException {
		// RobotException
		RobotIllegalStateException rise = new RobotIllegalStateException("Robot defect", name);
		lastException = rise;
		throw rise;
	}
}
