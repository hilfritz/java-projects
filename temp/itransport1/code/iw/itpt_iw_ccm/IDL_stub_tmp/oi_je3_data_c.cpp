/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_je3_data_c.h"
class  _itransport_Tech_Alarm_JEYE_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_JEYE_Helper(const itransport::Tech_Alarm_JEYE& _val);
    _itransport_Tech_Alarm_JEYE_Helper(itransport::Tech_Alarm_JEYE *_val);
    _itransport_Tech_Alarm_JEYE_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_JEYE_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_JEYE_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_JEYE); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_JEYE_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_JEYE_Helper*)helper;
      return (_itransport_Tech_Alarm_JEYE_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_JEYE_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_JEYE* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_JEYE_Helper::_itransport_Tech_Alarm_JEYE_Helper(const itransport::Tech_Alarm_JEYE& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_get()),
    _data(new itransport::Tech_Alarm_JEYE(_val)) {}

_itransport_Tech_Alarm_JEYE_Helper::_itransport_Tech_Alarm_JEYE_Helper(itransport::Tech_Alarm_JEYE *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_get()), _data(_val) {}

_itransport_Tech_Alarm_JEYE_Helper::_itransport_Tech_Alarm_JEYE_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_get()),
    _data(new itransport::Tech_Alarm_JEYE()) {}

_itransport_Tech_Alarm_JEYE_Helper::~_itransport_Tech_Alarm_JEYE_Helper() { 
 delete _data; 
   VISAnyHelperManager::remove(itransport::_tc_Tech_Alarm_JEYE_get());
}

