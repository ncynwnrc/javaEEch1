package text;

import com.Sch;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test2 {
    public static void main(String[] args) {
        ApplicationContext appCon = new ClassPathXmlApplicationContext("applicationContext.xml");
        Sch sch = appCon.getBean("sch", Sch.class);
        System.out.println(sch);
    }
}
