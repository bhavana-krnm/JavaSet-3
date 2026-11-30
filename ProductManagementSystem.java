import java.sql.*;
import java.util.*;

class DBConnection{
    static String url="jdbc:mysql://localhost:3306/store_db";
    static String username="root";
    static String password="mysql@123Karanam";

    public static Connection DBC(){
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            return con;
        }
        catch(Exception e){
            System.out.println(e);
            return null;
        }
    }
}

public class ProductManagementSystem{

    public static void addProduct(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();

            System.out.print("Enter Product ID: ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Category: ");
            String category=sc.nextLine();

            System.out.print("Enter Price: ");
            double price=sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int quantity=sc.nextInt();

            String query="insert into products values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,category);
            ps.setDouble(4,price);
            ps.setInt(5,quantity);

            ps.executeUpdate();

            System.out.println("Product Added Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void viewProducts(){
        try{
            Connection con=DBConnection.DBC();

            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from products");

            while(rs.next()){
                System.out.println(
                    rs.getInt("product_id")+" "+
                    rs.getString("product_name")+" "+
                    rs.getString("category")+" "+
                    rs.getDouble("price")+" "+
                    rs.getInt("stock_quantity")
                );
            }

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void updateProduct(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();

            System.out.print("Enter Product ID: ");
            int id=sc.nextInt();

            System.out.print("Enter New Price: ");
            double price=sc.nextDouble();

            String query="update products set price=? where product_id=?";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setDouble(1,price);
            ps.setInt(2,id);

            ps.executeUpdate();

            System.out.println("Product Updated Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void deleteProduct(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();

            System.out.print("Enter Product ID: ");
            int id=sc.nextInt();

            String query="delete from products where product_id=?";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Product Deleted Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args){
        if(DBConnection.DBC()!=null){
        System.out.println("Database Connected!");
    }
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\n1.Add Product");
            System.out.println("2.View Products");
            System.out.println("3.Update Product");
            System.out.println("4.Delete Product");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}