package com.bs.exp4.dao.impl;

import com.bs.exp4.dao.FlowerDao;
import com.bs.exp4.entity.Flower;
import com.bs.exp4.vo.PageBean;
import com.bs.exp4.util.ConstantUtil;
import com.bs.exp4.util.DbUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FlowerDaoImpl implements FlowerDao {
    @Override
    public PageBean<Flower> queryFlowerList(Map<Object, Object> map, int currentPage, int pageCount, String orderBy) {
        // 设置分页查询参数
        PageBean<Flower> pageBean = new PageBean<>();
        pageBean.setCurrentPage(currentPage);
        pageBean.setPageCount(pageCount);

        List<Object> params = new ArrayList<>();
        StringBuilder whereSql = new StringBuilder(" where 1 = 1");

        // 处理查询条件
        if (map!=null && !map.isEmpty()){
            Object flowerName = map.get("flowerName");
            if (flowerName!=null && !flowerName.toString().trim().isEmpty()){
                whereSql.append(" and f.name like ?");
                params.add("%"+flowerName.toString().trim()+"%");
            }

            Object category = map.get("category");
            if (category!=null && !category.toString().trim().isEmpty()){
                whereSql.append(" and c.name like ?");
                params.add("%"+category.toString().trim()+"%");
            }
        }
        if (orderBy.isEmpty()){
            orderBy = "f.id";
        }

        try (Connection conn = DbUtil.getConn()){
            // 1.查询总记录数
            String countSql = "select count(*) from flower f left join category c on f.category_id = c.id" + whereSql;
            try (PreparedStatement pstmt = conn.prepareStatement(countSql)){
                for (int i = 0; i < params.size(); i++) {
                    pstmt.setObject(i+1,params.get(i));
                }
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()){
                    int totalCount = rs.getInt(1);
                    pageBean.setTotalCount(totalCount);

                    int totalPage = (totalCount + pageCount - 1) / pageCount;
                    pageBean.setTotalPage(totalPage);
                }
            }

            // 2.修正当前页
            if (pageBean.getCurrentPage() > pageBean.getTotalPage()){
                pageBean.setCurrentPage(pageBean.getTotalPage());
            }
            if (pageBean.getCurrentPage() < 1){
                pageBean.setCurrentPage(ConstantUtil.DEFAULT_PAGE);
            }

            // 3.查询当前页数据
            int offset = (pageBean.getCurrentPage()-1)*pageBean.getPageCount();
            String dataSql = "select f.id,f.name,f.color,f.photo_url,f.category_id,f.price,f.stock,f.description,c.name from flower f left join category c on f.category_id = c.id"+whereSql+" order by "+ orderBy +" limit ? offset ?";

            List<Flower> list = new ArrayList<>();
            try (PreparedStatement pstmt = conn.prepareStatement(dataSql)){
                // 将查询条件拼接到sql中
                int index = 1;
                for (Object param : params) {
                    pstmt.setObject(index++,param);
                }
                pstmt.setInt(index++,pageCount);
                pstmt.setInt(index,offset);

                ResultSet rs = pstmt.executeQuery();
                while (rs.next()){
                    Flower flower = new Flower();

                    flower.setId(rs.getInt("f.id"));
                    flower.setName(rs.getString("f.name"));
                    flower.setColor(rs.getString("f.color"));
                    flower.setPrice(rs.getBigDecimal("f.price"));
                    flower.setStock(rs.getInt("f.stock"));
                    flower.setDescription(rs.getString("f.description"));
                    flower.setPhotoUrl(rs.getString("f.photo_url"));
                    flower.setCategoryName(rs.getString("c.name"));

                    list.add(flower);
                }
            }
            pageBean.setPageData(list);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("查询鲜花列表失败！");
        }
        return pageBean;
    }

    @Override
    public boolean addFlower(Flower flower) {
        String count = "select count(*) from flower where name = ?";
        try(Connection conn = DbUtil.getConn()){
            try(PreparedStatement pstmt = conn.prepareStatement(count)){
                pstmt.setString(1,flower.getName());
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()){
                    int i = rs.getInt(1);
                    if (i>0){
                        return false;
                    }
                }
            }
            String name = flower.getName();
            String color = flower.getColor();
            Integer categoryId = flower.getCategoryId();
            BigDecimal price = flower.getPrice();
            Integer stock = flower.getStock();
            String description = flower.getDescription();
            String photoUrl = flower.getPhotoUrl();
            boolean status = flower.isStatus();
            String sql = "insert into flower(name,color,category_id,price,description,photo_url,status,stock,create_time,update_time) values(?,?,?,?,?,?,?,?,?,?)";
            try(PreparedStatement pstmt = conn.prepareStatement(sql)){
                pstmt.setString(1,name);
                pstmt.setString(2,color);
                pstmt.setInt(3,categoryId);
                pstmt.setObject(4,price);
                pstmt.setString(5,description);
                pstmt.setString(6,photoUrl);
                pstmt.setBoolean(7,status);
                pstmt.setInt(8,stock);
                pstmt.setObject(9, LocalDateTime.now());
                pstmt.setObject(10,LocalDateTime.now());
                int i = pstmt.executeUpdate();
                if (i==1){
                    return true;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updatePhotoUrl(int flowerId, String photoUrl) {
        String sql = "update flower set photo_url = ?, update_time = ? where id = ?";
        try (Connection conn = DbUtil.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, photoUrl);
            pstmt.setObject(2, LocalDateTime.now());
            pstmt.setInt(3, flowerId);
            return pstmt.executeUpdate() == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
