public class Food extends MenuItem{
    String spiceLevel;
    int preparationTime;


    public Food(String itemId, String name, int price, String category, String spiceLevel, int preparationTime) {
        super(itemId, name, price, category);
        this.spiceLevel=spiceLevel;
        this.preparationTime=preparationTime;
    }

    public String getDetails(){
        return "ID: " + itemId+ "Name: "+ name+ "Price: "+price+ "Category: " +category;
    }
}
