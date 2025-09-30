package com.own.servlet;


import com.own.dao.TaskDAO;
import com.own.pojo.Task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/TaskServlet")
public class TaskServlet extends HttpServlet {
    private TaskDAO dao = new TaskDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "view";

        switch (action) {
            case "add":
                request.getRequestDispatcher("addTask.jsp").forward(request, response);
                break;
            case "insert":
                String title = request.getParameter("title");
                String desc = request.getParameter("description");
                LocalDate due = LocalDate.parse(request.getParameter("due_date"));
                String prio = request.getParameter("priority");
                dao.addTask(new Task(title, desc, due, prio));
                response.sendRedirect("TaskServlet");
                break;
            case "delete":
                dao.deleteTask(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect("TaskServlet");
                break;
            case "complete":
                dao.markCompleted(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect("TaskServlet");
                break;

            case "pending":
                List<Task> pending = dao.getAllTasks().stream()
                        .filter(t -> !t.isCompleted())
                        .collect(Collectors.toList());
                request.setAttribute("tasks", pending);
                request.getRequestDispatcher("viewTasks.jsp").forward(request, response);
                break;
            case "overdue":
                LocalDate today = LocalDate.now();
                List<Task> overdue = dao.getAllTasks().stream()
                        .filter(t -> !t.isCompleted() && t.getDueDate().isBefore(today))
                        .collect(Collectors.toList());
                request.setAttribute("tasks", overdue);
                request.getRequestDispatcher("viewTasks.jsp").forward(request, response);
                break;
            case "sortDeadline":
                List<Task> sortedDeadline = dao.getAllTasks().stream()
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .collect(Collectors.toList());
                request.setAttribute("tasks", sortedDeadline);
                request.getRequestDispatcher("viewTasks.jsp").forward(request, response);
                break;
            case "sortPriority":
                List<String> order = List.of("HIGH", "MEDIUM", "LOW");
                List<Task> sortedPriority = dao.getAllTasks().stream()
                        .sorted(Comparator.comparing(t -> order.indexOf(t.getPriority())))
                        .collect(Collectors.toList());
                request.setAttribute("tasks", sortedPriority);
                request.getRequestDispatcher("viewTasks.jsp").forward(request, response);
                break;

            default: 
                request.setAttribute("tasks", dao.getAllTasks());
                request.getRequestDispatcher("viewTasks.jsp").forward(request, response);
        }
    }
}

