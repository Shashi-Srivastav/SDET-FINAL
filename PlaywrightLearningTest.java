/*
=====================================================================
 PLAYWRIGHT WITH JAVA: ZERO TO INTERVIEW READY   (single file)
 SIMPLE EDITION: every section is SELF-CONTAINED
=====================================================================

HOW THIS FILE IS BUILT
----------------------
 - Every SECTION = one small topic. It has WHAT / WHY / HOW, then code,
   then a RECAP.
 - Inside a section, each test opens its OWN browser, so you can read
   any section alone. No jumping up and down.
 - The first sections are the most asked in interviews:
   locators, actions, assertions, waits, login, lists, alerts, frames,
   tabs, upload/download, POM, data-driven, API.
 - All practice websites are PUBLIC and made for practice:
       https://www.saucedemo.com                (login + shopping)
       https://the-internet.herokuapp.com       (alerts, frames, tabs...)
       https://jsonplaceholder.typicode.com     (fake API)

---------------------------------------------------------------------
 STEP 1: SETUP  (do this once)
---------------------------------------------------------------------
 You need: Java 11 or newer, Maven, and any IDE (IntelliJ / Eclipse).

 1. Create a Maven project. Put THIS file here:
        src/test/java/PlaywrightLearningTest.java
 2. Put this in pom.xml (inside <dependencies>):

        <dependency>
          <groupId>com.microsoft.playwright</groupId>
          <artifactId>playwright</artifactId>
          <version>1.49.0</version>      (use the latest version you find)
        </dependency>
        <dependency>
          <groupId>org.junit.jupiter</groupId>
          <artifactId>junit-jupiter</artifactId>
          <version>5.10.2</version>
          <scope>test</scope>
        </dependency>

 3. Download the browsers (once):
        mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"

 4. Run ONE section (example: section 1):
        mvn test -Dtest="PlaywrightLearningTest#s01*"
    Run a whole class:
        mvn test -Dtest="Section17LifecycleTest"
    Or just click the green arrow next to a test in your IDE.

 5. Record a test by clicking in the browser (codegen):
        mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://www.saucedemo.com"

 NOTE: this file was written without being able to run it against the
 internet, so if a practice website changed its page, a locator may need
 a small fix. That is normal in real life too. Fix it using codegen.

---------------------------------------------------------------------
 WHAT IS PLAYWRIGHT?
---------------------------------------------------------------------
A library (made by Microsoft) that controls a real browser (Chromium,
Firefox, WebKit) from your Java code, to test websites automatically.
It is an alternative to Selenium, and it is the tool most new
automation jobs ask for.

THE FOUR OBJECTS  (draw this in the interview!)

   Playwright  ->  Browser  ->  BrowserContext  ->  Page
   (the engine)    (Chrome)     (a fresh "profile",   (one tab)
                                 like incognito)

   Playwright.create()           starts the engine
   playwright.chromium().launch  opens the browser
   browser.newContext()          new clean profile (cookies separate)
   context.newPage()             new tab
   browser.newPage()             SHORTCUT: makes a context + a page for you
                                 (this file uses the shortcut to stay simple)

---------------------------------------------------------------------
 SELENIUM  ->  PLAYWRIGHT  TRANSLATION TABLE
---------------------------------------------------------------------
    Selenium                              Playwright (Java)
    -----------------------------------   ---------------------------------
    WebDriver driver = new ChromeDriver   Page page = browser.newPage()
    driver.get(url)                       page.navigate(url)
    driver.findElement(By.id("x"))        page.locator("#x")
    element.sendKeys("text")              locator.fill("text")
    element.click()                       locator.click()
    element.getText()                     locator.innerText()
    new Select(el).selectByValue("1")     locator.selectOption("1")
    WebDriverWait / ExpectedConditions    AUTO-WAIT (built in) + assertThat
    Thread.sleep(3000)                    never needed
    driver.switchTo().frame(...)          page.frameLocator("...")
    driver.switchTo().alert()             page.onDialog(d -> d.accept())
    window handles                        page.waitForPopup(...)
    driver.quit()                         playwright.close()

 BIGGEST DIFFERENCE: Playwright waits for elements AUTOMATICALLY.
 Before click/fill it checks the element is visible, enabled and stable.

---------------------------------------------------------------------
 LOCATOR CHEAT SHEET  (how to FIND an element)
---------------------------------------------------------------------
    page.locator("#id")                       by id
    page.locator(".class")                    by css class
    page.locator("input[name='email']")       by attribute
    page.locator("xpath=//button[text()='Go']")   xpath (works, but last choice)
    page.getByText("Sign in")                 by visible text
    page.getByPlaceholder("Username")         by placeholder text
    page.getByLabel("Email")                  by the label next to it
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"))
                                              by role + name (Playwright's favourite)
    page.getByTestId("login-btn")             by data-testid attribute

    Then filter / pick:
    locator.first()  locator.last()  locator.nth(2)  locator.count()
    locator.filter(new Locator.FilterOptions().setHasText("Doe"))

---------------------------------------------------------------------
 JAVA MINI-REFRESHER  (things in this file that look strange)
---------------------------------------------------------------------
 try (Playwright playwright = Playwright.create()) { ... }
        try-with-resources: playwright is closed automatically at the end.
 () -> page.click(...)          a LAMBDA: a tiny function passed as a value.
        Playwright uses it for "do this action and WAIT for something".
 import static ...assertThat    lets you write assertThat(...) directly.
 @Test                          JUnit 5: marks a test method.
 @ParameterizedTest             JUnit 5: same test, many data rows.
 new X.Options().setA(1)        "builder style": options are set by chaining.
*/

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PlaywrightLearningTest {

    // =================================================================
    // SECTION 1: YOUR FIRST SCRIPT (open a page, read title and URL)
    // =================================================================
    // WHAT: the smallest working Playwright test.
    // WHY : every test starts with these same lines.
    // HOW : 1) Playwright.create() start the engine
    // 2) playwright.chromium().launch open Chrome
    // 3) browser.newPage() open a tab
    // 4) page.navigate(url) go to the website
    // 5) check something
    //
    // setHeadless(false) = you SEE the browser. Use true (the default)
    // on servers / CI where there is no screen.
    @Test
    void s01_firstScript() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();

            page.navigate("https://www.saucedemo.com");

            System.out.println("Title is: " + page.title());
            System.out.println("URL is:   " + page.url());

            assertEquals("Swag Labs", page.title()); // JUnit assert on plain text
        }
    }
    // RECAP SECTION 1
    // - Playwright -> Browser -> Page -> navigate
    // - page.title() and page.url() give plain Strings

    // =================================================================
    // SECTION 2: LOCATORS (how to find elements) *VERY OFTEN ASKED*
    // =================================================================
    // WHAT: a locator tells Playwright WHICH element to use.
    // WHY : without a locator you cannot click or type anything.
    // HOW : page.locator("css") or page.getByXxx(...)
    //
    // IMPORTANT: a locator is a RECIPE, not the element itself. Playwright
    // looks the element up again every time you use it, so it never
    // goes "stale" (no StaleElementReferenceException like Selenium).
    //
    // The same username box, found 5 different ways:
    @Test
    void s02_locators() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            Locator byId = page.locator("#user-name"); // css id
            Locator byPlaceholder = page.getByPlaceholder("Username"); // placeholder text
            Locator byAttribute = page.locator("input[name='user-name']"); // css attribute
            Locator byXpath = page.locator("xpath=//input[@id='user-name']");
            Locator byRole = page.getByRole(AriaRole.TEXTBOX,
                    new Page.GetByRoleOptions().setName("Username"));

            // all five point to the SAME box, so all must be visible
            assertThat(byId).isVisible();
            assertThat(byPlaceholder).isVisible();
            assertThat(byAttribute).isVisible();
            assertThat(byXpath).isVisible();
            assertThat(byRole).isVisible();

            // the Login button: by role + name (a favourite of Playwright)
            Locator loginButton = page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Login"));
            assertThat(loginButton).isVisible();
        }
    }
    // WHICH ONE SHOULD YOU USE? Best to worst:
    // getByRole / getByLabel / getByTestId -> then css (#id) -> xpath last.
    // RECAP SECTION 2
    // - "#id", ".class", "tag[attr='v']" are css
    // - getByPlaceholder / getByText / getByRole are Playwright style
    // - locators never go stale

    // =================================================================
    // SECTION 3: ACTIONS (type, click, check, select, hover, press)
    // =================================================================
    // WHAT: things a user does on a page.
    // WHY : tests = actions + checks.
    // HOW : locator.<action>(...)
    //
    // fill("text") type into a box (clears it first)
    // click() click
    // check() / uncheck() tick / untick a checkbox
    // selectOption("1") choose from a <select> dropdown
    // hover() move the mouse over
    // press("Enter") press a key
    // inputValue() read what is typed in a box
    //
    // Playwright WAITS for the element to be ready before every action.
    // You do not write any wait for these.

    @Test
    void s03a_fillAndClick() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(); // headless
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/login");

            page.locator("#username").fill("tomsmith");
            page.locator("#password").fill("SuperSecretPassword!");
            page.locator("button[type='submit']").click();

            assertThat(page.locator("#flash")).containsText("You logged into a secure area!");
        }
    }

    @Test
    void s03b_checkbox() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/checkboxes");

            Locator checkboxes = page.locator("input[type='checkbox']");
            checkboxes.first().check(); // tick the first one
            checkboxes.last().uncheck(); // untick the last one

            assertThat(checkboxes.first()).isChecked();
            assertThat(checkboxes.last()).not().isChecked(); // .not() = opposite
        }
    }

    @Test
    void s03c_dropdown() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/dropdown");

            page.locator("#dropdown").selectOption("2"); // by value

            assertThat(page.locator("#dropdown")).hasValue("2");
        }
    }

    @Test
    void s03d_hoverAndKeyboard() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();

            // hover: a caption appears only when the mouse is over the picture
            page.navigate("https://the-internet.herokuapp.com/hovers");
            page.locator(".figure").first().hover();
            assertThat(page.locator(".figcaption").first()).containsText("user1");

            // keyboard: press a key inside a box
            page.navigate("https://the-internet.herokuapp.com/key_presses");
            page.locator("#target").press("A");
            assertThat(page.locator("#result")).hasText("You entered: A");
        }
    }
    // RECAP SECTION 3
    // - fill, click, check/uncheck, selectOption, hover, press
    // - no waits needed, Playwright waits for you

    // =================================================================
    // SECTION 4: ASSERTIONS (checking results) *VERY OFTEN ASKED*
    // =================================================================
    // WHAT: assertThat(...) = Playwright's own check.
    // WHY : it RETRIES for up to 5 seconds until the check is true.
    // This is called a "web-first assertion". The page may need
    // a moment to update, so one instant check could fail wrongly.
    // HOW : assertThat(page)... or assertThat(locator)...
    //
    // For a PAGE: hasTitle("..") hasURL("..")
    // For a LOCATOR: isVisible() isHidden() isEnabled() isChecked()
    // hasText("exact") containsText("part")
    // hasValue("..") hasAttribute("href", "..")
    // hasCount(6)
    // Opposite: assertThat(x).not().isVisible()
    //
    // JUnit's assertEquals does NOT retry. Use it only for plain Java
    // values (a String or number you already read).

    @Test
    void s04_assertions() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            // page assertions
            assertThat(page).hasTitle("Swag Labs");
            assertThat(page).hasURL("https://www.saucedemo.com/");

            // locator assertions
            assertThat(page.locator("#login-button")).isVisible();
            assertThat(page.locator("#login-button")).isEnabled();
            assertThat(page.locator("#login-button")).hasAttribute("value", "Login");

            // log in, then check the next page
            page.locator("#user-name").fill("standard_user");
            page.locator("#password").fill("secret_sauce");
            page.locator("#login-button").click();

            assertThat(page).hasURL(Pattern.compile(".*inventory.html")); // regex
            assertThat(page.locator(".inventory_item")).hasCount(6); // 6 products
            assertThat(page.locator(".title")).hasText("Products");
        }
    }
    // RECAP SECTION 4
    // - assertThat(...) waits and retries (default 5 s)
    // - assertEquals does not wait
    // - .not() reverses a check

    // =================================================================
    // SECTION 5: WAITS *VERY OFTEN ASKED*
    // =================================================================
    // WHAT: waiting for the page to be ready.
    // WHY : pages load things slowly (spinners, popups).
    // HOW : Playwright has 3 layers, in this order of preference:
    // 1. AUTO-WAIT click(), fill() wait by themselves. Do nothing.
    // 2. assertThat retries until true (or 5 s). Use it as your wait.
    // 3. EXPLICIT locator.waitFor() / page.waitForURL() for special cases
    //
    // NEVER use Thread.sleep(). It is slow and unreliable.
    // You can change the default timeout: page.setDefaultTimeout(10000);
    //
    // Example page: you click Start, a loader shows for ~5 seconds, then
    // "Hello World!" appears.

    @Test
    void s05_waits() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/dynamic_loading/1");

            page.locator("#start button").click();

            // Way 1: assertion with a longer timeout (10 s)
            assertThat(page.locator("#finish h4")).hasText("Hello World!",
                    new LocatorAssertions.HasTextOptions().setTimeout(10000));

            // Way 2: explicit wait for a state (VISIBLE, HIDDEN, ATTACHED, DETACHED)
            page.locator("#finish").waitFor(
                    new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

            // Way 3: wait for the URL to change (used after login/redirect)
            // page.waitForURL("**/inventory.html");
        }
    }
    // RECAP SECTION 5
    // - auto-wait for actions, assertThat as your wait, waitFor() for rare cases
    // - no Thread.sleep

    // =================================================================
    // SECTION 6: LOGIN TEST (valid + invalid) *ASKED IN EVERY INTERVIEW*
    // =================================================================
    // WHAT: the classic first test. Log in with good data, then bad data.
    // WHY : it combines locators + actions + assertions.
    // SITE: saucedemo.com
    // good user: standard_user / secret_sauce
    // bad error message box: [data-test="error"]

    @Test
    void s06a_validLogin() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            page.locator("#user-name").fill("standard_user");
            page.locator("#password").fill("secret_sauce");
            page.locator("#login-button").click();

            assertThat(page).hasURL(Pattern.compile(".*inventory.html"));
            assertThat(page.locator(".title")).hasText("Products");
        }
    }

    @Test
    void s06b_invalidLogin() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            page.locator("#user-name").fill("wrong_user");
            page.locator("#password").fill("wrong_pass");
            page.locator("#login-button").click();

            assertThat(page.locator("[data-test='error']"))
                    .containsText("Username and password do not match");
            assertThat(page).hasURL("https://www.saucedemo.com/"); // still on login page
        }
    }

    @Test
    void s06c_emptyLogin() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            page.locator("#login-button").click(); // click with nothing typed

            assertThat(page.locator("[data-test='error']"))
                    .containsText("Username is required");
        }
    }
    // RECAP SECTION 6
    // - happy path + wrong data + empty data = the 3 cases to always write

    // =================================================================
    // SECTION 7: MANY ELEMENTS (lists, count, loop, sorting check)
    // =================================================================
    // WHAT: a locator can match MANY elements (all product names).
    // WHY : interviews love "get all items and verify they are sorted".
    // HOW :
    // locator.count() how many matched
    // locator.nth(i) the i-th one (starts at 0)
    // locator.allInnerTexts() List<String> of all their texts
    //
    // Here we log in first (3 lines), then sort the products Z to A and
    // check the order.

    @Test
    void s07_listAndSorting() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");
            page.locator("#user-name").fill("standard_user");
            page.locator("#password").fill("secret_sauce");
            page.locator("#login-button").click();

            // --- count and loop ---
            Locator products = page.locator(".inventory_item_name");
            System.out.println("Products found: " + products.count());
            for (int i = 0; i < products.count(); i++) {
                System.out.println(i + " -> " + products.nth(i).innerText());
            }

            // --- sorting check: names Z to A ---
            page.locator(".product_sort_container").selectOption("za");

            List<String> actual = products.allInnerTexts(); // what the page shows
            List<String> expected = new ArrayList<>(actual); // a copy
            expected.sort(Collections.reverseOrder()); // sort Z to A in Java
            assertEquals(expected, actual);

            // --- sorting check: price low to high ---
            page.locator(".product_sort_container").selectOption("lohi");
            List<String> priceTexts = page.locator(".inventory_item_price").allInnerTexts();
            double previous = 0;
            for (String text : priceTexts) {
                double price = Double.parseDouble(text.replace("$", "")); // "$9.99" -> 9.99
                assertTrue(price >= previous, "Prices are not sorted: " + priceTexts);
                previous = price;
            }
        }
    }
    // RECAP SECTION 7
    // - count(), nth(i), allInnerTexts()
    // - to check sorting: copy the list, sort the copy in Java, compare

    // =================================================================
    // SECTION 8: WEB TABLE (rows and cells) *OFTEN ASKED*
    // =================================================================
    // WHAT: read data out of an HTML table.
    // HOW : rows = page.locator("#table1 tbody tr")
    // cells = row.locator("td")
    // one row by its text = rows.filter(hasText "Doe")

    @Test
    void s08_table() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/tables");

            Locator rows = page.locator("#table1 tbody tr");
            assertEquals(4, rows.count()); // 4 data rows

            // print the email (3rd column, index 2) of every row
            for (int i = 0; i < rows.count(); i++) {
                String email = rows.nth(i).locator("td").nth(2).innerText();
                System.out.println("Row " + i + " email: " + email);
            }

            // find ONE row by text, then check a cell in that row
            Locator doeRow = rows.filter(new Locator.FilterOptions().setHasText("Doe"));
            assertThat(doeRow).containsText("jdoe@hotmail.com");
        }
    }
    // RECAP SECTION 8
    // - rows -> cells with nested locators
    // - filter(hasText) finds the row you want

    // =================================================================
    // SECTION 9: ALERTS / DIALOGS (JS alert, confirm, prompt)
    // =================================================================
    // WHAT: small popup boxes made by the browser (not part of the page).
    // WHY : a favourite interview topic (Selenium: switchTo().alert()).
    // HOW : register a handler BEFORE the click that opens the dialog:
    // page.onDialog(dialog -> dialog.accept());
    // dialog.accept() = click OK
    // dialog.accept("text") = type text, click OK (prompt)
    // dialog.dismiss() = click Cancel
    // dialog.message() = the text shown
    //
    // If you register NO handler, Playwright cancels dialogs by itself.

    @Test
    void s09a_alertAccept() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

            page.onDialog(dialog -> { // 1) set the handler FIRST
                System.out.println("Alert says: " + dialog.message());
                dialog.accept();
            });
            page.getByText("Click for JS Alert").click(); // 2) then trigger it

            assertThat(page.locator("#result")).hasText("You successfully clicked an alert");
        }
    }

    @Test
    void s09b_confirmDismiss() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

            page.onDialog(dialog -> dialog.dismiss()); // click Cancel
            page.getByText("Click for JS Confirm").click();

            assertThat(page.locator("#result")).hasText("You clicked: Cancel");
        }
    }

    @Test
    void s09c_promptWithText() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

            page.onDialog(dialog -> dialog.accept("Rae")); // type Rae, click OK
            page.getByText("Click for JS Prompt").click();

            assertThat(page.locator("#result")).hasText("You entered: Rae");
        }
    }
    // RECAP SECTION 9
    // - handler first, click second
    // - accept(), accept("text"), dismiss()

    // =================================================================
    // SECTION 10: IFRAMES
    // =================================================================
    // WHAT: a page inside a page. Normal locators CANNOT see inside it.
    // WHY : a classic "why can't it find my element?" problem.
    // HOW : page.frameLocator("css of the iframe").locator("element inside")
    // (Selenium: driver.switchTo().frame(...). Here there is NO
    // switching back, just use frameLocator only where needed.)

    @Test
    void s10a_iframe() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/iframe");

            FrameLocator frame = page.frameLocator("#mce_0_ifr"); // the iframe
            Locator editor = frame.locator("#tinymce"); // element inside it

            editor.fill("Hello from Playwright");
            assertThat(editor).hasText("Hello from Playwright");
        }
    }

    @Test
    void s10b_nestedFrames() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/nested_frames");

            // frame inside a frame: chain frameLocator
            Locator middle = page.frameLocator("frame[name='frame-top']")
                    .frameLocator("frame[name='frame-middle']")
                    .locator("#content");

            assertThat(middle).hasText("MIDDLE");
        }
    }
    // RECAP SECTION 10
    // - page.frameLocator(css).locator(...)
    // - nested frames: chain frameLocator().frameLocator()

    // =================================================================
    // SECTION 11: NEW TAB / POPUP WINDOW
    // =================================================================
    // WHAT: a click that opens a NEW tab.
    // WHY : Selenium's window handles are painful. Playwright is easy.
    // HOW : Page newTab = page.waitForPopup(() -> <the click>);
    // Read it like: "do this click AND wait for the new tab".
    // The new tab is a normal Page object: use it like any page.

    @Test
    void s11_newTab() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/windows");

            Page newTab = page.waitForPopup(() -> page.locator("a[href='/windows/new']").click()); // the lambda

            newTab.waitForLoadState(); // wait until loaded
            assertThat(newTab.locator("h3")).hasText("New Window");

            page.bringToFront(); // back to first tab
            assertThat(page.locator("h3")).hasText("Opening a new window");
        }
    }
    // RECAP SECTION 11
    // - waitForPopup(() -> click) gives you the new Page

    // =================================================================
    // SECTION 12: FILE UPLOAD AND DOWNLOAD
    // =================================================================
    // UPLOAD : locator.setInputFiles(Path) (no need to open the OS dialog)
    // DOWNLOAD: Download d = page.waitForDownload(() -> <click>);
    // d.suggestedFilename() the file name
    // d.saveAs(Path) save it where you want

    @Test
    void s12a_upload() throws Exception {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/upload");

            Path file = Files.createTempFile("demo", ".txt"); // make a small file
            Files.writeString(file, "hello upload");

            page.locator("#file-upload").setInputFiles(file);
            page.locator("#file-submit").click();

            assertThat(page.locator("h3")).hasText("File Uploaded!");
        }
    }

    @Test
    void s12b_download() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/download");

            Download download = page.waitForDownload(() -> page.locator(".example a").first().click());

            Path saved = Paths.get("downloaded-" + download.suggestedFilename());
            download.saveAs(saved);

            assertTrue(Files.exists(saved), "File was not downloaded");
        }
    }
    // RECAP SECTION 12
    // - upload: setInputFiles(path)
    // - download: waitForDownload(() -> click), then saveAs(path)

    // =================================================================
    // SECTION 13: SCREENSHOT, VIDEO, TRACE (debugging evidence)
    // =================================================================
    // WHAT: proof of what happened during a test.
    // WHY : when a test fails in CI, you need to SEE why.
    // HOW :
    // Screenshot : page.screenshot(new Page.ScreenshotOptions().setPath(...))
    // Video : browser.newContext(new
    // Browser.NewContextOptions().setRecordVideoDir(...))
    // Trace : context.tracing().start(...) / stop(... setPath("trace.zip"))
    // Open a trace (a time-travel replay of the test!) with:
    // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D
    // exec.args="show-trace trace.zip"

    @Test
    void s13a_screenshot() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("page.png")).setFullPage(true)); // whole page

            page.locator("#login-button").screenshot(new Locator.ScreenshotOptions()
                    .setPath(Paths.get("button.png"))); // one element only

            assertTrue(Files.exists(Paths.get("page.png")));
        }
    }

    @Test
    void s13b_traceAndVideo() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();

            // video needs a CONTEXT with an option, so here we use context + page
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions().setRecordVideoDir(Paths.get("videos/")));
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true).setSnapshots(true));

            Page page = context.newPage();
            page.navigate("https://www.saucedemo.com");
            assertThat(page).hasTitle("Swag Labs");

            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("trace.zip")));
            context.close(); // the video file is saved when the context closes
        }
    }
    // RECAP SECTION 13
    // - screenshot for pictures, video for a recording, trace for a full replay

    // =================================================================
    // SECTION 14: API TESTING (no browser at all) *SDET FAVOURITE*
    // =================================================================
    // WHAT: Playwright can also call REST APIs.
    // WHY : SDET interviews ask for API tests (status code, body, POST).
    // HOW : APIRequestContext request = playwright.request().newContext(...)
    // APIResponse response = request.get("/posts/1")
    // response.status() response.ok() response.text()
    // Check: status code, a field in the body, error cases.
    // Site: jsonplaceholder (a fake practice API).

    @Test
    void s14a_apiGet() {
        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext(
                    new APIRequest.NewContextOptions()
                            .setBaseURL("https://jsonplaceholder.typicode.com"));

            APIResponse response = request.get("/posts/1");

            assertEquals(200, response.status());
            assertTrue(response.ok()); // ok() = status 200-299
            assertTrue(response.text().contains("\"userId\": 1"));
            System.out.println(response.text()); // see the JSON
        }
    }

    @Test
    void s14b_apiPost() {
        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext(
                    new APIRequest.NewContextOptions()
                            .setBaseURL("https://jsonplaceholder.typicode.com"));

            APIResponse response = request.post("/posts", RequestOptions.create()
                    .setHeader("Content-Type", "application/json")
                    .setData("{\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}"));

            assertEquals(201, response.status()); // 201 = Created
            assertTrue(response.text().contains("\"title\": \"foo\""));
        }
    }

    @Test
    void s14c_apiNotFound() {
        try (Playwright playwright = Playwright.create()) {
            APIRequestContext request = playwright.request().newContext(
                    new APIRequest.NewContextOptions()
                            .setBaseURL("https://jsonplaceholder.typicode.com"));

            APIResponse response = request.get("/posts/99999"); // does not exist

            assertEquals(404, response.status()); // negative test
        }
    }
    // RECAP SECTION 14
    // - get/post/put/delete on APIRequestContext
    // - always check status() first, then the body

    // =================================================================
    // SECTION 15: NETWORK MOCKING (block or fake a request)
    // =================================================================
    // (It works alone, like every other section.)
    // WHAT: page.route(pattern, handler) catches requests the page makes.
    // WHY : test without the real backend; test "server error" screens;
    // make tests faster by blocking images.
    // HOW : route.abort() block the request
    // route.fulfill(...) answer with a FAKE response
    // route.resume() let it go through normally
    // The pattern "**/posts/1" means "any URL ending in /posts/1".

    @Test
    void s15a_blockImages() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();

            page.route("**/*.{png,jpg,jpeg}", route -> route.abort()); // no images load
            page.navigate("https://www.saucedemo.com");

            assertThat(page).hasTitle("Swag Labs"); // page works, just without pictures
        }
    }

    @Test
    void s15b_fakeResponse() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();

            page.route("**/posts/1", route -> route.fulfill(new Route.FulfillOptions()
                    .setStatus(200)
                    .setContentType("application/json")
                    .setBody("{\"title\": \"this is a MOCKED title\"}")));

            page.navigate("https://jsonplaceholder.typicode.com/posts/1");

            assertThat(page.locator("body")).containsText("this is a MOCKED title");
        }
    }
    // RECAP SECTION 15
    // - page.route + abort / fulfill / resume

    // =================================================================
    // SECTION 16: SIMPLE "ALL IN ONE" TEST (what to write on a blank editor)
    // =================================================================
    // If the interviewer says "automate login, add an item to cart and
    // checkout", write THIS. Say each step out loud.
    // (Later, Section 18 shows how Page Objects make this shorter.)

    @Test
    void s16_endToEndCheckout() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();

            // 1. login
            page.navigate("https://www.saucedemo.com");
            page.locator("#user-name").fill("standard_user");
            page.locator("#password").fill("secret_sauce");
            page.locator("#login-button").click();
            assertThat(page).hasURL(Pattern.compile(".*inventory.html"));

            // 2. add a product, check the cart badge shows 1
            page.locator("#add-to-cart-sauce-labs-backpack").click();
            assertThat(page.locator(".shopping_cart_badge")).hasText("1");

            // 3. open the cart, start checkout
            page.locator(".shopping_cart_link").click();
            assertThat(page.locator(".inventory_item_name")).hasText("Sauce Labs Backpack");
            page.locator("#checkout").click();

            // 4. fill the form
            page.locator("#first-name").fill("Rae");
            page.locator("#last-name").fill("Test");
            page.locator("#postal-code").fill("141001");
            page.locator("#continue").click();

            // 5. finish and verify
            page.locator("#finish").click();
            assertThat(page.locator(".complete-header")).hasText("Thank you for your order!");
        }
    }
    // RECAP SECTION 16
    // - login -> action -> verify at every step -> finish
}

