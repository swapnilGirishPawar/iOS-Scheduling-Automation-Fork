package Utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;
import java.util.Random;

public class AccountLoginHandler {
    public static String primaryAccount;
    public static String[] secondaryAccounts; // Made static for access from static method

    public static class Account {
        public String parentAccount;
        public String password;
        public List<String> subAccounts;
    }

    public static class AccountsWrapper {
        public List<Account> accounts;
    }

    public static String[] getSwitchAccountLoginAndPassword() throws Throwable {
        Random random = new Random();
        try {
            File file = new File("src/test/resources/JSONs/switchAccount.json");
            ObjectMapper mapper = new ObjectMapper();
            AccountsWrapper data = mapper.readValue(file, AccountsWrapper.class);
            if (data.accounts != null && !data.accounts.isEmpty()) {
                int index = random.nextInt(data.accounts.size());
                Account selectedAccount = data.accounts.get(index);
                primaryAccount = selectedAccount.parentAccount;

                // Convert List<String> to String[]
                secondaryAccounts = selectedAccount.subAccounts.toArray(new String[0]);

                return new String[]{selectedAccount.parentAccount, selectedAccount.password};
            } else {
                System.out.println("No accounts found in the JSON.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String[]{};
    }
}
