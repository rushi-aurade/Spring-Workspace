package in.rushikesh.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.rushikesh.beans.ATM;

public class Main {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("Atm-spring-beans.xml");

		ATM bean = context.getBean(ATM.class);

		bean.withdraw(1000);

	}

}
