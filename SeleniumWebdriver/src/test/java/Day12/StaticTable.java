package Day12;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		
		//https://testautomationpractice.blogspot.com/
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
			
		//1. Find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();//Multiple table
		//int rows=driver.findElements(By.tagName("tr")).size(); //single table
		System.out.println("Number of rows "+rows);
		//2. Number of columns in a table
		int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("Number of rows "+cols);
			
		//3. Get text from specific row and column (5th row 1st column)
		String name=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[1]")).getText();
		System.out.println(name);
		
		//4. Read data from all the rows and columns
		//To print header
		/*System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		for(int r=2;r<=rows;r++) {
			for(int c=1;c<=cols;c++) {
				String value=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
			System.out.println();
		}
		*/
		//5. Print book names whose author is Mukesh
		/*for(int r=2;r<=rows;r++) {
			String author=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[2]")).getText();
			if(author.equals("Mukesh")) {
				String bookname=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[1]")).getText();
				System.out.println(bookname+"\t"+author);
			}
		}*/
		
		//6. Find the total price of all the books
		int Total=0;
		for(int i=2;i<=rows;i++) {
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[4]")).getText();
			Total=Total+Integer.parseInt(price);
		}
		System.out.println(Total);
			

	}
}
