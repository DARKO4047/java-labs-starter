package edu.course.lab06;

public class Box<T> {
    private T value;
    public Box (T value){
        this.value=value;
    }

    public T getValue() {
        return value;
    }
    public void setValue( T newValue){
        this.value = newValue;
    }
}
