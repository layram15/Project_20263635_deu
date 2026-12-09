package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class rent {
	
	private int rent_id;//렌트번호
	private int rent_uid;//렌트 회원 식별자
	private List<String> isbn_list;//렌트 도서 식별자 모음
	
	private LocalDate rent_date;//렌트일
	private LocalDate due_date;//반납일
	private boolean is_return = false;//반납여부
	private LocalDate rent_return_date;//반납된 날짜
	
	public rent() {
		// TODO Auto-generated constructor stub
		isbn_list = new ArrayList<String>();
	}

	public int getRent_id() {
		return rent_id;
	}

	public int getRent_uid() {
		return rent_uid;
	}

	public List<String> getIsbn_list() {
		return isbn_list;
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
	
	public boolean isOverDue()//연체인가?
	{
		return false;//이후에 연체 연산식 적용
	}
	
}
