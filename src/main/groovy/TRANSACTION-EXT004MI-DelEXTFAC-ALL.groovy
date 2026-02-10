/****************************************************************************************
 Extension Name: EXT004MI/DelEXTFAC
 Type: ExtendM3Transaction
 Script Author: JTAPANG
 Date: 2026-01-06
 Description:
 * Delete record on table EXTFAC
    
 Revision History:
 Name                    Date             Version          Description of Changes
 JTAPANG                 2026-01-06       1.0.0            Initial Release, additional custom changes
******************************************************************************************/
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class DelEXTFAC extends ExtendM3Transaction {
  private final MIAPI mi;
  private final UtilityAPI utility;
  private final LoggerAPI logger;
  private final ProgramAPI program;
  private final MICallerAPI miCaller;
  private final DatabaseAPI database;
  private int inCONO;
  private String inZFCD;
  private String inWHLO;
  
  public DelEXTFAC(MIAPI mi, UtilityAPI utility, LoggerAPI logger, ProgramAPI program, MICallerAPI miCaller, DatabaseAPI database) {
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
    inWHLO = mi.inData.get("WHLO") == null ? "" : mi.inData.get("WHLO").trim();
    
    DBAction query = database.table("EXTFAC").index("00").build();
    DBContainer container = query.getContainer();
    container.set("EXCONO", inCONO);
    container.set("EXZFCD", inZFCD as int);
    container.set("EXWHLO", inWHLO);
    
    if (!query.readLock(container, { LockedResult lockedResult ->
      lockedResult.delete();
    })) {
      mi.error("Record does not exist");
        return;
      }
    
  }
}