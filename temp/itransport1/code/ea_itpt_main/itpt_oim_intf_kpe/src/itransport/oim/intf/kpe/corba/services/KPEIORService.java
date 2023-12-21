package itransport.oim.intf.kpe.corba.services;

import itransport.library.corba.IORService;
import itransport.oim.intf.kpe.corba.server.ITKPEServer;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.utils.exception.IORServiceException;
import ITransportKPE.ITransport_KPE_Interface;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class KPEIORService extends IORService{
  public KPEIORService() throws IORServiceException{
    super(KPECorbaUtil.getKPEORB());
  }

  /**
   * destroy service
   *
   * @exception Exception
   * */
  public void destroy() throws Exception {
    this.shutdown();
    KPECorbaUtil.resetKPEORB();
  }

  /**
   * register naming service
   *
   * @exception IORServiceException
   * */
  public void register() throws IORServiceException {
    ITKPEServer serverImpl = BeanFactory.getITKPEServer();
    ITransport_KPE_Interface servant = serverImpl._this(KPECorbaUtil.getKPEORB());
    this.register(KPEProperties.getKpeInterfaceIor(), servant);
  }
}
