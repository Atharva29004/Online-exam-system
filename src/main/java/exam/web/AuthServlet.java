package exam.web;
import exam.dao.Db;
import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
import java.io.IOException; import java.sql.*;
@WebServlet(urlPatterns={"/login","/register","/logout"})
public class AuthServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    view(q,s,q.getServletPath().equals("/register")?"register":"login");
  }
  @Override protected void doPost(HttpServletRequest q,HttpServletResponse s) throws ServletException,IOException {
    String path=q.getServletPath(), email=q.getParameter("email"), pw=q.getParameter("password");
    if(path.equals("/logout")){ q.getSession().invalidate(); s.sendRedirect("login"); return; }
    try {
      if(path.equals("/register")){
        String name=q.getParameter("name");
        if(name==null||name.isBlank()||email==null||!email.contains("@")||pw==null||pw.length()<6){
          q.setAttribute("error","Enter your name, a valid email and a password of 6 or more characters."); view(q,s,"register"); return; }
        try { Db.update("INSERT INTO users(name,email,password) VALUES(?,?,?)",name.trim(),email.trim(),Passwords.hash(pw)); }
        catch(SQLIntegrityConstraintViolationException e){ q.setAttribute("error","That email is already registered. Log in instead."); view(q,s,"register"); return; }
        s.sendRedirect("login?registered=1"); return;
      }
      var rows=Db.query("SELECT * FROM users WHERE email=?",email);
      if(rows.isEmpty()||pw==null||!Passwords.matches(pw,(String)rows.get(0).get("password"))){
        q.setAttribute("error","Email or password is incorrect."); view(q,s,"login"); return; }
      var u=rows.get(0); q.changeSessionId(); HttpSession ses=q.getSession();
      ses.removeAttribute("exam"); ses.removeAttribute("review");
      ses.setAttribute("userId",u.get("id")); ses.setAttribute("name",u.get("name")); ses.setAttribute("role",u.get("role"));
      s.sendRedirect(u.get("role").equals("admin")?"admin":"student");
    } catch(SQLException e){ throw new ServletException(e); }
  }
  private void view(HttpServletRequest q,HttpServletResponse s,String v) throws ServletException,IOException {
    q.getRequestDispatcher("/WEB-INF/views/"+v+".jsp").forward(q,s);
  }
}