// =====================================================================
// SECTION 17: JUNIT LIFECYCLE (stop repeating the 4 setup lines)
// =====================================================================
// WHAT: JUnit runs special methods BEFORE and AFTER your tests.
// WHY : in the sections above every test repeats Playwright.create() ...
// In a real framework you write that ONCE.
// HOW :
// @BeforeAll runs ONCE before all tests in the class (must be static)
// @BeforeEach runs before EVERY test
// @AfterEach runs after EVERY test
// @AfterAll runs ONCE after all tests (must be static)
//
// (Java: this is exactly like TestNG @BeforeClass/@BeforeMethod...)
//
// THE STANDARD DESIGN (say this in the interview):
// - launch the BROWSER once per class (slow, so do it once)
// - create a new CONTEXT + PAGE per test (fast, and every test is
// clean and independent)
//
// WARNING: Playwright objects are NOT thread-safe. For parallel runs,
// each thread must have its OWN Playwright instance.

class Section17LifecycleTest {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @BeforeEach
    void createContextAndPage() {
        context = browser.newContext(); // clean profile for every test
        page = context.newPage();
    }

    @AfterEach
    void closeContext() {
        context.close(); // closes the page too
    }

    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();
    }

    // The tests are now SHORT: no setup lines, `page` is ready to use.
    @Test
    void loginPageHasTitle() {
        page.navigate("https://www.saucedemo.com");
        assertThat(page).hasTitle("Swag Labs");
    }

    @Test
    void validLoginOpensProducts() {
        page.navigate("https://www.saucedemo.com");
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("secret_sauce");
        page.locator("#login-button").click();
        assertThat(page.locator(".title")).hasText("Products");
    }

    @Test
    void eachTestStartsLoggedOut() {
        // The previous test logged in, but this test has a NEW context,
        // so we are logged out. Opening the products page sends us back.
        page.navigate("https://www.saucedemo.com/inventory.html");
        assertThat(page.locator("[data-test='error']")).isVisible();
    }
}
// RECAP SECTION 17
// - BeforeAll/AfterAll = once (browser), BeforeEach/AfterEach = per test
// (context+page)

