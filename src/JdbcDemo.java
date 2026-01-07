import java.sql.*;

public class JdbcDemo {
    public static void main(String[] args) {
       String url = "jdbc:mysql://localhost:3306/jdbc_practice";
       String user = "root";
       String password = "";

       Connection conn = null;

       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           System.out.println("Driver loaded");

           conn = DriverManager.getConnection(url,user,password);
           System.out.println("Connected to database successfully");
           Statement stmt = conn.createStatement();

           String insertSql = "insert into students(name,age) values ('Jossy',23)";
           int rows = stmt.executeUpdate(insertSql);
           System.out.println(rows + " rows inserted");

           String selectSql = "select * from students";
           ResultSet rs = stmt.executeQuery(selectSql);

           System.out.println(" ID | NAME | AGE");
           while(rs.next()){
               System.out.println(rs.getInt("id")+" | " + rs.getString("name") + " | " + rs.getInt("age"));
           }
       }catch(Exception e){
           e.printStackTrace();
        }finally {
           try{
               if(conn != null){
                   conn.close();
                   System.out.println("Connection closed");
               }
           }catch(SQLException e){
               e.printStackTrace();
           }
       }
    }
}
