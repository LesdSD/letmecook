package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.orders.ChoppingWorkbench;
import vn.vku.gic.huy.letmecook.orders.FryerWorkbench;
import vn.vku.gic.huy.letmecook.orders.GrillWorkbench;
import vn.vku.gic.huy.letmecook.orders.Order;
import vn.vku.gic.huy.letmecook.orders.OvenWorkbench;
import vn.vku.gic.huy.letmecook.orders.Recipe;
import vn.vku.gic.huy.letmecook.orders.Workbench;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.Images;
import vn.vku.gic.huy.letmecook.util.Resource;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;




public class RecipesView extends View<BorderPane> {

	


	private static final double listSpacing = 10;

	Image grillImage = new Image(Resource.get("workbench/grill_active.png"),
		Order.SIZE.px(), Order.SIZE.px(), true, false);

	Image ovenImage = new Image(Resource.get("workbench/oven_active.png"),
		Order.SIZE.px(), Order.SIZE.px(), true, false);

	Image fryerImage = new Image(Resource.get("workbench/fryer_active.png"),
		Order.SIZE.px(), Order.SIZE.px(), true, false);

	Image choppingImage = new Image(Resource.get("workbench/chopping_active.png"),
		Order.SIZE.px(), Order.SIZE.px(), true, false);

	



	public RecipesView(Stage stage) {
		super(stage,
			Views.RECIPES,
			new BorderPane(),
			800d, 600d,
			"Let Me Cook!",
			Images.get(Images.BACKGROUND),
			Images.RETURN,
			() -> ClientGUI.changeRequestedPopUpView(null),
			"Back"
		);

		var orderList = new HBox(listSpacing);

		for (var order : Order.values()) {
			var parts = new VBox();

			var stack = order.stack().toArray();
			for (int i = 0; i < stack.length; ++i) {
				parts.getChildren().add(this.object(stack[i].getImage()));
				if (i < stack.length - 1) {
					parts.getChildren().add(this.plusSymbol());
				}
			}

			parts.getChildren().addAll(this.actionSymbol(), this.object(order.getImage()));
			parts.setAlignment(Pos.TOP_CENTER);
			parts.setStyle("-fx-background-color: rgba(30, 30, 50, 0.5);");

			orderList.getChildren().add(parts);
		}

		var transformationLists = new HBox(50);

		transformationLists.getChildren().addAll(
			this.transformationList(grillImage, new GrillWorkbench(Identifier.NONE,
				new Coords(new Units(0), new Units(0))).getRecipes()),
			this.transformationList(fryerImage, new FryerWorkbench(Identifier.NONE,
				new Coords(new Units(0), new Units(0))).getRecipes()),
			this.transformationList(choppingImage, new ChoppingWorkbench(Identifier.NONE,
				new Coords(new Units(0), new Units(0))).getRecipes()),
			this.transformationList(ovenImage, new OvenWorkbench(Identifier.NONE,
				new Coords(new Units(0), new Units(0))).getRecipes())
		);

		var panels = new HBox(50, transformationLists, orderList);

		this.pane.setCenter(panels);
	}

	




	private ImageView object(Image image) {
		var imageView = new ImageView(image);
		imageView.setFitWidth(Workbench.SIZE.px() / 2);
		return imageView;
	}

	



	private Label plusSymbol() {
		var label = new Label("+");
		label.setAlignment(Pos.CENTER);
		label.setFont(Fonts.get(Fonts.UI_PRIMARY));
		label.setTextFill(Color.WHITE);
		label.setMaxHeight(20);
		label.setMinHeight(20);
		label.setPrefHeight(20);
		return label;
	}

	



	private Label actionSymbol() {
		var label = new Label("\\/");
		label.setAlignment(Pos.CENTER);
		label.setFont(Fonts.get(Fonts.UI_PRIMARY));
		label.setTextFill(Color.WHITE);
		label.setPadding(new Insets(20, 0, 20, 0));
		return label;
	}

	





	private HBox transformationList(Image transformer, Recipe[] recipes) {
		var transformationList = new HBox(listSpacing);

		for (var recipe : recipes) {
			var parts = new VBox();

			var stack = recipe.items().toArray();
			for (int i = 0; i < stack.length; ++i) {
				parts.getChildren().add(this.object(stack[i].getImage()));
				if (i < stack.length - 1) {
					parts.getChildren().add(this.plusSymbol());
				}
			}

			parts.getChildren()
				.addAll(this.actionSymbol(), this.object(transformer), this.actionSymbol(),
					this.object(recipe.result().reduceToSingleItem().getImage()));
			parts.setAlignment(Pos.TOP_CENTER);
			parts.setStyle("-fx-background-color: rgba(30, 30, 50, 0.5);");

			transformationList.getChildren().add(parts);
		}

		return transformationList;
	}
}
