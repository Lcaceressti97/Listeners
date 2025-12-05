package test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import manager.Dispatcher;
import util.Call;
import util.Employee;

public class DispatcherTest {

	
 public static void main(String[] args){
		
		Date dateFirst = new Date();
		Call call = new Call(1,dateFirst, "9878-8798");
		Call call2 = new Call(2,dateFirst, "9878-8798");
		Call call3 = new Call(3,dateFirst, "9878-8798");
		Call call4 = new Call(4,dateFirst, "9878-8798");
		Call call5 = new Call(5,dateFirst, "9878-8798");
		Call call10 = new Call(10,dateFirst, "9878-8798");
		Call call9 = new Call(9,dateFirst, "9878-8798");
		Call call8 = new Call(8,dateFirst, "9878-8798");
		Call call6 = new Call(6,dateFirst, "9878-8798");
		Call call7 = new Call(7,dateFirst, "9878-8798");
		List<Employee> employee = new ArrayList<Employee>();
		Employee employeeTest = new Employee(1,"Carlos","Sosa","9878-1221","operator",true);
		Employee employeeTest2 = new Employee(2,"Josue","Rodriguez","9878-1221","operator",false);
		Employee employeeTest3 = new Employee(3,"Marcio","Lopez","9878-1221","operator",false);
		Employee employeeTest4 = new Employee(4,"Marlon","Estrada","9878-1221","operator",true);
		Employee employeeTest5 = new Employee(5,"Felipe","Hernandez","9878-1221","supervisor",false);
		Employee employeeTest6 = new Employee(6,"Rolando","Palacios","9878-1221","director",true);
		
		employee.add(0,employeeTest);
		employee.add(1,employeeTest2);
		employee.add(2,employeeTest3);
		employee.add(3,employeeTest6);
		employee.add(4,employeeTest5);
		employee.add(5,employeeTest4);
		
		Dispatcher dispatcher2 = new Dispatcher(call2,employee);
		Dispatcher dispatcher = new Dispatcher(call, employee);
		Dispatcher dispatcher3 = new Dispatcher(call3, employee);
		Dispatcher dispatcher4 = new Dispatcher(call4, employee);
		Dispatcher dispatcher5 = new Dispatcher(call5, employee);
		Dispatcher dispatcher10 = new Dispatcher(call10,employee);
		Dispatcher dispatcher8 = new Dispatcher(call8, employee);
		Dispatcher dispatcher6 = new Dispatcher(call6, employee);
		Dispatcher dispatcher9 = new Dispatcher(call9, employee);
		Dispatcher dispatcher7 = new Dispatcher(call7, employee);
		
		dispatcher2.start();
		dispatcher5.start();
		dispatcher3.start();
		dispatcher4.start();
		dispatcher.start();
		dispatcher7.start();
		dispatcher6.start();
		dispatcher9.start();
		dispatcher8.start();
		dispatcher10.start();
	}

}
