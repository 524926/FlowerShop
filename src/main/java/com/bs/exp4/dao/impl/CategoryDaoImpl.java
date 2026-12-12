package com.bs.exp4.dao.impl;

import com.bs.exp4.dao.CategoryDao;
import com.bs.exp4.entity.Category;
import com.bs.exp4.util.ConstantUtil;
import com.bs.exp4.util.DbUtil;
import com.bs.exp4.util.StrUtil;
import com.bs.exp4.vo.PageBean;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryDaoImpl implements CategoryDao {
    private final String DEFAULT_COUNT_SQL_WHERE = " where name = ";

    /**
     * 查询所有分类
     * @return
     */
    @Override
    public List<Category> queryAllCategoris() {
        List<Category> list = new ArrayList<>();

        try (Connection conn = DbUtil.getConn()){
            String sql = "select id,name from category ";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                Category c = new Category();
                c.setId(rs.getInt(1));
                c.setName(rs.getString(2));
                list.add(c);
            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("查询分类出错了.....");
        }
        return list;
    }

    /**
     * 分页查询分类
     * @param categoryName
     * @param currentPage
     * @param pageCount
     * @param orderBy
     * @return
     */
    @Override
    public PageBean<Category> queryCategoryList(String categoryName, int currentPage, int pageCount, String orderBy) {
        PageBean<Category> pageBean = new PageBean<>();
        // 1.设置分页参数
        pageBean.setPageCount(pageCount);

        if (pageBean.getTotalPage()!=0 && currentPage > pageBean.getTotalPage()){
            pageBean.setCurrentPage(pageBean.getTotalPage());
        }else if (currentPage < 1){
            pageBean.setCurrentPage(ConstantUtil.DEFAULT_PAGE);
        }else {
            pageBean.setCurrentPage(currentPage);
        }

        // 2.处理查询条件
        if (StrUtil.isBlank(orderBy)){
            orderBy = "id";
        }
        StringBuilder where = new StringBuilder();
        if (!StrUtil.isBlank(categoryName)){
            where.append(DEFAULT_COUNT_SQL_WHERE);
            where.append("'"+categoryName+"'");
        }

        // 3.查询数据
        try(Connection conn = DbUtil.getConn()){
            // 3.1 查询总个数
            String countSql = "select count(*) from category ";
            countSql += where.toString();
            try(PreparedStatement pstmt1 = conn.prepareStatement(countSql)) {
                ResultSet rs = pstmt1.executeQuery();
                while (rs.next()){
                    int totalCount = rs.getInt(1);
                    pageBean.setTotalCount(totalCount);

                    int totalPage = (totalCount + pageCount - 1) / pageCount;
                    pageBean.setTotalPage(totalPage);

                }
            }

            // 3.2 查询当前页数据
            int offset = (pageBean.getCurrentPage()-1)*pageBean.getPageCount();
            String sql = "select id,name,create_time,update_time from category "+where.toString()+" order by "+orderBy+" limit ? offset ?";
            List<Category> categories = new ArrayList<>();
            try(PreparedStatement pstmt2 = conn.prepareStatement(sql)) {
                pstmt2.setInt(1,pageBean.getPageCount());
                pstmt2.setInt(2,offset);
                ResultSet rs = pstmt2.executeQuery();
                while (rs.next()){

                    Category category = new Category();
                    category.setId(rs.getInt("id"));
                    category.setName(rs.getString("name"));
                    category.setCreateTime((LocalDateTime) rs.getObject("create_time"));
                    category.setUpdateTime((LocalDateTime) rs.getObject("update_time"));
                    categories.add(category);
                    System.out.println("curentPage:"+category);
                }
                pageBean.setPageData(categories);
            }
        }catch (Exception e){
            e.printStackTrace();
            // todo 这里直接抛异常对吗。
            throw new RuntimeException("查询分类列表失败!");
        }
        return pageBean;
    }

    @Override
    public boolean addCategory(String categoryName) {
        String count = "select count(*) from category where name = ?";
        try(Connection conn = DbUtil.getConn()){
            PreparedStatement pstmt = conn.prepareStatement(count);
            pstmt.setString(1,categoryName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                int i = rs.getInt(1);
                if (i >= 0){
                    return false;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        LocalDateTime now = LocalDateTime.now();
        String sql = "insert into category(name,create_time,update_time) values(?,?,?)";
        try(Connection conn = DbUtil.getConn()){
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,categoryName);
            pstmt.setObject(2,now);
            pstmt.setObject(3,now);
            int i = pstmt.executeUpdate();
            return i >= 1;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Category queryCategoryById(int id) {
        Category category = new Category();

        String sql = "select id,name,create_time,update_time from category where id = ?";
        try(Connection conn = DbUtil.getConn()){
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,id);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                int categoryId = rs.getInt(1);
                category.setId(id);
                String name = rs.getString(2);
                category.setName(name);
                LocalDateTime createTime = (LocalDateTime) rs.getObject(3);
                category.setCreateTime(createTime);
                LocalDateTime update_time = (LocalDateTime) rs.getObject(4);
                category.setUpdateTime(update_time);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public boolean updateCategory(int categoryId, String categoryName) {
        // 先看修改后是否重名
        String sqlToSameName = "select count(*) from category where name = ?";
        try(Connection conn = DbUtil.getConn()) {
            PreparedStatement pstmt = conn.prepareStatement(sqlToSameName);
            pstmt.setString(1,categoryName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                int count = rs.getInt(1);
                if (count>=1){
                    return false;
                }
            }
        }catch (Exception e){
            return false;
        }
        String sql = "update category set name = ?,update_time = ? where id = ?";
        try(Connection conn = DbUtil.getConn()){
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,categoryName);
            pstmt.setObject(2,LocalDateTime.now());
            pstmt.setInt(3,categoryId);
            int i = pstmt.executeUpdate();
            return i>=1;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteCategoryById(int categoryId) {

        try(Connection conn = DbUtil.getConn()) {
            // 首先查询鲜花表有无关联鲜花，有就不能删
            if(!haveFlowers(categoryId)){
                String sql = "delete from category where id = ?";
                PreparedStatement pstmt1 = conn.prepareStatement(sql);
                pstmt1.setInt(1,categoryId);
                int i = pstmt1.executeUpdate();
                return i>=1;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    private boolean haveFlowers(int categoryId) {
        String countFlower = "select count(*) from flower where category_id = ?";
        try(Connection conn = DbUtil.getConn()){
            PreparedStatement pstmt = conn.prepareStatement(countFlower);
            pstmt.setInt(1,categoryId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                int count = rs.getInt(1);
                if (count > 0){
                    return true;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteCategoriesBatch(int[] categoryIds) {

        if (categoryIds == null || categoryIds.length == 0) {
            return false;
        }

        for (int id : categoryIds) {
            if (haveFlowers(id)){
                return false;
            }
        }

        StringBuilder placeholder = new StringBuilder();
        for (int i = 0; i < categoryIds.length; i++) {
            placeholder.append(i==0?"?":",?");
        }

        String sql = "delete from category where id in ( "+placeholder+")";
        try(Connection conn = DbUtil.getConn()){
            // 开启事务
            conn.setAutoCommit(false);
            try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

                for (int i = 0; i < categoryIds.length; i++) {
                    pstmt.setInt(i+1,categoryIds[i]);
                }
                int i = pstmt.executeUpdate();
                // 提交事务
                conn.commit();
                return i==categoryIds.length;
            }catch (Exception e){
                // 出错就回滚
                conn.rollback();
                e.printStackTrace();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
