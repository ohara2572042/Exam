package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // --- 1. ローカル変数の指定 ---
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher)session.getAttribute("user");
        
        StudentDao studentDao = new StudentDao();
        Map<String, String> errors = new HashMap<>(); // エラーメッセージ

        // --- 2. リクエストパラメーターの取得 ---
        int ent_year = Integer.parseInt(req.getParameter("ent_year"));
        String student_no = req.getParameter("no");
        String student_name = req.getParameter("name");
        String class_num = req.getParameter("class_num");
        // 在学フラグ（チェックボックスがONなら"true"という文字列が来る）
        String is_attend_str = req.getParameter("is_attend");
        boolean is_attend = "true".equals(is_attend_str);

        // --- 4. ビジネスロジック ---
        // バリデーション：入学年度が未選択の場合（念のため）
        if (ent_year == 0) {
            errors.put("1", "入学年度を選択してください");
        }

        if (errors.isEmpty()) {
            // 更新用のStudentインスタンスを作成して値をセット
            Student student = new Student();
            student.setStudentNo(student_no);
            student.setStudentName(student_name);
            student.setEntYear(ent_year);
            student.setClassNum(class_num);
            student.setAttend(is_attend); // 画面で選択された状態をセット
            student.setSchool(teacher.getSchool());

            // DAOのsaveメソッドで更新（saveメソッドが内部でINSERTかUPDATEを判別する設計の場合）
            // または、update専用のメソッドがあればそれを使います
            studentDao.save(student);
            
        } else {
            // エラーがあった場合はリクエストにセット
            req.setAttribute("errors", errors);
        }

        // --- 6. レスポンス値をセット ---
        // エラーで戻ったときのために、入力内容を保持
        req.setAttribute("ent_year", ent_year);
        req.setAttribute("no", student_no);
        req.setAttribute("name", student_name);
        req.setAttribute("class_num", class_num);

        // --- 7. JSPへフォワード ---
        if (errors.isEmpty()) {
            // 変更完了画面にフォワード
            req.getRequestDispatcher("student_update_finished.jsp").forward(req, res);
        } else {
            // エラーがある場合は、編集画面（Action）にフォワードしてやり直し
            // ※「.action」へ飛ばすと選択肢リストを再取得してくれるので便利です
            req.getRequestDispatcher("StudentUpdate.action").forward(req, res);
        }
    }
}