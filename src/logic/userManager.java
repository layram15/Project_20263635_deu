package logic;

import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.user;

public class userManager {
	
	private DBconnectorManager dm;
	private List<user> users;
	
	public userManager(DBconnectorManager p_dm) {
		// TODO Auto-generated constructor stub
		users = new ArrayList<user>();
		dm = p_dm;
	}
	
	public List<user> searchuser(int catergory, String str)
	{
		//검색로직
		return null;//검색 결과 리턴
	}
	
	public void addUser()
	{
		
	}
	
	public void checkuser()
	{
		
	}

}
