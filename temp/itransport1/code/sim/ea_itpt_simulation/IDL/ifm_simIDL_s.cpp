/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "ifm_simIDL_s.h"
static ::CORBA::MethodDescription _sk_itransport_sim_corba_IFM_SIM_methods[] = {
  {"IS_SIMRequest", POA_itransport::sim::corba::IFM_SIM::_IS_SIMRequest},
  {"IS_MSIMRequest", POA_itransport::sim::corba::IFM_SIM::_IS_MSIMRequest}
};

POA_itransport::sim::corba::IFM_SIM::IFM_SIM() {}
POA_itransport::sim::corba::IFM_SIM::~IFM_SIM() {}

const ::CORBA::TypeInfo POA_itransport::sim::corba::IFM_SIM::_skel_info(
 "itransport::sim::corba::IFM_SIM", NULL, (::CORBA::ULong) 2,
 _sk_itransport_sim_corba_IFM_SIM_methods         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::sim::corba::IFM_SIM::_type_info() const {
  return &_skel_info;
}

itransport::sim::corba::IFM_SIM_ptr POA_itransport::sim::corba::IFM_SIM::_this() {
  return (itransport::sim::corba::IFM_SIM *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::sim::corba::IFM_SIM::_desc()));
}

void *POA_itransport::sim::corba::IFM_SIM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::sim::corba::IFM_SIM * POA_itransport::sim::corba::IFM_SIM::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::sim::corba::IFM_SIM*)NULL;
  } else {
    return (IFM_SIM*)_obj->_safe_narrow(_skel_info);
  }
}

void POA_itransport::sim::corba::IFM_SIM::_IS_SIMRequest (void *_obj,
                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                          const char *_oper,
                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::corba::IFM_SIM *_impl = (POA_itransport::sim::corba::IFM_SIM*)_obj;
  ::CORBA::Long _local_req_id;
  ::CORBA::String_var _local_req_type;
  ::CORBA::LongLong _local_start_time;
  ::CORBA::Long _local_duration;
  ::CORBA::Long _local_Range_length;
  ::CORBA::String_var _local_linkid_list;
  ::CORBA::String_var _local_irlength_list;
  ::CORBA::String_var _local_disttoupnode_list;
  ::CORBA::String_var _local_zoneid_list;
  ::itransport::structSIMIR_var _local_inc;
  ::itransport::IPCmdList_var _local_ifm_ip;
    _vistrm >> _local_req_id;

    _vistrm >> _local_req_type;

    _vistrm >> _local_start_time;

    _vistrm >> _local_duration;

    _vistrm >> _local_Range_length;

    _vistrm >> _local_linkid_list;

    _vistrm >> _local_irlength_list;

    _vistrm >> _local_disttoupnode_list;

    _vistrm >> _local_zoneid_list;

  _vistrm >> _local_inc;
  _vistrm >> _local_ifm_ip;

::CORBA::Boolean _ret = _impl->IS_SIMRequest( _local_req_id,  _local_req_type.in(), 
                                              _local_start_time,  _local_duration, 
                                              _local_Range_length,  _local_linkid_list.in(), 
                                              _local_irlength_list.in(),  _local_disttoupnode_list.in(), 
                                              _local_zoneid_list.in(),  _local_inc, 
                                              _local_ifm_ip);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::sim::corba::IFM_SIM::_IS_MSIMRequest (void *_obj,
                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                           const char *_oper,
                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::corba::IFM_SIM *_impl = (POA_itransport::sim::corba::IFM_SIM*)_obj;
  ::CORBA::Long _local_req_id;
  ::CORBA::String_var _local_req_type;
  ::CORBA::LongLong _local_start_time;
  ::CORBA::Long _local_duration;
  ::CORBA::Long _local_Range_length;
  ::CORBA::String_var _local_linkid_list;
  ::CORBA::String_var _local_irlength_list;
  ::CORBA::String_var _local_disttoupnode_list;
  ::CORBA::String_var _local_zoneid_list;
  ::itransport::sim::SIMIRList_var _local_inc_list;
  ::itransport::sim::SIMIRIPList_var _local_ifm_ip_list;
    _vistrm >> _local_req_id;

    _vistrm >> _local_req_type;

    _vistrm >> _local_start_time;

    _vistrm >> _local_duration;

    _vistrm >> _local_Range_length;

    _vistrm >> _local_linkid_list;

    _vistrm >> _local_irlength_list;

    _vistrm >> _local_disttoupnode_list;

    _vistrm >> _local_zoneid_list;

  _vistrm >> _local_inc_list;

  _vistrm >> _local_ifm_ip_list;

::CORBA::Boolean _ret = _impl->IS_MSIMRequest( _local_req_id,  _local_req_type.in(), 
                                               _local_start_time,  _local_duration, 
                                               _local_Range_length,  _local_linkid_list.in(), 
                                               _local_irlength_list.in(),  _local_disttoupnode_list.in(), 
                                               _local_zoneid_list.in(),  _local_inc_list, 
                                               _local_ifm_ip_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

