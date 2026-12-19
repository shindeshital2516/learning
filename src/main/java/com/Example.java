package com;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Example {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");
        driver.manage().window().maximize();

WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(0));
WebElement searchbox=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

//WebElement searchbox= driver.findElement(By.name("q"));
searchbox.sendKeys("orange hrm");
searchbox.sendKeys(Keys.ENTER);
        driver.quit();
        driver.close();
}
}
