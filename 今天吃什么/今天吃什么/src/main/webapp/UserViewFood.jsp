<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    
    <title>今天吃什么</title>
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
            margin: 123px;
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
        }

        .food-item span {
            font-size: 16px;
            flex-grow: 1; /* 让文本内容占据剩余空间 */
        }

        .food-item .button-group {
            display: flex;
            gap: 50px; /* 按钮之间的间距 */
            padding: 5px; /* 可选，为按钮组添加一些内边距 */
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
    	.welcome-text{
    		font-size: 50px; /* 根据需要调整大小 */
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

	//页面加载完成后，调用 loadFoodList 函数来加载食物列表
	window.onload = function() {
    	loadFoodList();
	};

	function loadFoodList() {
    var xhr = new XMLHttpRequest();
    xhr.open('GET', 'LoadUserFoodListServlet', true);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var foodList = JSON.parse(xhr.responseText);
            displayFoodList(foodList);
        }
    };
    xhr.send();
}

	// 显示食物列表的函数
function displayFoodList(foodList) {
    var foodListContainer = document.getElementById('food-list');
    foodListContainer.innerHTML = ''; // 清空现有列表
    loadFoodList();
}
    function deleteFood(foodName) {
    	// 获取span元素
        var welcomeSpan = document.getElementById('name');
        // 获取span中的文本内容
        var welcomeText = welcomeSpan.textContent || welcomeSpan.innerText;
        var username = welcomeText.slice(3, -1).trim(); // 假设"欢迎，"占用3个字符
        if (confirm('确定要删除这个食物吗？')) {
            var xhr = new XMLHttpRequest();
            xhr.open('POST', 'UserDeleteFoodServlet', true);
            xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
            xhr.onload = function () {
                if (xhr.status === 200) {
                    var response = xhr.responseText;
						 if (response === 'success') {
                        alert('食物删除成功');
                        loadFoodList();
                    } else {
                        alert('食物删除失败');
                    }
                } else {
                    alert('请求失败');
                }
            };
            xhr.send('foodName=' + encodeURIComponent(foodName) + '&username=' + encodeURIComponent(username));
        }
    }

    function editFood(foodName) {
    	// 获取span元素
        var welcomeSpan = document.getElementById('name');
        // 获取span中的文本内容
        var welcomeText = welcomeSpan.textContent || welcomeSpan.innerText;
        var username = welcomeText.slice(3, -1).trim(); // 假设"欢迎，"占用3个字符
        var newFoodName = prompt("请输入新的食物名称:", foodName);
        if (newFoodName !== null) {
            var xhr = new XMLHttpRequest();
            xhr.open('POST', 'UserEditFoodServlet', true);
            xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
            xhr.onload = function () {
                if (xhr.status === 200) {
                    var response = xhr.responseText;
                    if (response === 'exists') {
                        alert('已有该食物了');
                    } else if (response === 'success') {
                        alert('食物修改成功');
                        loadFoodList();
                    } else {
                        alert('食物修改失败');
                    }
                } else {
                    alert('请求失败');
                }
            };
            xhr.send('currentFoodName=' + encodeURIComponent(foodName) + '&newFoodName=' + encodeURIComponent(newFoodName) + '&username=' + encodeURIComponent(username));
        }
    }
    
    
    function addFood() {
        var foodName = prompt("请输入食物名称:", "");
        if (foodName !== null && foodName.trim() !== '') {
            var username = '<%= session.getAttribute("username") %>'; // 假设用户已登录，并且用户名存储在会话中

            var xhr = new XMLHttpRequest();
      	  xhr.open('POST', 'UserAddFoodServlet', true);
      	  xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
      	  xhr.onload = function () {
      	    if (xhr.status === 200) {
      	      var response = xhr.responseText;
      	      if (response === 'success') {
      	        // 食物添加成功，刷新食物列表
      	        alert('食物添加成功');
      	        loadFoodList();
      	      } else if (response === 'exists') {
      	        alert('已有该食物了');
      	      } else {
      	        alert('食物添加失败');
      	      }
      	    } else {
      	      alert('请求失败');
      	    }
      	  };
      	  xhr.send('username=' + encodeURIComponent(username) + '&foodName=' + encodeURIComponent(foodName));
        }
    }
    
    function loadFoodList() {
    	  var xhr = new XMLHttpRequest();
    	  xhr.open('GET', 'LoadUserFoodListServlet?username=' + encodeURIComponent('<%= session.getAttribute("username") %>'), true);
    	  xhr.onload = function () {
    	    console.log('Status:', xhr.status); // 打印状态码
    	    console.log('Response:', xhr.responseText); // 打印响应内容
    	    if (xhr.status === 200) {
    	      var foodListContainer = document.getElementById('food-list');
    	      foodListContainer.innerHTML = xhr.responseText;
    	    } else {
    	      alert('加载食物列表失败');
    	    }
    	  };
    	  xhr.onerror = function () {
    	    console.error('Request failed'); // 打印错误信息
    	  };
    	  xhr.send();
    }
    
   // 返回主界面的函数
    function returnToMain() {
        window.location.href = 'User.jsp';
        
    }
   

</script>
</head>
<body>
 	

    <!-- 返回个人界面按钮 -->
    <button class="return-main-button" onclick="returnToMain()">
        <i class="fas fa-arrow-left"></i> 返回个人界面
    </button>
    
    
	<span id ="name" class="welcome-text">欢迎，${username}!</span>
    <div class="food-list-container">
    <button class="button" onclick="addFood()">添加食物</button>
        <h2>食物列表</h2>
        <div id="food-list">
            <!-- 食物列表将通过 JavaScript 动态加载 -->
        </div>
    </div>
</body>
</html>