<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="utf-8"%>
<%@ page import="java.sql.*, java.util.*, org.json.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Font+Name">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> <!-- Font Awesome图标库 -->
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
    background-image: url('./background.png');
    background-size: cover;
    background-position: center;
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

  .cartoon-button:active {
    animation: buttonClick 0.2s;
  }

  #timeDisplay {
    position: absolute;
    top: 150px;
    left: 50%;
    transform: translateX(-50%);
    color: brown;
    font-size: 30px;
    font-family: 'Microsoft YaHei';
  }

  .button-container {
    margin-top: 100px;
    text-align: center;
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

	.like-icon {
    position: fixed;
    top: 40px;
    right: 40px;
    font-size: 30px;
    cursor: pointer;
    color: #FFD700;
  }

  .like-icon:hover {
    color: #FFC0CB;
  }

  .like-count {
    position: fixed;
    top: 80px;
    right: 45px;
    font-size: 20px;
    cursor: pointer;
    color: brown;
  }

  .like-count:hover {
    color: #FFC0CB;
  }

 .like-icon {
    color: #FFD700;
  }

  /* 点赞图标已点赞颜色 */
  .like-icon.liked {
    color: red;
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
<script type="text/javascript">
var timer = null;
var currentIndex = 0;
var isRunning = false;
var buttonElement = null;
var selectedCategory = "主食"; // 默认选中主食
var foodList = []; // 存储食物列表

window.onload = function() {
    initializeButtonElement();
    updateTime();
    setInterval(updateTime, 1000);
    loadFoodList();
    var username = '<%= session.getAttribute("username") %>';
    var likedStatus = localStorage.getItem('liked');
    var likeIcon = document.querySelector(".like-icon");
    if (likedStatus === 'true'&& username != "null") {
      likeIcon.classList.add('liked');
    } else {
      likeIcon.classList.remove('liked');
    }
};

function loadFoodList() {
	var result = '<%= session.getAttribute("result") %>';
	likedStatus = result;
    var xhr = new XMLHttpRequest();
    xhr.open("GET", "SearchFoodServlet", true);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            foodList = JSON.parse(xhr.responseText);
            displayFoodList(foodList);
        }
    };
    xhr.send();
}

function displayFoodList(foodList) {
    var list = document.getElementById("myList");
    list.innerHTML = ""; // 清空现有列表
    foodList.forEach(function(item) {
        var li = document.createElement("li");
        li.textContent = item.foodname;
        li.setAttribute("data-category", item.foodtype);
        list.appendChild(li);
    });
}

function initializeButtonElement() {
    buttonElement = document.querySelector("button");
}

function toggleDisplay() {
    var list = document.getElementById("myList").children;
    var filteredList = Array.from(list).filter(function(item) {
        return item.getAttribute("data-category") === selectedCategory;
    });

    if (filteredList.length === 0) {
        buttonElement.disabled = true;
        document.getElementById("displayText").textContent = "没有" + selectedCategory + "可供选择。";
        return;
    }

    if (isRunning) {
        clearInterval(timer);
        timer = null;
        isRunning = false;
        buttonElement.textContent = "开始";
        var randomIndex = Math.floor(Math.random() * filteredList.length);
	    document.getElementById("displayText").textContent = filteredList[randomIndex].textContent;
    } else {
        if (timer === null) {
            timer = setInterval(function() {
                var randomIndex = Math.floor(Math.random() * filteredList.length);
                document.getElementById("displayText").textContent = filteredList[randomIndex].textContent;
            }, 90);
            isRunning = true;
            buttonElement.textContent = "结束";
        }
    }
}

function updateTime() {
    var now = new Date();
    var hours = now.getHours();
    var minutes = now.getMinutes();
    var seconds = now.getSeconds();
    minutes = minutes < 10 ? '0' + minutes : minutes;
    seconds = seconds < 10 ? '0' + seconds : seconds;
    var timeString = hours + ':' + minutes + ':' + seconds;
    document.getElementById("timeDisplay").textContent = timeString;
}

function handleCategoryClick(category) {
    selectedCategory = category;
    document.getElementById("displayText").textContent = "请开始";
    clearInterval(timer);
    timer = null;
    isRunning = false;
    buttonElement.textContent = "开始";
}


function goToProfile() {
    var username = '<%= session.getAttribute("username") %>';
    if(username=="admin"){
    	// 如果管理员已登录，直接跳转到管理员界面
        window.location.href = 'Admin.jsp';
    }else if (username && username !== "null") {
        // 如果用户已登录，直接跳转到个人界面
        window.location.href = 'User.jsp';
    } else {
        // 如果用户未登录，跳转到登录界面
        window.location.href = 'Login.jsp';
    }
}
function handleLikeClick() {
	  var username = '<%= session.getAttribute("username") %>';
	  var likeIcon = document.querySelector(".like-icon");
	  console.log(username);
	  if (!username || username === "null") {
	    alert("请先登录哦！");
	  } else {
	    var xhr = new XMLHttpRequest();
	    xhr.open("POST", 'UserLikeServlet?username=' + encodeURIComponent(username), true);
	    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
	    xhr.onload = function () {
	      if (xhr.status === 200) {
	        var response = xhr.responseText;
	        if (response === '1') {
	          alert('已取消点赞');
	          likeIcon.classList.remove('liked');
	          localStorage.setItem('liked', 'false');
	          window.location.reload();
	        } else if(response === '2'){
	          alert('点赞成功!');
	          likeIcon.classList.add('liked');
	          localStorage.setItem('liked', 'true');
	          window.location.reload();
	        }
	      } else {
	        alert('请求失败');
	      }
	    };
	    xhr.send();
	  }
	}
</script>
</head>
<body>
<i class="fas fa-heart like-icon" onclick="handleLikeClick()"></i> <!-- 点赞图标 -->
<span class="like-count"><%= session.getAttribute("likeCount") %></span> <!-- 点赞数量 -->
<span id="timeDisplay">00:00:00</span>
<div class="centered">
  <h4 id="displayText" class="cartoon-display">请开始</h4>
  <button onclick="toggleDisplay()" class="cartoon-button">开始</button>
  <div class="button-container">
    <button onclick="handleCategoryClick('主食')" class="small-button">
      <i class="fas fa-utensils"></i> <!-- 主食图标 -->
    </button>
    <button onclick="handleCategoryClick('水果')" class="small-button">
      <i class="fas fa-apple-alt"></i> <!-- 水果图标 -->
    </button>
    <button onclick="handleCategoryClick('饮料')" class="small-button">
      <i class="fas fa-glass-whiskey"></i> <!-- 饮料图标 -->
    </button>
  </div>
  <ul id="myList">
    <!-- 动态加载食物列表 -->
  </ul>
</div>
<div class="footer-icons">
  <button class="small-button">
    <i class="fas fa-home" onclick="return false;"></i> <!-- 首页图标 -->
  </button>
  <button class="small-button" onclick="goToProfile()">
    <i class="fas fa-user"></i> <!-- 个人中心图标 -->
  </button>
</div>
</body>
</html>