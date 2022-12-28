package Robot;

import java.util.Arrays;
import java.util.stream.Stream;

public abstract class StarWarsRobot {
	protected String name;
	protected int id;
	protected boolean state = false;

	// Enum Modell
	protected StarWarsRobot(String name, int id) {
		this.name = name;
		this.id = id;
	}
	public String combine(String[] a) {

		String test = Arrays.stream(a).reduce("", (f, n) -> f + n);
		return test;

	}
	
public static class RobotFactory
{
	
	
}
 

}
