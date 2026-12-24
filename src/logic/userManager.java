package logic;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.user;

public class userManager {
	
	private DBconnectorManager dm;
	private List<user> users;
	
	public userManager(DBconnectorManager p_dm) {
		users = new ArrayList<user>();
		dm = p_dm;

	}
	
	public List<user> searchUser(String category, String str)
	{
	    List<user> result = new ArrayList<user>();

	    ResultSet rs;
	    String SQL;

	    if(str == null || str.isBlank())
	    {
	        SQL = "SELECT * FROM user WHERE user_withdrawal IS NULL";
	        rs = dm.exeQuery(SQL);
	    }
	    else
	    {
	        SQL = "SELECT * FROM user WHERE user_withdrawal IS NULL AND ";

	        switch(category)
	        {
	            case "이름":
	                SQL += "user_name LIKE ?";
	                break;

	            case "전화번호":
	                SQL += "user_phone_number LIKE ?";
	                break;

	            case "회원번호":
	                SQL += "CAST(user_ID AS CHAR) LIKE ?";
	                break;

	            default:
	                return result;
	        }

	        rs = dm.selectDATA(SQL, "%" + str + "%");
	    }

	    if(rs == null)
	    {
	        return null;
	    }

	    try
	    {
	        while(rs.next())
	        {
	        	int uid = rs.getInt("user_ID");

	        	user u = getUser(uid);

	        	if(u != null)
	        	{
	        	    result.add(u);
	        	}

	           
	        }

	        rs.close();
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	        return null;
	    }

	    return result;
	}
	
	private user createModel(Object[] data)
	{
	    return new user(
	            0,
	            (String) data[0],
	            LocalDate.parse((String) data[1]),
	            (String) data[3],
	            (String) data[2],
	            (String) data[4],
	            nullIfEmpty(data[5]),
	            LocalDate.now()
	        );
	}
	
	private String nullIfEmpty(Object data)
	{
	    if(data == null || data.toString().trim().isEmpty())
	        return null;

	    return data.toString().trim();
	}
	
	public boolean addUser(Object[] data)
	{
		user u = createModel(data);
		
		String SQL = "INSERT INTO user (user_name, user_birth, user_phone_number, user_sex, user_email, user_image, user_registered) "
		           + "VALUES (?, ?, ?, ?, ?, ?, ?)";

		Object[] modelData = new Object[7];

		modelData[0] = u.getName();
		modelData[1] = Date.valueOf(u.getBirth());
		modelData[2] = u.getPhone();
		modelData[3] = u.getSex();
		modelData[4] = u.getEmail();
		modelData[5] = u.getImage();
		modelData[6] = Date.valueOf(u.getRegist());

		if(dm.insertDATA(SQL, modelData) == 1)
		{
		    users.add(u);
		    return true;
		}
		else
		{
		    return false;
		}
	}
	
	public boolean existUser(int id, String phone, String email)
	{
	    String SQL = "SELECT COUNT(*) FROM user "
	               + "WHERE user_ID != ? "
	               + "AND user_withdrawal IS NULL "
	               + "AND (user_phone_number = ? OR user_email = ?)";

	    ResultSet rs = dm.selectDATA(SQL, phone, email, id);

	    try
	    {
	        if(rs.next() && rs.getInt(1) > 0)
	            return true;
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	
	
	public user getUser(int uid)
	{
		for(user u : users)
		{
			if(u.getId() == uid)
			{
				return u;
			}
		}
		
		return null;
	}
	

	
	public boolean outUser(user u)
	{
	    if(u.getWithdrawal() != null)
	    {
	        return false;
	    }
	    
	    LocalDate now = LocalDate.now();

	    String SQL = "UPDATE user SET user_withdrawal = ? WHERE user_ID = ?";
	    
	    int result = dm.updateDATA(SQL, now, u.getId());

	    if(result <= 0)
	    {
	        return false;
	    }

	    u.setWithdrawal(now);

	    return true;
	}
	
	public int updateUser(Object[] data)
	{
	    String SQL = "UPDATE user SET "
	            + "user_name = ?, "
	            + "user_birth = ?, "
	            + "user_phone_number = ?, "
	            + "user_sex = ?, "
	            + "user_email = ?, "
	            + "user_image = ? "
	            + "WHERE user_ID = ?";

	    Object[] param = {
	        data[1],
	        data[2],
	        data[3],
	        data[4],
	        nullIfEmpty(data[5]),
	        nullIfEmpty(data[6]),
	        data[0]
	    };

	    return dm.updateDATA(SQL, param);
	}
	
	public boolean verifyUser(int uid, String name, String phone)
	{
	    for(user u : users)
	    {
	        if(u.getId() == uid &&
	           u.getName().equals(name) &&
	           u.getPhone().equals(phone))
	        {
	            return true;
	        }
	    }

	    return false;
	}
	
	public void loadUser()
	{
	    String SQL = "SELECT * FROM user";

	    ResultSet rs = dm.exeQuery(SQL);

	    if(rs == null)
	        return;

	    try
	    {
	        while(rs.next())
	        {
	            user u = new user(
	                rs.getInt("user_id"),
	                rs.getString("user_name"),
	                toLocalDate(rs.getDate("user_birth")),
	                rs.getString("user_phone_number"),
	                rs.getString("user_sex"),
	                rs.getString("user_email"),
	                rs.getString("user_image"),
	                toLocalDate(rs.getDate("user_registered"))
	            );

	            u.setWithdrawal(
	                toLocalDate(rs.getDate("user_withdrawal"))
	            );

	            users.add(u);
	        }

	        rs.close();
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	    }
	}
	
	private LocalDate toLocalDate(java.sql.Date date)
	{
	    if(date == null)
	        return null;

	    return date.toLocalDate();
	}

}
