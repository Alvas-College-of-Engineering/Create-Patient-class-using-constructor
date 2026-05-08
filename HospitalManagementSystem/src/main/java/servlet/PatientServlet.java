package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Patient;

@WebServlet("/PatientServlet")
public class PatientServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("patientId"));
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String illness = request.getParameter("illness");

        Patient patient = new Patient(id, name, age, illness);

        Cookie cookie = new Cookie("patientName", name);
        response.addCookie(cookie);

        request.setAttribute("patient", patient);

        request.getRequestDispatcher("patient-result.jsp")
               .forward(request, response);
    }
}