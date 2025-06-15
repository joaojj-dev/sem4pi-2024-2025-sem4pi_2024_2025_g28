/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package eapli.shodrone.app.backoffice.console.presentation;

import eapli.shodrone.Application;
import eapli.shodrone.app.backoffice.console.presentation.authz.ActivateUserAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.AddUserUI;
import eapli.shodrone.app.backoffice.console.presentation.authz.DeactivateUserAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.category.EditCategoryAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.category.EditCategoryStatusAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.category.ListCategoriesAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.category.RegisterCategoryAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.figure.AddFigureAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.figure.DecomissionFigureAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.figure.ListActiveFiguresAction;
import eapli.shodrone.app.backoffice.console.presentation.authz.figure.SearchFigureAction;
import eapli.shodrone.app.backoffice.console.presentation.drone.*;
import eapli.shodrone.app.backoffice.console.presentation.showmanagement.*;
import eapli.shodrone.app.backoffice.console.presentation.utente.AcceptRefuseSignupRequestAction;
import eapli.shodrone.app.common.console.presentation.authz.MyUserMenu;
import eapli.shodrone.customermanagement.application.CustomerService;
import eapli.shodrone.app.backoffice.console.presentation.customermanagement.RegisterCustomerAction;
import usermanagement.domain.ShodroneRoles;
import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;

/**
 * TODO split this class in more specialized classes for each menu
 *
 * @author Paulo Gandra Sousa
 */
public class MainMenu extends AbstractUI {

	private static final String RETURN_LABEL = "Return ";

	private static final int EXIT_OPTION = 0;

	// USERS
	private static final int ADD_USER_OPTION = 1;
	private static final int LIST_USERS_OPTION = 2;
	private static final int DEACTIVATE_USER_OPTION = 3;
	private static final int ACTIVATE_USER_OPTION = 4;
	private static final int ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION = 5;

	// CUSTOMER
	private static final int REGISTER_CUSTOMER_OPTION = 1;

	//DRONES
	private static final int ADD_DRONE_MODEL_OPTION = 1;
	private static final int REMOVE_DRONE_MODEL_OPTION = 2;
	private static final int ADD_DRONE_OPTION = 3;
	private static final int REMOVE_DRONE_OPTION = 4;
	private static final int LIST_DRONES_OPTION = 5;
	private static final int LIST_DRONE_MODELS_OPTION = 6;
	private static final int ADD_MAINTENANCE_TYPE_OPTION = 7;
	private static final int LIST_MAINTENANCE_TYPE_OPTION = 8;
	private static final int EDIT_MAINTENANCE_TYPE_OPTION = 9;
	private static final int ADD_MAINTENANCE_RECORD_OPTION = 10;

	// FIGURE
	//crm collaborator
	private static final int LIST_FIGURE_OPTION = 1;
	private static final int SEARCH_FIGURE_OPTION = 2;
	//show designer
	private static final int ADD_FIGURE_OPTION = 1;
	//crm manager
	private static final int DECOMMISSION_FIGURE_OPTION = 1;
	private static final int CONFIGURE_TEMPLATE_OPTION = 1;

	//FIGURE CATEGORY
	private static final int ADD_FIGURE_CATEGORY = 1;
	private static final int EDIT_FIGURE_CATEGORY = 2;
	private static final int LIST_FIGURE_CATEGORY = 3;
	private static final int DA_FIGURE_CATEGORY = 4;

	// SHOW REQUEST
	private static final int REGISTER_SHOW_REQUEST_OPTION = 1;
	private static final int LIST_SHOW_REQUESTS_OPTION = 2;

	// SHOW PROPOSAL
	private static final int REGISTER_SHOW_PROPOSAL_OPTION = 1;
	private static final int SEND_SHOW_PROPOSAL_OPTION = 2;
	private static final int ADD_VIDEO_TO_PROPOSAL_OPTION = 3;
	private static final int ADD_FIGURE_TO_PROPOSAL_OPTION = 4;

	//EDIT SHOW REQUEST


