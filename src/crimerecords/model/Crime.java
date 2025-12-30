package crimerecords.model;

import java.util.*;
import crimerecords.db.CrimeDao;
import java.sql.*;

public class Crime {
	
	Scanner sc = new Scanner(System.in);
	
	// --- REGISTER NEW CRIME ---
	public void Register() throws SQLException {
		
		System.out.println("\n   📝 REGISTER NEW CRIME CASE");
		System.out.println("   -------------------------");
		
		System.out.print("   👉 Enter Crime Type (e.g., Theft, Homicide): ");
		String crimetype = sc.nextLine();
		
		System.out.print("   👉 Enter Description: ");
		String cridesc = sc.nextLine();
		
		System.out.print("   👉 Enter Location: ");
		String location = sc.nextLine();
		
		System.out.print("   👉 Enter Status [Open/Closed/Pending]: ");
		String status = sc.nextLine();
		
		// Validate and Insert into Database
		CrimeDao c2 = new CrimeDao();
		int caseid = c2.Registerdao(crimetype, cridesc, location, status);
		
		if(caseid != -1) {
			System.out.println("\n   ╔═════════════════════════════════════╗");
			System.out.println("   ║    ✅ CRIME REGISTERED SUCCESSFUL   ║");
			System.out.println("   ║    📄 Generated Case ID: " + caseid + "      ║");
			System.out.println("   ╚═════════════════════════════════════╝");
			
			System.out.println("\n   ❓ Do you want to add Criminal, Officer, Suspect & Victim details now? [Y/N]");
			System.out.print("   👉 Enter Choice: ");
			String option = sc.nextLine();
			
			if(option.equalsIgnoreCase("Y")) {
				
				// 1. Registering Criminal Details
				System.out.println("\n   ⇩ INITIALIZING CRIMINAL REGISTRATION...");
				criminal c1 = new criminal();
				c1.criminal_details(caseid);
				
				// 2. Registering Officer Details
				System.out.println("\n   ⇩ INITIALIZING OFFICER ASSIGNMENT...");
				Officer o1 = new Officer();
				o1.offReg(caseid);
				
				// 3. Suspect Details
				System.out.println("\n   ⇩ INITIALIZING SUSPECT REGISTRATION...");
				Suspect sus = new Suspect();
				sus.SusReg(caseid);
				
				// 4. Victim Details
				System.out.println("\n   ⇩ INITIALIZING VICTIM REGISTRATION...");
				victim v1 = new victim();
				v1.vit_reg(caseid);
				
				System.out.println("\n   ✅ ALL ASSOCIATED DETAILS SAVED.");
				
			} else {
				System.out.println("\n   ✅ Case saved. Returning to Main Menu.");
			}
		} else {
			System.out.println("   ❌ Error: Case Registration Failed.");
		}
	}
	
	// --- VIEW ALL RECORDS ---
	public void AllRecord() throws SQLException {
		// The DAO handles the printing, we just add a header here
		System.out.println("\n   📂 LOADING ALL CASE RECORDS...");
		CrimeDao c1 = new CrimeDao();
		c1.AllRecords();
	}
}