package vn.vku.gic.huy.letmecook.server;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.GameScoreCommand;
import vn.vku.gic.huy.letmecook.commands.GameTimeCommand;
import vn.vku.gic.huy.letmecook.commands.GameUpdateWorkbenchCommand;
import vn.vku.gic.huy.letmecook.commands.PlayerHoldingCommand;
import vn.vku.gic.huy.letmecook.gui.ClientGUI;
import vn.vku.gic.huy.letmecook.gui.KitchenView;
import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.orders.BinWorkbench;
import vn.vku.gic.huy.letmecook.orders.ChoppingWorkbench;
import vn.vku.gic.huy.letmecook.orders.CustomerWorkbench;
import vn.vku.gic.huy.letmecook.orders.FryerWorkbench;
import vn.vku.gic.huy.letmecook.orders.GrillWorkbench;
import vn.vku.gic.huy.letmecook.orders.Item;
import vn.vku.gic.huy.letmecook.orders.ItemWorkbench;
import vn.vku.gic.huy.letmecook.orders.Order;
import vn.vku.gic.huy.letmecook.orders.OvenWorkbench;
import vn.vku.gic.huy.letmecook.orders.PlateWorkbench;
import vn.vku.gic.huy.letmecook.orders.State;
import vn.vku.gic.huy.letmecook.orders.TransformerWorkbench;
import vn.vku.gic.huy.letmecook.orders.Workbench;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.IdentifierFactory;
import vn.vku.gic.huy.letmecook.util.Images;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Messenger;
import vn.vku.gic.huy.letmecook.util.Rect;
import vn.vku.gic.huy.letmecook.util.Schedule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.scene.input.KeyCode;




public class Game {

	


	public static final Units HEIGHT = new Units(10);

	
	public static final Units WIDTH = new Units(11);

	public static final Rect PLAYABLE_AREA = Game.slots(2, 3, Game.WIDTH.u() - 2,
		Game.HEIGHT.u() - 3);

	


	public static final int TPS = 30;

	


	public static final int POSITION_TPS = 3;

	


	public static final int WORKBENCH_TPS = 5;
	


	private static final int WORKBENCH_TICK_INTERVAL = TPS / WORKBENCH_TPS;

	


	public static final int DURATION_SECONDS = 120;

	



	public static final Units UNITS_PER_TICK = new Units(4d / TPS);

	


	public final Rect[] barriers = new Rect[]{
		slots(4, 3, 6, 1), 		
		slots(Game.WIDTH.u() - 1, 4.5, 1, 5.5), 		
		slots(2, Game.HEIGHT.u() - 1, Game.WIDTH.u() - 2, 1), 		
		slots(2, 3, 1, 7), 		
		slots(5.25, 6, 2.5, 0.75), 		
	};

	


	public final AtomicInteger ticksUntilGameOver;

	


	private final Lobby lobby;

	


	private final IdentifierFactory identifierFactory = new IdentifierFactory();

	


	public final Workbench[] workbenches = new Workbench[]{
		new CustomerWorkbench(this.identifierFactory.next(), slot(4, 3)),
		new CustomerWorkbench(this.identifierFactory.next(), slot(5, 3)),
		new CustomerWorkbench(this.identifierFactory.next(), slot(6, 3)),
		new CustomerWorkbench(this.identifierFactory.next(), slot(7, 3)),
		new CustomerWorkbench(this.identifierFactory.next(), slot(8, 3)),

		new ItemWorkbench(this.identifierFactory.next(), slot(2, 4), Item.DRINK),
		new GrillWorkbench(this.identifierFactory.next(), slot(2, 5)),
		new GrillWorkbench(this.identifierFactory.next(), slot(2, 6)),

		new FryerWorkbench(this.identifierFactory.next(), slot(2, 7)),
		new FryerWorkbench(this.identifierFactory.next(), slot(2, 8)),

		new ItemWorkbench(this.identifierFactory.next(), slot(3, 9), Item.BREAD),
		new ItemWorkbench(this.identifierFactory.next(), slot(4, 9), Item.CHEESE),
		new ItemWorkbench(this.identifierFactory.next(), slot(5, 9), Item.TOMATO),
		new ItemWorkbench(this.identifierFactory.next(), slot(6, 9), Item.RAW_PATTY),
		new ItemWorkbench(this.identifierFactory.next(), slot(7, 9), Item.RAW_CHICKEN),
		new ItemWorkbench(this.identifierFactory.next(), slot(8, 9), Item.POTATO),
		new ItemWorkbench(this.identifierFactory.next(), slot(9, 9), Item.SALAD_HEAD),

		new BinWorkbench(this.identifierFactory.next(), slot(10, 4)),
		new ChoppingWorkbench(this.identifierFactory.next(), slot(10, 5)),
		new ChoppingWorkbench(this.identifierFactory.next(), slot(10, 6)),
		new OvenWorkbench(this.identifierFactory.next(), slot(10, 7)),
		new OvenWorkbench(this.identifierFactory.next(), slot(10, 8)),

		new PlateWorkbench(this.identifierFactory.next(), slot(5, 6)),
		new PlateWorkbench(this.identifierFactory.next(), slot(6, 6)),
		new PlateWorkbench(this.identifierFactory.next(), slot(7, 6)),
	};

	


