<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>入力画面</title>
</head>
<body>
  <form action="<%= request.getContextPath() %>/user/TransferServlet" method="post">
    <p>【result.jsp】</p>
    <p>
      <button type="submit" name="action" value="jsp_forward">フォワード</button>
    </p>
    <p>
      <button type="submit" name="action" value="jsp_redirect">リダイレクト</button>
    </p>

    <p>【UserAddServlet.java】</p>
    <p>
      <button type="submit" name="action" value="servlet_forward">フォワード</button>
    </p>
    <p>
      <button type="submit" name="action" value="servlet_redirect">リダイレクト</button>
    </p>
  </form>
</body>
</html>