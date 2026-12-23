package com.oops.interface01;

public class DrivnClass {

	public static void main(String[] args) {
		WhatsApp whatsApp = new WhatsApp();
		Instagram instagram = new Instagram();
		Messenger messenger = new Messenger();

		TextAbs01[] arr = { 
				whatsApp,
				instagram,
				messenger
				};

		for (TextAbs01 textAbs01 : arr) {
			textAbs01.send();
		}

//		whatsApp.send();
		
		
	}

}
