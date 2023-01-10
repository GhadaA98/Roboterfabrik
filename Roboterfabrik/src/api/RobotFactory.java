package api;

import java.util.Scanner;

import infrastructure.RobotException;
import infrastructure.RobotIdOutOfBoundsException;
import robot.Android;
import robot.RobotType;

public class RobotFactory {

	private RobotFactory bs;
	Scanner sc = new Scanner(System.in);
	/**
     * initiates the UI and calls the main Menu method
     * @param Object of the UI
     */
	public RobotFactory(RobotFactory bs) {
		this.bs = bs;
		mainMenu();
	}
	/**
     * User Interface that user interacts with
     */
	private void mainMenu() {
		System.out.println("Welcome to the Android Robot factory");

		while (true) {
			System.out.println();
			System.out.println("--------");
			System.out.println("Main menu");
			System.out.println("1 -> Create an Android");

			System.out.println();

			System.out.print("> ");
			int input = Integer.parseInt(sc.nextLine());
			System.out.println();

			try {
				switch (input) {
				case 1:
					addRobot();
					break;

				}

			} catch (Exception e) {
				System.err.println(e.getLocalizedMessage());
			}
			System.out.println();
		}

	} // main menu
	/**
     * Creates a robot.
     */
	public void addRobot() {

		System.out.println("What would you like to name the robot, sir? ");
		String robotName = sc.nextLine();
		System.out.println("What would you like the type of the robot to be, sir? ");
		String robotType = sc.nextLine();

		try {
			Android swb = new Android.RobotFactory(robotName).setType(robotType).identity(RobotType.findValues(robotType)).makeRobot();
		} catch (RobotIdOutOfBoundsException e) {
			System.err.println("Your robot " + e.getRobotName() + " could not be made: " + e.getMessage());
		}
	}

}
