**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `ProjectApplication` | Main application class | No assertions |
| `CorsConfig` | CORS configuration | `corsFilter()` returns a valid `CorsFilter` instance |
| `AuthController` | Authentication controller | `getUsers()` returns a list of users, `getUser()` returns a user by email and password, `getProfile()` returns a user profile by email |
| `UserService` | User service interface | `getUsers()` returns a list of users, `getUser()` returns a user by email and password, `getUserByEmail()` returns a user by email |

### Automated Test Plan

#### Integration/API Checks

* Verify CORS configuration is enabled for `http://localhost:3000`
* Verify API endpoints return correct responses:
	+ `GET /api/v1/user/all` returns a list of users
	+ `GET /api/v1/user/get` returns a user by email and password
	+ `GET /api/v1/user/profile` returns a user profile by email

#### Regression Suite

* Run unit tests for `ProjectApplication`, `CorsConfig`, `AuthController`, and `UserService`
* Run integration tests for API endpoints

### Manual Test Cases

| Test Case | Steps | Expected Results |
| --- | --- | --- |
| 1. Get all users | 1. Send a `GET` request to `/api/v1/user/all` | 1. Receive a list of users |
| 2. Get user by email and password | 1. Send a `GET` request to `/api/v1/user/get` with email and password | 1. Receive a user object |
| 3. Get user profile by email | 1. Send a `GET` request to `/api/v1/user/profile` with email | 1. Receive a user profile object |
| 4. Invalid email and password | 1. Send a `GET` request to `/api/v1/user/get` with invalid email and password | 1. Receive a 401 error response |

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `CorsConfig` tests may break if CORS configuration changes
	+ `AuthController` tests may break if API endpoint changes
	+ `UserService` tests may break if user service interface changes
	+ Integration tests may break if API endpoint changes or CORS configuration changes