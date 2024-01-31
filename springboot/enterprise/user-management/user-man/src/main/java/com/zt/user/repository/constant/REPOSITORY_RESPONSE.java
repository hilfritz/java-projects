package com.zt.user.repository.constant;

public interface REPOSITORY_RESPONSE {


    public enum USER_REPO {
        REGISTER_ERROR_USERNAME_TAKEN("Username is already taken."),
        REGISTER_ERROR_EMAIL_TAKEN("Email is already taken."),
        REGISTER_OK("User registered successfully."),
        DELETE_OK("User deleted successfully."),
        DELETE_ERROR_USER_NOT_FOUND("User delete fail. User not exist.");
        private String message;
        USER_REPO(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }





}
