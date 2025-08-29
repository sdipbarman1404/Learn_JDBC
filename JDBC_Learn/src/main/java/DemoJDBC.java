import java.sql.*;
public class DemoJDBC {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        int roll = 4;
        String name = "Srija";
        int score = 95;


        String url = "jdbc:postgresql://localhost:5432/my-database";
        String uname = "postgres";
        String pass = "root";
//        String query = "select * from students";
        String query = "insert into students values(?,?,?)";
//          String query = "update students set score = 90 where name = 'Swapnadip'";
//        String query = "delete from students where roll = 1";
        Connection con = DriverManager.getConnection(url, uname, pass);
//        Statement st = con.createStatement();   /// for crud operation avoid this
        PreparedStatement st = con.prepareStatement(query);
        st.setInt(1,roll);
        st.setString(2,name);
        st.setInt(3,score);

        System.out.println("connection established");
      st.execute();


//        ResultSet  rs = st.executeQuery(query);
//        rs.next();

        //Fetching single records

//        String name = rs.getString("name");
//        System.out.println(name);

        // Fetching all records

//        while(rs.next()){
//            System.out.print(rs.getInt(1) + "   ");
//            System.out.print(rs.getString(2)+ "   ");
//            System.out.print(rs.getInt(3)+ "   ");
//            System.out.println();
//        }


        con.close();
        System.out.println("connection closed");
    }
;}