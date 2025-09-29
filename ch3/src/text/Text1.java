package text;

import com.Person;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Text1 {
    public static void main(String[] args) {
        ApplicationContext appCon = new ClassPathXmlApplicationContext("applicationContext.xml");
        Person person_1_1 = appCon.getBean("person_1", Person.class);
        Person person_1_2 = appCon.getBean("person_1", Person.class);
        System.out.println(person_1_1 == person_1_2);
        Person person_2_1 = appCon.getBean("person_2", Person.class);
        Person person_2_2 = appCon.getBean("person_2", Person.class);
        System.out.println(person_2_1 == person_2_2);
    }
}
