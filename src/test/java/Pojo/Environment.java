package Pojo;

public class Environment {
	
	private String url;
	private String user_name;
	private String password;
	private int MAX_NUM_OF_ATTEMPTS;
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getMAX_NUM_OF_ATTEMPTS() {
		return MAX_NUM_OF_ATTEMPTS;
	}
	public void setMAX_NUM_OF_ATTEMPTS(int mAX_NUM_OF_ATTEMPTS) {
		MAX_NUM_OF_ATTEMPTS = mAX_NUM_OF_ATTEMPTS;
	}	
	

}
