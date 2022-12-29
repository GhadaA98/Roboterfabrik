package Robot;
//This code was provided from GeeksforGeeks!!!!

import Domain.Robot;
import Infrastructure.RobotException;

public class Nexus6 extends StarWarsRobot implements Robot{
	
	// Static variable single_instance of type Singleton
    private static Nexus6 single_instance = null;
  
    // Declaring a variable of type String
    public String s;
  
    // Constructor of this class
    // Here private constructor is used to
    // restricted to this class itself
    private Nexus6()
    {
        s = "Hello I am a string part of Singleton class";
    }
  
    // Method
    // Static method to create instance of Singleton class
    public static Nexus6 Singleton()
    {
        // To ensure only one instance is created
        if (single_instance == null) {
            single_instance = new Nexus6();
        }
        return single_instance;
    }

	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return null;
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
	public String speak(int[] zahlen) throws RobotException  {
		//RobotException
		throw new RobotException("Illegal state");
		
	}

	@Override
	public int[] think(int[] zahlen) throws RobotException {
		//RobotException
		throw new RobotException("Illegal state");
		
	}
}

