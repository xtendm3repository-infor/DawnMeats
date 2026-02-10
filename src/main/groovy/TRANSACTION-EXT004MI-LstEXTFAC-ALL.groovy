/****************************************************************************************
 Extension Name: EXT004MI/LstEXTFAC
 Type: ExtendM3Transaction
 Script Author: JTAPANG
 Date: 2026-01-06
 Description:
 * List record on table EXTFAC
    
 Revision History:
 Name                    Date             Version          Description of Changes
 JTAPANG                 2026-01-06       1.0.0            Initial Release, additional custom changes
******************************************************************************************/
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class LstEXTFAC extends ExtendM3Transaction {
  private final MIAPI mi;
  private final UtilityAPI utility;
  private final LoggerAPI logger;
  private final ProgramAPI program;
  private final MICallerAPI miCaller;
  private final DatabaseAPI database;
  
  private int inCONO;
  private String inZFCD;
  private String inWHLO;
  final int MAX_RECORDS = mi.getMaxRecords() <= 0 || mi.getMaxRecords() >= 10000 ? 10000: mi.getMaxRecords();
	  
  public LstEXTFAC(MIAPI mi, UtilityAPI utility, LoggerAPI logger, ProgramAPI program, MICallerAPI miCaller, DatabaseAPI database) {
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
    
    ExpressionFactory exp = database.getExpressionFactory("EXTFAC");
    exp = exp.eq("EXCONO", inCONO.toString());
    
    if (!inZFCD.isBlank()) {
      exp = exp.and(exp.eq("EXZFCD", inZFCD));
    }
    
    if (!inWHLO.isBlank()) {
      exp = exp.and(exp.eq("EXWHLO", inWHLO));
    }
    
    DBAction query = database.table("EXTFAC").index("00").matching(exp).selectAllFields().build();
    DBContainer container = query.getContainer();
    container.set("EXCONO", inCONO);
    int index = 1;
    
    query.readAll(container, index, MAX_RECORDS, {
      DBContainer data ->
      mi.outData.put("CONO", data.get("EXCONO").toString());
      mi.outData.put("ZFCD", data.get("EXZFCD").toString());
      mi.outData.put("WHLO", data.get("EXWHLO").toString());
      mi.outData.put("DIVI", data.get("EXDIVI").toString());
      mi.outData.put("FACI", data.get("EXFACI").toString());
      mi.outData.put("SIDE", data.get("EXSIDE").toString());
      mi.outData.put("CNAM", data.get("EXCNAM").toString());
      mi.outData.put("ZFTY", data.get("EXZFTY").toString());
      mi.outData.put("FC01", data.get("EXFC01").toString());
      mi.outData.put("FC02", data.get("EXFC02").toString());
      mi.outData.put("FC03", data.get("EXFC03").toString());
      mi.outData.put("FC04", data.get("EXFC04").toString());
      mi.outData.put("FC05", data.get("EXFC05").toString());
      mi.outData.put("FC06", data.get("EXFC06").toString());
      mi.outData.put("FC07", data.get("EXFC07").toString());
      mi.outData.put("FC08", data.get("EXFC08").toString());
      mi.outData.put("FC09", data.get("EXFC09").toString());
      mi.outData.put("FC10", data.get("EXFC10").toString());
      mi.outData.put("FC11", data.get("EXFC11").toString());
      mi.outData.put("FC12", data.get("EXFC12").toString());
      mi.outData.put("FC13", data.get("EXFC13").toString());
      mi.outData.put("FC14", data.get("EXFC14").toString());
      mi.outData.put("FC15", data.get("EXFC15").toString());
      mi.outData.put("FC16", data.get("EXFC16").toString());
      mi.outData.put("FC17", data.get("EXFC17").toString());
      mi.outData.put("FC18", data.get("EXFC18").toString());
      mi.outData.put("FC19", data.get("EXFC19").toString());
      mi.outData.put("FC20", data.get("EXFC20").toString());
      mi.outData.put("FC21", data.get("EXFC21").toString());
      mi.outData.put("FC22", data.get("EXFC22").toString());
      mi.outData.put("FC23", data.get("EXFC23").toString());
      mi.outData.put("FC24", data.get("EXFC24").toString());
      mi.outData.put("FC25", data.get("EXFC25").toString());
      mi.write();
    });
  }
}