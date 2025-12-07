<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, java.util.*, org.json.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Font+Name"> 
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> 
<title>今天吃什么</title>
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
    background-image: url('./background2.jpg');
    background-size: cover;
    background-position: center;
  }

  h1 {
    color: #333;
  }

  .cartoon-button {
    background-color: #FFD700;
    color: #000000;
    border-radius: 15px;
    padding: 10px 20px;
    font-size: 20px;
    cursor: pointer;
    box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3);
    font-family: 'Font Name', serif;
  }

  .cartoon-display {
    color: brown;
    font-size: 30px;
    font-family: 'Font Name', serif;
  }

  .cartoon-button:hover {
    background-color: #FFC0CB;
  }

  ul {
    list-style-type: none;
    padding: 0;
    display: none;
  }

  li {
    background-color: white;
    border: 1px solid #ddd;
    padding: 10px;
    margin-bottom: -1px;
    border-radius: 5px;
  }

  .centered {
    text-align: center;
  }

  .welcome-text {
    position: absolute;
    top: 110px;
    left: 50%;
    transform: translateX(-50%);
    color: brown;
    font-size: 40px;
    font-family: 'Microsoft YaHei';
  }

  .button-container {
    margin-top: 10px;
    text-align: center;
  }

  .custom-button {
    background-color: transparent;
    color: brown;
    border: none;
    font-size: 24px; /* 增大字体 */
    cursor: pointer;
    font-family: 'Font Name', serif;
    margin-top: 10px;
  }

  .custom-button:hover {
    color: #FFC0CB;
  }

  .small-button {
    display: inline-block;
    margin: 0 100px;
    padding: 10px;
    font-size: 26px;
    cursor: pointer;
    border-radius: 15px;
    background-color: #FFD700;
    color: #000000;
    box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3);
    font-family: 'Font Name', serif;
  }

  .small-button:hover {
    background-color: #FFC0CB;
  }

  .footer-icons {
    position: absolute;
    bottom: 10px;
    left: 50%;
    transform: translateX(-50%);
    display: flex;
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
  .logout-button {
            position: absolute;
            top: 10px; /* 根据需要调整 */
            right: 10px; /* 调整到右上角 */
            cursor: pointer;
            padding: 5px;
            border: none;
            background: transparent;
            color: #d9534f; /* 根据需要调整颜色 */
            font-size: 24px; /* 根据需要调整大小 */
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
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script> 
<script type="text/javascript">
var timer = null;
var currentIndex = 0;
var isRunning = false;
var buttonElement = null;
var foodList = []; // 存储食物列表

// 页面加载时获取最新的食物列表
window.onload = function() {
    initializeButtonElement();
    getFoodList(); // 获取最新的食物列表
};

// 获取食物列表的函数
function getFoodList() {
    var xhr = new XMLHttpRequest();
    xhr.open("GET", "SearchUserFoodServlet", true);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            foodList = JSON.parse(xhr.responseText);
            displayFoodList(foodList);
        }
    };
    xhr.send();
}

// 显示食物列表的函数
function displayFoodList(foodList) {
    var list = document.getElementById("myList");
    list.innerHTML = ""; // 清空现有列表
    foodList.forEach(function(item) {
        var li = document.createElement("li");
        li.textContent = item;
        list.appendChild(li);
    });
}

// 初始化按钮元素的函数
function initializeButtonElement() {
    buttonElement = document.querySelector("button");
}

// 切换显示的函数
function toggleDisplay() {
    var list = document.getElementById("myList").children;

    if (list.length === 0) {
        buttonElement.disabled = true;
        document.getElementById("displayText").textContent = "没有食物可供选择。";
        return;
    }

    if (isRunning) {
        clearInterval(timer);
        timer = null;
        isRunning = false;
        buttonElement.textContent = "开始";
        var randomIndex = Math.floor(Math.random() * list.length);
        document.getElementById("displayText").textContent = list[randomIndex].textContent;
    } else {
        if (timer === null) {
            timer = setInterval(function() {
                var randomIndex = Math.floor(Math.random() * list.length);
                document.getElementById("displayText").textContent = list[randomIndex].textContent;
            }, 90);
            isRunning = true;
            buttonElement.textContent = "结束";
        }
    }
}

function logout() {
	
    var xhr = new XMLHttpRequest();
    xhr.open('POST', 'LogoutServlet', true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    var username = '<%= session.getAttribute("username") %>';
    var role = '<%= session.getAttribute("role") %>';
    console.log(username);
    console.log(role);
    xhr.onload = function () {
        if (xhr.status === 200) {
            // 跳转到登录界面
            window.location.href = 'Login.jsp';
            alert('退出成功');
        } else {
            alert('退出失败');
        }
    };
    xhr.send();
}
</script>
</head>
<body>
	<!-- 退出图标按钮 -->
    <button class="logout-button" onclick="logout()">
        <i class="fas fa-sign-out-alt"></i> 退出
    </button> 
<span class="welcome-text">欢迎，${username}!</span>
<div class="centered">
  <h4 id="displayText" class="cartoon-display">请开始</h4>
  <button onclick="toggleDisplay()" class="cartoon-button">开始</button>
  <div class="button-container" style="margin-top: 10px;">
    <button type="button"class="custom-button" onclick="viewFood()">自定义</button>
  </div>
  <ul id="myList">
    <!-- 动态加载食物列表 -->
  </ul>
</div>
<div class="footer-icons">
  <button class="small-button" onclick="location.href='Main.jsp';">
    <i class="fas fa-home"></i>
  </button>
  <button class="small-button">
    <i class="fas fa-user"></i>
  </button>
</div>
<script type="text/javascript">

function viewFood() {
	window.location.href = 'UserViewFood.jsp';
}
</script>
</body>
</html>