package logic;

import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.book;

public class bookManager {
	
	private List<book> books;
	private DBconnectorManager dm;
	
	public bookManager(DBconnectorManager p_dm) {
		// TODO Auto-generated constructor stub
		books = new ArrayList<book>();
		dm = p_dm;
	}
	
	public List<book> searchBook(int catergory, String str)//다중검색
	{
		//검색로직
		
		return null;//검색 결과 리턴
	}
	
	public void addBook()//도서 추가(db등록,모델생성)
	{
		
	}
	
	public void disableBook()//도서 비활성화
	{
		
	}
	
	public boolean existBook(String isbn)//중복검사
	{
		return false;//DB조회하기 
	}
	
	public book GetBook(String isbn)//단일 객체 반환용
	{
		//단일 객체 탐색 로직
		return null;//찾은 객체 리턴
	}
	
	public boolean checkBookData()//생성시 데이터 입력 검사
	{
		return true;
	}
	
	public boolean isDisable(String isbn)//비활성화 검사
	{
		return false;
	}
	
	public void updateBook(String isbn)
	{
		
	}
	
	public boolean integrityBook()//입력 전 파라미터
	{
		return true;
	}
	

}
