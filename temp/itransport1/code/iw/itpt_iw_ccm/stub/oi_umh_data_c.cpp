/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_umh_data_c.h"
class  _itransport_ITPT_UMH_ITSAlarmOpen_Helper : public VISAnyHelper {
  public:
    _itransport_ITPT_UMH_ITSAlarmOpen_Helper(const itransport::ITPT_UMH_ITSAlarmOpen& _val);
    _itransport_ITPT_UMH_ITSAlarmOpen_Helper(itransport::ITPT_UMH_ITSAlarmOpen *_val);
    _itransport_ITPT_UMH_ITSAlarmOpen_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ITPT_UMH_ITSAlarmOpen_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ITPT_UMH_ITSAlarmOpen_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ITPT_UMH_ITSAlarmOpen); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ITPT_UMH_ITSAlarmOpen_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ITPT_UMH_ITSAlarmOpen_Helper*)helper;
      return (_itransport_ITPT_UMH_ITSAlarmOpen_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ITPT_UMH_ITSAlarmOpen_Helper(tc);
    };

  private:
    itransport::ITPT_UMH_ITSAlarmOpen* _data;
    static const char* _helper_info;
};

_itransport_ITPT_UMH_ITSAlarmOpen_Helper::_itransport_ITPT_UMH_ITSAlarmOpen_Helper(const itransport::ITPT_UMH_ITSAlarmOpen& _val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_get()),
    _data(new itransport::ITPT_UMH_ITSAlarmOpen(_val)) {}

_itransport_ITPT_UMH_ITSAlarmOpen_Helper::_itransport_ITPT_UMH_ITSAlarmOpen_Helper(itransport::ITPT_UMH_ITSAlarmOpen *_val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_get()), _data(_val) {}

_itransport_ITPT_UMH_ITSAlarmOpen_Helper::_itransport_ITPT_UMH_ITSAlarmOpen_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_get()),
    _data(new itransport::ITPT_UMH_ITSAlarmOpen()) {}

_itransport_ITPT_UMH_ITSAlarmOpen_Helper::~_itransport_ITPT_UMH_ITSAlarmOpen_Helper() { delete _data; }

const char* _itransport_ITPT_UMH_ITSAlarmOpen_Helper::_helper_info = "itransport::ITPT_UMH_ITSAlarmOpen";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ITPT_UMH_ITSAlarmOpen& _val) {
  _a.replace(new _itransport_ITPT_UMH_ITSAlarmOpen_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ITPT_UMH_ITSAlarmOpen& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ITPT_UMH_ITSAlarmOpen_get()))
    return (::CORBA::Boolean)0;
  _itransport_ITPT_UMH_ITSAlarmOpen_Helper* helper = _itransport_ITPT_UMH_ITSAlarmOpen_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ITPT_UMH_ITSAlarmOpen*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen = _tc_ITPT_UMH_ITSAlarmOpen_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ITPT_UMH_ITSAlarmOpen_get() {
  if(itransport::_tc_ITPT_UMH_ITSAlarmOpen) return itransport::_tc_ITPT_UMH_ITSAlarmOpen;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_ITPT_UMH_ITSAlarmOpen(17);
  m__tc_ITPT_UMH_ITSAlarmOpen.length(17);

  m__tc_ITPT_UMH_ITSAlarmOpen[0].name = (const char*)"Report_time";
  m__tc_ITPT_UMH_ITSAlarmOpen[0].type = CORBA::_tc_longlong_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[1].name = (const char*)"Alarm_Start_Time";
  m__tc_ITPT_UMH_ITSAlarmOpen[1].type = CORBA::_tc_longlong_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[2].name = (const char*)"Asset_Code";
  m__tc_ITPT_UMH_ITSAlarmOpen[2].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[3].name = (const char*)"Reported_Failure_Class";
  m__tc_ITPT_UMH_ITSAlarmOpen[3].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[4].name = (const char*)"Reported_Problem_Code";
  m__tc_ITPT_UMH_ITSAlarmOpen[4].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[5].name = (const char*)"Alarm_ID";
  m__tc_ITPT_UMH_ITSAlarmOpen[5].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[6].name = (const char*)"WO_Desc";
  m__tc_ITPT_UMH_ITSAlarmOpen[6].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[7].name = (const char*)"Remarks";
  m__tc_ITPT_UMH_ITSAlarmOpen[7].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[8].name = (const char*)"Reported_By";
  m__tc_ITPT_UMH_ITSAlarmOpen[8].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[9].name = (const char*)"Origin";
  m__tc_ITPT_UMH_ITSAlarmOpen[9].type = CORBA::_tc_short_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[10].name = (const char*)"Caller_Name";
  m__tc_ITPT_UMH_ITSAlarmOpen[10].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[11].name = (const char*)"Caller_Contact_No";
  m__tc_ITPT_UMH_ITSAlarmOpen[11].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[12].name = (const char*)"Caller_Time";
  m__tc_ITPT_UMH_ITSAlarmOpen[12].type = CORBA::_tc_longlong_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[13].name = (const char*)"CSO_Name";
  m__tc_ITPT_UMH_ITSAlarmOpen[13].type = CORBA::_tc_string_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[14].name = (const char*)"Confirm_Flag";
  m__tc_ITPT_UMH_ITSAlarmOpen[14].type = CORBA::_tc_boolean_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[15].name = (const char*)"Work_Order_Priority";
  m__tc_ITPT_UMH_ITSAlarmOpen[15].type = CORBA::_tc_short_get();
  m__tc_ITPT_UMH_ITSAlarmOpen[16].name = (const char*)"unique_id";
  m__tc_ITPT_UMH_ITSAlarmOpen[16].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_ITPT_UMH_ITSAlarmOpen(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0", "ITPT_UMH_ITSAlarmOpen",
    &m__tc_ITPT_UMH_ITSAlarmOpen);

  VISAnyHelperManager::add(&s__tc_ITPT_UMH_ITSAlarmOpen, _itransport_ITPT_UMH_ITSAlarmOpen_Helper::factory);

  s_init = 0;
  itransport::_tc_ITPT_UMH_ITSAlarmOpen = &s__tc_ITPT_UMH_ITSAlarmOpen;
  return itransport::_tc_ITPT_UMH_ITSAlarmOpen;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ITPT_UMH_ITSAlarmOpen::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ITPT_UMH_ITSAlarmOpen::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen& _s) {
    _strm << _s.Report_time;

    _strm << _s.Alarm_Start_Time;

    _strm << _s.Asset_Code;

    _strm << _s.Reported_Failure_Class;

    _strm << _s.Reported_Problem_Code;

    _strm << _s.Alarm_ID;

    _strm << _s.WO_Desc;

    _strm << _s.Remarks;

    _strm << _s.Reported_By;

    _strm << _s.Origin;

    _strm << _s.Caller_Name;

    _strm << _s.Caller_Contact_No;

    _strm << _s.Caller_Time;

    _strm << _s.CSO_Name;

    _strm << _s.Confirm_Flag;

    _strm << _s.Work_Order_Priority;

    _strm << _s.unique_id;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen& _s) {
    _strm >> _s.Report_time;

    _strm >> _s.Alarm_Start_Time;

    _strm >> _s.Asset_Code;

    _strm >> _s.Reported_Failure_Class;

    _strm >> _s.Reported_Problem_Code;

    _strm >> _s.Alarm_ID;

    _strm >> _s.WO_Desc;

    _strm >> _s.Remarks;

    _strm >> _s.Reported_By;

    _strm >> _s.Origin;

    _strm >> _s.Caller_Name;

    _strm >> _s.Caller_Contact_No;

    _strm >> _s.Caller_Time;

    _strm >> _s.CSO_Name;

    _strm >> _s.Confirm_Flag;

    _strm >> _s.Work_Order_Priority;

    _strm >> _s.unique_id;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen*& _obj) {
  _obj = new itransport::ITPT_UMH_ITSAlarmOpen();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ITPT_UMH_ITSAlarmOpen;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ITPT_UMH_ITSAlarmOpen_var& itransport::ITPT_UMH_ITSAlarmOpen_var::operator=(itransport::ITPT_UMH_ITSAlarmOpen* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ITPT_UMH_ITSAlarmOpen_var& itransport::ITPT_UMH_ITSAlarmOpen_var::operator=(const itransport::ITPT_UMH_ITSAlarmOpen_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ITPT_UMH_ITSAlarmOpen(*_var._ptr) : 
  (itransport::ITPT_UMH_ITSAlarmOpen*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ITPT_UMH_ITSAlarmOpen_List::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ITPT_UMH_ITSAlarmOpen_List::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ITPT_UMH_ITSAlarmOpen* itransport::ITPT_UMH_ITSAlarmOpen_List::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ITPT_UMH_ITSAlarmOpen[_nelems];
  }
  return (::itransport::ITPT_UMH_ITSAlarmOpen *)NULL;
}

void itransport::ITPT_UMH_ITSAlarmOpen_List::freebuf(::itransport::ITPT_UMH_ITSAlarmOpen *_data) {
  if (_data)
    delete[] _data;
}

itransport::ITPT_UMH_ITSAlarmOpen_List::ITPT_UMH_ITSAlarmOpen_List(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ITPT_UMH_ITSAlarmOpen_List::ITPT_UMH_ITSAlarmOpen_List(::CORBA::ULong _max,
                                                                   ::CORBA::ULong _len,
                                                                   ::itransport::ITPT_UMH_ITSAlarmOpen *_data,
                                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ITPT_UMH_ITSAlarmOpen_List::ITPT_UMH_ITSAlarmOpen_List(const itransport::ITPT_UMH_ITSAlarmOpen_List& _seq) {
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

itransport::ITPT_UMH_ITSAlarmOpen_List::~ITPT_UMH_ITSAlarmOpen_List() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ITPT_UMH_ITSAlarmOpen_List& itransport::ITPT_UMH_ITSAlarmOpen_List::operator=(const itransport::ITPT_UMH_ITSAlarmOpen_List& _seq) {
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

void itransport::ITPT_UMH_ITSAlarmOpen_List::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ITPT_UMH_ITSAlarmOpen *temp = allocbuf(_newlen);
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

void itransport::ITPT_UMH_ITSAlarmOpen_List::replace(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ITPT_UMH_ITSAlarmOpen *_data,
                                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ITPT_UMH_ITSAlarmOpen *itransport::ITPT_UMH_ITSAlarmOpen_List::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ITPT_UMH_ITSAlarmOpen*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ITPT_UMH_ITSAlarmOpen* itransport::ITPT_UMH_ITSAlarmOpen_List::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ITPT_UMH_ITSAlarmOpen*)(void*)_contents;
}

::itransport::ITPT_UMH_ITSAlarmOpen& itransport::ITPT_UMH_ITSAlarmOpen_List::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ITPT_UMH_ITSAlarmOpen *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ITPT_UMH_ITSAlarmOpen& itransport::ITPT_UMH_ITSAlarmOpen_List::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ITPT_UMH_ITSAlarmOpen *_null = 0; return (const ::itransport::ITPT_UMH_ITSAlarmOpen&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ITPT_UMH_ITSAlarmOpen*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen_List& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen_List& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ITPT_UMH_ITSAlarmOpen_List::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ITPT_UMH_ITSAlarmOpen_List::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen_List* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen_List_ptr& _obj) {
  _obj = new itransport::ITPT_UMH_ITSAlarmOpen_List();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(const itransport::ITPT_UMH_ITSAlarmOpen_List& _val);
    _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(itransport::ITPT_UMH_ITSAlarmOpen_List *_val);
    _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ITPT_UMH_ITSAlarmOpen_List); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper*)helper;
      return (_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(tc);
    };

  private:
    itransport::ITPT_UMH_ITSAlarmOpen_List* _data;
    static const char* _helper_info;
};

_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(const itransport::ITPT_UMH_ITSAlarmOpen_List& _val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_List_get()),
    _data(new itransport::ITPT_UMH_ITSAlarmOpen_List(_val)) {}

_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(itransport::ITPT_UMH_ITSAlarmOpen_List *_val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_List_get()),
    _data(_val) {}

_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_ITSAlarmOpen_List_get()),
    _data(new itransport::ITPT_UMH_ITSAlarmOpen_List()) {}

_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::~_itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper() { delete _data; }

const char* _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::_helper_info = "itransport::ITPT_UMH_ITSAlarmOpen_List";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ITPT_UMH_ITSAlarmOpen_List& _val) {
  _a.replace(new _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ITPT_UMH_ITSAlarmOpen_List& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ITPT_UMH_ITSAlarmOpen_List_get()))
    return (::CORBA::Boolean)0;
  _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper* helper = _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ITPT_UMH_ITSAlarmOpen_List*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ITPT_UMH_ITSAlarmOpen& itransport::ITPT_UMH_ITSAlarmOpen_List_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ITPT_UMH_ITSAlarmOpen_List _tmp;
  return _tmp[_index];
}