// =====================================================================
// SECTION 18: PAGE OBJECT MODEL (POM) *ASKED IN EVERY FRAMEWORK ROUND*
// =====================================================================
// WHAT: one Java class per web page. The class holds that page's
// locators and actions.
// WHY : if a locator changes, you fix it in ONE place, not in 50 tests.
// Tests become easy to read: loginPage.login("a", "b").
// HOW : 1) class LoginPage { Page page; constructor takes Page }
// 2) put locators as fields
// 3) put user actions as methods (login, getErrorText ...)
// 4) the TEST uses the methods. It has no locators in it.
//
// RULE: page classes do the actions. TESTS do the assertions.

class LoginPage {
    private final Page page;
    private final Locator usernameBox;
    private final Locator passwordBox;
    private final Locator loginButton;
    private final Locator errorMessage;

    LoginPage(Page page) { // constructor: receives the Page
        this.page = page;
        this.usernameBox = page.locator("#user-name");
        this.passwordBox = page.locator("#password");
        this.loginButton = page.locator("#login-button");
        this.errorMessage = page.locator("[data-test='error']");
    }

    void open() {
        page.navigate("https://www.saucedemo.com");
    }

    void login(String username, String password) {
        usernameBox.fill(username);
        passwordBox.fill(password);
        loginButton.click();
    }

