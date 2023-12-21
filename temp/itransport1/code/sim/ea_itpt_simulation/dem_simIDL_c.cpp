/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "dem_simIDL_c.h"

itransport::sim::demsim::corba::DEM_SIM_ptr itransport::sim::demsim::corba::DEM_SIM_var::_duplicate(itransport::sim::demsim::corba::DEM_SIM_ptr _p) {
  return itransport::sim::demsim::corba::DEM_SIM::_duplicate(_p);
}

void
itransport::sim::demsim::corba::DEM_SIM_var::_release(itransport::sim::demsim::corba::DEM_SIM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::sim::demsim::corba::DEM_SIM_var::DEM_SIM_var()
  : _ptr(itransport::sim::demsim::corba::DEM_SIM::_nil()) {}

itransport::sim::demsim::corba::DEM_SIM_var::DEM_SIM_var(itransport::sim::demsim::corba::DEM_SIM_ptr _p)
  : _ptr(_p) {}

itransport::sim::demsim::corba::DEM_SIM_var::DEM_SIM_var(const itransport::sim::demsim::corba::DEM_SIM_var& _var)
  : _ptr(itransport::sim::demsim::corba::DEM_SIM::_duplicate((itransport::sim::demsim::corba::DEM_SIM_ptr) _var)) {}

itransport::sim::demsim::corba::DEM_SIM_var::~DEM_SIM_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::sim::demsim::corba::DEM_SIM_var&
itransport::sim::demsim::corba::DEM_SIM_var::operator=(const itransport::sim::demsim::corba::DEM_SIM_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::sim::demsim::corba::DEM_SIM_var&
itransport::sim::demsim::corba::DEM_SIM_var::operator=(itransport::sim::demsim::corba::DEM_SIM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::sim::demsim::corba::DEM_SIM_ptr& itransport::sim::demsim::corba::DEM_SIM_var::out() {
  _release(_ptr);
  _ptr = (itransport::sim::demsim::corba::DEM_SIM_ptr)NULL;
  return _ptr;
}

itransport::sim::demsim::corba::DEM_SIM_ptr itransport::sim::demsim::corba::DEM_SIM_var::_retn() {
  itransport::sim::demsim::corba::DEM_SIM_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::sim::demsim::corba::DEM_SIM_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::sim::demsim::corba::_marshal_out(VISistream& _strm, itransport::sim::demsim::corba::DEM_SIM_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::sim::demsim::corba::_marshal_in(VISostream& _strm, const itransport::sim::demsim::corba::DEM_SIM_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

void itransport::sim::demsim::corba::_insert_into_any(::CORBA::Any& _a, const itransport::sim::demsim::corba::DEM_SIM_var& _val) {
  _a <<= _val._ptr;
}

::CORBA::Boolean itransport::sim::demsim::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::demsim::corba::DEM_SIM_var& _val) {
  return _a >>= _val.out();
}

// idl interface: itransport::sim::demsim::corba::DEM_SIM
namespace itransport{ namespace sim{ namespace demsim{ namespace corba{ 
  ::CORBA::TypeCode_ptr _tc_DEM_SIM = _tc_DEM_SIM_get();
}}}}
::CORBA::TypeCode_ptr itransport::sim::demsim::corba::_tc_DEM_SIM_get() {
  if(itransport::sim::demsim::corba::_tc_DEM_SIM) return itransport::sim::demsim::corba::_tc_DEM_SIM;

  static VISNamedTypeCode s__tc_DEM_SIM(
   ::CORBA::tk_objref, (::CORBA::Boolean)1,
   "IDL:itransport/sim/demsim/corba/DEM_SIM:1.0", "DEM_SIM");
  return &s__tc_DEM_SIM;
}
void itransport::sim::demsim::corba::_insert_into_any(::CORBA::Any& _a, const itransport::sim::demsim::corba::DEM_SIM_ptr _val) {
_a <<= (const ::CORBA::Object_ptr)_val;
}

::CORBA::Boolean itransport::sim::demsim::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::demsim::corba::DEM_SIM_ptr& _val) {
  ::CORBA::Object_var _temp;
  ::CORBA::Boolean _result = (::CORBA::Boolean)0;
  if (_a >>= ::CORBA::Any::to_object(_temp.out())) {
    _val = itransport::sim::demsim::corba::DEM_SIM::_narrow(_temp);
    _result = (_val != itransport::sim::demsim::corba::DEM_SIM::_nil());
  }
  return _result;
}
itransport::sim::demsim::corba::DEM_SIM::DEM_SIM() {}
itransport::sim::demsim::corba::DEM_SIM::DEM_SIM(const DEM_SIM& ref) {}
itransport::sim::demsim::corba::DEM_SIM::~DEM_SIM() {}

// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::sim::demsim::corba::DEM_SIM_ops::_ops_info("itransport::sim::demsim::corba::DEM_SIM_ops");
const VISOps_Info *itransport::sim::demsim::corba::DEM_SIM_ops::_desc() { return &_ops_info; }
itransport::sim::demsim::corba::DEM_SIM_ops_ptr itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::sim::demsim::corba::DEM_SIM_ops::_nil();
  return (itransport::sim::demsim::corba::DEM_SIM_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::sim::demsim::corba::DEM_SIM::_class_info("itransport::sim::demsim::corba::DEM_SIM",
                                                     "IDL:itransport/sim/demsim/corba/DEM_SIM:1.0",
                                                     NULL,
                                                     itransport::sim::demsim::corba::DEM_SIM::_factory,
                                                     NULL, 0, NULL, 0,
                                                     ::CORBA::Object::_desc(),
                                                     0L);

const ::CORBA::TypeInfo *itransport::sim::demsim::corba::DEM_SIM::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::sim::demsim::corba::DEM_SIM::_type_info() const {
  return &_class_info;
}

VISistream& itransport::sim::demsim::corba::_marshal_out(VISistream& _strm, itransport::sim::demsim::corba::DEM_SIM_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::sim::demsim::corba::DEM_SIM::_desc());
   _obj = itransport::sim::demsim::corba::DEM_SIM::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::sim::demsim::corba::_marshal_in(VISostream& _strm, const itransport::sim::demsim::corba::DEM_SIM_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::sim::demsim::corba::DEM_SIM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::sim::demsim::corba::DEM_SIM::_factory() {
  return new itransport::sim::demsim::corba::DEM_SIM;
}

itransport::sim::demsim::corba::DEM_SIM_ptr itransport::sim::demsim::corba::DEM_SIM::_this() {
  return itransport::sim::demsim::corba::DEM_SIM::_duplicate(this);
}

itransport::sim::demsim::corba::DEM_SIM_ptr itransport::sim::demsim::corba::DEM_SIM::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::sim::demsim::corba::DEM_SIM::_nil())
    return itransport::sim::demsim::corba::DEM_SIM::_nil();
  else
    return itransport::sim::demsim::corba::DEM_SIM::_duplicate((itransport::sim::demsim::corba::DEM_SIM_ptr)_obj->_safe_narrow(_class_info));
}

itransport::sim::demsim::corba::DEM_SIM *itransport::sim::demsim::corba::DEM_SIM::_bind(const char *_object_name,
                                                                                        const char *_host_name,
                                                                                        const ::CORBA::BindOptions *_opt,
                                                                                        ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/sim/demsim/corba/DEM_SIM:1.0", _object_name,
_host_name, _opt, _orb);
  return DEM_SIM::_narrow(_obj);
}

itransport::sim::demsim::corba::DEM_SIM *itransport::sim::demsim::corba::DEM_SIM::_bind(const char *_poa_name,
                                                                                        const ::CORBA::OctetSequence& _id,
                                                                                        const char *_host_name,
                                                                                        const ::CORBA::BindOptions *_opt,
                                                                                        ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/sim/demsim/corba/DEM_SIM:1.0", _poa_name, _id, _host_name,
   _opt, _orb);
  return DEM_SIM::_narrow(_obj);
}
::CORBA::Boolean itransport::sim::demsim::corba::DEM_SIM::DS_Activated_IP(::CORBA::Long _arg_ir_id ,
                                                                          ::CORBA::Long _arg_ip_id ,
                                                                          ::CORBA::LongLong _arg_activated_date ,
                                                                          const ::itransport::IPCmdList& _arg_ap_list ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("DS_Activated_IP");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::demsim::corba::DEM_SIM_ops*  _dem_sim = itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(_servant);
      if (!_dem_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "DS_Activated_IP");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _dem_sim->DS_Activated_IP(_arg_ir_id , _arg_ip_id ,
                                          _arg_activated_date , _arg_ap_list );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "DS_Activated_IP"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "DS_Activated_IP");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("DS_Activated_IP", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ip_id;
    _ostrm << _arg_activated_date;
    _ostrm << _arg_ap_list;

    VISTRY {
      _ibuf = _invoke(_obuf);
      VISIFNOT_EXCEP
      break;
      VISEND_IFNOT_EXCEP
    } VISCATCH(VISRemarshal, _vis_except) { continue; } 
    VISEND_CATCH
    VISRETURN(return _ret;)
  }

  VISistream& _istrm = *VISistream::_downcast(_ibuf);
  _istrm >> _ret;

  return _ret;
}

::CORBA::Boolean itransport::sim::demsim::corba::DEM_SIM::DS_IR_New(const ::itransport::structSIMIR& _arg_inc ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("DS_IR_New");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::demsim::corba::DEM_SIM_ops*  _dem_sim = itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(_servant);
      if (!_dem_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "DS_IR_New");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _dem_sim->DS_IR_New(_arg_inc );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "DS_IR_New"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "DS_IR_New");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("DS_IR_New", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_inc;

    VISTRY {
      _ibuf = _invoke(_obuf);
      VISIFNOT_EXCEP
      break;
      VISEND_IFNOT_EXCEP
    } VISCATCH(VISRemarshal, _vis_except) { continue; } 
    VISEND_CATCH
    VISRETURN(return _ret;)
  }

  VISistream& _istrm = *VISistream::_downcast(_ibuf);
  _istrm >> _ret;
  return _ret;
}