const ::itransport::ITPT_UMH_ITSAlarmOpen& itransport::ITPT_UMH_ITSAlarmOpen_List_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ITPT_UMH_ITSAlarmOpen_List*)_ptr)[_index];
  static const itransport::ITPT_UMH_ITSAlarmOpen_List _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_ITSAlarmOpen_List_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_ITSAlarmOpen_List_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ITPT_UMH_ITSAlarmOpen_List;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen_List = _tc_ITPT_UMH_ITSAlarmOpen_List_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ITPT_UMH_ITSAlarmOpen_List_get() {
  if(itransport::_tc_ITPT_UMH_ITSAlarmOpen_List) return itransport::_tc_ITPT_UMH_ITSAlarmOpen_List;

  static VISBoundContentTypeCode m__tc_ITPT_UMH_ITSAlarmOpen_List_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_ITPT_UMH_ITSAlarmOpen_get());
  VISAnyHelperManager::add(&m__tc_ITPT_UMH_ITSAlarmOpen_List_elem,
                           _itransport_ITPT_UMH_ITSAlarmOpen_List_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_ITPT_UMH_ITSAlarmOpen_List(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ITPT_UMH_ITSAlarmOpen_List:1.0",
   "ITPT_UMH_ITSAlarmOpen_List", &m__tc_ITPT_UMH_ITSAlarmOpen_List_elem);
  return &s__tc_ITPT_UMH_ITSAlarmOpen_List;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::String_Array::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::String_Array::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

char** itransport::String_Array::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    char* *ret = new char*[_nelems];
    memset(ret, 0, size_t(_nelems) * sizeof(char*));
    return ret;
  }
  return (char* *)NULL;
}

void itransport::String_Array::freebuf(char* *_data) {
  if (_data)
    delete[] _data;
}

void itransport::String_Array::freebuf_elems(char* *_data,
                                             ::CORBA::ULong _nelems) {
  if (_data) {
    for (::CORBA::ULong i = 0; i < _nelems; i++) {
      ::CORBA::string_free(_data[i]);
      _data[i] = (char *) NULL;
    }
    delete[] _data;
  }
}

itransport::String_Array::String_Array(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::String_Array::String_Array(::CORBA::ULong _max,
                                       ::CORBA::ULong _len, char* *_data,
                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::String_Array::String_Array(const itransport::String_Array& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    for (::CORBA::ULong i=0; i < _count; i++) {
      _contents[i] = ::CORBA::string_dup(_seq._contents[i]);
    }
  }
  _release_flag = 1;
}

itransport::String_Array::~String_Array() {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
}

itransport::String_Array& itransport::String_Array::operator=(const itransport::String_Array& _seq) {
  if (_num_allocated < _seq._count) {
    if (_release_flag) 
      freebuf_elems(_contents, _num_allocated);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _contents = allocbuf(_seq._num_allocated);
    _num_allocated = _seq._num_allocated;
  } else {
    for (::CORBA::ULong i = _seq._count; i < _count; i++) {
      if (_contents[i]) {
        ::CORBA::string_free(_contents[i]);
        _contents[i] = (char *) NULL;
      }
    }
  }
  _count = _seq._count;
  if (_num_allocated > 0) {
    for (::CORBA::ULong i = 0; i < _count; i++) {
      if (_contents[i]) {
        ::CORBA::string_free(_contents[i]);
        _contents[i] = (char *) NULL;
      }
      _contents[i] = ::CORBA::string_dup(_seq._contents[i]);
    }
  }
  return *this;
}

void itransport::String_Array::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    char* *temp = allocbuf(_newlen);
    for (::CORBA::ULong i=0; i < _count; i++) {
      temp[i] = ::CORBA::string_dup(_contents[i]);
    }
    if (_release_flag) 
      freebuf_elems(_contents, _num_allocated);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  else if (_newlen > _count)
    memset(&_contents[_count], 0, size_t(_newlen - _count) * sizeof(char*));
  else if (_release_flag && (_newlen < _count)) {
    for (::CORBA::ULong i = _newlen; i < _count; i++) {
        ::CORBA::string_free(_contents[i]);
        _contents[i] = (char *) NULL;
    }
  }
  _count = _newlen;
}

void itransport::String_Array::replace(::CORBA::ULong _max,
                                       ::CORBA::ULong _len, char* *_data,
                                       ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

char* *itransport::String_Array::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (char**)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const char* const * itransport::String_Array::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const char* const *)(void*)_contents;
}

itransport::String_Array::Sequence_String_Array itransport::String_Array::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::String_Array::Sequence_String_Array(_tmp, (::CORBA::Boolean) 0);)
  }
  return itransport::String_Array::Sequence_String_Array(_contents[_index], _release_flag);
}

