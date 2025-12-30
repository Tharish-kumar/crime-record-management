package crimerecords.main;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

import crimerecords.db.CrimeDao;
import crimerecords.model.Crime;
import crimerecords.model.Officer;
import crimerecords.model.Suspect;
import crimerecords.model.criminal;
import crimerecords.model.victim;

public class Main {

    public static void main(String[] args) throws SQLException, IOException {
        
        Scanner sc = new Scanner(System.in);
        
        // --- WELCOME BANNER ---
        System.out.println("\n\n");
        System.out.println("=================================================");
        System.out.println("      👮 CRIME RECORD MANAGEMENT SYSTEM 📂      ");
        System.out.println("=================================================");
        System.out.println("        Authorized Personnel Only - v1.0         ");
        System.out.println("=================================================");
        
        // --- LOGIN MENU ---
        System.out.println("\n🔐 SYSTEM ACCESS:");
        System.out.println("   1. Login to Database");
        System.out.println("   2. Exit System");
        System.out.print("\n👉 Enter Choice: ");
        int option = InputHelper.readInt(sc);
        
        if(option == 1) {
            LoginForm l1 = new LoginForm();
            boolean isLoggedIn = l1.credtinals(); 

            if (isLoggedIn) {
                System.out.println("\n╔══════════════════════════════════════╗");
                System.out.println("║      ✅  ACCESS GRANTED - WELCOME    ║");
                System.out.println("╚══════════════════════════════════════╝");
                
                int choice = 0;
                
                // Changed loop to 5 options so 4 is valid and 5 is exit
                while(choice != 7) {
                    
                	System.out.println("\n\n");
                    System.out.println("=========================================");
                    System.out.println("          🚔  MAIN DASHBOARD  🚔         ");
                    System.out.println("=========================================");
                    System.out.println("  1️⃣  Register New Case / Add Details");
                    System.out.println("  2️⃣  Update Existing Records");
                    System.out.println("  3️⃣  View All Crime Records");
                    System.out.println("  4️⃣  Search Specific Record 🔍"); 
                    System.out.println("  5️⃣  Delete Case Record 🗑️");
                    System.out.println("  6️⃣  Generate Case Report 📄");  
                    System.out.println("  7️⃣  Log Out & Exit 🚪");         
                    System.out.println("=========================================");
                    System.out.print("👉 Select Option: ");
                    choice = InputHelper.readInt(sc);
                    
                    switch(choice) {
                    
                    // --- CASE 1: REGISTRATION ---
                    case 1: 
                        System.out.println("\n   📝 REGISTRATION MENU");
                        System.out.println("   -------------------------");
                        System.out.println("   1. New Case (Full Entry)");
                        System.out.println("   2. Add Criminal Details");
                        System.out.println("   3. Add Officer Details");
                        System.out.println("   4. Add Suspect Details");
                        System.out.println("   5. Add Victim Details");
                        
                        System.out.print("\n   👉 Enter Choice: ");
                        int reg_choice = InputHelper.readInt(sc);
                        
                        System.out.println("   -------------------------");

                        if(reg_choice == 1) {
                            Crime c1 = new Crime();
                            c1.Register();  
                        }
                        else if(reg_choice >= 2 && reg_choice <= 5) {
                            System.out.print("   📂 Enter Case ID: ");
                            int caseid = InputHelper.readInt(sc);
                            
                            if(reg_choice == 2) {
                                criminal c2 = new criminal();
                                c2.criminal_details(caseid);
                            }
                            else if(reg_choice == 3) {
                                Officer o1 = new Officer();
                                o1.offReg(caseid);
                            }
                            else if(reg_choice == 4) {
                                Suspect s1 = new Suspect();
                                s1.SusReg(caseid);
                            }
                            else if(reg_choice == 5) {
                                victim v1 = new victim();
                                v1.vit_reg(caseid);
                            }
                        }
                        else {
                            System.out.println("   ⚠️ Invalid Option.");
                        }
                        break;
                        
                    // --- CASE 2: UPDATING ---
                    case 2:
                        System.out.println("\n   🔄 UPDATE RECORDS MENU");
                        System.out.println("   -------------------------");
                        System.out.println("   1. Update Criminal Info");
                        System.out.println("   2. Update Officer Info");
                        System.out.println("   3. Update Suspect Info");
                        System.out.println("   4. Update Victim Info");
                        
                        System.out.print("\n   👉 Select Category: ");
                        int uchoice = sc.nextInt();
                        
                        System.out.print("   📂 Enter Case ID to Update: ");
                        int caseid = InputHelper.readInt(sc);
                        System.out.println("   -------------------------");
                        
                        switch(uchoice) {
                        case 1:
                            criminal uc = new criminal();
                            uc.updateCriminal(caseid);
                            break;
                        case 2:
                            Officer o1 = new Officer();
                            o1.updateofficer(caseid);
                            break;
                        case 3:
                            Suspect s1 = new Suspect();
                            s1.Updatesuspect(caseid);
                            break;
                        case 4:
                            victim v1 = new victim();
                            v1.UpdateVictim(caseid);
                            break;
                        default:
                            System.out.println("   ⚠️ Invalid Choice.");
                        }
                        break;
                        
                    // --- CASE 3: VIEW ALL ---------------------------------------------
                    case 3:
                        System.out.println("\n");
                        System.out.println("=========================================");
                        System.out.println("       📂 CRIME DATABASE ARCHIVE         ");
                        System.out.println("=========================================");
                        Crime c1 = new Crime();
                        c1.AllRecord();
                        // Pause to let user read
                        System.out.println("\n[Press Enter to return to Menu]");
                        sc.nextLine(); 
                        sc.nextLine(); 
                        break;
                        
                       
                     // Searching The data  -------------------------
                    case 4:
                        System.out.println("\n   🔍 SEARCH DATABASE");
                        System.out.println("   -------------------------");
                        System.out.println("   1. Search Criminal Record");
                        System.out.println("   2. Search Officer Record");
                        System.out.println("   3. Search Suspect Record");
                        System.out.println("   4. Search Victim Record");
                        
                        System.out.print("\n   👉 Select Category: ");
                        int sChoice = InputHelper.readInt(sc);
                        
                        System.out.print("   📂 Enter Case ID to Search: ");
                        int searchId = InputHelper.readInt(sc);
                        sc.nextLine(); // Clear buffer
                        
                        System.out.println("\n   ⏳ Searching Database...");
                        
                        switch(sChoice) {
                            case 1:
                                criminal cSearch = new criminal();                              
                                cSearch.searchCriminal(searchId); 
                                break;
                                
                            case 2:
                                Officer oSearch = new Officer();                             
                                oSearch.searchOfficer(searchId);
                                break;
                                
                            case 3:
                                Suspect sSearch = new Suspect();
                                sSearch.searchSuspect(searchId);
                                break;
                                
                            case 4:
                                victim vSearch = new victim();
                                vSearch.searchVictim(searchId);
                                break;
                                
                            default:
                                System.out.println("   ⚠️ Invalid Category Selected.");
                                break;
                        }
                        //--------------------------------------------------
                        
                      // Deleting the Case By id
                    case 5:
                    	System.out.println("🗑 Deleting The Case ");
                    	System.out.println("1 Delete From Criminal");
                    	System.out.println("2 Delete From Officer");
                    	System.out.println("3 Delete From Suspect");
                    	System.out.println("4 Delete From Victim");
                    	
                    	 System.out.print("\n   👉 Select Category: ");
                         int delChoice = InputHelper.readInt(sc);
                         
                         System.out.print("   📂 Enter Case ID to Delete: ");
                         int id = InputHelper.readInt(sc);
                         sc.nextLine();
                    	
                         switch(delChoice) {
                         
                         // Delete case from criminal
                         case  1:
                        	 System.out.println("Deleting case from Criminal");
                        	 criminal cdel=new criminal();
                        	 cdel.deleteCriminal(id);
                        	 break;
                        	 
                        // Deleting case from Officer
                         case 2:
                        	 System.out.println("Deleting Case From Officer");
                        	 Officer odel=new Officer();
                        	 odel.deleteOfficer(id);
                        	 break;
                        	 
                        // Deleting case from Suspect                
                         case 3:
                        	 System.out.println("Deleting Case From Suspect");
                        	 Suspect sdel=new Suspect();
                        	 sdel.deleteSuspect(id);
                        	 break;
                        	 
                        // Deleting case From Victim
                         case 4:
                        	 System.out.println("Deleting case From Victim");
                        	 victim vdel=new victim();
                        	 vdel.deleteVictim(id);
                        	 break;
                        default:
                        	System.out.println("   ⚠️ Invalid Category Selected.");
                        	break;
                         }
                    	
                         //---------------GENERATING REPORT-------------------
                         
                    case 6:
                    	System.out.println("\n   📄 GENERATE REPORT MENU");
                        System.out.println("   -------------------------");
                        System.out.print("   📂 Enter Case ID to Print: ");
                        int printId = InputHelper.readInt(sc);
                        
                        CrimeDao cReport=new CrimeDao();
                        cReport.generateFullReport(printId);
                        break;
                    	
                    	
                   // ---------- ----------------------------------------------------	
                    	//Logging Out for Account
                    case 7:
                        System.out.println("\nLogging out... Stay Safe! 👮‍♂️");
                        break;
                        
                    default:
                        System.out.println("\n❌ Invalid Choice. Please try again.");
                        break;
                    }
                }

            } else {
                // LOGIN FAILED 
                System.out.println("\n╔══════════════════════════════════════╗");
                System.out.println("║    ❌  ACCESS DENIED: Invalid User   ║");
                System.out.println("╚══════════════════════════════════════╝");
            }
        } else {
            System.out.println("System Exited.");
        }
    }
}