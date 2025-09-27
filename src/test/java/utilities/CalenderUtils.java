package utilities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CalenderUtils
{
	public void selectDate(WebDriver driver, String targetDate, String DateFormat) throws Exception 
	{
		SimpleDateFormat targetDateFormat = new SimpleDateFormat(DateFormat);
		targetDateFormat.setLenient(false);
		Calendar calender = Calendar.getInstance();
		try {			
			Date formatterdDate =  targetDateFormat.parse(targetDate);
			System.out.println(formatterdDate);
			calender.setTime(formatterdDate);
			int targetDay = calender.get(Calendar.DAY_OF_MONTH);
			int trgetMonth = calender.get(Calendar.MONTH);
			int targetYear = calender.get(Calendar.YEAR);
			
			String currentMonth=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
			String currentYear=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
			String actualDate = currentMonth+" "+currentYear;
			calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate));
			
			int actualMonth = calender.get(Calendar.MONTH);
			int actualYear = calender.get(Calendar.YEAR);
			
			while ((trgetMonth < actualMonth)||(targetYear < actualYear))
			{
				driver.findElement(By.xpath("//button[@class='oxd-icon-button']//i[@class='oxd-icon bi-chevron-left']")).click();
				String currentMonth1=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
				String currentYear1=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
				String actualDate1 = currentMonth1+" "+currentYear1;
				calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate1));
				
				actualMonth = calender.get(Calendar.MONTH);
				actualYear = calender.get(Calendar.YEAR);
			}
			
			while ((trgetMonth > actualMonth)||(targetYear > actualYear))
			{
				driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-right']")).click();
				String currentMonth1=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
				String currentYear1=driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
				String actualDate1 = currentMonth1+" "+currentYear1;
				calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate1));
				
				actualMonth = calender.get(Calendar.MONTH);
				actualYear = calender.get(Calendar.YEAR);
			}
			driver.findElement
			(By.xpath("//div[@class='oxd-calendar-dates-grid']//div[@class='oxd-calendar-date'][normalize-space()='"+targetDay+"']")).click();
			
			
		} catch (ParseException e) 
		{
			throw new Exception("Invalid date is provided. Please check the date");
		}

	}

}
