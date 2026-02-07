import Db.EmployeeDb;
import controller.EmployeeController;
import mapper.EmployeeMapper;
import model.Dao.EmployeeDao;
import model.Dao.EmployeeDaoImpl;
import model.service.EmployeeService;
import model.service.EmployeeServiceImpl;
import view.EmployeeView;

public class Main{
    public static void main(String[] args){
        EmployeeDb db = new  EmployeeDb();
        EmployeeDao dao = new EmployeeDaoImpl(db);
        EmployeeMapper mapper = new EmployeeMapper();
        EmployeeService service = new EmployeeServiceImpl(dao,mapper);
        EmployeeView view = new EmployeeView();
        EmployeeController controller = new EmployeeController(view, service);
        controller.run();
    }
}