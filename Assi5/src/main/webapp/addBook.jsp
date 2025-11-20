<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
    <style>
        body { font-family: Arial; background:#f2f2f2; }
        .container {
            width: 40%; margin: 50px auto; padding: 20px;
            background: white; border-radius: 8px; box-shadow: 0 0 10px #ccc;
        }
        input, button {
            width: 80%; padding: 10px; margin-top: 10px; 
        }
        button { background: #4CAF50; color: white; border: none; cursor: pointer; }
        button:hover { background: #45a049; }
    </style>
</head>

<body>

<div class="container">
    <h2>Add Book Details</h2>

    <form action="addBookAction.jsp" method="post">
        <input type="text" name="title" placeholder="Book Title" required>
        <input type="text" name="author" placeholder="Author Name" required>
        <input type="text" name="isbn" placeholder="ISBN Number" required>
        <input type="number" name="year" placeholder="Publication Year" required>
        <button type="submit">Add Book</button>
    </form>
</div>

</body>
</html>
