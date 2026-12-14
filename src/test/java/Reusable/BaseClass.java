package Reusable;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.chrome.ChromeOptions;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	public static WebDriver driver;

	public static void OpenChrome() {
		driver = new ChromeDriver();
	}

	public static void launchurl(String url) {
		driver.get(url);
	}

	public static void maxWindow() {
		driver.manage().window().maximize();
	}

	public static void MinWindow() {
		driver.manage().window().minimize();
	}

	public static void QuitBrowser() {
		driver.quit();
	}

	public static void PageTittle() {
		String s = driver.getTitle();
		System.out.println(s);
	}

	// FIX 1: Removed the unused String parameter
	public static String PageUrl() {
		String s1 = driver.getCurrentUrl();
		return s1;
	}

	public static void ButtonClick(WebElement ref) {
		ref.click();
	}

	public static void PassTheValues(WebElement ref, String value) {
		ref.sendKeys(value);
	}

	public static void RightClick(WebElement ref) {
		Actions rc = new Actions(driver);
		rc.contextClick(ref).perform();
	}

	// FIX 2: Was calling contextClick (right-click) instead of doubleClick
	public static void DoubleClick(WebElement ref) {
		Actions dc = new Actions(driver);
		dc.doubleClick(ref).perform();
	}

	public static void MouseOver(WebElement ref) {
		Actions me = new Actions(driver);
		me.moveToElement(ref).perform();
	}

	public static void DragDrop(WebElement src, WebElement trg) {
		Actions dd = new Actions(driver);
		dd.dragAndDrop(src, trg).perform();
	}

	// FIX 3: keyDown/sendKeys/keyUp must all be on the same Actions chain
	public static void ShiftDown(WebElement ref, String value) {
		Actions key = new Actions(driver);
		key.keyDown(ref, Keys.SHIFT).sendKeys(ref, value).keyUp(ref, Keys.SHIFT).perform();
	}

	public static void DownPress() throws AWTException {
		Robot r = new Robot();
		for (int i = 0; i < 4; i++) {
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
		}
	}

	public static void EnterPress() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void TabPress() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}

	public static void CopyValues() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_C);
	}

	public static void PasteValues() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
	}

	public static void AlertSimple() {
		Alert a = driver.switchTo().alert();
		a.accept();
	}

	public static void AlertsConfirm() {
		Alert a = driver.switchTo().alert();
		a.dismiss();
	}

	// FIX 4: sendKeys value into prompt then accept to close the alert
	public static void AlertPrompt(String value) {
		Alert a = driver.switchTo().alert();
		a.sendKeys(value);
		String text = a.getText();
		System.out.println(text);
		a.accept();
	}

	public static void FrameIndex(int ref) {
		driver.switchTo().frame(ref);
	}

	public static void FrameReference(WebElement ref) {
		driver.switchTo().frame(ref);
	}

	// FIX 5: argument[0] → arguments[0], value passed as separate argument not concatenated
	public static void jsSendkeys(WebElement ref, String value) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].value = arguments[1];", ref, value);
	}

	// FIX 6: argument[0] → arguments[0]
	public static void jsClick(WebElement ref) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", ref);
	}

	// FIX 7: argument[0] → arguments[0], scrollInToView → scrollIntoView
	public static void jsScrollIntoView(WebElement ref) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].scrollIntoView(true);", ref);
	}

	public static void ScreenShot(String path) throws IOException {
		TakesScreenshot t = (TakesScreenshot) driver;
		File f1 = t.getScreenshotAs(OutputType.FILE);
		File f2 = new File(path);
		FileUtils.copyFile(f1, f2);
	}

	public static void ButtonDisplayed(WebElement ref) {
		if (ref.isDisplayed()) {
			ref.click();
			System.out.println("button clicked");
		} else {
			System.out.println("button not clicked");
		}
	}

	public static void ButtonEnableSelect(WebElement ref, WebElement ref1) {
		if (ref.isEnabled()) {
			System.out.println("button enabled");
			if (ref1.isSelected()) {
				System.out.println("button is already selected");
			} else {
				ref1.click();
				System.out.println("button clicked now");
			}
		} else {
			System.out.println("button not enabled");
		}
	}

	public static void NavigateTo(String url) {
		Navigation n = driver.navigate();
		n.to(url);
	}

	public static void NavigateBack() {
		Navigation n = driver.navigate();
		n.back();
	}

	public static void NavigateForward() {
		Navigation n = driver.navigate();
		n.forward();
	}

	public static void NavigateRefresh() {
		Navigation n = driver.navigate();
		n.refresh();
	}

	public static void DropDownSelectIndex(WebElement ref, int value) {
		Select ss = new Select(ref);
		ss.selectByIndex(value);
	}

	public static void DropDownSelectValue(WebElement ref, String value) {
		Select ss = new Select(ref);
		ss.selectByValue(value);
	}

	public static void DropDownSelectText(WebElement ref, String value) {
		Select ss = new Select(ref);
		ss.selectByVisibleText(value);
	}

	public static void DropDownIsMultipleCheck(WebElement ref) {
		Select ss = new Select(ref);
		if (ss.isMultiple()) {
			System.out.println("Drop Down is multiple");
		} else {
			System.out.println("Drop Down is not multiple");
		}
	}

	public static void DropDownValuesPrint(WebElement ref) {
		Select ss = new Select(ref);
		List<WebElement> li = ss.getOptions();
		for (int i = 0; i < li.size(); i++) {
			System.out.println(li.get(i).getText());
		}
	}

	// FIX 8: switchTo().frame() → switchTo().window()
	public static void TWoWindowHandle(WebElement ref) {
		String twh = driver.getWindowHandle();
		Set<String> allwindow = driver.getWindowHandles();
		for (String eachid : allwindow) {
			if (eachid != twh) {
				driver.switchTo().window(eachid);
			}
		}
	}

	public static void MultipleWiindowsHandle(int val) {
		Set<String> mwid = driver.getWindowHandles();
		List<String> li = new LinkedList<String>();
		li.addAll(mwid);
		System.out.println(li);
		String mwid2 = li.get(val);
		driver.switchTo().window(mwid2);
	}

	// FIX 9: Uses the parameter i instead of hardcoded 10
	public static void ImplicityWait(int i) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(i));
	}

	public static void WebWait() {
		WebDriverWait wb = new WebDriverWait(driver, Duration.ofSeconds(10));
		wb.until(ExpectedConditions.alertIsPresent());
		Alert a = driver.switchTo().alert();
		a.accept();
	}
}
