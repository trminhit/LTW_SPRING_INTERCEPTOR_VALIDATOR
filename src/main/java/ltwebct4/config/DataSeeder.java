package ltwebct4.config;

import ltwebct4.entity.Category;
import ltwebct4.entity.Product;
import ltwebct4.entity.User;
import ltwebct4.repository.CategoryRepository;
import ltwebct4.repository.ProductRepository;
import ltwebct4.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepo,
                                   CategoryRepository categoryRepo,
                                   ProductRepository productRepo) {
        return args -> {
            // Chỉ tạo dữ liệu nếu bảng User chưa có gì
            if (userRepo.count() == 0) {
                System.out.println(">>> ĐANG KHỞI TẠO DỮ LIỆU MẪU (SEED DATA)...");

                // 1. Tạo Category trước
                Category catLaptop = new Category();
                catLaptop.setName("Laptop & Macbook");
                catLaptop.setImages("https://example.com/laptop.jpg");

                Category catPhone = new Category();
                catPhone.setName("Điện thoại");
                catPhone.setImages("https://example.com/phone.jpg");

                Category catFashion = new Category();
                catFashion.setName("Thời trang");
                catFashion.setImages("https://example.com/shirt.jpg");


                categoryRepo.saveAll(List.of(catLaptop, catPhone, catFashion));
                // 2. Tạo User (Admin & User thường)
                // Admin
                User admin = new User();
                admin.setUsername("admin");
                admin.setFullName("Quản Trị Viên");
                admin.setEmail("admin@gmail.com");
                admin.setPassword("123456"); // Mật khẩu demo
                admin.setPhone("0909999999");
                admin.setRole("ADMIN");
                // Admin quản lý danh mục Laptop
                Set<Category> adminCats = new HashSet<>();
                adminCats.add(catLaptop);
                adminCats.add(catPhone);
                admin.setCategories(adminCats);

                // User thường
                User user = new User();
                user.setUsername("user");
                user.setFullName("Nguyễn Văn A");
                user.setEmail("user01@gmail.com");
                user.setPassword("123456");
                user.setPhone("0909111222");
                user.setRole("USER");
                // User quan tâm thời trang
                Set<Category> userCats = new HashSet<>();
                userCats.add(catFashion);
                user.setCategories(userCats);

                // Lưu User
                userRepo.saveAll(List.of(admin, user));

                // 3. Tạo Product (Gán cho User đăng bán)
                Product p1 = new Product();
                p1.setTitle("MacBook Pro M3 Max");
                p1.setPrice(65000000.0);
                p1.setQuantity(10);
                p1.setDescription("Hàng chính hãng Apple, bảo hành 12 tháng.");
                p1.setUser(admin); // Admin đăng bán

                Product p2 = new Product();
                p2.setTitle("iPhone 15 Pro");
                p2.setPrice(28000000.0);
                p2.setQuantity(20);
                p2.setDescription("Titan tự nhiên, 256GB.");
                p2.setUser(admin);

                Product p3 = new Product();
                p3.setTitle("Áo Thun Local Brand");
                p3.setPrice(350000.0);
                p3.setQuantity(100);
                p3.setDescription("Cotton 100%, thoáng mát.");
                p3.setUser(user); // User đăng bán

                // Lưu Product
                productRepo.saveAll(List.of(p1, p2, p3));

                System.out.println(">>> KHỞI TẠO DỮ LIỆU HOÀN TẤT! <<<");
                System.out.println(">>> Tài khoản Admin: admin / 123456");
                System.out.println(">>> Tài khoản User:  user01 / 123456");
            }
        };
    }
}