package model;

public class book {

	private String isbn;
	private String title;
	private String author;
	private String pub;
	private int price;
	private String link;
	private String image;
	private String desc;
	private boolean pre;
	private boolean is_rent;
	private rent cur_rent;

	public book(String p_isbn, String p_title, String p_autor,
			String p_pub, int p_price, String p_link, String p_image, String p_desc) {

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

	public void setRent(rent p_rent) {
		cur_rent = p_rent;
		is_rent = true;
	}
	
	public void rentReturn(boolean b)
	{
		if(b)
		{
			is_rent = false;
		}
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
	
	public void returnBook()
	{
	    cur_rent = null;
	    is_rent = false;
	}
	
	public void disable()
	{
	    pre = false;
	}
	
	public void undoDisable()
	{
		pre = true;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public void setPub(String pub) {
		this.pub = pub;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public void setCur_rent(rent cur_rent) {
		this.cur_rent = cur_rent;
	}
	
	
}