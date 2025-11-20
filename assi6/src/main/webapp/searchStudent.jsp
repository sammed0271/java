<!DOCTYPE html>
<html>

<head>
  <title>Search Student</title>

  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f2f2f2;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }

    .container {
      background: white;
      padding: 25px;
      width: 350px;
      border-radius: 10px;
      box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
    }

    h2 {
      text-align: center;
      margin-bottom: 20px;
      color: #444;
    }

    input[type="text"] {
      width: 100%;
      padding: 10px;
      margin-top: 8px;
      margin-bottom: 15px;
      border-radius: 5px;
      border: 1px solid #aaa;
    }

    input[type="submit"] {
      width: 100%;
      padding: 12px;
      background: #007bff;
      color: white;
      border: none;
      border-radius: 5px;
      cursor: pointer;
      font-size: 15px;
    }

    input[type="submit"]:hover {
      background: #0056b3;
    }
  </style>

</head>

<body>

  <div class="container">
    <h2>Search Student</h2>

    <form action="fetchStudent.jsp" method="post">
      <label>Roll Number:</label>
      <input type="text" name="roll" required>

      <input type="submit" value="Search">
    </form>
  </div>

</body>

</html>