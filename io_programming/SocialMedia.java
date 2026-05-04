package io_programming;

import java.io.Serializable;

public class SocialMedia implements Serializable{
	private String name;
	private int userCount;

	//media count(static) not serialized because it is static 
	private transient int popularity;
	
	public SocialMedia() {
		// TODO Auto-generated constructor stub
	}

	public SocialMedia(String name, int userCount) {
		super(); 
		this.name = name;
		this.userCount = userCount;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getUserCount() {
		return userCount;
	}

	public void setUserCount(int userCount) {
		this.userCount = userCount;
	}

	@Override
	public String toString() {
		return "SocialMedia [name=" + name + ", userCount=" + userCount + "]";
	}
	
}
