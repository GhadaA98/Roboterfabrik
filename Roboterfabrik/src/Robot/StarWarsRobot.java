package Robot;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StarWarsRobot {
	protected static TreeMap<RobotType, StarWarsRobot> robots = new TreeMap<RobotType, StarWarsRobot>();
	protected int id;
	protected boolean state = false;
	protected RobotType type;

	//C3PO robot = new StarWarsRobot.RobotFactory("test").setType("C3PO").makeRobot();
	// Enum Modell
		public int getId()
	{
		return id;
	}
	protected StarWarsRobot() {
		
	}

	private String combine(List<String> input) {

		String test = input.stream().reduce("", (f, n) -> f + n);
		return test;
		

	}

	public static class RobotFactory {
		protected final String name;
		protected RobotType type;
		protected int id;
		
		//No Magic Numbers
		private final int R2D2_UPPERLIMIT = 10000;
		private final int R2D2_LOWERLIMIT = 0;
		private final int C3PO_UPPERLIMIT = 200000;
		private final int C3PO_LOWERLIMIT = 10000;
		
		
		public RobotFactory(String name) {
			this.name = name;
			
		}
		
		public RobotFactory setType(String type) {
			RobotType robotType = RobotType.valueOf(type);
			this.type = robotType;
			return this;
		}
		
		public RobotFactory identity(RobotType type) {
		
			if(type == RobotType.R2D2) 
			{
			Random rnd = new Random();
			int serialNumber = (int) (Math.random() * R2D2_UPPERLIMIT) + R2D2_LOWERLIMIT;
			Collection<StarWarsRobot> r2d2 = StarWarsRobot.getR2D2();
			  int random = R2D2_LOWERLIMIT + rnd.nextInt(R2D2_UPPERLIMIT - R2D2_LOWERLIMIT + 1 - r2d2.size());
   			for(StarWarsRobot x : r2d2)
   			{
				   int ex = x.getId();
				    if (random < ex) {
        		    break;
      			  }
      			  random++;
    			}
				   
			   }
			   else
			   {
				Random rnd = new Random();
			int serialNumber = (int) (Math.random() * C3PO_UPPERLIMIT) + C3PO_LOWERLIMIT;
			Collection<StarWarsRobot> c3pO = StarWarsRobot.getC3PO();
			  int random = C3PO_LOWERLIMIT + rnd.nextInt(C3PO_UPPERLIMIT - C3PO_LOWERLIMIT + 1 - c3pO.size());
   			for(StarWarsRobot x : c3pO)
   			{
				   int ex = x.getId();
				    if (random < ex) {
        		    break;
      			  }
      			  random++;
    			}
				     
			   }
       		
			 
			
			
			return null;
		}
		
		public StarWarsRobot makeRobot() {
			if(type == RobotType.C3PO)
				return new C3PO(this);
			else
				return new R2D2(this);
		
		}
		

	}
	
	protected Enum getRobotType() {
		return this.type;
	}
	
	protected static Collection<StarWarsRobot> getC3PO(){
		return robots.values().stream().filter(
				robot -> robot.getRobotType() == RobotType.C3PO ).collect(Collectors.toList());
	}
	protected static Collection<StarWarsRobot> getR2D2(){
		return robots.values().stream().filter(
			robot -> RobotType.R2D2 == robot.getRobotType()).collect(Collectors.toList());
	}
}
