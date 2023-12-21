package main.process;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Properties;
import java.util.Stack;

public class Test {
	final static Integer i1 = 1;
	final Integer i2 = 2;
	Integer i3 = 3;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println(URLEncoder.encode("asasf? ere ere "));
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exce");
		}

	}

}

class B {
	public B() throws IOException {
		System.out.println("B");
		throw new IOException();
	}
}
