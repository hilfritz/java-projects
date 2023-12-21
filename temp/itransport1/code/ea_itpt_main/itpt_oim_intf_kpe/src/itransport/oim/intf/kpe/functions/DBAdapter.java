package itransport.oim.intf.kpe.functions;

import itransport.KPEMCETrafficMeasure;
import itransport.oim.intf.kpe.persistent.gis.UpdateDAOImpl;
import itransport.oim.intf.kpe.persistent.history.InsertDAOImpl;
import itransport.oim.intf.kpe.persistent.history.vo.Attribute;
import itransport.oim.intf.kpe.persistent.history.vo.TravelTime;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.ESignBoardHelper;

import java.sql.SQLException;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class DBAdapter {
    private final UpdateDAOImpl updateDao = BeanFactory.getUpdateDAO();
    private final InsertDAOImpl insertDao = BeanFactory.getHistInsertDAO();
    
    public void saveHistImage(String equipID, byte[] image) throws SQLException {
    	insertDao.insert(equipID, image);
    }
    
    /**
     * save attribute into database
     * 
     * @param equipID
     *            String
     * @param bitmaps
     *            String
     * @param textDisplay
     *            String
     * @exception SQLException
     * */
    public void saveHistAttribute(String equipID, String bitmaps, String textDisplay) throws SQLException {
        Attribute _attribute = new Attribute();
        _attribute.setAttribute(ESignBoardHelper.getAttribute(bitmaps, textDisplay));
        _attribute.setDateTime(System.currentTimeMillis());
        _attribute.setEquipID(equipID);
        _attribute.setAttributeType(Constant.ATTRIBUTE_TYPE_DISPLAY);
        insertDao.insert(_attribute);
    }
    
    /**
     * save attribute into database
     * 
     * @param equipID
     *            String
     * @param status
     *            String
     * @exception SQLException
     * */
    public void saveHistAttribute(String equipID, String status) throws SQLException {
        Attribute attribute = new Attribute();
        attribute.setAttribute(status);
        attribute.setDateTime(System.currentTimeMillis());
        attribute.setAttributeType(Constant.ATTRIBUTE_TYPE_STATUS);
        attribute.setEquipID(equipID);
        insertDao.insert(attribute);
    }
    
    /**
     * save attribute into database
     * 
     * @param _trafficdata
     *            Traffic_Data
     * @exception SQLException
     * */
    public void saveHistPastTrafficMeasure(KPEMCETrafficMeasure _trafficdata) throws SQLException {
        insertDao.insert(_trafficdata);
    }
    
    /**
     * save attribute into database
     * 
     * @param _trafficdata
     *            Traffic_Data[]
     * @exception SQLException
     * */
    public void saveHistPastTrafficMeasure(KPEMCETrafficMeasure[] _trafficdata) throws SQLException {
        insertDao.insertPast(_trafficdata);
    }
    
    public void saveHistTrafficMeasure(KPEMCETrafficMeasure[] _trafficdata) throws SQLException {
        insertDao.insert(_trafficdata);
    }
    
    /**
     * save travetime into database
     * 
     * @param _travelTime
     *            TravelTime
     * @exception SQLException
     * */
    public void save(TravelTime _travelTime) throws SQLException {
        insertDao.insert(_travelTime);
    }
    
    /**
     * save traveltime array into database
     * 
     * @param _travelTimes
     *            TravelTime[]
     * @exception SQLException
     * */
    public void save(TravelTime[] _travelTimes) throws SQLException {
        insertDao.insert(_travelTimes);
    }
    
    /**
     * save signboard display into db
     * 
     * @param equipID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @param which
     *            int
     * @exception SQLException
     * */
    public void saveGIS(String equipID, String bitmapDisplay, String textDisplay, int which) throws SQLException {
        String[] bitmaps = null;
        String[] texts = null;
        String[] bitmapsTLED = new String[1];
        
        switch (which) {
            case Constant.KPE_TID:
            case Constant.KPE_TVMS:
                bitmaps = ESignBoardHelper.getBitmaps(bitmapDisplay);
                texts = ESignBoardHelper.getTextDisplays(textDisplay);
                updateDao.updateMixed(equipID, bitmaps, texts, which);
                break;
            case Constant.KPE_AVMS:
            case Constant.KPE_EVMS:
                texts = ESignBoardHelper.getTextDisplays(textDisplay);
                updateDao.updateMessage(equipID, texts, which);
                break;
            case Constant.KPE_VSL:
            case Constant.KPE_TFS:
            case Constant.KPE_LUS:
            case Constant.MCE_LUSA:
            case Constant.MCE_LUSM:
            case Constant.MCE_TFSM:
            case Constant.MCE_VSLM:
            case Constant.MCE_VSLR:
                bitmaps = ESignBoardHelper.getBitmaps(bitmapDisplay);
                updateDao.updateGraphic(equipID, bitmaps, which);
                break;
            case Constant.KPE_TLED:
            case Constant.KPE_TCLS:
            case Constant.MCE_TCLM:
                bitmapDisplay.trim();
                if (bitmapDisplay.equalsIgnoreCase("1")) {
                    bitmapsTLED[0] = "1";
                } else if (bitmapDisplay.equalsIgnoreCase("0")) {
                    bitmapsTLED[0] = "0";
                    
                }
                updateDao.updateGraphic(equipID, bitmapsTLED, which);
                
                break;
            default:
                break;
        }
    }
    
    /**
     * save signboard status into db
     * 
     * @param equipID
     *            String
     * @param status
     *            String
     * @exception SQLException
     * */
    public void save(String equipID, String status) throws SQLException {
        int which = ESignBoardHelper.getSignBoardType(equipID);
        
        if (which == Constant.INVALID_TYPE) {
        	which = ESignBoardHelper.getSignBoardImageType(equipID);
        }
        
        BeanFactory.getUpdateDAO().update(equipID, status, which);
    }

}
