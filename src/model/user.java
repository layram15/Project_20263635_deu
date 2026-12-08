package model;

import java.sql.Date;
import java.time.LocalDate;

public class user {

	private String id;
	private String name;
	private LocalDate birth;
	private String phone;
	private String sex;
	private String email;
	private String image;
	private LocalDate regist;
	private LocalDate withdrawal;
	private int cur_rent_count = 0;
	
	public user() {
		// TODO Auto-generated constructor stub
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public LocalDate getBirth() {
		return birth;
	}

	public String getPhone() {
		return phone;
	}

	public String getSex() {
		return sex;
	}

	public String getEmail() {
		return email;
	}

	public String getImage() {
		return image;
	}

	public LocalDate getRegist() {
		return regist;
	}

	public LocalDate getWithdrawal() {
		return withdrawal;
	}

	public int getCur_rent_count() {
		return cur_rent_count;
	}
	
	
}