const itransport::String_Array::Sequence_String_Array itransport::String_Array::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::String_Array::Sequence_String_Array(_tmp, (::CORBA::Boolean) 0);)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return itransport::String_Array::Sequence_String_Array(((String_Array*)this)->_contents[_index], _release_flag);
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::String_Array& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::String_Array& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::String_Array::freebuf_elems(_seq._contents, _seq._count);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::String_Array::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  } else {
    for (::CORBA::ULong i = t_count; i < _seq._count; i++) {
      if (_seq._contents[i]) {
        ::CORBA::string_free(_seq._contents[i]);
        _seq._contents[i] = (char *) NULL;
      }
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::String_Array* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::String_Array_ptr& _obj) {
  _obj = new itransport::String_Array();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_String_Array_AliasHelper : public VISAnyHelper {
  public:
    _itransport_String_Array_AliasHelper(const itransport::String_Array& _val);
    _itransport_String_Array_AliasHelper(itransport::String_Array *_val);
    _itransport_String_Array_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_String_Array_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_String_Array_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::String_Array); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_String_Array_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_String_Array_AliasHelper*)helper;
      return (_itransport_String_Array_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_String_Array_AliasHelper(tc);
    };

  private:
    itransport::String_Array* _data;
    static const char* _helper_info;
};

_itransport_String_Array_AliasHelper::_itransport_String_Array_AliasHelper(const itransport::String_Array& _val)
  : VISAnyHelper(itransport::_tc_String_Array_get()),
    _data(new itransport::String_Array(_val)) {}

_itransport_String_Array_AliasHelper::_itransport_String_Array_AliasHelper(itransport::String_Array *_val)
  : VISAnyHelper(itransport::_tc_String_Array_get()), _data(_val) {}

_itransport_String_Array_AliasHelper::_itransport_String_Array_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_String_Array_get()),
    _data(new itransport::String_Array()) {}

_itransport_String_Array_AliasHelper::~_itransport_String_Array_AliasHelper() { delete _data; }

const char* _itransport_String_Array_AliasHelper::_helper_info = "itransport::String_Array";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::String_Array& _val) {
  _a.replace(new _itransport_String_Array_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::String_Array& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_String_Array_get()))
    return (::CORBA::Boolean)0;
  _itransport_String_Array_AliasHelper* helper = _itransport_String_Array_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::String_Array*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

itransport::String_Array::Sequence_String_Array itransport::String_Array_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::String_Array::Sequence_String_Array(_tmp, (::CORBA::Boolean)0);)
}

const itransport::String_Array::Sequence_String_Array itransport::String_Array_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::String_Array*)_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::String_Array::Sequence_String_Array(_tmp, (::CORBA::Boolean) 0);)
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::String_Array_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::String_Array_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::String_Array;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_String_Array = _tc_String_Array_get();
}
::CORBA::TypeCode_ptr itransport::_tc_String_Array_get() {
  if(itransport::_tc_String_Array) return itransport::_tc_String_Array;

  static VISBoundContentTypeCode m__tc_String_Array_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_string_get());
  VISAnyHelperManager::add(&m__tc_String_Array_elem,
                           _itransport_String_Array_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_String_Array(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/String_Array:1.0",
   "String_Array", &m__tc_String_Array_elem);
  return &s__tc_String_Array;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Int_Array::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Int_Array::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Long* itransport::Int_Array::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Long[_nelems];
  }
  return (::CORBA::Long *)NULL;
}

void itransport::Int_Array::freebuf(::CORBA::Long *_data) {
  if (_data)
    delete[] _data;
}

itransport::Int_Array::Int_Array(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Int_Array::Int_Array(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::CORBA::Long *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Int_Array::Int_Array(const itransport::Int_Array& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Long)));
  }
  _release_flag = 1;
}

itransport::Int_Array::~Int_Array() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Int_Array& itransport::Int_Array::operator=(const itransport::Int_Array& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Long)));
  }
  return *this;
}

void itransport::Int_Array::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::Long *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::Long)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::Int_Array::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    ::CORBA::Long *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Long *itransport::Int_Array::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::Long*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::Long* itransport::Int_Array::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Long*)(void*)_contents;
}

::CORBA::Long& itransport::Int_Array::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Long& itransport::Int_Array::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return (const ::CORBA::Long&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Long*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Int_Array& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Int_Array& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Int_Array::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Int_Array::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Int_Array* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Int_Array_ptr& _obj) {
  _obj = new itransport::Int_Array();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Int_Array_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Int_Array_AliasHelper(const itransport::Int_Array& _val);
    _itransport_Int_Array_AliasHelper(itransport::Int_Array *_val);
    _itransport_Int_Array_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Int_Array_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Int_Array_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Int_Array); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Int_Array_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Int_Array_AliasHelper*)helper;
      return (_itransport_Int_Array_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Int_Array_AliasHelper(tc);
    };

  private:
    itransport::Int_Array* _data;
    static const char* _helper_info;
};

_itransport_Int_Array_AliasHelper::_itransport_Int_Array_AliasHelper(const itransport::Int_Array& _val)
  : VISAnyHelper(itransport::_tc_Int_Array_get()),
    _data(new itransport::Int_Array(_val)) {}

_itransport_Int_Array_AliasHelper::_itransport_Int_Array_AliasHelper(itransport::Int_Array *_val)
  : VISAnyHelper(itransport::_tc_Int_Array_get()), _data(_val) {}

_itransport_Int_Array_AliasHelper::_itransport_Int_Array_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Int_Array_get()),
    _data(new itransport::Int_Array()) {}

_itransport_Int_Array_AliasHelper::~_itransport_Int_Array_AliasHelper() { delete _data; }

const char* _itransport_Int_Array_AliasHelper::_helper_info = "itransport::Int_Array";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Int_Array& _val) {
  _a.replace(new _itransport_Int_Array_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Int_Array& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Int_Array_get()))
    return (::CORBA::Boolean)0;
  _itransport_Int_Array_AliasHelper* helper = _itransport_Int_Array_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Int_Array*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Long& itransport::Int_Array_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Int_Array _tmp;
  return _tmp[_index];
}

const ::CORBA::Long& itransport::Int_Array_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Int_Array*)_ptr)[_index];
  static const itransport::Int_Array _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Int_Array_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Int_Array_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Int_Array;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Int_Array = _tc_Int_Array_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Int_Array_get() {
  if(itransport::_tc_Int_Array) return itransport::_tc_Int_Array;

  static VISBoundContentTypeCode m__tc_Int_Array_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_long_get());
  VISAnyHelperManager::add(&m__tc_Int_Array_elem,
                           _itransport_Int_Array_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Int_Array(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/Int_Array:1.0",
   "Int_Array", &m__tc_Int_Array_elem);
  return &s__tc_Int_Array;
}
class  _itransport_ITPT_UMH_GLAlarmClose_Helper : public VISAnyHelper {
  public:
    _itransport_ITPT_UMH_GLAlarmClose_Helper(const itransport::ITPT_UMH_GLAlarmClose& _val);
    _itransport_ITPT_UMH_GLAlarmClose_Helper(itransport::ITPT_UMH_GLAlarmClose *_val);
    _itransport_ITPT_UMH_GLAlarmClose_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ITPT_UMH_GLAlarmClose_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ITPT_UMH_GLAlarmClose_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ITPT_UMH_GLAlarmClose); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ITPT_UMH_GLAlarmClose_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ITPT_UMH_GLAlarmClose_Helper*)helper;
      return (_itransport_ITPT_UMH_GLAlarmClose_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ITPT_UMH_GLAlarmClose_Helper(tc);
    };

  private:
    itransport::ITPT_UMH_GLAlarmClose* _data;
    static const char* _helper_info;
};

_itransport_ITPT_UMH_GLAlarmClose_Helper::_itransport_ITPT_UMH_GLAlarmClose_Helper(const itransport::ITPT_UMH_GLAlarmClose& _val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_get()),
    _data(new itransport::ITPT_UMH_GLAlarmClose(_val)) {}

_itransport_ITPT_UMH_GLAlarmClose_Helper::_itransport_ITPT_UMH_GLAlarmClose_Helper(itransport::ITPT_UMH_GLAlarmClose *_val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_get()), _data(_val) {}

_itransport_ITPT_UMH_GLAlarmClose_Helper::_itransport_ITPT_UMH_GLAlarmClose_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_get()),
    _data(new itransport::ITPT_UMH_GLAlarmClose()) {}

_itransport_ITPT_UMH_GLAlarmClose_Helper::~_itransport_ITPT_UMH_GLAlarmClose_Helper() { delete _data; }

