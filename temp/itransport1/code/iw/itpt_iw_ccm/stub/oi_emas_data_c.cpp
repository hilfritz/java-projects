/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_emas_data_c.h"
class  _itransport_Tech_Alarm_TTDThreshold_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_TTDThreshold_Helper(const itransport::Tech_Alarm_TTDThreshold& _val);
    _itransport_Tech_Alarm_TTDThreshold_Helper(itransport::Tech_Alarm_TTDThreshold *_val);
    _itransport_Tech_Alarm_TTDThreshold_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_TTDThreshold_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_TTDThreshold_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_TTDThreshold); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_TTDThreshold_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_TTDThreshold_Helper*)helper;
      return (_itransport_Tech_Alarm_TTDThreshold_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_TTDThreshold_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_TTDThreshold* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_TTDThreshold_Helper::_itransport_Tech_Alarm_TTDThreshold_Helper(const itransport::Tech_Alarm_TTDThreshold& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_TTDThreshold_get()),
    _data(new itransport::Tech_Alarm_TTDThreshold(_val)) {}

_itransport_Tech_Alarm_TTDThreshold_Helper::_itransport_Tech_Alarm_TTDThreshold_Helper(itransport::Tech_Alarm_TTDThreshold *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_TTDThreshold_get()), _data(_val) {}

_itransport_Tech_Alarm_TTDThreshold_Helper::_itransport_Tech_Alarm_TTDThreshold_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_TTDThreshold_get()),
    _data(new itransport::Tech_Alarm_TTDThreshold()) {}

_itransport_Tech_Alarm_TTDThreshold_Helper::~_itransport_Tech_Alarm_TTDThreshold_Helper() { delete _data; }

