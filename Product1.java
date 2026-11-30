abstract class Product1{
    int productId;
    String productName;
    double price;
    abstract double calculateDiscount();
}
class Electronics extends Product1{
    double calculateDiscount(){
        return price*0.10;
    }
    public static void main(String[] args){
        Electronics e=new Electronics();
        e.productId=101;
        e.productName="Laptop";
        e.price=908700;
        double discount=e.calculateDiscount();
        double finalPrice=e.price-discount;
        System.out.println("Original Price: "+e.price);
        System.out.println("Discount: "+discount);
        System.out.println("Final Price: "+finalPrice);
    }
}