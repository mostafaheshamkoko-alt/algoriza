import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class AlgorizaSelenuim{

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    Actions act;

    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        js=(JavascriptExecutor)driver;
        act=new Actions(driver);
    }

    @Test(priority=1)
    public void login() throws InterruptedException {
        driver.get("https://cartlow.com/customer/login");
        WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifier")));
        email.sendKeys("mario.sherif25@gmail.com");
        WebElement nextBtn=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        nextBtn.click();
        WebElement pass=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        pass.sendKeys("@Password1");
        WebElement loginBtn=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        loginBtn.click();
        WebElement account=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@role='button' and text()='Account']")));
        act.moveToElement(account).perform();
        WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Youssef Sherif']")));
        Assert.assertTrue(name.isDisplayed());
    }

    @Test(priority=2)
    public void changeRegion(){
        WebElement btn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[text()='INTL']]")));
        btn.click();
        WebElement uae=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'UAE')]")));
        uae.click();
    }

    @Test(priority=3)
    public void findLaptop(){
        WebElement laptops=wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Laptops")));
        laptops.click();
        WebElement searchBox=wait.until(ExpectedConditions.elementToBeClickable(By.name("query")));
        searchBox.sendKeys("Dell Latitude 7490 Intel Core i7-8650U");
        WebElement searchBtn=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.icon-search")));
        searchBtn.click();

        int i=0;
        while(true){
            try{
                WebElement item=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[contains(@src,'10073320002')]")));
                item.click();
                break;
            }catch(Exception e){
                js.executeScript("window.scrollBy(0,350);");
            }
            if(i++>15)break;
            try{
                WebElement load=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=' Load More ']")));
                load.click();
            }catch(Exception ex){}
        }

        WebElement itemName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'pdp-variant-name')]")));
        Assert.assertTrue(itemName.getText().contains("Dell Latitude 7490"));
    }

    @Test(priority=4)
    public void addLaptop(){
        js.executeScript("window.scrollBy(0,700);");
        WebElement addBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add To Cart']")));
        addBtn.click();
        js.executeScript("window.scrollTo(0,0);");
        WebElement cart=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'bg-navyBlue')]")));
        Assert.assertEquals(cart.getText().trim(),"1");
    }

    @Test(priority=5)
    public void findWatch(){
        WebElement smart=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li/a[@title='Smartwatches']")));
        smart.click();
        WebElement searchBox=wait.until(ExpectedConditions.elementToBeClickable(By.name("query")));
        searchBox.sendKeys("Apple Watch Series 6 (40mm, GPS + Cellular)");
        WebElement searchBtn=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.icon-search")));
        searchBtn.click();

        int i=0;
        while(true){
            try{
                WebElement item=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[contains(@src,'10001470184')]")));
                item.click();
                break;
            }catch(Exception e){
                js.executeScript("window.scrollBy(0,350);");
            }
            if(i++>15)break;
            try{
                WebElement load=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=' Load More ']")));
                load.click();
            }catch(Exception ex){}
        }

        WebElement itemName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'pdp-variant-name')]")));
        Assert.assertTrue(itemName.getText().contains("Apple Watch Series 6"));
        js.executeScript("window.scrollBy(0,450);");
        WebElement color=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@title='Silver']")));
        color.click();
    }

    @Test(priority=6)
    public void addWatch(){
        WebElement addBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add To Cart')]")));
        addBtn.click();
        js.executeScript("window.scrollTo(0,0);");
        WebElement cart=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'bg-navyBlue')]")));
        Assert.assertEquals(cart.getText().trim(),"2");
    }

    @Test(priority=7)
    public void checkCartItems(){
        WebElement cart=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.icon-cart")));
        cart.click();
        WebElement watch=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Apple Watch Series 6')]")));
        WebElement laptop=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Dell Latitude 7490')]")));
        Assert.assertTrue(watch.isDisplayed());
        Assert.assertTrue(laptop.isDisplayed());
    }

    @Test(priority=8)
    public void removeProduct(){
        WebElement remove=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@title='Remove']")));
        remove.click();
        WebElement agree=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Agree']")));
        agree.click();
        WebElement close=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.icon-cancel.cursor-pointer.text-3xl.max-md\\:text-2xl")));
        close.click();
        WebElement cart=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'bg-navyBlue')]")));
        Assert.assertEquals(cart.getText().trim(),"1");
        WebElement openCart=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.icon-cart")));
        openCart.click();
        boolean laptopGone=driver.findElements(By.xpath("//span[contains(text(),'Dell Latitude 7490')]")).isEmpty();
        Assert.assertTrue(laptopGone);
    }

    @Test(priority=9)
    public void checkout(){
        WebElement next=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=' Continue to Checkout ']")));
        next.click();
        wait.until(ExpectedConditions.urlContains("/checkout/onepage"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout/onepage"));
    }

}