package main.things;

import java.util.*;

public class ThingsObjectQuery {
    public void addThingsObject(ArrayList<ThingsObject> thingsObjectArray, Scanner sc) {
        System.out.println("추가할 상품명을 입력하세요");
        String thingName = sc.next();

        System.out.println("상품 가격을 입력하세요");
        int thingPrice = sc.nextInt();

        System.out.println("상품 재고를 입력하세요");
        int thingInventory = sc.nextInt();

        thingsObjectArray.add(new ThingsObject(thingName, thingPrice, thingInventory));


        System.out.println("상품이 추가되었습니다.");

        for (int i = 0; i < thingsObjectArray.size(); i++) {
            System.out.println((i + 1) + ". " + thingsObjectArray.get(i).getThingName() + " " +
                    thingsObjectArray.get(i).getThingPrice() + "원 " +
                    thingsObjectArray.get(i).getThingInventory() + "개");
        }

    }

    public void modifyThingsObject(ArrayList<ThingsObject> thingsObjectArray, Scanner sc) {
        System.out.println("수정할 상품 번호를 입력하세요");
        int arrayNum = sc.nextInt() - 1;

        //상품 번호 유효성 검사
        if (arrayNum < 0 || arrayNum >= thingsObjectArray.size() || thingsObjectArray.get(arrayNum) == null) {
            System.out.println("존재하지 않는 상품입니다.");
            return;
        }

        System.out.println("상품명의 수정값을 입력하세요");
        String thingName = sc.next();
        thingsObjectArray.get(arrayNum).setThingName(thingName);

        System.out.println("상품 가격의 수정값을 입력하세요");
        int thingPrice = sc.nextInt();
        thingsObjectArray.get(arrayNum).setThingPrice(thingPrice);

        System.out.println("상품 재고의 수정값을 입력하세요");
        int thingInventory = sc.nextInt();
        thingsObjectArray.get(arrayNum).setThingInventory(thingInventory);

        for (int i = 0; i < thingsObjectArray.size(); i++) {
            System.out.println(thingsObjectArray.get(i).getThingName() + " " +
                    thingsObjectArray.get(i).getThingPrice() + "원 " +
                    thingsObjectArray.get(i).getThingInventory() + "개");
        }
    }

    public void buyThingsObject(ArrayList<ThingsObject> thingsObjectArray, Scanner sc) {
        System.out.println("구매할 상품 번호를 입력하세요");
        int arrayNum = sc.nextInt() - 1;

        //상품 번호 유효성 검사
        if (arrayNum < 0 || arrayNum >= thingsObjectArray.size() || thingsObjectArray.get(arrayNum) == null) {
            System.out.println("존재하지 않는 상품입니다.");
            return;
        }

        System.out.println("구매하실 개수를 입력하세요");
        int buyCount = sc.nextInt();

        thingsObjectArray.get(arrayNum).setThingInventory(thingsObjectArray.get(arrayNum).getThingInventory() - buyCount);

        System.out.println(thingsObjectArray.get(arrayNum).getThingPrice() * buyCount + "원입니다. 입금해 주세요");

        System.out.println("1.\t" + thingsObjectArray.get(arrayNum).getThingName() + "\t" + thingsObjectArray.get(arrayNum).getThingPrice()
                + "원\t" + thingsObjectArray.get(arrayNum).getThingInventory() + "개");
    }

    public void removeThingsObject(ArrayList<ThingsObject> thingsObjectArray, Scanner sc) {
        System.out.println("삭제할 상품 번호를 입력하세요");
        int arrayNum = sc.nextInt() - 1;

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
