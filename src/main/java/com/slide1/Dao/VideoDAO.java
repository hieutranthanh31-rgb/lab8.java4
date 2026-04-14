package com.slide1.Dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Date;
import com.slide1.Entity.Video;
import com.slide1.Entity.Favorite;
import com.slide1.Entity.User;
import com.slide1.Services.XJPA;

public class VideoDAO {

    // --- 1. TRUY VẤN CƠ BẢN ---
    public Video findById(String id) {
        EntityManager em = XJPA.getEntityManager();
        try {
            return em.find(Video.class, id);
        } finally {
            em.close();
        }
    }

    public List<Video> findAll() {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT v FROM Video v";
            return em.createQuery(jpql, Video.class).getResultList();
        } finally {
            em.close();
        }
    }

    // --- 2. HÀM TÌM KIẾM THEO TỪ KHÓA ---
    public List<Video> findByKeyword(String keyword) {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT v FROM Video v WHERE v.title LIKE :keyword";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setParameter("keyword", "%" + keyword + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // --- 3. CÁC HÀM CRUD ---
    public void create(Video entity) {
        EntityManager em = XJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    public void update(Video entity) {
        EntityManager em = XJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    public void delete(String id) {
        EntityManager em = XJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            Video entity = em.find(Video.class, id);
            if (entity != null) em.remove(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    // --- 4. LOGIC LIKE/UNLIKE ---
    public void toggleLike(User user, String videoId) {
        EntityManager em = XJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            Video video = em.find(Video.class, videoId);
            String jpql = "SELECT f FROM Favorite f WHERE f.user.id = :uid AND f.video.id = :vid";
            TypedQuery<Favorite> query = em.createQuery(jpql, Favorite.class);
            query.setParameter("uid", user.getId());
            query.setParameter("vid", videoId);
            List<Favorite> list = query.getResultList();
            if (list.isEmpty()) {
                Favorite fav = new Favorite();
                fav.setUser(user);
                fav.setVideo(video);
                fav.setLikedDate(new Date());
                em.persist(fav);
            } else {
                em.remove(list.get(0));
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    // --- 5. XEM DANH SÁCH VIDEO ĐÃ THÍCH (DÀNH CHO NGƯỜI DÙNG) ---
    public List<Video> findFavoriteVideosByUser(String userId) {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT f.video FROM Favorite f WHERE f.user.id = :uid";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setParameter("uid", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // --- 6. XEM CHI TIẾT AI ĐÃ THÍCH VIDEO NÀO (DÀNH CHO ADMIN) ---
    public List<Favorite> findAllFavoriteDetails() {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT f FROM Favorite f ORDER BY f.likedDate DESC";
            TypedQuery<Favorite> query = em.createQuery(jpql, Favorite.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // --- 7. CÁC HÀM BÁO CÁO (LAB 7) ---
    public List<Video> findTop10Favorite() {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT f.video FROM Favorite f GROUP BY f.video ORDER BY COUNT(f) DESC";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setMaxResults(10);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Object[]> reportSharedVideo() {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT s.video.title, COUNT(s), MIN(s.shareDate), MAX(s.shareDate) " +
                          "FROM Share s GROUP BY s.video.title";
            return em.createQuery(jpql, Object[].class).getResultList();
        } finally {
            em.close();
        }
    }

    public long countTotalFavorites() {
        EntityManager em = XJPA.getEntityManager();
        try {
            String jpql = "SELECT COUNT(f) FROM Favorite f";
            return em.createQuery(jpql, Long.class).getSingleResult();
        } finally {
            em.close();
        }
    }
}