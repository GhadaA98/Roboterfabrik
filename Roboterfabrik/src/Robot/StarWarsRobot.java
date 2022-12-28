package Robot;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.stream.Stream;

public abstract class StarWarsRobot {
	private TreeMap<RobotType,StarWarsRobot> robots = new TreeMap<RobotType,StarWarsRobot>();
	private String name;
	private int id;
	private boolean state = false;

	// Enum Modell
	protected StarWarsRobot(String name, int id) {
		this.name = name;
		this.id = id;
	}
	
	private String combine(String[] input) {

		String test = Arrays.stream(input).reduce("", (f, n) -> f + n);
		return test;

	}
	
	public static class RobotFactory
	{
		
	
	
	}
 

}
