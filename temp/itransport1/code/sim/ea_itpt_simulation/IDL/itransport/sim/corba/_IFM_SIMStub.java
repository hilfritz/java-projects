package itransport.sim.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ifm_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::corba::IFM_SIM
 * <li> <b>Repository Id</b> IDL:itransport/sim/corba/IFM_SIM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface IFM_SIM {
  ...
};
 * </pre>
 */
public class _IFM_SIMStub extends com.inprise.vbroker.CORBA.portable.ObjectImpl implements itransport.sim.corba.IFM_SIM {
  final public static java.lang.Class _opsClass = itransport.sim.corba.IFM_SIMOperations.class;

  public java.lang.String[] _ids () {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/sim/corba/IFM_SIM:1.0"
  };

  /**
   * <pre>
   *   boolean IS_SIMRequest (in long req_id, in string req_type,
                         in long long start_time, in long duration,
                         in long Range_length, in string linkid_list,
                         in string irlength_list, in string disttoupnode_list,
                         in string zoneid_list, in itransport.structSIMIR inc,
                         in itransport.IPCmdList ifm_ip);
   * </pre>
   */
  public boolean IS_SIMRequest (int req_id, 
                                java.lang.String req_type, 
                                long start_time, 
                                int duration, 
                                int Range_length, 
                                java.lang.String linkid_list, 
                                java.lang.String irlength_list, 
                                java.lang.String disttoupnode_list, 
                                java.lang.String zoneid_list, 
                                itransport.structSIMIR inc, 
                                itransport.structIPCmd[] ifm_ip) {

    while (true) {
    if (!_is_local()) {
      org.omg.CORBA.portable.OutputStream _output = null;
      org.omg.CORBA.portable.InputStream  _input  = null;
      boolean _result;
      try {
        _output = this._request("IS_SIMRequest", true);
        _output.write_long((int)req_id);
        _output.write_string((java.lang.String)req_type);
        _output.write_longlong((long)start_time);
        _output.write_long((int)duration);
        _output.write_long((int)Range_length);
        _output.write_string((java.lang.String)linkid_list);
        _output.write_string((java.lang.String)irlength_list);
        _output.write_string((java.lang.String)disttoupnode_list);
        _output.write_string((java.lang.String)zoneid_list);
        itransport.structSIMIRHelper.write(_output, inc);
        itransport.IPCmdListHelper.write(_output, ifm_ip);
        _input = this._invoke(_output);
        _result = _input.read_boolean();
        return _result;
      }
      catch (org.omg.CORBA.portable.ApplicationException _exception) {
        final org.omg.CORBA.portable.InputStream in = _exception.getInputStream();
        java.lang.String _exception_id = _exception.getId();
        throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: " + _exception_id);
      }
      catch (org.omg.CORBA.portable.RemarshalException _exception) {
        continue;
      }
      finally {
        this._releaseReply(_input);
      }
    } else {
      final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("IS_SIMRequest", _opsClass);
      if (_so == null) {
        continue;
      }
      final itransport.sim.corba.IFM_SIMOperations _self = (itransport.sim.corba.IFM_SIMOperations)_so.servant;
      try {
        boolean _ret = _self.IS_SIMRequest(req_id, req_type, start_time, duration, 
                                           Range_length, linkid_list, irlength_list, 
                                           disttoupnode_list, zoneid_list, inc, 
                                           ifm_ip);
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
        }
        return _ret;
      } catch (java.lang.RuntimeException re) {
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)re);
        }
        throw re;
      } catch (java.lang.Error err) {
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)err);
        }
        throw err;
      } finally {
        _servant_postinvoke(_so);
      }
    }
    }
  }

  /**
   * <pre>
   *   boolean IS_MSIMRequest (in long req_id, in string req_type,
                          in long long start_time, in long duration,
                          in long Range_length, in string linkid_list,
                          in string irlength_list,
                          in string disttoupnode_list, in string zoneid_list,
                          in itransport.sim.SIMIRList inc_list,
                          in itransport.sim.SIMIRIPList ifm_ip_list);
   * </pre>
   */
  public boolean IS_MSIMRequest (int req_id, 
                                 java.lang.String req_type, 
                                 long start_time, 
                                 int duration, 
                                 int Range_length, 
                                 java.lang.String linkid_list, 
                                 java.lang.String irlength_list, 
                                 java.lang.String disttoupnode_list, 
                                 java.lang.String zoneid_list, 
                                 itransport.structSIMIR[] inc_list, 
                                 itransport.sim.structSIMIRIP[] ifm_ip_list) {

    while (true) {
    if (!_is_local()) {
      org.omg.CORBA.portable.OutputStream _output = null;
      org.omg.CORBA.portable.InputStream  _input  = null;
      boolean _result;
      try {
        _output = this._request("IS_MSIMRequest", true);
        _output.write_long((int)req_id);
        _output.write_string((java.lang.String)req_type);
        _output.write_longlong((long)start_time);
        _output.write_long((int)duration);
        _output.write_long((int)Range_length);
        _output.write_string((java.lang.String)linkid_list);
        _output.write_string((java.lang.String)irlength_list);
        _output.write_string((java.lang.String)disttoupnode_list);
        _output.write_string((java.lang.String)zoneid_list);
        itransport.sim.SIMIRListHelper.write(_output, inc_list);
        itransport.sim.SIMIRIPListHelper.write(_output, ifm_ip_list);
        _input = this._invoke(_output);
        _result = _input.read_boolean();
        return _result;
      }
      catch (org.omg.CORBA.portable.ApplicationException _exception) {
        final org.omg.CORBA.portable.InputStream in = _exception.getInputStream();
        java.lang.String _exception_id = _exception.getId();
        throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: " + _exception_id);
      }
      catch (org.omg.CORBA.portable.RemarshalException _exception) {
        continue;
      }
      finally {
        this._releaseReply(_input);
      }
    } else {
      final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("IS_MSIMRequest", _opsClass);
      if (_so == null) {
        continue;
      }
      final itransport.sim.corba.IFM_SIMOperations _self = (itransport.sim.corba.IFM_SIMOperations)_so.servant;
      try {
        boolean _ret = _self.IS_MSIMRequest(req_id, req_type, start_time, duration, 
                                            Range_length, linkid_list, irlength_list, 
                                            disttoupnode_list, zoneid_list, inc_list, 
                                            ifm_ip_list);
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
        }
        return _ret;
      } catch (java.lang.RuntimeException re) {
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)re);
        }
        throw re;
      } catch (java.lang.Error err) {
        if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
          ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)err);
        }
        throw err;
      } finally {
        _servant_postinvoke(_so);
      }
    }
    }
  }

}
