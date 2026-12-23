package com.oops.interface01;

public class WhatsApp extends TextAbs01 {

	@Override
	public void send() {
		System.out.println("WhatsApp notification");
	}

}

class Instagram extends TextAbs01 {
	public void send() {
		System.out.println("Instagram notification");
	}
}

class Messenger extends TextAbs01 {
	public void send() {
		System.out.println("Messenger notification");
	}
}


