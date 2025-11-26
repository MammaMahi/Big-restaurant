import com.sun.xml.internal.fastinfoset.util.StringArray;

public class Order {
    int OrderId=0;
    String  customer;
    StringArray items;
    int totalAmount;

    public Order(int OrderId, String  customer,StringArray items, int totalAmount){
        this.OrderId=OrderId;
        this.customer=customer;
        this.items=items;
        this.totalAmount=totalAmount;
    }


}

