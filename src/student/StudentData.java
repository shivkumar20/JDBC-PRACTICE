package student;

public class StudentData {
    
    private int rno;
    private String name;
    private int eng;
    private int sci;
    private int math;

    //default constructor while reading
    public StudentData(){

    }

    //for inserting data into database
    public StudentData(int rno, String name, int eng, int sci, int math) {
        this.rno = rno;
        this.name = name;
        this.eng = eng;
        this.sci = sci;
        this.math = math;
    }

    //getters and setters
    public int getRno() {
        return rno;    // u can use this.rno also both are same
    }

    public String getName() {
        return name;
    }

    public int getEng() {
        return eng;
    }

    public int getSci() {
        return sci;
    }

    public int getMath() {
        return math;
    }

    public void setRno(int rno) {
        this.rno = rno;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEng(int eng) {
        this.eng = eng;
    }

    public void setSci(int sci) {
        this.sci = sci;
    }

    public void setMath(int math) {
        this.math = math;
    }

    @Override
    public String toString() {
        return "StudentData [rno=" + rno + ", name=" + name + ", eng=" + eng + ", sci=" + sci + ", math=" + math + "]";
    }

    
}
