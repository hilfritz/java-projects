/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_emas2_data_c.h"
class  _itransport_Tech_Alarm_EMAS_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_EMAS_Helper(const itransport::Tech_Alarm_EMAS& _val);
    _itransport_Tech_Alarm_EMAS_Helper(itransport::Tech_Alarm_EMAS *_val);
    _itransport_Tech_Alarm_EMAS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_EMAS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_EMAS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_EMAS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_EMAS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_EMAS_Helper*)helper;
      return (_itransport_Tech_Alarm_EMAS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_EMAS_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_EMAS* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_EMAS_Helper::_itransport_Tech_Alarm_EMAS_Helper(const itransport::Tech_Alarm_EMAS& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_get()),
    _data(new itransport::Tech_Alarm_EMAS(_val)) {}

_itransport_Tech_Alarm_EMAS_Helper::_itransport_Tech_Alarm_EMAS_Helper(itransport::Tech_Alarm_EMAS *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_get()), _data(_val) {}

_itransport_Tech_Alarm_EMAS_Helper::_itransport_Tech_Alarm_EMAS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_get()),
    _data(new itransport::Tech_Alarm_EMAS()) {}

_itransport_Tech_Alarm_EMAS_Helper::~_itransport_Tech_Alarm_EMAS_Helper() { delete _data; }

const char* _itransport_Tech_Alarm_EMAS_Helper::_helper_info = "itransport::Tech_Alarm_EMAS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_EMAS& _val) {
  _a.replace(new _itransport_Tech_Alarm_EMAS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_EMAS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_EMAS_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_EMAS_Helper* helper = _itransport_Tech_Alarm_EMAS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_EMAS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS = _tc_Tech_Alarm_EMAS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_EMAS_get() {
  if(itransport::_tc_Tech_Alarm_EMAS) return itransport::_tc_Tech_Alarm_EMAS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_EMAS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_EMAS(23);
  m__tc_Tech_Alarm_EMAS.length(23);

  m__tc_Tech_Alarm_EMAS[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_EMAS[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_EMAS[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_EMAS[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_EMAS[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_EMAS[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_EMAS[4].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_EMAS[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_EMAS[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_EMAS[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_EMAS[6].name = (const char*)"status";
  m__tc_Tech_Alarm_EMAS[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[7].name = (const char*)"equipmentId";
  m__tc_Tech_Alarm_EMAS[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[8].name = (const char*)"alarmCode";
  m__tc_Tech_Alarm_EMAS[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[9].name = (const char*)"freeText";
  m__tc_Tech_Alarm_EMAS[9].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[10].name = (const char*)"desc";
  m__tc_Tech_Alarm_EMAS[10].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[11].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_EMAS[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[12].name = (const char*)"report_time";
  m__tc_Tech_Alarm_EMAS[12].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_EMAS[13].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_EMAS[13].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_EMAS[14].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_EMAS[14].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[15].name = (const char*)"remarks";
  m__tc_Tech_Alarm_EMAS[15].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[16].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_EMAS[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[17].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_EMAS[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[18].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_EMAS[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[19].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_EMAS[19].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_EMAS[20].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_EMAS[20].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_EMAS[21].name = (const char*)"dup";
  m__tc_Tech_Alarm_EMAS[21].type = CORBA::_tc_boolean_get();
  m__tc_Tech_Alarm_EMAS[22].name = (const char*)"caller_Origin";
  m__tc_Tech_Alarm_EMAS[22].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_EMAS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_EMAS:1.0", "Tech_Alarm_EMAS",
    &m__tc_Tech_Alarm_EMAS);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_EMAS, _itransport_Tech_Alarm_EMAS_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_EMAS = &s__tc_Tech_Alarm_EMAS;
  return itransport::_tc_Tech_Alarm_EMAS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_EMAS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_EMAS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS& _s) {
    _strm << _s.alarm_id;

    _strm << _s.userId;

    _strm << _s.zoneId;

    _strm << _s.detectDate;

    _strm << _s.ackDate;

    _strm << _s.clearDate;

    _strm << _s.status;

    _strm << _s.equipmentId;

    _strm << _s.alarmCode;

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

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.userId;

    _strm >> _s.zoneId;

    _strm >> _s.detectDate;

    _strm >> _s.ackDate;

    _strm >> _s.clearDate;

    _strm >> _s.status;

    _strm >> _s.equipmentId;

    _strm >> _s.alarmCode;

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

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS*& _obj) {
  _obj = new itransport::Tech_Alarm_EMAS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_EMAS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_EMAS_var& itransport::Tech_Alarm_EMAS_var::operator=(itransport::Tech_Alarm_EMAS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_EMAS_var& itransport::Tech_Alarm_EMAS_var::operator=(const itransport::Tech_Alarm_EMAS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Tech_Alarm_EMAS(*_var._ptr) : 
  (itransport::Tech_Alarm_EMAS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_EMAS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_EMAS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_EMAS* itransport::Tech_Alarm_EMAS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_EMAS[_nelems];
  }
  return (::itransport::Tech_Alarm_EMAS *)NULL;
}

void itransport::Tech_Alarm_EMAS_Seq::freebuf(::itransport::Tech_Alarm_EMAS *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_EMAS_Seq::Tech_Alarm_EMAS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_EMAS_Seq::Tech_Alarm_EMAS_Seq(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::Tech_Alarm_EMAS *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_EMAS_Seq::Tech_Alarm_EMAS_Seq(const itransport::Tech_Alarm_EMAS_Seq& _seq) {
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

itransport::Tech_Alarm_EMAS_Seq::~Tech_Alarm_EMAS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_EMAS_Seq& itransport::Tech_Alarm_EMAS_Seq::operator=(const itransport::Tech_Alarm_EMAS_Seq& _seq) {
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

void itransport::Tech_Alarm_EMAS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_EMAS *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_EMAS_Seq::replace(::CORBA::ULong _max,
                                              ::CORBA::ULong _len,
                                              Tech_Alarm_EMAS *_data,
                                              ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_EMAS *itransport::Tech_Alarm_EMAS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_EMAS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_EMAS* itransport::Tech_Alarm_EMAS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_EMAS*)(void*)_contents;
}

::itransport::Tech_Alarm_EMAS& itransport::Tech_Alarm_EMAS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_EMAS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_EMAS& itransport::Tech_Alarm_EMAS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_EMAS *_null = 0; return (const ::itransport::Tech_Alarm_EMAS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_EMAS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_EMAS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_EMAS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_EMAS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_EMAS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(const itransport::Tech_Alarm_EMAS_Seq& _val);
    _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(itransport::Tech_Alarm_EMAS_Seq *_val);
    _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_EMAS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_EMAS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_EMAS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_EMAS_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_EMAS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_EMAS_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_EMAS_Seq_AliasHelper::_itransport_Tech_Alarm_EMAS_Seq_AliasHelper(const itransport::Tech_Alarm_EMAS_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_Seq_get()),
    _data(new itransport::Tech_Alarm_EMAS_Seq(_val)) {}

_itransport_Tech_Alarm_EMAS_Seq_AliasHelper::_itransport_Tech_Alarm_EMAS_Seq_AliasHelper(itransport::Tech_Alarm_EMAS_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_EMAS_Seq_AliasHelper::_itransport_Tech_Alarm_EMAS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_EMAS_Seq_get()),
    _data(new itransport::Tech_Alarm_EMAS_Seq()) {}

_itransport_Tech_Alarm_EMAS_Seq_AliasHelper::~_itransport_Tech_Alarm_EMAS_Seq_AliasHelper() { delete _data; }

const char* _itransport_Tech_Alarm_EMAS_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_EMAS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_EMAS_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_EMAS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_EMAS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_EMAS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_EMAS_Seq_AliasHelper* helper = _itransport_Tech_Alarm_EMAS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_EMAS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_EMAS& itransport::Tech_Alarm_EMAS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_EMAS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_EMAS& itransport::Tech_Alarm_EMAS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_EMAS_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_EMAS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_EMAS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_EMAS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_EMAS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS_Seq = _tc_Tech_Alarm_EMAS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_EMAS_Seq_get() {
  if(itransport::_tc_Tech_Alarm_EMAS_Seq) return itransport::_tc_Tech_Alarm_EMAS_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_EMAS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_EMAS_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_EMAS_Seq_elem,
                           _itransport_Tech_Alarm_EMAS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_EMAS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_EMAS_Seq:1.0", "Tech_Alarm_EMAS_Seq",
   &m__tc_Tech_Alarm_EMAS_Seq_elem);
  return &s__tc_Tech_Alarm_EMAS_Seq;
}
class  _itransport_Traffic_Alert_EMAS_Helper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_EMAS_Helper(const itransport::Traffic_Alert_EMAS& _val);
    _itransport_Traffic_Alert_EMAS_Helper(itransport::Traffic_Alert_EMAS *_val);
    _itransport_Traffic_Alert_EMAS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_EMAS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_EMAS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_EMAS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_EMAS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_EMAS_Helper*)helper;
      return (_itransport_Traffic_Alert_EMAS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_EMAS_Helper(tc);
    };

  private:
    itransport::Traffic_Alert_EMAS* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_EMAS_Helper::_itransport_Traffic_Alert_EMAS_Helper(const itransport::Traffic_Alert_EMAS& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_get()),
    _data(new itransport::Traffic_Alert_EMAS(_val)) {}

_itransport_Traffic_Alert_EMAS_Helper::_itransport_Traffic_Alert_EMAS_Helper(itransport::Traffic_Alert_EMAS *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_get()), _data(_val) {}

_itransport_Traffic_Alert_EMAS_Helper::_itransport_Traffic_Alert_EMAS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_get()),
    _data(new itransport::Traffic_Alert_EMAS()) {}

_itransport_Traffic_Alert_EMAS_Helper::~_itransport_Traffic_Alert_EMAS_Helper() { delete _data; }

const char* _itransport_Traffic_Alert_EMAS_Helper::_helper_info = "itransport::Traffic_Alert_EMAS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_EMAS& _val) {
  _a.replace(new _itransport_Traffic_Alert_EMAS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_EMAS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_EMAS_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_EMAS_Helper* helper = _itransport_Traffic_Alert_EMAS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_EMAS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS = _tc_Traffic_Alert_EMAS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_EMAS_get() {
  if(itransport::_tc_Traffic_Alert_EMAS) return itransport::_tc_Traffic_Alert_EMAS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Traffic_Alert_EMAS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Traffic_Alert_EMAS(12);
  m__tc_Traffic_Alert_EMAS.length(12);

  m__tc_Traffic_Alert_EMAS[0].name = (const char*)"alert_id";
  m__tc_Traffic_Alert_EMAS[0].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[1].name = (const char*)"userId";
  m__tc_Traffic_Alert_EMAS[1].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[2].name = (const char*)"detectDate";
  m__tc_Traffic_Alert_EMAS[2].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_EMAS[3].name = (const char*)"zoneId";
  m__tc_Traffic_Alert_EMAS[3].type = CORBA::_tc_octet_get();
  m__tc_Traffic_Alert_EMAS[4].name = (const char*)"ackDate";
  m__tc_Traffic_Alert_EMAS[4].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_EMAS[5].name = (const char*)"equipmentId";
  m__tc_Traffic_Alert_EMAS[5].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[6].name = (const char*)"alertCode";
  m__tc_Traffic_Alert_EMAS[6].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[7].name = (const char*)"alertDescription";
  m__tc_Traffic_Alert_EMAS[7].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[8].name = (const char*)"imageFilename";
  m__tc_Traffic_Alert_EMAS[8].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[9].name = (const char*)"qualif";
  m__tc_Traffic_Alert_EMAS[9].type = CORBA::_tc_char_get();
  m__tc_Traffic_Alert_EMAS[10].name = (const char*)"roadname";
  m__tc_Traffic_Alert_EMAS[10].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_EMAS[11].name = (const char*)"km_mark";
  m__tc_Traffic_Alert_EMAS[11].type = CORBA::_tc_float_get();

  static VISNamedContainerTypeCode s__tc_Traffic_Alert_EMAS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Traffic_Alert_EMAS:1.0", "Traffic_Alert_EMAS",
    &m__tc_Traffic_Alert_EMAS);

  VISAnyHelperManager::add(&s__tc_Traffic_Alert_EMAS, _itransport_Traffic_Alert_EMAS_Helper::factory);

  s_init = 0;
  itransport::_tc_Traffic_Alert_EMAS = &s__tc_Traffic_Alert_EMAS;
  return itransport::_tc_Traffic_Alert_EMAS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_EMAS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_EMAS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS& _s) {
    _strm << _s.alert_id;

    _strm << _s.userId;

    _strm << _s.detectDate;

    _strm << _s.zoneId;

    _strm << _s.ackDate;

    _strm << _s.equipmentId;

    _strm << _s.alertCode;

    _strm << _s.alertDescription;

    _strm << _s.imageFilename;

    _strm << _s.qualif;

    _strm << _s.roadname;

    _strm << _s.km_mark;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS& _s) {
    _strm >> _s.alert_id;

    _strm >> _s.userId;

    _strm >> _s.detectDate;

    _strm >> _s.zoneId;

    _strm >> _s.ackDate;

    _strm >> _s.equipmentId;

    _strm >> _s.alertCode;

    _strm >> _s.alertDescription;

    _strm >> _s.imageFilename;

    _strm >> _s.qualif;

    _strm >> _s.roadname;

    _strm >> _s.km_mark;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS*& _obj) {
  _obj = new itransport::Traffic_Alert_EMAS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_EMAS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Traffic_Alert_EMAS_var& itransport::Traffic_Alert_EMAS_var::operator=(itransport::Traffic_Alert_EMAS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Traffic_Alert_EMAS_var& itransport::Traffic_Alert_EMAS_var::operator=(const itransport::Traffic_Alert_EMAS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Traffic_Alert_EMAS(*_var._ptr) : 
  (itransport::Traffic_Alert_EMAS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_EMAS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_EMAS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Traffic_Alert_EMAS* itransport::Traffic_Alert_EMAS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Traffic_Alert_EMAS[_nelems];
  }
  return (::itransport::Traffic_Alert_EMAS *)NULL;
}

void itransport::Traffic_Alert_EMAS_Seq::freebuf(::itransport::Traffic_Alert_EMAS *_data) {
  if (_data)
    delete[] _data;
}

itransport::Traffic_Alert_EMAS_Seq::Traffic_Alert_EMAS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Traffic_Alert_EMAS_Seq::Traffic_Alert_EMAS_Seq(::CORBA::ULong _max,
                                                           ::CORBA::ULong _len,
                                                           ::itransport::Traffic_Alert_EMAS *_data,
                                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Traffic_Alert_EMAS_Seq::Traffic_Alert_EMAS_Seq(const itransport::Traffic_Alert_EMAS_Seq& _seq) {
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

itransport::Traffic_Alert_EMAS_Seq::~Traffic_Alert_EMAS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Traffic_Alert_EMAS_Seq& itransport::Traffic_Alert_EMAS_Seq::operator=(const itransport::Traffic_Alert_EMAS_Seq& _seq) {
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

void itransport::Traffic_Alert_EMAS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Traffic_Alert_EMAS *temp = allocbuf(_newlen);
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

void itransport::Traffic_Alert_EMAS_Seq::replace(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 Traffic_Alert_EMAS *_data,
                                                 ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Traffic_Alert_EMAS *itransport::Traffic_Alert_EMAS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Traffic_Alert_EMAS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Traffic_Alert_EMAS* itransport::Traffic_Alert_EMAS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Traffic_Alert_EMAS*)(void*)_contents;
}

::itransport::Traffic_Alert_EMAS& itransport::Traffic_Alert_EMAS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_EMAS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Traffic_Alert_EMAS& itransport::Traffic_Alert_EMAS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_EMAS *_null = 0; return (const ::itransport::Traffic_Alert_EMAS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Traffic_Alert_EMAS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Traffic_Alert_EMAS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Traffic_Alert_EMAS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS_Seq_ptr& _obj) {
  _obj = new itransport::Traffic_Alert_EMAS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Traffic_Alert_EMAS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(const itransport::Traffic_Alert_EMAS_Seq& _val);
    _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(itransport::Traffic_Alert_EMAS_Seq *_val);
    _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_EMAS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_EMAS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_EMAS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_EMAS_Seq_AliasHelper*)helper;
      return (_itransport_Traffic_Alert_EMAS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(tc);
    };

  private:
    itransport::Traffic_Alert_EMAS_Seq* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_EMAS_Seq_AliasHelper::_itransport_Traffic_Alert_EMAS_Seq_AliasHelper(const itransport::Traffic_Alert_EMAS_Seq& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_Seq_get()),
    _data(new itransport::Traffic_Alert_EMAS_Seq(_val)) {}

_itransport_Traffic_Alert_EMAS_Seq_AliasHelper::_itransport_Traffic_Alert_EMAS_Seq_AliasHelper(itransport::Traffic_Alert_EMAS_Seq *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_Seq_get()), _data(_val) {}

_itransport_Traffic_Alert_EMAS_Seq_AliasHelper::_itransport_Traffic_Alert_EMAS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_EMAS_Seq_get()),
    _data(new itransport::Traffic_Alert_EMAS_Seq()) {}

_itransport_Traffic_Alert_EMAS_Seq_AliasHelper::~_itransport_Traffic_Alert_EMAS_Seq_AliasHelper() { delete _data; }

const char* _itransport_Traffic_Alert_EMAS_Seq_AliasHelper::_helper_info = "itransport::Traffic_Alert_EMAS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_EMAS_Seq& _val) {
  _a.replace(new _itransport_Traffic_Alert_EMAS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_EMAS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_EMAS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_EMAS_Seq_AliasHelper* helper = _itransport_Traffic_Alert_EMAS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_EMAS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Traffic_Alert_EMAS& itransport::Traffic_Alert_EMAS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Traffic_Alert_EMAS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Traffic_Alert_EMAS& itransport::Traffic_Alert_EMAS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Traffic_Alert_EMAS_Seq*)_ptr)[_index];
  static const itransport::Traffic_Alert_EMAS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_EMAS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_EMAS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_EMAS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS_Seq = _tc_Traffic_Alert_EMAS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_EMAS_Seq_get() {
  if(itransport::_tc_Traffic_Alert_EMAS_Seq) return itransport::_tc_Traffic_Alert_EMAS_Seq;

  static VISBoundContentTypeCode m__tc_Traffic_Alert_EMAS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Traffic_Alert_EMAS_get());
  VISAnyHelperManager::add(&m__tc_Traffic_Alert_EMAS_Seq_elem,
                           _itransport_Traffic_Alert_EMAS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Traffic_Alert_EMAS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Traffic_Alert_EMAS_Seq:1.0", "Traffic_Alert_EMAS_Seq",
   &m__tc_Traffic_Alert_EMAS_Seq_elem);
  return &s__tc_Traffic_Alert_EMAS_Seq;
}
class  _itransport_EMASTrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_EMASTrafficMeasure_Helper(const itransport::EMASTrafficMeasure& _val);
    _itransport_EMASTrafficMeasure_Helper(itransport::EMASTrafficMeasure *_val);
    _itransport_EMASTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMASTrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_EMASTrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMASTrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMASTrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMASTrafficMeasure_Helper*)helper;
      return (_itransport_EMASTrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMASTrafficMeasure_Helper(tc);
    };

  private:
    itransport::EMASTrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_EMASTrafficMeasure_Helper::_itransport_EMASTrafficMeasure_Helper(const itransport::EMASTrafficMeasure& _val)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasure_get()),
    _data(new itransport::EMASTrafficMeasure(_val)) {}

_itransport_EMASTrafficMeasure_Helper::_itransport_EMASTrafficMeasure_Helper(itransport::EMASTrafficMeasure *_val)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasure_get()), _data(_val) {}

_itransport_EMASTrafficMeasure_Helper::_itransport_EMASTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasure_get()),
    _data(new itransport::EMASTrafficMeasure()) {}

_itransport_EMASTrafficMeasure_Helper::~_itransport_EMASTrafficMeasure_Helper() { delete _data; }

const char* _itransport_EMASTrafficMeasure_Helper::_helper_info = "itransport::EMASTrafficMeasure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMASTrafficMeasure& _val) {
  _a.replace(new _itransport_EMASTrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMASTrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMASTrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMASTrafficMeasure_Helper* helper = _itransport_EMASTrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMASTrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasure = _tc_EMASTrafficMeasure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMASTrafficMeasure_get() {
  if(itransport::_tc_EMASTrafficMeasure) return itransport::_tc_EMASTrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/EMASTrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EMASTrafficMeasure(14);
  m__tc_EMASTrafficMeasure.length(14);

  m__tc_EMASTrafficMeasure[0].name = (const char*)"LinkId";
  m__tc_EMASTrafficMeasure[0].type = CORBA::_tc_long_get();
  m__tc_EMASTrafficMeasure[1].name = (const char*)"dateTime";
  m__tc_EMASTrafficMeasure[1].type = CORBA::_tc_longlong_get();
  m__tc_EMASTrafficMeasure[2].name = (const char*)"countingStation";
  m__tc_EMASTrafficMeasure[2].type = CORBA::_tc_string_get();
  m__tc_EMASTrafficMeasure[3].name = (const char*)"FlowForAllVehicles";
  m__tc_EMASTrafficMeasure[3].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[4].name = (const char*)"AverageOccupancyRate";
  m__tc_EMASTrafficMeasure[4].type = CORBA::_tc_float_get();
  m__tc_EMASTrafficMeasure[5].name = (const char*)"AverageSpeed";
  m__tc_EMASTrafficMeasure[5].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[6].name = (const char*)"AverageHeadway";
  m__tc_EMASTrafficMeasure[6].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[7].name = (const char*)"AverageDelay";
  m__tc_EMASTrafficMeasure[7].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[8].name = (const char*)"AverageVehicleLength";
  m__tc_EMASTrafficMeasure[8].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[9].name = (const char*)"FlowOfClass1Vehicle";
  m__tc_EMASTrafficMeasure[9].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[10].name = (const char*)"FlowOfClass2Vehicle";
  m__tc_EMASTrafficMeasure[10].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[11].name = (const char*)"FlowOfClass3Vehicle";
  m__tc_EMASTrafficMeasure[11].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[12].name = (const char*)"FlowOfClass4Vehicle";
  m__tc_EMASTrafficMeasure[12].type = CORBA::_tc_ushort_get();
  m__tc_EMASTrafficMeasure[13].name = (const char*)"FlowOfClass5Vehicle";
  m__tc_EMASTrafficMeasure[13].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_EMASTrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/EMASTrafficMeasure:1.0", "EMASTrafficMeasure",
    &m__tc_EMASTrafficMeasure);

  VISAnyHelperManager::add(&s__tc_EMASTrafficMeasure, _itransport_EMASTrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::_tc_EMASTrafficMeasure = &s__tc_EMASTrafficMeasure;
  return itransport::_tc_EMASTrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::EMASTrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMASTrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasure& _s) {
    _strm << _s.LinkId;

    _strm << _s.dateTime;

    _strm << _s.countingStation;

    _strm << _s.FlowForAllVehicles;

    _strm << _s.AverageOccupancyRate;

    _strm << _s.AverageSpeed;

    _strm << _s.AverageHeadway;

    _strm << _s.AverageDelay;

    _strm << _s.AverageVehicleLength;

    _strm << _s.FlowOfClass1Vehicle;

    _strm << _s.FlowOfClass2Vehicle;

    _strm << _s.FlowOfClass3Vehicle;

    _strm << _s.FlowOfClass4Vehicle;

    _strm << _s.FlowOfClass5Vehicle;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasure& _s) {
    _strm >> _s.LinkId;

    _strm >> _s.dateTime;

    _strm >> _s.countingStation;

    _strm >> _s.FlowForAllVehicles;

    _strm >> _s.AverageOccupancyRate;

    _strm >> _s.AverageSpeed;

    _strm >> _s.AverageHeadway;

    _strm >> _s.AverageDelay;

    _strm >> _s.AverageVehicleLength;

    _strm >> _s.FlowOfClass1Vehicle;

    _strm >> _s.FlowOfClass2Vehicle;

    _strm >> _s.FlowOfClass3Vehicle;

    _strm >> _s.FlowOfClass4Vehicle;

    _strm >> _s.FlowOfClass5Vehicle;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasure*& _obj) {
  _obj = new itransport::EMASTrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMASTrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::EMASTrafficMeasure_var& itransport::EMASTrafficMeasure_var::operator=(itransport::EMASTrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::EMASTrafficMeasure_var& itransport::EMASTrafficMeasure_var::operator=(const itransport::EMASTrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::EMASTrafficMeasure(*_var._ptr) : 
  (itransport::EMASTrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::EMASTrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMASTrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::EMASTrafficMeasure* itransport::EMASTrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::EMASTrafficMeasure[_nelems];
  }
  return (::itransport::EMASTrafficMeasure *)NULL;
}

void itransport::EMASTrafficMeasureSeq::freebuf(::itransport::EMASTrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::EMASTrafficMeasureSeq::EMASTrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::EMASTrafficMeasureSeq::EMASTrafficMeasureSeq(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         ::itransport::EMASTrafficMeasure *_data,
                                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::EMASTrafficMeasureSeq::EMASTrafficMeasureSeq(const itransport::EMASTrafficMeasureSeq& _seq) {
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

itransport::EMASTrafficMeasureSeq::~EMASTrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::EMASTrafficMeasureSeq& itransport::EMASTrafficMeasureSeq::operator=(const itransport::EMASTrafficMeasureSeq& _seq) {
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

void itransport::EMASTrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::EMASTrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::EMASTrafficMeasureSeq::replace(::CORBA::ULong _max,
                                                ::CORBA::ULong _len,
                                                EMASTrafficMeasure *_data,
                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::EMASTrafficMeasure *itransport::EMASTrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::EMASTrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::EMASTrafficMeasure* itransport::EMASTrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::EMASTrafficMeasure*)(void*)_contents;
}

::itransport::EMASTrafficMeasure& itransport::EMASTrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMASTrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::EMASTrafficMeasure& itransport::EMASTrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMASTrafficMeasure *_null = 0; return (const ::itransport::EMASTrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::EMASTrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::EMASTrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::EMASTrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::EMASTrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_EMASTrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_EMASTrafficMeasureSeq_AliasHelper(const itransport::EMASTrafficMeasureSeq& _val);
    _itransport_EMASTrafficMeasureSeq_AliasHelper(itransport::EMASTrafficMeasureSeq *_val);
    _itransport_EMASTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMASTrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_EMASTrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMASTrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMASTrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMASTrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_EMASTrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMASTrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::EMASTrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_EMASTrafficMeasureSeq_AliasHelper::_itransport_EMASTrafficMeasureSeq_AliasHelper(const itransport::EMASTrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasureSeq_get()),
    _data(new itransport::EMASTrafficMeasureSeq(_val)) {}

_itransport_EMASTrafficMeasureSeq_AliasHelper::_itransport_EMASTrafficMeasureSeq_AliasHelper(itransport::EMASTrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasureSeq_get()), _data(_val) {}

_itransport_EMASTrafficMeasureSeq_AliasHelper::_itransport_EMASTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMASTrafficMeasureSeq_get()),
    _data(new itransport::EMASTrafficMeasureSeq()) {}

_itransport_EMASTrafficMeasureSeq_AliasHelper::~_itransport_EMASTrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_EMASTrafficMeasureSeq_AliasHelper::_helper_info = "itransport::EMASTrafficMeasureSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMASTrafficMeasureSeq& _val) {
  _a.replace(new _itransport_EMASTrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMASTrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMASTrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMASTrafficMeasureSeq_AliasHelper* helper = _itransport_EMASTrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMASTrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::EMASTrafficMeasure& itransport::EMASTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::EMASTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::EMASTrafficMeasure& itransport::EMASTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::EMASTrafficMeasureSeq*)_ptr)[_index];
  static const itransport::EMASTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMASTrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasureSeq = _tc_EMASTrafficMeasureSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMASTrafficMeasureSeq_get() {
  if(itransport::_tc_EMASTrafficMeasureSeq) return itransport::_tc_EMASTrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_EMASTrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_EMASTrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_EMASTrafficMeasureSeq_elem,
                           _itransport_EMASTrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EMASTrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/EMASTrafficMeasureSeq:1.0", "EMASTrafficMeasureSeq",
   &m__tc_EMASTrafficMeasureSeq_elem);
  return &s__tc_EMASTrafficMeasureSeq;
}
class  _itransport_EMASLaneTrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_EMASLaneTrafficMeasure_Helper(const itransport::EMASLaneTrafficMeasure& _val);
    _itransport_EMASLaneTrafficMeasure_Helper(itransport::EMASLaneTrafficMeasure *_val);
    _itransport_EMASLaneTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMASLaneTrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_EMASLaneTrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMASLaneTrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMASLaneTrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMASLaneTrafficMeasure_Helper*)helper;
      return (_itransport_EMASLaneTrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMASLaneTrafficMeasure_Helper(tc);
    };

  private:
    itransport::EMASLaneTrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_EMASLaneTrafficMeasure_Helper::_itransport_EMASLaneTrafficMeasure_Helper(const itransport::EMASLaneTrafficMeasure& _val)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasure_get()),
    _data(new itransport::EMASLaneTrafficMeasure(_val)) {}

_itransport_EMASLaneTrafficMeasure_Helper::_itransport_EMASLaneTrafficMeasure_Helper(itransport::EMASLaneTrafficMeasure *_val)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasure_get()), _data(_val) {}

_itransport_EMASLaneTrafficMeasure_Helper::_itransport_EMASLaneTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasure_get()),
    _data(new itransport::EMASLaneTrafficMeasure()) {}

_itransport_EMASLaneTrafficMeasure_Helper::~_itransport_EMASLaneTrafficMeasure_Helper() { delete _data; }

const char* _itransport_EMASLaneTrafficMeasure_Helper::_helper_info = "itransport::EMASLaneTrafficMeasure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMASLaneTrafficMeasure& _val) {
  _a.replace(new _itransport_EMASLaneTrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMASLaneTrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMASLaneTrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMASLaneTrafficMeasure_Helper* helper = _itransport_EMASLaneTrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMASLaneTrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasure = _tc_EMASLaneTrafficMeasure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMASLaneTrafficMeasure_get() {
  if(itransport::_tc_EMASLaneTrafficMeasure) return itransport::_tc_EMASLaneTrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/EMASLaneTrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EMASLaneTrafficMeasure(15);
  m__tc_EMASLaneTrafficMeasure.length(15);

  m__tc_EMASLaneTrafficMeasure[0].name = (const char*)"LinkId";
  m__tc_EMASLaneTrafficMeasure[0].type = CORBA::_tc_long_get();
  m__tc_EMASLaneTrafficMeasure[1].name = (const char*)"dateTime";
  m__tc_EMASLaneTrafficMeasure[1].type = CORBA::_tc_longlong_get();
  m__tc_EMASLaneTrafficMeasure[2].name = (const char*)"countingStation";
  m__tc_EMASLaneTrafficMeasure[2].type = CORBA::_tc_string_get();
  m__tc_EMASLaneTrafficMeasure[3].name = (const char*)"laneID";
  m__tc_EMASLaneTrafficMeasure[3].type = CORBA::_tc_short_get();
  m__tc_EMASLaneTrafficMeasure[4].name = (const char*)"FlowForAllVehicles";
  m__tc_EMASLaneTrafficMeasure[4].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[5].name = (const char*)"AverageOccupancyRate";
  m__tc_EMASLaneTrafficMeasure[5].type = CORBA::_tc_float_get();
  m__tc_EMASLaneTrafficMeasure[6].name = (const char*)"AverageSpeed";
  m__tc_EMASLaneTrafficMeasure[6].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[7].name = (const char*)"AverageHeadway";
  m__tc_EMASLaneTrafficMeasure[7].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[8].name = (const char*)"AverageDelay";
  m__tc_EMASLaneTrafficMeasure[8].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[9].name = (const char*)"AverageVehicleLength";
  m__tc_EMASLaneTrafficMeasure[9].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[10].name = (const char*)"FlowOfClass1Vehicle";
  m__tc_EMASLaneTrafficMeasure[10].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[11].name = (const char*)"FlowOfClass2Vehicle";
  m__tc_EMASLaneTrafficMeasure[11].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[12].name = (const char*)"FlowOfClass3Vehicle";
  m__tc_EMASLaneTrafficMeasure[12].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[13].name = (const char*)"FlowOfClass4Vehicle";
  m__tc_EMASLaneTrafficMeasure[13].type = CORBA::_tc_ushort_get();
  m__tc_EMASLaneTrafficMeasure[14].name = (const char*)"FlowOfClass5Vehicle";
  m__tc_EMASLaneTrafficMeasure[14].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_EMASLaneTrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/EMASLaneTrafficMeasure:1.0", "EMASLaneTrafficMeasure",
    &m__tc_EMASLaneTrafficMeasure);

  VISAnyHelperManager::add(&s__tc_EMASLaneTrafficMeasure, _itransport_EMASLaneTrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::_tc_EMASLaneTrafficMeasure = &s__tc_EMASLaneTrafficMeasure;
  return itransport::_tc_EMASLaneTrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::EMASLaneTrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMASLaneTrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasure& _s) {
    _strm << _s.LinkId;

    _strm << _s.dateTime;

    _strm << _s.countingStation;

    _strm << _s.laneID;

    _strm << _s.FlowForAllVehicles;

    _strm << _s.AverageOccupancyRate;

    _strm << _s.AverageSpeed;

    _strm << _s.AverageHeadway;

    _strm << _s.AverageDelay;

    _strm << _s.AverageVehicleLength;

    _strm << _s.FlowOfClass1Vehicle;

    _strm << _s.FlowOfClass2Vehicle;

    _strm << _s.FlowOfClass3Vehicle;

    _strm << _s.FlowOfClass4Vehicle;

    _strm << _s.FlowOfClass5Vehicle;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasure& _s) {
    _strm >> _s.LinkId;

    _strm >> _s.dateTime;

    _strm >> _s.countingStation;

    _strm >> _s.laneID;

    _strm >> _s.FlowForAllVehicles;

    _strm >> _s.AverageOccupancyRate;

    _strm >> _s.AverageSpeed;

    _strm >> _s.AverageHeadway;

    _strm >> _s.AverageDelay;

    _strm >> _s.AverageVehicleLength;

    _strm >> _s.FlowOfClass1Vehicle;

    _strm >> _s.FlowOfClass2Vehicle;

    _strm >> _s.FlowOfClass3Vehicle;

    _strm >> _s.FlowOfClass4Vehicle;

    _strm >> _s.FlowOfClass5Vehicle;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasure*& _obj) {
  _obj = new itransport::EMASLaneTrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMASLaneTrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::EMASLaneTrafficMeasure_var& itransport::EMASLaneTrafficMeasure_var::operator=(itransport::EMASLaneTrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::EMASLaneTrafficMeasure_var& itransport::EMASLaneTrafficMeasure_var::operator=(const itransport::EMASLaneTrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::EMASLaneTrafficMeasure(*_var._ptr) : 
  (itransport::EMASLaneTrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::EMASLaneTrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::EMASLaneTrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::EMASLaneTrafficMeasure* itransport::EMASLaneTrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::EMASLaneTrafficMeasure[_nelems];
  }
  return (::itransport::EMASLaneTrafficMeasure *)NULL;
}

void itransport::EMASLaneTrafficMeasureSeq::freebuf(::itransport::EMASLaneTrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::EMASLaneTrafficMeasureSeq::EMASLaneTrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::EMASLaneTrafficMeasureSeq::EMASLaneTrafficMeasureSeq(::CORBA::ULong _max,
                                                                 ::CORBA::ULong _len,
                                                                 ::itransport::EMASLaneTrafficMeasure *_data,
                                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::EMASLaneTrafficMeasureSeq::EMASLaneTrafficMeasureSeq(const itransport::EMASLaneTrafficMeasureSeq& _seq) {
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

itransport::EMASLaneTrafficMeasureSeq::~EMASLaneTrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::EMASLaneTrafficMeasureSeq& itransport::EMASLaneTrafficMeasureSeq::operator=(const itransport::EMASLaneTrafficMeasureSeq& _seq) {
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

void itransport::EMASLaneTrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::EMASLaneTrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::EMASLaneTrafficMeasureSeq::replace(::CORBA::ULong _max,
                                                    ::CORBA::ULong _len,
                                                    EMASLaneTrafficMeasure *_data,
                                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::EMASLaneTrafficMeasure *itransport::EMASLaneTrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::EMASLaneTrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::EMASLaneTrafficMeasure* itransport::EMASLaneTrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::EMASLaneTrafficMeasure*)(void*)_contents;
}

::itransport::EMASLaneTrafficMeasure& itransport::EMASLaneTrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMASLaneTrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::EMASLaneTrafficMeasure& itransport::EMASLaneTrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::EMASLaneTrafficMeasure *_null = 0; return (const ::itransport::EMASLaneTrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::EMASLaneTrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::EMASLaneTrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::EMASLaneTrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::EMASLaneTrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_EMASLaneTrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(const itransport::EMASLaneTrafficMeasureSeq& _val);
    _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(itransport::EMASLaneTrafficMeasureSeq *_val);
    _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_EMASLaneTrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::EMASLaneTrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_EMASLaneTrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_EMASLaneTrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_EMASLaneTrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::EMASLaneTrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_EMASLaneTrafficMeasureSeq_AliasHelper::_itransport_EMASLaneTrafficMeasureSeq_AliasHelper(const itransport::EMASLaneTrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasureSeq_get()),
    _data(new itransport::EMASLaneTrafficMeasureSeq(_val)) {}

_itransport_EMASLaneTrafficMeasureSeq_AliasHelper::_itransport_EMASLaneTrafficMeasureSeq_AliasHelper(itransport::EMASLaneTrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasureSeq_get()), _data(_val) {}

_itransport_EMASLaneTrafficMeasureSeq_AliasHelper::_itransport_EMASLaneTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_EMASLaneTrafficMeasureSeq_get()),
    _data(new itransport::EMASLaneTrafficMeasureSeq()) {}

_itransport_EMASLaneTrafficMeasureSeq_AliasHelper::~_itransport_EMASLaneTrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_EMASLaneTrafficMeasureSeq_AliasHelper::_helper_info = "itransport::EMASLaneTrafficMeasureSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::EMASLaneTrafficMeasureSeq& _val) {
  _a.replace(new _itransport_EMASLaneTrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::EMASLaneTrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_EMASLaneTrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_EMASLaneTrafficMeasureSeq_AliasHelper* helper = _itransport_EMASLaneTrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::EMASLaneTrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::EMASLaneTrafficMeasure& itransport::EMASLaneTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::EMASLaneTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::EMASLaneTrafficMeasure& itransport::EMASLaneTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::EMASLaneTrafficMeasureSeq*)_ptr)[_index];
  static const itransport::EMASLaneTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::EMASLaneTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::EMASLaneTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::EMASLaneTrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasureSeq = _tc_EMASLaneTrafficMeasureSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_EMASLaneTrafficMeasureSeq_get() {
  if(itransport::_tc_EMASLaneTrafficMeasureSeq) return itransport::_tc_EMASLaneTrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_EMASLaneTrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_EMASLaneTrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_EMASLaneTrafficMeasureSeq_elem,
                           _itransport_EMASLaneTrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EMASLaneTrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/EMASLaneTrafficMeasureSeq:1.0",
   "EMASLaneTrafficMeasureSeq", &m__tc_EMASLaneTrafficMeasureSeq_elem);
  return &s__tc_EMASLaneTrafficMeasureSeq;
}
class  _itransport_PMCS_Helper : public VISAnyHelper {
  public:
    _itransport_PMCS_Helper(const itransport::PMCS& _val);
    _itransport_PMCS_Helper(itransport::PMCS *_val);
    _itransport_PMCS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_PMCS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_PMCS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::PMCS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_PMCS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_PMCS_Helper*)helper;
      return (_itransport_PMCS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_PMCS_Helper(tc);
    };

  private:
    itransport::PMCS* _data;
    static const char* _helper_info;
};

_itransport_PMCS_Helper::_itransport_PMCS_Helper(const itransport::PMCS& _val)
  : VISAnyHelper(itransport::_tc_PMCS_get()),
    _data(new itransport::PMCS(_val)) {}

_itransport_PMCS_Helper::_itransport_PMCS_Helper(itransport::PMCS *_val)
  : VISAnyHelper(itransport::_tc_PMCS_get()), _data(_val) {}

_itransport_PMCS_Helper::_itransport_PMCS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_PMCS_get()), _data(new itransport::PMCS()) {}

_itransport_PMCS_Helper::~_itransport_PMCS_Helper() { delete _data; }

const char* _itransport_PMCS_Helper::_helper_info = "itransport::PMCS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::PMCS& _val) {
  _a.replace(new _itransport_PMCS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::PMCS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_PMCS_get()))
    return (::CORBA::Boolean)0;
  _itransport_PMCS_Helper* helper = _itransport_PMCS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::PMCS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_PMCS = _tc_PMCS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_PMCS_get() {
  if(itransport::_tc_PMCS) return itransport::_tc_PMCS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/PMCS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_PMCS(4);
  m__tc_PMCS.length(4);

  m__tc_PMCS[0].name = (const char*)"equipmentId";
  m__tc_PMCS[0].type = CORBA::_tc_string_get();
  m__tc_PMCS[1].name = (const char*)"PMCSDT";
  m__tc_PMCS[1].type = CORBA::_tc_longlong_get();
  m__tc_PMCS[2].name = (const char*)"PMCSType";
  m__tc_PMCS[2].type = CORBA::_tc_ushort_get();
  m__tc_PMCS[3].name = (const char*)"PMCSValue";
  m__tc_PMCS[3].type = CORBA::_tc_float_get();

  static VISNamedContainerTypeCode s__tc_PMCS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/PMCS:1.0", "PMCS",
    &m__tc_PMCS);

  VISAnyHelperManager::add(&s__tc_PMCS, _itransport_PMCS_Helper::factory);

  s_init = 0;
  itransport::_tc_PMCS = &s__tc_PMCS;
  return itransport::_tc_PMCS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::PMCS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::PMCS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCS& _s) {
    _strm << _s.equipmentId;

    _strm << _s.PMCSDT;

    _strm << _s.PMCSType;

    _strm << _s.PMCSValue;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCS& _s) {
    _strm >> _s.equipmentId;

    _strm >> _s.PMCSDT;

    _strm >> _s.PMCSType;

    _strm >> _s.PMCSValue;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCS*& _obj) {
  _obj = new itransport::PMCS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::PMCS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::PMCS_var& itransport::PMCS_var::operator=(itransport::PMCS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::PMCS_var& itransport::PMCS_var::operator=(const itransport::PMCS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::PMCS(*_var._ptr) : 
  (itransport::PMCS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::PMCSSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::PMCSSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::PMCS* itransport::PMCSSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::PMCS[_nelems];
  }
  return (::itransport::PMCS *)NULL;
}

void itransport::PMCSSeq::freebuf(::itransport::PMCS *_data) {
  if (_data)
    delete[] _data;
}

itransport::PMCSSeq::PMCSSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::PMCSSeq::PMCSSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                             ::itransport::PMCS *_data,
                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::PMCSSeq::PMCSSeq(const itransport::PMCSSeq& _seq) {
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

itransport::PMCSSeq::~PMCSSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::PMCSSeq& itransport::PMCSSeq::operator=(const itransport::PMCSSeq& _seq) {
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

void itransport::PMCSSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::PMCS *temp = allocbuf(_newlen);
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

void itransport::PMCSSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                  PMCS *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::PMCS *itransport::PMCSSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::PMCS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::PMCS* itransport::PMCSSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::PMCS*)(void*)_contents;
}

::itransport::PMCS& itransport::PMCSSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::PMCS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::PMCS& itransport::PMCSSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::PMCS *_null = 0; return (const ::itransport::PMCS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::PMCS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCSSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCSSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::PMCSSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::PMCSSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCSSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCSSeq_ptr& _obj) {
  _obj = new itransport::PMCSSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_PMCSSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_PMCSSeq_AliasHelper(const itransport::PMCSSeq& _val);
    _itransport_PMCSSeq_AliasHelper(itransport::PMCSSeq *_val);
    _itransport_PMCSSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_PMCSSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_PMCSSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::PMCSSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_PMCSSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_PMCSSeq_AliasHelper*)helper;
      return (_itransport_PMCSSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_PMCSSeq_AliasHelper(tc);
    };

  private:
    itransport::PMCSSeq* _data;
    static const char* _helper_info;
};

_itransport_PMCSSeq_AliasHelper::_itransport_PMCSSeq_AliasHelper(const itransport::PMCSSeq& _val)
  : VISAnyHelper(itransport::_tc_PMCSSeq_get()),
    _data(new itransport::PMCSSeq(_val)) {}

_itransport_PMCSSeq_AliasHelper::_itransport_PMCSSeq_AliasHelper(itransport::PMCSSeq *_val)
  : VISAnyHelper(itransport::_tc_PMCSSeq_get()), _data(_val) {}

_itransport_PMCSSeq_AliasHelper::_itransport_PMCSSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_PMCSSeq_get()),
    _data(new itransport::PMCSSeq()) {}

_itransport_PMCSSeq_AliasHelper::~_itransport_PMCSSeq_AliasHelper() { delete _data; }

const char* _itransport_PMCSSeq_AliasHelper::_helper_info = "itransport::PMCSSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::PMCSSeq& _val) {
  _a.replace(new _itransport_PMCSSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::PMCSSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_PMCSSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_PMCSSeq_AliasHelper* helper = _itransport_PMCSSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::PMCSSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::PMCS& itransport::PMCSSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::PMCSSeq _tmp;
  return _tmp[_index];
}

const ::itransport::PMCS& itransport::PMCSSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::PMCSSeq*)_ptr)[_index];
  static const itransport::PMCSSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PMCSSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PMCSSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::PMCSSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_PMCSSeq = _tc_PMCSSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_PMCSSeq_get() {
  if(itransport::_tc_PMCSSeq) return itransport::_tc_PMCSSeq;

  static VISBoundContentTypeCode m__tc_PMCSSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_PMCS_get());
  VISAnyHelperManager::add(&m__tc_PMCSSeq_elem,
                           _itransport_PMCSSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_PMCSSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/PMCSSeq:1.0",
   "PMCSSeq", &m__tc_PMCSSeq_elem);
  return &s__tc_PMCSSeq;
}
class  _itransport_SatusChange_Helper : public VISAnyHelper {
  public:
    _itransport_SatusChange_Helper(const itransport::SatusChange& _val);
    _itransport_SatusChange_Helper(itransport::SatusChange *_val);
    _itransport_SatusChange_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SatusChange_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SatusChange_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SatusChange); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SatusChange_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SatusChange_Helper*)helper;
      return (_itransport_SatusChange_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SatusChange_Helper(tc);
    };

  private:
    itransport::SatusChange* _data;
    static const char* _helper_info;
};

_itransport_SatusChange_Helper::_itransport_SatusChange_Helper(const itransport::SatusChange& _val)
  : VISAnyHelper(itransport::_tc_SatusChange_get()),
    _data(new itransport::SatusChange(_val)) {}

_itransport_SatusChange_Helper::_itransport_SatusChange_Helper(itransport::SatusChange *_val)
  : VISAnyHelper(itransport::_tc_SatusChange_get()), _data(_val) {}

_itransport_SatusChange_Helper::_itransport_SatusChange_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SatusChange_get()),
    _data(new itransport::SatusChange()) {}

_itransport_SatusChange_Helper::~_itransport_SatusChange_Helper() { delete _data; }

const char* _itransport_SatusChange_Helper::_helper_info = "itransport::SatusChange";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SatusChange& _val) {
  _a.replace(new _itransport_SatusChange_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SatusChange& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SatusChange_get()))
    return (::CORBA::Boolean)0;
  _itransport_SatusChange_Helper* helper = _itransport_SatusChange_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SatusChange*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SatusChange = _tc_SatusChange_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SatusChange_get() {
  if(itransport::_tc_SatusChange) return itransport::_tc_SatusChange;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SatusChange:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SatusChange(4);
  m__tc_SatusChange.length(4);

  m__tc_SatusChange[0].name = (const char*)"equipmentId";
  m__tc_SatusChange[0].type = CORBA::_tc_string_get();
  m__tc_SatusChange[1].name = (const char*)"Attr";
  m__tc_SatusChange[1].type = CORBA::_tc_string_get();
  m__tc_SatusChange[2].name = (const char*)"ChangeDT";
  m__tc_SatusChange[2].type = CORBA::_tc_longlong_get();
  m__tc_SatusChange[3].name = (const char*)"Description";
  m__tc_SatusChange[3].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_SatusChange(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SatusChange:1.0", "SatusChange",
    &m__tc_SatusChange);

  VISAnyHelperManager::add(&s__tc_SatusChange, _itransport_SatusChange_Helper::factory);

  s_init = 0;
  itransport::_tc_SatusChange = &s__tc_SatusChange;
  return itransport::_tc_SatusChange;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SatusChange::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SatusChange::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChange& _s) {
    _strm << _s.equipmentId;

    _strm << _s.Attr;

    _strm << _s.ChangeDT;

    _strm << _s.Description;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChange& _s) {
    _strm >> _s.equipmentId;

    _strm >> _s.Attr;

    _strm >> _s.ChangeDT;

    _strm >> _s.Description;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChange* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChange*& _obj) {
  _obj = new itransport::SatusChange();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChange_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChange_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SatusChange;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SatusChange_var& itransport::SatusChange_var::operator=(itransport::SatusChange* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SatusChange_var& itransport::SatusChange_var::operator=(const itransport::SatusChange_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SatusChange(*_var._ptr) : 
  (itransport::SatusChange*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SatusChangeSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SatusChangeSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SatusChange* itransport::SatusChangeSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SatusChange[_nelems];
  }
  return (::itransport::SatusChange *)NULL;
}

void itransport::SatusChangeSeq::freebuf(::itransport::SatusChange *_data) {
  if (_data)
    delete[] _data;
}

itransport::SatusChangeSeq::SatusChangeSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SatusChangeSeq::SatusChangeSeq(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::SatusChange *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SatusChangeSeq::SatusChangeSeq(const itransport::SatusChangeSeq& _seq) {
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

itransport::SatusChangeSeq::~SatusChangeSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SatusChangeSeq& itransport::SatusChangeSeq::operator=(const itransport::SatusChangeSeq& _seq) {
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

void itransport::SatusChangeSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SatusChange *temp = allocbuf(_newlen);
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

void itransport::SatusChangeSeq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         SatusChange *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SatusChange *itransport::SatusChangeSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SatusChange*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SatusChange* itransport::SatusChangeSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SatusChange*)(void*)_contents;
}

::itransport::SatusChange& itransport::SatusChangeSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SatusChange *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SatusChange& itransport::SatusChangeSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SatusChange *_null = 0; return (const ::itransport::SatusChange&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SatusChange*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChangeSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChangeSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SatusChangeSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SatusChangeSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChangeSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChangeSeq_ptr& _obj) {
  _obj = new itransport::SatusChangeSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SatusChangeSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SatusChangeSeq_AliasHelper(const itransport::SatusChangeSeq& _val);
    _itransport_SatusChangeSeq_AliasHelper(itransport::SatusChangeSeq *_val);
    _itransport_SatusChangeSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SatusChangeSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SatusChangeSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SatusChangeSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SatusChangeSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SatusChangeSeq_AliasHelper*)helper;
      return (_itransport_SatusChangeSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SatusChangeSeq_AliasHelper(tc);
    };

  private:
    itransport::SatusChangeSeq* _data;
    static const char* _helper_info;
};

_itransport_SatusChangeSeq_AliasHelper::_itransport_SatusChangeSeq_AliasHelper(const itransport::SatusChangeSeq& _val)
  : VISAnyHelper(itransport::_tc_SatusChangeSeq_get()),
    _data(new itransport::SatusChangeSeq(_val)) {}

_itransport_SatusChangeSeq_AliasHelper::_itransport_SatusChangeSeq_AliasHelper(itransport::SatusChangeSeq *_val)
  : VISAnyHelper(itransport::_tc_SatusChangeSeq_get()), _data(_val) {}

_itransport_SatusChangeSeq_AliasHelper::_itransport_SatusChangeSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SatusChangeSeq_get()),
    _data(new itransport::SatusChangeSeq()) {}

_itransport_SatusChangeSeq_AliasHelper::~_itransport_SatusChangeSeq_AliasHelper() { delete _data; }

const char* _itransport_SatusChangeSeq_AliasHelper::_helper_info = "itransport::SatusChangeSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SatusChangeSeq& _val) {
  _a.replace(new _itransport_SatusChangeSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SatusChangeSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SatusChangeSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SatusChangeSeq_AliasHelper* helper = _itransport_SatusChangeSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SatusChangeSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SatusChange& itransport::SatusChangeSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SatusChangeSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SatusChange& itransport::SatusChangeSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SatusChangeSeq*)_ptr)[_index];
  static const itransport::SatusChangeSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SatusChangeSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SatusChangeSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SatusChangeSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SatusChangeSeq = _tc_SatusChangeSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SatusChangeSeq_get() {
  if(itransport::_tc_SatusChangeSeq) return itransport::_tc_SatusChangeSeq;

  static VISBoundContentTypeCode m__tc_SatusChangeSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SatusChange_get());
  VISAnyHelperManager::add(&m__tc_SatusChangeSeq_elem,
                           _itransport_SatusChangeSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SatusChangeSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SatusChangeSeq:1.0", "SatusChangeSeq",
   &m__tc_SatusChangeSeq_elem);
  return &s__tc_SatusChangeSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ANYSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ANYSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Any* itransport::ANYSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Any[_nelems];
  }
  return (::CORBA::Any *)NULL;
}

void itransport::ANYSeq::freebuf(::CORBA::Any *_data) {
  if (_data)
    delete[] _data;
}

itransport::ANYSeq::ANYSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ANYSeq::ANYSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                           ::CORBA::Any *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ANYSeq::ANYSeq(const itransport::ANYSeq& _seq) {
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

itransport::ANYSeq::~ANYSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ANYSeq& itransport::ANYSeq::operator=(const itransport::ANYSeq& _seq) {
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

void itransport::ANYSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::Any *temp = allocbuf(_newlen);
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

void itransport::ANYSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::CORBA::Any *_data,
                                 ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Any *itransport::ANYSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::Any*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::Any* itransport::ANYSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Any*)(void*)_contents;
}

::CORBA::Any& itransport::ANYSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Any *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Any& itransport::ANYSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Any *_null = 0; return (const ::CORBA::Any&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Any*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ANYSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ANYSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ANYSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ANYSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ANYSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ANYSeq_ptr& _obj) {
  _obj = new itransport::ANYSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ANYSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ANYSeq_AliasHelper(const itransport::ANYSeq& _val);
    _itransport_ANYSeq_AliasHelper(itransport::ANYSeq *_val);
    _itransport_ANYSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ANYSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ANYSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ANYSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ANYSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ANYSeq_AliasHelper*)helper;
      return (_itransport_ANYSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ANYSeq_AliasHelper(tc);
    };

  private:
    itransport::ANYSeq* _data;
    static const char* _helper_info;
};

_itransport_ANYSeq_AliasHelper::_itransport_ANYSeq_AliasHelper(const itransport::ANYSeq& _val)
  : VISAnyHelper(itransport::_tc_ANYSeq_get()),
    _data(new itransport::ANYSeq(_val)) {}

_itransport_ANYSeq_AliasHelper::_itransport_ANYSeq_AliasHelper(itransport::ANYSeq *_val)
  : VISAnyHelper(itransport::_tc_ANYSeq_get()), _data(_val) {}

_itransport_ANYSeq_AliasHelper::_itransport_ANYSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ANYSeq_get()),
    _data(new itransport::ANYSeq()) {}

_itransport_ANYSeq_AliasHelper::~_itransport_ANYSeq_AliasHelper() { delete _data; }

const char* _itransport_ANYSeq_AliasHelper::_helper_info = "itransport::ANYSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ANYSeq& _val) {
  _a.replace(new _itransport_ANYSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ANYSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ANYSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ANYSeq_AliasHelper* helper = _itransport_ANYSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ANYSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Any& itransport::ANYSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ANYSeq _tmp;
  return _tmp[_index];
}

const ::CORBA::Any& itransport::ANYSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ANYSeq*)_ptr)[_index];
  static const itransport::ANYSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ANYSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ANYSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ANYSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ANYSeq = _tc_ANYSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ANYSeq_get() {
  if(itransport::_tc_ANYSeq) return itransport::_tc_ANYSeq;

  static VISBoundContentTypeCode m__tc_ANYSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_any_get());
  VISAnyHelperManager::add(&m__tc_ANYSeq_elem,
                           _itransport_ANYSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_ANYSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/ANYSeq:1.0",
   "ANYSeq", &m__tc_ANYSeq_elem);
  return &s__tc_ANYSeq;
}
class  _itransport_T_ELS_Partner_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Partner_Helper(const itransport::T_ELS_Partner& _val);
    _itransport_T_ELS_Partner_Helper(itransport::T_ELS_Partner *_val);
    _itransport_T_ELS_Partner_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Partner_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Partner_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Partner); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Partner_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Partner_Helper*)helper;
      return (_itransport_T_ELS_Partner_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Partner_Helper(tc);
    };

  private:
    itransport::T_ELS_Partner* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Partner_Helper::_itransport_T_ELS_Partner_Helper(const itransport::T_ELS_Partner& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_get()),
    _data(new itransport::T_ELS_Partner(_val)) {}

