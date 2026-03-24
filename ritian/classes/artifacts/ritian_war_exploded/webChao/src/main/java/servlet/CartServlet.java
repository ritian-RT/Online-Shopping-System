package main.java.servlet;

import main.java.dao.ItemsDao;
import main.java.entity.Cart;
import main.java.entity.Items;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CartServlet")
public class CartServlet extends HttpServlet {
    private final ItemsDao idao = new ItemsDao();  // 创建 ItemsDao 对象，用于访问商品数据

    // 处理 POST 请求
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        response.setContentType("text/html;charset=utf-8");  // 设置响应内容类型为 HTML 和字符集为 UTF-8
        System.out.println("购物车Servelet生成服务开始");

        // 检查用户是否已登录
        if (request.getSession().getAttribute("userid") == null) {
            System.out.println("请先登录");
            try {
                request.getRequestDispatcher("/login.jsp").forward(request, response);  // 跳转到登录页面
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            // 获取用户ID
            String uid = (String) request.getSession().getAttribute("userid");
            System.out.println("获得用户ID为" + uid);

            // 如果用户会话中没有购物车，创建新的购物车
            if (request.getSession().getAttribute("cart") == null) {
                System.out.println("未发现购物车，创建新购物车");
                Cart cart1 = new Cart(uid);  // 创建购物车对象
                System.out.println("创建购物车uuid为" + cart1);
                request.getSession().setAttribute("cart", cart1);  // 将购物车存入 session
                System.out.println("购物车存入Session");
            }

            // 获取请求参数中的动作指令
            String action = request.getParameter("action");
            System.out.println("获取购物车动作指令成功，为" + action);

            // 如果没有指定动作，直接打开购物车页面
            if (action == null) {
                System.out.println("购物车没有命令，直接打开购物车");
                try {
                    request.getRequestDispatcher("/cart.jsp").forward(request, response);  // 跳转到购物车页面
                } catch (Exception e) {
                    System.out.println("CartServelet77行直接打开购物车出现错误" + e.getMessage());
                }
            } else {
                // 根据动作执行相应操作
                if (action.equals("add")) {
                    System.out.println("接收到加入命令");
                    try {
                        addToCart(request);  // 执行加入购物车操作
                    } catch (Exception e) {
                        System.out.println("加入出现错误，错误信息 " + e.getMessage());
                    } finally {
                        try {
                            request.getRequestDispatcher("/products_details.jsp").forward(request, response);  // 跳转到商品详情页面
                        } catch (Exception e) {
                            System.out.println("添加商品后的转回页面出现错误，错误信息 " + e.getMessage());
                        }
                    }
                } else if (action.equals("delete")) {
                    System.out.println("接收到清空命令");
                    try {
                        deleteFromCart(request);  // 执行删除购物车操作
                    } catch (Exception e) {
                        System.out.println("删除出现错误，错误信息 " + e.getMessage());
                        throw new RuntimeException(e);
                    } finally {
                        try {
                            request.getRequestDispatcher("/cart.jsp").forward(request, response);  // 跳转到购物车页面
                        } catch (Exception e) {
                            System.out.println("删除商品后的转回页面出现错误，错误信息 " + e.getMessage());
                        }
                    }
                }
            }
        }
    }

    // 处理 GET 请求，直接调用 doPost 方法处理
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        doPost(request, response);
    }

    // 将商品添加到购物车
    private void addToCart(HttpServletRequest request) {
        if (request.getSession().getAttribute("cart") == null) {
            System.out.println("发生错误，CartServelet处发现购物车不存在");
        }
        System.out.println("加入购物车函数");

        // 获取商品ID和数量
        String id = request.getParameter("id");
        System.out.println("获取商品信息" + id);
        double number = Double.parseDouble(request.getParameter("num"));
        System.out.println("获取商品数目" + number);

        // 获取商品对象
        main.java.entity.Items item = idao.getItemsById(id);
        System.out.println("获取商品对象UUID" + item.toString());

        // 获取购物车并将商品添加到购物车
        Cart cart = (Cart) request.getSession().getAttribute("cart");
        System.out.println("获得购物车UUID " + cart.toString() + cart.show());
        cart.add(item, number);  // 将商品添加到购物车
        System.out.println("购物车添加商品成功");
    }

    // 从购物车中删除商品
    private void deleteFromCart(HttpServletRequest request) {
        Cart cart = (Cart) request.getSession().getAttribute("cart");
        cart.delete();  // 删除购物车中的所有商品
    }
}
