package exam.dao;
import java.sql.Connection;
 import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/** Small JDBC helper. Set DB_URL, DB_USER, DB_PASSWORD to override the defaults. */
public class Db {
  static Connection open() throws SQLException {
    try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException e) { throw new SQLException(e); }
    return DriverManager.getConnection(env("DB_URL","jdbc:mysql://localhost:3306/online_exam"), env("DB_USER","root"), env("DB_PASSWORD","Atharva@123"));
  }
  static String env(String k,String d){ String v=System.getenv(k); return v==null?d:v; }
  public static List<Map<String,Object>> query(String sql,Object... args) throws SQLException {
    try (Connection c=open(); PreparedStatement p=c.prepareStatement(sql)) {
      for(int i=0;i<args.length;i++) p.setObject(i+1,args[i]);
      try (ResultSet r=p.executeQuery()) {
        List<Map<String,Object>> rows=new ArrayList<>(); ResultSetMetaData m=r.getMetaData();
        while(r.next()){ Map<String,Object> row=new HashMap<>();
          for(int i=1;i<=m.getColumnCount();i++) row.put(m.getColumnLabel(i),r.getObject(i));
          rows.add(row); }
        return rows;
      }
    }
  }
  public static void update(String sql,Object... args) throws SQLException {
    try (Connection c=open(); PreparedStatement p=c.prepareStatement(sql)) {
      for(int i=0;i<args.length;i++) p.setObject(i+1,args[i]);
      p.executeUpdate();
    }
  }
}
