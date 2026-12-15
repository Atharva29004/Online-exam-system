package exam.model;
public class Question {
  private final int id; private final String text,a,b,c,d,answer;
  public Question(int id,String text,String a,String b,String c,String d,String answer){
    this.id=id;this.text=text;this.a=a;this.b=b;this.c=c;this.d=d;this.answer=answer;}
  public int getId(){return id;} public String getText(){return text;}
  public String getA(){return a;} public String getB(){return b;}
  public String getC(){return c;} public String getD(){return d;}
  public String getAnswer(){return answer;}
}
