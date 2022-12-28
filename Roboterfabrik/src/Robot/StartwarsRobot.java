package Robot;

public abstract class StartwarsRobot {
	protected String name ;
	protected int id;
	protected boolean state = false;
	//Enum Modell
	 public StartwarsRobot(String name,int id)
	 {
		 this.name = name;
		 this.id = id;
	 }
	
}