const char* _itransport_Tech_Alarm_TTDThreshold_Helper::_helper_info = "itransport::Tech_Alarm_TTDThreshold";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_TTDThreshold& _val) {
  _a.replace(new _itransport_Tech_Alarm_TTDThreshold_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_TTDThreshold& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_TTDThreshold_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_TTDThreshold_Helper* helper = _itransport_Tech_Alarm_TTDThreshold_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_TTDThreshold*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_TTDThreshold = _tc_Tech_Alarm_TTDThreshold_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_TTDThreshold_get() {
  if(itransport::_tc_Tech_Alarm_TTDThreshold) return itransport::_tc_Tech_Alarm_TTDThreshold;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_TTDThreshold:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_TTDThreshold(23);
  m__tc_Tech_Alarm_TTDThreshold.length(23);

  m__tc_Tech_Alarm_TTDThreshold[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_TTDThreshold[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_TTDThreshold[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_TTDThreshold[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_TTDThreshold[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_TTDThreshold[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_TTDThreshold[4].name = (const char*)"ackTime";
  m__tc_Tech_Alarm_TTDThreshold[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_TTDThreshold[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_TTDThreshold[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_TTDThreshold[6].name = (const char*)"status";
  m__tc_Tech_Alarm_TTDThreshold[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[7].name = (const char*)"equipmentId";
  m__tc_Tech_Alarm_TTDThreshold[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[8].name = (const char*)"destination";
  m__tc_Tech_Alarm_TTDThreshold[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[9].name = (const char*)"travelTime";
  m__tc_Tech_Alarm_TTDThreshold[9].type = CORBA::_tc_long_get();
  m__tc_Tech_Alarm_TTDThreshold[10].name = (const char*)"thresholdTime";
  m__tc_Tech_Alarm_TTDThreshold[10].type = CORBA::_tc_long_get();
  m__tc_Tech_Alarm_TTDThreshold[11].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_TTDThreshold[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[12].name = (const char*)"report_time";
  m__tc_Tech_Alarm_TTDThreshold[12].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_TTDThreshold[13].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_TTDThreshold[13].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_TTDThreshold[14].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_TTDThreshold[14].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[15].name = (const char*)"remarks";
  m__tc_Tech_Alarm_TTDThreshold[15].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[16].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_TTDThreshold[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[17].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_TTDThreshold[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[18].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_TTDThreshold[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[19].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_TTDThreshold[19].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_TTDThreshold[20].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_TTDThreshold[20].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_TTDThreshold[21].name = (const char*)"dup";
  m__tc_Tech_Alarm_TTDThreshold[21].type = CORBA::_tc_boolean_get();
  m__tc_Tech_Alarm_TTDThreshold[22].name = (const char*)"caller_Origin";
  m__tc_Tech_Alarm_TTDThreshold[22].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_TTDThreshold(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_TTDThreshold:1.0", "Tech_Alarm_TTDThreshold",
    &m__tc_Tech_Alarm_TTDThreshold);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_TTDThreshold, _itransport_Tech_Alarm_TTDThreshold_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_TTDThreshold = &s__tc_Tech_Alarm_TTDThreshold;
  return itransport::_tc_Tech_Alarm_TTDThreshold;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_TTDThreshold::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_TTDThreshold::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_TTDThreshold& _s) {
    _strm << _s.alarm_id;

    _strm << _s.userId;

    _strm << _s.zoneId;

    _strm << _s.detectDate;

    _strm << _s.ackTime;

    _strm << _s.clearDate;

    _strm << _s.status;

    _strm << _s.equipmentId;

    _strm << _s.destination;

    _strm << _s.travelTime;

    _strm << _s.thresholdTime;

    _strm << _s.UMH_send_flag;

    _strm << _s.report_time;

    _strm << _s.work_order_priority;

    _strm << _s.reported_failure_class;

    _strm << _s.remarks;

    _strm << _s.reported_by;

    _strm << _s.caller_name;

    _strm << _s.caller_contact_no;

    _strm << _s.caller_time;

    _strm << _s.cso_name;

    _strm << _s.dup;

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_TTDThreshold& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.userId;

    _strm >> _s.zoneId;

    _strm >> _s.detectDate;

    _strm >> _s.ackTime;

    _strm >> _s.clearDate;

    _strm >> _s.status;

    _strm >> _s.equipmentId;

    _strm >> _s.destination;

    _strm >> _s.travelTime;

    _strm >> _s.thresholdTime;

    _strm >> _s.UMH_send_flag;

    _strm >> _s.report_time;

    _strm >> _s.work_order_priority;

    _strm >> _s.reported_failure_class;

    _strm >> _s.remarks;

    _strm >> _s.reported_by;

    _strm >> _s.caller_name;

    _strm >> _s.caller_contact_no;

    _strm >> _s.caller_time;

    _strm >> _s.cso_name;

    _strm >> _s.dup;

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_TTDThreshold* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_TTDThreshold*& _obj) {
  _obj = new itransport::Tech_Alarm_TTDThreshold();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_TTDThreshold_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_TTDThreshold_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_TTDThreshold;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_TTDThreshold_var& itransport::Tech_Alarm_TTDThreshold_var::operator=(itransport::Tech_Alarm_TTDThreshold* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_TTDThreshold_var& itransport::Tech_Alarm_TTDThreshold_var::operator=(const itransport::Tech_Alarm_TTDThreshold_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Tech_Alarm_TTDThreshold(*_var._ptr) : 
  (itransport::Tech_Alarm_TTDThreshold*)NULL;
  return *this;
}
class  _itransport_Reading_Alarm_Fire_Helper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_Fire_Helper(const itransport::Reading_Alarm_Fire& _val);
    _itransport_Reading_Alarm_Fire_Helper(itransport::Reading_Alarm_Fire *_val);
    _itransport_Reading_Alarm_Fire_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_Fire_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_Fire_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm_Fire); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_Fire_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_Fire_Helper*)helper;
      return (_itransport_Reading_Alarm_Fire_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_Fire_Helper(tc);
    };

  private:
    itransport::Reading_Alarm_Fire* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_Fire_Helper::_itransport_Reading_Alarm_Fire_Helper(const itransport::Reading_Alarm_Fire& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Fire_get()),
    _data(new itransport::Reading_Alarm_Fire(_val)) {}

_itransport_Reading_Alarm_Fire_Helper::_itransport_Reading_Alarm_Fire_Helper(itransport::Reading_Alarm_Fire *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Fire_get()), _data(_val) {}

_itransport_Reading_Alarm_Fire_Helper::_itransport_Reading_Alarm_Fire_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Fire_get()),
    _data(new itransport::Reading_Alarm_Fire()) {}

_itransport_Reading_Alarm_Fire_Helper::~_itransport_Reading_Alarm_Fire_Helper() { delete _data; }

const char* _itransport_Reading_Alarm_Fire_Helper::_helper_info = "itransport::Reading_Alarm_Fire";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm_Fire& _val) {
  _a.replace(new _itransport_Reading_Alarm_Fire_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm_Fire& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_Fire_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_Fire_Helper* helper = _itransport_Reading_Alarm_Fire_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm_Fire*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Fire = _tc_Reading_Alarm_Fire_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_Fire_get() {
  if(itransport::_tc_Reading_Alarm_Fire) return itransport::_tc_Reading_Alarm_Fire;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Reading_Alarm_Fire:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Reading_Alarm_Fire(23);
  m__tc_Reading_Alarm_Fire.length(23);

  m__tc_Reading_Alarm_Fire[0].name = (const char*)"alarm_id";
  m__tc_Reading_Alarm_Fire[0].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[1].name = (const char*)"detectDate";
  m__tc_Reading_Alarm_Fire[1].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_Fire[2].name = (const char*)"ackTime";
  m__tc_Reading_Alarm_Fire[2].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_Fire[3].name = (const char*)"clearTime";
  m__tc_Reading_Alarm_Fire[3].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_Fire[4].name = (const char*)"userId";
  m__tc_Reading_Alarm_Fire[4].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[5].name = (const char*)"equipmentId";
  m__tc_Reading_Alarm_Fire[5].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[6].name = (const char*)"alarmCode";
  m__tc_Reading_Alarm_Fire[6].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[7].name = (const char*)"freeText";
  m__tc_Reading_Alarm_Fire[7].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[8].name = (const char*)"status";
  m__tc_Reading_Alarm_Fire[8].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[9].name = (const char*)"alarm_description";
  m__tc_Reading_Alarm_Fire[9].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[10].name = (const char*)"zoneId";
  m__tc_Reading_Alarm_Fire[10].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_Fire[11].name = (const char*)"UMH_send_flag";
  m__tc_Reading_Alarm_Fire[11].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[12].name = (const char*)"report_time";
  m__tc_Reading_Alarm_Fire[12].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_Fire[13].name = (const char*)"work_order_priority";
  m__tc_Reading_Alarm_Fire[13].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_Fire[14].name = (const char*)"reported_failure_class";
  m__tc_Reading_Alarm_Fire[14].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[15].name = (const char*)"remarks";
  m__tc_Reading_Alarm_Fire[15].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[16].name = (const char*)"reported_by";
  m__tc_Reading_Alarm_Fire[16].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[17].name = (const char*)"caller_name";
  m__tc_Reading_Alarm_Fire[17].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[18].name = (const char*)"caller_contact_no";
  m__tc_Reading_Alarm_Fire[18].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[19].name = (const char*)"caller_time";
  m__tc_Reading_Alarm_Fire[19].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_Fire[20].name = (const char*)"cso_name";
  m__tc_Reading_Alarm_Fire[20].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_Fire[21].name = (const char*)"dup";
  m__tc_Reading_Alarm_Fire[21].type = CORBA::_tc_boolean_get();
  m__tc_Reading_Alarm_Fire[22].name = (const char*)"caller_Origin";
  m__tc_Reading_Alarm_Fire[22].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Reading_Alarm_Fire(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Reading_Alarm_Fire:1.0", "Reading_Alarm_Fire",
    &m__tc_Reading_Alarm_Fire);

  VISAnyHelperManager::add(&s__tc_Reading_Alarm_Fire, _itransport_Reading_Alarm_Fire_Helper::factory);

  s_init = 0;
  itransport::_tc_Reading_Alarm_Fire = &s__tc_Reading_Alarm_Fire;
  return itransport::_tc_Reading_Alarm_Fire;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm_Fire::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm_Fire::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Fire& _s) {
    _strm << _s.alarm_id;

    _strm << _s.detectDate;

    _strm << _s.ackTime;

    _strm << _s.clearTime;

    _strm << _s.userId;

    _strm << _s.equipmentId;

    _strm << _s.alarmCode;

    _strm << _s.freeText;

    _strm << _s.status;

    _strm << _s.alarm_description;

    _strm << _s.zoneId;

    _strm << _s.UMH_send_flag;

    _strm << _s.report_time;

    _strm << _s.work_order_priority;

    _strm << _s.reported_failure_class;

    _strm << _s.remarks;

    _strm << _s.reported_by;

    _strm << _s.caller_name;

    _strm << _s.caller_contact_no;

    _strm << _s.caller_time;

    _strm << _s.cso_name;

    _strm << _s.dup;

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Fire& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.detectDate;

    _strm >> _s.ackTime;

    _strm >> _s.clearTime;

    _strm >> _s.userId;

    _strm >> _s.equipmentId;

    _strm >> _s.alarmCode;

    _strm >> _s.freeText;

    _strm >> _s.status;

    _strm >> _s.alarm_description;

    _strm >> _s.zoneId;

    _strm >> _s.UMH_send_flag;

    _strm >> _s.report_time;

    _strm >> _s.work_order_priority;

    _strm >> _s.reported_failure_class;

    _strm >> _s.remarks;

    _strm >> _s.reported_by;

    _strm >> _s.caller_name;

    _strm >> _s.caller_contact_no;

    _strm >> _s.caller_time;

    _strm >> _s.cso_name;

    _strm >> _s.dup;

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Fire* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Fire*& _obj) {
  _obj = new itransport::Reading_Alarm_Fire();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Fire_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Fire_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm_Fire;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Reading_Alarm_Fire_var& itransport::Reading_Alarm_Fire_var::operator=(itransport::Reading_Alarm_Fire* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Reading_Alarm_Fire_var& itransport::Reading_Alarm_Fire_var::operator=(const itransport::Reading_Alarm_Fire_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Reading_Alarm_Fire(*_var._ptr) : 
  (itransport::Reading_Alarm_Fire*)NULL;
  return *this;
}
class  _itransport_Reading_Alarm_PMCS_Helper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_PMCS_Helper(const itransport::Reading_Alarm_PMCS& _val);
    _itransport_Reading_Alarm_PMCS_Helper(itransport::Reading_Alarm_PMCS *_val);
    _itransport_Reading_Alarm_PMCS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_PMCS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_PMCS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm_PMCS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_PMCS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_PMCS_Helper*)helper;
      return (_itransport_Reading_Alarm_PMCS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_PMCS_Helper(tc);
    };

  private:
    itransport::Reading_Alarm_PMCS* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_PMCS_Helper::_itransport_Reading_Alarm_PMCS_Helper(const itransport::Reading_Alarm_PMCS& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_PMCS_get()),
    _data(new itransport::Reading_Alarm_PMCS(_val)) {}

_itransport_Reading_Alarm_PMCS_Helper::_itransport_Reading_Alarm_PMCS_Helper(itransport::Reading_Alarm_PMCS *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_PMCS_get()), _data(_val) {}

_itransport_Reading_Alarm_PMCS_Helper::_itransport_Reading_Alarm_PMCS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_PMCS_get()),
    _data(new itransport::Reading_Alarm_PMCS()) {}

_itransport_Reading_Alarm_PMCS_Helper::~_itransport_Reading_Alarm_PMCS_Helper() { delete _data; }

const char* _itransport_Reading_Alarm_PMCS_Helper::_helper_info = "itransport::Reading_Alarm_PMCS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm_PMCS& _val) {
  _a.replace(new _itransport_Reading_Alarm_PMCS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm_PMCS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_PMCS_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_PMCS_Helper* helper = _itransport_Reading_Alarm_PMCS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm_PMCS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_PMCS = _tc_Reading_Alarm_PMCS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_PMCS_get() {
  if(itransport::_tc_Reading_Alarm_PMCS) return itransport::_tc_Reading_Alarm_PMCS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Reading_Alarm_PMCS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Reading_Alarm_PMCS(23);
  m__tc_Reading_Alarm_PMCS.length(23);

  m__tc_Reading_Alarm_PMCS[0].name = (const char*)"alarm_id";
  m__tc_Reading_Alarm_PMCS[0].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[1].name = (const char*)"detectDate";
  m__tc_Reading_Alarm_PMCS[1].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_PMCS[2].name = (const char*)"ackTime";
  m__tc_Reading_Alarm_PMCS[2].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_PMCS[3].name = (const char*)"clearTime";
  m__tc_Reading_Alarm_PMCS[3].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_PMCS[4].name = (const char*)"userId";
  m__tc_Reading_Alarm_PMCS[4].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[5].name = (const char*)"equipmentId";
  m__tc_Reading_Alarm_PMCS[5].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[6].name = (const char*)"alarmCode";
  m__tc_Reading_Alarm_PMCS[6].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[7].name = (const char*)"freeText";
  m__tc_Reading_Alarm_PMCS[7].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[8].name = (const char*)"status";
  m__tc_Reading_Alarm_PMCS[8].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[9].name = (const char*)"alarm_description";
  m__tc_Reading_Alarm_PMCS[9].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[10].name = (const char*)"zoneId";
  m__tc_Reading_Alarm_PMCS[10].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_PMCS[11].name = (const char*)"UMH_send_flag";
  m__tc_Reading_Alarm_PMCS[11].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[12].name = (const char*)"report_time";
  m__tc_Reading_Alarm_PMCS[12].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_PMCS[13].name = (const char*)"work_order_priority";
  m__tc_Reading_Alarm_PMCS[13].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_PMCS[14].name = (const char*)"reported_failure_class";
  m__tc_Reading_Alarm_PMCS[14].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[15].name = (const char*)"remarks";
  m__tc_Reading_Alarm_PMCS[15].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[16].name = (const char*)"reported_by";
  m__tc_Reading_Alarm_PMCS[16].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[17].name = (const char*)"caller_name";
  m__tc_Reading_Alarm_PMCS[17].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[18].name = (const char*)"caller_contact_no";
  m__tc_Reading_Alarm_PMCS[18].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[19].name = (const char*)"caller_time";
  m__tc_Reading_Alarm_PMCS[19].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_PMCS[20].name = (const char*)"cso_name";
  m__tc_Reading_Alarm_PMCS[20].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_PMCS[21].name = (const char*)"dup";
  m__tc_Reading_Alarm_PMCS[21].type = CORBA::_tc_boolean_get();
  m__tc_Reading_Alarm_PMCS[22].name = (const char*)"caller_Origin";
  m__tc_Reading_Alarm_PMCS[22].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Reading_Alarm_PMCS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Reading_Alarm_PMCS:1.0", "Reading_Alarm_PMCS",
    &m__tc_Reading_Alarm_PMCS);

  VISAnyHelperManager::add(&s__tc_Reading_Alarm_PMCS, _itransport_Reading_Alarm_PMCS_Helper::factory);

  s_init = 0;
  itransport::_tc_Reading_Alarm_PMCS = &s__tc_Reading_Alarm_PMCS;
  return itransport::_tc_Reading_Alarm_PMCS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm_PMCS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm_PMCS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_PMCS& _s) {
    _strm << _s.alarm_id;

    _strm << _s.detectDate;

    _strm << _s.ackTime;

    _strm << _s.clearTime;

    _strm << _s.userId;

    _strm << _s.equipmentId;

    _strm << _s.alarmCode;

    _strm << _s.freeText;

    _strm << _s.status;

    _strm << _s.alarm_description;

    _strm << _s.zoneId;

    _strm << _s.UMH_send_flag;

    _strm << _s.report_time;

    _strm << _s.work_order_priority;

    _strm << _s.reported_failure_class;

    _strm << _s.remarks;

    _strm << _s.reported_by;

    _strm << _s.caller_name;

    _strm << _s.caller_contact_no;

    _strm << _s.caller_time;

    _strm << _s.cso_name;

    _strm << _s.dup;

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_PMCS& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.detectDate;

    _strm >> _s.ackTime;

    _strm >> _s.clearTime;

    _strm >> _s.userId;

    _strm >> _s.equipmentId;

    _strm >> _s.alarmCode;

    _strm >> _s.freeText;

    _strm >> _s.status;

    _strm >> _s.alarm_description;

    _strm >> _s.zoneId;

    _strm >> _s.UMH_send_flag;

    _strm >> _s.report_time;

    _strm >> _s.work_order_priority;

    _strm >> _s.reported_failure_class;

    _strm >> _s.remarks;

    _strm >> _s.reported_by;

    _strm >> _s.caller_name;

    _strm >> _s.caller_contact_no;

    _strm >> _s.caller_time;

    _strm >> _s.cso_name;

    _strm >> _s.dup;

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_PMCS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_PMCS*& _obj) {
  _obj = new itransport::Reading_Alarm_PMCS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_PMCS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_PMCS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm_PMCS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Reading_Alarm_PMCS_var& itransport::Reading_Alarm_PMCS_var::operator=(itransport::Reading_Alarm_PMCS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Reading_Alarm_PMCS_var& itransport::Reading_Alarm_PMCS_var::operator=(const itransport::Reading_Alarm_PMCS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Reading_Alarm_PMCS(*_var._ptr) : 
  (itransport::Reading_Alarm_PMCS*)NULL;
  return *this;
}
class  _itransport_Reading_Alarm_Helper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_Helper(const itransport::Reading_Alarm& _val);
    _itransport_Reading_Alarm_Helper(itransport::Reading_Alarm *_val);
    _itransport_Reading_Alarm_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_Helper*)helper;
      return (_itransport_Reading_Alarm_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_Helper(tc);
    };

  private:
    itransport::Reading_Alarm* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_Helper::_itransport_Reading_Alarm_Helper(const itransport::Reading_Alarm& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_get()),
    _data(new itransport::Reading_Alarm(_val)) {}

_itransport_Reading_Alarm_Helper::_itransport_Reading_Alarm_Helper(itransport::Reading_Alarm *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_get()), _data(_val) {}

_itransport_Reading_Alarm_Helper::_itransport_Reading_Alarm_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_get()),
    _data(new itransport::Reading_Alarm()) {}

_itransport_Reading_Alarm_Helper::~_itransport_Reading_Alarm_Helper() { delete _data; }

const char* _itransport_Reading_Alarm_Helper::_helper_info = "itransport::Reading_Alarm";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm& _val) {
  _a.replace(new _itransport_Reading_Alarm_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_Helper* helper = _itransport_Reading_Alarm_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm = _tc_Reading_Alarm_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_get() {
  if(itransport::_tc_Reading_Alarm) return itransport::_tc_Reading_Alarm;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Reading_Alarm:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Reading_Alarm(2);
  m__tc_Reading_Alarm.length(2);

  m__tc_Reading_Alarm[0].name = (const char*)"class_id";
  m__tc_Reading_Alarm[0].type = CORBA::_tc_long_get();
  m__tc_Reading_Alarm[1].name = (const char*)"reading_alarm_value";
  m__tc_Reading_Alarm[1].type = CORBA::_tc_any_get();

  static VISNamedContainerTypeCode s__tc_Reading_Alarm(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Reading_Alarm:1.0", "Reading_Alarm",
    &m__tc_Reading_Alarm);

  VISAnyHelperManager::add(&s__tc_Reading_Alarm, _itransport_Reading_Alarm_Helper::factory);

  s_init = 0;
  itransport::_tc_Reading_Alarm = &s__tc_Reading_Alarm;
  return itransport::_tc_Reading_Alarm;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm& _s) {
    _strm << _s.class_id;

    _strm << _s.reading_alarm_value;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm& _s) {
    _strm >> _s.class_id;

    _strm >> _s.reading_alarm_value;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm*& _obj) {
  _obj = new itransport::Reading_Alarm();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Reading_Alarm_var& itransport::Reading_Alarm_var::operator=(itransport::Reading_Alarm* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Reading_Alarm_var& itransport::Reading_Alarm_var::operator=(const itransport::Reading_Alarm_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Reading_Alarm(*_var._ptr) : 
  (itransport::Reading_Alarm*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Reading_Alarm* itransport::Reading_Alarm_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Reading_Alarm[_nelems];
  }
  return (::itransport::Reading_Alarm *)NULL;
}

void itransport::Reading_Alarm_Seq::freebuf(::itransport::Reading_Alarm *_data) {
  if (_data)
    delete[] _data;
}

itransport::Reading_Alarm_Seq::Reading_Alarm_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Reading_Alarm_Seq::Reading_Alarm_Seq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::Reading_Alarm *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Reading_Alarm_Seq::Reading_Alarm_Seq(const itransport::Reading_Alarm_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::Reading_Alarm_Seq::~Reading_Alarm_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Reading_Alarm_Seq& itransport::Reading_Alarm_Seq::operator=(const itransport::Reading_Alarm_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::Reading_Alarm_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Reading_Alarm *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::Reading_Alarm_Seq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            Reading_Alarm *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Reading_Alarm *itransport::Reading_Alarm_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Reading_Alarm*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Reading_Alarm* itransport::Reading_Alarm_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Reading_Alarm*)(void*)_contents;
}

::itransport::Reading_Alarm& itransport::Reading_Alarm_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Reading_Alarm *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Reading_Alarm& itransport::Reading_Alarm_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Reading_Alarm *_null = 0; return (const ::itransport::Reading_Alarm&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Reading_Alarm*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Reading_Alarm_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Reading_Alarm_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Seq_ptr& _obj) {
  _obj = new itransport::Reading_Alarm_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Reading_Alarm_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_Seq_AliasHelper(const itransport::Reading_Alarm_Seq& _val);
    _itransport_Reading_Alarm_Seq_AliasHelper(itransport::Reading_Alarm_Seq *_val);
    _itransport_Reading_Alarm_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_Seq_AliasHelper*)helper;
      return (_itransport_Reading_Alarm_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_Seq_AliasHelper(tc);
    };

  private:
    itransport::Reading_Alarm_Seq* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_Seq_AliasHelper::_itransport_Reading_Alarm_Seq_AliasHelper(const itransport::Reading_Alarm_Seq& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Seq_get()),
    _data(new itransport::Reading_Alarm_Seq(_val)) {}

_itransport_Reading_Alarm_Seq_AliasHelper::_itransport_Reading_Alarm_Seq_AliasHelper(itransport::Reading_Alarm_Seq *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Seq_get()), _data(_val) {}

_itransport_Reading_Alarm_Seq_AliasHelper::_itransport_Reading_Alarm_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_Seq_get()),
    _data(new itransport::Reading_Alarm_Seq()) {}

_itransport_Reading_Alarm_Seq_AliasHelper::~_itransport_Reading_Alarm_Seq_AliasHelper() { delete _data; }

const char* _itransport_Reading_Alarm_Seq_AliasHelper::_helper_info = "itransport::Reading_Alarm_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm_Seq& _val) {
  _a.replace(new _itransport_Reading_Alarm_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_Seq_AliasHelper* helper = _itransport_Reading_Alarm_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Reading_Alarm& itransport::Reading_Alarm_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Reading_Alarm_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Reading_Alarm& itransport::Reading_Alarm_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Reading_Alarm_Seq*)_ptr)[_index];
  static const itransport::Reading_Alarm_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Seq = _tc_Reading_Alarm_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_Seq_get() {
  if(itransport::_tc_Reading_Alarm_Seq) return itransport::_tc_Reading_Alarm_Seq;

  static VISBoundContentTypeCode m__tc_Reading_Alarm_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Reading_Alarm_get());
  VISAnyHelperManager::add(&m__tc_Reading_Alarm_Seq_elem,
                           _itransport_Reading_Alarm_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Reading_Alarm_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Reading_Alarm_Seq:1.0", "Reading_Alarm_Seq",
   &m__tc_Reading_Alarm_Seq_elem);
  return &s__tc_Reading_Alarm_Seq;
}
class  _itransport_IR_Partner_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Partner_Helper(const itransport::IR_Partner& _val);
    _itransport_IR_Partner_Helper(itransport::IR_Partner *_val);
    _itransport_IR_Partner_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Partner_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Partner_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Partner); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Partner_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Partner_Helper*)helper;
      return (_itransport_IR_Partner_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Partner_Helper(tc);
    };

  private:
    itransport::IR_Partner* _data;
    static const char* _helper_info;
};

_itransport_IR_Partner_Helper::_itransport_IR_Partner_Helper(const itransport::IR_Partner& _val)
  : VISAnyHelper(itransport::_tc_IR_Partner_get()),
    _data(new itransport::IR_Partner(_val)) {}

_itransport_IR_Partner_Helper::_itransport_IR_Partner_Helper(itransport::IR_Partner *_val)
  : VISAnyHelper(itransport::_tc_IR_Partner_get()), _data(_val) {}

_itransport_IR_Partner_Helper::_itransport_IR_Partner_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Partner_get()),
    _data(new itransport::IR_Partner()) {}

_itransport_IR_Partner_Helper::~_itransport_IR_Partner_Helper() { delete _data; }

const char* _itransport_IR_Partner_Helper::_helper_info = "itransport::IR_Partner";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Partner& _val) {
  _a.replace(new _itransport_IR_Partner_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Partner& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Partner_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Partner_Helper* helper = _itransport_IR_Partner_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Partner*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Partner = _tc_IR_Partner_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Partner_get() {
  if(itransport::_tc_IR_Partner) return itransport::_tc_IR_Partner;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Partner:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Partner(7);
  m__tc_IR_Partner.length(7);

  m__tc_IR_Partner[0].name = (const char*)"IR_ID";
  m__tc_IR_Partner[0].type = CORBA::_tc_long_get();
  m__tc_IR_Partner[1].name = (const char*)"NOTIFY_DATE";
  m__tc_IR_Partner[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_Partner[2].name = (const char*)"ARRI_DATE";
  m__tc_IR_Partner[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_Partner[3].name = (const char*)"DEPART_DATE";
  m__tc_IR_Partner[3].type = CORBA::_tc_longlong_get();
  m__tc_IR_Partner[4].name = (const char*)"OFFICER_NAME";
  m__tc_IR_Partner[4].type = CORBA::_tc_string_get();
  m__tc_IR_Partner[5].name = (const char*)"VEH_NUM";
  m__tc_IR_Partner[5].type = CORBA::_tc_string_get();
  m__tc_IR_Partner[6].name = (const char*)"TYPE";
  m__tc_IR_Partner[6].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_Partner(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Partner:1.0", "IR_Partner",
    &m__tc_IR_Partner);

  VISAnyHelperManager::add(&s__tc_IR_Partner, _itransport_IR_Partner_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Partner = &s__tc_IR_Partner;
  return itransport::_tc_IR_Partner;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Partner::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Partner::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner& _s) {
    _strm << _s.IR_ID;

    _strm << _s.NOTIFY_DATE;

    _strm << _s.ARRI_DATE;

    _strm << _s.DEPART_DATE;

    _strm << _s.OFFICER_NAME;

    _strm << _s.VEH_NUM;

    _strm << _s.TYPE;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.NOTIFY_DATE;

    _strm >> _s.ARRI_DATE;

    _strm >> _s.DEPART_DATE;

    _strm >> _s.OFFICER_NAME;

    _strm >> _s.VEH_NUM;

    _strm >> _s.TYPE;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner*& _obj) {
  _obj = new itransport::IR_Partner();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Partner;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Partner_var& itransport::IR_Partner_var::operator=(itransport::IR_Partner* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Partner_var& itransport::IR_Partner_var::operator=(const itransport::IR_Partner_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Partner(*_var._ptr) : 
  (itransport::IR_Partner*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Partner_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Partner_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::IR_Partner* itransport::IR_Partner_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::IR_Partner[_nelems];
  }
  return (::itransport::IR_Partner *)NULL;
}

void itransport::IR_Partner_Seq::freebuf(::itransport::IR_Partner *_data) {
  if (_data)
    delete[] _data;
}

itransport::IR_Partner_Seq::IR_Partner_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IR_Partner_Seq::IR_Partner_Seq(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::IR_Partner *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IR_Partner_Seq::IR_Partner_Seq(const itransport::IR_Partner_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::IR_Partner_Seq::~IR_Partner_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IR_Partner_Seq& itransport::IR_Partner_Seq::operator=(const itransport::IR_Partner_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::IR_Partner_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::IR_Partner *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::IR_Partner_Seq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         IR_Partner *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::IR_Partner *itransport::IR_Partner_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::IR_Partner*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::IR_Partner* itransport::IR_Partner_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::IR_Partner*)(void*)_contents;
}

::itransport::IR_Partner& itransport::IR_Partner_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Partner *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::IR_Partner& itransport::IR_Partner_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Partner *_null = 0; return (const ::itransport::IR_Partner&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::IR_Partner*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IR_Partner_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IR_Partner_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner_Seq_ptr& _obj) {
  _obj = new itransport::IR_Partner_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IR_Partner_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IR_Partner_Seq_AliasHelper(const itransport::IR_Partner_Seq& _val);
    _itransport_IR_Partner_Seq_AliasHelper(itransport::IR_Partner_Seq *_val);
    _itransport_IR_Partner_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Partner_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Partner_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Partner_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Partner_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Partner_Seq_AliasHelper*)helper;
      return (_itransport_IR_Partner_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Partner_Seq_AliasHelper(tc);
    };

  private:
    itransport::IR_Partner_Seq* _data;
    static const char* _helper_info;
};

_itransport_IR_Partner_Seq_AliasHelper::_itransport_IR_Partner_Seq_AliasHelper(const itransport::IR_Partner_Seq& _val)
  : VISAnyHelper(itransport::_tc_IR_Partner_Seq_get()),
    _data(new itransport::IR_Partner_Seq(_val)) {}

_itransport_IR_Partner_Seq_AliasHelper::_itransport_IR_Partner_Seq_AliasHelper(itransport::IR_Partner_Seq *_val)
  : VISAnyHelper(itransport::_tc_IR_Partner_Seq_get()), _data(_val) {}

_itransport_IR_Partner_Seq_AliasHelper::_itransport_IR_Partner_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Partner_Seq_get()),
    _data(new itransport::IR_Partner_Seq()) {}

_itransport_IR_Partner_Seq_AliasHelper::~_itransport_IR_Partner_Seq_AliasHelper() { delete _data; }

const char* _itransport_IR_Partner_Seq_AliasHelper::_helper_info = "itransport::IR_Partner_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Partner_Seq& _val) {
  _a.replace(new _itransport_IR_Partner_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Partner_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Partner_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Partner_Seq_AliasHelper* helper = _itransport_IR_Partner_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Partner_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::IR_Partner& itransport::IR_Partner_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IR_Partner_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::IR_Partner& itransport::IR_Partner_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IR_Partner_Seq*)_ptr)[_index];
  static const itransport::IR_Partner_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Partner_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Partner_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Partner_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Partner_Seq = _tc_IR_Partner_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Partner_Seq_get() {
  if(itransport::_tc_IR_Partner_Seq) return itransport::_tc_IR_Partner_Seq;

  static VISBoundContentTypeCode m__tc_IR_Partner_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_IR_Partner_get());
  VISAnyHelperManager::add(&m__tc_IR_Partner_Seq_elem,
                           _itransport_IR_Partner_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IR_Partner_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/IR_Partner_Seq:1.0", "IR_Partner_Seq",
   &m__tc_IR_Partner_Seq_elem);
  return &s__tc_IR_Partner_Seq;
}
class  _itransport_IR_Tow_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Tow_Helper(const itransport::IR_Tow& _val);
    _itransport_IR_Tow_Helper(itransport::IR_Tow *_val);
    _itransport_IR_Tow_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Tow_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Tow_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Tow); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Tow_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Tow_Helper*)helper;
      return (_itransport_IR_Tow_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Tow_Helper(tc);
    };

  private:
    itransport::IR_Tow* _data;
    static const char* _helper_info;
};

_itransport_IR_Tow_Helper::_itransport_IR_Tow_Helper(const itransport::IR_Tow& _val)
  : VISAnyHelper(itransport::_tc_IR_Tow_get()),
    _data(new itransport::IR_Tow(_val)) {}

_itransport_IR_Tow_Helper::_itransport_IR_Tow_Helper(itransport::IR_Tow *_val)
  : VISAnyHelper(itransport::_tc_IR_Tow_get()), _data(_val) {}

_itransport_IR_Tow_Helper::_itransport_IR_Tow_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Tow_get()),
    _data(new itransport::IR_Tow()) {}

_itransport_IR_Tow_Helper::~_itransport_IR_Tow_Helper() { delete _data; }

const char* _itransport_IR_Tow_Helper::_helper_info = "itransport::IR_Tow";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Tow& _val) {
  _a.replace(new _itransport_IR_Tow_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Tow& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Tow_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Tow_Helper* helper = _itransport_IR_Tow_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Tow*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Tow = _tc_IR_Tow_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Tow_get() {
  if(itransport::_tc_IR_Tow) return itransport::_tc_IR_Tow;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Tow:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Tow(13);
  m__tc_IR_Tow.length(13);

  m__tc_IR_Tow[0].name = (const char*)"IR_ID";
  m__tc_IR_Tow[0].type = CORBA::_tc_long_get();
  m__tc_IR_Tow[1].name = (const char*)"NOTIFY_DATE";
  m__tc_IR_Tow[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_Tow[2].name = (const char*)"ARRI_DATE";
  m__tc_IR_Tow[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_Tow[3].name = (const char*)"DEPART_DATE";
  m__tc_IR_Tow[3].type = CORBA::_tc_longlong_get();
  m__tc_IR_Tow[4].name = (const char*)"OFFICER_NAME";
  m__tc_IR_Tow[4].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[5].name = (const char*)"TOWED_VEH_NO";
  m__tc_IR_Tow[5].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[6].name = (const char*)"TOWING_VEH_NO";
  m__tc_IR_Tow[6].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[7].name = (const char*)"TOWED_VEH_CAT";
  m__tc_IR_Tow[7].type = CORBA::_tc_octet_get();
  m__tc_IR_Tow[8].name = (const char*)"TOWING_VEH_CAT";
  m__tc_IR_Tow[8].type = CORBA::_tc_octet_get();
  m__tc_IR_Tow[9].name = (const char*)"TOWING_COMPANY";
  m__tc_IR_Tow[9].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[10].name = (const char*)"TC_REPORT_NO";
  m__tc_IR_Tow[10].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[11].name = (const char*)"CAR_PARK_NO";
  m__tc_IR_Tow[11].type = CORBA::_tc_string_get();
  m__tc_IR_Tow[12].name = (const char*)"TOWING_TYPE";
  m__tc_IR_Tow[12].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_Tow(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Tow:1.0", "IR_Tow",
    &m__tc_IR_Tow);

  VISAnyHelperManager::add(&s__tc_IR_Tow, _itransport_IR_Tow_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Tow = &s__tc_IR_Tow;
  return itransport::_tc_IR_Tow;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Tow::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Tow::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow& _s) {
    _strm << _s.IR_ID;

    _strm << _s.NOTIFY_DATE;

    _strm << _s.ARRI_DATE;

    _strm << _s.DEPART_DATE;

    _strm << _s.OFFICER_NAME;

    _strm << _s.TOWED_VEH_NO;

    _strm << _s.TOWING_VEH_NO;

    _strm << _s.TOWED_VEH_CAT;

    _strm << _s.TOWING_VEH_CAT;

    _strm << _s.TOWING_COMPANY;

    _strm << _s.TC_REPORT_NO;

    _strm << _s.CAR_PARK_NO;

    _strm << _s.TOWING_TYPE;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.NOTIFY_DATE;

    _strm >> _s.ARRI_DATE;

    _strm >> _s.DEPART_DATE;

    _strm >> _s.OFFICER_NAME;

    _strm >> _s.TOWED_VEH_NO;

    _strm >> _s.TOWING_VEH_NO;

    _strm >> _s.TOWED_VEH_CAT;

    _strm >> _s.TOWING_VEH_CAT;

    _strm >> _s.TOWING_COMPANY;

    _strm >> _s.TC_REPORT_NO;

    _strm >> _s.CAR_PARK_NO;

    _strm >> _s.TOWING_TYPE;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow*& _obj) {
  _obj = new itransport::IR_Tow();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Tow;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Tow_var& itransport::IR_Tow_var::operator=(itransport::IR_Tow* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Tow_var& itransport::IR_Tow_var::operator=(const itransport::IR_Tow_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Tow(*_var._ptr) : 
  (itransport::IR_Tow*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Tow_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Tow_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::IR_Tow* itransport::IR_Tow_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::IR_Tow[_nelems];
  }
  return (::itransport::IR_Tow *)NULL;
}

void itransport::IR_Tow_Seq::freebuf(::itransport::IR_Tow *_data) {
  if (_data)
    delete[] _data;
}

itransport::IR_Tow_Seq::IR_Tow_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IR_Tow_Seq::IR_Tow_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::itransport::IR_Tow *_data,
                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IR_Tow_Seq::IR_Tow_Seq(const itransport::IR_Tow_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::IR_Tow_Seq::~IR_Tow_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IR_Tow_Seq& itransport::IR_Tow_Seq::operator=(const itransport::IR_Tow_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::IR_Tow_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::IR_Tow *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::IR_Tow_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     IR_Tow *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::IR_Tow *itransport::IR_Tow_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::IR_Tow*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::IR_Tow* itransport::IR_Tow_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::IR_Tow*)(void*)_contents;
}

::itransport::IR_Tow& itransport::IR_Tow_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Tow *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::IR_Tow& itransport::IR_Tow_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Tow *_null = 0; return (const ::itransport::IR_Tow&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::IR_Tow*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IR_Tow_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IR_Tow_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow_Seq_ptr& _obj) {
  _obj = new itransport::IR_Tow_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IR_Tow_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IR_Tow_Seq_AliasHelper(const itransport::IR_Tow_Seq& _val);
    _itransport_IR_Tow_Seq_AliasHelper(itransport::IR_Tow_Seq *_val);
    _itransport_IR_Tow_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Tow_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Tow_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Tow_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Tow_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Tow_Seq_AliasHelper*)helper;
      return (_itransport_IR_Tow_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Tow_Seq_AliasHelper(tc);
    };

  private:
    itransport::IR_Tow_Seq* _data;
    static const char* _helper_info;
};

_itransport_IR_Tow_Seq_AliasHelper::_itransport_IR_Tow_Seq_AliasHelper(const itransport::IR_Tow_Seq& _val)
  : VISAnyHelper(itransport::_tc_IR_Tow_Seq_get()),
    _data(new itransport::IR_Tow_Seq(_val)) {}

_itransport_IR_Tow_Seq_AliasHelper::_itransport_IR_Tow_Seq_AliasHelper(itransport::IR_Tow_Seq *_val)
  : VISAnyHelper(itransport::_tc_IR_Tow_Seq_get()), _data(_val) {}

_itransport_IR_Tow_Seq_AliasHelper::_itransport_IR_Tow_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Tow_Seq_get()),
    _data(new itransport::IR_Tow_Seq()) {}

_itransport_IR_Tow_Seq_AliasHelper::~_itransport_IR_Tow_Seq_AliasHelper() { delete _data; }

const char* _itransport_IR_Tow_Seq_AliasHelper::_helper_info = "itransport::IR_Tow_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Tow_Seq& _val) {
  _a.replace(new _itransport_IR_Tow_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Tow_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Tow_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Tow_Seq_AliasHelper* helper = _itransport_IR_Tow_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Tow_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::IR_Tow& itransport::IR_Tow_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IR_Tow_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::IR_Tow& itransport::IR_Tow_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IR_Tow_Seq*)_ptr)[_index];
  static const itransport::IR_Tow_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Tow_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Tow_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Tow_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Tow_Seq = _tc_IR_Tow_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Tow_Seq_get() {
  if(itransport::_tc_IR_Tow_Seq) return itransport::_tc_IR_Tow_Seq;

  static VISBoundContentTypeCode m__tc_IR_Tow_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_IR_Tow_get());
  VISAnyHelperManager::add(&m__tc_IR_Tow_Seq_elem,
                           _itransport_IR_Tow_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IR_Tow_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/IR_Tow_Seq:1.0",
   "IR_Tow_Seq", &m__tc_IR_Tow_Seq_elem);
  return &s__tc_IR_Tow_Seq;
}
class  _itransport_IR_Accident_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Accident_Helper(const itransport::IR_Accident& _val);
    _itransport_IR_Accident_Helper(itransport::IR_Accident *_val);
    _itransport_IR_Accident_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Accident_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Accident_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Accident); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Accident_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Accident_Helper*)helper;
      return (_itransport_IR_Accident_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Accident_Helper(tc);
    };

  private:
    itransport::IR_Accident* _data;
    static const char* _helper_info;
};

_itransport_IR_Accident_Helper::_itransport_IR_Accident_Helper(const itransport::IR_Accident& _val)
  : VISAnyHelper(itransport::_tc_IR_Accident_get()),
    _data(new itransport::IR_Accident(_val)) {}

_itransport_IR_Accident_Helper::_itransport_IR_Accident_Helper(itransport::IR_Accident *_val)
  : VISAnyHelper(itransport::_tc_IR_Accident_get()), _data(_val) {}

_itransport_IR_Accident_Helper::_itransport_IR_Accident_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Accident_get()),
    _data(new itransport::IR_Accident()) {}

_itransport_IR_Accident_Helper::~_itransport_IR_Accident_Helper() { delete _data; }

const char* _itransport_IR_Accident_Helper::_helper_info = "itransport::IR_Accident";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Accident& _val) {
  _a.replace(new _itransport_IR_Accident_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Accident& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Accident_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Accident_Helper* helper = _itransport_IR_Accident_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Accident*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Accident = _tc_IR_Accident_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Accident_get() {
  if(itransport::_tc_IR_Accident) return itransport::_tc_IR_Accident;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Accident:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Accident(13);
  m__tc_IR_Accident.length(13);

  m__tc_IR_Accident[0].name = (const char*)"IR_ID";
  m__tc_IR_Accident[0].type = CORBA::_tc_long_get();
  m__tc_IR_Accident[1].name = (const char*)"START_TIME";
  m__tc_IR_Accident[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_Accident[2].name = (const char*)"TIME_OF_REMOVAL";
  m__tc_IR_Accident[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_Accident[3].name = (const char*)"ACC_TYPE";
  m__tc_IR_Accident[3].type = CORBA::_tc_octet_get();
  m__tc_IR_Accident[4].name = (const char*)"ACC_TYPE_OTH";
  m__tc_IR_Accident[4].type = CORBA::_tc_string_get();
  m__tc_IR_Accident[5].name = (const char*)"ROAD_STATE";
  m__tc_IR_Accident[5].type = CORBA::_tc_octet_get();
  m__tc_IR_Accident[6].name = (const char*)"FATAL_NO";
  m__tc_IR_Accident[6].type = CORBA::_tc_short_get();
  m__tc_IR_Accident[7].name = (const char*)"SERIOUS_NO";
  m__tc_IR_Accident[7].type = CORBA::_tc_short_get();
  m__tc_IR_Accident[8].name = (const char*)"SLIGHT_NO";
  m__tc_IR_Accident[8].type = CORBA::_tc_short_get();
  m__tc_IR_Accident[9].name = (const char*)"DAMAGE";
  m__tc_IR_Accident[9].type = CORBA::_tc_string_get();
  m__tc_IR_Accident[10].name = (const char*)"DANGER_TYPE";
  m__tc_IR_Accident[10].type = CORBA::_tc_octet_get();
  m__tc_IR_Accident[11].name = (const char*)"DANGER_TYPE_OTH";
  m__tc_IR_Accident[11].type = CORBA::_tc_string_get();
  m__tc_IR_Accident[12].name = (const char*)"irtow";
  m__tc_IR_Accident[12].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_Accident(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Accident:1.0", "IR_Accident",
    &m__tc_IR_Accident);

  VISAnyHelperManager::add(&s__tc_IR_Accident, _itransport_IR_Accident_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Accident = &s__tc_IR_Accident;
  return itransport::_tc_IR_Accident;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Accident::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Accident::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Accident& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.TIME_OF_REMOVAL;

    _strm << _s.ACC_TYPE;

    _strm << _s.ACC_TYPE_OTH;

    _strm << _s.ROAD_STATE;

    _strm << _s.FATAL_NO;

    _strm << _s.SERIOUS_NO;

    _strm << _s.SLIGHT_NO;

    _strm << _s.DAMAGE;

    _strm << _s.DANGER_TYPE;

    _strm << _s.DANGER_TYPE_OTH;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Accident& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.TIME_OF_REMOVAL;

    _strm >> _s.ACC_TYPE;

    _strm >> _s.ACC_TYPE_OTH;

    _strm >> _s.ROAD_STATE;

    _strm >> _s.FATAL_NO;

    _strm >> _s.SERIOUS_NO;

    _strm >> _s.SLIGHT_NO;

    _strm >> _s.DAMAGE;

    _strm >> _s.DANGER_TYPE;

    _strm >> _s.DANGER_TYPE_OTH;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Accident* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Accident*& _obj) {
  _obj = new itransport::IR_Accident();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Accident_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Accident_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Accident;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Accident_var& itransport::IR_Accident_var::operator=(itransport::IR_Accident* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Accident_var& itransport::IR_Accident_var::operator=(const itransport::IR_Accident_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Accident(*_var._ptr) : 
  (itransport::IR_Accident*)NULL;
  return *this;
}
class  _itransport_IR_RoadWork_Helper : public VISAnyHelper {
  public:
    _itransport_IR_RoadWork_Helper(const itransport::IR_RoadWork& _val);
    _itransport_IR_RoadWork_Helper(itransport::IR_RoadWork *_val);
    _itransport_IR_RoadWork_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_RoadWork_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_RoadWork_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_RoadWork); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_RoadWork_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_RoadWork_Helper*)helper;
      return (_itransport_IR_RoadWork_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_RoadWork_Helper(tc);
    };

  private:
    itransport::IR_RoadWork* _data;
    static const char* _helper_info;
};

_itransport_IR_RoadWork_Helper::_itransport_IR_RoadWork_Helper(const itransport::IR_RoadWork& _val)
  : VISAnyHelper(itransport::_tc_IR_RoadWork_get()),
    _data(new itransport::IR_RoadWork(_val)) {}

_itransport_IR_RoadWork_Helper::_itransport_IR_RoadWork_Helper(itransport::IR_RoadWork *_val)
  : VISAnyHelper(itransport::_tc_IR_RoadWork_get()), _data(_val) {}

_itransport_IR_RoadWork_Helper::_itransport_IR_RoadWork_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_RoadWork_get()),
    _data(new itransport::IR_RoadWork()) {}

_itransport_IR_RoadWork_Helper::~_itransport_IR_RoadWork_Helper() { delete _data; }

const char* _itransport_IR_RoadWork_Helper::_helper_info = "itransport::IR_RoadWork";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_RoadWork& _val) {
  _a.replace(new _itransport_IR_RoadWork_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_RoadWork& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_RoadWork_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_RoadWork_Helper* helper = _itransport_IR_RoadWork_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_RoadWork*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_RoadWork = _tc_IR_RoadWork_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_RoadWork_get() {
  if(itransport::_tc_IR_RoadWork) return itransport::_tc_IR_RoadWork;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_RoadWork:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_RoadWork(9);
  m__tc_IR_RoadWork.length(9);

  m__tc_IR_RoadWork[0].name = (const char*)"IR_ID";
  m__tc_IR_RoadWork[0].type = CORBA::_tc_long_get();
  m__tc_IR_RoadWork[1].name = (const char*)"START_TIME";
  m__tc_IR_RoadWork[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_RoadWork[2].name = (const char*)"WK_PERMIT_NO";
  m__tc_IR_RoadWork[2].type = CORBA::_tc_string_get();
  m__tc_IR_RoadWork[3].name = (const char*)"CONTRACT_COMPANY";
  m__tc_IR_RoadWork[3].type = CORBA::_tc_string_get();
  m__tc_IR_RoadWork[4].name = (const char*)"SITE_SUPER_NAME";
  m__tc_IR_RoadWork[4].type = CORBA::_tc_string_get();
  m__tc_IR_RoadWork[5].name = (const char*)"SITE_SUPER_NO";
  m__tc_IR_RoadWork[5].type = CORBA::_tc_string_get();
  m__tc_IR_RoadWork[6].name = (const char*)"RD_WK_TYPE";
  m__tc_IR_RoadWork[6].type = CORBA::_tc_octet_get();
  m__tc_IR_RoadWork[7].name = (const char*)"RD_WK_TYPE_DESC";
  m__tc_IR_RoadWork[7].type = CORBA::_tc_string_get();
  m__tc_IR_RoadWork[8].name = (const char*)"irtow";
  m__tc_IR_RoadWork[8].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_RoadWork(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_RoadWork:1.0", "IR_RoadWork",
    &m__tc_IR_RoadWork);

  VISAnyHelperManager::add(&s__tc_IR_RoadWork, _itransport_IR_RoadWork_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_RoadWork = &s__tc_IR_RoadWork;
  return itransport::_tc_IR_RoadWork;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_RoadWork::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_RoadWork::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadWork& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.WK_PERMIT_NO;

    _strm << _s.CONTRACT_COMPANY;

    _strm << _s.SITE_SUPER_NAME;

    _strm << _s.SITE_SUPER_NO;

    _strm << _s.RD_WK_TYPE;

    _strm << _s.RD_WK_TYPE_DESC;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadWork& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.WK_PERMIT_NO;

    _strm >> _s.CONTRACT_COMPANY;

    _strm >> _s.SITE_SUPER_NAME;

    _strm >> _s.SITE_SUPER_NO;

    _strm >> _s.RD_WK_TYPE;

    _strm >> _s.RD_WK_TYPE_DESC;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadWork* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadWork*& _obj) {
  _obj = new itransport::IR_RoadWork();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadWork_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadWork_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_RoadWork;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_RoadWork_var& itransport::IR_RoadWork_var::operator=(itransport::IR_RoadWork* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_RoadWork_var& itransport::IR_RoadWork_var::operator=(const itransport::IR_RoadWork_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_RoadWork(*_var._ptr) : 
  (itransport::IR_RoadWork*)NULL;
  return *this;
}
class  _itransport_IR_UnattendedVehicle_Helper : public VISAnyHelper {
  public:
    _itransport_IR_UnattendedVehicle_Helper(const itransport::IR_UnattendedVehicle& _val);
    _itransport_IR_UnattendedVehicle_Helper(itransport::IR_UnattendedVehicle *_val);
    _itransport_IR_UnattendedVehicle_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_UnattendedVehicle_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_UnattendedVehicle_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_UnattendedVehicle); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_UnattendedVehicle_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_UnattendedVehicle_Helper*)helper;
      return (_itransport_IR_UnattendedVehicle_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_UnattendedVehicle_Helper(tc);
    };

  private:
    itransport::IR_UnattendedVehicle* _data;
    static const char* _helper_info;
};

_itransport_IR_UnattendedVehicle_Helper::_itransport_IR_UnattendedVehicle_Helper(const itransport::IR_UnattendedVehicle& _val)
  : VISAnyHelper(itransport::_tc_IR_UnattendedVehicle_get()),
    _data(new itransport::IR_UnattendedVehicle(_val)) {}

_itransport_IR_UnattendedVehicle_Helper::_itransport_IR_UnattendedVehicle_Helper(itransport::IR_UnattendedVehicle *_val)
  : VISAnyHelper(itransport::_tc_IR_UnattendedVehicle_get()), _data(_val) {}

_itransport_IR_UnattendedVehicle_Helper::_itransport_IR_UnattendedVehicle_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_UnattendedVehicle_get()),
    _data(new itransport::IR_UnattendedVehicle()) {}

_itransport_IR_UnattendedVehicle_Helper::~_itransport_IR_UnattendedVehicle_Helper() { delete _data; }

const char* _itransport_IR_UnattendedVehicle_Helper::_helper_info = "itransport::IR_UnattendedVehicle";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_UnattendedVehicle& _val) {
  _a.replace(new _itransport_IR_UnattendedVehicle_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_UnattendedVehicle& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_UnattendedVehicle_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_UnattendedVehicle_Helper* helper = _itransport_IR_UnattendedVehicle_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_UnattendedVehicle*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_UnattendedVehicle = _tc_IR_UnattendedVehicle_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_UnattendedVehicle_get() {
  if(itransport::_tc_IR_UnattendedVehicle) return itransport::_tc_IR_UnattendedVehicle;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_UnattendedVehicle:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_UnattendedVehicle(11);
  m__tc_IR_UnattendedVehicle.length(11);

  m__tc_IR_UnattendedVehicle[0].name = (const char*)"IR_ID";
  m__tc_IR_UnattendedVehicle[0].type = CORBA::_tc_long_get();
  m__tc_IR_UnattendedVehicle[1].name = (const char*)"START_TIME";
  m__tc_IR_UnattendedVehicle[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_UnattendedVehicle[2].name = (const char*)"TIME_OF_REMOVAL";
  m__tc_IR_UnattendedVehicle[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_UnattendedVehicle[3].name = (const char*)"DAMAGE";
  m__tc_IR_UnattendedVehicle[3].type = CORBA::_tc_string_get();
  m__tc_IR_UnattendedVehicle[4].name = (const char*)"DANGER_TYPE";
  m__tc_IR_UnattendedVehicle[4].type = CORBA::_tc_octet_get();
  m__tc_IR_UnattendedVehicle[5].name = (const char*)"DANGER_TYPE_OTH";
  m__tc_IR_UnattendedVehicle[5].type = CORBA::_tc_string_get();
  m__tc_IR_UnattendedVehicle[6].name = (const char*)"VALUABLE";
  m__tc_IR_UnattendedVehicle[6].type = CORBA::_tc_string_get();
  m__tc_IR_UnattendedVehicle[7].name = (const char*)"CL_BY_TP";
  m__tc_IR_UnattendedVehicle[7].type = CORBA::_tc_octet_get();
  m__tc_IR_UnattendedVehicle[8].name = (const char*)"CL_TP_OFFICER";
  m__tc_IR_UnattendedVehicle[8].type = CORBA::_tc_string_get();
  m__tc_IR_UnattendedVehicle[9].name = (const char*)"OTH";
  m__tc_IR_UnattendedVehicle[9].type = CORBA::_tc_string_get();
  m__tc_IR_UnattendedVehicle[10].name = (const char*)"irtow";
  m__tc_IR_UnattendedVehicle[10].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_UnattendedVehicle(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_UnattendedVehicle:1.0", "IR_UnattendedVehicle",
    &m__tc_IR_UnattendedVehicle);

  VISAnyHelperManager::add(&s__tc_IR_UnattendedVehicle, _itransport_IR_UnattendedVehicle_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_UnattendedVehicle = &s__tc_IR_UnattendedVehicle;
  return itransport::_tc_IR_UnattendedVehicle;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_UnattendedVehicle::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_UnattendedVehicle::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_UnattendedVehicle& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.TIME_OF_REMOVAL;

    _strm << _s.DAMAGE;

    _strm << _s.DANGER_TYPE;

    _strm << _s.DANGER_TYPE_OTH;

    _strm << _s.VALUABLE;

    _strm << _s.CL_BY_TP;

    _strm << _s.CL_TP_OFFICER;

    _strm << _s.OTH;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_UnattendedVehicle& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.TIME_OF_REMOVAL;

    _strm >> _s.DAMAGE;

    _strm >> _s.DANGER_TYPE;

    _strm >> _s.DANGER_TYPE_OTH;

    _strm >> _s.VALUABLE;

    _strm >> _s.CL_BY_TP;

    _strm >> _s.CL_TP_OFFICER;

    _strm >> _s.OTH;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_UnattendedVehicle* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_UnattendedVehicle*& _obj) {
  _obj = new itransport::IR_UnattendedVehicle();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_UnattendedVehicle_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_UnattendedVehicle_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_UnattendedVehicle;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_UnattendedVehicle_var& itransport::IR_UnattendedVehicle_var::operator=(itransport::IR_UnattendedVehicle* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_UnattendedVehicle_var& itransport::IR_UnattendedVehicle_var::operator=(const itransport::IR_UnattendedVehicle_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_UnattendedVehicle(*_var._ptr) : 
  (itransport::IR_UnattendedVehicle*)NULL;
  return *this;
}
class  _itransport_IR_VehicleBreakdown_Helper : public VISAnyHelper {
  public:
    _itransport_IR_VehicleBreakdown_Helper(const itransport::IR_VehicleBreakdown& _val);
    _itransport_IR_VehicleBreakdown_Helper(itransport::IR_VehicleBreakdown *_val);
    _itransport_IR_VehicleBreakdown_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_VehicleBreakdown_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_VehicleBreakdown_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_VehicleBreakdown); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_VehicleBreakdown_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_VehicleBreakdown_Helper*)helper;
      return (_itransport_IR_VehicleBreakdown_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_VehicleBreakdown_Helper(tc);
    };

  private:
    itransport::IR_VehicleBreakdown* _data;
    static const char* _helper_info;
};

_itransport_IR_VehicleBreakdown_Helper::_itransport_IR_VehicleBreakdown_Helper(const itransport::IR_VehicleBreakdown& _val)
  : VISAnyHelper(itransport::_tc_IR_VehicleBreakdown_get()),
    _data(new itransport::IR_VehicleBreakdown(_val)) {}

_itransport_IR_VehicleBreakdown_Helper::_itransport_IR_VehicleBreakdown_Helper(itransport::IR_VehicleBreakdown *_val)
  : VISAnyHelper(itransport::_tc_IR_VehicleBreakdown_get()), _data(_val) {}

_itransport_IR_VehicleBreakdown_Helper::_itransport_IR_VehicleBreakdown_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_VehicleBreakdown_get()),
    _data(new itransport::IR_VehicleBreakdown()) {}

_itransport_IR_VehicleBreakdown_Helper::~_itransport_IR_VehicleBreakdown_Helper() { delete _data; }

const char* _itransport_IR_VehicleBreakdown_Helper::_helper_info = "itransport::IR_VehicleBreakdown";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_VehicleBreakdown& _val) {
  _a.replace(new _itransport_IR_VehicleBreakdown_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_VehicleBreakdown& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_VehicleBreakdown_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_VehicleBreakdown_Helper* helper = _itransport_IR_VehicleBreakdown_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_VehicleBreakdown*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_VehicleBreakdown = _tc_IR_VehicleBreakdown_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_VehicleBreakdown_get() {
  if(itransport::_tc_IR_VehicleBreakdown) return itransport::_tc_IR_VehicleBreakdown;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_VehicleBreakdown:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_VehicleBreakdown(9);
  m__tc_IR_VehicleBreakdown.length(9);

  m__tc_IR_VehicleBreakdown[0].name = (const char*)"IR_ID";
  m__tc_IR_VehicleBreakdown[0].type = CORBA::_tc_long_get();
  m__tc_IR_VehicleBreakdown[1].name = (const char*)"START_TIME";
  m__tc_IR_VehicleBreakdown[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_VehicleBreakdown[2].name = (const char*)"TIME_OF_REMOVAL";
  m__tc_IR_VehicleBreakdown[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_VehicleBreakdown[3].name = (const char*)"DAMAGE";
  m__tc_IR_VehicleBreakdown[3].type = CORBA::_tc_string_get();
  m__tc_IR_VehicleBreakdown[4].name = (const char*)"DANGER_TYPE";
  m__tc_IR_VehicleBreakdown[4].type = CORBA::_tc_octet_get();
  m__tc_IR_VehicleBreakdown[5].name = (const char*)"DANGER_TYPE_OTH";
  m__tc_IR_VehicleBreakdown[5].type = CORBA::_tc_string_get();
  m__tc_IR_VehicleBreakdown[6].name = (const char*)"BREAKDOWN_TYPE";
  m__tc_IR_VehicleBreakdown[6].type = CORBA::_tc_octet_get();
  m__tc_IR_VehicleBreakdown[7].name = (const char*)"BREAKDOWN_TYPE_OTH";
  m__tc_IR_VehicleBreakdown[7].type = CORBA::_tc_string_get();
  m__tc_IR_VehicleBreakdown[8].name = (const char*)"irtow";
  m__tc_IR_VehicleBreakdown[8].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_VehicleBreakdown(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_VehicleBreakdown:1.0", "IR_VehicleBreakdown",
    &m__tc_IR_VehicleBreakdown);

  VISAnyHelperManager::add(&s__tc_IR_VehicleBreakdown, _itransport_IR_VehicleBreakdown_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_VehicleBreakdown = &s__tc_IR_VehicleBreakdown;
  return itransport::_tc_IR_VehicleBreakdown;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_VehicleBreakdown::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_VehicleBreakdown::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_VehicleBreakdown& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.TIME_OF_REMOVAL;

    _strm << _s.DAMAGE;

    _strm << _s.DANGER_TYPE;

    _strm << _s.DANGER_TYPE_OTH;

    _strm << _s.BREAKDOWN_TYPE;

    _strm << _s.BREAKDOWN_TYPE_OTH;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_VehicleBreakdown& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.TIME_OF_REMOVAL;

    _strm >> _s.DAMAGE;

    _strm >> _s.DANGER_TYPE;

    _strm >> _s.DANGER_TYPE_OTH;

    _strm >> _s.BREAKDOWN_TYPE;

    _strm >> _s.BREAKDOWN_TYPE_OTH;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_VehicleBreakdown* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_VehicleBreakdown*& _obj) {
  _obj = new itransport::IR_VehicleBreakdown();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_VehicleBreakdown_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_VehicleBreakdown_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_VehicleBreakdown;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_VehicleBreakdown_var& itransport::IR_VehicleBreakdown_var::operator=(itransport::IR_VehicleBreakdown* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_VehicleBreakdown_var& itransport::IR_VehicleBreakdown_var::operator=(const itransport::IR_VehicleBreakdown_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_VehicleBreakdown(*_var._ptr) : 
  (itransport::IR_VehicleBreakdown*)NULL;
  return *this;
}
class  _itransport_IR_Obstacle_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Obstacle_Helper(const itransport::IR_Obstacle& _val);
    _itransport_IR_Obstacle_Helper(itransport::IR_Obstacle *_val);
    _itransport_IR_Obstacle_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Obstacle_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Obstacle_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Obstacle); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Obstacle_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Obstacle_Helper*)helper;
      return (_itransport_IR_Obstacle_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Obstacle_Helper(tc);
    };

  private:
    itransport::IR_Obstacle* _data;
    static const char* _helper_info;
};

_itransport_IR_Obstacle_Helper::_itransport_IR_Obstacle_Helper(const itransport::IR_Obstacle& _val)
  : VISAnyHelper(itransport::_tc_IR_Obstacle_get()),
    _data(new itransport::IR_Obstacle(_val)) {}

_itransport_IR_Obstacle_Helper::_itransport_IR_Obstacle_Helper(itransport::IR_Obstacle *_val)
  : VISAnyHelper(itransport::_tc_IR_Obstacle_get()), _data(_val) {}

_itransport_IR_Obstacle_Helper::_itransport_IR_Obstacle_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Obstacle_get()),
    _data(new itransport::IR_Obstacle()) {}

_itransport_IR_Obstacle_Helper::~_itransport_IR_Obstacle_Helper() { delete _data; }

const char* _itransport_IR_Obstacle_Helper::_helper_info = "itransport::IR_Obstacle";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Obstacle& _val) {
  _a.replace(new _itransport_IR_Obstacle_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Obstacle& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Obstacle_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Obstacle_Helper* helper = _itransport_IR_Obstacle_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Obstacle*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Obstacle = _tc_IR_Obstacle_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Obstacle_get() {
  if(itransport::_tc_IR_Obstacle) return itransport::_tc_IR_Obstacle;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Obstacle:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Obstacle(6);
  m__tc_IR_Obstacle.length(6);

  m__tc_IR_Obstacle[0].name = (const char*)"IR_ID";
  m__tc_IR_Obstacle[0].type = CORBA::_tc_long_get();
  m__tc_IR_Obstacle[1].name = (const char*)"START_TIME";
  m__tc_IR_Obstacle[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_Obstacle[2].name = (const char*)"TIME_OF_REMOVAL";
  m__tc_IR_Obstacle[2].type = CORBA::_tc_longlong_get();
  m__tc_IR_Obstacle[3].name = (const char*)"OBSTACLE_TYPE";
  m__tc_IR_Obstacle[3].type = CORBA::_tc_short_get();
  m__tc_IR_Obstacle[4].name = (const char*)"OBSTACLE_TYPE_OTH";
  m__tc_IR_Obstacle[4].type = CORBA::_tc_string_get();
  m__tc_IR_Obstacle[5].name = (const char*)"irtow";
  m__tc_IR_Obstacle[5].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_Obstacle(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Obstacle:1.0", "IR_Obstacle",
    &m__tc_IR_Obstacle);

  VISAnyHelperManager::add(&s__tc_IR_Obstacle, _itransport_IR_Obstacle_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Obstacle = &s__tc_IR_Obstacle;
  return itransport::_tc_IR_Obstacle;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Obstacle::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Obstacle::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Obstacle& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.TIME_OF_REMOVAL;

    _strm << _s.OBSTACLE_TYPE;

    _strm << _s.OBSTACLE_TYPE_OTH;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Obstacle& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.TIME_OF_REMOVAL;

    _strm >> _s.OBSTACLE_TYPE;

    _strm >> _s.OBSTACLE_TYPE_OTH;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Obstacle* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Obstacle*& _obj) {
  _obj = new itransport::IR_Obstacle();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Obstacle_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Obstacle_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Obstacle;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Obstacle_var& itransport::IR_Obstacle_var::operator=(itransport::IR_Obstacle* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Obstacle_var& itransport::IR_Obstacle_var::operator=(const itransport::IR_Obstacle_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Obstacle(*_var._ptr) : 
  (itransport::IR_Obstacle*)NULL;
  return *this;
}
class  _itransport_IR_SlowTraffic_Helper : public VISAnyHelper {
  public:
    _itransport_IR_SlowTraffic_Helper(const itransport::IR_SlowTraffic& _val);
    _itransport_IR_SlowTraffic_Helper(itransport::IR_SlowTraffic *_val);
    _itransport_IR_SlowTraffic_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_SlowTraffic_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_SlowTraffic_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_SlowTraffic); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_SlowTraffic_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_SlowTraffic_Helper*)helper;
      return (_itransport_IR_SlowTraffic_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_SlowTraffic_Helper(tc);
    };

  private:
    itransport::IR_SlowTraffic* _data;
    static const char* _helper_info;
};

_itransport_IR_SlowTraffic_Helper::_itransport_IR_SlowTraffic_Helper(const itransport::IR_SlowTraffic& _val)
  : VISAnyHelper(itransport::_tc_IR_SlowTraffic_get()),
    _data(new itransport::IR_SlowTraffic(_val)) {}

_itransport_IR_SlowTraffic_Helper::_itransport_IR_SlowTraffic_Helper(itransport::IR_SlowTraffic *_val)
  : VISAnyHelper(itransport::_tc_IR_SlowTraffic_get()), _data(_val) {}

_itransport_IR_SlowTraffic_Helper::_itransport_IR_SlowTraffic_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_SlowTraffic_get()),
    _data(new itransport::IR_SlowTraffic()) {}

_itransport_IR_SlowTraffic_Helper::~_itransport_IR_SlowTraffic_Helper() { delete _data; }

const char* _itransport_IR_SlowTraffic_Helper::_helper_info = "itransport::IR_SlowTraffic";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_SlowTraffic& _val) {
  _a.replace(new _itransport_IR_SlowTraffic_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_SlowTraffic& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_SlowTraffic_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_SlowTraffic_Helper* helper = _itransport_IR_SlowTraffic_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_SlowTraffic*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_SlowTraffic = _tc_IR_SlowTraffic_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_SlowTraffic_get() {
  if(itransport::_tc_IR_SlowTraffic) return itransport::_tc_IR_SlowTraffic;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_SlowTraffic:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_SlowTraffic(4);
  m__tc_IR_SlowTraffic.length(4);

  m__tc_IR_SlowTraffic[0].name = (const char*)"IR_ID";
  m__tc_IR_SlowTraffic[0].type = CORBA::_tc_long_get();
  m__tc_IR_SlowTraffic[1].name = (const char*)"START_TIME";
  m__tc_IR_SlowTraffic[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_SlowTraffic[2].name = (const char*)"TRAFFIC_STATE";
  m__tc_IR_SlowTraffic[2].type = CORBA::_tc_octet_get();
  m__tc_IR_SlowTraffic[3].name = (const char*)"CUMU_CONGT";
  m__tc_IR_SlowTraffic[3].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_IR_SlowTraffic(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_SlowTraffic:1.0", "IR_SlowTraffic",
    &m__tc_IR_SlowTraffic);

  VISAnyHelperManager::add(&s__tc_IR_SlowTraffic, _itransport_IR_SlowTraffic_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_SlowTraffic = &s__tc_IR_SlowTraffic;
  return itransport::_tc_IR_SlowTraffic;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_SlowTraffic::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_SlowTraffic::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_SlowTraffic& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.TRAFFIC_STATE;

    _strm << _s.CUMU_CONGT;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_SlowTraffic& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.TRAFFIC_STATE;

    _strm >> _s.CUMU_CONGT;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_SlowTraffic* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_SlowTraffic*& _obj) {
  _obj = new itransport::IR_SlowTraffic();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_SlowTraffic_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_SlowTraffic_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_SlowTraffic;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_SlowTraffic_var& itransport::IR_SlowTraffic_var::operator=(itransport::IR_SlowTraffic* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_SlowTraffic_var& itransport::IR_SlowTraffic_var::operator=(const itransport::IR_SlowTraffic_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_SlowTraffic(*_var._ptr) : 
  (itransport::IR_SlowTraffic*)NULL;
  return *this;
}
class  _itransport_IR_Weather_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Weather_Helper(const itransport::IR_Weather& _val);
    _itransport_IR_Weather_Helper(itransport::IR_Weather *_val);
    _itransport_IR_Weather_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Weather_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Weather_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Weather); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Weather_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Weather_Helper*)helper;
      return (_itransport_IR_Weather_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Weather_Helper(tc);
    };

  private:
    itransport::IR_Weather* _data;
    static const char* _helper_info;
};

_itransport_IR_Weather_Helper::_itransport_IR_Weather_Helper(const itransport::IR_Weather& _val)
  : VISAnyHelper(itransport::_tc_IR_Weather_get()),
    _data(new itransport::IR_Weather(_val)) {}

_itransport_IR_Weather_Helper::_itransport_IR_Weather_Helper(itransport::IR_Weather *_val)
  : VISAnyHelper(itransport::_tc_IR_Weather_get()), _data(_val) {}

_itransport_IR_Weather_Helper::_itransport_IR_Weather_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Weather_get()),
    _data(new itransport::IR_Weather()) {}

_itransport_IR_Weather_Helper::~_itransport_IR_Weather_Helper() { delete _data; }

const char* _itransport_IR_Weather_Helper::_helper_info = "itransport::IR_Weather";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Weather& _val) {
  _a.replace(new _itransport_IR_Weather_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Weather& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Weather_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Weather_Helper* helper = _itransport_IR_Weather_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Weather*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Weather = _tc_IR_Weather_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Weather_get() {
  if(itransport::_tc_IR_Weather) return itransport::_tc_IR_Weather;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Weather:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Weather(6);
  m__tc_IR_Weather.length(6);

  m__tc_IR_Weather[0].name = (const char*)"IR_ID";
  m__tc_IR_Weather[0].type = CORBA::_tc_long_get();
  m__tc_IR_Weather[1].name = (const char*)"START_TIME";
  m__tc_IR_Weather[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_Weather[2].name = (const char*)"WEATHER_EVENT";
  m__tc_IR_Weather[2].type = CORBA::_tc_octet_get();
  m__tc_IR_Weather[3].name = (const char*)"WEATHER_DETAIL";
  m__tc_IR_Weather[3].type = CORBA::_tc_octet_get();
  m__tc_IR_Weather[4].name = (const char*)"OPINION";
  m__tc_IR_Weather[4].type = CORBA::_tc_octet_get();
  m__tc_IR_Weather[5].name = (const char*)"VISIBILITY";
  m__tc_IR_Weather[5].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_Weather(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Weather:1.0", "IR_Weather",
    &m__tc_IR_Weather);

  VISAnyHelperManager::add(&s__tc_IR_Weather, _itransport_IR_Weather_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Weather = &s__tc_IR_Weather;
  return itransport::_tc_IR_Weather;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Weather::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Weather::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Weather& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.WEATHER_EVENT;

    _strm << _s.WEATHER_DETAIL;

    _strm << _s.OPINION;

    _strm << _s.VISIBILITY;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Weather& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.WEATHER_EVENT;

    _strm >> _s.WEATHER_DETAIL;

    _strm >> _s.OPINION;

    _strm >> _s.VISIBILITY;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Weather* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Weather*& _obj) {
  _obj = new itransport::IR_Weather();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Weather_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Weather_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Weather;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Weather_var& itransport::IR_Weather_var::operator=(itransport::IR_Weather* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Weather_var& itransport::IR_Weather_var::operator=(const itransport::IR_Weather_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Weather(*_var._ptr) : 
  (itransport::IR_Weather*)NULL;
  return *this;
}
class  _itransport_IR_Diversion_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Diversion_Helper(const itransport::IR_Diversion& _val);
    _itransport_IR_Diversion_Helper(itransport::IR_Diversion *_val);
    _itransport_IR_Diversion_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Diversion_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Diversion_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Diversion); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Diversion_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Diversion_Helper*)helper;
      return (_itransport_IR_Diversion_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Diversion_Helper(tc);
    };

  private:
    itransport::IR_Diversion* _data;
    static const char* _helper_info;
};

_itransport_IR_Diversion_Helper::_itransport_IR_Diversion_Helper(const itransport::IR_Diversion& _val)
  : VISAnyHelper(itransport::_tc_IR_Diversion_get()),
    _data(new itransport::IR_Diversion(_val)) {}

_itransport_IR_Diversion_Helper::_itransport_IR_Diversion_Helper(itransport::IR_Diversion *_val)
  : VISAnyHelper(itransport::_tc_IR_Diversion_get()), _data(_val) {}

_itransport_IR_Diversion_Helper::_itransport_IR_Diversion_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Diversion_get()),
    _data(new itransport::IR_Diversion()) {}

_itransport_IR_Diversion_Helper::~_itransport_IR_Diversion_Helper() { delete _data; }

const char* _itransport_IR_Diversion_Helper::_helper_info = "itransport::IR_Diversion";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Diversion& _val) {
  _a.replace(new _itransport_IR_Diversion_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Diversion& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Diversion_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Diversion_Helper* helper = _itransport_IR_Diversion_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Diversion*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Diversion = _tc_IR_Diversion_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Diversion_get() {
  if(itransport::_tc_IR_Diversion) return itransport::_tc_IR_Diversion;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Diversion:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Diversion(1);
  m__tc_IR_Diversion.length(1);

  m__tc_IR_Diversion[0].name = (const char*)"nouse";
  m__tc_IR_Diversion[0].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_Diversion(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Diversion:1.0", "IR_Diversion",
    &m__tc_IR_Diversion);

  VISAnyHelperManager::add(&s__tc_IR_Diversion, _itransport_IR_Diversion_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Diversion = &s__tc_IR_Diversion;
  return itransport::_tc_IR_Diversion;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Diversion::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Diversion::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Diversion& _s) {
    _strm << _s.nouse;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Diversion& _s) {
    _strm >> _s.nouse;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Diversion* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Diversion*& _obj) {
  _obj = new itransport::IR_Diversion();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Diversion_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Diversion_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Diversion;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Diversion_var& itransport::IR_Diversion_var::operator=(itransport::IR_Diversion* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Diversion_var& itransport::IR_Diversion_var::operator=(const itransport::IR_Diversion_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Diversion(*_var._ptr) : 
  (itransport::IR_Diversion*)NULL;
  return *this;
}
class  _itransport_IR_Miscellaneous_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Miscellaneous_Helper(const itransport::IR_Miscellaneous& _val);
    _itransport_IR_Miscellaneous_Helper(itransport::IR_Miscellaneous *_val);
    _itransport_IR_Miscellaneous_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Miscellaneous_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Miscellaneous_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Miscellaneous); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Miscellaneous_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Miscellaneous_Helper*)helper;
      return (_itransport_IR_Miscellaneous_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Miscellaneous_Helper(tc);
    };

  private:
    itransport::IR_Miscellaneous* _data;
    static const char* _helper_info;
};

_itransport_IR_Miscellaneous_Helper::_itransport_IR_Miscellaneous_Helper(const itransport::IR_Miscellaneous& _val)
  : VISAnyHelper(itransport::_tc_IR_Miscellaneous_get()),
    _data(new itransport::IR_Miscellaneous(_val)) {}

_itransport_IR_Miscellaneous_Helper::_itransport_IR_Miscellaneous_Helper(itransport::IR_Miscellaneous *_val)
  : VISAnyHelper(itransport::_tc_IR_Miscellaneous_get()), _data(_val) {}

_itransport_IR_Miscellaneous_Helper::_itransport_IR_Miscellaneous_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Miscellaneous_get()),
    _data(new itransport::IR_Miscellaneous()) {}

_itransport_IR_Miscellaneous_Helper::~_itransport_IR_Miscellaneous_Helper() { delete _data; }

const char* _itransport_IR_Miscellaneous_Helper::_helper_info = "itransport::IR_Miscellaneous";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Miscellaneous& _val) {
  _a.replace(new _itransport_IR_Miscellaneous_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Miscellaneous& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Miscellaneous_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Miscellaneous_Helper* helper = _itransport_IR_Miscellaneous_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Miscellaneous*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Miscellaneous = _tc_IR_Miscellaneous_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Miscellaneous_get() {
  if(itransport::_tc_IR_Miscellaneous) return itransport::_tc_IR_Miscellaneous;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Miscellaneous:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Miscellaneous(3);
  m__tc_IR_Miscellaneous.length(3);

  m__tc_IR_Miscellaneous[0].name = (const char*)"IR_ID";
  m__tc_IR_Miscellaneous[0].type = CORBA::_tc_long_get();
  m__tc_IR_Miscellaneous[1].name = (const char*)"SITUATION_TYPE";
  m__tc_IR_Miscellaneous[1].type = CORBA::_tc_octet_get();
  m__tc_IR_Miscellaneous[2].name = (const char*)"irtow";
  m__tc_IR_Miscellaneous[2].type = ::itransport::_tc_IR_Tow_Seq_get();

  static VISNamedContainerTypeCode s__tc_IR_Miscellaneous(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Miscellaneous:1.0", "IR_Miscellaneous",
    &m__tc_IR_Miscellaneous);

  VISAnyHelperManager::add(&s__tc_IR_Miscellaneous, _itransport_IR_Miscellaneous_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Miscellaneous = &s__tc_IR_Miscellaneous;
  return itransport::_tc_IR_Miscellaneous;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Miscellaneous::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Miscellaneous::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Miscellaneous& _s) {
    _strm << _s.IR_ID;

    _strm << _s.SITUATION_TYPE;

    _strm << _s.irtow;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Miscellaneous& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.SITUATION_TYPE;

    _strm >> _s.irtow;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Miscellaneous* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Miscellaneous*& _obj) {
  _obj = new itransport::IR_Miscellaneous();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Miscellaneous_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Miscellaneous_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Miscellaneous;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Miscellaneous_var& itransport::IR_Miscellaneous_var::operator=(itransport::IR_Miscellaneous* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Miscellaneous_var& itransport::IR_Miscellaneous_var::operator=(const itransport::IR_Miscellaneous_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Miscellaneous(*_var._ptr) : 
  (itransport::IR_Miscellaneous*)NULL;
  return *this;
}
class  _itransport_IR_RoadBlock_Helper : public VISAnyHelper {
  public:
    _itransport_IR_RoadBlock_Helper(const itransport::IR_RoadBlock& _val);
    _itransport_IR_RoadBlock_Helper(itransport::IR_RoadBlock *_val);
    _itransport_IR_RoadBlock_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_RoadBlock_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_RoadBlock_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_RoadBlock); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_RoadBlock_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_RoadBlock_Helper*)helper;
      return (_itransport_IR_RoadBlock_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_RoadBlock_Helper(tc);
    };

  private:
    itransport::IR_RoadBlock* _data;
    static const char* _helper_info;
};

_itransport_IR_RoadBlock_Helper::_itransport_IR_RoadBlock_Helper(const itransport::IR_RoadBlock& _val)
  : VISAnyHelper(itransport::_tc_IR_RoadBlock_get()),
    _data(new itransport::IR_RoadBlock(_val)) {}

_itransport_IR_RoadBlock_Helper::_itransport_IR_RoadBlock_Helper(itransport::IR_RoadBlock *_val)
  : VISAnyHelper(itransport::_tc_IR_RoadBlock_get()), _data(_val) {}

_itransport_IR_RoadBlock_Helper::_itransport_IR_RoadBlock_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_RoadBlock_get()),
    _data(new itransport::IR_RoadBlock()) {}

_itransport_IR_RoadBlock_Helper::~_itransport_IR_RoadBlock_Helper() { delete _data; }

const char* _itransport_IR_RoadBlock_Helper::_helper_info = "itransport::IR_RoadBlock";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_RoadBlock& _val) {
  _a.replace(new _itransport_IR_RoadBlock_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_RoadBlock& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_RoadBlock_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_RoadBlock_Helper* helper = _itransport_IR_RoadBlock_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_RoadBlock*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_RoadBlock = _tc_IR_RoadBlock_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_RoadBlock_get() {
  if(itransport::_tc_IR_RoadBlock) return itransport::_tc_IR_RoadBlock;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_RoadBlock:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_RoadBlock(1);
  m__tc_IR_RoadBlock.length(1);

  m__tc_IR_RoadBlock[0].name = (const char*)"nouse";
  m__tc_IR_RoadBlock[0].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_RoadBlock(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_RoadBlock:1.0", "IR_RoadBlock",
    &m__tc_IR_RoadBlock);

  VISAnyHelperManager::add(&s__tc_IR_RoadBlock, _itransport_IR_RoadBlock_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_RoadBlock = &s__tc_IR_RoadBlock;
  return itransport::_tc_IR_RoadBlock;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_RoadBlock::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_RoadBlock::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadBlock& _s) {
    _strm << _s.nouse;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadBlock& _s) {
    _strm >> _s.nouse;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadBlock* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadBlock*& _obj) {
  _obj = new itransport::IR_RoadBlock();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_RoadBlock_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_RoadBlock_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_RoadBlock;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_RoadBlock_var& itransport::IR_RoadBlock_var::operator=(itransport::IR_RoadBlock* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_RoadBlock_var& itransport::IR_RoadBlock_var::operator=(const itransport::IR_RoadBlock_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_RoadBlock(*_var._ptr) : 
  (itransport::IR_RoadBlock*)NULL;
  return *this;
}
class  _itransport_IR_Fire_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Fire_Helper(const itransport::IR_Fire& _val);
    _itransport_IR_Fire_Helper(itransport::IR_Fire *_val);
    _itransport_IR_Fire_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Fire_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Fire_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Fire); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Fire_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Fire_Helper*)helper;
      return (_itransport_IR_Fire_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Fire_Helper(tc);
    };

  private:
    itransport::IR_Fire* _data;
    static const char* _helper_info;
};

_itransport_IR_Fire_Helper::_itransport_IR_Fire_Helper(const itransport::IR_Fire& _val)
  : VISAnyHelper(itransport::_tc_IR_Fire_get()),
    _data(new itransport::IR_Fire(_val)) {}

_itransport_IR_Fire_Helper::_itransport_IR_Fire_Helper(itransport::IR_Fire *_val)
  : VISAnyHelper(itransport::_tc_IR_Fire_get()), _data(_val) {}

_itransport_IR_Fire_Helper::_itransport_IR_Fire_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Fire_get()),
    _data(new itransport::IR_Fire()) {}

_itransport_IR_Fire_Helper::~_itransport_IR_Fire_Helper() { delete _data; }

const char* _itransport_IR_Fire_Helper::_helper_info = "itransport::IR_Fire";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Fire& _val) {
  _a.replace(new _itransport_IR_Fire_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Fire& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Fire_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Fire_Helper* helper = _itransport_IR_Fire_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Fire*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Fire = _tc_IR_Fire_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Fire_get() {
  if(itransport::_tc_IR_Fire) return itransport::_tc_IR_Fire;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Fire:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Fire(1);
  m__tc_IR_Fire.length(1);

  m__tc_IR_Fire[0].name = (const char*)"nouse";
  m__tc_IR_Fire[0].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_Fire(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Fire:1.0", "IR_Fire",
    &m__tc_IR_Fire);

  VISAnyHelperManager::add(&s__tc_IR_Fire, _itransport_IR_Fire_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Fire = &s__tc_IR_Fire;
  return itransport::_tc_IR_Fire;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Fire::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Fire::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Fire& _s) {
    _strm << _s.nouse;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Fire& _s) {
    _strm >> _s.nouse;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Fire* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Fire*& _obj) {
  _obj = new itransport::IR_Fire();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Fire_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Fire_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Fire;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Fire_var& itransport::IR_Fire_var::operator=(itransport::IR_Fire* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Fire_var& itransport::IR_Fire_var::operator=(const itransport::IR_Fire_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Fire(*_var._ptr) : 
  (itransport::IR_Fire*)NULL;
  return *this;
}
class  _itransport_IR_PlantFailure_Helper : public VISAnyHelper {
  public:
    _itransport_IR_PlantFailure_Helper(const itransport::IR_PlantFailure& _val);
    _itransport_IR_PlantFailure_Helper(itransport::IR_PlantFailure *_val);
    _itransport_IR_PlantFailure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_PlantFailure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_PlantFailure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_PlantFailure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_PlantFailure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_PlantFailure_Helper*)helper;
      return (_itransport_IR_PlantFailure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_PlantFailure_Helper(tc);
    };

  private:
    itransport::IR_PlantFailure* _data;
    static const char* _helper_info;
};

_itransport_IR_PlantFailure_Helper::_itransport_IR_PlantFailure_Helper(const itransport::IR_PlantFailure& _val)
  : VISAnyHelper(itransport::_tc_IR_PlantFailure_get()),
    _data(new itransport::IR_PlantFailure(_val)) {}

_itransport_IR_PlantFailure_Helper::_itransport_IR_PlantFailure_Helper(itransport::IR_PlantFailure *_val)
  : VISAnyHelper(itransport::_tc_IR_PlantFailure_get()), _data(_val) {}

_itransport_IR_PlantFailure_Helper::_itransport_IR_PlantFailure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_PlantFailure_get()),
    _data(new itransport::IR_PlantFailure()) {}

_itransport_IR_PlantFailure_Helper::~_itransport_IR_PlantFailure_Helper() { delete _data; }

const char* _itransport_IR_PlantFailure_Helper::_helper_info = "itransport::IR_PlantFailure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_PlantFailure& _val) {
  _a.replace(new _itransport_IR_PlantFailure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_PlantFailure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_PlantFailure_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_PlantFailure_Helper* helper = _itransport_IR_PlantFailure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_PlantFailure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_PlantFailure = _tc_IR_PlantFailure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_PlantFailure_get() {
  if(itransport::_tc_IR_PlantFailure) return itransport::_tc_IR_PlantFailure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_PlantFailure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_PlantFailure(3);
  m__tc_IR_PlantFailure.length(3);

  m__tc_IR_PlantFailure[0].name = (const char*)"IR_ID";
  m__tc_IR_PlantFailure[0].type = CORBA::_tc_long_get();
  m__tc_IR_PlantFailure[1].name = (const char*)"START_TIME";
  m__tc_IR_PlantFailure[1].type = CORBA::_tc_longlong_get();
  m__tc_IR_PlantFailure[2].name = (const char*)"failure_type";
  m__tc_IR_PlantFailure[2].type = CORBA::_tc_short_get();

  static VISNamedContainerTypeCode s__tc_IR_PlantFailure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_PlantFailure:1.0", "IR_PlantFailure",
    &m__tc_IR_PlantFailure);

  VISAnyHelperManager::add(&s__tc_IR_PlantFailure, _itransport_IR_PlantFailure_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_PlantFailure = &s__tc_IR_PlantFailure;
  return itransport::_tc_IR_PlantFailure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_PlantFailure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_PlantFailure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_PlantFailure& _s) {
    _strm << _s.IR_ID;

    _strm << _s.START_TIME;

    _strm << _s.failure_type;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_PlantFailure& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.START_TIME;

    _strm >> _s.failure_type;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_PlantFailure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_PlantFailure*& _obj) {
  _obj = new itransport::IR_PlantFailure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_PlantFailure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_PlantFailure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_PlantFailure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_PlantFailure_var& itransport::IR_PlantFailure_var::operator=(itransport::IR_PlantFailure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_PlantFailure_var& itransport::IR_PlantFailure_var::operator=(const itransport::IR_PlantFailure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_PlantFailure(*_var._ptr) : 
  (itransport::IR_PlantFailure*)NULL;
  return *this;
}
class  _itransport_IR_ReverseFlow_Helper : public VISAnyHelper {
  public:
    _itransport_IR_ReverseFlow_Helper(const itransport::IR_ReverseFlow& _val);
    _itransport_IR_ReverseFlow_Helper(itransport::IR_ReverseFlow *_val);
    _itransport_IR_ReverseFlow_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_ReverseFlow_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_ReverseFlow_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_ReverseFlow); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_ReverseFlow_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_ReverseFlow_Helper*)helper;
      return (_itransport_IR_ReverseFlow_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_ReverseFlow_Helper(tc);
    };

  private:
    itransport::IR_ReverseFlow* _data;
    static const char* _helper_info;
};

_itransport_IR_ReverseFlow_Helper::_itransport_IR_ReverseFlow_Helper(const itransport::IR_ReverseFlow& _val)
  : VISAnyHelper(itransport::_tc_IR_ReverseFlow_get()),
    _data(new itransport::IR_ReverseFlow(_val)) {}

_itransport_IR_ReverseFlow_Helper::_itransport_IR_ReverseFlow_Helper(itransport::IR_ReverseFlow *_val)
  : VISAnyHelper(itransport::_tc_IR_ReverseFlow_get()), _data(_val) {}

_itransport_IR_ReverseFlow_Helper::_itransport_IR_ReverseFlow_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_ReverseFlow_get()),
    _data(new itransport::IR_ReverseFlow()) {}

_itransport_IR_ReverseFlow_Helper::~_itransport_IR_ReverseFlow_Helper() { delete _data; }

const char* _itransport_IR_ReverseFlow_Helper::_helper_info = "itransport::IR_ReverseFlow";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_ReverseFlow& _val) {
  _a.replace(new _itransport_IR_ReverseFlow_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_ReverseFlow& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_ReverseFlow_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_ReverseFlow_Helper* helper = _itransport_IR_ReverseFlow_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_ReverseFlow*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_ReverseFlow = _tc_IR_ReverseFlow_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_ReverseFlow_get() {
  if(itransport::_tc_IR_ReverseFlow) return itransport::_tc_IR_ReverseFlow;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_ReverseFlow:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_ReverseFlow(1);
  m__tc_IR_ReverseFlow.length(1);

  m__tc_IR_ReverseFlow[0].name = (const char*)"nouse";
  m__tc_IR_ReverseFlow[0].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_IR_ReverseFlow(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_ReverseFlow:1.0", "IR_ReverseFlow",
    &m__tc_IR_ReverseFlow);

  VISAnyHelperManager::add(&s__tc_IR_ReverseFlow, _itransport_IR_ReverseFlow_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_ReverseFlow = &s__tc_IR_ReverseFlow;
  return itransport::_tc_IR_ReverseFlow;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_ReverseFlow::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_ReverseFlow::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_ReverseFlow& _s) {
    _strm << _s.nouse;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_ReverseFlow& _s) {
    _strm >> _s.nouse;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_ReverseFlow* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_ReverseFlow*& _obj) {
  _obj = new itransport::IR_ReverseFlow();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_ReverseFlow_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_ReverseFlow_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_ReverseFlow;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_ReverseFlow_var& itransport::IR_ReverseFlow_var::operator=(itransport::IR_ReverseFlow* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_ReverseFlow_var& itransport::IR_ReverseFlow_var::operator=(const itransport::IR_ReverseFlow_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_ReverseFlow(*_var._ptr) : 
  (itransport::IR_ReverseFlow*)NULL;
  return *this;
}
class  _itransport_IR_Main_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Main_Helper(const itransport::IR_Main& _val);
    _itransport_IR_Main_Helper(itransport::IR_Main *_val);
    _itransport_IR_Main_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Main_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Main_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Main); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Main_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Main_Helper*)helper;
      return (_itransport_IR_Main_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Main_Helper(tc);
    };

  private:
    itransport::IR_Main* _data;
    static const char* _helper_info;
};

_itransport_IR_Main_Helper::_itransport_IR_Main_Helper(const itransport::IR_Main& _val)
  : VISAnyHelper(itransport::_tc_IR_Main_get()),
    _data(new itransport::IR_Main(_val)) {}

_itransport_IR_Main_Helper::_itransport_IR_Main_Helper(itransport::IR_Main *_val)
  : VISAnyHelper(itransport::_tc_IR_Main_get()), _data(_val) {}

_itransport_IR_Main_Helper::_itransport_IR_Main_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Main_get()),
    _data(new itransport::IR_Main()) {}

_itransport_IR_Main_Helper::~_itransport_IR_Main_Helper() { delete _data; }

const char* _itransport_IR_Main_Helper::_helper_info = "itransport::IR_Main";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Main& _val) {
  _a.replace(new _itransport_IR_Main_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Main& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Main_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Main_Helper* helper = _itransport_IR_Main_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Main*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Main = _tc_IR_Main_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Main_get() {
  if(itransport::_tc_IR_Main) return itransport::_tc_IR_Main;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Main:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Main(54);
  m__tc_IR_Main.length(54);

  m__tc_IR_Main[0].name = (const char*)"IR_ID";
  m__tc_IR_Main[0].type = CORBA::_tc_long_get();
  m__tc_IR_Main[1].name = (const char*)"ELS_ID1";
  m__tc_IR_Main[1].type = CORBA::_tc_long_get();
  m__tc_IR_Main[2].name = (const char*)"ELS_ID2";
  m__tc_IR_Main[2].type = CORBA::_tc_long_get();
  m__tc_IR_Main[3].name = (const char*)"tunnel_x";
  m__tc_IR_Main[3].type = CORBA::_tc_double_get();
  m__tc_IR_Main[4].name = (const char*)"tunnel_y";
  m__tc_IR_Main[4].type = CORBA::_tc_double_get();
  m__tc_IR_Main[5].name = (const char*)"TEM_AP_STATUS";
  m__tc_IR_Main[5].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[6].name = (const char*)"ZONE_ID";
  m__tc_IR_Main[6].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[7].name = (const char*)"TYPE";
  m__tc_IR_Main[7].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[8].name = (const char*)"START_TIME";
  m__tc_IR_Main[8].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[9].name = (const char*)"ROAD_NAME";
  m__tc_IR_Main[9].type = CORBA::_tc_string_get();
  m__tc_IR_Main[10].name = (const char*)"UP_POINT";
  m__tc_IR_Main[10].type = CORBA::_tc_float_get();
  m__tc_IR_Main[11].name = (const char*)"DN_POINT";
  m__tc_IR_Main[11].type = CORBA::_tc_float_get();
  m__tc_IR_Main[12].name = (const char*)"UP_LINK_ID";
  m__tc_IR_Main[12].type = CORBA::_tc_long_get();
  m__tc_IR_Main[13].name = (const char*)"DN_LINK_ID";
  m__tc_IR_Main[13].type = CORBA::_tc_long_get();
  m__tc_IR_Main[14].name = (const char*)"DIST_TO_LINK_UPNODE";
  m__tc_IR_Main[14].type = CORBA::_tc_float_get();
  m__tc_IR_Main[15].name = (const char*)"START_X_COOR";
  m__tc_IR_Main[15].type = CORBA::_tc_double_get();
  m__tc_IR_Main[16].name = (const char*)"START_Y_COOR";
  m__tc_IR_Main[16].type = CORBA::_tc_double_get();
  m__tc_IR_Main[17].name = (const char*)"END_X_COOR";
  m__tc_IR_Main[17].type = CORBA::_tc_double_get();
  m__tc_IR_Main[18].name = (const char*)"END_Y_COOR";
  m__tc_IR_Main[18].type = CORBA::_tc_double_get();
  m__tc_IR_Main[19].name = (const char*)"LOC_TYPE";
  m__tc_IR_Main[19].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[20].name = (const char*)"LOC_CODE";
  m__tc_IR_Main[20].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[21].name = (const char*)"VERI_STATE";
  m__tc_IR_Main[21].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[22].name = (const char*)"LANE_BLOCKAGE";
  m__tc_IR_Main[22].type = CORBA::_tc_string_get();
  m__tc_IR_Main[23].name = (const char*)"CAM_ID";
  m__tc_IR_Main[23].type = CORBA::_tc_string_get();
  m__tc_IR_Main[24].name = (const char*)"SOURCE";
  m__tc_IR_Main[24].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[25].name = (const char*)"SOURCE_OTH";
  m__tc_IR_Main[25].type = CORBA::_tc_string_get();
  m__tc_IR_Main[26].name = (const char*)"COMMENTS";
  m__tc_IR_Main[26].type = CORBA::_tc_string_get();
  m__tc_IR_Main[27].name = (const char*)"END_TIME";
  m__tc_IR_Main[27].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[28].name = (const char*)"DIR";
  m__tc_IR_Main[28].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[29].name = (const char*)"CAUSE";
  m__tc_IR_Main[29].type = CORBA::_tc_long_get();
  m__tc_IR_Main[30].name = (const char*)"LOC_DETAIL";
  m__tc_IR_Main[30].type = CORBA::_tc_string_get();
  m__tc_IR_Main[31].name = (const char*)"UP_NODE_ID";
  m__tc_IR_Main[31].type = CORBA::_tc_long_get();
  m__tc_IR_Main[32].name = (const char*)"DN_NODE_ID";
  m__tc_IR_Main[32].type = CORBA::_tc_long_get();
  m__tc_IR_Main[33].name = (const char*)"UP_NODE_DESC";
  m__tc_IR_Main[33].type = CORBA::_tc_string_get();
  m__tc_IR_Main[34].name = (const char*)"DN_NODE_DESC";
  m__tc_IR_Main[34].type = CORBA::_tc_string_get();
  m__tc_IR_Main[35].name = (const char*)"UP_NODE_SITE_ID";
  m__tc_IR_Main[35].type = CORBA::_tc_long_get();
  m__tc_IR_Main[36].name = (const char*)"DN_NODE_SITE_ID";
  m__tc_IR_Main[36].type = CORBA::_tc_long_get();
  m__tc_IR_Main[37].name = (const char*)"DIST_TO_UPNODE";
  m__tc_IR_Main[37].type = CORBA::_tc_long_get();
  m__tc_IR_Main[38].name = (const char*)"CONGT_STATUS";
  m__tc_IR_Main[38].type = CORBA::_tc_octet_get();
  m__tc_IR_Main[39].name = (const char*)"CONGT_START_TIME";
  m__tc_IR_Main[39].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[40].name = (const char*)"CONGT_END_TIME";
  m__tc_IR_Main[40].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[41].name = (const char*)"Q_END_POINT";
  m__tc_IR_Main[41].type = CORBA::_tc_float_get();
  m__tc_IR_Main[42].name = (const char*)"Q_END_X_COOR";
  m__tc_IR_Main[42].type = CORBA::_tc_double_get();
  m__tc_IR_Main[43].name = (const char*)"Q_END_Y_COOR";
  m__tc_IR_Main[43].type = CORBA::_tc_double_get();
  m__tc_IR_Main[44].name = (const char*)"simulated";
  m__tc_IR_Main[44].type = CORBA::_tc_boolean_get();
  m__tc_IR_Main[45].name = (const char*)"Partner";
  m__tc_IR_Main[45].type = ::itransport::_tc_IR_Partner_Seq_get();
  m__tc_IR_Main[46].name = (const char*)"manual";
  m__tc_IR_Main[46].type = CORBA::_tc_boolean_get();
  m__tc_IR_Main[47].name = (const char*)"waiting_els";
  m__tc_IR_Main[47].type = CORBA::_tc_boolean_get();
  m__tc_IR_Main[48].name = (const char*)"FAX_COMMENTS";
  m__tc_IR_Main[48].type = CORBA::_tc_string_get();
  m__tc_IR_Main[49].name = (const char*)"DISPATCHED_VRS";
  m__tc_IR_Main[49].type = CORBA::_tc_boolean_get();
  m__tc_IR_Main[50].name = (const char*)"DISPATCHED_LTM";
  m__tc_IR_Main[50].type = CORBA::_tc_boolean_get();
  m__tc_IR_Main[51].name = (const char*)"DISPATCH_VRS_TIME";
  m__tc_IR_Main[51].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[52].name = (const char*)"DISPATCH_LTM_TIME";
  m__tc_IR_Main[52].type = CORBA::_tc_longlong_get();
  m__tc_IR_Main[53].name = (const char*)"congEndLocation";
  m__tc_IR_Main[53].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_IR_Main(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Main:1.0", "IR_Main",
    &m__tc_IR_Main);

  VISAnyHelperManager::add(&s__tc_IR_Main, _itransport_IR_Main_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Main = &s__tc_IR_Main;
  return itransport::_tc_IR_Main;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Main::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Main::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Main& _s) {
    _strm << _s.IR_ID;

    _strm << _s.ELS_ID1;

    _strm << _s.ELS_ID2;

    _strm << _s.tunnel_x;

    _strm << _s.tunnel_y;

    _strm << _s.TEM_AP_STATUS;

    _strm << _s.ZONE_ID;

    _strm << _s.TYPE;

    _strm << _s.START_TIME;

    _strm << _s.ROAD_NAME;

    _strm << _s.UP_POINT;

    _strm << _s.DN_POINT;

    _strm << _s.UP_LINK_ID;

    _strm << _s.DN_LINK_ID;

    _strm << _s.DIST_TO_LINK_UPNODE;

    _strm << _s.START_X_COOR;

    _strm << _s.START_Y_COOR;

    _strm << _s.END_X_COOR;

    _strm << _s.END_Y_COOR;

    _strm << _s.LOC_TYPE;

    _strm << _s.LOC_CODE;

    _strm << _s.VERI_STATE;

    _strm << _s.LANE_BLOCKAGE;

    _strm << _s.CAM_ID;

    _strm << _s.SOURCE;

    _strm << _s.SOURCE_OTH;

    _strm << _s.COMMENTS;

    _strm << _s.END_TIME;

    _strm << _s.DIR;

    _strm << _s.CAUSE;

    _strm << _s.LOC_DETAIL;

    _strm << _s.UP_NODE_ID;

    _strm << _s.DN_NODE_ID;

    _strm << _s.UP_NODE_DESC;

    _strm << _s.DN_NODE_DESC;

    _strm << _s.UP_NODE_SITE_ID;

    _strm << _s.DN_NODE_SITE_ID;

    _strm << _s.DIST_TO_UPNODE;

    _strm << _s.CONGT_STATUS;

    _strm << _s.CONGT_START_TIME;

    _strm << _s.CONGT_END_TIME;

    _strm << _s.Q_END_POINT;

    _strm << _s.Q_END_X_COOR;

    _strm << _s.Q_END_Y_COOR;

    _strm << _s.simulated;

    _strm << _s.Partner;

    _strm << _s.manual;

    _strm << _s.waiting_els;

    _strm << _s.FAX_COMMENTS;

    _strm << _s.DISPATCHED_VRS;

    _strm << _s.DISPATCHED_LTM;

    _strm << _s.DISPATCH_VRS_TIME;

    _strm << _s.DISPATCH_LTM_TIME;

    _strm << _s.congEndLocation;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Main& _s) {
    _strm >> _s.IR_ID;

    _strm >> _s.ELS_ID1;

    _strm >> _s.ELS_ID2;

    _strm >> _s.tunnel_x;

    _strm >> _s.tunnel_y;

    _strm >> _s.TEM_AP_STATUS;

    _strm >> _s.ZONE_ID;

    _strm >> _s.TYPE;

    _strm >> _s.START_TIME;

    _strm >> _s.ROAD_NAME;

    _strm >> _s.UP_POINT;

    _strm >> _s.DN_POINT;

    _strm >> _s.UP_LINK_ID;

    _strm >> _s.DN_LINK_ID;

    _strm >> _s.DIST_TO_LINK_UPNODE;

    _strm >> _s.START_X_COOR;

    _strm >> _s.START_Y_COOR;

    _strm >> _s.END_X_COOR;

    _strm >> _s.END_Y_COOR;

    _strm >> _s.LOC_TYPE;

    _strm >> _s.LOC_CODE;

    _strm >> _s.VERI_STATE;

    _strm >> _s.LANE_BLOCKAGE;

    _strm >> _s.CAM_ID;

    _strm >> _s.SOURCE;

    _strm >> _s.SOURCE_OTH;

    _strm >> _s.COMMENTS;

    _strm >> _s.END_TIME;

    _strm >> _s.DIR;

    _strm >> _s.CAUSE;

    _strm >> _s.LOC_DETAIL;

    _strm >> _s.UP_NODE_ID;

    _strm >> _s.DN_NODE_ID;

    _strm >> _s.UP_NODE_DESC;

    _strm >> _s.DN_NODE_DESC;

    _strm >> _s.UP_NODE_SITE_ID;

    _strm >> _s.DN_NODE_SITE_ID;

    _strm >> _s.DIST_TO_UPNODE;

    _strm >> _s.CONGT_STATUS;

    _strm >> _s.CONGT_START_TIME;

    _strm >> _s.CONGT_END_TIME;

    _strm >> _s.Q_END_POINT;

    _strm >> _s.Q_END_X_COOR;

    _strm >> _s.Q_END_Y_COOR;

    _strm >> _s.simulated;

    _strm >> _s.Partner;

    _strm >> _s.manual;

    _strm >> _s.waiting_els;

    _strm >> _s.FAX_COMMENTS;

    _strm >> _s.DISPATCHED_VRS;

    _strm >> _s.DISPATCHED_LTM;

    _strm >> _s.DISPATCH_VRS_TIME;

    _strm >> _s.DISPATCH_LTM_TIME;

    _strm >> _s.congEndLocation;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Main* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Main*& _obj) {
  _obj = new itransport::IR_Main();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Main_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Main_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Main;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Main_var& itransport::IR_Main_var::operator=(itransport::IR_Main* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Main_var& itransport::IR_Main_var::operator=(const itransport::IR_Main_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Main(*_var._ptr) : 
  (itransport::IR_Main*)NULL;
  return *this;
}
class  _itransport_IR_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Helper(const itransport::IR& _val);
    _itransport_IR_Helper(itransport::IR *_val);
    _itransport_IR_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Helper*)helper;
      return (_itransport_IR_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Helper(tc);
    };

  private:
    itransport::IR* _data;
    static const char* _helper_info;
};

_itransport_IR_Helper::_itransport_IR_Helper(const itransport::IR& _val)
  : VISAnyHelper(itransport::_tc_IR_get()), _data(new itransport::IR(_val)) {}

_itransport_IR_Helper::_itransport_IR_Helper(itransport::IR *_val)
  : VISAnyHelper(itransport::_tc_IR_get()), _data(_val) {}

_itransport_IR_Helper::_itransport_IR_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_get()), _data(new itransport::IR()) {}

_itransport_IR_Helper::~_itransport_IR_Helper() { delete _data; }

const char* _itransport_IR_Helper::_helper_info = "itransport::IR";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR& _val) {
  _a.replace(new _itransport_IR_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Helper* helper = _itransport_IR_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR = _tc_IR_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_get() {
  if(itransport::_tc_IR) return itransport::_tc_IR;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR(2);
  m__tc_IR.length(2);

  m__tc_IR[0].name = (const char*)"irmain";
  m__tc_IR[0].type = ::itransport::_tc_IR_Main_get();
  m__tc_IR[1].name = (const char*)"irtype";
  m__tc_IR[1].type = CORBA::_tc_any_get();

  static VISNamedContainerTypeCode s__tc_IR(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR:1.0", "IR",
    &m__tc_IR);

  VISAnyHelperManager::add(&s__tc_IR, _itransport_IR_Helper::factory);

  s_init = 0;
  itransport::_tc_IR = &s__tc_IR;
  return itransport::_tc_IR;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR& _s) {
    _strm << _s.irmain;

    _strm << _s.irtype;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR& _s) {
    _strm >> _s.irmain;

    _strm >> _s.irtype;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR*& _obj) {
  _obj = new itransport::IR();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_var& itransport::IR_var::operator=(itransport::IR* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_var& itransport::IR_var::operator=(const itransport::IR_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR(*_var._ptr) : 
  (itransport::IR*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::IR* itransport::IR_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::IR[_nelems];
  }
  return (::itransport::IR *)NULL;
}

void itransport::IR_Seq::freebuf(::itransport::IR *_data) {
  if (_data)
    delete[] _data;
}

itransport::IR_Seq::IR_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IR_Seq::IR_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                           ::itransport::IR *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IR_Seq::IR_Seq(const itransport::IR_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::IR_Seq::~IR_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IR_Seq& itransport::IR_Seq::operator=(const itransport::IR_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::IR_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::IR *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::IR_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 IR *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::IR *itransport::IR_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::IR*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::IR* itransport::IR_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::IR*)(void*)_contents;
}

::itransport::IR& itransport::IR_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::IR& itransport::IR_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR *_null = 0; return (const ::itransport::IR&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::IR*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IR_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IR_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Seq_ptr& _obj) {
  _obj = new itransport::IR_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IR_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IR_Seq_AliasHelper(const itransport::IR_Seq& _val);
    _itransport_IR_Seq_AliasHelper(itransport::IR_Seq *_val);
    _itransport_IR_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Seq_AliasHelper*)helper;
      return (_itransport_IR_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Seq_AliasHelper(tc);
    };

  private:
    itransport::IR_Seq* _data;
    static const char* _helper_info;
};

_itransport_IR_Seq_AliasHelper::_itransport_IR_Seq_AliasHelper(const itransport::IR_Seq& _val)
  : VISAnyHelper(itransport::_tc_IR_Seq_get()),
    _data(new itransport::IR_Seq(_val)) {}

_itransport_IR_Seq_AliasHelper::_itransport_IR_Seq_AliasHelper(itransport::IR_Seq *_val)
  : VISAnyHelper(itransport::_tc_IR_Seq_get()), _data(_val) {}

_itransport_IR_Seq_AliasHelper::_itransport_IR_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Seq_get()),
    _data(new itransport::IR_Seq()) {}

_itransport_IR_Seq_AliasHelper::~_itransport_IR_Seq_AliasHelper() { delete _data; }

const char* _itransport_IR_Seq_AliasHelper::_helper_info = "itransport::IR_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Seq& _val) {
  _a.replace(new _itransport_IR_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Seq_AliasHelper* helper = _itransport_IR_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::IR& itransport::IR_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IR_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::IR& itransport::IR_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IR_Seq*)_ptr)[_index];
  static const itransport::IR_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Seq = _tc_IR_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Seq_get() {
  if(itransport::_tc_IR_Seq) return itransport::_tc_IR_Seq;

  static VISBoundContentTypeCode m__tc_IR_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, ::itransport::_tc_IR_get());
  VISAnyHelperManager::add(&m__tc_IR_Seq_elem,
                           _itransport_IR_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IR_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/IR_Seq:1.0",
   "IR_Seq", &m__tc_IR_Seq_elem);
  return &s__tc_IR_Seq;
}
class  _itransport_TravelTimeData_Helper : public VISAnyHelper {
  public:
    _itransport_TravelTimeData_Helper(const itransport::TravelTimeData& _val);
    _itransport_TravelTimeData_Helper(itransport::TravelTimeData *_val);
    _itransport_TravelTimeData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_TravelTimeData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_TravelTimeData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::TravelTimeData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_TravelTimeData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_TravelTimeData_Helper*)helper;
      return (_itransport_TravelTimeData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_TravelTimeData_Helper(tc);
    };

  private:
    itransport::TravelTimeData* _data;
    static const char* _helper_info;
};

_itransport_TravelTimeData_Helper::_itransport_TravelTimeData_Helper(const itransport::TravelTimeData& _val)
  : VISAnyHelper(itransport::_tc_TravelTimeData_get()),
    _data(new itransport::TravelTimeData(_val)) {}

_itransport_TravelTimeData_Helper::_itransport_TravelTimeData_Helper(itransport::TravelTimeData *_val)
  : VISAnyHelper(itransport::_tc_TravelTimeData_get()), _data(_val) {}

_itransport_TravelTimeData_Helper::_itransport_TravelTimeData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_TravelTimeData_get()),
    _data(new itransport::TravelTimeData()) {}

_itransport_TravelTimeData_Helper::~_itransport_TravelTimeData_Helper() { delete _data; }

const char* _itransport_TravelTimeData_Helper::_helper_info = "itransport::TravelTimeData";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::TravelTimeData& _val) {
  _a.replace(new _itransport_TravelTimeData_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::TravelTimeData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_TravelTimeData_get()))
    return (::CORBA::Boolean)0;
  _itransport_TravelTimeData_Helper* helper = _itransport_TravelTimeData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::TravelTimeData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_TravelTimeData = _tc_TravelTimeData_get();
}
::CORBA::TypeCode_ptr itransport::_tc_TravelTimeData_get() {
  if(itransport::_tc_TravelTimeData) return itransport::_tc_TravelTimeData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/TravelTimeData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_TravelTimeData(5);
  m__tc_TravelTimeData.length(5);

  m__tc_TravelTimeData[0].name = (const char*)"ODID";
  m__tc_TravelTimeData[0].type = CORBA::_tc_long_get();
  m__tc_TravelTimeData[1].name = (const char*)"travelTime";
  m__tc_TravelTimeData[1].type = CORBA::_tc_octet_get();
  m__tc_TravelTimeData[2].name = (const char*)"confidenceLevel";
  m__tc_TravelTimeData[2].type = CORBA::_tc_octet_get();
  m__tc_TravelTimeData[3].name = (const char*)"measureType";
  m__tc_TravelTimeData[3].type = CORBA::_tc_short_get();
  m__tc_TravelTimeData[4].name = (const char*)"timeStamp";
  m__tc_TravelTimeData[4].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_TravelTimeData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/TravelTimeData:1.0", "TravelTimeData",
    &m__tc_TravelTimeData);

  VISAnyHelperManager::add(&s__tc_TravelTimeData, _itransport_TravelTimeData_Helper::factory);

  s_init = 0;
  itransport::_tc_TravelTimeData = &s__tc_TravelTimeData;
  return itransport::_tc_TravelTimeData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::TravelTimeData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::TravelTimeData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeData& _s) {
    _strm << _s.ODID;

    _strm << _s.travelTime;

    _strm << _s.confidenceLevel;

    _strm << _s.measureType;

    _strm << _s.timeStamp;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeData& _s) {
    _strm >> _s.ODID;

    _strm >> _s.travelTime;

    _strm >> _s.confidenceLevel;

    _strm >> _s.measureType;

    _strm >> _s.timeStamp;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeData*& _obj) {
  _obj = new itransport::TravelTimeData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::TravelTimeData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::TravelTimeData_var& itransport::TravelTimeData_var::operator=(itransport::TravelTimeData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::TravelTimeData_var& itransport::TravelTimeData_var::operator=(const itransport::TravelTimeData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::TravelTimeData(*_var._ptr) : 
  (itransport::TravelTimeData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::TravelTimeDataSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::TravelTimeDataSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::TravelTimeData* itransport::TravelTimeDataSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::TravelTimeData[_nelems];
  }
  return (::itransport::TravelTimeData *)NULL;
}

void itransport::TravelTimeDataSeq::freebuf(::itransport::TravelTimeData *_data) {
  if (_data)
    delete[] _data;
}

itransport::TravelTimeDataSeq::TravelTimeDataSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::TravelTimeDataSeq::TravelTimeDataSeq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::TravelTimeData *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::TravelTimeDataSeq::TravelTimeDataSeq(const itransport::TravelTimeDataSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::TravelTimeDataSeq::~TravelTimeDataSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::TravelTimeDataSeq& itransport::TravelTimeDataSeq::operator=(const itransport::TravelTimeDataSeq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::TravelTimeDataSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::TravelTimeData *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::TravelTimeDataSeq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            TravelTimeData *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::TravelTimeData *itransport::TravelTimeDataSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::TravelTimeData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::TravelTimeData* itransport::TravelTimeDataSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::TravelTimeData*)(void*)_contents;
}

::itransport::TravelTimeData& itransport::TravelTimeDataSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::TravelTimeData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::TravelTimeData& itransport::TravelTimeDataSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::TravelTimeData *_null = 0; return (const ::itransport::TravelTimeData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::TravelTimeData*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeDataSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeDataSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::TravelTimeDataSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::TravelTimeDataSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeDataSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeDataSeq_ptr& _obj) {
  _obj = new itransport::TravelTimeDataSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_TravelTimeDataSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_TravelTimeDataSeq_AliasHelper(const itransport::TravelTimeDataSeq& _val);
    _itransport_TravelTimeDataSeq_AliasHelper(itransport::TravelTimeDataSeq *_val);
    _itransport_TravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_TravelTimeDataSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_TravelTimeDataSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::TravelTimeDataSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_TravelTimeDataSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_TravelTimeDataSeq_AliasHelper*)helper;
      return (_itransport_TravelTimeDataSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_TravelTimeDataSeq_AliasHelper(tc);
    };

  private:
    itransport::TravelTimeDataSeq* _data;
    static const char* _helper_info;
};

_itransport_TravelTimeDataSeq_AliasHelper::_itransport_TravelTimeDataSeq_AliasHelper(const itransport::TravelTimeDataSeq& _val)
  : VISAnyHelper(itransport::_tc_TravelTimeDataSeq_get()),
    _data(new itransport::TravelTimeDataSeq(_val)) {}

_itransport_TravelTimeDataSeq_AliasHelper::_itransport_TravelTimeDataSeq_AliasHelper(itransport::TravelTimeDataSeq *_val)
  : VISAnyHelper(itransport::_tc_TravelTimeDataSeq_get()), _data(_val) {}

_itransport_TravelTimeDataSeq_AliasHelper::_itransport_TravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_TravelTimeDataSeq_get()),
    _data(new itransport::TravelTimeDataSeq()) {}

_itransport_TravelTimeDataSeq_AliasHelper::~_itransport_TravelTimeDataSeq_AliasHelper() { delete _data; }

const char* _itransport_TravelTimeDataSeq_AliasHelper::_helper_info = "itransport::TravelTimeDataSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::TravelTimeDataSeq& _val) {
  _a.replace(new _itransport_TravelTimeDataSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::TravelTimeDataSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_TravelTimeDataSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_TravelTimeDataSeq_AliasHelper* helper = _itransport_TravelTimeDataSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::TravelTimeDataSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::TravelTimeData& itransport::TravelTimeDataSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::TravelTimeDataSeq _tmp;
  return _tmp[_index];
}

const ::itransport::TravelTimeData& itransport::TravelTimeDataSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::TravelTimeDataSeq*)_ptr)[_index];
  static const itransport::TravelTimeDataSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::TravelTimeDataSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_TravelTimeDataSeq = _tc_TravelTimeDataSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_TravelTimeDataSeq_get() {
  if(itransport::_tc_TravelTimeDataSeq) return itransport::_tc_TravelTimeDataSeq;

  static VISBoundContentTypeCode m__tc_TravelTimeDataSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_TravelTimeData_get());
  VISAnyHelperManager::add(&m__tc_TravelTimeDataSeq_elem,
                           _itransport_TravelTimeDataSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_TravelTimeDataSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/TravelTimeDataSeq:1.0", "TravelTimeDataSeq",
   &m__tc_TravelTimeDataSeq_elem);
  return &s__tc_TravelTimeDataSeq;
}
class  _itransport_KpeTravelTimeData_Helper : public VISAnyHelper {
  public:
    _itransport_KpeTravelTimeData_Helper(const itransport::KpeTravelTimeData& _val);
    _itransport_KpeTravelTimeData_Helper(itransport::KpeTravelTimeData *_val);
    _itransport_KpeTravelTimeData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KpeTravelTimeData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_KpeTravelTimeData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KpeTravelTimeData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KpeTravelTimeData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KpeTravelTimeData_Helper*)helper;
      return (_itransport_KpeTravelTimeData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KpeTravelTimeData_Helper(tc);
    };

  private:
    itransport::KpeTravelTimeData* _data;
    static const char* _helper_info;
};

_itransport_KpeTravelTimeData_Helper::_itransport_KpeTravelTimeData_Helper(const itransport::KpeTravelTimeData& _val)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeData_get()),
    _data(new itransport::KpeTravelTimeData(_val)) {}

_itransport_KpeTravelTimeData_Helper::_itransport_KpeTravelTimeData_Helper(itransport::KpeTravelTimeData *_val)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeData_get()), _data(_val) {}

_itransport_KpeTravelTimeData_Helper::_itransport_KpeTravelTimeData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeData_get()),
    _data(new itransport::KpeTravelTimeData()) {}

_itransport_KpeTravelTimeData_Helper::~_itransport_KpeTravelTimeData_Helper() { delete _data; }

const char* _itransport_KpeTravelTimeData_Helper::_helper_info = "itransport::KpeTravelTimeData";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KpeTravelTimeData& _val) {
  _a.replace(new _itransport_KpeTravelTimeData_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KpeTravelTimeData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KpeTravelTimeData_get()))
    return (::CORBA::Boolean)0;
  _itransport_KpeTravelTimeData_Helper* helper = _itransport_KpeTravelTimeData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KpeTravelTimeData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KpeTravelTimeData = _tc_KpeTravelTimeData_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KpeTravelTimeData_get() {
  if(itransport::_tc_KpeTravelTimeData) return itransport::_tc_KpeTravelTimeData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/KpeTravelTimeData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_KpeTravelTimeData(3);
  m__tc_KpeTravelTimeData.length(3);

  m__tc_KpeTravelTimeData[0].name = (const char*)"origin";
  m__tc_KpeTravelTimeData[0].type = CORBA::_tc_string_get();
  m__tc_KpeTravelTimeData[1].name = (const char*)"destination";
  m__tc_KpeTravelTimeData[1].type = CORBA::_tc_string_get();
  m__tc_KpeTravelTimeData[2].name = (const char*)"travelTime";
  m__tc_KpeTravelTimeData[2].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_KpeTravelTimeData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/KpeTravelTimeData:1.0", "KpeTravelTimeData",
    &m__tc_KpeTravelTimeData);

  VISAnyHelperManager::add(&s__tc_KpeTravelTimeData, _itransport_KpeTravelTimeData_Helper::factory);

  s_init = 0;
  itransport::_tc_KpeTravelTimeData = &s__tc_KpeTravelTimeData;
  return itransport::_tc_KpeTravelTimeData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::KpeTravelTimeData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KpeTravelTimeData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeData& _s) {
    _strm << _s.origin;

    _strm << _s.destination;

    _strm << _s.travelTime;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeData& _s) {
    _strm >> _s.origin;

    _strm >> _s.destination;

    _strm >> _s.travelTime;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeData*& _obj) {
  _obj = new itransport::KpeTravelTimeData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KpeTravelTimeData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::KpeTravelTimeData_var& itransport::KpeTravelTimeData_var::operator=(itransport::KpeTravelTimeData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::KpeTravelTimeData_var& itransport::KpeTravelTimeData_var::operator=(const itransport::KpeTravelTimeData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::KpeTravelTimeData(*_var._ptr) : 
  (itransport::KpeTravelTimeData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::KpeTravelTimeDataSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KpeTravelTimeDataSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::KpeTravelTimeData* itransport::KpeTravelTimeDataSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::KpeTravelTimeData[_nelems];
  }
  return (::itransport::KpeTravelTimeData *)NULL;
}

void itransport::KpeTravelTimeDataSeq::freebuf(::itransport::KpeTravelTimeData *_data) {
  if (_data)
    delete[] _data;
}

itransport::KpeTravelTimeDataSeq::KpeTravelTimeDataSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::KpeTravelTimeDataSeq::KpeTravelTimeDataSeq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::KpeTravelTimeData *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::KpeTravelTimeDataSeq::KpeTravelTimeDataSeq(const itransport::KpeTravelTimeDataSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::KpeTravelTimeDataSeq::~KpeTravelTimeDataSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::KpeTravelTimeDataSeq& itransport::KpeTravelTimeDataSeq::operator=(const itransport::KpeTravelTimeDataSeq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::KpeTravelTimeDataSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::KpeTravelTimeData *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::KpeTravelTimeDataSeq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               KpeTravelTimeData *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::KpeTravelTimeData *itransport::KpeTravelTimeDataSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::KpeTravelTimeData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::KpeTravelTimeData* itransport::KpeTravelTimeDataSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::KpeTravelTimeData*)(void*)_contents;
}

::itransport::KpeTravelTimeData& itransport::KpeTravelTimeDataSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KpeTravelTimeData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::KpeTravelTimeData& itransport::KpeTravelTimeDataSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KpeTravelTimeData *_null = 0; return (const ::itransport::KpeTravelTimeData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::KpeTravelTimeData*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeDataSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeDataSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::KpeTravelTimeDataSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::KpeTravelTimeDataSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeDataSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeDataSeq_ptr& _obj) {
  _obj = new itransport::KpeTravelTimeDataSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_KpeTravelTimeDataSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_KpeTravelTimeDataSeq_AliasHelper(const itransport::KpeTravelTimeDataSeq& _val);
    _itransport_KpeTravelTimeDataSeq_AliasHelper(itransport::KpeTravelTimeDataSeq *_val);
    _itransport_KpeTravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KpeTravelTimeDataSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_KpeTravelTimeDataSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KpeTravelTimeDataSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KpeTravelTimeDataSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KpeTravelTimeDataSeq_AliasHelper*)helper;
      return (_itransport_KpeTravelTimeDataSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KpeTravelTimeDataSeq_AliasHelper(tc);
    };

  private:
    itransport::KpeTravelTimeDataSeq* _data;
    static const char* _helper_info;
};

_itransport_KpeTravelTimeDataSeq_AliasHelper::_itransport_KpeTravelTimeDataSeq_AliasHelper(const itransport::KpeTravelTimeDataSeq& _val)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeDataSeq_get()),
    _data(new itransport::KpeTravelTimeDataSeq(_val)) {}

_itransport_KpeTravelTimeDataSeq_AliasHelper::_itransport_KpeTravelTimeDataSeq_AliasHelper(itransport::KpeTravelTimeDataSeq *_val)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeDataSeq_get()), _data(_val) {}

_itransport_KpeTravelTimeDataSeq_AliasHelper::_itransport_KpeTravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KpeTravelTimeDataSeq_get()),
    _data(new itransport::KpeTravelTimeDataSeq()) {}

_itransport_KpeTravelTimeDataSeq_AliasHelper::~_itransport_KpeTravelTimeDataSeq_AliasHelper() { delete _data; }

const char* _itransport_KpeTravelTimeDataSeq_AliasHelper::_helper_info = "itransport::KpeTravelTimeDataSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KpeTravelTimeDataSeq& _val) {
  _a.replace(new _itransport_KpeTravelTimeDataSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KpeTravelTimeDataSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KpeTravelTimeDataSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_KpeTravelTimeDataSeq_AliasHelper* helper = _itransport_KpeTravelTimeDataSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KpeTravelTimeDataSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::KpeTravelTimeData& itransport::KpeTravelTimeDataSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::KpeTravelTimeDataSeq _tmp;
  return _tmp[_index];
}

const ::itransport::KpeTravelTimeData& itransport::KpeTravelTimeDataSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::KpeTravelTimeDataSeq*)_ptr)[_index];
  static const itransport::KpeTravelTimeDataSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KpeTravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KpeTravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KpeTravelTimeDataSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KpeTravelTimeDataSeq = _tc_KpeTravelTimeDataSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KpeTravelTimeDataSeq_get() {
  if(itransport::_tc_KpeTravelTimeDataSeq) return itransport::_tc_KpeTravelTimeDataSeq;

  static VISBoundContentTypeCode m__tc_KpeTravelTimeDataSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_KpeTravelTimeData_get());
  VISAnyHelperManager::add(&m__tc_KpeTravelTimeDataSeq_elem,
                           _itransport_KpeTravelTimeDataSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_KpeTravelTimeDataSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/KpeTravelTimeDataSeq:1.0", "KpeTravelTimeDataSeq",
   &m__tc_KpeTravelTimeDataSeq_elem);
  return &s__tc_KpeTravelTimeDataSeq;
}
class  _itransport_EMAS_VMS_Page_Helper : public VISAnyHelper {
  public:
    _itransport_EMAS_VMS_Page_Helper(const itransport::EMAS_VMS_Page& _val);
    _itransport_EMAS_VMS_Page_Helper(itransport::EMAS_VMS_Page *_val);
    _itransport_EMAS_VMS_Page_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMAS_VMS_Page_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_EMAS_VMS_Page_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMAS_VMS_Page); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMAS_VMS_Page_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMAS_VMS_Page_Helper*)helper;
      return (_itransport_EMAS_VMS_Page_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMAS_VMS_Page_Helper(tc);
    };

  private:
    itransport::EMAS_VMS_Page* _data;
    static const char* _helper_info;
};

_itransport_EMAS_VMS_Page_Helper::_itransport_EMAS_VMS_Page_Helper(const itransport::EMAS_VMS_Page& _val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_get()),
    _data(new itransport::EMAS_VMS_Page(_val)) {}

_itransport_EMAS_VMS_Page_Helper::_itransport_EMAS_VMS_Page_Helper(itransport::EMAS_VMS_Page *_val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_get()), _data(_val) {}

_itransport_EMAS_VMS_Page_Helper::_itransport_EMAS_VMS_Page_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_get()),
    _data(new itransport::EMAS_VMS_Page()) {}

_itransport_EMAS_VMS_Page_Helper::~_itransport_EMAS_VMS_Page_Helper() { delete _data; }

const char* _itransport_EMAS_VMS_Page_Helper::_helper_info = "itransport::EMAS_VMS_Page";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMAS_VMS_Page& _val) {
  _a.replace(new _itransport_EMAS_VMS_Page_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMAS_VMS_Page& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMAS_VMS_Page_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMAS_VMS_Page_Helper* helper = _itransport_EMAS_VMS_Page_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMAS_VMS_Page*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMAS_VMS_Page = _tc_EMAS_VMS_Page_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMAS_VMS_Page_get() {
  if(itransport::_tc_EMAS_VMS_Page) return itransport::_tc_EMAS_VMS_Page;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/EMAS_VMS_Page:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EMAS_VMS_Page(20);
  m__tc_EMAS_VMS_Page.length(20);

  m__tc_EMAS_VMS_Page[0].name = (const char*)"pageMode";
  m__tc_EMAS_VMS_Page[0].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[1].name = (const char*)"templateId";
  m__tc_EMAS_VMS_Page[1].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[2].name = (const char*)"toggleTime";
  m__tc_EMAS_VMS_Page[2].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[3].name = (const char*)"Line1";
  m__tc_EMAS_VMS_Page[3].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[4].name = (const char*)"Line2";
  m__tc_EMAS_VMS_Page[4].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[5].name = (const char*)"Line3";
  m__tc_EMAS_VMS_Page[5].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[6].name = (const char*)"Line4";
  m__tc_EMAS_VMS_Page[6].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[7].name = (const char*)"Line5";
  m__tc_EMAS_VMS_Page[7].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[8].name = (const char*)"Line6";
  m__tc_EMAS_VMS_Page[8].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[9].name = (const char*)"LineColor1";
  m__tc_EMAS_VMS_Page[9].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[10].name = (const char*)"LineColor2";
  m__tc_EMAS_VMS_Page[10].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[11].name = (const char*)"LineColor3";
  m__tc_EMAS_VMS_Page[11].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[12].name = (const char*)"LineColor4";
  m__tc_EMAS_VMS_Page[12].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[13].name = (const char*)"LineColor5";
  m__tc_EMAS_VMS_Page[13].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[14].name = (const char*)"LineColor6";
  m__tc_EMAS_VMS_Page[14].type = CORBA::_tc_string_get();
  m__tc_EMAS_VMS_Page[15].name = (const char*)"PicCode1";
  m__tc_EMAS_VMS_Page[15].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[16].name = (const char*)"PicCode2";
  m__tc_EMAS_VMS_Page[16].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[17].name = (const char*)"PicCode3";
  m__tc_EMAS_VMS_Page[17].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[18].name = (const char*)"PicCode4";
  m__tc_EMAS_VMS_Page[18].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Page[19].name = (const char*)"PicCode5";
  m__tc_EMAS_VMS_Page[19].type = CORBA::_tc_short_get();

  static VISNamedContainerTypeCode s__tc_EMAS_VMS_Page(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/EMAS_VMS_Page:1.0", "EMAS_VMS_Page",
    &m__tc_EMAS_VMS_Page);

  VISAnyHelperManager::add(&s__tc_EMAS_VMS_Page, _itransport_EMAS_VMS_Page_Helper::factory);

  s_init = 0;
  itransport::_tc_EMAS_VMS_Page = &s__tc_EMAS_VMS_Page;
  return itransport::_tc_EMAS_VMS_Page;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::EMAS_VMS_Page::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMAS_VMS_Page::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page& _s) {
    _strm << _s.pageMode;

    _strm << _s.templateId;

    _strm << _s.toggleTime;

    _strm << _s.Line1;

    _strm << _s.Line2;

    _strm << _s.Line3;

    _strm << _s.Line4;

    _strm << _s.Line5;

    _strm << _s.Line6;

    _strm << _s.LineColor1;

    _strm << _s.LineColor2;

    _strm << _s.LineColor3;

    _strm << _s.LineColor4;

    _strm << _s.LineColor5;

    _strm << _s.LineColor6;

    _strm << _s.PicCode1;

    _strm << _s.PicCode2;

    _strm << _s.PicCode3;

    _strm << _s.PicCode4;

    _strm << _s.PicCode5;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page& _s) {
    _strm >> _s.pageMode;

    _strm >> _s.templateId;

    _strm >> _s.toggleTime;

    _strm >> _s.Line1;

    _strm >> _s.Line2;

    _strm >> _s.Line3;

    _strm >> _s.Line4;

    _strm >> _s.Line5;

    _strm >> _s.Line6;

    _strm >> _s.LineColor1;

    _strm >> _s.LineColor2;

    _strm >> _s.LineColor3;

    _strm >> _s.LineColor4;

    _strm >> _s.LineColor5;

    _strm >> _s.LineColor6;

    _strm >> _s.PicCode1;

    _strm >> _s.PicCode2;

    _strm >> _s.PicCode3;

    _strm >> _s.PicCode4;

    _strm >> _s.PicCode5;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page*& _obj) {
  _obj = new itransport::EMAS_VMS_Page();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMAS_VMS_Page;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::EMAS_VMS_Page_var& itransport::EMAS_VMS_Page_var::operator=(itransport::EMAS_VMS_Page* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::EMAS_VMS_Page_var& itransport::EMAS_VMS_Page_var::operator=(const itransport::EMAS_VMS_Page_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::EMAS_VMS_Page(*_var._ptr) : 
  (itransport::EMAS_VMS_Page*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::EMAS_VMS_Page_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMAS_VMS_Page_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::EMAS_VMS_Page* itransport::EMAS_VMS_Page_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::EMAS_VMS_Page[_nelems];
  }
  return (::itransport::EMAS_VMS_Page *)NULL;
}

void itransport::EMAS_VMS_Page_Seq::freebuf(::itransport::EMAS_VMS_Page *_data) {
  if (_data)
    delete[] _data;
}

itransport::EMAS_VMS_Page_Seq::EMAS_VMS_Page_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::EMAS_VMS_Page_Seq::EMAS_VMS_Page_Seq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::EMAS_VMS_Page *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::EMAS_VMS_Page_Seq::EMAS_VMS_Page_Seq(const itransport::EMAS_VMS_Page_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::EMAS_VMS_Page_Seq::~EMAS_VMS_Page_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::EMAS_VMS_Page_Seq& itransport::EMAS_VMS_Page_Seq::operator=(const itransport::EMAS_VMS_Page_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::EMAS_VMS_Page_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::EMAS_VMS_Page *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::EMAS_VMS_Page_Seq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            EMAS_VMS_Page *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::EMAS_VMS_Page *itransport::EMAS_VMS_Page_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::EMAS_VMS_Page*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::EMAS_VMS_Page* itransport::EMAS_VMS_Page_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::EMAS_VMS_Page*)(void*)_contents;
}

::itransport::EMAS_VMS_Page& itransport::EMAS_VMS_Page_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMAS_VMS_Page *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::EMAS_VMS_Page& itransport::EMAS_VMS_Page_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMAS_VMS_Page *_null = 0; return (const ::itransport::EMAS_VMS_Page&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::EMAS_VMS_Page*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::EMAS_VMS_Page_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::EMAS_VMS_Page_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page_Seq_ptr& _obj) {
  _obj = new itransport::EMAS_VMS_Page_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_EMAS_VMS_Page_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_EMAS_VMS_Page_Seq_AliasHelper(const itransport::EMAS_VMS_Page_Seq& _val);
    _itransport_EMAS_VMS_Page_Seq_AliasHelper(itransport::EMAS_VMS_Page_Seq *_val);
    _itransport_EMAS_VMS_Page_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMAS_VMS_Page_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_EMAS_VMS_Page_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMAS_VMS_Page_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMAS_VMS_Page_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMAS_VMS_Page_Seq_AliasHelper*)helper;
      return (_itransport_EMAS_VMS_Page_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMAS_VMS_Page_Seq_AliasHelper(tc);
    };

  private:
    itransport::EMAS_VMS_Page_Seq* _data;
    static const char* _helper_info;
};

_itransport_EMAS_VMS_Page_Seq_AliasHelper::_itransport_EMAS_VMS_Page_Seq_AliasHelper(const itransport::EMAS_VMS_Page_Seq& _val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_Seq_get()),
    _data(new itransport::EMAS_VMS_Page_Seq(_val)) {}

_itransport_EMAS_VMS_Page_Seq_AliasHelper::_itransport_EMAS_VMS_Page_Seq_AliasHelper(itransport::EMAS_VMS_Page_Seq *_val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_Seq_get()), _data(_val) {}

_itransport_EMAS_VMS_Page_Seq_AliasHelper::_itransport_EMAS_VMS_Page_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Page_Seq_get()),
    _data(new itransport::EMAS_VMS_Page_Seq()) {}

_itransport_EMAS_VMS_Page_Seq_AliasHelper::~_itransport_EMAS_VMS_Page_Seq_AliasHelper() { delete _data; }

const char* _itransport_EMAS_VMS_Page_Seq_AliasHelper::_helper_info = "itransport::EMAS_VMS_Page_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMAS_VMS_Page_Seq& _val) {
  _a.replace(new _itransport_EMAS_VMS_Page_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMAS_VMS_Page_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMAS_VMS_Page_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMAS_VMS_Page_Seq_AliasHelper* helper = _itransport_EMAS_VMS_Page_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMAS_VMS_Page_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::EMAS_VMS_Page& itransport::EMAS_VMS_Page_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::EMAS_VMS_Page_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::EMAS_VMS_Page& itransport::EMAS_VMS_Page_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::EMAS_VMS_Page_Seq*)_ptr)[_index];
  static const itransport::EMAS_VMS_Page_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Page_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Page_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMAS_VMS_Page_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMAS_VMS_Page_Seq = _tc_EMAS_VMS_Page_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMAS_VMS_Page_Seq_get() {
  if(itransport::_tc_EMAS_VMS_Page_Seq) return itransport::_tc_EMAS_VMS_Page_Seq;

  static VISBoundContentTypeCode m__tc_EMAS_VMS_Page_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_EMAS_VMS_Page_get());
  VISAnyHelperManager::add(&m__tc_EMAS_VMS_Page_Seq_elem,
                           _itransport_EMAS_VMS_Page_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EMAS_VMS_Page_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/EMAS_VMS_Page_Seq:1.0", "EMAS_VMS_Page_Seq",
   &m__tc_EMAS_VMS_Page_Seq_elem);
  return &s__tc_EMAS_VMS_Page_Seq;
}
class  _itransport_EMAS_VMS_Msg_Helper : public VISAnyHelper {
  public:
    _itransport_EMAS_VMS_Msg_Helper(const itransport::EMAS_VMS_Msg& _val);
    _itransport_EMAS_VMS_Msg_Helper(itransport::EMAS_VMS_Msg *_val);
    _itransport_EMAS_VMS_Msg_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMAS_VMS_Msg_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_EMAS_VMS_Msg_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMAS_VMS_Msg); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMAS_VMS_Msg_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMAS_VMS_Msg_Helper*)helper;
      return (_itransport_EMAS_VMS_Msg_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMAS_VMS_Msg_Helper(tc);
    };

  private:
    itransport::EMAS_VMS_Msg* _data;
    static const char* _helper_info;
};

_itransport_EMAS_VMS_Msg_Helper::_itransport_EMAS_VMS_Msg_Helper(const itransport::EMAS_VMS_Msg& _val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_get()),
    _data(new itransport::EMAS_VMS_Msg(_val)) {}

_itransport_EMAS_VMS_Msg_Helper::_itransport_EMAS_VMS_Msg_Helper(itransport::EMAS_VMS_Msg *_val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_get()), _data(_val) {}

_itransport_EMAS_VMS_Msg_Helper::_itransport_EMAS_VMS_Msg_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_get()),
    _data(new itransport::EMAS_VMS_Msg()) {}

_itransport_EMAS_VMS_Msg_Helper::~_itransport_EMAS_VMS_Msg_Helper() { delete _data; }

const char* _itransport_EMAS_VMS_Msg_Helper::_helper_info = "itransport::EMAS_VMS_Msg";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMAS_VMS_Msg& _val) {
  _a.replace(new _itransport_EMAS_VMS_Msg_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMAS_VMS_Msg& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMAS_VMS_Msg_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMAS_VMS_Msg_Helper* helper = _itransport_EMAS_VMS_Msg_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMAS_VMS_Msg*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMAS_VMS_Msg = _tc_EMAS_VMS_Msg_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMAS_VMS_Msg_get() {
  if(itransport::_tc_EMAS_VMS_Msg) return itransport::_tc_EMAS_VMS_Msg;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/EMAS_VMS_Msg:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EMAS_VMS_Msg(4);
  m__tc_EMAS_VMS_Msg.length(4);

  m__tc_EMAS_VMS_Msg[0].name = (const char*)"displayMode";
  m__tc_EMAS_VMS_Msg[0].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Msg[1].name = (const char*)"toggleMode";
  m__tc_EMAS_VMS_Msg[1].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Msg[2].name = (const char*)"msgPriority";
  m__tc_EMAS_VMS_Msg[2].type = CORBA::_tc_short_get();
  m__tc_EMAS_VMS_Msg[3].name = (const char*)"pages";
  m__tc_EMAS_VMS_Msg[3].type = ::itransport::_tc_EMAS_VMS_Page_Seq_get();

  static VISNamedContainerTypeCode s__tc_EMAS_VMS_Msg(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/EMAS_VMS_Msg:1.0", "EMAS_VMS_Msg",
    &m__tc_EMAS_VMS_Msg);

  VISAnyHelperManager::add(&s__tc_EMAS_VMS_Msg, _itransport_EMAS_VMS_Msg_Helper::factory);

  s_init = 0;
  itransport::_tc_EMAS_VMS_Msg = &s__tc_EMAS_VMS_Msg;
  return itransport::_tc_EMAS_VMS_Msg;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::EMAS_VMS_Msg::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMAS_VMS_Msg::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg& _s) {
    _strm << _s.displayMode;

    _strm << _s.toggleMode;

    _strm << _s.msgPriority;

    _strm << _s.pages;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg& _s) {
    _strm >> _s.displayMode;

    _strm >> _s.toggleMode;

    _strm >> _s.msgPriority;

    _strm >> _s.pages;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg*& _obj) {
  _obj = new itransport::EMAS_VMS_Msg();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMAS_VMS_Msg;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::EMAS_VMS_Msg_var& itransport::EMAS_VMS_Msg_var::operator=(itransport::EMAS_VMS_Msg* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::EMAS_VMS_Msg_var& itransport::EMAS_VMS_Msg_var::operator=(const itransport::EMAS_VMS_Msg_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::EMAS_VMS_Msg(*_var._ptr) : 
  (itransport::EMAS_VMS_Msg*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::EMAS_VMS_Msg_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMAS_VMS_Msg_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::EMAS_VMS_Msg* itransport::EMAS_VMS_Msg_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::EMAS_VMS_Msg[_nelems];
  }
  return (::itransport::EMAS_VMS_Msg *)NULL;
}

void itransport::EMAS_VMS_Msg_Seq::freebuf(::itransport::EMAS_VMS_Msg *_data) {
  if (_data)
    delete[] _data;
}

itransport::EMAS_VMS_Msg_Seq::EMAS_VMS_Msg_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::EMAS_VMS_Msg_Seq::EMAS_VMS_Msg_Seq(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::EMAS_VMS_Msg *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::EMAS_VMS_Msg_Seq::EMAS_VMS_Msg_Seq(const itransport::EMAS_VMS_Msg_Seq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::EMAS_VMS_Msg_Seq::~EMAS_VMS_Msg_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::EMAS_VMS_Msg_Seq& itransport::EMAS_VMS_Msg_Seq::operator=(const itransport::EMAS_VMS_Msg_Seq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::EMAS_VMS_Msg_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::EMAS_VMS_Msg *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::EMAS_VMS_Msg_Seq::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           EMAS_VMS_Msg *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::EMAS_VMS_Msg *itransport::EMAS_VMS_Msg_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::EMAS_VMS_Msg*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::EMAS_VMS_Msg* itransport::EMAS_VMS_Msg_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::EMAS_VMS_Msg*)(void*)_contents;
}

::itransport::EMAS_VMS_Msg& itransport::EMAS_VMS_Msg_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMAS_VMS_Msg *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::EMAS_VMS_Msg& itransport::EMAS_VMS_Msg_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMAS_VMS_Msg *_null = 0; return (const ::itransport::EMAS_VMS_Msg&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::EMAS_VMS_Msg*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::EMAS_VMS_Msg_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::EMAS_VMS_Msg_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg_Seq_ptr& _obj) {
  _obj = new itransport::EMAS_VMS_Msg_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_EMAS_VMS_Msg_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_EMAS_VMS_Msg_Seq_AliasHelper(const itransport::EMAS_VMS_Msg_Seq& _val);
    _itransport_EMAS_VMS_Msg_Seq_AliasHelper(itransport::EMAS_VMS_Msg_Seq *_val);
    _itransport_EMAS_VMS_Msg_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMAS_VMS_Msg_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_EMAS_VMS_Msg_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMAS_VMS_Msg_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMAS_VMS_Msg_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMAS_VMS_Msg_Seq_AliasHelper*)helper;
      return (_itransport_EMAS_VMS_Msg_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMAS_VMS_Msg_Seq_AliasHelper(tc);
    };

  private:
    itransport::EMAS_VMS_Msg_Seq* _data;
    static const char* _helper_info;
};

_itransport_EMAS_VMS_Msg_Seq_AliasHelper::_itransport_EMAS_VMS_Msg_Seq_AliasHelper(const itransport::EMAS_VMS_Msg_Seq& _val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_Seq_get()),
    _data(new itransport::EMAS_VMS_Msg_Seq(_val)) {}

_itransport_EMAS_VMS_Msg_Seq_AliasHelper::_itransport_EMAS_VMS_Msg_Seq_AliasHelper(itransport::EMAS_VMS_Msg_Seq *_val)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_Seq_get()), _data(_val) {}

_itransport_EMAS_VMS_Msg_Seq_AliasHelper::_itransport_EMAS_VMS_Msg_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMAS_VMS_Msg_Seq_get()),
    _data(new itransport::EMAS_VMS_Msg_Seq()) {}

_itransport_EMAS_VMS_Msg_Seq_AliasHelper::~_itransport_EMAS_VMS_Msg_Seq_AliasHelper() { delete _data; }

const char* _itransport_EMAS_VMS_Msg_Seq_AliasHelper::_helper_info = "itransport::EMAS_VMS_Msg_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMAS_VMS_Msg_Seq& _val) {
  _a.replace(new _itransport_EMAS_VMS_Msg_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMAS_VMS_Msg_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMAS_VMS_Msg_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMAS_VMS_Msg_Seq_AliasHelper* helper = _itransport_EMAS_VMS_Msg_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMAS_VMS_Msg_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::EMAS_VMS_Msg& itransport::EMAS_VMS_Msg_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::EMAS_VMS_Msg_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::EMAS_VMS_Msg& itransport::EMAS_VMS_Msg_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::EMAS_VMS_Msg_Seq*)_ptr)[_index];
  static const itransport::EMAS_VMS_Msg_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMAS_VMS_Msg_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMAS_VMS_Msg_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMAS_VMS_Msg_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMAS_VMS_Msg_Seq = _tc_EMAS_VMS_Msg_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMAS_VMS_Msg_Seq_get() {
  if(itransport::_tc_EMAS_VMS_Msg_Seq) return itransport::_tc_EMAS_VMS_Msg_Seq;

  static VISBoundContentTypeCode m__tc_EMAS_VMS_Msg_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_EMAS_VMS_Msg_get());
  VISAnyHelperManager::add(&m__tc_EMAS_VMS_Msg_Seq_elem,
                           _itransport_EMAS_VMS_Msg_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EMAS_VMS_Msg_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/EMAS_VMS_Msg_Seq:1.0", "EMAS_VMS_Msg_Seq",
   &m__tc_EMAS_VMS_Msg_Seq_elem);
  return &s__tc_EMAS_VMS_Msg_Seq;
}
class  _itransport_RemoteControl_Helper : public VISAnyHelper {
  public:
    _itransport_RemoteControl_Helper(const itransport::RemoteControl& _val);
    _itransport_RemoteControl_Helper(itransport::RemoteControl *_val);
    _itransport_RemoteControl_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RemoteControl_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_RemoteControl_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RemoteControl); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RemoteControl_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RemoteControl_Helper*)helper;
      return (_itransport_RemoteControl_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RemoteControl_Helper(tc);
    };

  private:
    itransport::RemoteControl* _data;
    static const char* _helper_info;
};