const char* _itransport_ITPT_UMH_GLAlarmClose_Helper::_helper_info = "itransport::ITPT_UMH_GLAlarmClose";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ITPT_UMH_GLAlarmClose& _val) {
  _a.replace(new _itransport_ITPT_UMH_GLAlarmClose_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ITPT_UMH_GLAlarmClose& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ITPT_UMH_GLAlarmClose_get()))
    return (::CORBA::Boolean)0;
  _itransport_ITPT_UMH_GLAlarmClose_Helper* helper = _itransport_ITPT_UMH_GLAlarmClose_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ITPT_UMH_GLAlarmClose*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose = _tc_ITPT_UMH_GLAlarmClose_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ITPT_UMH_GLAlarmClose_get() {
  if(itransport::_tc_ITPT_UMH_GLAlarmClose) return itransport::_tc_ITPT_UMH_GLAlarmClose;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ITPT_UMH_GLAlarmClose:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_ITPT_UMH_GLAlarmClose(3);
  m__tc_ITPT_UMH_GLAlarmClose.length(3);

  m__tc_ITPT_UMH_GLAlarmClose[0].name = (const char*)"Work_Order_ID";
  m__tc_ITPT_UMH_GLAlarmClose[0].type = ::itransport::_tc_String_Array_get();
  m__tc_ITPT_UMH_GLAlarmClose[1].name = (const char*)"Alarm_Cose_Time";
  m__tc_ITPT_UMH_GLAlarmClose[1].type = CORBA::_tc_longlong_get();
  m__tc_ITPT_UMH_GLAlarmClose[2].name = (const char*)"unique_id";
  m__tc_ITPT_UMH_GLAlarmClose[2].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_ITPT_UMH_GLAlarmClose(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ITPT_UMH_GLAlarmClose:1.0", "ITPT_UMH_GLAlarmClose",
    &m__tc_ITPT_UMH_GLAlarmClose);

  VISAnyHelperManager::add(&s__tc_ITPT_UMH_GLAlarmClose, _itransport_ITPT_UMH_GLAlarmClose_Helper::factory);

  s_init = 0;
  itransport::_tc_ITPT_UMH_GLAlarmClose = &s__tc_ITPT_UMH_GLAlarmClose;
  return itransport::_tc_ITPT_UMH_GLAlarmClose;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ITPT_UMH_GLAlarmClose::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ITPT_UMH_GLAlarmClose::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose& _s) {
    _strm << _s.Work_Order_ID;

    _strm << _s.Alarm_Cose_Time;

    _strm << _s.unique_id;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose& _s) {
    _strm >> _s.Work_Order_ID;

    _strm >> _s.Alarm_Cose_Time;

    _strm >> _s.unique_id;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose*& _obj) {
  _obj = new itransport::ITPT_UMH_GLAlarmClose();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ITPT_UMH_GLAlarmClose;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ITPT_UMH_GLAlarmClose_var& itransport::ITPT_UMH_GLAlarmClose_var::operator=(itransport::ITPT_UMH_GLAlarmClose* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ITPT_UMH_GLAlarmClose_var& itransport::ITPT_UMH_GLAlarmClose_var::operator=(const itransport::ITPT_UMH_GLAlarmClose_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ITPT_UMH_GLAlarmClose(*_var._ptr) : 
  (itransport::ITPT_UMH_GLAlarmClose*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ITPT_UMH_GLAlarmClose_List::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ITPT_UMH_GLAlarmClose_List::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ITPT_UMH_GLAlarmClose* itransport::ITPT_UMH_GLAlarmClose_List::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ITPT_UMH_GLAlarmClose[_nelems];
  }
  return (::itransport::ITPT_UMH_GLAlarmClose *)NULL;
}

void itransport::ITPT_UMH_GLAlarmClose_List::freebuf(::itransport::ITPT_UMH_GLAlarmClose *_data) {
  if (_data)
    delete[] _data;
}

itransport::ITPT_UMH_GLAlarmClose_List::ITPT_UMH_GLAlarmClose_List(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ITPT_UMH_GLAlarmClose_List::ITPT_UMH_GLAlarmClose_List(::CORBA::ULong _max,
                                                                   ::CORBA::ULong _len,
                                                                   ::itransport::ITPT_UMH_GLAlarmClose *_data,
                                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ITPT_UMH_GLAlarmClose_List::ITPT_UMH_GLAlarmClose_List(const itransport::ITPT_UMH_GLAlarmClose_List& _seq) {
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

itransport::ITPT_UMH_GLAlarmClose_List::~ITPT_UMH_GLAlarmClose_List() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ITPT_UMH_GLAlarmClose_List& itransport::ITPT_UMH_GLAlarmClose_List::operator=(const itransport::ITPT_UMH_GLAlarmClose_List& _seq) {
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

void itransport::ITPT_UMH_GLAlarmClose_List::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ITPT_UMH_GLAlarmClose *temp = allocbuf(_newlen);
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

void itransport::ITPT_UMH_GLAlarmClose_List::replace(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ITPT_UMH_GLAlarmClose *_data,
                                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ITPT_UMH_GLAlarmClose *itransport::ITPT_UMH_GLAlarmClose_List::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ITPT_UMH_GLAlarmClose*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ITPT_UMH_GLAlarmClose* itransport::ITPT_UMH_GLAlarmClose_List::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ITPT_UMH_GLAlarmClose*)(void*)_contents;
}

::itransport::ITPT_UMH_GLAlarmClose& itransport::ITPT_UMH_GLAlarmClose_List::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ITPT_UMH_GLAlarmClose *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ITPT_UMH_GLAlarmClose& itransport::ITPT_UMH_GLAlarmClose_List::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ITPT_UMH_GLAlarmClose *_null = 0; return (const ::itransport::ITPT_UMH_GLAlarmClose&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ITPT_UMH_GLAlarmClose*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose_List& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose_List& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ITPT_UMH_GLAlarmClose_List::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ITPT_UMH_GLAlarmClose_List::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose_List* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose_List_ptr& _obj) {
  _obj = new itransport::ITPT_UMH_GLAlarmClose_List();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(const itransport::ITPT_UMH_GLAlarmClose_List& _val);
    _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(itransport::ITPT_UMH_GLAlarmClose_List *_val);
    _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ITPT_UMH_GLAlarmClose_List); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper*)helper;
      return (_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(tc);
    };

  private:
    itransport::ITPT_UMH_GLAlarmClose_List* _data;
    static const char* _helper_info;
};

_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(const itransport::ITPT_UMH_GLAlarmClose_List& _val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_List_get()),
    _data(new itransport::ITPT_UMH_GLAlarmClose_List(_val)) {}

_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(itransport::ITPT_UMH_GLAlarmClose_List *_val)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_List_get()),
    _data(_val) {}

_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ITPT_UMH_GLAlarmClose_List_get()),
    _data(new itransport::ITPT_UMH_GLAlarmClose_List()) {}

_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::~_itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper() { delete _data; }

const char* _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::_helper_info = "itransport::ITPT_UMH_GLAlarmClose_List";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ITPT_UMH_GLAlarmClose_List& _val) {
  _a.replace(new _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ITPT_UMH_GLAlarmClose_List& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ITPT_UMH_GLAlarmClose_List_get()))
    return (::CORBA::Boolean)0;
  _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper* helper = _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ITPT_UMH_GLAlarmClose_List*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ITPT_UMH_GLAlarmClose& itransport::ITPT_UMH_GLAlarmClose_List_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ITPT_UMH_GLAlarmClose_List _tmp;
  return _tmp[_index];
}

const ::itransport::ITPT_UMH_GLAlarmClose& itransport::ITPT_UMH_GLAlarmClose_List_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ITPT_UMH_GLAlarmClose_List*)_ptr)[_index];
  static const itransport::ITPT_UMH_GLAlarmClose_List _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ITPT_UMH_GLAlarmClose_List_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ITPT_UMH_GLAlarmClose_List_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ITPT_UMH_GLAlarmClose_List;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose_List = _tc_ITPT_UMH_GLAlarmClose_List_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ITPT_UMH_GLAlarmClose_List_get() {
  if(itransport::_tc_ITPT_UMH_GLAlarmClose_List) return itransport::_tc_ITPT_UMH_GLAlarmClose_List;

  static VISBoundContentTypeCode m__tc_ITPT_UMH_GLAlarmClose_List_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_ITPT_UMH_GLAlarmClose_get());
  VISAnyHelperManager::add(&m__tc_ITPT_UMH_GLAlarmClose_List_elem,
                           _itransport_ITPT_UMH_GLAlarmClose_List_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_ITPT_UMH_GLAlarmClose_List(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ITPT_UMH_GLAlarmClose_List:1.0",
   "ITPT_UMH_GLAlarmClose_List", &m__tc_ITPT_UMH_GLAlarmClose_List_elem);
  return &s__tc_ITPT_UMH_GLAlarmClose_List;
}
class  _itransport_UMH_ITPT_WO_Helper : public VISAnyHelper {
  public:
    _itransport_UMH_ITPT_WO_Helper(const itransport::UMH_ITPT_WO& _val);
    _itransport_UMH_ITPT_WO_Helper(itransport::UMH_ITPT_WO *_val);
    _itransport_UMH_ITPT_WO_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UMH_ITPT_WO_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_UMH_ITPT_WO_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UMH_ITPT_WO); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UMH_ITPT_WO_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UMH_ITPT_WO_Helper*)helper;
      return (_itransport_UMH_ITPT_WO_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UMH_ITPT_WO_Helper(tc);
    };

  private:
    itransport::UMH_ITPT_WO* _data;
    static const char* _helper_info;
};

