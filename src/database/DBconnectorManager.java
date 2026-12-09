package database;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.JOptionPane;

public class DBconnectorManager {
	
	private Connection conn;
	private Statement st;
	private Vector<String> DBinfo = new Vector<String>();//파일 내용 저장
	
	public DBconnectorManager(String file_name)
	{
		try
		{
			BufferedReader br = new BufferedReader(new FileReader(file_name));
			
			String str;
			while((str 	= br.readLine()) != null)
			{
				DBinfo.add(str);
			}
			JOptionPane.showMessageDialog(null, "정상적으로 파일을 찾음", " 파일 불러오기", JOptionPane.PLAIN_MESSAGE);
			
			System.out.println("파일 로드 성공");
			br.close();
		}
		catch(IOException e)
		{
			JOptionPane.showMessageDialog(null, file_name + "파일을 찾을 수 없음", " 파일을 찾을 수 없음", JOptionPane.ERROR_MESSAGE);
			System.exit(1);
		}
		
	}
	
	/**
	 * method:connectJDBC()
	 * 1:success
	 * -1:SQL_exc
	 * 0:classNotFound
	 * @return
	 */
	public int connectJDBC() //throws SQLException, ClassNotFoundException//연결시도. 에러발생시 호출쪽으로 넘김
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://" + DBinfo.elementAt(0) + ":" + DBinfo.elementAt(1) + 
					"/" + DBinfo.elementAt(2), DBinfo.elementAt(2), DBinfo.elementAt(3));//순서대로 서버주소, 포트, DB랑 유저이름, 비밀번호
			
			st = conn.createStatement();
			return 1;
		}
		catch (SQLException e) {//sql에러는 -1
			// TODO: handle exception
			return -1;
		}
		catch (ClassNotFoundException e) {//클래스 못찾으면 0
			// TODO: handle exception
			return 0;
		}
	}
	
	public ResultSet exeQuery(String SQL)
	{
	    ResultSet rs = null;

	    try {
	        rs = st.executeQuery(SQL);
	    } 
	    catch (SQLException e) {
	        //JOptionPane.showMessageDialog(null, "입력하신 데이터를 다시한번 확인해주세요", "문법 오류", JOptionPane.ERROR_MESSAGE);
	        return null;
	    }

	    return rs;
	}
	
	/**
	 * method:insertDATA()
	 * -1:SQL_exc
	 * 0:notInsert
	 * 1~:insertCount
	 * @param SQL
	 * @param data
	 * @return
	 */
	public int insertDATA(String SQL,Object... data)//...은 여럿의 매개변수를 가질수있다
	{
		int result = 0;
	    try {
	    	
	        PreparedStatement psmt = conn.prepareStatement(SQL);//값 나중에 정하는거

	        for (int i = 0; i < data.length; i++) {
	            psmt.setObject(i + 1, data[i]);//?값을 순서대로 채움
	            //psmt의 인덱스는 1부터
	        }

	        result = psmt.executeUpdate();
	        psmt.close();
	        System.out.println(SQL);
	    }
	    catch (SQLException e) {
	    	return -1;//변경 없음은 0 리턴, 이상있음은 -1 리턴
	    }

	    return result;
	}
	
	/**
	 * method:updateDATA()
	 * -1:SQL_exc
	 * @param SQL
	 * @param data
	 * @return
	 */
	public int updateDATA(String SQL, Object... data)//업데이트 psmt 버전
	{
		int result = 0;
	    try {

	        PreparedStatement psmt = conn.prepareStatement(SQL);

	        for (int i = 0; i < data.length; i++) {
	            psmt.setObject(i + 1, data[i]);
	        }

	        result = psmt.executeUpdate();
	        psmt.close();

	        System.out.println(SQL);
	    }
	    catch (SQLException e) {
	        return -1;
	        //JOptionPane.showMessageDialog(null, "입력하신 데이터를 다시한번 확인해주세요", "문법 오류", JOptionPane.ERROR_MESSAGE);
	    }

	    return result;
	}
	
	/**
	 * method:deleteRow()
	 * -1:SQL_exc
	 * @param SQL
	 * @param id
	 * @return
	 */
	public int deleteRow(String SQL, String id)
	{
		int result = 0;
		try
		{
			PreparedStatement psmt = conn.prepareStatement(SQL);
			
			psmt.setString(1, id);
			
			result = psmt.executeUpdate();
			psmt.close();
		}
	    catch (SQLException e) {
	        //e.printStackTrace();
	    	return -1;
	    }
		return result;
	}
	
}
