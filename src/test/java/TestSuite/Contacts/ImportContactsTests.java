package TestSuite.Contacts;

import BaseClass.Hooks;
import Pages.Contacts.ImportContactsPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class ImportContactsTests extends CommonUtils {
    ImportContactsPage importContactsPage;
    @BeforeClass
    public void setup(){
        importContactsPage = new ImportContactsPage(Hooks.getDriver());
        test = extent.createTest("Customer CRUD");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }
    @Test(priority = 1, enabled = true, description = "Verify Import Contacts Privacy popup")
    public void importContactsPrivacyPopup() throws InterruptedException {

    }

    @Test(priority = 2, enabled = true, description = "Import Contacts Flow")
    public void importContacts() throws InterruptedException {

    }


}
