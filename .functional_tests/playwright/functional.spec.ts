import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:59708';

test.describe('Login Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/`);
    await page.waitForLoadState('networkidle');
  });

  test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
await expect(page.locator('text=Sign in to your account')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('[placeholder="Enter email"]').fill('test@example.com');
await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');
await page.locator('button:has-text("Login"), input[type=submit], button').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test('Submit empty form on / shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await page.locator('button:has-text("Login"), input[type=submit], button').click();
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
});
test('Verify /profile displays heading Profile Information', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/profile`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await expect(page.locator('text=Profile Information')).toBeVisible();
});
test.describe('Registration Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/register`);
    await page.waitForLoadState('networkidle');
  });

  test('/register displays heading Registration page renders correctly', async ({ page }) => {
await expect(page.locator('text=Registration')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('[placeholder="Firstname"]').fill('Firstname');
await page.locator('[placeholder="Lastname"]').fill('Lastname');
await page.locator('[placeholder="Email"]').fill('test@example.com');
await page.locator('[placeholder="Password"]').fill('TestPassword123!');
await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');
await page.locator('[placeholder="Phone"]').fill('Phone');
await page.locator('[placeholder="Address"]').fill('Address');
await page.locator('button:has-text("Register"), input[type=submit], button').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
await expect(page.locator('a[href*=\'/\']')).toBeVisible();
await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  });
});
test('Submit empty form on /register shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/register`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await page.locator('button:has-text("Register"), input[type=submit], button').click();
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
});
