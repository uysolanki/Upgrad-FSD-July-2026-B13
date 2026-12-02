package day64;

import java.sql.Connection;
import java.sql.Statement;

import day61.MySQLDBConnectionUpgradB13;

public class BatchAppDriver2 {

	public static void main(String[] args) {
		Runnable thread1=()->{
			try(Connection connection = MySQLDBConnectionUpgradB13.getDBConnection();
					Statement st=connection.createStatement();	
					)
				{
				String query1="insert into emp4(ename,salary) values('ChrisBatch1',1200.0)";
				String query2="insert into emp4(ename,salary) values('DavidBatch1',1100.0)";
				String query3="insert into emp4(ename,salary) values('ElcidBatch1',850.0)";
				String query4="insert into emp4(ename,salary) values('FrankBatch1',1000.0)";
				String query5="insert into emp4(ename,salary) values('GeorgeBatch1',900.0)";

				st.addBatch(query1);
				st.addBatch(query2);
				st.addBatch(query3);
				st.addBatch(query4);
				st.addBatch(query5);
				
				int rows[]=st.executeBatch();			
														
				if(rows.length>0)
				System.out.println(rows.length +" records Inserted");
				
				}
				catch(Exception e1)
				{
					e1.printStackTrace();
				}
				
			};
		
		Runnable thread2=()->{
			try(Connection connection = MySQLDBConnectionUpgradB13.getDBConnection();
					Statement st=connection.createStatement();	
					)
				{
				String query1="insert into emp4(ename,salary) values('ChrisBatch2',1200.0)";
				String query2="insert into emp4(ename,salary) values('DavidBatch2',1100.0)";
				String query3="insert into emp4(ename,salary) values('ElcidBatch2',850.0)";
				String query4="insert into emp4(ename,salary) values('FrankBatch2',1000.0)";
				String query5="insert into emp4(ename,salary) values('GeorgeBatch2',900.0)";

				st.addBatch(query1);
				st.addBatch(query2);
				st.addBatch(query3);
				st.addBatch(query4);
				st.addBatch(query5);
				
				int rows[]=st.executeBatch();			
														
				if(rows.length>0)
				System.out.println(rows.length +" records Inserted");
				
				}
				catch(Exception e1)
				{
					e1.printStackTrace();
				}
				
			};
		
		Thread tx=null;
		
		tx=new Thread(thread1);
		tx.start();
		tx=new Thread(thread2);
		tx.start();
		

	}

}
