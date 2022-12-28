package Robot;

import Domain.Robot;
import Infrastructure.RobotException;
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
public class R2D2 extends StartwarsRobot implements Robot,Comparable{

	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void triggerPowerSwitch() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isPowerOn() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public RobotException getLastException() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String speak(int[] zahlen) throws RobotException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int[] think(int[] zahlen) throws RobotException {
		// TODO Auto-generated method stub
		return null;
	}

	
}
