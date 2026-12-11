# selenium-pom-learning

Simple Selenium 4 + Java + TestNG POM framework for learning. App: saucedemo.com.

## Learning rule (most important)
- I am learning. I type every line myself.
- Do NOT create, edit or delete any file. Review and explain only.
- When something fails: name the file, the exact line and the reason. Give a hint first; give the fixed line only if I ask.
- Do not run git commands.

## Framework rules
- Locators: private final By inside page classes only. Priority id → name → data-test → CSS → XPath.
- No assertions in page classes; pages return values, tests assert.
- All actions go through BasePage (explicit waits). No Thread.sleep, no implicit wait.
- Navigation methods return the next page object.
- Test data: AppConstants now, JSON later.
