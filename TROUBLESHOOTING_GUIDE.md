# Troubleshooting Guide - Element Locator Issues

## If You Still See Errors After the Fix

### Error 1: "No mobile input found! Available inputs:"

**What it means**: The mobile input field doesn't match any of our selectors

**What to do**:

1. Look at the console output listing available inputs:
   ```
   No mobile input found! Available inputs:
     - customer_phone (type: tel)
     - account_number (type: text)
     - pin_input (type: text, inputmode: numeric)
   ```

2. Find the correct field name/id from the list

3. Update `getAutoPopulatedMobile()` in `AggregatorLogin.java`:
   ```java
   public String getAutoPopulatedMobile() {
       // ADD the actual field name you found
       Locator mobile = page.locator("input[name='customer_phone']");  // <-- UPDATE THIS
       return mobile.first().inputValue();
   }
   ```

---

### Error 2: "PIN input not found! Available inputs:"

**What it means**: The PIN input doesn't match `//input[@inputmode='numeric']`

**Solution**:

1. Find the correct name from the console output

2. Update `enterPinAndLogin()` in `AggregatorLogin.java`:
   ```java
   public void enterPinAndLogin(String pin) {
       // Use the actual input name you found
       Locator pinInput = page.locator("input[name='pin_input']");  // <-- UPDATE THIS
       
       pinInput.first().click();
       pinInput.first().pressSequentially(pin);
       Thread.sleep(1000);
       
       // Find and click the Login button
       page.getByRole(AriaRole.BUTTON,
               new Page.GetByRoleOptions().setName("Login")).click();
   }
   ```

---

### Error 3: "aggregatorPage is NULL"

**What it means**: The aggregatorPage object wasn't re-initialized

**Solution**:

1. Verify this line is in `NeosConsentSubmentSteps.java` at line 121:
   ```java
   aggregatorPage = new AggregatorLogin(aggregatorTab);
   ```

2. Check the `click_on_redirct_button()` method completes without errors

3. If still NULL, add debugging:
   ```java
   @Then("Click on Redirct button")
   public void click_on_redirct_button() {
       BrowserContext context = page.context();
       
       System.out.println("BEFORE: aggregatorTab = " + aggregatorTab);
       
       aggregatorTab = context.waitForPage(() -> {
           consent_submenu.clickOnRedirctonPop();
       });
       
       aggregatorTab.waitForLoadState();
       System.out.println("AFTER: aggregatorTab = " + aggregatorTab.url());
       
       // This is the key line
       aggregatorPage = new AggregatorLogin(aggregatorTab);
       System.out.println("aggregatorPage initialized: " + (aggregatorPage != null));
   }
   ```

---

### Error 4: "Login button not found"

**Solution**:

1. Try these alternatives in order:

   ```java
   // Option 1: By role (recommended)
   page.getByRole(AriaRole.BUTTON, 
       new Page.GetByRoleOptions().setName("Login")).click();
   
   // Option 2: By text with XPath
   page.locator("//button[contains(normalize-space(), 'Login')]").first().click();
   
   // Option 3: By class
   page.locator("button.login-button").first().click();
   
   // Option 4: By id
   page.locator("#loginBtn").click();
   
   // Option 5: Any button with text "Login"
   page.locator("button:has-text('Login')").first().click();
   ```

2. Inspect HTML to find the actual button structure

---

### Error 5: "Element not visible" or "Timeout waiting for selector"

**Solution**:

1. The element might be in a modal or iframe

2. Check for modals:
   ```java
   // If there's a modal overlay, close it
   try {
       page.locator("[class*='modal-backdrop']").isVisible();
       page.locator("button.close").click();
       Thread.sleep(1000);
   } catch (Exception e) {
       System.out.println("No modal found");
   }
   ```

3. Check for iframes:
   ```java
   // If elements are in iframe
   FrameLocator frame = page.frameLocator("iframe[name='aggregator-form']");
   Locator mobile = frame.locator("input[type='tel']");
   ```

4. Increase wait time:
   ```java
   page.locator("input[type='tel']")
       .waitFor(new Locator.WaitForOptions()
               .setState(WaitForSelectorState.VISIBLE)
               .setTimeout(15000));  // 15 seconds instead of 5
   ```

---

### Error 6: "Page didn't load properly"

**Solution**:

1. Add page state checks:
   ```java
   public void waitForLoginPage() {
       page.waitForLoadState();
       
       // Wait for multiple indicators that page is ready
       page.waitForLoadState(LoadState.NETWORKIDLE);  // Wait for network idle
       
       Thread.sleep(2000);  // Extra wait for JavaScript
       
       // Check if page has required content
       page.waitForSelector("body:not(.loading)");
   }
   ```

2. Check for JavaScript frameworks:
   ```java
   // For Angular apps
   page.evaluate("return window.ng.probe(document.body).injector.get('ng.probe').complete()");
   
   // For React apps
   page.waitForFunction("() => document.querySelector('button')");
   
   // For jQuery
   page.waitForFunction("() => !window.jQuery.active");
   ```

---

## Quick Debug Steps

### Step 1: Enable Playwright Inspector
```bash
# Windows PowerShell
$env:PWDEBUG = "1"
mvn test -Dtest=YourTestName

# Or inline
mvn test "-Denv.PWDEBUG=1" -Dtest=YourTestName
```

### Step 2: Inspect the Page HTML
Add this to your test:
```java
System.out.println("=== PAGE CONTENT ===");
System.out.println(aggregatorTab.content());
System.out.println("=== END PAGE CONTENT ===");
```

### Step 3: Take Screenshots
```java
// Take screenshot for debugging
aggregatorTab.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("debug.png")));
```

### Step 4: Check Network Activity
```java
// Log all network requests
page.onRequest(request -> System.out.println(">> " + request.method() + " " + request.url()));
page.onResponse(response -> System.out.println("<< " + response.status() + " " + response.url()));
```

---

## Testing Locally

### Run a Single Test with Debug Output
```bash
# Navigate to project directory
cd D:\NEW CS Projects\Neos Automation\Test_FlexNeos_Automation_Playwrite

# Run specific test
mvn test -Dtest=com.Neos.runner.TestRunner#scenario_name

# Or with Playwright debug
$env:PWDEBUG="1"
mvn test -Dtest=com.Neos.runner.TestRunner#scenario_name
```

### Add Temporary Pauses for Manual Inspection
```java
// In any step, add pause to inspect page manually
@Then("enter the Pin of Aggregrator")
public void enter_the_pin_of_aggregrator() {
    aggregatorPage.enterPinAndLogin("123456");
    
    aggregatorTab.pause();  // Test pauses, you can inspect manually
    
    // Test continues after you press resume in inspector
}
```

---

## Still Stuck? Next Steps

1. **Check Playwright Traces**: Look in `target/playwright-traces/` for .zip files
   - Open in Playwright Inspector: `npx playwright show-trace <path-to-zip>`

2. **Enable Verbose Logging**:
   ```java
   // Add at start of test
   System.setProperty("pw.debug", "1");
   ```

3. **Check Page Source**: 
   ```bash
   # Save page source for inspection
   aggregatorTab.content();  // Get full HTML
   ```

4. **Verify Aggregator Site Structure**:
   - Open aggregator site manually
   - Inspect HTML elements
   - Find actual input names/IDs
   - Update AggregatorLogin.java with correct selectors

---

## Common Fixes Summary

| Issue | Quick Fix |
|-------|-----------|
| Element not found | Update locator in AggregatorLogin.java |
| Page not loading | Add `page.waitForLoadState()` |
| Element in iframe | Use `page.frameLocator()` |
| Modal blocking | Close modal first |
| Timing issue | Increase timeout value |
| null object | Check re-initialization in redirect step |
| Stale element | Add wait before interaction |
| Wrong selector | Use Playwright Inspector (PWDEBUG=1) |

---

## Contact & Support

If you need to understand the actual HTML structure:

1. **Open the aggregator site in browser**
2. **Right-click → Inspect Element**
3. **Look for input fields:**
   ```html
   <!-- Mobile input example -->
   <input type="tel" name="customer_mobile" id="mobileInput" placeholder="Phone" value="9876543210">
   
   <!-- PIN input example -->
   <input type="text" inputmode="numeric" name="otp" id="pinCode" placeholder="Enter PIN">
   
   <!-- Login button example -->
   <button id="loginBtn" type="submit">Login</button>
   ```
4. **Update selectors in AggregatorLogin.java** with the actual names/ids found

