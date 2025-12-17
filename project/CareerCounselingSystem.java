package com.SP25bcs136.project;

public class CareerCounselingSystem  {

    private UserService<Student> userService;
    private RegisterService regService;
    private LoginService loginService;
    private SurveyTest surveyTest;
    private TestService testService;

    private Student loggedInStudent;


    public CareerCounselingSystem() {
        userService = new UserService<>();
        regService = new RegisterService(userService);
        loginService = new LoginService(userService);

        surveyTest = new SurveyTest();
        testService = new TestService(surveyTest);
    }

    public RegisterService getRegisterService() { return regService; }
    public LoginService getLoginService() { return loginService; }

    public SurveyTest getSurveyTest() { return surveyTest; }
    public TestService getTestService() { return testService; }

    public void setLoggedInStudent(Student st) { this.loggedInStudent = st; }
    public Student getLoggedInStudent() { return loggedInStudent; }

    public void logout() { loggedInStudent = null; }



}


