/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "dem_simIDL_s.h"
static ::CORBA::MethodDescription _sk_itransport_sim_demsim_corba_DEM_SIM_methods[] = {
  {"DS_Activated_IP", POA_itransport::sim::demsim::corba::DEM_SIM::_DS_Activated_IP},
  {"DS_IR_New", POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_New},
  {"DS_IR_Update", POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_Update},
  {"DS_IR_Finish", POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_Finish},
  {"DS_Ping", POA_itransport::sim::demsim::corba::DEM_SIM::_DS_Ping}
};

POA_itransport::sim::demsim::corba::DEM_SIM::DEM_SIM() {}
POA_itransport::sim::demsim::corba::DEM_SIM::~DEM_SIM() {}

const ::CORBA::TypeInfo POA_itransport::sim::demsim::corba::DEM_SIM::_skel_info(
 "itransport::sim::demsim::corba::DEM_SIM", NULL, (::CORBA::ULong) 5,
 _sk_itransport_sim_demsim_corba_DEM_SIM_methods         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::sim::demsim::corba::DEM_SIM::_type_info() const {
  return &_skel_info;
}

itransport::sim::demsim::corba::DEM_SIM_ptr POA_itransport::sim::demsim::corba::DEM_SIM::_this() {
  return (itransport::sim::demsim::corba::DEM_SIM *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::sim::demsim::corba::DEM_SIM::_desc()));
}

void *POA_itransport::sim::demsim::corba::DEM_SIM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::sim::demsim::corba::DEM_SIM * POA_itransport::sim::demsim::corba::DEM_SIM::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::sim::demsim::corba::DEM_SIM*)NULL;
  } else {
    return (DEM_SIM*)_obj->_safe_narrow(_skel_info);
  }
}

void POA_itransport::sim::demsim::corba::DEM_SIM::_DS_Activated_IP (void *_obj,
                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                    const char *_oper,
                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::demsim::corba::DEM_SIM *_impl = (POA_itransport::sim::demsim::corba::DEM_SIM*)_obj;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ip_id;
  ::CORBA::LongLong _local_activated_date;
  ::itransport::IPCmdList_var _local_ap_list;
    _vistrm >> _local_ir_id;

    _vistrm >> _local_ip_id;

    _vistrm >> _local_activated_date;

  _vistrm >> _local_ap_list;

::CORBA::Boolean _ret = _impl->DS_Activated_IP( _local_ir_id,  _local_ip_id,  _local_activated_date, 
                                                _local_ap_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_New (void *_obj,
                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                              const char *_oper,
                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::demsim::corba::DEM_SIM *_impl = (POA_itransport::sim::demsim::corba::DEM_SIM*)_obj;
  ::itransport::structSIMIR_var _local_inc;
  _vistrm >> _local_inc;
::CORBA::Boolean _ret = _impl->DS_IR_New( _local_inc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_Update (void *_obj,
                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                 const char *_oper,
                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::demsim::corba::DEM_SIM *_impl = (POA_itransport::sim::demsim::corba::DEM_SIM*)_obj;
  ::itransport::structSIMIR_var _local_inc;
  _vistrm >> _local_inc;
::CORBA::Boolean _ret = _impl->DS_IR_Update( _local_inc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::sim::demsim::corba::DEM_SIM::_DS_IR_Finish (void *_obj,
                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                 const char *_oper,
                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::demsim::corba::DEM_SIM *_impl = (POA_itransport::sim::demsim::corba::DEM_SIM*)_obj;
  ::CORBA::Long _local_ir_id;
    _vistrm >> _local_ir_id;

::CORBA::Boolean _ret = _impl->DS_IR_Finish( _local_ir_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::sim::demsim::corba::DEM_SIM::_DS_Ping (void *_obj,
                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                            const char *_oper,
                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::sim::demsim::corba::DEM_SIM *_impl = (POA_itransport::sim::demsim::corba::DEM_SIM*)_obj;
::CORBA::Boolean _ret = _impl->DS_Ping();
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

