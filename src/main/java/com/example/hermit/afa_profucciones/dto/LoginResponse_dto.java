package com.example.hermit.afa_profucciones.dto;

import java.util.List;

public class LoginResponse_dto {

    private boolean success;
    private String message;
    private String token;
    private List<MenuItem> menu;

    public LoginResponse_dto() {
    }

    public LoginResponse_dto(boolean success, String message, String token, List<MenuItem> menu) {
        this.success = success;
        this.message = message;
        this.token = token;
        this.menu = menu;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void setMenu(List<MenuItem> menu) {
        this.menu = menu;
    }

    public static class MenuItem {
        private String key;
        private String value;

        public MenuItem() {
        }

        public MenuItem(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
