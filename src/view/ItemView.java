package view;

import controller.ItemController;
import model.dto.ItemDto;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ItemView {
    private ItemView(){}
    private static final ItemView instance = new ItemView();
    public static ItemView getInstance(){ return instance; }

    private ItemController ic = ItemController.getInstance();
    private Scanner scan = new Scanner(System.in);

    //처음 실행 시 화면
    public void indexView(){
        for( ; ; ){

            try{
                System.out.println("======== 간편 중고거래 플랫폼 ========");
                System.out.println("1.물품 등록|2.물품 조회|3.물품 수정|4.물품 삭제");
                System.out.print("선택>"); int ch = scan.nextInt();

                if( ch == 1 ){ addPostView(); } //등록 - C
                else if( ch == 2 ){ findAllPostView(); } //전체 조회 - R
                else if( ch == 3 ){ updatePostView(); } //수정 - U
                else if( ch == 4 ){ deletePostView(); } //삭제 - D
                else{ System.out.println("[경고]없는 기능의 번호입니다."); }
            }catch ( InputMismatchException e2 ){
                System.out.println("[경고]잘못된 입력 방식 입니다. 다시 입력해주세요.");
                scan = new Scanner( System.in );
            } catch ( Exception e ){
                System.out.println("[시스템오류]알 수 없는 오류, 관리자에게 문의");
            }
        }
    }

    //등록 화면
    public void addPostView(){
        scan.nextLine();
        System.out.println("====물품 등록====");
        System.out.print("닉네임(30자 제한): "); String nickname = scan.nextLine();
        System.out.print("물품명(50자 제한): "); String pname = scan.nextLine();
        System.out.print("설명(500자 제한): "); String comment = scan.nextLine();
        System.out.print("가격: "); int price = scan.nextInt();
        scan.nextLine();
        System.out.print("비밀번호(등록용, 30자 제한): "); String password = scan.nextLine();
        System.out.print("연락처: "); String phone = scan.nextLine();

        boolean result = ic.addPost(nickname, pname, comment, price, password, phone);
        if( result ){ System.out.println("[안내]물품 등록 성공"); }
        else {System.out.println("[경고]물품 등록 실패"); }
    }

    //전체 조회 화면
    public void findAllPostView(){
        ArrayList<ItemDto> items = ic.findAllPost();

        System.out.println("====전체 물품 목록====");
        for(ItemDto item : items){
            String isSale;
            if(item.isOnsale()){ isSale = "판매중"; }
            else{ isSale = "판매완료"; }
            System.out.printf("물품번호: %d\n물품명: %s\n물품설명: %s\n가격: %d\n닉네임: %s\n등록일: %s\n판매여부: %s\n연락처: %s\n", item.getIno(), item.getPname(), item.getComment(), item.getPrice(), item.getNickname(), item.getAddDate(), isSale, item.getPhone());
            System.out.println("---------------------------");
        }
    }

    //수정 화면
    public void updatePostView(){
        scan.nextLine();
        System.out.println("====물품 수정====");
        System.out.print("비밀번호: "); String password = scan.nextLine();
        System.out.print("수정 할 물품 번호: "); int ino = scan.nextInt();
        if( ic.isItem(password, ino)){ //먼저 제품이 있는지 확인 후 입력
            scan.nextLine();
            System.out.print("물품명: "); String pname = scan.nextLine();
            System.out.print("설명: "); String comment = scan.nextLine();
            System.out.print("가격: "); int price = scan.nextInt();
            scan.nextLine();
            System.out.print("연락처: "); String phone = scan.nextLine();
            System.out.print("판매여부(판매중: true입력, 판매완료: false입력): "); boolean isOnSale = scan.nextBoolean();

            boolean result = ic.updatePost(password, ino, pname, comment, price, phone, isOnSale);
            if( result ){ System.out.println("[안내]물품 수정 성공"); }
            else {System.out.println("[경고]물품 수정 실패"); }
        }else{
            System.out.println("[경고]물품 수정 실패.");

        }
    }

    //삭제 화면
    public void deletePostView(){
        scan.nextLine();
        System.out.println("====물품 삭제====");
        System.out.print("비밀번호: "); String password = scan.nextLine();
        System.out.print("물품번호: "); int ino = scan.nextInt();

        boolean result = ic.deletePost(password, ino);
        if( result ){ System.out.println("[안내]물품 삭제 성공"); }
        else {System.out.println("[경고]물품 삭제 실패"); }
    }
}

