import java.sql.*;

public class DataBase {
    public static void main(String[] args) {
        String query= "select * from emp";
        try (Connection con= DriverManager.getConnection("jdbc:mysql://localhost/EmployeeDetails?user=root&password=1234")){

            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int empcode = rs.getInt("empcode");
                String empname=rs.getString("empname");
                int empage = rs.getInt("empage");
                int esalary = rs.getInt("esalary");

                System.out.println(empcode + " " + empname+" "+empage+" "+esalary);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
