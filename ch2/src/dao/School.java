package dao;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class School {
    private int id;
    private Student stu;

    public School() {
        // 可以为空或添加初始化逻辑
    }


}
