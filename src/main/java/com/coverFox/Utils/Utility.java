  package com.coverFox.Utils;//also called as utility methods

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {
//mostly that methods are static bcoz we reuse that methods

	// screenShot
	// scrollIntoView
	// wait
	// excel reading
	/*
	 * we need driver to call ss methods so that we need temprory command in
	 * commonMethods and for this thats why we do following way we dont have driver
	 * and here we cant create driver object bcoz we dont use main methods in common
	 * methods so that we paramerties the driver inside the round bracket
	 */

	private static final String String = null;

	public static void getScreenshot(WebDriver driver, String screenShotName) throws IOException {

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String timeStamp = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss").format(new Date());
		String path = System.getProperty("user.dir");
		File dest = new File(path + "\\screenShot\\" + screenShotName + timeStamp + ".png");
		System.out.println("screenshot name is "+screenShotName);
		System.out.println("taking screenshot and saving at location..." + dest);
		FileHandler.copy(src, dest);

	}

	public static void scrollIntoView(WebDriver driver, WebElement webElement) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", webElement);
		System.out.println("scroll Into view..." + webElement.getText());
	}

	public static void waitForElement(WebDriver driver, long waitTime, WebElement webElement) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(waitTime));
		wait.until(ExpectedConditions.visibilityOf(null));
		System.out.println("waiting for element for " + waitTime);
	}

	public static String readDataFromExcel(String sheetName, int row, int cell)
			throws EncryptedDocumentException, IOException {
		FileInputStream myFile = new FileInputStream("D:\\31_may testing\\New Microsoft Excel Worksheet.xlsx");
		Sheet mySheet = WorkbookFactory.create(myFile).getSheet(sheetName);
		String testData = mySheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("reading data from excel " + testData);
		return testData;
	}

	public static String readDataFromPropertiesFiles(String key) throws IOException {
		Properties properties = new Properties();
		FileInputStream myFile = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\main\\resources\\config\\config.properties");
		properties.load(myFile);
		String value = properties.getProperty(key);
		System.out.println("reading " + key + " and value is " + value); 
		return value;
	}

public static void handleDropDownUsingVisibleText(WebElement element,String visibleText)
{
	Select select=new Select(element);
    select.selectByVisibleText(visibleText);
    System.out.println("Handling drop down value is "+visibleText);
}























}
