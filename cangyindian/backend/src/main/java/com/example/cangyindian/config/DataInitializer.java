package com.example.cangyindian.config;

import com.example.cangyindian.entity.*;
import com.example.cangyindian.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    @Autowired
    private TableInfoService tableInfoService;

    @Override
    public void run(String... args) throws Exception {
        createTables();

        if (categoryService.count() == 0) {
            Category hot = new Category();
            hot.setCategoryName("热菜");
            categoryService.save(hot);

            Category cold = new Category();
            cold.setCategoryName("凉菜");
            categoryService.save(cold);

            Category drink = new Category();
            drink.setCategoryName("饮品");
            categoryService.save(drink);

            Category staple = new Category();
            staple.setCategoryName("主食");
            categoryService.save(staple);
        }

        if (userService.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setRole(1);
            admin.setPhone("13800138000");
            admin.setPoints(0);
            userService.save(admin);

            User user1 = new User();
            user1.setUsername("user1");
            user1.setPassword("user123");
            user1.setRole(0);
            user1.setPhone("13900139001");
            user1.setPoints(100);
            userService.save(user1);

            User user2 = new User();
            user2.setUsername("user2");
            user2.setPassword("user123");
            user2.setRole(0);
            user2.setPhone("13900139002");
            user2.setPoints(50);
            userService.save(user2);
        }

        if (dishService.count() == 0) {
            Dish dish1 = new Dish();
            dish1.setCategoryId(1);
            dish1.setDishName("宫保鸡丁");
            dish1.setPrice(BigDecimal.valueOf(38.00));
            dish1.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=kung%20pao%20chicken%20Chinese%20dish&image_size=square");
            dish1.setStatus(1);
            dish1.setStock(50);
            dish1.setRemark("微辣");
            dishService.save(dish1);

            Dish dish2 = new Dish();
            dish2.setCategoryId(1);
            dish2.setDishName("鱼香肉丝");
            dish2.setPrice(BigDecimal.valueOf(32.00));
            dish2.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=fish%20fragrant%20shredded%20pork%20Chinese%20dish&image_size=square");
            dish2.setStatus(1);
            dish2.setStock(50);
            dish2.setRemark("酸甜辣");
            dishService.save(dish2);

            Dish dish3 = new Dish();
            dish3.setCategoryId(1);
            dish3.setDishName("红烧肉");
            dish3.setPrice(BigDecimal.valueOf(48.00));
            dish3.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=braised%20pork%20belly%20Chinese%20dish&image_size=square");
            dish3.setStatus(1);
            dish3.setStock(30);
            dish3.setRemark("肥而不腻");
            dishService.save(dish3);

            Dish dish4 = new Dish();
            dish4.setCategoryId(2);
            dish4.setDishName("凉拌黄瓜");
            dish4.setPrice(BigDecimal.valueOf(12.00));
            dish4.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cold%20cucumber%20salad%20Chinese%20appetizer&image_size=square");
            dish4.setStatus(1);
            dish4.setStock(100);
            dish4.setRemark("清爽");
            dishService.save(dish4);

            Dish dish5 = new Dish();
            dish5.setCategoryId(2);
            dish5.setDishName("夫妻肺片");
            dish5.setPrice(BigDecimal.valueOf(28.00));
            dish5.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Fu%20Qi%20Fei%20Pian%20Sichuan%20beef%20salad&image_size=square");
            dish5.setStatus(1);
            dish5.setStock(40);
            dish5.setRemark("麻辣");
            dishService.save(dish5);

            Dish dish6 = new Dish();
            dish6.setCategoryId(3);
            dish6.setDishName("可乐");
            dish6.setPrice(BigDecimal.valueOf(8.00));
            dish6.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cola%20drink%20in%20glass&image_size=square");
            dish6.setStatus(1);
            dish6.setStock(200);
            dish6.setRemark("冰");
            dishService.save(dish6);

            Dish dish7 = new Dish();
            dish7.setCategoryId(3);
            dish7.setDishName("雪碧");
            dish7.setPrice(BigDecimal.valueOf(8.00));
            dish7.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Sprite%20lemon%20lime%20drink%20in%20glass&image_size=square");
            dish7.setStatus(1);
            dish7.setStock(200);
            dish7.setRemark("冰");
            dishService.save(dish7);

            Dish dish8 = new Dish();
            dish8.setCategoryId(4);
            dish8.setDishName("米饭");
            dish8.setPrice(BigDecimal.valueOf(3.00));
            dish8.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20rice%20Chinese%20food&image_size=square");
            dish8.setStatus(1);
            dish8.setStock(500);
            dish8.setRemark("白米饭");
            dishService.save(dish8);

            Dish dish9 = new Dish();
            dish9.setCategoryId(4);
            dish9.setDishName("馒头");
            dish9.setPrice(BigDecimal.valueOf(2.00));
            dish9.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20bun%20Chinese%20mantou&image_size=square");
            dish9.setStatus(1);
            dish9.setStock(200);
            dish9.setRemark("白面馒头");
            dishService.save(dish9);
        }

        if (tableInfoService.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                TableInfo table = new TableInfo();
                table.setTableNo(i);
                table.setStatus(0);
                tableInfoService.save(table);
            }
        }
    }

    private void createTables() {
        try {
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "user_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(50) NOT NULL UNIQUE, " +
                    "password VARCHAR(100) NOT NULL, " +
                    "role INT NOT NULL DEFAULT 0, " +
                    "phone VARCHAR(20), " +
                    "points INT DEFAULT 0)");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE category (" +
                    "category_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "category_name VARCHAR(50) NOT NULL)");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE dish (" +
                    "dish_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "category_id INT, " +
                    "dish_name VARCHAR(100) NOT NULL, " +
                    "price DECIMAL(10,2) NOT NULL, " +
                    "image VARCHAR(255), " +
                    "status INT DEFAULT 1, " +
                    "stock INT DEFAULT 100, " +
                    "remark VARCHAR(255))");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE table_info (" +
                    "table_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "table_no INT NOT NULL, " +
                    "status INT DEFAULT 0)");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE orders (" +
                    "order_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user_id INT, " +
                    "table_id INT, " +
                    "order_type INT NOT NULL, " +
                    "total_price DECIMAL(10,2) NOT NULL, " +
                    "pay_status INT DEFAULT 0, " +
                    "order_status INT DEFAULT 0, " +
                    "create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "remark VARCHAR(255))");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE order_item (" +
                    "item_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "order_id INT NOT NULL, " +
                    "dish_id INT NOT NULL, " +
                    "dish_num INT NOT NULL, " +
                    "single_price DECIMAL(10,2) NOT NULL)");
        } catch (Exception e) {}

        try {
            jdbcTemplate.execute("CREATE TABLE reserve (" +
                    "reserve_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user_id INT NOT NULL, " +
                    "table_id INT NOT NULL, " +
                    "reserve_time TIMESTAMP NOT NULL, " +
                    "status INT DEFAULT 0, " +
                    "remark VARCHAR(255))");
        } catch (Exception e) {}
    }
}
