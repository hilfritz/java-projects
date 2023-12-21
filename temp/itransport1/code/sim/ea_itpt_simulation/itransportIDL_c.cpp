/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "itransportIDL_c.h"
class  _itransport_structincident_Helper : public VISAnyHelper {
  public:
    _itransport_structincident_Helper(const itransport::structincident& _val);
    _itransport_structincident_Helper(itransport::structincident *_val);
    _itransport_structincident_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structincident_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structincident_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structincident); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structincident_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structincident_Helper*)helper;
      return (_itransport_structincident_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structincident_Helper(tc);
    };

  private:
    itransport::structincident* _data;
    static const char* _helper_info;
};

_itransport_structincident_Helper::_itransport_structincident_Helper(const itransport::structincident& _val)
  : VISAnyHelper(itransport::_tc_structincident_get()),
    _data(new itransport::structincident(_val)) {}

_itransport_structincident_Helper::_itransport_structincident_Helper(itransport::structincident *_val)
  : VISAnyHelper(itransport::_tc_structincident_get()), _data(_val) {}

_itransport_structincident_Helper::_itransport_structincident_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structincident_get()),
    _data(new itransport::structincident()) {}

_itransport_structincident_Helper::~_itransport_structincident_Helper() { delete _data; }

const char* _itransport_structincident_Helper::_helper_info = "itransport::structincident";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structincident& _val) {
  _a.replace(new _itransport_structincident_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structincident& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structincident_get()))
    return (::CORBA::Boolean)0;
  _itransport_structincident_Helper* helper = _itransport_structincident_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structincident*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structincident = _tc_structincident_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structincident_get() {
  if(itransport::_tc_structincident) return itransport::_tc_structincident;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structincident:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structincident(20);
  m__tc_structincident.length(20);

  m__tc_structincident[0].name = (const char*)"num";
  m__tc_structincident[0].type = CORBA::_tc_string_get();
  m__tc_structincident[1].name = (const char*)"typ";
  m__tc_structincident[1].type = CORBA::_tc_string_get();
  m__tc_structincident[2].name = (const char*)"sdt_date";
  m__tc_structincident[2].type = CORBA::_tc_long_get();
  m__tc_structincident[3].name = (const char*)"sdt_time";
  m__tc_structincident[3].type = CORBA::_tc_long_get();
  m__tc_structincident[4].name = (const char*)"edt_date";
  m__tc_structincident[4].type = CORBA::_tc_long_get();
  m__tc_structincident[5].name = (const char*)"edt_time";
  m__tc_structincident[5].type = CORBA::_tc_long_get();
  m__tc_structincident[6].name = (const char*)"ori";
  m__tc_structincident[6].type = CORBA::_tc_string_get();
  m__tc_structincident[7].name = (const char*)"ver";
  m__tc_structincident[7].type = CORBA::_tc_string_get();
  m__tc_structincident[8].name = (const char*)"road_name";
  m__tc_structincident[8].type = CORBA::_tc_string_get();
  m__tc_structincident[9].name = (const char*)"upid1";
  m__tc_structincident[9].type = CORBA::_tc_long_get();
  m__tc_structincident[10].name = (const char*)"dnid1";
  m__tc_structincident[10].type = CORBA::_tc_long_get();
  m__tc_structincident[11].name = (const char*)"upid2";
  m__tc_structincident[11].type = CORBA::_tc_long_get();
  m__tc_structincident[12].name = (const char*)"dnid2";
  m__tc_structincident[12].type = CORBA::_tc_long_get();
  m__tc_structincident[13].name = (const char*)"ptz";
  m__tc_structincident[13].type = CORBA::_tc_string_get();
  m__tc_structincident[14].name = (const char*)"ptzpos";
  m__tc_structincident[14].type = CORBA::_tc_string_get();
  m__tc_structincident[15].name = (const char*)"ld1";
  m__tc_structincident[15].type = CORBA::_tc_string_get();
  m__tc_structincident[16].name = (const char*)"ld2";
  m__tc_structincident[16].type = CORBA::_tc_string_get();
  m__tc_structincident[17].name = (const char*)"comm";
  m__tc_structincident[17].type = CORBA::_tc_string_get();
  m__tc_structincident[18].name = (const char*)"cnum";
  m__tc_structincident[18].type = CORBA::_tc_long_get();
  m__tc_structincident[19].name = (const char*)"others";
  m__tc_structincident[19].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_structincident(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structincident:1.0", "structincident",
    &m__tc_structincident);

  VISAnyHelperManager::add(&s__tc_structincident, _itransport_structincident_Helper::factory);

  s_init = 0;
  itransport::_tc_structincident = &s__tc_structincident;
  return itransport::_tc_structincident;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structincident::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structincident::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structincident& _s) {
    _strm << _s.num;

    _strm << _s.typ;

    _strm << _s.sdt_date;

    _strm << _s.sdt_time;

    _strm << _s.edt_date;

    _strm << _s.edt_time;

    _strm << _s.ori;

    _strm << _s.ver;

    _strm << _s.road_name;

    _strm << _s.upid1;

    _strm << _s.dnid1;

    _strm << _s.upid2;

    _strm << _s.dnid2;

    _strm << _s.ptz;

    _strm << _s.ptzpos;

    _strm << _s.ld1;

    _strm << _s.ld2;

    _strm << _s.comm;

    _strm << _s.cnum;

    _strm << _s.others;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structincident& _s) {
    _strm >> _s.num;

    _strm >> _s.typ;

    _strm >> _s.sdt_date;

    _strm >> _s.sdt_time;

    _strm >> _s.edt_date;

    _strm >> _s.edt_time;

    _strm >> _s.ori;

    _strm >> _s.ver;

    _strm >> _s.road_name;

    _strm >> _s.upid1;

    _strm >> _s.dnid1;

    _strm >> _s.upid2;

    _strm >> _s.dnid2;

    _strm >> _s.ptz;

    _strm >> _s.ptzpos;

    _strm >> _s.ld1;

    _strm >> _s.ld2;

    _strm >> _s.comm;

    _strm >> _s.cnum;

    _strm >> _s.others;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structincident* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structincident*& _obj) {
  _obj = new itransport::structincident();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structincident_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structincident_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structincident;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structincident_var& itransport::structincident_var::operator=(itransport::structincident* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structincident_var& itransport::structincident_var::operator=(const itransport::structincident_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structincident(*_var._ptr) : 
  (itransport::structincident*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IncidentList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IncidentList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structincident* itransport::IncidentList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structincident[_nelems];
  }
  return (::itransport::structincident *)NULL;
}

void itransport::IncidentList::freebuf(::itransport::structincident *_data) {
  if (_data)
    delete[] _data;
}

itransport::IncidentList::IncidentList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IncidentList::IncidentList(::CORBA::ULong _max,
                                       ::CORBA::ULong _len,
                                       ::itransport::structincident *_data,
                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IncidentList::IncidentList(const itransport::IncidentList& _seq) {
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

itransport::IncidentList::~IncidentList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IncidentList& itransport::IncidentList::operator=(const itransport::IncidentList& _seq) {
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

void itransport::IncidentList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structincident *temp = allocbuf(_newlen);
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

void itransport::IncidentList::replace(::CORBA::ULong _max,
                                       ::CORBA::ULong _len,
                                       structincident *_data,
                                       ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structincident *itransport::IncidentList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structincident*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structincident* itransport::IncidentList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structincident*)(void*)_contents;
}

::itransport::structincident& itransport::IncidentList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structincident *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structincident& itransport::IncidentList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structincident *_null = 0; return (const ::itransport::structincident&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structincident*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IncidentList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IncidentList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IncidentList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IncidentList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IncidentList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IncidentList_ptr& _obj) {
  _obj = new itransport::IncidentList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IncidentList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IncidentList_AliasHelper(const itransport::IncidentList& _val);
    _itransport_IncidentList_AliasHelper(itransport::IncidentList *_val);
    _itransport_IncidentList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IncidentList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IncidentList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IncidentList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IncidentList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IncidentList_AliasHelper*)helper;
      return (_itransport_IncidentList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IncidentList_AliasHelper(tc);
    };

  private:
    itransport::IncidentList* _data;
    static const char* _helper_info;
};

_itransport_IncidentList_AliasHelper::_itransport_IncidentList_AliasHelper(const itransport::IncidentList& _val)
  : VISAnyHelper(itransport::_tc_IncidentList_get()),
    _data(new itransport::IncidentList(_val)) {}

_itransport_IncidentList_AliasHelper::_itransport_IncidentList_AliasHelper(itransport::IncidentList *_val)
  : VISAnyHelper(itransport::_tc_IncidentList_get()), _data(_val) {}

_itransport_IncidentList_AliasHelper::_itransport_IncidentList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IncidentList_get()),
    _data(new itransport::IncidentList()) {}

_itransport_IncidentList_AliasHelper::~_itransport_IncidentList_AliasHelper() { delete _data; }

const char* _itransport_IncidentList_AliasHelper::_helper_info = "itransport::IncidentList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IncidentList& _val) {
  _a.replace(new _itransport_IncidentList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IncidentList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IncidentList_get()))
    return (::CORBA::Boolean)0;
  _itransport_IncidentList_AliasHelper* helper = _itransport_IncidentList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IncidentList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structincident& itransport::IncidentList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IncidentList _tmp;
  return _tmp[_index];
}

const ::itransport::structincident& itransport::IncidentList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IncidentList*)_ptr)[_index];
  static const itransport::IncidentList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IncidentList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IncidentList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IncidentList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IncidentList = _tc_IncidentList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IncidentList_get() {
  if(itransport::_tc_IncidentList) return itransport::_tc_IncidentList;

  static VISBoundContentTypeCode m__tc_IncidentList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structincident_get());
  VISAnyHelperManager::add(&m__tc_IncidentList_elem,
                           _itransport_IncidentList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IncidentList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/IncidentList:1.0",
   "IncidentList", &m__tc_IncidentList_elem);
  return &s__tc_IncidentList;
}
class  _itransport_structalert_Helper : public VISAnyHelper {
  public:
    _itransport_structalert_Helper(const itransport::structalert& _val);
    _itransport_structalert_Helper(itransport::structalert *_val);
    _itransport_structalert_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structalert_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structalert_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structalert); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structalert_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structalert_Helper*)helper;
      return (_itransport_structalert_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structalert_Helper(tc);
    };

  private:
    itransport::structalert* _data;
    static const char* _helper_info;
};

_itransport_structalert_Helper::_itransport_structalert_Helper(const itransport::structalert& _val)
  : VISAnyHelper(itransport::_tc_structalert_get()),
    _data(new itransport::structalert(_val)) {}

_itransport_structalert_Helper::_itransport_structalert_Helper(itransport::structalert *_val)
  : VISAnyHelper(itransport::_tc_structalert_get()), _data(_val) {}

_itransport_structalert_Helper::_itransport_structalert_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structalert_get()),
    _data(new itransport::structalert()) {}

_itransport_structalert_Helper::~_itransport_structalert_Helper() { delete _data; }

const char* _itransport_structalert_Helper::_helper_info = "itransport::structalert";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structalert& _val) {
  _a.replace(new _itransport_structalert_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structalert& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structalert_get()))
    return (::CORBA::Boolean)0;
  _itransport_structalert_Helper* helper = _itransport_structalert_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structalert*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structalert = _tc_structalert_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structalert_get() {
  if(itransport::_tc_structalert) return itransport::_tc_structalert;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structalert:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structalert(9);
  m__tc_structalert.length(9);

  m__tc_structalert[0].name = (const char*)"id";
  m__tc_structalert[0].type = CORBA::_tc_string_get();
  m__tc_structalert[1].name = (const char*)"s_date";
  m__tc_structalert[1].type = CORBA::_tc_long_get();
  m__tc_structalert[2].name = (const char*)"s_time";
  m__tc_structalert[2].type = CORBA::_tc_long_get();
  m__tc_structalert[3].name = (const char*)"e_date";
  m__tc_structalert[3].type = CORBA::_tc_long_get();
  m__tc_structalert[4].name = (const char*)"e_time";
  m__tc_structalert[4].type = CORBA::_tc_long_get();
  m__tc_structalert[5].name = (const char*)"equip_id";
  m__tc_structalert[5].type = CORBA::_tc_string_get();
  m__tc_structalert[6].name = (const char*)"link_id";
  m__tc_structalert[6].type = CORBA::_tc_long_get();
  m__tc_structalert[7].name = (const char*)"node_id";
  m__tc_structalert[7].type = CORBA::_tc_long_get();
  m__tc_structalert[8].name = (const char*)"status";
  m__tc_structalert[8].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_structalert(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structalert:1.0", "structalert",
    &m__tc_structalert);

  VISAnyHelperManager::add(&s__tc_structalert, _itransport_structalert_Helper::factory);

  s_init = 0;
  itransport::_tc_structalert = &s__tc_structalert;
  return itransport::_tc_structalert;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structalert::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structalert::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structalert& _s) {
    _strm << _s.id;

    _strm << _s.s_date;

    _strm << _s.s_time;

    _strm << _s.e_date;

    _strm << _s.e_time;

    _strm << _s.equip_id;

    _strm << _s.link_id;

    _strm << _s.node_id;

    _strm << _s.status;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structalert& _s) {
    _strm >> _s.id;

    _strm >> _s.s_date;

    _strm >> _s.s_time;

    _strm >> _s.e_date;

    _strm >> _s.e_time;

    _strm >> _s.equip_id;

    _strm >> _s.link_id;

    _strm >> _s.node_id;

    _strm >> _s.status;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structalert* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structalert*& _obj) {
  _obj = new itransport::structalert();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structalert_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structalert_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structalert;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structalert_var& itransport::structalert_var::operator=(itransport::structalert* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structalert_var& itransport::structalert_var::operator=(const itransport::structalert_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structalert(*_var._ptr) : 
  (itransport::structalert*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::AlertList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::AlertList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structalert* itransport::AlertList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structalert[_nelems];
  }
  return (::itransport::structalert *)NULL;
}

void itransport::AlertList::freebuf(::itransport::structalert *_data) {
  if (_data)
    delete[] _data;
}

itransport::AlertList::AlertList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::AlertList::AlertList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::structalert *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::AlertList::AlertList(const itransport::AlertList& _seq) {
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

itransport::AlertList::~AlertList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::AlertList& itransport::AlertList::operator=(const itransport::AlertList& _seq) {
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

void itransport::AlertList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structalert *temp = allocbuf(_newlen);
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

void itransport::AlertList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    structalert *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structalert *itransport::AlertList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structalert*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structalert* itransport::AlertList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structalert*)(void*)_contents;
}

::itransport::structalert& itransport::AlertList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structalert *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structalert& itransport::AlertList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structalert *_null = 0; return (const ::itransport::structalert&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structalert*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AlertList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AlertList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::AlertList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::AlertList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AlertList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AlertList_ptr& _obj) {
  _obj = new itransport::AlertList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_AlertList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_AlertList_AliasHelper(const itransport::AlertList& _val);
    _itransport_AlertList_AliasHelper(itransport::AlertList *_val);
    _itransport_AlertList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_AlertList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_AlertList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::AlertList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_AlertList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_AlertList_AliasHelper*)helper;
      return (_itransport_AlertList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_AlertList_AliasHelper(tc);
    };

  private:
    itransport::AlertList* _data;
    static const char* _helper_info;
};

_itransport_AlertList_AliasHelper::_itransport_AlertList_AliasHelper(const itransport::AlertList& _val)
  : VISAnyHelper(itransport::_tc_AlertList_get()),
    _data(new itransport::AlertList(_val)) {}

_itransport_AlertList_AliasHelper::_itransport_AlertList_AliasHelper(itransport::AlertList *_val)
  : VISAnyHelper(itransport::_tc_AlertList_get()), _data(_val) {}

_itransport_AlertList_AliasHelper::_itransport_AlertList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_AlertList_get()),
    _data(new itransport::AlertList()) {}

_itransport_AlertList_AliasHelper::~_itransport_AlertList_AliasHelper() { delete _data; }

const char* _itransport_AlertList_AliasHelper::_helper_info = "itransport::AlertList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::AlertList& _val) {
  _a.replace(new _itransport_AlertList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::AlertList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_AlertList_get()))
    return (::CORBA::Boolean)0;
  _itransport_AlertList_AliasHelper* helper = _itransport_AlertList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::AlertList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structalert& itransport::AlertList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::AlertList _tmp;
  return _tmp[_index];
}

const ::itransport::structalert& itransport::AlertList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::AlertList*)_ptr)[_index];
  static const itransport::AlertList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AlertList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AlertList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::AlertList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_AlertList = _tc_AlertList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_AlertList_get() {
  if(itransport::_tc_AlertList) return itransport::_tc_AlertList;

  static VISBoundContentTypeCode m__tc_AlertList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structalert_get());
  VISAnyHelperManager::add(&m__tc_AlertList_elem,
                           _itransport_AlertList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_AlertList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/AlertList:1.0",
   "AlertList", &m__tc_AlertList_elem);
  return &s__tc_AlertList;
}
class  _itransport_structPartialIR_Helper : public VISAnyHelper {
  public:
    _itransport_structPartialIR_Helper(const itransport::structPartialIR& _val);
    _itransport_structPartialIR_Helper(itransport::structPartialIR *_val);
    _itransport_structPartialIR_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structPartialIR_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structPartialIR_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structPartialIR); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structPartialIR_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structPartialIR_Helper*)helper;
      return (_itransport_structPartialIR_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structPartialIR_Helper(tc);
    };

  private:
    itransport::structPartialIR* _data;
    static const char* _helper_info;
};

