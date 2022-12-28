package Robot;

import Domain.Robot;
import Infrastructure.RobotException;

public class C3PO extends StartwarsRobot implements Robot,Comparable {
	public C3PO(String name, int id) {
		super(name, id);
	}

	/*
sortiert C3PO Arrays stets absteigend und wandelt deren Inhalt in einen
String mit
Semikolon als Trennzeichen um (z.B. 6; 5; 4; 3; 2; 1). 
,C3PO InsertionSort
Die Zusammenstellung des Strings 
für die Rückgabe soll in einer privaten
Methode der RoboterBasisklasse mit Hilfe 
eines Streams und Lambda-Ausdrücken erfolgen.
	 */
/*
die der C3PO-Modelle von 10000–19999.
Schreiben Sie ferner die in den Interfaces 
referenzierten Klassen für die Ausnahmen
 */
	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return super.id;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return super.name;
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

	
	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		return 0;
	}


	
}
