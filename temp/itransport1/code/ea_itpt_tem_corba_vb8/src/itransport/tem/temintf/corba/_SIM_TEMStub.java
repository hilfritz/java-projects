package itransport.tem.temintf.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/sim_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::temintf::corba::SIM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/temintf/corba/SIM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface SIM_TEM {
  ...
};
 * </pre>
 */
public class _SIM_TEMStub extends com.inprise.vbroker.CORBA.portable.ObjectImpl implements itransport.tem.temintf.corba.SIM_TEM {
  final public static java.lang.Class _opsClass = itransport.tem.temintf.corba.SIM_TEMOperations.class;

  public java.lang.String[] _ids () {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tem/temintf/corba/SIM_TEM:1.0"
  };

  /**
   * <pre>
   *   boolean SI_IP_request (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean SI_IP_request (itransport.structTEMIR inc) {

    while (true) {
      if (!_is_local()) {
        org.omg.CORBA.portable.OutputStream _output = null;
        org.omg.CORBA.portable.InputStream  _input  = null;
        boolean _result;
        try {
          _output = this._request("SI_IP_request", true);
          if (inc == null) {
            throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
          }
          itransport.structTEMIRHelper.write(_output, inc);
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
        itransport.tem.temintf.corba.SIM_TEMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("SI_IP_request", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.tem.temintf.corba.SIM_TEMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
            if (inc == null) {
              throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
            }
            itransport.structTEMIRHelper.write(_output, inc);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("SI_IP_request",_output.create_input_stream(),_vis_vbr));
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
          boolean _ret = _self.SI_IP_request(inc);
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
   *   boolean SI_ActionPlanMOE (in long sim_id, in long long sim_end_time,
                            in float ave_speed, in long ave_delay,
                            in long ave_density, in long time_restore_los,
                            in itransport.StringList Road_Name);
   * </pre>
   */
  public boolean SI_ActionPlanMOE (int sim_id, 
                                   long sim_end_time, 
                                   float ave_speed, 
                                   int ave_delay, 
                                   int ave_density, 
                                   int time_restore_los, 
                                   java.lang.String[] Road_Name) {

    while (true) {
      if (!_is_local()) {
        org.omg.CORBA.portable.OutputStream _output = null;
        org.omg.CORBA.portable.InputStream  _input  = null;
        boolean _result;
        try {
          _output = this._request("SI_ActionPlanMOE", true);
          _output.write_long((int)sim_id);
          _output.write_longlong((long)sim_end_time);
          _output.write_float((float)ave_speed);
          _output.write_long((int)ave_delay);
          _output.write_long((int)ave_density);
          _output.write_long((int)time_restore_los);
          itransport.StringListHelper.write(_output, Road_Name);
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
        itransport.tem.temintf.corba.SIM_TEMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("SI_ActionPlanMOE", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.tem.temintf.corba.SIM_TEMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
            _output.write_long((int)sim_id);
            _output.write_longlong((long)sim_end_time);
            _output.write_float((float)ave_speed);
            _output.write_long((int)ave_delay);
            _output.write_long((int)ave_density);
            _output.write_long((int)time_restore_los);
            itransport.StringListHelper.write(_output, Road_Name);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("SI_ActionPlanMOE",_output.create_input_stream(),_vis_vbr));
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
          boolean _ret = _self.SI_ActionPlanMOE(sim_id, sim_end_time, ave_speed, 
                                                ave_delay, ave_density, time_restore_los, 
                                                Road_Name);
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
   *   boolean SI_EventImpact (in long sim_id, in long long sim_end_time,
                          in float ave_speed, in long ave_delay,
                          in long ave_density,
                          in itransport.StringList Road_Name,
                          in itransport.FloatList Q_Length);
   * </pre>
   */
  public boolean SI_EventImpact (int sim_id, 
                                 long sim_end_time, 
                                 float ave_speed, 
                                 int ave_delay, 
                                 int ave_density, 
                                 java.lang.String[] Road_Name, 
                                 float[] Q_Length) {

    while (true) {
      if (!_is_local()) {
        org.omg.CORBA.portable.OutputStream _output = null;
        org.omg.CORBA.portable.InputStream  _input  = null;
        boolean _result;
        try {
          _output = this._request("SI_EventImpact", true);
          _output.write_long((int)sim_id);
          _output.write_longlong((long)sim_end_time);
          _output.write_float((float)ave_speed);
          _output.write_long((int)ave_delay);
          _output.write_long((int)ave_density);
          itransport.StringListHelper.write(_output, Road_Name);
          itransport.FloatListHelper.write(_output, Q_Length);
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
        itransport.tem.temintf.corba.SIM_TEMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("SI_EventImpact", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.tem.temintf.corba.SIM_TEMOperations)_so.servant;
        } catch (java.lang.ClassCastException _vis_ce) {
          org.omg.CORBA.portable.OutputStream _output = null;
          org.omg.CORBA.portable.InputStream  _input  = null;
          boolean _result;

          try {
            _output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_output = _orb().create_output_stream();
            final org.omg.CORBA.portable.OutputStream _response_ex_output = _orb().create_output_stream();
            com.inprise.vbroker.orb.VBResponseHandler _vis_vbr = com.inprise.vbroker.orb.VBResponseHandler.getResponseHandler(_response_output,_response_ex_output);
            _output.write_long((int)sim_id);
            _output.write_longlong((long)sim_end_time);
            _output.write_float((float)ave_speed);
            _output.write_long((int)ave_delay);
            _output.write_long((int)ave_density);
            itransport.StringListHelper.write(_output, Road_Name);
            itransport.FloatListHelper.write(_output, Q_Length);
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("SI_EventImpact",_output.create_input_stream(),_vis_vbr));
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
          boolean _ret = _self.SI_EventImpact(sim_id, sim_end_time, ave_speed, 
                                              ave_delay, ave_density, Road_Name, 
                                              Q_Length);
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