    Locator errorMessage() { // return the locator; the TEST asserts on it
        return errorMessage;
    }
}

class InventoryPage {
    private final Page page;

    InventoryPage(Page page) {
        this.page = page;
    }

    Locator title() {
        return page.locator(".title");
    }

    void addBackpackToCart() {
        page.locator("#add-to-cart-sauce-labs-backpack").click();
    }

    Locator cartBadge() {
        return page.locator(".shopping_cart_badge");
    }
}

class Section18PomTest {
    static Playwright playwright;
    static Browser browser;
    Page page;

    @BeforeAll
    static void launch() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @BeforeEach
    void newPage() {
        page = browser.newPage();
    }

    @AfterEach
    void closePage() {
        page.close();
    }

    @AfterAll
    static void close() {
        browser.close();
        playwright.close();
    }

    @Test
    void validLogin() {
        LoginPage loginPage = new LoginPage(page); // create the page object
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        assertThat(inventoryPage.title()).hasText("Products"); // assert in the TEST
    }

    @Test
    void invalidLogin() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open();
        loginPage.login("wrong", "wrong");

        assertThat(loginPage.errorMessage()).isVisible();
    }

    @Test
    void addToCart() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addBackpackToCart();
        assertThat(inventoryPage.cartBadge()).hasText("1");
    }
}
// RECAP SECTION 18
// - one class per page: locators + actions inside, assertions in tests