_itransport_structPartialIR_Helper::_itransport_structPartialIR_Helper(const itransport::structPartialIR& _val)
  : VISAnyHelper(itransport::_tc_structPartialIR_get()),
    _data(new itransport::structPartialIR(_val)) {}

_itransport_structPartialIR_Helper::_itransport_structPartialIR_Helper(itransport::structPartialIR *_val)
  : VISAnyHelper(itransport::_tc_structPartialIR_get()), _data(_val) {}

_itransport_structPartialIR_Helper::_itransport_structPartialIR_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structPartialIR_get()),
    _data(new itransport::structPartialIR()) {}

_itransport_structPartialIR_Helper::~_itransport_structPartialIR_Helper() { delete _data; }

const char* _itransport_structPartialIR_Helper::_helper_info = "itransport::structPartialIR";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structPartialIR& _val) {
  _a.replace(new _itransport_structPartialIR_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structPartialIR& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structPartialIR_get()))
    return (::CORBA::Boolean)0;
  _itransport_structPartialIR_Helper* helper = _itransport_structPartialIR_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structPartialIR*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structPartialIR = _tc_structPartialIR_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structPartialIR_get() {
  if(itransport::_tc_structPartialIR) return itransport::_tc_structPartialIR;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structPartialIR:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structPartialIR(44);
  m__tc_structPartialIR.length(44);

  m__tc_structPartialIR[0].name = (const char*)"id";
  m__tc_structPartialIR[0].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[1].name = (const char*)"zone_id";
  m__tc_structPartialIR[1].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[2].name = (const char*)"type";
  m__tc_structPartialIR[2].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[3].name = (const char*)"sdt_date";
  m__tc_structPartialIR[3].type = CORBA::_tc_longlong_get();
  m__tc_structPartialIR[4].name = (const char*)"edt_date";
  m__tc_structPartialIR[4].type = CORBA::_tc_longlong_get();
  m__tc_structPartialIR[5].name = (const char*)"dir";
  m__tc_structPartialIR[5].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[6].name = (const char*)"road_name";
  m__tc_structPartialIR[6].type = CORBA::_tc_string_get();
  m__tc_structPartialIR[7].name = (const char*)"up_point";
  m__tc_structPartialIR[7].type = CORBA::_tc_float_get();
  m__tc_structPartialIR[8].name = (const char*)"dn_point";
  m__tc_structPartialIR[8].type = CORBA::_tc_float_get();
  m__tc_structPartialIR[9].name = (const char*)"up_link_id";
  m__tc_structPartialIR[9].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[10].name = (const char*)"dn_link_id";
  m__tc_structPartialIR[10].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[11].name = (const char*)"start_x_coor";
  m__tc_structPartialIR[11].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[12].name = (const char*)"start_y_coor";
  m__tc_structPartialIR[12].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[13].name = (const char*)"end_x_coor";
  m__tc_structPartialIR[13].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[14].name = (const char*)"end_y_coor";
  m__tc_structPartialIR[14].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[15].name = (const char*)"up_node_id";
  m__tc_structPartialIR[15].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[16].name = (const char*)"dn_node_id";
  m__tc_structPartialIR[16].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[17].name = (const char*)"up_node_desc";
  m__tc_structPartialIR[17].type = CORBA::_tc_string_get();
  m__tc_structPartialIR[18].name = (const char*)"dn_node_desc";
  m__tc_structPartialIR[18].type = CORBA::_tc_string_get();
  m__tc_structPartialIR[19].name = (const char*)"up_site_id";
  m__tc_structPartialIR[19].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[20].name = (const char*)"dn_site_id";
  m__tc_structPartialIR[20].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[21].name = (const char*)"dist_to_upnode";
  m__tc_structPartialIR[21].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[22].name = (const char*)"loc_type";
  m__tc_structPartialIR[22].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[23].name = (const char*)"loc_code";
  m__tc_structPartialIR[23].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[24].name = (const char*)"loc_detail";
  m__tc_structPartialIR[24].type = CORBA::_tc_string_get();
  m__tc_structPartialIR[25].name = (const char*)"veri_state";
  m__tc_structPartialIR[25].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[26].name = (const char*)"lane_blockage";
  m__tc_structPartialIR[26].type = CORBA::_tc_string_get();
  m__tc_structPartialIR[27].name = (const char*)"source";
  m__tc_structPartialIR[27].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[28].name = (const char*)"cause";
  m__tc_structPartialIR[28].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[29].name = (const char*)"dist_to_link_upnode";
  m__tc_structPartialIR[29].type = CORBA::_tc_float_get();
  m__tc_structPartialIR[30].name = (const char*)"congt_status";
  m__tc_structPartialIR[30].type = CORBA::_tc_boolean_get();
  m__tc_structPartialIR[31].name = (const char*)"congt_sdt_date";
  m__tc_structPartialIR[31].type = CORBA::_tc_longlong_get();
  m__tc_structPartialIR[32].name = (const char*)"congt_end_date";
  m__tc_structPartialIR[32].type = CORBA::_tc_longlong_get();
  m__tc_structPartialIR[33].name = (const char*)"q_end_point";
  m__tc_structPartialIR[33].type = CORBA::_tc_float_get();
  m__tc_structPartialIR[34].name = (const char*)"q_end_x_coor";
  m__tc_structPartialIR[34].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[35].name = (const char*)"q_end_y_coor";
  m__tc_structPartialIR[35].type = CORBA::_tc_double_get();
  m__tc_structPartialIR[36].name = (const char*)"time_of_removal";
  m__tc_structPartialIR[36].type = CORBA::_tc_longlong_get();
  m__tc_structPartialIR[37].name = (const char*)"type_detail";
  m__tc_structPartialIR[37].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[38].name = (const char*)"fatal_no";
  m__tc_structPartialIR[38].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[39].name = (const char*)"serious_no";
  m__tc_structPartialIR[39].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[40].name = (const char*)"slight_no";
  m__tc_structPartialIR[40].type = CORBA::_tc_long_get();
  m__tc_structPartialIR[41].name = (const char*)"visibility";
  m__tc_structPartialIR[41].type = CORBA::_tc_octet_get();
  m__tc_structPartialIR[42].name = (const char*)"req_ip";
  m__tc_structPartialIR[42].type = CORBA::_tc_boolean_get();
  m__tc_structPartialIR[43].name = (const char*)"simulate_flag";
  m__tc_structPartialIR[43].type = CORBA::_tc_boolean_get();

  static VISNamedContainerTypeCode s__tc_structPartialIR(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structPartialIR:1.0", "structPartialIR",
    &m__tc_structPartialIR);

  VISAnyHelperManager::add(&s__tc_structPartialIR, _itransport_structPartialIR_Helper::factory);

  s_init = 0;
  itransport::_tc_structPartialIR = &s__tc_structPartialIR;
  return itransport::_tc_structPartialIR;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structPartialIR::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structPartialIR::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPartialIR& _s) {
    _strm << _s.id;

    _strm << _s.zone_id;

    _strm << _s.type;

    _strm << _s.sdt_date;

    _strm << _s.edt_date;

    _strm << _s.dir;

    _strm << _s.road_name;

    _strm << _s.up_point;

    _strm << _s.dn_point;

    _strm << _s.up_link_id;

    _strm << _s.dn_link_id;

    _strm << _s.start_x_coor;

    _strm << _s.start_y_coor;

    _strm << _s.end_x_coor;

    _strm << _s.end_y_coor;

    _strm << _s.up_node_id;

    _strm << _s.dn_node_id;

    _strm << _s.up_node_desc;

    _strm << _s.dn_node_desc;

    _strm << _s.up_site_id;

    _strm << _s.dn_site_id;

    _strm << _s.dist_to_upnode;

    _strm << _s.loc_type;

    _strm << _s.loc_code;

    _strm << _s.loc_detail;

    _strm << _s.veri_state;

    _strm << _s.lane_blockage;

    _strm << _s.source;

    _strm << _s.cause;

    _strm << _s.dist_to_link_upnode;

    _strm << _s.congt_status;

    _strm << _s.congt_sdt_date;

    _strm << _s.congt_end_date;

    _strm << _s.q_end_point;

    _strm << _s.q_end_x_coor;

    _strm << _s.q_end_y_coor;

    _strm << _s.time_of_removal;

    _strm << _s.type_detail;

    _strm << _s.fatal_no;

    _strm << _s.serious_no;

    _strm << _s.slight_no;

    _strm << _s.visibility;

    _strm << _s.req_ip;

    _strm << _s.simulate_flag;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPartialIR& _s) {
    _strm >> _s.id;

    _strm >> _s.zone_id;

    _strm >> _s.type;

    _strm >> _s.sdt_date;

    _strm >> _s.edt_date;

    _strm >> _s.dir;

    _strm >> _s.road_name;

    _strm >> _s.up_point;

    _strm >> _s.dn_point;

    _strm >> _s.up_link_id;

    _strm >> _s.dn_link_id;

    _strm >> _s.start_x_coor;

    _strm >> _s.start_y_coor;

    _strm >> _s.end_x_coor;

    _strm >> _s.end_y_coor;

    _strm >> _s.up_node_id;

    _strm >> _s.dn_node_id;

    _strm >> _s.up_node_desc;

    _strm >> _s.dn_node_desc;

    _strm >> _s.up_site_id;

    _strm >> _s.dn_site_id;

    _strm >> _s.dist_to_upnode;

    _strm >> _s.loc_type;

    _strm >> _s.loc_code;

    _strm >> _s.loc_detail;

    _strm >> _s.veri_state;

    _strm >> _s.lane_blockage;

    _strm >> _s.source;

    _strm >> _s.cause;

    _strm >> _s.dist_to_link_upnode;

    _strm >> _s.congt_status;

    _strm >> _s.congt_sdt_date;

    _strm >> _s.congt_end_date;

    _strm >> _s.q_end_point;

    _strm >> _s.q_end_x_coor;

    _strm >> _s.q_end_y_coor;

    _strm >> _s.time_of_removal;

    _strm >> _s.type_detail;

    _strm >> _s.fatal_no;

    _strm >> _s.serious_no;

    _strm >> _s.slight_no;

    _strm >> _s.visibility;

    _strm >> _s.req_ip;

    _strm >> _s.simulate_flag;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPartialIR* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPartialIR*& _obj) {
  _obj = new itransport::structPartialIR();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPartialIR_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPartialIR_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structPartialIR;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structPartialIR_var& itransport::structPartialIR_var::operator=(itransport::structPartialIR* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structPartialIR_var& itransport::structPartialIR_var::operator=(const itransport::structPartialIR_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structPartialIR(*_var._ptr) : 
  (itransport::structPartialIR*)NULL;
  return *this;
}
class  _itransport_structIFMIR_Helper : public VISAnyHelper {
  public:
    _itransport_structIFMIR_Helper(const itransport::structIFMIR& _val);
    _itransport_structIFMIR_Helper(itransport::structIFMIR *_val);
    _itransport_structIFMIR_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structIFMIR_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structIFMIR_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structIFMIR); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structIFMIR_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structIFMIR_Helper*)helper;
      return (_itransport_structIFMIR_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structIFMIR_Helper(tc);
    };

  private:
    itransport::structIFMIR* _data;
    static const char* _helper_info;
};

_itransport_structIFMIR_Helper::_itransport_structIFMIR_Helper(const itransport::structIFMIR& _val)
  : VISAnyHelper(itransport::_tc_structIFMIR_get()),
    _data(new itransport::structIFMIR(_val)) {}

_itransport_structIFMIR_Helper::_itransport_structIFMIR_Helper(itransport::structIFMIR *_val)
  : VISAnyHelper(itransport::_tc_structIFMIR_get()), _data(_val) {}

_itransport_structIFMIR_Helper::_itransport_structIFMIR_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structIFMIR_get()),
    _data(new itransport::structIFMIR()) {}

_itransport_structIFMIR_Helper::~_itransport_structIFMIR_Helper() { delete _data; }

const char* _itransport_structIFMIR_Helper::_helper_info = "itransport::structIFMIR";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structIFMIR& _val) {
  _a.replace(new _itransport_structIFMIR_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structIFMIR& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structIFMIR_get()))
    return (::CORBA::Boolean)0;
  _itransport_structIFMIR_Helper* helper = _itransport_structIFMIR_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structIFMIR*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structIFMIR = _tc_structIFMIR_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structIFMIR_get() {
  if(itransport::_tc_structIFMIR) return itransport::_tc_structIFMIR;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structIFMIR:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structIFMIR(24);
  m__tc_structIFMIR.length(24);

  m__tc_structIFMIR[0].name = (const char*)"id";
  m__tc_structIFMIR[0].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[1].name = (const char*)"type";
  m__tc_structIFMIR[1].type = CORBA::_tc_octet_get();
  m__tc_structIFMIR[2].name = (const char*)"sdt_date";
  m__tc_structIFMIR[2].type = CORBA::_tc_longlong_get();
  m__tc_structIFMIR[3].name = (const char*)"edt_date";
  m__tc_structIFMIR[3].type = CORBA::_tc_longlong_get();
  m__tc_structIFMIR[4].name = (const char*)"dir";
  m__tc_structIFMIR[4].type = CORBA::_tc_octet_get();
  m__tc_structIFMIR[5].name = (const char*)"road_name";
  m__tc_structIFMIR[5].type = CORBA::_tc_string_get();
  m__tc_structIFMIR[6].name = (const char*)"up_point";
  m__tc_structIFMIR[6].type = CORBA::_tc_float_get();
  m__tc_structIFMIR[7].name = (const char*)"dn_point";
  m__tc_structIFMIR[7].type = CORBA::_tc_float_get();
  m__tc_structIFMIR[8].name = (const char*)"up_node_id";
  m__tc_structIFMIR[8].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[9].name = (const char*)"dn_node_id";
  m__tc_structIFMIR[9].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[10].name = (const char*)"up_site_id";
  m__tc_structIFMIR[10].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[11].name = (const char*)"dn_site_id";
  m__tc_structIFMIR[11].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[12].name = (const char*)"loc_type";
  m__tc_structIFMIR[12].type = CORBA::_tc_octet_get();
  m__tc_structIFMIR[13].name = (const char*)"loc_code";
  m__tc_structIFMIR[13].type = CORBA::_tc_octet_get();
  m__tc_structIFMIR[14].name = (const char*)"loc_detail";
  m__tc_structIFMIR[14].type = CORBA::_tc_string_get();
  m__tc_structIFMIR[15].name = (const char*)"veri_state";
  m__tc_structIFMIR[15].type = CORBA::_tc_octet_get();
  m__tc_structIFMIR[16].name = (const char*)"lane_blockage";
  m__tc_structIFMIR[16].type = CORBA::_tc_string_get();
  m__tc_structIFMIR[17].name = (const char*)"cause";
  m__tc_structIFMIR[17].type = CORBA::_tc_long_get();
  m__tc_structIFMIR[18].name = (const char*)"congt_status";
  m__tc_structIFMIR[18].type = CORBA::_tc_boolean_get();
  m__tc_structIFMIR[19].name = (const char*)"congt_sdt_date";
  m__tc_structIFMIR[19].type = CORBA::_tc_longlong_get();
  m__tc_structIFMIR[20].name = (const char*)"congt_edt_date";
  m__tc_structIFMIR[20].type = CORBA::_tc_longlong_get();
  m__tc_structIFMIR[21].name = (const char*)"q_end_point";
  m__tc_structIFMIR[21].type = CORBA::_tc_float_get();
  m__tc_structIFMIR[22].name = (const char*)"time_of_removal";
  m__tc_structIFMIR[22].type = CORBA::_tc_longlong_get();
  m__tc_structIFMIR[23].name = (const char*)"type_detail";
  m__tc_structIFMIR[23].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_structIFMIR(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structIFMIR:1.0", "structIFMIR",
    &m__tc_structIFMIR);

  VISAnyHelperManager::add(&s__tc_structIFMIR, _itransport_structIFMIR_Helper::factory);

  s_init = 0;
  itransport::_tc_structIFMIR = &s__tc_structIFMIR;
  return itransport::_tc_structIFMIR;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structIFMIR::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structIFMIR::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIFMIR& _s) {
    _strm << _s.id;

    _strm << _s.type;

    _strm << _s.sdt_date;

    _strm << _s.edt_date;

    _strm << _s.dir;

    _strm << _s.road_name;

    _strm << _s.up_point;

    _strm << _s.dn_point;

    _strm << _s.up_node_id;

    _strm << _s.dn_node_id;

    _strm << _s.up_site_id;

    _strm << _s.dn_site_id;

    _strm << _s.loc_type;

    _strm << _s.loc_code;

    _strm << _s.loc_detail;

    _strm << _s.veri_state;

    _strm << _s.lane_blockage;

    _strm << _s.cause;

    _strm << _s.congt_status;

    _strm << _s.congt_sdt_date;

    _strm << _s.congt_edt_date;

    _strm << _s.q_end_point;

    _strm << _s.time_of_removal;

    _strm << _s.type_detail;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIFMIR& _s) {
    _strm >> _s.id;

    _strm >> _s.type;

    _strm >> _s.sdt_date;

    _strm >> _s.edt_date;

    _strm >> _s.dir;

    _strm >> _s.road_name;

    _strm >> _s.up_point;

    _strm >> _s.dn_point;

    _strm >> _s.up_node_id;

    _strm >> _s.dn_node_id;

    _strm >> _s.up_site_id;

    _strm >> _s.dn_site_id;

    _strm >> _s.loc_type;

    _strm >> _s.loc_code;

    _strm >> _s.loc_detail;

    _strm >> _s.veri_state;

    _strm >> _s.lane_blockage;

    _strm >> _s.cause;

    _strm >> _s.congt_status;

    _strm >> _s.congt_sdt_date;

    _strm >> _s.congt_edt_date;

    _strm >> _s.q_end_point;

    _strm >> _s.time_of_removal;

    _strm >> _s.type_detail;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIFMIR* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIFMIR*& _obj) {
  _obj = new itransport::structIFMIR();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIFMIR_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIFMIR_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structIFMIR;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structIFMIR_var& itransport::structIFMIR_var::operator=(itransport::structIFMIR* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structIFMIR_var& itransport::structIFMIR_var::operator=(const itransport::structIFMIR_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structIFMIR(*_var._ptr) : 
  (itransport::structIFMIR*)NULL;
  return *this;
}
class  _itransport_structSIMIR_Helper : public VISAnyHelper {
  public:
    _itransport_structSIMIR_Helper(const itransport::structSIMIR& _val);
    _itransport_structSIMIR_Helper(itransport::structSIMIR *_val);
    _itransport_structSIMIR_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structSIMIR_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structSIMIR_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structSIMIR); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structSIMIR_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structSIMIR_Helper*)helper;
      return (_itransport_structSIMIR_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structSIMIR_Helper(tc);
    };

  private:
    itransport::structSIMIR* _data;
    static const char* _helper_info;
};

