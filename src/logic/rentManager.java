package logic;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.book;
import model.rent;
import model.user;

public class rentManager {
	
	private DBconnectorManager dm;
	private bookManager bm;
	private userManager um;
	private List<rent> rents;
	
	public rentManager(DBconnectorManager p_dm, bookManager p_bm, userManager p_um) {
		
		rents = new ArrayList<rent>();
		dm = p_dm;
		bm = p_bm;
		um = p_um;
		
	}
	
	public boolean rentReturn(rent r)
	{
		int uid = r.getRent_uid();
		user u = um.getUser(uid);
		String isbn = r.getRentIsbn();
		book b = bm.getBook(isbn);
		
		if(u == null || b == null)
		{
			return false;
		}
		
	    String SQL = "UPDATE rent SET is_returned = ?, rent_return_date = ? "
	               + "WHERE rent_id = ? AND is_returned = ?";
	    
	    int result = dm.updateDATA(SQL, true, LocalDate.now(), r.getRent_id(), false);
	    
	    if(result != 1)
	    {
	        return false;
	    }
	    
	    r.setReturn(true);
	    r.setRent_return_date(LocalDate.now());
	    
	    b.rentReturn(true);

	    u.rentReturn(true);

	    return true;
		
	}
	
	public void loadRent()
	{
	    String SQL = "SELECT * FROM rent";

	    ResultSet rs = dm.exeQuery(SQL);

	    if(rs == null)
	        return;

	    try
	    {
	        while(rs.next())
	        {
	            rent r = new rent(
	                rs.getInt("rent_id"),
	                rs.getInt("rent_user_ID"),
	                rs.getString("rent_book_ISBN"),
	                toLocalDate(rs.getDate("rent_date")),
	                toLocalDate(rs.getDate("due_date")),
	                rs.getBoolean("is_returned"),
	                toLocalDate(rs.getDate("rent_return_date"))
	            );
	            if(!r.is_return())
	            {
		            
		            int uid = r.getRent_uid();
		            String isbn = r.getRentIsbn();
		            user u = um.getUser(uid);
		            u.setRent(r);
		            System.out.println(u.isRent());
		            book b = bm.getBook(isbn);
		            b.setRent(r);
		            System.out.println("도서 대여 상태: " + b.isRent());
		            System.out.println("도서 ISBN: " + b.getIsbn());
	            }

	            rents.add(r);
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
	
	
	public boolean addRent(book b, user u)
	{
	    if(checkRent(b.getIsbn()))
	    {
	        return false;
	    }
	    
	    LocalDate rentDate = LocalDate.now();
	    LocalDate dueDate = rentDate.plusMonths(1);
	    
	    String SQL = "INSERT INTO rent "
	            + "(rent_book_ISBN, rent_user_ID, rent_date, due_date, is_returned) "
	            + "VALUES (?, ?, ?, ?, false)";

	    Object[] param = {
	        b.getIsbn(),
	        u.getId(),
	        java.sql.Date.valueOf(rentDate),
	        java.sql.Date.valueOf(dueDate)
	    };
	    
	    int result = dm.insertDATA(SQL, param);
	    
	    if(result != 1)
	    {
	    	return false;
	    }
	    
    	SQL = "SELECT rent_id FROM rent WHERE rent_user_ID = ? AND is_returned = false";
    	
    	ResultSet rs = dm.selectDATA(SQL, u.getId());

    	try
    	{
    		if(!rs.next())
    		{
    		    return false;
    		}
	        rent r = new rent(
	                rs.getInt(1),
	                u.getId(),
	                b.getIsbn(),
	                rentDate,
	                dueDate,
	                false,
	                null
	            );
	        b.setRent(r);
	        u.setRent(r);
	        rents.add(r);
	        
    	}
    	catch (SQLException e) {
			return false;
		}
    	
    	return true;
	}
	
	
	public rent getRent(int rent_id)
	{
	    for(rent r : rents)
	    {
	        if(r.getRent_id() == rent_id)
	        {
	            return r;
	        }
	    }
	    
	    return null;
	}
	
	public boolean checkRent(String isbn)
	{
	    for(rent r : rents)
	    {
	        if(r.getRentIsbn().equals(isbn) &&
	           !r.is_return())
	        {
	            return true;
	        }
	    }

	    return false;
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
