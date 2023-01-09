package robot;

import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;

public class C3PO extends Android implements Robot {

	protected final String name;
	private static RobotException lastException;
	
	/**
	 * 
	 * @param prototype Instance of type RobotFactory which holds every field of the C3PO instance in construction
	 */

	protected C3PO(RobotFactory prototype) {
		this.name = prototype.name;
		this.type = prototype.type;
		id = prototype.id;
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
		super.state ^= true;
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
	public String speak(int[] numbers) throws RobotException {
		if (!isPowerOn()) {
			RobotIllegalStateException rise = new RobotIllegalStateException("Robot is turned off", name);
			lastException = rise;
			throw rise;
		}
		if (numbers == null)
			return "";
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < numbers.length; i++) {
			// Throw Exception
			if (numbers[i] == 42) {
				RobotMagicValueException rmve = new RobotMagicValueException("Magic number Value", name);
				lastException = rmve;
				throw rmve;
			}
			if (i == numbers.length - 1) {
				sb.append(numbers[i]);
			} else {
				sb.append(numbers[i] + "; ");
			}
		}

		return sb.toString();
	}
	
	/**
	 * @see domain.RobotInstructions#think(int[])
	 */

	@Override
	public int[] think(int[] numbers) throws RobotException {
		if (!isPowerOn()) {
			RobotIllegalStateException rise = new RobotIllegalStateException("Robot is turned off", name);
			lastException = rise;
			throw rise;
		}
		if (numbers == null)
			return null;
		// Insertionsort

		for (int i = 0; i < numbers.length; i++) {
			// Throw Exception
			if (numbers[i] == 42) {
				RobotMagicValueException rmve = new RobotMagicValueException("Magic number Value", name);
				lastException = rmve;
				throw rmve;
			}

			for (int j = i; j > 0 && numbers[j - 1] < numbers[j]; j--) {
				int temp = numbers[j - 1];
				numbers[j - 1] = numbers[j];
				numbers[j] = temp;

			}

		}

		return numbers;
	}

}