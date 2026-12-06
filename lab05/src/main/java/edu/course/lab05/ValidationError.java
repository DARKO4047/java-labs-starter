package edu.course.lab05;

public final class ValidationError {
    private final int lineNumber;
    private final String field;
    private final String message;

    public ValidationError(int lineNumber, String field, String message){
        if(lineNumber <= 0){
            throw new IllegalArgumentException("Неккоректная строка");
        }
        if(field == null || field.isBlank()){
            throw new IllegalArgumentException("Неккоректное название проблемного столбца");
        }
        if(message == null || message.isBlank()){
            throw new IllegalArgumentException("Неккоректное сообщение об ошибке");
        }

        this.lineNumber=lineNumber;
        this.field=field;
        this.message=message;
    }

    public int getLineNumber(){
        return this.lineNumber;
    }
    public String getField(){
        return this.field;
    }
    public String getMessage(){
        return this.message;
    }
}