_itransport_T_ELS_Partner_Helper::_itransport_T_ELS_Partner_Helper(itransport::T_ELS_Partner *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_get()), _data(_val) {}

_itransport_T_ELS_Partner_Helper::_itransport_T_ELS_Partner_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_get()),
    _data(new itransport::T_ELS_Partner()) {}

_itransport_T_ELS_Partner_Helper::~_itransport_T_ELS_Partner_Helper() { delete _data; }

const char* _itransport_T_ELS_Partner_Helper::_helper_info = "itransport::T_ELS_Partner";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Partner& _val) {
  _a.replace(new _itransport_T_ELS_Partner_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Partner& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Partner_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Partner_Helper* helper = _itransport_T_ELS_Partner_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Partner*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner = _tc_T_ELS_Partner_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Partner_get() {
  if(itransport::_tc_T_ELS_Partner) return itransport::_tc_T_ELS_Partner;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Partner:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Partner(7);
  m__tc_T_ELS_Partner.length(7);

  m__tc_T_ELS_Partner[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Partner[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Partner[1].name = (const char*)"Type";
  m__tc_T_ELS_Partner[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Partner[2].name = (const char*)"Vehicle";
  m__tc_T_ELS_Partner[2].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Partner[3].name = (const char*)"Name";
  m__tc_T_ELS_Partner[3].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Partner[4].name = (const char*)"NotifyDT";
  m__tc_T_ELS_Partner[4].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_Partner[5].name = (const char*)"ArriveDT";
  m__tc_T_ELS_Partner[5].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_Partner[6].name = (const char*)"DepartDT";
  m__tc_T_ELS_Partner[6].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Partner(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Partner:1.0", "T_ELS_Partner",
    &m__tc_T_ELS_Partner);

  VISAnyHelperManager::add(&s__tc_T_ELS_Partner, _itransport_T_ELS_Partner_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Partner = &s__tc_T_ELS_Partner;
  return itransport::_tc_T_ELS_Partner;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Partner::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Partner::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner& _s) {
    _strm << _s.ELSID;

    _strm << _s.Type;

    _strm << _s.Vehicle;

    _strm << _s.Name;

    _strm << _s.NotifyDT;

    _strm << _s.ArriveDT;

    _strm << _s.DepartDT;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.Type;

    _strm >> _s.Vehicle;

    _strm >> _s.Name;

    _strm >> _s.NotifyDT;

    _strm >> _s.ArriveDT;

    _strm >> _s.DepartDT;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner*& _obj) {
  _obj = new itransport::T_ELS_Partner();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Partner;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Partner_var& itransport::T_ELS_Partner_var::operator=(itransport::T_ELS_Partner* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Partner_var& itransport::T_ELS_Partner_var::operator=(const itransport::T_ELS_Partner_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Partner(*_var._ptr) : 
  (itransport::T_ELS_Partner*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Partner_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Partner_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_ELS_Partner* itransport::T_ELS_Partner_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_ELS_Partner[_nelems];
  }
  return (::itransport::T_ELS_Partner *)NULL;
}

void itransport::T_ELS_Partner_Seq::freebuf(::itransport::T_ELS_Partner *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_ELS_Partner_Seq::T_ELS_Partner_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_ELS_Partner_Seq::T_ELS_Partner_Seq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::T_ELS_Partner *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_ELS_Partner_Seq::T_ELS_Partner_Seq(const itransport::T_ELS_Partner_Seq& _seq) {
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

itransport::T_ELS_Partner_Seq::~T_ELS_Partner_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_ELS_Partner_Seq& itransport::T_ELS_Partner_Seq::operator=(const itransport::T_ELS_Partner_Seq& _seq) {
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

void itransport::T_ELS_Partner_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_ELS_Partner *temp = allocbuf(_newlen);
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

void itransport::T_ELS_Partner_Seq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            T_ELS_Partner *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_ELS_Partner *itransport::T_ELS_Partner_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_ELS_Partner*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_ELS_Partner* itransport::T_ELS_Partner_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_ELS_Partner*)(void*)_contents;
}

::itransport::T_ELS_Partner& itransport::T_ELS_Partner_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS_Partner *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_ELS_Partner& itransport::T_ELS_Partner_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS_Partner *_null = 0; return (const ::itransport::T_ELS_Partner&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_ELS_Partner*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_ELS_Partner_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_ELS_Partner_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner_Seq_ptr& _obj) {
  _obj = new itransport::T_ELS_Partner_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_ELS_Partner_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Partner_Seq_AliasHelper(const itransport::T_ELS_Partner_Seq& _val);
    _itransport_T_ELS_Partner_Seq_AliasHelper(itransport::T_ELS_Partner_Seq *_val);
    _itransport_T_ELS_Partner_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Partner_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Partner_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Partner_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Partner_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Partner_Seq_AliasHelper*)helper;
      return (_itransport_T_ELS_Partner_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Partner_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_ELS_Partner_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Partner_Seq_AliasHelper::_itransport_T_ELS_Partner_Seq_AliasHelper(const itransport::T_ELS_Partner_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_Seq_get()),
    _data(new itransport::T_ELS_Partner_Seq(_val)) {}

_itransport_T_ELS_Partner_Seq_AliasHelper::_itransport_T_ELS_Partner_Seq_AliasHelper(itransport::T_ELS_Partner_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_Seq_get()), _data(_val) {}

_itransport_T_ELS_Partner_Seq_AliasHelper::_itransport_T_ELS_Partner_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Partner_Seq_get()),
    _data(new itransport::T_ELS_Partner_Seq()) {}

_itransport_T_ELS_Partner_Seq_AliasHelper::~_itransport_T_ELS_Partner_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_ELS_Partner_Seq_AliasHelper::_helper_info = "itransport::T_ELS_Partner_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Partner_Seq& _val) {
  _a.replace(new _itransport_T_ELS_Partner_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Partner_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Partner_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Partner_Seq_AliasHelper* helper = _itransport_T_ELS_Partner_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Partner_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_ELS_Partner& itransport::T_ELS_Partner_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_ELS_Partner_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_ELS_Partner& itransport::T_ELS_Partner_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_ELS_Partner_Seq*)_ptr)[_index];
  static const itransport::T_ELS_Partner_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Partner_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Partner_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Partner_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner_Seq = _tc_T_ELS_Partner_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Partner_Seq_get() {
  if(itransport::_tc_T_ELS_Partner_Seq) return itransport::_tc_T_ELS_Partner_Seq;

  static VISBoundContentTypeCode m__tc_T_ELS_Partner_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_ELS_Partner_get());
  VISAnyHelperManager::add(&m__tc_T_ELS_Partner_Seq_elem,
                           _itransport_T_ELS_Partner_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_ELS_Partner_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/T_ELS_Partner_Seq:1.0", "T_ELS_Partner_Seq",
   &m__tc_T_ELS_Partner_Seq_elem);
  return &s__tc_T_ELS_Partner_Seq;
}
class  _itransport_T_ELS_VehInfo_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_VehInfo_Helper(const itransport::T_ELS_VehInfo& _val);
    _itransport_T_ELS_VehInfo_Helper(itransport::T_ELS_VehInfo *_val);
    _itransport_T_ELS_VehInfo_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_VehInfo_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_VehInfo_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_VehInfo); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_VehInfo_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_VehInfo_Helper*)helper;
      return (_itransport_T_ELS_VehInfo_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_VehInfo_Helper(tc);
    };

  private:
    itransport::T_ELS_VehInfo* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_VehInfo_Helper::_itransport_T_ELS_VehInfo_Helper(const itransport::T_ELS_VehInfo& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_get()),
    _data(new itransport::T_ELS_VehInfo(_val)) {}

_itransport_T_ELS_VehInfo_Helper::_itransport_T_ELS_VehInfo_Helper(itransport::T_ELS_VehInfo *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_get()), _data(_val) {}

_itransport_T_ELS_VehInfo_Helper::_itransport_T_ELS_VehInfo_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_get()),
    _data(new itransport::T_ELS_VehInfo()) {}

_itransport_T_ELS_VehInfo_Helper::~_itransport_T_ELS_VehInfo_Helper() { delete _data; }

const char* _itransport_T_ELS_VehInfo_Helper::_helper_info = "itransport::T_ELS_VehInfo";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_VehInfo& _val) {
  _a.replace(new _itransport_T_ELS_VehInfo_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_VehInfo& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_VehInfo_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_VehInfo_Helper* helper = _itransport_T_ELS_VehInfo_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_VehInfo*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo = _tc_T_ELS_VehInfo_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_VehInfo_get() {
  if(itransport::_tc_T_ELS_VehInfo) return itransport::_tc_T_ELS_VehInfo;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_VehInfo:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_VehInfo(13);
  m__tc_T_ELS_VehInfo.length(13);

  m__tc_T_ELS_VehInfo[0].name = (const char*)"ELSID";
  m__tc_T_ELS_VehInfo[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehInfo[1].name = (const char*)"VehNotifyDT";
  m__tc_T_ELS_VehInfo[1].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_VehInfo[2].name = (const char*)"VehArriveDT";
  m__tc_T_ELS_VehInfo[2].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_VehInfo[3].name = (const char*)"VehDepartureDT";
  m__tc_T_ELS_VehInfo[3].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_VehInfo[4].name = (const char*)"VehOfficerName";
  m__tc_T_ELS_VehInfo[4].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[5].name = (const char*)"VehIDTowed";
  m__tc_T_ELS_VehInfo[5].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[6].name = (const char*)"VehIDTowing";
  m__tc_T_ELS_VehInfo[6].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[7].name = (const char*)"VehCatTowed";
  m__tc_T_ELS_VehInfo[7].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehInfo[8].name = (const char*)"VehCatTowing";
  m__tc_T_ELS_VehInfo[8].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehInfo[9].name = (const char*)"VehTowingCom";
  m__tc_T_ELS_VehInfo[9].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[10].name = (const char*)"VehEMASTCReport";
  m__tc_T_ELS_VehInfo[10].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[11].name = (const char*)"VehCPBLLOT";
  m__tc_T_ELS_VehInfo[11].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehInfo[12].name = (const char*)"VehTowingType";
  m__tc_T_ELS_VehInfo[12].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_VehInfo(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_VehInfo:1.0", "T_ELS_VehInfo",
    &m__tc_T_ELS_VehInfo);

  VISAnyHelperManager::add(&s__tc_T_ELS_VehInfo, _itransport_T_ELS_VehInfo_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_VehInfo = &s__tc_T_ELS_VehInfo;
  return itransport::_tc_T_ELS_VehInfo;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_VehInfo::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_VehInfo::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo& _s) {
    _strm << _s.ELSID;

    _strm << _s.VehNotifyDT;

    _strm << _s.VehArriveDT;

    _strm << _s.VehDepartureDT;

    _strm << _s.VehOfficerName;

    _strm << _s.VehIDTowed;

    _strm << _s.VehIDTowing;

    _strm << _s.VehCatTowed;

    _strm << _s.VehCatTowing;

    _strm << _s.VehTowingCom;

    _strm << _s.VehEMASTCReport;

    _strm << _s.VehCPBLLOT;

    _strm << _s.VehTowingType;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.VehNotifyDT;

    _strm >> _s.VehArriveDT;

    _strm >> _s.VehDepartureDT;

    _strm >> _s.VehOfficerName;

    _strm >> _s.VehIDTowed;

    _strm >> _s.VehIDTowing;

    _strm >> _s.VehCatTowed;

    _strm >> _s.VehCatTowing;

    _strm >> _s.VehTowingCom;

    _strm >> _s.VehEMASTCReport;

    _strm >> _s.VehCPBLLOT;

    _strm >> _s.VehTowingType;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo*& _obj) {
  _obj = new itransport::T_ELS_VehInfo();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_VehInfo;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_VehInfo_var& itransport::T_ELS_VehInfo_var::operator=(itransport::T_ELS_VehInfo* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_VehInfo_var& itransport::T_ELS_VehInfo_var::operator=(const itransport::T_ELS_VehInfo_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_VehInfo(*_var._ptr) : 
  (itransport::T_ELS_VehInfo*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_VehInfo_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_VehInfo_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_ELS_VehInfo* itransport::T_ELS_VehInfo_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_ELS_VehInfo[_nelems];
  }
  return (::itransport::T_ELS_VehInfo *)NULL;
}

void itransport::T_ELS_VehInfo_Seq::freebuf(::itransport::T_ELS_VehInfo *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_ELS_VehInfo_Seq::T_ELS_VehInfo_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_ELS_VehInfo_Seq::T_ELS_VehInfo_Seq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::T_ELS_VehInfo *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_ELS_VehInfo_Seq::T_ELS_VehInfo_Seq(const itransport::T_ELS_VehInfo_Seq& _seq) {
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

itransport::T_ELS_VehInfo_Seq::~T_ELS_VehInfo_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_ELS_VehInfo_Seq& itransport::T_ELS_VehInfo_Seq::operator=(const itransport::T_ELS_VehInfo_Seq& _seq) {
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

void itransport::T_ELS_VehInfo_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_ELS_VehInfo *temp = allocbuf(_newlen);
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

void itransport::T_ELS_VehInfo_Seq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            T_ELS_VehInfo *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_ELS_VehInfo *itransport::T_ELS_VehInfo_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_ELS_VehInfo*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_ELS_VehInfo* itransport::T_ELS_VehInfo_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_ELS_VehInfo*)(void*)_contents;
}

::itransport::T_ELS_VehInfo& itransport::T_ELS_VehInfo_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS_VehInfo *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_ELS_VehInfo& itransport::T_ELS_VehInfo_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS_VehInfo *_null = 0; return (const ::itransport::T_ELS_VehInfo&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_ELS_VehInfo*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_ELS_VehInfo_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_ELS_VehInfo_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo_Seq_ptr& _obj) {
  _obj = new itransport::T_ELS_VehInfo_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_ELS_VehInfo_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_ELS_VehInfo_Seq_AliasHelper(const itransport::T_ELS_VehInfo_Seq& _val);
    _itransport_T_ELS_VehInfo_Seq_AliasHelper(itransport::T_ELS_VehInfo_Seq *_val);
    _itransport_T_ELS_VehInfo_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_VehInfo_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_VehInfo_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_VehInfo_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_VehInfo_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_VehInfo_Seq_AliasHelper*)helper;
      return (_itransport_T_ELS_VehInfo_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_VehInfo_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_ELS_VehInfo_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_VehInfo_Seq_AliasHelper::_itransport_T_ELS_VehInfo_Seq_AliasHelper(const itransport::T_ELS_VehInfo_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_Seq_get()),
    _data(new itransport::T_ELS_VehInfo_Seq(_val)) {}

_itransport_T_ELS_VehInfo_Seq_AliasHelper::_itransport_T_ELS_VehInfo_Seq_AliasHelper(itransport::T_ELS_VehInfo_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_Seq_get()), _data(_val) {}

_itransport_T_ELS_VehInfo_Seq_AliasHelper::_itransport_T_ELS_VehInfo_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_VehInfo_Seq_get()),
    _data(new itransport::T_ELS_VehInfo_Seq()) {}

_itransport_T_ELS_VehInfo_Seq_AliasHelper::~_itransport_T_ELS_VehInfo_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_ELS_VehInfo_Seq_AliasHelper::_helper_info = "itransport::T_ELS_VehInfo_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_VehInfo_Seq& _val) {
  _a.replace(new _itransport_T_ELS_VehInfo_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_VehInfo_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_VehInfo_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_VehInfo_Seq_AliasHelper* helper = _itransport_T_ELS_VehInfo_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_VehInfo_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_ELS_VehInfo& itransport::T_ELS_VehInfo_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_ELS_VehInfo_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_ELS_VehInfo& itransport::T_ELS_VehInfo_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_ELS_VehInfo_Seq*)_ptr)[_index];
  static const itransport::T_ELS_VehInfo_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehInfo_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehInfo_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_VehInfo_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo_Seq = _tc_T_ELS_VehInfo_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_VehInfo_Seq_get() {
  if(itransport::_tc_T_ELS_VehInfo_Seq) return itransport::_tc_T_ELS_VehInfo_Seq;

  static VISBoundContentTypeCode m__tc_T_ELS_VehInfo_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_ELS_VehInfo_get());
  VISAnyHelperManager::add(&m__tc_T_ELS_VehInfo_Seq_elem,
                           _itransport_T_ELS_VehInfo_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_ELS_VehInfo_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/T_ELS_VehInfo_Seq:1.0", "T_ELS_VehInfo_Seq",
   &m__tc_T_ELS_VehInfo_Seq_elem);
  return &s__tc_T_ELS_VehInfo_Seq;
}
class  _itransport_T_ELS_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Helper(const itransport::T_ELS& _val);
    _itransport_T_ELS_Helper(itransport::T_ELS *_val);
    _itransport_T_ELS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Helper*)helper;
      return (_itransport_T_ELS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Helper(tc);
    };

  private:
    itransport::T_ELS* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Helper::_itransport_T_ELS_Helper(const itransport::T_ELS& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_get()),
    _data(new itransport::T_ELS(_val)) {}

_itransport_T_ELS_Helper::_itransport_T_ELS_Helper(itransport::T_ELS *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_get()), _data(_val) {}

_itransport_T_ELS_Helper::_itransport_T_ELS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_get()), _data(new itransport::T_ELS()) {}

_itransport_T_ELS_Helper::~_itransport_T_ELS_Helper() { delete _data; }

const char* _itransport_T_ELS_Helper::_helper_info = "itransport::T_ELS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS& _val) {
  _a.replace(new _itransport_T_ELS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Helper* helper = _itransport_T_ELS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS = _tc_T_ELS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_get() {
  if(itransport::_tc_T_ELS) return itransport::_tc_T_ELS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS(42);
  m__tc_T_ELS.length(42);

  m__tc_T_ELS[0].name = (const char*)"ELSID";
  m__tc_T_ELS[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS[1].name = (const char*)"Detector";
  m__tc_T_ELS[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS[2].name = (const char*)"OtherDetector";
  m__tc_T_ELS[2].type = CORBA::_tc_string_get();
  m__tc_T_ELS[3].name = (const char*)"Direction";
  m__tc_T_ELS[3].type = CORBA::_tc_long_get();
  m__tc_T_ELS[4].name = (const char*)"StartDT";
  m__tc_T_ELS[4].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS[5].name = (const char*)"EndDT";
  m__tc_T_ELS[5].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS[6].name = (const char*)"UpstreamRP";
  m__tc_T_ELS[6].type = CORBA::_tc_float_get();
  m__tc_T_ELS[7].name = (const char*)"DownstreamRP";
  m__tc_T_ELS[7].type = CORBA::_tc_float_get();
  m__tc_T_ELS[8].name = (const char*)"KBUpstreamRP";
  m__tc_T_ELS[8].type = CORBA::_tc_float_get();
  m__tc_T_ELS[9].name = (const char*)"KBDownstreamRP";
  m__tc_T_ELS[9].type = CORBA::_tc_float_get();
  m__tc_T_ELS[10].name = (const char*)"Comment";
  m__tc_T_ELS[10].type = CORBA::_tc_string_get();
  m__tc_T_ELS[11].name = (const char*)"SHDir1";
  m__tc_T_ELS[11].type = CORBA::_tc_long_get();
  m__tc_T_ELS[12].name = (const char*)"Lane1Dir1";
  m__tc_T_ELS[12].type = CORBA::_tc_long_get();
  m__tc_T_ELS[13].name = (const char*)"Lane2Dir1";
  m__tc_T_ELS[13].type = CORBA::_tc_long_get();
  m__tc_T_ELS[14].name = (const char*)"Lane3Dir1";
  m__tc_T_ELS[14].type = CORBA::_tc_long_get();
  m__tc_T_ELS[15].name = (const char*)"Lane4Dir1";
  m__tc_T_ELS[15].type = CORBA::_tc_long_get();
  m__tc_T_ELS[16].name = (const char*)"Lane5Dir1";
  m__tc_T_ELS[16].type = CORBA::_tc_long_get();
  m__tc_T_ELS[17].name = (const char*)"SHDir2";
  m__tc_T_ELS[17].type = CORBA::_tc_long_get();
  m__tc_T_ELS[18].name = (const char*)"Lane1Dir2";
  m__tc_T_ELS[18].type = CORBA::_tc_long_get();
  m__tc_T_ELS[19].name = (const char*)"Lane2Dir2";
  m__tc_T_ELS[19].type = CORBA::_tc_long_get();
  m__tc_T_ELS[20].name = (const char*)"Lane3Dir2";
  m__tc_T_ELS[20].type = CORBA::_tc_long_get();
  m__tc_T_ELS[21].name = (const char*)"Lane4Dir2";
  m__tc_T_ELS[21].type = CORBA::_tc_long_get();
  m__tc_T_ELS[22].name = (const char*)"Lane5Dir2";
  m__tc_T_ELS[22].type = CORBA::_tc_long_get();
  m__tc_T_ELS[23].name = (const char*)"EventType";
  m__tc_T_ELS[23].type = CORBA::_tc_long_get();
  m__tc_T_ELS[24].name = (const char*)"EventQualif";
  m__tc_T_ELS[24].type = CORBA::_tc_long_get();
  m__tc_T_ELS[25].name = (const char*)"ExCode";
  m__tc_T_ELS[25].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS[26].name = (const char*)"CauseELS";
  m__tc_T_ELS[26].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS[27].name = (const char*)"LocType";
  m__tc_T_ELS[27].type = CORBA::_tc_long_get();
  m__tc_T_ELS[28].name = (const char*)"LocEquip";
  m__tc_T_ELS[28].type = CORBA::_tc_string_get();
  m__tc_T_ELS[29].name = (const char*)"LocCode";
  m__tc_T_ELS[29].type = CORBA::_tc_string_get();
  m__tc_T_ELS[30].name = (const char*)"Simulated";
  m__tc_T_ELS[30].type = CORBA::_tc_long_get();
  m__tc_T_ELS[31].name = (const char*)"CaptureImage";
  m__tc_T_ELS[31].type = CORBA::_tc_string_get();
  m__tc_T_ELS[32].name = (const char*)"PTZ";
  m__tc_T_ELS[32].type = CORBA::_tc_string_get();
  m__tc_T_ELS[33].name = (const char*)"Zone_ID";
  m__tc_T_ELS[33].type = CORBA::_tc_long_get();
  m__tc_T_ELS[34].name = (const char*)"IR_ID";
  m__tc_T_ELS[34].type = CORBA::_tc_long_get();
  m__tc_T_ELS[35].name = (const char*)"St_Pt_X";
  m__tc_T_ELS[35].type = CORBA::_tc_float_get();
  m__tc_T_ELS[36].name = (const char*)"St_Pt_Y";
  m__tc_T_ELS[36].type = CORBA::_tc_float_get();
  m__tc_T_ELS[37].name = (const char*)"End_Pt_X";
  m__tc_T_ELS[37].type = CORBA::_tc_float_get();
  m__tc_T_ELS[38].name = (const char*)"End_Pt_Y";
  m__tc_T_ELS[38].type = CORBA::_tc_float_get();
  m__tc_T_ELS[39].name = (const char*)"Partners";
  m__tc_T_ELS[39].type = ::itransport::_tc_T_ELS_Partner_Seq_get();
  m__tc_T_ELS[40].name = (const char*)"Vehicles";
  m__tc_T_ELS[40].type = ::itransport::_tc_T_ELS_VehInfo_Seq_get();
  m__tc_T_ELS[41].name = (const char*)"els_type";
  m__tc_T_ELS[41].type = CORBA::_tc_any_get();

  static VISNamedContainerTypeCode s__tc_T_ELS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS:1.0", "T_ELS",
    &m__tc_T_ELS);

  VISAnyHelperManager::add(&s__tc_T_ELS, _itransport_T_ELS_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS = &s__tc_T_ELS;
  return itransport::_tc_T_ELS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS& _s) {
    _strm << _s.ELSID;

    _strm << _s.Detector;

    _strm << _s.OtherDetector;

    _strm << _s.Direction;

    _strm << _s.StartDT;

    _strm << _s.EndDT;

    _strm << _s.UpstreamRP;

    _strm << _s.DownstreamRP;

    _strm << _s.KBUpstreamRP;

    _strm << _s.KBDownstreamRP;

    _strm << _s.Comment;

    _strm << _s.SHDir1;

    _strm << _s.Lane1Dir1;

    _strm << _s.Lane2Dir1;

    _strm << _s.Lane3Dir1;

    _strm << _s.Lane4Dir1;

    _strm << _s.Lane5Dir1;

    _strm << _s.SHDir2;

    _strm << _s.Lane1Dir2;

    _strm << _s.Lane2Dir2;

    _strm << _s.Lane3Dir2;

    _strm << _s.Lane4Dir2;

    _strm << _s.Lane5Dir2;

    _strm << _s.EventType;

    _strm << _s.EventQualif;

    _strm << _s.ExCode;

    _strm << _s.CauseELS;

    _strm << _s.LocType;

    _strm << _s.LocEquip;

    _strm << _s.LocCode;

    _strm << _s.Simulated;

    _strm << _s.CaptureImage;

    _strm << _s.PTZ;

    _strm << _s.Zone_ID;

    _strm << _s.IR_ID;

    _strm << _s.St_Pt_X;

    _strm << _s.St_Pt_Y;

    _strm << _s.End_Pt_X;

    _strm << _s.End_Pt_Y;

    _strm << _s.Partners;

    _strm << _s.Vehicles;

    _strm << _s.els_type;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.Detector;

    _strm >> _s.OtherDetector;

    _strm >> _s.Direction;

    _strm >> _s.StartDT;

    _strm >> _s.EndDT;

    _strm >> _s.UpstreamRP;

    _strm >> _s.DownstreamRP;

    _strm >> _s.KBUpstreamRP;

    _strm >> _s.KBDownstreamRP;

    _strm >> _s.Comment;

    _strm >> _s.SHDir1;

    _strm >> _s.Lane1Dir1;

    _strm >> _s.Lane2Dir1;

    _strm >> _s.Lane3Dir1;

    _strm >> _s.Lane4Dir1;

    _strm >> _s.Lane5Dir1;

    _strm >> _s.SHDir2;

    _strm >> _s.Lane1Dir2;

    _strm >> _s.Lane2Dir2;

    _strm >> _s.Lane3Dir2;

    _strm >> _s.Lane4Dir2;

    _strm >> _s.Lane5Dir2;

    _strm >> _s.EventType;

    _strm >> _s.EventQualif;

    _strm >> _s.ExCode;

    _strm >> _s.CauseELS;

    _strm >> _s.LocType;

    _strm >> _s.LocEquip;

    _strm >> _s.LocCode;

    _strm >> _s.Simulated;

    _strm >> _s.CaptureImage;

    _strm >> _s.PTZ;

    _strm >> _s.Zone_ID;

    _strm >> _s.IR_ID;

    _strm >> _s.St_Pt_X;

    _strm >> _s.St_Pt_Y;

    _strm >> _s.End_Pt_X;

    _strm >> _s.End_Pt_Y;

    _strm >> _s.Partners;

    _strm >> _s.Vehicles;

    _strm >> _s.els_type;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS*& _obj) {
  _obj = new itransport::T_ELS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_var& itransport::T_ELS_var::operator=(itransport::T_ELS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_var& itransport::T_ELS_var::operator=(const itransport::T_ELS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS(*_var._ptr) : 
  (itransport::T_ELS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_ELS* itransport::T_ELS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_ELS[_nelems];
  }
  return (::itransport::T_ELS *)NULL;
}

void itransport::T_ELS_Seq::freebuf(::itransport::T_ELS *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_ELS_Seq::T_ELS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_ELS_Seq::T_ELS_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_ELS *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_ELS_Seq::T_ELS_Seq(const itransport::T_ELS_Seq& _seq) {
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

itransport::T_ELS_Seq::~T_ELS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_ELS_Seq& itransport::T_ELS_Seq::operator=(const itransport::T_ELS_Seq& _seq) {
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

void itransport::T_ELS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_ELS *temp = allocbuf(_newlen);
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

void itransport::T_ELS_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_ELS *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_ELS *itransport::T_ELS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_ELS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_ELS* itransport::T_ELS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_ELS*)(void*)_contents;
}

::itransport::T_ELS& itransport::T_ELS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_ELS& itransport::T_ELS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_ELS *_null = 0; return (const ::itransport::T_ELS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_ELS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_ELS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_ELS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Seq_ptr& _obj) {
  _obj = new itransport::T_ELS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_ELS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Seq_AliasHelper(const itransport::T_ELS_Seq& _val);
    _itransport_T_ELS_Seq_AliasHelper(itransport::T_ELS_Seq *_val);
    _itransport_T_ELS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Seq_AliasHelper*)helper;
      return (_itransport_T_ELS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_ELS_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Seq_AliasHelper::_itransport_T_ELS_Seq_AliasHelper(const itransport::T_ELS_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Seq_get()),
    _data(new itransport::T_ELS_Seq(_val)) {}

_itransport_T_ELS_Seq_AliasHelper::_itransport_T_ELS_Seq_AliasHelper(itransport::T_ELS_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Seq_get()), _data(_val) {}

_itransport_T_ELS_Seq_AliasHelper::_itransport_T_ELS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Seq_get()),
    _data(new itransport::T_ELS_Seq()) {}

_itransport_T_ELS_Seq_AliasHelper::~_itransport_T_ELS_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_ELS_Seq_AliasHelper::_helper_info = "itransport::T_ELS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Seq& _val) {
  _a.replace(new _itransport_T_ELS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Seq_AliasHelper* helper = _itransport_T_ELS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_ELS& itransport::T_ELS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_ELS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_ELS& itransport::T_ELS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_ELS_Seq*)_ptr)[_index];
  static const itransport::T_ELS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Seq = _tc_T_ELS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Seq_get() {
  if(itransport::_tc_T_ELS_Seq) return itransport::_tc_T_ELS_Seq;

  static VISBoundContentTypeCode m__tc_T_ELS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_ELS_get());
  VISAnyHelperManager::add(&m__tc_T_ELS_Seq_elem,
                           _itransport_T_ELS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_ELS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Seq:1.0",
   "T_ELS_Seq", &m__tc_T_ELS_Seq_elem);
  return &s__tc_T_ELS_Seq;
}
class  _itransport_T_ELS_Accident_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Accident_Helper(const itransport::T_ELS_Accident& _val);
    _itransport_T_ELS_Accident_Helper(itransport::T_ELS_Accident *_val);
    _itransport_T_ELS_Accident_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Accident_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Accident_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Accident); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Accident_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Accident_Helper*)helper;
      return (_itransport_T_ELS_Accident_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Accident_Helper(tc);
    };

  private:
    itransport::T_ELS_Accident* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Accident_Helper::_itransport_T_ELS_Accident_Helper(const itransport::T_ELS_Accident& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Accident_get()),
    _data(new itransport::T_ELS_Accident(_val)) {}

_itransport_T_ELS_Accident_Helper::_itransport_T_ELS_Accident_Helper(itransport::T_ELS_Accident *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Accident_get()), _data(_val) {}

_itransport_T_ELS_Accident_Helper::_itransport_T_ELS_Accident_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Accident_get()),
    _data(new itransport::T_ELS_Accident()) {}

_itransport_T_ELS_Accident_Helper::~_itransport_T_ELS_Accident_Helper() { delete _data; }

const char* _itransport_T_ELS_Accident_Helper::_helper_info = "itransport::T_ELS_Accident";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Accident& _val) {
  _a.replace(new _itransport_T_ELS_Accident_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Accident& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Accident_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Accident_Helper* helper = _itransport_T_ELS_Accident_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Accident*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Accident = _tc_T_ELS_Accident_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Accident_get() {
  if(itransport::_tc_T_ELS_Accident) return itransport::_tc_T_ELS_Accident;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Accident:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Accident(11);
  m__tc_T_ELS_Accident.length(11);

  m__tc_T_ELS_Accident[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Accident[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[1].name = (const char*)"RoadState";
  m__tc_T_ELS_Accident[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[2].name = (const char*)"AccType";
  m__tc_T_ELS_Accident[2].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[3].name = (const char*)"AccTypeOther";
  m__tc_T_ELS_Accident[3].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Accident[4].name = (const char*)"NumKilled";
  m__tc_T_ELS_Accident[4].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[5].name = (const char*)"NumSeriousInjury";
  m__tc_T_ELS_Accident[5].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[6].name = (const char*)"NumSlightInjury";
  m__tc_T_ELS_Accident[6].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[7].name = (const char*)"DamageGov";
  m__tc_T_ELS_Accident[7].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Accident[8].name = (const char*)"AccDangerType";
  m__tc_T_ELS_Accident[8].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Accident[9].name = (const char*)"AccDangerOTher";
  m__tc_T_ELS_Accident[9].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Accident[10].name = (const char*)"DTRemShd";
  m__tc_T_ELS_Accident[10].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Accident(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Accident:1.0", "T_ELS_Accident",
    &m__tc_T_ELS_Accident);

  VISAnyHelperManager::add(&s__tc_T_ELS_Accident, _itransport_T_ELS_Accident_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Accident = &s__tc_T_ELS_Accident;
  return itransport::_tc_T_ELS_Accident;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Accident::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Accident::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Accident& _s) {
    _strm << _s.ELSID;

    _strm << _s.RoadState;

    _strm << _s.AccType;

    _strm << _s.AccTypeOther;

    _strm << _s.NumKilled;

    _strm << _s.NumSeriousInjury;

    _strm << _s.NumSlightInjury;

    _strm << _s.DamageGov;

    _strm << _s.AccDangerType;

    _strm << _s.AccDangerOTher;

    _strm << _s.DTRemShd;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Accident& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.RoadState;

    _strm >> _s.AccType;

    _strm >> _s.AccTypeOther;

    _strm >> _s.NumKilled;

    _strm >> _s.NumSeriousInjury;

    _strm >> _s.NumSlightInjury;

    _strm >> _s.DamageGov;

    _strm >> _s.AccDangerType;

    _strm >> _s.AccDangerOTher;

    _strm >> _s.DTRemShd;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Accident* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Accident*& _obj) {
  _obj = new itransport::T_ELS_Accident();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Accident_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Accident_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Accident;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Accident_var& itransport::T_ELS_Accident_var::operator=(itransport::T_ELS_Accident* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Accident_var& itransport::T_ELS_Accident_var::operator=(const itransport::T_ELS_Accident_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Accident(*_var._ptr) : 
  (itransport::T_ELS_Accident*)NULL;
  return *this;
}
class  _itransport_T_ELS_Roadwork_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Roadwork_Helper(const itransport::T_ELS_Roadwork& _val);
    _itransport_T_ELS_Roadwork_Helper(itransport::T_ELS_Roadwork *_val);
    _itransport_T_ELS_Roadwork_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Roadwork_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Roadwork_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Roadwork); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Roadwork_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Roadwork_Helper*)helper;
      return (_itransport_T_ELS_Roadwork_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Roadwork_Helper(tc);
    };

  private:
    itransport::T_ELS_Roadwork* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Roadwork_Helper::_itransport_T_ELS_Roadwork_Helper(const itransport::T_ELS_Roadwork& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadwork_get()),
    _data(new itransport::T_ELS_Roadwork(_val)) {}

_itransport_T_ELS_Roadwork_Helper::_itransport_T_ELS_Roadwork_Helper(itransport::T_ELS_Roadwork *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadwork_get()), _data(_val) {}

_itransport_T_ELS_Roadwork_Helper::_itransport_T_ELS_Roadwork_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadwork_get()),
    _data(new itransport::T_ELS_Roadwork()) {}

_itransport_T_ELS_Roadwork_Helper::~_itransport_T_ELS_Roadwork_Helper() { delete _data; }

const char* _itransport_T_ELS_Roadwork_Helper::_helper_info = "itransport::T_ELS_Roadwork";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Roadwork& _val) {
  _a.replace(new _itransport_T_ELS_Roadwork_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Roadwork& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Roadwork_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Roadwork_Helper* helper = _itransport_T_ELS_Roadwork_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Roadwork*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadwork = _tc_T_ELS_Roadwork_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Roadwork_get() {
  if(itransport::_tc_T_ELS_Roadwork) return itransport::_tc_T_ELS_Roadwork;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Roadwork:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Roadwork(9);
  m__tc_T_ELS_Roadwork.length(9);

  m__tc_T_ELS_Roadwork[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Roadwork[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Roadwork[1].name = (const char*)"Permit";
  m__tc_T_ELS_Roadwork[1].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[2].name = (const char*)"Contractor";
  m__tc_T_ELS_Roadwork[2].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[3].name = (const char*)"Supervisor";
  m__tc_T_ELS_Roadwork[3].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[4].name = (const char*)"Handphone";
  m__tc_T_ELS_Roadwork[4].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[5].name = (const char*)"RoadworkType";
  m__tc_T_ELS_Roadwork[5].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Roadwork[6].name = (const char*)"MaintComment";
  m__tc_T_ELS_Roadwork[6].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[7].name = (const char*)"RepairComment";
  m__tc_T_ELS_Roadwork[7].type = CORBA::_tc_string_get();
  m__tc_T_ELS_Roadwork[8].name = (const char*)"TypeOther";
  m__tc_T_ELS_Roadwork[8].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Roadwork(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Roadwork:1.0", "T_ELS_Roadwork",
    &m__tc_T_ELS_Roadwork);

  VISAnyHelperManager::add(&s__tc_T_ELS_Roadwork, _itransport_T_ELS_Roadwork_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Roadwork = &s__tc_T_ELS_Roadwork;
  return itransport::_tc_T_ELS_Roadwork;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Roadwork::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Roadwork::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadwork& _s) {
    _strm << _s.ELSID;

    _strm << _s.Permit;

    _strm << _s.Contractor;

    _strm << _s.Supervisor;

    _strm << _s.Handphone;

    _strm << _s.RoadworkType;

    _strm << _s.MaintComment;

    _strm << _s.RepairComment;

    _strm << _s.TypeOther;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadwork& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.Permit;

    _strm >> _s.Contractor;

    _strm >> _s.Supervisor;

    _strm >> _s.Handphone;

    _strm >> _s.RoadworkType;

    _strm >> _s.MaintComment;

    _strm >> _s.RepairComment;

    _strm >> _s.TypeOther;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadwork* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadwork*& _obj) {
  _obj = new itransport::T_ELS_Roadwork();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadwork_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadwork_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Roadwork;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Roadwork_var& itransport::T_ELS_Roadwork_var::operator=(itransport::T_ELS_Roadwork* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Roadwork_var& itransport::T_ELS_Roadwork_var::operator=(const itransport::T_ELS_Roadwork_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Roadwork(*_var._ptr) : 
  (itransport::T_ELS_Roadwork*)NULL;
  return *this;
}
class  _itransport_T_ELS_VehicleBreakdown_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_VehicleBreakdown_Helper(const itransport::T_ELS_VehicleBreakdown& _val);
    _itransport_T_ELS_VehicleBreakdown_Helper(itransport::T_ELS_VehicleBreakdown *_val);
    _itransport_T_ELS_VehicleBreakdown_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_VehicleBreakdown_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_VehicleBreakdown_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_VehicleBreakdown); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_VehicleBreakdown_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_VehicleBreakdown_Helper*)helper;
      return (_itransport_T_ELS_VehicleBreakdown_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_VehicleBreakdown_Helper(tc);
    };

  private:
    itransport::T_ELS_VehicleBreakdown* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_VehicleBreakdown_Helper::_itransport_T_ELS_VehicleBreakdown_Helper(const itransport::T_ELS_VehicleBreakdown& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehicleBreakdown_get()),
    _data(new itransport::T_ELS_VehicleBreakdown(_val)) {}

_itransport_T_ELS_VehicleBreakdown_Helper::_itransport_T_ELS_VehicleBreakdown_Helper(itransport::T_ELS_VehicleBreakdown *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_VehicleBreakdown_get()), _data(_val) {}

_itransport_T_ELS_VehicleBreakdown_Helper::_itransport_T_ELS_VehicleBreakdown_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_VehicleBreakdown_get()),
    _data(new itransport::T_ELS_VehicleBreakdown()) {}

_itransport_T_ELS_VehicleBreakdown_Helper::~_itransport_T_ELS_VehicleBreakdown_Helper() { delete _data; }

const char* _itransport_T_ELS_VehicleBreakdown_Helper::_helper_info = "itransport::T_ELS_VehicleBreakdown";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_VehicleBreakdown& _val) {
  _a.replace(new _itransport_T_ELS_VehicleBreakdown_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_VehicleBreakdown& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_VehicleBreakdown_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_VehicleBreakdown_Helper* helper = _itransport_T_ELS_VehicleBreakdown_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_VehicleBreakdown*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_VehicleBreakdown = _tc_T_ELS_VehicleBreakdown_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_VehicleBreakdown_get() {
  if(itransport::_tc_T_ELS_VehicleBreakdown) return itransport::_tc_T_ELS_VehicleBreakdown;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_VehicleBreakdown:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_VehicleBreakdown(7);
  m__tc_T_ELS_VehicleBreakdown.length(7);

  m__tc_T_ELS_VehicleBreakdown[0].name = (const char*)"ELSID";
  m__tc_T_ELS_VehicleBreakdown[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehicleBreakdown[1].name = (const char*)"BreakType";
  m__tc_T_ELS_VehicleBreakdown[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehicleBreakdown[2].name = (const char*)"BreakTypeOther";
  m__tc_T_ELS_VehicleBreakdown[2].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehicleBreakdown[3].name = (const char*)"DangerType";
  m__tc_T_ELS_VehicleBreakdown[3].type = CORBA::_tc_long_get();
  m__tc_T_ELS_VehicleBreakdown[4].name = (const char*)"DangerTypeOther";
  m__tc_T_ELS_VehicleBreakdown[4].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehicleBreakdown[5].name = (const char*)"DamageVeh";
  m__tc_T_ELS_VehicleBreakdown[5].type = CORBA::_tc_string_get();
  m__tc_T_ELS_VehicleBreakdown[6].name = (const char*)"DTRemShd";
  m__tc_T_ELS_VehicleBreakdown[6].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_VehicleBreakdown(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_VehicleBreakdown:1.0", "T_ELS_VehicleBreakdown",
    &m__tc_T_ELS_VehicleBreakdown);

  VISAnyHelperManager::add(&s__tc_T_ELS_VehicleBreakdown, _itransport_T_ELS_VehicleBreakdown_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_VehicleBreakdown = &s__tc_T_ELS_VehicleBreakdown;
  return itransport::_tc_T_ELS_VehicleBreakdown;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_VehicleBreakdown::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_VehicleBreakdown::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehicleBreakdown& _s) {
    _strm << _s.ELSID;

    _strm << _s.BreakType;

    _strm << _s.BreakTypeOther;

    _strm << _s.DangerType;

    _strm << _s.DangerTypeOther;

    _strm << _s.DamageVeh;

    _strm << _s.DTRemShd;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehicleBreakdown& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.BreakType;

    _strm >> _s.BreakTypeOther;

    _strm >> _s.DangerType;

    _strm >> _s.DangerTypeOther;

    _strm >> _s.DamageVeh;

    _strm >> _s.DTRemShd;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehicleBreakdown* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehicleBreakdown*& _obj) {
  _obj = new itransport::T_ELS_VehicleBreakdown();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_VehicleBreakdown_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_VehicleBreakdown_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_VehicleBreakdown;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_VehicleBreakdown_var& itransport::T_ELS_VehicleBreakdown_var::operator=(itransport::T_ELS_VehicleBreakdown* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_VehicleBreakdown_var& itransport::T_ELS_VehicleBreakdown_var::operator=(const itransport::T_ELS_VehicleBreakdown_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_VehicleBreakdown(*_var._ptr) : 
  (itransport::T_ELS_VehicleBreakdown*)NULL;
  return *this;
}
class  _itransport_T_ELS_UnattendedVehicle_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_UnattendedVehicle_Helper(const itransport::T_ELS_UnattendedVehicle& _val);
    _itransport_T_ELS_UnattendedVehicle_Helper(itransport::T_ELS_UnattendedVehicle *_val);
    _itransport_T_ELS_UnattendedVehicle_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_UnattendedVehicle_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_UnattendedVehicle_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_UnattendedVehicle); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_UnattendedVehicle_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_UnattendedVehicle_Helper*)helper;
      return (_itransport_T_ELS_UnattendedVehicle_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_UnattendedVehicle_Helper(tc);
    };

  private:
    itransport::T_ELS_UnattendedVehicle* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_UnattendedVehicle_Helper::_itransport_T_ELS_UnattendedVehicle_Helper(const itransport::T_ELS_UnattendedVehicle& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_UnattendedVehicle_get()),
    _data(new itransport::T_ELS_UnattendedVehicle(_val)) {}

_itransport_T_ELS_UnattendedVehicle_Helper::_itransport_T_ELS_UnattendedVehicle_Helper(itransport::T_ELS_UnattendedVehicle *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_UnattendedVehicle_get()), _data(_val) {}

_itransport_T_ELS_UnattendedVehicle_Helper::_itransport_T_ELS_UnattendedVehicle_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_UnattendedVehicle_get()),
    _data(new itransport::T_ELS_UnattendedVehicle()) {}

_itransport_T_ELS_UnattendedVehicle_Helper::~_itransport_T_ELS_UnattendedVehicle_Helper() { delete _data; }

const char* _itransport_T_ELS_UnattendedVehicle_Helper::_helper_info = "itransport::T_ELS_UnattendedVehicle";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_UnattendedVehicle& _val) {
  _a.replace(new _itransport_T_ELS_UnattendedVehicle_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_UnattendedVehicle& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_UnattendedVehicle_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_UnattendedVehicle_Helper* helper = _itransport_T_ELS_UnattendedVehicle_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_UnattendedVehicle*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_UnattendedVehicle = _tc_T_ELS_UnattendedVehicle_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_UnattendedVehicle_get() {
  if(itransport::_tc_T_ELS_UnattendedVehicle) return itransport::_tc_T_ELS_UnattendedVehicle;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_UnattendedVehicle:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_UnattendedVehicle(9);
  m__tc_T_ELS_UnattendedVehicle.length(9);

  m__tc_T_ELS_UnattendedVehicle[0].name = (const char*)"ELSID";
  m__tc_T_ELS_UnattendedVehicle[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_UnattendedVehicle[1].name = (const char*)"Valuables";
  m__tc_T_ELS_UnattendedVehicle[1].type = CORBA::_tc_string_get();
  m__tc_T_ELS_UnattendedVehicle[2].name = (const char*)"Clearance";
  m__tc_T_ELS_UnattendedVehicle[2].type = CORBA::_tc_long_get();
  m__tc_T_ELS_UnattendedVehicle[3].name = (const char*)"TPID";
  m__tc_T_ELS_UnattendedVehicle[3].type = CORBA::_tc_string_get();
  m__tc_T_ELS_UnattendedVehicle[4].name = (const char*)"DangerType";
  m__tc_T_ELS_UnattendedVehicle[4].type = CORBA::_tc_long_get();
  m__tc_T_ELS_UnattendedVehicle[5].name = (const char*)"DangerTypeOther";
  m__tc_T_ELS_UnattendedVehicle[5].type = CORBA::_tc_string_get();
  m__tc_T_ELS_UnattendedVehicle[6].name = (const char*)"Others";
  m__tc_T_ELS_UnattendedVehicle[6].type = CORBA::_tc_string_get();
  m__tc_T_ELS_UnattendedVehicle[7].name = (const char*)"DamGov";
  m__tc_T_ELS_UnattendedVehicle[7].type = CORBA::_tc_string_get();
  m__tc_T_ELS_UnattendedVehicle[8].name = (const char*)"DTRemShd";
  m__tc_T_ELS_UnattendedVehicle[8].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_UnattendedVehicle(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_UnattendedVehicle:1.0", "T_ELS_UnattendedVehicle",
    &m__tc_T_ELS_UnattendedVehicle);

  VISAnyHelperManager::add(&s__tc_T_ELS_UnattendedVehicle, _itransport_T_ELS_UnattendedVehicle_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_UnattendedVehicle = &s__tc_T_ELS_UnattendedVehicle;
  return itransport::_tc_T_ELS_UnattendedVehicle;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_UnattendedVehicle::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_UnattendedVehicle::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_UnattendedVehicle& _s) {
    _strm << _s.ELSID;

    _strm << _s.Valuables;

    _strm << _s.Clearance;

    _strm << _s.TPID;

    _strm << _s.DangerType;

    _strm << _s.DangerTypeOther;

    _strm << _s.Others;

    _strm << _s.DamGov;

    _strm << _s.DTRemShd;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_UnattendedVehicle& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.Valuables;

    _strm >> _s.Clearance;

    _strm >> _s.TPID;

    _strm >> _s.DangerType;

    _strm >> _s.DangerTypeOther;

    _strm >> _s.Others;

    _strm >> _s.DamGov;

    _strm >> _s.DTRemShd;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_UnattendedVehicle* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_UnattendedVehicle*& _obj) {
  _obj = new itransport::T_ELS_UnattendedVehicle();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_UnattendedVehicle_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_UnattendedVehicle_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_UnattendedVehicle;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_UnattendedVehicle_var& itransport::T_ELS_UnattendedVehicle_var::operator=(itransport::T_ELS_UnattendedVehicle* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_UnattendedVehicle_var& itransport::T_ELS_UnattendedVehicle_var::operator=(const itransport::T_ELS_UnattendedVehicle_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_UnattendedVehicle(*_var._ptr) : 
  (itransport::T_ELS_UnattendedVehicle*)NULL;
  return *this;
}
class  _itransport_T_ELS_Weather_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Weather_Helper(const itransport::T_ELS_Weather& _val);
    _itransport_T_ELS_Weather_Helper(itransport::T_ELS_Weather *_val);
    _itransport_T_ELS_Weather_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Weather_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Weather_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Weather); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Weather_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Weather_Helper*)helper;
      return (_itransport_T_ELS_Weather_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Weather_Helper(tc);
    };

  private:
    itransport::T_ELS_Weather* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Weather_Helper::_itransport_T_ELS_Weather_Helper(const itransport::T_ELS_Weather& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Weather_get()),
    _data(new itransport::T_ELS_Weather(_val)) {}

_itransport_T_ELS_Weather_Helper::_itransport_T_ELS_Weather_Helper(itransport::T_ELS_Weather *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Weather_get()), _data(_val) {}

_itransport_T_ELS_Weather_Helper::_itransport_T_ELS_Weather_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Weather_get()),
    _data(new itransport::T_ELS_Weather()) {}

_itransport_T_ELS_Weather_Helper::~_itransport_T_ELS_Weather_Helper() { delete _data; }

const char* _itransport_T_ELS_Weather_Helper::_helper_info = "itransport::T_ELS_Weather";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Weather& _val) {
  _a.replace(new _itransport_T_ELS_Weather_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Weather& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Weather_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Weather_Helper* helper = _itransport_T_ELS_Weather_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Weather*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Weather = _tc_T_ELS_Weather_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Weather_get() {
  if(itransport::_tc_T_ELS_Weather) return itransport::_tc_T_ELS_Weather;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Weather:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Weather(5);
  m__tc_T_ELS_Weather.length(5);

  m__tc_T_ELS_Weather[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Weather[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Weather[1].name = (const char*)"Condition";
  m__tc_T_ELS_Weather[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Weather[2].name = (const char*)"Event";
  m__tc_T_ELS_Weather[2].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Weather[3].name = (const char*)"Opinion";
  m__tc_T_ELS_Weather[3].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Weather[4].name = (const char*)"Visibility";
  m__tc_T_ELS_Weather[4].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Weather(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Weather:1.0", "T_ELS_Weather",
    &m__tc_T_ELS_Weather);

  VISAnyHelperManager::add(&s__tc_T_ELS_Weather, _itransport_T_ELS_Weather_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Weather = &s__tc_T_ELS_Weather;
  return itransport::_tc_T_ELS_Weather;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Weather::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Weather::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Weather& _s) {
    _strm << _s.ELSID;

    _strm << _s.Condition;

    _strm << _s.Event;

    _strm << _s.Opinion;

    _strm << _s.Visibility;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Weather& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.Condition;

    _strm >> _s.Event;

    _strm >> _s.Opinion;

    _strm >> _s.Visibility;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Weather* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Weather*& _obj) {
  _obj = new itransport::T_ELS_Weather();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Weather_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Weather_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Weather;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Weather_var& itransport::T_ELS_Weather_var::operator=(itransport::T_ELS_Weather* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Weather_var& itransport::T_ELS_Weather_var::operator=(const itransport::T_ELS_Weather_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Weather(*_var._ptr) : 
  (itransport::T_ELS_Weather*)NULL;
  return *this;
}
class  _itransport_T_ELS_Obstacle_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Obstacle_Helper(const itransport::T_ELS_Obstacle& _val);
    _itransport_T_ELS_Obstacle_Helper(itransport::T_ELS_Obstacle *_val);
    _itransport_T_ELS_Obstacle_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Obstacle_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Obstacle_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Obstacle); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Obstacle_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Obstacle_Helper*)helper;
      return (_itransport_T_ELS_Obstacle_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Obstacle_Helper(tc);
    };

  private:
    itransport::T_ELS_Obstacle* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Obstacle_Helper::_itransport_T_ELS_Obstacle_Helper(const itransport::T_ELS_Obstacle& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Obstacle_get()),
    _data(new itransport::T_ELS_Obstacle(_val)) {}

_itransport_T_ELS_Obstacle_Helper::_itransport_T_ELS_Obstacle_Helper(itransport::T_ELS_Obstacle *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Obstacle_get()), _data(_val) {}

_itransport_T_ELS_Obstacle_Helper::_itransport_T_ELS_Obstacle_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Obstacle_get()),
    _data(new itransport::T_ELS_Obstacle()) {}

_itransport_T_ELS_Obstacle_Helper::~_itransport_T_ELS_Obstacle_Helper() { delete _data; }

const char* _itransport_T_ELS_Obstacle_Helper::_helper_info = "itransport::T_ELS_Obstacle";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Obstacle& _val) {
  _a.replace(new _itransport_T_ELS_Obstacle_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Obstacle& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Obstacle_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Obstacle_Helper* helper = _itransport_T_ELS_Obstacle_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Obstacle*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Obstacle = _tc_T_ELS_Obstacle_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Obstacle_get() {
  if(itransport::_tc_T_ELS_Obstacle) return itransport::_tc_T_ELS_Obstacle;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Obstacle:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Obstacle(4);
  m__tc_T_ELS_Obstacle.length(4);

  m__tc_T_ELS_Obstacle[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Obstacle[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Obstacle[1].name = (const char*)"ObjectType";
  m__tc_T_ELS_Obstacle[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_Obstacle[2].name = (const char*)"RemovalDT";
  m__tc_T_ELS_Obstacle[2].type = CORBA::_tc_longlong_get();
  m__tc_T_ELS_Obstacle[3].name = (const char*)"Other";
  m__tc_T_ELS_Obstacle[3].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Obstacle(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Obstacle:1.0", "T_ELS_Obstacle",
    &m__tc_T_ELS_Obstacle);

  VISAnyHelperManager::add(&s__tc_T_ELS_Obstacle, _itransport_T_ELS_Obstacle_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Obstacle = &s__tc_T_ELS_Obstacle;
  return itransport::_tc_T_ELS_Obstacle;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Obstacle::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Obstacle::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Obstacle& _s) {
    _strm << _s.ELSID;

    _strm << _s.ObjectType;

    _strm << _s.RemovalDT;

    _strm << _s.Other;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Obstacle& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.ObjectType;

    _strm >> _s.RemovalDT;

    _strm >> _s.Other;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Obstacle* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Obstacle*& _obj) {
  _obj = new itransport::T_ELS_Obstacle();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Obstacle_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Obstacle_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Obstacle;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Obstacle_var& itransport::T_ELS_Obstacle_var::operator=(itransport::T_ELS_Obstacle* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Obstacle_var& itransport::T_ELS_Obstacle_var::operator=(const itransport::T_ELS_Obstacle_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Obstacle(*_var._ptr) : 
  (itransport::T_ELS_Obstacle*)NULL;
  return *this;
}
class  _itransport_T_ELS_SlowTraffic_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_SlowTraffic_Helper(const itransport::T_ELS_SlowTraffic& _val);
    _itransport_T_ELS_SlowTraffic_Helper(itransport::T_ELS_SlowTraffic *_val);
    _itransport_T_ELS_SlowTraffic_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_SlowTraffic_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_SlowTraffic_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_SlowTraffic); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_SlowTraffic_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_SlowTraffic_Helper*)helper;
      return (_itransport_T_ELS_SlowTraffic_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_SlowTraffic_Helper(tc);
    };

  private:
    itransport::T_ELS_SlowTraffic* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_SlowTraffic_Helper::_itransport_T_ELS_SlowTraffic_Helper(const itransport::T_ELS_SlowTraffic& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_SlowTraffic_get()),
    _data(new itransport::T_ELS_SlowTraffic(_val)) {}

_itransport_T_ELS_SlowTraffic_Helper::_itransport_T_ELS_SlowTraffic_Helper(itransport::T_ELS_SlowTraffic *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_SlowTraffic_get()), _data(_val) {}

_itransport_T_ELS_SlowTraffic_Helper::_itransport_T_ELS_SlowTraffic_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_SlowTraffic_get()),
    _data(new itransport::T_ELS_SlowTraffic()) {}

_itransport_T_ELS_SlowTraffic_Helper::~_itransport_T_ELS_SlowTraffic_Helper() { delete _data; }

const char* _itransport_T_ELS_SlowTraffic_Helper::_helper_info = "itransport::T_ELS_SlowTraffic";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_SlowTraffic& _val) {
  _a.replace(new _itransport_T_ELS_SlowTraffic_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_SlowTraffic& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_SlowTraffic_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_SlowTraffic_Helper* helper = _itransport_T_ELS_SlowTraffic_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_SlowTraffic*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_SlowTraffic = _tc_T_ELS_SlowTraffic_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_SlowTraffic_get() {
  if(itransport::_tc_T_ELS_SlowTraffic) return itransport::_tc_T_ELS_SlowTraffic;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_SlowTraffic:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_SlowTraffic(3);
  m__tc_T_ELS_SlowTraffic.length(3);

  m__tc_T_ELS_SlowTraffic[0].name = (const char*)"ELSID";
  m__tc_T_ELS_SlowTraffic[0].type = CORBA::_tc_long_get();
  m__tc_T_ELS_SlowTraffic[1].name = (const char*)"TrafficState";
  m__tc_T_ELS_SlowTraffic[1].type = CORBA::_tc_long_get();
  m__tc_T_ELS_SlowTraffic[2].name = (const char*)"CongestionLength";
  m__tc_T_ELS_SlowTraffic[2].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_SlowTraffic(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_SlowTraffic:1.0", "T_ELS_SlowTraffic",
    &m__tc_T_ELS_SlowTraffic);

  VISAnyHelperManager::add(&s__tc_T_ELS_SlowTraffic, _itransport_T_ELS_SlowTraffic_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_SlowTraffic = &s__tc_T_ELS_SlowTraffic;
  return itransport::_tc_T_ELS_SlowTraffic;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_SlowTraffic::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_SlowTraffic::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_SlowTraffic& _s) {
    _strm << _s.ELSID;

    _strm << _s.TrafficState;

    _strm << _s.CongestionLength;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_SlowTraffic& _s) {
    _strm >> _s.ELSID;

    _strm >> _s.TrafficState;

    _strm >> _s.CongestionLength;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_SlowTraffic* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_SlowTraffic*& _obj) {
  _obj = new itransport::T_ELS_SlowTraffic();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_SlowTraffic_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_SlowTraffic_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_SlowTraffic;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_SlowTraffic_var& itransport::T_ELS_SlowTraffic_var::operator=(itransport::T_ELS_SlowTraffic* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_SlowTraffic_var& itransport::T_ELS_SlowTraffic_var::operator=(const itransport::T_ELS_SlowTraffic_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_SlowTraffic(*_var._ptr) : 
  (itransport::T_ELS_SlowTraffic*)NULL;
  return *this;
}
class  _itransport_T_ELS_Roadblock_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Roadblock_Helper(const itransport::T_ELS_Roadblock& _val);
    _itransport_T_ELS_Roadblock_Helper(itransport::T_ELS_Roadblock *_val);
    _itransport_T_ELS_Roadblock_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Roadblock_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Roadblock_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Roadblock); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Roadblock_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Roadblock_Helper*)helper;
      return (_itransport_T_ELS_Roadblock_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Roadblock_Helper(tc);
    };

  private:
    itransport::T_ELS_Roadblock* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Roadblock_Helper::_itransport_T_ELS_Roadblock_Helper(const itransport::T_ELS_Roadblock& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadblock_get()),
    _data(new itransport::T_ELS_Roadblock(_val)) {}

_itransport_T_ELS_Roadblock_Helper::_itransport_T_ELS_Roadblock_Helper(itransport::T_ELS_Roadblock *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadblock_get()), _data(_val) {}

_itransport_T_ELS_Roadblock_Helper::_itransport_T_ELS_Roadblock_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Roadblock_get()),
    _data(new itransport::T_ELS_Roadblock()) {}

_itransport_T_ELS_Roadblock_Helper::~_itransport_T_ELS_Roadblock_Helper() { delete _data; }

const char* _itransport_T_ELS_Roadblock_Helper::_helper_info = "itransport::T_ELS_Roadblock";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Roadblock& _val) {
  _a.replace(new _itransport_T_ELS_Roadblock_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Roadblock& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Roadblock_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Roadblock_Helper* helper = _itransport_T_ELS_Roadblock_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Roadblock*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadblock = _tc_T_ELS_Roadblock_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Roadblock_get() {
  if(itransport::_tc_T_ELS_Roadblock) return itransport::_tc_T_ELS_Roadblock;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Roadblock:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Roadblock(1);
  m__tc_T_ELS_Roadblock.length(1);

  m__tc_T_ELS_Roadblock[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Roadblock[0].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Roadblock(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Roadblock:1.0", "T_ELS_Roadblock",
    &m__tc_T_ELS_Roadblock);

  VISAnyHelperManager::add(&s__tc_T_ELS_Roadblock, _itransport_T_ELS_Roadblock_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Roadblock = &s__tc_T_ELS_Roadblock;
  return itransport::_tc_T_ELS_Roadblock;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Roadblock::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Roadblock::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadblock& _s) {
    _strm << _s.ELSID;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadblock& _s) {
    _strm >> _s.ELSID;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadblock* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadblock*& _obj) {
  _obj = new itransport::T_ELS_Roadblock();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Roadblock_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Roadblock_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Roadblock;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Roadblock_var& itransport::T_ELS_Roadblock_var::operator=(itransport::T_ELS_Roadblock* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Roadblock_var& itransport::T_ELS_Roadblock_var::operator=(const itransport::T_ELS_Roadblock_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Roadblock(*_var._ptr) : 
  (itransport::T_ELS_Roadblock*)NULL;
  return *this;
}
class  _itransport_T_ELS_Misc_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Misc_Helper(const itransport::T_ELS_Misc& _val);
    _itransport_T_ELS_Misc_Helper(itransport::T_ELS_Misc *_val);
    _itransport_T_ELS_Misc_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Misc_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Misc_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Misc); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Misc_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Misc_Helper*)helper;
      return (_itransport_T_ELS_Misc_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Misc_Helper(tc);
    };

  private:
    itransport::T_ELS_Misc* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Misc_Helper::_itransport_T_ELS_Misc_Helper(const itransport::T_ELS_Misc& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Misc_get()),
    _data(new itransport::T_ELS_Misc(_val)) {}

_itransport_T_ELS_Misc_Helper::_itransport_T_ELS_Misc_Helper(itransport::T_ELS_Misc *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Misc_get()), _data(_val) {}

_itransport_T_ELS_Misc_Helper::_itransport_T_ELS_Misc_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Misc_get()),
    _data(new itransport::T_ELS_Misc()) {}

_itransport_T_ELS_Misc_Helper::~_itransport_T_ELS_Misc_Helper() { delete _data; }

const char* _itransport_T_ELS_Misc_Helper::_helper_info = "itransport::T_ELS_Misc";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Misc& _val) {
  _a.replace(new _itransport_T_ELS_Misc_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Misc& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Misc_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Misc_Helper* helper = _itransport_T_ELS_Misc_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Misc*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Misc = _tc_T_ELS_Misc_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Misc_get() {
  if(itransport::_tc_T_ELS_Misc) return itransport::_tc_T_ELS_Misc;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Misc:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Misc(1);
  m__tc_T_ELS_Misc.length(1);

  m__tc_T_ELS_Misc[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Misc[0].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Misc(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Misc:1.0", "T_ELS_Misc",
    &m__tc_T_ELS_Misc);

  VISAnyHelperManager::add(&s__tc_T_ELS_Misc, _itransport_T_ELS_Misc_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Misc = &s__tc_T_ELS_Misc;
  return itransport::_tc_T_ELS_Misc;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Misc::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Misc::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Misc& _s) {
    _strm << _s.ELSID;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Misc& _s) {
    _strm >> _s.ELSID;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Misc* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Misc*& _obj) {
  _obj = new itransport::T_ELS_Misc();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Misc_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Misc_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Misc;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Misc_var& itransport::T_ELS_Misc_var::operator=(itransport::T_ELS_Misc* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Misc_var& itransport::T_ELS_Misc_var::operator=(const itransport::T_ELS_Misc_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Misc(*_var._ptr) : 
  (itransport::T_ELS_Misc*)NULL;
  return *this;
}
class  _itransport_T_ELS_Diversion_Helper : public VISAnyHelper {
  public:
    _itransport_T_ELS_Diversion_Helper(const itransport::T_ELS_Diversion& _val);
    _itransport_T_ELS_Diversion_Helper(itransport::T_ELS_Diversion *_val);
    _itransport_T_ELS_Diversion_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_ELS_Diversion_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_ELS_Diversion_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_ELS_Diversion); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_ELS_Diversion_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_ELS_Diversion_Helper*)helper;
      return (_itransport_T_ELS_Diversion_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_ELS_Diversion_Helper(tc);
    };

  private:
    itransport::T_ELS_Diversion* _data;
    static const char* _helper_info;
};

_itransport_T_ELS_Diversion_Helper::_itransport_T_ELS_Diversion_Helper(const itransport::T_ELS_Diversion& _val)
  : VISAnyHelper(itransport::_tc_T_ELS_Diversion_get()),
    _data(new itransport::T_ELS_Diversion(_val)) {}

_itransport_T_ELS_Diversion_Helper::_itransport_T_ELS_Diversion_Helper(itransport::T_ELS_Diversion *_val)
  : VISAnyHelper(itransport::_tc_T_ELS_Diversion_get()), _data(_val) {}

_itransport_T_ELS_Diversion_Helper::_itransport_T_ELS_Diversion_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_ELS_Diversion_get()),
    _data(new itransport::T_ELS_Diversion()) {}

_itransport_T_ELS_Diversion_Helper::~_itransport_T_ELS_Diversion_Helper() { delete _data; }

const char* _itransport_T_ELS_Diversion_Helper::_helper_info = "itransport::T_ELS_Diversion";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_ELS_Diversion& _val) {
  _a.replace(new _itransport_T_ELS_Diversion_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_ELS_Diversion& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_ELS_Diversion_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_ELS_Diversion_Helper* helper = _itransport_T_ELS_Diversion_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_ELS_Diversion*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_ELS_Diversion = _tc_T_ELS_Diversion_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_ELS_Diversion_get() {
  if(itransport::_tc_T_ELS_Diversion) return itransport::_tc_T_ELS_Diversion;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_ELS_Diversion:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_ELS_Diversion(1);
  m__tc_T_ELS_Diversion.length(1);

  m__tc_T_ELS_Diversion[0].name = (const char*)"ELSID";
  m__tc_T_ELS_Diversion[0].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_T_ELS_Diversion(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_ELS_Diversion:1.0", "T_ELS_Diversion",
    &m__tc_T_ELS_Diversion);

  VISAnyHelperManager::add(&s__tc_T_ELS_Diversion, _itransport_T_ELS_Diversion_Helper::factory);

  s_init = 0;
  itransport::_tc_T_ELS_Diversion = &s__tc_T_ELS_Diversion;
  return itransport::_tc_T_ELS_Diversion;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_ELS_Diversion::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_ELS_Diversion::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Diversion& _s) {
    _strm << _s.ELSID;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Diversion& _s) {
    _strm >> _s.ELSID;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Diversion* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Diversion*& _obj) {
  _obj = new itransport::T_ELS_Diversion();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_ELS_Diversion_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_ELS_Diversion_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_ELS_Diversion;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_ELS_Diversion_var& itransport::T_ELS_Diversion_var::operator=(itransport::T_ELS_Diversion* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_ELS_Diversion_var& itransport::T_ELS_Diversion_var::operator=(const itransport::T_ELS_Diversion_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_ELS_Diversion(*_var._ptr) : 
  (itransport::T_ELS_Diversion*)NULL;
  return *this;
}
class  _itransport_T_TID_Helper : public VISAnyHelper {
  public:
    _itransport_T_TID_Helper(const itransport::T_TID& _val);
    _itransport_T_TID_Helper(itransport::T_TID *_val);
    _itransport_T_TID_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TID_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TID_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TID); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TID_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TID_Helper*)helper;
      return (_itransport_T_TID_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TID_Helper(tc);
    };

  private:
    itransport::T_TID* _data;
    static const char* _helper_info;
};

_itransport_T_TID_Helper::_itransport_T_TID_Helper(const itransport::T_TID& _val)
  : VISAnyHelper(itransport::_tc_T_TID_get()),
    _data(new itransport::T_TID(_val)) {}

_itransport_T_TID_Helper::_itransport_T_TID_Helper(itransport::T_TID *_val)
  : VISAnyHelper(itransport::_tc_T_TID_get()), _data(_val) {}

_itransport_T_TID_Helper::_itransport_T_TID_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TID_get()), _data(new itransport::T_TID()) {}

_itransport_T_TID_Helper::~_itransport_T_TID_Helper() { delete _data; }

const char* _itransport_T_TID_Helper::_helper_info = "itransport::T_TID";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TID& _val) {
  _a.replace(new _itransport_T_TID_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TID& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TID_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TID_Helper* helper = _itransport_T_TID_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TID*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TID = _tc_T_TID_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TID_get() {
  if(itransport::_tc_T_TID) return itransport::_tc_T_TID;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TID:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TID(10);
  m__tc_T_TID.length(10);

  m__tc_T_TID[0].name = (const char*)"expway_code";
  m__tc_T_TID[0].type = CORBA::_tc_long_get();
  m__tc_T_TID[1].name = (const char*)"category_label";
  m__tc_T_TID[1].type = CORBA::_tc_long_get();
  m__tc_T_TID[2].name = (const char*)"Inhibition";
  m__tc_T_TID[2].type = CORBA::_tc_long_get();
  m__tc_T_TID[3].name = (const char*)"seq_No";
  m__tc_T_TID[3].type = CORBA::_tc_long_get();
  m__tc_T_TID[4].name = (const char*)"Line1";
  m__tc_T_TID[4].type = CORBA::_tc_string_get();
  m__tc_T_TID[5].name = (const char*)"Line2";
  m__tc_T_TID[5].type = CORBA::_tc_string_get();
  m__tc_T_TID[6].name = (const char*)"Line1A";
  m__tc_T_TID[6].type = CORBA::_tc_string_get();
  m__tc_T_TID[7].name = (const char*)"Line2A";
  m__tc_T_TID[7].type = CORBA::_tc_string_get();
  m__tc_T_TID[8].name = (const char*)"GraphicCode";
  m__tc_T_TID[8].type = CORBA::_tc_ushort_get();
  m__tc_T_TID[9].name = (const char*)"Flashing";
  m__tc_T_TID[9].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_T_TID(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TID:1.0", "T_TID",
    &m__tc_T_TID);

  VISAnyHelperManager::add(&s__tc_T_TID, _itransport_T_TID_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TID = &s__tc_T_TID;
  return itransport::_tc_T_TID;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TID::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TID::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID& _s) {
    _strm << _s.expway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.Line1;

    _strm << _s.Line2;

    _strm << _s.Line1A;

    _strm << _s.Line2A;

    _strm << _s.GraphicCode;

    _strm << _s.Flashing;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID& _s) {
    _strm >> _s.expway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.Line1;

    _strm >> _s.Line2;

    _strm >> _s.Line1A;

    _strm >> _s.Line2A;

    _strm >> _s.GraphicCode;

    _strm >> _s.Flashing;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID*& _obj) {
  _obj = new itransport::T_TID();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TID;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TID_var& itransport::T_TID_var::operator=(itransport::T_TID* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TID_var& itransport::T_TID_var::operator=(const itransport::T_TID_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TID(*_var._ptr) : 
  (itransport::T_TID*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TID_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TID_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TID* itransport::T_TID_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TID[_nelems];
  }
  return (::itransport::T_TID *)NULL;
}

void itransport::T_TID_Seq::freebuf(::itransport::T_TID *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TID_Seq::T_TID_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TID_Seq::T_TID_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TID *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TID_Seq::T_TID_Seq(const itransport::T_TID_Seq& _seq) {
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

itransport::T_TID_Seq::~T_TID_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TID_Seq& itransport::T_TID_Seq::operator=(const itransport::T_TID_Seq& _seq) {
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

void itransport::T_TID_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TID *temp = allocbuf(_newlen);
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

void itransport::T_TID_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TID *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TID *itransport::T_TID_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TID*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TID* itransport::T_TID_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TID*)(void*)_contents;
}

::itransport::T_TID& itransport::T_TID_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TID *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TID& itransport::T_TID_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TID *_null = 0; return (const ::itransport::T_TID&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TID*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TID_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TID_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID_Seq_ptr& _obj) {
  _obj = new itransport::T_TID_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TID_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TID_Seq_AliasHelper(const itransport::T_TID_Seq& _val);
    _itransport_T_TID_Seq_AliasHelper(itransport::T_TID_Seq *_val);
    _itransport_T_TID_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TID_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TID_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TID_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TID_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TID_Seq_AliasHelper*)helper;
      return (_itransport_T_TID_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TID_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TID_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TID_Seq_AliasHelper::_itransport_T_TID_Seq_AliasHelper(const itransport::T_TID_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TID_Seq_get()),
    _data(new itransport::T_TID_Seq(_val)) {}

_itransport_T_TID_Seq_AliasHelper::_itransport_T_TID_Seq_AliasHelper(itransport::T_TID_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TID_Seq_get()), _data(_val) {}

_itransport_T_TID_Seq_AliasHelper::_itransport_T_TID_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TID_Seq_get()),
    _data(new itransport::T_TID_Seq()) {}

_itransport_T_TID_Seq_AliasHelper::~_itransport_T_TID_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TID_Seq_AliasHelper::_helper_info = "itransport::T_TID_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TID_Seq& _val) {
  _a.replace(new _itransport_T_TID_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TID_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TID_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TID_Seq_AliasHelper* helper = _itransport_T_TID_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TID_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TID& itransport::T_TID_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TID_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TID& itransport::T_TID_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TID_Seq*)_ptr)[_index];
  static const itransport::T_TID_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TID_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TID_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TID_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TID_Seq = _tc_T_TID_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TID_Seq_get() {
  if(itransport::_tc_T_TID_Seq) return itransport::_tc_T_TID_Seq;

  static VISBoundContentTypeCode m__tc_T_TID_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TID_get());
  VISAnyHelperManager::add(&m__tc_T_TID_Seq_elem,
                           _itransport_T_TID_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TID_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TID_Seq:1.0",
   "T_TID_Seq", &m__tc_T_TID_Seq_elem);
  return &s__tc_T_TID_Seq;
}
class  _itransport_T_TMD_Helper : public VISAnyHelper {
  public:
    _itransport_T_TMD_Helper(const itransport::T_TMD& _val);
    _itransport_T_TMD_Helper(itransport::T_TMD *_val);
    _itransport_T_TMD_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TMD_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TMD_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TMD); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TMD_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TMD_Helper*)helper;
      return (_itransport_T_TMD_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TMD_Helper(tc);
    };

  private:
    itransport::T_TMD* _data;
    static const char* _helper_info;
};

_itransport_T_TMD_Helper::_itransport_T_TMD_Helper(const itransport::T_TMD& _val)
  : VISAnyHelper(itransport::_tc_T_TMD_get()),
    _data(new itransport::T_TMD(_val)) {}

_itransport_T_TMD_Helper::_itransport_T_TMD_Helper(itransport::T_TMD *_val)
  : VISAnyHelper(itransport::_tc_T_TMD_get()), _data(_val) {}

_itransport_T_TMD_Helper::_itransport_T_TMD_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TMD_get()), _data(new itransport::T_TMD()) {}

_itransport_T_TMD_Helper::~_itransport_T_TMD_Helper() { delete _data; }

const char* _itransport_T_TMD_Helper::_helper_info = "itransport::T_TMD";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TMD& _val) {
  _a.replace(new _itransport_T_TMD_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TMD& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TMD_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TMD_Helper* helper = _itransport_T_TMD_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TMD*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TMD = _tc_T_TMD_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TMD_get() {
  if(itransport::_tc_T_TMD) return itransport::_tc_T_TMD;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TMD:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TMD(10);
  m__tc_T_TMD.length(10);

  m__tc_T_TMD[0].name = (const char*)"expway_code";
  m__tc_T_TMD[0].type = CORBA::_tc_long_get();
  m__tc_T_TMD[1].name = (const char*)"category_label";
  m__tc_T_TMD[1].type = CORBA::_tc_long_get();
  m__tc_T_TMD[2].name = (const char*)"Inhibition";
  m__tc_T_TMD[2].type = CORBA::_tc_long_get();
  m__tc_T_TMD[3].name = (const char*)"seq_No";
  m__tc_T_TMD[3].type = CORBA::_tc_long_get();
  m__tc_T_TMD[4].name = (const char*)"Line1";
  m__tc_T_TMD[4].type = CORBA::_tc_string_get();
  m__tc_T_TMD[5].name = (const char*)"Line2";
  m__tc_T_TMD[5].type = CORBA::_tc_string_get();
  m__tc_T_TMD[6].name = (const char*)"Line1A";
  m__tc_T_TMD[6].type = CORBA::_tc_string_get();
  m__tc_T_TMD[7].name = (const char*)"Line2A";
  m__tc_T_TMD[7].type = CORBA::_tc_string_get();
  m__tc_T_TMD[8].name = (const char*)"GraphicCode";
  m__tc_T_TMD[8].type = CORBA::_tc_ushort_get();
  m__tc_T_TMD[9].name = (const char*)"Flashing";
  m__tc_T_TMD[9].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_T_TMD(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TMD:1.0", "T_TMD",
    &m__tc_T_TMD);

  VISAnyHelperManager::add(&s__tc_T_TMD, _itransport_T_TMD_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TMD = &s__tc_T_TMD;
  return itransport::_tc_T_TMD;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TMD::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TMD::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD& _s) {
    _strm << _s.expway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.Line1;

    _strm << _s.Line2;

    _strm << _s.Line1A;

    _strm << _s.Line2A;

    _strm << _s.GraphicCode;

    _strm << _s.Flashing;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD& _s) {
    _strm >> _s.expway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.Line1;

    _strm >> _s.Line2;

    _strm >> _s.Line1A;

    _strm >> _s.Line2A;

    _strm >> _s.GraphicCode;

    _strm >> _s.Flashing;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD*& _obj) {
  _obj = new itransport::T_TMD();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TMD;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TMD_var& itransport::T_TMD_var::operator=(itransport::T_TMD* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TMD_var& itransport::T_TMD_var::operator=(const itransport::T_TMD_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TMD(*_var._ptr) : 
  (itransport::T_TMD*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TMD_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TMD_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TMD* itransport::T_TMD_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TMD[_nelems];
  }
  return (::itransport::T_TMD *)NULL;
}

void itransport::T_TMD_Seq::freebuf(::itransport::T_TMD *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TMD_Seq::T_TMD_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TMD_Seq::T_TMD_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TMD *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TMD_Seq::T_TMD_Seq(const itransport::T_TMD_Seq& _seq) {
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

itransport::T_TMD_Seq::~T_TMD_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TMD_Seq& itransport::T_TMD_Seq::operator=(const itransport::T_TMD_Seq& _seq) {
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

void itransport::T_TMD_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TMD *temp = allocbuf(_newlen);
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

void itransport::T_TMD_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TMD *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TMD *itransport::T_TMD_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TMD*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TMD* itransport::T_TMD_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TMD*)(void*)_contents;
}

::itransport::T_TMD& itransport::T_TMD_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TMD *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TMD& itransport::T_TMD_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TMD *_null = 0; return (const ::itransport::T_TMD&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TMD*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TMD_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TMD_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD_Seq_ptr& _obj) {
  _obj = new itransport::T_TMD_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TMD_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TMD_Seq_AliasHelper(const itransport::T_TMD_Seq& _val);
    _itransport_T_TMD_Seq_AliasHelper(itransport::T_TMD_Seq *_val);
    _itransport_T_TMD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TMD_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TMD_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TMD_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TMD_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TMD_Seq_AliasHelper*)helper;
      return (_itransport_T_TMD_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TMD_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TMD_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TMD_Seq_AliasHelper::_itransport_T_TMD_Seq_AliasHelper(const itransport::T_TMD_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TMD_Seq_get()),
    _data(new itransport::T_TMD_Seq(_val)) {}

_itransport_T_TMD_Seq_AliasHelper::_itransport_T_TMD_Seq_AliasHelper(itransport::T_TMD_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TMD_Seq_get()), _data(_val) {}

_itransport_T_TMD_Seq_AliasHelper::_itransport_T_TMD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TMD_Seq_get()),
    _data(new itransport::T_TMD_Seq()) {}

_itransport_T_TMD_Seq_AliasHelper::~_itransport_T_TMD_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TMD_Seq_AliasHelper::_helper_info = "itransport::T_TMD_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TMD_Seq& _val) {
  _a.replace(new _itransport_T_TMD_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TMD_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TMD_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TMD_Seq_AliasHelper* helper = _itransport_T_TMD_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TMD_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TMD& itransport::T_TMD_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TMD_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TMD& itransport::T_TMD_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TMD_Seq*)_ptr)[_index];
  static const itransport::T_TMD_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TMD_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TMD_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TMD_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TMD_Seq = _tc_T_TMD_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TMD_Seq_get() {
  if(itransport::_tc_T_TMD_Seq) return itransport::_tc_T_TMD_Seq;

  static VISBoundContentTypeCode m__tc_T_TMD_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TMD_get());
  VISAnyHelperManager::add(&m__tc_T_TMD_Seq_elem,
                           _itransport_T_TMD_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TMD_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TMD_Seq:1.0",
   "T_TMD_Seq", &m__tc_T_TMD_Seq_elem);
  return &s__tc_T_TMD_Seq;
}
class  _itransport_T_TED_Helper : public VISAnyHelper {
  public:
    _itransport_T_TED_Helper(const itransport::T_TED& _val);
    _itransport_T_TED_Helper(itransport::T_TED *_val);
    _itransport_T_TED_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TED_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TED_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TED); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TED_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TED_Helper*)helper;
      return (_itransport_T_TED_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TED_Helper(tc);
    };

  private:
    itransport::T_TED* _data;
    static const char* _helper_info;
};

_itransport_T_TED_Helper::_itransport_T_TED_Helper(const itransport::T_TED& _val)
  : VISAnyHelper(itransport::_tc_T_TED_get()),
    _data(new itransport::T_TED(_val)) {}

_itransport_T_TED_Helper::_itransport_T_TED_Helper(itransport::T_TED *_val)
  : VISAnyHelper(itransport::_tc_T_TED_get()), _data(_val) {}

_itransport_T_TED_Helper::_itransport_T_TED_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TED_get()), _data(new itransport::T_TED()) {}

_itransport_T_TED_Helper::~_itransport_T_TED_Helper() { delete _data; }

const char* _itransport_T_TED_Helper::_helper_info = "itransport::T_TED";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TED& _val) {
  _a.replace(new _itransport_T_TED_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TED& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TED_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TED_Helper* helper = _itransport_T_TED_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TED*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TED = _tc_T_TED_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TED_get() {
  if(itransport::_tc_T_TED) return itransport::_tc_T_TED;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TED:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TED(10);
  m__tc_T_TED.length(10);

  m__tc_T_TED[0].name = (const char*)"expway_code";
  m__tc_T_TED[0].type = CORBA::_tc_long_get();
  m__tc_T_TED[1].name = (const char*)"category_label";
  m__tc_T_TED[1].type = CORBA::_tc_long_get();
  m__tc_T_TED[2].name = (const char*)"Inhibition";
  m__tc_T_TED[2].type = CORBA::_tc_long_get();
  m__tc_T_TED[3].name = (const char*)"seq_No";
  m__tc_T_TED[3].type = CORBA::_tc_long_get();
  m__tc_T_TED[4].name = (const char*)"Line1";
  m__tc_T_TED[4].type = CORBA::_tc_string_get();
  m__tc_T_TED[5].name = (const char*)"Line2";
  m__tc_T_TED[5].type = CORBA::_tc_string_get();
  m__tc_T_TED[6].name = (const char*)"Line3";
  m__tc_T_TED[6].type = CORBA::_tc_string_get();
  m__tc_T_TED[7].name = (const char*)"Line1A";
  m__tc_T_TED[7].type = CORBA::_tc_string_get();
  m__tc_T_TED[8].name = (const char*)"Line2A";
  m__tc_T_TED[8].type = CORBA::_tc_string_get();
  m__tc_T_TED[9].name = (const char*)"Line3A";
  m__tc_T_TED[9].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_TED(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TED:1.0", "T_TED",
    &m__tc_T_TED);

  VISAnyHelperManager::add(&s__tc_T_TED, _itransport_T_TED_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TED = &s__tc_T_TED;
  return itransport::_tc_T_TED;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TED::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TED::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED& _s) {
    _strm << _s.expway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.Line1;

    _strm << _s.Line2;

    _strm << _s.Line3;

    _strm << _s.Line1A;

    _strm << _s.Line2A;

    _strm << _s.Line3A;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED& _s) {
    _strm >> _s.expway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.Line1;

    _strm >> _s.Line2;

    _strm >> _s.Line3;

    _strm >> _s.Line1A;

    _strm >> _s.Line2A;

    _strm >> _s.Line3A;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED*& _obj) {
  _obj = new itransport::T_TED();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TED;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TED_var& itransport::T_TED_var::operator=(itransport::T_TED* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TED_var& itransport::T_TED_var::operator=(const itransport::T_TED_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TED(*_var._ptr) : 
  (itransport::T_TED*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TED_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TED_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TED* itransport::T_TED_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TED[_nelems];
  }
  return (::itransport::T_TED *)NULL;
}

void itransport::T_TED_Seq::freebuf(::itransport::T_TED *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TED_Seq::T_TED_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TED_Seq::T_TED_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TED *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TED_Seq::T_TED_Seq(const itransport::T_TED_Seq& _seq) {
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

itransport::T_TED_Seq::~T_TED_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TED_Seq& itransport::T_TED_Seq::operator=(const itransport::T_TED_Seq& _seq) {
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

void itransport::T_TED_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TED *temp = allocbuf(_newlen);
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

void itransport::T_TED_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TED *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TED *itransport::T_TED_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TED*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TED* itransport::T_TED_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TED*)(void*)_contents;
}

::itransport::T_TED& itransport::T_TED_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TED *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TED& itransport::T_TED_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TED *_null = 0; return (const ::itransport::T_TED&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TED*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TED_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TED_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED_Seq_ptr& _obj) {
  _obj = new itransport::T_TED_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TED_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TED_Seq_AliasHelper(const itransport::T_TED_Seq& _val);
    _itransport_T_TED_Seq_AliasHelper(itransport::T_TED_Seq *_val);
    _itransport_T_TED_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TED_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TED_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TED_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TED_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TED_Seq_AliasHelper*)helper;
      return (_itransport_T_TED_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TED_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TED_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TED_Seq_AliasHelper::_itransport_T_TED_Seq_AliasHelper(const itransport::T_TED_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TED_Seq_get()),
    _data(new itransport::T_TED_Seq(_val)) {}

_itransport_T_TED_Seq_AliasHelper::_itransport_T_TED_Seq_AliasHelper(itransport::T_TED_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TED_Seq_get()), _data(_val) {}

_itransport_T_TED_Seq_AliasHelper::_itransport_T_TED_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TED_Seq_get()),
    _data(new itransport::T_TED_Seq()) {}

_itransport_T_TED_Seq_AliasHelper::~_itransport_T_TED_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TED_Seq_AliasHelper::_helper_info = "itransport::T_TED_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TED_Seq& _val) {
  _a.replace(new _itransport_T_TED_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TED_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TED_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TED_Seq_AliasHelper* helper = _itransport_T_TED_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TED_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TED& itransport::T_TED_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TED_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TED& itransport::T_TED_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TED_Seq*)_ptr)[_index];
  static const itransport::T_TED_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TED_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TED_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TED_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TED_Seq = _tc_T_TED_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TED_Seq_get() {
  if(itransport::_tc_T_TED_Seq) return itransport::_tc_T_TED_Seq;

  static VISBoundContentTypeCode m__tc_T_TED_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TED_get());
  VISAnyHelperManager::add(&m__tc_T_TED_Seq_elem,
                           _itransport_T_TED_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TED_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TED_Seq:1.0",
   "T_TED_Seq", &m__tc_T_TED_Seq_elem);
  return &s__tc_T_TED_Seq;
}
class  _itransport_T_TTD_Helper : public VISAnyHelper {
  public:
    _itransport_T_TTD_Helper(const itransport::T_TTD& _val);
    _itransport_T_TTD_Helper(itransport::T_TTD *_val);
    _itransport_T_TTD_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TTD_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TTD_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TTD); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TTD_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TTD_Helper*)helper;
      return (_itransport_T_TTD_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TTD_Helper(tc);
    };

  private:
    itransport::T_TTD* _data;
    static const char* _helper_info;
};

_itransport_T_TTD_Helper::_itransport_T_TTD_Helper(const itransport::T_TTD& _val)
  : VISAnyHelper(itransport::_tc_T_TTD_get()),
    _data(new itransport::T_TTD(_val)) {}

_itransport_T_TTD_Helper::_itransport_T_TTD_Helper(itransport::T_TTD *_val)
  : VISAnyHelper(itransport::_tc_T_TTD_get()), _data(_val) {}

_itransport_T_TTD_Helper::_itransport_T_TTD_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TTD_get()), _data(new itransport::T_TTD()) {}

_itransport_T_TTD_Helper::~_itransport_T_TTD_Helper() { delete _data; }

const char* _itransport_T_TTD_Helper::_helper_info = "itransport::T_TTD";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TTD& _val) {
  _a.replace(new _itransport_T_TTD_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TTD& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TTD_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TTD_Helper* helper = _itransport_T_TTD_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TTD*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TTD = _tc_T_TTD_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TTD_get() {
  if(itransport::_tc_T_TTD) return itransport::_tc_T_TTD;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TTD:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TTD(7);
  m__tc_T_TTD.length(7);

  m__tc_T_TTD[0].name = (const char*)"expway_code";
  m__tc_T_TTD[0].type = CORBA::_tc_long_get();
  m__tc_T_TTD[1].name = (const char*)"category_label";
  m__tc_T_TTD[1].type = CORBA::_tc_long_get();
  m__tc_T_TTD[2].name = (const char*)"Inhibition";
  m__tc_T_TTD[2].type = CORBA::_tc_long_get();
  m__tc_T_TTD[3].name = (const char*)"seq_No";
  m__tc_T_TTD[3].type = CORBA::_tc_long_get();
  m__tc_T_TTD[4].name = (const char*)"Line1";
  m__tc_T_TTD[4].type = CORBA::_tc_string_get();
  m__tc_T_TTD[5].name = (const char*)"Line1A";
  m__tc_T_TTD[5].type = CORBA::_tc_string_get();
  m__tc_T_TTD[6].name = (const char*)"Line1B";
  m__tc_T_TTD[6].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_TTD(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TTD:1.0", "T_TTD",
    &m__tc_T_TTD);

  VISAnyHelperManager::add(&s__tc_T_TTD, _itransport_T_TTD_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TTD = &s__tc_T_TTD;
  return itransport::_tc_T_TTD;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TTD::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TTD::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD& _s) {
    _strm << _s.expway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.Line1;

    _strm << _s.Line1A;

    _strm << _s.Line1B;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD& _s) {
    _strm >> _s.expway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.Line1;

    _strm >> _s.Line1A;

    _strm >> _s.Line1B;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD*& _obj) {
  _obj = new itransport::T_TTD();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TTD;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TTD_var& itransport::T_TTD_var::operator=(itransport::T_TTD* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TTD_var& itransport::T_TTD_var::operator=(const itransport::T_TTD_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TTD(*_var._ptr) : 
  (itransport::T_TTD*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TTD_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TTD_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TTD* itransport::T_TTD_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TTD[_nelems];
  }
  return (::itransport::T_TTD *)NULL;
}

void itransport::T_TTD_Seq::freebuf(::itransport::T_TTD *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TTD_Seq::T_TTD_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TTD_Seq::T_TTD_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TTD *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TTD_Seq::T_TTD_Seq(const itransport::T_TTD_Seq& _seq) {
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

itransport::T_TTD_Seq::~T_TTD_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TTD_Seq& itransport::T_TTD_Seq::operator=(const itransport::T_TTD_Seq& _seq) {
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

void itransport::T_TTD_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TTD *temp = allocbuf(_newlen);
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

void itransport::T_TTD_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TTD *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TTD *itransport::T_TTD_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TTD*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TTD* itransport::T_TTD_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TTD*)(void*)_contents;
}

::itransport::T_TTD& itransport::T_TTD_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TTD *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TTD& itransport::T_TTD_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TTD *_null = 0; return (const ::itransport::T_TTD&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TTD*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TTD_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TTD_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD_Seq_ptr& _obj) {
  _obj = new itransport::T_TTD_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TTD_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TTD_Seq_AliasHelper(const itransport::T_TTD_Seq& _val);
    _itransport_T_TTD_Seq_AliasHelper(itransport::T_TTD_Seq *_val);
    _itransport_T_TTD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TTD_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TTD_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TTD_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TTD_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TTD_Seq_AliasHelper*)helper;
      return (_itransport_T_TTD_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TTD_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TTD_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TTD_Seq_AliasHelper::_itransport_T_TTD_Seq_AliasHelper(const itransport::T_TTD_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TTD_Seq_get()),
    _data(new itransport::T_TTD_Seq(_val)) {}

_itransport_T_TTD_Seq_AliasHelper::_itransport_T_TTD_Seq_AliasHelper(itransport::T_TTD_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TTD_Seq_get()), _data(_val) {}

_itransport_T_TTD_Seq_AliasHelper::_itransport_T_TTD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TTD_Seq_get()),
    _data(new itransport::T_TTD_Seq()) {}

_itransport_T_TTD_Seq_AliasHelper::~_itransport_T_TTD_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TTD_Seq_AliasHelper::_helper_info = "itransport::T_TTD_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TTD_Seq& _val) {
  _a.replace(new _itransport_T_TTD_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TTD_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TTD_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TTD_Seq_AliasHelper* helper = _itransport_T_TTD_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TTD_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TTD& itransport::T_TTD_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TTD_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TTD& itransport::T_TTD_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TTD_Seq*)_ptr)[_index];
  static const itransport::T_TTD_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTD_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTD_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TTD_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TTD_Seq = _tc_T_TTD_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TTD_Seq_get() {
  if(itransport::_tc_T_TTD_Seq) return itransport::_tc_T_TTD_Seq;

  static VISBoundContentTypeCode m__tc_T_TTD_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TTD_get());
  VISAnyHelperManager::add(&m__tc_T_TTD_Seq_elem,
                           _itransport_T_TTD_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TTD_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TTD_Seq:1.0",
   "T_TTD_Seq", &m__tc_T_TTD_Seq_elem);
  return &s__tc_T_TTD_Seq;
}
class  _itransport_T_CMD_Helper : public VISAnyHelper {
  public:
    _itransport_T_CMD_Helper(const itransport::T_CMD& _val);
    _itransport_T_CMD_Helper(itransport::T_CMD *_val);
    _itransport_T_CMD_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_CMD_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_CMD_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_CMD); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_CMD_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_CMD_Helper*)helper;
      return (_itransport_T_CMD_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_CMD_Helper(tc);
    };

  private:
    itransport::T_CMD* _data;
    static const char* _helper_info;
};

_itransport_T_CMD_Helper::_itransport_T_CMD_Helper(const itransport::T_CMD& _val)
  : VISAnyHelper(itransport::_tc_T_CMD_get()),
    _data(new itransport::T_CMD(_val)) {}

_itransport_T_CMD_Helper::_itransport_T_CMD_Helper(itransport::T_CMD *_val)
  : VISAnyHelper(itransport::_tc_T_CMD_get()), _data(_val) {}

_itransport_T_CMD_Helper::_itransport_T_CMD_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_CMD_get()), _data(new itransport::T_CMD()) {}

_itransport_T_CMD_Helper::~_itransport_T_CMD_Helper() { delete _data; }

const char* _itransport_T_CMD_Helper::_helper_info = "itransport::T_CMD";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_CMD& _val) {
  _a.replace(new _itransport_T_CMD_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_CMD& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_CMD_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_CMD_Helper* helper = _itransport_T_CMD_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_CMD*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_CMD = _tc_T_CMD_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_CMD_get() {
  if(itransport::_tc_T_CMD) return itransport::_tc_T_CMD;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_CMD:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_CMD(6);
  m__tc_T_CMD.length(6);

  m__tc_T_CMD[0].name = (const char*)"SCNID";
  m__tc_T_CMD[0].type = CORBA::_tc_long_get();
  m__tc_T_CMD[1].name = (const char*)"equipmentid";
  m__tc_T_CMD[1].type = CORBA::_tc_string_get();
  m__tc_T_CMD[2].name = (const char*)"AttrCode";
  m__tc_T_CMD[2].type = CORBA::_tc_string_get();
  m__tc_T_CMD[3].name = (const char*)"AttrValue";
  m__tc_T_CMD[3].type = CORBA::_tc_string_get();
  m__tc_T_CMD[4].name = (const char*)"Delay";
  m__tc_T_CMD[4].type = CORBA::_tc_short_get();
  m__tc_T_CMD[5].name = (const char*)"Confirm";
  m__tc_T_CMD[5].type = CORBA::_tc_short_get();

  static VISNamedContainerTypeCode s__tc_T_CMD(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_CMD:1.0", "T_CMD",
    &m__tc_T_CMD);

  VISAnyHelperManager::add(&s__tc_T_CMD, _itransport_T_CMD_Helper::factory);

  s_init = 0;
  itransport::_tc_T_CMD = &s__tc_T_CMD;
  return itransport::_tc_T_CMD;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_CMD::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_CMD::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD& _s) {
    _strm << _s.SCNID;

    _strm << _s.equipmentid;

    _strm << _s.AttrCode;

    _strm << _s.AttrValue;

    _strm << _s.Delay;

    _strm << _s.Confirm;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD& _s) {
    _strm >> _s.SCNID;

    _strm >> _s.equipmentid;

    _strm >> _s.AttrCode;

    _strm >> _s.AttrValue;

    _strm >> _s.Delay;

    _strm >> _s.Confirm;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD*& _obj) {
  _obj = new itransport::T_CMD();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_CMD;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_CMD_var& itransport::T_CMD_var::operator=(itransport::T_CMD* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_CMD_var& itransport::T_CMD_var::operator=(const itransport::T_CMD_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_CMD(*_var._ptr) : 
  (itransport::T_CMD*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_CMD_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_CMD_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_CMD* itransport::T_CMD_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_CMD[_nelems];
  }
  return (::itransport::T_CMD *)NULL;
}

void itransport::T_CMD_Seq::freebuf(::itransport::T_CMD *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_CMD_Seq::T_CMD_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_CMD_Seq::T_CMD_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_CMD *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_CMD_Seq::T_CMD_Seq(const itransport::T_CMD_Seq& _seq) {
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

itransport::T_CMD_Seq::~T_CMD_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_CMD_Seq& itransport::T_CMD_Seq::operator=(const itransport::T_CMD_Seq& _seq) {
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

void itransport::T_CMD_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_CMD *temp = allocbuf(_newlen);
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

void itransport::T_CMD_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_CMD *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_CMD *itransport::T_CMD_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_CMD*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_CMD* itransport::T_CMD_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_CMD*)(void*)_contents;
}

::itransport::T_CMD& itransport::T_CMD_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_CMD *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_CMD& itransport::T_CMD_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_CMD *_null = 0; return (const ::itransport::T_CMD&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_CMD*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_CMD_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_CMD_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD_Seq_ptr& _obj) {
  _obj = new itransport::T_CMD_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_CMD_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_CMD_Seq_AliasHelper(const itransport::T_CMD_Seq& _val);
    _itransport_T_CMD_Seq_AliasHelper(itransport::T_CMD_Seq *_val);
    _itransport_T_CMD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_CMD_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_CMD_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_CMD_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_CMD_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_CMD_Seq_AliasHelper*)helper;
      return (_itransport_T_CMD_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_CMD_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_CMD_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_CMD_Seq_AliasHelper::_itransport_T_CMD_Seq_AliasHelper(const itransport::T_CMD_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_CMD_Seq_get()),
    _data(new itransport::T_CMD_Seq(_val)) {}

_itransport_T_CMD_Seq_AliasHelper::_itransport_T_CMD_Seq_AliasHelper(itransport::T_CMD_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_CMD_Seq_get()), _data(_val) {}

_itransport_T_CMD_Seq_AliasHelper::_itransport_T_CMD_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_CMD_Seq_get()),
    _data(new itransport::T_CMD_Seq()) {}

_itransport_T_CMD_Seq_AliasHelper::~_itransport_T_CMD_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_CMD_Seq_AliasHelper::_helper_info = "itransport::T_CMD_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_CMD_Seq& _val) {
  _a.replace(new _itransport_T_CMD_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_CMD_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_CMD_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_CMD_Seq_AliasHelper* helper = _itransport_T_CMD_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_CMD_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_CMD& itransport::T_CMD_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_CMD_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_CMD& itransport::T_CMD_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_CMD_Seq*)_ptr)[_index];
  static const itransport::T_CMD_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_CMD_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_CMD_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_CMD_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_CMD_Seq = _tc_T_CMD_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_CMD_Seq_get() {
  if(itransport::_tc_T_CMD_Seq) return itransport::_tc_T_CMD_Seq;

  static VISBoundContentTypeCode m__tc_T_CMD_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_CMD_get());
  VISAnyHelperManager::add(&m__tc_T_CMD_Seq_elem,
                           _itransport_T_CMD_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_CMD_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_CMD_Seq:1.0",
   "T_CMD_Seq", &m__tc_T_CMD_Seq_elem);
  return &s__tc_T_CMD_Seq;
}
class  _itransport_T_SCN_Helper : public VISAnyHelper {
  public:
    _itransport_T_SCN_Helper(const itransport::T_SCN& _val);
    _itransport_T_SCN_Helper(itransport::T_SCN *_val);
    _itransport_T_SCN_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SCN_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SCN_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SCN); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SCN_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SCN_Helper*)helper;
      return (_itransport_T_SCN_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SCN_Helper(tc);
    };

  private:
    itransport::T_SCN* _data;
    static const char* _helper_info;
};

_itransport_T_SCN_Helper::_itransport_T_SCN_Helper(const itransport::T_SCN& _val)
  : VISAnyHelper(itransport::_tc_T_SCN_get()),
    _data(new itransport::T_SCN(_val)) {}

_itransport_T_SCN_Helper::_itransport_T_SCN_Helper(itransport::T_SCN *_val)
  : VISAnyHelper(itransport::_tc_T_SCN_get()), _data(_val) {}

_itransport_T_SCN_Helper::_itransport_T_SCN_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SCN_get()), _data(new itransport::T_SCN()) {}

_itransport_T_SCN_Helper::~_itransport_T_SCN_Helper() { delete _data; }

const char* _itransport_T_SCN_Helper::_helper_info = "itransport::T_SCN";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SCN& _val) {
  _a.replace(new _itransport_T_SCN_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SCN& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SCN_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SCN_Helper* helper = _itransport_T_SCN_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SCN*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SCN = _tc_T_SCN_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SCN_get() {
  if(itransport::_tc_T_SCN) return itransport::_tc_T_SCN;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_SCN:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_SCN(6);
  m__tc_T_SCN.length(6);

  m__tc_T_SCN[0].name = (const char*)"SCNID";
  m__tc_T_SCN[0].type = CORBA::_tc_long_get();
  m__tc_T_SCN[1].name = (const char*)"Description";
  m__tc_T_SCN[1].type = CORBA::_tc_string_get();
  m__tc_T_SCN[2].name = (const char*)"Inhibition";
  m__tc_T_SCN[2].type = CORBA::_tc_long_get();
  m__tc_T_SCN[3].name = (const char*)"Fire";
  m__tc_T_SCN[3].type = CORBA::_tc_long_get();
  m__tc_T_SCN[4].name = (const char*)"Deactivation";
  m__tc_T_SCN[4].type = CORBA::_tc_long_get();
  m__tc_T_SCN[5].name = (const char*)"CmdList";
  m__tc_T_SCN[5].type = ::itransport::_tc_T_CMD_Seq_get();

  static VISNamedContainerTypeCode s__tc_T_SCN(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_SCN:1.0", "T_SCN",
    &m__tc_T_SCN);

  VISAnyHelperManager::add(&s__tc_T_SCN, _itransport_T_SCN_Helper::factory);

  s_init = 0;
  itransport::_tc_T_SCN = &s__tc_T_SCN;
  return itransport::_tc_T_SCN;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SCN::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SCN::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN& _s) {
    _strm << _s.SCNID;

    _strm << _s.Description;

    _strm << _s.Inhibition;

    _strm << _s.Fire;

    _strm << _s.Deactivation;

    _strm << _s.CmdList;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN& _s) {
    _strm >> _s.SCNID;

    _strm >> _s.Description;

    _strm >> _s.Inhibition;

    _strm >> _s.Fire;

    _strm >> _s.Deactivation;

    _strm >> _s.CmdList;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN*& _obj) {
  _obj = new itransport::T_SCN();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SCN;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_SCN_var& itransport::T_SCN_var::operator=(itransport::T_SCN* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_SCN_var& itransport::T_SCN_var::operator=(const itransport::T_SCN_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_SCN(*_var._ptr) : 
  (itransport::T_SCN*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SCN_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SCN_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_SCN* itransport::T_SCN_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_SCN[_nelems];
  }
  return (::itransport::T_SCN *)NULL;
}

void itransport::T_SCN_Seq::freebuf(::itransport::T_SCN *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_SCN_Seq::T_SCN_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_SCN_Seq::T_SCN_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_SCN *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_SCN_Seq::T_SCN_Seq(const itransport::T_SCN_Seq& _seq) {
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

itransport::T_SCN_Seq::~T_SCN_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_SCN_Seq& itransport::T_SCN_Seq::operator=(const itransport::T_SCN_Seq& _seq) {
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

void itransport::T_SCN_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_SCN *temp = allocbuf(_newlen);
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

void itransport::T_SCN_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_SCN *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_SCN *itransport::T_SCN_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_SCN*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_SCN* itransport::T_SCN_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_SCN*)(void*)_contents;
}

::itransport::T_SCN& itransport::T_SCN_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SCN *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_SCN& itransport::T_SCN_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SCN *_null = 0; return (const ::itransport::T_SCN&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_SCN*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_SCN_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_SCN_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_Seq_ptr& _obj) {
  _obj = new itransport::T_SCN_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_SCN_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_SCN_Seq_AliasHelper(const itransport::T_SCN_Seq& _val);
    _itransport_T_SCN_Seq_AliasHelper(itransport::T_SCN_Seq *_val);
    _itransport_T_SCN_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SCN_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SCN_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SCN_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SCN_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SCN_Seq_AliasHelper*)helper;
      return (_itransport_T_SCN_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SCN_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_SCN_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_SCN_Seq_AliasHelper::_itransport_T_SCN_Seq_AliasHelper(const itransport::T_SCN_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_SCN_Seq_get()),
    _data(new itransport::T_SCN_Seq(_val)) {}

_itransport_T_SCN_Seq_AliasHelper::_itransport_T_SCN_Seq_AliasHelper(itransport::T_SCN_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_SCN_Seq_get()), _data(_val) {}

_itransport_T_SCN_Seq_AliasHelper::_itransport_T_SCN_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SCN_Seq_get()),
    _data(new itransport::T_SCN_Seq()) {}

_itransport_T_SCN_Seq_AliasHelper::~_itransport_T_SCN_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_SCN_Seq_AliasHelper::_helper_info = "itransport::T_SCN_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SCN_Seq& _val) {
  _a.replace(new _itransport_T_SCN_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SCN_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SCN_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SCN_Seq_AliasHelper* helper = _itransport_T_SCN_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SCN_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_SCN& itransport::T_SCN_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_SCN_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_SCN& itransport::T_SCN_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_SCN_Seq*)_ptr)[_index];
  static const itransport::T_SCN_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SCN_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SCN_Seq = _tc_T_SCN_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SCN_Seq_get() {
  if(itransport::_tc_T_SCN_Seq) return itransport::_tc_T_SCN_Seq;

  static VISBoundContentTypeCode m__tc_T_SCN_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_SCN_get());
  VISAnyHelperManager::add(&m__tc_T_SCN_Seq_elem,
                           _itransport_T_SCN_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_SCN_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_SCN_Seq:1.0",
   "T_SCN_Seq", &m__tc_T_SCN_Seq_elem);
  return &s__tc_T_SCN_Seq;
}
class  _itransport_T_SCN_PROG_Helper : public VISAnyHelper {
  public:
    _itransport_T_SCN_PROG_Helper(const itransport::T_SCN_PROG& _val);
    _itransport_T_SCN_PROG_Helper(itransport::T_SCN_PROG *_val);
    _itransport_T_SCN_PROG_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SCN_PROG_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SCN_PROG_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SCN_PROG); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SCN_PROG_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SCN_PROG_Helper*)helper;
      return (_itransport_T_SCN_PROG_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SCN_PROG_Helper(tc);
    };

  private:
    itransport::T_SCN_PROG* _data;
    static const char* _helper_info;
};

_itransport_T_SCN_PROG_Helper::_itransport_T_SCN_PROG_Helper(const itransport::T_SCN_PROG& _val)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_get()),
    _data(new itransport::T_SCN_PROG(_val)) {}

_itransport_T_SCN_PROG_Helper::_itransport_T_SCN_PROG_Helper(itransport::T_SCN_PROG *_val)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_get()), _data(_val) {}

_itransport_T_SCN_PROG_Helper::_itransport_T_SCN_PROG_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_get()),
    _data(new itransport::T_SCN_PROG()) {}

_itransport_T_SCN_PROG_Helper::~_itransport_T_SCN_PROG_Helper() { delete _data; }

const char* _itransport_T_SCN_PROG_Helper::_helper_info = "itransport::T_SCN_PROG";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SCN_PROG& _val) {
  _a.replace(new _itransport_T_SCN_PROG_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SCN_PROG& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SCN_PROG_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SCN_PROG_Helper* helper = _itransport_T_SCN_PROG_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SCN_PROG*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG = _tc_T_SCN_PROG_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SCN_PROG_get() {
  if(itransport::_tc_T_SCN_PROG) return itransport::_tc_T_SCN_PROG;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_SCN_PROG:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_SCN_PROG(5);
  m__tc_T_SCN_PROG.length(5);

  m__tc_T_SCN_PROG[0].name = (const char*)"PROGID";
  m__tc_T_SCN_PROG[0].type = CORBA::_tc_ushort_get();
  m__tc_T_SCN_PROG[1].name = (const char*)"SCNID";
  m__tc_T_SCN_PROG[1].type = CORBA::_tc_ushort_get();
  m__tc_T_SCN_PROG[2].name = (const char*)"ScheduleDT";
  m__tc_T_SCN_PROG[2].type = CORBA::_tc_longlong_get();
  m__tc_T_SCN_PROG[3].name = (const char*)"FreqType";
  m__tc_T_SCN_PROG[3].type = CORBA::_tc_ushort_get();
  m__tc_T_SCN_PROG[4].name = (const char*)"Freq";
  m__tc_T_SCN_PROG[4].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_T_SCN_PROG(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_SCN_PROG:1.0", "T_SCN_PROG",
    &m__tc_T_SCN_PROG);

  VISAnyHelperManager::add(&s__tc_T_SCN_PROG, _itransport_T_SCN_PROG_Helper::factory);

  s_init = 0;
  itransport::_tc_T_SCN_PROG = &s__tc_T_SCN_PROG;
  return itransport::_tc_T_SCN_PROG;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SCN_PROG::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SCN_PROG::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG& _s) {
    _strm << _s.PROGID;

    _strm << _s.SCNID;

    _strm << _s.ScheduleDT;

    _strm << _s.FreqType;

    _strm << _s.Freq;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG& _s) {
    _strm >> _s.PROGID;

    _strm >> _s.SCNID;

    _strm >> _s.ScheduleDT;

    _strm >> _s.FreqType;

    _strm >> _s.Freq;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG*& _obj) {
  _obj = new itransport::T_SCN_PROG();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SCN_PROG;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_SCN_PROG_var& itransport::T_SCN_PROG_var::operator=(itransport::T_SCN_PROG* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_SCN_PROG_var& itransport::T_SCN_PROG_var::operator=(const itransport::T_SCN_PROG_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_SCN_PROG(*_var._ptr) : 
  (itransport::T_SCN_PROG*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SCN_PROG_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SCN_PROG_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_SCN_PROG* itransport::T_SCN_PROG_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_SCN_PROG[_nelems];
  }
  return (::itransport::T_SCN_PROG *)NULL;
}

void itransport::T_SCN_PROG_Seq::freebuf(::itransport::T_SCN_PROG *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_SCN_PROG_Seq::T_SCN_PROG_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_SCN_PROG_Seq::T_SCN_PROG_Seq(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::T_SCN_PROG *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_SCN_PROG_Seq::T_SCN_PROG_Seq(const itransport::T_SCN_PROG_Seq& _seq) {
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

itransport::T_SCN_PROG_Seq::~T_SCN_PROG_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_SCN_PROG_Seq& itransport::T_SCN_PROG_Seq::operator=(const itransport::T_SCN_PROG_Seq& _seq) {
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

void itransport::T_SCN_PROG_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_SCN_PROG *temp = allocbuf(_newlen);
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

void itransport::T_SCN_PROG_Seq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         T_SCN_PROG *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_SCN_PROG *itransport::T_SCN_PROG_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_SCN_PROG*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_SCN_PROG* itransport::T_SCN_PROG_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_SCN_PROG*)(void*)_contents;
}

::itransport::T_SCN_PROG& itransport::T_SCN_PROG_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SCN_PROG *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_SCN_PROG& itransport::T_SCN_PROG_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SCN_PROG *_null = 0; return (const ::itransport::T_SCN_PROG&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_SCN_PROG*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_SCN_PROG_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_SCN_PROG_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG_Seq_ptr& _obj) {
  _obj = new itransport::T_SCN_PROG_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_SCN_PROG_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_SCN_PROG_Seq_AliasHelper(const itransport::T_SCN_PROG_Seq& _val);
    _itransport_T_SCN_PROG_Seq_AliasHelper(itransport::T_SCN_PROG_Seq *_val);
    _itransport_T_SCN_PROG_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SCN_PROG_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SCN_PROG_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SCN_PROG_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SCN_PROG_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SCN_PROG_Seq_AliasHelper*)helper;
      return (_itransport_T_SCN_PROG_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SCN_PROG_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_SCN_PROG_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_SCN_PROG_Seq_AliasHelper::_itransport_T_SCN_PROG_Seq_AliasHelper(const itransport::T_SCN_PROG_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_Seq_get()),
    _data(new itransport::T_SCN_PROG_Seq(_val)) {}

_itransport_T_SCN_PROG_Seq_AliasHelper::_itransport_T_SCN_PROG_Seq_AliasHelper(itransport::T_SCN_PROG_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_Seq_get()), _data(_val) {}

_itransport_T_SCN_PROG_Seq_AliasHelper::_itransport_T_SCN_PROG_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SCN_PROG_Seq_get()),
    _data(new itransport::T_SCN_PROG_Seq()) {}

_itransport_T_SCN_PROG_Seq_AliasHelper::~_itransport_T_SCN_PROG_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_SCN_PROG_Seq_AliasHelper::_helper_info = "itransport::T_SCN_PROG_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SCN_PROG_Seq& _val) {
  _a.replace(new _itransport_T_SCN_PROG_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SCN_PROG_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SCN_PROG_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SCN_PROG_Seq_AliasHelper* helper = _itransport_T_SCN_PROG_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SCN_PROG_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_SCN_PROG& itransport::T_SCN_PROG_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_SCN_PROG_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_SCN_PROG& itransport::T_SCN_PROG_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_SCN_PROG_Seq*)_ptr)[_index];
  static const itransport::T_SCN_PROG_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SCN_PROG_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SCN_PROG_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SCN_PROG_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG_Seq = _tc_T_SCN_PROG_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SCN_PROG_Seq_get() {
  if(itransport::_tc_T_SCN_PROG_Seq) return itransport::_tc_T_SCN_PROG_Seq;

  static VISBoundContentTypeCode m__tc_T_SCN_PROG_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_SCN_PROG_get());
  VISAnyHelperManager::add(&m__tc_T_SCN_PROG_Seq_elem,
                           _itransport_T_SCN_PROG_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_SCN_PROG_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/T_SCN_PROG_Seq:1.0", "T_SCN_PROG_Seq",
   &m__tc_T_SCN_PROG_Seq_elem);
  return &s__tc_T_SCN_PROG_Seq;
}
class  _itransport_IR_Label_Struct_Helper : public VISAnyHelper {
  public:
    _itransport_IR_Label_Struct_Helper(const itransport::IR_Label_Struct& _val);
    _itransport_IR_Label_Struct_Helper(itransport::IR_Label_Struct *_val);
    _itransport_IR_Label_Struct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Label_Struct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Label_Struct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Label_Struct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Label_Struct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Label_Struct_Helper*)helper;
      return (_itransport_IR_Label_Struct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Label_Struct_Helper(tc);
    };

  private:
    itransport::IR_Label_Struct* _data;
    static const char* _helper_info;
};

_itransport_IR_Label_Struct_Helper::_itransport_IR_Label_Struct_Helper(const itransport::IR_Label_Struct& _val)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_get()),
    _data(new itransport::IR_Label_Struct(_val)) {}

_itransport_IR_Label_Struct_Helper::_itransport_IR_Label_Struct_Helper(itransport::IR_Label_Struct *_val)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_get()), _data(_val) {}

_itransport_IR_Label_Struct_Helper::_itransport_IR_Label_Struct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_get()),
    _data(new itransport::IR_Label_Struct()) {}

_itransport_IR_Label_Struct_Helper::~_itransport_IR_Label_Struct_Helper() { delete _data; }

const char* _itransport_IR_Label_Struct_Helper::_helper_info = "itransport::IR_Label_Struct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Label_Struct& _val) {
  _a.replace(new _itransport_IR_Label_Struct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Label_Struct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Label_Struct_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Label_Struct_Helper* helper = _itransport_IR_Label_Struct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Label_Struct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct = _tc_IR_Label_Struct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Label_Struct_get() {
  if(itransport::_tc_IR_Label_Struct) return itransport::_tc_IR_Label_Struct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/IR_Label_Struct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_IR_Label_Struct(3);
  m__tc_IR_Label_Struct.length(3);

  m__tc_IR_Label_Struct[0].name = (const char*)"label_id";
  m__tc_IR_Label_Struct[0].type = CORBA::_tc_short_get();
  m__tc_IR_Label_Struct[1].name = (const char*)"label_pos";
  m__tc_IR_Label_Struct[1].type = CORBA::_tc_short_get();
  m__tc_IR_Label_Struct[2].name = (const char*)"label_desc";
  m__tc_IR_Label_Struct[2].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_IR_Label_Struct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/IR_Label_Struct:1.0", "IR_Label_Struct",
    &m__tc_IR_Label_Struct);

  VISAnyHelperManager::add(&s__tc_IR_Label_Struct, _itransport_IR_Label_Struct_Helper::factory);

  s_init = 0;
  itransport::_tc_IR_Label_Struct = &s__tc_IR_Label_Struct;
  return itransport::_tc_IR_Label_Struct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Label_Struct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Label_Struct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct& _s) {
    _strm << _s.label_id;

    _strm << _s.label_pos;

    _strm << _s.label_desc;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct& _s) {
    _strm >> _s.label_id;

    _strm >> _s.label_pos;

    _strm >> _s.label_desc;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct*& _obj) {
  _obj = new itransport::IR_Label_Struct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Label_Struct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::IR_Label_Struct_var& itransport::IR_Label_Struct_var::operator=(itransport::IR_Label_Struct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::IR_Label_Struct_var& itransport::IR_Label_Struct_var::operator=(const itransport::IR_Label_Struct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::IR_Label_Struct(*_var._ptr) : 
  (itransport::IR_Label_Struct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IR_Label_Struct_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IR_Label_Struct_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::IR_Label_Struct* itransport::IR_Label_Struct_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::IR_Label_Struct[_nelems];
  }
  return (::itransport::IR_Label_Struct *)NULL;
}

void itransport::IR_Label_Struct_Seq::freebuf(::itransport::IR_Label_Struct *_data) {
  if (_data)
    delete[] _data;
}

itransport::IR_Label_Struct_Seq::IR_Label_Struct_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IR_Label_Struct_Seq::IR_Label_Struct_Seq(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::IR_Label_Struct *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IR_Label_Struct_Seq::IR_Label_Struct_Seq(const itransport::IR_Label_Struct_Seq& _seq) {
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

itransport::IR_Label_Struct_Seq::~IR_Label_Struct_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IR_Label_Struct_Seq& itransport::IR_Label_Struct_Seq::operator=(const itransport::IR_Label_Struct_Seq& _seq) {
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

void itransport::IR_Label_Struct_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::IR_Label_Struct *temp = allocbuf(_newlen);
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

void itransport::IR_Label_Struct_Seq::replace(::CORBA::ULong _max,
                                              ::CORBA::ULong _len,
                                              IR_Label_Struct *_data,
                                              ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::IR_Label_Struct *itransport::IR_Label_Struct_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::IR_Label_Struct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::IR_Label_Struct* itransport::IR_Label_Struct_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::IR_Label_Struct*)(void*)_contents;
}

::itransport::IR_Label_Struct& itransport::IR_Label_Struct_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Label_Struct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::IR_Label_Struct& itransport::IR_Label_Struct_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::IR_Label_Struct *_null = 0; return (const ::itransport::IR_Label_Struct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::IR_Label_Struct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IR_Label_Struct_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IR_Label_Struct_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct_Seq_ptr& _obj) {
  _obj = new itransport::IR_Label_Struct_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IR_Label_Struct_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IR_Label_Struct_Seq_AliasHelper(const itransport::IR_Label_Struct_Seq& _val);
    _itransport_IR_Label_Struct_Seq_AliasHelper(itransport::IR_Label_Struct_Seq *_val);
    _itransport_IR_Label_Struct_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IR_Label_Struct_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IR_Label_Struct_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IR_Label_Struct_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IR_Label_Struct_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IR_Label_Struct_Seq_AliasHelper*)helper;
      return (_itransport_IR_Label_Struct_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IR_Label_Struct_Seq_AliasHelper(tc);
    };

  private:
    itransport::IR_Label_Struct_Seq* _data;
    static const char* _helper_info;
};

_itransport_IR_Label_Struct_Seq_AliasHelper::_itransport_IR_Label_Struct_Seq_AliasHelper(const itransport::IR_Label_Struct_Seq& _val)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_Seq_get()),
    _data(new itransport::IR_Label_Struct_Seq(_val)) {}

_itransport_IR_Label_Struct_Seq_AliasHelper::_itransport_IR_Label_Struct_Seq_AliasHelper(itransport::IR_Label_Struct_Seq *_val)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_Seq_get()), _data(_val) {}

_itransport_IR_Label_Struct_Seq_AliasHelper::_itransport_IR_Label_Struct_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IR_Label_Struct_Seq_get()),
    _data(new itransport::IR_Label_Struct_Seq()) {}

_itransport_IR_Label_Struct_Seq_AliasHelper::~_itransport_IR_Label_Struct_Seq_AliasHelper() { delete _data; }

const char* _itransport_IR_Label_Struct_Seq_AliasHelper::_helper_info = "itransport::IR_Label_Struct_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IR_Label_Struct_Seq& _val) {
  _a.replace(new _itransport_IR_Label_Struct_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IR_Label_Struct_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IR_Label_Struct_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_IR_Label_Struct_Seq_AliasHelper* helper = _itransport_IR_Label_Struct_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IR_Label_Struct_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::IR_Label_Struct& itransport::IR_Label_Struct_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IR_Label_Struct_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::IR_Label_Struct& itransport::IR_Label_Struct_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IR_Label_Struct_Seq*)_ptr)[_index];
  static const itransport::IR_Label_Struct_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IR_Label_Struct_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IR_Label_Struct_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IR_Label_Struct_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct_Seq = _tc_IR_Label_Struct_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IR_Label_Struct_Seq_get() {
  if(itransport::_tc_IR_Label_Struct_Seq) return itransport::_tc_IR_Label_Struct_Seq;

  static VISBoundContentTypeCode m__tc_IR_Label_Struct_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_IR_Label_Struct_get());
  VISAnyHelperManager::add(&m__tc_IR_Label_Struct_Seq_elem,
                           _itransport_IR_Label_Struct_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IR_Label_Struct_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/IR_Label_Struct_Seq:1.0", "IR_Label_Struct_Seq",
   &m__tc_IR_Label_Struct_Seq_elem);
  return &s__tc_IR_Label_Struct_Seq;
}
class  _itransport_Recipient_Struct_Helper : public VISAnyHelper {
  public:
    _itransport_Recipient_Struct_Helper(const itransport::Recipient_Struct& _val);
    _itransport_Recipient_Struct_Helper(itransport::Recipient_Struct *_val);
    _itransport_Recipient_Struct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Recipient_Struct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Recipient_Struct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Recipient_Struct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Recipient_Struct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Recipient_Struct_Helper*)helper;
      return (_itransport_Recipient_Struct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Recipient_Struct_Helper(tc);
    };

  private:
    itransport::Recipient_Struct* _data;
    static const char* _helper_info;
};

_itransport_Recipient_Struct_Helper::_itransport_Recipient_Struct_Helper(const itransport::Recipient_Struct& _val)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_get()),
    _data(new itransport::Recipient_Struct(_val)) {}

_itransport_Recipient_Struct_Helper::_itransport_Recipient_Struct_Helper(itransport::Recipient_Struct *_val)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_get()), _data(_val) {}

_itransport_Recipient_Struct_Helper::_itransport_Recipient_Struct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_get()),
    _data(new itransport::Recipient_Struct()) {}

_itransport_Recipient_Struct_Helper::~_itransport_Recipient_Struct_Helper() { delete _data; }

const char* _itransport_Recipient_Struct_Helper::_helper_info = "itransport::Recipient_Struct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Recipient_Struct& _val) {
  _a.replace(new _itransport_Recipient_Struct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Recipient_Struct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Recipient_Struct_get()))
    return (::CORBA::Boolean)0;
  _itransport_Recipient_Struct_Helper* helper = _itransport_Recipient_Struct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Recipient_Struct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Recipient_Struct = _tc_Recipient_Struct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Recipient_Struct_get() {
  if(itransport::_tc_Recipient_Struct) return itransport::_tc_Recipient_Struct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Recipient_Struct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Recipient_Struct(10);
  m__tc_Recipient_Struct.length(10);

  m__tc_Recipient_Struct[0].name = (const char*)"mr";
  m__tc_Recipient_Struct[0].type = CORBA::_tc_long_get();
  m__tc_Recipient_Struct[1].name = (const char*)"name";
  m__tc_Recipient_Struct[1].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[2].name = (const char*)"fname";
  m__tc_Recipient_Struct[2].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[3].name = (const char*)"nbfax";
  m__tc_Recipient_Struct[3].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[4].name = (const char*)"nbpager";
  m__tc_Recipient_Struct[4].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[5].name = (const char*)"nbtel1";
  m__tc_Recipient_Struct[5].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[6].name = (const char*)"nbtel2";
  m__tc_Recipient_Struct[6].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[7].name = (const char*)"nbtel3";
  m__tc_Recipient_Struct[7].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[8].name = (const char*)"grplabel";
  m__tc_Recipient_Struct[8].type = CORBA::_tc_string_get();
  m__tc_Recipient_Struct[9].name = (const char*)"diflabel";
  m__tc_Recipient_Struct[9].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_Recipient_Struct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Recipient_Struct:1.0", "Recipient_Struct",
    &m__tc_Recipient_Struct);

  VISAnyHelperManager::add(&s__tc_Recipient_Struct, _itransport_Recipient_Struct_Helper::factory);

  s_init = 0;
  itransport::_tc_Recipient_Struct = &s__tc_Recipient_Struct;
  return itransport::_tc_Recipient_Struct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Recipient_Struct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Recipient_Struct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct& _s) {
    _strm << _s.mr;

    _strm << _s.name;

    _strm << _s.fname;

    _strm << _s.nbfax;

    _strm << _s.nbpager;

    _strm << _s.nbtel1;

    _strm << _s.nbtel2;

    _strm << _s.nbtel3;

    _strm << _s.grplabel;

    _strm << _s.diflabel;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct& _s) {
    _strm >> _s.mr;

    _strm >> _s.name;

    _strm >> _s.fname;

    _strm >> _s.nbfax;

    _strm >> _s.nbpager;

    _strm >> _s.nbtel1;

    _strm >> _s.nbtel2;

    _strm >> _s.nbtel3;

    _strm >> _s.grplabel;

    _strm >> _s.diflabel;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct*& _obj) {
  _obj = new itransport::Recipient_Struct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Recipient_Struct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Recipient_Struct_var& itransport::Recipient_Struct_var::operator=(itransport::Recipient_Struct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Recipient_Struct_var& itransport::Recipient_Struct_var::operator=(const itransport::Recipient_Struct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Recipient_Struct(*_var._ptr) : 
  (itransport::Recipient_Struct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Recipient_Struct_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Recipient_Struct_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Recipient_Struct* itransport::Recipient_Struct_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Recipient_Struct[_nelems];
  }
  return (::itransport::Recipient_Struct *)NULL;
}

void itransport::Recipient_Struct_Seq::freebuf(::itransport::Recipient_Struct *_data) {
  if (_data)
    delete[] _data;
}

itransport::Recipient_Struct_Seq::Recipient_Struct_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Recipient_Struct_Seq::Recipient_Struct_Seq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::Recipient_Struct *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Recipient_Struct_Seq::Recipient_Struct_Seq(const itransport::Recipient_Struct_Seq& _seq) {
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

itransport::Recipient_Struct_Seq::~Recipient_Struct_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Recipient_Struct_Seq& itransport::Recipient_Struct_Seq::operator=(const itransport::Recipient_Struct_Seq& _seq) {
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

void itransport::Recipient_Struct_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Recipient_Struct *temp = allocbuf(_newlen);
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

void itransport::Recipient_Struct_Seq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               Recipient_Struct *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Recipient_Struct *itransport::Recipient_Struct_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Recipient_Struct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Recipient_Struct* itransport::Recipient_Struct_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Recipient_Struct*)(void*)_contents;
}

::itransport::Recipient_Struct& itransport::Recipient_Struct_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Recipient_Struct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Recipient_Struct& itransport::Recipient_Struct_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Recipient_Struct *_null = 0; return (const ::itransport::Recipient_Struct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Recipient_Struct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Recipient_Struct_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Recipient_Struct_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct_Seq_ptr& _obj) {
  _obj = new itransport::Recipient_Struct_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Recipient_Struct_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Recipient_Struct_Seq_AliasHelper(const itransport::Recipient_Struct_Seq& _val);
    _itransport_Recipient_Struct_Seq_AliasHelper(itransport::Recipient_Struct_Seq *_val);
    _itransport_Recipient_Struct_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Recipient_Struct_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Recipient_Struct_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Recipient_Struct_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Recipient_Struct_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Recipient_Struct_Seq_AliasHelper*)helper;
      return (_itransport_Recipient_Struct_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Recipient_Struct_Seq_AliasHelper(tc);
    };

  private:
    itransport::Recipient_Struct_Seq* _data;
    static const char* _helper_info;
};

_itransport_Recipient_Struct_Seq_AliasHelper::_itransport_Recipient_Struct_Seq_AliasHelper(const itransport::Recipient_Struct_Seq& _val)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_Seq_get()),
    _data(new itransport::Recipient_Struct_Seq(_val)) {}

_itransport_Recipient_Struct_Seq_AliasHelper::_itransport_Recipient_Struct_Seq_AliasHelper(itransport::Recipient_Struct_Seq *_val)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_Seq_get()), _data(_val) {}

_itransport_Recipient_Struct_Seq_AliasHelper::_itransport_Recipient_Struct_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Recipient_Struct_Seq_get()),
    _data(new itransport::Recipient_Struct_Seq()) {}

_itransport_Recipient_Struct_Seq_AliasHelper::~_itransport_Recipient_Struct_Seq_AliasHelper() { delete _data; }

const char* _itransport_Recipient_Struct_Seq_AliasHelper::_helper_info = "itransport::Recipient_Struct_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Recipient_Struct_Seq& _val) {
  _a.replace(new _itransport_Recipient_Struct_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Recipient_Struct_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Recipient_Struct_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Recipient_Struct_Seq_AliasHelper* helper = _itransport_Recipient_Struct_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Recipient_Struct_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Recipient_Struct& itransport::Recipient_Struct_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Recipient_Struct_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Recipient_Struct& itransport::Recipient_Struct_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Recipient_Struct_Seq*)_ptr)[_index];
  static const itransport::Recipient_Struct_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Recipient_Struct_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Recipient_Struct_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Recipient_Struct_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Recipient_Struct_Seq = _tc_Recipient_Struct_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Recipient_Struct_Seq_get() {
  if(itransport::_tc_Recipient_Struct_Seq) return itransport::_tc_Recipient_Struct_Seq;

  static VISBoundContentTypeCode m__tc_Recipient_Struct_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Recipient_Struct_get());
  VISAnyHelperManager::add(&m__tc_Recipient_Struct_Seq_elem,
                           _itransport_Recipient_Struct_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Recipient_Struct_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Recipient_Struct_Seq:1.0", "Recipient_Struct_Seq",
   &m__tc_Recipient_Struct_Seq_elem);
  return &s__tc_Recipient_Struct_Seq;
}
class  _itransport_TestData_Helper : public VISAnyHelper {
  public:
    _itransport_TestData_Helper(const itransport::TestData& _val);
    _itransport_TestData_Helper(itransport::TestData *_val);
    _itransport_TestData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_TestData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_TestData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::TestData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_TestData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_TestData_Helper*)helper;
      return (_itransport_TestData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_TestData_Helper(tc);
    };

  private:
    itransport::TestData* _data;
    static const char* _helper_info;
};

_itransport_TestData_Helper::_itransport_TestData_Helper(const itransport::TestData& _val)
  : VISAnyHelper(itransport::_tc_TestData_get()),
    _data(new itransport::TestData(_val)) {}

_itransport_TestData_Helper::_itransport_TestData_Helper(itransport::TestData *_val)
  : VISAnyHelper(itransport::_tc_TestData_get()), _data(_val) {}

_itransport_TestData_Helper::_itransport_TestData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_TestData_get()),
    _data(new itransport::TestData()) {}

_itransport_TestData_Helper::~_itransport_TestData_Helper() { delete _data; }

const char* _itransport_TestData_Helper::_helper_info = "itransport::TestData";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::TestData& _val) {
  _a.replace(new _itransport_TestData_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::TestData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_TestData_get()))
    return (::CORBA::Boolean)0;
  _itransport_TestData_Helper* helper = _itransport_TestData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::TestData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_TestData = _tc_TestData_get();
}
::CORBA::TypeCode_ptr itransport::_tc_TestData_get() {
  if(itransport::_tc_TestData) return itransport::_tc_TestData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/TestData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_TestData(2);
  m__tc_TestData.length(2);

  m__tc_TestData[0].name = (const char*)"name";
  m__tc_TestData[0].type = CORBA::_tc_string_get();
  m__tc_TestData[1].name = (const char*)"salary";
  m__tc_TestData[1].type = CORBA::_tc_float_get();

  static VISNamedContainerTypeCode s__tc_TestData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/TestData:1.0", "TestData",
    &m__tc_TestData);

  VISAnyHelperManager::add(&s__tc_TestData, _itransport_TestData_Helper::factory);

  s_init = 0;
  itransport::_tc_TestData = &s__tc_TestData;
  return itransport::_tc_TestData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::TestData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::TestData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData& _s) {
    _strm << _s.name;

    _strm << _s.salary;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData& _s) {
    _strm >> _s.name;

    _strm >> _s.salary;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData*& _obj) {
  _obj = new itransport::TestData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::TestData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::TestData_var& itransport::TestData_var::operator=(itransport::TestData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::TestData_var& itransport::TestData_var::operator=(const itransport::TestData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::TestData(*_var._ptr) : 
  (itransport::TestData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::TestData_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::TestData_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::TestData* itransport::TestData_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::TestData[_nelems];
  }
  return (::itransport::TestData *)NULL;
}

void itransport::TestData_Seq::freebuf(::itransport::TestData *_data) {
  if (_data)
    delete[] _data;
}

itransport::TestData_Seq::TestData_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::TestData_Seq::TestData_Seq(::CORBA::ULong _max,
                                       ::CORBA::ULong _len,
                                       ::itransport::TestData *_data,
                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::TestData_Seq::TestData_Seq(const itransport::TestData_Seq& _seq) {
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

itransport::TestData_Seq::~TestData_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::TestData_Seq& itransport::TestData_Seq::operator=(const itransport::TestData_Seq& _seq) {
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

void itransport::TestData_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::TestData *temp = allocbuf(_newlen);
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

void itransport::TestData_Seq::replace(::CORBA::ULong _max,
                                       ::CORBA::ULong _len, TestData *_data,
                                       ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::TestData *itransport::TestData_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::TestData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::TestData* itransport::TestData_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::TestData*)(void*)_contents;
}

::itransport::TestData& itransport::TestData_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::TestData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::TestData& itransport::TestData_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::TestData *_null = 0; return (const ::itransport::TestData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::TestData*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::TestData_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::TestData_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData_Seq_ptr& _obj) {
  _obj = new itransport::TestData_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_TestData_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_TestData_Seq_AliasHelper(const itransport::TestData_Seq& _val);
    _itransport_TestData_Seq_AliasHelper(itransport::TestData_Seq *_val);
    _itransport_TestData_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_TestData_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_TestData_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::TestData_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_TestData_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_TestData_Seq_AliasHelper*)helper;
      return (_itransport_TestData_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_TestData_Seq_AliasHelper(tc);
    };

  private:
    itransport::TestData_Seq* _data;
    static const char* _helper_info;
};

_itransport_TestData_Seq_AliasHelper::_itransport_TestData_Seq_AliasHelper(const itransport::TestData_Seq& _val)
  : VISAnyHelper(itransport::_tc_TestData_Seq_get()),
    _data(new itransport::TestData_Seq(_val)) {}

_itransport_TestData_Seq_AliasHelper::_itransport_TestData_Seq_AliasHelper(itransport::TestData_Seq *_val)
  : VISAnyHelper(itransport::_tc_TestData_Seq_get()), _data(_val) {}

_itransport_TestData_Seq_AliasHelper::_itransport_TestData_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_TestData_Seq_get()),
    _data(new itransport::TestData_Seq()) {}

_itransport_TestData_Seq_AliasHelper::~_itransport_TestData_Seq_AliasHelper() { delete _data; }

const char* _itransport_TestData_Seq_AliasHelper::_helper_info = "itransport::TestData_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::TestData_Seq& _val) {
  _a.replace(new _itransport_TestData_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::TestData_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_TestData_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_TestData_Seq_AliasHelper* helper = _itransport_TestData_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::TestData_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::TestData& itransport::TestData_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::TestData_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::TestData& itransport::TestData_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::TestData_Seq*)_ptr)[_index];
  static const itransport::TestData_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TestData_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TestData_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::TestData_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_TestData_Seq = _tc_TestData_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_TestData_Seq_get() {
  if(itransport::_tc_TestData_Seq) return itransport::_tc_TestData_Seq;

  static VISBoundContentTypeCode m__tc_TestData_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_TestData_get());
  VISAnyHelperManager::add(&m__tc_TestData_Seq_elem,
                           _itransport_TestData_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_TestData_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/TestData_Seq:1.0",
   "TestData_Seq", &m__tc_TestData_Seq_elem);
  return &s__tc_TestData_Seq;
}
class  _itransport_T_TIP_Helper : public VISAnyHelper {
  public:
    _itransport_T_TIP_Helper(const itransport::T_TIP& _val);
    _itransport_T_TIP_Helper(itransport::T_TIP *_val);
    _itransport_T_TIP_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TIP_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TIP_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TIP); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TIP_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TIP_Helper*)helper;
      return (_itransport_T_TIP_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TIP_Helper(tc);
    };

  private:
    itransport::T_TIP* _data;
    static const char* _helper_info;
};

_itransport_T_TIP_Helper::_itransport_T_TIP_Helper(const itransport::T_TIP& _val)
  : VISAnyHelper(itransport::_tc_T_TIP_get()),
    _data(new itransport::T_TIP(_val)) {}

_itransport_T_TIP_Helper::_itransport_T_TIP_Helper(itransport::T_TIP *_val)
  : VISAnyHelper(itransport::_tc_T_TIP_get()), _data(_val) {}

_itransport_T_TIP_Helper::_itransport_T_TIP_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TIP_get()), _data(new itransport::T_TIP()) {}

_itransport_T_TIP_Helper::~_itransport_T_TIP_Helper() { delete _data; }

const char* _itransport_T_TIP_Helper::_helper_info = "itransport::T_TIP";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TIP& _val) {
  _a.replace(new _itransport_T_TIP_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TIP& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TIP_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TIP_Helper* helper = _itransport_T_TIP_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TIP*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TIP = _tc_T_TIP_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TIP_get() {
  if(itransport::_tc_T_TIP) return itransport::_tc_T_TIP;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TIP:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TIP(25);
  m__tc_T_TIP.length(25);

  m__tc_T_TIP[0].name = (const char*)"eway_code";
  m__tc_T_TIP[0].type = CORBA::_tc_long_get();
  m__tc_T_TIP[1].name = (const char*)"category_label";
  m__tc_T_TIP[1].type = CORBA::_tc_long_get();
  m__tc_T_TIP[2].name = (const char*)"Inhibition";
  m__tc_T_TIP[2].type = CORBA::_tc_long_get();
  m__tc_T_TIP[3].name = (const char*)"seq_No";
  m__tc_T_TIP[3].type = CORBA::_tc_long_get();
  m__tc_T_TIP[4].name = (const char*)"templateId";
  m__tc_T_TIP[4].type = CORBA::_tc_long_get();
  m__tc_T_TIP[5].name = (const char*)"Line1";
  m__tc_T_TIP[5].type = CORBA::_tc_string_get();
  m__tc_T_TIP[6].name = (const char*)"Line2";
  m__tc_T_TIP[6].type = CORBA::_tc_string_get();
  m__tc_T_TIP[7].name = (const char*)"Line3";
  m__tc_T_TIP[7].type = CORBA::_tc_string_get();
  m__tc_T_TIP[8].name = (const char*)"Line4";
  m__tc_T_TIP[8].type = CORBA::_tc_string_get();
  m__tc_T_TIP[9].name = (const char*)"Line5";
  m__tc_T_TIP[9].type = CORBA::_tc_string_get();
  m__tc_T_TIP[10].name = (const char*)"Line6";
  m__tc_T_TIP[10].type = CORBA::_tc_string_get();
  m__tc_T_TIP[11].name = (const char*)"LineColor1";
  m__tc_T_TIP[11].type = CORBA::_tc_string_get();
  m__tc_T_TIP[12].name = (const char*)"LineColor2";
  m__tc_T_TIP[12].type = CORBA::_tc_string_get();
  m__tc_T_TIP[13].name = (const char*)"LineColor3";
  m__tc_T_TIP[13].type = CORBA::_tc_string_get();
  m__tc_T_TIP[14].name = (const char*)"LineColor4";
  m__tc_T_TIP[14].type = CORBA::_tc_string_get();
  m__tc_T_TIP[15].name = (const char*)"LineColor5";
  m__tc_T_TIP[15].type = CORBA::_tc_string_get();
  m__tc_T_TIP[16].name = (const char*)"LineColor6";
  m__tc_T_TIP[16].type = CORBA::_tc_string_get();
  m__tc_T_TIP[17].name = (const char*)"PicCode1";
  m__tc_T_TIP[17].type = CORBA::_tc_short_get();
  m__tc_T_TIP[18].name = (const char*)"PicCode2";
  m__tc_T_TIP[18].type = CORBA::_tc_short_get();
  m__tc_T_TIP[19].name = (const char*)"PicCode3";
  m__tc_T_TIP[19].type = CORBA::_tc_short_get();
  m__tc_T_TIP[20].name = (const char*)"PicCode4";
  m__tc_T_TIP[20].type = CORBA::_tc_short_get();
  m__tc_T_TIP[21].name = (const char*)"PicCode5";
  m__tc_T_TIP[21].type = CORBA::_tc_short_get();
  m__tc_T_TIP[22].name = (const char*)"Flashing";
  m__tc_T_TIP[22].type = CORBA::_tc_short_get();
  m__tc_T_TIP[23].name = (const char*)"DisplayMode";
  m__tc_T_TIP[23].type = CORBA::_tc_octet_get();
  m__tc_T_TIP[24].name = (const char*)"ToggleMode";
  m__tc_T_TIP[24].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_T_TIP(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TIP:1.0", "T_TIP",
    &m__tc_T_TIP);

  VISAnyHelperManager::add(&s__tc_T_TIP, _itransport_T_TIP_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TIP = &s__tc_T_TIP;
  return itransport::_tc_T_TIP;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TIP::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TIP::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP& _s) {
    _strm << _s.eway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.templateId;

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

    _strm << _s.Flashing;

    _strm << _s.DisplayMode;

    _strm << _s.ToggleMode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP& _s) {
    _strm >> _s.eway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.templateId;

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

    _strm >> _s.Flashing;

    _strm >> _s.DisplayMode;

    _strm >> _s.ToggleMode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP*& _obj) {
  _obj = new itransport::T_TIP();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TIP;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TIP_var& itransport::T_TIP_var::operator=(itransport::T_TIP* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TIP_var& itransport::T_TIP_var::operator=(const itransport::T_TIP_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TIP(*_var._ptr) : 
  (itransport::T_TIP*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TIP_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TIP_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TIP* itransport::T_TIP_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TIP[_nelems];
  }
  return (::itransport::T_TIP *)NULL;
}

void itransport::T_TIP_Seq::freebuf(::itransport::T_TIP *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TIP_Seq::T_TIP_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TIP_Seq::T_TIP_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TIP *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TIP_Seq::T_TIP_Seq(const itransport::T_TIP_Seq& _seq) {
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

itransport::T_TIP_Seq::~T_TIP_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TIP_Seq& itransport::T_TIP_Seq::operator=(const itransport::T_TIP_Seq& _seq) {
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

void itransport::T_TIP_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TIP *temp = allocbuf(_newlen);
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

void itransport::T_TIP_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TIP *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TIP *itransport::T_TIP_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TIP*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TIP* itransport::T_TIP_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TIP*)(void*)_contents;
}

::itransport::T_TIP& itransport::T_TIP_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TIP *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TIP& itransport::T_TIP_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TIP *_null = 0; return (const ::itransport::T_TIP&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TIP*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TIP_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TIP_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP_Seq_ptr& _obj) {
  _obj = new itransport::T_TIP_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TIP_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TIP_Seq_AliasHelper(const itransport::T_TIP_Seq& _val);
    _itransport_T_TIP_Seq_AliasHelper(itransport::T_TIP_Seq *_val);
    _itransport_T_TIP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TIP_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TIP_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TIP_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TIP_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TIP_Seq_AliasHelper*)helper;
      return (_itransport_T_TIP_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TIP_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TIP_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TIP_Seq_AliasHelper::_itransport_T_TIP_Seq_AliasHelper(const itransport::T_TIP_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TIP_Seq_get()),
    _data(new itransport::T_TIP_Seq(_val)) {}

_itransport_T_TIP_Seq_AliasHelper::_itransport_T_TIP_Seq_AliasHelper(itransport::T_TIP_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TIP_Seq_get()), _data(_val) {}

_itransport_T_TIP_Seq_AliasHelper::_itransport_T_TIP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TIP_Seq_get()),
    _data(new itransport::T_TIP_Seq()) {}

_itransport_T_TIP_Seq_AliasHelper::~_itransport_T_TIP_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TIP_Seq_AliasHelper::_helper_info = "itransport::T_TIP_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TIP_Seq& _val) {
  _a.replace(new _itransport_T_TIP_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TIP_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TIP_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TIP_Seq_AliasHelper* helper = _itransport_T_TIP_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TIP_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TIP& itransport::T_TIP_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TIP_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TIP& itransport::T_TIP_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TIP_Seq*)_ptr)[_index];
  static const itransport::T_TIP_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIP_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIP_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TIP_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TIP_Seq = _tc_T_TIP_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TIP_Seq_get() {
  if(itransport::_tc_T_TIP_Seq) return itransport::_tc_T_TIP_Seq;

  static VISBoundContentTypeCode m__tc_T_TIP_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TIP_get());
  VISAnyHelperManager::add(&m__tc_T_TIP_Seq_elem,
                           _itransport_T_TIP_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TIP_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TIP_Seq:1.0",
   "T_TIP_Seq", &m__tc_T_TIP_Seq_elem);
  return &s__tc_T_TIP_Seq;
}
class  _itransport_T_TEP_Helper : public VISAnyHelper {
  public:
    _itransport_T_TEP_Helper(const itransport::T_TEP& _val);
    _itransport_T_TEP_Helper(itransport::T_TEP *_val);
    _itransport_T_TEP_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TEP_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TEP_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TEP); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TEP_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TEP_Helper*)helper;
      return (_itransport_T_TEP_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TEP_Helper(tc);
    };

  private:
    itransport::T_TEP* _data;
    static const char* _helper_info;
};

_itransport_T_TEP_Helper::_itransport_T_TEP_Helper(const itransport::T_TEP& _val)
  : VISAnyHelper(itransport::_tc_T_TEP_get()),
    _data(new itransport::T_TEP(_val)) {}

_itransport_T_TEP_Helper::_itransport_T_TEP_Helper(itransport::T_TEP *_val)
  : VISAnyHelper(itransport::_tc_T_TEP_get()), _data(_val) {}

_itransport_T_TEP_Helper::_itransport_T_TEP_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TEP_get()), _data(new itransport::T_TEP()) {}

_itransport_T_TEP_Helper::~_itransport_T_TEP_Helper() { delete _data; }

const char* _itransport_T_TEP_Helper::_helper_info = "itransport::T_TEP";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TEP& _val) {
  _a.replace(new _itransport_T_TEP_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TEP& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TEP_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TEP_Helper* helper = _itransport_T_TEP_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TEP*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TEP = _tc_T_TEP_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TEP_get() {
  if(itransport::_tc_T_TEP) return itransport::_tc_T_TEP;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TEP:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TEP(25);
  m__tc_T_TEP.length(25);

  m__tc_T_TEP[0].name = (const char*)"eway_code";
  m__tc_T_TEP[0].type = CORBA::_tc_long_get();
  m__tc_T_TEP[1].name = (const char*)"category_label";
  m__tc_T_TEP[1].type = CORBA::_tc_long_get();
  m__tc_T_TEP[2].name = (const char*)"Inhibition";
  m__tc_T_TEP[2].type = CORBA::_tc_long_get();
  m__tc_T_TEP[3].name = (const char*)"seq_No";
  m__tc_T_TEP[3].type = CORBA::_tc_long_get();
  m__tc_T_TEP[4].name = (const char*)"templateId";
  m__tc_T_TEP[4].type = CORBA::_tc_long_get();
  m__tc_T_TEP[5].name = (const char*)"Line1";
  m__tc_T_TEP[5].type = CORBA::_tc_string_get();
  m__tc_T_TEP[6].name = (const char*)"Line2";
  m__tc_T_TEP[6].type = CORBA::_tc_string_get();
  m__tc_T_TEP[7].name = (const char*)"Line3";
  m__tc_T_TEP[7].type = CORBA::_tc_string_get();
  m__tc_T_TEP[8].name = (const char*)"Line4";
  m__tc_T_TEP[8].type = CORBA::_tc_string_get();
  m__tc_T_TEP[9].name = (const char*)"Line5";
  m__tc_T_TEP[9].type = CORBA::_tc_string_get();
  m__tc_T_TEP[10].name = (const char*)"Line6";
  m__tc_T_TEP[10].type = CORBA::_tc_string_get();
  m__tc_T_TEP[11].name = (const char*)"LineColor1";
  m__tc_T_TEP[11].type = CORBA::_tc_string_get();
  m__tc_T_TEP[12].name = (const char*)"LineColor2";
  m__tc_T_TEP[12].type = CORBA::_tc_string_get();
  m__tc_T_TEP[13].name = (const char*)"LineColor3";
  m__tc_T_TEP[13].type = CORBA::_tc_string_get();
  m__tc_T_TEP[14].name = (const char*)"LineColor4";
  m__tc_T_TEP[14].type = CORBA::_tc_string_get();
  m__tc_T_TEP[15].name = (const char*)"LineColor5";
  m__tc_T_TEP[15].type = CORBA::_tc_string_get();
  m__tc_T_TEP[16].name = (const char*)"LineColor6";
  m__tc_T_TEP[16].type = CORBA::_tc_string_get();
  m__tc_T_TEP[17].name = (const char*)"PicCode1";
  m__tc_T_TEP[17].type = CORBA::_tc_short_get();
  m__tc_T_TEP[18].name = (const char*)"PicCode2";
  m__tc_T_TEP[18].type = CORBA::_tc_short_get();
  m__tc_T_TEP[19].name = (const char*)"PicCode3";
  m__tc_T_TEP[19].type = CORBA::_tc_short_get();
  m__tc_T_TEP[20].name = (const char*)"PicCode4";
  m__tc_T_TEP[20].type = CORBA::_tc_short_get();
  m__tc_T_TEP[21].name = (const char*)"PicCode5";
  m__tc_T_TEP[21].type = CORBA::_tc_short_get();
  m__tc_T_TEP[22].name = (const char*)"Flashing";
  m__tc_T_TEP[22].type = CORBA::_tc_short_get();
  m__tc_T_TEP[23].name = (const char*)"DisplayMode";
  m__tc_T_TEP[23].type = CORBA::_tc_octet_get();
  m__tc_T_TEP[24].name = (const char*)"ToggleMode";
  m__tc_T_TEP[24].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_T_TEP(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TEP:1.0", "T_TEP",
    &m__tc_T_TEP);

  VISAnyHelperManager::add(&s__tc_T_TEP, _itransport_T_TEP_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TEP = &s__tc_T_TEP;
  return itransport::_tc_T_TEP;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TEP::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TEP::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP& _s) {
    _strm << _s.eway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.templateId;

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

    _strm << _s.Flashing;

    _strm << _s.DisplayMode;

    _strm << _s.ToggleMode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP& _s) {
    _strm >> _s.eway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.templateId;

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

    _strm >> _s.Flashing;

    _strm >> _s.DisplayMode;

    _strm >> _s.ToggleMode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP*& _obj) {
  _obj = new itransport::T_TEP();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TEP;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TEP_var& itransport::T_TEP_var::operator=(itransport::T_TEP* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TEP_var& itransport::T_TEP_var::operator=(const itransport::T_TEP_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TEP(*_var._ptr) : 
  (itransport::T_TEP*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TEP_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TEP_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TEP* itransport::T_TEP_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TEP[_nelems];
  }
  return (::itransport::T_TEP *)NULL;
}

void itransport::T_TEP_Seq::freebuf(::itransport::T_TEP *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TEP_Seq::T_TEP_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TEP_Seq::T_TEP_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TEP *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TEP_Seq::T_TEP_Seq(const itransport::T_TEP_Seq& _seq) {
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

itransport::T_TEP_Seq::~T_TEP_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TEP_Seq& itransport::T_TEP_Seq::operator=(const itransport::T_TEP_Seq& _seq) {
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

void itransport::T_TEP_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TEP *temp = allocbuf(_newlen);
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

void itransport::T_TEP_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TEP *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TEP *itransport::T_TEP_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TEP*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TEP* itransport::T_TEP_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TEP*)(void*)_contents;
}

::itransport::T_TEP& itransport::T_TEP_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TEP *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TEP& itransport::T_TEP_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TEP *_null = 0; return (const ::itransport::T_TEP&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TEP*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TEP_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TEP_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP_Seq_ptr& _obj) {
  _obj = new itransport::T_TEP_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TEP_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TEP_Seq_AliasHelper(const itransport::T_TEP_Seq& _val);
    _itransport_T_TEP_Seq_AliasHelper(itransport::T_TEP_Seq *_val);
    _itransport_T_TEP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TEP_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TEP_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TEP_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TEP_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TEP_Seq_AliasHelper*)helper;
      return (_itransport_T_TEP_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TEP_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TEP_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TEP_Seq_AliasHelper::_itransport_T_TEP_Seq_AliasHelper(const itransport::T_TEP_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TEP_Seq_get()),
    _data(new itransport::T_TEP_Seq(_val)) {}

_itransport_T_TEP_Seq_AliasHelper::_itransport_T_TEP_Seq_AliasHelper(itransport::T_TEP_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TEP_Seq_get()), _data(_val) {}

_itransport_T_TEP_Seq_AliasHelper::_itransport_T_TEP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TEP_Seq_get()),
    _data(new itransport::T_TEP_Seq()) {}

_itransport_T_TEP_Seq_AliasHelper::~_itransport_T_TEP_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TEP_Seq_AliasHelper::_helper_info = "itransport::T_TEP_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TEP_Seq& _val) {
  _a.replace(new _itransport_T_TEP_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TEP_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TEP_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TEP_Seq_AliasHelper* helper = _itransport_T_TEP_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TEP_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TEP& itransport::T_TEP_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TEP_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TEP& itransport::T_TEP_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TEP_Seq*)_ptr)[_index];
  static const itransport::T_TEP_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TEP_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TEP_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TEP_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TEP_Seq = _tc_T_TEP_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TEP_Seq_get() {
  if(itransport::_tc_T_TEP_Seq) return itransport::_tc_T_TEP_Seq;

  static VISBoundContentTypeCode m__tc_T_TEP_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TEP_get());
  VISAnyHelperManager::add(&m__tc_T_TEP_Seq_elem,
                           _itransport_T_TEP_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TEP_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TEP_Seq:1.0",
   "T_TEP_Seq", &m__tc_T_TEP_Seq_elem);
  return &s__tc_T_TEP_Seq;
}
class  _itransport_T_TTP_Helper : public VISAnyHelper {
  public:
    _itransport_T_TTP_Helper(const itransport::T_TTP& _val);
    _itransport_T_TTP_Helper(itransport::T_TTP *_val);
    _itransport_T_TTP_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TTP_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TTP_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TTP); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TTP_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TTP_Helper*)helper;
      return (_itransport_T_TTP_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TTP_Helper(tc);
    };

  private:
    itransport::T_TTP* _data;
    static const char* _helper_info;
};

_itransport_T_TTP_Helper::_itransport_T_TTP_Helper(const itransport::T_TTP& _val)
  : VISAnyHelper(itransport::_tc_T_TTP_get()),
    _data(new itransport::T_TTP(_val)) {}

_itransport_T_TTP_Helper::_itransport_T_TTP_Helper(itransport::T_TTP *_val)
  : VISAnyHelper(itransport::_tc_T_TTP_get()), _data(_val) {}

_itransport_T_TTP_Helper::_itransport_T_TTP_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TTP_get()), _data(new itransport::T_TTP()) {}

_itransport_T_TTP_Helper::~_itransport_T_TTP_Helper() { delete _data; }

const char* _itransport_T_TTP_Helper::_helper_info = "itransport::T_TTP";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TTP& _val) {
  _a.replace(new _itransport_T_TTP_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TTP& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TTP_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TTP_Helper* helper = _itransport_T_TTP_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TTP*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TTP = _tc_T_TTP_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TTP_get() {
  if(itransport::_tc_T_TTP) return itransport::_tc_T_TTP;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TTP:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TTP(25);
  m__tc_T_TTP.length(25);

  m__tc_T_TTP[0].name = (const char*)"eway_code";
  m__tc_T_TTP[0].type = CORBA::_tc_long_get();
  m__tc_T_TTP[1].name = (const char*)"category_label";
  m__tc_T_TTP[1].type = CORBA::_tc_long_get();
  m__tc_T_TTP[2].name = (const char*)"Inhibition";
  m__tc_T_TTP[2].type = CORBA::_tc_long_get();
  m__tc_T_TTP[3].name = (const char*)"seq_No";
  m__tc_T_TTP[3].type = CORBA::_tc_long_get();
  m__tc_T_TTP[4].name = (const char*)"templateId";
  m__tc_T_TTP[4].type = CORBA::_tc_long_get();
  m__tc_T_TTP[5].name = (const char*)"Line1";
  m__tc_T_TTP[5].type = CORBA::_tc_string_get();
  m__tc_T_TTP[6].name = (const char*)"Line2";
  m__tc_T_TTP[6].type = CORBA::_tc_string_get();
  m__tc_T_TTP[7].name = (const char*)"Line3";
  m__tc_T_TTP[7].type = CORBA::_tc_string_get();
  m__tc_T_TTP[8].name = (const char*)"Line4";
  m__tc_T_TTP[8].type = CORBA::_tc_string_get();
  m__tc_T_TTP[9].name = (const char*)"Line5";
  m__tc_T_TTP[9].type = CORBA::_tc_string_get();
  m__tc_T_TTP[10].name = (const char*)"Line6";
  m__tc_T_TTP[10].type = CORBA::_tc_string_get();
  m__tc_T_TTP[11].name = (const char*)"LineColor1";
  m__tc_T_TTP[11].type = CORBA::_tc_string_get();
  m__tc_T_TTP[12].name = (const char*)"LineColor2";
  m__tc_T_TTP[12].type = CORBA::_tc_string_get();
  m__tc_T_TTP[13].name = (const char*)"LineColor3";
  m__tc_T_TTP[13].type = CORBA::_tc_string_get();
  m__tc_T_TTP[14].name = (const char*)"LineColor4";
  m__tc_T_TTP[14].type = CORBA::_tc_string_get();
  m__tc_T_TTP[15].name = (const char*)"LineColor5";
  m__tc_T_TTP[15].type = CORBA::_tc_string_get();
  m__tc_T_TTP[16].name = (const char*)"LineColor6";
  m__tc_T_TTP[16].type = CORBA::_tc_string_get();
  m__tc_T_TTP[17].name = (const char*)"PicCode1";
  m__tc_T_TTP[17].type = CORBA::_tc_short_get();
  m__tc_T_TTP[18].name = (const char*)"PicCode2";
  m__tc_T_TTP[18].type = CORBA::_tc_short_get();
  m__tc_T_TTP[19].name = (const char*)"PicCode3";
  m__tc_T_TTP[19].type = CORBA::_tc_short_get();
  m__tc_T_TTP[20].name = (const char*)"PicCode4";
  m__tc_T_TTP[20].type = CORBA::_tc_short_get();
  m__tc_T_TTP[21].name = (const char*)"PicCode5";
  m__tc_T_TTP[21].type = CORBA::_tc_short_get();
  m__tc_T_TTP[22].name = (const char*)"Flashing";
  m__tc_T_TTP[22].type = CORBA::_tc_short_get();
  m__tc_T_TTP[23].name = (const char*)"DisplayMode";
  m__tc_T_TTP[23].type = CORBA::_tc_octet_get();
  m__tc_T_TTP[24].name = (const char*)"ToggleMode";
  m__tc_T_TTP[24].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_T_TTP(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TTP:1.0", "T_TTP",
    &m__tc_T_TTP);

  VISAnyHelperManager::add(&s__tc_T_TTP, _itransport_T_TTP_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TTP = &s__tc_T_TTP;
  return itransport::_tc_T_TTP;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TTP::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TTP::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP& _s) {
    _strm << _s.eway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.templateId;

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

    _strm << _s.Flashing;

    _strm << _s.DisplayMode;

    _strm << _s.ToggleMode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP& _s) {
    _strm >> _s.eway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.templateId;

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

    _strm >> _s.Flashing;

    _strm >> _s.DisplayMode;

    _strm >> _s.ToggleMode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP*& _obj) {
  _obj = new itransport::T_TTP();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TTP;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TTP_var& itransport::T_TTP_var::operator=(itransport::T_TTP* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TTP_var& itransport::T_TTP_var::operator=(const itransport::T_TTP_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TTP(*_var._ptr) : 
  (itransport::T_TTP*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TTP_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TTP_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TTP* itransport::T_TTP_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TTP[_nelems];
  }
  return (::itransport::T_TTP *)NULL;
}

void itransport::T_TTP_Seq::freebuf(::itransport::T_TTP *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TTP_Seq::T_TTP_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TTP_Seq::T_TTP_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TTP *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TTP_Seq::T_TTP_Seq(const itransport::T_TTP_Seq& _seq) {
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

itransport::T_TTP_Seq::~T_TTP_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TTP_Seq& itransport::T_TTP_Seq::operator=(const itransport::T_TTP_Seq& _seq) {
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

void itransport::T_TTP_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TTP *temp = allocbuf(_newlen);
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

void itransport::T_TTP_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TTP *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TTP *itransport::T_TTP_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TTP*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TTP* itransport::T_TTP_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TTP*)(void*)_contents;
}

::itransport::T_TTP& itransport::T_TTP_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TTP *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TTP& itransport::T_TTP_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TTP *_null = 0; return (const ::itransport::T_TTP&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TTP*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TTP_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TTP_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP_Seq_ptr& _obj) {
  _obj = new itransport::T_TTP_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TTP_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TTP_Seq_AliasHelper(const itransport::T_TTP_Seq& _val);
    _itransport_T_TTP_Seq_AliasHelper(itransport::T_TTP_Seq *_val);
    _itransport_T_TTP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TTP_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TTP_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TTP_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TTP_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TTP_Seq_AliasHelper*)helper;
      return (_itransport_T_TTP_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TTP_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TTP_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TTP_Seq_AliasHelper::_itransport_T_TTP_Seq_AliasHelper(const itransport::T_TTP_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TTP_Seq_get()),
    _data(new itransport::T_TTP_Seq(_val)) {}

_itransport_T_TTP_Seq_AliasHelper::_itransport_T_TTP_Seq_AliasHelper(itransport::T_TTP_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TTP_Seq_get()), _data(_val) {}

_itransport_T_TTP_Seq_AliasHelper::_itransport_T_TTP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TTP_Seq_get()),
    _data(new itransport::T_TTP_Seq()) {}

_itransport_T_TTP_Seq_AliasHelper::~_itransport_T_TTP_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TTP_Seq_AliasHelper::_helper_info = "itransport::T_TTP_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TTP_Seq& _val) {
  _a.replace(new _itransport_T_TTP_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TTP_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TTP_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TTP_Seq_AliasHelper* helper = _itransport_T_TTP_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TTP_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TTP& itransport::T_TTP_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TTP_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TTP& itransport::T_TTP_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TTP_Seq*)_ptr)[_index];
  static const itransport::T_TTP_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TTP_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TTP_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TTP_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TTP_Seq = _tc_T_TTP_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TTP_Seq_get() {
  if(itransport::_tc_T_TTP_Seq) return itransport::_tc_T_TTP_Seq;

  static VISBoundContentTypeCode m__tc_T_TTP_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TTP_get());
  VISAnyHelperManager::add(&m__tc_T_TTP_Seq_elem,
                           _itransport_T_TTP_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TTP_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TTP_Seq:1.0",
   "T_TTP_Seq", &m__tc_T_TTP_Seq_elem);
  return &s__tc_T_TTP_Seq;
}
class  _itransport_T_TSP_Helper : public VISAnyHelper {
  public:
    _itransport_T_TSP_Helper(const itransport::T_TSP& _val);
    _itransport_T_TSP_Helper(itransport::T_TSP *_val);
    _itransport_T_TSP_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TSP_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TSP_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TSP); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TSP_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TSP_Helper*)helper;
      return (_itransport_T_TSP_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TSP_Helper(tc);
    };

  private:
    itransport::T_TSP* _data;
    static const char* _helper_info;
};

_itransport_T_TSP_Helper::_itransport_T_TSP_Helper(const itransport::T_TSP& _val)
  : VISAnyHelper(itransport::_tc_T_TSP_get()),
    _data(new itransport::T_TSP(_val)) {}

_itransport_T_TSP_Helper::_itransport_T_TSP_Helper(itransport::T_TSP *_val)
  : VISAnyHelper(itransport::_tc_T_TSP_get()), _data(_val) {}

_itransport_T_TSP_Helper::_itransport_T_TSP_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TSP_get()), _data(new itransport::T_TSP()) {}

_itransport_T_TSP_Helper::~_itransport_T_TSP_Helper() { delete _data; }

const char* _itransport_T_TSP_Helper::_helper_info = "itransport::T_TSP";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TSP& _val) {
  _a.replace(new _itransport_T_TSP_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TSP& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TSP_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TSP_Helper* helper = _itransport_T_TSP_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TSP*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TSP = _tc_T_TSP_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TSP_get() {
  if(itransport::_tc_T_TSP) return itransport::_tc_T_TSP;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TSP:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TSP(25);
  m__tc_T_TSP.length(25);

  m__tc_T_TSP[0].name = (const char*)"eway_code";
  m__tc_T_TSP[0].type = CORBA::_tc_long_get();
  m__tc_T_TSP[1].name = (const char*)"category_label";
  m__tc_T_TSP[1].type = CORBA::_tc_long_get();
  m__tc_T_TSP[2].name = (const char*)"Inhibition";
  m__tc_T_TSP[2].type = CORBA::_tc_long_get();
  m__tc_T_TSP[3].name = (const char*)"seq_No";
  m__tc_T_TSP[3].type = CORBA::_tc_long_get();
  m__tc_T_TSP[4].name = (const char*)"templateId";
  m__tc_T_TSP[4].type = CORBA::_tc_long_get();
  m__tc_T_TSP[5].name = (const char*)"Line1";
  m__tc_T_TSP[5].type = CORBA::_tc_string_get();
  m__tc_T_TSP[6].name = (const char*)"Line2";
  m__tc_T_TSP[6].type = CORBA::_tc_string_get();
  m__tc_T_TSP[7].name = (const char*)"Line3";
  m__tc_T_TSP[7].type = CORBA::_tc_string_get();
  m__tc_T_TSP[8].name = (const char*)"Line4";
  m__tc_T_TSP[8].type = CORBA::_tc_string_get();
  m__tc_T_TSP[9].name = (const char*)"Line5";
  m__tc_T_TSP[9].type = CORBA::_tc_string_get();
  m__tc_T_TSP[10].name = (const char*)"Line6";
  m__tc_T_TSP[10].type = CORBA::_tc_string_get();
  m__tc_T_TSP[11].name = (const char*)"LineColor1";
  m__tc_T_TSP[11].type = CORBA::_tc_string_get();
  m__tc_T_TSP[12].name = (const char*)"LineColor2";
  m__tc_T_TSP[12].type = CORBA::_tc_string_get();
  m__tc_T_TSP[13].name = (const char*)"LineColor3";
  m__tc_T_TSP[13].type = CORBA::_tc_string_get();
  m__tc_T_TSP[14].name = (const char*)"LineColor4";
  m__tc_T_TSP[14].type = CORBA::_tc_string_get();
  m__tc_T_TSP[15].name = (const char*)"LineColor5";
  m__tc_T_TSP[15].type = CORBA::_tc_string_get();
  m__tc_T_TSP[16].name = (const char*)"LineColor6";
  m__tc_T_TSP[16].type = CORBA::_tc_string_get();
  m__tc_T_TSP[17].name = (const char*)"PicCode1";
  m__tc_T_TSP[17].type = CORBA::_tc_short_get();
  m__tc_T_TSP[18].name = (const char*)"PicCode2";
  m__tc_T_TSP[18].type = CORBA::_tc_short_get();
  m__tc_T_TSP[19].name = (const char*)"PicCode3";
  m__tc_T_TSP[19].type = CORBA::_tc_short_get();
  m__tc_T_TSP[20].name = (const char*)"PicCode4";
  m__tc_T_TSP[20].type = CORBA::_tc_short_get();
  m__tc_T_TSP[21].name = (const char*)"PicCode5";
  m__tc_T_TSP[21].type = CORBA::_tc_short_get();
  m__tc_T_TSP[22].name = (const char*)"Flashing";
  m__tc_T_TSP[22].type = CORBA::_tc_short_get();
  m__tc_T_TSP[23].name = (const char*)"DisplayMode";
  m__tc_T_TSP[23].type = CORBA::_tc_octet_get();
  m__tc_T_TSP[24].name = (const char*)"ToggleMode";
  m__tc_T_TSP[24].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_T_TSP(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TSP:1.0", "T_TSP",
    &m__tc_T_TSP);

  VISAnyHelperManager::add(&s__tc_T_TSP, _itransport_T_TSP_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TSP = &s__tc_T_TSP;
  return itransport::_tc_T_TSP;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TSP::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TSP::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP& _s) {
    _strm << _s.eway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.templateId;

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

    _strm << _s.Flashing;

    _strm << _s.DisplayMode;

    _strm << _s.ToggleMode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP& _s) {
    _strm >> _s.eway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.templateId;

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

    _strm >> _s.Flashing;

    _strm >> _s.DisplayMode;

    _strm >> _s.ToggleMode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP*& _obj) {
  _obj = new itransport::T_TSP();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TSP;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TSP_var& itransport::T_TSP_var::operator=(itransport::T_TSP* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TSP_var& itransport::T_TSP_var::operator=(const itransport::T_TSP_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TSP(*_var._ptr) : 
  (itransport::T_TSP*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TSP_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TSP_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TSP* itransport::T_TSP_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TSP[_nelems];
  }
  return (::itransport::T_TSP *)NULL;
}

void itransport::T_TSP_Seq::freebuf(::itransport::T_TSP *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TSP_Seq::T_TSP_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TSP_Seq::T_TSP_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TSP *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TSP_Seq::T_TSP_Seq(const itransport::T_TSP_Seq& _seq) {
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

itransport::T_TSP_Seq::~T_TSP_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TSP_Seq& itransport::T_TSP_Seq::operator=(const itransport::T_TSP_Seq& _seq) {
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

void itransport::T_TSP_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TSP *temp = allocbuf(_newlen);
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

void itransport::T_TSP_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TSP *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TSP *itransport::T_TSP_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TSP*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TSP* itransport::T_TSP_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TSP*)(void*)_contents;
}

::itransport::T_TSP& itransport::T_TSP_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TSP *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TSP& itransport::T_TSP_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TSP *_null = 0; return (const ::itransport::T_TSP&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TSP*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TSP_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TSP_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP_Seq_ptr& _obj) {
  _obj = new itransport::T_TSP_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TSP_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TSP_Seq_AliasHelper(const itransport::T_TSP_Seq& _val);
    _itransport_T_TSP_Seq_AliasHelper(itransport::T_TSP_Seq *_val);
    _itransport_T_TSP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TSP_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TSP_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TSP_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TSP_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TSP_Seq_AliasHelper*)helper;
      return (_itransport_T_TSP_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TSP_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TSP_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TSP_Seq_AliasHelper::_itransport_T_TSP_Seq_AliasHelper(const itransport::T_TSP_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TSP_Seq_get()),
    _data(new itransport::T_TSP_Seq(_val)) {}

_itransport_T_TSP_Seq_AliasHelper::_itransport_T_TSP_Seq_AliasHelper(itransport::T_TSP_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TSP_Seq_get()), _data(_val) {}

_itransport_T_TSP_Seq_AliasHelper::_itransport_T_TSP_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TSP_Seq_get()),
    _data(new itransport::T_TSP_Seq()) {}

_itransport_T_TSP_Seq_AliasHelper::~_itransport_T_TSP_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TSP_Seq_AliasHelper::_helper_info = "itransport::T_TSP_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TSP_Seq& _val) {
  _a.replace(new _itransport_T_TSP_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TSP_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TSP_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TSP_Seq_AliasHelper* helper = _itransport_T_TSP_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TSP_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TSP& itransport::T_TSP_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TSP_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TSP& itransport::T_TSP_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TSP_Seq*)_ptr)[_index];
  static const itransport::T_TSP_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TSP_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TSP_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TSP_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TSP_Seq = _tc_T_TSP_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TSP_Seq_get() {
  if(itransport::_tc_T_TSP_Seq) return itransport::_tc_T_TSP_Seq;

  static VISBoundContentTypeCode m__tc_T_TSP_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TSP_get());
  VISAnyHelperManager::add(&m__tc_T_TSP_Seq_elem,
                           _itransport_T_TSP_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TSP_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TSP_Seq:1.0",
   "T_TSP_Seq", &m__tc_T_TSP_Seq_elem);
  return &s__tc_T_TSP_Seq;
}
class  _itransport_T_TIC_Helper : public VISAnyHelper {
  public:
    _itransport_T_TIC_Helper(const itransport::T_TIC& _val);
    _itransport_T_TIC_Helper(itransport::T_TIC *_val);
    _itransport_T_TIC_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TIC_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TIC_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TIC); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TIC_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TIC_Helper*)helper;
      return (_itransport_T_TIC_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TIC_Helper(tc);
    };

  private:
    itransport::T_TIC* _data;
    static const char* _helper_info;
};

_itransport_T_TIC_Helper::_itransport_T_TIC_Helper(const itransport::T_TIC& _val)
  : VISAnyHelper(itransport::_tc_T_TIC_get()),
    _data(new itransport::T_TIC(_val)) {}

_itransport_T_TIC_Helper::_itransport_T_TIC_Helper(itransport::T_TIC *_val)
  : VISAnyHelper(itransport::_tc_T_TIC_get()), _data(_val) {}

_itransport_T_TIC_Helper::_itransport_T_TIC_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TIC_get()), _data(new itransport::T_TIC()) {}

_itransport_T_TIC_Helper::~_itransport_T_TIC_Helper() { delete _data; }

const char* _itransport_T_TIC_Helper::_helper_info = "itransport::T_TIC";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TIC& _val) {
  _a.replace(new _itransport_T_TIC_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TIC& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TIC_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TIC_Helper* helper = _itransport_T_TIC_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TIC*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TIC = _tc_T_TIC_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TIC_get() {
  if(itransport::_tc_T_TIC) return itransport::_tc_T_TIC;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_TIC:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_TIC(25);
  m__tc_T_TIC.length(25);

  m__tc_T_TIC[0].name = (const char*)"eway_code";
  m__tc_T_TIC[0].type = CORBA::_tc_long_get();
  m__tc_T_TIC[1].name = (const char*)"category_label";
  m__tc_T_TIC[1].type = CORBA::_tc_long_get();
  m__tc_T_TIC[2].name = (const char*)"Inhibition";
  m__tc_T_TIC[2].type = CORBA::_tc_long_get();
  m__tc_T_TIC[3].name = (const char*)"seq_No";
  m__tc_T_TIC[3].type = CORBA::_tc_long_get();
  m__tc_T_TIC[4].name = (const char*)"templateId";
  m__tc_T_TIC[4].type = CORBA::_tc_long_get();
  m__tc_T_TIC[5].name = (const char*)"Line1";
  m__tc_T_TIC[5].type = CORBA::_tc_string_get();
  m__tc_T_TIC[6].name = (const char*)"Line2";
  m__tc_T_TIC[6].type = CORBA::_tc_string_get();
  m__tc_T_TIC[7].name = (const char*)"Line3";
  m__tc_T_TIC[7].type = CORBA::_tc_string_get();
  m__tc_T_TIC[8].name = (const char*)"Line4";
  m__tc_T_TIC[8].type = CORBA::_tc_string_get();
  m__tc_T_TIC[9].name = (const char*)"Line5";
  m__tc_T_TIC[9].type = CORBA::_tc_string_get();
  m__tc_T_TIC[10].name = (const char*)"Line6";
  m__tc_T_TIC[10].type = CORBA::_tc_string_get();
  m__tc_T_TIC[11].name = (const char*)"LineColor1";
  m__tc_T_TIC[11].type = CORBA::_tc_string_get();
  m__tc_T_TIC[12].name = (const char*)"LineColor2";
  m__tc_T_TIC[12].type = CORBA::_tc_string_get();
  m__tc_T_TIC[13].name = (const char*)"LineColor3";
  m__tc_T_TIC[13].type = CORBA::_tc_string_get();
  m__tc_T_TIC[14].name = (const char*)"LineColor4";
  m__tc_T_TIC[14].type = CORBA::_tc_string_get();
  m__tc_T_TIC[15].name = (const char*)"LineColor5";
  m__tc_T_TIC[15].type = CORBA::_tc_string_get();
  m__tc_T_TIC[16].name = (const char*)"LineColor6";
  m__tc_T_TIC[16].type = CORBA::_tc_string_get();
  m__tc_T_TIC[17].name = (const char*)"PicCode1";
  m__tc_T_TIC[17].type = CORBA::_tc_short_get();
  m__tc_T_TIC[18].name = (const char*)"PicCode2";
  m__tc_T_TIC[18].type = CORBA::_tc_short_get();
  m__tc_T_TIC[19].name = (const char*)"PicCode3";
  m__tc_T_TIC[19].type = CORBA::_tc_short_get();
  m__tc_T_TIC[20].name = (const char*)"PicCode4";
  m__tc_T_TIC[20].type = CORBA::_tc_short_get();
  m__tc_T_TIC[21].name = (const char*)"PicCode5";
  m__tc_T_TIC[21].type = CORBA::_tc_short_get();
  m__tc_T_TIC[22].name = (const char*)"Flashing";
  m__tc_T_TIC[22].type = CORBA::_tc_short_get();
  m__tc_T_TIC[23].name = (const char*)"DisplayMode";
  m__tc_T_TIC[23].type = CORBA::_tc_octet_get();
  m__tc_T_TIC[24].name = (const char*)"ToggleMode";
  m__tc_T_TIC[24].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_T_TIC(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_TIC:1.0", "T_TIC",
    &m__tc_T_TIC);

  VISAnyHelperManager::add(&s__tc_T_TIC, _itransport_T_TIC_Helper::factory);

  s_init = 0;
  itransport::_tc_T_TIC = &s__tc_T_TIC;
  return itransport::_tc_T_TIC;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TIC::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TIC::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC& _s) {
    _strm << _s.eway_code;

    _strm << _s.category_label;

    _strm << _s.Inhibition;

    _strm << _s.seq_No;

    _strm << _s.templateId;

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

    _strm << _s.Flashing;

    _strm << _s.DisplayMode;

    _strm << _s.ToggleMode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC& _s) {
    _strm >> _s.eway_code;

    _strm >> _s.category_label;

    _strm >> _s.Inhibition;

    _strm >> _s.seq_No;

    _strm >> _s.templateId;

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

    _strm >> _s.Flashing;

    _strm >> _s.DisplayMode;

    _strm >> _s.ToggleMode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC*& _obj) {
  _obj = new itransport::T_TIC();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TIC;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_TIC_var& itransport::T_TIC_var::operator=(itransport::T_TIC* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_TIC_var& itransport::T_TIC_var::operator=(const itransport::T_TIC_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_TIC(*_var._ptr) : 
  (itransport::T_TIC*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_TIC_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_TIC_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_TIC* itransport::T_TIC_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_TIC[_nelems];
  }
  return (::itransport::T_TIC *)NULL;
}

void itransport::T_TIC_Seq::freebuf(::itransport::T_TIC *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_TIC_Seq::T_TIC_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_TIC_Seq::T_TIC_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::T_TIC *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_TIC_Seq::T_TIC_Seq(const itransport::T_TIC_Seq& _seq) {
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

itransport::T_TIC_Seq::~T_TIC_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_TIC_Seq& itransport::T_TIC_Seq::operator=(const itransport::T_TIC_Seq& _seq) {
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

void itransport::T_TIC_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_TIC *temp = allocbuf(_newlen);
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

void itransport::T_TIC_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    T_TIC *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_TIC *itransport::T_TIC_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_TIC*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_TIC* itransport::T_TIC_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_TIC*)(void*)_contents;
}

::itransport::T_TIC& itransport::T_TIC_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TIC *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_TIC& itransport::T_TIC_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_TIC *_null = 0; return (const ::itransport::T_TIC&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_TIC*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_TIC_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_TIC_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC_Seq_ptr& _obj) {
  _obj = new itransport::T_TIC_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_TIC_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_TIC_Seq_AliasHelper(const itransport::T_TIC_Seq& _val);
    _itransport_T_TIC_Seq_AliasHelper(itransport::T_TIC_Seq *_val);
    _itransport_T_TIC_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_TIC_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_TIC_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_TIC_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_TIC_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_TIC_Seq_AliasHelper*)helper;
      return (_itransport_T_TIC_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_TIC_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_TIC_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_TIC_Seq_AliasHelper::_itransport_T_TIC_Seq_AliasHelper(const itransport::T_TIC_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_TIC_Seq_get()),
    _data(new itransport::T_TIC_Seq(_val)) {}

_itransport_T_TIC_Seq_AliasHelper::_itransport_T_TIC_Seq_AliasHelper(itransport::T_TIC_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_TIC_Seq_get()), _data(_val) {}

_itransport_T_TIC_Seq_AliasHelper::_itransport_T_TIC_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_TIC_Seq_get()),
    _data(new itransport::T_TIC_Seq()) {}

_itransport_T_TIC_Seq_AliasHelper::~_itransport_T_TIC_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_TIC_Seq_AliasHelper::_helper_info = "itransport::T_TIC_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_TIC_Seq& _val) {
  _a.replace(new _itransport_T_TIC_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_TIC_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_TIC_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_TIC_Seq_AliasHelper* helper = _itransport_T_TIC_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_TIC_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_TIC& itransport::T_TIC_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_TIC_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_TIC& itransport::T_TIC_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_TIC_Seq*)_ptr)[_index];
  static const itransport::T_TIC_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_TIC_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_TIC_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_TIC_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_TIC_Seq = _tc_T_TIC_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_TIC_Seq_get() {
  if(itransport::_tc_T_TIC_Seq) return itransport::_tc_T_TIC_Seq;

  static VISBoundContentTypeCode m__tc_T_TIC_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_TIC_get());
  VISAnyHelperManager::add(&m__tc_T_TIC_Seq_elem,
                           _itransport_T_TIC_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_TIC_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_TIC_Seq:1.0",
   "T_TIC_Seq", &m__tc_T_TIC_Seq_elem);
  return &s__tc_T_TIC_Seq;
}
