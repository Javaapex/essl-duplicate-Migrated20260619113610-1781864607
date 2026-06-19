# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Verify /profile displays heading Profile Information
- Location: functional.spec.ts:33:5

# Error details

```
Error: expect(locator).toBeVisible() failed

Locator: locator('text=Profile Information')
Expected: visible
Timeout: 5000ms
Error: element(s) not found

Call log:
  - Expect "toBeVisible" with timeout 5000ms
  - waiting for locator('text=Profile Information')

```

```yaml
- heading "Sign in to your account" [level=2]
- textbox "Enter email"
- textbox "Enter password"
- button "Login"
- paragraph:
  - text: Don't have an account?
  - link "Click here to register":
    - /url: /register
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | const baseUrl = process.env.BASE_URL || 'http://localhost:59708';
  4  | 
  5  | test.describe('Login Page', () => {
  6  |   test.beforeEach(async ({ page }) => {
  7  |     await page.goto(`${baseUrl}/`);
  8  |     await page.waitForLoadState('networkidle');
  9  |   });
  10 | 
  11 |   test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
  12 | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  13 |   });
  14 | 
  15 |   test('form submission works correctly', async ({ page }) => {
  16 | await page.locator('[placeholder="Enter email"]').fill('test@example.com');
  17 | await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');
  18 | await page.locator('button:has-text("Login"), input[type=submit], button').click();
  19 | await expect(page.locator('text=500')).toBeHidden();
  20 | await expect(page.locator('text=Exception')).toBeHidden();
  21 |   });
  22 | });
  23 | test('Submit empty form on / shows validation error', async ({ page }) => {
  24 |   const response = await page.goto(`${baseUrl}/`);  
  25 |   expect(response).not.toBeNull();  
  26 |   expect(response!.status()).toBeLessThan(500);  
  27 |   await page.waitForLoadState('networkidle');
  28 | await page.locator('button:has-text("Login"), input[type=submit], button').click();
  29 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  30 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  31 | await expect(page.locator('body')).toBeVisible();
  32 | });
  33 | test('Verify /profile displays heading Profile Information', async ({ page }) => {
  34 |   const response = await page.goto(`${baseUrl}/profile`);  
  35 |   expect(response).not.toBeNull();  
  36 |   expect(response!.status()).toBeLessThan(500);  
  37 |   await page.waitForLoadState('networkidle');
> 38 | await expect(page.locator('text=Profile Information')).toBeVisible();
     |                                                        ^ Error: expect(locator).toBeVisible() failed
  39 | });
  40 | test.describe('Registration Page', () => {
  41 |   test.beforeEach(async ({ page }) => {
  42 |     await page.goto(`${baseUrl}/register`);
  43 |     await page.waitForLoadState('networkidle');
  44 |   });
  45 | 
  46 |   test('/register displays heading Registration page renders correctly', async ({ page }) => {
  47 | await expect(page.locator('text=Registration')).toBeVisible();
  48 |   });
  49 | 
  50 |   test('form submission works correctly', async ({ page }) => {
  51 | await page.locator('[placeholder="Firstname"]').fill('Firstname');
  52 | await page.locator('[placeholder="Lastname"]').fill('Lastname');
  53 | await page.locator('[placeholder="Email"]').fill('test@example.com');
  54 | await page.locator('[placeholder="Password"]').fill('TestPassword123!');
  55 | await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');
  56 | await page.locator('[placeholder="Phone"]').fill('Phone');
  57 | await page.locator('[placeholder="Address"]').fill('Address');
  58 | await page.locator('button:has-text("Register"), input[type=submit], button').click();
  59 | await expect(page.locator('text=500')).toBeHidden();
  60 | await expect(page.locator('text=Exception')).toBeHidden();
  61 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  62 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  63 |   });
  64 | });
  65 | test('Submit empty form on /register shows validation error', async ({ page }) => {
  66 |   const response = await page.goto(`${baseUrl}/register`);  
  67 |   expect(response).not.toBeNull();  
  68 |   expect(response!.status()).toBeLessThan(500);  
  69 |   await page.waitForLoadState('networkidle');
  70 | await page.locator('button:has-text("Register"), input[type=submit], button').click();
  71 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  72 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  73 | await expect(page.locator('body')).toBeVisible();
  74 | });
  75 | 
```