	private final Player tutorialPlayer;

	


	private int score = 0;

	




	private final Schedule tick = Schedule.atFixedRate(this::tick, 1000 / TPS, "tick");

	





	public Game(Lobby lobby, int ticksUntilGameOver, Player tutorialPlayer) {
		assert lobby != null;

		this.lobby = lobby;
		this.ticksUntilGameOver = new AtomicInteger(ticksUntilGameOver);
		this.tutorialPlayer = tutorialPlayer;

	
	}

	





	private static Coords slot(double x, double y) {
		return new Coords(new Units((x - 0.5) * Workbench.SIZE.u()),
			new Units((y - 0.5) * Workbench.SIZE.u()));
	}

	







	private static Rect slots(double x, double y, double width, double height) {
		Coords slot = Game.slot(x + (width - 1) / 2, y + (height - 1) / 2);

		return new Rect(slot.getX(), slot.getY(), new Units(width * Workbench.SIZE.u()),
			new Units(height * Workbench.SIZE.u()));
	}

	



	public Lobby getLobby() {
		if (getTutorialPlayer() != null) {
			this.lobby.setTutorial(true);
		}
		return this.lobby;
	}

	



	public Player getTutorialPlayer() {
		return this.tutorialPlayer;
	}

	


	public void stop() {
		this.tick.stop();
	}

	



	public int getScore() {
		return this.score;
	}

	



	public void forceSetScore(int score) {
		this.score = score;
	}

	private boolean[] unavailableCustomerAppearances(CustomerWorkbench ignoredWorkbench) {
		boolean[] unavailable = new boolean[Images.CUSTOMER_COUNT];

		for (var workbench : this.workbenches) {
			if (workbench == ignoredWorkbench || !(workbench instanceof CustomerWorkbench customerWorkbench)
				|| customerWorkbench.getOrder().isEmpty()) {
				continue;
			}

			unavailable[Images.customerVariant(customerWorkbench.getRandomInteger())] = true;
		}

		return unavailable;
	}

	




	private Workbench getWorkbenchByIdentifier(Identifier identifier) {
		for (var workbench : this.workbenches) {
			if (workbench.getIdentifier().equals(identifier)) {
				return workbench;
			}
		}

		assert false : "unknown workbench identifier";

		return null;
	}

	




	public Optional<Workbench> getWorkbenchIfInReach(Player player) {
		Workbench closestWorkbench = null;
		Units smallestDistance = new Units(0);

		for (var workbench : this.workbenches) {
			Units distance = Coords.distance(workbench.getRect(),
				player.getRect());
			if (distance.u() < smallestDistance.u() || closestWorkbench == null) {
				closestWorkbench = workbench;
				smallestDistance = distance;
			}
		}

		if (closestWorkbench != null && closestWorkbench.getRect()
			.isInInteractionRadius(player.getRect())) {
			return Optional.of(closestWorkbench);
		}

		return Optional.empty();
	}

	




	public Optional<Workbench> interact(Player player) {
		var workbenchOrEmpty = this.getWorkbenchIfInReach(player);

		if (workbenchOrEmpty.isEmpty()) {
			return Optional.empty();
		}

		Workbench workbench = workbenchOrEmpty.get();

		player.setHolding(workbench.trade(player.getHolding()));

		return workbenchOrEmpty;
	}

	public Workbench consumeWorkbenchCommand(
		GameUpdateWorkbenchCommand gameUpdateWorkbenchCommand) {
		Workbench workbench = this.getWorkbenchByIdentifier(
			gameUpdateWorkbenchCommand.getWorkbenchIdentifier());

		synchronized (Objects.requireNonNull(workbench)) {
			workbench.forceSetState(gameUpdateWorkbenchCommand.getState());
			workbench.forceSetContentsAccordingToState(gameUpdateWorkbenchCommand.getContents());
			workbench.ticksUntilStateChange.set(
				gameUpdateWorkbenchCommand.getTicksUntilStateChange());
			workbench.setGameScoreAtLastUpdate(this.getScore());
			if (workbench instanceof CustomerWorkbench customerWorkbench) {
				customerWorkbench.forceSetRandomInteger(
					gameUpdateWorkbenchCommand.getCustomerAppearance());
			}
		}

		return workbench;
	}

	




