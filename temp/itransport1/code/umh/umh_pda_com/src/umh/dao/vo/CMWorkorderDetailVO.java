package umh.dao.vo;

import java.util.Date;

import org.apache.commons.lang.StringUtils;

import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;
import umh.common.util.UMHUtil;
import umh.constants.EnvConditionType;
import umh.constants.SiteIDConst;

/**
 * 
 * 1.WO Num
 * 2.Equipment ID
 * 2.a.Equipment RFID
 * 3.Equipment Type
 * 4.Location 
 * 5.Reported Failure Class 
 * 6.Reproted Problem Code 
 * 7.WO Priority not inside page 59
 * 8.Status not inside page 59
 * 9.Arrival Date/Time 
 * 10.2nd Arrival Date/Time 
 * 11.Actual Problem Code 
 * 12.Actual Cause Code 
 * 13.Actual Remedy Code 
 * 14.Weather Conditions 
 * 15.Remark (Remark field will be populated to CT Remark for J-Eyes, EMAS, PGS, EMAS Arterial, CTE and FCT. For TLS is Remedy Remark)
 * 16.Job Completion Date/Time 
 * 17.Final Job Completion Date/Time for 2nd Contractor 
 * 18.Contractor Name
 * 19.ITSC verification staff name 
 * 20.ITSC verification Date/Time and Contractor Name 
 * 21.Checksum
 */
public class CMWorkorderDetailVO extends BaseVO implements InterfaceVO
{
	private String wonum;
	private String eqnum;
	private String eqptrfid;
	private String eqptTyp;
	private String location;
	private String siteid;
	private String reptFailurecode;
    private String reptProblemcode;
    private Integer wopriority;
    private String status;
    private Date manInprgTm;
    private Date manFinalTm;
    private String failurecode;
    private String problemcode;
    private String tskCausecode;
    private String tskRemedycode;
    private String weatherCondSunny;
    private String weatherCondDrizz;
    private String weatherCondRain;
    private String weatherCondHrain;
    private String weatherCondLight;
    private String weatherCondThund;
    private String envCond;
    private String rmkCt;
    private String rmk;
    private String rmkRemedy;
    private Date manJobdoneTm;
    private String engineer;
	private String pdaInprgSimnum;
	private String pdaInprgscdSimnum;
	private String pdaJobdoneSimnum;
	private String pdaJobdonescdSimnum;
	private Date manJobdoneFnlTm;
	private String mtVerifyName;
	private Date verDt;

    private String wopriorityDesc;

	public String getWonum() {
		return wonum;
	}

	public void setWonum(String wonum) {
		this.wonum = wonum;
	}

	public String getEqnum() {
		return eqnum;
	}

	public void setEqnum(String eqnum) {
		this.eqnum = eqnum;
	}

	public String getEqptrfid() {
		return eqptrfid;
	}

	public void setEqptrfid(String eqptrfid) {
		this.eqptrfid = eqptrfid;
	}

	public String getEqptTyp() {
		return eqptTyp;
	}

	public void setEqptTyp(String eqptTyp) {
		this.eqptTyp = eqptTyp;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getSiteid() {
		return siteid;
	}

	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}

	public String getReptFailurecode() {
		return reptFailurecode;
	}

	public void setReptFailurecode(String reptFailurecode) {
		this.reptFailurecode = reptFailurecode;
	}

	public String getReptProblemcode() {
		return reptProblemcode;
	}

	public void setReptProblemcode(String reptProblemcode) {
		this.reptProblemcode = reptProblemcode;
	}

	public Integer getWopriority() {
		return wopriority;
	}

	public void setWopriority(Integer wopriority) {
		this.wopriority = wopriority;
	}

