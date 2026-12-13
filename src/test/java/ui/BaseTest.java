package ui;

import pages.*;

public class BaseTest {

    AuthorizationPage authorizationPage = new AuthorizationPage();

    AdminPanelPage adminPanelPage = new AdminPanelPage();

    AdminPanelPageAssert adminPanelPageAssert = new AdminPanelPageAssert(adminPanelPage);

    MainPage mainPage = new MainPage();

    MainPageAssert mainPageAssert = new MainPageAssert(mainPage);

}
