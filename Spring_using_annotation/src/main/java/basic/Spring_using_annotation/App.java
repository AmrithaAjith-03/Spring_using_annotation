package basic.Spring_using_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import basic.Spring_using_annotation.Entity.first;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext ap=new AnnotationConfigApplicationContext("basic.Spring_using_annotation.Entity");
       first f1=ap.getBean(first.class);
       f1.hi();
       System.out.println(f1);
    }
}
