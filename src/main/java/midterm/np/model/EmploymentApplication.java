package midterm.np.model;

public class EmploymentApplication {

	private String fullName;
	private String currentAddress;
	private String contactNumber;
	private String emailAddress;
	private String highestEducation;
	private String gender;
	private String dateAvailable;
	private String desiredPosition;
	private double desiredSalary;
	private String authorizedToWork;
	private String hasRelatives;
	private String relativesExplanation;

	public EmploymentApplication() {
	}

	public EmploymentApplication(String fullName, String currentAddress, String contactNumber, String emailAddress,
			String highestEducation, String gender, String dateAvailable, String desiredPosition, double desiredSalary,
			String authorizedToWork, String hasRelatives, String relativesExplanation) {
		this.fullName = fullName;
		this.currentAddress = currentAddress;
		this.contactNumber = contactNumber;
		this.emailAddress = emailAddress;
		this.highestEducation = highestEducation;
		this.gender = gender;
		this.dateAvailable = dateAvailable;
		this.desiredPosition = desiredPosition;
		this.desiredSalary = desiredSalary;
		this.authorizedToWork = authorizedToWork;
		this.hasRelatives = hasRelatives;
		this.relativesExplanation = relativesExplanation;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getCurrentAddress() {
		return currentAddress;
	}

	public void setCurrentAddress(String currentAddress) {
		this.currentAddress = currentAddress;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getHighestEducation() {
		return highestEducation;
	}

	public void setHighestEducation(String highestEducation) {
		this.highestEducation = highestEducation;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDateAvailable() {
		return dateAvailable;
	}

	public void setDateAvailable(String dateAvailable) {
		this.dateAvailable = dateAvailable;
	}

	public String getDesiredPosition() {
		return desiredPosition;
	}

	public void setDesiredPosition(String desiredPosition) {
		this.desiredPosition = desiredPosition;
	}

	public double getDesiredSalary() {
		return desiredSalary;
	}

	public void setDesiredSalary(double desiredSalary) {
		this.desiredSalary = desiredSalary;
	}

	public String getAuthorizedToWork() {
		return authorizedToWork;
	}

	public void setAuthorizedToWork(String authorizedToWork) {
		this.authorizedToWork = authorizedToWork;
	}

	public String getHasRelatives() {
		return hasRelatives;
	}

	public void setHasRelatives(String hasRelatives) {
		this.hasRelatives = hasRelatives;
	}

	public String getRelativesExplanation() {
		return relativesExplanation;
	}

	public void setRelativesExplanation(String relativesExplanation) {
		this.relativesExplanation = relativesExplanation;
	}

	@Override
	public String toString() {
		return "EmploymentApplication [fullName=" + fullName + ", currentAddress=" + currentAddress + ", contactNumber="
				+ contactNumber + ", emailAddress=" + emailAddress + ", highestEducation=" + highestEducation
				+ ", gender=" + gender + ", dateAvailable=" + dateAvailable + ", desiredPosition=" + desiredPosition
				+ ", desiredSalary=" + desiredSalary + ", authorizedToWork=" + authorizedToWork + ", hasRelatives="
				+ hasRelatives + ", relativesExplanation=" + relativesExplanation + "]";
	}
}
