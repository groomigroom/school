package main;

import java.util.*;

import main.things.*;

public class Main {

    public static void main(String[] args) {
        boolean boolEnd = true;


        Scanner sc = new Scanner(System.in);
//        System.out.println("<구름이네 애견용품 온라인 쇼핑몰>");
//        System.out.println();
//        System.out.println("상품 목록");
//			System.out.println("상품 번호\t상품명\t가격\t재고");
//			System.out.println("1.\t사료\t10000원\t100개");
//			System.out.println("2.\t간식\t4000원\t1100개");
//			System.out.println("3.\t간식2\t5000원\t1200개");
//			System.out.println();
        ArrayList<ThingsObject> thingsObjectArray = new ArrayList<ThingsObject>();
        thingsObjectArray.add(new ThingsObject("사료", 10000, 100));
        while (boolEnd == true) {
            System.out.println("<구름이네 애견용품 온라인 쇼핑몰>");
            System.out.println();
            System.out.println("================[상품 목록]================");
            if (thingsObjectArray.size() != 0) {
                for (int i = 0; i < thingsObjectArray.size(); i++) {
                    System.out.println((i + 1) + ". " + thingsObjectArray.get(i).getThingName() + " " +
                            thingsObjectArray.get(i).getThingPrice() + "원 " +
                            thingsObjectArray.get(i).getThingInventory() + "개");
                }
            } else {
                System.out.println("등록된 상품이 없습니다.");
            }
            System.out.println();
            System.out.println("=============[메뉴를 선택해 주십시오.]=============");
            System.out.println("1. [상품 추가]");
            System.out.println("2. [상품 수정]");
            System.out.println("3. [상품 구매]");
            System.out.println("4. [상품 삭제]");
            System.out.println("5. [프로그램 종료]");

            try {
                int menuNum = sc.nextInt();
                ThingsObjectQuery thingsObjectQuery = new ThingsObjectQuery();
                if (menuNum == 1) {
                    System.out.println("================[상품 추가]================");
                    thingsObjectQuery.addThingsObject(thingsObjectArray, sc);
                } else if (menuNum == 2) {
                    System.out.println("================[상품 수정]================");
                    thingsObjectQuery.modifyThingsObject(thingsObjectArray, sc);
                } else if (menuNum == 3) {
                    System.out.println("================[상품 구매]================");
                    thingsObjectQuery.buyThingsObject(thingsObjectArray, sc);
                } else if (menuNum == 4) {
                    System.out.println("================[상품 삭제]================");
                    thingsObjectQuery.removeThingsObject(thingsObjectArray, sc);
                } else if (menuNum == 5) {
                    System.out.println("프로그램을 종료합니다. 또 이용해 주시면 감사하겠습니다.");
                    sc.close();
                    boolEnd = false;
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("1~5의 범위를 벗어난 숫자를 입력하셨습니다.1");
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("올바르지 않은 값을 입력하셨습니다.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("오류가 발생했습니다.");
                sc.nextLine();
            }

        }

    }

}
