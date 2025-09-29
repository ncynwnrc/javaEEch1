package dao;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Person {
private String name;
private int pid;

    public void setName(String name) {
        this.name = name;
    }



    public void setPid(int pid) {
        this.pid = pid;
    }
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", pid=" + pid +
                '}';
    }
}

