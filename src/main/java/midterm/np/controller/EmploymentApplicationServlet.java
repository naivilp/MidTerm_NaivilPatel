package midterm.np.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import midterm.np.model.EmploymentApplication;

@WebServlet("/submitApplication")
public class EmploymentApplicationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Fetch all form parameters from client
		String fullName = request.getParameter("fullName");
		String currentAddress = request.getParameter("currentAddress");
		String contactNumber = request.getParameter("contactNumber");
		String emailAddress = request.getParameter("emailAddress");
		String highestEducation = request.getParameter("highestEducation");
		String gender = request.getParameter("gender");
		String dateAvailable = request.getParameter("dateAvailable");
		String desiredPosition = request.getParameter("desiredPosition");
		String authorizedToWork = request.getParameter("authorizedToWork");
		String hasRelatives = request.getParameter("hasRelatives");
		String relativesExplanation = request.getParameter("relativesExplanation");

		// Parse salary with error handling
		double desiredSalary = 0.0;
		String salaryStr = request.getParameter("desiredSalary");
		if (salaryStr != null && !salaryStr.isEmpty()) {
			try {
				desiredSalary = Double.parseDouble(salaryStr);
			} catch (NumberFormatException e) {
				desiredSalary = 0.0;
			}
		}

		// Create model object and populate with form data
		EmploymentApplication application = new EmploymentApplication();
		application.setFullName(fullName);
		application.setCurrentAddress(currentAddress);
		application.setContactNumber(contactNumber);
		application.setEmailAddress(emailAddress);
		application.setHighestEducation(highestEducation);
		application.setGender(gender);
		application.setDateAvailable(dateAvailable);
		application.setDesiredPosition(desiredPosition);
		application.setDesiredSalary(desiredSalary);
		application.setAuthorizedToWork(authorizedToWork);
		application.setHasRelatives(hasRelatives);
		application.setRelativesExplanation(relativesExplanation);

		// Set model as request attribute for the view
		request.setAttribute("application", application);

		// Forward to confirmation page
		RequestDispatcher dispatcher = request.getRequestDispatcher("/confirmation.jsp");
		dispatcher.forward(request, response);
	}
}
