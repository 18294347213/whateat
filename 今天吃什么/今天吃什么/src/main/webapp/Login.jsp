<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
  body {
  position: relative;
  font-family: Arial, sans-serif;
  margin: 0;
  padding: 0;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-image: url('./background.png');
  background-size: cover; /* 确保背景图片覆盖整个视口 */
  background-position: center; /* 确保背景图片居中显示 */
  background-repeat: no-repeat; /* 防止背景图片重复 */
}

  body::before,
  body::after {
    content: '';
    position: absolute;
    width: 100px;
    height: 100px;
    background-size: cover;
  }

  body::before {
    bottom: 0;
    left: 20px;
    background-image: url('./3.gif');
  }

  body::after {
    bottom: 0;
    right: 40px;
    background-image: url('./3.gif');
  }

  .login-container {
    width: 100%;
    max-width: 320px;
    padding: 2rem;
    background: rgba(255, 255, 255, 0.2); /* 透明背景 */
    border-radius: 8px;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    color: brown; /* 字体颜色 */
    text-align: center;
    position: relative; /* 使按钮可以绝对定位 */
  }

  .login-container h2 {
    color: brown; /* 字体颜色 */
    font-size: 24px; /* 调整标题字体大小 */
  }

  .login-container .form-control {
    border: 1px solid #ddd; /* 透明输入框 */
    border-radius: 8px;
    background: rgba(255, 255, 255, 0.2); /* 透明背景 */
    box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3); /* 阴影 */
    color: brown; /* 字体颜色 */
  }

  .login-container button {
    color: #000000;
    border-radius: 15px;
    padding: 10px 20px;
    font-size: 16px; /* 缩小字体大小 */
    cursor: pointer;
    margin-top: 1rem; /* 为登录按钮添加上边距 */
  }

  .login-container button:hover {
    background-color: #FFC0CB; /* 鼠标悬停时的金色背景 */
  }

  .forgot-password, .register-button {
    position: absolute; /* 定位到左下角和右下角 */
    bottom: 10px;
    border: none; /* 去掉边框 */
    color: brown; /* 字体颜色 */
    cursor: pointer;
    background-color: transparent; /* 透明背景 */
    padding: 0; /* 去掉内边距 */
    font-size: 16px; /* 缩小字体大小 */
  }

  .forgot-password {
    right: 10px; /* 左下角 */
  }

  .register-button {
    left: 10px; /* 右下角 */
  }

  .cartoon-display {
    color: brown;
    font-size: 20px;
    font-family: 'Font Name', serif;
  }

  .role-selection {
    margin-bottom: 1rem; /* 增加底部间距 */
  }

  .role-selection label {
    margin-right: 40px; /* 增加选择器之间的间距 */
  }

  .small-button {
    display: inline-block;
    margin: 0 100px;
    padding: 10px;
    font-size: 25px;
    cursor: pointer;
    border-radius: 15px;
    background-color: #FFD700;
    color: #000000;
    box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3);
    font-family: 'Font Name', serif;
    transition: transform 0.3s ease; /* 添加过渡效果 */
  }

  .small-button:hover {
    background-color: #FFC0CB;
  }

  .small-button i {
    font-size: 24px; /* 根据需要调整图标大小 */
  }

  .footer-icons {
    position: absolute;
    bottom: 10px;
    left: 50%;
    transform: translateX(-50%);
    display: flex;
    gap: 20px; /* 图标之间的间距 */
  }

  .footer-icons .small-button {
    padding: 10px;
    background-color: transparent;
    color: #FFD700;
    box-shadow: none;
  }

  .footer-icons .small-button:hover {
    background-color: transparent;
    color: #FFC0CB;
  }

  @keyframes buttonClick {
    0% { transform: scale(1); }
    50% { transform: scale(0.9); }
    100% { transform: scale(1); }
  }

  @media (max-width: 768px) {
    body {
      flex-direction: column;
    }
  }
  /* 模态框样式 */
  .modal-header, .modal-footer {
    border: none;
  }

  /* 优化模态框样式 */
  .modal-dialog {
    max-width: 400px; /* 调整模态框宽度 */
  }

  .modal-body {
    padding: 2rem;
  }

  .modal-body .form-control {
    background: rgba(255, 255, 255, 0.8);
    border: 1px solid #ddd;
    border-radius: 8px;
    color: brown;
  }

  .modal-body .form-control::placeholder {
    color: #999;
  }

  .modal-body .btn-primary {
    background-color: #FFD700;
    border: none;
    color: #000;
    font-size: 16px;
    padding: 10px 20px;
    border-radius: 15px;
    transition: background-color 0.3s ease;
  }

  .modal-body .btn-primary:hover {
    background-color: #FFC0CB;
  }

  .error-message {
    color: red;
    font-size: 14px;
    margin-top: 5px;
  }

  /* 按钮居中 */
  .modal-body .btn-primary {
    display: block;
    margin: 0 auto;
  }

  /* 关闭按钮样式 */
  .modal-header .btn-close {
    background-color: #FFD700;
    border-radius: 50%;
    opacity: 1;
    transition: background-color 0.3s ease;
  }

  .modal-header .btn-close:hover {
    background-color: #FFC0CB;
  }
  @keyframes buttonClick {
    0% { transform: scale(1); }
    50% { transform: scale(0.9); }
    100% { transform: scale(1); }
  }

  @media (max-width: 768px) {
    body {
      flex-direction: column;
    }
  }
