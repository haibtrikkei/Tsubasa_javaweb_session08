<%--
  Created by IntelliJ IDEA.
  User: BuiThanhHai
  Date: 8/7/2025
  Time: 8:50 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Insert Student</title>
</head>
<body>
    <h1>INSERT STUDENT</h1>
    <h3 style="color: red">${error}</h3>
    <form:form modelAttribute="s" method="post" action="/student">
        <table>
            <tr>
                <td>Student id: </td>
                <td>
                    <form:input path="id"/><br/>
                    <form:errors path="id" cssStyle="color: red"/>
                </td>
            </tr>
            <tr>
                <td>Student name: </td>
                <td>
                    <form:input path="name"/><br/>
                    <form:errors path="name" cssStyle="color: red"/>
                </td>
            </tr>
            <tr>
                <td>Address: </td>
                <td>
                    <form:textarea path="address"/><br/>
                    <form:errors path="address" cssStyle="color: red"/>
                </td>
            </tr>
            <tr>
                <td>Class name: </td>
                <td>
                    <form:input path="className"/><br/>
                    <form:errors path="className" cssStyle="color: red"/>
                </td>
            </tr>
            <tr>
                <td></td>
                <td>
                    <input type="submit" value="Insert"/>
                    <input type="reset" value="Clear"/>
                </td>
            </tr>
        </table>
    </form:form>
</body>
</html>
