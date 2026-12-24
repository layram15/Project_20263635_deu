package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class rent {
	
	private int rent_id;
	private int rent_uid;
	private String rent_isbn;
	
	private LocalDate rent_date;
	private LocalDate due_date;
	private boolean is_return;
	private LocalDate rent_return_date;
	
	public rent(int p_rent_id, int p_uid, String p_isbn,
            LocalDate p_rentDate, LocalDate p_dueDate,
            boolean p_is_return, LocalDate p_returnDate)
	{
	
	    rent_id = p_rent_id;
	    rent_uid = p_uid;
	    rent_isbn = p_isbn;
	
	    rent_date = p_rentDate;
	    due_date = p_dueDate;
	    is_return = p_is_return;
	    rent_return_date = p_returnDate;
	}
	

	public int getRent_id() {
		return rent_id;
	}

	public int getRent_uid() {
		return rent_uid;
	}

	public String getRentIsbn()
	{
		return rent_isbn;
	}

	public LocalDate getRent_date() {
		return rent_date;
	}

	public LocalDate getDue_date() {
		return due_date;
	}

	public boolean is_return() {
		return is_return;
	}
	
	public void setReturn(boolean b)
	{
		is_return = b;
	}

	public LocalDate getRent_return_date() {
		return rent_return_date;
	}
	
	public void setRent_return_date(LocalDate date)
	{
		rent_return_date = date;
	}
	
	public boolean isOverDue()
	{
	    if(is_return)
	    {
	        return false;
	    }

	    return LocalDate.now().isAfter(due_date);
	}
	
}
