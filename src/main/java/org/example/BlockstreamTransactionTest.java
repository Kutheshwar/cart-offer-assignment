package org.example;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.*;

public class BlockstreamTransactionTest {

    static
    {
        //Set the System properties
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
    }

    //helper method to load my brower and instialize the driver
    public static WebDriver loadBrowser()
    {
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://blockstream.info/block/000000000000000000076c036ff5119e5a5a74df77abf64203473364509f7732");
        return driver;
    }

    //Testcase 1
    public static String validateHeader(WebDriver driver )
    {
        //Edge case, if my previous testcase ended with expception
        if(driver==null)
        {
            driver = loadBrowser();
        }
        try {
            // Wait for the page to load completely
            Thread.sleep(3000); // This is a simple, non-optimal solution; use WebDriverWait in production

            // Locate the transaction list heading using XPath
            WebElement transactionHeading = driver.findElement(By.xpath("//div[@class='transactions']/h3"));

            // Get the text of the heading
            String headingText = transactionHeading.getText();

            return headingText;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static void printTwoTransactionData(WebDriver driver)
    {
        //Edge case, if my previous testcase ended with exception
        if(driver==null)
        {
            driver = loadBrowser();
        }
        try {
            // Wait for the page to load completely
            Thread.sleep(3000); // This is a simple, non-optimal solution;

            // Locate the transaction list heading using XPath
            List<WebElement> transactionvalues = driver.findElements(By.xpath("//div[@class='transactions']/div[@id='transaction-box']/div[@class='ins-and-outs']"));

            for(int i=0;i<transactionvalues.size();i++)
            {
                List<WebElement> vins = transactionvalues.get(i).findElements(By.xpath("//div[@class='vin']"));
                List<WebElement> vouts = transactionvalues.get(i).findElements(By.xpath("//div[@class='vout']"));

                //checking 1 input and 2 outputs

                if(vins.size()==1 && vouts.size()==2)
                {
                    System.out.println("Transaction Hash of Input ->"+vins.get(0).findElement(By.xpath("//span")).getText());

                    System.out.println("Transaction hash of Output 1 ->"+vouts.get(0).findElement(By.xpath("//span")).getText());
                    System.out.println("Transaction hash of Output 2 ->"+vouts.get(1).findElement(By.xpath("//span")).getText());

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public static void main(String[] args) {

        WebDriver driver = loadBrowser();
        String header = validateHeader(driver);
        //testcase 1
        System.out.println("Starting Testcase 1");
        Assertions.assertEquals("25 of 2875 Transactions", header, "Heading text does not match expected value!");
        System.out.println("Testcase 1 Passed: Heading matches the expected text.");

        //testcase 2
        System.out.println("Starting Testcase 2");
        printTwoTransactionData(driver);

        System.out.println("testcase finished");

        //closing the browser
        driver.quit();

    }
}
