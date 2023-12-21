package itransport.tim.dem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_demIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::dem::corba::TEM_DEM
 * <li> <b>Repository Id</b> IDL:itransport/tim/dem/corba/TEM_DEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_DEM {
  ...
};
 * </pre>
 */
public class _TEM_DEMStub extends com.inprise.vbroker.CORBA.portable.ObjectImpl implements itransport.tim.dem.corba.TEM_DEM {
  final public static java.lang.Class _opsClass = itransport.tim.dem.corba.TEM_DEMOperations.class;

  public java.lang.String[] _ids () {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tim/dem/corba/TEM_DEM:1.0"
  };

  /**
   * <pre>
   *   boolean ID_IP (in long ir_id, in long ip_id, in long long gen_date,
                 in itransport.IPCmdList cmd_list, in long glideRelatedIPFlag);
   * </pre>
   */
  public boolean ID_IP (int ir_id, 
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
          _output = this._request("ID_IP", true);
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
        itransport.tim.dem.corba.TEM_DEMOperations _self = null;
        final org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("ID_IP", _opsClass);
        if (_so == null) {
          continue;
        }
        try {
          _self = (itransport.tim.dem.corba.TEM_DEMOperations)_so.servant;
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
            org.omg.CORBA.portable.OutputStream _result_output = (((org.omg.CORBA.portable.InvokeHandler)_so.servant)._invoke("ID_IP",_output.create_input_stream(),_vis_vbr));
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
          boolean _ret = _self.ID_IP(ir_id, ip_id, gen_date, cmd_list, glideRelatedIPFlag);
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
