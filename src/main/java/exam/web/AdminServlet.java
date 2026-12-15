package exam.web;
import exam.dao.*;
import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
import java.io.IOException; import java.sql.SQLException;
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
  private final QuestionDao dao=new QuestionDao();
  @Override protected void doGet(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    try {
      var list=dao.all(); q.setAttribute("questions",list);
      String edit=q.getParameter("edit");
      for(var x:list) if(String.valueOf(x.getId()).equals(edit)) q.setAttribute("edit",x);
      q.setAttribute("results",Db.query("SELECT u.name,u.email,r.score,r.total,r.taken_at FROM results r JOIN users u ON u.id=r.user_id ORDER BY r.id DESC"));
      q.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(q,s);
    } catch(SQLException e){ throw new ServletException(e); }
  }
  @Override protected void doPost(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    try {
      int id=Integer.parseInt(q.getParameter("id"));
      if("delete".equals(q.getParameter("action"))) dao.delete(id);
      else {
        String[] keys={"text","a","b","c","d","answer"}, v=new String[6];
        for(int i=0;i<6;i++){ v[i]=q.getParameter(keys[i]); if(v[i]==null||v[i].isBlank()){ s.sendError(400,"All fields are required"); return; } }
        if(!v[5].matches("[ABCD]")){ s.sendError(400); return; }
        dao.save(id,v);
      }
      s.sendRedirect("admin");
    } catch(SQLException|NumberFormatException e){ throw new ServletException(e); }
  }
}
