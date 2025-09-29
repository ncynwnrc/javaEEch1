package com;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Data


    @Component("sch")
    @Scope(scopeName = "singleton")
    public class Sch {
        @Value("005")
        private int sid;
        @Autowired
        @Qualifier("stu")
        private Stu stu;

}
