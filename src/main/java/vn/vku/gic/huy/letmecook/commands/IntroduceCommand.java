package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedName;




public class IntroduceCommand extends Command {

	


	public static final String KEYWORD = "INTRO";

	


	private final SanitizedName nickname;

	




	public IntroduceCommand(String nickname) throws MalformedException {
		this.nickname = SanitizedName.createOrThrow(nickname);
	}

	





	public static IntroduceCommand fromArguments(String arguments) throws MalformedException {
		return new IntroduceCommand(arguments);
	}

	



	public String getNickname() {
		return this.nickname.toString();
	}

	



	@Override
	public String toString() {
		return super.toString() + IntroduceCommand.KEYWORD + " " + this.nickname;
	}
}
