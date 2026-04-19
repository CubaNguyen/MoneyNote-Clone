package com.d22cqcn01n.myapplication.models;


public class Category {
    private int id;
    private String name;
    private int type; // 1 là Thu, 0 là Chi
    private String iconName; // MỚI: Lưu tên icon (vd: "ic_food")
    private String colorHex; // MỚI: Lưu mã màu (vd: "#FF5733")
    // Constructor rỗng (bắt buộc phải có khi làm việc với SQLite/Firebase)
    public Category() {}

    public Category(int id, String name, int type, String iconName, String colorHex) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.iconName = iconName;
        this.colorHex = colorHex;
    }

    public Category(String name, int type, String iconName, String colorHex) {
        this.name = name;
        this.type = type;
        this.iconName = iconName;
        this.colorHex = colorHex;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getType() { return type; }
    public void setType(int type) { this.type = type; }
    public String getIconName() { return iconName; }
    public void setIconName(String iconName) { this.iconName = iconName; }
    public String getColorHex() { return colorHex; }
    public void setColorHex(String colorHex) { this.colorHex = colorHex; }
}