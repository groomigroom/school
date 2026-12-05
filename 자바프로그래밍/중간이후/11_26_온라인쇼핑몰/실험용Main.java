import java.util.*;

class ThingsObject

public class Main {
    public static void main(String[] args) {
			ArrayList<ThingsObject> thingsObjectArray = new ArrayList<ThingsObject>();
			thingsObjectArray.add(new ThingsObject("사료", 10000, 100));
			System.out.println(thingsObjectArray.get(0).getThingName() + " " + 
			thingsObjectArray.get(0).getThingPrice() + "원 " + 
			thingsObjectArray.get(0).getThingInventory() + "개");
    }
}
