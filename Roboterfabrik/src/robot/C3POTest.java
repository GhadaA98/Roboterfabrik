package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotIdOutOfBoundsException;
import robot.Android.RobotFactory;

class C3POTest {
	
	C3PO c3po;
	
	@Test
	void Id_should_be_between_these_values() throws RobotIdOutOfBoundsException {
		RobotFactory rf = new Android.RobotFactory("Test-Robot").setType("C3PO");
		rf = rf.identity(rf.getType());
		c3po = (C3PO) rf.makeRobot();
		int id = c3po.getId();
		System.out.println(id);
		assertEquals(true, (id > 9999 && id < 20000));
	}

}
