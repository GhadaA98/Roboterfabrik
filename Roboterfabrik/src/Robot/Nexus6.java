package Robot;
//This code was provided from GeeksforGeeks!!!!

import Domain.Robot;
import Infrastructure.RobotException;
import Robot.StarWarsRobot.RobotFactory;

public class Nexus6 extends StarWarsRobot implements Robot{
	protected final String name;

	// Static variable single_instance of type Singleton
    private static Nexus6 single_instance = null;
  
    // Declaring a variable of type String
    public String s;
  
    // Constructor of this class
    // Here private constructor is used to
    // restricted to this class itself
    protected Nexus6(RobotFactory prototype) {
		this.name = prototype.name;
		this.type = prototype.type;
	}
  
    // Method
    // Static method to create instance of Singleton class
    public static Nexus6 Singleton()
    {
        // To ensure only one instance is created
        if (single_instance == null) {
            single_instance = new Nexus6(null);
        }
        return single_instance;
    }

	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return super.id;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public void triggerPowerSwitch() {
		super.state ^= true;
	}

	@Override
	public boolean isPowerOn() {
		return super.state == true;
	}


	@Override
	public RobotException getLastException() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String speak(int[] zahlen) throws RobotException  {
		//RobotException
		
		Exception x =  new RobotException("Illegal state");
		RobotException.setLastException(x);
		throw new RobotException(x);
	}

	@Override
	public int[] think(int[] zahlen) throws RobotException {
		//RobotException
		throw new RobotException("Illegal state");
		
	}
}

