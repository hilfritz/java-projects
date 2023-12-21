/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_ers_data_c.h"
class  _itransport_Tech_Alarm_ERS_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_ERS_Helper(const itransport::Tech_Alarm_ERS& _val);
    _itransport_Tech_Alarm_ERS_Helper(itransport::Tech_Alarm_ERS *_val);
    _itransport_Tech_Alarm_ERS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_ERS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_ERS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_ERS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_ERS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_ERS_Helper*)helper;
      return (_itransport_Tech_Alarm_ERS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_ERS_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_ERS* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_ERS_Helper::_itransport_Tech_Alarm_ERS_Helper(const itransport::Tech_Alarm_ERS& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_get()),
    _data(new itransport::Tech_Alarm_ERS(_val)) {}

_itransport_Tech_Alarm_ERS_Helper::_itransport_Tech_Alarm_ERS_Helper(itransport::Tech_Alarm_ERS *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_get()), _data(_val) {}

_itransport_Tech_Alarm_ERS_Helper::_itransport_Tech_Alarm_ERS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_get()),
    _data(new itransport::Tech_Alarm_ERS()) {}

_itransport_Tech_Alarm_ERS_Helper::~_itransport_Tech_Alarm_ERS_Helper() { delete _data; }

const char* _itransport_Tech_Alarm_ERS_Helper::_helper_info = "itransport::Tech_Alarm_ERS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_ERS& _val) {
  _a.replace(new _itransport_Tech_Alarm_ERS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_ERS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_ERS_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_ERS_Helper* helper = _itransport_Tech_Alarm_ERS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_ERS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS = _tc_Tech_Alarm_ERS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_ERS_get() {
  if(itransport::_tc_Tech_Alarm_ERS) return itransport::_tc_Tech_Alarm_ERS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_ERS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_ERS(24);
  m__tc_Tech_Alarm_ERS.length(24);

  m__tc_Tech_Alarm_ERS[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_ERS[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_ERS[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_ERS[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_ERS[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_ERS[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ERS[4].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_ERS[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ERS[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_ERS[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ERS[6].name = (const char*)"status";
  m__tc_Tech_Alarm_ERS[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[7].name = (const char*)"equipmentId";
  m__tc_Tech_Alarm_ERS[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[8].name = (const char*)"alarmCode";
  m__tc_Tech_Alarm_ERS[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[9].name = (const char*)"failure_class";
  m__tc_Tech_Alarm_ERS[9].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[10].name = (const char*)"problem_code";
  m__tc_Tech_Alarm_ERS[10].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[11].name = (const char*)"freeText";
  m__tc_Tech_Alarm_ERS[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[12].name = (const char*)"desc";
  m__tc_Tech_Alarm_ERS[12].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[13].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_ERS[13].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[14].name = (const char*)"report_time";
  m__tc_Tech_Alarm_ERS[14].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ERS[15].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_ERS[15].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_ERS[16].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_ERS[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[17].name = (const char*)"remarks";
  m__tc_Tech_Alarm_ERS[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[18].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_ERS[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[19].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_ERS[19].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[20].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_ERS[20].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[21].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_ERS[21].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ERS[22].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_ERS[22].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ERS[23].name = (const char*)"dup";
  m__tc_Tech_Alarm_ERS[23].type = CORBA::_tc_boolean_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_ERS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_ERS:1.0", "Tech_Alarm_ERS",
    &m__tc_Tech_Alarm_ERS);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_ERS, _itransport_Tech_Alarm_ERS_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_ERS = &s__tc_Tech_Alarm_ERS;
  return itransport::_tc_Tech_Alarm_ERS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_ERS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_ERS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS& _s) {
    _strm << _s.alarm_id;

    _strm << _s.userId;

    _strm << _s.zoneId;

    _strm << _s.detectDate;

    _strm << _s.ackDate;

    _strm << _s.clearDate;

    _strm << _s.status;

    _strm << _s.equipmentId;

    _strm << _s.alarmCode;

    _strm << _s.failure_class;

    _strm << _s.problem_code;

    _strm << _s.freeText;

    _strm << _s.desc;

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

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.userId;

    _strm >> _s.zoneId;

    _strm >> _s.detectDate;

    _strm >> _s.ackDate;

    _strm >> _s.clearDate;

    _strm >> _s.status;

    _strm >> _s.equipmentId;

    _strm >> _s.alarmCode;

    _strm >> _s.failure_class;

    _strm >> _s.problem_code;

    _strm >> _s.freeText;

    _strm >> _s.desc;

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

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS*& _obj) {
  _obj = new itransport::Tech_Alarm_ERS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_ERS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_ERS_var& itransport::Tech_Alarm_ERS_var::operator=(itransport::Tech_Alarm_ERS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_ERS_var& itransport::Tech_Alarm_ERS_var::operator=(const itransport::Tech_Alarm_ERS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Tech_Alarm_ERS(*_var._ptr) : 
  (itransport::Tech_Alarm_ERS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_ERS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_ERS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_ERS* itransport::Tech_Alarm_ERS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_ERS[_nelems];
  }
  return (::itransport::Tech_Alarm_ERS *)NULL;
}

void itransport::Tech_Alarm_ERS_Seq::freebuf(::itransport::Tech_Alarm_ERS *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_ERS_Seq::Tech_Alarm_ERS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_ERS_Seq::Tech_Alarm_ERS_Seq(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   ::itransport::Tech_Alarm_ERS *_data,
                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_ERS_Seq::Tech_Alarm_ERS_Seq(const itransport::Tech_Alarm_ERS_Seq& _seq) {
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

itransport::Tech_Alarm_ERS_Seq::~Tech_Alarm_ERS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_ERS_Seq& itransport::Tech_Alarm_ERS_Seq::operator=(const itransport::Tech_Alarm_ERS_Seq& _seq) {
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

void itransport::Tech_Alarm_ERS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_ERS *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_ERS_Seq::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             Tech_Alarm_ERS *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_ERS *itransport::Tech_Alarm_ERS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_ERS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_ERS* itransport::Tech_Alarm_ERS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_ERS*)(void*)_contents;
}

::itransport::Tech_Alarm_ERS& itransport::Tech_Alarm_ERS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_ERS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_ERS& itransport::Tech_Alarm_ERS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_ERS *_null = 0; return (const ::itransport::Tech_Alarm_ERS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_ERS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_ERS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_ERS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_ERS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_ERS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_ERS_Seq_AliasHelper(const itransport::Tech_Alarm_ERS_Seq& _val);
    _itransport_Tech_Alarm_ERS_Seq_AliasHelper(itransport::Tech_Alarm_ERS_Seq *_val);
    _itransport_Tech_Alarm_ERS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_ERS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_ERS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_ERS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_ERS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_ERS_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_ERS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_ERS_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_ERS_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_ERS_Seq_AliasHelper::_itransport_Tech_Alarm_ERS_Seq_AliasHelper(const itransport::Tech_Alarm_ERS_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_Seq_get()),
    _data(new itransport::Tech_Alarm_ERS_Seq(_val)) {}

_itransport_Tech_Alarm_ERS_Seq_AliasHelper::_itransport_Tech_Alarm_ERS_Seq_AliasHelper(itransport::Tech_Alarm_ERS_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_ERS_Seq_AliasHelper::_itransport_Tech_Alarm_ERS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ERS_Seq_get()),
    _data(new itransport::Tech_Alarm_ERS_Seq()) {}

_itransport_Tech_Alarm_ERS_Seq_AliasHelper::~_itransport_Tech_Alarm_ERS_Seq_AliasHelper() { delete _data; }

const char* _itransport_Tech_Alarm_ERS_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_ERS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_ERS_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_ERS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_ERS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_ERS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_ERS_Seq_AliasHelper* helper = _itransport_Tech_Alarm_ERS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_ERS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_ERS& itransport::Tech_Alarm_ERS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_ERS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_ERS& itransport::Tech_Alarm_ERS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_ERS_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_ERS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ERS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ERS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_ERS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS_Seq = _tc_Tech_Alarm_ERS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_ERS_Seq_get() {
  if(itransport::_tc_Tech_Alarm_ERS_Seq) return itransport::_tc_Tech_Alarm_ERS_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_ERS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_ERS_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_ERS_Seq_elem,
                           _itransport_Tech_Alarm_ERS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_ERS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_ERS_Seq:1.0", "Tech_Alarm_ERS_Seq",
   &m__tc_Tech_Alarm_ERS_Seq_elem);
  return &s__tc_Tech_Alarm_ERS_Seq;
}
