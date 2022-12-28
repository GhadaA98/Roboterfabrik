package Robot;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.stream.Stream;

abstract class StarWarsRobot {
	private static TreeMap<RobotType, StarWarsRobot> robots = new TreeMap<RobotType, StarWarsRobot>();
	private String name;
	private int id;
	private boolean state = false;
	private RobotType type;
	
	
	//C3PO robot = new StarWarsRobot.RobotFactory("test").setType("C3PO").makeRobot();
	// Enum Modell
	public int getId()
	{
		return id;
	}
	private StarWarsRobot() {
		
	}

	private String combine(String[] input) {

		String test = Arrays.stream(input).reduce("", (f, n) -> f + n);
		return test;

	}

	public static class RobotFactory {
		private String name;
		private int id;
		private RobotType type;
		//No Magic Numbers
		private final int R2D2_UPPERLIMIT = 10000;
		private final int R2D2_LOWERLIMIT = 0;
		private final int C3PO_UPPERLIMIT = 200000;
		private final int C3PO_LOWERLIMIT = 10000;
		
		public RobotFactory(String name,RobotType type) {
			this.name = name;
			this.type = type;
		}
		
		public RobotFactory identity(RobotType type) {
			if(type == RobotType.R2D2) {
				int serialNumber  = (int) (Math.random() * R2D2_UPPERLIMIT) + R2D2_LOWERLIMIT;
				for(StarWarsRobot x : robots.values())
				{
					//If number Already exists
					if(serialNumber == x.getId())
					{
						//We return null and loop it somewhere else!
						return null;
					}
				}
				 
			}
			else{
				int serialNumber  = (int) (Math.random() * C3PO_UPPERLIMIT) + C3PO_LOWERLIMIT;
				for(StarWarsRobot x : robots.values())
				{
					//If number Already exists
					if(serialNumber == x.getId())
					{
						//We return null and loop it somewhere else!
						return null;
					}
				}
			}
			return null;
		}
		
		/*public RobotFactory setType(String type) {
			RobotType robotType = RobotType.valueOf(type);
			 
		}*/
		
		public StarWarsRobot makeRobot() {
			StarWarsRobot newRobot = new StarWarsRobot(this);
			return newRobot;
		
		}
		

	}

}
