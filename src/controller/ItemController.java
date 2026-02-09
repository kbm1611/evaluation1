package controller;

import model.dao.ItemDao;
import model.dto.ItemDto;

import java.util.ArrayList;

public class ItemController {
    private ItemController(){}
    private static final ItemController instance = new ItemController();
    public static ItemController getInstance(){ return instance; }

    private ItemDao itd = ItemDao.getInstance();

    // 등록기능
    public boolean addPost(String nickname, String pname, String comment, int price, String password, String phone){
        return itd.addPost(nickname, pname, comment, price, password, phone);
    }

    //전체 조회 기능
    public ArrayList<ItemDto> findAllPost(){
        return itd.findAllPost();
    }

    //수정 기능
    public boolean updatePost(String password, int ino, String pname, String comment, int price, String phone, boolean isOnSale){
        return itd.updatePost(password, ino, pname, comment, price, phone, isOnSale);
    }

    //삭제 기능
    public boolean deletePost(String password, int ino){
        return itd.deletePost(password, ino);
    }

    public boolean isItem(String password, int ino){
        return itd.isItem(password, ino);
    }
}
