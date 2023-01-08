package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotIdOutOfBoundsException;
import robot.Android.RobotFactory;

class AndroidTest {

	@Test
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

	@Test
	void No_more_available_serial_numbers_should_lead_to_a_RobotIdOutOfBoundsException() {
		assertThrows(RobotIdOutOfBoundsException.class, () -> Should_throw_exception());
	}

	
	void Should_throw_exception() throws RobotIdOutOfBoundsException {
		for (int i = 0; i < 10001; i++) {
			RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
			rf = rf.identity(rf.getType());
			rf.makeRobot();
		}
	}

}
