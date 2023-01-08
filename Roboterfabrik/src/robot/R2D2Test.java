package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;
import robot.Android.RobotFactory;

class R2D2Test {

	@Test
	void Should_throw_exception() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("R2D2");
		rf = rf.identity(rf.getType());
		R2D2 r2d2 = (R2D2) rf.makeRobot();
		
		assertFalse(r2d2.isPowerOn());
		assertThrows(RobotIllegalStateException.class, () -> r2d2.speak(null));
		assertThrows(RobotIllegalStateException.class, () -> r2d2.think(null));
	}
	
	@Test
	void Testing_speak() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("R2D2");
		rf = rf.identity(rf.getType());
		R2D2 r2d2 = (R2D2) rf.makeRobot();
		
		r2d2.triggerPowerSwitch();
		int[] array = new int[3];
		int[] emptyArray = new int[0];
		int[] arrayContaining42 = new int[2];
		array[0] = 1;
		array[1] = 2;
		array[2] = 3;
		arrayContaining42[1] = 42;
		
		assertEquals("1, 2, 3", r2d2.speak(array));
		assertEquals("", r2d2.speak(null));
		assertEquals("", r2d2.speak(emptyArray));
		assertThrows(RobotMagicValueException.class, () -> r2d2.speak(arrayContaining42));
		assertTrue(r2d2.getLastException().getRobotName().equals("Test-Robot"));
	}
	
	@Test
	void Testing_think() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("R2D2");
		rf = rf.identity(rf.getType());
		R2D2 r2d2 = (R2D2) rf.makeRobot();
		
		r2d2.triggerPowerSwitch();
		int[] array = new int[3];
		int[] arrayContaining42 = new int[2];
		array[0] = 1;
		array[1] = 2;
		array[2] = 3;
		arrayContaining42[1] = 42;
		
		assertTrue(isSorted(r2d2.think(array)));
		assertThrows(RobotMagicValueException.class, () -> r2d2.think(arrayContaining42));
		assertTrue(r2d2.getLastException().getRobotName().equals("Test-Robot"));
	}
	
	boolean isSorted(int[] array) {
		int x = 0;
		for (int y = 1; y < array.length; y++) {
			if (y < x)
				return false;
			x++;
		}
		return true;
	}

}