_itransport_RemoteControl_Helper::_itransport_RemoteControl_Helper(const itransport::RemoteControl& _val)
  : VISAnyHelper(itransport::_tc_RemoteControl_get()),
    _data(new itransport::RemoteControl(_val)) {}

_itransport_RemoteControl_Helper::_itransport_RemoteControl_Helper(itransport::RemoteControl *_val)
  : VISAnyHelper(itransport::_tc_RemoteControl_get()), _data(_val) {}

_itransport_RemoteControl_Helper::_itransport_RemoteControl_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RemoteControl_get()),
    _data(new itransport::RemoteControl()) {}

_itransport_RemoteControl_Helper::~_itransport_RemoteControl_Helper() { delete _data; }

const char* _itransport_RemoteControl_Helper::_helper_info = "itransport::RemoteControl";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RemoteControl& _val) {
  _a.replace(new _itransport_RemoteControl_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RemoteControl& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RemoteControl_get()))
    return (::CORBA::Boolean)0;
  _itransport_RemoteControl_Helper* helper = _itransport_RemoteControl_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RemoteControl*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RemoteControl = _tc_RemoteControl_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RemoteControl_get() {
  if(itransport::_tc_RemoteControl) return itransport::_tc_RemoteControl;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/RemoteControl:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_RemoteControl(3);
  m__tc_RemoteControl.length(3);

  m__tc_RemoteControl[0].name = (const char*)"equipID";
  m__tc_RemoteControl[0].type = CORBA::_tc_string_get();
  m__tc_RemoteControl[1].name = (const char*)"cmdCode";
  m__tc_RemoteControl[1].type = CORBA::_tc_string_get();
  m__tc_RemoteControl[2].name = (const char*)"cmdvalue";
  m__tc_RemoteControl[2].type = ::itransport::_tc_EMAS_VMS_Msg_get();

  static VISNamedContainerTypeCode s__tc_RemoteControl(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/RemoteControl:1.0", "RemoteControl",
    &m__tc_RemoteControl);

  VISAnyHelperManager::add(&s__tc_RemoteControl, _itransport_RemoteControl_Helper::factory);

  s_init = 0;
  itransport::_tc_RemoteControl = &s__tc_RemoteControl;
  return itransport::_tc_RemoteControl;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::RemoteControl::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RemoteControl::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControl& _s) {
    _strm << _s.equipID;

    _strm << _s.cmdCode;

    _strm << _s.cmdvalue;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControl& _s) {
    _strm >> _s.equipID;

    _strm >> _s.cmdCode;

    _strm >> _s.cmdvalue;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControl* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControl*& _obj) {
  _obj = new itransport::RemoteControl();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControl_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControl_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RemoteControl;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::RemoteControl_var& itransport::RemoteControl_var::operator=(itransport::RemoteControl* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::RemoteControl_var& itransport::RemoteControl_var::operator=(const itransport::RemoteControl_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::RemoteControl(*_var._ptr) : 
  (itransport::RemoteControl*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::RemoteControlSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RemoteControlSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::RemoteControl* itransport::RemoteControlSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::RemoteControl[_nelems];
  }
  return (::itransport::RemoteControl *)NULL;
}

void itransport::RemoteControlSeq::freebuf(::itransport::RemoteControl *_data) {
  if (_data)
    delete[] _data;
}

itransport::RemoteControlSeq::RemoteControlSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::RemoteControlSeq::RemoteControlSeq(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::RemoteControl *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::RemoteControlSeq::RemoteControlSeq(const itransport::RemoteControlSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  _release_flag = 1;
}

itransport::RemoteControlSeq::~RemoteControlSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::RemoteControlSeq& itransport::RemoteControlSeq::operator=(const itransport::RemoteControlSeq& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      _contents[i] = _seq._contents[i];
    }
  }
  return *this;
}

void itransport::RemoteControlSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::RemoteControl *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = _contents[i];
    }
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::RemoteControlSeq::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           RemoteControl *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::RemoteControl *itransport::RemoteControlSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::RemoteControl*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::RemoteControl* itransport::RemoteControlSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::RemoteControl*)(void*)_contents;
}

