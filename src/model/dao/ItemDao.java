package model.dao;

import model.dto.ItemDto;

import java.sql.*;
import java.util.ArrayList;

public class ItemDao {
    private ItemDao(){ connect(); }
    private static final ItemDao instance = new ItemDao();
    public static ItemDao getInstance(){ return instance; }

    //DB 설정
    private String url = "jdbc:mysql://localhost:3306/itemtrade";
    private String user = "root"; private String pw = "1234";

    private Connection conn;

    private void connect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pw);
            System.out.println("[준비] 데이터베이스 연동 성공");
        }catch ( Exception e ){
            System.out.println("[경고] 데이터베이스 연동 실패 : 관리자에게 문의");
        }
    }

    //등록 기능
    public boolean addPost(String nickname, String pname, String comment, int price, String password, String phone){
        try {
            String sql = "insert into items(nickname, pname, comment, price, password, phone, isOnSale) values(?, ?, ?, ?, ?, ?, true)";
            PreparedStatement ps = conn.prepareStatement( sql );
            ps.setString(1, nickname); ps.setString(2, pname);
            ps.setString(3, comment); ps.setInt(4, price);
            ps.setString(5, password); ps.setString(6, phone);

            int count = ps.executeUpdate();
            if( count == 1){ return true; }
            else{ return false; }
        }catch ( SQLException e ){
            System.out.println("[시스템오류] SQL 문법 문제 발생");
        }
        return false;
    }

    //전체 물품 조회 기능
    public ArrayList<ItemDto> findAllPost(){
        ArrayList<ItemDto> items = new ArrayList<>();
        try {
            String sql = "select * from items order by addDate desc";
            PreparedStatement ps = conn.prepareStatement( sql );

            ResultSet rs = ps.executeQuery();
            while( rs.next() ){
                int ino = rs.getInt("ino"); String pname = rs.getString("pname");
                String comment = rs.getString("comment"); int price = rs.getInt("price");
                String nickname = rs.getString("nickname"); String addDate = rs.getString("addDate");
                boolean isOnSale = rs.getBoolean("isOnSale"); String phone = rs.getString("phone");

                ItemDto item = new ItemDto(ino, nickname, pname, comment, price, phone, addDate, isOnSale);
                items.add( item );
            }
            if( items != null){ return items; }
            else{ return null; }
        }catch ( SQLException e ){
            System.out.println("[시스템오류] SQL 문법 문제 발생");
        }
        return items;
    }
    //비밀번호와 제품이 일치하는 비밀번호가 있는지 확인하는 기능
    public boolean isItem(String password, int ino){
        try{
            String sql = "select COUNT(*) from items where password = ? AND ino = ? ";
            PreparedStatement ps = conn.prepareStatement( sql );

            ps.setString(1, password); ps.setInt(2, ino);

            ResultSet rs = ps.executeQuery();
            int count = 0;
            while( rs.next() ){
                count++;
            }
            if( count == 1){ return true; }
            else{ return false; }
        }catch ( SQLException e ){
            System.out.println("[시스템오류] SQL 문법 문제 발생");
        }
        return false;
    }

    //물품 정보 수정 기능
    public boolean updatePost(String password, int ino, String pname, String comment, int price, String phone, boolean isOnSale){
        try {
            String sql = "update items set pname = ?, comment = ?, price = ?, phone = ?, isOnSale = ? where password = ? AND ino = ?";
            PreparedStatement ps = conn.prepareStatement( sql );

            ps.setString(1, pname); ps.setString(2, comment);
            ps.setInt(3, price); ps.setString(4, phone);
            ps.setBoolean(5, isOnSale); ps.setString(6, password);
            ps.setInt(7, ino);

            int count = ps.executeUpdate();
            if( count == 1){ return true; }
            else{ return false; }
        }catch ( SQLException e ){
            System.out.println("[시스템오류] SQL 문법 문제 발생");
        }
        return false;
    }

    //등록 물품 삭제 기능
    public boolean deletePost(String password, int ino){
        try {
            String sql = "delete from items where password = ? AND ino = ?";
            PreparedStatement ps = conn.prepareStatement( sql );

            ps.setString(1, password); ps.setInt(2, ino);

            int count = ps.executeUpdate();
            if( count == 1){ return true; }
            else{ return false; }
        }catch ( SQLException e ){
            System.out.println("[시스템오류] SQL 문법 문제 발생");
        }
        return false;
    }
}