_itransport_UMH_ITPT_WO_Helper::_itransport_UMH_ITPT_WO_Helper(const itransport::UMH_ITPT_WO& _val)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_get()),
    _data(new itransport::UMH_ITPT_WO(_val)) {}

_itransport_UMH_ITPT_WO_Helper::_itransport_UMH_ITPT_WO_Helper(itransport::UMH_ITPT_WO *_val)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_get()), _data(_val) {}

_itransport_UMH_ITPT_WO_Helper::_itransport_UMH_ITPT_WO_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_get()),
    _data(new itransport::UMH_ITPT_WO()) {}

_itransport_UMH_ITPT_WO_Helper::~_itransport_UMH_ITPT_WO_Helper() { delete _data; }

const char* _itransport_UMH_ITPT_WO_Helper::_helper_info = "itransport::UMH_ITPT_WO";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UMH_ITPT_WO& _val) {
  _a.replace(new _itransport_UMH_ITPT_WO_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UMH_ITPT_WO& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UMH_ITPT_WO_get()))
    return (::CORBA::Boolean)0;
  _itransport_UMH_ITPT_WO_Helper* helper = _itransport_UMH_ITPT_WO_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UMH_ITPT_WO*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO = _tc_UMH_ITPT_WO_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UMH_ITPT_WO_get() {
  if(itransport::_tc_UMH_ITPT_WO) return itransport::_tc_UMH_ITPT_WO;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/UMH_ITPT_WO:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_UMH_ITPT_WO(23);
  m__tc_UMH_ITPT_WO.length(23);

  m__tc_UMH_ITPT_WO[0].name = (const char*)"Work_Order_ID";
  m__tc_UMH_ITPT_WO[0].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[1].name = (const char*)"Parent_Work_Order_ID";
  m__tc_UMH_ITPT_WO[1].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[2].name = (const char*)"Work_Order_Hierarchy";
  m__tc_UMH_ITPT_WO[2].type = CORBA::_tc_short_get();
  m__tc_UMH_ITPT_WO[3].name = (const char*)"Status";
  m__tc_UMH_ITPT_WO[3].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[4].name = (const char*)"Status_Time";
  m__tc_UMH_ITPT_WO[4].type = CORBA::_tc_longlong_get();
  m__tc_UMH_ITPT_WO[5].name = (const char*)"Equipment_Code";
  m__tc_UMH_ITPT_WO[5].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[6].name = (const char*)"Location_Code";
  m__tc_UMH_ITPT_WO[6].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[7].name = (const char*)"Reported_Failure_Class";
  m__tc_UMH_ITPT_WO[7].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[8].name = (const char*)"Reported_Problem_Code";
  m__tc_UMH_ITPT_WO[8].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[9].name = (const char*)"Failure_Class";
  m__tc_UMH_ITPT_WO[9].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[10].name = (const char*)"Problem_Code";
  m__tc_UMH_ITPT_WO[10].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[11].name = (const char*)"WO_Description";
  m__tc_UMH_ITPT_WO[11].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[12].name = (const char*)"Alarm_ID";
  m__tc_UMH_ITPT_WO[12].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[13].name = (const char*)"Remarks";
  m__tc_UMH_ITPT_WO[13].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[14].name = (const char*)"Problem_Occurred_Time";
  m__tc_UMH_ITPT_WO[14].type = CORBA::_tc_longlong_get();
  m__tc_UMH_ITPT_WO[15].name = (const char*)"Contractor_ID";
  m__tc_UMH_ITPT_WO[15].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[16].name = (const char*)"Work_Order_Priority";
  m__tc_UMH_ITPT_WO[16].type = CORBA::_tc_short_get();
  m__tc_UMH_ITPT_WO[17].name = (const char*)"Fault_Onsite_Indicator";
  m__tc_UMH_ITPT_WO[17].type = CORBA::_tc_long_get();
  m__tc_UMH_ITPT_WO[18].name = (const char*)"Caller_Name";
  m__tc_UMH_ITPT_WO[18].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[19].name = (const char*)"Caller_Contact_No";
  m__tc_UMH_ITPT_WO[19].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[20].name = (const char*)"Caller_Time";
  m__tc_UMH_ITPT_WO[20].type = CORBA::_tc_longlong_get();
  m__tc_UMH_ITPT_WO[21].name = (const char*)"CSO_Name";
  m__tc_UMH_ITPT_WO[21].type = CORBA::_tc_string_get();
  m__tc_UMH_ITPT_WO[22].name = (const char*)"Alarm_Close_Time";
  m__tc_UMH_ITPT_WO[22].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_UMH_ITPT_WO(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/UMH_ITPT_WO:1.0", "UMH_ITPT_WO",
    &m__tc_UMH_ITPT_WO);

  VISAnyHelperManager::add(&s__tc_UMH_ITPT_WO, _itransport_UMH_ITPT_WO_Helper::factory);

  s_init = 0;
  itransport::_tc_UMH_ITPT_WO = &s__tc_UMH_ITPT_WO;
  return itransport::_tc_UMH_ITPT_WO;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::UMH_ITPT_WO::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UMH_ITPT_WO::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO& _s) {
    _strm << _s.Work_Order_ID;

    _strm << _s.Parent_Work_Order_ID;

    _strm << _s.Work_Order_Hierarchy;

    _strm << _s.Status;

    _strm << _s.Status_Time;

    _strm << _s.Equipment_Code;

    _strm << _s.Location_Code;

    _strm << _s.Reported_Failure_Class;

    _strm << _s.Reported_Problem_Code;

    _strm << _s.Failure_Class;

    _strm << _s.Problem_Code;

    _strm << _s.WO_Description;

    _strm << _s.Alarm_ID;

    _strm << _s.Remarks;

    _strm << _s.Problem_Occurred_Time;

    _strm << _s.Contractor_ID;

    _strm << _s.Work_Order_Priority;

    _strm << _s.Fault_Onsite_Indicator;

    _strm << _s.Caller_Name;

    _strm << _s.Caller_Contact_No;

    _strm << _s.Caller_Time;

    _strm << _s.CSO_Name;

    _strm << _s.Alarm_Close_Time;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO& _s) {
    _strm >> _s.Work_Order_ID;

    _strm >> _s.Parent_Work_Order_ID;

    _strm >> _s.Work_Order_Hierarchy;

    _strm >> _s.Status;

    _strm >> _s.Status_Time;

    _strm >> _s.Equipment_Code;

    _strm >> _s.Location_Code;

    _strm >> _s.Reported_Failure_Class;

    _strm >> _s.Reported_Problem_Code;

    _strm >> _s.Failure_Class;

    _strm >> _s.Problem_Code;

    _strm >> _s.WO_Description;

    _strm >> _s.Alarm_ID;

    _strm >> _s.Remarks;

    _strm >> _s.Problem_Occurred_Time;

    _strm >> _s.Contractor_ID;

    _strm >> _s.Work_Order_Priority;

    _strm >> _s.Fault_Onsite_Indicator;

    _strm >> _s.Caller_Name;

    _strm >> _s.Caller_Contact_No;

    _strm >> _s.Caller_Time;

    _strm >> _s.CSO_Name;

    _strm >> _s.Alarm_Close_Time;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO*& _obj) {
  _obj = new itransport::UMH_ITPT_WO();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UMH_ITPT_WO;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::UMH_ITPT_WO_var& itransport::UMH_ITPT_WO_var::operator=(itransport::UMH_ITPT_WO* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::UMH_ITPT_WO_var& itransport::UMH_ITPT_WO_var::operator=(const itransport::UMH_ITPT_WO_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::UMH_ITPT_WO(*_var._ptr) : 
  (itransport::UMH_ITPT_WO*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::UMH_ITPT_WO_List::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UMH_ITPT_WO_List::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::UMH_ITPT_WO* itransport::UMH_ITPT_WO_List::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::UMH_ITPT_WO[_nelems];
  }
  return (::itransport::UMH_ITPT_WO *)NULL;
}

void itransport::UMH_ITPT_WO_List::freebuf(::itransport::UMH_ITPT_WO *_data) {
  if (_data)
    delete[] _data;
}

itransport::UMH_ITPT_WO_List::UMH_ITPT_WO_List(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::UMH_ITPT_WO_List::UMH_ITPT_WO_List(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::UMH_ITPT_WO *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::UMH_ITPT_WO_List::UMH_ITPT_WO_List(const itransport::UMH_ITPT_WO_List& _seq) {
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

itransport::UMH_ITPT_WO_List::~UMH_ITPT_WO_List() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::UMH_ITPT_WO_List& itransport::UMH_ITPT_WO_List::operator=(const itransport::UMH_ITPT_WO_List& _seq) {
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

void itransport::UMH_ITPT_WO_List::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::UMH_ITPT_WO *temp = allocbuf(_newlen);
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

void itransport::UMH_ITPT_WO_List::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           UMH_ITPT_WO *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::UMH_ITPT_WO *itransport::UMH_ITPT_WO_List::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::UMH_ITPT_WO*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::UMH_ITPT_WO* itransport::UMH_ITPT_WO_List::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::UMH_ITPT_WO*)(void*)_contents;
}

::itransport::UMH_ITPT_WO& itransport::UMH_ITPT_WO_List::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UMH_ITPT_WO *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::UMH_ITPT_WO& itransport::UMH_ITPT_WO_List::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UMH_ITPT_WO *_null = 0; return (const ::itransport::UMH_ITPT_WO&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::UMH_ITPT_WO*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO_List& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO_List& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::UMH_ITPT_WO_List::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::UMH_ITPT_WO_List::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO_List* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO_List_ptr& _obj) {
  _obj = new itransport::UMH_ITPT_WO_List();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_UMH_ITPT_WO_List_AliasHelper : public VISAnyHelper {
  public:
    _itransport_UMH_ITPT_WO_List_AliasHelper(const itransport::UMH_ITPT_WO_List& _val);
    _itransport_UMH_ITPT_WO_List_AliasHelper(itransport::UMH_ITPT_WO_List *_val);
    _itransport_UMH_ITPT_WO_List_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UMH_ITPT_WO_List_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_UMH_ITPT_WO_List_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UMH_ITPT_WO_List); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UMH_ITPT_WO_List_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UMH_ITPT_WO_List_AliasHelper*)helper;
      return (_itransport_UMH_ITPT_WO_List_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UMH_ITPT_WO_List_AliasHelper(tc);
    };

  private:
    itransport::UMH_ITPT_WO_List* _data;
    static const char* _helper_info;
};

_itransport_UMH_ITPT_WO_List_AliasHelper::_itransport_UMH_ITPT_WO_List_AliasHelper(const itransport::UMH_ITPT_WO_List& _val)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_List_get()),
    _data(new itransport::UMH_ITPT_WO_List(_val)) {}

_itransport_UMH_ITPT_WO_List_AliasHelper::_itransport_UMH_ITPT_WO_List_AliasHelper(itransport::UMH_ITPT_WO_List *_val)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_List_get()), _data(_val) {}

_itransport_UMH_ITPT_WO_List_AliasHelper::_itransport_UMH_ITPT_WO_List_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UMH_ITPT_WO_List_get()),
    _data(new itransport::UMH_ITPT_WO_List()) {}