_itransport_structSIMIR_Helper::_itransport_structSIMIR_Helper(const itransport::structSIMIR& _val)
  : VISAnyHelper(itransport::_tc_structSIMIR_get()),
    _data(new itransport::structSIMIR(_val)) {}

_itransport_structSIMIR_Helper::_itransport_structSIMIR_Helper(itransport::structSIMIR *_val)
  : VISAnyHelper(itransport::_tc_structSIMIR_get()), _data(_val) {}

_itransport_structSIMIR_Helper::_itransport_structSIMIR_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structSIMIR_get()),
    _data(new itransport::structSIMIR()) {}

_itransport_structSIMIR_Helper::~_itransport_structSIMIR_Helper() { delete _data; }

const char* _itransport_structSIMIR_Helper::_helper_info = "itransport::structSIMIR";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structSIMIR& _val) {
  _a.replace(new _itransport_structSIMIR_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structSIMIR& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structSIMIR_get()))
    return (::CORBA::Boolean)0;
  _itransport_structSIMIR_Helper* helper = _itransport_structSIMIR_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structSIMIR*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structSIMIR = _tc_structSIMIR_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structSIMIR_get() {
  if(itransport::_tc_structSIMIR) return itransport::_tc_structSIMIR;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structSIMIR:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structSIMIR(26);
  m__tc_structSIMIR.length(26);

  m__tc_structSIMIR[0].name = (const char*)"id";
  m__tc_structSIMIR[0].type = CORBA::_tc_long_get();
  m__tc_structSIMIR[1].name = (const char*)"type";
  m__tc_structSIMIR[1].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[2].name = (const char*)"sdt_date";
  m__tc_structSIMIR[2].type = CORBA::_tc_longlong_get();
  m__tc_structSIMIR[3].name = (const char*)"edt_date";
  m__tc_structSIMIR[3].type = CORBA::_tc_longlong_get();
  m__tc_structSIMIR[4].name = (const char*)"up_point";
  m__tc_structSIMIR[4].type = CORBA::_tc_float_get();
  m__tc_structSIMIR[5].name = (const char*)"dn_point";
  m__tc_structSIMIR[5].type = CORBA::_tc_float_get();
  m__tc_structSIMIR[6].name = (const char*)"up_link_id";
  m__tc_structSIMIR[6].type = CORBA::_tc_long_get();
  m__tc_structSIMIR[7].name = (const char*)"dn_link_id";
  m__tc_structSIMIR[7].type = CORBA::_tc_long_get();
  m__tc_structSIMIR[8].name = (const char*)"up_node_id";
  m__tc_structSIMIR[8].type = CORBA::_tc_long_get();
  m__tc_structSIMIR[9].name = (const char*)"dn_node_id";
  m__tc_structSIMIR[9].type = CORBA::_tc_long_get();
  m__tc_structSIMIR[10].name = (const char*)"loc_type";
  m__tc_structSIMIR[10].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[11].name = (const char*)"loc_code";
  m__tc_structSIMIR[11].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[12].name = (const char*)"road_name";
  m__tc_structSIMIR[12].type = CORBA::_tc_string_get();
  m__tc_structSIMIR[13].name = (const char*)"veri_state";
  m__tc_structSIMIR[13].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[14].name = (const char*)"lane_blockage";
  m__tc_structSIMIR[14].type = CORBA::_tc_string_get();
  m__tc_structSIMIR[15].name = (const char*)"dist_to_link_upnode";
  m__tc_structSIMIR[15].type = CORBA::_tc_float_get();
  m__tc_structSIMIR[16].name = (const char*)"congt_status";
  m__tc_structSIMIR[16].type = CORBA::_tc_boolean_get();
  m__tc_structSIMIR[17].name = (const char*)"congt_sdt_date";
  m__tc_structSIMIR[17].type = CORBA::_tc_longlong_get();
  m__tc_structSIMIR[18].name = (const char*)"congt_edt_date";
  m__tc_structSIMIR[18].type = CORBA::_tc_longlong_get();
  m__tc_structSIMIR[19].name = (const char*)"q_end_point";
  m__tc_structSIMIR[19].type = CORBA::_tc_float_get();
  m__tc_structSIMIR[20].name = (const char*)"time_of_removal";
  m__tc_structSIMIR[20].type = CORBA::_tc_longlong_get();
  m__tc_structSIMIR[21].name = (const char*)"type_detail";
  m__tc_structSIMIR[21].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[22].name = (const char*)"visibility";
  m__tc_structSIMIR[22].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[23].name = (const char*)"dir";
  m__tc_structSIMIR[23].type = CORBA::_tc_octet_get();
  m__tc_structSIMIR[24].name = (const char*)"loc_detail";
  m__tc_structSIMIR[24].type = CORBA::_tc_string_get();
  m__tc_structSIMIR[25].name = (const char*)"cause";
  m__tc_structSIMIR[25].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structSIMIR(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structSIMIR:1.0", "structSIMIR",
    &m__tc_structSIMIR);

  VISAnyHelperManager::add(&s__tc_structSIMIR, _itransport_structSIMIR_Helper::factory);

  s_init = 0;
  itransport::_tc_structSIMIR = &s__tc_structSIMIR;
  return itransport::_tc_structSIMIR;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structSIMIR::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structSIMIR::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structSIMIR& _s) {
    _strm << _s.id;

    _strm << _s.type;

    _strm << _s.sdt_date;

    _strm << _s.edt_date;

    _strm << _s.up_point;

    _strm << _s.dn_point;

    _strm << _s.up_link_id;

    _strm << _s.dn_link_id;

    _strm << _s.up_node_id;

    _strm << _s.dn_node_id;

    _strm << _s.loc_type;

    _strm << _s.loc_code;

    _strm << _s.road_name;

    _strm << _s.veri_state;

    _strm << _s.lane_blockage;

    _strm << _s.dist_to_link_upnode;

    _strm << _s.congt_status;

    _strm << _s.congt_sdt_date;

    _strm << _s.congt_edt_date;

    _strm << _s.q_end_point;

    _strm << _s.time_of_removal;

    _strm << _s.type_detail;

    _strm << _s.visibility;

    _strm << _s.dir;

    _strm << _s.loc_detail;

    _strm << _s.cause;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structSIMIR& _s) {
    _strm >> _s.id;

    _strm >> _s.type;

    _strm >> _s.sdt_date;

    _strm >> _s.edt_date;

    _strm >> _s.up_point;

    _strm >> _s.dn_point;

    _strm >> _s.up_link_id;

    _strm >> _s.dn_link_id;

    _strm >> _s.up_node_id;

    _strm >> _s.dn_node_id;

    _strm >> _s.loc_type;

    _strm >> _s.loc_code;

    _strm >> _s.road_name;

    _strm >> _s.veri_state;

    _strm >> _s.lane_blockage;

    _strm >> _s.dist_to_link_upnode;

    _strm >> _s.congt_status;

    _strm >> _s.congt_sdt_date;

    _strm >> _s.congt_edt_date;

    _strm >> _s.q_end_point;

    _strm >> _s.time_of_removal;

    _strm >> _s.type_detail;

    _strm >> _s.visibility;

    _strm >> _s.dir;

    _strm >> _s.loc_detail;

    _strm >> _s.cause;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structSIMIR* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structSIMIR*& _obj) {
  _obj = new itransport::structSIMIR();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structSIMIR_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structSIMIR_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structSIMIR;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structSIMIR_var& itransport::structSIMIR_var::operator=(itransport::structSIMIR* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structSIMIR_var& itransport::structSIMIR_var::operator=(const itransport::structSIMIR_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structSIMIR(*_var._ptr) : 
  (itransport::structSIMIR*)NULL;
  return *this;
}
class  _itransport_structDisseIncident_Helper : public VISAnyHelper {
  public:
    _itransport_structDisseIncident_Helper(const itransport::structDisseIncident& _val);
    _itransport_structDisseIncident_Helper(itransport::structDisseIncident *_val);
    _itransport_structDisseIncident_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structDisseIncident_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structDisseIncident_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structDisseIncident); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structDisseIncident_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structDisseIncident_Helper*)helper;
      return (_itransport_structDisseIncident_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structDisseIncident_Helper(tc);
    };

  private:
    itransport::structDisseIncident* _data;
    static const char* _helper_info;
};

_itransport_structDisseIncident_Helper::_itransport_structDisseIncident_Helper(const itransport::structDisseIncident& _val)
  : VISAnyHelper(itransport::_tc_structDisseIncident_get()),
    _data(new itransport::structDisseIncident(_val)) {}

_itransport_structDisseIncident_Helper::_itransport_structDisseIncident_Helper(itransport::structDisseIncident *_val)
  : VISAnyHelper(itransport::_tc_structDisseIncident_get()), _data(_val) {}

_itransport_structDisseIncident_Helper::_itransport_structDisseIncident_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structDisseIncident_get()),
    _data(new itransport::structDisseIncident()) {}

_itransport_structDisseIncident_Helper::~_itransport_structDisseIncident_Helper() { delete _data; }

const char* _itransport_structDisseIncident_Helper::_helper_info = "itransport::structDisseIncident";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structDisseIncident& _val) {
  _a.replace(new _itransport_structDisseIncident_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structDisseIncident& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structDisseIncident_get()))
    return (::CORBA::Boolean)0;
  _itransport_structDisseIncident_Helper* helper = _itransport_structDisseIncident_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structDisseIncident*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structDisseIncident = _tc_structDisseIncident_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structDisseIncident_get() {
  if(itransport::_tc_structDisseIncident) return itransport::_tc_structDisseIncident;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structDisseIncident:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structDisseIncident(36);
  m__tc_structDisseIncident.length(36);

  m__tc_structDisseIncident[0].name = (const char*)"id";
  m__tc_structDisseIncident[0].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[1].name = (const char*)"zone_id";
  m__tc_structDisseIncident[1].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[2].name = (const char*)"type";
  m__tc_structDisseIncident[2].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[3].name = (const char*)"sdt_date";
  m__tc_structDisseIncident[3].type = CORBA::_tc_longlong_get();
  m__tc_structDisseIncident[4].name = (const char*)"edt_date";
  m__tc_structDisseIncident[4].type = CORBA::_tc_longlong_get();
  m__tc_structDisseIncident[5].name = (const char*)"dir";
  m__tc_structDisseIncident[5].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[6].name = (const char*)"road_name";
  m__tc_structDisseIncident[6].type = CORBA::_tc_string_get();
  m__tc_structDisseIncident[7].name = (const char*)"up_point";
  m__tc_structDisseIncident[7].type = CORBA::_tc_float_get();
  m__tc_structDisseIncident[8].name = (const char*)"dn_point";
  m__tc_structDisseIncident[8].type = CORBA::_tc_float_get();
  m__tc_structDisseIncident[9].name = (const char*)"up_link_id";
  m__tc_structDisseIncident[9].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[10].name = (const char*)"dn_link_id";
  m__tc_structDisseIncident[10].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[11].name = (const char*)"start_x_coor";
  m__tc_structDisseIncident[11].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[12].name = (const char*)"start_y_coor";
  m__tc_structDisseIncident[12].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[13].name = (const char*)"end_x_coor";
  m__tc_structDisseIncident[13].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[14].name = (const char*)"end_y_coor";
  m__tc_structDisseIncident[14].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[15].name = (const char*)"up_node_id";
  m__tc_structDisseIncident[15].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[16].name = (const char*)"dn_node_id";
  m__tc_structDisseIncident[16].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[17].name = (const char*)"up_node_desc";
  m__tc_structDisseIncident[17].type = CORBA::_tc_string_get();
  m__tc_structDisseIncident[18].name = (const char*)"dn_node_desc";
  m__tc_structDisseIncident[18].type = CORBA::_tc_string_get();
  m__tc_structDisseIncident[19].name = (const char*)"dist_to_upnode";
  m__tc_structDisseIncident[19].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[20].name = (const char*)"loc_type";
  m__tc_structDisseIncident[20].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[21].name = (const char*)"loc_code";
  m__tc_structDisseIncident[21].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[22].name = (const char*)"loc_detail";
  m__tc_structDisseIncident[22].type = CORBA::_tc_string_get();
  m__tc_structDisseIncident[23].name = (const char*)"lane_blockage";
  m__tc_structDisseIncident[23].type = CORBA::_tc_string_get();
  m__tc_structDisseIncident[24].name = (const char*)"source";
  m__tc_structDisseIncident[24].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[25].name = (const char*)"congt_status";
  m__tc_structDisseIncident[25].type = CORBA::_tc_boolean_get();
  m__tc_structDisseIncident[26].name = (const char*)"congt_sdt_date";
  m__tc_structDisseIncident[26].type = CORBA::_tc_longlong_get();
  m__tc_structDisseIncident[27].name = (const char*)"congt_edt_date";
  m__tc_structDisseIncident[27].type = CORBA::_tc_longlong_get();
  m__tc_structDisseIncident[28].name = (const char*)"q_end_point";
  m__tc_structDisseIncident[28].type = CORBA::_tc_float_get();
  m__tc_structDisseIncident[29].name = (const char*)"q_end_x_coor";
  m__tc_structDisseIncident[29].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[30].name = (const char*)"q_end_y_coor";
  m__tc_structDisseIncident[30].type = CORBA::_tc_double_get();
  m__tc_structDisseIncident[31].name = (const char*)"time_of_removal";
  m__tc_structDisseIncident[31].type = CORBA::_tc_longlong_get();
  m__tc_structDisseIncident[32].name = (const char*)"type_detail";
  m__tc_structDisseIncident[32].type = CORBA::_tc_octet_get();
  m__tc_structDisseIncident[33].name = (const char*)"fatal_no";
  m__tc_structDisseIncident[33].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[34].name = (const char*)"serious_no";
  m__tc_structDisseIncident[34].type = CORBA::_tc_long_get();
  m__tc_structDisseIncident[35].name = (const char*)"slight_no";
  m__tc_structDisseIncident[35].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structDisseIncident(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structDisseIncident:1.0", "structDisseIncident",
    &m__tc_structDisseIncident);

  VISAnyHelperManager::add(&s__tc_structDisseIncident, _itransport_structDisseIncident_Helper::factory);

  s_init = 0;
  itransport::_tc_structDisseIncident = &s__tc_structDisseIncident;
  return itransport::_tc_structDisseIncident;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structDisseIncident::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structDisseIncident::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structDisseIncident& _s) {
    _strm << _s.id;

    _strm << _s.zone_id;

    _strm << _s.type;

    _strm << _s.sdt_date;

    _strm << _s.edt_date;

    _strm << _s.dir;

    _strm << _s.road_name;

    _strm << _s.up_point;

    _strm << _s.dn_point;

    _strm << _s.up_link_id;

    _strm << _s.dn_link_id;

    _strm << _s.start_x_coor;

    _strm << _s.start_y_coor;

    _strm << _s.end_x_coor;

    _strm << _s.end_y_coor;

    _strm << _s.up_node_id;

    _strm << _s.dn_node_id;

    _strm << _s.up_node_desc;

    _strm << _s.dn_node_desc;

    _strm << _s.dist_to_upnode;

    _strm << _s.loc_type;

    _strm << _s.loc_code;

    _strm << _s.loc_detail;

    _strm << _s.lane_blockage;

    _strm << _s.source;

    _strm << _s.congt_status;

    _strm << _s.congt_sdt_date;

    _strm << _s.congt_edt_date;

    _strm << _s.q_end_point;

    _strm << _s.q_end_x_coor;

    _strm << _s.q_end_y_coor;

    _strm << _s.time_of_removal;

    _strm << _s.type_detail;

    _strm << _s.fatal_no;

    _strm << _s.serious_no;

    _strm << _s.slight_no;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structDisseIncident& _s) {
    _strm >> _s.id;

    _strm >> _s.zone_id;

    _strm >> _s.type;

    _strm >> _s.sdt_date;

    _strm >> _s.edt_date;

    _strm >> _s.dir;

    _strm >> _s.road_name;

    _strm >> _s.up_point;

    _strm >> _s.dn_point;

    _strm >> _s.up_link_id;

    _strm >> _s.dn_link_id;

    _strm >> _s.start_x_coor;

    _strm >> _s.start_y_coor;

    _strm >> _s.end_x_coor;

    _strm >> _s.end_y_coor;

    _strm >> _s.up_node_id;

    _strm >> _s.dn_node_id;

    _strm >> _s.up_node_desc;

    _strm >> _s.dn_node_desc;

    _strm >> _s.dist_to_upnode;

    _strm >> _s.loc_type;

    _strm >> _s.loc_code;

    _strm >> _s.loc_detail;

    _strm >> _s.lane_blockage;

    _strm >> _s.source;

    _strm >> _s.congt_status;

    _strm >> _s.congt_sdt_date;

    _strm >> _s.congt_edt_date;

    _strm >> _s.q_end_point;

    _strm >> _s.q_end_x_coor;

    _strm >> _s.q_end_y_coor;

    _strm >> _s.time_of_removal;

    _strm >> _s.type_detail;

    _strm >> _s.fatal_no;

    _strm >> _s.serious_no;

    _strm >> _s.slight_no;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structDisseIncident* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structDisseIncident*& _obj) {
  _obj = new itransport::structDisseIncident();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structDisseIncident_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structDisseIncident_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structDisseIncident;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structDisseIncident_var& itransport::structDisseIncident_var::operator=(itransport::structDisseIncident* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structDisseIncident_var& itransport::structDisseIncident_var::operator=(const itransport::structDisseIncident_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structDisseIncident(*_var._ptr) : 
  (itransport::structDisseIncident*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::DisseIncidentList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::DisseIncidentList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structDisseIncident* itransport::DisseIncidentList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structDisseIncident[_nelems];
  }
  return (::itransport::structDisseIncident *)NULL;
}

void itransport::DisseIncidentList::freebuf(::itransport::structDisseIncident *_data) {
  if (_data)
    delete[] _data;
}

itransport::DisseIncidentList::DisseIncidentList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::DisseIncidentList::DisseIncidentList(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::structDisseIncident *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::DisseIncidentList::DisseIncidentList(const itransport::DisseIncidentList& _seq) {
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

itransport::DisseIncidentList::~DisseIncidentList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::DisseIncidentList& itransport::DisseIncidentList::operator=(const itransport::DisseIncidentList& _seq) {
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

void itransport::DisseIncidentList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structDisseIncident *temp = allocbuf(_newlen);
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

void itransport::DisseIncidentList::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            structDisseIncident *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structDisseIncident *itransport::DisseIncidentList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structDisseIncident*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structDisseIncident* itransport::DisseIncidentList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structDisseIncident*)(void*)_contents;
}

::itransport::structDisseIncident& itransport::DisseIncidentList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structDisseIncident *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structDisseIncident& itransport::DisseIncidentList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structDisseIncident *_null = 0; return (const ::itransport::structDisseIncident&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structDisseIncident*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DisseIncidentList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DisseIncidentList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::DisseIncidentList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::DisseIncidentList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DisseIncidentList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DisseIncidentList_ptr& _obj) {
  _obj = new itransport::DisseIncidentList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_DisseIncidentList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_DisseIncidentList_AliasHelper(const itransport::DisseIncidentList& _val);
    _itransport_DisseIncidentList_AliasHelper(itransport::DisseIncidentList *_val);
    _itransport_DisseIncidentList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_DisseIncidentList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_DisseIncidentList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::DisseIncidentList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_DisseIncidentList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_DisseIncidentList_AliasHelper*)helper;
      return (_itransport_DisseIncidentList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_DisseIncidentList_AliasHelper(tc);
    };

  private:
    itransport::DisseIncidentList* _data;
    static const char* _helper_info;
};

_itransport_DisseIncidentList_AliasHelper::_itransport_DisseIncidentList_AliasHelper(const itransport::DisseIncidentList& _val)
  : VISAnyHelper(itransport::_tc_DisseIncidentList_get()),
    _data(new itransport::DisseIncidentList(_val)) {}

_itransport_DisseIncidentList_AliasHelper::_itransport_DisseIncidentList_AliasHelper(itransport::DisseIncidentList *_val)
  : VISAnyHelper(itransport::_tc_DisseIncidentList_get()), _data(_val) {}

_itransport_DisseIncidentList_AliasHelper::_itransport_DisseIncidentList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_DisseIncidentList_get()),
    _data(new itransport::DisseIncidentList()) {}

_itransport_DisseIncidentList_AliasHelper::~_itransport_DisseIncidentList_AliasHelper() { delete _data; }

const char* _itransport_DisseIncidentList_AliasHelper::_helper_info = "itransport::DisseIncidentList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::DisseIncidentList& _val) {
  _a.replace(new _itransport_DisseIncidentList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::DisseIncidentList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_DisseIncidentList_get()))
    return (::CORBA::Boolean)0;
  _itransport_DisseIncidentList_AliasHelper* helper = _itransport_DisseIncidentList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::DisseIncidentList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structDisseIncident& itransport::DisseIncidentList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::DisseIncidentList _tmp;
  return _tmp[_index];
}

