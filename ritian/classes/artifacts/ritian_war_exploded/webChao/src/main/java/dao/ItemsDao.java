package main.java.dao;
import main.java.entity.Items;
import main.java.util.DBHelper;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemsDao {

    /**
     * 将查询结果集中的数据读取到 Items 对象中
     *
     * @param rs 查询结果集
     * @param once 是否仅读取第一条记录
     * @return 返回包含 Items 对象的列表
     * @throws SQLException SQL 异常
     */
    public ArrayList<Items> ItemsReader(ResultSet rs, boolean once) throws SQLException {
        ArrayList<Items> list = new ArrayList<>();  // 用于存储结果集中的 Items 对象
        while (rs.next()) {  // 遍历结果集
            // 创建 Items 对象并添加到列表中
            list.add(
                    new Items(
                            rs.getString("goods_id"),       // 获取商品ID
                            rs.getString("goods_name"),     // 获取商品名称
                            rs.getString("goods_describe"), // 获取商品描述
                            rs.getFloat("amount"),          // 获取商品数量
                            rs.getFloat("price"),           // 获取商品价格
                            rs.getString("vendor_id"),     // 获取供应商ID
                            rs.getDate("listing_time"),     // 获取商品上架时间
                            rs.getFloat("goods_score"),     // 获取商品评分
                            rs.getInt("goods_status"),      // 获取商品状态
                            rs.getString("unit"),           // 获取商品单位
                            rs.getString("head_photo")      // 获取商品主图
                    )
            );
            if (once) {
                break;  // 如果 once 为 true，则只读取一条记录后跳出循环
            }
        }
        return list;  // 返回包含 Items 对象的列表
    }

    /**
     * 获取所有商品
     *
     * @param nums 要获取的商品数量，如果为 -1 则返回所有商品
     * @return 商品列表
     */
    public ArrayList<Items> getAllItems(int nums) {
        PreparedStatement stmt;
        try {
            // 根据 nums 的值来确定 SQL 语句
            if (nums == -1) {
                stmt = DBHelper.getSQL(34);  // 获取查询所有商品的 SQL 语句
            } else {
                stmt = DBHelper.getSQL(47);  // 获取查询限定数量商品的 SQL 语句
                stmt.setInt(1, nums);  // 设置查询的数量
            }
            ResultSet rs = stmt.executeQuery();  // 执行查询操作
            return ItemsReader(rs, false);  // 读取查询结果并返回商品列表
        } catch (Exception e) {
            System.out.println(e.getMessage());  // 捕获异常并打印错误信息
        }
        return null;  // 如果发生异常，返回 null
    }

    /**
     * 根据商品ID获取商品信息
     *
     * @param id 商品ID
     * @return 对应的商品对象，如果未找到则返回 null
     */
    public Items getItemsById(String id) {
        try {
            PreparedStatement stmt = DBHelper.getSQL(39);  // 获取根据商品ID查询商品的 SQL 语句
            stmt.setString(1, id);  // 设置查询的商品ID
            ResultSet rs = stmt.executeQuery();  // 执行查询操作
            return ItemsReader(rs, true).get(0);  // 读取查询结果并返回第一个商品对象
        } catch (Exception err) {
            System.out.println(err.getMessage());  // 捕获异常并打印错误信息
        }
        return null;  // 如果发生异常，返回 null
    }
}
