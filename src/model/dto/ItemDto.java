package model.dto;

public class ItemDto {
    private int ino;
    private String nickname;
    private String pname;
    private String comment;
    private int price;
    private String password;
    private String phone;
    private String addDate;
    private boolean isOnsale;

    public ItemDto(int ino, String nickname, String pname, String comment, int price, String password, String phone, String addDate, boolean isOnsale) {
        this.ino = ino;
        this.nickname = nickname;
        this.pname = pname;
        this.comment = comment;
        this.price = price;
        this.password = password;
        this.phone = phone;
        this.addDate = addDate;
        this.isOnsale = isOnsale;
    }

    public ItemDto(int ino, String nickname, String pname, String comment, int price, String phone, String addDate, boolean isOnsale) { //물품 전체 조회 시 사용
        this.ino = ino;
        this.nickname = nickname;
        this.pname = pname;
        this.comment = comment;
        this.price = price;
        this.phone = phone;
        this.addDate = addDate;
        this.isOnsale = isOnsale;
    }
    public int getIno(){
        return ino;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPname() {
        return pname;
    }

    public String getComment() {
        return comment;
    }

    public int getPrice() {
        return price;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddDate() {
        return addDate;
    }

    public boolean isOnsale() {
        return isOnsale;
    }

    public void setIno(int ino){
        this.ino = ino;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setOnsale(boolean onsale) {
        isOnsale = onsale;
    }

    public void setAddDate(String addDate) {
        this.addDate = addDate;
    }

    @Override
    public String toString() {
        return "ItemDto{" +
                "ino=" + ino +
                ", nickname='" + nickname + '\'' +
                ", pname='" + pname + '\'' +
                ", comment='" + comment + '\'' +
                ", price=" + price +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", addDate='" + addDate + '\'' +
                ", isOnsale=" + isOnsale +
                '}';
    }
}
