import java.util.*;

class ThingsObject {
	private String thingName;
	private int thingPrice;
	//제고
	private int thingInventory;
	
	public ThingsObject(String thingName, int thingPrice, int thingInventory) {
		this.thingName = thingName;
		this.thingPrice = thingPrice;
		this.thingInventory = thingInventory;
	}
	
	public String getThingName() {
		return thingName;
	}
	
	public int getThingPrice() {
		return thingPrice;
	}
	
	public int getThingInventory() {
		return thingInventory;
	}
	
	public void setThingName(String thingName) {
		this.thingName = thingName;
	}
	
	public void setThingPrice(int thingPrice) {
		this.thingPrice = thingPrice;
	}
	
	public void setThingInventory(int thingInventory) {
		this.thingInventory = thingInventory;
	}
	
}

public class Main {
    public static void main(String[] args) {
			ArrayList<ThingsObject> thingsObjectArray = new ArrayList<ThingsObject>();
			thingsObjectArray.add(new ThingsObject("사료", 10000, 100));
			thingsObjectArray.add(new ThingsObject("사료2", 100002, 200));
			System.out.println(thingsObjectArray.get(0).getThingName() + " " + 
			thingsObjectArray.get(0).getThingPrice() + "원 " + 
			thingsObjectArray.get(0).getThingInventory() + "개");
      int arrayNum = 0;

		//상품 번호 유효성 검사
		if (arrayNum < 0 || arrayNum >= thingsObjectArray.size() || thingsObjectArray.get(arrayNum) == null) {
			System.out.println("존재하지 않는 상품입니다.");
			return;
		}

		thingsObjectArray.remove(arrayNum);

		for (int i = 0; i < thingsObjectArray.size(); i++) {
			System.out.println(thingsObjectArray.get(i).getThingName() + " " + 
					thingsObjectArray.get(i).getThingPrice() + "원 " + 
					thingsObjectArray.get(i).getThingInventory() + "개");
		}
    }
}
