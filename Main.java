import java.util.Locale;
import java.util.Scanner;
import java.sql.*;
class Main{
    public static void main(String[] args) throws SQLException {
      Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/practice","****","**********");
      Scanner sc = new Scanner(System.in);
        System.out.println("*** STUDENT DETAILS SYSTEM ***");
        while(true){
            System.out.println("Press 1 to Register Student Detail : ");
            System.out.println("Press 2 to Update Student Detail   : ");
            System.out.println("Press 3 to Delete Student Detail   : ");
            System.out.println("Press 4 to Find Student (with rno) : ");
            System.out.println("Press 5 to View by Dept            : ");
            System.out.println("Press 6 to View All Student        : ");
            System.out.println("Press 7 to Exit                    : ");
            int o = sc.nextInt();
            if(o==1){
                System.out.print("Be Carefull while Entering Your Register Number You can't change"+"\n"+"Enter No.Of.Student to Register : ");
                int s = sc.nextInt();
                for(int i=1;i<=s;i++){
                    System.out.print("Enter Register no : ");
                    int a = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name : ");
                    String b = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Age : ");
                    int c = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender : ");
                    String e = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Department : ");
                    String f = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter phoneno : ");
                    String g = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Address : ");
                    String h = sc.nextLine().toUpperCase(Locale.ROOT);
                    PreparedStatement ps3 = con.prepareStatement("insert into student values (?,?,?,?,?,?,?)");
                    ps3.setInt(1,a);
                    ps3.setString(2,b);
                    ps3.setInt(3,c);
                    ps3.setString(4,e);
                    ps3.setString(5,f);
                    ps3.setString(6,g);
                    ps3.setString(7,h);
                    ps3.executeUpdate();
                    System.out.println("SuccessFully Updated.");
                }
            }
            else if(o==2) {
                System.out.print("Enter Register No : ");
                int a = sc.nextInt();
                sc.nextLine();
                PreparedStatement ps5 = con.prepareStatement("select * from student where sid = ?");
                ps5.setInt(1,a);
                ResultSet rs = ps5.executeQuery();
                rs.next();
                System.out.println(" Register Number : "+rs.getInt(1)+
                        "\n"+" Name : " + rs.getString(2) +"\n"+ " Age : "
                        + rs.getInt(3) +"\n" +" Gender : "
                        + rs.getString(4) +"\n" +" Department : "
                        + rs.getString(5) +"\n"+ " PhoneNumber : "
                        + rs.getString(6) +"\n"+ " Address : "
                        + rs.getString(7)+"\n");

                PreparedStatement ps2 = con.prepareStatement("select * from student where sid = ?");
                ps2.setInt(1, a);
                ResultSet w = ps2.executeQuery();
                if(!w.next()){
                    System.out.println("No Student Updated with this Register Number");
                }
                else{
                    System.out.print("Enter Name : ");
                    String b = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Age : ");
                    int c = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender : ");
                    String e = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Department : ");
                    String f = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter phoneno : ");
                    String g = sc.nextLine().toUpperCase(Locale.ROOT);
                    System.out.print("Enter Address : ");
                    String h = sc.nextLine().toUpperCase(Locale.ROOT);
                    PreparedStatement ps3 = con.prepareStatement("update student set name = ?,age = ?,gender = ?,department = ?,phoneno = ?,address = ? where sid = ?");
                    ps3.setString(1,b);
                    ps3.setInt(2,c);
                    ps3.setString(3,e);
                    ps3.setString(4,f);
                    ps3.setString(5,g);
                    ps3.setString(6,h);
                    ps3.setInt(7,a);
                    ps3.executeUpdate();
                    System.out.println("SuccessFully Updated.");
                }
            }
            else if(o==3){
                System.out.print("Enter Student Register Number : ");
                int b = sc.nextInt();
                PreparedStatement ps4 = con.prepareStatement("delete from student where sid = ?");
                ps4.setInt(1,b);
                ps4.executeUpdate();
            }
            else if(o==4){
                System.out.print("Enter Student Register Number : ");
                int b = sc.nextInt();
                PreparedStatement ps5 = con.prepareStatement("select * from student where sid = ?");
                ps5.setInt(1,b);
                ResultSet rs = ps5.executeQuery();
                rs.next();
                System.out.println(" Register Number : "+rs.getInt(1)+
                        "\n"+" Name : " + rs.getString(2) +
                        "\n"+ " Age : " + rs.getInt(3) +
                        "\n" +" Gender : " + rs.getString(4) +
                        "\n" +" Department : " + rs.getString(5) +
                        "\n"+ " PhoneNumber : " + rs.getString(6) +
                        "\n"+ " Address : " + rs.getString(7)+"\n");
            }
            else if(o==5) {
                sc.nextLine();
                System.out.print("Enter Department : ");
                String b = sc.nextLine().toUpperCase(Locale.ROOT);
                PreparedStatement ps6 = con.prepareStatement("select * from student where department = ?");
                ps6.setString(1, b);
                ResultSet rs = ps6.executeQuery();
                int i = 1;
                while (rs.next()) {
                    System.out.println("Student "+i+
                            "\n"+" Register Number : "+rs.getInt(1)+
                            "\n"+" Name : " + rs.getString(2) +
                            "\n"+ " Age : " + rs.getInt(3) +
                            "\n" +" Gender : " + rs.getString(4) +
                            "\n" +" Department : " + rs.getString(5) +
                            "\n"+ " PhoneNumber : " + rs.getString(6) +
                            "\n"+ " Address : " + rs.getString(7)+"\n");
                    i++;
                }
            }
            else if(o==6) {
                PreparedStatement ps5 = con.prepareStatement("select * from student");
                ResultSet rs = ps5.executeQuery();
                int i=1;
                while (rs.next()) {
                    System.out.println("STUDENT -------- "+i+
                            "\n"+" Register Number : "+rs.getInt(1)+
                            "\n"+" Name : " + rs.getString(2) +
                            "\n"+ " Age : " + rs.getInt(3) +
                            "\n" +" Gender : " + rs.getString(4) +
                            "\n" +" Department : " + rs.getString(5) +
                            "\n"+ " PhoneNumber : " + rs.getString(6) +
                            "\n"+ " Address : " + rs.getString(7)+"\n");
                    i++;
                }
            }
            else if(o==7){
                break;
            }
            else {
                System.out.println("\n"+"Enter Correct Value..."+"\n");
            }
        }
        sc.close();
        con.close();
    }
}
