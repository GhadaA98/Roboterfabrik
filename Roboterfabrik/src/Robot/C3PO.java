package Robot;

import Domain.Robot;
import Infrastructure.RobotException;

public class C3PO extends Android implements Robot {
	
	protected final String name;
	
	protected C3PO(RobotFactory prototype) {
		this.name = prototype.name;
		this.type = prototype.type;
		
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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String speak(int[] numbers) throws RobotException {
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i < numbers.length; i++) {
			//Throw Exception
			if(numbers[i] == 42)
			{
				Exception x =  new RobotException("Magic number Value");
				RobotException.setLastException(x);
				throw new RobotException(x);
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
		// Insertionsort

		for (int i = 0; i < numbers.length; i++) {
				//Throw Exception
				if(numbers[i] == 42)
				{
					Exception x =  new RobotException("Magic number Value");
					RobotException.setLastException(x);
					throw new RobotException(x);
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