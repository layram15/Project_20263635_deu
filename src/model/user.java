package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class user {

	private int id;//식별자
	private String name;//이름
	private LocalDate birth;//생일
	private String phone;//전화번호
	private String sex;//성별, 필수아님
	private String email;//이메일
	private String image;//사진, 필수아님
	private LocalDate regist;//등록일
	private LocalDate withdrawal;//탈퇴일
	private int cur_rent_stat;//현재 대여 상태 0: 대여가능 1: 대여중 2:연체
	private List<rent> cur_rents;//현재 렌트 리스트//렌트 객체가 아닌 식별자로 교체 검토
	

	public user(int p_id, String p_name, LocalDate p_birth, String p_phone, String p_sex, String p_email,
			String p_image, LocalDate p_regist) {
		// TODO Auto-generated constructor stub
		cur_rents = new ArrayList<rent>();
		id = p_id;
		name = p_name;
		birth = p_birth;
		phone = p_phone;
		sex = p_sex;
		email = p_email;
		image = p_image;
		regist = p_regist;
		cur_rent_stat = 0;
	}
	
	public void setRent(rent p_rent)
	{
		if(cur_rents.size() >= 3)
		{
			
		}
		cur_rents.add(p_rent);
		cur_rent_stat = 1;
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
	
	public List<rent> getCur_rents() {
		return cur_rents;
	}

	public int getCur_rent_stat() {
		return cur_rent_stat;
	}
	
}
