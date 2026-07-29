import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import student.StudentDAO;
import student.StudentData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App {
    public static void main(String[] args) throws Exception {
        //#region
        // try {
        //     Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        //     System.out.println("Driver Loaded successfully");

            

        //     String url = "jdbc:sqlserver://SHIV:1434;"+
        //     "databaseName=student;"+
        //     "encrypt=true;"+
        //     "trustServerCertificate=true;"+
        //     "user=shivkumar;"+
        //     "password =Shiv@899757";

        //     Connection connection = DriverManager.getConnection(url);
        //     System.out.println("connected");

        //     String sql = "select name from stud where rno = ? and name = ?";
        //     //Statement st = connection.createStatement();   // may raise sql injection issue so use preparedstatment
            
        //     PreparedStatement st =connection.prepareStatement(sql);
        //     st.setInt(1, 12);
        //     st.setString(2, "Shivkumar K. Dhabade");
        //     ResultSet rs = st.executeQuery();

        //     String s;
        //     while (rs.next()) {
        //         //s = rs.getString(1);   //can mention col number or name
        //         s = rs.getString("name"); 
        //         System.out.println(s);
        //     }

        // } catch (Exception e) {
        //     // TODO: handle exception
        //     System.out.println("driver not loaded !!!");
        //     e.printStackTrace();
        // }
        //#endregion
    
        StudentDAO dao = new StudentDAO();
        StudentData st = new StudentData();

        st.setName("Rajkumar");
        st.setEng(500);
        st.setMath(1000);
        st.setSci(300);

        // dao.addStudent(st);

        List<StudentData> students = new ArrayList<>();
       
        //dao.updateStudent(st);
        dao.deleteStudent(st);
        students = dao.getStudents();

        for (StudentData s : students) {
           System.out.println(s.toString());
        }
    }
}
