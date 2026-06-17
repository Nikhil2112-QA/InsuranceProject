package Utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	
public ExtentSparkReporter sparkReporter;
public ExtentReports extent;
public ExtentTest test;

String repName;

public void onStart(ITestContext testContext)
{
	String timeStamp =
            new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                    .format(new Date());

    repName = "Test-Report-" + timeStamp + ".html";

    sparkReporter = new ExtentSparkReporter(
            ".\\reports\\" + repName);

    sparkReporter.config()
            .setDocumentTitle("Insurance Automation Report");

    sparkReporter.config()
            .setReportName("Insurance Functional Testing");

    sparkReporter.config()
            .setTheme(Theme.DARK);

    extent = new ExtentReports();

    extent.attachReporter(sparkReporter);

    extent.setSystemInfo("Application", "Insurance");
    extent.setSystemInfo("Module", "Broker");
    extent.setSystemInfo("Sub Module", "Login");
    extent.setSystemInfo("Tester", System.getProperty("user.name"));
    extent.setSystemInfo("Environment", "QA");
    extent.setSystemInfo("OS", System.getProperty("os.name"));
    extent.setSystemInfo("Java Version",
            System.getProperty("java.version"));
}

public void onTestSuccess(ITestResult result) {

    test = extent.createTest(result.getTestClass().getName());

    test.assignCategory(result.getMethod().getGroups());

    test.log(Status.PASS,result.getName() + " got successfully executed");
}

@Override
public void onTestFailure(ITestResult result)
{
    test = extent.createTest(result.getTestClass().getName());
    test.assignCategory(result.getMethod().getGroups());
    test.log(Status.FAIL,result.getName() + " got failed");
    test.log(Status.INFO,result.getThrowable().getMessage());
    try
    {
        BaseClass bs = (BaseClass) result.getInstance();
        String imgPath =bs.captureScreen(result.getName());
        test.addScreenCaptureFromPath(imgPath);
    }
    catch (Exception e)
    {
        e.printStackTrace();
    }
}

public void onTestSkipped(ITestResult result)
{
    test = extent.createTest(result.getTestClass().getName());
    test.assignCategory(result.getMethod().getGroups());
    test.log(Status.SKIP, result.getName() + " got skipped");

    if(result.getThrowable()!=null)
    {
        test.log(Status.INFO,
                 result.getThrowable().getMessage());
    }

}

    
    public void onFinish(ITestContext testContext)
    {
        extent.flush();

        String pathOfExtentReport =
                System.getProperty("user.dir")
                + "\\reports\\"
                + repName;

        File extentReport = new File(pathOfExtentReport);

        try
        {
            Desktop.getDesktop().browse(extentReport.toURI());
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    

    
    
 //Email 
/* 
  try
{
    URL url = new URL("file:///" +
            System.getProperty("user.dir")
            + "\\reports\\"
            + repName);

    ImageHtmlEmail email = new ImageHtmlEmail();

    email.setDataSourceResolver(
            new DataSourceUrlResolver(url));

    email.setHostName("smtp.gmail.com");
    email.setSmtpPort(465);

    email.setAuthenticator(
            new DefaultAuthenticator(
                    "yourmail@gmail.com",
                    "YOUR_APP_PASSWORD"));

    email.setSSLOnConnect(true);

    email.setFrom("nikhil@gmail.com");
    email.setSubject("Automation Test Report");
    email.setMsg("Please find attached Extent Report");

    email.addTo("receiver@gmail.com");

    email.send();

    System.out.println("Email sent successfully");
}
catch(Exception e)
{
    e.printStackTrace();
}
  */
  }
    }
 
  