</style>
</head>
<body>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/js/all.min.js"></script>

<div class="login-container">
  <h2 class="cartoon-display">请登录</h2>
  <form id="loginForm" action="Login" method="post">
    <div class="mb-3">
      <label for="username" class="cartoon-display">用户名</label>
      <input type="text" class="form-control" id="username" name="username" required>
    </div>
    <div class="mb-3">
      <label for="password" class="cartoon-display">密码</label>
      <input type="password" class="form-control" id="password" name="password" required>
    </div>
    <div class="mb-3 role-selection">
      <input type="radio" class="form-check-input" id="userRoleUser" name="role" value="user" checked>
      <label for="userRoleUser" class="cartoon-display">用户</label>
      <input type="radio" class="form-check-input" id="userRoleAdmin" name="role" value="admin">
      <label for="userRoleAdmin" class="cartoon-display">管理员</label>
    </div>
    <button type="submit" class="cartoon-display">登录</button>
    <button type="button" class="forgot-password cartoon-display" data-bs-toggle="modal" data-bs-target="#forgotPasswordModal">找回密码</button>
    <button type="button" class="register-button cartoon-display" data-bs-toggle="modal" data-bs-target="#registerModal">注册</button>
  </form>
</div>



<!-- 注册模态框 -->
<div class="modal fade" id="registerModal" tabindex="-1" aria-labelledby="registerModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="cartoon-display" id="registerModalLabel">注册</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
        <form id="registerForm" action="RegisterServlet" method="post">
        
  <div class="mb-3">
    <label for="regUsername" class="form-label cartoon-display">用户名</label>
    <input type="text" class="form-control" id="regUsername" name="username" placeholder="请输入用户名" required>
  </div>
  <div class="mb-3">
    <label for="regPassword" class="form-label cartoon-display">密码</label>
    <input type="password" class="form-control" id="regPassword" name="password" placeholder="请输入密码" required>
  </div>
  <div class="mb-3">
    <label for="regEmail" class="form-label cartoon-display">邮箱</label>
    <input type="email" class="form-control" id="regEmail" name="email" placeholder="请输入邮箱" required>
  </div>
  <button type="submit" class="btn btn-primary cartoon-display" onclick="submitRegister()">注册</button>
  <div id="registerError" class="error-message"></div>
    </form>
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">关闭</button>
      </div>
    </div>
  </div>
</div>


