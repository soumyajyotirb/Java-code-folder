import java.lang.*;
public class Book{
	private String Author;
	private String Title;
	
	public Book(){}
	public Book(String Author,String Title){
	    this.Author=Author;
        this.Title=Title;}
	public void setAuthor(String Author){
		this.Author=Author;
	}	
	public String getAuthor(){return Author;}
	public void setTitle(String Title){
		this.Title=Title;
	}
	public String getTitle(){return Title;}
	public void Details(){
		System.out.println("Author:"+Author);
		System.out.println("Title:"+Title);
	}
	
}
	