// =====================================================================
// SECTION 19: DATA-DRIVEN TESTS (one test, many data rows)
// =====================================================================
// WHAT: run the SAME test with different data.
// WHY : instead of copy-pasting a test 5 times. (TestNG: @DataProvider)
// HOW : @ParameterizedTest
// @CsvSource({ "row1 value1, value2", "row2 ..." })
// void test(String a, String b) { ... }
// - each line of @CsvSource is ONE test run
// - the values are given to the method parameters IN ORDER
// - needs junit-jupiter (already in the pom above)

class Section19DataDrivenTest {

    @ParameterizedTest
    @CsvSource({
            "standard_user,secret_sauce,true",
            "locked_out_user,secret_sauce,false",
            "wrong_user,wrong_pass,false",
            "standard_user,wrong_pass,false"
    })
    void loginWithManyUsers(String username, String password, boolean shouldSucceed) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("https://www.saucedemo.com");

            page.locator("#user-name").fill(username);
            page.locator("#password").fill(password);
            page.locator("#login-button").click();

            if (shouldSucceed) {
                assertThat(page).hasURL(Pattern.compile(".*inventory.html"));
            } else {
                assertThat(page.locator("[data-test='error']")).isVisible();
            }
        }
    }
}
// RECAP SECTION 19
// - @ParameterizedTest + @CsvSource: each line = one test

