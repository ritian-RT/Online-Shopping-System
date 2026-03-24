package main.java.dao;

import main.java.entity.Cart_item;
import main.java.entity.Items;
import main.java.util.DBHelper;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class CartDao {
    // 获取指定用户的购物车列表
    public ArrayList<Cart_item> getCarts(String uid){
        PreparedStatement stmt;
        try {
            // 使用 DBHelper 获取SQL语句，第44条SQL语句用于获取指定用户的购物车信息
            stmt = DBHelper.getSQL(44);
            // 设置查询条件，即传入用户ID
            stmt.setString(1, uid);

            // 执行查询，返回结果集
            ResultSet rs = stmt.executeQuery();

            // 创建一个ArrayList来保存查询结果，返回用户的购物车项
            ArrayList<Cart_item> list = new ArrayList<>();
            // 遍历结果集，构建Cart_item对象，并加入列表
            while (rs.next()) {
                list.add(
                        new Cart_item(
                                rs.getString("out_cart_id"),   // 购物车ID
                                rs.getString("user_id"),       // 用户ID
                                rs.getString("goods_id"),      // 商品ID
                                rs.getString("goods_type_id"), // 商品类型ID
                                rs.getFloat("goods_number"),   // 商品数量
                                rs.getFloat("discount"),       // 商品折扣
                                rs.getFloat("actually_money")  // 商品实际支付金额
                        )
                );
            }
            // 返回用户购物车中的所有商品项
            return list;
        }
        catch (Exception e){
            // 异常处理，打印出错信息
            System.out.println("getCarts发生错误");
        }
        // 如果发生异常，返回空列表
        return null;
    }

    // 清空指定用户的购物车
    public void clearCarts(String uid){
        try {
            // 使用DBHelper获取SQL语句，第4条SQL语句用于删除指定用户的购物车记录
            PreparedStatement stmt = DBHelper.getSQL(4);
            // 设置查询条件，即传入用户ID
            stmt.setString(1, uid);
            stmt.executeQuery();
        }
        catch (Exception e){
            // 异常处理，打印出错信息
            System.out.println("clearCarts发生错误");
        }
    }

    // 向购物车添加商品项
    public void cartWriter(Items item, Double num, String uid, double discount){
        try {
            // 使用DBHelper获取SQL语句，第6条SQL语句用于将商品信息写入购物车
            PreparedStatement stmt = DBHelper.getSQL(6);
            // 设置SQL查询语句的参数
            stmt.setString(1, uid);          // 用户ID
            stmt.setString(2, item.getId()); // 商品ID
            stmt.setDouble(3, num);          // 商品数量
            stmt.setDouble(4, discount);     // 商品折扣

            // 打印出准备好的SQL查询语句，用于调试
            System.out.println("cartWriter查询语句为" + stmt);

            // 执行插入操作
            stmt.executeQuery();
        }
        catch (Exception e){
            // 异常处理，打印出错信息
            System.out.println("CartWriter发生错误，错误信息" + e.getMessage());
        }
    }
}
