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
package bootstrapers;

import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.customermanagement.domain.*;
import eapli.framework.general.domain.model.Designation;
import eapli.shodrone.dronemanagement.domain.*;
import eapli.shodrone.figuremanagement.domain.Description;
import persistence.PersistenceContext;
import usermanagement.domain.ShodroneRoles;
import usermanagement.domain.UserBuilderHelper;
import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.strings.util.Strings;
import eapli.framework.validations.Invariants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import eapli.shodrone.figuremanagement.domain.*;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.*;

/**
 * Bootstrapping data app
 *
 * @author Paulo Gandra de Sousa
 */
@SuppressWarnings("squid:S106")
public class ShodroneBootstrapper implements Action {
	private static final Logger LOGGER = LoggerFactory.getLogger(ShodroneBootstrapper.class);

	private static final String POWERUSER_PWD = "poweruserA1";
	private static final String POWERUSER = "poweruser";

	private final AuthorizationService authz = AuthzRegistry.authorizationService();
	private final AuthenticationService authenticationService = AuthzRegistry.authenticationService();
	private final UserRepository userRepository = PersistenceContext.repositories().users();
	private final CategoryRepository categoryRepository = PersistenceContext.repositories().categories();
	private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
	private final CustomerRepository customerRepository = PersistenceContext.repositories().customers();

	@Override
	public boolean execute() {
		// declare bootstrap actions
		final Action[] actions = { new MasterUsersBootstrapper(), };

		registerPowerUser();
		authenticateForBootstrapping();

		registerCustomer("Customer 1", "123456789", "Street 1", "4000-000", "CREATED", "962345678");
		registerCustomer("Customer 2", "987654321", "Street 2", "5000-000", "CREATED", "961234567");
		registerCustomer("Customer 3", "312356790", "Street 3", "6000-000", "CREATED", "913223309");

		registerDroneModel("Model A", "Manufacturer A", "Java");
		registerDroneModel("Model B", "Manufacturer B", "Python");
		registerDroneModel("Model C", "Manufacturer C", "C++");

		DroneModel modelA = PersistenceContext.repositories().droneModels().findByName("Model A").orElseThrow();
		DroneModel modelB = PersistenceContext.repositories().droneModels().findByName("Model B").orElseThrow();
		DroneModel modelC = PersistenceContext.repositories().droneModels().findByName("Model C").orElseThrow();

		registerDrone("SN001", "ACTIVE", modelA);
		registerDrone("SN002", "ACTIVE", modelA);
		registerDrone("SN003", "ACTIVE", modelA);
		registerDrone("SN004", "ACTIVE", modelA);
		registerDrone("SN005", "ACTIVE", modelA);
		registerDrone("SN006", "ACTIVE", modelA);
		registerDrone("SN007", "ACTIVE", modelA);
		registerDrone("SN008", "ACTIVE", modelA);
		registerDrone("SN009", "ACTIVE", modelA);
		registerDrone("SN010", "ACTIVE", modelA);
		registerDrone("SN011", "ACTIVE", modelA);
		registerDrone("SN012", "ACTIVE", modelA);
		registerDrone("SN013", "ACTIVE", modelA);
		registerDrone("SN014", "ACTIVE", modelA);
		registerDrone("SN015", "ACTIVE", modelA);
		registerDrone("SN016", "ACTIVE", modelB);
		registerDrone("SN017", "ACTIVE", modelB);
		registerDrone("SN018", "ACTIVE", modelB);
		registerDrone("SN019", "ACTIVE", modelB);
		registerDrone("SN020", "ACTIVE", modelB);
		registerDrone("SN021", "ACTIVE", modelB);
		registerDrone("SN022", "ACTIVE", modelB);
		registerDrone("SN023", "ACTIVE", modelB);
		registerDrone("SN024", "ACTIVE", modelB);
		registerDrone("SN025", "ACTIVE", modelB);
		registerDrone("SN026", "ACTIVE", modelC);
		registerDrone("SN027", "ACTIVE", modelC);
		registerDrone("SN028", "ACTIVE", modelC);
		registerDrone("SN029", "ACTIVE", modelC);
		registerDrone("SN030", "ACTIVE", modelC);
		registerDrone("SN031", "ACTIVE", modelC);
		registerDrone("SN032", "ACTIVE", modelC);
		registerDrone("SN033", "ACTIVE", modelC);
		registerDrone("SN034", "ACTIVE", modelC);
		registerDrone("SN035", "ACTIVE", modelC);
		registerDrone("SN036", "ACTIVE", modelC);
		registerDrone("SN037", "ACTIVE", modelC);
		registerDrone("SN038", "ACTIVE", modelC);
		registerDrone("SN039", "ACTIVE", modelC);
		registerDrone("SN040", "ACTIVE", modelC);
		registerDrone("SN041", "ACTIVE", modelC);
		registerDrone("SN042", "ACTIVE", modelC);
		registerDrone("SN043", "ACTIVE", modelC);
		registerDrone("SN044", "ACTIVE", modelC);
		registerDrone("SN045", "ACTIVE", modelC);
		registerCategory("Categoria TDD");
		Customer customer = customerRepository.findAll().iterator().next(); // ou seleciona o cliente pretendido
		SystemUser user = userRepository.findAll().iterator().next(); // ou seleciona o utilizador pretendido
		registerFigure("Categoria TDD", "Figura de Teste", "F001", "v1", true, null, user);
		registerFigure("Categoria TDD", "Figura de Teste 2", "F002", "v2", true, null, user);
		registerFigure("Categoria TDD", "Figura de Teste 3", "F003", "v3", false, customer, user);
		registerFigure("Categoria TDD", "Figura de Teste 4", "F004", "v4", true, customer, user);
		registerFigure("Categoria TDD", "Figura de Teste 5", "F005", "v5", false, null, user);
		registerShowRequests();

		// execute all bootstrapping
		var ret = true;
		for (final Action boot : actions) {
			System.out.println("Bootstrapping " + nameOfEntity(boot) + "...");
			ret &= boot.execute();
		}
		return ret;
	}

