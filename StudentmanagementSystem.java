import java.beans.Statement;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.*;
class Student
{
    private Connection conn;
     BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    public void databaseConnectivity()
    {
        String user="your_password";
        String pass="database name";
        try 
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
            conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentmanagmentsystem", user, pass);
            System.out.println("database connected sucessfully");
        } catch (Exception e) 
        {
            System.out.println("database connection failed");
            System.out.println(DriverManager.getDrivers());
            e.printStackTrace();
        }
    }

    public void addStudentDetails() throws Exception
    {
       
        int roll_no;
        String name;
        String grade;
        String division;
        String year;

        if(conn==null || conn.isClosed())
        {
            System.out.println("database connection failed ");
        }
         else
        {
            System.out.print("Enter student roll number : ");
        roll_no=Integer.parseInt(br.readLine());
        System.out.print("Enter student name : ");
        name=br.readLine();
        System.out.print("Enter student grade : ");
        grade=br.readLine();
        System.out.print("Enter student division : ");
        division=br.readLine();
        System.out.print("Enter student year : ");
        year=br.readLine();

        String query="INSERT INTO studentdetails (id,name,grade,division,year) VALUES (?,?,?,?,?)";
        PreparedStatement pr=conn.prepareStatement(query);
        pr.setInt(1, roll_no);
        pr.setString(2, name);
        pr.setString(3, grade);
        pr.setString(4, division);
        pr.setString(5, year);
        int row=pr.executeUpdate();
        System.out.println(row+" records Inserted !");
        pr.close();
        }
        
        
    }

    public void getStudentdetails()
    {
        String sql="SELECT id,name,grade division,year FROM studentdetails";

        try 
        {
            java.sql.Statement smt=conn.createStatement();
            ResultSet rs=smt.executeQuery(sql);

            System.out.println("ID | NAME | GRADE | DIVISION | YEAR ");
            System.out.println("------------------------------------------------------------------");

            while(rs.next())
            {
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String grade=rs.getNString(3);
                String division=rs.getString("division");
                String year=rs.getString("year");
                System.out.println(id+" | "+name+" | "+grade+" | "+division+" | "+year);

            }
        } catch (Exception e) {
            System.out.println("database error");
            e.printStackTrace();
        }
    }

    public void deleteStudentDetails() throws Exception
    {
        System.out.print("enter the id of student you want to delete : ");
        int roll=Integer.parseInt(br.readLine());
        String sql="DELETE FROM studentdetails WHERE id= ?";

        try 
        {
            PreparedStatement ppmt=conn.prepareStatement(sql);
            ppmt.setInt(1, roll);
            int affrow=ppmt.executeUpdate();
            if(affrow>0)
            {
                System.out.println("student ID "+roll+" DELETED succesfully");

            }

            else
            {
                System.out.println("no student found with ID "+roll);
            }
        } catch (Exception e) {
            System.out.println("database error ");
            e.printStackTrace();
        }
    }

    public void searchStudent() throws Exception
    {
        System.out.print(" Enter Student ID or Name to Search : ");
        String source=br.readLine();
        String sql="SELECT id,name,grade,division,year FROM studentdetails Where id=? OR name =?";

        try(PreparedStatement pt=conn.prepareStatement(sql);) 
        {
            int id=-1;
            try 
            {
                id=Integer.parseInt(source);
            } catch (Exception e) 
            {
                // TODO: handle exception
            }

            pt.setInt(1, id);
            pt.setString(2,"%"+source+ "%");
            ResultSet rs=pt.executeQuery();
            boolean found=false;
            System.out.println("ID | NAME | GRADE | DIVISION | YEAR ");
            System.out.println("------------------------------------------------------------------");
            while (rs.next())
            {
                found=true;
                int s_id=rs.getInt(1);
                String s_name=rs.getString(2);
                String s_grade=rs.getString(3);
                String s_division=rs.getString(4);
                String s_year=rs.getString(5);
                System.out.println(s_id+" | "+s_name+" | "+s_grade+" | "+s_division+" | "+s_year);                
            }
            if(!found)
            {
                System.out.println("No Student Exsist Matching with "+source);
            }
        } catch (Exception e) {
           System.out.println("database error");
           e.printStackTrace();
        }
    }

    public void updateStudentDetails() throws Exception
    {
        System.out.println("Enter Student Id you want to Update  : ");
        int roll=Integer.parseInt(br.readLine());
        String sql="SELECT id,name,grade,division,year FROM studentdetails WHERE id=?";
        String updatesql="UPDATE studentdetails SET name=?,grade=?,division=?,year=? WHERE id=?";

        try(PreparedStatement pt=conn.prepareStatement(sql)) 
        {
            pt.setInt(1, roll);
            ResultSet rs=pt.executeQuery();
            if(rs.next())
            {
                int c_id=rs.getInt(1);
                String c_name=rs.getString(2);
                String c_grade=rs.getString(3);
                String c_division=rs.getString(4);
                String c_year=rs.getString(5);

                System.out.println("Current Details");
                System.out.println("ID | NAME | GRADE | DIVISION | YEAR ");
                System.out.println("------------------------------------------------------------------");
                System.out.println(c_id+" | "+c_name+" | "+c_grade+" | "+c_division+" | "+c_year);//c = Current

                System.out.println("---------------------------------------------------------");
                System.out.print("Enter new Name / Leave balnk is no chages ");
                String n_name=br.readLine();
                if(n_name.isEmpty())
                {
                    n_name=c_name;
                }
                System.out.print("Enter new Grade / Leave balnk is no chages ");
                String n_grade=br.readLine();
                if(n_grade.isEmpty())
                {
                    n_grade=c_grade;
                }

                System.out.print("Enter new Division / Leave balnk is no chages ");
                String n_division=br.readLine();
                if(n_division.isEmpty())
                {
                    n_division=c_division;
                }

                System.out.print("Enter new Year / Leave balnk is no chages ");
                String n_year=br.readLine();
                if(n_year.isEmpty())
                {
                    n_year=c_year;
                }

                try(PreparedStatement pts=conn.prepareStatement(updatesql)) 
                {
                    pts.setString(1, n_name);
                    pts.setString(2, n_grade);
                    pts.setString(3, n_division);
                    pts.setString(4, n_year);
                    pts.setInt(5, roll);
                    int ar=pts.executeUpdate();
                    if(ar>0)
                    {
                        System.out.println("Student Details Updated Successfully");
                    }
                    else
                    {
                        System.out.println("Failed to Update Student Details");
                    }
                } catch (Exception e) {
                    
                }

            }
            else
            {
                System.out.println("No Student Found witjh This Id "+ roll);
            }
        } catch (Exception e) {
            System.out.println("database error");
            e.printStackTrace();
        }
    }


    public void closeConnection() throws Exception    //to close database connection
    {
        if(conn!=null&& !conn.isClosed())
        {
            conn.close();
            System.out.println("connection closed !");
        }
    }

    public void call() throws Exception
    {
        int choice;
        do
        {
            databaseConnectivity();
            System.out.println("Enter 1 for add Students ");
            System.out.println("Enter 2 for Display all Students Details ");
            System.out.println("Enter 3 for Detete Student ");
            System.out.println("Enter 4 for Search Student ");
            System.out.println("Enter 5 for Update Student ");
            System.out.println("Enter 0 for Exit : ");
            System.out.print("Enter your Choice : ");
             choice=Integer.parseInt(br.readLine());
           switch (choice) 
           {
            case 1:
                      addStudentDetails();
                break;
            case 2:
                      getStudentdetails();
               break;
            case 3:
                       deleteStudentDetails();
               break;
            case 4:
                       searchStudent();
                break;
            case 5:
                       updateStudentDetails();
                break;
            default:
                       System.out.println("Enter valid Choice ");
                break;
          }
        }while(choice!=0);
        closeConnection();
    }
}
public class StudentmanagementSystem
{
   public static void main(String[] args) throws Exception
   {
   
     Student s=new Student();
    s.call();
     
   } 
}
