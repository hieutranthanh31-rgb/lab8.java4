package com.slide1.Dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import com.slide1.Entity.User;
import com.slide1.Services.XJPA;

public class UserDao {
    private EntityManager em = XJPA.getEntityManager();

    // 1. Tìm theo ID
    public User findById(String id) {
        return em.find(User.class, id);
    }

    // 2. Tìm theo ID hoặc Email (Dùng cho Đăng nhập cực tiện - Lab 7)
    public User findByIdOrEmail(String usernameOrEmail) {
        try {
            String jpql = "SELECT u FROM User u WHERE u.id = :idOrEmail OR u.email = :idOrEmail";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("idOrEmail", usernameOrEmail);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    // 3. Lấy tất cả người dùng (Dùng cho trang Quản lý Admin)
    public List<User> findAll() {
        String jpql = "SELECT u FROM User u";
        TypedQuery<User> query = em.createQuery(jpql, User.class);
        return query.getResultList();
    }

    // 4. Thêm mới (Đăng ký tài khoản)
    public void create(User user) {
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    // 5. Cập nhật (Đổi mật khẩu / Chỉnh sửa hồ sơ - Lab 8)
    public void update(User user) {
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    // 6. Xóa người dùng (Dùng cho Admin)
    public void delete(String id) {
        try {
            User user = this.findById(id);
            if (user != null) {
                em.getTransaction().begin();
                em.remove(user);
                em.getTransaction().commit();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }
}