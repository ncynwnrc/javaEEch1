package annotation.dao;

import org.springframework.stereotype.Repository;

// @Component:普通bean Repository:Dao层bean Service:业务层bean Controller:控制层bean
@Repository("testDaoImpl")
public class TestDaoImpl implements TestDao{
    @Override
    public void save() {
        System.out.println("testDao save");

    }
}
