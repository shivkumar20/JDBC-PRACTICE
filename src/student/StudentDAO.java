package student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import database.*;


public class StudentDAO {
    
    public void addStudent(StudentData s) throws Exception{

        String sql = "Insert into Stud(name,eng,sci,math) values (?,?,?,?)";

        try(Connection connection = DbConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);) 
        {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getEng());
            ps.setInt(3, s.getSci());
            ps.setInt(4, s.getMath());

            int rows = ps.executeUpdate();

            System.out.println( rows+" data added successfully");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<StudentData> getStudents() throws Exception{

        List<StudentData> students = new ArrayList<>();

        String sql = "Select * from stud";

        try (Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                StudentData s= new StudentData();

                s.setName(rs.getString("name"));
                s.setEng(rs.getInt("eng"));
                s.setMath(rs.getInt("math"));
                s.setRno(rs.getInt("rno"));
                s.setSci(rs.getInt("sci"));

                students.add(s);
            }

        } 
        return students;
    }


    public String updateStudent(StudentData s) throws Exception{

        String sql = "update stud set name = ?, eng = ?, sci = ?, math = ? where name = ?";

        try (Connection conn = DbConnection.getConnection();
        PreparedStatement st = conn.prepareStatement(sql);) {
           
            st.setString(1, s.getName());
            st.setInt(2, s.getEng());
            st.setInt(3, s.getSci());
            st.setInt(4, s.getMath());
            st.setString(5, s.getName());

            int rows = st.executeUpdate();

            System.out.println(rows + " are updated !");
        }
        return "data updated";
    }


    public void deleteStudent(StudentData s) throws Exception{

        String sql = "delete from stud where name = ?";
        try (Connection connection = DbConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql)) {
           
            ps.setString(1, s.getName());
            int rows = ps.executeUpdate();
            System.out.println(rows+ " records deleted!");
        } 
    }
}
         