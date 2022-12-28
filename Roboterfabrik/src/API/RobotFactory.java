package API;

import Robot.RobotType;

public class RobotFactory {
	
	public void addRobot(String robotType)
	{
		RobotType robot = RobotType.findValues(robotType);
		StarWarsRobot swb = new StarWarsRobot();
		
	}
	
}