	public Integer getStatus() {
		return UMHUtil.convertStatusToNumber(status);
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getManInprgTm()
	{
		return manInprgTm;
	}

	public String getManInprgTmStr() 
	{
		if (manInprgTm == null)
			return "";

		try
		{
			return DateUtil.toString(manInprgTm, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(manInprgTm, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		return "";
	}

	public void setManInprgTm(Date manInprgTm) {
		this.manInprgTm = manInprgTm;
	}

	public Date getManFinalTm()
	{
		return manFinalTm;
	}

	public String getManFinalTmStr() 
	{
		if (manFinalTm == null)
			return "";

		try
		{
			return DateUtil.toString(manFinalTm, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(manFinalTm, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		
		return "";
	}

	public void setManFinalTm(Date manFinalTm) {
		this.manFinalTm = manFinalTm;
	}

	public String getFailurecode() {
		return failurecode;
	}

	public void setFailurecode(String failurecode) {
		this.failurecode = failurecode;
	}

	public String getProblemcode() {
		return problemcode;
	}

	public void setProblemcode(String problemcode) {
		this.problemcode = problemcode;
	}

	public String getTskCausecode() {
		return tskCausecode;
	}

	public void setTskCausecode(String tskCausecode) {
		this.tskCausecode = tskCausecode;
	}

	public String getTskRemedycode() {
		return tskRemedycode;
	}

	public void setTskRemedycode(String tskRemedycode) {
		this.tskRemedycode = tskRemedycode;
	}

	public String getWeatherCondSunny() {
		return weatherCondSunny;
	}

	public void setWeatherCondSunny(String weatherCondSunny) {
		this.weatherCondSunny = weatherCondSunny;
	}

	public String getWeatherCondDrizz() {
		return weatherCondDrizz;
	}

	public void setWeatherCondDrizz(String weatherCondDrizz) {
		this.weatherCondDrizz = weatherCondDrizz;
	}

	public String getWeatherCondRain() {
		return weatherCondRain;
	}

	public void setWeatherCondRain(String weatherCondRain) {
		this.weatherCondRain = weatherCondRain;
	}

	public String getWeatherCondHrain() {
		return weatherCondHrain;
	}

	public void setWeatherCondHrain(String weatherCondHrain) {
		this.weatherCondHrain = weatherCondHrain;
	}

	public String getWeatherCondLight() {
		return weatherCondLight;
	}

	public void setWeatherCondLight(String weatherCondLight) {
		this.weatherCondLight = weatherCondLight;
	}

	public String getWeatherCondThund() {
		return weatherCondThund;
	}

	public void setWeatherCondThund(String weatherCondThund) {
		this.weatherCondThund = weatherCondThund;
	}

	public void setEnvCond(String envCond) {
		this.envCond = envCond;
	}

	public String getEnvCond() {
		return envCond;
	}

	public String getWeathers()
	{
		String result = "";

		if (SiteIDConst.TLS.equalsIgnoreCase(getSiteid()))
		{
			String thunderOrLightning = !StringUtils.isEmpty(getWeatherCondThund()) ? UMHUtil.convertYNToNumber(getWeatherCondThund()) : UMHUtil.convertYNToNumber(getWeatherCondLight());

			result = UMHUtil.convertYNToNumber(getWeatherCondSunny()) + UMHUtil.convertYNToNumber(getWeatherCondRain()) + 
		       UMHUtil.convertYNToNumber(getWeatherCondDrizz()) + "0" + 
		       UMHUtil.convertYNToNumber(getWeatherCondHrain()) + thunderOrLightning;
		}
		else
		{
			result = "";
			int hex = 000000;
			int length = 6;
			
			if (EnvConditionType.SUNNY.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.SUNNY_INDEX), length, '0');
			}
			else if (EnvConditionType.RAINY.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.RAINY_INDEX), length, '0');
			}
			else if (EnvConditionType.DRIZZLING.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.DRIZZLING_INDEX), length, '0');
			}
			else if (EnvConditionType.CLOUDY.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.CLOUDY_INDEX), length, '0');
			}
			else if (EnvConditionType.HEAVY_RAIN.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.HEAVY_RAIN_INDEX), length, '0');
			}
			else if (EnvConditionType.THUNDER.equalsIgnoreCase(getEnvCond()))
			{
				result = StringUtils.leftPad(Integer.toBinaryString(hex | EnvConditionType.THUNDER_INDEX), length, '0');
			}
			else
			{
				result = StringUtils.leftPad(EnvConditionType.OTHERS, length, '0');
			}
		}
		
		return result;
	}

	public String getRmkCt() {
		return rmkCt;
	}

	public void setRmkCt(String rmkCt) {
		this.rmkCt = rmkCt;
	}

	public String getRmk() {
		return rmk;
	}

	public void setRmk(String rmk) {
		this.rmk = rmk;
	}

	public String getRmkRemedy() {
		return rmkRemedy;
	}

	public void setRmkRemedy(String rmkRemedy) {
		this.rmkRemedy = rmkRemedy;
	}

	public Date getManJobdoneTm() 
	{
		return manJobdoneTm;
	}

	public String getManJobdoneTmStr() 
	{
		if (manJobdoneTm == null)
			return "";

		try
		{
			return DateUtil.toString(manJobdoneTm, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try 
			{
				return DateUtil.toString(manJobdoneTm, DateUtil.ORACLE_FORMAT);
			} 
			catch (DateFormatException e1) 
			{
				e1.printStackTrace();
			}
		}
		
		return "";
	}

	public void setManJobdoneTm(Date manJobdoneTm) {
		this.manJobdoneTm = manJobdoneTm;
	}

	public String getEngineer() {
		return engineer;
	}

	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}

	public String getPdaInprgSimnum() {
		return pdaInprgSimnum;
	}

	public void setPdaInprgSimnum(String pdaInprgSimnum) {
		this.pdaInprgSimnum = pdaInprgSimnum;
	}

	public String getPdaInprgscdSimnum() {
		return pdaInprgscdSimnum;
	}

	public void setPdaInprgscdSimnum(String pdaInprgscdSimnum) {
		this.pdaInprgscdSimnum = pdaInprgscdSimnum;
	}

	public void setPdaJobdoneSimnum(String pdaJobdoneSimnum) {
		this.pdaJobdoneSimnum = pdaJobdoneSimnum;
	}

	public String getPdaJobdoneSimnum() {
		return pdaJobdoneSimnum;
	}

	public void setPdaJobdonescdSimnum(String pdaJobdonescdSimnum) {
		this.pdaJobdonescdSimnum = pdaJobdonescdSimnum;
	}

	public String getPdaJobdonescdSimnum() {
		return pdaJobdonescdSimnum;
	}

	public String getWopriorityDesc() {
		return wopriorityDesc;
	}

	public void setWopriorityDesc(String wopriorityDesc) {
		this.wopriorityDesc = wopriorityDesc;
	}

	public void setManJobdoneFnlTm(Date manJobdoneFnlTm) {
		this.manJobdoneFnlTm = manJobdoneFnlTm;
	}

	public Date getManJobdoneFnlTm() {
		return manJobdoneFnlTm;
	}
	
	public String getManJobdoneFnlTmStr() 
	{
		if (manJobdoneFnlTm == null)
			return "";

		try
		{
			return DateUtil.toString(manJobdoneFnlTm, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(manJobdoneFnlTm, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		return "";
	}

	public void setMtVerifyName(String mtVerifyName) {
		this.mtVerifyName = mtVerifyName;
	}

	public String getMtVerifyName() {
		return mtVerifyName;
	}

	public void setVerDt(Date verDt) {
		this.verDt = verDt;
	}

	public Date getVerDt() {
		return verDt;
	}

	public String getVerDtStr() 
	{
		if (verDt == null)
			return "";

		try
		{
			return DateUtil.toString(verDt, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(verDt, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		return "";
	}
}