	// MAIN MENU
	private static final int MY_USER_OPTION = 1;
	private static final int USERS_OPTION = 2;
	private static final int CUSTOMER_OPTION = 3;
	private static final int FIGURE_OPTION = 4;
	private static final int CATEGORY_OPTION = 5;
	private static final int SHOW_REQUEST_OPTION = 6;
	private static final int DRONES_REQUEST_OPTION = 7;
	private static final int SHOW_PROPOSAL_OPTION = 8;
	private static final int PROPOSAL_TEMPLATE_OPTION = 9;


	private static final String SEPARATOR_LABEL = "--------------";

	private final AuthorizationService authz = AuthzRegistry.authorizationService();
	private CustomerService customerService;


	@Override
	public boolean show() {
		drawFormTitle();
		return doShow();
	}

	/**
	 * @return true if the user selected the exit option
	 */
	@Override
	public boolean doShow() {
		final var menu = buildMainMenu();
		final MenuRenderer renderer;
		if (Application.settings().isMenuLayoutHorizontal()) {
			renderer = new HorizontalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
		} else {
			renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
		}
		return renderer.render();
	}

	@Override
	public String headline() {

		return authz.session().map(s -> "Backoffice [ @" + s.authenticatedUser().identity() + " ]")
				.orElse("Backoffice [ ==Anonymous== ]");
	}

