package main.things;

import java.util.Scanner;

public class ThingsObjectQuery {
	public int addThingsObject (ThingsObject[] thingsObjectArray, int count, Scanner sc) {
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
		
		return count;
	}
}
