public class Speaker {
    private int speakerId;
    private String speakerName;
    private String topic;
    private String contact;

    public Speaker(int speakerId, String speakerName, String topic, String contact) {
        this.speakerId = speakerId;
        this.speakerName = speakerName;
        this.topic = topic;
        this.contact = contact;
    }

    public int getSpeakerId() {
        return speakerId;
    }

    public String getSpeakerName() {
        return speakerName;
    }

    public String getTopic() {
        return topic;
    }

    public String getContact() {
        return contact;
    }

    public void displaySpeaker() {
        System.out.println("Speaker ID: " + speakerId);
        System.out.println("Speaker Name: " + speakerName);
        System.out.println("Topic: " + topic);
        System.out.println("Contact: " + contact);
    }
}
