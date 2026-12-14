package a_main;

import database.DBconnectorManager;
import logic.bookManager;
import logic.rentManager;
import logic.userManager;
import ui.home_ui;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DBconnectorManager dm = new DBconnectorManager("dbms.txt");
		
		bookManager bm = new bookManager(dm);
		userManager um = new userManager(dm);
		rentManager rm = new rentManager(dm, bm, um);
		
		home_ui HOME = new home_ui(bm, um, rm);
	}

}