	public void consumeHoldingCommand(Player player, PlayerHoldingCommand playerHoldingCommand) {
		player.setHolding(playerHoldingCommand.getStack());
	}

	





	public void movePlayerBy(Player player, Units x, Units y) {
		Rect now = player.getRect().copy();
		Rect next = now.copy();

		
		next.setLeft(new Units(Math.max(PLAYABLE_AREA.getLeft().u(), now.getLeft().u() + x.u())));
		next.setTop(new Units(Math.max(PLAYABLE_AREA.getTop().u(), now.getTop().u() + y.u())));

		
		int iterations = 0;
		while (true) {
			++iterations;
			assert iterations < 100 : "could not avoid collision";

			
			Rect obstacle = null;
			for (var barrier : this.barriers) {
				if (next.isWithin(barrier)) {
					obstacle = barrier;
				}
			}
			if (obstacle == null) {
				break;
			}

			boolean nowBelowObstacleBottom = now.getTop().u() >= obstacle.getBottom().u();
			boolean nextAboveObstacleBottom = next.getTop().u() < obstacle.getBottom().u();

			boolean nowAboveObstacleTop = now.getBottom().u() <= obstacle.getTop().u();
			boolean nextBelowObstacleTop = next.getBottom().u() > obstacle.getTop().u();

			boolean nowWestOfObstacleLeft = now.getRight().u() <= obstacle.getLeft().u();
			boolean nextEastOfObstacleLeft = next.getRight().u() > obstacle.getLeft().u();

			boolean nowEastOfObstacleRight = now.getLeft().u() >= obstacle.getRight().u();
			boolean nextWestOfObstacleRight = next.getLeft().u() < obstacle.getRight().u();

			if (nowBelowObstacleBottom && nextAboveObstacleBottom) { 			
				next.setTop(obstacle.getBottom());
			} else if (nowAboveObstacleTop && nextBelowObstacleTop) { 			
				next.setBottom(obstacle.getTop());
			}

			if (nowWestOfObstacleLeft && nextEastOfObstacleLeft) { 			
				next.setRight(obstacle.getLeft());
			} else if (nowEastOfObstacleRight && nextWestOfObstacleRight) { 			
				next.setLeft(obstacle.getRight());
			}
		}

		
		next.setLeft(new Units(
			Math.min(next.getLeft().u(), PLAYABLE_AREA.getRight().u() - now.getWidth().u())));
		next.setTop(new Units(
			Math.min(next.getTop().u(), PLAYABLE_AREA.getBottom().u() - now.getHeight().u())));

		player.getRect().setX(next.getX());
		player.getRect().setY(next.getY());
	}

	



