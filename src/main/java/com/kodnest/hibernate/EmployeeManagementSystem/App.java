package com.kodnest.hibernate.EmployeeManagementSystem;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
	 private static Scanner scan = new Scanner(System.in);
	private static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	private static Session session = null;
	private static Transaction transaction = null;
    
	public static void main( String[] args )
    {
        System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
        while(true) {
        	System.out.println("Press 1->READ EMPLOYEE");
        	System.out.println("Press 2->ADD EMPLOYEE");
        	System.out.println("Press 3->DELETE EMPLOYEE");
        	System.out.println("Press 4->UPDATE EMPLOYEE DETAILS");
        	System.out.println("Press any other number to stop");
        	int choice = scan.nextInt();
        	switch(choice) {
        	case 1:readEmployee();
        	break;
        	case 2:addEmployee();
        	break;
        	case 3:deleteEmployee();
        	break;
        	case 4:updateEmployee();
        	break;
        	default:
        		System.out.println("THANK YOU FOR USING EMS");
        		return;
        	}
        }
    
    }
	public static void readEmployee() {
		// TODO Auto-generated method stub
		session = factory.openSession();
		transaction = session.beginTransaction();
		System.out.println("Enter employee Id to get the details of the employee: ");
		int id = scan.nextInt();
		Employee obj = session.get(Employee.class, id);
		if(obj!=null) {
			System.out.println("Here are employee details of Id : " + id);
			System.out.println("Employee Id : " + obj.getId());
			System.out.println("Employee Name : " + obj.getName());
			System.out.println("Employee Salary : " + obj.getSalary());
			System.out.println("Employee Phone : " + obj.getPhone());
			System.out.println("Employee Email : " + obj.getEmail());
			System.out.println("Employee Type : " + obj.getType());
		}
		else {
			System.out.println("Employee with Id " + id + " Not found.");
		}
		transaction.commit();
		session.close();
		
	}
	public static void addEmployee() {
		// TODO Auto-generated method stub
		System.out.println("Enter employee name,salary,phone,email,type to add into employee details : ");
		String name = scan.next();
		int salary = scan.nextInt();
		int phone = scan.nextInt();
		String email = scan.next();
		String type = scan.next();
		
		Employee emp = new Employee();
		emp.setName(name);
		emp.setSalary(salary);
		emp.setPhone(phone);
		emp.setEmail(email);
		emp.setType(type);
		
		session = factory.openSession();
		transaction = session.beginTransaction();
		session.persist(emp);
		transaction.commit();
		System.out.println("Employee details added successfully...");
		session.close();
		
	}
	public static void deleteEmployee() {
		// TODO Auto-generated method stub
		session = factory.openSession();
		transaction = session.beginTransaction();
		System.out.println("Enter the employee Id to be deleted: ");
		int id = scan.nextInt();
		Employee obj = session.get(Employee.class, id);
		if(obj!=null) {
			session.remove(obj);
		}
		else {
			System.out.println("Employee with Id " + id + " Not found.");
		}
		transaction.commit();
		session.close();
		System.out.println("Employee with Id " + id + " deleted successfully..");
		
	}
	public static void updateEmployee() {
		// TODO Auto-generated method stub
		System.out.println("Enter the id to update employee details..");
		int id=scan.nextInt();
		session = factory.openSession();
		transaction = session.beginTransaction();
		Employee obj = session.get(Employee.class, id);
		if(obj!=null) {
			System.out.println("Choose to update the details");
			System.out.println("1->Name | 2->Salary | 3->phone | 4->Email | 5->Type");
			int choose=scan.nextInt();
			switch(choose) {
			case 1:System.out.println("Enter new name: ");
			String name =scan.next();
			obj.setName(name);
			break;
			case 2:System.out.println("Enter new Salary: ");
			int salary =scan.nextInt();
			obj.setSalary(salary);
			break;
			case 3:System.out.println("Enter new phone number: ");
			int phone =scan.nextInt();
			obj.setPhone(phone);
			break;
			case 4:System.out.println("Enter new email: ");
			String email =scan.next();
			obj.setEmail(email);
			break;
			case 5:System.out.println("Enter new Type: ");
			String type =scan.next();
			obj.setType(type);
			break;
			default:
				System.out.println("Enter new Salary: ");
				int salary1 =scan.nextInt();
				obj.setSalary(salary1);
				break;
			}
			session.update(obj);
			transaction.commit();
			session.close();
		}
		else {
			System.out.println("Employee with Id " + id + " Not found.");
		}
		
	}
}
