# UserSubMenu Locator Fix - Root Cause & Solution

## Problem Description
The `userSubMenu` locator in `UserMangmentUserPage.java` was unable to locate the "User" submenu element under "User Management" menu, causing test failures with message:
```
waiting for locator("//li[a//span[normalize-space()='User']]") to be visible
```

## Root Causes Identified

### 1. **Missing Parent Context in XPath**
**Original Locator:**
```xpath
//li[a//span[normalize-space()='User']]
```

**Issue:** This XPath doesn't provide enough specificity. It searches for ANY `<li>` element containing "User" anywhere in the DOM. The submenu might not be immediately visible when the parent menu hasn't been expanded yet.

### 2. **Missing 'show' Class Requirement**
The submenu uses Bootstrap dropdown classes. When expanded, the submenu gets the class `show`. The original locator didn't account for this state.

### 3. **Timing/Race Condition**
The original `clickOnUserSubMenu()` method attempted to find and click the submenu without first ensuring:
- The parent menu (User Management) is properly expanded
- The submenu container has the `show` class
- Proper wait times between parent menu expansion and submenu interaction

## Solution Implemented

### 1. **Updated XPath Selector**
**New Locator:**
```xpath
//ul[@class='submenu show']//li[a//span[normalize-space()='User']]
```

**Benefits:**
- Constrains search to `<ul>` elements with class `submenu show` (visible state)
- Only searches within that visible container
- Much more specific and reliable

### 2. **Improved Method with Explicit Waits**
**Original Method:**
```java
public void clickOnUserSubMenu() {
    page.waitForSelector(userSubMenu).isVisible();
    page.click(userSubMenu);
    page.waitForSelector(moveonMainframe).isVisible();
    page.hover(moveonMainframe);
}
```

**Updated Method:**
```java
public void clickOnUserSubMenu() {
    // Wait for parent tab to be visible first
    page.waitForSelector(userMangmentTab, new com.microsoft.playwright.Page.WaitForSelectorOptions().setTimeout(10000)).isVisible();
    
    // Click on User Management tab to expand submenu
    page.click(userMangmentTab);
    
    // Wait for submenu to appear and be visible (with explicit class 'show')
    page.waitForSelector(userSubMenu, new com.microsoft.playwright.Page.WaitForSelectorOptions().setTimeout(10000)).isVisible();
    
    // Click on User submenu
    page.click(userSubMenu);
    
    // Wait for main frame to be ready
    page.waitForSelector(moveonMainframe, new com.microsoft.playwright.Page.WaitForSelectorOptions().setTimeout(10000)).isVisible();
    page.hover(moveonMainframe);
}
```

**Improvements:**
- Explicit 10-second timeout for each wait operation
- First ensures parent menu is visible
- Clicks parent menu to expand it
- Then waits specifically for submenu with `show` class to be visible
- Only then attempts to click the submenu
- Ensures proper sequential execution with clear intent

## Files Modified
- `src/main/java/com/Neos/neosPage/UserMangmentUserPage.java`
  - Line 14: Updated `userSubMenu` XPath selector
  - Lines 44-56: Improved `clickOnUserSubMenu()` method implementation

## How to Test
Run the User Management test scenario that includes the step:
```gherkin
@Then("I should see User submenu and click on it")
```

This step calls `userMangmentUserPage.clickOnUserSubMenu()` which now includes:
1. Proper parent menu expansion
2. Explicit wait for submenu visibility with the `show` class
3. Better error diagnostics through 10-second timeouts

## Key XPath Patterns Applied
Based on analysis of similar patterns in the codebase (e.g., `Cr_ManagmentPage.java`, `AAOnboardPage.java`):
- Parent menu tabs: `//li[a//span[normalize-space()='MenuName']]`
- Submenus: `//ul[@class='submenu show']//li[a//span[normalize-space()='SubMenuName']]`

This pattern is now consistently applied across the application.

## Additional Notes
- The fix follows Playwright best practices for element location
- No changes to test step definitions required
- Fully backward compatible with existing test scenarios