	private Object tick() {
		if (!this.lobby.isServerSide && !Client.the().hasOwnActor()) {
			Messenger.warn("Not ticking - have no own actor.");
			return null;
		}

		int currentTick = this.ticksUntilGameOver.decrementAndGet();

			
			if (currentTick % WORKBENCH_TICK_INTERVAL == 0) {
			for (var workbench : this.workbenches) {
				
				boolean tickingTransformerWorkbench =
					workbench instanceof TransformerWorkbench && (
						workbench.getState() == State.ACTIVE || workbench.getState()
							== State.FINISHED);
				boolean tickingCustomerWorkbench = workbench instanceof CustomerWorkbench;

				
				var ticks = 0;
				if (tickingTransformerWorkbench || tickingCustomerWorkbench) {
					ticks = workbench.ticksUntilStateChange.addAndGet(-WORKBENCH_TICK_INTERVAL);
				}

				
				boolean applyStateChange = ticks < 0 && this.lobby.isServerSide;

				
				if (applyStateChange) {
					if (tickingTransformerWorkbench) {
						switch (workbench.getState()) {
							case ACTIVE -> {
								workbench.forceSetState(State.FINISHED);
								workbench.ticksUntilStateChange.set(
									((TransformerWorkbench) workbench).getRecipe()
										.expirationTimeSeconds() * TPS);
							}
							case FINISHED -> {
								if (((TransformerWorkbench) workbench).getRecipe()
									.expirationTimeSeconds() > 0) {
									workbench.forceSetState(State.EXPIRED);
								} else {
									
									applyStateChange = false;
								}
							}
						}
					} else {
						switch (workbench.getState()) {
							case ACTIVE -> {
								workbench.forceSetState(State.EXPIRED);
								workbench.ticksUntilStateChange.set(
									CustomerWorkbench.EXPIRED_COOLDOWN_SECONDS * TPS);
							}
							case FINISHED, EXPIRED -> {
								if (workbench.getState() == State.FINISHED) {
									this.score += ((CustomerWorkbench) workbench).getOrder()
										.orElseThrow().getPrice();
									this.lobby.broadcast(
										new GameScoreCommand(this.getScore()));
								}
								workbench.forceSetState(State.IDLE);
								((CustomerWorkbench) workbench).forceSetOrder(null);
								workbench.ticksUntilStateChange.set(
									CustomerWorkbench.IDLE_COOLDOWN_SECONDS * TPS);
							}
							case IDLE -> {
								CustomerWorkbench customerWorkbench = (CustomerWorkbench) workbench;
								customerWorkbench.forceSetState(State.ACTIVE);
								customerWorkbench.forceSetOrder(Order.pickRandom());
								customerWorkbench.nextRandomInteger(
									this.unavailableCustomerAppearances(customerWorkbench));
								customerWorkbench.ticksUntilStateChange.set(
									customerWorkbench.getOrder().orElseThrow()
										.getExpirationTimeSeconds() * TPS);
							}
						}
					}
				}

				if (applyStateChange) {
					
					this.lobby.broadcast(workbench.representedAsCommands());
				}
			}
		}

		
		if (this.lobby.isServerSide) {
			return null;
		}

		Actor actor = Client.the().getOwnActor();
		Player player;
		if (this.getTutorialPlayer() != null) {
			player = this.getTutorialPlayer();
		} else {
			var playerOrEmpty = actor.member().orElseThrow().player();
			if (playerOrEmpty.isEmpty()) {
				return null;
			}
			player = playerOrEmpty.orElseThrow();
		}

		
		if (ClientGUI.exists() && ClientGUI.the()
			.getActiveView() instanceof KitchenView kitchenView) {
			Units vx = new Units(
				UNITS_PER_TICK.u() * ((kitchenView.keys.getOrDefault(KeyCode.D, false) ? 1 : 0)
					- (
					kitchenView.keys.getOrDefault(KeyCode.A, false) ? 1 : 0)));
			Units vy = new Units(
				UNITS_PER_TICK.u() * ((kitchenView.keys.getOrDefault(KeyCode.S, false) ? 1 : 0)
					- (
					kitchenView.keys.getOrDefault(KeyCode.W, false) ? 1 : 0)));

			
			if (vx.u() != 0 && vy.u() != 0) {
				vx = new Units(vx.u() * Math.cos(Math.PI / 4));
				vy = new Units(vy.u() * Math.sin(Math.PI / 4));
			}
			this.movePlayerBy(player, vx, vy);
		}

		
		if (this.getTutorialPlayer() == null && currentTick % (TPS / POSITION_TPS) == 0) {
			Client.the().tryMove(player.getRect());
		}

		return null;
	}

	


	private void printWorkbenches() {
		StringBuilder sb = new StringBuilder("Workbenches:\n");
		for (var workbench : this.workbenches) {
			sb.append("[");
			sb.append(workbench.getIdentifier());
			sb.append("] ");
			if (workbench instanceof CustomerWorkbench) {
				sb.append("Customer");
			} else if (workbench instanceof GrillWorkbench) {
				sb.append("Grill");
			} else if (workbench instanceof ItemWorkbench) {
				sb.append("Item");
			} else if (workbench instanceof PlateWorkbench) {
				sb.append("Plate");
			}
			sb.append(" @ ");
			sb.append(String.format("%.2f,%.2f", workbench.getRect().getLeft().u(),
				workbench.getRect().getTop().u()));
			sb.append(" <");
			sb.append(workbench.getState());
			sb.append(">: ");
			sb.append(workbench.peekContents());
			sb.append("\n");
		}
		Messenger.info(sb.toString());
	}

	



	public Command timeRepresentedAsCommand() {
		GameTimeCommand time = null;

		try {
			time = new GameTimeCommand(this.lobby.getName(), this.ticksUntilGameOver.get());
		} catch (MalformedException e) {
			assert false : "lobby returned malformed name";
		}

		return time;
	}

	



	public Command[] representedAsCommands() {
		var commands = new ArrayList<Command>();

		
		commands.add(this.timeRepresentedAsCommand());

		
		commands.add(new GameScoreCommand(this.score));

		
		for (var workbench : this.workbenches) {
			commands.addAll(Arrays.asList(workbench.representedAsCommands()));
		}

		
		for (var actor : this.lobby.getActors()) {
			var playerOrEmpty = actor.member().orElseThrow().player();
			if (playerOrEmpty.isPresent()) {
				commands.addAll(
					Arrays.asList(
						playerOrEmpty.orElseThrow().representedAsCommands(actor)));
			}
		}

		return commands.toArray(new Command[0]);
	}
}