const ::itransport::structDisseIncident& itransport::DisseIncidentList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::DisseIncidentList*)_ptr)[_index];
  static const itransport::DisseIncidentList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DisseIncidentList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DisseIncidentList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::DisseIncidentList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_DisseIncidentList = _tc_DisseIncidentList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_DisseIncidentList_get() {
  if(itransport::_tc_DisseIncidentList) return itransport::_tc_DisseIncidentList;

  static VISBoundContentTypeCode m__tc_DisseIncidentList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structDisseIncident_get());
  VISAnyHelperManager::add(&m__tc_DisseIncidentList_elem,
                           _itransport_DisseIncidentList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_DisseIncidentList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/DisseIncidentList:1.0", "DisseIncidentList",
   &m__tc_DisseIncidentList_elem);
  return &s__tc_DisseIncidentList;
}
class  _itransport_structGlideAlarm_Helper : public VISAnyHelper {
  public:
    _itransport_structGlideAlarm_Helper(const itransport::structGlideAlarm& _val);
    _itransport_structGlideAlarm_Helper(itransport::structGlideAlarm *_val);
    _itransport_structGlideAlarm_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structGlideAlarm_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structGlideAlarm_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structGlideAlarm); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structGlideAlarm_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structGlideAlarm_Helper*)helper;
      return (_itransport_structGlideAlarm_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structGlideAlarm_Helper(tc);
    };

  private:
    itransport::structGlideAlarm* _data;
    static const char* _helper_info;
};

_itransport_structGlideAlarm_Helper::_itransport_structGlideAlarm_Helper(const itransport::structGlideAlarm& _val)
  : VISAnyHelper(itransport::_tc_structGlideAlarm_get()),
    _data(new itransport::structGlideAlarm(_val)) {}

_itransport_structGlideAlarm_Helper::_itransport_structGlideAlarm_Helper(itransport::structGlideAlarm *_val)
  : VISAnyHelper(itransport::_tc_structGlideAlarm_get()), _data(_val) {}

_itransport_structGlideAlarm_Helper::_itransport_structGlideAlarm_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structGlideAlarm_get()),
    _data(new itransport::structGlideAlarm()) {}

_itransport_structGlideAlarm_Helper::~_itransport_structGlideAlarm_Helper() { delete _data; }

const char* _itransport_structGlideAlarm_Helper::_helper_info = "itransport::structGlideAlarm";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structGlideAlarm& _val) {
  _a.replace(new _itransport_structGlideAlarm_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structGlideAlarm& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structGlideAlarm_get()))
    return (::CORBA::Boolean)0;
  _itransport_structGlideAlarm_Helper* helper = _itransport_structGlideAlarm_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structGlideAlarm*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structGlideAlarm = _tc_structGlideAlarm_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structGlideAlarm_get() {
  if(itransport::_tc_structGlideAlarm) return itransport::_tc_structGlideAlarm;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structGlideAlarm:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structGlideAlarm(5);
  m__tc_structGlideAlarm.length(5);

  m__tc_structGlideAlarm[0].name = (const char*)"alarm_id";
  m__tc_structGlideAlarm[0].type = CORBA::_tc_string_get();
  m__tc_structGlideAlarm[1].name = (const char*)"node_id";
  m__tc_structGlideAlarm[1].type = CORBA::_tc_long_get();
  m__tc_structGlideAlarm[2].name = (const char*)"start_date";
  m__tc_structGlideAlarm[2].type = CORBA::_tc_longlong_get();
  m__tc_structGlideAlarm[3].name = (const char*)"end_date";
  m__tc_structGlideAlarm[3].type = CORBA::_tc_longlong_get();
  m__tc_structGlideAlarm[4].name = (const char*)"status";
  m__tc_structGlideAlarm[4].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structGlideAlarm(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structGlideAlarm:1.0", "structGlideAlarm",
    &m__tc_structGlideAlarm);

  VISAnyHelperManager::add(&s__tc_structGlideAlarm, _itransport_structGlideAlarm_Helper::factory);

  s_init = 0;
  itransport::_tc_structGlideAlarm = &s__tc_structGlideAlarm;
  return itransport::_tc_structGlideAlarm;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structGlideAlarm::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structGlideAlarm::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structGlideAlarm& _s) {
    _strm << _s.alarm_id;

    _strm << _s.node_id;

    _strm << _s.start_date;

    _strm << _s.end_date;

    _strm << _s.status;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structGlideAlarm& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.node_id;

    _strm >> _s.start_date;

    _strm >> _s.end_date;

    _strm >> _s.status;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structGlideAlarm* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structGlideAlarm*& _obj) {
  _obj = new itransport::structGlideAlarm();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structGlideAlarm_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structGlideAlarm_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structGlideAlarm;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structGlideAlarm_var& itransport::structGlideAlarm_var::operator=(itransport::structGlideAlarm* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structGlideAlarm_var& itransport::structGlideAlarm_var::operator=(const itransport::structGlideAlarm_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structGlideAlarm(*_var._ptr) : 
  (itransport::structGlideAlarm*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::GlideAlarmList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::GlideAlarmList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structGlideAlarm* itransport::GlideAlarmList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structGlideAlarm[_nelems];
  }
  return (::itransport::structGlideAlarm *)NULL;
}

void itransport::GlideAlarmList::freebuf(::itransport::structGlideAlarm *_data) {
  if (_data)
    delete[] _data;
}

itransport::GlideAlarmList::GlideAlarmList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::GlideAlarmList::GlideAlarmList(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::structGlideAlarm *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::GlideAlarmList::GlideAlarmList(const itransport::GlideAlarmList& _seq) {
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

itransport::GlideAlarmList::~GlideAlarmList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::GlideAlarmList& itransport::GlideAlarmList::operator=(const itransport::GlideAlarmList& _seq) {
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

void itransport::GlideAlarmList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structGlideAlarm *temp = allocbuf(_newlen);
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

void itransport::GlideAlarmList::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         structGlideAlarm *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structGlideAlarm *itransport::GlideAlarmList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structGlideAlarm*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structGlideAlarm* itransport::GlideAlarmList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structGlideAlarm*)(void*)_contents;
}

::itransport::structGlideAlarm& itransport::GlideAlarmList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structGlideAlarm *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structGlideAlarm& itransport::GlideAlarmList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structGlideAlarm *_null = 0; return (const ::itransport::structGlideAlarm&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structGlideAlarm*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GlideAlarmList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GlideAlarmList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::GlideAlarmList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::GlideAlarmList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GlideAlarmList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GlideAlarmList_ptr& _obj) {
  _obj = new itransport::GlideAlarmList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_GlideAlarmList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_GlideAlarmList_AliasHelper(const itransport::GlideAlarmList& _val);
    _itransport_GlideAlarmList_AliasHelper(itransport::GlideAlarmList *_val);
    _itransport_GlideAlarmList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_GlideAlarmList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_GlideAlarmList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::GlideAlarmList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_GlideAlarmList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_GlideAlarmList_AliasHelper*)helper;
      return (_itransport_GlideAlarmList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_GlideAlarmList_AliasHelper(tc);
    };

  private:
    itransport::GlideAlarmList* _data;
    static const char* _helper_info;
};

_itransport_GlideAlarmList_AliasHelper::_itransport_GlideAlarmList_AliasHelper(const itransport::GlideAlarmList& _val)
  : VISAnyHelper(itransport::_tc_GlideAlarmList_get()),
    _data(new itransport::GlideAlarmList(_val)) {}

_itransport_GlideAlarmList_AliasHelper::_itransport_GlideAlarmList_AliasHelper(itransport::GlideAlarmList *_val)
  : VISAnyHelper(itransport::_tc_GlideAlarmList_get()), _data(_val) {}

_itransport_GlideAlarmList_AliasHelper::_itransport_GlideAlarmList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_GlideAlarmList_get()),
    _data(new itransport::GlideAlarmList()) {}

_itransport_GlideAlarmList_AliasHelper::~_itransport_GlideAlarmList_AliasHelper() { delete _data; }

const char* _itransport_GlideAlarmList_AliasHelper::_helper_info = "itransport::GlideAlarmList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::GlideAlarmList& _val) {
  _a.replace(new _itransport_GlideAlarmList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::GlideAlarmList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_GlideAlarmList_get()))
    return (::CORBA::Boolean)0;
  _itransport_GlideAlarmList_AliasHelper* helper = _itransport_GlideAlarmList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::GlideAlarmList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structGlideAlarm& itransport::GlideAlarmList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::GlideAlarmList _tmp;
  return _tmp[_index];
}

const ::itransport::structGlideAlarm& itransport::GlideAlarmList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::GlideAlarmList*)_ptr)[_index];
  static const itransport::GlideAlarmList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GlideAlarmList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GlideAlarmList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::GlideAlarmList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_GlideAlarmList = _tc_GlideAlarmList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_GlideAlarmList_get() {
  if(itransport::_tc_GlideAlarmList) return itransport::_tc_GlideAlarmList;

  static VISBoundContentTypeCode m__tc_GlideAlarmList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structGlideAlarm_get());
  VISAnyHelperManager::add(&m__tc_GlideAlarmList_elem,
                           _itransport_GlideAlarmList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_GlideAlarmList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/GlideAlarmList:1.0", "GlideAlarmList",
   &m__tc_GlideAlarmList_elem);
  return &s__tc_GlideAlarmList;
}
class  _itransport_structPoint_Helper : public VISAnyHelper {
  public:
    _itransport_structPoint_Helper(const itransport::structPoint& _val);
    _itransport_structPoint_Helper(itransport::structPoint *_val);
    _itransport_structPoint_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structPoint_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structPoint_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structPoint); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structPoint_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structPoint_Helper*)helper;
      return (_itransport_structPoint_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structPoint_Helper(tc);
    };

  private:
    itransport::structPoint* _data;
    static const char* _helper_info;
};

_itransport_structPoint_Helper::_itransport_structPoint_Helper(const itransport::structPoint& _val)
  : VISAnyHelper(itransport::_tc_structPoint_get()),
    _data(new itransport::structPoint(_val)) {}

_itransport_structPoint_Helper::_itransport_structPoint_Helper(itransport::structPoint *_val)
  : VISAnyHelper(itransport::_tc_structPoint_get()), _data(_val) {}

_itransport_structPoint_Helper::_itransport_structPoint_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structPoint_get()),
    _data(new itransport::structPoint()) {}

_itransport_structPoint_Helper::~_itransport_structPoint_Helper() { delete _data; }

