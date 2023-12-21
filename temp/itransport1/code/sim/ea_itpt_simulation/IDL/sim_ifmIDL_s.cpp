/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "sim_ifmIDL_s.h"
static ::CORBA::MethodDescription _sk_itransport_ifm_ifmintf_corba_SIM_IFM_methods[] = {
  {"SI_EventImpact", POA_itransport::ifm::ifmintf::corba::SIM_IFM::_SI_EventImpact},
  {"SI_ActionPlanMOE", POA_itransport::ifm::ifmintf::corba::SIM_IFM::_SI_ActionPlanMOE}
};

POA_itransport::ifm::ifmintf::corba::SIM_IFM::SIM_IFM() {}
POA_itransport::ifm::ifmintf::corba::SIM_IFM::~SIM_IFM() {}

const ::CORBA::TypeInfo POA_itransport::ifm::ifmintf::corba::SIM_IFM::_skel_info(
 "itransport::ifm::ifmintf::corba::SIM_IFM", NULL, (::CORBA::ULong) 2,
 _sk_itransport_ifm_ifmintf_corba_SIM_IFM_methods         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::ifm::ifmintf::corba::SIM_IFM::_type_info() const {
  return &_skel_info;
}

itransport::ifm::ifmintf::corba::SIM_IFM_ptr POA_itransport::ifm::ifmintf::corba::SIM_IFM::_this() {
  return (itransport::ifm::ifmintf::corba::SIM_IFM *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::ifm::ifmintf::corba::SIM_IFM::_desc()));
}

void *POA_itransport::ifm::ifmintf::corba::SIM_IFM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::ifm::ifmintf::corba::SIM_IFM * POA_itransport::ifm::ifmintf::corba::SIM_IFM::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::ifm::ifmintf::corba::SIM_IFM*)NULL;
  } else {
    return (SIM_IFM*)_obj->_safe_narrow(_skel_info);
  }
}

void POA_itransport::ifm::ifmintf::corba::SIM_IFM::_SI_EventImpact (void *_obj,
                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                    const char *_oper,
                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::ifm::ifmintf::corba::SIM_IFM *_impl = (POA_itransport::ifm::ifmintf::corba::SIM_IFM*)_obj;
  ::CORBA::Long _local_sim_id;
  ::CORBA::LongLong _local_sim_end_time;
  ::CORBA::Float _local_ave_speed;
  ::CORBA::Long _local_ave_delay;
  ::CORBA::Long _local_ave_density;
  ::itransport::StringList_var _local_Road_Name;
  ::itransport::FloatList_var _local_Q_Length;
    _vistrm >> _local_sim_id;

    _vistrm >> _local_sim_end_time;

    _vistrm >> _local_ave_speed;

    _vistrm >> _local_ave_delay;

    _vistrm >> _local_ave_density;

  _vistrm >> _local_Road_Name;

  _vistrm >> _local_Q_Length;

::CORBA::Boolean _ret = _impl->SI_EventImpact( _local_sim_id,  _local_sim_end_time, 
                                               _local_ave_speed,  _local_ave_delay, 
                                               _local_ave_density,  _local_Road_Name, 
                                               _local_Q_Length);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::ifm::ifmintf::corba::SIM_IFM::_SI_ActionPlanMOE (void *_obj,
                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                      const char *_oper,
                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::ifm::ifmintf::corba::SIM_IFM *_impl = (POA_itransport::ifm::ifmintf::corba::SIM_IFM*)_obj;
  ::CORBA::Long _local_sim_id;
  ::CORBA::LongLong _local_sim_end_time;
  ::CORBA::Float _local_ave_speed;
  ::CORBA::Long _local_ave_delay;
  ::CORBA::Long _local_ave_density;
  ::CORBA::Long _local_time_restore_los;
  ::itransport::StringList_var _local_Road_Name;
    _vistrm >> _local_sim_id;

    _vistrm >> _local_sim_end_time;

    _vistrm >> _local_ave_speed;

    _vistrm >> _local_ave_delay;

    _vistrm >> _local_ave_density;

    _vistrm >> _local_time_restore_los;

  _vistrm >> _local_Road_Name;

::CORBA::Boolean _ret = _impl->SI_ActionPlanMOE( _local_sim_id,  _local_sim_end_time, 
                                                 _local_ave_speed,  _local_ave_delay, 
                                                 _local_ave_density,  _local_time_restore_los, 
                                                 _local_Road_Name);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

