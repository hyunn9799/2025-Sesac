package com.hw1.view;

import com.hw1.controller.LibraryManager;
import com.hw1.model.dto.Book;
import com.hw1.model.dto.Member;

import java.util.Scanner;

public class LibraryMenu {
    LibraryManager lm = new LibraryManager();
    Scanner sc = new Scanner(System.in);

    public void mainMenu() {
        System.out.print("이름을 입력하세요: ");
        String name = sc.nextLine();

        System.out.print("나이를 입력하세요: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("성별을 입력하세요 (M/F): ");
        char gender = sc.nextLine().toUpperCase().charAt(0);

        Member mem = new Member(name, age, gender);

        lm.insertMember(mem);
        System.out.println("회원 정보가 성공적으로 저장되었습니다.");

        while (true) {
            System.out.println("\n===== 메뉴 =====");
            System.out.println("1. 마이페이지");
            System.out.println("2. 도서 전체 조회");
            System.out.println("3. 도서 검색");
            System.out.println("4. 도서 대여하기");
            System.out.println("0. 프로그램 종료하기");
            System.out.print("메뉴 선택: ");

            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("\n=== 마이페이지 ===");
                    Member mymember = lm.myInfo();
                    if (mymember != null) {
                        System.out.println(mymember.toString());
                    } else {
                        System.out.println("회원 정보가 존재하지 않습니다.");
                    }
                    break;
                case 2:
                    selectAll();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    rentBook();
                    break;
                case 0:
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;
                default:
                    System.out.println("잘못된 메뉴 번호입니다. 다시 입력해주세요.");
            }
        }
    }

    public void selectAll() {
        Book[] booklist = lm.selectAll();
        System.out.println("\n=== 도서 전체 목록 ===");

        for (Book book : booklist) {
            System.out.println(book.toString());

        }
    }

    public void searchBook() {
        System.out.println("\n=== 도서 검색 ===");
        System.out.print("검색할 제목 키워드를 입력하세요: ");
        String keyword = sc.nextLine();
        Book[] resultlist = lm.searchBook(keyword);

        System.out.println("\n=== 검색 결과 ===");
        if (resultlist == null) {
            System.out.println("검색 결과가 없습니다.");
        } else {
            boolean found = false;
            for (Book book : resultlist) {
                if (book != null) {
                    System.out.println(book.toString());
                    found = true;
                }
            }

        }
    }

    public void rentBook() {
        System.out.println("\n=== 도서 대여 ===");
        System.out.print("대여할 도서의 인덱스를 입력하세요: ");
        int bookid = sc.nextInt();
        sc.nextLine();
        int result = lm.rentBook(bookid);

        if (result == 0) {
            System.out.println("성공적으로 대여되었습니다.");
        } else if (result == 1) {
            System.out.println("나이 제한으로 대여할 수 없습니다.");
        } else if (result == 2) {
            System.out.println("성공적으로 대여되었으나, 요리학원 쿠폰이 발급되었습니다.");
        } else {
            System.out.println("대여 처리 중 알 수 없는 오류가 발생했습니다. (코드: " + result + ")");
        }
    }
}