const char* _itransport_Tech_Alarm_JEYE_Helper::_helper_info = "itransport::Tech_Alarm_JEYE";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_JEYE& _val) {
  _a.replace(new _itransport_Tech_Alarm_JEYE_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_JEYE& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_JEYE_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_JEYE_Helper* helper = _itransport_Tech_Alarm_JEYE_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_JEYE*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_JEYE = _tc_Tech_Alarm_JEYE_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_JEYE_get() {
  if(itransport::_tc_Tech_Alarm_JEYE) return itransport::_tc_Tech_Alarm_JEYE;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_JEYE:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_JEYE(24);
  m__tc_Tech_Alarm_JEYE.length(24);

  m__tc_Tech_Alarm_JEYE[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_JEYE[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_JEYE[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_JEYE[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_JEYE[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_JEYE[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_JEYE[4].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_JEYE[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_JEYE[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_JEYE[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_JEYE[6].name = (const char*)"status";
  m__tc_Tech_Alarm_JEYE[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[7].name = (const char*)"equipment_code";
  m__tc_Tech_Alarm_JEYE[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[8].name = (const char*)"failure_class";
  m__tc_Tech_Alarm_JEYE[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[9].name = (const char*)"problem_code";
  m__tc_Tech_Alarm_JEYE[9].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[10].name = (const char*)"eqt_attribute";
  m__tc_Tech_Alarm_JEYE[10].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[11].name = (const char*)"desc";
  m__tc_Tech_Alarm_JEYE[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[12].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_JEYE[12].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[13].name = (const char*)"report_time";
  m__tc_Tech_Alarm_JEYE[13].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_JEYE[14].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_JEYE[14].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_JEYE[15].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_JEYE[15].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[16].name = (const char*)"remarks";
  m__tc_Tech_Alarm_JEYE[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[17].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_JEYE[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[18].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_JEYE[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[19].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_JEYE[19].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[20].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_JEYE[20].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_JEYE[21].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_JEYE[21].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_JEYE[22].name = (const char*)"dup";
  m__tc_Tech_Alarm_JEYE[22].type = CORBA::_tc_boolean_get();
  m__tc_Tech_Alarm_JEYE[23].name = (const char*)"caller_Origin";
  m__tc_Tech_Alarm_JEYE[23].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_JEYE(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_JEYE:1.0", "Tech_Alarm_JEYE",
    &m__tc_Tech_Alarm_JEYE);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_JEYE, _itransport_Tech_Alarm_JEYE_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_JEYE = &s__tc_Tech_Alarm_JEYE;
  return itransport::_tc_Tech_Alarm_JEYE;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_JEYE::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_JEYE::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE& _s) {
    _strm << _s.alarm_id;

    _strm << _s.userId;

    _strm << _s.zoneId;

    _strm << _s.detectDate;

    _strm << _s.ackDate;

    _strm << _s.clearDate;

    _strm << _s.status;

    _strm << _s.equipment_code;

    _strm << _s.failure_class;

    _strm << _s.problem_code;

    _strm << _s.eqt_attribute;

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

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.userId;

    _strm >> _s.zoneId;

    _strm >> _s.detectDate;

    _strm >> _s.ackDate;

    _strm >> _s.clearDate;

    _strm >> _s.status;

    _strm >> _s.equipment_code;

    _strm >> _s.failure_class;

    _strm >> _s.problem_code;

    _strm >> _s.eqt_attribute;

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

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE*& _obj) {
  _obj = new itransport::Tech_Alarm_JEYE();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_JEYE;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_JEYE_var& itransport::Tech_Alarm_JEYE_var::operator=(itransport::Tech_Alarm_JEYE* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_JEYE_var& itransport::Tech_Alarm_JEYE_var::operator=(const itransport::Tech_Alarm_JEYE_var& _var) {
  delete _ptr;
#if defined(__HP_aCC)   //Workaround for aCC defect JAGae83781
  if (_var._ptr) {
    _ptr = new itransport::Tech_Alarm_JEYE();
    *_ptr = *_var._ptr;
  } else {
    _ptr = (Tech_Alarm_JEYE*)NULL;
  }
#else
  _ptr = _var._ptr ? new itransport::Tech_Alarm_JEYE(*_var._ptr) : 
  (itransport::Tech_Alarm_JEYE*)NULL;
#endif
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_JEYE_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_JEYE_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_JEYE* itransport::Tech_Alarm_JEYE_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_JEYE[_nelems];
  }
  return (::itransport::Tech_Alarm_JEYE *)NULL;
}

void itransport::Tech_Alarm_JEYE_Seq::freebuf(::itransport::Tech_Alarm_JEYE *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_JEYE_Seq::Tech_Alarm_JEYE_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_JEYE_Seq::Tech_Alarm_JEYE_Seq(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::Tech_Alarm_JEYE *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_JEYE_Seq::Tech_Alarm_JEYE_Seq(const itransport::Tech_Alarm_JEYE_Seq& _seq) {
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

itransport::Tech_Alarm_JEYE_Seq::~Tech_Alarm_JEYE_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_JEYE_Seq& itransport::Tech_Alarm_JEYE_Seq::operator=(const itransport::Tech_Alarm_JEYE_Seq& _seq) {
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

void itransport::Tech_Alarm_JEYE_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_JEYE *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_JEYE_Seq::replace(::CORBA::ULong _max,
                                              ::CORBA::ULong _len,
                                              Tech_Alarm_JEYE *_data,
                                              ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_JEYE *itransport::Tech_Alarm_JEYE_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_JEYE*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_JEYE* itransport::Tech_Alarm_JEYE_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_JEYE*)(void*)_contents;
}

::itransport::Tech_Alarm_JEYE& itransport::Tech_Alarm_JEYE_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_JEYE *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_JEYE& itransport::Tech_Alarm_JEYE_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_JEYE *_null = 0; return (const ::itransport::Tech_Alarm_JEYE&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_JEYE*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_JEYE_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_JEYE_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_JEYE_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_JEYE_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(const itransport::Tech_Alarm_JEYE_Seq& _val);
    _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(itransport::Tech_Alarm_JEYE_Seq *_val);
    _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_JEYE_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_JEYE_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_JEYE_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_JEYE_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_JEYE_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_JEYE_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_JEYE_Seq_AliasHelper::_itransport_Tech_Alarm_JEYE_Seq_AliasHelper(const itransport::Tech_Alarm_JEYE_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_Seq_get()),
    _data(new itransport::Tech_Alarm_JEYE_Seq(_val)) {}

_itransport_Tech_Alarm_JEYE_Seq_AliasHelper::_itransport_Tech_Alarm_JEYE_Seq_AliasHelper(itransport::Tech_Alarm_JEYE_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_JEYE_Seq_AliasHelper::_itransport_Tech_Alarm_JEYE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_JEYE_Seq_get()),
    _data(new itransport::Tech_Alarm_JEYE_Seq()) {}

_itransport_Tech_Alarm_JEYE_Seq_AliasHelper::~_itransport_Tech_Alarm_JEYE_Seq_AliasHelper() { 
 delete _data; 
   VISAnyHelperManager::remove(itransport::_tc_Tech_Alarm_JEYE_Seq_get());
}

const char* _itransport_Tech_Alarm_JEYE_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_JEYE_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_JEYE_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_JEYE_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_JEYE_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_JEYE_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_JEYE_Seq_AliasHelper* helper = _itransport_Tech_Alarm_JEYE_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_JEYE_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_JEYE& itransport::Tech_Alarm_JEYE_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_JEYE_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_JEYE& itransport::Tech_Alarm_JEYE_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_JEYE_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_JEYE_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_JEYE_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_JEYE_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_JEYE_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_JEYE_Seq = _tc_Tech_Alarm_JEYE_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_JEYE_Seq_get() {
  if(itransport::_tc_Tech_Alarm_JEYE_Seq) return itransport::_tc_Tech_Alarm_JEYE_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_JEYE_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_JEYE_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_JEYE_Seq_elem,
                           _itransport_Tech_Alarm_JEYE_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_JEYE_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_JEYE_Seq:1.0", "Tech_Alarm_JEYE_Seq",
   &m__tc_Tech_Alarm_JEYE_Seq_elem);
  return &s__tc_Tech_Alarm_JEYE_Seq;
}
class  _itransport_Tech_Alarm_FCT_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_FCT_Helper(const itransport::Tech_Alarm_FCT& _val);
    _itransport_Tech_Alarm_FCT_Helper(itransport::Tech_Alarm_FCT *_val);
    _itransport_Tech_Alarm_FCT_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_FCT_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_FCT_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_FCT); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_FCT_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_FCT_Helper*)helper;
      return (_itransport_Tech_Alarm_FCT_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_FCT_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_FCT* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_FCT_Helper::_itransport_Tech_Alarm_FCT_Helper(const itransport::Tech_Alarm_FCT& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_get()),
    _data(new itransport::Tech_Alarm_FCT(_val)) {}

_itransport_Tech_Alarm_FCT_Helper::_itransport_Tech_Alarm_FCT_Helper(itransport::Tech_Alarm_FCT *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_get()), _data(_val) {}

_itransport_Tech_Alarm_FCT_Helper::_itransport_Tech_Alarm_FCT_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_get()),
    _data(new itransport::Tech_Alarm_FCT()) {}

_itransport_Tech_Alarm_FCT_Helper::~_itransport_Tech_Alarm_FCT_Helper() { 
 delete _data; 
   VISAnyHelperManager::remove(itransport::_tc_Tech_Alarm_FCT_get());
}

const char* _itransport_Tech_Alarm_FCT_Helper::_helper_info = "itransport::Tech_Alarm_FCT";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_FCT& _val) {
  _a.replace(new _itransport_Tech_Alarm_FCT_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_FCT& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_FCT_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_FCT_Helper* helper = _itransport_Tech_Alarm_FCT_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_FCT*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_FCT = _tc_Tech_Alarm_FCT_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_FCT_get() {
  if(itransport::_tc_Tech_Alarm_FCT) return itransport::_tc_Tech_Alarm_FCT;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_FCT:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_FCT(23);
  m__tc_Tech_Alarm_FCT.length(23);

  m__tc_Tech_Alarm_FCT[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_FCT[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_FCT[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_FCT[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_FCT[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_FCT[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_FCT[4].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_FCT[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_FCT[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_FCT[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_FCT[6].name = (const char*)"status";
  m__tc_Tech_Alarm_FCT[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[7].name = (const char*)"equipment_code";
  m__tc_Tech_Alarm_FCT[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[8].name = (const char*)"failure_class";
  m__tc_Tech_Alarm_FCT[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[9].name = (const char*)"problem_code";
  m__tc_Tech_Alarm_FCT[9].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[10].name = (const char*)"eqt_attribute";
  m__tc_Tech_Alarm_FCT[10].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[11].name = (const char*)"desc";
  m__tc_Tech_Alarm_FCT[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[12].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_FCT[12].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[13].name = (const char*)"report_time";
  m__tc_Tech_Alarm_FCT[13].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_FCT[14].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_FCT[14].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_FCT[15].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_FCT[15].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[16].name = (const char*)"remarks";
  m__tc_Tech_Alarm_FCT[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[17].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_FCT[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[18].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_FCT[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[19].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_FCT[19].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[20].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_FCT[20].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_FCT[21].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_FCT[21].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_FCT[22].name = (const char*)"dup";
  m__tc_Tech_Alarm_FCT[22].type = CORBA::_tc_boolean_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_FCT(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_FCT:1.0", "Tech_Alarm_FCT",
    &m__tc_Tech_Alarm_FCT);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_FCT, _itransport_Tech_Alarm_FCT_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_FCT = &s__tc_Tech_Alarm_FCT;
  return itransport::_tc_Tech_Alarm_FCT;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_FCT::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_FCT::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT& _s) {
    _strm << _s.alarm_id;

    _strm << _s.userId;

    _strm << _s.zoneId;

    _strm << _s.detectDate;

    _strm << _s.ackDate;

    _strm << _s.clearDate;

    _strm << _s.status;

    _strm << _s.equipment_code;

    _strm << _s.failure_class;

    _strm << _s.problem_code;

    _strm << _s.eqt_attribute;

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

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.userId;

    _strm >> _s.zoneId;

    _strm >> _s.detectDate;

    _strm >> _s.ackDate;

    _strm >> _s.clearDate;

    _strm >> _s.status;

    _strm >> _s.equipment_code;

    _strm >> _s.failure_class;

    _strm >> _s.problem_code;

    _strm >> _s.eqt_attribute;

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

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT*& _obj) {
  _obj = new itransport::Tech_Alarm_FCT();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_FCT;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_FCT_var& itransport::Tech_Alarm_FCT_var::operator=(itransport::Tech_Alarm_FCT* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_FCT_var& itransport::Tech_Alarm_FCT_var::operator=(const itransport::Tech_Alarm_FCT_var& _var) {
  delete _ptr;
#if defined(__HP_aCC)   //Workaround for aCC defect JAGae83781
  if (_var._ptr) {
    _ptr = new itransport::Tech_Alarm_FCT();
    *_ptr = *_var._ptr;
  } else {
    _ptr = (Tech_Alarm_FCT*)NULL;
  }
#else
  _ptr = _var._ptr ? new itransport::Tech_Alarm_FCT(*_var._ptr) : 
  (itransport::Tech_Alarm_FCT*)NULL;
#endif
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_FCT_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_FCT_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_FCT* itransport::Tech_Alarm_FCT_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_FCT[_nelems];
  }
  return (::itransport::Tech_Alarm_FCT *)NULL;
}

void itransport::Tech_Alarm_FCT_Seq::freebuf(::itransport::Tech_Alarm_FCT *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_FCT_Seq::Tech_Alarm_FCT_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_FCT_Seq::Tech_Alarm_FCT_Seq(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   ::itransport::Tech_Alarm_FCT *_data,
                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_FCT_Seq::Tech_Alarm_FCT_Seq(const itransport::Tech_Alarm_FCT_Seq& _seq) {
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

itransport::Tech_Alarm_FCT_Seq::~Tech_Alarm_FCT_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_FCT_Seq& itransport::Tech_Alarm_FCT_Seq::operator=(const itransport::Tech_Alarm_FCT_Seq& _seq) {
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

void itransport::Tech_Alarm_FCT_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_FCT *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_FCT_Seq::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             Tech_Alarm_FCT *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_FCT *itransport::Tech_Alarm_FCT_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_FCT*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_FCT* itransport::Tech_Alarm_FCT_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_FCT*)(void*)_contents;
}

::itransport::Tech_Alarm_FCT& itransport::Tech_Alarm_FCT_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_FCT *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_FCT& itransport::Tech_Alarm_FCT_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_FCT *_null = 0; return (const ::itransport::Tech_Alarm_FCT&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_FCT*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_FCT_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_FCT_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_FCT_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_FCT_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_FCT_Seq_AliasHelper(const itransport::Tech_Alarm_FCT_Seq& _val);
    _itransport_Tech_Alarm_FCT_Seq_AliasHelper(itransport::Tech_Alarm_FCT_Seq *_val);
    _itransport_Tech_Alarm_FCT_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_FCT_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_FCT_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_FCT_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_FCT_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_FCT_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_FCT_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_FCT_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_FCT_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_FCT_Seq_AliasHelper::_itransport_Tech_Alarm_FCT_Seq_AliasHelper(const itransport::Tech_Alarm_FCT_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_Seq_get()),
    _data(new itransport::Tech_Alarm_FCT_Seq(_val)) {}

_itransport_Tech_Alarm_FCT_Seq_AliasHelper::_itransport_Tech_Alarm_FCT_Seq_AliasHelper(itransport::Tech_Alarm_FCT_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_FCT_Seq_AliasHelper::_itransport_Tech_Alarm_FCT_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_FCT_Seq_get()),
    _data(new itransport::Tech_Alarm_FCT_Seq()) {}

_itransport_Tech_Alarm_FCT_Seq_AliasHelper::~_itransport_Tech_Alarm_FCT_Seq_AliasHelper() { 
 delete _data; 
   VISAnyHelperManager::remove(itransport::_tc_Tech_Alarm_FCT_Seq_get());
}

const char* _itransport_Tech_Alarm_FCT_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_FCT_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_FCT_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_FCT_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_FCT_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_FCT_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_FCT_Seq_AliasHelper* helper = _itransport_Tech_Alarm_FCT_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_FCT_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_FCT& itransport::Tech_Alarm_FCT_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_FCT_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_FCT& itransport::Tech_Alarm_FCT_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_FCT_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_FCT_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_FCT_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_FCT_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_FCT_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_FCT_Seq = _tc_Tech_Alarm_FCT_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_FCT_Seq_get() {
  if(itransport::_tc_Tech_Alarm_FCT_Seq) return itransport::_tc_Tech_Alarm_FCT_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_FCT_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_FCT_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_FCT_Seq_elem,
                           _itransport_Tech_Alarm_FCT_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_FCT_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_FCT_Seq:1.0", "Tech_Alarm_FCT_Seq",
   &m__tc_Tech_Alarm_FCT_Seq_elem);
  return &s__tc_Tech_Alarm_FCT_Seq;
}
