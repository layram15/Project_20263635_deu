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
	private Vector<String> DBinfo = new Vector<String>();
	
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
	public int connectJDBC() 
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://" + DBinfo.elementAt(0) + ":" + DBinfo.elementAt(1) + 
					"/" + DBinfo.elementAt(2), DBinfo.elementAt(2), DBinfo.elementAt(3));
			
			st = conn.createStatement();
			return 1;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return -1;
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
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
	public int insertDATA(String SQL,Object... data)
	{
		int result = 0;
	    try {
	    	
	        PreparedStatement psmt = conn.prepareStatement(SQL);
	        System.out.println(SQL);
	        for (int i = 0; i < data.length; i++) {
	            psmt.setObject(i + 1, data[i]);
	        }

	        result = psmt.executeUpdate();
	        psmt.close();
	        
	    }
	    catch (SQLException e) {
	    	e.printStackTrace();
	    	return -1;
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
	public int updateDATA(String SQL, Object... data)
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
	    	e.printStackTrace();
	        return -1;
	        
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
	public int deleteRow(String SQL, Object... data)
	{
		return updateDATA(SQL, data);
	}
	
	public ResultSet selectDATA(String SQL, Object... data)
	{
	    try
	    {
	        PreparedStatement psmt = conn.prepareStatement(SQL);

	        for(int i = 0; i < data.length; i++)
	        {
	            psmt.setObject(i + 1, data[i]);
	            System.out.println("DB 전달값: [" + data[i] + "]");
	        }

	        ResultSet rs = psmt.executeQuery();

	        return rs;
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	        return null;
	    }
	}
	
}
