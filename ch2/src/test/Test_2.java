package test;

import dao.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test_2 {
    protected static ApplicationContext st;
    public static void main(String[] args) {
        st = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student student = (Student) st.getBean("student");
        System.out.println(student);

    }
}
//2213097599