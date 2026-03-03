package enums;

public enum User {

    STANDARD("standard_user", "secret_sauce"),
    LOCKED_OUT("locked_out_user", "secret_sauce"),
    PROBLEM("problem_user", "secret_sauce"),
    PERFORMANCE_GLITCH("performance_glitch_user", "secret_sauce"),
    ERROR("error_user", "secret_sauce"),
    VISUAL("visual_user", "secret_sauce"),
    INVALID("invalid_user", "wrong_password");

    private final String username;
    private final String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String username() {
        return username;
    }

    public String password() {
        return password;
    }
}