::itransport::RemoteControl& itransport::RemoteControlSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::RemoteControl *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::RemoteControl& itransport::RemoteControlSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::RemoteControl *_null = 0; return (const ::itransport::RemoteControl&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::RemoteControl*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControlSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControlSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::RemoteControlSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::RemoteControlSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControlSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControlSeq_ptr& _obj) {
  _obj = new itransport::RemoteControlSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_RemoteControlSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_RemoteControlSeq_AliasHelper(const itransport::RemoteControlSeq& _val);
    _itransport_RemoteControlSeq_AliasHelper(itransport::RemoteControlSeq *_val);
    _itransport_RemoteControlSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RemoteControlSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_RemoteControlSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RemoteControlSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RemoteControlSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RemoteControlSeq_AliasHelper*)helper;
      return (_itransport_RemoteControlSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RemoteControlSeq_AliasHelper(tc);
    };

  private:
    itransport::RemoteControlSeq* _data;
    static const char* _helper_info;
};

_itransport_RemoteControlSeq_AliasHelper::_itransport_RemoteControlSeq_AliasHelper(const itransport::RemoteControlSeq& _val)
  : VISAnyHelper(itransport::_tc_RemoteControlSeq_get()),
    _data(new itransport::RemoteControlSeq(_val)) {}

