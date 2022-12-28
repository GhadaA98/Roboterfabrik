package Robot;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.stream.Stream;

public class StarWarsRobot {
	private TreeMap<RobotType, StarWarsRobot> robots = new TreeMap<RobotType, StarWarsRobot>();
	private String name;
	private int id;
	private boolean state;
	private RobotType type;
   
	// Enum Modell
	protected StarWarsRobot(RobotFactory prototype) {
		this.name = prototype.name;
		this.id = prototype.id;
		this.state = prototype.state;
		this.type = prototype.type;
	}

	private String combine(String[] input) {

		String test = Arrays.stream(input).reduce("", (f, n) -> f + n);
		return test;

	}

	public static class RobotFactory {
		private String name;
		private int id;
		private boolean state;
		private RobotType type;

		public RobotFactory(String name, int id, boolean state, RobotType type) {
			this.name = name;
			this.id = id;
			this.state = state;
			this.type = type;
		}
		
		public StarWarsRobot makeRobot() {
			return new StarWarsRobot(this);
		}
		

	}

}
