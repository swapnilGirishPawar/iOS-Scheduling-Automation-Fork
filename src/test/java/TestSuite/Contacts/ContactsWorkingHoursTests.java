package TestSuite.Contacts;

import Pages.Contacts.ContactsWorkingHoursPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class ContactsWorkingHoursTests extends CommonUtils {
    private ContactsWorkingHoursPage contactsWorkingHoursPage;
    @BeforeClass
    public void setupReportTest() {
        test = extent.createTest("Contacts Working Hours");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

}
