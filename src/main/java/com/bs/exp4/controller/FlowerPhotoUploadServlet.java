package com.bs.exp4.controller;

import com.bs.exp4.service.FlowerService;
import com.bs.exp4.service.impl.FlowerServiceImpl;
import com.bs.exp4.util.OssUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

@MultipartConfig(
        maxFileSize = 5L * 1024 * 1024,
        maxRequestSize = 6L * 1024 * 1024,
        fileSizeThreshold = 0
)
public class FlowerPhotoUploadServlet extends HttpServlet {

    private final FlowerService flowerService = new FlowerServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        int flowerId;
        try {
            flowerId = Integer.parseInt(request.getParameter("flowerId"));
        } catch (Exception e) {
            out.print("{\"code\":1,\"msg\":\"flowerId 参数错误\"}");
            return;
        }

        try {
            Part part = request.getPart("photo");
            if (part == null || part.getSize() == 0) {
                out.print("{\"code\":1,\"msg\":\"没有选择图片\"}");
                return;
            }
            if (part.getSize() > 5L * 1024 * 1024) {
                out.print("{\"code\":1,\"msg\":\"图片不能超过 5MB\"}");
                return;
            }

            String contentType = part.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                out.print("{\"code\":1,\"msg\":\"只能上传图片\"}");
                return;
            }

            String url;
            try (InputStream in = part.getInputStream()) {
                url = OssUtil.upload(in, part.getSize(),
                        part.getSubmittedFileName(), contentType);
            }

            boolean ok = flowerService.updatePhotoUrl(flowerId, url);
            if (!ok) {
                out.print("{\"code\":1,\"msg\":\"图片已上传，但保存记录失败\"}");
                return;
            }

            // URL 由 bucket + UUID 生成，不含双引号，可以直接拼
            out.print("{\"code\":0,\"url\":\"" + url + "\"}");
        } catch (IllegalStateException e) {
            // 超过 maxFileSize / maxRequestSize 时常见
            out.print("{\"code\":1,\"msg\":\"文件超过大小限制\"}");
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"code\":1,\"msg\":\"上传失败，请稍后重试\"}");
        }
    }
}