	private Menu buildMainMenu() {
		final var mainMenu = new Menu();

		final Menu myUserMenu = new MyUserMenu();
		mainMenu.addSubMenu(MY_USER_OPTION, myUserMenu);

		if (!Application.settings().isMenuLayoutHorizontal()) {
			mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.DRONE_TECH)) {
			final var dronesMenu = buildDronesMenu();
			mainMenu.addSubMenu(DRONES_REQUEST_OPTION, dronesMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN)) {
			final var usersMenu = buildUsersMenu();
			mainMenu.addSubMenu(USERS_OPTION, usersMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER)) {
			final var customersMenu = buildCustomerMenu();
			mainMenu.addSubMenu(CUSTOMER_OPTION, customersMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR)) {
			final var figuresCRMcolMenu = buildFigureMenuCRMcol();
			mainMenu.addSubMenu(FIGURE_OPTION, figuresCRMcolMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER)) {
			final var figuresShowDesMenu = buildFigureMenuShowDesigner();
			mainMenu.addSubMenu(FIGURE_OPTION, figuresShowDesMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER)) {
			final var figuresCRMmanMenu = buildFigureMenuCRMMan();
			mainMenu.addSubMenu(FIGURE_OPTION, figuresCRMmanMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER)) {
			final var figuresCRMmanMenu = buildProposalTemplateMenuCRMMan();
			mainMenu.addSubMenu(PROPOSAL_TEMPLATE_OPTION, figuresCRMmanMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR)) {
			final var categoryMenu = buildCategoryMenu();
			mainMenu.addSubMenu(CATEGORY_OPTION, categoryMenu);
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR)) {
			final var showRequestsMenu = buildShowRequestsMenu();
			mainMenu.addSubMenu(SHOW_REQUEST_OPTION, showRequestsMenu);
		}

		if (!Application.settings().isMenuLayoutHorizontal()) {
			mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
		}

		if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR)) {
			final var showProposalMenu = buildShowProposalMenu();
			mainMenu.addSubMenu(SHOW_PROPOSAL_OPTION, showProposalMenu);
		}

		mainMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Bye, Bye"));

		return mainMenu;
	}

	private Menu buildCustomerMenu() {
		final var menu = new Menu("Customers >");

		menu.addItem(REGISTER_CUSTOMER_OPTION, "Register Costumer", new RegisterCustomerAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

		return menu;
	}

	private Menu buildUsersMenu() {
		final var menu = new Menu("Users >");

		menu.addItem(ADD_USER_OPTION, "Add User", new AddUserUI()::show);
		menu.addItem(LIST_USERS_OPTION, "List all Users", new ListUsersAction());
		menu.addItem(DEACTIVATE_USER_OPTION, "Deactivate User", new DeactivateUserAction());
		menu.addItem(ACTIVATE_USER_OPTION, "Activate User", new ActivateUserAction());
		menu.addItem(ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION, "Accept/Refuse Signup Request",
				new AcceptRefuseSignupRequestAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

		return menu;
	}

	private Menu buildFigureMenuCRMcol() {
		final var menu = new Menu("Figures >");

		menu.addItem(LIST_FIGURE_OPTION, "List Active Figures", new ListActiveFiguresAction());
		menu.addItem(SEARCH_FIGURE_OPTION, "Search Figure Catalogue", new SearchFigureAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

		return menu;
	}

	private Menu buildFigureMenuShowDesigner() {
		final var menu = new Menu("Figures >");
		menu.addItem(ADD_FIGURE_OPTION, "Add Figure to the Catalogue", new AddFigureAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
		return menu;
	}

	private Menu buildFigureMenuCRMMan() {
		final var menu = new Menu("Figures >");
		menu.addItem(DECOMMISSION_FIGURE_OPTION, "Decommission Figure", new DecomissionFigureAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
		return menu;
	}

	private Menu buildProposalTemplateMenuCRMMan() {
		final var menu = new Menu("Proposal Templates >");
		menu.addItem(CONFIGURE_TEMPLATE_OPTION, "Configure Proposal Template", new ConfigureTemplateAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
		return menu;
	}

	private Menu buildCategoryMenu() {
		final var menu = new Menu("Categories >");

		menu.addItem(ADD_FIGURE_CATEGORY, "Add Figure Category", new RegisterCategoryAction());
		menu.addItem(EDIT_FIGURE_CATEGORY, "Edit Figure Category", new EditCategoryAction());
		menu.addItem(LIST_FIGURE_CATEGORY, "List Figure Category", new ListCategoriesAction());
		menu.addItem(DA_FIGURE_CATEGORY, "D/A Figure Category Status", new EditCategoryStatusAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

		return menu;
	}

	private Menu buildShowRequestsMenu() {
		final var menu = new Menu("Show Requests >");

		menu.addItem(REGISTER_SHOW_REQUEST_OPTION, "Register Show Request", new RegisterShowRequestAction());
		menu.addItem(LIST_SHOW_REQUESTS_OPTION, "List Show Requests of a Client", new ListShowRequestsAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

		return menu;
	}

	private Menu buildDronesMenu() {
		final var menu = new Menu("Drones >");

		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
		menu.addItem(ADD_DRONE_MODEL_OPTION, "Add Drone Model", new AddDroneModelAction());
		menu.addItem(REMOVE_DRONE_MODEL_OPTION, "Remove Drone Model", new RemoveDroneModelAction());
		menu.addItem(ADD_DRONE_OPTION, "Add Drone", new AddDroneAction());
		menu.addItem(REMOVE_DRONE_OPTION, "Remove Drone", new RemoveDroneAction());
		menu.addItem(LIST_DRONES_OPTION, "List Drones", new ListDroneAction());
		menu.addItem(LIST_DRONE_MODELS_OPTION, "List Drone Models", new ListDroneModelAction());
		menu.addItem(ADD_MAINTENANCE_TYPE_OPTION, "Add Maintenance Type", new AddMaintenanceTypeAction());
		menu.addItem(LIST_MAINTENANCE_TYPE_OPTION, "List Maintenance Type", new ListMaintenanceTypeAction());
		menu.addItem(EDIT_MAINTENANCE_TYPE_OPTION, "Edit Maintenance Type", new EditMaintenanceTypeAction());
		menu.addItem(ADD_MAINTENANCE_RECORD_OPTION, "Add Maintenance Record", new AddMaintenanceRecordAction());

		return menu;
	}

	private Menu buildShowProposalMenu() {
		final var menu = new Menu("Show Proposals >");
		menu.addItem(REGISTER_SHOW_PROPOSAL_OPTION, "Register Show Proposal", new RegisterShowProposalAction());
		menu.addItem(SEND_SHOW_PROPOSAL_OPTION, "Send Show Proposal", new SendShowProposalAction());
		menu.addItem(ADD_VIDEO_TO_PROPOSAL_OPTION, "Add Video to Proposal", new AddVideoToProposalAction());
		menu.addItem(ADD_FIGURE_TO_PROPOSAL_OPTION, "Add Figure to Proposal", new AddFigureToShowProposalAction());
		menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
		return menu;
	}
}
