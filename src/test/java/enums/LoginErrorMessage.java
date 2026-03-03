package enums;

public enum LoginErrorMessage {

    LOCKED_OUT_USER("Epic sadface: Sorry, this user has been locked out."),
    INVALID_CREDENTIALS("Epic sadface: Username and password do not match any user in this service");

    private final String message;

    LoginErrorMessage(String message) {
        this.message = message;
    }

    public String text() {
        return message;
    }
}

