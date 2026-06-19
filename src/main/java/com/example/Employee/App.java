package com.example.Employee;


import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	while(true) {
			System.out.println("1.insert");
			System.out.println("2.Display");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Exit");
			
			int ch= sc.nextInt();
			Session session = HibernateUtil.getSessionFactory().openSession();
		    Transaction tx = session.beginTransaction();
			switch(ch) {
			
				case 1 : Employee e = new Employee();
						System.out.println("Enter the employee Id");
						 e.setEmployeeId(sc.nextInt());
						 sc.nextLine();
						 System.out.println("Enter the employee name");
						 e.setEmployeeName(sc.nextLine());
						 sc.nextLine();
						 System.out.println("Enter the department");
						 e.setDepartment(sc.nextLine());
						 sc.nextLine();
						 System.out.println("Enter the Salary");
						 e.setSalary(sc.nextDouble());
						 sc.nextLine();
						 System.out.println("Enter the Join Date");
						 e.setDate(sc.nextLine());
						 sc.nextLine();
						 session.persist(e);
		                 tx.commit();
		
		                 System.out.println("Inserted Successfully");
						 break;
				case 2 : System.out.println("------Employee Table -----");
						 List<Employee> emp = session.createQuery("from Employee", Employee.class).list();
						 for(Employee em : emp)
		                 {
		                     System.out.println(
		                             em.getEmployeeId() + " " +
		                             em.getEmployeeName() + " " +
		                             em.getDepartment() + " " +
		                             em.getSalary() + " " +
		                             em.getDate());
		                 }
		
		                 tx.commit();
		                 break;
				case 3 : System.out.print("Enter Employee Id : ");
		        		 int eid = sc.nextInt();
		
		        		 Employee em = session.get(Employee.class, eid);
		
					        if(em != null)
					        {
					            sc.nextLine();
					
					            System.out.println("Enter the employee name");
								 em.setEmployeeName(sc.nextLine());
								 sc.nextLine();
								 System.out.println("Enter the department");
								 em.setDepartment(sc.nextLine());
								 sc.nextLine();
								 System.out.println("Enter the Salary");
								 em.setSalary(sc.nextDouble());
								 sc.nextLine();
								 System.out.println("Enter the Join Date");
								 em.setDate(sc.nextLine());
					
					            session.merge(em);
					
					            System.out.println("Updated Successfully");
					        }
		
					      tx.commit();
		                  break;
				case 4 : System.out.print("Enter Employee Id : ");
		        		 int did = sc.nextInt();
		
		        		 Employee dp = session.get(Employee.class, did);
		
		        		 if(dp != null)
		        		 {
		        			 session.remove(dp);
		        			 System.out.println("Deleted Successfully");
		        		 }
		
		        		 tx.commit();
		        		 break;
				case 5:
		            	session.close();
		            	sc.close();
		            	System.exit(0);
			}
		    session.close();

    	}
    }
}
