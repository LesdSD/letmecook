package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedLine;




public class ChatCommand extends Command {

	


	public static final String KEYWORD = "SAY";

	


	private final Identifier recipient;

	


	private final SanitizedLine message;

	




	public ChatCommand(String message) throws MalformedException {
		this.recipient = Identifier.NONE;
		this.message = SanitizedLine.createOrThrow(message);
	}

	





	public ChatCommand(Identifier recipient, String message) throws MalformedException {
		if (recipient.isNone()) {
			throw new MalformedException("no recipient");
		}

		this.recipient = recipient;
		this.message = SanitizedLine.createOrThrow(message);
	}

	





	public static ChatCommand fromArguments(String arguments) throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("arguments is null");
		}

		var recipientAndMessage = arguments.split(" ", 2);

		if (recipientAndMessage.length != 2) {
			throw new MalformedException("malformed arguments");
		}

		var recipient = Identifier.fromString(recipientAndMessage[0]);

		if (recipient.isNone()) {
			return new ChatCommand(recipientAndMessage[1]);
		}

		return new ChatCommand(recipient, recipientAndMessage[1]);
	}

	



	public String getMessage() {
		return this.message.toString();
	}

	



	public Identifier getRecipient() {
		assert this.isWhispered() : "cannot get recipient of public chat command";

		return this.recipient;
	}

	



	public boolean isWhispered() {
		return !this.recipient.isNone();
	}

	



	@Override
	public String toString() {
		return super.toString() + ChatCommand.KEYWORD + " " + this.recipient + " "
			+ this.getMessage();
	}
}
