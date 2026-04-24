# Selenium: Checkbox Automation with Prioritized Tests

This project demonstrates a structured approach to testing **Checkboxes** using Selenium WebDriver and TestNG. The test suite is divided into prioritized stages to validate the element lifecycle: finding, selecting, and deselecting.

## 🎯 Objectives
*   **Element Discovery**: Locating a specific checkbox using advanced XPath: `//input[@type='checkbox' and @value='red']`.
*   **State Validation**: Using `.isSelected()` to monitor element status changes.
*   **Prioritized Execution**: Using TestNG `priority` levels to ensure the logic flows from checking to unchecking correctly.

## 🛠️ Assignment Implementation
1.  **Target Website**: [IronSpider Forms](https://www.ironspider.ca/forms/checkradio.htm)
2.  **Test Stages**:
    *   **Priority 1 (findCheckBoxElement)**: Confirms the "Red" checkbox is present in the DOM.
    *   **Priority 2 (checkBox)**: Selects the checkbox if it is currently unselected and asserts that `isSelected()` returns `true`.
    *   **Priority 3 (unCheckBox)**: Deselects the checkbox and asserts that `isSelected()` returns `false`.

## 🚀 How to Run

### Installation & Cloning
```bash
git clone https://github.com/SAK3Rttv/Checkboxes-Test.git
```

### Execution
1.  Open the project in **Eclipse**.
2.  Navigate to the `ch8_5` package.
3.  Right-click `CheckBoxesTest.java` and select **Run As > TestNG Test**.

## 💻 Code Highlight
```java
// Using logical AND in XPath for precise selection
private By checkBoxBy = By.xpath(".//input[@type='checkbox' and @value='red']");

// Prioritized state verification
@Test (priority = 2)
public void checkBox() {
    if(!checkBoxE.isSelected()) checkBoxE.click();
    Assert.assertTrue(checkBoxE.isSelected());
}
```

## 📁 Project Structure
*   **Test Class**: `CheckBoxesTest.java`
*   **Dependencies**: Selenium 4.x, TestNG 7.x, WebDriverManager.
