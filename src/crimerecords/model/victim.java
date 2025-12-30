package crimerecords.model;

import java.sql.SQLException;
import java.util.*;

import crimerecords.db.suspectDao;
import crimerecords.db.victimDao;
import crimerecords.main.InputHelper;

public class victim {
    
    Scanner sc = new Scanner(System.in);
    
    // --- REGISTER VICTIM ---
    public void vit_reg(int caseid) throws SQLException {
        
        System.out.println("\n   📝 REGISTER VICTIM DETAILS");
        System.out.println("   -------------------------");
        
        System.out.print("   👉 Enter Victim Name: ");
        String name = sc.nextLine();
        
        System.out.print("   👉 Enter Victim Age: ");
        int age = InputHelper.readInt(sc);
        sc.nextLine(); // Clear buffer
        
        System.out.print("   👉 Enter Gender: ");
        String gender = sc.nextLine();
        
        System.out.print("   👉 Enter Contact Number: ");
        String num = sc.nextLine();
        
        System.out.print("   👉 Enter Address: ");
        String address = sc.nextLine();
        
        victimDao vdao = new victimDao();
        
        if(vdao.vic_Dao(name, age, gender, num, address, caseid)) {
            System.out.println("   -------------------------------------");
            System.out.println("   ✅ Victim Details Registered Successfully");
            System.out.println("   -------------------------------------");
        } else {
            System.out.println("   ❌ Registration Failed.");
        }
    }
    
    // --- UPDATE VICTIM ---
    public void UpdateVictim(int caseid) throws SQLException {
        
        victimDao v1 = new victimDao();
        
        System.out.println("\n   🔄 UPDATE VICTIM MENU");
        System.out.println("   -------------------------");
        System.out.println("   1. Update ALL Details");
        System.out.println("   2. Update Specific Detail");
        
        System.out.print("\n   👉 Enter Option: ");
        int option = InputHelper.readInt(sc);
        sc.nextLine(); // Clear buffer
        
        // OPTION 1: FULL UPDATE
        if(option == 1) {
            
            System.out.println("\n   --- ENTER NEW DETAILS ---");
            System.out.print("   👉 Enter New Name: ");
            String name = sc.nextLine();
            
            System.out.print("   👉 Enter New Age: ");
            int age = InputHelper.readInt(sc);
            sc.nextLine(); 
            
            System.out.print("   👉 Enter New Gender: ");
            String gender = sc.nextLine();
            
            System.out.print("   👉 Enter New Contact: ");
            String num = sc.nextLine();
            
            System.out.print("   👉 Enter New Address: ");
            String address = sc.nextLine();
            
            // Note: Ensure 'Updatefull' exists in your DAO
            if(v1.Updatefull(name, age, gender, num, address, caseid)) {
                System.out.println("   ✅ Victim Updated Successfully");
            } else {
                System.out.println("   ❌ Update Failed");
            }
        }
        
        // OPTION 2: SPECIFIC UPDATE
        else if(option == 2) {
            
            System.out.println("\n   --- SELECT FIELD TO UPDATE ---");
            System.out.println("   1. Name");
            System.out.println("   2. Age");
            System.out.println("   3. Gender");
            System.out.println("   4. Contact Number");
            System.out.println("   5. Address");
            
            System.out.print("\n   👉 Enter Choice: ");
            int choice = InputHelper.readInt(sc);
            sc.nextLine(); // Clear buffer
            
            switch(choice) {
            
            case 1: // Name
                System.out.print("   👉 Enter New Name: ");
                String name = sc.nextLine();
                if(v1.Updatename(caseid, name)) 
                    System.out.println("   ✅ Name Updated");
                else 
                    System.out.println("   ❌ Update Failed");
                break;
                
            case 2: // Age
                System.out.print("   👉 Enter New Age: ");
                int age = InputHelper.readInt(sc);
                if(v1.UpdateAge(caseid, age)) 
                    System.out.println("   ✅ Age Updated");
                else 
                    System.out.println("   ❌ Update Failed");
                break;
            
            case 3: // Gender
                System.out.print("   👉 Enter New Gender (Male/Female): ");
                String gender = sc.nextLine().toLowerCase();
                
                if(gender.equals("male")|| gender.equals("female")) {
                    if(v1.UpdateGender(caseid, gender)) 
                        System.out.println("   ✅ Gender Updated");
                    else 
                        System.out.println("   ❌ Update Failed");
                } else {
                    System.out.println("   ⚠️ Invalid Gender Input");
                }
                break;
                
            case 4: // Phone
                System.out.print("   👉 Enter New Contact Number: ");
                String num = sc.nextLine();
                if(v1.UpdateNum(caseid, num)) 
                    System.out.println("   ✅ Number Updated");
                else 
                    System.out.println("   ❌ Update Failed");
                break;
                
            case 5: // Address
                System.out.print("   👉 Enter New Address: ");
                String add = sc.nextLine();
                if(v1.UpdateAddress(caseid, add)) 
                    System.out.println("   ✅ Address Updated");
                else 
                    System.out.println("   ❌ Update Failed");
                break;
                
            default:
                System.out.println("   ⚠️ Invalid Choice");
            }
        }
    }
    
    
    
    // Searching the Victim Records
    public void  searchVictim(int caseid) throws SQLException {
    	
    	victimDao v1=new victimDao();
    	v1.searchVictim(caseid);
    }
    
    
    
    
  //------------------DELETE THE RECORD-------------------
	
  	public void deleteVictim(int caseid) throws SQLException {
  		
  		System.out.println("   ⚠️ WARNING: This will delete all Victim for Case " + caseid);
  	    System.out.print("   ❓ Are you sure? (Type 'YES' to confirm): ");
  	    
  	    String confirm=sc.nextLine().toUpperCase();
  	    
  	    if(confirm.equals("YES")) {
  	    	victimDao dao=new victimDao();
  	    	boolean sucess=dao.deleteSuspect(caseid);
  	    	
  	    	if(sucess) {
  	    		System.out.println("   ✅ Victim Record Deleted Successfully.");
  	    	}
  	    	else {
  	    		System.out.println("   ❌ No Victim Record found for Case ID: " + caseid);
  	    	}
  	    }
  	    else {
  	    	System.out.println("   ❌ Deletion Cancelled.");
  	    }
  	}
}