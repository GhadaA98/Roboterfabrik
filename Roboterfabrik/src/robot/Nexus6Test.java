package robot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import infrastructure.RobotIllegalStateException;

class Nexus6Test {

	@Test
	void There_is_only_one_instance() {
		assertSame(Nexus6.getInstance(), Nexus6.getInstance());
	}
	
	@Test
	void Blackbox_should_be_null_before_any_exception_was_thrown() {
		assertEquals(null, Nexus6.getInstance().getLastException());
	}
	
	@Test
	void These_Methods_Should_Throw_Exceptions() {
		RobotIllegalStateException rise = assertThrows(RobotIllegalStateException.class, () -> Nexus6.getInstance().speak(null));
		assertEquals("Robot defect", rise.getMessage());
		assertEquals(rise, Nexus6.getInstance().getLastException());
		
		rise = assertThrows(RobotIllegalStateException.class, () -> Nexus6.getInstance().think(null));
		assertEquals("Robot defect", rise.getMessage());
		assertEquals(rise, Nexus6.getInstance().getLastException());
	}
	
}
