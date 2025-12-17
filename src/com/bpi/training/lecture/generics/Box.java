package com.bpi.training.lecture.generics;

public class Box<T> {
	
    private T item;
    
    public void setItem(T item) {
    	this.item = item; 
    }
    
    public T getItem() {
    	return item; 
    }
    
} // End of Box Class