<!-- 找回密码模态框 -->
<div class="modal fade" id="forgotPasswordModal" tabindex="-1" aria-labelledby="forgotPasswordModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="cartoon-display" id="forgotPasswordModalLabel">找回密码</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
        <form id="forgotPasswordForm" action="ResetPasswordServlet" method="post">
          <div class="mb-3">
            <label for="forgotUsername" class="form-label cartoon-display">用户名</label>
            <input type="text" class="form-control" id="forgotUsername" name="username" placeholder="请输入用户名" required>
          </div>
          <div class="mb-3">
            <label for="forgotEmail" class="form-label cartoon-display">邮箱</label>
            <input type="email" class="form-control" id="forgotEmail" name="email" placeholder="请输入邮箱" required>
          </div>
          <div class="mb-3">
            <label for="verificationCode" class="form-label cartoon-display">验证码</label>
            <input type="text" class="form-control" id="verificationCode" name="verificationCode" placeholder="请输入验证码" required>
          </div>
          <button type="button" class="btn btn-primary cartoon-display" onclick="sendVerificationCode()">发送验证码</button>
          <div id="forgotPasswordError" class="error-message"></div>
          <div class="mb-3">
            <label for="newPassword" class="form-label cartoon-display">新密码</label>
            <input type="password" class="form-control" id="newPassword" name="newPassword" placeholder="请输入新密码" required>
          </div>
          <div class="mb-3">
            <label for="confirmNewPassword" class="form-label cartoon-display">确认新密码</label>
            <input type="password" class="form-control" id="confirmNewPassword" name="confirmNewPassword" placeholder="请确认新密码" required>
          </div>
          <button type="submit" class="btn btn-primary cartoon-display">确认修改</button>
        </form>
      </div>
      <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">关闭</button>
      </div>
    </div>
  </div>
</div>


<div class="footer-icons">
  <button id="homeButton" class="small-button" onclick="loadMainPage()">
    <i class="fas fa-home"></i> <!-- 首页图标 -->
  </button>
  <button id="profileButton" class="small-button" onclick="return false;">
    <i class="fas fa-user"></i> <!-- 个人中心图标 -->
  </button>
</div>


<script>

function loadMainPage() {
    // 发送 POST 请求到 SearchFoodServlet
    var xhr = new XMLHttpRequest();
    xhr.open("POST", "SearchFoodServlet", true);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            // 请求成功后，跳转到 Main.jsp
            window.location.href = "Main.jsp";
        }
    };
    xhr.send(); // 不需要传递数据，因为数据会在服务器端处理
}


function sendVerificationCode() {
    var username = document.getElementById("forgotUsername").value;
    var email = document.getElementById("forgotEmail").value;

    // 发送 AJAX 请求到后端
    var xhr = new XMLHttpRequest();
    xhr.open("POST", "ForgotPasswordServlet", true);
    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var response = JSON.parse(xhr.responseText);
            if (response.success) {
                alert("验证码已发送至您的邮箱！");
            } else {
                alert(response.message);
            }
        }
    };
    xhr.send("action=sendCode&username=" + username + "&email=" + email);
}

document.getElementById('forgotPasswordForm').addEventListener('submit', function(event) {
    event.preventDefault(); // 阻止表单的默认提交行为

    var xhr = new XMLHttpRequest();
    xhr.open("POST", "ResetPasswordServlet", true);
    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var response = JSON.parse(xhr.responseText);
            if (response.success) {
                alert(response.message);
                // 密码修改成功后，关闭模态框并跳转到登录页面
                var modal = bootstrap.Modal.getInstance(document.getElementById('forgotPasswordModal'));
                modal.hide();
                window.location.href = 'Login.jsp';
            } else {
                alert(response.message);
            }
        }
    };

    var formData = new FormData(document.getElementById('forgotPasswordForm'));
    var params = new URLSearchParams(formData).toString();
    xhr.send(params);
});
</script>
</body>
</html>