_itransport_UMH_ITPT_WO_List_AliasHelper::~_itransport_UMH_ITPT_WO_List_AliasHelper() { delete _data; }

const char* _itransport_UMH_ITPT_WO_List_AliasHelper::_helper_info = "itransport::UMH_ITPT_WO_List";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UMH_ITPT_WO_List& _val) {
  _a.replace(new _itransport_UMH_ITPT_WO_List_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UMH_ITPT_WO_List& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UMH_ITPT_WO_List_get()))
    return (::CORBA::Boolean)0;
  _itransport_UMH_ITPT_WO_List_AliasHelper* helper = _itransport_UMH_ITPT_WO_List_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UMH_ITPT_WO_List*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::UMH_ITPT_WO& itransport::UMH_ITPT_WO_List_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::UMH_ITPT_WO_List _tmp;
  return _tmp[_index];
}

const ::itransport::UMH_ITPT_WO& itransport::UMH_ITPT_WO_List_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::UMH_ITPT_WO_List*)_ptr)[_index];
  static const itransport::UMH_ITPT_WO_List _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_ITPT_WO_List_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_ITPT_WO_List_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UMH_ITPT_WO_List;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO_List = _tc_UMH_ITPT_WO_List_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UMH_ITPT_WO_List_get() {
  if(itransport::_tc_UMH_ITPT_WO_List) return itransport::_tc_UMH_ITPT_WO_List;

  static VISBoundContentTypeCode m__tc_UMH_ITPT_WO_List_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_UMH_ITPT_WO_get());
  VISAnyHelperManager::add(&m__tc_UMH_ITPT_WO_List_elem,
                           _itransport_UMH_ITPT_WO_List_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_UMH_ITPT_WO_List(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/UMH_ITPT_WO_List:1.0", "UMH_ITPT_WO_List",
   &m__tc_UMH_ITPT_WO_List_elem);
  return &s__tc_UMH_ITPT_WO_List;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Boolean_Array::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Boolean_Array::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Boolean* itransport::Boolean_Array::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Boolean[_nelems];
  }
  return (::CORBA::Boolean *)NULL;
}

void itransport::Boolean_Array::freebuf(::CORBA::Boolean *_data) {
  if (_data)
    delete[] _data;
}

itransport::Boolean_Array::Boolean_Array(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Boolean_Array::Boolean_Array(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         ::CORBA::Boolean *_data,
                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Boolean_Array::Boolean_Array(const itransport::Boolean_Array& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Boolean)));
  }
  _release_flag = 1;
}

itransport::Boolean_Array::~Boolean_Array() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Boolean_Array& itransport::Boolean_Array::operator=(const itransport::Boolean_Array& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Boolean)));
  }
  return *this;
}

void itransport::Boolean_Array::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::Boolean *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::Boolean)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::Boolean_Array::replace(::CORBA::ULong _max,
                                        ::CORBA::ULong _len,
                                        ::CORBA::Boolean *_data,
                                        ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Boolean *itransport::Boolean_Array::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::Boolean*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::Boolean* itransport::Boolean_Array::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Boolean*)(void*)_contents;
}

::CORBA::Boolean& itransport::Boolean_Array::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Boolean *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Boolean& itransport::Boolean_Array::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Boolean *_null = 0; return (const ::CORBA::Boolean&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Boolean*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Boolean_Array& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Boolean_Array& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Boolean_Array::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Boolean_Array::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Boolean_Array* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Boolean_Array_ptr& _obj) {
  _obj = new itransport::Boolean_Array();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Boolean_Array_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Boolean_Array_AliasHelper(const itransport::Boolean_Array& _val);
    _itransport_Boolean_Array_AliasHelper(itransport::Boolean_Array *_val);
    _itransport_Boolean_Array_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Boolean_Array_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Boolean_Array_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Boolean_Array); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Boolean_Array_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Boolean_Array_AliasHelper*)helper;
      return (_itransport_Boolean_Array_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Boolean_Array_AliasHelper(tc);
    };

  private:
    itransport::Boolean_Array* _data;
    static const char* _helper_info;
};

_itransport_Boolean_Array_AliasHelper::_itransport_Boolean_Array_AliasHelper(const itransport::Boolean_Array& _val)
  : VISAnyHelper(itransport::_tc_Boolean_Array_get()),
    _data(new itransport::Boolean_Array(_val)) {}

_itransport_Boolean_Array_AliasHelper::_itransport_Boolean_Array_AliasHelper(itransport::Boolean_Array *_val)
  : VISAnyHelper(itransport::_tc_Boolean_Array_get()), _data(_val) {}

_itransport_Boolean_Array_AliasHelper::_itransport_Boolean_Array_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Boolean_Array_get()),
    _data(new itransport::Boolean_Array()) {}

_itransport_Boolean_Array_AliasHelper::~_itransport_Boolean_Array_AliasHelper() { delete _data; }

const char* _itransport_Boolean_Array_AliasHelper::_helper_info = "itransport::Boolean_Array";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Boolean_Array& _val) {
  _a.replace(new _itransport_Boolean_Array_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Boolean_Array& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Boolean_Array_get()))
    return (::CORBA::Boolean)0;
  _itransport_Boolean_Array_AliasHelper* helper = _itransport_Boolean_Array_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Boolean_Array*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Boolean& itransport::Boolean_Array_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Boolean_Array _tmp;
  return _tmp[_index];
}

const ::CORBA::Boolean& itransport::Boolean_Array_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Boolean_Array*)_ptr)[_index];
  static const itransport::Boolean_Array _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Boolean_Array_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Boolean_Array_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Boolean_Array;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Boolean_Array = _tc_Boolean_Array_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Boolean_Array_get() {
  if(itransport::_tc_Boolean_Array) return itransport::_tc_Boolean_Array;

  static VISBoundContentTypeCode m__tc_Boolean_Array_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_boolean_get());
  VISAnyHelperManager::add(&m__tc_Boolean_Array_elem,
                           _itransport_Boolean_Array_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Boolean_Array(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/Boolean_Array:1.0",
   "Boolean_Array", &m__tc_Boolean_Array_elem);
  return &s__tc_Boolean_Array;
}
class  _itransport_OPE_Status_Helper : public VISAnyHelper {
  public:
    _itransport_OPE_Status_Helper(const itransport::OPE_Status& _val);
    _itransport_OPE_Status_Helper(itransport::OPE_Status *_val);
    _itransport_OPE_Status_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_OPE_Status_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_OPE_Status_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::OPE_Status); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_OPE_Status_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_OPE_Status_Helper*)helper;
      return (_itransport_OPE_Status_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_OPE_Status_Helper(tc);
    };

  private:
    itransport::OPE_Status* _data;
    static const char* _helper_info;
};

