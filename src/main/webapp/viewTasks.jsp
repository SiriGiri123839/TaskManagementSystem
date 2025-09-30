<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.own.pojo.Task" %>
<html>
<head>
    <title>Task Management</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f4f8; padding: 20px; }
        h2 { color: #333; }
        .buttons { margin-bottom: 15px; }
        .buttons a { 
            text-decoration: none; 
            padding: 6px 12px; 
            margin-right: 5px; 
            border-radius: 4px; 
            color: white; 
            background-color: #4CAF50; 
        }
        .buttons a:hover { background-color: #45a049; }
        table { border-collapse: collapse; width: 100%; background: #fff; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: center; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f9f9f9; }
        .complete-btn { background-color: #2196F3; color: white; padding: 5px 10px; border-radius: 4px; text-decoration: none; }
        .delete-btn { background-color: #f44336; color: white; padding: 5px 10px; border-radius: 4px; text-decoration: none; }
        .complete-btn:hover { background-color: #1976D2; }
        .delete-btn:hover { background-color: #d32f2f; }
    </style>
</head>
<body>
<h2>Task Management System</h2>

<div class="buttons">
    <a href="TaskServlet?action=pending">Pending Tasks</a>
    <a href="TaskServlet?action=overdue">Overdue Tasks</a>
    <a href="TaskServlet?action=sortDeadline">Sort by Deadline</a>
    <a href="TaskServlet?action=sortPriority">Sort by Priority</a>
    <a href="TaskServlet?action=add">Add Task</a>
</div>

<table>
<tr>
    <th>ID</th>
    <th>Title</th>
    <th>Due Date</th>
    <th>Priority</th>
    <th>Completed</th>
    <th>Actions</th>
</tr>
<%
    List<Task> tasks = (List<Task>) request.getAttribute("tasks");
    if (tasks != null && !tasks.isEmpty()) {
        for(Task t : tasks) {
%>
<tr>
    <td><%= t.getId() %></td>
    <td><%= t.getTitle() %></td>
    <td><%= t.getDueDate() %></td>
    <td><%= t.getPriority() %></td>
    <td><%= t.isCompleted() ? "Yes" : "No" %></td>
    <td>
        <% if (!t.isCompleted()) { %>
            <a href="TaskServlet?action=complete&id=<%= t.getId() %>" class="complete-btn">Complete</a>
        <% } %>
        <a href="TaskServlet?action=delete&id=<%= t.getId() %>" class="delete-btn">Delete</a>
    </td>
</tr>
<%      }
    } else { %>
<tr>
    <td colspan="6">No tasks found!</td>
</tr>
<% } %>
</table>
</body>
</html>
