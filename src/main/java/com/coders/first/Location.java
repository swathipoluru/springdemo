package com.coders.first;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Location {
@Value("101")
private int no;
@Value("swathi")
private String name;

public Location() {
	super();
}


public Location(int no, String name) {
	super();
	this.no = no;
	this.name = name;
}


public int getNo() {
	return no;
}


public void setNo(int no) {
	this.no = no;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


@Override
public String toString() {
	return "Location [no=" + no + ", name=" + name + "]";
}



}
