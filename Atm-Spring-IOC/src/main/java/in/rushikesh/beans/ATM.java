package in.rushikesh.beans;

public class ATM {

	private IPrinter printer;

	public ATM(IPrinter printer) {
		this.printer = printer;
		System.out.println("ATM : Paramterized Constructor");
	}

	public void setPrinter(IPrinter printer) {
		this.printer = printer;
		System.out.println("SetPrinter() method Called");
	}

	public ATM() {
		System.out.println("ATM : 0 Param  Constructor");
	}

	public void withdraw(int amount) {

		System.out.println(amount + "  Withdrawn Sucessfully");
		printer.print();
	}
}
