# US211 - Register Users
=======================================

# 1. Requirements

US211 - As Administrator, I want to be able to register users of the backoffice. This must also be achieved by a bootstrap process.

### 1.1 Specifications and feedback from client

_Any specifications for now._

# 2. Analysis

## 2.1 Excerpt from Domain Model

**Test 1:** Test to verify if Builder returns SystemUser 

    @Test
    void testBuilderReturnsSystemUserBuilder() {
        SystemUserBuilder builder = UserBuilderHelper.builder();
        assertNotNull(builder, "SystemUserBuilder não deve ser nulo");
        assertTrue(builder instanceof SystemUserBuilder, "Deve retornar uma instância de SystemUserBuilder");
    }

**Test 2:** Test to verify if sign up returns SystemUser

    @Test
    void testSignupBuilderReturnsSignupRequestBuilder() {
        SignupRequestBuilder signupBuilder = UserBuilderHelper.signupBuilder();
        assertNotNull(signupBuilder, "SignupRequestBuilder não deve ser nulo");
        assertTrue(signupBuilder instanceof SignupRequestBuilder, "Deve retornar uma instância de SignupRequestBuilder");
    }

**Test 3:** Test to verify if password policy is satisfied

    @Test
    void testPasswordMeetsRequirements() {
        assertTrue(policy.isSatisfiedBy("Password1"));
    }

**Test 4:** Test to verify if password is too short

    @Test
    void testPasswordTooShort() {
        assertFalse(policy.isSatisfiedBy("Pass1"));
    }

**Test 5:** Test to verify if password has at least one digit

    @Test
    void testPasswordWithoutDigit() {
        assertFalse(policy.isSatisfiedBy("Password"));
    }

**Test 6:** Test to verify if password has at least one Capital Letter

    @Test
    void testPasswordWithoutCapitalLetter() {
        assertFalse(policy.isSatisfiedBy("password1"));
    }

**Test 7:** Test to verify if password strength is weak

    @Test
    void testPasswordStrengthWeak() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Pass1"));
    }

**Test 8:** Test to verify if password strength is acceptable

    @Test
    void testPasswordStrengthGood() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("Password1"));
    }

**Test 9:** Test to verify if password strength is strong

    @Test
    void testPasswordStrengthExcellent() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Password1$"));
    }

**Test 10:** Test to verify if roles are not null

    @Test
    void testNonUserValues() {
        Role[] roles = ShodroneRoles.nonUserValues();
        assertNotNull(roles);
        assertTrue(roles.length > 0);
    }

**Test 11:** Test to verify if user is a collaborator

    @Test
    void testIsCollaborator() {
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.ADMIN));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.CRM_COLLABORATOR));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.CRM_MANAGER));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.DRONE_TECH));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.SHOW_DESIGNER));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.UTENTE));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.REPRESENTATIVE));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.CUSTOMER));
    }


## 2.2 System Sequence Diagram (SSD)

![US211-SSD](svg/US211-SSD.svg)

# 3. Design

## 3.1. Rationale

## 3.1.1 Sequence Diagram (SD)

![US211-SD](svg/US211-SD.svg)

## 3.2. Class Diagram


## 3.3. Applied Patterns

### Creator

### Repository

### Factory

### Information Expert

## 3.4. Tests

_Based on the Framework given._

# 4. Implementation

_Based on the Framework given._

# 5. Integration/Demonstration

_The US has been fully implemented._

# 6. Observations

_Any observations for now._