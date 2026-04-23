package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        String no = req.getParameter("no"); 

        StudentDao sDao = new StudentDao();
        Student student = sDao.get(no); 

        List<Integer> entYearSet = new ArrayList<>();
        int year = LocalDate.now().getYear();
        for (int i = year - 10; i < year + 11; i++) {
            entYearSet.add(i);
        }

        Teacher teacher = (Teacher) req.getSession().getAttribute("user");
        ClassNumDao cDao = new ClassNumDao();
        List<String> classNumSet = cDao.filter(teacher.getSchool());

        req.setAttribute("student", student); 
        req.setAttribute("ent_year_set", entYearSet); 
        req.setAttribute("class_num_set", classNumSet); 

        req.getRequestDispatcher("student_update.jsp").forward(req, res);
    }
}