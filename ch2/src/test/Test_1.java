package test;

import dao.Teacher;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test_1 {
    protected static ApplicationContext appCon;
    public static void main(String[] args) {
        appCon = new ClassPathXmlApplicationContext("applicationContext.xml");
        Teacher teacher = (Teacher) appCon.getBean("teacher");
        System.out.println(teacher);
    }
}
