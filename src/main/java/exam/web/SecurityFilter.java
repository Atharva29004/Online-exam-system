package exam.web;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebFilter; import jakarta.servlet.http.*;
import java.io.IOException; import java.util.UUID;
@WebFilter("/*")
public class SecurityFilter extends HttpFilter {
  @Override protected void doFilter(HttpServletRequest q,HttpServletResponse s,FilterChain chain) throws IOException,ServletException {
    q.setCharacterEncoding("UTF-8");
    String path=q.getServletPath();
    if(path.startsWith("/css/")){ chain.doFilter(q,s); return; }
    HttpSession ses=q.getSession();
    if(ses.getAttribute("csrf")==null) ses.setAttribute("csrf",UUID.randomUUID().toString());
    if("POST".equals(q.getMethod()) && !ses.getAttribute("csrf").equals(q.getParameter("csrf"))){ s.sendError(403); return; }
    Object role=ses.getAttribute("role");
    if((path.startsWith("/admin") && !"admin".equals(role)) || (path.startsWith("/student") && !"student".equals(role))){
      s.sendRedirect(q.getContextPath()+"/login"); return; }
    s.setHeader("Cache-Control","no-store");
    chain.doFilter(q,s);
  }
}
