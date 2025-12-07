<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <title>管理员界面</title>
    <style>
        /* 整体页面布局样式 */
        body {
            font-family: 'Roboto', sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f4f4f4;
            display: flex;
            flex-direction: column;
            align-items: center;
            min-height: 100vh;
            color: #333;
            background-image: url('./3.gif');
        }

        /* 按钮样式 */
        .button {
            margin: 5px; /* 减少 margin 以避免按钮之间的空隙过大 */
            padding: 5px 10px;
            border: none;
            border-radius: 5px;
            color: white;
            background-color: #5cb85c;
            cursor: pointer;
            outline: none; /* 移除按钮聚焦时的轮廓 */
            display: inline-block; /* 确保按钮显示 */
        }

        .button.delete-button {
            background-color: #d9534f;
        }

        .button.edit-button {
            background-color: #337ab7;
        }

        /* 食物列表容器样式 */
        .food-list-container {
            width: 60%;
            max-height: 400px;
            margin: 45px auto;
            background-color: #fff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            overflow-y: auto;
        }

        .food-list-container h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #f0ad4e;
            font-size: 24px;
        }

        /* 食物列表项样式 */
        .food-item {
            display: flex;
            justify-content: space-between; /* 确保内容和按钮在同一行 */
            align-items: center;
            border-bottom: 1px solid #ccc;
            padding: 10px 0;
            margin-bottom: 10px; /* 增加间距 */
        }

        .food-item span {
            font-size: 16px;
            flex-grow: 2; /* 让文本内容占据剩余空间 */
        }

        .food-item .button-group {
            display: flex;
            gap: 10px; /* 按钮之间的间距 */
        }
        

        /* 用户列表容器样式 */
        .user-list-container {
            width: 60%;
            max-height: 400px;
            margin: 90px auto;
            background-color: #fff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            overflow-y: auto;
            display: none; /* 默认隐藏 */
        }

        .user-list-container h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #f0ad4e;
            font-size: 24px;
        }

        .user-item {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            align-items: flex-start;
            border-bottom: 1px solid #ccc;
            padding: 10px 0;
            margin-bottom: 10px;
         }

        .user-item span {
            font-size: 16px;
            flex-grow: 2;
        }

        .user-item .button-group {
            display: flex;
            gap: 10px;
        }
        
        .return-main-button {
        position: absolute;
        top: 10px; /* 根据需要调整 */
        left: 10px; /* 根据需要调整 */
        cursor: pointer;
        padding: 5px;
        border: none;
        background: transparent;
        color: #337ab7; /* 根据需要调整颜色 */
        font-size: 24px; /* 根据需要调整大小 */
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
    <script>

        function showFoodType(type) {
            var foodItems = document.getElementsByClassName('food-item');
            for (var i = 0; i < foodItems.length; i++) {
                var foodType = foodItems[i].getAttribute('data-foodtype');
                if (foodType === type) {
                    foodItems[i].style.display = 'flex';
                } else {
                    foodItems[i].style.display = 'none';
                }
            }
        }

        function deleteFood(foodName) {
            if (confirm('确定要删除这个食物吗？')) {
                var xhr = new XMLHttpRequest();
                xhr.open('POST', 'AdminDeleteFoodServlet', true);
                xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
                xhr.onload = function () {
                    if (xhr.status === 200) {
                        alert('食物删除成功');
                        loadFoodList(); // 删除成功后重新加载食物列表
                    } else {
                        alert('食物删除失败');
                    }
                };
                xhr.send('foodName=' + encodeURIComponent(foodName));
            }
        }

        function editFood(foodName) {
            var newFoodName = prompt("请输入新的食物名称:", foodName);
            var foodTypeOptions = ["主食", "饮料", "水果"];
            var newFoodType = prompt("请选择新的食物类型（主食、饮料、水果）:").trim();
            
            // 检查用户选择的食物类型是否有效
            if (foodTypeOptions.indexOf(newFoodType) === -1) {
                alert("无效的食物类型，请重新输入！");
                return;
            }

            if (newFoodName !== null && newFoodType !== null) {
                var xhr = new XMLHttpRequest();
                xhr.open('POST', 'AdminEditFoodServlet', true);
                xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
                xhr.onload = function () {
                    if (xhr.status === 200) {
                        alert('食物修改成功');
                        loadFoodList(); // 修改成功后重新加载食物列表
                    } else {
                        alert('食物修改失败');
                    }
                };
                xhr.send('currentFoodName=' + encodeURIComponent(foodName) + '&newFoodName=' + encodeURIComponent(newFoodName) + '&newFoodType=' + encodeURIComponent(newFoodType));
            }
        }

        function loadFoodList() {
            var xhr = new XMLHttpRequest();
            xhr.open('GET', 'LoadFoodListServlet', true);
            xhr.onload = function () {
                if (xhr.status === 200) {
                    var foodListContainer = document.getElementById('food-list');
                    foodListContainer.innerHTML = xhr.responseText; // 用从服务器获取的最新食物列表替换当前的食物列表
                } else {
                    alert('加载食物列表失败');
                }
            };
            xhr.send();
        }

        function addFood() {
            var foodName = prompt("请输入食物名称:");
            var foodTypeOptions = ["主食", "饮料", "水果"];
            var foodType = prompt("请选择食物类型（主食、饮料、水果）:").trim();
            
            // 检查用户选择的食物类型是否有效
            if (foodTypeOptions.indexOf(foodType) === -1) {
                alert("无效的食物类型，请重新输入！");
                return;
            }

            if (foodName !== null && foodType !== null) {
                var xhr = new XMLHttpRequest();
                xhr.open('POST', 'AdminAddFoodServlet', true);
                xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
                xhr.onload = function () {
                    if (xhr.status === 200) {
                        alert('食物添加成功');
                        loadFoodList(); // 添加成功后重新加载食物列表
                    } else {
                        alert('食物添加失败');
                    }
                };
                xhr.send('foodName=' + encodeURIComponent(foodName) + '&foodType=' + encodeURIComponent(foodType));
            }
        }

        function showUserList() {
            var xhr = new XMLHttpRequest();
            xhr.open('GET', 'AdminSearchUserServlet', true);
            xhr.onload = function () {
                if (xhr.status === 200) {
                    var userListContainer = document.getElementById('user-list');
                    userListContainer.innerHTML = xhr.responseText; // 用从服务器获取的用户列表替换当前的内容
                    userListContainer.style.display = 'block'; // 显示用户列表容器
                    document.getElementById('food-list-container').style.display = 'none'; // 隐藏食物列表容器

                    // 动态生成返回按钮
                    var returnButton = document.createElement('button');
                    returnButton.className = 'button';
                    returnButton.style.float = 'right';
                    returnButton.innerHTML = '×';
                    returnButton.onclick = hideUserList;
                    userListContainer.prepend(returnButton); // 将返回按钮添加到用户列表容器的顶部
                } else {
                    alert('加载用户列表失败');
                }
            };
            xhr.send();
        }

        function hideUserList() {
            document.getElementById('user-list').style.display = 'none'; // 隐藏用户列表容器
            document.getElementById('food-list-container').style.display = 'block'; // 显示食物列表容器
        }
        
        // 返回主界面的函数
        function returnToMain() {
            window.location.href = 'Main.jsp';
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

    <!-- 返回主界面按钮 -->
    <button class="return-main-button" onclick="returnToMain()">
        <i class="fas fa-arrow-left"></i> 返回主界面
    </button>
    
    
    <!-- 查看系统用户按钮 -->
    <button class="button" style="margin-top: 20px; float: right;" onclick="showUserList()">查看系统用户</button>

    <!-- 食物列表容器 -->
    <div class="food-list-container" id="food-list-container">
        <h2>食物列表</h2>
        <button class="button" onclick="addFood()">添加食物</button> <!-- 添加食物按钮 -->
        <button class="button" onclick="showFoodType('主食')">主食</button>
        <button class="button" onclick="showFoodType('饮料')">饮料</button>
        <button class="button" onclick="showFoodType('水果')">水果</button>
        <div id="food-list">
            <!-- 使用 JSTL 标签库显示食物列表 -->
            <c:forEach var="food" items="${foodList}">
                <div class="food-item" data-foodtype="${food.foodtype}">
                    <span>食物名称: ${food.foodname}, 食物类型: ${food.foodtype}</span>
                    <div class="button-group">
                        <button class="button delete-button" onclick="deleteFood('${food.foodname}')">删除</button>
                        <button class="button edit-button" onclick="editFood('${food.foodname}')">修改</button>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- 用户列表容器 -->
    <div class="user-list-container" id="user-list" style="margin-top: 45px;">
        <h2>用户列表</h2>
        <!-- 用户列表内容将通过 AJAX 动态加载 -->
    </div>

    <script>
        // 默认显示主食
        showFoodType('主食');
        // 页面加载时加载食物列表
        loadFoodList();
    </script>
</body>
</html>