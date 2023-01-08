package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotIdOutOfBoundsException;
import robot.Android.RobotFactory;

class AndroidTest {
	
	@Test
	void Testing_getters() throws RobotIdOutOfBoundsException {
		Android.clearRobotData();
		
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
		rf = rf.identity(rf.getType());
		C3PO c3po = (C3PO) rf.makeRobot();
		RobotFactory rf2 = new Android.RobotFactory("Test-Robot").setType("R2D2");
		rf2 = rf2.identity(rf2.getType());
		R2D2 r2d2 = (R2D2) rf2.makeRobot();
		
		assertSame(RobotType.C3PO, c3po.getRobotType());
		assertEquals(Android.getC3PO().iterator().next(), c3po);
		assertEquals(1, Android.getC3PO().size());
		assertEquals(Android.getR2D2().iterator().next(), r2d2);
		assertEquals(1, Android.getR2D2().size());
		
		Android.clearRobotData();
	}

	@Test // for inner static class RobotFactory
	void Ids_should_be_between_these_values() throws RobotIdOutOfBoundsException {
		for (int i = 0; i < 10000; i++) {
			RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
			rf = rf.identity(rf.getType());
			C3PO c3po = (C3PO) rf.makeRobot();
			int id = c3po.getId();
			assertTrue(id > 9999 && id < 20000);
		}
		
		for (int i = 0; i < 10000; i++) {
			RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("R2D2");
			rf = rf.identity(rf.getType());
			R2D2 r2d2 = (R2D2) rf.makeRobot();
			int id = r2d2.getId();
			assertTrue(id >= 0 && id < 10000);
		}
	}

	@Test // for inner static class RobotFactory
	void No_more_available_serial_numbers_should_lead_to_a_RobotIdOutOfBoundsException() {
		assertThrows(RobotIdOutOfBoundsException.class, () -> Should_throw_exception());
	}

	// for inner static class RobotFactory
	void Should_throw_exception() throws RobotIdOutOfBoundsException {
		for (int i = 0; i < 1; i++) {
			RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
			rf = rf.identity(rf.getType());
			rf.makeRobot();
		}
	}

}