const char* _itransport_structPoint_Helper::_helper_info = "itransport::structPoint";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structPoint& _val) {
  _a.replace(new _itransport_structPoint_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structPoint& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structPoint_get()))
    return (::CORBA::Boolean)0;
  _itransport_structPoint_Helper* helper = _itransport_structPoint_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structPoint*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structPoint = _tc_structPoint_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structPoint_get() {
  if(itransport::_tc_structPoint) return itransport::_tc_structPoint;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structPoint:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structPoint(2);
  m__tc_structPoint.length(2);

  m__tc_structPoint[0].name = (const char*)"x_coor";
  m__tc_structPoint[0].type = CORBA::_tc_double_get();
  m__tc_structPoint[1].name = (const char*)"y_corr";
  m__tc_structPoint[1].type = CORBA::_tc_double_get();

  static VISNamedContainerTypeCode s__tc_structPoint(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structPoint:1.0", "structPoint",
    &m__tc_structPoint);

  VISAnyHelperManager::add(&s__tc_structPoint, _itransport_structPoint_Helper::factory);

  s_init = 0;
  itransport::_tc_structPoint = &s__tc_structPoint;
  return itransport::_tc_structPoint;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structPoint::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structPoint::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPoint& _s) {
    _strm << _s.x_coor;

    _strm << _s.y_corr;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPoint& _s) {
    _strm >> _s.x_coor;

    _strm >> _s.y_corr;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPoint* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPoint*& _obj) {
  _obj = new itransport::structPoint();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structPoint_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structPoint_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structPoint;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structPoint_var& itransport::structPoint_var::operator=(itransport::structPoint* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structPoint_var& itransport::structPoint_var::operator=(const itransport::structPoint_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structPoint(*_var._ptr) : 
  (itransport::structPoint*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::PointList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::PointList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structPoint* itransport::PointList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structPoint[_nelems];
  }
  return (::itransport::structPoint *)NULL;
}

void itransport::PointList::freebuf(::itransport::structPoint *_data) {
  if (_data)
    delete[] _data;
}

itransport::PointList::PointList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::PointList::PointList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::structPoint *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::PointList::PointList(const itransport::PointList& _seq) {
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

itransport::PointList::~PointList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::PointList& itransport::PointList::operator=(const itransport::PointList& _seq) {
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

void itransport::PointList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structPoint *temp = allocbuf(_newlen);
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

void itransport::PointList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    structPoint *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structPoint *itransport::PointList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structPoint*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structPoint* itransport::PointList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structPoint*)(void*)_contents;
}

::itransport::structPoint& itransport::PointList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structPoint *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structPoint& itransport::PointList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structPoint *_null = 0; return (const ::itransport::structPoint&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structPoint*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PointList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PointList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::PointList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::PointList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PointList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PointList_ptr& _obj) {
  _obj = new itransport::PointList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_PointList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_PointList_AliasHelper(const itransport::PointList& _val);
    _itransport_PointList_AliasHelper(itransport::PointList *_val);
    _itransport_PointList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_PointList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_PointList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::PointList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_PointList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_PointList_AliasHelper*)helper;
      return (_itransport_PointList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_PointList_AliasHelper(tc);
    };

  private:
    itransport::PointList* _data;
    static const char* _helper_info;
};

_itransport_PointList_AliasHelper::_itransport_PointList_AliasHelper(const itransport::PointList& _val)
  : VISAnyHelper(itransport::_tc_PointList_get()),
    _data(new itransport::PointList(_val)) {}

_itransport_PointList_AliasHelper::_itransport_PointList_AliasHelper(itransport::PointList *_val)
  : VISAnyHelper(itransport::_tc_PointList_get()), _data(_val) {}

_itransport_PointList_AliasHelper::_itransport_PointList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_PointList_get()),
    _data(new itransport::PointList()) {}

_itransport_PointList_AliasHelper::~_itransport_PointList_AliasHelper() { delete _data; }

const char* _itransport_PointList_AliasHelper::_helper_info = "itransport::PointList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::PointList& _val) {
  _a.replace(new _itransport_PointList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::PointList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_PointList_get()))
    return (::CORBA::Boolean)0;
  _itransport_PointList_AliasHelper* helper = _itransport_PointList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::PointList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structPoint& itransport::PointList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::PointList _tmp;
  return _tmp[_index];
}

const ::itransport::structPoint& itransport::PointList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::PointList*)_ptr)[_index];
  static const itransport::PointList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PointList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PointList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::PointList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_PointList = _tc_PointList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_PointList_get() {
  if(itransport::_tc_PointList) return itransport::_tc_PointList;

  static VISBoundContentTypeCode m__tc_PointList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structPoint_get());
  VISAnyHelperManager::add(&m__tc_PointList_elem,
                           _itransport_PointList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_PointList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/PointList:1.0",
   "PointList", &m__tc_PointList_elem);
  return &s__tc_PointList;
}
class  _itransport_structIPCmd_Helper : public VISAnyHelper {
  public:
    _itransport_structIPCmd_Helper(const itransport::structIPCmd& _val);
    _itransport_structIPCmd_Helper(itransport::structIPCmd *_val);
    _itransport_structIPCmd_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structIPCmd_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structIPCmd_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structIPCmd); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structIPCmd_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structIPCmd_Helper*)helper;
      return (_itransport_structIPCmd_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structIPCmd_Helper(tc);
    };

  private:
    itransport::structIPCmd* _data;
    static const char* _helper_info;
};

_itransport_structIPCmd_Helper::_itransport_structIPCmd_Helper(const itransport::structIPCmd& _val)
  : VISAnyHelper(itransport::_tc_structIPCmd_get()),
    _data(new itransport::structIPCmd(_val)) {}

_itransport_structIPCmd_Helper::_itransport_structIPCmd_Helper(itransport::structIPCmd *_val)
  : VISAnyHelper(itransport::_tc_structIPCmd_get()), _data(_val) {}

_itransport_structIPCmd_Helper::_itransport_structIPCmd_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structIPCmd_get()),
    _data(new itransport::structIPCmd()) {}

_itransport_structIPCmd_Helper::~_itransport_structIPCmd_Helper() { delete _data; }

const char* _itransport_structIPCmd_Helper::_helper_info = "itransport::structIPCmd";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structIPCmd& _val) {
  _a.replace(new _itransport_structIPCmd_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structIPCmd& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structIPCmd_get()))
    return (::CORBA::Boolean)0;
  _itransport_structIPCmd_Helper* helper = _itransport_structIPCmd_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structIPCmd*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structIPCmd = _tc_structIPCmd_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structIPCmd_get() {
  if(itransport::_tc_structIPCmd) return itransport::_tc_structIPCmd;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structIPCmd:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structIPCmd(9);
  m__tc_structIPCmd.length(9);

  m__tc_structIPCmd[0].name = (const char*)"cmd_id";
  m__tc_structIPCmd[0].type = CORBA::_tc_long_get();
  m__tc_structIPCmd[1].name = (const char*)"sys_id";
  m__tc_structIPCmd[1].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[2].name = (const char*)"eqt_ctrl_type";
  m__tc_structIPCmd[2].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[3].name = (const char*)"eqt_site_id";
  m__tc_structIPCmd[3].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[4].name = (const char*)"cmd_parameter_list";
  m__tc_structIPCmd[4].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[5].name = (const char*)"eqt_ope_status";
  m__tc_structIPCmd[5].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[6].name = (const char*)"eqt_tagging_status";
  m__tc_structIPCmd[6].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[7].name = (const char*)"cmd_status";
  m__tc_structIPCmd[7].type = CORBA::_tc_string_get();
  m__tc_structIPCmd[8].name = (const char*)"ack";
  m__tc_structIPCmd[8].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structIPCmd(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structIPCmd:1.0", "structIPCmd",
    &m__tc_structIPCmd);

  VISAnyHelperManager::add(&s__tc_structIPCmd, _itransport_structIPCmd_Helper::factory);

  s_init = 0;
  itransport::_tc_structIPCmd = &s__tc_structIPCmd;
  return itransport::_tc_structIPCmd;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structIPCmd::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structIPCmd::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIPCmd& _s) {
    _strm << _s.cmd_id;

    _strm << _s.sys_id;

    _strm << _s.eqt_ctrl_type;

    _strm << _s.eqt_site_id;

    _strm << _s.cmd_parameter_list;

    _strm << _s.eqt_ope_status;

    _strm << _s.eqt_tagging_status;

    _strm << _s.cmd_status;

    _strm << _s.ack;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIPCmd& _s) {
    _strm >> _s.cmd_id;

    _strm >> _s.sys_id;

    _strm >> _s.eqt_ctrl_type;

    _strm >> _s.eqt_site_id;

    _strm >> _s.cmd_parameter_list;

    _strm >> _s.eqt_ope_status;

    _strm >> _s.eqt_tagging_status;

    _strm >> _s.cmd_status;

    _strm >> _s.ack;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIPCmd* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIPCmd*& _obj) {
  _obj = new itransport::structIPCmd();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structIPCmd_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structIPCmd_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structIPCmd;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structIPCmd_var& itransport::structIPCmd_var::operator=(itransport::structIPCmd* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structIPCmd_var& itransport::structIPCmd_var::operator=(const itransport::structIPCmd_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structIPCmd(*_var._ptr) : 
  (itransport::structIPCmd*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IPCmdList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IPCmdList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structIPCmd* itransport::IPCmdList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structIPCmd[_nelems];
  }
  return (::itransport::structIPCmd *)NULL;
}

void itransport::IPCmdList::freebuf(::itransport::structIPCmd *_data) {
  if (_data)
    delete[] _data;
}

itransport::IPCmdList::IPCmdList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IPCmdList::IPCmdList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::itransport::structIPCmd *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IPCmdList::IPCmdList(const itransport::IPCmdList& _seq) {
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

itransport::IPCmdList::~IPCmdList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IPCmdList& itransport::IPCmdList::operator=(const itransport::IPCmdList& _seq) {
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

void itransport::IPCmdList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structIPCmd *temp = allocbuf(_newlen);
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

void itransport::IPCmdList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    structIPCmd *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structIPCmd *itransport::IPCmdList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structIPCmd*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structIPCmd* itransport::IPCmdList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structIPCmd*)(void*)_contents;
}

::itransport::structIPCmd& itransport::IPCmdList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structIPCmd *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structIPCmd& itransport::IPCmdList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structIPCmd *_null = 0; return (const ::itransport::structIPCmd&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structIPCmd*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IPCmdList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IPCmdList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IPCmdList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IPCmdList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IPCmdList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IPCmdList_ptr& _obj) {
  _obj = new itransport::IPCmdList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IPCmdList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IPCmdList_AliasHelper(const itransport::IPCmdList& _val);
    _itransport_IPCmdList_AliasHelper(itransport::IPCmdList *_val);
    _itransport_IPCmdList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IPCmdList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IPCmdList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IPCmdList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IPCmdList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IPCmdList_AliasHelper*)helper;
      return (_itransport_IPCmdList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IPCmdList_AliasHelper(tc);
    };

  private:
    itransport::IPCmdList* _data;
    static const char* _helper_info;
};

_itransport_IPCmdList_AliasHelper::_itransport_IPCmdList_AliasHelper(const itransport::IPCmdList& _val)
  : VISAnyHelper(itransport::_tc_IPCmdList_get()),
    _data(new itransport::IPCmdList(_val)) {}

_itransport_IPCmdList_AliasHelper::_itransport_IPCmdList_AliasHelper(itransport::IPCmdList *_val)
  : VISAnyHelper(itransport::_tc_IPCmdList_get()), _data(_val) {}

_itransport_IPCmdList_AliasHelper::_itransport_IPCmdList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IPCmdList_get()),
    _data(new itransport::IPCmdList()) {}

_itransport_IPCmdList_AliasHelper::~_itransport_IPCmdList_AliasHelper() { delete _data; }

const char* _itransport_IPCmdList_AliasHelper::_helper_info = "itransport::IPCmdList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IPCmdList& _val) {
  _a.replace(new _itransport_IPCmdList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IPCmdList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IPCmdList_get()))
    return (::CORBA::Boolean)0;
  _itransport_IPCmdList_AliasHelper* helper = _itransport_IPCmdList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IPCmdList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structIPCmd& itransport::IPCmdList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IPCmdList _tmp;
  return _tmp[_index];
}

const ::itransport::structIPCmd& itransport::IPCmdList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IPCmdList*)_ptr)[_index];
  static const itransport::IPCmdList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IPCmdList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IPCmdList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IPCmdList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IPCmdList = _tc_IPCmdList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IPCmdList_get() {
  if(itransport::_tc_IPCmdList) return itransport::_tc_IPCmdList;

  static VISBoundContentTypeCode m__tc_IPCmdList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structIPCmd_get());
  VISAnyHelperManager::add(&m__tc_IPCmdList_elem,
                           _itransport_IPCmdList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IPCmdList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/IPCmdList:1.0",
   "IPCmdList", &m__tc_IPCmdList_elem);
  return &s__tc_IPCmdList;
}
class  _itransport_structAIDTrafficAlert_Helper : public VISAnyHelper {
  public:
    _itransport_structAIDTrafficAlert_Helper(const itransport::structAIDTrafficAlert& _val);
    _itransport_structAIDTrafficAlert_Helper(itransport::structAIDTrafficAlert *_val);
    _itransport_structAIDTrafficAlert_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structAIDTrafficAlert_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structAIDTrafficAlert_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structAIDTrafficAlert); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structAIDTrafficAlert_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structAIDTrafficAlert_Helper*)helper;
      return (_itransport_structAIDTrafficAlert_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structAIDTrafficAlert_Helper(tc);
    };

  private:
    itransport::structAIDTrafficAlert* _data;
    static const char* _helper_info;
};

_itransport_structAIDTrafficAlert_Helper::_itransport_structAIDTrafficAlert_Helper(const itransport::structAIDTrafficAlert& _val)
  : VISAnyHelper(itransport::_tc_structAIDTrafficAlert_get()),
    _data(new itransport::structAIDTrafficAlert(_val)) {}

_itransport_structAIDTrafficAlert_Helper::_itransport_structAIDTrafficAlert_Helper(itransport::structAIDTrafficAlert *_val)
  : VISAnyHelper(itransport::_tc_structAIDTrafficAlert_get()), _data(_val) {}

_itransport_structAIDTrafficAlert_Helper::_itransport_structAIDTrafficAlert_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structAIDTrafficAlert_get()),
    _data(new itransport::structAIDTrafficAlert()) {}

_itransport_structAIDTrafficAlert_Helper::~_itransport_structAIDTrafficAlert_Helper() { delete _data; }

