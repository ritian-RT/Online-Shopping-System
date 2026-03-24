package main.java.entity;
import main.java.dao.CartDao;

import java.util.ArrayList;

public class Cart {
    private final CartDao cartDao;  // CartDao对象，用于与数据库进行交互
    private final String uid;  // 购物车所属用户的ID

    // 构造方法，初始化CartDao和uid
    public Cart(String uid){
        cartDao = new CartDao();  // 创建 CartDao 实例，负责数据库操作
        this.uid = uid;  // 购物车与用户ID关联
        System.out.println("创建uid为" + uid + "的购物车成功");
    }

    // 获取购物车中的商品列表
    public ArrayList<Cart_item> getGoods() {
        return cartDao.getCarts(this.uid);  // 从数据库获取与用户ID关联的购物车商品
    }

    // 计算购物车中所有商品的总价
    public double getTotalPrice() {
        double sum = 0;
        ArrayList<Cart_item> list = getGoods();  // 获取购物车商品
        for (Cart_item item : list) {
            sum += item.getPrice();  // 累加商品价格
        }
        return sum;  // 返回总价
    }

    // 向购物车中添加商品
    public void add(main.java.entity.Items item, double num) {
        this.cartDao.cartWriter(item, num, this.uid, 1);  // 将商品信息写入数据库
    }

    // 清空购物车
    public void delete() {
        this.cartDao.clearCarts(this.uid);  // 清空数据库中与该用户ID关联的所有购物车商品
    }

    // 显示购物车信息
    public String show() {
        return "购物车用户ID为" + this.uid;  // 返回购物车用户ID的字符串
    }
}
