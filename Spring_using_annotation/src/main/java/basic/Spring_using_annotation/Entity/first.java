package basic.Spring_using_annotation.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class first 
{
	@Value("amritha")
	private String name;
	@Value("23")
	private int age;
	@Value("Dec")
	private String DOb;
	
	@Autowired    //(field injection)
	private second sc;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDOb() {
		return DOb;
	}

	public void setDOb(String dOb) {
		DOb = dOb;
	}

	public first() {
		super();
	}

	public first(String name, int age, String dOb, second sc) {
		super();
		this.name = name;
		this.age = age;
		DOb = dOb;
		this.sc = sc;
	}

	public second getSc() {
		return sc;
	}

	//  @Autowired  //(setter injection) 
	public void setSc(second sc) {
		this.sc = sc;
	}

	@Override
	public String toString() {
		return "first [name=" + name + ", age=" + age + ", DOb=" + DOb + ", sc=" + sc + "]";
	}

	//  @Autowired  //(constructor injection)
	public first(second sc) {
		super();
		this.sc = sc;
	}
	
	
	public void hi() 
	{
		sc.hello();
	}
}