const char* _itransport_structAIDTrafficAlert_Helper::_helper_info = "itransport::structAIDTrafficAlert";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structAIDTrafficAlert& _val) {
  _a.replace(new _itransport_structAIDTrafficAlert_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structAIDTrafficAlert& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structAIDTrafficAlert_get()))
    return (::CORBA::Boolean)0;
  _itransport_structAIDTrafficAlert_Helper* helper = _itransport_structAIDTrafficAlert_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structAIDTrafficAlert*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structAIDTrafficAlert = _tc_structAIDTrafficAlert_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structAIDTrafficAlert_get() {
  if(itransport::_tc_structAIDTrafficAlert) return itransport::_tc_structAIDTrafficAlert;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structAIDTrafficAlert:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structAIDTrafficAlert(10);
  m__tc_structAIDTrafficAlert.length(10);

  m__tc_structAIDTrafficAlert[0].name = (const char*)"aid_segment_id";
  m__tc_structAIDTrafficAlert[0].type = CORBA::_tc_long_get();
  m__tc_structAIDTrafficAlert[1].name = (const char*)"det_time";
  m__tc_structAIDTrafficAlert[1].type = CORBA::_tc_longlong_get();
  m__tc_structAIDTrafficAlert[2].name = (const char*)"eway_flag";
  m__tc_structAIDTrafficAlert[2].type = CORBA::_tc_boolean_get();
  m__tc_structAIDTrafficAlert[3].name = (const char*)"start_point";
  m__tc_structAIDTrafficAlert[3].type = CORBA::_tc_long_get();
  m__tc_structAIDTrafficAlert[4].name = (const char*)"end_point";
  m__tc_structAIDTrafficAlert[4].type = CORBA::_tc_long_get();
  m__tc_structAIDTrafficAlert[5].name = (const char*)"duration";
  m__tc_structAIDTrafficAlert[5].type = CORBA::_tc_short_get();
  m__tc_structAIDTrafficAlert[6].name = (const char*)"road_name";
  m__tc_structAIDTrafficAlert[6].type = CORBA::_tc_string_get();
  m__tc_structAIDTrafficAlert[7].name = (const char*)"start_km";
  m__tc_structAIDTrafficAlert[7].type = CORBA::_tc_float_get();
  m__tc_structAIDTrafficAlert[8].name = (const char*)"end_km";
  m__tc_structAIDTrafficAlert[8].type = CORBA::_tc_float_get();
  m__tc_structAIDTrafficAlert[9].name = (const char*)"eway_dir";
  m__tc_structAIDTrafficAlert[9].type = CORBA::_tc_short_get();

  static VISNamedContainerTypeCode s__tc_structAIDTrafficAlert(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structAIDTrafficAlert:1.0", "structAIDTrafficAlert",
    &m__tc_structAIDTrafficAlert);

  VISAnyHelperManager::add(&s__tc_structAIDTrafficAlert, _itransport_structAIDTrafficAlert_Helper::factory);

  s_init = 0;
  itransport::_tc_structAIDTrafficAlert = &s__tc_structAIDTrafficAlert;
  return itransport::_tc_structAIDTrafficAlert;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structAIDTrafficAlert::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structAIDTrafficAlert::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structAIDTrafficAlert& _s) {
    _strm << _s.aid_segment_id;

    _strm << _s.det_time;

    _strm << _s.eway_flag;

    _strm << _s.start_point;

    _strm << _s.end_point;

    _strm << _s.duration;

    _strm << _s.road_name;

    _strm << _s.start_km;

    _strm << _s.end_km;

    _strm << _s.eway_dir;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structAIDTrafficAlert& _s) {
    _strm >> _s.aid_segment_id;

    _strm >> _s.det_time;

    _strm >> _s.eway_flag;

    _strm >> _s.start_point;

    _strm >> _s.end_point;

    _strm >> _s.duration;

    _strm >> _s.road_name;

    _strm >> _s.start_km;

    _strm >> _s.end_km;

    _strm >> _s.eway_dir;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structAIDTrafficAlert* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structAIDTrafficAlert*& _obj) {
  _obj = new itransport::structAIDTrafficAlert();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structAIDTrafficAlert_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structAIDTrafficAlert_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structAIDTrafficAlert;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structAIDTrafficAlert_var& itransport::structAIDTrafficAlert_var::operator=(itransport::structAIDTrafficAlert* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structAIDTrafficAlert_var& itransport::structAIDTrafficAlert_var::operator=(const itransport::structAIDTrafficAlert_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structAIDTrafficAlert(*_var._ptr) : 
  (itransport::structAIDTrafficAlert*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::AIDTrafficAlertList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::AIDTrafficAlertList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structAIDTrafficAlert* itransport::AIDTrafficAlertList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structAIDTrafficAlert[_nelems];
  }
  return (::itransport::structAIDTrafficAlert *)NULL;
}

void itransport::AIDTrafficAlertList::freebuf(::itransport::structAIDTrafficAlert *_data) {
  if (_data)
    delete[] _data;
}

itransport::AIDTrafficAlertList::AIDTrafficAlertList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::AIDTrafficAlertList::AIDTrafficAlertList(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::structAIDTrafficAlert *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::AIDTrafficAlertList::AIDTrafficAlertList(const itransport::AIDTrafficAlertList& _seq) {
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

itransport::AIDTrafficAlertList::~AIDTrafficAlertList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::AIDTrafficAlertList& itransport::AIDTrafficAlertList::operator=(const itransport::AIDTrafficAlertList& _seq) {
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

void itransport::AIDTrafficAlertList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structAIDTrafficAlert *temp = allocbuf(_newlen);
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

void itransport::AIDTrafficAlertList::replace(::CORBA::ULong _max,
                                              ::CORBA::ULong _len,
                                              structAIDTrafficAlert *_data,
                                              ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structAIDTrafficAlert *itransport::AIDTrafficAlertList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structAIDTrafficAlert*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structAIDTrafficAlert* itransport::AIDTrafficAlertList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structAIDTrafficAlert*)(void*)_contents;
}

::itransport::structAIDTrafficAlert& itransport::AIDTrafficAlertList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structAIDTrafficAlert *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structAIDTrafficAlert& itransport::AIDTrafficAlertList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structAIDTrafficAlert *_null = 0; return (const ::itransport::structAIDTrafficAlert&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structAIDTrafficAlert*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AIDTrafficAlertList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AIDTrafficAlertList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::AIDTrafficAlertList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::AIDTrafficAlertList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AIDTrafficAlertList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AIDTrafficAlertList_ptr& _obj) {
  _obj = new itransport::AIDTrafficAlertList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_AIDTrafficAlertList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_AIDTrafficAlertList_AliasHelper(const itransport::AIDTrafficAlertList& _val);
    _itransport_AIDTrafficAlertList_AliasHelper(itransport::AIDTrafficAlertList *_val);
    _itransport_AIDTrafficAlertList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_AIDTrafficAlertList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_AIDTrafficAlertList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::AIDTrafficAlertList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_AIDTrafficAlertList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_AIDTrafficAlertList_AliasHelper*)helper;
      return (_itransport_AIDTrafficAlertList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_AIDTrafficAlertList_AliasHelper(tc);
    };

  private:
    itransport::AIDTrafficAlertList* _data;
    static const char* _helper_info;
};

_itransport_AIDTrafficAlertList_AliasHelper::_itransport_AIDTrafficAlertList_AliasHelper(const itransport::AIDTrafficAlertList& _val)
  : VISAnyHelper(itransport::_tc_AIDTrafficAlertList_get()),
    _data(new itransport::AIDTrafficAlertList(_val)) {}

_itransport_AIDTrafficAlertList_AliasHelper::_itransport_AIDTrafficAlertList_AliasHelper(itransport::AIDTrafficAlertList *_val)
  : VISAnyHelper(itransport::_tc_AIDTrafficAlertList_get()), _data(_val) {}

_itransport_AIDTrafficAlertList_AliasHelper::_itransport_AIDTrafficAlertList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_AIDTrafficAlertList_get()),
    _data(new itransport::AIDTrafficAlertList()) {}

_itransport_AIDTrafficAlertList_AliasHelper::~_itransport_AIDTrafficAlertList_AliasHelper() { delete _data; }

const char* _itransport_AIDTrafficAlertList_AliasHelper::_helper_info = "itransport::AIDTrafficAlertList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::AIDTrafficAlertList& _val) {
  _a.replace(new _itransport_AIDTrafficAlertList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::AIDTrafficAlertList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_AIDTrafficAlertList_get()))
    return (::CORBA::Boolean)0;
  _itransport_AIDTrafficAlertList_AliasHelper* helper = _itransport_AIDTrafficAlertList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::AIDTrafficAlertList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structAIDTrafficAlert& itransport::AIDTrafficAlertList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::AIDTrafficAlertList _tmp;
  return _tmp[_index];
}

const ::itransport::structAIDTrafficAlert& itransport::AIDTrafficAlertList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::AIDTrafficAlertList*)_ptr)[_index];
  static const itransport::AIDTrafficAlertList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::AIDTrafficAlertList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::AIDTrafficAlertList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::AIDTrafficAlertList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_AIDTrafficAlertList = _tc_AIDTrafficAlertList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_AIDTrafficAlertList_get() {
  if(itransport::_tc_AIDTrafficAlertList) return itransport::_tc_AIDTrafficAlertList;

  static VISBoundContentTypeCode m__tc_AIDTrafficAlertList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structAIDTrafficAlert_get());
  VISAnyHelperManager::add(&m__tc_AIDTrafficAlertList_elem,
                           _itransport_AIDTrafficAlertList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_AIDTrafficAlertList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/AIDTrafficAlertList:1.0", "AIDTrafficAlertList",
   &m__tc_AIDTrafficAlertList_elem);
  return &s__tc_AIDTrafficAlertList;
}
class  _itransport_Traffic_Alert_Inference_Helper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_Inference_Helper(const itransport::Traffic_Alert_Inference& _val);
    _itransport_Traffic_Alert_Inference_Helper(itransport::Traffic_Alert_Inference *_val);
    _itransport_Traffic_Alert_Inference_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_Inference_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_Inference_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_Inference); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_Inference_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_Inference_Helper*)helper;
      return (_itransport_Traffic_Alert_Inference_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_Inference_Helper(tc);
    };

  private:
    itransport::Traffic_Alert_Inference* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_Inference_Helper::_itransport_Traffic_Alert_Inference_Helper(const itransport::Traffic_Alert_Inference& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_Inference_get()),
    _data(new itransport::Traffic_Alert_Inference(_val)) {}

_itransport_Traffic_Alert_Inference_Helper::_itransport_Traffic_Alert_Inference_Helper(itransport::Traffic_Alert_Inference *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_Inference_get()), _data(_val) {}

_itransport_Traffic_Alert_Inference_Helper::_itransport_Traffic_Alert_Inference_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_Inference_get()),
    _data(new itransport::Traffic_Alert_Inference()) {}

_itransport_Traffic_Alert_Inference_Helper::~_itransport_Traffic_Alert_Inference_Helper() { delete _data; }

const char* _itransport_Traffic_Alert_Inference_Helper::_helper_info = "itransport::Traffic_Alert_Inference";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_Inference& _val) {
  _a.replace(new _itransport_Traffic_Alert_Inference_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_Inference& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_Inference_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_Inference_Helper* helper = _itransport_Traffic_Alert_Inference_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_Inference*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_Inference = _tc_Traffic_Alert_Inference_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_Inference_get() {
  if(itransport::_tc_Traffic_Alert_Inference) return itransport::_tc_Traffic_Alert_Inference;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Traffic_Alert_Inference:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Traffic_Alert_Inference(16);
  m__tc_Traffic_Alert_Inference.length(16);

  m__tc_Traffic_Alert_Inference[0].name = (const char*)"alert_id";
  m__tc_Traffic_Alert_Inference[0].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_Inference[1].name = (const char*)"userId";
  m__tc_Traffic_Alert_Inference[1].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_Inference[2].name = (const char*)"detectDate";
  m__tc_Traffic_Alert_Inference[2].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_Inference[3].name = (const char*)"zoneId";
  m__tc_Traffic_Alert_Inference[3].type = CORBA::_tc_octet_get();
  m__tc_Traffic_Alert_Inference[4].name = (const char*)"ackDate";
  m__tc_Traffic_Alert_Inference[4].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_Inference[5].name = (const char*)"startPoint";
  m__tc_Traffic_Alert_Inference[5].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_Inference[6].name = (const char*)"endPoint";
  m__tc_Traffic_Alert_Inference[6].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_Inference[7].name = (const char*)"eway_Flag";
  m__tc_Traffic_Alert_Inference[7].type = CORBA::_tc_boolean_get();
  m__tc_Traffic_Alert_Inference[8].name = (const char*)"duration";
  m__tc_Traffic_Alert_Inference[8].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_Inference[9].name = (const char*)"roadname";
  m__tc_Traffic_Alert_Inference[9].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_Inference[10].name = (const char*)"segment_id";
  m__tc_Traffic_Alert_Inference[10].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_Inference[11].name = (const char*)"qualif";
  m__tc_Traffic_Alert_Inference[11].type = CORBA::_tc_char_get();
  m__tc_Traffic_Alert_Inference[12].name = (const char*)"start_km_mark";
  m__tc_Traffic_Alert_Inference[12].type = CORBA::_tc_float_get();
  m__tc_Traffic_Alert_Inference[13].name = (const char*)"end_km_mark";
  m__tc_Traffic_Alert_Inference[13].type = CORBA::_tc_float_get();
  m__tc_Traffic_Alert_Inference[14].name = (const char*)"start_point_desc";
  m__tc_Traffic_Alert_Inference[14].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_Inference[15].name = (const char*)"end_point_desc";
  m__tc_Traffic_Alert_Inference[15].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_Traffic_Alert_Inference(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Traffic_Alert_Inference:1.0", "Traffic_Alert_Inference",
    &m__tc_Traffic_Alert_Inference);

  VISAnyHelperManager::add(&s__tc_Traffic_Alert_Inference, _itransport_Traffic_Alert_Inference_Helper::factory);

  s_init = 0;
  itransport::_tc_Traffic_Alert_Inference = &s__tc_Traffic_Alert_Inference;
  return itransport::_tc_Traffic_Alert_Inference;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_Inference::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_Inference::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_Inference& _s) {
    _strm << _s.alert_id;

    _strm << _s.userId;

    _strm << _s.detectDate;

    _strm << _s.zoneId;

    _strm << _s.ackDate;

    _strm << _s.startPoint;

    _strm << _s.endPoint;

    _strm << _s.eway_Flag;

    _strm << _s.duration;

    _strm << _s.roadname;

    _strm << _s.segment_id;

    _strm << _s.qualif;

    _strm << _s.start_km_mark;

    _strm << _s.end_km_mark;

    _strm << _s.start_point_desc;

    _strm << _s.end_point_desc;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_Inference& _s) {
    _strm >> _s.alert_id;

    _strm >> _s.userId;

    _strm >> _s.detectDate;

    _strm >> _s.zoneId;

    _strm >> _s.ackDate;

    _strm >> _s.startPoint;

    _strm >> _s.endPoint;

    _strm >> _s.eway_Flag;

    _strm >> _s.duration;

    _strm >> _s.roadname;

    _strm >> _s.segment_id;

    _strm >> _s.qualif;

    _strm >> _s.start_km_mark;

    _strm >> _s.end_km_mark;

    _strm >> _s.start_point_desc;

    _strm >> _s.end_point_desc;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_Inference* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_Inference*& _obj) {
  _obj = new itransport::Traffic_Alert_Inference();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_Inference_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_Inference_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_Inference;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Traffic_Alert_Inference_var& itransport::Traffic_Alert_Inference_var::operator=(itransport::Traffic_Alert_Inference* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Traffic_Alert_Inference_var& itransport::Traffic_Alert_Inference_var::operator=(const itransport::Traffic_Alert_Inference_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Traffic_Alert_Inference(*_var._ptr) : 
  (itransport::Traffic_Alert_Inference*)NULL;
  return *this;
}
class  _itransport_structTravelTime_Helper : public VISAnyHelper {
  public:
    _itransport_structTravelTime_Helper(const itransport::structTravelTime& _val);
    _itransport_structTravelTime_Helper(itransport::structTravelTime *_val);
    _itransport_structTravelTime_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structTravelTime_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structTravelTime_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structTravelTime); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structTravelTime_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structTravelTime_Helper*)helper;
      return (_itransport_structTravelTime_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structTravelTime_Helper(tc);
    };

  private:
    itransport::structTravelTime* _data;
    static const char* _helper_info;
};

_itransport_structTravelTime_Helper::_itransport_structTravelTime_Helper(const itransport::structTravelTime& _val)
  : VISAnyHelper(itransport::_tc_structTravelTime_get()),
    _data(new itransport::structTravelTime(_val)) {}

_itransport_structTravelTime_Helper::_itransport_structTravelTime_Helper(itransport::structTravelTime *_val)
  : VISAnyHelper(itransport::_tc_structTravelTime_get()), _data(_val) {}

_itransport_structTravelTime_Helper::_itransport_structTravelTime_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structTravelTime_get()),
    _data(new itransport::structTravelTime()) {}

_itransport_structTravelTime_Helper::~_itransport_structTravelTime_Helper() { delete _data; }

const char* _itransport_structTravelTime_Helper::_helper_info = "itransport::structTravelTime";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structTravelTime& _val) {
  _a.replace(new _itransport_structTravelTime_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structTravelTime& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structTravelTime_get()))
    return (::CORBA::Boolean)0;
  _itransport_structTravelTime_Helper* helper = _itransport_structTravelTime_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structTravelTime*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structTravelTime = _tc_structTravelTime_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structTravelTime_get() {
  if(itransport::_tc_structTravelTime) return itransport::_tc_structTravelTime;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structTravelTime:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structTravelTime(3);
  m__tc_structTravelTime.length(3);

  m__tc_structTravelTime[0].name = (const char*)"entrance_name";
  m__tc_structTravelTime[0].type = CORBA::_tc_string_get();
  m__tc_structTravelTime[1].name = (const char*)"exit_name";
  m__tc_structTravelTime[1].type = CORBA::_tc_string_get();
  m__tc_structTravelTime[2].name = (const char*)"travel_time";
  m__tc_structTravelTime[2].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structTravelTime(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structTravelTime:1.0", "structTravelTime",
    &m__tc_structTravelTime);

  VISAnyHelperManager::add(&s__tc_structTravelTime, _itransport_structTravelTime_Helper::factory);

  s_init = 0;
  itransport::_tc_structTravelTime = &s__tc_structTravelTime;
  return itransport::_tc_structTravelTime;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structTravelTime::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structTravelTime::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structTravelTime& _s) {
    _strm << _s.entrance_name;

    _strm << _s.exit_name;

    _strm << _s.travel_time;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structTravelTime& _s) {
    _strm >> _s.entrance_name;

    _strm >> _s.exit_name;

    _strm >> _s.travel_time;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structTravelTime* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structTravelTime*& _obj) {
  _obj = new itransport::structTravelTime();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structTravelTime_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structTravelTime_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structTravelTime;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structTravelTime_var& itransport::structTravelTime_var::operator=(itransport::structTravelTime* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structTravelTime_var& itransport::structTravelTime_var::operator=(const itransport::structTravelTime_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structTravelTime(*_var._ptr) : 
  (itransport::structTravelTime*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::TravelTimeList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::TravelTimeList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structTravelTime* itransport::TravelTimeList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structTravelTime[_nelems];
  }
  return (::itransport::structTravelTime *)NULL;
}

void itransport::TravelTimeList::freebuf(::itransport::structTravelTime *_data) {
  if (_data)
    delete[] _data;
}

itransport::TravelTimeList::TravelTimeList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::TravelTimeList::TravelTimeList(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::structTravelTime *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::TravelTimeList::TravelTimeList(const itransport::TravelTimeList& _seq) {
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

itransport::TravelTimeList::~TravelTimeList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::TravelTimeList& itransport::TravelTimeList::operator=(const itransport::TravelTimeList& _seq) {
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

void itransport::TravelTimeList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structTravelTime *temp = allocbuf(_newlen);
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

void itransport::TravelTimeList::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         structTravelTime *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structTravelTime *itransport::TravelTimeList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structTravelTime*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structTravelTime* itransport::TravelTimeList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structTravelTime*)(void*)_contents;
}

::itransport::structTravelTime& itransport::TravelTimeList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structTravelTime *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structTravelTime& itransport::TravelTimeList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structTravelTime *_null = 0; return (const ::itransport::structTravelTime&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structTravelTime*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::TravelTimeList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::TravelTimeList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeList_ptr& _obj) {
  _obj = new itransport::TravelTimeList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_TravelTimeList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_TravelTimeList_AliasHelper(const itransport::TravelTimeList& _val);
    _itransport_TravelTimeList_AliasHelper(itransport::TravelTimeList *_val);
    _itransport_TravelTimeList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_TravelTimeList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_TravelTimeList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::TravelTimeList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_TravelTimeList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_TravelTimeList_AliasHelper*)helper;
      return (_itransport_TravelTimeList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_TravelTimeList_AliasHelper(tc);
    };

  private:
    itransport::TravelTimeList* _data;
    static const char* _helper_info;
};

_itransport_TravelTimeList_AliasHelper::_itransport_TravelTimeList_AliasHelper(const itransport::TravelTimeList& _val)
  : VISAnyHelper(itransport::_tc_TravelTimeList_get()),
    _data(new itransport::TravelTimeList(_val)) {}

_itransport_TravelTimeList_AliasHelper::_itransport_TravelTimeList_AliasHelper(itransport::TravelTimeList *_val)
  : VISAnyHelper(itransport::_tc_TravelTimeList_get()), _data(_val) {}

_itransport_TravelTimeList_AliasHelper::_itransport_TravelTimeList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_TravelTimeList_get()),
    _data(new itransport::TravelTimeList()) {}

_itransport_TravelTimeList_AliasHelper::~_itransport_TravelTimeList_AliasHelper() { delete _data; }

const char* _itransport_TravelTimeList_AliasHelper::_helper_info = "itransport::TravelTimeList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::TravelTimeList& _val) {
  _a.replace(new _itransport_TravelTimeList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::TravelTimeList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_TravelTimeList_get()))
    return (::CORBA::Boolean)0;
  _itransport_TravelTimeList_AliasHelper* helper = _itransport_TravelTimeList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::TravelTimeList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structTravelTime& itransport::TravelTimeList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::TravelTimeList _tmp;
  return _tmp[_index];
}

