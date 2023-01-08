package robot;

import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;

public class C3PO extends Android implements Robot {

	protected final String name;
	private static RobotException lastException;

	protected C3PO(RobotFactory prototype) {
		this.name = prototype.name;
		this.type = prototype.type;
		id = prototype.id;
	}

	/*
	 * sortiert C3PO Arrays stets absteigend und wandelt deren Inhalt in einen
	 * String mit Semikolon als Trennzeichen um (z.B. 6; 5; 4; 3; 2; 1). ,C3PO
	 * InsertionSort Die Zusammenstellung des Strings für die Rückgabe soll in einer
	 * privaten Methode der RoboterBasisklasse mit Hilfe eines Streams und
	 * Lambda-Ausdrücken erfolgen.
	 */
	/*
	 * die der C3PO-Modelle von 10000–19999. Schreiben Sie ferner die in den
	 * Interfaces referenzierten Klassen für die Ausnahmen
	 */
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
				sb.append(numbers[i] + "; ");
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