::CORBA::Boolean itransport::sim::demsim::corba::DEM_SIM::DS_IR_Update(const ::itransport::structSIMIR& _arg_inc ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("DS_IR_Update");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::demsim::corba::DEM_SIM_ops*  _dem_sim = itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(_servant);
      if (!_dem_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "DS_IR_Update");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _dem_sim->DS_IR_Update(_arg_inc );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "DS_IR_Update"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "DS_IR_Update");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("DS_IR_Update", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_inc;

    VISTRY {
      _ibuf = _invoke(_obuf);
      VISIFNOT_EXCEP
      break;
      VISEND_IFNOT_EXCEP
    } VISCATCH(VISRemarshal, _vis_except) { continue; } 
    VISEND_CATCH
    VISRETURN(return _ret;)
  }

  VISistream& _istrm = *VISistream::_downcast(_ibuf);
  _istrm >> _ret;
  return _ret;
}

::CORBA::Boolean itransport::sim::demsim::corba::DEM_SIM::DS_IR_Finish(::CORBA::Long _arg_ir_id ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("DS_IR_Finish");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::demsim::corba::DEM_SIM_ops*  _dem_sim = itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(_servant);
      if (!_dem_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "DS_IR_Finish");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _dem_sim->DS_IR_Finish(_arg_ir_id );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "DS_IR_Finish"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "DS_IR_Finish");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("DS_IR_Finish", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_ir_id;

    VISTRY {
      _ibuf = _invoke(_obuf);
      VISIFNOT_EXCEP
      break;
      VISEND_IFNOT_EXCEP
    } VISCATCH(VISRemarshal, _vis_except) { continue; } 
    VISEND_CATCH
    VISRETURN(return _ret;)
  }

  VISistream& _istrm = *VISistream::_downcast(_ibuf);
  _istrm >> _ret;

  return _ret;
}

::CORBA::Boolean itransport::sim::demsim::corba::DEM_SIM::DS_Ping() {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("DS_Ping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::demsim::corba::DEM_SIM_ops*  _dem_sim = itransport::sim::demsim::corba::DEM_SIM_ops::_downcast(_servant);
      if (!_dem_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "DS_Ping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _dem_sim->DS_Ping();
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "DS_Ping"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "DS_Ping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("DS_Ping", 1);
    VISIF_EXCEP(return _ret;)

    VISTRY {
      _ibuf = _invoke(_obuf);
      VISIFNOT_EXCEP
      break;
      VISEND_IFNOT_EXCEP
    } VISCATCH(VISRemarshal, _vis_except) { continue; } 
    VISEND_CATCH
    VISRETURN(return _ret;)
  }

  VISistream& _istrm = *VISistream::_downcast(_ibuf);
  _istrm >> _ret;
  return _ret;
}

