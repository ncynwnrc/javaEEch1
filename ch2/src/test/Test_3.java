package test;

import dao.Mix;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test_3 {
    public static void main(String[] args) {
        ApplicationContext appCon = new ClassPathXmlApplicationContext("applicationContext.xml");
        Mix mix = appCon.getBean("mix", Mix.class);
        System.out.println(mix);
    }
}
