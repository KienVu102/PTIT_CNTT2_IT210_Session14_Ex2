package com.example.session14_ex2;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new Exception("Báo lỗi: Đơn hàng " + orderId + " không tồn tại!");
            }

            System.out.println("=> Đang xử lý cập nhật trạng thái đơn hàng...");
            order.setStatus("CANCELLED");
            session.merge(order);

            System.out.println("=> Đang xử lý hoàn số lượng vào kho...");
            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Báo lỗi: Sản phẩm trong đơn hàng không tồn tại trong CSDL!");
            }
            product.setStock(product.getStock() + order.getQuantity());
            session.merge(product);

            transaction.commit();
            System.out.println("=> THÀNH CÔNG: Đã hủy đơn hàng " + orderId + " và hoàn trả tồn kho!");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("=> ROLLBACK: Đã khôi phục dữ liệu an toàn.");
            }
            System.out.println("=> QUÁ TRÌNH HỦY ĐƠN THẤT BẠI: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}