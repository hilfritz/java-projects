/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "sim_ifmIDL_c.h"

itransport::ifm::ifmintf::corba::SIM_IFM_ptr itransport::ifm::ifmintf::corba::SIM_IFM_var::_duplicate(itransport::ifm::ifmintf::corba::SIM_IFM_ptr _p) {
  return itransport::ifm::ifmintf::corba::SIM_IFM::_duplicate(_p);
}

void
itransport::ifm::ifmintf::corba::SIM_IFM_var::_release(itransport::ifm::ifmintf::corba::SIM_IFM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::ifm::ifmintf::corba::SIM_IFM_var::SIM_IFM_var()
  : _ptr(itransport::ifm::ifmintf::corba::SIM_IFM::_nil()) {}

itransport::ifm::ifmintf::corba::SIM_IFM_var::SIM_IFM_var(itransport::ifm::ifmintf::corba::SIM_IFM_ptr _p)
  : _ptr(_p) {}

itransport::ifm::ifmintf::corba::SIM_IFM_var::SIM_IFM_var(const itransport::ifm::ifmintf::corba::SIM_IFM_var& _var)
  : _ptr(itransport::ifm::ifmintf::corba::SIM_IFM::_duplicate((itransport::ifm::ifmintf::corba::SIM_IFM_ptr) _var)) {}

itransport::ifm::ifmintf::corba::SIM_IFM_var::~SIM_IFM_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::ifm::ifmintf::corba::SIM_IFM_var&
itransport::ifm::ifmintf::corba::SIM_IFM_var::operator=(const itransport::ifm::ifmintf::corba::SIM_IFM_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::ifm::ifmintf::corba::SIM_IFM_var&
itransport::ifm::ifmintf::corba::SIM_IFM_var::operator=(itransport::ifm::ifmintf::corba::SIM_IFM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::ifm::ifmintf::corba::SIM_IFM_ptr& itransport::ifm::ifmintf::corba::SIM_IFM_var::out() {
  _release(_ptr);
  _ptr = (itransport::ifm::ifmintf::corba::SIM_IFM_ptr)NULL;
  return _ptr;
}

itransport::ifm::ifmintf::corba::SIM_IFM_ptr itransport::ifm::ifmintf::corba::SIM_IFM_var::_retn() {
  itransport::ifm::ifmintf::corba::SIM_IFM_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::ifm::ifmintf::corba::SIM_IFM_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::ifm::ifmintf::corba::_marshal_out(VISistream& _strm, itransport::ifm::ifmintf::corba::SIM_IFM_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::ifm::ifmintf::corba::_marshal_in(VISostream& _strm, const itransport::ifm::ifmintf::corba::SIM_IFM_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

void itransport::ifm::ifmintf::corba::_insert_into_any(::CORBA::Any& _a, const itransport::ifm::ifmintf::corba::SIM_IFM_var& _val) {
  _a <<= _val._ptr;
}

::CORBA::Boolean itransport::ifm::ifmintf::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::ifm::ifmintf::corba::SIM_IFM_var& _val) {
  return _a >>= _val.out();
}

// idl interface: itransport::ifm::ifmintf::corba::SIM_IFM
namespace itransport{ namespace ifm{ namespace ifmintf{ namespace corba{ 
  ::CORBA::TypeCode_ptr _tc_SIM_IFM = _tc_SIM_IFM_get();
}}}}
::CORBA::TypeCode_ptr itransport::ifm::ifmintf::corba::_tc_SIM_IFM_get() {
  if(itransport::ifm::ifmintf::corba::_tc_SIM_IFM) return itransport::ifm::ifmintf::corba::_tc_SIM_IFM;

  static VISNamedTypeCode s__tc_SIM_IFM(
   ::CORBA::tk_objref, (::CORBA::Boolean)1,
   "IDL:itransport/ifm/ifmintf/corba/SIM_IFM:1.0", "SIM_IFM");
  return &s__tc_SIM_IFM;
}
void itransport::ifm::ifmintf::corba::_insert_into_any(::CORBA::Any& _a, const itransport::ifm::ifmintf::corba::SIM_IFM_ptr _val) {
_a <<= (const ::CORBA::Object_ptr)_val;
}

::CORBA::Boolean itransport::ifm::ifmintf::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::ifm::ifmintf::corba::SIM_IFM_ptr& _val) {
  ::CORBA::Object_var _temp;
  ::CORBA::Boolean _result = (::CORBA::Boolean)0;
  if (_a >>= ::CORBA::Any::to_object(_temp.out())) {
    _val = itransport::ifm::ifmintf::corba::SIM_IFM::_narrow(_temp);
    _result = (_val != itransport::ifm::ifmintf::corba::SIM_IFM::_nil());
  }
  return _result;
}
itransport::ifm::ifmintf::corba::SIM_IFM::SIM_IFM() {}
itransport::ifm::ifmintf::corba::SIM_IFM::SIM_IFM(const SIM_IFM& ref) {}
itransport::ifm::ifmintf::corba::SIM_IFM::~SIM_IFM() {}

// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::ifm::ifmintf::corba::SIM_IFM_ops::_ops_info("itransport::ifm::ifmintf::corba::SIM_IFM_ops");
const VISOps_Info *itransport::ifm::ifmintf::corba::SIM_IFM_ops::_desc() { return &_ops_info; }
itransport::ifm::ifmintf::corba::SIM_IFM_ops_ptr itransport::ifm::ifmintf::corba::SIM_IFM_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::ifm::ifmintf::corba::SIM_IFM_ops::_nil();
  return (itransport::ifm::ifmintf::corba::SIM_IFM_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::ifm::ifmintf::corba::SIM_IFM::_class_info("itransport::ifm::ifmintf::corba::SIM_IFM",
                                                      "IDL:itransport/ifm/ifmintf/corba/SIM_IFM:1.0",
                                                      NULL,
                                                      itransport::ifm::ifmintf::corba::SIM_IFM::_factory,
                                                      NULL, 0, NULL, 0,
                                                      ::CORBA::Object::_desc(),
                                                      0L);

const ::CORBA::TypeInfo *itransport::ifm::ifmintf::corba::SIM_IFM::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::ifm::ifmintf::corba::SIM_IFM::_type_info() const {
  return &_class_info;
}

VISistream& itransport::ifm::ifmintf::corba::_marshal_out(VISistream& _strm, itransport::ifm::ifmintf::corba::SIM_IFM_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::ifm::ifmintf::corba::SIM_IFM::_desc());
   _obj = itransport::ifm::ifmintf::corba::SIM_IFM::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::ifm::ifmintf::corba::_marshal_in(VISostream& _strm, const itransport::ifm::ifmintf::corba::SIM_IFM_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::ifm::ifmintf::corba::SIM_IFM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::ifm::ifmintf::corba::SIM_IFM::_factory() {
  return new itransport::ifm::ifmintf::corba::SIM_IFM;
}

itransport::ifm::ifmintf::corba::SIM_IFM_ptr itransport::ifm::ifmintf::corba::SIM_IFM::_this() {
  return itransport::ifm::ifmintf::corba::SIM_IFM::_duplicate(this);
}

itransport::ifm::ifmintf::corba::SIM_IFM_ptr itransport::ifm::ifmintf::corba::SIM_IFM::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::ifm::ifmintf::corba::SIM_IFM::_nil())
    return itransport::ifm::ifmintf::corba::SIM_IFM::_nil();
  else
    return itransport::ifm::ifmintf::corba::SIM_IFM::_duplicate((itransport::ifm::ifmintf::corba::SIM_IFM_ptr)_obj->_safe_narrow(_class_info));
}

itransport::ifm::ifmintf::corba::SIM_IFM *itransport::ifm::ifmintf::corba::SIM_IFM::_bind(const char *_object_name,
                                                                                          const char *_host_name,
                                                                                          const ::CORBA::BindOptions *_opt,
                                                                                          ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/ifm/ifmintf/corba/SIM_IFM:1.0", _object_name,
_host_name, _opt, _orb);
  return SIM_IFM::_narrow(_obj);
}

itransport::ifm::ifmintf::corba::SIM_IFM *itransport::ifm::ifmintf::corba::SIM_IFM::_bind(const char *_poa_name,
                                                                                          const ::CORBA::OctetSequence& _id,
                                                                                          const char *_host_name,
                                                                                          const ::CORBA::BindOptions *_opt,
                                                                                          ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/ifm/ifmintf/corba/SIM_IFM:1.0", _poa_name, _id, _host_name,
   _opt, _orb);
  return SIM_IFM::_narrow(_obj);
}
::CORBA::Boolean itransport::ifm::ifmintf::corba::SIM_IFM::SI_EventImpact(::CORBA::Long _arg_sim_id ,
                                                                          ::CORBA::LongLong _arg_sim_end_time ,
                                                                          ::CORBA::Float _arg_ave_speed ,
                                                                          ::CORBA::Long _arg_ave_delay ,
                                                                          ::CORBA::Long _arg_ave_density ,
                                                                          const ::itransport::StringList& _arg_Road_Name ,
                                                                          const ::itransport::FloatList& _arg_Q_Length ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("SI_EventImpact");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::ifm::ifmintf::corba::SIM_IFM_ops*  _sim_ifm = itransport::ifm::ifmintf::corba::SIM_IFM_ops::_downcast(_servant);
      if (!_sim_ifm) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "SI_EventImpact");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _sim_ifm->SI_EventImpact(_arg_sim_id , _arg_sim_end_time ,
                                         _arg_ave_speed , _arg_ave_delay ,
                                         _arg_ave_density , _arg_Road_Name ,
                                         _arg_Q_Length );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "SI_EventImpact"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "SI_EventImpact");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("SI_EventImpact", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_sim_id;
    _ostrm << _arg_sim_end_time;
    _ostrm << _arg_ave_speed;
    _ostrm << _arg_ave_delay;
    _ostrm << _arg_ave_density;
    _ostrm << _arg_Road_Name;
    _ostrm << _arg_Q_Length;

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

::CORBA::Boolean itransport::ifm::ifmintf::corba::SIM_IFM::SI_ActionPlanMOE(::CORBA::Long _arg_sim_id ,
                                                                            ::CORBA::LongLong _arg_sim_end_time ,
                                                                            ::CORBA::Float _arg_ave_speed ,
                                                                            ::CORBA::Long _arg_ave_delay ,
                                                                            ::CORBA::Long _arg_ave_density ,
                                                                            ::CORBA::Long _arg_time_restore_los ,
                                                                            const ::itransport::StringList& _arg_Road_Name ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("SI_ActionPlanMOE");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::ifm::ifmintf::corba::SIM_IFM_ops*  _sim_ifm = itransport::ifm::ifmintf::corba::SIM_IFM_ops::_downcast(_servant);
      if (!_sim_ifm) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "SI_ActionPlanMOE");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _sim_ifm->SI_ActionPlanMOE(_arg_sim_id , _arg_sim_end_time ,
                                           _arg_ave_speed , _arg_ave_delay ,
                                           _arg_ave_density ,
                                           _arg_time_restore_los ,
                                           _arg_Road_Name );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "SI_ActionPlanMOE"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "SI_ActionPlanMOE");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("SI_ActionPlanMOE", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_sim_id;
    _ostrm << _arg_sim_end_time;
    _ostrm << _arg_ave_speed;
    _ostrm << _arg_ave_delay;
    _ostrm << _arg_ave_density;
    _ostrm << _arg_time_restore_los;
    _ostrm << _arg_Road_Name;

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

