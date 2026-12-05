import { test, expect, chromium, type Browser } from '@playwright/test';

test('has title', async ({ page }) => {
  await page.goto('https://playwright.dev/');

  // Expect a title "to contain" a substring.
  await expect(page).toHaveTitle(/Playwright/);
});

test('get started link', async ({ page }) => {
  await page.goto('https://playwright.dev/');

  // Click the get started link.
  await page.getByRole('link', { name: 'Get started' }).click();

  // Expects page to have a heading with the name of Installation.
  await expect(page.getByRole('heading', { name: 'Installation' })).toBeVisible();
});

/**
  * Navigate to [https://duckduckgo.com/]
  * Search for [Selenium WebDriver]
  * Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
 */
test('search selenium and assert the first result link', async ({ page, browserName }) => {
  // shortcut: headless Chromium gets no DuckDuckGo results, drop the headed launch when it does
  const browser = browserName === 'chromium' ? await chromium.launch({ headless: false }) : undefined;
  const activePage = browser ? await browser.newPage() : page;

  try {
    await activePage.goto('https://duckduckgo.com/');

    const searchBox = activePage.locator('[name="q"]');
    await searchBox.fill('Selenium WebDriver');
    await searchBox.press('Enter');

    await expect(activePage.locator("a[data-testid='result-title-a']").first()).toHaveAttribute(
      'href',
      'https://www.selenium.dev/documentation/webdriver/',
    );
  } finally {
    await browser?.close();
  }
});