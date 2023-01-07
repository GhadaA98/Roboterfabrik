package robot;

import domain.Robot;
import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;

/*
Während R2D2 Arrays immer aufsteigend sortiert und
bei der Umwandlung in ein Array
den Inhalt durch Kommas trennt (z.B. 1, 2, 3, 4, 5, 6),
R2D2 soll für die Sortierung der Daten
einen selbst implementierten SelectionSort-Algorithmus verwenden,
Die Zusammenstellung des Strings 
für die Rückgabe soll in einer privaten
Methode der RoboterBasisklasse mit 
Hilfe eines Streams und Lambda-Ausdrücken erfolgen.
 */
/*
Die Seriennummern der R2D2-
Modelle bewegen sich im Bereich von 0–9999
 */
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
		// TODO Auto-generated method stub
		return super.id;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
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
				sb.append(numbers[i] + ",");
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
