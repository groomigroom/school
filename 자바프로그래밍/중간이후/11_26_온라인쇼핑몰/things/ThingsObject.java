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
}
