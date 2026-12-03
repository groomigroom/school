package main.things;

import java.util.Scanner;

public class ThingsObjectQuery {
	public void addThingsObject (ThingsObject[] thingsObjectArray, int count, Scanner sc) {
		System.out.println("추가할 상품명을 입력하세요");
		String thingName = sc.next();
		
		System.out.println("상품 가격을 입력하세요");
		int thingPrice = sc.nextInt();
		
		System.out.println("상품 재고를 입력하세요");
		int thingInventory = sc.nextInt();
		
		thingsObjectArray[count] =
				new ThingsObject(thingName, thingPrice, thingInventory);
		
		count++;
		
		System.out.println("상품이 추가되었습니다.");

	}
	
	public void modifyThingsObject (ThingsObject[] thingsObjectArray, Scanner sc) {
		System.out.println("수정할 상품 번호를 입력하세요");
		int arrayNum = sc.nextInt() - 1;
		
		System.out.println("상품명의 수정값을 입력하세요");
		String thingName = sc.next();
		thingsObjectArray[arrayNum].setThingName(thingName);
		
		System.out.println("상품 가격의 수정값을 입력하세요");
		int thingPrice = sc.nextInt();
		thingsObjectArray[arrayNum].setThingPrice(thingPrice);
		
		System.out.println("상품 재고의 수정값을 입력하세요");
		int thingInventory = sc.nextInt();
		thingsObjectArray[arrayNum].setThingInventory(thingInventory);
	}
}
