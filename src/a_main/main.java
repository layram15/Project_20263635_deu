package a_main;

import javax.swing.JOptionPane;

import database.DBconnectorManager;
import logic.bookManager;
import logic.rentManager;
import logic.userManager;
import ui.home_ui;

public class main {

	public static void main(String[] args) {
		
		
		DBconnectorManager dm = new DBconnectorManager("dbms.txt");
		int stat = dm.connectJDBC();
		if(stat == 1)
		{
			bookManager bm = new bookManager(dm);
			userManager um = new userManager(dm);
			rentManager rm = new rentManager(dm, bm, um);
			
			
			bm.loadBooks();
			um.loadUser();
			rm.loadRent();
			
			home_ui HOME = new home_ui(bm, um, rm);
		}
		else if(stat == 0)
		{
			JOptionPane.showMessageDialog(null, "class를 찾을 수 없음", "ClassNotFound 오류", JOptionPane.ERROR_MESSAGE);
			System.exit(1);
		}
		else
		{
			JOptionPane.showMessageDialog(null, "SQL 오류", "데이터베이스(SQL) 오류", JOptionPane.ERROR_MESSAGE);
			System.exit(1);
		}

		
	}

}
