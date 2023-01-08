package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotException;
import infrastructure.RobotIdOutOfBoundsException;
import infrastructure.RobotIllegalStateException;
import infrastructure.RobotMagicValueException;
import robot.Android.RobotFactory;

class C3POTest {
	
	@Test
	void Should_throw_exception() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
		rf = rf.identity(rf.getType());
		C3PO c3po = (C3PO) rf.makeRobot();
		
		assertFalse(c3po.isPowerOn());
		assertThrows(RobotIllegalStateException.class, () -> c3po.speak(null));
		assertThrows(RobotIllegalStateException.class, () -> c3po.think(null));
	}
	
	@Test
	void Testing_speak() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
		rf = rf.identity(rf.getType());
		C3PO c3po = (C3PO) rf.makeRobot();
		
		c3po.triggerPowerSwitch();
		int[] array = new int[3];
		int[] emptyArray = new int[0];
		int[] arrayContaining42 = new int[2];
		array[0] = 1;
		array[1] = 2;
		array[2] = 3;
		arrayContaining42[1] = 42;
		
		assertEquals("1; 2; 3", c3po.speak(array));
		assertEquals("", c3po.speak(null));
		assertEquals("", c3po.speak(emptyArray));
		assertThrows(RobotMagicValueException.class, () -> c3po.speak(arrayContaining42));
		assertTrue(c3po.getLastException().getRobotName().equals("Test-Robot"));
	}
	
	@Test
	void Testing_think() throws RobotException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
		rf = rf.identity(rf.getType());
		C3PO c3po = (C3PO) rf.makeRobot();
		
		c3po.triggerPowerSwitch();
		int[] array = new int[3];
		int[] arrayContaining42 = new int[2];
		array[0] = 1;
		array[1] = 2;
		array[2] = 3;
		arrayContaining42[1] = 42;
		
		assertTrue(isSorted(c3po.think(array)));
		assertThrows(RobotMagicValueException.class, () -> c3po.think(arrayContaining42));
		assertTrue(c3po.getLastException().getRobotName().equals("Test-Robot"));
	}
	
	boolean isSorted(int[] array) {
		int x = 0;
		for (int y = 1; y < array.length; y++) {
			if (x > y)
				return false;
			x++;
		}
		return true;
	}

}
