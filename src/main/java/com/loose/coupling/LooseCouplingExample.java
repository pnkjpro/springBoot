package com.loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {
        DatabaseProvider databaseProviderWeb = new WebServiceProvider();
        UserManager userManagerWeb = new UserManager(databaseProviderWeb);
        System.out.println(userManagerWeb.getUserInfo());

        DatabaseProvider databaseProviderApp = new AppServiceProvider();
        UserManager userManagerApp = new UserManager(databaseProviderApp);
        System.out.println(userManagerApp.getUserInfo());
    }
}
