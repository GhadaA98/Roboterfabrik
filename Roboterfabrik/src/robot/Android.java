package robot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import infrastructure.RobotException;
import infrastructure.RobotIdOutOfBoundsException;

public abstract class Android {

	protected static ArrayList<Android> robots = new ArrayList<>();
	protected int id;
	protected boolean state;
	protected RobotType type;
	/**
     * @return returns ID
     */
	public int getId() {
		return id;
	}

	/**
     * Combines the given String List into one String
     * @param List String
     * @return returns String
     */
	private String combine(List<String> input) {
		String test = input.stream().reduce("", (f, n) -> f + n);
		return test;
	}
	/**
     * Builder pattern, used to simplify the creation of an Object
     */
	public static class RobotFactory {
		
		protected final String name;
		protected RobotType type;
		protected int id;

		/**Prevents Magic Numbers to occur
		 */
		private final int R2D2_UPPERLIMIT = 10000;
		private final int R2D2_LOWERLIMIT = 0;
		private final int C3PO_UPPERLIMIT = 20000;
		private final int C3PO_LOWERLIMIT = 10000;
		/**
	     * Constructor used to initialize the required Attribute
	     * @param name
	     */
		public RobotFactory(String name) {
			this.name = name;
		}
		/**
	     * Sets the optional Attribute type.
	     * @param The type of the Android as String
	     * @return returns RobotFactory aka. current Object
	     * @throws RobotIdOutOfBoundsException
	     */
		public RobotFactory setType(String type) throws RobotIdOutOfBoundsException {
			RobotType robotType = RobotType.valueOf(type);
			this.type = robotType;
			checkIfRanOutOfIds(robotType);
			return this;
		}
		/**
	     * returns Object's type
	     * @return Type as a "RobotType"
	     */
		public RobotType getType() {
			return type;
		}
		
		/**
	     * Creates an ID for the given type of Robot
	     * @param The type of the Android
	     * @return returns RobotFactory aka. current Object
	     */
		public RobotFactory identity(RobotType type) {
			int upperLimit;
			int lowerLimit;
			Collection<Integer> serialNumbers;

			if (type == RobotType.R2D2) {
				upperLimit = R2D2_UPPERLIMIT;
				lowerLimit = R2D2_LOWERLIMIT;
				serialNumbers = Android.getR2D2().stream().map(a -> a.getId()).collect(Collectors.toList());
			} else {
				upperLimit = C3PO_UPPERLIMIT;
				lowerLimit = C3PO_LOWERLIMIT;
				serialNumbers = Android.getC3PO().stream().map(a -> a.getId()).collect(Collectors.toList());
			}
			int serialNo = (int) (Math.random() * 10000 + lowerLimit);
			int startingPoint = serialNo;
			while (isAlreadyUsed(serialNo, upperLimit, lowerLimit, serialNumbers) && serialNo < upperLimit) {
				serialNo++;
			}
			if (serialNo >= upperLimit) {
				// a valid (unused) serial number has to be somewhere below the generated random
				// number, as the case of 'no valid numbers left' is checked beforehand in setType()
				serialNo = startingPoint - 1;
				while (isAlreadyUsed(serialNo, upperLimit, lowerLimit, serialNumbers)) {
					serialNo--;
				}
			}
			this.id = serialNo;

			return this;
		}
		/**
	     * Checks if there is no IDs left.
	     * @param The type of the Android
	     * @return Nothing
	     * @throws RobotIdOutOfBoundsException
	     */
		private void checkIfRanOutOfIds(RobotType rt) throws RobotIdOutOfBoundsException {
			Collection<Android> robots;
			if (rt == RobotType.C3PO)
				robots = Android.getC3PO();
			else
				robots = Android.getR2D2();
			if (robots.stream().filter(r -> r != null).count() == 10000)
				throw new RobotIdOutOfBoundsException("We ran out of allowed serial numbers for the type " + type,
						this.name);
		}
		/**
	     * checks whether or not ID is used
	     * @param current ID that should be checked, upperLimit,lowerLimit, serialNumbers
	     * @return if ID is used or not
	     */
		private boolean isAlreadyUsed(int id, int upperLimit, int lowerLimit, Collection<Integer> serialNumbers) {
			for (int i : serialNumbers) {
				if (i == id)
					return true;
			}
			return false;
		}
		/**
	     * creates a robot
	     * @return returns current Robot
	     */
		public Android makeRobot() {
			Android andy;
			if (type == RobotType.C3PO) {
				andy = new C3PO(this);
				robots.add(andy);
				return andy;
			} else {
				andy = new R2D2(this);
				robots.add(andy);
				return andy;
			}

		}

	}
	/**
     * returns Robot type 
     * @return returns Robot type 
     */
	protected RobotType getRobotType() {
		return this.type;
	}
	/**
     * filters only C3PO Robots and returns them in one Collection
     * @return returns a collection of only C3PO Robots
     */
	protected static Collection<Android> getC3PO() {
		return robots.stream().filter(robot -> robot.getRobotType() == RobotType.C3PO).collect(Collectors.toList());
	}
	/**
     * filters only R2D2 Robots and returns them in one Collection
     * @return returns a collection of only R2D2 Robots
     * 
     */
	protected static Collection<Android> getR2D2() {
		return robots.stream().filter(robot -> RobotType.R2D2 == robot.getRobotType()).collect(Collectors.toList());
	}
	/**
     * clears the ArrayList
     * @return returns nothing
     */
	public static void clearRobotData() {
		robots = new ArrayList<>();
	}
}
