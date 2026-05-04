
public class OnlineTraining extends Training {
	private String meetingLink;
	
	public OnlineTraining() {
		meetingLink = "https://meet.google.com/13465";
	}

	

	public OnlineTraining(String moduleName, int duration, String meetingLink) {
		super(moduleName, duration);
		this.meetingLink = meetingLink;
	}



	public String getMeetingLink() {
		return meetingLink;
	}

	public void setMeetingLink(String meetingLink) {
		this.meetingLink = meetingLink;
	}
	
	public void conductTraining() {
		System.out.println("Conducting a training on " +getModuleName()+ " For " +getDuration()+ " hours at using the link "+meetingLink);
	}    
	public String getDetails() {
		String details= super.getDetails()+ "\nMeeting link "+meetingLink;
		return details;
	}
}
