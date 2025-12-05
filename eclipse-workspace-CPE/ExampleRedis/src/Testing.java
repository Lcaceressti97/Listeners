import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import redis.clients.jedis.BinaryClient;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.Transaction;
import redis.clients.jedis.Tuple;


public class Testing {

	 public static void main(String[] args) {
		 /*
		    //----------------------SET, GET, MSET, MGET Y DEL-----------------------------
	        Jedis client = new Jedis("192.168.140.160", 6379);
	        String value = client.get("mykey");
	        System.out.println(value);
	        client.close();
	        /*client.set("mykey", "value");
	        String value = client.get("mykey");
	        System.out.println(value);z
	        
	        client.mset("a", "10", "b", "20", "c", "30");
	        client.mset("d", "40", "e", "50", "f", "60");
	        //client.del("a");
	    	List<String> values= client.mget("a", "b", "c","d","e","f");
	    	for (String v: values) {
	    	System.out.println(v);
	    	}
	    	
	    	//-----------------------INCR, INCRBY, DECR, DECRBY----------------------------
	    	client.set("counter", "100");
			
	    	client.incr("counter");
	    	client.incrBy("counter", 9);
	    	client.decrBy("counter", 4);
	    	client.decr("counter");
	    	System.out.println("counter: " + client.get("counter"));
	    	
	    	//-----------------------APPEND, SUBSTR Y STRLEN----------------------------
	    	client.set("greeting", "Hello ");
			
	    	System.out.println("greeting: " + client.get("greeting"));
	    	if (client.exists("greeting")) {
	    		client.append("greeting", "World!");
	    	}
	    	System.out.println("Appended greeting: " + client.get("greeting"));
	    		
	    	System.out.println("Substring: " + client.substr("greeting", 6, -1));
	    	System.out.println("greeting: " + client.get("greeting"));
	    	System.out.println("Length: " + client.strlen("greeting"));
	    	   
	    	//------------------------LISTAS------------------------------------------
	    	
	    	client.del("sessions:ggvd");
	    	client.lpush("sessions:ggvd", "10/3");
	    	client.rpush("sessions:ggvd", "24/3");
	    	client.rpush("sessions:ggvd", "25/3");
	    	client.lpush("sessions:ggvd", "115/3");
	    	client.rpush("sessions:ggvd", "24/3");
	    	client.rpush("sessions:ggvd", "25/3");
	    	
	    	//extrae un valor del final (derecha) de la clave especificada
	    	client.rpop("sessions:ggvd");
	    	
	    	client.linsert("sessions:ggvd", BinaryClient.LIST_POSITION.AFTER, "24/3", "17/3");
	    	client.rpush("sessions:ggvd", "31/3");
	    	client.lset("sessions:ggvd", -1, "7/4");

	    	// Obtain all the values of the lists
	    	List<String> values1 = client.lrange("sessions:ggvd", 0, -1);
	    		
	    	// Print the list
	    	for (String v: values1) {
	    		System.out.println(v);
	    	}
	    	
	        
	        //--------------------------CONJUNTOS-----------------------------------------
	  
	        client.sadd("students:ggvd", "student1", "student2", "student3");
	        client.srem("students:ggvd", "student3");
	    	System.out.println(client.scard("students:ggvd") + " elements");
	    	Set<String> students = client.smembers("students:ggvd");
	    	
	    	// Print the list
	    	for (String student: students) {
	    		System.out.println(student);
	    	}
	    	
	    	//---------------------------OPERACIONES DE CONJUNTOS----------------------------------------
	    	client.sadd("students:ggvd", "student1", "student2", "student3");
	    	client.sadd("students:bd", "student3", "student4", "student5", "ssss");
	    		
	    	// SUNION, SINTER and SDIFF 
	    	Set<String> totalStudents = client.sunion("students:bd", "students:ggvd");
	    	Set<String> commonStudents = client.sinter("students:bd", "students:ggvd");
	    	Set<String> studentsOnlyInGGVD = client.sdiff("students:ggvd", "students:bd");
	    	
	    	// Print the union
	    	System.out.println("*** Total students:");
	    	for (String s: totalStudents) {
	    		System.out.println(s);
	    	}
	    	
	    	// Print the intersection
	    	System.out.println("*** Common students:");
	    	for (String s: commonStudents) {
	    		System.out.println(s);
	    	}
	    	// Print the difference
	    	System.out.println("*** Students only in GGVD:");
	    	for (String s: studentsOnlyInGGVD) {
	    		System.out.println(s);
	    	}
	    
	    	//-------------------------CONJUNTOS ORDENADOS----------------------------------
	    	
	    	client.zadd("scores:ggvd", 9, "student1");
	    	client.zadd("scores:ggvd", 3, "student2");
	    	client.zadd("scores:ggvd", 8, "student3");
	    		
	    	// ZINCRBY
	    	client.zincrby("scores:ggvd", 1, "student2");
	    		
	    	// ZCOUNT
	    	long numberOfPassStudents = client.zcount("scores:ggvd", 5, 10);
	    		
	    	// ZRANGEBYSCOREWITHSCORES
	    	Set<Tuple> passedStudents = client.zrangeByScoreWithScores("scores:ggvd", 5, 10);
	    		
	    	// Print the results
	    	System.out.println("*** Number of passed students: " + numberOfPassStudents);
	    		
	    	for (Tuple s: passedStudents) {
	    		System.out.println(s.getElement() + " " + s.getScore());
	    	}
	    	
	    	//------------------------------HASHES---------------------------------------
	    	
	   client.hset("user:mtorres", "email", "mtorres@ual.es");
	    	client.hdel("user:mtorres", "email");
	    	System.out.println(client.hget("user:mtorres", "email"));
	    	client.hset("user:mtorres", "name", "Manuel");
	    	client.hset("user:mtorres", "surname", "Torres Gil");
	    	client.hset("user:mtorres", "twitter", "@ualmtorres");
	    	client.hset("user:mtorres", "", "@ualmtorres");
	    		
	    	// HKEYS
	    	Set<String> keys = client.hkeys("user:mtorres");
	    	if (client.hget("user:mtorre", "twitter") == null) {
	    		client.hset("user:mtorre", "twitter", "@ualmtorres");
	    		System.out.println("hola a todos");
			}
	    	// Print the results
	    	for (String c: keys) {
	    		System.out.println(c + ": " + client.hget("user:mtorres", c));
	    	}
	    	/*
	    	//-----------------------------TRANSACCIONES----------------------------------------
	    	/*
	    	Transaction t = client.multi();
	    	t.set("a", "1");
	    	t.set("b", "2");
	    	t.exec();
	    	
	    	// Transaction discarding results
	    	t = client.multi();
	    	t.set("a", "3");
	    	t.set("b", "4");
	    	t.discard();

	    	System.out.println("*** Keys after discarding: ");
	    	System.out.println(client.get("a"));
	    	System.out.println(client.get("b"));
	    	
	        client.close();
	        
	       */
			//Jedis eventPriority = new Jedis("localhost");
			/*eventPriority.hset("test", "A","1");
			eventPriority.expire("test", 60);*/
			//eventPriority.hget("1", "");
			//eventPriority.close();
	       /* String ff= "kk"+"/"+"22";
	        String[] parts = ff.split("/");
	        System.out.println(parts[1]);
			/*eventPriority.del("PROVISIONING");
			eventPriority.del("Dev-1");
			eventPriority.del("Dev-2");
			eventPriority.del("Dev-3");
			eventPriority.del("Dev-4");*/
			//System.out.println(eventPriority.hget("PROVISIONING", ""));
			//System.out.println(eventPriority.get("Dev-3"));
			
			/*if (!obtainTransactionId(eventPriority.hget("PROVISIONING", "")).contains("Dev-2")) {
				System.out.println(obtainTransactionId(eventPriority.hget("PROVISIONING", "")));
				
			} else{System.out.println("Duplicate TransactionId");}*/
			//eventPriority.close();
			/*
		 ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();
			//timer.scheduleAtFixedRate(tarea, 1000,1000, TimeUnit.MILLISECONDS);
			//timer.scheduleWithFixedDelay(tarea, 1000, 1000, TimeUnit.MILLISECONDS);
		    timer.schedule(tarea, 2000, TimeUnit.MILLISECONDS);
		    timer.shutdown();
		} 
		public static void hola_mundo() {
             System.out.println("Hola Mundo");
             }
		
		final static  Runnable tarea = new Runnable() {
			  public void run() {
			    hola_mundo();
			  
			  }
			};
			
	    
	        Date fecha = new Date();

	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(fecha); //tuFechaBase es un Date;
	        calendar.add(Calendar.MINUTE, 4); //minutosASumar es int.
	        Date fechaSalida = calendar.getTime(); //Y ya tienes la fecha sumada.
	        DateFormat fechaHora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String fechaFinal = fechaHora.format(fecha);
	        client.set("mykey", "pass"+"1"+"/"+fechaFinal);
	        System.out.println(client.get("mykey"));
	      
	        String[] parts = client.get("mykey").split("/");
	        String part1 = parts[0]; 
	        String part2 = parts[1]; 
	       
	        System.out.println(part2);
	        
			try {
				Date convertido = fechaHora.parse(part2);
				System.out.println(convertido);
			} catch (ParseException e) {
				
				e.printStackTrace();
			}
			
	       if(part1.equals("pass1")) {
	        	System.out.println(client.get("mykey"));
	        }
	        else {
	        System.out.println("ERROR");
	        }
	        

	 }
public static Date ParseFecha(String fecha)
{
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
    Date fechaDate = null;
    try {
        fechaDate = formato.parse(fecha);
    } 
    catch (ParseException ex) 
    {
        System.out.println(ex);
    }
    return fechaDate;

	 }
	 private static String obtainTransactionId(String value) {

			String[] parts = value.split("/");
			return parts[0];
		}
	 */
		 
		 List<String> subReporList = new ArrayList<String>();
		 
		 subReporList.add(0, "1");
		 subReporList.add(1, "2");
		 subReporList.add(2, "3");
		 subReporList.add(3, "4");
		 subReporList.add(4, "5");
		 subReporList.add(5, "6");
		 subReporList.add(6, "7");
		 subReporList.add(7, "8");
		 subReporList.add(8, "9");
		 subReporList.add(9, "10");
		 subReporList.add(10, "11");
		 subReporList.add(11, "12");
		 subReporList.add(12, "13");
		 subReporList.add(13, "14");
		 subReporList.add(14, "15");
		 subReporList.add(15, "16");
		 subReporList.add(16, "17");
		 subReporList.add(17, "18");
		 subReporList.add(18, "19");
		 subReporList.add(19, "20");
		 subReporList.add(20, "21");
		 subReporList.add(21, "22");
		 subReporList.add(22, "23");
		 
		 int n = 4;
		 int sizeReport =  (int) Math.ceil(subReporList.size()/ Double.valueOf(n));
		 System.out.println(sizeReport);
		 for(int i = 1; i <= sizeReport; i++ ) {
				
			 if (i == sizeReport) {
				 List<String> subReporList1 = new ArrayList<String>();
					subReporList1 =  subReporList.subList((i*4)-4, (subReporList.size()));	
					System.out.println("::::"+subReporList1.size());
					for(int a = 0; a < subReporList1.size(); a++) {
						 System.out.println(subReporList1.get(a));
					 }
			 }else {
				List<String> subReporList1 = new ArrayList<String>();
				subReporList1 =  subReporList.subList((i*4)-4, (i*4));	
				System.out.println("::::"+subReporList1.size());
				for(int a = 0; a < subReporList1.size(); a++) {
					 System.out.println(subReporList1.get(a));
				 }
			 }
				
			}
		 
		/* for(int i = 1; i < subReporList.size(); i++) {
			 System.out.println(subReporList.get(i));
		 }*/
		
		 
  }
}
