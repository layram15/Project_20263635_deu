package model;

import java.time.LocalDate;
import java.util.List;

public class rent {
	
	private int rent_id;
	private user rent_user;
	private List<book> book;
	private LocalDate rent_date;
	private LocalDate due_date;
	private boolean is_return = false;
	private LocalDate rent_return_date;
	
	public rent() {
		// TODO Auto-generated constructor stub
	}

	public int getRent_id() {
		return rent_id;
	}

	public user getRent_user() {
		return rent_user;
	}

	public List<book> getBook() {
		return book;
	}

	public LocalDate getRent_date() {
		return rent_date;
	}

	public LocalDate getDue_date() {
		return due_date;
	}

	public boolean isIs_return() {
		return is_return;
	}

	public LocalDate getRent_return_date() {
		return rent_return_date;
	}
	
}
