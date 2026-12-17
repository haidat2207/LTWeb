package controller;

import java.io.*;
import jakarta.mail.MessagingException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import business.User;
import data.UserDB;
import util.*;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String url = "/index.jsp";
        if (action.equals("join")) {
            url = "/index.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User(firstName, lastName, email);

            if (UserDB.emailExists(email)) {
                request.setAttribute("message",
                        "This email address is already in use. Please enter a different email address.");
                request.setAttribute("user", user);
                url = "/index.jsp";
            } else {
                UserDB.insert(user);
                request.setAttribute("user", user);

                String to = email;
                String from = "email_list@murach.com";
                String subject = "Welcome to our email list";
                String body = "Dear " + firstName + ",\n\n"
                        + "Thanks for joining our email list. "
                        + "We'll make sure to send "
                        + "you announcements about new products "
                        + "and promotions.\n"
                        + "Have a great day and thanks again!\n\n"
                        + "Kelly Slivkoff\n"
                        + "Mike Murach & Associates";
                boolean isBodyHTML = false;
                String mode = "web";   // "local" = test, "gmail" = SMTP, "web" = Apps Script (dùng trên Render)
                try {
                    if (mode.equals("web")) {
                        MailUtilWeb.sendMail(to, from, subject, body, isBodyHTML);
                    } else if (mode.equals("gmail")) {
                        MailUtilGmail.sendMail(to, from, subject, body, isBodyHTML);
                    } else {
                        MailUtilLocal.sendMail(to, from, subject, body, isBodyHTML);
                    }
                } catch (MessagingException e) {
                    String errorMessage
                            = "ERROR: Unable to send email. "
                            + "Check Tomcat logs for details.<br>"
                            + "NOTE: You may need to configure your system "
                            + "as described in chapter 14.<br>"
                            + "ERROR MESSAGE: " + e.getMessage();
                    request.setAttribute("errorMessage", errorMessage);
                    this.log(
                            "Unable to send email. \n"
                                    + "Here is the email you tried to send: \n"
                                    + "=====================================\n"
                                    + "TO: " + email + "\n"
                                    + "FROM: " + from + "\n"
                                    + "SUBJECT: " + subject + "\n\n"
                                    + body + "\n\n");
                }
                url = "/thanks.jsp";
            }
        }
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }
}