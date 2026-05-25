<!DOCTYPE html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Лабораторна 2</title>
    <script>
        function getCookie(name) {
            let matches = document.cookie.match(new RegExp(
                "(?:^|; )" + name.replace(/([\.$?*|{}\(\)\[\]\\\/\+^])/g, '\\$1') + "=([^;]*)"
            ));
            return matches ? decodeURIComponent(matches[1]) : undefined;
        }

        window.onload = function() {
            if(getCookie("paramA")) document.getElementById("a").value = getCookie("paramA");
            if(getCookie("paramB")) document.getElementById("b").value = getCookie("paramB");
            if(getCookie("paramC")) document.getElementById("c").value = getCookie("paramC");
            if(getCookie("paramD")) document.getElementById("d").value = getCookie("paramD");
        }
    </script>
</head>
<body>
<h2>Обчислення формули</h2>
<p>Формула: <b>y = sqrt(| sin(a) - (4 * ln(b)) / c^d |)</b></p>

<form action="calculate" method="POST">
    <label for="a">Параметр a (-1.49):</label>
    <input type="number" step="any" name="a" id="a" required><br><br>

    <label for="b">Параметр b (23.4):</label>
    <input type="number" step="any" name="b" id="b" required><br><br>

    <label for="c">Параметр c (1.23):</label>
    <input type="number" step="any" name="c" id="c" required><br><br>

    <label for="d">Параметр d (2.542):</label>
    <input type="number" step="any" name="d" id="d" required><br><br>

    <button type="submit">Обчислити</button>
</form>
</body>
</html>