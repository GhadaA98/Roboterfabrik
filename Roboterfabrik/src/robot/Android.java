package robot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
import java.util.stream.Collectors;

import infrastructure.RobotIdOutOfBoundsException;

public class Android {

	protected static ArrayList<Android> robots = new ArrayList<>();
	protected int id;
	protected boolean state = false;
	protected RobotType type;

	// C3PO robot = new
	// StarWarsRobot.RobotFactory("test").setType("C3PO").makeRobot();
	// Enum Modell
	public int getId() {
		return id;
	}

	protected Android() {

	}

	private String combine(List<String> input) {

		String test = input.stream().reduce("", (f, n) -> f + n);
		return test;

	}

	public static class RobotFactory {
		protected final String name;
		protected RobotType type;
		protected int id;

		// No Magic Numbers
		private final int R2D2_UPPERLIMIT = 10000;
		private final int R2D2_LOWERLIMIT = 0;
		private final int C3PO_UPPERLIMIT = 20000;
		private final int C3PO_LOWERLIMIT = 10000;

		public RobotFactory(String name) {
			this.name = name;

		}

		public RobotFactory setType(String type) throws RobotIdOutOfBoundsException {
			RobotType robotType = RobotType.valueOf(type);
			this.type = robotType;
			checkIfRanOutOfIds(robotType);
			return this;
		}

		public RobotType getType() {
			return type;
		}

		public RobotFactory identity(RobotType type) {

//			if (type == RobotType.R2D2) {
//				Random rnd = new Random();
//				int serialNumber = (int) (Math.random() * R2D2_UPPERLIMIT) + R2D2_LOWERLIMIT;
//				Collection<Android> r2d2 = Android.getR2D2();
//				int random = R2D2_LOWERLIMIT + rnd.nextInt(R2D2_UPPERLIMIT - R2D2_LOWERLIMIT + 1 - r2d2.size());
//				for (Android x : r2d2) {
//					int ex = x.getId();
//					if (random < ex) {
//						break;
//					}
//					random++;
//				}
//
//			} else {
//				Random rnd = new Random();
//				int serialNumber = (int) (Math.random() * C3PO_UPPERLIMIT) + C3PO_LOWERLIMIT;
//				Collection<Android> c3pO = Android.getC3PO();
//				int random = C3PO_LOWERLIMIT + rnd.nextInt(C3PO_UPPERLIMIT - C3PO_LOWERLIMIT + 1 - c3pO.size());
//				for (Android x : c3pO) {
//					int ex = x.getId();
//					if (random < ex) {
//						break;
//					}
//					random++;
//				}
//
//			}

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
				// a valid (unused) serial number has to be somewhere below the received random number
				serialNo = startingPoint - 1;
				while (isAlreadyUsed(serialNo, upperLimit, lowerLimit, serialNumbers)) {
					serialNo--;
				}
			}
			this.id = serialNo;
			
			return this;
		}
		
		private void checkIfRanOutOfIds(RobotType rt) throws RobotIdOutOfBoundsException {
			Collection<Android> robots;
			if (rt == RobotType.C3PO)
				robots = Android.getC3PO();
			else
				robots = Android.getR2D2();
			if (robots.stream().filter(r -> r != null).count() == 10000)
				throw new RobotIdOutOfBoundsException("We ran out of allowed serial numbers for the type " + type, this.name);
		}

		private boolean isAlreadyUsed(int id, int upperLimit, int lowerLimit, Collection<Integer> serialNumbers) {
			for (int i : serialNumbers) {
				if (i == id)
					return true;
			}
			return false;
		}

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

	protected RobotType getRobotType() {
		return this.type;
	}

	protected static Collection<Android> getC3PO() {
		return robots.stream().filter(robot -> robot.getRobotType() == RobotType.C3PO)
				.collect(Collectors.toList());
	}

	protected static Collection<Android> getR2D2() {
		return robots.stream().filter(robot -> RobotType.R2D2 == robot.getRobotType())
				.collect(Collectors.toList());
	}
}
