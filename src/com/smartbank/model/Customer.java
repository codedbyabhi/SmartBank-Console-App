package com.smartbank.model;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.smartbank.connection.DBConnection;
import com.smartbank.query.SqlQuery;

public class Customer {

	private String name;
	private String dob;
	private String mobileNum;
	private String email;
	private String address;
	private String aadhaarNum;
	private String panNum;
	private double initialDeposit;
	private String pin;

	public void register(Scanner sc) {
		System.out.println("Enter Name : ");
		String name = sc.nextLine();

		System.out.println("Enter Date of Birth (YYYY-MM-DD) : ");
		String dob = sc.nextLine();

		System.out.println("Enter Mobile Number : ");
		System.out.println("Mobile must be 10 digits");
		String mobileNum = sc.nextLine();

		System.out.println("Enter Email Id : ");
		String email = sc.nextLine();

		System.out.println("Enter Address : ");
		String address = sc.nextLine();

		System.out.println("Enter Aadhaar Number : ");
		System.out.println("Aadhaar must be 12 digits");
		String aadhar = sc.nextLine();

		System.out.println("Enter PAN Number : ");
		System.out.println("PAN must be 10 characters");
		String pan = sc.nextLine();

		System.out.println("Enter Initial Deposit : ");
		double Deposit = Double.parseDouble(sc.nextLine());

		System.out.println("Set 4-digit PIN : ");
		System.out.println("PIN must be 4 digits");
		String pin = sc.nextLine();

		if (mobileNum.length() != 10) {
			return;
		}
		if (aadhar.length() != 12) {
			return;
		}
		if (pan.length() != 10) {
			return;
		}
		if (pin.length() != 4) {
			return;
		}
		if (Deposit < 0) {
			System.out.println("Deposit cannot be negative");
			return;
		}

		try {
			Connection con = new DBConnection().getCon();
			con.setAutoCommit(false);

			PreparedStatement pst1 = con.prepareStatement(SqlQuery.sqlQuery1);
			pst1.setString(1, name);
			pst1.setString(2, dob);
			pst1.setString(3, mobileNum);
			pst1.setString(4, email);
			pst1.setString(5, address);
			pst1.setString(6, aadhar);
			pst1.setString(7, pan);
			pst1.setString(8, pin);

			pst1.executeUpdate();

			PreparedStatement pst2 = con.prepareStatement(SqlQuery.sqlQuery2);
			pst2.setString(1, mobileNum);
			ResultSet rs1 = pst2.executeQuery();
			rs1.next();
			String custId = rs1.getString(1);

			PreparedStatement pst3 = con.prepareStatement(SqlQuery.sqlQuery3);
			pst3.setString(1, custId);
			pst3.setDouble(2, Deposit);
			pst3.executeUpdate();

			PreparedStatement pst4 = con.prepareStatement(SqlQuery.sqlQuery4);
			pst4.setString(1, custId);
			ResultSet rs2 = pst4.executeQuery();
			rs2.next();
			String accNo = rs2.getString(1);

			con.commit();

			System.out.println("Registration Successful");
			System.out.println("Customer ID : " + custId);
			System.out.println("Account No : " + accNo);

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void login(Scanner sc) {
		System.out.println("Enter Account Number : ");
		String accNo = sc.nextLine();

		System.out.println("Enter PIN : ");
		String pin = sc.nextLine();

		try {
			Connection con = new DBConnection().getCon();
			PreparedStatement pst5 = con.prepareStatement(SqlQuery.sqlQuery5);

			pst5.setString(1, accNo);
			pst5.setString(2, pin);

			ResultSet rs3 = pst5.executeQuery();

			if (rs3.next()) {
				System.out.println("Login Successful");
				System.out.println("Welcome " + rs3.getString(1));
				System.out.println("Dashboard coming soon");
			} else {
				System.out.println("Invalid Creadentials");
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void dashboard(Scanner sc, String accNo, String name) {
		while (true) {
			System.out.println("\n===== Customer Dashboard =====");
			System.out.println("Welcome " + name + "(" + accNo + ")");
			System.out.println(
					"1. Check Account Balance\n2. Deposit Money\n3. Withdraw Money\n4. Transfer Money\n5. Mini Statement\n6. Change PIN\n7. Update Profile\n8. Close Account\n9. Logout");

			System.out.println("Enter Choice : ");
			int ch = Integer.parseInt(sc.nextLine());

			switch (ch) {

			case 1 -> {
				checkBalance(accNo);
				break;
			}
			case 2 -> {
				deposit(sc, accNo);
				break;
			}
			case 3 -> {
				deposit(sc, accNo);
				break;
			}
			case 4 -> {
				transfer(sc, accNo);
				break;
			}
			case 5 -> {
				System.out.println("Mini Statement (Module 8) coming soon");
				break;
			}
			case 6 -> {
				System.out.println("Change PIN (Module 9) coming soon");
				break;
			}
			case 7 -> {
				System.out.println("Update Profile coming soon");
				break;
			}
			case 8 -> {
				System.out.println("Close Account coming soon");
				break;
			}
			case 9 -> {
				System.out.println("Logged out successfully");
				return;
			}
			default -> {
				System.out.println("Invalid choice");
			}
			}
		}
	}

	public void checkBalance(String accNo) {
		try {
			Connection con = new DBConnection().getCon();
			PreparedStatement pst6 = con.prepareStatement(SqlQuery.sqlQuery6);
			pst6.setString(1, accNo);
			ResultSet rs4 = pst6.executeQuery();

			if (rs4.next()) {
				System.out.println("Current Balance : " + rs4.getDouble(1));
			} else {
				System.out.println("Account not found!!!");
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deposit(Scanner sc, String accNo) {
		System.out.println("Enter Deposit Amount : ");
		double amount = Double.parseDouble(sc.nextLine());

		if (amount <= 0) {
			System.out.println("Amount must greater than 0");
			return;
		}
		try {
			Connection con = new DBConnection().getCon();
			con.setAutoCommit(false);
			try {
				PreparedStatement pst7 = con.prepareStatement(SqlQuery.sqlQuery7);
				pst7.setDouble(1, amount);
				pst7.setString(2, accNo);
				pst7.executeUpdate();

				PreparedStatement pst8 = con.prepareStatement(SqlQuery.sqlQuery8);
				pst8.setString(1, accNo);
				pst8.setString(2, "DEPOSIT");
				pst8.setDouble(3, amount);
				pst8.executeUpdate();

				con.close();
				System.out.println("Deposit Successful");
			} catch (Exception e) {
				con.rollback();
				System.out.println("Deposit Failed");
				e.printStackTrace();
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void withdraw(Scanner sc, String accNo) {

		System.out.println("Enter withdraw Amount : ");
		double amount = Double.parseDouble(sc.nextLine());

		if (amount <= 0) {
			System.out.println("Amount must be greater than 0");
			return;
		}
		try {
			Connection con = new DBConnection().getCon();
			con.setAutoCommit(false);
			try {
				PreparedStatement pst6 = con.prepareStatement(SqlQuery.sqlQuery6);
				pst6.setString(1, accNo);
				ResultSet rs5 = pst6.executeQuery();
				rs5.next();
				double balance = rs5.getDouble(1);

				if (amount > balance) {
					System.out.println("Insufficient Balance");
				} else {
					PreparedStatement pst9 = con.prepareStatement(SqlQuery.sqlQuery9);
					pst9.setDouble(1, amount);
					pst9.setString(2, accNo);
					pst9.executeUpdate();

					PreparedStatement pst8 = con.prepareStatement(SqlQuery.sqlQuery8);
					pst8.setString(1, accNo);
					pst8.setString(2, "WITHDRAW");
					pst8.setDouble(3, amount);
					pst8.executeUpdate();

					con.commit();
					System.out.println("Withdraw Successful");
				}
			} catch (Exception e) {
				con.rollback();
				System.out.println("Withdraw Failed");
				e.printStackTrace();
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void transfer(Scanner sc, String accNo) {
		System.out.println("Enter Receiver Account Number : ");
		String toAcc = sc.nextLine();

		System.out.println("Enter Transfer Amount : ");
		Double amount = Double.parseDouble(sc.nextLine());

		if (amount <= 0) {
			System.out.println("Amount must be greater than 0");
			return;
		}

		if (toAcc.equals(accNo)) {
			System.out.println("Cannot transfer to same account");
			return;
		}

		try {
			Connection con = new DBConnection().getCon();
			con.setAutoCommit(false);
			try {
				PreparedStatement pst10 = con.prepareStatement(SqlQuery.sqlQuery10);
				pst10.setString(1, toAcc);
				ResultSet rs6 = pst10.executeQuery();

				if (!rs6.next()) {
					System.out.println("Receiver account not Found");
				} else {
					PreparedStatement pst6 = con.prepareStatement(SqlQuery.sqlQuery6);
					pst6.setString(1, accNo);
					ResultSet rs7 = pst6.executeQuery();
					rs7.next();

					double balance = rs7.getDouble(1);

					if (amount > balance) {
						System.out.println("Insufficient Balance");
					} else {
						PreparedStatement pst9 = con.prepareStatement(SqlQuery.sqlQuery9);
						pst9.setDouble(1, amount);
						pst9.setString(2, accNo);
						pst9.executeUpdate();

						PreparedStatement pst7 = con.prepareStatement(SqlQuery.sqlQuery7);
						pst7.setDouble(1, amount);
						pst7.setString(2, toAcc);
						pst7.executeUpdate();

						PreparedStatement pst8 = con.prepareStatement(SqlQuery.sqlQuery8);
						pst8.setString(1, accNo);
						pst8.setString(2, "TRANSFER_OUT");
						pst8.setDouble(3, amount);
						pst8.executeUpdate();

						PreparedStatement pst8b = con.prepareStatement(SqlQuery.sqlQuery8);
						pst8.setString(1, toAcc);
						pst8.setString(2, "TRANSFER_IN");
						pst8.setDouble(3, amount);
						pst8.executeUpdate();

						con.commit();
						System.out.println("Transfer Successful");

					}
				}
			}
			catch (Exception e) {
				con.rollback();
				System.out.println("Transfer Failed");
				e.printStackTrace();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}