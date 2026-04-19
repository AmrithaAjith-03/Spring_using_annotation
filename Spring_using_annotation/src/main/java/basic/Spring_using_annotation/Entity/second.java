package basic.Spring_using_annotation.Entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class second 
{
	@Value("123546")
	private int phone_no;
	@Value("58")
	private int id;
	
	public int getPhone_no() {
		return phone_no;
	}
	public void setPhone_no(int phone_no) {
		this.phone_no = phone_no;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	@Override
	public String toString() {
		return "second [phone_no=" + phone_no + ", id=" + id + "]";
	}
	public second(int phone_no, int id) {
		super();
		this.phone_no = phone_no;
		this.id = id;
	}
	public second() {
		super();
	}

	public void hello() 
	{
		System.out.println("good");
	}
	
}
