package com.smartbank.query;

public class SqlQuery {
	
	//Module 2 :
	public static String sqlQuery1 = "insert into customer(name,dob,mobile_num,email,address,aadhaar_num,pan_num,pin) values(?,to_date(?,'yyyy-mm-dd'),?,?,?,?,?,?)";
	public static String sqlQuery2 = "select customer_id from customer where mobile_num=?";
	public static String sqlQuery3 = "insert into account(customer_id,balance) values(?,?)";
	public static String sqlQuery4 = "select account_no from account where customer_id=?";
	// Module 3 :
	public static String sqlQuery5 = "select c.name from customer c, account a where c.customer_id=a.customer_id and a.account_no=? and c.pin=?";
	// Module 5 :
	public static String sqlQuery6 = "select balance from account where account_no=?";
	public static String sqlQuery7 = "update account set balance=balance+? where account_no=?";
	public static String sqlQuery8 = "insert into transaction (account_no, type, amount) values (?,?,?)";
	// Module 6 :
	public static String sqlQuery9 = "update account set balance=balance-? where account_no=?";
	// Module 7 : 
	public static String sqlQuery10 = "select account_no from account where account_no=?";
}