const ::itransport::structTravelTime& itransport::TravelTimeList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::TravelTimeList*)_ptr)[_index];
  static const itransport::TravelTimeList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::TravelTimeList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::TravelTimeList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::TravelTimeList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_TravelTimeList = _tc_TravelTimeList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_TravelTimeList_get() {
  if(itransport::_tc_TravelTimeList) return itransport::_tc_TravelTimeList;

  static VISBoundContentTypeCode m__tc_TravelTimeList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structTravelTime_get());
  VISAnyHelperManager::add(&m__tc_TravelTimeList_elem,
                           _itransport_TravelTimeList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_TravelTimeList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/TravelTimeList:1.0", "TravelTimeList",
   &m__tc_TravelTimeList_elem);
  return &s__tc_TravelTimeList;
}
class  _itransport_structKPEFusedData_Helper : public VISAnyHelper {
  public:
    _itransport_structKPEFusedData_Helper(const itransport::structKPEFusedData& _val);
    _itransport_structKPEFusedData_Helper(itransport::structKPEFusedData *_val);
    _itransport_structKPEFusedData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_structKPEFusedData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_structKPEFusedData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::structKPEFusedData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_structKPEFusedData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_structKPEFusedData_Helper*)helper;
      return (_itransport_structKPEFusedData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_structKPEFusedData_Helper(tc);
    };

  private:
    itransport::structKPEFusedData* _data;
    static const char* _helper_info;
};

_itransport_structKPEFusedData_Helper::_itransport_structKPEFusedData_Helper(const itransport::structKPEFusedData& _val)
  : VISAnyHelper(itransport::_tc_structKPEFusedData_get()),
    _data(new itransport::structKPEFusedData(_val)) {}

_itransport_structKPEFusedData_Helper::_itransport_structKPEFusedData_Helper(itransport::structKPEFusedData *_val)
  : VISAnyHelper(itransport::_tc_structKPEFusedData_get()), _data(_val) {}

_itransport_structKPEFusedData_Helper::_itransport_structKPEFusedData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_structKPEFusedData_get()),
    _data(new itransport::structKPEFusedData()) {}

_itransport_structKPEFusedData_Helper::~_itransport_structKPEFusedData_Helper() { delete _data; }

const char* _itransport_structKPEFusedData_Helper::_helper_info = "itransport::structKPEFusedData";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::structKPEFusedData& _val) {
  _a.replace(new _itransport_structKPEFusedData_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::structKPEFusedData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_structKPEFusedData_get()))
    return (::CORBA::Boolean)0;
  _itransport_structKPEFusedData_Helper* helper = _itransport_structKPEFusedData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::structKPEFusedData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_structKPEFusedData = _tc_structKPEFusedData_get();
}
::CORBA::TypeCode_ptr itransport::_tc_structKPEFusedData_get() {
  if(itransport::_tc_structKPEFusedData) return itransport::_tc_structKPEFusedData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/structKPEFusedData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structKPEFusedData(5);
  m__tc_structKPEFusedData.length(5);

  m__tc_structKPEFusedData[0].name = (const char*)"data_time";
  m__tc_structKPEFusedData[0].type = CORBA::_tc_longlong_get();
  m__tc_structKPEFusedData[1].name = (const char*)"link_id";
  m__tc_structKPEFusedData[1].type = CORBA::_tc_long_get();
  m__tc_structKPEFusedData[2].name = (const char*)"speed";
  m__tc_structKPEFusedData[2].type = CORBA::_tc_long_get();
  m__tc_structKPEFusedData[3].name = (const char*)"vol";
  m__tc_structKPEFusedData[3].type = CORBA::_tc_long_get();
  m__tc_structKPEFusedData[4].name = (const char*)"occ";
  m__tc_structKPEFusedData[4].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_structKPEFusedData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/structKPEFusedData:1.0", "structKPEFusedData",
    &m__tc_structKPEFusedData);

  VISAnyHelperManager::add(&s__tc_structKPEFusedData, _itransport_structKPEFusedData_Helper::factory);

  s_init = 0;
  itransport::_tc_structKPEFusedData = &s__tc_structKPEFusedData;
  return itransport::_tc_structKPEFusedData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::structKPEFusedData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::structKPEFusedData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structKPEFusedData& _s) {
    _strm << _s.data_time;

    _strm << _s.link_id;

    _strm << _s.speed;

    _strm << _s.vol;

    _strm << _s.occ;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structKPEFusedData& _s) {
    _strm >> _s.data_time;

    _strm >> _s.link_id;

    _strm >> _s.speed;

    _strm >> _s.vol;

    _strm >> _s.occ;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structKPEFusedData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structKPEFusedData*& _obj) {
  _obj = new itransport::structKPEFusedData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::structKPEFusedData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::structKPEFusedData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::structKPEFusedData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::structKPEFusedData_var& itransport::structKPEFusedData_var::operator=(itransport::structKPEFusedData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::structKPEFusedData_var& itransport::structKPEFusedData_var::operator=(const itransport::structKPEFusedData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::structKPEFusedData(*_var._ptr) : 
  (itransport::structKPEFusedData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::KPEFusedDataList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPEFusedDataList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structKPEFusedData* itransport::KPEFusedDataList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structKPEFusedData[_nelems];
  }
  return (::itransport::structKPEFusedData *)NULL;
}

void itransport::KPEFusedDataList::freebuf(::itransport::structKPEFusedData *_data) {
  if (_data)
    delete[] _data;
}

itransport::KPEFusedDataList::KPEFusedDataList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::KPEFusedDataList::KPEFusedDataList(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::structKPEFusedData *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::KPEFusedDataList::KPEFusedDataList(const itransport::KPEFusedDataList& _seq) {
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

itransport::KPEFusedDataList::~KPEFusedDataList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::KPEFusedDataList& itransport::KPEFusedDataList::operator=(const itransport::KPEFusedDataList& _seq) {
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

void itransport::KPEFusedDataList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structKPEFusedData *temp = allocbuf(_newlen);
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

void itransport::KPEFusedDataList::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           structKPEFusedData *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structKPEFusedData *itransport::KPEFusedDataList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structKPEFusedData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structKPEFusedData* itransport::KPEFusedDataList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structKPEFusedData*)(void*)_contents;
}

::itransport::structKPEFusedData& itransport::KPEFusedDataList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structKPEFusedData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structKPEFusedData& itransport::KPEFusedDataList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structKPEFusedData *_null = 0; return (const ::itransport::structKPEFusedData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structKPEFusedData*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEFusedDataList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEFusedDataList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::KPEFusedDataList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::KPEFusedDataList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEFusedDataList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEFusedDataList_ptr& _obj) {
  _obj = new itransport::KPEFusedDataList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_KPEFusedDataList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_KPEFusedDataList_AliasHelper(const itransport::KPEFusedDataList& _val);
    _itransport_KPEFusedDataList_AliasHelper(itransport::KPEFusedDataList *_val);
    _itransport_KPEFusedDataList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPEFusedDataList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_KPEFusedDataList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPEFusedDataList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPEFusedDataList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPEFusedDataList_AliasHelper*)helper;
      return (_itransport_KPEFusedDataList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPEFusedDataList_AliasHelper(tc);
    };

  private:
    itransport::KPEFusedDataList* _data;
    static const char* _helper_info;
};

_itransport_KPEFusedDataList_AliasHelper::_itransport_KPEFusedDataList_AliasHelper(const itransport::KPEFusedDataList& _val)
  : VISAnyHelper(itransport::_tc_KPEFusedDataList_get()),
    _data(new itransport::KPEFusedDataList(_val)) {}

_itransport_KPEFusedDataList_AliasHelper::_itransport_KPEFusedDataList_AliasHelper(itransport::KPEFusedDataList *_val)
  : VISAnyHelper(itransport::_tc_KPEFusedDataList_get()), _data(_val) {}

_itransport_KPEFusedDataList_AliasHelper::_itransport_KPEFusedDataList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPEFusedDataList_get()),
    _data(new itransport::KPEFusedDataList()) {}

_itransport_KPEFusedDataList_AliasHelper::~_itransport_KPEFusedDataList_AliasHelper() { delete _data; }

const char* _itransport_KPEFusedDataList_AliasHelper::_helper_info = "itransport::KPEFusedDataList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPEFusedDataList& _val) {
  _a.replace(new _itransport_KPEFusedDataList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPEFusedDataList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPEFusedDataList_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPEFusedDataList_AliasHelper* helper = _itransport_KPEFusedDataList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPEFusedDataList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structKPEFusedData& itransport::KPEFusedDataList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::KPEFusedDataList _tmp;
  return _tmp[_index];
}

const ::itransport::structKPEFusedData& itransport::KPEFusedDataList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::KPEFusedDataList*)_ptr)[_index];
  static const itransport::KPEFusedDataList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEFusedDataList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEFusedDataList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPEFusedDataList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPEFusedDataList = _tc_KPEFusedDataList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPEFusedDataList_get() {
  if(itransport::_tc_KPEFusedDataList) return itransport::_tc_KPEFusedDataList;

  static VISBoundContentTypeCode m__tc_KPEFusedDataList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structKPEFusedData_get());
  VISAnyHelperManager::add(&m__tc_KPEFusedDataList_elem,
                           _itransport_KPEFusedDataList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_KPEFusedDataList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/KPEFusedDataList:1.0", "KPEFusedDataList",
   &m__tc_KPEFusedDataList_elem);
  return &s__tc_KPEFusedDataList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::OctetList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::OctetList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Octet* itransport::OctetList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Octet[_nelems];
  }
  return (::CORBA::Octet *)NULL;
}

void itransport::OctetList::freebuf(::CORBA::Octet *_data) {
  if (_data)
    delete[] _data;
}

itransport::OctetList::OctetList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::OctetList::OctetList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::CORBA::Octet *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::OctetList::OctetList(const itransport::OctetList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Octet)));
  }
  _release_flag = 1;
}

itransport::OctetList::~OctetList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::OctetList& itransport::OctetList::operator=(const itransport::OctetList& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Octet)));
  }
  return *this;
}

void itransport::OctetList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::Octet *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::Octet)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::OctetList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    ::CORBA::Octet *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Octet *itransport::OctetList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::Octet*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::Octet* itransport::OctetList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Octet*)(void*)_contents;
}

::CORBA::Octet& itransport::OctetList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Octet& itransport::OctetList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return (const ::CORBA::Octet&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Octet*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OctetList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OctetList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::OctetList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::OctetList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OctetList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OctetList_ptr& _obj) {
  _obj = new itransport::OctetList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_OctetList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_OctetList_AliasHelper(const itransport::OctetList& _val);
    _itransport_OctetList_AliasHelper(itransport::OctetList *_val);
    _itransport_OctetList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_OctetList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_OctetList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::OctetList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_OctetList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_OctetList_AliasHelper*)helper;
      return (_itransport_OctetList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_OctetList_AliasHelper(tc);
    };

  private:
    itransport::OctetList* _data;
    static const char* _helper_info;
};

_itransport_OctetList_AliasHelper::_itransport_OctetList_AliasHelper(const itransport::OctetList& _val)
  : VISAnyHelper(itransport::_tc_OctetList_get()),
    _data(new itransport::OctetList(_val)) {}

_itransport_OctetList_AliasHelper::_itransport_OctetList_AliasHelper(itransport::OctetList *_val)
  : VISAnyHelper(itransport::_tc_OctetList_get()), _data(_val) {}

_itransport_OctetList_AliasHelper::_itransport_OctetList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_OctetList_get()),
    _data(new itransport::OctetList()) {}

_itransport_OctetList_AliasHelper::~_itransport_OctetList_AliasHelper() { delete _data; }

const char* _itransport_OctetList_AliasHelper::_helper_info = "itransport::OctetList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::OctetList& _val) {
  _a.replace(new _itransport_OctetList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::OctetList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_OctetList_get()))
    return (::CORBA::Boolean)0;
  _itransport_OctetList_AliasHelper* helper = _itransport_OctetList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::OctetList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Octet& itransport::OctetList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::OctetList _tmp;
  return _tmp[_index];
}

const ::CORBA::Octet& itransport::OctetList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::OctetList*)_ptr)[_index];
  static const itransport::OctetList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::OctetList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::OctetList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::OctetList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_OctetList = _tc_OctetList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_OctetList_get() {
  if(itransport::_tc_OctetList) return itransport::_tc_OctetList;

  static VISBoundContentTypeCode m__tc_OctetList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_octet_get());
  VISAnyHelperManager::add(&m__tc_OctetList_elem,
                           _itransport_OctetList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_OctetList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/OctetList:1.0",
   "OctetList", &m__tc_OctetList_elem);
  return &s__tc_OctetList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::IntList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::IntList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Long* itransport::IntList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Long[_nelems];
  }
  return (::CORBA::Long *)NULL;
}

void itransport::IntList::freebuf(::CORBA::Long *_data) {
  if (_data)
    delete[] _data;
}

itransport::IntList::IntList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::IntList::IntList(::CORBA::ULong _max, ::CORBA::ULong _len,
                             ::CORBA::Long *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::IntList::IntList(const itransport::IntList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Long)));
  }
  _release_flag = 1;
}

itransport::IntList::~IntList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::IntList& itransport::IntList::operator=(const itransport::IntList& _seq) {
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

void itransport::IntList::length(::CORBA::ULong _newlen) {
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

void itransport::IntList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                  ::CORBA::Long *_data,
                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Long *itransport::IntList::get_buffer(::CORBA::Boolean orphan) {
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

const ::CORBA::Long* itransport::IntList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Long*)(void*)_contents;
}

::CORBA::Long& itransport::IntList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Long& itransport::IntList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return (const ::CORBA::Long&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Long*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IntList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IntList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::IntList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::IntList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IntList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IntList_ptr& _obj) {
  _obj = new itransport::IntList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_IntList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_IntList_AliasHelper(const itransport::IntList& _val);
    _itransport_IntList_AliasHelper(itransport::IntList *_val);
    _itransport_IntList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_IntList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_IntList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::IntList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_IntList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_IntList_AliasHelper*)helper;
      return (_itransport_IntList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_IntList_AliasHelper(tc);
    };

  private:
    itransport::IntList* _data;
    static const char* _helper_info;
};

_itransport_IntList_AliasHelper::_itransport_IntList_AliasHelper(const itransport::IntList& _val)
  : VISAnyHelper(itransport::_tc_IntList_get()),
    _data(new itransport::IntList(_val)) {}

_itransport_IntList_AliasHelper::_itransport_IntList_AliasHelper(itransport::IntList *_val)
  : VISAnyHelper(itransport::_tc_IntList_get()), _data(_val) {}

_itransport_IntList_AliasHelper::_itransport_IntList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_IntList_get()),
    _data(new itransport::IntList()) {}

_itransport_IntList_AliasHelper::~_itransport_IntList_AliasHelper() { delete _data; }

const char* _itransport_IntList_AliasHelper::_helper_info = "itransport::IntList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::IntList& _val) {
  _a.replace(new _itransport_IntList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::IntList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_IntList_get()))
    return (::CORBA::Boolean)0;
  _itransport_IntList_AliasHelper* helper = _itransport_IntList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::IntList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Long& itransport::IntList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::IntList _tmp;
  return _tmp[_index];
}

const ::CORBA::Long& itransport::IntList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::IntList*)_ptr)[_index];
  static const itransport::IntList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::IntList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::IntList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::IntList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_IntList = _tc_IntList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_IntList_get() {
  if(itransport::_tc_IntList) return itransport::_tc_IntList;

  static VISBoundContentTypeCode m__tc_IntList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_long_get());
  VISAnyHelperManager::add(&m__tc_IntList_elem,
                           _itransport_IntList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_IntList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/IntList:1.0",
   "IntList", &m__tc_IntList_elem);
  return &s__tc_IntList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::LongList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LongList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::LongLong* itransport::LongList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::LongLong[_nelems];
  }
  return (::CORBA::LongLong *)NULL;
}

