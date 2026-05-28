package vn.vku.gic.huy.letmecook.gui;




public enum Views {
	SPLASH(false, false, false, false, false),
	START(false, false, false, false, false),
	LOBBIES(true, true, true, true, true),
	TUTORIAL(true, true, false, true, true),
	LOBBY(true, false, true, true, true),
	GAME(true, false, false, true, true),
	HIGHSCORES(false, false, false, true, false),
	RECIPES(false, false, false, true, false),
	;

	


	public final boolean showChat;

	


	public final boolean alwaysYell;

	


	public final boolean keepChatFocused;

	


	public final boolean showSidebar;

	


	public final boolean showFullSidebar;

	






	Views(boolean showChat, boolean alwaysYell, boolean keepChatFocused, boolean showSidebar,
		boolean showFullSidebar) {
		this.showChat = showChat;
		this.alwaysYell = alwaysYell;
		this.keepChatFocused = keepChatFocused;
		this.showSidebar = showSidebar;
		this.showFullSidebar = showFullSidebar;
	}
}
