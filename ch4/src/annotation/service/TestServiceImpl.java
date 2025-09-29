package annotation.service;

import annotation.dao.TestDao;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service("testServiceImpl")
public class TestServiceImpl implements TestService{
    //Autowired:按类型注入，如果进行名称注入，必须配合Qualifier使用 Resource:按名称注入
    @Resource(name="testDaoImpl")
    private TestDao testDao;
    public void save() {
        testDao.save();
        System.out.println("testService save");
    }
}
