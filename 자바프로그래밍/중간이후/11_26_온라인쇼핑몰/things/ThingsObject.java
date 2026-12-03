package main.things;

public class ThingsObject {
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
