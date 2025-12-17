package com.SP25bcs136.project;

    public class Result<T> {
        private final T value;
    private final boolean success;
        private final String message;

        public Result(T value, boolean success, String message) {
            this.value = value;
            this.success = success;
            this.message = message;
        }

        public T getValue() { return value; }
     public boolean isSuccess() { return success; }
        public String getMessage() { return message; }
    }


