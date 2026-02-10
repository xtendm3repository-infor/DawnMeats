/****************************************************************************************
 Extension Name: EXT004MI/UpdEXTFAC
 Type: ExtendM3Transaction
 Script Author: JTAPANG
 Date: 2026-01-06
 Description:
 * Update record on table EXTFAC
    
 Revision History:
 Name                    Date             Version          Description of Changes
 JTAPANG                 2026-01-06       1.0.0            Initial Release, additional custom changes
 FCORTEZ                 2026-01-29       1.0.1            Fixed '?' update on FACI and DIVI
******************************************************************************************/

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UpdEXTFAC extends ExtendM3Transaction {
  private final MIAPI mi;
  private final UtilityAPI utility;
  private final LoggerAPI logger;
  private final ProgramAPI program;
  private final MICallerAPI miCaller;
  private final DatabaseAPI database;

  private int inCONO;
  private String inZFCD;
  private String inDIVI;
  private String inFACI;
  private String inWHLO;
  private String inSIDE;
  private String inCNAM;
  private String inZFTY;
  private String inFC01;
  private String inFC02;
  private String inFC03;
  private String inFC04;
  private String inFC05;
  private String inFC06;
  private String inFC07;
  private String inFC08;
  private String inFC09;
  private String inFC10;
  private String inFC11;
  private String inFC12;
  private String inFC13;
  private String inFC14;
  private String inFC15;
  private String inFC16;
  private String inFC17;
  private String inFC18;
  private String inFC19;
  private String inFC20;
  private String inFC21;
  private String inFC22;
  private String inFC23;
  private String inFC24;
  private String inFC25;
  private String inCHID;
  private int inCHNO;
  private int inRGDT;
  private int inRGTM;
  private int inLMDT;

  public UpdEXTFAC(MIAPI mi, UtilityAPI utility, LoggerAPI logger, ProgramAPI program, MICallerAPI miCaller, DatabaseAPI database) {
    this.mi = mi;
    this.utility = utility;
    this.logger = logger;
    this.program = program;
    this.miCaller = miCaller;
    this.database = database;
  }

  public void main() {
    inCONO = mi.in.get("CONO") == null ? program.LDAZD.CONO as int : mi.in.get("CONO") as int;
    inZFCD = mi.inData.get("ZFCD") == null ? "" : mi.inData.get("ZFCD").trim();
    inDIVI = mi.inData.get("DIVI") == null ? "" : mi.inData.get("DIVI").trim();
    inFACI = mi.inData.get("FACI") == null ? "" : mi.inData.get("FACI").trim();
    inWHLO = mi.inData.get("WHLO") == null ? "" : mi.inData.get("WHLO").trim();
    inSIDE = mi.inData.get("SIDE") == null ? "" : mi.inData.get("SIDE").trim();
    inCNAM = mi.inData.get("CNAM") == null ? "" : mi.inData.get("CNAM").trim();
    inZFTY = mi.inData.get("ZFTY") == null ? "" : mi.inData.get("ZFTY").trim();
    inFC01 = mi.inData.get("FC01") == null ? "" : mi.inData.get("FC01").trim();
    inFC02 = mi.inData.get("FC02") == null ? "" : mi.inData.get("FC02").trim();
    inFC03 = mi.inData.get("FC03") == null ? "" : mi.inData.get("FC03").trim();
    inFC04 = mi.inData.get("FC04") == null ? "" : mi.inData.get("FC04").trim();
    inFC05 = mi.inData.get("FC05") == null ? "" : mi.inData.get("FC05").trim();
    inFC06 = mi.inData.get("FC06") == null ? "" : mi.inData.get("FC06").trim();
    inFC07 = mi.inData.get("FC07") == null ? "" : mi.inData.get("FC07").trim();
    inFC08 = mi.inData.get("FC08") == null ? "" : mi.inData.get("FC08").trim();
    inFC09 = mi.inData.get("FC09") == null ? "" : mi.inData.get("FC09").trim();
    inFC10 = mi.inData.get("FC10") == null ? "" : mi.inData.get("FC10").trim();
    inFC11 = mi.inData.get("FC11") == null ? "" : mi.inData.get("FC11").trim();
    inFC12 = mi.inData.get("FC12") == null ? "" : mi.inData.get("FC12").trim();
    inFC13 = mi.inData.get("FC13") == null ? "" : mi.inData.get("FC13").trim();
    inFC14 = mi.inData.get("FC14") == null ? "" : mi.inData.get("FC14").trim();
    inFC15 = mi.inData.get("FC15") == null ? "" : mi.inData.get("FC15").trim();
    inFC16 = mi.inData.get("FC16") == null ? "" : mi.inData.get("FC16").trim();
    inFC17 = mi.inData.get("FC17") == null ? "" : mi.inData.get("FC17").trim();
    inFC18 = mi.inData.get("FC18") == null ? "" : mi.inData.get("FC18").trim();
    inFC19 = mi.inData.get("FC19") == null ? "" : mi.inData.get("FC19").trim();
    inFC20 = mi.inData.get("FC20") == null ? "" : mi.inData.get("FC20").trim();
    inFC21 = mi.inData.get("FC21") == null ? "" : mi.inData.get("FC21").trim();
    inFC22 = mi.inData.get("FC22") == null ? "" : mi.inData.get("FC22").trim();
    inFC23 = mi.inData.get("FC23") == null ? "" : mi.inData.get("FC23").trim();
    inFC24 = mi.inData.get("FC24") == null ? "" : mi.inData.get("FC24").trim();
    inFC25 = mi.inData.get("FC25") == null ? "" : mi.inData.get("FC25").trim();

    if (!isValidInput()) {
      return;
    }

    DBAction query = database.table("EXTFAC").index("00").build();
    DBContainer container = query.getContainer();
    container.set("EXCONO", inCONO);
    container.set("EXZFCD", inZFCD as int);
    container.set("EXWHLO", inWHLO);
    
    LocalDateTime dateTime = LocalDateTime.now();
    int changedDate = dateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd")).toInteger();
    int changedTime = dateTime.format(DateTimeFormatter.ofPattern("HHmmss")).toInteger();

    if(!query.readLock(container, {
      LockedResult lockedResult ->
      if (!inDIVI.isBlank()) {
        lockedResult.set("EXDIVI", inDIVI.equals("?") ? "" : inDIVI);
      }
      if (!inFACI.isBlank()) {
        lockedResult.set("EXFACI", inFACI.equals("?") ? "" : inFACI); 
      }
      if (!inSIDE.isBlank()) {
        lockedResult.set("EXSIDE", inSIDE.equals("?") ? "" : inSIDE);
      }
      if (!inCNAM.isBlank()) {
        lockedResult.set("EXCNAM", inCNAM.equals("?") ? "" : inCNAM);
      }
      if (!inZFTY.isBlank()) {
        lockedResult.set("EXZFTY", inZFTY.equals("?") ? "" : inZFTY);
      }
      if (!inFC01.isBlank()) {
        lockedResult.set("EXFC01", inFC01.equals("?") ? "" : inFC01);
      }
      if (!inFC02.isBlank()) {
        lockedResult.set("EXFC02", inFC02.equals("?") ? "" : inFC02);
      }
      if (!inFC03.isBlank()) {
        lockedResult.set("EXFC03", inFC03.equals("?") ? "" : inFC03);
      }
      if (!inFC04.isBlank()) {
        lockedResult.set("EXFC04", inFC04.equals("?") ? "" : inFC04);
      }
      if (!inFC05.isBlank()) {
        lockedResult.set("EXFC05", inFC05.equals("?") ? "" : inFC05);
      }
      if (!inFC06.isBlank()) {
        lockedResult.set("EXFC06", inFC06.equals("?") ? "" : inFC06);
      }
      if (!inFC07.isBlank()) {
        lockedResult.set("EXFC07", inFC07.equals("?") ? "" : inFC07);
      }
      if (!inFC08.isBlank()) {
        lockedResult.set("EXFC08", inFC08.equals("?") ? "" : inFC08);
      }
      if (!inFC09.isBlank()) {
        lockedResult.set("EXFC09", inFC09.equals("?") ? "" : inFC09);
      }
      if (!inFC10.isBlank()) {
        lockedResult.set("EXFC10", inFC10.equals("?") ? "" : inFC10);
      }
      if (!inFC11.isBlank()) {
        lockedResult.set("EXFC11", inFC11.equals("?") ? "" : inFC11);
      }
      if (!inFC12.isBlank()) {
        lockedResult.set("EXFC12", inFC12.equals("?") ? "" : inFC12);
      }
      if (!inFC13.isBlank()) {
        lockedResult.set("EXFC13", inFC13.equals("?") ? "" : inFC13);
      }
      if (!inFC14.isBlank()) {
        lockedResult.set("EXFC14", inFC14.equals("?") ? "" : inFC14);
      }
      if (!inFC15.isBlank()) {
        lockedResult.set("EXFC15", inFC15.equals("?") ? "" : inFC15);
      }
      if (!inFC16.isBlank()) {
        lockedResult.set("EXFC16", inFC16.equals("?") ? "" : inFC16);
      }
      if (!inFC17.isBlank()) {
        lockedResult.set("EXFC17", inFC17.equals("?") ? "" : inFC17);
      }
      if (!inFC18.isBlank()) {
        lockedResult.set("EXFC18", inFC18.equals("?") ? "" : inFC18);
      }
      if (!inFC19.isBlank()) {
        lockedResult.set("EXFC19", inFC19.equals("?") ? "" : inFC19);
      }
      if (!inFC20.isBlank()) {
        lockedResult.set("EXFC20", inFC20.equals("?") ? "" : inFC20);
      }
      if (!inFC21.isBlank()) {
        lockedResult.set("EXFC21", inFC21.equals("?") ? 0 : inFC21 as int);
      }
      if (!inFC22.isBlank()) {
        lockedResult.set("EXFC22", inFC22.equals("?") ? 0 : inFC22 as int);
      }
      if (!inFC23.isBlank()) {
        lockedResult.set("EXFC23", inFC23.equals("?") ? 0 : inFC23 as int);
      }
      if (!inFC24.isBlank()) {
        lockedResult.set("EXFC24", inFC24.equals("?") ? 0 : inFC24 as int);
      }
      if (!inFC25.isBlank()) {
        lockedResult.set("EXFC25", inFC25.equals("?") ? 0 : inFC25 as int);
      }
      lockedResult.set("EXCHNO", lockedResult.getInt("EXCHNO") + 1);
      lockedResult.set("EXLMDT", changedDate);
      lockedResult.set("EXCHID", program.getUser());
      lockedResult.update();
    })) {
      mi.error("Record does not exists");
      return;
    }
    
  }

  /**
   * Validate input fields
   */
  boolean isValidInput() {
    // Check Company
    if (inCONO != 0) {
      if (!checkCONO()) {
        mi.error("Company ${inCONO} does not exist");
        return false;
      }
    } else {
        mi.error("Company ${inCONO} is invalid");
        return false;
    }
	
		// Check DIVI
    if (!inDIVI.isBlank() && !inDIVI.equals('?')) {
      if (!checkDIVI()) {
        mi.error("Division ${inDIVI} does not exist");
        return false;
      }
    }
	
		// Check WHLO
    if (!inWHLO.isBlank()) {
      if (!checkWHLO()) {
        mi.error("Warehouse ${inWHLO} does not exist");
        return false;
      }
    }
    
    // Check Facility
    if (!inFACI.isBlank() && !inFACI.equals('?')) {
      if (!checkFACI()) {
        mi.error("Facility ${inFACI} does not exist");
        return false;
      }
    }
    
    return true;
  }
  
  /**
   * Validate CONO from CMNCMP
   */
  boolean checkCONO() {
    DBAction queryCMNCMP = database.table("CMNCMP").index("00").build();
    DBContainer conCMNCMP = queryCMNCMP.getContainer();
    conCMNCMP.set("JICONO", inCONO);
    
    return queryCMNCMP.read(conCMNCMP); 
  }
  
  /**
   * Validate DIVI from CMNDIV
   */
  boolean checkDIVI() {
    DBAction queryCMNDIV = database.table("CMNDIV").index("00").build();
    DBContainer conCMNDIV = queryCMNDIV.getContainer();
    conCMNDIV.set("CCCONO", inCONO);
    conCMNDIV.set("CCDIVI", inDIVI.equals("?") ? "" : inDIVI);
    
    return queryCMNDIV.read(conCMNDIV); 
  }
  
  /**
   * Validate WHLO from MITWHL
   */
  boolean checkWHLO() {
    DBAction query = database.table("MITWHL").index("00").build();
    DBContainer container = query.getContainer();
    container.set("MWCONO", inCONO);
    container.set("MWWHLO", inWHLO);
  
    return query.read(container);
  }
  
  /**
   * Validate FACI from CFACIL
  */
  boolean checkFACI() {
    DBAction queryCFACIL = database.table("CFACIL").index("00").build();
    DBContainer conCFACIL = queryCFACIL.getContainer();
    conCFACIL.set("CFCONO", inCONO);
    conCFACIL.set("CFFACI", inFACI.equals("?") ? "" : inFACI);
    
    return queryCFACIL.read(conCFACIL);
  }

}