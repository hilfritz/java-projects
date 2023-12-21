package itransport.sim.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::corba::TEM_SIM
 * <li> <b>Repository Id</b> IDL:itransport/sim/corba/TEM_SIM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_SIM {
  ...
};
 * </pre>
 */
public class _TEM_SIMStub extends com.inprise.vbroker.CORBA.portable.ObjectImpl implements itransport.sim.corba.TEM_SIM {
  final public static java.lang.Class _opsClass = itransport.sim.corba.TEM_SIMOperations.class;

  public java.lang.String[] _ids () {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/sim/corba/TEM_SIM:1.0"
  };

  /**
   * <pre>
   *   boolean IS_IP (in long ir_id, in long ip_id, in long long gen_date,
                 in itransport.IPCmdList cmd_list, in long glideRelatedIPFlag);
   * </pre>
   */
  public boolean IS_IP (int ir_id, 
                        int ip_id, 
                        long gen_date, 
                        itransport.structIPCmd[] cmd_list, 
                        int glideRelatedIPFlag) {

    while (true) {
      if (!_is_local()) {
        org.omg.CORBA.portable.OutputStream _output = null;
        org.omg.CORBA.portable.InputStream  _input  = null;
        boolean _result;
        try {
          _output = this._request("IS_IP", true);
          _output.write_long((int)ir_id);
          _output.write_long((int)ip_id);
          _output.write_longlong((long)gen_date);
          itransport.IPCmdListHelper.write(_output, cmd_list);
          _output.write_long((int)glideRelatedIPFlag);
          _input = this._invoke(_output);
          _result = _input.read_boolean();
          return _result;
        }
        catch (org.omg.CORBA.portable.ApplicationException _exception) {
          java.lang.String _exception_id = _exception.getId();
          throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: " + _exception_id);
        }
        catch (org.omg.CORBA.NO_RESPONSE _vis_nm ) {
          if(_vis_nm.minor == (org.omg.CORBA.OMGVMCID.value | 99)) {
            return false;
          }
          throw _vis_nm;
        }
        catch (org.omg.CORBA.portable.RemarshalException _exception) {
          continue;
        }
        finally {
          this._releaseReply(_input);
        }
      } else {
        itransport.sim.corba.TEM_SIMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("IS_IP", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.sim.corba.TEM_SIMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
            _output.write_long((int)ir_id);
            _output.write_long((int)ip_id);
            _output.write_longlong((long)gen_date);
            itransport.IPCmdListHelper.write(_output, cmd_list);
            _output.write_long((int)glideRelatedIPFlag);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("IS_IP",_output.create_input_stream(),_vis_vbr));
            _input = _result_output.create_input_stream();

            _result = _input.read_boolean();

            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
            }
            return _result;
          } catch (java.lang.RuntimeException _vis_re) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
            }
            throw _vis_re;
          } catch (java.lang.Error _vis_err) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
            }
            throw _vis_err;
          } finally {
            _servant_postinvoke(_so);
            this._releaseReply(_input);
          }
        }
        try {
          boolean _ret = _self.IS_IP(ir_id, ip_id, gen_date, cmd_list, glideRelatedIPFlag);
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
          }
          return _ret;
        } catch (java.lang.RuntimeException _vis_re) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
          }
          throw _vis_re;
        } catch (java.lang.Error _vis_err) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
          }
          throw _vis_err;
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
                          in itransport.sim.SIMIRIPList tem_ip_list);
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
                                 itransport.sim.structSIMIRIP[] tem_ip_list) {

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
          itransport.sim.SIMIRIPListHelper.write(_output, tem_ip_list);
          _input = this._invoke(_output);
          _result = _input.read_boolean();
          return _result;
        }
        catch (org.omg.CORBA.portable.ApplicationException _exception) {
          java.lang.String _exception_id = _exception.getId();
          throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: " + _exception_id);
        }
        catch (org.omg.CORBA.NO_RESPONSE _vis_nm ) {
          if(_vis_nm.minor == (org.omg.CORBA.OMGVMCID.value | 99)) {
            return false;
          }
          throw _vis_nm;
        }
        catch (org.omg.CORBA.portable.RemarshalException _exception) {
          continue;
        }
        finally {
          this._releaseReply(_input);
        }
      } else {
        itransport.sim.corba.TEM_SIMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("IS_MSIMRequest", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.sim.corba.TEM_SIMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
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
            itransport.sim.SIMIRIPListHelper.write(_output, tem_ip_list);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("IS_MSIMRequest",_output.create_input_stream(),_vis_vbr));
            _input = _result_output.create_input_stream();

            _result = _input.read_boolean();

            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
            }
            return _result;
          } catch (java.lang.RuntimeException _vis_re) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
            }
            throw _vis_re;
          } catch (java.lang.Error _vis_err) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
            }
            throw _vis_err;
          } finally {
            _servant_postinvoke(_so);
            this._releaseReply(_input);
          }
        }
        try {
          boolean _ret = _self.IS_MSIMRequest(req_id, req_type, start_time, duration, 
                                              Range_length, linkid_list, irlength_list, 
                                              disttoupnode_list, zoneid_list, inc_list, 
                                              tem_ip_list);
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
          }
          return _ret;
        } catch (java.lang.RuntimeException _vis_re) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
          }
          throw _vis_re;
        } catch (java.lang.Error _vis_err) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
          }
          throw _vis_err;
        } finally {
          _servant_postinvoke(_so);
        }
      }
    }

  }

  /**
   * <pre>
   *   boolean IS_SIMRequest (in long req_id, in string req_type,
                         in long long start_time, in long duration,
                         in long Range_length, in string linkid_list,
                         in string irlength_list, in string disttoupnode_list,
                         in string zoneid_list, in itransport.structSIMIR inc,
                         in itransport.IPCmdList tem_ip);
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
                                itransport.structIPCmd[] tem_ip) {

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
          if (inc == null) {
            throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
          }
          itransport.structSIMIRHelper.write(_output, inc);
          itransport.IPCmdListHelper.write(_output, tem_ip);
          _input = this._invoke(_output);
          _result = _input.read_boolean();
          return _result;
        }
        catch (org.omg.CORBA.portable.ApplicationException _exception) {
          java.lang.String _exception_id = _exception.getId();
          throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: " + _exception_id);
        }
        catch (org.omg.CORBA.NO_RESPONSE _vis_nm ) {
          if(_vis_nm.minor == (org.omg.CORBA.OMGVMCID.value | 99)) {
            return false;
          }
          throw _vis_nm;
        }
        catch (org.omg.CORBA.portable.RemarshalException _exception) {
          continue;
        }
        finally {
          this._releaseReply(_input);
        }
      } else {
        itransport.sim.corba.TEM_SIMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("IS_SIMRequest", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.sim.corba.TEM_SIMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
            _output.write_long((int)req_id);
            _output.write_string((java.lang.String)req_type);
            _output.write_longlong((long)start_time);
            _output.write_long((int)duration);
            _output.write_long((int)Range_length);
            _output.write_string((java.lang.String)linkid_list);
            _output.write_string((java.lang.String)irlength_list);
            _output.write_string((java.lang.String)disttoupnode_list);
            _output.write_string((java.lang.String)zoneid_list);
            if (inc == null) {
              throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
            }
            itransport.structSIMIRHelper.write(_output, inc);
            itransport.IPCmdListHelper.write(_output, tem_ip);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("IS_SIMRequest",_output.create_input_stream(),_vis_vbr));
            _input = _result_output.create_input_stream();

            _result = _input.read_boolean();

            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
            }
            return _result;
          } catch (java.lang.RuntimeException _vis_re) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
            }
            throw _vis_re;
          } catch (java.lang.Error _vis_err) {
            if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
              ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
            }
            throw _vis_err;
          } finally {
            _servant_postinvoke(_so);
            this._releaseReply(_input);
          }
        }
        try {
          boolean _ret = _self.IS_SIMRequest(req_id, req_type, start_time, duration, 
                                             Range_length, linkid_list, irlength_list, 
                                             disttoupnode_list, zoneid_list, inc, 
                                             tem_ip);
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).normalCompletion();
          }
          return _ret;
        } catch (java.lang.RuntimeException _vis_re) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_re);
          }
          throw _vis_re;
        } catch (java.lang.Error _vis_err) {
          if (_so instanceof org.omg.CORBA.portable.ServantObjectExt) {
            ((org.omg.CORBA.portable.ServantObjectExt)_so).exceptionalCompletion((Throwable)_vis_err);
          }
          throw _vis_err;
        } finally {
          _servant_postinvoke(_so);
        }
      }
    }

  }

}
