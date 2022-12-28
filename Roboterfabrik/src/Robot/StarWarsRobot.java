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

		public RobotFactory(String name) {
			this.name = name;
		}
		
		public RobotFactory identity(RobotType type) {
			if(type == RobotType.R2D2) {
				
				int SerialNumber  = (int) (Math.random() * 10000) + 0;
				
				
			}else{
				
			}
		}
		
		public StarWarsRobot makeRobot() {
			StarWarsRobot newRobot = new StarWarsRobot(this);
			robots.
			
		}
		

	}

}
