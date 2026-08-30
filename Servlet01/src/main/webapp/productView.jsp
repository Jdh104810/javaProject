<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, exam.ojdb.ProductVO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 목록 조회 결과</title>
</head>
<body>
    <h2>DB 상품 목록 조회 화면</h2>
    <table border="1">
        <tr>
            <th>상품번호</th>
            <th>상품명</th>
            <th>가격</th>
            <th>재고</th>
        </tr>
        <%
            ArrayList<ProductVO> list = (ArrayList<ProductVO>) request.getAttribute("productList");
            if(list != null) {
                for(ProductVO p : list) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getPrice() %></td>
            <td><%= p.getStock() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
</body>
</html>