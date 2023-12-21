/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_iw_interface_c.h"

itransport::oim::corba::IWOI_Constants_ptr itransport::oim::corba::IWOI_Constants_var::_duplicate(itransport::oim::corba::IWOI_Constants_ptr _p) {
  return itransport::oim::corba::IWOI_Constants::_duplicate(_p);
}

void
itransport::oim::corba::IWOI_Constants_var::_release(itransport::oim::corba::IWOI_Constants_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::oim::corba::IWOI_Constants_var::IWOI_Constants_var()
  : _ptr(itransport::oim::corba::IWOI_Constants::_nil()) {}

itransport::oim::corba::IWOI_Constants_var::IWOI_Constants_var(itransport::oim::corba::IWOI_Constants_ptr _p)
  : _ptr(_p) {}

itransport::oim::corba::IWOI_Constants_var::IWOI_Constants_var(const itransport::oim::corba::IWOI_Constants_var& _var)
  : _ptr(itransport::oim::corba::IWOI_Constants::_duplicate((itransport::oim::corba::IWOI_Constants_ptr) _var)) {}

itransport::oim::corba::IWOI_Constants_var::~IWOI_Constants_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::oim::corba::IWOI_Constants_var&
itransport::oim::corba::IWOI_Constants_var::operator=(const itransport::oim::corba::IWOI_Constants_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::oim::corba::IWOI_Constants_var&
itransport::oim::corba::IWOI_Constants_var::operator=(itransport::oim::corba::IWOI_Constants_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::oim::corba::IWOI_Constants_ptr& itransport::oim::corba::IWOI_Constants_var::out() {
  _release(_ptr);
  _ptr = (itransport::oim::corba::IWOI_Constants_ptr)NULL;
  return _ptr;
}

itransport::oim::corba::IWOI_Constants_ptr itransport::oim::corba::IWOI_Constants_var::_retn() {
  itransport::oim::corba::IWOI_Constants_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::oim::corba::IWOI_Constants_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::oim::corba::_marshal_out(VISistream& _strm, itransport::oim::corba::IWOI_Constants_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::oim::corba::_marshal_in(VISostream& _strm, const itransport::oim::corba::IWOI_Constants_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

// idl interface: itransport::oim::corba::IWOI_Constants
itransport::oim::corba::IWOI_Constants::IWOI_Constants() {}
itransport::oim::corba::IWOI_Constants::IWOI_Constants(const IWOI_Constants& ref) {}
itransport::oim::corba::IWOI_Constants::~IWOI_Constants() {}

const ::CORBA::Long itransport::oim::corba::IWOI_Constants::IR_Change_MainIR = 1;
const ::CORBA::Long itransport::oim::corba::IWOI_Constants::IR_Change_IRType = 2;
const ::CORBA::Long itransport::oim::corba::IWOI_Constants::IR_Change_IRPartner = 4;
const ::CORBA::Long itransport::oim::corba::IWOI_Constants::IR_Change_IRTow = 8;
// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::oim::corba::IWOI_Constants_ops::_ops_info("itransport::oim::corba::IWOI_Constants_ops");
const VISOps_Info *itransport::oim::corba::IWOI_Constants_ops::_desc() { return &_ops_info; }
itransport::oim::corba::IWOI_Constants_ops_ptr itransport::oim::corba::IWOI_Constants_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::oim::corba::IWOI_Constants_ops::_nil();
  return (itransport::oim::corba::IWOI_Constants_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::oim::corba::IWOI_Constants::_class_info("itransport::oim::corba::IWOI_Constants",
                                                    "IDL:itransport/oim/corba/IWOI_Constants:1.0",
                                                    NULL,
                                                    itransport::oim::corba::IWOI_Constants::_factory,
                                                    NULL, 0, NULL, 0,
                                                    ::CORBA::Object::_desc(),
                                                    0L);

const ::CORBA::TypeInfo *itransport::oim::corba::IWOI_Constants::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::oim::corba::IWOI_Constants::_type_info() const {
  return &_class_info;
}

VISistream& itransport::oim::corba::_marshal_out(VISistream& _strm, itransport::oim::corba::IWOI_Constants_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::oim::corba::IWOI_Constants::_desc());
   _obj = itransport::oim::corba::IWOI_Constants::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::oim::corba::_marshal_in(VISostream& _strm, const itransport::oim::corba::IWOI_Constants_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::oim::corba::IWOI_Constants::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::oim::corba::IWOI_Constants::_factory() {
  return new itransport::oim::corba::IWOI_Constants;
}

itransport::oim::corba::IWOI_Constants_ptr itransport::oim::corba::IWOI_Constants::_this() {
  return itransport::oim::corba::IWOI_Constants::_duplicate(this);
}

itransport::oim::corba::IWOI_Constants_ptr itransport::oim::corba::IWOI_Constants::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::oim::corba::IWOI_Constants::_nil())
    return itransport::oim::corba::IWOI_Constants::_nil();
  else
    return itransport::oim::corba::IWOI_Constants::_duplicate((itransport::oim::corba::IWOI_Constants_ptr)_obj->_safe_narrow(_class_info));
}

itransport::oim::corba::IWOI_Constants *itransport::oim::corba::IWOI_Constants::_bind(const char *_object_name,
                                                                                      const char *_host_name,
                                                                                      const ::CORBA::BindOptions *_opt,
                                                                                      ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/oim/corba/IWOI_Constants:1.0", _object_name,
_host_name, _opt, _orb);
  return IWOI_Constants::_narrow(_obj);
}

itransport::oim::corba::IWOI_Constants *itransport::oim::corba::IWOI_Constants::_bind(const char *_poa_name,
                                                                                      const ::CORBA::OctetSequence& _id,
                                                                                      const char *_host_name,
                                                                                      const ::CORBA::BindOptions *_opt,
                                                                                      ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/oim/corba/IWOI_Constants:1.0", _poa_name, _id, _host_name,
   _opt, _orb);
  return IWOI_Constants::_narrow(_obj);
}

itransport::oim::corba::OIE_IW_Event_ptr itransport::oim::corba::OIE_IW_Event_var::_duplicate(itransport::oim::corba::OIE_IW_Event_ptr _p) {
  return itransport::oim::corba::OIE_IW_Event::_duplicate(_p);
}

void
itransport::oim::corba::OIE_IW_Event_var::_release(itransport::oim::corba::OIE_IW_Event_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::oim::corba::OIE_IW_Event_var::OIE_IW_Event_var()
  : _ptr(itransport::oim::corba::OIE_IW_Event::_nil()) {}

itransport::oim::corba::OIE_IW_Event_var::OIE_IW_Event_var(itransport::oim::corba::OIE_IW_Event_ptr _p)
  : _ptr(_p) {}

itransport::oim::corba::OIE_IW_Event_var::OIE_IW_Event_var(const itransport::oim::corba::OIE_IW_Event_var& _var)
  : _ptr(itransport::oim::corba::OIE_IW_Event::_duplicate((itransport::oim::corba::OIE_IW_Event_ptr) _var)) {}

itransport::oim::corba::OIE_IW_Event_var::~OIE_IW_Event_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::oim::corba::OIE_IW_Event_var&
itransport::oim::corba::OIE_IW_Event_var::operator=(const itransport::oim::corba::OIE_IW_Event_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::oim::corba::OIE_IW_Event_var&
itransport::oim::corba::OIE_IW_Event_var::operator=(itransport::oim::corba::OIE_IW_Event_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::oim::corba::OIE_IW_Event_ptr& itransport::oim::corba::OIE_IW_Event_var::out() {
  _release(_ptr);
  _ptr = (itransport::oim::corba::OIE_IW_Event_ptr)NULL;
  return _ptr;
}

itransport::oim::corba::OIE_IW_Event_ptr itransport::oim::corba::OIE_IW_Event_var::_retn() {
  itransport::oim::corba::OIE_IW_Event_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::oim::corba::OIE_IW_Event_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::oim::corba::_marshal_out(VISistream& _strm, itransport::oim::corba::OIE_IW_Event_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::oim::corba::_marshal_in(VISostream& _strm, const itransport::oim::corba::OIE_IW_Event_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

// idl interface: itransport::oim::corba::OIE_IW_Event
itransport::oim::corba::OIE_IW_Event::OIE_IW_Event() {}
itransport::oim::corba::OIE_IW_Event::OIE_IW_Event(const OIE_IW_Event& ref) {}
itransport::oim::corba::OIE_IW_Event::~OIE_IW_Event() {}

const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_ADD = 1;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_MODIFY = 2;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_DELETE = 3;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_ADD = 5;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_MODIFY = 6;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_DELETE = 7;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RECIPIENT_ADD = 8;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RECIPIENT_MODIFY = 9;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RECIPIENT_DELETE = 10;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RECIPIENT_ADD_GROUP = 11;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RECIPIENT_DELETE_GROUP = 12;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_RGMAPPING = 13;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PIC_CODE_ADD = 14;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PIC_CODE_MODIFY = 15;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PIC_CODE_DELETE = 16;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_LIB_CATE_CHANGE = 17;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_LIB_MSG_CHANGE = 18;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_ZONE_LIST = 19;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::MAPPING_UPDATE_SA_DET = 20;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::MAPPING_UPDATE_WCS_LINK = 21;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::MAPPING_UPDATE_REGION_LIST = 22;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_EWAY_LIST = 23;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_IR_LABELS = 24;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_FAX_TEMPLATE = 25;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PTZ_LOCK = 26;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_EMAS = 32;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_GLIDE = 33;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_JEYE = 34;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_EMAS = 35;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_GLIDE = 36;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_JEYE = 37;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_EMAS = 38;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_GLIDE = 39;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_JEYE = 40;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_GLIDE = 41;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS = 42;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_GLIDE = 43;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_JEYE = 44;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_FALSE = 45;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS_WITHOUT_ACK = 46;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_GLIDE_WITHOUT_ACK = 47;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_JEYE_WITHOUT_ACK = 48;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_TTDTHRESHOLD_WITHOUT_ACK = 49;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_TTDTHRESHOLD = 50;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_TTDTHRESHOLD = 51;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_TTDTHRESHOLD = 52;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_TTDTHRESHOLD = 53;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_NEW = 143;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_NEW = 144;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_ACK = 146;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_ACK = 147;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_CLOSE = 149;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_CLOSE = 150;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_CLOSE_WITHOUT_ACK = 249;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_CLOSE_WITHOUT_ACK = 250;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_REPLACE = 251;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_REPLACE = 252;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_ALARM_LIST = 152;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_EMAS = 153;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_GLIDE = 154;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_AID = 155;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_EMAS = 156;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_GLIDE = 157;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_AID = 158;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_EMAS = 159;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_GLIDE = 160;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_AID = 161;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_EA = 162;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_EA = 163;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_EA = 164;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_ALERT_LIST = 62;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IR_KEY = 63;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IR_CLOSURE = 64;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IR_FINISH = 65;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IR_ANTICIPATED_TIMER = 66;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IR_SPEED = 166;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PP_SCHEDULE_TIMER = 67;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_JET_FAN_THRESHOLD = 800;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PP_RESPONSE_TRIGGERED = 68;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_SITE_LOCKLIST = 69;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_ALL_LOCKLIST = 70;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::EMAS_TRAFFIC_MEASURE = 71;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::EMAS_EQT_STATUS_LIST = 72;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::SYSTEM_PROBLEM = 73;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::EMAS_SYSTEM_PROBLEM = 173;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::SWITCH_TEM = 74;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::SWITCH_IW_GIS = 75;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::SWITCH_IW_GIS_DEM = 175;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::SWITCH_TO_PCM = 76;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TTD_THRESHOLD_UPDATE = 77;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TAGGED_EQT_EXISTENCE = 78;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFICE_MEASURE_FUSED_NOTIFY = 79;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RTATTRIBUTE_INFO = 80;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::RTATTRIBUTE_INFO_PCM = 81;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::IRELSID = 82;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::PMCS_MEASURE_INFO = 83;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::FIRE_PROCESS_BEGIN = 84;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::FIRE_PROCESS_END = 85;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::REFRESH_GIS = 86;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::HIS_IR_COMMENTS_UPDATE = 87;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_IR_LIST = 88;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_T3_TO_BEGIN = 89;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_T3_ENDED = 90;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_AID_STATUS_CHANGED = 91;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_IP_MANUAL = 92;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_AP_MANUAL = 93;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::NOTIFY_IP_WithGlideCmd = 94;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::EMAS_VMS_UPDATE = 95;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ST_COLOR_VMS_UPDATE = 96;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_OPE_STATUS = 501;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_EMAS = 502;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_GLIDE = 503;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_WAIT_EMAS = 504;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_WAIT_GLIDE = 505;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_FAILED_EMAS = 506;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_FAILED_GLIDE = 507;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_CANCEL_EMAS = 508;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_CANCEL_GLIDE = 509;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_STATIC_DATA_CHANGED = 510;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_NEW = 511;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_UPDATE = 512;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_REMOVE = 513;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_NEW = 514;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_UPDATE = 515;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_REMOVE = 516;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_EMASCALLIN_NEW = 517;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_EMASCALLIN_UPDATE = 518;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_NEW = 519;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_UPDATE = 520;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::MCE_SIGNBOARD_IMAGE = 529;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::KPE_IR_OPEN = 530;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::KPE_Equipment_Refresh = 531;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UPDATE_SEND_EXT_LINK = 532;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_JEYE = 533;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_PMCS = 534;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_FIRE = 535;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_THRESHOLD = 537;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_JEYECALLIN_NEW = 571;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_JEYECALLIN_UPDATE = 572;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_THRESHOLDCALLIN_NEW = 581;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_THRESHOLDCALLIN_UPDATE = 582;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_NEW = 601;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_UPDATE = 602;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_NEW = 611;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_UPDATE = 612;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_ST = 633;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_STCALLIN_NEW = 634;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_STCALLIN_UPDATE = 635;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_ST = 636;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_ST = 637;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ST = 638;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_ST = 639;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ST_WITHOUT_ACK = 640;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_ST = 641;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_ST = 642;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_ST = 643;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_NEW = 644;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_ACK = 645;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_CLOSE = 646;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_CLOSE_WITHOUT_ACK = 647;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_REPLACE = 648;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_STCALLIN_NEW = 649;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::READING_ALARM_STCALLIN_UPDATE = 650;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_READING_ALARM_SEND_SUCCESS_ST = 651;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ST_Equipment_Refresh = 655;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_ADD = 660;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_MODIFY = 661;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_DELETE = 662;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::ERS_Equipment_Refresh = 665;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_ERS = 666;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_ERS = 667;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_ERS = 668;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ERS = 669;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_ERS = 670;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ERS_WITHOUT_ACK = 671;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::EMAS_NO_RT_NEW = 675;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_EA = 680;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_EACALLIN_NEW = 681;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_EACALLIN_UPDATE = 682;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_EA = 683;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_EA = 684;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EA = 685;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_EA = 686;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EA_WITHOUT_ACK = 687;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_EA = 688;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_CVMS = 690;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_RVMS = 691;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_VMS1 = 692;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_VMS2 = 693;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_NEW = 700;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_UPDATE = 701;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_CLOSE = 702;
const ::CORBA::Long itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_ACK = 703;
// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::oim::corba::OIE_IW_Event_ops::_ops_info("itransport::oim::corba::OIE_IW_Event_ops");
const VISOps_Info *itransport::oim::corba::OIE_IW_Event_ops::_desc() { return &_ops_info; }
itransport::oim::corba::OIE_IW_Event_ops_ptr itransport::oim::corba::OIE_IW_Event_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::oim::corba::OIE_IW_Event_ops::_nil();
  return (itransport::oim::corba::OIE_IW_Event_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::oim::corba::OIE_IW_Event::_class_info("itransport::oim::corba::OIE_IW_Event",
                                                  "IDL:itransport/oim/corba/OIE_IW_Event:1.0",
                                                  NULL,
                                                  itransport::oim::corba::OIE_IW_Event::_factory,
                                                  NULL, 0, NULL, 0,
                                                  ::CORBA::Object::_desc(), 0L);

const ::CORBA::TypeInfo *itransport::oim::corba::OIE_IW_Event::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::oim::corba::OIE_IW_Event::_type_info() const {
  return &_class_info;
}

VISistream& itransport::oim::corba::_marshal_out(VISistream& _strm, itransport::oim::corba::OIE_IW_Event_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::oim::corba::OIE_IW_Event::_desc());
   _obj = itransport::oim::corba::OIE_IW_Event::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::oim::corba::_marshal_in(VISostream& _strm, const itransport::oim::corba::OIE_IW_Event_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::oim::corba::OIE_IW_Event::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::oim::corba::OIE_IW_Event::_factory() {
  return new itransport::oim::corba::OIE_IW_Event;
}

itransport::oim::corba::OIE_IW_Event_ptr itransport::oim::corba::OIE_IW_Event::_this() {
  return itransport::oim::corba::OIE_IW_Event::_duplicate(this);
}

itransport::oim::corba::OIE_IW_Event_ptr itransport::oim::corba::OIE_IW_Event::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::oim::corba::OIE_IW_Event::_nil())
    return itransport::oim::corba::OIE_IW_Event::_nil();
  else
    return itransport::oim::corba::OIE_IW_Event::_duplicate((itransport::oim::corba::OIE_IW_Event_ptr)_obj->_safe_narrow(_class_info));
}

itransport::oim::corba::OIE_IW_Event *itransport::oim::corba::OIE_IW_Event::_bind(const char *_object_name,
                                                                                  const char *_host_name,
                                                                                  const ::CORBA::BindOptions *_opt,
                                                                                  ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/oim/corba/OIE_IW_Event:1.0", _object_name,
_host_name, _opt, _orb);
  return OIE_IW_Event::_narrow(_obj);
}

itransport::oim::corba::OIE_IW_Event *itransport::oim::corba::OIE_IW_Event::_bind(const char *_poa_name,
                                                                                  const ::CORBA::OctetSequence& _id,
                                                                                  const char *_host_name,
                                                                                  const ::CORBA::BindOptions *_opt,
                                                                                  ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/oim/corba/OIE_IW_Event:1.0", _poa_name, _id, _host_name,
   _opt, _orb);
  return OIE_IW_Event::_narrow(_obj);
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr itransport::oim::oie::corba::IW_OIE_Interface_var::_duplicate(itransport::oim::oie::corba::IW_OIE_Interface_ptr _p) {
  return itransport::oim::oie::corba::IW_OIE_Interface::_duplicate(_p);
}

void
itransport::oim::oie::corba::IW_OIE_Interface_var::_release(itransport::oim::oie::corba::IW_OIE_Interface_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::oim::oie::corba::IW_OIE_Interface_var::IW_OIE_Interface_var()
  : _ptr(itransport::oim::oie::corba::IW_OIE_Interface::_nil()) {}

itransport::oim::oie::corba::IW_OIE_Interface_var::IW_OIE_Interface_var(itransport::oim::oie::corba::IW_OIE_Interface_ptr _p)
  : _ptr(_p) {}

itransport::oim::oie::corba::IW_OIE_Interface_var::IW_OIE_Interface_var(const itransport::oim::oie::corba::IW_OIE_Interface_var& _var)
  : _ptr(itransport::oim::oie::corba::IW_OIE_Interface::_duplicate((itransport::oim::oie::corba::IW_OIE_Interface_ptr) _var)) {}

itransport::oim::oie::corba::IW_OIE_Interface_var::~IW_OIE_Interface_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::oim::oie::corba::IW_OIE_Interface_var&
itransport::oim::oie::corba::IW_OIE_Interface_var::operator=(const itransport::oim::oie::corba::IW_OIE_Interface_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::oim::oie::corba::IW_OIE_Interface_var&
itransport::oim::oie::corba::IW_OIE_Interface_var::operator=(itransport::oim::oie::corba::IW_OIE_Interface_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr& itransport::oim::oie::corba::IW_OIE_Interface_var::out() {
  _release(_ptr);
  _ptr = (itransport::oim::oie::corba::IW_OIE_Interface_ptr)NULL;
  return _ptr;
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr itransport::oim::oie::corba::IW_OIE_Interface_var::_retn() {
  itransport::oim::oie::corba::IW_OIE_Interface_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::oim::oie::corba::IW_OIE_Interface_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::oim::oie::corba::_marshal_out(VISistream& _strm, itransport::oim::oie::corba::IW_OIE_Interface_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::oim::oie::corba::_marshal_in(VISostream& _strm, const itransport::oim::oie::corba::IW_OIE_Interface_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

// idl interface: itransport::oim::oie::corba::IW_OIE_Interface
itransport::oim::oie::corba::IW_OIE_Interface::IW_OIE_Interface() {}
itransport::oim::oie::corba::IW_OIE_Interface::IW_OIE_Interface(const IW_OIE_Interface& ref) {}
itransport::oim::oie::corba::IW_OIE_Interface::~IW_OIE_Interface() {}

// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::oim::oie::corba::IW_OIE_Interface_ops::_ops_info("itransport::oim::oie::corba::IW_OIE_Interface_ops");
const VISOps_Info *itransport::oim::oie::corba::IW_OIE_Interface_ops::_desc() { return &_ops_info; }
itransport::oim::oie::corba::IW_OIE_Interface_ops_ptr itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::oim::oie::corba::IW_OIE_Interface_ops::_nil();
  return (itransport::oim::oie::corba::IW_OIE_Interface_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::oim::oie::corba::IW_OIE_Interface::_class_info("itransport::oim::oie::corba::IW_OIE_Interface",
                                                           "IDL:itransport/oim/oie/corba/IW_OIE_Interface:1.0",
                                                           NULL,
                                                           itransport::oim::oie::corba::IW_OIE_Interface::_factory,
                                                           NULL, 0, NULL, 0,
                                                           ::CORBA::Object::_desc(),
                                                           0L);

const ::CORBA::TypeInfo *itransport::oim::oie::corba::IW_OIE_Interface::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::oim::oie::corba::IW_OIE_Interface::_type_info() const {
  return &_class_info;
}

VISistream& itransport::oim::oie::corba::_marshal_out(VISistream& _strm, itransport::oim::oie::corba::IW_OIE_Interface_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::oim::oie::corba::IW_OIE_Interface::_desc());
   _obj = itransport::oim::oie::corba::IW_OIE_Interface::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::oim::oie::corba::_marshal_in(VISostream& _strm, const itransport::oim::oie::corba::IW_OIE_Interface_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::oim::oie::corba::IW_OIE_Interface::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::oim::oie::corba::IW_OIE_Interface::_factory() {
  return new itransport::oim::oie::corba::IW_OIE_Interface;
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr itransport::oim::oie::corba::IW_OIE_Interface::_this() {
  return itransport::oim::oie::corba::IW_OIE_Interface::_duplicate(this);
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr itransport::oim::oie::corba::IW_OIE_Interface::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::oim::oie::corba::IW_OIE_Interface::_nil())
    return itransport::oim::oie::corba::IW_OIE_Interface::_nil();
  else
    return itransport::oim::oie::corba::IW_OIE_Interface::_duplicate((itransport::oim::oie::corba::IW_OIE_Interface_ptr)_obj->_safe_narrow(_class_info));
}

itransport::oim::oie::corba::IW_OIE_Interface *itransport::oim::oie::corba::IW_OIE_Interface::_bind(const char *_object_name,
                                                                                                    const char *_host_name,
                                                                                                    const ::CORBA::BindOptions *_opt,
                                                                                                    ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/oim/oie/corba/IW_OIE_Interface:1.0", _object_name,
_host_name, _opt, _orb);
  return IW_OIE_Interface::_narrow(_obj);
}

itransport::oim::oie::corba::IW_OIE_Interface *itransport::oim::oie::corba::IW_OIE_Interface::_bind(const char *_poa_name,
                                                                                                    const ::CORBA::OctetSequence& _id,
                                                                                                    const char *_host_name,
                                                                                                    const ::CORBA::BindOptions *_opt,
                                                                                                    ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/oim/oie/corba/IW_OIE_Interface:1.0", _poa_name, _id,
   _host_name, _opt, _orb);
  return IW_OIE_Interface::_narrow(_obj);
}
::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IWUser(::itransport::IWUserConfigStructSeq_out _arg_iw_user_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IWUser");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IWUser");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IWUser(_arg_iw_user_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IWUser", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IWUser", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IWUser");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IWUser", 1);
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
  _istrm >> _arg_iw_user_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IWFunc(::itransport::IWFuncConfigStructSeq_out _arg_iw_func_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IWFunc");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IWFunc");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IWFunc(_arg_iw_func_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IWFunc", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IWFunc", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IWFunc");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IWFunc", 1);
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
  _istrm >> _arg_iw_func_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IWUserProfile(::itransport::IWUserProfileConfigStructSeq_out _arg_profile_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IWUserProfile");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IWUserProfile");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IWUserProfile(_arg_profile_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IWUserProfile", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IWUserProfile", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IWUserProfile");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IWUserProfile", 1);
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
  _istrm >> _arg_profile_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_IWUser(const char* _arg_userid ,
                                                                           const ::itransport::IWUserConfigStruct& _arg_iw_user_info ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_IWUser");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_IWUser");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_IWUser(_arg_userid ,
                                                 _arg_iw_user_info );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_IWUser", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_IWUser", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_IWUser");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_IWUser", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_iw_user_info;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_IWUser(const char* _arg_userid ,
                                                                              const ::itransport::IWUserConfigStruct& _arg_iw_user_info ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_IWUser");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_IWUser");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_IWUser(_arg_userid ,
                                                    _arg_iw_user_info );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_IWUser", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_IWUser", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_IWUser");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_IWUser", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_iw_user_info;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_IWUser(const char* _arg_userid ,
                                                                              const char* _arg_iw_user_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_IWUser");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_IWUser");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_IWUser(_arg_userid ,
                                                    _arg_iw_user_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_IWUser", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_IWUser", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_IWUser");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_IWUser", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_iw_user_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_IWUserProfile(const char* _arg_userid ,
                                                                                  const ::itransport::IWUserProfileConfigStruct& _arg_profile_info ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_IWUserProfile");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_IWUserProfile");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_IWUserProfile(_arg_userid ,
                                                        _arg_profile_info );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_IWUserProfile", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_IWUserProfile", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_IWUserProfile");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_IWUserProfile", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_profile_info;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_IWUserProfile(const char* _arg_userid ,
                                                                                     const ::itransport::IWUserProfileConfigStruct& _arg_profile_info ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_IWUserProfile");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_IWUserProfile");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_IWUserProfile(_arg_userid ,
                                                           _arg_profile_info );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_IWUserProfile", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_IWUserProfile", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_IWUserProfile");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_IWUserProfile", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_profile_info;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_IWUserProfile(const char* _arg_userid ,
                                                                                     const char* _arg_profile_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_IWUserProfile");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_IWUserProfile");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_IWUserProfile(_arg_userid ,
                                                           _arg_profile_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_IWUserProfile", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_IWUserProfile", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_IWUserProfile");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_IWUserProfile", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_profile_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_TTDThreshold(::itransport::TTDThresholdStructSeq_out _arg_thrd_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_TTDThreshold");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_TTDThreshold");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_TTDThreshold(_arg_thrd_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_TTDThreshold", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_TTDThreshold", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_TTDThreshold");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_TTDThreshold", 1);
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
  _istrm >> _arg_thrd_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TTDThreshold(const char* _arg_eqt_id ,
                                                                                 ::itransport::TTDThresholdStruct_out _arg_thrd_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TTDThreshold");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TTDThreshold");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TTDThreshold(_arg_eqt_id ,
                                                       _arg_thrd_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TTDThreshold", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TTDThreshold", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TTDThreshold");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TTDThreshold", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

  _istrm >> _arg_thrd_lst;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_TTDThreshold(const char* _arg_userid ,
                                                                                    const char* _arg_eqt_id ,
                                                                                    const ::itransport::TTDThresholdStruct& _arg_thrd ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_TTDThreshold");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_TTDThreshold");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_TTDThreshold(_arg_userid ,
                                                          _arg_eqt_id ,
                                                          _arg_thrd );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_TTDThreshold", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_TTDThreshold", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_TTDThreshold");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_TTDThreshold", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eqt_id;
    _ostrm << _arg_thrd;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetFactor_TTDThreshold(::CORBA::Float_out _arg_max_factor ,
                                                                                       ::CORBA::Float_out _arg_min_factor ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetFactor_TTDThreshold");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetFactor_TTDThreshold");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetFactor_TTDThreshold(_arg_max_factor ,
                                                             _arg_min_factor );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetFactor_TTDThreshold", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetFactor_TTDThreshold", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetFactor_TTDThreshold");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetFactor_TTDThreshold", 1);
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
    _istrm >> _arg_max_factor;

    _istrm >> _arg_min_factor;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_VMSDefMsg(const char* _arg_eqt_id ,
                                                                              ::CORBA::String_out _arg_def_msg ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_VMSDefMsg");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_VMSDefMsg");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_VMSDefMsg(_arg_eqt_id ,
                                                    _arg_def_msg );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_VMSDefMsg", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_VMSDefMsg", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_VMSDefMsg");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_VMSDefMsg", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

    _istrm >> _arg_def_msg;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_VMSDefMsg_By_Eway(const char* _arg_vms_type ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::itransport::StringList_out _arg_eqt_id_lst ,
                                                                                      ::itransport::StringList_out _arg_def_msg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_VMSDefMsg_By_Eway");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_VMSDefMsg_By_Eway");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_VMSDefMsg_By_Eway(_arg_vms_type ,
                                                            _arg_eway_code ,
                                                            _arg_eqt_id_lst ,
                                                            _arg_def_msg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_VMSDefMsg_By_Eway", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_VMSDefMsg_By_Eway", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_VMSDefMsg_By_Eway");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_VMSDefMsg_By_Eway", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_vms_type;
    _ostrm << _arg_eway_code;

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

  _istrm >> _arg_eqt_id_lst;

  _istrm >> _arg_def_msg_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_VMSDefMsg(const char* _arg_userid ,
                                                                                 const char* _arg_eqt_id ,
                                                                                 const char* _arg_def_msg ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_VMSDefMsg");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_VMSDefMsg");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_VMSDefMsg(_arg_userid ,
                                                       _arg_eqt_id ,
                                                       _arg_def_msg );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_VMSDefMsg", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_VMSDefMsg", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_VMSDefMsg");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_VMSDefMsg", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eqt_id;
    _ostrm << _arg_def_msg;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_Recipients(::itransport::RecipientStructSeq_out _arg_recp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_Recipients");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_Recipients");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_Recipients(_arg_recp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_Recipients", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_Recipients", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_Recipients");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_Recipients", 1);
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
  _istrm >> _arg_recp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_RecipientGroups(::itransport::RecipientGroupStructSeq_out _arg_grp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_RecipientGroups");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_RecipientGroups");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_RecipientGroups(_arg_grp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_RecipientGroups", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_RecipientGroups", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_RecipientGroups");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_RecipientGroups", 1);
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
  _istrm >> _arg_grp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_RGMappings(::itransport::RGMappingStructSeq_out _arg_rg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_RGMappings");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_RGMappings");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_RGMappings(_arg_rg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_RGMappings", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_RGMappings", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_RGMappings");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_RGMappings", 1);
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
  _istrm >> _arg_rg_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_Recipient(const char* _arg_userid ,
                                                                              const ::itransport::RecipientStruct& _arg_recp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_Recipient");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_Recipient");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_Recipient(_arg_userid , _arg_recp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_Recipient", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_Recipient", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_Recipient");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_Recipient", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_recp;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_Recipient(const char* _arg_userid ,
                                                                                 const ::itransport::RecipientStruct& _arg_recp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_Recipient");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_Recipient");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_Recipient(_arg_userid ,
                                                       _arg_recp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_Recipient", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_Recipient", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_Recipient");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_Recipient", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_recp;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_Recipient(const char* _arg_userid ,
                                                                                 const char* _arg_recp_name ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_Recipient");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_Recipient");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_Recipient(_arg_userid ,
                                                       _arg_recp_name );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_Recipient", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_Recipient", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_Recipient");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_Recipient", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_recp_name;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_RecipientGroup(const char* _arg_userid ,
                                                                                   const ::itransport::RecipientGroupStruct& _arg_rg ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_RecipientGroup");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_RecipientGroup");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_RecipientGroup(_arg_userid ,
                                                         _arg_rg );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_RecipientGroup", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_RecipientGroup", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_RecipientGroup");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_RecipientGroup", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_rg;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_RecipientGroup(const char* _arg_userid ,
                                                                                      const char* _arg_grp_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_RecipientGroup");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_RecipientGroup");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_RecipientGroup(_arg_userid ,
                                                            _arg_grp_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_RecipientGroup", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_RecipientGroup", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_RecipientGroup");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_RecipientGroup", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_grp_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_RGMapping(const char* _arg_userid ,
                                                                                     const ::itransport::RGMappingStructSeq& _arg_rg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_RGMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_RGMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_RGMapping(_arg_userid ,
                                                           _arg_rg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_RGMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_RGMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_RGMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_RGMapping", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_rg_lst;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_PicCode(::itransport::PicCodeStructSeq_out _arg_picc_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_PicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_PicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_PicCode(_arg_picc_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_PicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_PicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_PicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_PicCode", 1);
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
  _istrm >> _arg_picc_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_PicCode(const char* _arg_userid ,
                                                                            const ::itransport::PicCodeStruct& _arg_picc ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_PicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_PicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_PicCode(_arg_userid , _arg_picc );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_PicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_PicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_PicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_PicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_picc;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_PicCode(const char* _arg_userid ,
                                                                               const ::itransport::PicCodeStruct& _arg_picc ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_PicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_PicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_PicCode(_arg_userid , _arg_picc );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_PicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_PicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_PicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_PicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_picc;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_PicCode(const char* _arg_userid ,
                                                                               ::CORBA::Short _arg_code_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_PicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_PicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_PicCode(_arg_userid ,
                                                     _arg_code_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_PicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_PicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_PicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_PicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_code_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_VmsMsgCate(::itransport::VMSMsgCateStructSeq_out _arg_cate_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_VmsMsgCate");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_VmsMsgCate");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_VmsMsgCate(_arg_cate_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_VmsMsgCate", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_VmsMsgCate", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_VmsMsgCate");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_VmsMsgCate", 1);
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
  _istrm >> _arg_cate_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TIDLibrary(::CORBA::Short _arg_eway_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_TID_Seq_out _arg_tidseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TIDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TIDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TIDLibrary(_arg_eway_code ,
                                                     _arg_cate , _arg_tidseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TIDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TIDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TIDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TIDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tidseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TMDLibrary(::CORBA::Short _arg_eway_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_TMD_Seq_out _arg_tmdseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TMDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TMDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TMDLibrary(_arg_eway_code ,
                                                     _arg_cate , _arg_tmdseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TMDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TMDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TMDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TMDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tmdseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TEDLibrary(::CORBA::Short _arg_eway_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_TED_Seq_out _arg_tedseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TEDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TEDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TEDLibrary(_arg_eway_code ,
                                                     _arg_cate , _arg_tedseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TEDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TEDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TEDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TEDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tedseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TTDLibrary(::CORBA::Short _arg_eway_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_TTD_Seq_out _arg_ttdseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TTDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TTDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TTDLibrary(_arg_eway_code ,
                                                     _arg_cate , _arg_ttdseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TTDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TTDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TTDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TTDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_ttdseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_VMSCategory(const char* _arg_userid ,
                                                                                const char* _arg_cate_name ,
                                                                                ::CORBA::Long_out _arg_cate_lbl ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_VMSCategory");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_VMSCategory");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_VMSCategory(_arg_userid ,
                                                      _arg_cate_name ,
                                                      _arg_cate_lbl );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_VMSCategory", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_VMSCategory", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_VMSCategory");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_VMSCategory", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_cate_name;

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

    _istrm >> _arg_cate_lbl;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Rename_VMSCategory(const char* _arg_userid ,
                                                                                   ::CORBA::Long _arg_cate_lbl ,
                                                                                   const char* _arg_cate_name ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Rename_VMSCategory");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Rename_VMSCategory");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Rename_VMSCategory(_arg_userid ,
                                                         _arg_cate_lbl ,
                                                         _arg_cate_name );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Rename_VMSCategory", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Rename_VMSCategory", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Rename_VMSCategory");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Rename_VMSCategory", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_cate_lbl;
    _ostrm << _arg_cate_name;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_VMSCategory(const char* _arg_userid ,
                                                                                   ::CORBA::Long _arg_cate_lbl ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_VMSCategory");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_VMSCategory");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_VMSCategory(_arg_userid ,
                                                         _arg_cate_lbl );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_VMSCategory", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_VMSCategory", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_VMSCategory");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_VMSCategory", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_cate_lbl;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_TIDLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_TID_Seq& _arg_tidseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_TIDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_TIDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_TIDLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_tidseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_TIDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_TIDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_TIDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_TIDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tidseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_TMDLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_TMD_Seq& _arg_tmdseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_TMDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_TMDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_TMDLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_tmdseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_TMDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_TMDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_TMDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_TMDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tmdseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_TEDLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_TED_Seq& _arg_tedseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_TEDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_TEDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_TEDLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_tedseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_TEDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_TEDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_TEDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_TEDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tedseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_TTDLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_TTD_Seq& _arg_ttdseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_TTDLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_TTDLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_TTDLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_ttdseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_TTDLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_TTDLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_TTDLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_TTDLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_ttdseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Import_VMSLibrary(const char* _arg_userid ,
                                                                                  const ::itransport::StringSeq& _arg_msg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Import_VMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Import_VMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Import_VMSLibrary(_arg_userid ,
                                                        _arg_msg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Import_VMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Import_VMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Import_VMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Import_VMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_msg_lst;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Export_VMSLibrary(const char* _arg_userid ,
                                                                                  ::itransport::StringSeq_out _arg_msg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Export_VMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Export_VMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Export_VMSLibrary(_arg_userid ,
                                                        _arg_msg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Export_VMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Export_VMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Export_VMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Export_VMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

  _istrm >> _arg_msg_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_Eway(::itransport::EWayConfigStructSeq_out _arg_eway_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_Eway");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_Eway");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_Eway(_arg_eway_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_Eway", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_Eway", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_Eway");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_Eway", 1);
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
  _istrm >> _arg_eway_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_GlideRegion(::itransport::RegionStructSeq_out _arg_reg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_GlideRegion");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_GlideRegion");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_GlideRegion(_arg_reg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_GlideRegion", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_GlideRegion", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_GlideRegion");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_GlideRegion", 1);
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
  _istrm >> _arg_reg_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_GlideSite(::itransport::GlideSiteStructSeq_out _arg_site_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_GlideSite");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_GlideSite");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_GlideSite(_arg_site_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_GlideSite", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_GlideSite", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_GlideSite");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_GlideSite", 1);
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
  _istrm >> _arg_site_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_EmasEquipMapping(::itransport::EmasEqtLinkMappingStructSeq_out _arg_wcs_link_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_EmasEquipMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_EmasEquipMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_EmasEquipMapping(_arg_wcs_link_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_EmasEquipMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_EmasEquipMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_EmasEquipMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_EmasEquipMapping", 1);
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
  _istrm >> _arg_wcs_link_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_GlideDetLinkMapping(::CORBA::Long _arg_site_id ,
                                                                                        ::CORBA::Short _arg_det_id ,
                                                                                        ::CORBA::Long_out _arg_link_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_GlideDetLinkMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_GlideDetLinkMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_GlideDetLinkMapping(_arg_site_id ,
                                                              _arg_det_id ,
                                                              _arg_link_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_GlideDetLinkMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_GlideDetLinkMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_GlideDetLinkMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_GlideDetLinkMapping", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_site_id;
    _ostrm << _arg_det_id;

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

    _istrm >> _arg_link_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_SaDetMapping(::itransport::GlideSaDetMappingStructSeq_out _arg_sa_det_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_SaDetMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_SaDetMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_SaDetMapping(_arg_sa_det_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_SaDetMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_SaDetMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_SaDetMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_SaDetMapping", 1);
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
  _istrm >> _arg_sa_det_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_Zone(::itransport::ZoneStructSeq_out _arg_zone_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_Zone");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_Zone");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_Zone(_arg_zone_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_Zone", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_Zone", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_Zone");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_Zone", 1);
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
  _istrm >> _arg_zone_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_ZoneCoverage(::itransport::ZoneCoverageSeq_out _arg_zone_coverage_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_ZoneCoverage");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_ZoneCoverage");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_ZoneCoverage(_arg_zone_coverage_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_ZoneCoverage", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_ZoneCoverage", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_ZoneCoverage");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_ZoneCoverage", 1);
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
  _istrm >> _arg_zone_coverage_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_EqtZone(const char* _arg_eqt_id ,
                                                                            ::CORBA::Octet_out _arg_zone_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_EqtZone");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_EqtZone");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_EqtZone(_arg_eqt_id , _arg_zone_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_EqtZone", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_EqtZone", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_EqtZone");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_EqtZone", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

    _istrm >> _arg_zone_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_NodeZone(::CORBA::Long _arg_node_id ,
                                                                             ::CORBA::Octet_out _arg_zone_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_NodeZone");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_NodeZone");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_NodeZone(_arg_node_id ,
                                                   _arg_zone_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_NodeZone", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_NodeZone", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_NodeZone");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_NodeZone", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_node_id;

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

    _istrm >> _arg_zone_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_FireAreaList(::itransport::StringList_out _arg_fire_area_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_FireAreaList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_FireAreaList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_FireAreaList(_arg_fire_area_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_FireAreaList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_FireAreaList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_FireAreaList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_FireAreaList", 1);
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
  _istrm >> _arg_fire_area_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_FireAreaPlanMapping(::itransport::FireAreaPlanMappingSeq_out _arg_fire_area_plan_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_FireAreaPlanMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_FireAreaPlanMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_FireAreaPlanMapping(_arg_fire_area_plan_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_FireAreaPlanMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_FireAreaPlanMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_FireAreaPlanMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_FireAreaPlanMapping", 1);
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
  _istrm >> _arg_fire_area_plan_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IrLabelData(::itransport::IR_Label _arg_lbl_type ,
                                                                                      ::CORBA::Any_out _arg_lbl_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IrLabelData");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IrLabelData");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IrLabelData(_arg_lbl_type ,
                                                            _arg_lbl_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IrLabelData", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IrLabelData", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IrLabelData");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IrLabelData", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << (CORBA::ULong)_arg_lbl_type;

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
    _istrm >> _arg_lbl_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_IrLabelData(const char* _arg_userid ,
                                                                                       ::itransport::IR_Label _arg_lbl_type ,
                                                                                       const ::CORBA::Any& _arg_lbl_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_IrLabelData");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_IrLabelData");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_IrLabelData(_arg_userid ,
                                                             _arg_lbl_type ,
                                                             _arg_lbl_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_IrLabelData", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_IrLabelData", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_IrLabelData");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_IrLabelData", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << (CORBA::ULong)_arg_lbl_type;
    _ostrm << _arg_lbl_lst;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_FaxTempl(const char* _arg_templ_type ,
                                                                             ::itransport::FaxIrItemStructSeq_out _arg_fax_itm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_FaxTempl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_FaxTempl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_FaxTempl(_arg_templ_type ,
                                                   _arg_fax_itm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_FaxTempl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_FaxTempl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_FaxTempl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_FaxTempl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_templ_type;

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

  _istrm >> _arg_fax_itm_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Update_FaxTempl(const char* _arg_userid ,
                                                                                const char* _arg_templ_type ,
                                                                                const ::itransport::FaxIrItemStructSeq& _arg_fax_itm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Update_FaxTempl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Update_FaxTempl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Update_FaxTempl(_arg_userid ,
                                                      _arg_templ_type ,
                                                      _arg_fax_itm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Update_FaxTempl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Update_FaxTempl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Update_FaxTempl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Update_FaxTempl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_templ_type;
    _ostrm << _arg_fax_itm_lst;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_PTZLockStatus(::itransport::StringSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_PTZLockStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_PTZLockStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_PTZLockStatus(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_PTZLockStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_PTZLockStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_PTZLockStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_PTZLockStatus", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Set_PTZLockStatus(const char* _arg_userid ,
                                                                                  const char* _arg_eqt_id ,
                                                                                  ::CORBA::Short _arg_lock_stat ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Set_PTZLockStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Set_PTZLockStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Set_PTZLockStatus(_arg_userid ,
                                                        _arg_eqt_id ,
                                                        _arg_lock_stat );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Set_PTZLockStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Set_PTZLockStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Set_PTZLockStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Set_PTZLockStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eqt_id;
    _ostrm << _arg_lock_stat;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_CyclePlans(const char* _arg_region ,
                                                                                     ::CORBA::UShort _arg_ss_no ,
                                                                                     ::itransport::CyclePlanStructSeq_out _arg_cp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_CyclePlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_CyclePlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_CyclePlans(_arg_region ,
                                                           _arg_ss_no ,
                                                           _arg_cp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_CyclePlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_CyclePlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_CyclePlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_CyclePlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_region;
    _ostrm << _arg_ss_no;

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

  _istrm >> _arg_cp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_SplitPlans(::CORBA::UShort _arg_site_id ,
                                                                                     ::itransport::SiteSplitPlanStruct_out _arg_sp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_SplitPlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_SplitPlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_SplitPlans(_arg_site_id ,
                                                           _arg_sp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_SplitPlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_SplitPlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_SplitPlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_SplitPlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_site_id;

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

  _istrm >> _arg_sp_lst;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_LinkPlans(const char* _arg_region ,
                                                                                    ::CORBA::UShort _arg_ss_no ,
                                                                                    ::itransport::LinkPlanStructSeq_out _arg_lp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_LinkPlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_LinkPlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_LinkPlans(_arg_region ,
                                                          _arg_ss_no ,
                                                          _arg_lp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_LinkPlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_LinkPlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_LinkPlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_LinkPlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_region;
    _ostrm << _arg_ss_no;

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

  _istrm >> _arg_lp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_SiteOffsetPlans(::CORBA::UShort _arg_site_id ,
                                                                                          ::itransport::SiteOffsetPlanStructSeq_out _arg_site_op_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_SiteOffsetPlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_SiteOffsetPlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_SiteOffsetPlans(_arg_site_id ,
                                                                _arg_site_op_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_SiteOffsetPlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_SiteOffsetPlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_SiteOffsetPlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_SiteOffsetPlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_site_id;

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

  _istrm >> _arg_site_op_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_SSOffsetPlans(const char* _arg_region ,
                                                                                        ::CORBA::UShort _arg_ss_no ,
                                                                                        ::itransport::SSOffsetPlanStructSeq_out _arg_ss_op_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_SSOffsetPlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_SSOffsetPlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_SSOffsetPlans(_arg_region ,
                                                              _arg_ss_no ,
                                                              _arg_ss_op_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_SSOffsetPlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_SSOffsetPlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_SSOffsetPlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_SSOffsetPlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_region;
    _ostrm << _arg_ss_no;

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

  _istrm >> _arg_ss_op_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_JEyeCamList(::itransport::JEyeCamInfoStructSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_JEyeCamList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_JEyeCamList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_JEyeCamList(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_JEyeCamList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_JEyeCamList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_JEyeCamList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_JEyeCamList", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_EqtStatus(const char* _arg_eqt_id ,
                                                                              ::CORBA::Any_out _arg_status ,
                                                                              ::itransport::Equip_AckStatus_Seq_out _arg_ackSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_EqtStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_EqtStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_EqtStatus(_arg_eqt_id ,
                                                    _arg_status , _arg_ackSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_EqtStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_EqtStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_EqtStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_EqtStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

    _istrm >> _arg_status;

  _istrm >> _arg_ackSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_VideoMonitorList(::itransport::VideoMonitorInfoStructSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_VideoMonitorList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_VideoMonitorList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_VideoMonitorList(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_VideoMonitorList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_VideoMonitorList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_VideoMonitorList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_VideoMonitorList", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TaggedEqtList(::itransport::EMASEqtInfoStructSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TaggedEqtList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TaggedEqtList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TaggedEqtList(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TaggedEqtList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TaggedEqtList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TaggedEqtList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TaggedEqtList", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_EqtTaggingStatus(const char* _arg_eqt_id ,
                                                                                     ::itransport::Equip_Tagging_out _arg_tagging_status ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_EqtTaggingStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_EqtTaggingStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_EqtTaggingStatus(_arg_eqt_id ,
                                                           _arg_tagging_status );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_EqtTaggingStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_EqtTaggingStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_EqtTaggingStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_EqtTaggingStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

  _istrm >> _arg_tagging_status;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_SitePlanStatus(::CORBA::Long _arg_siteId ,
                                                                                   ::itransport::SitePlan_Status_out _arg_planStatus ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_SitePlanStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_SitePlanStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_SitePlanStatus(_arg_siteId ,
                                                         _arg_planStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_SitePlanStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_SitePlanStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_SitePlanStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_SitePlanStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_planStatus;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_SiteInventory(::CORBA::Long _arg_siteId ,
                                                                                  ::CORBA::String_out _arg_tel_line_ref ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_SiteInventory");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_SiteInventory");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_SiteInventory(_arg_siteId ,
                                                        _arg_tel_line_ref );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_SiteInventory", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_SiteInventory", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_SiteInventory");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_SiteInventory", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_siteId;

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

    _istrm >> _arg_tel_line_ref;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_SitePhaseTime(::CORBA::Long _arg_siteId ,
                                                                                  ::itransport::StringList_out _arg_phaseId_lst ,
                                                                                  ::itransport::LongList_out _arg_phase_time ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_SitePhaseTime");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_SitePhaseTime");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_SitePhaseTime(_arg_siteId ,
                                                        _arg_phaseId_lst ,
                                                        _arg_phase_time );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_SitePhaseTime", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_SitePhaseTime", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_SitePhaseTime");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_SitePhaseTime", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_phaseId_lst;

  _istrm >> _arg_phase_time;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Remote_Ctrl(const char* _arg_User_ID ,
                                                                                 const char* _arg_Command_Id ,
                                                                                 const char* _arg_EquipmentId ,
                                                                                 const char* _arg_ControlTypeCode ,
                                                                                 const char* _arg_NewValue ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Remote_Ctrl(_arg_User_ID ,
                                                       _arg_Command_Id ,
                                                       _arg_EquipmentId ,
                                                       _arg_ControlTypeCode ,
                                                       _arg_NewValue );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;
    _ostrm << _arg_NewValue;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Remote_Ctrl_Tagging(const char* _arg_User_ID ,
                                                                                         const char* _arg_Command_Id ,
                                                                                         const char* _arg_EquipmentId ,
                                                                                         const char* _arg_ControlTypeCode ,
                                                                                         ::CORBA::Short _arg_NewValue ,
                                                                                         const char* _arg_Comments ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Remote_Ctrl_Tagging");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Remote_Ctrl_Tagging");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Remote_Ctrl_Tagging(_arg_User_ID ,
                                                               _arg_Command_Id ,
                                                               _arg_EquipmentId ,
                                                               _arg_ControlTypeCode ,
                                                               _arg_NewValue ,
                                                               _arg_Comments );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Remote_Ctrl_Tagging", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Remote_Ctrl_Tagging", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Remote_Ctrl_Tagging");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Remote_Ctrl_Tagging", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;
    _ostrm << _arg_NewValue;
    _ostrm << _arg_Comments;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Default_Remote_Ctrl(const char* _arg_User_ID ,
                                                                                         const char* _arg_Command_Id ,
                                                                                         const char* _arg_EquipmentId ,
                                                                                         const char* _arg_ControlTypeCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Default_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Default_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Default_Remote_Ctrl(_arg_User_ID ,
                                                               _arg_Command_Id ,
                                                               _arg_EquipmentId ,
                                                               _arg_ControlTypeCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Default_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Default_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Default_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Default_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Strategy_Ctrl(const char* _arg_User_ID ,
                                                                                   const char* _arg_EquipmentId ,
                                                                                   const char* _arg_ControlTypeCode ,
                                                                                   const char* _arg_NewValue ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Strategy_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Strategy_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Strategy_Ctrl(_arg_User_ID ,
                                                         _arg_EquipmentId ,
                                                         _arg_ControlTypeCode ,
                                                         _arg_NewValue );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Strategy_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Strategy_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Strategy_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Strategy_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;
    _ostrm << _arg_NewValue;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Avalanche_Filter(const char* _arg_User_Id ,
                                                                                      const char* _arg_Command_Id ,
                                                                                      const ::itransport::AvalanchFilterStruct& _arg_filter ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Avalanche_Filter");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Avalanche_Filter");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Avalanche_Filter(_arg_User_Id ,
                                                            _arg_Command_Id ,
                                                            _arg_filter );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Avalanche_Filter", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Avalanche_Filter", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Avalanche_Filter");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Avalanche_Filter", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_Id;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_filter;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_AvalancheFilter(::itransport::AvalanchFilterStruct_out _arg_filter ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_AvalancheFilter");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_AvalancheFilter");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_AvalancheFilter(_arg_filter );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_AvalancheFilter", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_AvalancheFilter", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_AvalancheFilter");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_AvalancheFilter", 1);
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
  _istrm >> _arg_filter;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetCycleTime(const char* _arg_userid ,
                                                                                     ::CORBA::Long _arg_siteId ,
                                                                                     ::CORBA::UShort _arg_cycleTime ,
                                                                                     ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetCycleTime");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetCycleTime");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetCycleTime(_arg_userid ,
                                                         _arg_siteId ,
                                                         _arg_cycleTime ,
                                                         _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetCycleTime", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetCycleTime", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetCycleTime");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetCycleTime", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_cycleTime;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearCycleTimeLock(const char* _arg_userid ,
                                                                                           ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearCycleTimeLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearCycleTimeLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearCycleTimeLock(_arg_userid ,
                                                               _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearCycleTimeLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearCycleTimeLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearCycleTimeLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearCycleTimeLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetSplitPlan(const char* _arg_userid ,
                                                                                     ::CORBA::Long _arg_siteId ,
                                                                                     ::CORBA::UShort _arg_splitPlan ,
                                                                                     ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetSplitPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetSplitPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetSplitPlan(_arg_userid ,
                                                         _arg_siteId ,
                                                         _arg_splitPlan ,
                                                         _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetSplitPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetSplitPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetSplitPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetSplitPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_splitPlan;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearSplitPlanLock(const char* _arg_userid ,
                                                                                           ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearSplitPlanLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearSplitPlanLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearSplitPlanLock(_arg_userid ,
                                                               _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearSplitPlanLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearSplitPlanLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearSplitPlanLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearSplitPlanLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetLinkPlan(const char* _arg_userid ,
                                                                                    ::CORBA::Long _arg_siteId ,
                                                                                    ::CORBA::UShort _arg_linkPlan ,
                                                                                    ::CORBA::UShort _arg_offset ,
                                                                                    ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetLinkPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetLinkPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetLinkPlan(_arg_userid ,
                                                        _arg_siteId ,
                                                        _arg_linkPlan ,
                                                        _arg_offset ,
                                                        _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetLinkPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetLinkPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetLinkPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetLinkPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_linkPlan;
    _ostrm << _arg_offset;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearLinkPlanLock(const char* _arg_userid ,
                                                                                          ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearLinkPlanLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearLinkPlanLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearLinkPlanLock(_arg_userid ,
                                                              _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearLinkPlanLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearLinkPlanLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearLinkPlanLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearLinkPlanLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetMD(const char* _arg_userid ,
                                                                              ::CORBA::Long _arg_siteId ,
                                                                              ::CORBA::UShort _arg_select ,
                                                                              ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetMD");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetMD");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetMD(_arg_userid , _arg_siteId ,
                                                  _arg_select , _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetMD", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetMD", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetMD");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetMD", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_select;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearMDLock(const char* _arg_userid ,
                                                                                    ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearMDLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearMDLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearMDLock(_arg_userid ,
                                                        _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearMDLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearMDLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearMDLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearMDLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetActivePhaseSplit(const char* _arg_userid ,
                                                                                            ::CORBA::Long _arg_siteId ,
                                                                                            ::CORBA::Char _arg_phaseId ,
                                                                                            ::CORBA::Short _arg_splitChange ,
                                                                                            ::CORBA::UShort _arg_changeType ,
                                                                                            ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetActivePhaseSplit");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetActivePhaseSplit");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetActivePhaseSplit(_arg_userid ,
                                                                _arg_siteId ,
                                                                _arg_phaseId ,
                                                                _arg_splitChange ,
                                                                _arg_changeType ,
                                                                _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetActivePhaseSplit", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetActivePhaseSplit", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetActivePhaseSplit");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetActivePhaseSplit", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_phaseId;
    _ostrm << _arg_splitChange;
    _ostrm << _arg_changeType;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearActivePhaseSplitLock(const char* _arg_userid ,
                                                                                                  ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearActivePhaseSplitLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearActivePhaseSplitLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearActivePhaseSplitLock(_arg_userid ,
                                                                      _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearActivePhaseSplitLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearActivePhaseSplitLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearActivePhaseSplitLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearActivePhaseSplitLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_SetOffsetPlan(const char* _arg_userid ,
                                                                                      ::CORBA::Long _arg_siteId ,
                                                                                      ::CORBA::UShort _arg_offsetPlan ,
                                                                                      ::CORBA::UShort _arg_lockTime ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_SetOffsetPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_SetOffsetPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_SetOffsetPlan(_arg_userid ,
                                                          _arg_siteId ,
                                                          _arg_offsetPlan ,
                                                          _arg_lockTime );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_SetOffsetPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_SetOffsetPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_SetOffsetPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_SetOffsetPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;
    _ostrm << _arg_offsetPlan;
    _ostrm << _arg_lockTime;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_ClearOffsetPlanLock(const char* _arg_userid ,
                                                                                            ::CORBA::Long _arg_siteId ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_ClearOffsetPlanLock");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_ClearOffsetPlanLock");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_ClearOffsetPlanLock(_arg_userid ,
                                                                _arg_siteId );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_ClearOffsetPlanLock", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_ClearOffsetPlanLock", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_ClearOffsetPlanLock");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_ClearOffsetPlanLock", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteFullStatus(const char* _arg_userid ,
                                                                                          ::CORBA::Long _arg_siteId ,
                                                                                          ::itransport::SiteFullStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteFullStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteFullStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteFullStatus(_arg_userid ,
                                                              _arg_siteId ,
                                                              _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteFullStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteFullStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteFullStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteFullStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteSummaryStatus(const char* _arg_userid ,
                                                                                             ::CORBA::Long _arg_siteId ,
                                                                                             ::itransport::SiteSummaryStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteSummaryStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteSummaryStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteSummaryStatus(_arg_userid ,
                                                                 _arg_siteId ,
                                                                 _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteSummaryStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteSummaryStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteSummaryStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteSummaryStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteAlarmStatus(const char* _arg_userid ,
                                                                                           ::CORBA::Long _arg_siteId ,
                                                                                           ::itransport::SiteAlarmStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteAlarmStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteAlarmStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteAlarmStatus(_arg_userid ,
                                                               _arg_siteId ,
                                                               _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteAlarmStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteAlarmStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteAlarmStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteAlarmStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSitePhaseStatus(const char* _arg_userid ,
                                                                                           ::CORBA::Long _arg_siteId ,
                                                                                           ::itransport::SitePhaseStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSitePhaseStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSitePhaseStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSitePhaseStatus(_arg_userid ,
                                                               _arg_siteId ,
                                                               _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSitePhaseStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSitePhaseStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSitePhaseStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSitePhaseStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSitePlanStatus(const char* _arg_userid ,
                                                                                          ::CORBA::Long _arg_siteId ,
                                                                                          ::itransport::SitePlanStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSitePlanStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSitePlanStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSitePlanStatus(_arg_userid ,
                                                              _arg_siteId ,
                                                              _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSitePlanStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSitePlanStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSitePlanStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSitePlanStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteFlagsStatus(const char* _arg_userid ,
                                                                                           ::CORBA::Long _arg_siteId ,
                                                                                           ::itransport::SiteFlagsStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteFlagsStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteFlagsStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteFlagsStatus(_arg_userid ,
                                                               _arg_siteId ,
                                                               _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteFlagsStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteFlagsStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteFlagsStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteFlagsStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteSignalGroupStatus(const char* _arg_userid ,
                                                                                                 ::CORBA::Long _arg_siteId ,
                                                                                                 ::itransport::SiteSignalGroupStatusStruct_out _arg_siteStatus ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteSignalGroupStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteSignalGroupStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteSignalGroupStatus(_arg_userid ,
                                                                     _arg_siteId ,
                                                                     _arg_siteStatus );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteSignalGroupStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteSignalGroupStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteSignalGroupStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteSignalGroupStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

  _istrm >> _arg_siteStatus;
  return _ret;
}

::CORBA::UShort itransport::oim::oie::corba::IW_OIE_Interface::CO_GLIDE_GetSiteCycleTimeStatus(const char* _arg_userid ,
                                                                                               ::CORBA::Long _arg_siteId ,
                                                                                               ::CORBA::UShort_out _arg_nomCl ,
                                                                                               ::CORBA::UShort_out _arg_reqCl ) {
  ::CORBA::UShort _ret = (::CORBA::UShort) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GLIDE_GetSiteCycleTimeStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GLIDE_GetSiteCycleTimeStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GLIDE_GetSiteCycleTimeStatus(_arg_userid ,
                                                                   _arg_siteId ,
                                                                   _arg_nomCl ,
                                                                   _arg_reqCl );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GLIDE_GetSiteCycleTimeStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GLIDE_GetSiteCycleTimeStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GLIDE_GetSiteCycleTimeStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GLIDE_GetSiteCycleTimeStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_siteId;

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

    _istrm >> _arg_nomCl;

    _istrm >> _arg_reqCl;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_APS_Change_Limit(::CORBA::Short_out _arg_limit ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_APS_Change_Limit");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_APS_Change_Limit");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_APS_Change_Limit(_arg_limit );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_APS_Change_Limit", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_APS_Change_Limit", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_APS_Change_Limit");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_APS_Change_Limit", 1);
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
    _istrm >> _arg_limit;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_Lock_Duration(::CORBA::Short_out _arg_minutes ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_Lock_Duration");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_Lock_Duration");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_Lock_Duration(_arg_minutes );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_Lock_Duration", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_Lock_Duration", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_Lock_Duration");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_Lock_Duration", 1);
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
    _istrm >> _arg_minutes;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_Action_List(const char* _arg_userid ,
                                                                                const char* _arg_regionID ,
                                                                                ::itransport::StringSeq_out _arg_act_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_Action_List");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_Action_List");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_Action_List(_arg_userid ,
                                                      _arg_regionID ,
                                                      _arg_act_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_Action_List", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_Action_List", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_Action_List");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_Action_List", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_regionID;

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

  _istrm >> _arg_act_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_Command_List(const char* _arg_userid ,
                                                                                 const char* _arg_actionID ,
                                                                                 ::itransport::StringSeq_out _arg_cmd_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_Command_List");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_Command_List");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_Command_List(_arg_userid ,
                                                       _arg_actionID ,
                                                       _arg_cmd_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_Command_List", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_Command_List", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_Command_List");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_Command_List", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_actionID;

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

  _istrm >> _arg_cmd_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCurrentTechAlarms(::itransport::Tech_Alarm_Seq_out _arg_alarm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCurrentTechAlarms");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCurrentTechAlarms");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCurrentTechAlarms(_arg_alarm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCurrentTechAlarms", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCurrentTechAlarms", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCurrentTechAlarms");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCurrentTechAlarms", 1);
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
  _istrm >> _arg_alarm_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_TechAlarm_Ack(const char* _arg_userid ,
                                                                              const char* _arg_alarmID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_TechAlarm_Ack");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_TechAlarm_Ack");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_TechAlarm_Ack(_arg_userid ,
                                                    _arg_alarmID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_TechAlarm_Ack", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_TechAlarm_Ack", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_TechAlarm_Ack");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_TechAlarm_Ack", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alarmID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_TechAlarm_Clear(const char* _arg_userid ,
                                                                                const char* _arg_alarmID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_TechAlarm_Clear");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_TechAlarm_Clear");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_TechAlarm_Clear(_arg_userid ,
                                                      _arg_alarmID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_TechAlarm_Clear", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_TechAlarm_Clear", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_TechAlarm_Clear");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_TechAlarm_Clear", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alarmID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ReadingAlarm_Clear(const char* _arg_userid ,
                                                                                   const char* _arg_alarmID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ReadingAlarm_Clear");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ReadingAlarm_Clear");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ReadingAlarm_Clear(_arg_userid ,
                                                         _arg_alarmID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ReadingAlarm_Clear", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ReadingAlarm_Clear", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ReadingAlarm_Clear");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ReadingAlarm_Clear", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alarmID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_TechAlarm_False(const char* _arg_userid ,
                                                                                const char* _arg_alarmID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_TechAlarm_False");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_TechAlarm_False");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_TechAlarm_False(_arg_userid ,
                                                      _arg_alarmID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_TechAlarm_False", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_TechAlarm_False", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_TechAlarm_False");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_TechAlarm_False", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alarmID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCurrentReadingAlarms(::itransport::Reading_Alarm_Seq_out _arg_alarm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCurrentReadingAlarms");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCurrentReadingAlarms");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCurrentReadingAlarms(_arg_alarm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCurrentReadingAlarms", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCurrentReadingAlarms", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCurrentReadingAlarms");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCurrentReadingAlarms", 1);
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
  _istrm >> _arg_alarm_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Reading_Alarm_Ack(const char* _arg_userid ,
                                                                                  const char* _arg_alarmID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Reading_Alarm_Ack");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Reading_Alarm_Ack");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Reading_Alarm_Ack(_arg_userid ,
                                                        _arg_alarmID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Reading_Alarm_Ack", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Reading_Alarm_Ack", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Reading_Alarm_Ack");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Reading_Alarm_Ack", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alarmID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistTechAlarms(const char* _arg_AlarmSource ,
                                                                                  ::CORBA::LongLong _arg_StartDate ,
                                                                                  ::CORBA::LongLong _arg_EndDate ,
                                                                                  ::itransport::Tech_Alarm_Seq_out _arg_alarm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistTechAlarms");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistTechAlarms");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistTechAlarms(_arg_AlarmSource ,
                                                        _arg_StartDate ,
                                                        _arg_EndDate ,
                                                        _arg_alarm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistTechAlarms", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistTechAlarms", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistTechAlarms");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistTechAlarms", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_AlarmSource;
    _ostrm << _arg_StartDate;
    _ostrm << _arg_EndDate;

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

  _istrm >> _arg_alarm_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_EmasTechAlarmDesc(::itransport::EmasTechAlarmDescStructSeq_out _arg_eta_desc_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_EmasTechAlarmDesc");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_EmasTechAlarmDesc");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_EmasTechAlarmDesc(_arg_eta_desc_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_EmasTechAlarmDesc", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_EmasTechAlarmDesc", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_EmasTechAlarmDesc");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_EmasTechAlarmDesc", 1);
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
  _istrm >> _arg_eta_desc_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_GlideTechAlarmDesc(::itransport::GlideTechAlarmDescStructSeq_out _arg_eta_desc_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_GlideTechAlarmDesc");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_GlideTechAlarmDesc");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_GlideTechAlarmDesc(_arg_eta_desc_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_GlideTechAlarmDesc", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_GlideTechAlarmDesc", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_GlideTechAlarmDesc");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_GlideTechAlarmDesc", 1);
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
  _istrm >> _arg_eta_desc_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCurrentTrafficAlerts(::itransport::Traffic_Alert_Seq_out _arg_alert_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCurrentTrafficAlerts");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCurrentTrafficAlerts");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCurrentTrafficAlerts(_arg_alert_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCurrentTrafficAlerts", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCurrentTrafficAlerts", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCurrentTrafficAlerts");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCurrentTrafficAlerts", 1);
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
  _istrm >> _arg_alert_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_TrafficAlert_Ack(const char* _arg_userid ,
                                                                                 const char* _arg_alertID ,
                                                                                 ::CORBA::Char _arg_qualif ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_TrafficAlert_Ack");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_TrafficAlert_Ack");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_TrafficAlert_Ack(_arg_userid ,
                                                       _arg_alertID ,
                                                       _arg_qualif );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_TrafficAlert_Ack", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_TrafficAlert_Ack", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_TrafficAlert_Ack");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_TrafficAlert_Ack", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alertID;
    _ostrm << _arg_qualif;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistTrafficAlerts(const char* _arg_AlertSource ,
                                                                                     ::CORBA::LongLong _arg_StartDate ,
                                                                                     ::CORBA::LongLong _arg_EndDate ,
                                                                                     ::itransport::Traffic_Alert_Seq_out _arg_alert_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistTrafficAlerts");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistTrafficAlerts");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistTrafficAlerts(_arg_AlertSource ,
                                                           _arg_StartDate ,
                                                           _arg_EndDate ,
                                                           _arg_alert_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistTrafficAlerts", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistTrafficAlerts", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistTrafficAlerts");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistTrafficAlerts", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_AlertSource;
    _ostrm << _arg_StartDate;
    _ostrm << _arg_EndDate;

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

  _istrm >> _arg_alert_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ViewTrafficAlert(const char* _arg_userid ,
                                                                                 const char* _arg_alertID ,
                                                                                 const char* _arg_monID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ViewTrafficAlert");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ViewTrafficAlert");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ViewTrafficAlert(_arg_userid ,
                                                       _arg_alertID ,
                                                       _arg_monID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ViewTrafficAlert", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ViewTrafficAlert", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ViewTrafficAlert");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ViewTrafficAlert", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alertID;
    _ostrm << _arg_monID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_New(const char* _arg_userid ,
                                                                       const ::itransport::Itpt_IR& _arg_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_New");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_New");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_New(_arg_userid , _arg_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_New", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_New", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_New");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_New", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_Hist_Update(const char* _arg_userid ,
                                                                               const ::itransport::Itpt_IR& _arg_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_Hist_Update");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_Hist_Update");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_Hist_Update(_arg_userid , _arg_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_Hist_Update", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_Hist_Update", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_Hist_Update");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_Hist_Update", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_Update(const char* _arg_userid ,
                                                                          const ::itransport::Itpt_IR& _arg_ir ,
                                                                          ::CORBA::Short _arg_changed_part ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_Update");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_Update");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_Update(_arg_userid , _arg_ir ,
                                                _arg_changed_part );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_Update", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_Update", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_Update");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_Update", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir;
    _ostrm << _arg_changed_part;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_Closure(const char* _arg_userid ,
                                                                           const ::itransport::Itpt_IR& _arg_ir ,
                                                                           ::CORBA::Short _arg_changed_part ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_Closure");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_Closure");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_Closure(_arg_userid , _arg_ir ,
                                                 _arg_changed_part );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_Closure", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_Closure", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_Closure");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_Closure", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir;
    _ostrm << _arg_changed_part;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_Finish(const char* _arg_userid ,
                                                                          ::CORBA::Long _arg_irID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_Finish");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_Finish");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_Finish(_arg_userid , _arg_irID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_Finish", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_Finish", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_Finish");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_Finish", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_Delete(const char* _arg_userid ,
                                                                          ::CORBA::Long _arg_irID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_Delete");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_Delete");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_Delete(_arg_userid , _arg_irID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_Delete", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_Delete", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_Delete");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_Delete", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_RemoveFromWeb(const char* _arg_userid ,
                                                                                 ::CORBA::Long _arg_irID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_RemoveFromWeb");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_RemoveFromWeb");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_RemoveFromWeb(_arg_userid ,
                                                       _arg_irID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_RemoveFromWeb", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_RemoveFromWeb", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_RemoveFromWeb");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_RemoveFromWeb", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IP_Activate(const char* _arg_userid ,
                                                                            ::CORBA::Long _arg_irID ,
                                                                            ::CORBA::Long _arg_ipID ,
                                                                            const char* _arg_execID ,
                                                                            const ::itransport::IPCmdList& _arg_cmd_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IP_Activate");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IP_Activate");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IP_Activate(_arg_userid , _arg_irID ,
                                                  _arg_ipID , _arg_execID ,
                                                  _arg_cmd_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IP_Activate", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IP_Activate", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IP_Activate");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IP_Activate", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;
    _ostrm << _arg_ipID;
    _ostrm << _arg_execID;
    _ostrm << _arg_cmd_list;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetIR(const char* _arg_userid ,
                                                                      ::CORBA::Long _arg_irID ,
                                                                      ::itransport::Itpt_IR_out _arg_ir ,
                                                                      ::CORBA::Boolean_out _arg_edit_flag ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetIR");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetIR");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetIR(_arg_userid , _arg_irID ,
                                            _arg_ir , _arg_edit_flag );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetIR", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetIR", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetIR");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetIR", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

  _istrm >> _arg_ir;
    _istrm >> _arg_edit_flag;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ReleaseIR(const char* _arg_userid ,
                                                                          ::CORBA::Long _arg_irID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ReleaseIR");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ReleaseIR");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ReleaseIR(_arg_userid , _arg_irID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ReleaseIR", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ReleaseIR", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ReleaseIR");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ReleaseIR", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCurrentIRList(::itransport::Itpt_IR_Seq_out _arg_ir_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCurrentIRList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCurrentIRList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCurrentIRList(_arg_ir_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCurrentIRList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCurrentIRList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCurrentIRList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCurrentIRList", 1);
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
  _istrm >> _arg_ir_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCurrentIRUser(const char* _arg_current_userid ,
                                                                                 ::CORBA::Long _arg_irID ,
                                                                                 ::CORBA::String_out _arg_old_userid ,
                                                                                 ::CORBA::String_out _arg_iwID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCurrentIRUser");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCurrentIRUser");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCurrentIRUser(_arg_current_userid ,
                                                       _arg_irID ,
                                                       _arg_old_userid ,
                                                       _arg_iwID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCurrentIRUser", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCurrentIRUser", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCurrentIRUser");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCurrentIRUser", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_current_userid;
    _ostrm << _arg_irID;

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

    _istrm >> _arg_old_userid;

    _istrm >> _arg_iwID;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistIRList(::CORBA::LongLong _arg_start_date ,
                                                                              ::CORBA::LongLong _arg_end_date ,
                                                                              ::itransport::Itpt_IR_Seq_out _arg_ir_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistIRList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistIRList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistIRList(_arg_start_date ,
                                                    _arg_end_date ,
                                                    _arg_ir_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistIRList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistIRList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistIRList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistIRList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_start_date;
    _ostrm << _arg_end_date;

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

  _istrm >> _arg_ir_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistIRListByPlatNum(const char* _arg_plat_num ,
                                                                                       ::CORBA::LongLong _arg_start_date ,
                                                                                       ::CORBA::LongLong _arg_end_date ,
                                                                                       ::itransport::Itpt_IR_Seq_out _arg_ir_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistIRListByPlatNum");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistIRListByPlatNum");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistIRListByPlatNum(_arg_plat_num ,
                                                             _arg_start_date ,
                                                             _arg_end_date ,
                                                             _arg_ir_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistIRListByPlatNum", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistIRListByPlatNum", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistIRListByPlatNum");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistIRListByPlatNum", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_plat_num;
    _ostrm << _arg_start_date;
    _ostrm << _arg_end_date;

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

  _istrm >> _arg_ir_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistIR(const char* _arg_userid ,
                                                                          ::CORBA::Long _arg_irID ,
                                                                          ::itransport::Itpt_IR_out _arg_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistIR");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistIR");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistIR(_arg_userid , _arg_irID ,
                                                _arg_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistIR", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistIR", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistIR");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistIR", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

  _istrm >> _arg_ir;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistJunctionIR(const char* _arg_userid ,
                                                                                  ::CORBA::Long _arg_irID ,
                                                                                  ::itransport::Itpt_IR_Seq_out _arg_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistJunctionIR");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistJunctionIR");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistJunctionIR(_arg_userid ,
                                                        _arg_irID , _arg_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistJunctionIR", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistJunctionIR", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistJunctionIR");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistJunctionIR", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

  _istrm >> _arg_ir;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_HistIPList(const char* _arg_userid ,
                                                                               ::CORBA::Long _arg_ir_id ,
                                                                               ::itransport::IP_Struct_List_out _arg_ip_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_HistIPList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_HistIPList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_HistIPList(_arg_userid ,
                                                     _arg_ir_id ,
                                                     _arg_ip_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_HistIPList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_HistIPList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_HistIPList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_HistIPList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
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

  _istrm >> _arg_ip_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetIRIDByELSID(const char* _arg_userid ,
                                                                               ::CORBA::Long _arg_els_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetIRIDByELSID");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetIRIDByELSID");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetIRIDByELSID(_arg_userid ,
                                                     _arg_els_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetIRIDByELSID", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetIRIDByELSID", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetIRIDByELSID");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetIRIDByELSID", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_els_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ViewIR(const char* _arg_userid ,
                                                                       ::CORBA::Long _arg_IRID ,
                                                                       const char* _arg_monID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ViewIR");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ViewIR");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ViewIR(_arg_userid , _arg_IRID ,
                                             _arg_monID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ViewIR", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ViewIR", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ViewIR");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ViewIR", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_IRID;
    _ostrm << _arg_monID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_PrdPlanList(::CORBA::Short _arg_pp_type ,
                                                                                      ::CORBA::Short _arg_pp_zone ,
                                                                                      ::CORBA::Short _arg_fire_mode ,
                                                                                      ::CORBA::Short _arg_activation_flag ,
                                                                                      ::itransport::PrdPlanHeaderStructSeq_out _arg_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_PrdPlanList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_PrdPlanList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_PrdPlanList(_arg_pp_type ,
                                                            _arg_pp_zone ,
                                                            _arg_fire_mode ,
                                                            _arg_activation_flag ,
                                                            _arg_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_PrdPlanList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_PrdPlanList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_PrdPlanList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_PrdPlanList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_pp_type;
    _ostrm << _arg_pp_zone;
    _ostrm << _arg_fire_mode;
    _ostrm << _arg_activation_flag;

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

  _istrm >> _arg_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_PrdPlan(::CORBA::Long _arg_PPId ,
                                                                            ::itransport::PrdPlanStruct_out _arg_pp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_PrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_PrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_PrdPlan(_arg_PPId , _arg_pp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_PrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_PrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_PrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_PrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_PPId;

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

  _istrm >> _arg_pp;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_JetFanList(::itransport::EMJetFanListSeq_out _arg_jflist ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_JetFanList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_JetFanList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_JetFanList(_arg_jflist );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_JetFanList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_JetFanList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_JetFanList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_JetFanList", 1);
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
  _istrm >> _arg_jflist;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_SchPrdPlanList(::itransport::SchedulePrdPlanStructSeq_out _arg_sch_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_SchPrdPlanList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_SchPrdPlanList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_SchPrdPlanList(_arg_sch_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_SchPrdPlanList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_SchPrdPlanList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_SchPrdPlanList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_SchPrdPlanList", 1);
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
  _istrm >> _arg_sch_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_SchPrdPlan(::CORBA::Long _arg_PPId ,
                                                                               ::itransport::SchedulePrdPlanStructSeq_out _arg_sch_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_SchPrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_SchPrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_SchPrdPlan(_arg_PPId ,
                                                     _arg_sch_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_SchPrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_SchPrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_SchPrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_SchPrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_PPId;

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

  _istrm >> _arg_sch_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_ResPrdPlan(::CORBA::Long _arg_PPId ,
                                                                               ::itransport::ResponsePrdPlanStructSeq_out _arg_res_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_ResPrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_ResPrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_ResPrdPlan(_arg_PPId ,
                                                     _arg_res_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_ResPrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_ResPrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_ResPrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_ResPrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_PPId;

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

  _istrm >> _arg_res_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_PrdPlan(const char* _arg_userid ,
                                                                            const ::itransport::PrdPlanStruct& _arg_pp ,
                                                                            ::CORBA::Long_out _arg_pp_id ,
                                                                            ::CORBA::Long_out _arg_external_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_PrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_PrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_PrdPlan(_arg_userid , _arg_pp ,
                                                  _arg_pp_id ,
                                                  _arg_external_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_PrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_PrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_PrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_PrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_pp;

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

    _istrm >> _arg_pp_id;

    _istrm >> _arg_external_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_PrdPlan(const char* _arg_userid ,
                                                                               const ::itransport::PrdPlanStruct& _arg_pp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_PrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_PrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_PrdPlan(_arg_userid , _arg_pp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_PrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_PrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_PrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_PrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_pp;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_PrdPlan(const char* _arg_userid ,
                                                                               ::CORBA::Long _arg_PP_ID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_PrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_PrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_PrdPlan(_arg_userid , _arg_PP_ID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_PrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_PrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_PrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_PrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_PP_ID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_SchedulePrdPlan(const char* _arg_userid ,
                                                                                    const ::itransport::SchedulePrdPlanStruct& _arg_sch_pp ,
                                                                                    ::CORBA::Long_out _arg_sch_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_SchedulePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_SchedulePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_SchedulePrdPlan(_arg_userid ,
                                                          _arg_sch_pp ,
                                                          _arg_sch_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_SchedulePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_SchedulePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_SchedulePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_SchedulePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_sch_pp;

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

    _istrm >> _arg_sch_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_SchedulePrdPlan(const char* _arg_userid ,
                                                                                       const ::itransport::SchedulePrdPlanStruct& _arg_sch_pp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_SchedulePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_SchedulePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_SchedulePrdPlan(_arg_userid ,
                                                             _arg_sch_pp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_SchedulePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_SchedulePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_SchedulePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_SchedulePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_sch_pp;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_SchedulePrdPlan(const char* _arg_userid ,
                                                                                       ::CORBA::Long _arg_ScheduleID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_SchedulePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_SchedulePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_SchedulePrdPlan(_arg_userid ,
                                                             _arg_ScheduleID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_SchedulePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_SchedulePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_SchedulePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_SchedulePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ScheduleID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_ResponsePrdPlan(const char* _arg_userid ,
                                                                                    const ::itransport::ResponsePrdPlanStruct& _arg_res_pp ,
                                                                                    ::CORBA::Long_out _arg_res_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_ResponsePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_ResponsePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_ResponsePrdPlan(_arg_userid ,
                                                          _arg_res_pp ,
                                                          _arg_res_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_ResponsePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_ResponsePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_ResponsePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_ResponsePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_res_pp;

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

    _istrm >> _arg_res_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_ResponsePrdPlan(const char* _arg_userid ,
                                                                                       const ::itransport::ResponsePrdPlanStruct& _arg_res_pp ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_ResponsePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_ResponsePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_ResponsePrdPlan(_arg_userid ,
                                                             _arg_res_pp );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_ResponsePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_ResponsePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_ResponsePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_ResponsePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_res_pp;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_ResponsePrdPlan(const char* _arg_userid ,
                                                                                       ::CORBA::Long _arg_ResponseID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_ResponsePrdPlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_ResponsePrdPlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_ResponsePrdPlan(_arg_userid ,
                                                             _arg_ResponseID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_ResponsePrdPlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_ResponsePrdPlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_ResponsePrdPlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_ResponsePrdPlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ResponseID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_PrdPlan_Activate(const char* _arg_userid ,
                                                                                 const ::itransport::PrdPlanHeaderStruct& _arg_plan ,
                                                                                 const char* _arg_execID ,
                                                                                 ::CORBA::Long _arg_fireAreaID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_PrdPlan_Activate");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_PrdPlan_Activate");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_PrdPlan_Activate(_arg_userid ,
                                                       _arg_plan ,
                                                       _arg_execID ,
                                                       _arg_fireAreaID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_PrdPlan_Activate", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_PrdPlan_Activate", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_PrdPlan_Activate");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_PrdPlan_Activate", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_plan;
    _ostrm << _arg_execID;
    _ostrm << _arg_fireAreaID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_PrdPlan_Release(const char* _arg_userid ,
                                                                                const ::itransport::PrdPlanHeaderStruct& _arg_plan ,
                                                                                const char* _arg_execID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_PrdPlan_Release");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_PrdPlan_Release");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_PrdPlan_Release(_arg_userid ,
                                                      _arg_plan , _arg_execID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_PrdPlan_Release", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_PrdPlan_Release", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_PrdPlan_Release");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_PrdPlan_Release", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_plan;
    _ostrm << _arg_execID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_FirePlans(::CORBA::Short _arg_fire_area_id ,
                                                                              ::CORBA::Short _arg_activation_flag ,
                                                                              ::itransport::PrdPlanStructSeq_out _arg_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_FirePlans");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_FirePlans");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_FirePlans(_arg_fire_area_id ,
                                                    _arg_activation_flag ,
                                                    _arg_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_FirePlans", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_FirePlans", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_FirePlans");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_FirePlans", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_fire_area_id;
    _ostrm << _arg_activation_flag;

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

  _istrm >> _arg_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Put_LockList(const char* _arg_iwID ,
                                                                             const ::itransport::LockListStructSeq& _arg_lock_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Put_LockList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Put_LockList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Put_LockList(_arg_iwID , _arg_lock_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Put_LockList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Put_LockList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Put_LockList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Put_LockList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iwID;
    _ostrm << _arg_lock_list;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_View_Cmd_Log(::CORBA::LongLong _arg_start_date ,
                                                                             ::CORBA::LongLong _arg_end_date ,
                                                                             const char* _arg_user_id ,
                                                                             const char* _arg_type ,
                                                                             ::itransport::HistCmdLogForViewingSeq_out _arg_cmd_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_View_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_View_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_View_Cmd_Log(_arg_start_date ,
                                                   _arg_end_date ,
                                                   _arg_user_id , _arg_type ,
                                                   _arg_cmd_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_View_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_View_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_View_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_View_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_start_date;
    _ostrm << _arg_end_date;
    _ostrm << _arg_user_id;
    _ostrm << _arg_type;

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

  _istrm >> _arg_cmd_log;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Upload_Ope_Cmd_Log(const ::itransport::HistOpeCmdLogStructSeq& _arg_cmd_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Upload_Ope_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Upload_Ope_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Upload_Ope_Cmd_Log(_arg_cmd_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Upload_Ope_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Upload_Ope_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Upload_Ope_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Upload_Ope_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_cmd_log;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Upload_Eqp_Cmd_Log(const ::itransport::HistEqpCmdLogStructSeq& _arg_cmd_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Upload_Eqp_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Upload_Eqp_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Upload_Eqp_Cmd_Log(_arg_cmd_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Upload_Eqp_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Upload_Eqp_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Upload_Eqp_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Upload_Eqp_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_cmd_log;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Upload_Ir_Cmd_Log(const ::itransport::HistIrCmdLogStructSeq& _arg_cmd_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Upload_Ir_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Upload_Ir_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Upload_Ir_Cmd_Log(_arg_cmd_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Upload_Ir_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Upload_Ir_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Upload_Ir_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Upload_Ir_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_cmd_log;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Upload_PP_Cmd_Log(const ::itransport::HistPPCmdLogStructSeq& _arg_cmd_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Upload_PP_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Upload_PP_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Upload_PP_Cmd_Log(_arg_cmd_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Upload_PP_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Upload_PP_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Upload_PP_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Upload_PP_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_cmd_log;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_User_Login(const char* _arg_iw_id ,
                                                                           const char* _arg_user_id ,
                                                                           const ::itransport::OctetList& _arg_zone_id ,
                                                                           const char* _arg_profile_id ,
                                                                           const char* _arg_profile_desc ,
                                                                           ::CORBA::Short _arg_training_flag ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_User_Login");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_User_Login");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_User_Login(_arg_iw_id , _arg_user_id ,
                                                 _arg_zone_id ,
                                                 _arg_profile_id ,
                                                 _arg_profile_desc ,
                                                 _arg_training_flag );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_User_Login", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_User_Login", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_User_Login");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_User_Login", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;
    _ostrm << _arg_user_id;
    _ostrm << _arg_zone_id;
    _ostrm << _arg_profile_id;
    _ostrm << _arg_profile_desc;
    _ostrm << _arg_training_flag;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_User_Logout(const char* _arg_iw_id ,
                                                                            const char* _arg_user_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_User_Logout");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_User_Logout");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_User_Logout(_arg_iw_id , _arg_user_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_User_Logout", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_User_Logout", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_User_Logout");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_User_Logout", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;
    _ostrm << _arg_user_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_CurrentZoneIwUserInfo(::itransport::ZoneIwUserInfoStructSeq_out _arg_cur_ziu_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_CurrentZoneIwUserInfo");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_CurrentZoneIwUserInfo");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_CurrentZoneIwUserInfo(_arg_cur_ziu_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_CurrentZoneIwUserInfo", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_CurrentZoneIwUserInfo", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_CurrentZoneIwUserInfo");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_CurrentZoneIwUserInfo", 1);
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
  _istrm >> _arg_cur_ziu_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Force_User_Logout(const char* _arg_superuser_id ,
                                                                                  const char* _arg_user_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Force_User_Logout");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Force_User_Logout");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Force_User_Logout(_arg_superuser_id ,
                                                        _arg_user_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Force_User_Logout", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Force_User_Logout", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Force_User_Logout");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Force_User_Logout", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_superuser_id;
    _ostrm << _arg_user_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Switch_TEM(const char* _arg_user_id ,
                                                                           ::CORBA::Short _arg_onoff ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Switch_TEM");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Switch_TEM");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Switch_TEM(_arg_user_id , _arg_onoff );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Switch_TEM", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Switch_TEM", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Switch_TEM");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Switch_TEM", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_onoff;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Switch_IW_GIS(const char* _arg_user_id ,
                                                                              ::CORBA::Short _arg_onoff ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Switch_IW_GIS");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Switch_IW_GIS");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Switch_IW_GIS(_arg_user_id , _arg_onoff );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Switch_IW_GIS", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Switch_IW_GIS", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Switch_IW_GIS");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Switch_IW_GIS", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_onoff;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Switch_to_PCM(const char* _arg_user_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Switch_to_PCM");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Switch_to_PCM");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Switch_to_PCM(_arg_user_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Switch_to_PCM", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Switch_to_PCM", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Switch_to_PCM");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Switch_to_PCM", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Shutdown_OIM(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Shutdown_OIM");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Shutdown_OIM");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Shutdown_OIM(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Shutdown_OIM", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Shutdown_OIM", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Shutdown_OIM");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Shutdown_OIM", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Cmd_Log(const char* _arg_userid ,
                                                                        const char* _arg_cmd_type ,
                                                                        const char* _arg_cmd_detail ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Cmd_Log");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Cmd_Log");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Cmd_Log(_arg_userid , _arg_cmd_type ,
                                              _arg_cmd_detail );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Cmd_Log", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Cmd_Log", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Cmd_Log");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Cmd_Log", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_cmd_type;
    _ostrm << _arg_cmd_detail;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Reload_OIE_Prop(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Reload_OIE_Prop");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Reload_OIE_Prop");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Reload_OIE_Prop(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Reload_OIE_Prop", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Reload_OIE_Prop", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Reload_OIE_Prop");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Reload_OIE_Prop", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_DEM_Status(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_DEM_Status");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_DEM_Status");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_DEM_Status(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_DEM_Status", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_DEM_Status", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_DEM_Status");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_DEM_Status", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_System_Status(const char* _arg_iw_id ,
                                                                              ::itransport::System_Status_out _arg_system_status ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_System_Status");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_System_Status");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_System_Status(_arg_iw_id ,
                                                    _arg_system_status );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_System_Status", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_System_Status", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_System_Status");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_System_Status", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_system_status;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Generate_FaxNo(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Generate_FaxNo");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Generate_FaxNo");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Generate_FaxNo(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Generate_FaxNo", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Generate_FaxNo", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Generate_FaxNo");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Generate_FaxNo", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_StartT3(const char* _arg_userid ,
                                                                        ::CORBA::Boolean _arg_start ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_StartT3");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_StartT3");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_StartT3(_arg_userid , _arg_start );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_StartT3", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_StartT3", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_StartT3");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_StartT3", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_start;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_AID_Status(const char* _arg_userid ,
                                                                               ::CORBA::Boolean _arg_ewayFlag ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_AID_Status");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_AID_Status");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_AID_Status(_arg_userid ,
                                                     _arg_ewayFlag );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_AID_Status", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_AID_Status", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_AID_Status");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_AID_Status", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ewayFlag;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Set_AID_Status(const char* _arg_userid ,
                                                                               ::CORBA::Boolean _arg_ewayFlag ,
                                                                               ::CORBA::Boolean _arg_status ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Set_AID_Status");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Set_AID_Status");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Set_AID_Status(_arg_userid ,
                                                     _arg_ewayFlag ,
                                                     _arg_status );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Set_AID_Status", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Set_AID_Status", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Set_AID_Status");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Set_AID_Status", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ewayFlag;
    _ostrm << _arg_status;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_Hist_EquipmentStatus(const char* _arg_userid ,
                                                                                         ::CORBA::LongLong _arg_startTime ,
                                                                                         ::CORBA::LongLong _arg_endTime ,
                                                                                         ::itransport::His_Equip_Status_Seq_out _arg_status ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_Hist_EquipmentStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_Hist_EquipmentStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_Hist_EquipmentStatus(_arg_userid ,
                                                               _arg_startTime ,
                                                               _arg_endTime ,
                                                               _arg_status );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_Hist_EquipmentStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_Hist_EquipmentStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_Hist_EquipmentStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_Hist_EquipmentStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_startTime;
    _ostrm << _arg_endTime;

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

  _istrm >> _arg_status;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_IPList(const char* _arg_userid ,
                                                                           ::CORBA::Long _arg_ir_id ,
                                                                           ::itransport::IP_Struct_List_out _arg_ip_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_IPList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_IPList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_IPList(_arg_userid , _arg_ir_id ,
                                                 _arg_ip_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_IPList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_IPList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_IPList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_IPList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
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

  _istrm >> _arg_ip_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_IPCmdList(const char* _arg_userid ,
                                                                              ::CORBA::Long _arg_ir_id ,
                                                                              ::CORBA::Long _arg_ip_id ,
                                                                              ::itransport::IPCmdList_out _arg_cmd_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_IPCmdList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_IPCmdList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_IPCmdList(_arg_userid , _arg_ir_id ,
                                                    _arg_ip_id ,
                                                    _arg_cmd_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_IPCmdList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_IPCmdList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_IPCmdList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_IPCmdList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ip_id;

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

  _istrm >> _arg_cmd_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IPCmdStatusRefresh(const char* _arg_userid ,
                                                                                   ::CORBA::Long _arg_ir_id ,
                                                                                   ::CORBA::Long _arg_ip_id ,
                                                                                   ::itransport::IPCmdList& _arg_cmd_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IPCmdStatusRefresh");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IPCmdStatusRefresh");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IPCmdStatusRefresh(_arg_userid ,
                                                         _arg_ir_id ,
                                                         _arg_ip_id ,
                                                         _arg_cmd_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IPCmdStatusRefresh", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IPCmdStatusRefresh", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IPCmdStatusRefresh");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IPCmdStatusRefresh", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ip_id;
    _ostrm << _arg_cmd_list;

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

  _istrm >> _arg_cmd_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_APList(const char* _arg_userid ,
                                                                           ::CORBA::Long _arg_ir_id ,
                                                                           ::itransport::AP_Struct_List_out _arg_ap_list1 ,
                                                                           ::itransport::AP_Struct_List_out _arg_ap_list2 ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_APList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_APList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_APList(_arg_userid , _arg_ir_id ,
                                                 _arg_ap_list1 ,
                                                 _arg_ap_list2 );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_APList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_APList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_APList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_APList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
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

  _istrm >> _arg_ap_list1;

  _istrm >> _arg_ap_list2;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_APCmdList(const char* _arg_userid ,
                                                                              ::CORBA::Long _arg_ir_id ,
                                                                              ::CORBA::Long _arg_ap_id1 ,
                                                                              ::itransport::APCmdList_out _arg_cmd_list1 ,
                                                                              ::CORBA::Long _arg_ap_id2 ,
                                                                              ::itransport::APCmdList_out _arg_cmd_list2 ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_APCmdList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_APCmdList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_APCmdList(_arg_userid , _arg_ir_id ,
                                                    _arg_ap_id1 ,
                                                    _arg_cmd_list1 ,
                                                    _arg_ap_id2 ,
                                                    _arg_cmd_list2 );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_APCmdList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_APCmdList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_APCmdList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_APCmdList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ap_id1;
    _ostrm << _arg_ap_id2;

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

  _istrm >> _arg_cmd_list1;

  _istrm >> _arg_cmd_list2;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_APCmdStatusRefresh(const char* _arg_userid ,
                                                                                   ::CORBA::Long _arg_ir_id ,
                                                                                   ::CORBA::Long _arg_ap_id1 ,
                                                                                   ::itransport::APCmdList& _arg_cmd_list1 ,
                                                                                   ::CORBA::Long _arg_ap_id2 ,
                                                                                   ::itransport::APCmdList& _arg_cmd_list2 ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_APCmdStatusRefresh");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_APCmdStatusRefresh");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_APCmdStatusRefresh(_arg_userid ,
                                                         _arg_ir_id ,
                                                         _arg_ap_id1 ,
                                                         _arg_cmd_list1 ,
                                                         _arg_ap_id2 ,
                                                         _arg_cmd_list2 );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_APCmdStatusRefresh", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_APCmdStatusRefresh", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_APCmdStatusRefresh");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_APCmdStatusRefresh", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ap_id1;
    _ostrm << _arg_cmd_list1;
    _ostrm << _arg_ap_id2;
    _ostrm << _arg_cmd_list2;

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

  _istrm >> _arg_cmd_list1;

  _istrm >> _arg_cmd_list2;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_AP_Activate(const char* _arg_userid ,
                                                                            ::CORBA::Long _arg_ir_id ,
                                                                            const char* _arg_exec_id ,
                                                                            ::CORBA::Long _arg_ap_id1 ,
                                                                            const ::itransport::APCmdList& _arg_cmd_list1 ,
                                                                            ::CORBA::Long _arg_ap_id2 ,
                                                                            const ::itransport::APCmdList& _arg_cmd_list2 ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_AP_Activate");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_AP_Activate");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_AP_Activate(_arg_userid , _arg_ir_id ,
                                                  _arg_exec_id , _arg_ap_id1 ,
                                                  _arg_cmd_list1 ,
                                                  _arg_ap_id2 ,
                                                  _arg_cmd_list2 );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_AP_Activate", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_AP_Activate", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_AP_Activate");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_AP_Activate", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_exec_id;
    _ostrm << _arg_ap_id1;
    _ostrm << _arg_cmd_list1;
    _ostrm << _arg_ap_id2;
    _ostrm << _arg_cmd_list2;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IP_Manual(const char* _arg_userid ,
                                                                          ::CORBA::Long _arg_ir_id ,
                                                                          ::CORBA::Boolean _arg_manul ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IP_Manual");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IP_Manual");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IP_Manual(_arg_userid , _arg_ir_id ,
                                                _arg_manul );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IP_Manual", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IP_Manual", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IP_Manual");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IP_Manual", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_ir_id;
    _ostrm << _arg_manul;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetHistReadingAlarms(::CORBA::LongLong _arg_StartDate ,
                                                                                     ::CORBA::LongLong _arg_EndDate ,
                                                                                     ::itransport::Reading_Alarm_Seq_out _arg_alarm_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetHistReadingAlarms");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetHistReadingAlarms");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetHistReadingAlarms(_arg_StartDate ,
                                                           _arg_EndDate ,
                                                           _arg_alarm_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetHistReadingAlarms", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetHistReadingAlarms", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetHistReadingAlarms");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetHistReadingAlarms", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_StartDate;
    _ostrm << _arg_EndDate;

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

  _istrm >> _arg_alarm_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetIWPwdPolicy(::CORBA::Long_out _arg_expiry_period ,
                                                                               ::CORBA::Long_out _arg_grace_period ,
                                                                               ::CORBA::Long_out _arg_retry_count ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetIWPwdPolicy");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetIWPwdPolicy");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetIWPwdPolicy(_arg_expiry_period ,
                                                     _arg_grace_period ,
                                                     _arg_retry_count );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetIWPwdPolicy", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetIWPwdPolicy", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetIWPwdPolicy");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetIWPwdPolicy", 1);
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
    _istrm >> _arg_expiry_period;

    _istrm >> _arg_grace_period;

    _istrm >> _arg_retry_count;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_WriteIWPwdPolicy(const char* _arg_userid ,
                                                                                 ::CORBA::Long _arg_expiry_period ,
                                                                                 ::CORBA::Long _arg_grace_period ,
                                                                                 ::CORBA::Long _arg_retry_count ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_WriteIWPwdPolicy");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_WriteIWPwdPolicy");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_WriteIWPwdPolicy(_arg_userid ,
                                                       _arg_expiry_period ,
                                                       _arg_grace_period ,
                                                       _arg_retry_count );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_WriteIWPwdPolicy", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_WriteIWPwdPolicy", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_WriteIWPwdPolicy");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_WriteIWPwdPolicy", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_expiry_period;
    _ostrm << _arg_grace_period;
    _ostrm << _arg_retry_count;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEway_Config_VMS_Lib(const char* _arg_userid ,
                                                                                       ::itransport::Eway_Config_VMS_Lib_Seq_out _arg_config_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEway_Config_VMS_Lib");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEway_Config_VMS_Lib");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEway_Config_VMS_Lib(_arg_userid ,
                                                             _arg_config_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEway_Config_VMS_Lib", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEway_Config_VMS_Lib", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEway_Config_VMS_Lib");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEway_Config_VMS_Lib", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

  _istrm >> _arg_config_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IW_MSG(const char* _arg_iwid ,
                                                                       const char* _arg_msg ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IW_MSG");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IW_MSG");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IW_MSG(_arg_iwid , _arg_msg );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IW_MSG", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IW_MSG", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IW_MSG");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IW_MSG", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iwid;
    _ostrm << _arg_msg;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetLandmark(const char* _arg_user_id ,
                                                                            const ::itransport::Itpt_IR& _arg_ir ,
                                                                            ::itransport::StringList_out _arg_landMarks ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetLandmark");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetLandmark");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetLandmark(_arg_user_id , _arg_ir ,
                                                  _arg_landMarks );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetLandmark", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetLandmark", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetLandmark");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetLandmark", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_ir;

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

  _istrm >> _arg_landMarks;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendEMASAlarm(const char* _arg_user_id ,
                                                                                  const ::itransport::Tech_Alarm_EMAS& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendEMASAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendEMASAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendEMASAlarm(_arg_user_id ,
                                                        _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendEMASAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendEMASAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendEMASAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendEMASAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendGLIDEAlarm(const char* _arg_user_id ,
                                                                                   const ::itransport::Tech_Alarm_GLIDE& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendGLIDEAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendGLIDEAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendGLIDEAlarm(_arg_user_id ,
                                                         _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendGLIDEAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendGLIDEAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendGLIDEAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendGLIDEAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendOPEAlarm(const char* _arg_user_id ,
                                                                                 const ::itransport::ITPT_UMH_ITSAlarmOpen& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendOPEAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendOPEAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendOPEAlarm(_arg_user_id ,
                                                       _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendOPEAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendOPEAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendOPEAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendOPEAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CancelSending(const char* _arg_user_id ,
                                                                                  const char* _arg_alarm_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CancelSending");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CancelSending");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CancelSending(_arg_user_id ,
                                                        _arg_alarm_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CancelSending", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CancelSending", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CancelSending");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CancelSending", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_New_EMAS(const char* _arg_user_id ,
                                                                                         const ::itransport::Tech_Alarm_EMAS& _arg_alarm ,
                                                                                         ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_New_EMAS");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EMAS");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_New_EMAS(_arg_user_id ,
                                                               _arg_alarm ,
                                                               _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EMAS", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EMAS", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EMAS");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_New_EMAS", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_New_GLIDE(const char* _arg_user_id ,
                                                                                          const ::itransport::Tech_Alarm_GLIDE& _arg_alarm ,
                                                                                          ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_New_GLIDE");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_New_GLIDE");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_New_GLIDE(_arg_user_id ,
                                                                _arg_alarm ,
                                                                _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_GLIDE", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_GLIDE", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_New_GLIDE");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_New_GLIDE", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_False(const char* _arg_user_id ,
                                                                                      const char* _arg_alarm_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_False");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_False");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_False(_arg_user_id ,
                                                            _arg_alarm_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_False", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_False", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_False");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_False", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_Close(const char* _arg_user_id ,
                                                                                      const char* _arg_alarm_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_Close");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_Close");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_Close(_arg_user_id ,
                                                            _arg_alarm_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_Close", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_Close", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_Close");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_Close", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CurrentWorkOrder(const char* _arg_user_id ,
                                                                                     ::itransport::UMH_ITPT_WO_List_out _arg_wo_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CurrentWorkOrder");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CurrentWorkOrder");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CurrentWorkOrder(_arg_user_id ,
                                                           _arg_wo_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CurrentWorkOrder", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CurrentWorkOrder", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CurrentWorkOrder");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CurrentWorkOrder", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_wo_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_WorkOrderChildren(const char* _arg_user_id ,
                                                                                      const char* _arg_wo_id ,
                                                                                      ::itransport::UMH_ITPT_WO_List_out _arg_children ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_WorkOrderChildren");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_WorkOrderChildren");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_WorkOrderChildren(_arg_user_id ,
                                                            _arg_wo_id ,
                                                            _arg_children );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_WorkOrderChildren", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_WorkOrderChildren", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_WorkOrderChildren");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_WorkOrderChildren", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_wo_id;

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

  _istrm >> _arg_children;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_HistWorkOrder72hr(const char* _arg_user_id ,
                                                                                      ::itransport::UMH_ITPT_WO_List_out _arg_wo_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_HistWorkOrder72hr");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_HistWorkOrder72hr");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_HistWorkOrder72hr(_arg_user_id ,
                                                            _arg_wo_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_HistWorkOrder72hr", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_HistWorkOrder72hr", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_HistWorkOrder72hr");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_HistWorkOrder72hr", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_wo_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_AnyWorkOrder(const char* _arg_user_id ,
                                                                                 const char* _arg_wo_id ,
                                                                                 ::itransport::UMH_ITPT_WO_out _arg_wo ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_AnyWorkOrder");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_AnyWorkOrder");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_AnyWorkOrder(_arg_user_id ,
                                                       _arg_wo_id , _arg_wo );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_AnyWorkOrder", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_AnyWorkOrder", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_AnyWorkOrder");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_AnyWorkOrder", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_wo_id;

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

  _istrm >> _arg_wo;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_HistWorkOrder(const char* _arg_user_id ,
                                                                                  ::CORBA::LongLong _arg_startTime ,
                                                                                  ::CORBA::LongLong _arg_endTime ,
                                                                                  ::itransport::UMH_ITPT_WO_List_out _arg_wo_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_HistWorkOrder");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_HistWorkOrder");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_HistWorkOrder(_arg_user_id ,
                                                        _arg_startTime ,
                                                        _arg_endTime ,
                                                        _arg_wo_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_HistWorkOrder", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_HistWorkOrder", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_HistWorkOrder");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_HistWorkOrder", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_startTime;
    _ostrm << _arg_endTime;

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

  _istrm >> _arg_wo_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CurrentOPEStatus(const char* _arg_user_id ,
                                                                                     ::itransport::OPE_Status_List_out _arg_ope_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CurrentOPEStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CurrentOPEStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CurrentOPEStatus(_arg_user_id ,
                                                           _arg_ope_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CurrentOPEStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CurrentOPEStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CurrentOPEStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CurrentOPEStatus", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_ope_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_FailureClass(const char* _arg_iw_id ,
                                                                                     ::itransport::UMH_FailureClass_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_FailureClass");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_FailureClass");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_FailureClass(_arg_iw_id ,
                                                           _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_FailureClass", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_FailureClass", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_FailureClass");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_FailureClass", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_ProblemCode(const char* _arg_iw_id ,
                                                                                    ::itransport::UMH_ProblemCode_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_ProblemCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_ProblemCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_ProblemCode(_arg_iw_id ,
                                                          _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_ProblemCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_ProblemCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_ProblemCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_ProblemCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_SignalInv(const char* _arg_iw_id ,
                                                                                  ::itransport::UMH_SignalInv_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_SignalInv");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_SignalInv");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_SignalInv(_arg_iw_id ,
                                                        _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_SignalInv", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_SignalInv", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_SignalInv");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_SignalInv", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_LaborCode(const char* _arg_iw_id ,
                                                                                  ::itransport::UMH_LaborCode_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_LaborCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_LaborCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_LaborCode(_arg_iw_id ,
                                                        _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_LaborCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_LaborCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_LaborCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_LaborCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_Contractor(const char* _arg_iw_id ,
                                                                                   ::itransport::UMH_Contractor_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_Contractor");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_Contractor");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_Contractor(_arg_iw_id ,
                                                         _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_Contractor", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_Contractor", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_Contractor");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_Contractor", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_Get_WO_Status(const char* _arg_iw_id ,
                                                                                  ::itransport::UMH_WO_Status_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_Get_WO_Status");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_Get_WO_Status");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_Get_WO_Status(_arg_iw_id ,
                                                        _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_Get_WO_Status", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_Get_WO_Status", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_Get_WO_Status");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_Get_WO_Status", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_WO_Priority(const char* _arg_iw_id ,
                                                                                ::itransport::UMH_WO_Priority_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_WO_Priority");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_WO_Priority");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_WO_Priority(_arg_iw_id , _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_WO_Priority", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_WO_Priority", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_WO_Priority");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_WO_Priority", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_WO_Hierarchy(const char* _arg_iw_id ,
                                                                                 ::itransport::UMH_WO_Hierarchy_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_WO_Hierarchy");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_WO_Hierarchy");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_WO_Hierarchy(_arg_iw_id , _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_WO_Hierarchy", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_WO_Hierarchy", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_WO_Hierarchy");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_WO_Hierarchy", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_Get_CallerOrigin(const char* _arg_iw_id ,
                                                                                             ::itransport::StringSeq_out _arg_origin_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_Get_CallerOrigin");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_Get_CallerOrigin");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_Get_CallerOrigin(_arg_iw_id ,
                                                                   _arg_origin_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_Get_CallerOrigin", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_Get_CallerOrigin", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_Get_CallerOrigin");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_Get_CallerOrigin", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_origin_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_Eway_Ent_Ext_Desc(const char* _arg_iw_id ,
                                                                                      ::itransport::Eway_Ent_Ext_Desc_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_Eway_Ent_Ext_Desc");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_Eway_Ent_Ext_Desc");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_Eway_Ent_Ext_Desc(_arg_iw_id ,
                                                            _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_Eway_Ent_Ext_Desc", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_Eway_Ent_Ext_Desc", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_Eway_Ent_Ext_Desc");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_Eway_Ent_Ext_Desc", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_GLIDE_Tech_Alarm_Desc(const char* _arg_iw_id ,
                                                                                          ::itransport::GLIDE_Tech_Alarm_Desc_Seq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_GLIDE_Tech_Alarm_Desc");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_GLIDE_Tech_Alarm_Desc");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_GLIDE_Tech_Alarm_Desc(_arg_iw_id ,
                                                                _arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_GLIDE_Tech_Alarm_Desc", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_GLIDE_Tech_Alarm_Desc", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_GLIDE_Tech_Alarm_Desc");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_GLIDE_Tech_Alarm_Desc", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ConfirmDuplicate_Alarm(const char* _arg_user_id ,
                                                                                       ::CORBA::Long _arg_unique_id ,
                                                                                       ::CORBA::Boolean _arg_confirm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ConfirmDuplicate_Alarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ConfirmDuplicate_Alarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ConfirmDuplicate_Alarm(_arg_user_id ,
                                                             _arg_unique_id ,
                                                             _arg_confirm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ConfirmDuplicate_Alarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ConfirmDuplicate_Alarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ConfirmDuplicate_Alarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ConfirmDuplicate_Alarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_unique_id;
    _ostrm << _arg_confirm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetDuplicate_Alarms(const char* _arg_user_id ,
                                                                                    ::itransport::UMH_Dup_Alarm_List_out _arg_dup_alarm_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetDuplicate_Alarms");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetDuplicate_Alarms");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetDuplicate_Alarms(_arg_user_id ,
                                                          _arg_dup_alarm_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetDuplicate_Alarms", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetDuplicate_Alarms", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetDuplicate_Alarms");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetDuplicate_Alarms", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_dup_alarm_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetKPEEqtStatus(::itransport::KPEEqtStatusSeq_out _arg_statusList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetKPEEqtStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetKPEEqtStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetKPEEqtStatus(_arg_statusList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetKPEEqtStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetKPEEqtStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetKPEEqtStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetKPEEqtStatus", 1);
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
  _istrm >> _arg_statusList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_KPECamList(::itransport::KPECamInfoStructSeq_out _arg_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_KPECamList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_KPECamList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_KPECamList(_arg_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_KPECamList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_KPECamList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_KPECamList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_KPECamList", 1);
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
  _istrm >> _arg_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_New_JEye(const char* _arg_user_id ,
                                                                                     const ::itransport::Tech_Alarm_JEYE& _arg_alarm ,
                                                                                     ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_New_JEye");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_New_JEye");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_New_JEye(_arg_user_id ,
                                                           _arg_alarm ,
                                                           _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_New_JEye", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_New_JEye", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_New_JEye");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_New_JEye", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_Update_PMCS(const char* _arg_user_id ,
                                                                                        const ::itransport::Reading_Alarm_PMCS& _arg_alarm ,
                                                                                        ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_Update_PMCS");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_Update_PMCS");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_Update_PMCS(_arg_user_id ,
                                                              _arg_alarm ,
                                                              _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_Update_PMCS", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_Update_PMCS", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_Update_PMCS");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_Update_PMCS", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_Update_Fire(const char* _arg_user_id ,
                                                                                        const ::itransport::Reading_Alarm_Fire& _arg_alarm ,
                                                                                        ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_Update_Fire");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_Update_Fire");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_Update_Fire(_arg_user_id ,
                                                              _arg_alarm ,
                                                              _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_Update_Fire", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_Update_Fire", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_Update_Fire");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_Update_Fire", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_Update_Threshold(const char* _arg_user_id ,
                                                                                             const ::itransport::Tech_Alarm_TTDThreshold& _arg_alarm ,
                                                                                             ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_Update_Threshold");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_Update_Threshold");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_Update_Threshold(_arg_user_id ,
                                                                   _arg_alarm ,
                                                                   _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_Update_Threshold", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_Update_Threshold", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_Update_Threshold");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_Update_Threshold", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendJEyeAlarm(const char* _arg_user_id ,
                                                                                  const ::itransport::Tech_Alarm_JEYE& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendJEyeAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendJEyeAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendJEyeAlarm(_arg_user_id ,
                                                        _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendJEyeAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendJEyeAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendJEyeAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendJEyeAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendPMCSAlarm(const char* _arg_user_id ,
                                                                                  const ::itransport::Reading_Alarm_PMCS& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendPMCSAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendPMCSAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendPMCSAlarm(_arg_user_id ,
                                                        _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendPMCSAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendPMCSAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendPMCSAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendPMCSAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendFireAlarm(const char* _arg_user_id ,
                                                                                  const ::itransport::Reading_Alarm_Fire& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendFireAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendFireAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendFireAlarm(_arg_user_id ,
                                                        _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendFireAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendFireAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendFireAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendFireAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendThresholdAlarm(const char* _arg_user_id ,
                                                                                       const ::itransport::Tech_Alarm_TTDThreshold& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendThresholdAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendThresholdAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendThresholdAlarm(_arg_user_id ,
                                                             _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendThresholdAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendThresholdAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendThresholdAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendThresholdAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Config_SendExtLink(const char* _arg_user_id ,
                                                                                   const ::itransport::Interface_Status& _arg_info ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Config_SendExtLink");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Config_SendExtLink");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Config_SendExtLink(_arg_user_id ,
                                                         _arg_info );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Config_SendExtLink", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Config_SendExtLink", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Config_SendExtLink");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Config_SendExtLink", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_info;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_SendExtLink(const char* _arg_user_id ,
                                                                                ::itransport::Interface_Status_Seq_out _arg_infos ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_SendExtLink");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_SendExtLink");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_SendExtLink(_arg_user_id ,
                                                      _arg_infos );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_SendExtLink", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_SendExtLink", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_SendExtLink");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_SendExtLink", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_infos;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetJEyeEquipmentList(const char* _arg_user_id ,
                                                                                     ::itransport::JEyeEquipment_Seq_out _arg_eqts ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetJEyeEquipmentList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetJEyeEquipmentList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetJEyeEquipmentList(_arg_user_id ,
                                                           _arg_eqts );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetJEyeEquipmentList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetJEyeEquipmentList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetJEyeEquipmentList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetJEyeEquipmentList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;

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

  _istrm >> _arg_eqts;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetIRIDByELSID_KPE(const char* _arg_userid ,
                                                                                   ::CORBA::Long _arg_els_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetIRIDByELSID_KPE");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetIRIDByELSID_KPE");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetIRIDByELSID_KPE(_arg_userid ,
                                                         _arg_els_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetIRIDByELSID_KPE", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetIRIDByELSID_KPE", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetIRIDByELSID_KPE");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetIRIDByELSID_KPE", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_els_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_New_ST(const char* _arg_user_id ,
                                                                                   const ::itransport::Tech_Alarm_ST& _arg_alarm ,
                                                                                   ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_New_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_New_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_New_ST(_arg_user_id ,
                                                         _arg_alarm ,
                                                         _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_New_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_New_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_New_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_New_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendSTAlarm(const char* _arg_user_id ,
                                                                                const ::itransport::Tech_Alarm_ST& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendSTAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendSTAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendSTAlarm(_arg_user_id ,
                                                      _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendSTAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendSTAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendSTAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendSTAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_CallinAlarm_Update_ST(const char* _arg_user_id ,
                                                                                      const ::itransport::Reading_Alarm_ST& _arg_alarm ,
                                                                                      ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_CallinAlarm_Update_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_CallinAlarm_Update_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_CallinAlarm_Update_ST(_arg_user_id ,
                                                            _arg_alarm ,
                                                            _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_CallinAlarm_Update_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_CallinAlarm_Update_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_CallinAlarm_Update_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_CallinAlarm_Update_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendSTReadingAlarm(const char* _arg_user_id ,
                                                                                       const ::itransport::Reading_Alarm_ST& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendSTReadingAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendSTReadingAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendSTReadingAlarm(_arg_user_id ,
                                                             _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendSTReadingAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendSTReadingAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendSTReadingAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendSTReadingAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEMASTunnelVMSEqtList(::itransport::StringSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEMASTunnelVMSEqtList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEMASTunnelVMSEqtList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEMASTunnelVMSEqtList(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEMASTunnelVMSEqtList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEMASTunnelVMSEqtList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEMASTunnelVMSEqtList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEMASTunnelVMSEqtList", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_ITSPicCode(const char* _arg_its_id ,
                                                                                     const char* _arg_pic_type ,
                                                                                     ::itransport::ITSPicCodeStructSeq_out _arg_picc_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_ITSPicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_ITSPicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_ITSPicCode(_arg_its_id ,
                                                           _arg_pic_type ,
                                                           _arg_picc_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_ITSPicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_ITSPicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_ITSPicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_ITSPicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_its_id;
    _ostrm << _arg_pic_type;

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

  _istrm >> _arg_picc_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Add_ITSPicCode(const char* _arg_userid ,
                                                                               const ::itransport::ITSPicCodeStruct& _arg_picc ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Add_ITSPicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Add_ITSPicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Add_ITSPicCode(_arg_userid , _arg_picc );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Add_ITSPicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Add_ITSPicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Add_ITSPicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Add_ITSPicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_picc;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Modify_ITSPicCode(const char* _arg_userid ,
                                                                                  const ::itransport::ITSPicCodeStruct& _arg_picc ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Modify_ITSPicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Modify_ITSPicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Modify_ITSPicCode(_arg_userid ,
                                                        _arg_picc );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Modify_ITSPicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Modify_ITSPicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Modify_ITSPicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Modify_ITSPicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_picc;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Delete_ITSPicCode(const char* _arg_userid ,
                                                                                  const ::itransport::ITSPicCodeStruct& _arg_picc ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Delete_ITSPicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Delete_ITSPicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Delete_ITSPicCode(_arg_userid ,
                                                        _arg_picc );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Delete_ITSPicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Delete_ITSPicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Delete_ITSPicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Delete_ITSPicCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_picc;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_EquipmentList(const char* _arg_eqt_type ,
                                                                                  const char* _arg_its_id ,
                                                                                  ::itransport::EMASEqtInfoStructSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_EquipmentList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_EquipmentList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_EquipmentList(_arg_eqt_type ,
                                                        _arg_its_id ,
                                                        _arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_EquipmentList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_EquipmentList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_EquipmentList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_EquipmentList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_type;
    _ostrm << _arg_its_id;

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

  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_EqtStatus_ST(const char* _arg_eqt_id ,
                                                                                 ::CORBA::Any_out _arg_status ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_EqtStatus_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_EqtStatus_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_EqtStatus_ST(_arg_eqt_id ,
                                                       _arg_status );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_EqtStatus_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_EqtStatus_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_EqtStatus_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_EqtStatus_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eqt_id;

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

    _istrm >> _arg_status;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_ST_Default_VMS_Color(::itransport::ST_VMS_Type _arg_vmsType ,
                                                                                         ::CORBA::String_out _arg_value ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_ST_Default_VMS_Color");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_ST_Default_VMS_Color");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_ST_Default_VMS_Color(_arg_vmsType ,
                                                               _arg_value );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_ST_Default_VMS_Color", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_ST_Default_VMS_Color", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_ST_Default_VMS_Color");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_ST_Default_VMS_Color", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << (CORBA::ULong)_arg_vmsType;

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
    _istrm >> _arg_value;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_VMSLibrary_ST(::itransport::ST_VMS_Type _arg_vmsType ,
                                                                                  ::CORBA::Short _arg_eway_code ,
                                                                                  ::CORBA::Long _arg_cate ,
                                                                                  ::itransport::T_ST_VMS_Seq_out _arg_vmsSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_VMSLibrary_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_VMSLibrary_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_VMSLibrary_ST(_arg_vmsType ,
                                                        _arg_eway_code ,
                                                        _arg_cate ,
                                                        _arg_vmsSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_VMSLibrary_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_VMSLibrary_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_VMSLibrary_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_VMSLibrary_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << (CORBA::ULong)_arg_vmsType;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_vmsSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateList_VMSLibrary_ST(::itransport::ST_VMS_Type _arg_vmsType ,
                                                                                         const char* _arg_userid ,
                                                                                         ::CORBA::Short _arg_eway_code ,
                                                                                         ::CORBA::Long _arg_cate ,
                                                                                         const ::itransport::T_ST_VMS_Seq& _arg_vmsSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateList_VMSLibrary_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateList_VMSLibrary_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateList_VMSLibrary_ST(_arg_vmsType ,
                                                               _arg_userid ,
                                                               _arg_eway_code ,
                                                               _arg_cate ,
                                                               _arg_vmsSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateList_VMSLibrary_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateList_VMSLibrary_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateList_VMSLibrary_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateList_VMSLibrary_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << (CORBA::ULong)_arg_vmsType;
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_vmsSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_TaggedEqtList_ST(::itransport::EMASEqtInfoStructSeq_out _arg_eqt_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_TaggedEqtList_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_TaggedEqtList_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_TaggedEqtList_ST(_arg_eqt_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_TaggedEqtList_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_TaggedEqtList_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_TaggedEqtList_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_TaggedEqtList_ST", 1);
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
  _istrm >> _arg_eqt_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_RBBIMessageList_ST(::CORBA::Short _arg_zone_id ,
                                                                                       ::itransport::RBBI_Message_StructSeq_out _arg_rbbi_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_RBBIMessageList_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_RBBIMessageList_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_RBBIMessageList_ST(_arg_zone_id ,
                                                             _arg_rbbi_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_RBBIMessageList_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_RBBIMessageList_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_RBBIMessageList_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_RBBIMessageList_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_zone_id;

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

  _istrm >> _arg_rbbi_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_IR_ClearFirePlan(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_IR_ClearFirePlan");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_IR_ClearFirePlan");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_IR_ClearFirePlan(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_IR_ClearFirePlan", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_IR_ClearFirePlan", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_IR_ClearFirePlan");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_IR_ClearFirePlan", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ST_Remote_Ctrl(const char* _arg_User_ID ,
                                                                               const char* _arg_Command_Id ,
                                                                               const char* _arg_EquipmentId ,
                                                                               const char* _arg_ControlTypeCode ,
                                                                               const char* _arg_NewValue ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ST_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ST_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ST_Remote_Ctrl(_arg_User_ID ,
                                                     _arg_Command_Id ,
                                                     _arg_EquipmentId ,
                                                     _arg_ControlTypeCode ,
                                                     _arg_NewValue );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ST_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ST_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ST_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ST_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;
    _ostrm << _arg_NewValue;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ST_Remote_Ctrl_Tagging(const char* _arg_User_ID ,
                                                                                       const char* _arg_Command_Id ,
                                                                                       const char* _arg_EquipmentId ,
                                                                                       const char* _arg_ControlTypeCode ,
                                                                                       ::CORBA::Short _arg_NewValue ,
                                                                                       const char* _arg_Comments ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ST_Remote_Ctrl_Tagging");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ST_Remote_Ctrl_Tagging");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ST_Remote_Ctrl_Tagging(_arg_User_ID ,
                                                             _arg_Command_Id ,
                                                             _arg_EquipmentId ,
                                                             _arg_ControlTypeCode ,
                                                             _arg_NewValue ,
                                                             _arg_Comments );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ST_Remote_Ctrl_Tagging", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ST_Remote_Ctrl_Tagging", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ST_Remote_Ctrl_Tagging");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ST_Remote_Ctrl_Tagging", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;
    _ostrm << _arg_NewValue;
    _ostrm << _arg_Comments;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_ST_Default_Remote_Ctrl(const char* _arg_User_ID ,
                                                                                       const char* _arg_Command_Id ,
                                                                                       const char* _arg_EquipmentId ,
                                                                                       const char* _arg_ControlTypeCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_ST_Default_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_ST_Default_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_ST_Default_Remote_Ctrl(_arg_User_ID ,
                                                             _arg_Command_Id ,
                                                             _arg_EquipmentId ,
                                                             _arg_ControlTypeCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_ST_Default_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_ST_Default_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_ST_Default_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_ST_Default_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_Id;
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_ControlTypeCode;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_EwayVmsCate(::CORBA::Short _arg_eway_code ,
                                                                                      ::itransport::VMSLibGeneralStructSeq_out _arg_cate_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_EwayVmsCate");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_EwayVmsCate");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_EwayVmsCate(_arg_eway_code ,
                                                            _arg_cate_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_EwayVmsCate", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_EwayVmsCate", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_EwayVmsCate");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_EwayVmsCate", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;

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

  _istrm >> _arg_cate_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_FirePlans_ST(::CORBA::Short _arg_fire_area_id ,
                                                                                 ::CORBA::Short _arg_activation_flag ,
                                                                                 ::itransport::PrdPlanStructSeq_out _arg_pp_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_FirePlans_ST");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_FirePlans_ST");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_FirePlans_ST(_arg_fire_area_id ,
                                                       _arg_activation_flag ,
                                                       _arg_pp_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_FirePlans_ST", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_FirePlans_ST", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_FirePlans_ST");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_FirePlans_ST", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_fire_area_id;
    _ostrm << _arg_activation_flag;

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

  _istrm >> _arg_pp_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEMASNoRTStatus(::itransport::EMAS_NoRT_StructSeq_out _arg_noRTList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEMASNoRTStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEMASNoRTStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEMASNoRTStatus(_arg_noRTList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEMASNoRTStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEMASNoRTStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEMASNoRTStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEMASNoRTStatus", 1);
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
  _istrm >> _arg_noRTList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMASNoRTAck(const char* _arg_EquipmentId ,
                                                                            const char* _arg_attrCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMASNoRTAck");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMASNoRTAck");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMASNoRTAck(_arg_EquipmentId ,
                                                  _arg_attrCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMASNoRTAck", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMASNoRTAck", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMASNoRTAck");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMASNoRTAck", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_attrCode;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_JunctionIR_New(const char* _arg_userid ,
                                                                               const ::itransport::Itpt_IR_Seq& _arg_junction_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_JunctionIR_New");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_JunctionIR_New");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_JunctionIR_New(_arg_userid ,
                                                     _arg_junction_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_JunctionIR_New", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_JunctionIR_New", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_JunctionIR_New");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_JunctionIR_New", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_junction_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_JunctionIR_Update(const char* _arg_userid ,
                                                                                  const ::itransport::Itpt_IR_Seq& _arg_junction_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_JunctionIR_Update");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_JunctionIR_Update");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_JunctionIR_Update(_arg_userid ,
                                                        _arg_junction_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_JunctionIR_Update", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_JunctionIR_Update", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_JunctionIR_Update");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_JunctionIR_Update", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_junction_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_JunctionIR_Closure(const char* _arg_userid ,
                                                                                   const ::itransport::Itpt_IR_Seq& _arg_junction_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_JunctionIR_Closure");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_JunctionIR_Closure");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_JunctionIR_Closure(_arg_userid ,
                                                         _arg_junction_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_JunctionIR_Closure", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_JunctionIR_Closure", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_JunctionIR_Closure");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_JunctionIR_Closure", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_junction_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_JunctionIR_Hist_Update(const char* _arg_userid ,
                                                                                       const ::itransport::Itpt_IR_Seq& _arg_junction_ir ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_JunctionIR_Hist_Update");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_JunctionIR_Hist_Update");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_JunctionIR_Hist_Update(_arg_userid ,
                                                             _arg_junction_ir );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_JunctionIR_Hist_Update", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_JunctionIR_Hist_Update", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_JunctionIR_Hist_Update");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_JunctionIR_Hist_Update", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_junction_ir;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_JunctionIR_Get(const char* _arg_userid ,
                                                                               ::CORBA::Long _arg_irID ,
                                                                               ::itransport::Itpt_IR_Seq_out _arg_ir ,
                                                                               ::CORBA::Boolean_out _arg_edit_flag ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_JunctionIR_Get");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_JunctionIR_Get");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_JunctionIR_Get(_arg_userid , _arg_irID ,
                                                     _arg_ir , _arg_edit_flag );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_JunctionIR_Get", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_JunctionIR_Get", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_JunctionIR_Get");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_JunctionIR_Get", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_irID;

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

  _istrm >> _arg_ir;

    _istrm >> _arg_edit_flag;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetVMSTemplateList(const char* _arg_system ,
                                                                                   const char* _arg_equipmentType ,
                                                                                   ::itransport::StringSeq_out _arg_templateName ,
                                                                                   ::itransport::StringSeq_out _arg_content ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetVMSTemplateList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetVMSTemplateList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetVMSTemplateList(_arg_system ,
                                                         _arg_equipmentType ,
                                                         _arg_templateName ,
                                                         _arg_content );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetVMSTemplateList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetVMSTemplateList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetVMSTemplateList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetVMSTemplateList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_system;
    _ostrm << _arg_equipmentType;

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

  _istrm >> _arg_templateName;

  _istrm >> _arg_content;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEac_Config_VMS_Lib(const char* _arg_userid ,
                                                                                      ::itransport::Eac_Config_VMS_Lib_Seq_out _arg_config_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEac_Config_VMS_Lib");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEac_Config_VMS_Lib");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEac_Config_VMS_Lib(_arg_userid ,
                                                            _arg_config_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEac_Config_VMS_Lib", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEac_Config_VMS_Lib", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEac_Config_VMS_Lib");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEac_Config_VMS_Lib", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

  _istrm >> _arg_config_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetPgs_Config_VMS_Lib(const char* _arg_userid ,
                                                                                      ::itransport::Pgs_Config_VMS_Lib_Seq_out _arg_config_list ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetPgs_Config_VMS_Lib");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetPgs_Config_VMS_Lib");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetPgs_Config_VMS_Lib(_arg_userid ,
                                                            _arg_config_list );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetPgs_Config_VMS_Lib", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetPgs_Config_VMS_Lib", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetPgs_Config_VMS_Lib");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetPgs_Config_VMS_Lib", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

  _istrm >> _arg_config_list;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetVMS1Library(::CORBA::Short _arg_eac_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_VMS1_Seq_out _arg_vms1seq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetVMS1Library");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetVMS1Library");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetVMS1Library(_arg_eac_code ,
                                                     _arg_cate , _arg_vms1seq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetVMS1Library", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetVMS1Library", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetVMS1Library");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetVMS1Library", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eac_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_vms1seq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetVMS2Library(::CORBA::Short _arg_eac_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_VMS2_Seq_out _arg_vms2seq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetVMS2Library");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetVMS2Library");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetVMS2Library(_arg_eac_code ,
                                                     _arg_cate , _arg_vms2seq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetVMS2Library", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetVMS2Library", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetVMS2Library");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetVMS2Library", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eac_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_vms2seq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetCVMSLibrary(::CORBA::Short _arg_eac_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_CVMS_Seq_out _arg_cvmsseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetCVMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetCVMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetCVMSLibrary(_arg_eac_code ,
                                                     _arg_cate , _arg_cvmsseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetCVMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetCVMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetCVMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetCVMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eac_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_cvmsseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetRVMSLibrary(::CORBA::Short _arg_eac_code ,
                                                                               ::CORBA::Long _arg_cate ,
                                                                               ::itransport::T_RVMS_Seq_out _arg_rvmsseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetRVMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetRVMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetRVMSLibrary(_arg_eac_code ,
                                                     _arg_cate , _arg_rvmsseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetRVMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetRVMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetRVMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetRVMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eac_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_rvmsseq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListVMS1Library(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_VMS1_Seq& _arg_vms1seq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListVMS1Library");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListVMS1Library");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListVMS1Library(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_vms1seq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListVMS1Library", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListVMS1Library", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListVMS1Library");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListVMS1Library", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_vms1seq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListVMS2Library(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_VMS2_Seq& _arg_vms2seq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListVMS2Library");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListVMS2Library");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListVMS2Library(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_vms2seq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListVMS2Library", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListVMS2Library", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListVMS2Library");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListVMS2Library", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_vms2seq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListCVMSLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_CVMS_Seq& _arg_cvmsseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListCVMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListCVMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListCVMSLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_cvmsseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListCVMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListCVMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListCVMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListCVMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_cvmsseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListRVMSLibrary(const char* _arg_userid ,
                                                                                      ::CORBA::Short _arg_eway_code ,
                                                                                      ::CORBA::Long _arg_cate ,
                                                                                      const ::itransport::T_RVMS_Seq& _arg_rvmsseq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListRVMSLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListRVMSLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListRVMSLibrary(_arg_userid ,
                                                            _arg_eway_code ,
                                                            _arg_cate ,
                                                            _arg_rvmsseq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListRVMSLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListRVMSLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListRVMSLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListRVMSLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_rvmsseq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_VMSDefMsg_By_RoadCode(const char* _arg_vms_type ,
                                                                                          ::CORBA::Short _arg_road_code ,
                                                                                          ::itransport::StringList_out _arg_eqt_id_lst ,
                                                                                          ::itransport::StringList_out _arg_def_msg_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_VMSDefMsg_By_RoadCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_VMSDefMsg_By_RoadCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_VMSDefMsg_By_RoadCode(_arg_vms_type ,
                                                                _arg_road_code ,
                                                                _arg_eqt_id_lst ,
                                                                _arg_def_msg_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_VMSDefMsg_By_RoadCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_VMSDefMsg_By_RoadCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_VMSDefMsg_By_RoadCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_VMSDefMsg_By_RoadCode", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_vms_type;
    _ostrm << _arg_road_code;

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

  _istrm >> _arg_eqt_id_lst;

  _istrm >> _arg_def_msg_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEAEquipmentList(const char* _arg_equipmentType ,
                                                                                   ::itransport::EAEqtInfoStructSeq_out _arg_eaEquipList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEAEquipmentList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEAEquipmentList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEAEquipmentList(_arg_equipmentType ,
                                                         _arg_eaEquipList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEAEquipmentList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEAEquipmentList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEAEquipmentList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEAEquipmentList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_equipmentType;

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

  _istrm >> _arg_eaEquipList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetPGSEquipmentList(const char* _arg_equipmentType ,
                                                                                    ::itransport::PGSEqtInfoStructSeq_out _arg_eaEquipList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetPGSEquipmentList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetPGSEquipmentList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetPGSEquipmentList(_arg_equipmentType ,
                                                          _arg_eaEquipList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetPGSEquipmentList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetPGSEquipmentList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetPGSEquipmentList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetPGSEquipmentList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_equipmentType;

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

  _istrm >> _arg_eaEquipList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfigEAEquipMapping(::itransport::EaEqtLinkMappingStructSeq_out _arg_wcs_link_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfigEAEquipMapping");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfigEAEquipMapping");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfigEAEquipMapping(_arg_wcs_link_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfigEAEquipMapping", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfigEAEquipMapping", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfigEAEquipMapping");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfigEAEquipMapping", 1);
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
  _istrm >> _arg_wcs_link_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEAEqtStatus(::itransport::EAEqt_Status_Seq_out _arg_opeStatusSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEAEqtStatus");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEAEqtStatus");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEAEqtStatus(_arg_opeStatusSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEAEqtStatus", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEAEqtStatus", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEAEqtStatus");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEAEqtStatus", 1);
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
  _istrm >> _arg_opeStatusSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_New_EA(const char* _arg_user_id ,
                                                                                       const ::itransport::Tech_Alarm_EA& _arg_alarm ,
                                                                                       ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_New_EA");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EA");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_New_EA(_arg_user_id ,
                                                             _arg_alarm ,
                                                             _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EA", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EA", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_New_EA");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_New_EA", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_SendEAAlarm(const char* _arg_user_id ,
                                                                                const ::itransport::Tech_Alarm_EA& _arg_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_SendEAAlarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_SendEAAlarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_SendEAAlarm(_arg_user_id ,
                                                      _arg_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_SendEAAlarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_SendEAAlarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_SendEAAlarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_SendEAAlarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EA_Remote_Ctrl(const char* _arg_User_ID ,
                                                                               const char* _arg_Command_ID ,
                                                                               const ::itransport::EARemoteCtrlData& _arg_remoteCtrl ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EA_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EA_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EA_Remote_Ctrl(_arg_User_ID ,
                                                     _arg_Command_ID ,
                                                     _arg_remoteCtrl );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EA_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EA_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EA_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EA_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_ID;
    _ostrm << _arg_remoteCtrl;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EA_Remote_Ctrl_Tagging(const char* _arg_User_ID ,
                                                                                       const char* _arg_equipmentId ,
                                                                                       ::CORBA::Short _arg_mode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EA_Remote_Ctrl_Tagging");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EA_Remote_Ctrl_Tagging");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EA_Remote_Ctrl_Tagging(_arg_User_ID ,
                                                             _arg_equipmentId ,
                                                             _arg_mode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EA_Remote_Ctrl_Tagging", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EA_Remote_Ctrl_Tagging", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EA_Remote_Ctrl_Tagging");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EA_Remote_Ctrl_Tagging", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_equipmentId;
    _ostrm << _arg_mode;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetAlertSnapshot(const char* _arg_userID ,
                                                                                 const char* _arg_alertID ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetAlertSnapshot");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetAlertSnapshot");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetAlertSnapshot(_arg_userID ,
                                                       _arg_alertID );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetAlertSnapshot", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetAlertSnapshot", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetAlertSnapshot");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetAlertSnapshot", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userID;
    _ostrm << _arg_alertID;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEndPointCorridorID(const char* _arg_road_name ,
                                                                                      ::CORBA::Float _arg_km_mark ,
                                                                                      ::CORBA::Short _arg_dir ,
                                                                                      ::CORBA::Long_out _arg_eac_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEndPointCorridorID");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEndPointCorridorID");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEndPointCorridorID(_arg_road_name ,
                                                            _arg_km_mark ,
                                                            _arg_dir ,
                                                            _arg_eac_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEndPointCorridorID", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEndPointCorridorID", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEndPointCorridorID");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEndPointCorridorID", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_road_name;
    _ostrm << _arg_km_mark;
    _ostrm << _arg_dir;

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

    _istrm >> _arg_eac_id;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EA_Default_VMSMSG_Set(const char* _arg_EquipmentId ,
                                                                                      const char* _arg_cmd ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EA_Default_VMSMSG_Set");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EA_Default_VMSMSG_Set");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EA_Default_VMSMSG_Set(_arg_EquipmentId ,
                                                            _arg_cmd );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EA_Default_VMSMSG_Set", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EA_Default_VMSMSG_Set", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EA_Default_VMSMSG_Set");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EA_Default_VMSMSG_Set", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_EquipmentId;
    _ostrm << _arg_cmd;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetItptEquipmentList(const char* _arg_equipmentType ,
                                                                                     ::itransport::ItptEqtInfoStructSeq_out _arg_itptEquipList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetItptEquipmentList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetItptEquipmentList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetItptEquipmentList(_arg_equipmentType ,
                                                           _arg_itptEquipList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetItptEquipmentList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetItptEquipmentList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetItptEquipmentList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetItptEquipmentList", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_equipmentType;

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

  _istrm >> _arg_itptEquipList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UMH_CallinAlarm_New_Itpt(const char* _arg_user_id ,
                                                                                         const ::itransport::Tech_Alarm_Itpt& _arg_alarm ,
                                                                                         ::CORBA::Boolean _arg_send ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UMH_CallinAlarm_New_Itpt");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UMH_CallinAlarm_New_Itpt");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UMH_CallinAlarm_New_Itpt(_arg_user_id ,
                                                               _arg_alarm ,
                                                               _arg_send );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_Itpt", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UMH_CallinAlarm_New_Itpt", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UMH_CallinAlarm_New_Itpt");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UMH_CallinAlarm_New_Itpt", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_user_id;
    _ostrm << _arg_alarm;
    _ostrm << _arg_send;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Messenger_GetOnlineUserList(::itransport::StringSeq_out _arg_userList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Messenger_GetOnlineUserList");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Messenger_GetOnlineUserList");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Messenger_GetOnlineUserList(_arg_userList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Messenger_GetOnlineUserList", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Messenger_GetOnlineUserList", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Messenger_GetOnlineUserList");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Messenger_GetOnlineUserList", 1);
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
  _istrm >> _arg_userList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Messenger_SendMessage(const char* _arg_userId ,
                                                                                      const ::itransport::StringSeq& _arg_userList ,
                                                                                      const char* _arg_message ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Messenger_SendMessage");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Messenger_SendMessage");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Messenger_SendMessage(_arg_userId ,
                                                            _arg_userList ,
                                                            _arg_message );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Messenger_SendMessage", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Messenger_SendMessage", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Messenger_SendMessage");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Messenger_SendMessage", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userId;
    _ostrm << _arg_userList;
    _ostrm << _arg_message;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Messenger_GetLog(const char* _arg_userId ,
                                                                                 ::CORBA::LongLong _arg_startTime ,
                                                                                 ::CORBA::LongLong _arg_endTime ,
                                                                                 ::itransport::MessengerLogItemSeq_out _arg_log ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Messenger_GetLog");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Messenger_GetLog");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Messenger_GetLog(_arg_userId ,
                                                       _arg_startTime ,
                                                       _arg_endTime ,
                                                       _arg_log );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Messenger_GetLog", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Messenger_GetLog", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Messenger_GetLog");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Messenger_GetLog", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userId;
    _ostrm << _arg_startTime;
    _ostrm << _arg_endTime;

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

  _istrm >> _arg_log;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetVmsTemplateConfig(::itransport::VmsTemplateSeq_out _arg_templateList ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetVmsTemplateConfig");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetVmsTemplateConfig");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetVmsTemplateConfig(_arg_templateList );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetVmsTemplateConfig", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetVmsTemplateConfig", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetVmsTemplateConfig");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetVmsTemplateConfig", 1);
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
  _istrm >> _arg_templateList;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Restart_Visinotify(const char* _arg_userid ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Restart_Visinotify");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Restart_Visinotify");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Restart_Visinotify(_arg_userid );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Restart_Visinotify", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Restart_Visinotify", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Restart_Visinotify");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Restart_Visinotify", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEmasImageSnapshot(const char* _arg_userid ,
                                                                                     const char* _arg_alertId ,
                                                                                     ::itransport::byteSeq_out _arg_snapshotFile ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEmasImageSnapshot");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEmasImageSnapshot");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEmasImageSnapshot(_arg_userid ,
                                                           _arg_alertId ,
                                                           _arg_snapshotFile );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEmasImageSnapshot", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEmasImageSnapshot", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEmasImageSnapshot");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEmasImageSnapshot", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_alertId;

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

  _istrm >> _arg_snapshotFile;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetTIPLibrary(::CORBA::Short _arg_eway_code ,
                                                                              ::CORBA::Long _arg_cate ,
                                                                              ::itransport::T_TIP_Seq_out _arg_tipSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetTIPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetTIPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetTIPLibrary(_arg_eway_code ,
                                                    _arg_cate , _arg_tipSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetTIPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetTIPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetTIPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetTIPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tipSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetTEPLibrary(::CORBA::Short _arg_eway_code ,
                                                                              ::CORBA::Long _arg_cate ,
                                                                              ::itransport::T_TEP_Seq_out _arg_tepSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetTEPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetTEPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetTEPLibrary(_arg_eway_code ,
                                                    _arg_cate , _arg_tepSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetTEPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetTEPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetTEPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetTEPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tepSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetTTPLibrary(::CORBA::Short _arg_eway_code ,
                                                                              ::CORBA::Long _arg_cate ,
                                                                              ::itransport::T_TTP_Seq_out _arg_ttpSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetTTPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetTTPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetTTPLibrary(_arg_eway_code ,
                                                    _arg_cate , _arg_ttpSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetTTPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetTTPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetTTPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetTTPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_ttpSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetTSPLibrary(::CORBA::Short _arg_eway_code ,
                                                                              ::CORBA::Long _arg_cate ,
                                                                              ::itransport::T_TSP_Seq_out _arg_tspSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetTSPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetTSPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetTSPLibrary(_arg_eway_code ,
                                                    _arg_cate , _arg_tspSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetTSPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetTSPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetTSPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetTSPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_tspSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetTICLibrary(::CORBA::Short _arg_eway_code ,
                                                                              ::CORBA::Long _arg_cate ,
                                                                              ::itransport::T_TIC_Seq_out _arg_ticSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetTICLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetTICLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetTICLibrary(_arg_eway_code ,
                                                    _arg_cate , _arg_ticSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetTICLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetTICLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetTICLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetTICLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;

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

  _istrm >> _arg_ticSeq;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListTIPLibrary(const char* _arg_userid ,
                                                                                     ::CORBA::Short _arg_eway_code ,
                                                                                     ::CORBA::Long _arg_cate ,
                                                                                     const ::itransport::T_TIP_Seq& _arg_tipSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListTIPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListTIPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListTIPLibrary(_arg_userid ,
                                                           _arg_eway_code ,
                                                           _arg_cate ,
                                                           _arg_tipSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListTIPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListTIPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListTIPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListTIPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tipSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListTEPLibrary(const char* _arg_userid ,
                                                                                     ::CORBA::Short _arg_eway_code ,
                                                                                     ::CORBA::Long _arg_cate ,
                                                                                     const ::itransport::T_TEP_Seq& _arg_tepSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListTEPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListTEPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListTEPLibrary(_arg_userid ,
                                                           _arg_eway_code ,
                                                           _arg_cate ,
                                                           _arg_tepSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListTEPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListTEPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListTEPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListTEPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tepSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListTTPLibrary(const char* _arg_userid ,
                                                                                     ::CORBA::Short _arg_eway_code ,
                                                                                     ::CORBA::Long _arg_cate ,
                                                                                     const ::itransport::T_TTP_Seq& _arg_ttpSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListTTPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListTTPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListTTPLibrary(_arg_userid ,
                                                           _arg_eway_code ,
                                                           _arg_cate ,
                                                           _arg_ttpSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListTTPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListTTPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListTTPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListTTPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_ttpSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListTSPLibrary(const char* _arg_userid ,
                                                                                     ::CORBA::Short _arg_eway_code ,
                                                                                     ::CORBA::Long _arg_cate ,
                                                                                     const ::itransport::T_TSP_Seq& _arg_tspSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListTSPLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListTSPLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListTSPLibrary(_arg_userid ,
                                                           _arg_eway_code ,
                                                           _arg_cate ,
                                                           _arg_tspSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListTSPLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListTSPLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListTSPLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListTSPLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_tspSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_UpdateListTICLibrary(const char* _arg_userid ,
                                                                                     ::CORBA::Short _arg_eway_code ,
                                                                                     ::CORBA::Long _arg_cate ,
                                                                                     const ::itransport::T_TIC_Seq& _arg_ticSeq ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_UpdateListTICLibrary");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_UpdateListTICLibrary");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_UpdateListTICLibrary(_arg_userid ,
                                                           _arg_eway_code ,
                                                           _arg_cate ,
                                                           _arg_ticSeq );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_UpdateListTICLibrary", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_UpdateListTICLibrary", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_UpdateListTICLibrary");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_UpdateListTICLibrary", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_eway_code;
    _ostrm << _arg_cate;
    _ostrm << _arg_ticSeq;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetEmasToggleDuration(const char* _arg_equipmentType ,
                                                                                      ::CORBA::Short_out _arg_duration ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetEmasToggleDuration");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetEmasToggleDuration");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetEmasToggleDuration(_arg_equipmentType ,
                                                            _arg_duration );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetEmasToggleDuration", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetEmasToggleDuration", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetEmasToggleDuration");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetEmasToggleDuration", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_equipmentType;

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

    _istrm >> _arg_duration;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_SetEmasToggleDuration(const char* _arg_userid ,
                                                                                      const char* _arg_equipmentType ,
                                                                                      ::CORBA::Short _arg_duration ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_SetEmasToggleDuration");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_SetEmasToggleDuration");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_SetEmasToggleDuration(_arg_userid ,
                                                            _arg_equipmentType ,
                                                            _arg_duration );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_SetEmasToggleDuration", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_SetEmasToggleDuration", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_SetEmasToggleDuration");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_SetEmasToggleDuration", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_userid;
    _ostrm << _arg_equipmentType;
    _ostrm << _arg_duration;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_EMAS_Full_Graphic_Remote_Ctrl(const char* _arg_User_ID ,
                                                                                              const char* _arg_Command_ID ,
                                                                                              const ::itransport::RemoteControl& _arg_remoteCtrl ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_EMAS_Full_Graphic_Remote_Ctrl");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_EMAS_Full_Graphic_Remote_Ctrl");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_EMAS_Full_Graphic_Remote_Ctrl(_arg_User_ID ,
                                                                    _arg_Command_ID ,
                                                                    _arg_remoteCtrl );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_EMAS_Full_Graphic_Remote_Ctrl", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_EMAS_Full_Graphic_Remote_Ctrl", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_EMAS_Full_Graphic_Remote_Ctrl");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_EMAS_Full_Graphic_Remote_Ctrl", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_User_ID;
    _ostrm << _arg_Command_ID;
    _ostrm << _arg_remoteCtrl;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Update_Event_Count(const char* _arg_iw_id ,
                                                                                   ::CORBA::Long _arg_num_event ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Update_Event_Count");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Update_Event_Count");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Update_Event_Count(_arg_iw_id ,
                                                         _arg_num_event );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Update_Event_Count", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Update_Event_Count", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Update_Event_Count");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Update_Event_Count", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;
    _ostrm << _arg_num_event;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Inform_Issue_Login(const char* _arg_iw_id ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Inform_Issue_Login");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Inform_Issue_Login");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Inform_Issue_Login(_arg_iw_id );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Inform_Issue_Login", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Inform_Issue_Login", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Inform_Issue_Login");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Inform_Issue_Login", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_iw_id;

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

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IRSpeedBand(::itransport::IRSpeedBandListSeq_out _arg_speed_band_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IRSpeedBand");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IRSpeedBand");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IRSpeedBand(_arg_speed_band_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IRSpeedBand", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IRSpeedBand", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IRSpeedBand");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IRSpeedBand", 1);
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
  _istrm >> _arg_speed_band_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_GetConfig_IRSpeedPicCode(::itransport::IRSpeedPicCodeListSeq_out _arg_ir_speed_pic_lst ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_GetConfig_IRSpeedPicCode");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_GetConfig_IRSpeedPicCode");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_GetConfig_IRSpeedPicCode(_arg_ir_speed_pic_lst );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_GetConfig_IRSpeedPicCode", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_GetConfig_IRSpeedPicCode", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_GetConfig_IRSpeedPicCode");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_GetConfig_IRSpeedPicCode", 1);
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
  _istrm >> _arg_ir_speed_pic_lst;

  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_IRSpeed(::CORBA::Long _arg_ir_id ,
                                                                            ::itransport::IRSpeed_out _arg_ir_speed ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_IRSpeed");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_IRSpeed");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_IRSpeed(_arg_ir_id , _arg_ir_speed );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_IRSpeed", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_IRSpeed", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_IRSpeed");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_IRSpeed", 1);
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

  _istrm >> _arg_ir_speed;
  return _ret;
}

::CORBA::Long itransport::oim::oie::corba::IW_OIE_Interface::CO_Get_AllIRSpeed(::itransport::IRSpeedSeq_out _arg_all_ir_speed ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("CO_Get_AllIRSpeed");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::oie::corba::IW_OIE_Interface_ops*  _iw_oie_interface = itransport::oim::oie::corba::IW_OIE_Interface_ops::_downcast(_servant);
      if (!_iw_oie_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "CO_Get_AllIRSpeed");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _iw_oie_interface->CO_Get_AllIRSpeed(_arg_all_ir_speed );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "CO_Get_AllIRSpeed", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "CO_Get_AllIRSpeed", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "CO_Get_AllIRSpeed");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("CO_Get_AllIRSpeed", 1);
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
  _istrm >> _arg_all_ir_speed;

  return _ret;
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr itransport::oim::iw::corba::OIE_IW_Interface_var::_duplicate(itransport::oim::iw::corba::OIE_IW_Interface_ptr _p) {
  return itransport::oim::iw::corba::OIE_IW_Interface::_duplicate(_p);
}

void
itransport::oim::iw::corba::OIE_IW_Interface_var::_release(itransport::oim::iw::corba::OIE_IW_Interface_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::oim::iw::corba::OIE_IW_Interface_var::OIE_IW_Interface_var()
  : _ptr(itransport::oim::iw::corba::OIE_IW_Interface::_nil()) {}

itransport::oim::iw::corba::OIE_IW_Interface_var::OIE_IW_Interface_var(itransport::oim::iw::corba::OIE_IW_Interface_ptr _p)
  : _ptr(_p) {}

itransport::oim::iw::corba::OIE_IW_Interface_var::OIE_IW_Interface_var(const itransport::oim::iw::corba::OIE_IW_Interface_var& _var)
  : _ptr(itransport::oim::iw::corba::OIE_IW_Interface::_duplicate((itransport::oim::iw::corba::OIE_IW_Interface_ptr) _var)) {}

itransport::oim::iw::corba::OIE_IW_Interface_var::~OIE_IW_Interface_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::oim::iw::corba::OIE_IW_Interface_var&
itransport::oim::iw::corba::OIE_IW_Interface_var::operator=(const itransport::oim::iw::corba::OIE_IW_Interface_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::oim::iw::corba::OIE_IW_Interface_var&
itransport::oim::iw::corba::OIE_IW_Interface_var::operator=(itransport::oim::iw::corba::OIE_IW_Interface_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr& itransport::oim::iw::corba::OIE_IW_Interface_var::out() {
  _release(_ptr);
  _ptr = (itransport::oim::iw::corba::OIE_IW_Interface_ptr)NULL;
  return _ptr;
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr itransport::oim::iw::corba::OIE_IW_Interface_var::_retn() {
  itransport::oim::iw::corba::OIE_IW_Interface_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::oim::iw::corba::OIE_IW_Interface_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::oim::iw::corba::_marshal_out(VISistream& _strm, itransport::oim::iw::corba::OIE_IW_Interface_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::oim::iw::corba::_marshal_in(VISostream& _strm, const itransport::oim::iw::corba::OIE_IW_Interface_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

// idl interface: itransport::oim::iw::corba::OIE_IW_Interface
itransport::oim::iw::corba::OIE_IW_Interface::OIE_IW_Interface() {}
itransport::oim::iw::corba::OIE_IW_Interface::OIE_IW_Interface(const OIE_IW_Interface& ref) {}
itransport::oim::iw::corba::OIE_IW_Interface::~OIE_IW_Interface() {}

// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::oim::iw::corba::OIE_IW_Interface_ops::_ops_info("itransport::oim::iw::corba::OIE_IW_Interface_ops");
const VISOps_Info *itransport::oim::iw::corba::OIE_IW_Interface_ops::_desc() { return &_ops_info; }
itransport::oim::iw::corba::OIE_IW_Interface_ops_ptr itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::oim::iw::corba::OIE_IW_Interface_ops::_nil();
  return (itransport::oim::iw::corba::OIE_IW_Interface_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::oim::iw::corba::OIE_IW_Interface::_class_info("itransport::oim::iw::corba::OIE_IW_Interface",
                                                          "IDL:itransport/oim/iw/corba/OIE_IW_Interface:1.0",
                                                          NULL,
                                                          itransport::oim::iw::corba::OIE_IW_Interface::_factory,
                                                          NULL, 0, NULL, 0,
                                                          ::CORBA::Object::_desc(),
                                                          0L);

const ::CORBA::TypeInfo *itransport::oim::iw::corba::OIE_IW_Interface::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::oim::iw::corba::OIE_IW_Interface::_type_info() const {
  return &_class_info;
}

VISistream& itransport::oim::iw::corba::_marshal_out(VISistream& _strm, itransport::oim::iw::corba::OIE_IW_Interface_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::oim::iw::corba::OIE_IW_Interface::_desc());
   _obj = itransport::oim::iw::corba::OIE_IW_Interface::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::oim::iw::corba::_marshal_in(VISostream& _strm, const itransport::oim::iw::corba::OIE_IW_Interface_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::oim::iw::corba::OIE_IW_Interface::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::oim::iw::corba::OIE_IW_Interface::_factory() {
  return new itransport::oim::iw::corba::OIE_IW_Interface;
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr itransport::oim::iw::corba::OIE_IW_Interface::_this() {
  return itransport::oim::iw::corba::OIE_IW_Interface::_duplicate(this);
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr itransport::oim::iw::corba::OIE_IW_Interface::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::oim::iw::corba::OIE_IW_Interface::_nil())
    return itransport::oim::iw::corba::OIE_IW_Interface::_nil();
  else
    return itransport::oim::iw::corba::OIE_IW_Interface::_duplicate((itransport::oim::iw::corba::OIE_IW_Interface_ptr)_obj->_safe_narrow(_class_info));
}

itransport::oim::iw::corba::OIE_IW_Interface *itransport::oim::iw::corba::OIE_IW_Interface::_bind(const char *_object_name,
                                                                                                  const char *_host_name,
                                                                                                  const ::CORBA::BindOptions *_opt,
                                                                                                  ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/oim/iw/corba/OIE_IW_Interface:1.0", _object_name,
_host_name, _opt, _orb);
  return OIE_IW_Interface::_narrow(_obj);
}

itransport::oim::iw::corba::OIE_IW_Interface *itransport::oim::iw::corba::OIE_IW_Interface::_bind(const char *_poa_name,
                                                                                                  const ::CORBA::OctetSequence& _id,
                                                                                                  const char *_host_name,
                                                                                                  const ::CORBA::BindOptions *_opt,
                                                                                                  ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/oim/iw/corba/OIE_IW_Interface:1.0", _poa_name, _id,
   _host_name, _opt, _orb);
  return OIE_IW_Interface::_narrow(_obj);
}
::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_EMAS_Reply_Command(const char* _arg_command_id ,
                                                                                  ::CORBA::Long _arg_replyCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_EMAS_Reply_Command");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_EMAS_Reply_Command");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_EMAS_Reply_Command(_arg_command_id ,
                                                         _arg_replyCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_EMAS_Reply_Command", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_EMAS_Reply_Command", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_EMAS_Reply_Command");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_EMAS_Reply_Command", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_command_id;
    _ostrm << _arg_replyCode;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_Reply_AP_Command(::CORBA::Long _arg_els_id ,
                                                                                ::CORBA::Long _arg_ap_id ,
                                                                                const char* _arg_exec_id ,
                                                                                const char* _arg_cmd_id ,
                                                                                ::CORBA::Long _arg_replyCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Reply_AP_Command");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Reply_AP_Command");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Reply_AP_Command(_arg_els_id ,
                                                       _arg_ap_id ,
                                                       _arg_exec_id ,
                                                       _arg_cmd_id ,
                                                       _arg_replyCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Reply_AP_Command", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Reply_AP_Command", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Reply_AP_Command");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Reply_AP_Command", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_els_id;
    _ostrm << _arg_ap_id;
    _ostrm << _arg_exec_id;
    _ostrm << _arg_cmd_id;
    _ostrm << _arg_replyCode;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_Reply_IP_Command(::CORBA::Long _arg_ir_id ,
                                                                                ::CORBA::Long _arg_ip_id ,
                                                                                const char* _arg_exec_id ,
                                                                                ::CORBA::Long _arg_cmd_id ,
                                                                                ::CORBA::Long _arg_replyCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Reply_IP_Command");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Reply_IP_Command");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Reply_IP_Command(_arg_ir_id ,
                                                       _arg_ip_id ,
                                                       _arg_exec_id ,
                                                       _arg_cmd_id ,
                                                       _arg_replyCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Reply_IP_Command", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Reply_IP_Command", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Reply_IP_Command");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Reply_IP_Command", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ip_id;
    _ostrm << _arg_exec_id;
    _ostrm << _arg_cmd_id;
    _ostrm << _arg_replyCode;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_Reply_PP_Command(::CORBA::Long _arg_pp_id ,
                                                                                const char* _arg_exec_id ,
                                                                                ::CORBA::Long _arg_cmd_id ,
                                                                                ::CORBA::Long _arg_replyCode ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Reply_PP_Command");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Reply_PP_Command");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Reply_PP_Command(_arg_pp_id ,
                                                       _arg_exec_id ,
                                                       _arg_cmd_id ,
                                                       _arg_replyCode );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Reply_PP_Command", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Reply_PP_Command", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Reply_PP_Command");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Reply_PP_Command", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_pp_id;
    _ostrm << _arg_exec_id;
    _ostrm << _arg_cmd_id;
    _ostrm << _arg_replyCode;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_IP(::CORBA::LongLong _arg_ir_id ,
                                                                  ::CORBA::Long _arg_ip_id ,
                                                                  const ::itransport::IPCmdList& _arg_cmd_list ,
                                                                  ::CORBA::Long _arg_glideRelatedIPFlag ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_IP");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_IP");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_IP(_arg_ir_id , _arg_ip_id ,
                                         _arg_cmd_list ,
                                         _arg_glideRelatedIPFlag );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_IP", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_IP", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_IP");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_IP", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_ir_id;
    _ostrm << _arg_ip_id;
    _ostrm << _arg_cmd_list;
    _ostrm << _arg_glideRelatedIPFlag;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_AP(::CORBA::LongLong _arg_ir_id ,
                                                                  ::CORBA::Long _arg_els_id1 ,
                                                                  ::CORBA::Long _arg_ap_id1 ,
                                                                  const ::itransport::APCmdList& _arg_cmd_list1 ,
                                                                  ::CORBA::Long _arg_els_id2 ,
                                                                  ::CORBA::Long _arg_ap_id2 ,
                                                                  const ::itransport::APCmdList& _arg_cmd_list2 ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_AP");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_AP");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_AP(_arg_ir_id , _arg_els_id1 ,
                                         _arg_ap_id1 , _arg_cmd_list1 ,
                                         _arg_els_id2 , _arg_ap_id2 ,
                                         _arg_cmd_list2 );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_AP", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_AP", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_AP");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_AP", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_ir_id;
    _ostrm << _arg_els_id1;
    _ostrm << _arg_ap_id1;
    _ostrm << _arg_cmd_list1;
    _ostrm << _arg_els_id2;
    _ostrm << _arg_ap_id2;
    _ostrm << _arg_cmd_list2;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_Duplicate_Alarm(const ::itransport::UMH_Dup_Alarm& _arg_dup_alarm ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Duplicate_Alarm");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Duplicate_Alarm");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Duplicate_Alarm(_arg_dup_alarm );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Duplicate_Alarm", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Duplicate_Alarm", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Duplicate_Alarm");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Duplicate_Alarm", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_dup_alarm;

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

::CORBA::Boolean itransport::oim::iw::corba::OIE_IW_Interface::OC_Reload_Property_File() {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Reload_Property_File");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Reload_Property_File");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Reload_Property_File();
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Reload_Property_File", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Reload_Property_File", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Reload_Property_File");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Reload_Property_File", 1);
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

::CORBA::Boolean itransport::oim::iw::corba::OIE_IW_Interface::OC_Get_Property_File(::itransport::OctetList_out _arg_propertyFile ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Get_Property_File");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Get_Property_File");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Get_Property_File(_arg_propertyFile );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Get_Property_File", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Get_Property_File", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Get_Property_File");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Get_Property_File", 1);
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
  _istrm >> _arg_propertyFile;

  return _ret;
}

::CORBA::Boolean itransport::oim::iw::corba::OIE_IW_Interface::OC_Property_File(const ::itransport::OctetList& _arg_propertyFile ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Property_File");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Property_File");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Property_File(_arg_propertyFile );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Property_File", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Property_File", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Property_File");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Property_File", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_propertyFile;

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

::CORBA::Boolean itransport::oim::iw::corba::OIE_IW_Interface::OC_Get_System_Info(::itransport::structSystemInfo_out _arg_sysInfo ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Get_System_Info");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Get_System_Info");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Get_System_Info(_arg_sysInfo );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Get_System_Info", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Get_System_Info", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Get_System_Info");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Get_System_Info", 1);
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
  _istrm >> _arg_sysInfo;
  return _ret;
}

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_ReturnImageSnapshot(const char* _arg_alertId ,
                                                                                   const ::itransport::byteSeq& _arg_snapshotFile ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_ReturnImageSnapshot");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_ReturnImageSnapshot");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_ReturnImageSnapshot(_arg_alertId ,
                                                          _arg_snapshotFile );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_ReturnImageSnapshot", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_ReturnImageSnapshot", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_ReturnImageSnapshot");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_ReturnImageSnapshot", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_alertId;
    _ostrm << _arg_snapshotFile;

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

::CORBA::Long itransport::oim::iw::corba::OIE_IW_Interface::OC_Messenger_SendMessage(const char* _arg_fromUser ,
                                                                                     const char* _arg_message ) {
  ::CORBA::Long _ret = (::CORBA::Long) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Messenger_SendMessage");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Messenger_SendMessage");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Messenger_SendMessage(_arg_fromUser ,
                                                            _arg_message );
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Messenger_SendMessage", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Messenger_SendMessage", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Messenger_SendMessage");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Messenger_SendMessage", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_fromUser;
    _ostrm << _arg_message;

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

::CORBA::Boolean itransport::oim::iw::corba::OIE_IW_Interface::OC_Reinit_Event_Channel() {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("OC_Reinit_Event_Channel");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::oim::iw::corba::OIE_IW_Interface_ops*  _oie_iw_interface = itransport::oim::iw::corba::OIE_IW_Interface_ops::_downcast(_servant);
      if (!_oie_iw_interface) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "OC_Reinit_Event_Channel");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _oie_iw_interface->OC_Reinit_Event_Channel();
      }
      VISCATCH(::CORBA::Exception, e) {
        _postinvoke(_servant, "OC_Reinit_Event_Channel", e);
        VISTHROW_LAST;
         VISRETURN(return _ret;)
      }
      VISAND_CATCHALL {
        ::CORBA::UNKNOWN e;
        _postinvoke(_servant, "OC_Reinit_Event_Channel", e); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "OC_Reinit_Event_Channel");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("OC_Reinit_Event_Channel", 1);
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

