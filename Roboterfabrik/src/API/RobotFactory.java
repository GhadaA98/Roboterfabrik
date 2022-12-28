package API;

import Robot.RobotType;
import Robot.StarWarsRobot;

public class RobotFactory {
	
	public void addRobot(String robotName, String robotType)
	{
		
		StarWarsRobot swb = new StarWarsRobot.RobotFactory(robotName)
				.setType(robotType).makeRobot();	
	}
	
}
