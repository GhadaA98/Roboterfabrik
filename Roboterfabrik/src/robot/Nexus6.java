package robot;


import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;

public class Nexus6 extends Android implements Robot {

	protected final String name = "Pris";
	private RobotException lastException;
	private static Nexus6 singleInstance = null;

	private Nexus6() {
		super.id = 19281982;
	}

	public static Nexus6 getInstance() {
		// To ensure only one instance is created
		if (singleInstance == null) {
			singleInstance = new Nexus6();
		}
		return singleInstance;
	}
	
	/**
	 * @see domain.RobotControl#getId()
	 */

	@Override
	public int getId() {
		return super.id;
	}
	
	/**
	 * @see domain.RobotControl#getName()
	 */

	@Override
	public String getName() {
		return this.name;
	}
	
	/**
	 * @see domain.RobotControl#triggerPowerSwitch()
	 */

	@Override
	public void triggerPowerSwitch() {

	}
	
	/**
	 * @see domain.RobotControl#isPowerOn()
	 */

	@Override
	public boolean isPowerOn() {
		return super.state == true;
	}
	
	/**
	 * @see domain.RobotControl#getLastException()
	 */

	@Override
	public RobotException getLastException() {
		return lastException;
	}
	
	/**
	 * @see domain.RobotInstructions#speak(int[])
	 */

	@Override
	public String speak(int[] zahlen) throws RobotException {
		// RobotException
		RobotIllegalStateException rise = new RobotIllegalStateException("Robot defect", name);
		lastException = rise;
		throw rise;
	}
	
	/**
	 * @see domain.RobotInstructions#think(int[])
	 */

	@Override
	public int[] think(int[] zahlen) throws RobotException {
		// RobotException
		RobotIllegalStateException rise = new RobotIllegalStateException("Robot defect", name);
		lastException = rise;
		throw rise;
	}
}