_itransport_RemoteControlSeq_AliasHelper::_itransport_RemoteControlSeq_AliasHelper(itransport::RemoteControlSeq *_val)
  : VISAnyHelper(itransport::_tc_RemoteControlSeq_get()), _data(_val) {}

_itransport_RemoteControlSeq_AliasHelper::_itransport_RemoteControlSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RemoteControlSeq_get()),
    _data(new itransport::RemoteControlSeq()) {}

_itransport_RemoteControlSeq_AliasHelper::~_itransport_RemoteControlSeq_AliasHelper() { delete _data; }

const char* _itransport_RemoteControlSeq_AliasHelper::_helper_info = "itransport::RemoteControlSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RemoteControlSeq& _val) {
  _a.replace(new _itransport_RemoteControlSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RemoteControlSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RemoteControlSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_RemoteControlSeq_AliasHelper* helper = _itransport_RemoteControlSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RemoteControlSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::RemoteControl& itransport::RemoteControlSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::RemoteControlSeq _tmp;
  return _tmp[_index];
}

const ::itransport::RemoteControl& itransport::RemoteControlSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::RemoteControlSeq*)_ptr)[_index];
  static const itransport::RemoteControlSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteControlSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteControlSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RemoteControlSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RemoteControlSeq = _tc_RemoteControlSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RemoteControlSeq_get() {
  if(itransport::_tc_RemoteControlSeq) return itransport::_tc_RemoteControlSeq;

  static VISBoundContentTypeCode m__tc_RemoteControlSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_RemoteControl_get());
  VISAnyHelperManager::add(&m__tc_RemoteControlSeq_elem,
                           _itransport_RemoteControlSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_RemoteControlSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/RemoteControlSeq:1.0", "RemoteControlSeq",
   &m__tc_RemoteControlSeq_elem);
  return &s__tc_RemoteControlSeq;
}