void itransport::LongList::freebuf(::CORBA::LongLong *_data) {
  if (_data)
    delete[] _data;
}

itransport::LongList::LongList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::LongList::LongList(::CORBA::ULong _max, ::CORBA::ULong _len,
                               ::CORBA::LongLong *_data,
                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::LongList::LongList(const itransport::LongList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::LongLong)));
  }
  _release_flag = 1;
}

itransport::LongList::~LongList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::LongList& itransport::LongList::operator=(const itransport::LongList& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::LongLong)));
  }
  return *this;
}

void itransport::LongList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::LongLong *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::LongLong)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::LongList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::CORBA::LongLong *_data,
                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::LongLong *itransport::LongList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::LongLong*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::LongLong* itransport::LongList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::LongLong*)(void*)_contents;
}

::CORBA::LongLong& itransport::LongList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::LongLong *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::LongLong& itransport::LongList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::LongLong *_null = 0; return (const ::CORBA::LongLong&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::LongLong*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::LongList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::LongList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongList_ptr& _obj) {
  _obj = new itransport::LongList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_LongList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_LongList_AliasHelper(const itransport::LongList& _val);
    _itransport_LongList_AliasHelper(itransport::LongList *_val);
    _itransport_LongList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LongList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_LongList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LongList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LongList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LongList_AliasHelper*)helper;
      return (_itransport_LongList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LongList_AliasHelper(tc);
    };

  private:
    itransport::LongList* _data;
    static const char* _helper_info;
};

_itransport_LongList_AliasHelper::_itransport_LongList_AliasHelper(const itransport::LongList& _val)
  : VISAnyHelper(itransport::_tc_LongList_get()),
    _data(new itransport::LongList(_val)) {}

_itransport_LongList_AliasHelper::_itransport_LongList_AliasHelper(itransport::LongList *_val)
  : VISAnyHelper(itransport::_tc_LongList_get()), _data(_val) {}

_itransport_LongList_AliasHelper::_itransport_LongList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LongList_get()),
    _data(new itransport::LongList()) {}

_itransport_LongList_AliasHelper::~_itransport_LongList_AliasHelper() { delete _data; }

const char* _itransport_LongList_AliasHelper::_helper_info = "itransport::LongList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LongList& _val) {
  _a.replace(new _itransport_LongList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LongList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LongList_get()))
    return (::CORBA::Boolean)0;
  _itransport_LongList_AliasHelper* helper = _itransport_LongList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LongList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::LongLong& itransport::LongList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::LongList _tmp;
  return _tmp[_index];
}

const ::CORBA::LongLong& itransport::LongList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::LongList*)_ptr)[_index];
  static const itransport::LongList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LongList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LongList = _tc_LongList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LongList_get() {
  if(itransport::_tc_LongList) return itransport::_tc_LongList;

  static VISBoundContentTypeCode m__tc_LongList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_longlong_get());
  VISAnyHelperManager::add(&m__tc_LongList_elem,
                           _itransport_LongList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_LongList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/LongList:1.0",
   "LongList", &m__tc_LongList_elem);
  return &s__tc_LongList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::FloatList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::FloatList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Float* itransport::FloatList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Float[_nelems];
  }
  return (::CORBA::Float *)NULL;
}

void itransport::FloatList::freebuf(::CORBA::Float *_data) {
  if (_data)
    delete[] _data;
}

itransport::FloatList::FloatList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::FloatList::FloatList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 ::CORBA::Float *_data,
                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::FloatList::FloatList(const itransport::FloatList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Float)));
  }
  _release_flag = 1;
}

itransport::FloatList::~FloatList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::FloatList& itransport::FloatList::operator=(const itransport::FloatList& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Float)));
  }
  return *this;
}

void itransport::FloatList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::Float *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::Float)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::FloatList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    ::CORBA::Float *_data,
                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Float *itransport::FloatList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::Float*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::Float* itransport::FloatList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Float*)(void*)_contents;
}

::CORBA::Float& itransport::FloatList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Float *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Float& itransport::FloatList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Float *_null = 0; return (const ::CORBA::Float&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Float*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::FloatList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::FloatList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::FloatList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::FloatList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::FloatList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::FloatList_ptr& _obj) {
  _obj = new itransport::FloatList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_FloatList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_FloatList_AliasHelper(const itransport::FloatList& _val);
    _itransport_FloatList_AliasHelper(itransport::FloatList *_val);
    _itransport_FloatList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_FloatList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_FloatList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::FloatList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_FloatList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_FloatList_AliasHelper*)helper;
      return (_itransport_FloatList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_FloatList_AliasHelper(tc);
    };

  private:
    itransport::FloatList* _data;
    static const char* _helper_info;
};

_itransport_FloatList_AliasHelper::_itransport_FloatList_AliasHelper(const itransport::FloatList& _val)
  : VISAnyHelper(itransport::_tc_FloatList_get()),
    _data(new itransport::FloatList(_val)) {}

_itransport_FloatList_AliasHelper::_itransport_FloatList_AliasHelper(itransport::FloatList *_val)
  : VISAnyHelper(itransport::_tc_FloatList_get()), _data(_val) {}

_itransport_FloatList_AliasHelper::_itransport_FloatList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_FloatList_get()),
    _data(new itransport::FloatList()) {}

_itransport_FloatList_AliasHelper::~_itransport_FloatList_AliasHelper() { delete _data; }

const char* _itransport_FloatList_AliasHelper::_helper_info = "itransport::FloatList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::FloatList& _val) {
  _a.replace(new _itransport_FloatList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::FloatList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_FloatList_get()))
    return (::CORBA::Boolean)0;
  _itransport_FloatList_AliasHelper* helper = _itransport_FloatList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::FloatList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Float& itransport::FloatList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::FloatList _tmp;
  return _tmp[_index];
}

const ::CORBA::Float& itransport::FloatList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::FloatList*)_ptr)[_index];
  static const itransport::FloatList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::FloatList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::FloatList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::FloatList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_FloatList = _tc_FloatList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_FloatList_get() {
  if(itransport::_tc_FloatList) return itransport::_tc_FloatList;

  static VISBoundContentTypeCode m__tc_FloatList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_float_get());
  VISAnyHelperManager::add(&m__tc_FloatList_elem,
                           _itransport_FloatList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_FloatList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/FloatList:1.0",
   "FloatList", &m__tc_FloatList_elem);
  return &s__tc_FloatList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::BooleanList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::BooleanList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Boolean* itransport::BooleanList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Boolean[_nelems];
  }
  return (::CORBA::Boolean *)NULL;
}

void itransport::BooleanList::freebuf(::CORBA::Boolean *_data) {
  if (_data)
    delete[] _data;
}

itransport::BooleanList::BooleanList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::BooleanList::BooleanList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     ::CORBA::Boolean *_data,
                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::BooleanList::BooleanList(const itransport::BooleanList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Boolean)));
  }
  _release_flag = 1;
}

itransport::BooleanList::~BooleanList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::BooleanList& itransport::BooleanList::operator=(const itransport::BooleanList& _seq) {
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

void itransport::BooleanList::length(::CORBA::ULong _newlen) {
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

void itransport::BooleanList::replace(::CORBA::ULong _max,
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

::CORBA::Boolean *itransport::BooleanList::get_buffer(::CORBA::Boolean orphan) {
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

const ::CORBA::Boolean* itransport::BooleanList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Boolean*)(void*)_contents;
}

::CORBA::Boolean& itransport::BooleanList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Boolean *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Boolean& itransport::BooleanList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Boolean *_null = 0; return (const ::CORBA::Boolean&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Boolean*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::BooleanList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::BooleanList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::BooleanList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::BooleanList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::BooleanList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::BooleanList_ptr& _obj) {
  _obj = new itransport::BooleanList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_BooleanList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_BooleanList_AliasHelper(const itransport::BooleanList& _val);
    _itransport_BooleanList_AliasHelper(itransport::BooleanList *_val);
    _itransport_BooleanList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_BooleanList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_BooleanList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::BooleanList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_BooleanList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_BooleanList_AliasHelper*)helper;
      return (_itransport_BooleanList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_BooleanList_AliasHelper(tc);
    };

  private:
    itransport::BooleanList* _data;
    static const char* _helper_info;
};

_itransport_BooleanList_AliasHelper::_itransport_BooleanList_AliasHelper(const itransport::BooleanList& _val)
  : VISAnyHelper(itransport::_tc_BooleanList_get()),
    _data(new itransport::BooleanList(_val)) {}

_itransport_BooleanList_AliasHelper::_itransport_BooleanList_AliasHelper(itransport::BooleanList *_val)
  : VISAnyHelper(itransport::_tc_BooleanList_get()), _data(_val) {}

_itransport_BooleanList_AliasHelper::_itransport_BooleanList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_BooleanList_get()),
    _data(new itransport::BooleanList()) {}

_itransport_BooleanList_AliasHelper::~_itransport_BooleanList_AliasHelper() { delete _data; }

const char* _itransport_BooleanList_AliasHelper::_helper_info = "itransport::BooleanList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::BooleanList& _val) {
  _a.replace(new _itransport_BooleanList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::BooleanList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_BooleanList_get()))
    return (::CORBA::Boolean)0;
  _itransport_BooleanList_AliasHelper* helper = _itransport_BooleanList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::BooleanList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Boolean& itransport::BooleanList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::BooleanList _tmp;
  return _tmp[_index];
}

const ::CORBA::Boolean& itransport::BooleanList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::BooleanList*)_ptr)[_index];
  static const itransport::BooleanList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::BooleanList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::BooleanList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::BooleanList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_BooleanList = _tc_BooleanList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_BooleanList_get() {
  if(itransport::_tc_BooleanList) return itransport::_tc_BooleanList;

  static VISBoundContentTypeCode m__tc_BooleanList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_boolean_get());
  VISAnyHelperManager::add(&m__tc_BooleanList_elem,
                           _itransport_BooleanList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_BooleanList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/BooleanList:1.0",
   "BooleanList", &m__tc_BooleanList_elem);
  return &s__tc_BooleanList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::CharList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::CharList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::WChar* itransport::CharList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::WChar[_nelems];
  }
  return (::CORBA::WChar *)NULL;
}

void itransport::CharList::freebuf(::CORBA::WChar *_data) {
  if (_data)
    delete[] _data;
}

itransport::CharList::CharList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::CharList::CharList(::CORBA::ULong _max, ::CORBA::ULong _len,
                               ::CORBA::WChar *_data,
                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::CharList::CharList(const itransport::CharList& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::WChar)));
  }
  _release_flag = 1;
}

itransport::CharList::~CharList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::CharList& itransport::CharList::operator=(const itransport::CharList& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::WChar)));
  }
  return *this;
}

void itransport::CharList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::WChar *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::WChar)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::CharList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::CORBA::WChar *_data,
                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::WChar *itransport::CharList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::WChar*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::WChar* itransport::CharList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::WChar*)(void*)_contents;
}

::CORBA::WChar& itransport::CharList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::WChar *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::WChar& itransport::CharList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::WChar *_null = 0; return (const ::CORBA::WChar&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::WChar*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CharList& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put_wcbuf(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CharList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::CharList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::CharList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get_wcbuf(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CharList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CharList_ptr& _obj) {
  _obj = new itransport::CharList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_CharList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_CharList_AliasHelper(const itransport::CharList& _val);
    _itransport_CharList_AliasHelper(itransport::CharList *_val);
    _itransport_CharList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_CharList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_CharList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::CharList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_CharList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_CharList_AliasHelper*)helper;
      return (_itransport_CharList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_CharList_AliasHelper(tc);
    };

  private:
    itransport::CharList* _data;
    static const char* _helper_info;
};

_itransport_CharList_AliasHelper::_itransport_CharList_AliasHelper(const itransport::CharList& _val)
  : VISAnyHelper(itransport::_tc_CharList_get()),
    _data(new itransport::CharList(_val)) {}

_itransport_CharList_AliasHelper::_itransport_CharList_AliasHelper(itransport::CharList *_val)
  : VISAnyHelper(itransport::_tc_CharList_get()), _data(_val) {}

_itransport_CharList_AliasHelper::_itransport_CharList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_CharList_get()),
    _data(new itransport::CharList()) {}

_itransport_CharList_AliasHelper::~_itransport_CharList_AliasHelper() { delete _data; }

const char* _itransport_CharList_AliasHelper::_helper_info = "itransport::CharList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::CharList& _val) {
  _a.replace(new _itransport_CharList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::CharList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_CharList_get()))
    return (::CORBA::Boolean)0;
  _itransport_CharList_AliasHelper* helper = _itransport_CharList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::CharList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::WChar& itransport::CharList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::CharList _tmp;
  return _tmp[_index];
}

const ::CORBA::WChar& itransport::CharList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::CharList*)_ptr)[_index];
  static const itransport::CharList _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CharList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CharList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::CharList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_CharList = _tc_CharList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_CharList_get() {
  if(itransport::_tc_CharList) return itransport::_tc_CharList;

  static VISBoundContentTypeCode m__tc_CharList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_wchar_get());
  VISAnyHelperManager::add(&m__tc_CharList_elem,
                           _itransport_CharList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_CharList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/CharList:1.0",
   "CharList", &m__tc_CharList_elem);
  return &s__tc_CharList;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::StringList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::StringList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

char** itransport::StringList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    char* *ret = new char*[_nelems];
    memset(ret, 0, size_t(_nelems) * sizeof(char*));
    return ret;
  }
  return (char* *)NULL;
}

void itransport::StringList::freebuf(char* *_data) {
  if (_data)
    delete[] _data;
}

void itransport::StringList::freebuf_elems(char* *_data,
                                           ::CORBA::ULong _nelems) {
  if (_data) {
    for (::CORBA::ULong i = 0; i < _nelems; i++) {
      ::CORBA::string_free(_data[i]);
      _data[i] = (char *) NULL;
    }
    delete[] _data;
  }
}

itransport::StringList::StringList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::StringList::StringList(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   char* *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::StringList::StringList(const itransport::StringList& _seq) {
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

itransport::StringList::~StringList() {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
}

itransport::StringList& itransport::StringList::operator=(const itransport::StringList& _seq) {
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

void itransport::StringList::length(::CORBA::ULong _newlen) {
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
  _count = _newlen;
}

void itransport::StringList::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     char* *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

char* *itransport::StringList::get_buffer(::CORBA::Boolean orphan) {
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

const char* const * itransport::StringList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const char* const *)(void*)_contents;
}

itransport::StringList::Sequence_StringList itransport::StringList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::StringList::Sequence_StringList(_tmp, (::CORBA::Boolean) 0);)
  }
  return itransport::StringList::Sequence_StringList(_contents[_index], _release_flag);
}

const itransport::StringList::Sequence_StringList itransport::StringList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::StringList::Sequence_StringList(_tmp, (::CORBA::Boolean) 0);)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return itransport::StringList::Sequence_StringList(((StringList*)this)->_contents[_index], _release_flag);
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::StringList::freebuf_elems(_seq._contents, _seq._num_allocated);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::StringList::allocbuf(t_count);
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

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringList_ptr& _obj) {
  _obj = new itransport::StringList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_StringList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_StringList_AliasHelper(const itransport::StringList& _val);
    _itransport_StringList_AliasHelper(itransport::StringList *_val);
    _itransport_StringList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_StringList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_StringList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::StringList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_StringList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_StringList_AliasHelper*)helper;
      return (_itransport_StringList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_StringList_AliasHelper(tc);
    };

  private:
    itransport::StringList* _data;
    static const char* _helper_info;
};

_itransport_StringList_AliasHelper::_itransport_StringList_AliasHelper(const itransport::StringList& _val)
  : VISAnyHelper(itransport::_tc_StringList_get()),
    _data(new itransport::StringList(_val)) {}

_itransport_StringList_AliasHelper::_itransport_StringList_AliasHelper(itransport::StringList *_val)
  : VISAnyHelper(itransport::_tc_StringList_get()), _data(_val) {}

_itransport_StringList_AliasHelper::_itransport_StringList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_StringList_get()),
    _data(new itransport::StringList()) {}

_itransport_StringList_AliasHelper::~_itransport_StringList_AliasHelper() { delete _data; }

const char* _itransport_StringList_AliasHelper::_helper_info = "itransport::StringList";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::StringList& _val) {
  _a.replace(new _itransport_StringList_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::StringList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_StringList_get()))
    return (::CORBA::Boolean)0;
  _itransport_StringList_AliasHelper* helper = _itransport_StringList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::StringList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

itransport::StringList::Sequence_StringList itransport::StringList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::StringList::Sequence_StringList(_tmp, (::CORBA::Boolean)0);)
}

const itransport::StringList::Sequence_StringList itransport::StringList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::StringList*)_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::StringList::Sequence_StringList(_tmp, (::CORBA::Boolean) 0);)
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::StringList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_StringList = _tc_StringList_get();
}
::CORBA::TypeCode_ptr itransport::_tc_StringList_get() {
  if(itransport::_tc_StringList) return itransport::_tc_StringList;

  static VISBoundContentTypeCode m__tc_StringList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_string_get());
  VISAnyHelperManager::add(&m__tc_StringList_elem,
                           _itransport_StringList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_StringList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/StringList:1.0",
   "StringList", &m__tc_StringList_elem);
  return &s__tc_StringList;
}