	/**
	 * register a power user directly in the persistence layer as we need to
	 * circumvent authorisations in the Application Layer
	 */
	private boolean registerPowerUser() {
		final var userBuilder = UserBuilderHelper.builder();
		userBuilder.withUsername(POWERUSER).withPassword(POWERUSER_PWD).withName("joe", "power")
				.withEmail("joe@email.org").withRoles(ShodroneRoles.POWER_USER);
		final var newUser = userBuilder.build();

		SystemUser poweruser;
		try {
			poweruser = userRepository.save(newUser);
			assert poweruser != null;
			return true;
		} catch (ConcurrencyException | IntegrityViolationException e) {
			// ignoring exception. assuming it is just a primary key violation
			// due to the tentative of inserting a duplicated user
			LOGGER.warn("Assuming {} already exists (activate trace log for details)", newUser.username());
			LOGGER.trace("Assuming existing record", e);
			return false;
		}
	}

	private void registerCustomer(String name, String vatNumber, String street, String postalCode, String status, String phoneNumber) {
		Customer customer = new Customer(
				Designation.valueOf(name),
				new VatNumber(vatNumber),
				new Address(street, postalCode),
				CustomerStatus.valueOf(status),
				new PhoneNumber(phoneNumber)
		);

		customerRepository.save(customer);
	}

	private void registerDroneModel(String modelName, String manufacturer, String programmingLanguage) {
		DroneModel droneModel = new DroneModel(
				new Manufacturer(manufacturer),
				new ModelName(modelName),
				new ProgrammingLanguage(programmingLanguage)
		);
		PersistenceContext.repositories().droneModels().save(droneModel);
	}

	private void registerDrone(String serialNumber, String status, DroneModel droneModel) {
		Drone drone = new Drone(
				new SerialNumber(serialNumber),
				Status.valueOf(status),
				droneModel
		);
		PersistenceContext.repositories().drones().save(drone);
	}

	// Método para registar categoria
	private void registerCategory(String name) {
		Category category = new Category(name);
		categoryRepository.save(category);
	}

	// Método para registar figura
	private void registerFigure(String categoryName, String description, String code, String version, boolean isPublic, Customer customer, SystemUser createdBy) {
		Category category = categoryRepository.ofIdentity(categoryName).orElseThrow();
		Figure figure = new Figure(
				category,
				new Description(description),
				new Code(code),
				version,
				isPublic,
				customer,
				createdBy
		);
		figureRepository.save(figure);
	}

	private void registerShowRequests() {
		var customers = customerRepository.findAll();

		for (Customer customer : customers) {
			for (int i = 1; i <= 3; i++) {
				ShowRequest showRequest = new ShowRequest(
						customer,
						new eapli.shodrone.showmanagement.domain.valueObjects.Description("Show Request " + i),
						new NumberDrones(20),
						new Duration(1, 0),
						new Place("Place " + i),
						new Time(14 + i, 0),
						ShowRequestStatus.PENDING
				);
				PersistenceContext.repositories().showRequests().save(showRequest);
			}
		}
	}
	/**
	 * authenticate a super user to be able to register new users
	 *
	 */
	protected void authenticateForBootstrapping() {
		authenticationService.authenticate(POWERUSER, POWERUSER_PWD);
		Invariants.ensure(authz.hasSession());
	}

	private String nameOfEntity(final Action boot) {
		final var name = boot.getClass().getSimpleName();
		return Strings.left(name, name.length() - "Bootstrapper".length());
	}
}
