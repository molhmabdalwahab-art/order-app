import { test, expect } from '@playwright/test';

test('customer places a valid order and sees PAID confirmation', async ({ page }) => {
  await page.goto('/');

  await page.getByLabel('Customer ID').fill('STUDENT_ID-UI-PAID');
  await page.getByLabel('Quantity').fill('2');
  await page.getByLabel('Unit price').fill('60');

  await page.getByRole('button', { name: 'Place order' }).click();

  await expect(page.locator('#result')).toBeVisible();
  await expect(page.locator('#result')).toContainText('PAID');
  await expect(page.locator('#result')).toContainText('108');
});

test('customer enters zero quantity and sees a validation error', async ({ page }) => {
  await page.goto('/');

  await page.getByLabel('Customer ID').fill('STUDENT_ID-UI-INVALID');
  await page.getByLabel('Quantity').fill('0');
  await page.getByLabel('Unit price').fill('25');

  await page.getByRole('button', { name: 'Place order' }).click();

  await expect(page.locator('#result')).toBeVisible();
  await expect(page.locator('#result')).toHaveClass(/error/);
  await expect(page.locator('#result')).toContainText('Quantity must be positive');
});
