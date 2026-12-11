# Manual Test Cases — OrangeHRM Login & Authentication

**Application:** OrangeHRM Open Source Demo  
**URL:** https://opensource-demo.orangehrmlive.com/web/index.php/auth/login  
**Module:** Login and authentication

> These are planned test cases. Execute them against the live application and record the actual result and status. Do not mark a test as passed without execution.

| TC ID | Test scenario | Type | Preconditions | Test data | Steps | Expected result | Priority |
|---|---|---|---|---|---|---|---|
| TC01 | Login with valid credentials | Positive | Login page is open; valid demo credentials are available. | Valid demo username and password | 1. Open login page. 2. Enter valid username. 3. Enter valid password. 4. Click Login. | User is authenticated and redirected to the Dashboard. | High |
| TC02 | Logout successfully after login | Positive | User is logged in and Dashboard is visible. | Authenticated demo user | 1. Open the user/profile menu. 2. Select Logout. 3. Observe the page. | Session ends and the login page is displayed. | High |
| TC03 | Login with an invalid password | Negative | Login page is open. | Valid username; incorrect password | 1. Enter valid username. 2. Enter incorrect password. 3. Click Login. | Login is rejected and an appropriate error message is displayed. | High |
| TC04 | Login with an invalid username | Negative | Login page is open. | Invalid username; test password | 1. Enter invalid username. 2. Enter a password. 3. Click Login. | Login is rejected and an appropriate error message is displayed. | High |
| TC05 | Submit with username empty | Negative | Login page is open. | Username blank; password populated | 1. Leave username empty. 2. Enter a password. 3. Click Login. | User is not authenticated; required-field validation or an appropriate error is displayed. | High |
| TC06 | Submit with both fields empty (zero-character boundary) | Boundary + Negative | Login page is open. | Username = empty string (0 characters); password = empty string (0 characters) | 1. Leave both fields empty. 2. Click Login. | User is not authenticated; required-field validation or an appropriate error is displayed. | High |
| TC07 | Submit with password empty | Negative | Login page is open. | Valid demo username; password blank | 1. Enter valid username. 2. Leave password empty. 3. Click Login. | User is not authenticated; password validation or an appropriate error is displayed. | High |
| TC08 | Open Dashboard URL without authentication | Negative / Access control | User is logged out; capture the Dashboard URL from a valid authenticated session. | Observed Dashboard URL | 1. Log out or open a private browser session. 2. Navigate to the observed Dashboard URL. 3. Observe the result. | Application redirects to login or denies access; protected Dashboard content is not shown. | High |

## Execution record

Fill these columns after running each test:

| TC ID | Actual result | Status (Pass/Fail/Blocked) | Evidence / defect reference |
|---|---|---|---|
| TC01 | To be completed | Not Run | |
| TC02 | To be completed | Not Run | |
| TC03 | To be completed | Not Run | |
| TC04 | To be completed | Not Run | |
| TC05 | To be completed | Not Run | |
| TC06 | To be completed | Not Run | |
| TC07 | To be completed | Not Run | |
| TC08 | To be completed | Not Run | |

## Coverage summary

- Positive scenarios: TC01, TC02 (2)
- Negative scenarios: TC03, TC04, TC05, TC06, TC07, TC08 (6)
- Boundary-value scenario: TC06 — both required input fields contain zero characters (0)
- Total: 8 test cases
