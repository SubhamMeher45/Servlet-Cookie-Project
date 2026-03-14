import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class VisitCounterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int visitCount = 1;   

        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("visitCount")) {
                    visitCount = Integer.parseInt(c.getValue());
                    visitCount++;
                }
            }
        }

        
        Cookie visitCookie = new Cookie("visitCount",
                                         String.valueOf(visitCount));

        visitCookie.setMaxAge(60*60*24); 
        res.addCookie(visitCookie);

        out.println("<h2>Number of Visits: " + visitCount + "</h2>");
    }
}