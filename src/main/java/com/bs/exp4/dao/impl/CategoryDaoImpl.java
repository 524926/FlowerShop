package com.bs.exp4.dao.impl;

import com.bs.exp4.dao.CategoryDao;
import com.bs.exp4.entity.Category;
import com.bs.exp4.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {
    @Override
    public List<Category> queryAllCategoris() {
        List<Category> list = new ArrayList<>();

        try (Connection conn = DbUtil.getConn()){
            String sql = "select id,name from category";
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
}
