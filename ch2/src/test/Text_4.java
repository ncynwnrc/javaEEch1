package test;

import dao.School;
import dao.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Text_4 {

    public static void main(String[] args) {
        ApplicationContext appCon = new ClassPathXmlApplicationContext("applicationContext.xml");
        School sch=appCon.getBean("school",School.class);
        Student stu= sch.getStu();
        System.out.println(sch.toString());
    }
}
