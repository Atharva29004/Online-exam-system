package exam.web;
import exam.dao.*; import exam.model.Question;
import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
import java.io.IOException; import java.sql.SQLException; import java.util.*;
@WebServlet(urlPatterns={"/student","/student/exam","/student/result"})
public class ExamServlet extends HttpServlet {
  private final QuestionDao dao=new QuestionDao();
  @Override protected void doGet(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    String view="dashboard", path=q.getServletPath();
    try {
      if(path.endsWith("exam")){
        var list=dao.all(); q.setAttribute("questions",list);
        q.getSession().setAttribute("exam",list.stream().map(Question::getId).toList()); view="exam";
      } else if(path.endsWith("result")) view="result";
      else q.setAttribute("results",Db.query("SELECT score,total,taken_at FROM results WHERE user_id=? ORDER BY id DESC",q.getSession().getAttribute("userId")));
      q.getRequestDispatcher("/WEB-INF/views/"+view+".jsp").forward(q,s);
    } catch(SQLException e){ throw new ServletException(e); }
  }
  @Override protected void doPost(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    HttpSession ses=q.getSession();
    List<?> ids=(List<?>)ses.getAttribute("exam");
    if(ids==null){ s.sendRedirect(q.getContextPath()+"/student"); return; }
    try {
      List<Map<String,Object>> review=new ArrayList<>(); int score=0;
      for(Question x:dao.all()){
        if(!ids.contains(x.getId())) continue;
        String chosen=q.getParameter("q"+x.getId());
        boolean ok=x.getAnswer().equals(chosen); if(ok) score++;
        Map<String,String> opts=Map.of("A",x.getA(),"B",x.getB(),"C",x.getC(),"D",x.getD());
        review.add(Map.of("text",x.getText(),"ok",ok,"correct",opts.get(x.getAnswer()),
          "chosen",chosen==null?"Not answered":opts.getOrDefault(chosen,"Not answered")));
      }
      Db.update("INSERT INTO results(user_id,score,total) VALUES(?,?,?)",ses.getAttribute("userId"),score,review.size());
      ses.removeAttribute("exam");
      ses.setAttribute("score",score); ses.setAttribute("review",review);
      s.sendRedirect("result");
    } catch(SQLException e){ throw new ServletException(e); }
  }
}
