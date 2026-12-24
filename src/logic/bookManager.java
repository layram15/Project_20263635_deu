package logic;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBconnectorManager;
import model.book;

public class bookManager {
	
	private List<book> books;
	private DBconnectorManager dm;
	
	public bookManager(DBconnectorManager p_dm) {
		books = new ArrayList<book>();
		dm = p_dm;
	}
	
	public List<book> searchBook(String category, String str)
	{
		List<book> result = new ArrayList<book>();
		
		ResultSet rs;
		
		String SQL;
		
	    if(str == null || str.isBlank())
	    {
	    	SQL = "SELECT * FROM book WHERE book_pre = true";
	        
	        rs = dm.exeQuery(SQL);
	    }
	    else
	    {
	    	SQL = "SELECT * FROM book WHERE book_pre = true AND ";
	    	
			switch(category)
		    {
		        case "제목":
		            SQL += "book_title LIKE ?";
		            break;
	
		        case "저자":
		            SQL += "book_author LIKE ?";
		            break;
	
		        case "출판사":
		            SQL += "book_pub LIKE ?";
		            break;
	
		        default:
		            return result;
		    }
			System.out.println(SQL);
			
			System.out.println("카테고리: [" + category + "]");
			System.out.println("검색어: [" + str + "]");
			System.out.println("SQL: " + SQL);
			System.out.println("전달값: [" + "%" + str + "%" + "]");
			rs = dm.selectDATA(SQL, "%" + str + "%");
	    }
	    if(rs == null)
	    {
	        return null;
	    }
	    
	    try
	    {
	        while(rs.next())
	        {
	        	String isbn = rs.getString("book_ISBN");

	        	book b = getBook(isbn);
	        	
	            System.out.println("검색 ISBN: " + isbn);
	            System.out.println("객체: " + System.identityHashCode(b));

	        	if(b != null)
	        	{
	        	    result.add(b);
	        	    
	        	}
	            
	        }
	        

	        rs.close();
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	        return null;
	    }
		return result;
	}
	
	private book createModel(Object[] datas)
	{
	    return new book(
	        datas[0].toString().trim(),
	        datas[1].toString().trim(),
	        datas[2].toString().trim(),
	        datas[3].toString().trim(),
	        Integer.parseInt(datas[4].toString().trim()),
	        nullIfEmpty(datas[5]),
	        nullIfEmpty(datas[6]),
	        nullIfEmpty(datas[7])
	    );
	}

	private String nullIfEmpty(Object data)
	{
	    if(data == null || data.toString().trim().isEmpty())
	        return null;

	    return data.toString().trim();
	}
	
	public boolean addBook(Object[] datas)
	{
		book b = createModel(datas);
		
			
		String SQL = "INSERT INTO book (book_ISBN, book_title, book_author, book_pub, book_price, book_link, book_image, book_desc) "
		           + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		Object[] modelData = new Object[8];

		modelData[0] = b.getIsbn();
		modelData[1] = b.getTitle();
		modelData[2] = b.getAuthor();
		modelData[3] = b.getPub();
		modelData[4] = b.getPrice();
		modelData[5] = b.getLink();
		modelData[6] = b.getImage();
		modelData[7] = b.getDesc();
		
		if(dm.insertDATA(SQL, modelData) == 1)
		{
			books.add(b);
			return true;
		}
		else
		{
			return false;
		}

	}
	
	public int updateBook(Object[] data)
	{
	    String SQL = "UPDATE book SET "
	            + "book_title = ?, "
	            + "book_author = ?, "
	            + "book_pub = ?, "
	            + "book_price = ?, "
	            + "book_link = ?, "
	            + "book_image = ?, "
	            + "book_desc = ? "
	            + "WHERE book_ISBN = ?";

	    Object[] param = {
	        data[1],
	        data[2],
	        data[3],
	        data[4],
	        nullIfEmpty(data[5]),
	        nullIfEmpty(data[6]),
	        nullIfEmpty(data[7]),
	        data[0]
	    };

	    return dm.updateDATA(SQL, param);

	}
	
	
	public boolean existBook(String isbn)
	{
	    String SQL = "SELECT COUNT(*) FROM book WHERE book_ISBN = ?";

	    ResultSet rs = dm.selectDATA(SQL, isbn);
	    
	    try
	    {
		    
		    if(rs.next() && rs.getInt(1) == 1)
		    {
		    	return true;
		    }
	    }
	    catch (SQLException e) {
			e.printStackTrace();
		}
	    
	    return false;
	}
	
	public boolean Disable(book b)
	{
	    String SQL = "UPDATE book SET book_pre = false WHERE book_ISBN = ?";

	    int result = dm.updateDATA(SQL, b.getIsbn());

	    if(result > 0)
	    {
	        b.disable();;
	        return true;
	    }

	    return false;
	}
	
	public boolean isRent(String isbn)
	{
	    book b = getBook(isbn);

	    if(b == null)
	    {
	        return false;
	    }

	    return b.isRent();
	}
	
	public book getBook(String isbn)
	{
	    for(book b : books)
	    {
	        if(b.getIsbn().equals(isbn))
	        {
	            return b;
	        }
	    }

	    return null;
	}
	
	public void loadBooks()
	{
		System.out.println("load실행");
	    String SQL = "SELECT * FROM book";

	    ResultSet rs = dm.exeQuery(SQL);

	    if(rs == null)
	        return;

	    try
	    {
	        while(rs.next())
	        {
	            book b = new book(
	                rs.getString("book_ISBN"),
	                rs.getString("book_title"),
	                rs.getString("book_author"),
	                rs.getString("book_pub"),
	                rs.getInt("book_price"),
	                rs.getString("book_link"),
	                rs.getString("book_image"),
	                rs.getString("book_desc")
	            );

	            books.add(b);

	        }

	        rs.close();
	    }
	    catch(SQLException e)
	    {
	        e.printStackTrace();
	    }
	}
	
	

}
