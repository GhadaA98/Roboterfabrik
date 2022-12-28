package Robot;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.stream.Stream;

public class StarWarsRobot {
	private static TreeMap<RobotType, StarWarsRobot> robots = new TreeMap<RobotType, StarWarsRobot>();
	private String name;
	private int id;
	private boolean state = false;
	private RobotType type;
	C3PO robot = new StarWarsRobot.RobotFactory("test").setType("C3PO").makeRobot();
	// Enum Modell
	protected StarWarsRobot(RobotFactory prototype) {
		
	}

	private String combine(String[] input) {

		String test = Arrays.stream(input).reduce("", (f, n) -> f + n);
		return test;

	}

	public static class RobotFactory {
		private String name;
		private int id;
		private RobotType type;

		public RobotFactory(String name,RobotType type) {
			this.name = name;
			this.type = type;
		}
		
		public RobotFactory identity(RobotType type) {
			if(type == RobotType.R2D2) {
				
				int SerialNumber  = (int) (Math.random() * 10000) + 0;
				
				
			}else{
				
			}
		}
		
		public RobotFactory setType(String type) {
			RobotType robotType = RobotType.valueOf(type);
		}
		
		public StarWarsRobot makeRobot() {
			StarWarsRobot newRobot = new StarWarsRobot(this);
			return newRobot;
		
		}
		

	}

}
