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
	
	public boolean integrityUser()//정보 파라미터
	{
		return true;
	}
	
	public List<user> searchuser(int catergory, String str)
	{
		//검색로직
		return null;//검색 결과 리턴
	}
	
	public void addUser()
	{
		
	}
	
	public boolean existUser(int uid)
	{
		return true;
	}
	
	
	public user getUser(int uid)
	{
		return null;
	}
	
	public void outUser(int uid)
	{
		
	}
	
	public void updateUser(int uid)
	{
		
	}
	
	public boolean verifyUser(int uid, String name, String Phone_num)
	{
		return true;
	}

}