// =====================================================================
// SECTION 20: POM + LIFECYCLE + DATA-DRIVEN TOGETHER (the interview answer)
// =====================================================================
// This is what a small real framework looks like. It reuses LoginPage
// and InventoryPage from Section 18 (they are in this same file, just a
// little above, so there is nothing to import).
//
// If the interviewer says "show me how you would structure it", say:
// - base setup in @BeforeAll/@BeforeEach (Section 17)
// - Page Objects for pages (Section 18)
// - @ParameterizedTest for data (Section 19)
// - assertions only in tests, with assertThat
// - screenshots on failure, reports (Allure), run in GitHub Actions

class Section20FrameworkStyleTest {
    static Playwright playwright;
    static Browser browser;
    Page page;

    @BeforeAll
    static void launch() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @BeforeEach
    void newPage() {
        page = browser.newPage();
    }

    @AfterEach
    void closePage() {
        page.close();
    }

    @AfterAll
    static void close() {
        browser.close();
        playwright.close();
    }

    @ParameterizedTest
    @CsvSource({
            "wrong_user,wrong_pass",
            "standard_user,wrong_pass",
            "'',secret_sauce"
    })
    void badLoginsShowError(String username, String password) {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open();
        loginPage.login(username, password);

        assertThat(loginPage.errorMessage()).isVisible();
    }
}
// RECAP SECTION 20
// - lifecycle + POM + parametrized data = a mini framework