_itransport_OPE_Status_Helper::_itransport_OPE_Status_Helper(const itransport::OPE_Status& _val)
  : VISAnyHelper(itransport::_tc_OPE_Status_get()),
    _data(new itransport::OPE_Status(_val)) {}

_itransport_OPE_Status_Helper::_itransport_OPE_Status_Helper(itransport::OPE_Status *_val)
  : VISAnyHelper(itransport::_tc_OPE_Status_get()), _data(_val) {}

_itransport_OPE_Status_Helper::_itransport_OPE_Status_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_OPE_Status_get()),
    _data(new itransport::OPE_Status()) {}

_itransport_OPE_Status_Helper::~_itransport_OPE_Status_Helper() { delete _data; }

const char* _itransport_OPE_Status_Helper::_helper_info = "itransport::OPE_Status";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::OPE_Status& _val) {
  _a.replace(new _itransport_OPE_Status_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::OPE_Status& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_OPE_Status_get()))
    return (::CORBA::Boolean)0;
  _itransport_OPE_Status_Helper* helper = _itransport_OPE_Status_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::OPE_Status*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_OPE_Status = _tc_OPE_Status_get();
}
::CORBA::TypeCode_ptr itransport::_tc_OPE_Status_get() {
  if(itransport::_tc_OPE_Status) return itransport::_tc_OPE_Status;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/OPE_Status:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_OPE_Status(5);
  m__tc_OPE_Status.length(5);

  m__tc_OPE_Status[0].name = (const char*)"equipID";
  m__tc_OPE_Status[0].type = CORBA::_tc_string_get();
  m__tc_OPE_Status[1].name = (const char*)"opeValue";
  m__tc_OPE_Status[1].type = CORBA::_tc_string_get();
  m__tc_OPE_Status[2].name = (const char*)"detectTime";
  m__tc_OPE_Status[2].type = CORBA::_tc_longlong_get();
  m__tc_OPE_Status[3].name = (const char*)"zoneId";
  m__tc_OPE_Status[3].type = CORBA::_tc_octet_get();
  m__tc_OPE_Status[4].name = (const char*)"unique_id";
  m__tc_OPE_Status[4].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_OPE_Status(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/OPE_Status:1.0", "OPE_Status",
    &m__tc_OPE_Status);

  VISAnyHelperManager::add(&s__tc_OPE_Status, _itransport_OPE_Status_Helper::factory);

  s_init = 0;
  itransport::_tc_OPE_Status = &s__tc_OPE_Status;
  return itransport::_tc_OPE_Status;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::OPE_Status::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::OPE_Status::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status& _s) {
    _strm << _s.equipID;

    _strm << _s.opeValue;

    _strm << _s.detectTime;

    _strm << _s.zoneId;

    _strm << _s.unique_id;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status& _s) {
    _strm >> _s.equipID;

    _strm >> _s.opeValue;

    _strm >> _s.detectTime;

    _strm >> _s.zoneId;

    _strm >> _s.unique_id;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status*& _obj) {
  _obj = new itransport::OPE_Status();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::OPE_Status;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::OPE_Status_var& itransport::OPE_Status_var::operator=(itransport::OPE_Status* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::OPE_Status_var& itransport::OPE_Status_var::operator=(const itransport::OPE_Status_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::OPE_Status(*_var._ptr) : 
  (itransport::OPE_Status*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::OPE_Status_List::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::OPE_Status_List::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::OPE_Status* itransport::OPE_Status_List::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::OPE_Status[_nelems];
  }
  return (::itransport::OPE_Status *)NULL;
}

void itransport::OPE_Status_List::freebuf(::itransport::OPE_Status *_data) {
  if (_data)
    delete[] _data;
}

itransport::OPE_Status_List::OPE_Status_List(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::OPE_Status_List::OPE_Status_List(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             ::itransport::OPE_Status *_data,
                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::OPE_Status_List::OPE_Status_List(const itransport::OPE_Status_List& _seq) {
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

itransport::OPE_Status_List::~OPE_Status_List() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::OPE_Status_List& itransport::OPE_Status_List::operator=(const itransport::OPE_Status_List& _seq) {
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

void itransport::OPE_Status_List::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::OPE_Status *temp = allocbuf(_newlen);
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

void itransport::OPE_Status_List::replace(::CORBA::ULong _max,
                                          ::CORBA::ULong _len,
                                          OPE_Status *_data,
                                          ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::OPE_Status *itransport::OPE_Status_List::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::OPE_Status*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::OPE_Status* itransport::OPE_Status_List::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::OPE_Status*)(void*)_contents;
}

::itransport::OPE_Status& itransport::OPE_Status_List::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::OPE_Status *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::OPE_Status& itransport::OPE_Status_List::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::OPE_Status *_null = 0; return (const ::itransport::OPE_Status&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::OPE_Status*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status_List& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status_List& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::OPE_Status_List::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::OPE_Status_List::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status_List* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status_List_ptr& _obj) {
  _obj = new itransport::OPE_Status_List();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_OPE_Status_List_AliasHelper : public VISAnyHelper {
  public:
    _itransport_OPE_Status_List_AliasHelper(const itransport::OPE_Status_List& _val);
    _itransport_OPE_Status_List_AliasHelper(itransport::OPE_Status_List *_val);
    _itransport_OPE_Status_List_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_OPE_Status_List_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_OPE_Status_List_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::OPE_Status_List); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_OPE_Status_List_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_OPE_Status_List_AliasHelper*)helper;
      return (_itransport_OPE_Status_List_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_OPE_Status_List_AliasHelper(tc);
    };

  private:
    itransport::OPE_Status_List* _data;
    static const char* _helper_info;
};

_itransport_OPE_Status_List_AliasHelper::_itransport_OPE_Status_List_AliasHelper(const itransport::OPE_Status_List& _val)
  : VISAnyHelper(itransport::_tc_OPE_Status_List_get()),
    _data(new itransport::OPE_Status_List(_val)) {}

_itransport_OPE_Status_List_AliasHelper::_itransport_OPE_Status_List_AliasHelper(itransport::OPE_Status_List *_val)
  : VISAnyHelper(itransport::_tc_OPE_Status_List_get()), _data(_val) {}

_itransport_OPE_Status_List_AliasHelper::_itransport_OPE_Status_List_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_OPE_Status_List_get()),
    _data(new itransport::OPE_Status_List()) {}

_itransport_OPE_Status_List_AliasHelper::~_itransport_OPE_Status_List_AliasHelper() { delete _data; }

const char* _itransport_OPE_Status_List_AliasHelper::_helper_info = "itransport::OPE_Status_List";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::OPE_Status_List& _val) {
  _a.replace(new _itransport_OPE_Status_List_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::OPE_Status_List& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_OPE_Status_List_get()))
    return (::CORBA::Boolean)0;
  _itransport_OPE_Status_List_AliasHelper* helper = _itransport_OPE_Status_List_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::OPE_Status_List*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::OPE_Status& itransport::OPE_Status_List_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::OPE_Status_List _tmp;
  return _tmp[_index];
}

const ::itransport::OPE_Status& itransport::OPE_Status_List_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::OPE_Status_List*)_ptr)[_index];
  static const itransport::OPE_Status_List _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OPE_Status_List_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OPE_Status_List_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::OPE_Status_List;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_OPE_Status_List = _tc_OPE_Status_List_get();
}
::CORBA::TypeCode_ptr itransport::_tc_OPE_Status_List_get() {
  if(itransport::_tc_OPE_Status_List) return itransport::_tc_OPE_Status_List;

  static VISBoundContentTypeCode m__tc_OPE_Status_List_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_OPE_Status_get());
  VISAnyHelperManager::add(&m__tc_OPE_Status_List_elem,
                           _itransport_OPE_Status_List_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_OPE_Status_List(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/OPE_Status_List:1.0", "OPE_Status_List",
   &m__tc_OPE_Status_List_elem);
  return &s__tc_OPE_Status_List;
}
class  _itransport_UMH_Dup_Alarm_Helper : public VISAnyHelper {
  public:
    _itransport_UMH_Dup_Alarm_Helper(const itransport::UMH_Dup_Alarm& _val);
    _itransport_UMH_Dup_Alarm_Helper(itransport::UMH_Dup_Alarm *_val);
    _itransport_UMH_Dup_Alarm_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UMH_Dup_Alarm_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_UMH_Dup_Alarm_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UMH_Dup_Alarm); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UMH_Dup_Alarm_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UMH_Dup_Alarm_Helper*)helper;
      return (_itransport_UMH_Dup_Alarm_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UMH_Dup_Alarm_Helper(tc);
    };

  private:
    itransport::UMH_Dup_Alarm* _data;
    static const char* _helper_info;
};

_itransport_UMH_Dup_Alarm_Helper::_itransport_UMH_Dup_Alarm_Helper(const itransport::UMH_Dup_Alarm& _val)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_get()),
    _data(new itransport::UMH_Dup_Alarm(_val)) {}

