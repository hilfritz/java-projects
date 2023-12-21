package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBMapper {
    private static final UDBSubMapperITPT2UMH _subMapperITPT2UMH = new UDBSubMapperITPT2UMH();
    private static final UDBSubMapperUMH2ITPT _subMapperUMH2ITPT = new UDBSubMapperUMH2ITPT();
    private static final UDBSubMapperGLTechAlarmDesc _subMapperGLTechAlarmDesc = new UDBSubMapperGLTechAlarmDesc();
    private static final UDBSubMapperOPE2FB _subMapperOPE2FB = new UDBSubMapperOPE2FB();

    private static ULogger _log = ULogger.getLogger(UDBMapper.class);
    
    private static UDBMapper _dbMapper = null;
    private static final Object _lockDBMapperInstance = new Object();

    private UDBMapper() {
    }

    public static UDBMapper getInstance() {
        synchronized(_lockDBMapperInstance) {
            if (_dbMapper == null)
                _dbMapper = new UDBMapper();
        }
        return _dbMapper;
    }

    public boolean mapStaticDataToITPT() {
        _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_UI_START);
        boolean res = _subMapperUMH2ITPT.mapStaticData();
        if (res)
            _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_UI_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_DBMAPPER_UI_FAIL);
        return res;
    }

    public boolean mapStaticDataToUMH() {
        _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_IU_START);
        boolean res = _subMapperITPT2UMH.mapStaticData();
        if (res)
            _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_IU_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_DBMAPPER_IU_FAIL);
        return res;
    }

    public boolean mapGLTechAlarmDesc() {
        _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_GLALARMDESC_START);
        boolean res = _subMapperGLTechAlarmDesc.mapStaticData();
        if (res)
            _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_GLALARMDESC_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_DBMAPPER_GLALARMDESC_FAIL);
        return res;
    }

    
//    public boolean mapOPEToFB() {
//        _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_OPEFB_START);
//        boolean res = _subMapperOPE2FB.mapStaticData();
//        if (res)
//            _log.debug( "", "", UConsts.ERRCODE_DBMAPPER_OPEFB_DONE);
//        else
//            _log.warn( "", "", UConsts.ERRCODE_DBMAPPER_OPEFB_FAIL);
//        return res;
//    }
}