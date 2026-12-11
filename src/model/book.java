package model;

public class book {
	
	private String isbn;//식별자
	private String title;//제목
	private String author;//저자
	private String pub;//출판사
	private int price;//가격
	private String link;//관련링크
	private String image;//이미지,필수아님
	private String desc;//설명,필수아님
	private boolean pre;//존재하나?
	
	private boolean is_rent;//지금 렌트하고 있는가
	private rent cur_rent;//렌트 중이라면 그 렌트는 무엇인가//렌트 객체가 아닌 렌트식별자로 교체 검토
	
	public book(String p_isbn, String p_title, String p_autor,
			String p_pub, int p_price, String p_link, String p_image, String p_desc) {
		// TODO Auto-generated constructor stub
		isbn = p_isbn;
		title = p_title;
		author = p_autor;
		pub = p_pub;
		price = p_price;
		link = p_link;
		image = p_image;
		desc = p_desc;
		pre = true;
	}
	
	public void setRent(rent p_rent)
	{
		cur_rent = p_rent;
		is_rent = true;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public String getPub() {
		return pub;
	}

	public int getPrice() {
		return price;
	}

	public String getLink() {
		return link;
	}

	public String getImage() {
		return image;
	}

	public String getDesc() {
		return desc;
	}

	public boolean isPre() {
		return pre;
	}

	public rent getCur_rent() {
		return cur_rent;
	}

	public boolean isRent() {
		return is_rent;
	}
	
	
	

}
