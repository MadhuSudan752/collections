package javaInto1;

public class Bank {

	static double bankAccNo = 10101;
	String name;
	double currentBal;

//	Bank(String name,double bankAccNo,double currentBal){
//		this.bankAccNo =bankAccNo ;
//		this.name =name;
//		this.currentBal =currentBal ;
//		
//	}
	{
		bankAccNo = bankAccNo + 1;
		show();
	}

	void show() {
		System.out.println(bankAccNo);

	}

	public static void main(String[] args) {

		Bank bk = new Bank();

	}

}
