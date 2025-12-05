package manager;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import util.Call;
import util.Employee;

public class Dispatcher extends Thread {

	Call call;
	List<Employee> employeeGeneral;

	public Call getCall() {
		return call;
	}

	public void setCall(Call call) {
		this.call = call;
	}

	public List<Employee> getEmployeeGeneral() {
		return employeeGeneral;
	}

	public void setEmployeeGeneral(List<Employee> employeeGeneral) {
		this.employeeGeneral = employeeGeneral;
	}

	public Dispatcher(Call call, List<Employee> employeeGeneral) {

		this.call = call;
		this.employeeGeneral = employeeGeneral;
	}

	@Override
	public void run() {
		dispatchCall(this.call, this.employeeGeneral);
	}

	public static void dispatchCall(Call call, List<Employee> employeeGeneral) {

		Date date = new Date();
		int flag = 0;
		int delayTime = (int) (Math.random() * NumberLimit()) + NumberLimit()-10;
		
		delayProcess(delayTime);
		if (date.before(timerCall(call.getDuration(), (6+(delayTime/1000))))) {
			flag = processManager("operator", employeeGeneral, call, (6+(delayTime/1000)));
		}
		date = new Date();
		delayProcess(delayTime);
		if (date.before(timerCall(call.getDuration(), (8+(delayTime/1000)))) && flag == 0) {
			flag = processManager("supervisor", employeeGeneral, call, (8+(delayTime/1000)));
		}
		date = new Date();
		delayProcess(delayTime);
		if (date.before(timerCall(call.getDuration(), (10+(delayTime/1000)))) && flag == 0) {
			flag = processManager("director", employeeGeneral, call, (10+(delayTime/1000)));
		}

		if (flag == 0) {

			List<Call> callLost = new ArrayList<Call>();
			callLost.add(call);
			System.out.println(callLost.toString());
		}
	}

	private static Date timerCall(Date call, int time) {
		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(call);
			calendar.add(Calendar.SECOND, time);
			Date dateOut = calendar.getTime();
			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String fechaFinal = dateFormat.format(dateOut);

			Date convertDate = dateFormat.parse(fechaFinal);
			return convertDate;
		} catch (ParseException e) {
			System.out.println(e);
		}
		return null;
	}

	private static int processorCall(String employeeType, List<Employee> employee) {

		int count = 0;
		for (Employee employeeDisponibilty : employee) {
			if (employeeDisponibilty.getTypeEmployee().equals(employeeType) && employeeDisponibilty.isDisponibilty()) {
				// logica de llamada

				employeeDisponibilty.setDisponibilty(false);
				System.out.println("LLAMADA CONSTESTADA");
				System.out.println(employeeDisponibilty.getTypeEmployee() + ": " + employeeDisponibilty.getFirstName()
						+ " " + employeeDisponibilty.getSecondName());

				count = 1;
				return count;
			}
		}
		return count;

	}

	public static int processManager(String employeeType, List<Employee> employee, Call call, int number) {
		int result = processorCall(employeeType, employee);
		Date date = new Date();
		if (result == 0) {
			do {
				result = processorCall(employeeType, employee);
				date = new Date();
			} while (date.before(timerCall(call.getDuration(), number)) && result == 0);
		}
		return result;
	}
	
	private static void delayProcess(int time) {
		try {
			Thread.sleep(time);
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
		}
	}
	
	private static int NumberLimit() {
		int delayTime = (int) (Math.random() * 1000) + 500;
		return delayTime;
	}
}
