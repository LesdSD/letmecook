package vn.vku.gic.huy.letmecook.server;




public class Record {

	


	private final String address;

	


	private String nickname;

	




	public Record(String nickname, String address) {
		assert nickname != null : "cannot create record with null nickname";

		this.nickname = nickname;
		this.address = address;
	}

	



	boolean hasAddress() {
		return this.address != null;
	}

	



	String getAddress() {
		assert this.hasAddress();

		return this.address;
	}

	



	public String getNickname() {
		assert this.nickname != null : "nickname is null";

		return this.nickname;
	}

	



	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
}
