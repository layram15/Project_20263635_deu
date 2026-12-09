package model;

import java.sql.Date;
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
	private int cur_rent_count = 0;//현재 대여중인 도서 수//필요할까? 렌트 리스트의 길이를 사용하면 대체 가능해 보이는데, 일단 보류
	private List<rent> cur_rents;//현재 렌트 리스트//렌트 객체가 아닌 식별자로 교체 검토
	

	public user() {
		// TODO Auto-generated constructor stub
		cur_rents = new ArrayList<rent>();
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

	public int getCur_rent_count() {
		return cur_rent_count;
	}
	
	public List<rent> getCur_rents() {
		return cur_rents;
	}
	
}