/*
 * =====================================================================
 * INTERVIEW SECTION
 * =====================================================================
 * 
 * ---------------------------------------------------------------------
 * A) THE PRACTICAL TASKS INTERVIEWERS ASK MOST (practise these!)
 * ---------------------------------------------------------------------
 * 1. Login with valid and invalid data -> Section 6
 * 2. Verify page title / URL / element text -> Section 4
 * 3. Handle dropdown, checkbox, radio, hover -> Section 3
 * 4. Get all items from a list, verify sorted -> Section 7
 * 5. Read a web table, find a row -> Section 8
 * 6. Handle JS alert / confirm / prompt -> Section 9
 * 7. Handle iframe -> Section 10
 * 8. Handle new tab / popup -> Section 11
 * 9. Upload and download a file -> Section 12
 * 10. Dynamic loading / waits -> Section 5
 * 11. Add to cart + checkout (end to end) -> Section 16
 * 12. Write a Page Object class -> Section 18
 * 13. Data-driven test -> Section 19
 * 14. API test: GET / POST / status code -> Section 14
 * 15. Take screenshot on failure -> Section 13
 * 16. Mock an API response -> Section 15
 * 
 * ---------------------------------------------------------------------
 * B) THEORY QUESTIONS WITH MODEL ANSWERS
 * ---------------------------------------------------------------------
 * Q1. What is Playwright and why use it over Selenium?
 * A browser automation library from Microsoft for Chromium, Firefox
 * and WebKit. It has built-in auto-waiting, fast and stable tests,
 * one API for UI + API testing, tracing, codegen, and it supports
 * several languages (Java, Python, JS, .NET).
 * 
 * Q2. Explain the Playwright object hierarchy.
 * Playwright -> Browser -> BrowserContext -> Page.
 * One browser can have many contexts; each context is an isolated
 * profile (own cookies/storage) and can have many pages (tabs).
 * 
 * Q3. What is a BrowserContext and why is it useful?
 * An isolated, incognito-like session. It is cheap to create, so each
 * test gets a fresh one: tests are independent and can run in parallel.
 * 
 * Q4. How does auto-waiting work?
 * Before an action, Playwright checks the element is attached, visible,
 * stable, enabled and able to receive events. If not, it retries until
 * the timeout (default 30 s for actions).
 * 
 * Q5. What are web-first assertions?
 * assertThat(locator)... retries until the condition is true or the
 * timeout (5 s default) ends. Unlike assertEquals on a value you read
 * once.
 * 
 * Q6. Locator vs ElementHandle?
 * Locator is the recommended way: lazy, re-finds the element on every
 * action, so it never goes stale. ElementHandle points to one specific
 * element and can go stale.
 * 
 * Q7. Which locator strategies do you prefer?
 * getByRole, getByLabel, getByText, getByTestId first. Then CSS.
 * XPath last, because it breaks easily.
 * 
 * Q8. How do you handle dynamic elements / waits?
 * Rely on auto-wait and assertThat. For special cases use
 * locator.waitFor(), page.waitForURL(), waitForResponse().
 * Never Thread.sleep().
 * 
 * Q9. How do you handle alerts?
 * page.onDialog(dialog -> dialog.accept()) BEFORE the action that
 * opens it. accept("text") for prompts, dismiss() for cancel.
 * 
 * Q10. How do you handle frames?
 * page.frameLocator("selector").locator("element").
 * 
 * Q11. How do you handle multiple tabs / windows?
 * Page newTab = page.waitForPopup(() -> button.click());
 * 
 * Q12. How do you upload and download files?
 * Upload: locator.setInputFiles(path).
 * Download: page.waitForDownload(() -> click), then saveAs(path).
 * 
 * Q13. What is the Page Object Model?
 * A design pattern: one class per page with its locators and actions.
 * Reduces duplication, easier maintenance, readable tests.
 * 
 * Q14. How do you do data-driven testing?
 * JUnit @ParameterizedTest with @CsvSource / @MethodSource, or read
 * data from JSON/Excel and feed it to the test.
 * 
 * Q15. How do you run tests in parallel?
 * JUnit 5 parallel execution (junit.jupiter.execution.parallel.enabled)
 * but each thread needs its OWN Playwright, Browser and Page,
 * because Playwright Java objects are not thread-safe. A ThreadLocal
 * is the usual solution.
 * 
 * Q16. How do you debug a failing test?
 * Run headed, use slowMo, PWDEBUG=1 (Playwright Inspector), screenshots,
 * video, and the Trace Viewer (the best tool).
 * 
 * Q17. What is the Trace Viewer?
 * A replay of the test: every action, DOM snapshot, network call and
 * screenshot, saved in trace.zip.
 * 
 * Q18. What is codegen?
 * A tool that records your clicks in the browser and writes code.
 * Great for getting a locator, but clean up the code before using it.
 * 
 * Q19. How do you reuse login between tests?
 * Log in once, save the state: context.storageState(...) to a file,
 * then create new contexts with setStorageStatePath(path). This skips
 * the login screen and saves a lot of time.
 * 
 * Q20. How do you test APIs with Playwright?
 * playwright.request().newContext(...) gives an APIRequestContext with
 * get/post/put/delete. Check status(), body, headers.
 * 
 * Q21. How do you mock a network call?
 * page.route(pattern, route -> route.fulfill(...)) to fake a response,
 * route.abort() to block it.
 * 
 * Q22. How do you handle flaky tests?
 * Find the root cause: use proper locators and web-first assertions,
 * remove Thread.sleep, make tests independent, use fresh contexts.
 * Retries are only a temporary band-aid.
 * 
 * Q23. How do you run on CI?
 * Run headless in GitHub Actions / Jenkins: install browsers
 * (the "install" command), run mvn test, upload reports, traces and
 * screenshots as artifacts.
 * 
 * Q24. Headless vs headed?
 * Headless: no visible window, faster, for CI (the default).
 * Headed: setHeadless(false), for debugging.
 * 
 * Q25. How do you run on different browsers?
 * playwright.chromium(), playwright.firefox(), playwright.webkit().
 * For data-driven browser runs, pass the browser name as a parameter.
 * 
 * ---------------------------------------------------------------------
 * C) HOW TO ANSWER A LIVE CODING ROUND (a repeatable method)
 * ---------------------------------------------------------------------
 * Step 1. Repeat the task in your own words and ask which site/browser.
 * Step 2. Start with the 5 setup lines (Playwright.create ... navigate).
 * Step 3. For each step write: LOCATOR + ACTION, then assertThat.
 * Step 4. Say which locator you chose and why (getByRole > css > xpath).
 * Step 5. If time remains: move locators into a Page Object, add negative
 * tests, and say how you would parametrize the data.
 * If a locator fails, say: "I would use codegen or the inspector to
 * confirm the locator." That is a real-world answer and it scores points.
 * 
 * ---------------------------------------------------------------------
 * D) COMMON MISTAKES THAT COST MARKS
 * ---------------------------------------------------------------------
 * - Thread.sleep() instead of auto-wait / assertThat.
 * - Using xpath like //div[3]/span[2] (breaks easily).
 * - Using assertEquals(locator.innerText(), ...) when assertThat(locator)
 * would wait and retry.
 * - Registering page.onDialog AFTER the click that opens the dialog.
 * - Sharing one Page between tests (tests start depending on each other).
 * - Forgetting frames: "element not found" when it is inside an iframe.
 * - Assertions inside Page Object classes (keep them in the tests).
 * - One Playwright/Page shared across threads in parallel runs.
 * 
 * =====================================================================
 * YOUR HOMEWORK (do these to actually learn)
 * =====================================================================
 * 1. Run Section 1 in headed mode. Change the URL, run again.
 * 2. Run codegen on saucedemo.com, click through a login, read the code.
 * 3. Write the login test from memory (Section 6) without looking.
 * 4. Write the checkout test (Section 16) from memory.
 * 5. Make a LoginPage class from memory, then use it in a test.
 * 6. Add a 5th row to the @CsvSource in Section 19.
 * 7. Run a test with a trace, then open it with show-trace.
 * 8. Explain OUT LOUD: Playwright -> Browser -> Context -> Page,
 * Locator vs ElementHandle, auto-wait, POM, web-first assertions.
 */