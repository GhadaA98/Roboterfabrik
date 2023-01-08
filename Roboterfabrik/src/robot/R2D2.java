package robot;

import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;

public class R2D2 extends Android implements Robot {

	protected final String name;
	private static RobotException lastException;

	protected R2D2(RobotFactory prototype) {
		this.name = prototype.name;
		this.type = prototype.type;
		super.id = prototype.id;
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
		super.state ^= true;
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
				sb.append(numbers[i] + ", ");
			}
		}

		return sb.toString();
	}

	@Override
	public int[] think(int[] numbers) throws RobotException {
		if (!isPowerOn()) {
			RobotIllegalStateException rise = new RobotIllegalStateException("Robot is turned off", name);
			lastException = rise;
			throw rise;
		}
		if (numbers == null)
			return null;
		// SelectionSort
		int min;
		int pos;
		for (int i = 0; i < numbers.length; i++) {
			// Throw Exception
			if (numbers[i] == 42) {
				RobotMagicValueException rmve = new RobotMagicValueException("Magic number Value", name);
				lastException = rmve;
				throw rmve;
			}
			min = numbers[0];
			pos = 0;
			for (int j = i; j < numbers.length; j++) {
				if (numbers[j] < min) {
					min = numbers[j];
					pos = j;
				}
			}

			int temp = numbers[i];
			numbers[i] = numbers[pos];
			numbers[pos] = temp;

		}

		return numbers;
	}

}
