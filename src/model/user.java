package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class user {

	private int id;
	private String name;
	private LocalDate birth;
	private String phone;
	private String sex;
	private String email;
	private String image;
	private LocalDate regist;
	private LocalDate withdrawal;
	private boolean isRent;
	private rent cur_rent;
	

	public user(int p_id, String p_name, LocalDate p_birth, String p_phone, String p_sex, String p_email,
			String p_image, LocalDate p_regist) {
		
		id = p_id;
		name = p_name;
		birth = p_birth;
		phone = p_phone;
		sex = p_sex;
		email = p_email;
		image = p_image;
		regist = p_regist;
		isRent = false;
	}
	
	public rent getRent()
	{
		return cur_rent;
	}
	
	public void setRent(rent p_rent)
	{
		cur_rent = p_rent;
		isRent = true;
	}
	
	public void rentReturn(boolean b)
	{
		if(b)
		{
			isRent = false;
		}
	}
	
	public boolean isRent()
	{
		return isRent;
	}

	public int getId() {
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
	

	public void setName(String name) {
		this.name = name;
	}

	public void setBirth(LocalDate birth) {
		this.birth = birth;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public void setWithdrawal(LocalDate withdrawal) {
		this.withdrawal = withdrawal;
	}
	
	
	
	
}
