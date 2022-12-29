package API;

import Robot.RobotType;
import Robot.Android;

public class RobotFactory {
	
	public void addRobot(String robotName, String robotType)
	{
		
		Android swb = new Android.RobotFactory(robotName)
				.setType(robotType).makeRobot();	
	}
	
}