_itransport_UMH_Dup_Alarm_Helper::_itransport_UMH_Dup_Alarm_Helper(itransport::UMH_Dup_Alarm *_val)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_get()), _data(_val) {}

_itransport_UMH_Dup_Alarm_Helper::_itransport_UMH_Dup_Alarm_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_get()),
    _data(new itransport::UMH_Dup_Alarm()) {}

_itransport_UMH_Dup_Alarm_Helper::~_itransport_UMH_Dup_Alarm_Helper() { delete _data; }

const char* _itransport_UMH_Dup_Alarm_Helper::_helper_info = "itransport::UMH_Dup_Alarm";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UMH_Dup_Alarm& _val) {
  _a.replace(new _itransport_UMH_Dup_Alarm_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UMH_Dup_Alarm& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UMH_Dup_Alarm_get()))
    return (::CORBA::Boolean)0;
  _itransport_UMH_Dup_Alarm_Helper* helper = _itransport_UMH_Dup_Alarm_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UMH_Dup_Alarm*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm = _tc_UMH_Dup_Alarm_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UMH_Dup_Alarm_get() {
  if(itransport::_tc_UMH_Dup_Alarm) return itransport::_tc_UMH_Dup_Alarm;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/UMH_Dup_Alarm:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_UMH_Dup_Alarm(2);
  m__tc_UMH_Dup_Alarm.length(2);

  m__tc_UMH_Dup_Alarm[0].name = (const char*)"alarm";
  m__tc_UMH_Dup_Alarm[0].type = ::itransport::_tc_ITPT_UMH_ITSAlarmOpen_get();
  m__tc_UMH_Dup_Alarm[1].name = (const char*)"wo_list";
  m__tc_UMH_Dup_Alarm[1].type = ::itransport::_tc_String_Array_get();

  static VISNamedContainerTypeCode s__tc_UMH_Dup_Alarm(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/UMH_Dup_Alarm:1.0", "UMH_Dup_Alarm",
    &m__tc_UMH_Dup_Alarm);

  VISAnyHelperManager::add(&s__tc_UMH_Dup_Alarm, _itransport_UMH_Dup_Alarm_Helper::factory);

  s_init = 0;
  itransport::_tc_UMH_Dup_Alarm = &s__tc_UMH_Dup_Alarm;
  return itransport::_tc_UMH_Dup_Alarm;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::UMH_Dup_Alarm::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UMH_Dup_Alarm::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm& _s) {
    _strm << _s.alarm;

    _strm << _s.wo_list;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm& _s) {
    _strm >> _s.alarm;

    _strm >> _s.wo_list;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm*& _obj) {
  _obj = new itransport::UMH_Dup_Alarm();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UMH_Dup_Alarm;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::UMH_Dup_Alarm_var& itransport::UMH_Dup_Alarm_var::operator=(itransport::UMH_Dup_Alarm* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::UMH_Dup_Alarm_var& itransport::UMH_Dup_Alarm_var::operator=(const itransport::UMH_Dup_Alarm_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::UMH_Dup_Alarm(*_var._ptr) : 
  (itransport::UMH_Dup_Alarm*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::UMH_Dup_Alarm_List::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UMH_Dup_Alarm_List::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::UMH_Dup_Alarm* itransport::UMH_Dup_Alarm_List::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::UMH_Dup_Alarm[_nelems];
  }
  return (::itransport::UMH_Dup_Alarm *)NULL;
}

void itransport::UMH_Dup_Alarm_List::freebuf(::itransport::UMH_Dup_Alarm *_data) {
  if (_data)
    delete[] _data;
}

itransport::UMH_Dup_Alarm_List::UMH_Dup_Alarm_List(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::UMH_Dup_Alarm_List::UMH_Dup_Alarm_List(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   ::itransport::UMH_Dup_Alarm *_data,
                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::UMH_Dup_Alarm_List::UMH_Dup_Alarm_List(const itransport::UMH_Dup_Alarm_List& _seq) {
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

itransport::UMH_Dup_Alarm_List::~UMH_Dup_Alarm_List() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::UMH_Dup_Alarm_List& itransport::UMH_Dup_Alarm_List::operator=(const itransport::UMH_Dup_Alarm_List& _seq) {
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

void itransport::UMH_Dup_Alarm_List::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::UMH_Dup_Alarm *temp = allocbuf(_newlen);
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

void itransport::UMH_Dup_Alarm_List::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             UMH_Dup_Alarm *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::UMH_Dup_Alarm *itransport::UMH_Dup_Alarm_List::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::UMH_Dup_Alarm*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::UMH_Dup_Alarm* itransport::UMH_Dup_Alarm_List::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::UMH_Dup_Alarm*)(void*)_contents;
}

::itransport::UMH_Dup_Alarm& itransport::UMH_Dup_Alarm_List::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UMH_Dup_Alarm *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::UMH_Dup_Alarm& itransport::UMH_Dup_Alarm_List::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UMH_Dup_Alarm *_null = 0; return (const ::itransport::UMH_Dup_Alarm&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::UMH_Dup_Alarm*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm_List& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm_List& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::UMH_Dup_Alarm_List::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::UMH_Dup_Alarm_List::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm_List* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm_List_ptr& _obj) {
  _obj = new itransport::UMH_Dup_Alarm_List();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_UMH_Dup_Alarm_List_AliasHelper : public VISAnyHelper {
  public:
    _itransport_UMH_Dup_Alarm_List_AliasHelper(const itransport::UMH_Dup_Alarm_List& _val);
    _itransport_UMH_Dup_Alarm_List_AliasHelper(itransport::UMH_Dup_Alarm_List *_val);
    _itransport_UMH_Dup_Alarm_List_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UMH_Dup_Alarm_List_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_UMH_Dup_Alarm_List_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UMH_Dup_Alarm_List); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UMH_Dup_Alarm_List_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UMH_Dup_Alarm_List_AliasHelper*)helper;
      return (_itransport_UMH_Dup_Alarm_List_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UMH_Dup_Alarm_List_AliasHelper(tc);
    };

  private:
    itransport::UMH_Dup_Alarm_List* _data;
    static const char* _helper_info;
};

_itransport_UMH_Dup_Alarm_List_AliasHelper::_itransport_UMH_Dup_Alarm_List_AliasHelper(const itransport::UMH_Dup_Alarm_List& _val)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_List_get()),
    _data(new itransport::UMH_Dup_Alarm_List(_val)) {}

_itransport_UMH_Dup_Alarm_List_AliasHelper::_itransport_UMH_Dup_Alarm_List_AliasHelper(itransport::UMH_Dup_Alarm_List *_val)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_List_get()), _data(_val) {}

_itransport_UMH_Dup_Alarm_List_AliasHelper::_itransport_UMH_Dup_Alarm_List_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UMH_Dup_Alarm_List_get()),
    _data(new itransport::UMH_Dup_Alarm_List()) {}

_itransport_UMH_Dup_Alarm_List_AliasHelper::~_itransport_UMH_Dup_Alarm_List_AliasHelper() { delete _data; }

const char* _itransport_UMH_Dup_Alarm_List_AliasHelper::_helper_info = "itransport::UMH_Dup_Alarm_List";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UMH_Dup_Alarm_List& _val) {
  _a.replace(new _itransport_UMH_Dup_Alarm_List_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UMH_Dup_Alarm_List& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UMH_Dup_Alarm_List_get()))
    return (::CORBA::Boolean)0;
  _itransport_UMH_Dup_Alarm_List_AliasHelper* helper = _itransport_UMH_Dup_Alarm_List_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UMH_Dup_Alarm_List*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::UMH_Dup_Alarm& itransport::UMH_Dup_Alarm_List_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::UMH_Dup_Alarm_List _tmp;
  return _tmp[_index];
}

const ::itransport::UMH_Dup_Alarm& itransport::UMH_Dup_Alarm_List_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::UMH_Dup_Alarm_List*)_ptr)[_index];
  static const itransport::UMH_Dup_Alarm_List _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UMH_Dup_Alarm_List_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UMH_Dup_Alarm_List_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UMH_Dup_Alarm_List;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm_List = _tc_UMH_Dup_Alarm_List_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UMH_Dup_Alarm_List_get() {
  if(itransport::_tc_UMH_Dup_Alarm_List) return itransport::_tc_UMH_Dup_Alarm_List;

  static VISBoundContentTypeCode m__tc_UMH_Dup_Alarm_List_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_UMH_Dup_Alarm_get());
  VISAnyHelperManager::add(&m__tc_UMH_Dup_Alarm_List_elem,
                           _itransport_UMH_Dup_Alarm_List_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_UMH_Dup_Alarm_List(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/UMH_Dup_Alarm_List:1.0", "UMH_Dup_Alarm_List",
   &m__tc_UMH_Dup_Alarm_List_elem);
  return &s__tc_UMH_Dup_Alarm_List;
}
