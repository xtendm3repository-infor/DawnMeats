/****************************************************************************************
 Extension Name: EXT004MI/GetEXTFAC
 Type: ExtendM3Transaction
 Script Author: JTAPANG
 Date: 2026-01-06
 Description:
 * Get record on table EXTFAC
    
 Revision History:
 Name                    Date             Version          Description of Changes
 JTAPANG                 2026-01-06       1.0.0            Initial Release, additional custom changes
******************************************************************************************/
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class GetEXTFAC extends ExtendM3Transaction {
  private final MIAPI mi;
  private final UtilityAPI utility;
  private final LoggerAPI logger;
  private final ProgramAPI program;
  private final MICallerAPI miCaller;
  private final DatabaseAPI database;
  
  private int inCONO;
  private String inZFCD;
  private String inWHLO;
  
  public GetEXTFAC(MIAPI mi, UtilityAPI utility, LoggerAPI logger, ProgramAPI program, MICallerAPI miCaller, DatabaseAPI database) {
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
    
    DBAction query = database.table("EXTFAC").index("00").selectAllFields().build();
    DBContainer container = query.getContainer();
    container.set("EXCONO", inCONO);
    container.set("EXZFCD", inZFCD as int);
    container.set("EXWHLO", inWHLO);
    
    if (!query.read(container)) {
      mi.error("Record does not exists");
      return;
    }
    
    mi.outData.put("CONO", container.get("EXCONO").toString());
    mi.outData.put("ZFCD", container.get("EXZFCD").toString());
    mi.outData.put("WHLO", container.get("EXWHLO").toString());
    mi.outData.put("DIVI", container.get("EXDIVI").toString());
    mi.outData.put("FACI", container.get("EXFACI").toString());
    mi.outData.put("SIDE", container.get("EXSIDE").toString());
    mi.outData.put("CNAM", container.get("EXCNAM").toString());
    mi.outData.put("ZFTY", container.get("EXZFTY").toString());
    mi.outData.put("FC01", container.get("EXFC01").toString());
    mi.outData.put("FC02", container.get("EXFC02").toString());
    mi.outData.put("FC03", container.get("EXFC03").toString());
    mi.outData.put("FC04", container.get("EXFC04").toString());
    mi.outData.put("FC05", container.get("EXFC05").toString());
    mi.outData.put("FC06", container.get("EXFC06").toString());
    mi.outData.put("FC07", container.get("EXFC07").toString());
    mi.outData.put("FC08", container.get("EXFC08").toString());
    mi.outData.put("FC09", container.get("EXFC09").toString());
    mi.outData.put("FC10", container.get("EXFC10").toString());
    mi.outData.put("FC11", container.get("EXFC11").toString());
    mi.outData.put("FC12", container.get("EXFC12").toString());
    mi.outData.put("FC13", container.get("EXFC13").toString());
    mi.outData.put("FC14", container.get("EXFC14").toString());
    mi.outData.put("FC15", container.get("EXFC15").toString());
    mi.outData.put("FC16", container.get("EXFC16").toString());
    mi.outData.put("FC17", container.get("EXFC17").toString());
    mi.outData.put("FC18", container.get("EXFC18").toString());
    mi.outData.put("FC19", container.get("EXFC19").toString());
    mi.outData.put("FC20", container.get("EXFC20").toString());
    mi.outData.put("FC21", container.get("EXFC21").toString());
    mi.outData.put("FC22", container.get("EXFC22").toString());
    mi.outData.put("FC23", container.get("EXFC23").toString());
    mi.outData.put("FC24", container.get("EXFC24").toString());
    mi.outData.put("FC25", container.get("EXFC25").toString());
    mi.write();
  }
}