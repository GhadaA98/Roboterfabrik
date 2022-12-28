package Robot;

public enum RobotType {
	R2D2 , C3PO;
	
	public static RobotType findValues(String robotName){
    for(RobotType v : values()){
        if( v.R2D2.equals(robotName)){
            return v;
        }
    }
    return C3PO;
}
	
}	




