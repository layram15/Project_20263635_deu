package logic;

import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.rent;

public class rentManager {
	
	private DBconnectorManager dm;
	private bookManager bm;
	private userManager um;
	private List<rent> rents;
	
	public rentManager(DBconnectorManager p_dm, bookManager p_bm, userManager p_um) {
		// TODO Auto-generated constructor stub
		rents = new ArrayList<rent>();
		dm = p_dm;
		bm = p_bm;
		um = p_um;
	}
	
	public List<rent> searchUserRent(int p_id, String p_name, String p_Pnum)
	{
		//검색로직
		return null;//검색 결과 리턴
	}
	
	public void addRent()//대여
	{
		
	}
	
	public void rentReturn(int rent_id)//반납
	{
		
	}
	
	public rent getRent(int rent_id)
	{
		return null;
	}
	
	public boolean checkRent(String isbn)//대여 가능 여부
	{
		return true;
		//return false;
	}
	
	public bookManager getBM()
	{
		return bm;
	}
	
	public userManager getUM()
	{
		return um;
	}
	
	
	

}
