package exam.dao;
import exam.model.Question; import java.sql.SQLException; import java.util.*;
public class QuestionDao {
  public List<Question> all() throws SQLException {
    List<Question> list=new ArrayList<>();
    for(var r:Db.query("SELECT * FROM questions ORDER BY id"))
      list.add(new Question((Integer)r.get("id"),s(r,"text"),s(r,"a"),s(r,"b"),s(r,"c"),s(r,"d"),s(r,"answer")));
    return list;
  }
  private static String s(Map<String,Object> r,String k){ return (String)r.get(k); }
  public void save(int id,String... v) throws SQLException {
    if(id==0) Db.update("INSERT INTO questions(text,a,b,c,d,answer) VALUES(?,?,?,?,?,?)",(Object[])v);
    else Db.update("UPDATE questions SET text=?,a=?,b=?,c=?,d=?,answer=? WHERE id=?",v[0],v[1],v[2],v[3],v[4],v[5],id);
  }
  public void delete(int id) throws SQLException { Db.update("DELETE FROM questions WHERE id=?",id); }
}
