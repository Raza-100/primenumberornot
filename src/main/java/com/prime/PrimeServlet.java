package com.prime;

import java.io.IOException;
import java.io.PrintWriter;   // added
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/**
 * Servlet implementation class PrimeServlet
 */
@WebServlet("/PrimeServlet")
public class PrimeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public PrimeServlet() {
        super();
    }

	/**
	 * doGet (redirect to form)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		response.sendRedirect("index.html");
	}

	/**
	 * doPost (MAIN LOGIC HERE)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			int number = Integer.parseInt(request.getParameter("number"));

			// validation
			if (number < 0) {
				throw new IllegalArgumentException("Number cannot be negative");
			}

			boolean isPrime = true;

			if (number <= 1) {
				isPrime = false;
			} else {
				for (int i = 2; i <= number / 2; i++) {
					if (number % i == 0) {
						isPrime = false;
						break;
					}
				}
			}

			// output
			out.println("<html><body>");
			out.println("<h2>Prime Number Result</h2>");
			out.println("<p>Number: " + number + "</p>");

			if (isPrime) {
				out.println("<p style='color:green;'>It is a Prime Number</p>");
			} else {
				out.println("<p style='color:red;'>Not a Prime Number</p>");
			}

			out.println("<a href='index.html'>Check Again</a>");
			out.println("</body></html>");

		} catch (Exception e) {

			out.println("<html><body>");
			out.println("<h2 style='color:red;'>Error</h2>");
			out.println("<p>" + e.getMessage() + "</p>");
			out.println("<a href='index.html'>Try Again</a>");
			out.println("</body></html>");
		}
	}
}