package model;

public class book {
	
	private String isbn;
	private String title;//제목
	private String author;//저자
	private String pub;//출판사
	private int price;//가격
	private String link;//관련링크
	private String image;//이미지
	private String desc;//설명
	private boolean pre;//존재하나?
	
	public book() {
		// TODO Auto-generated constructor stub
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
	
	
	

}
