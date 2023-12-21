/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "ifm_simIDL_c.h"

#if defined(MSVCNEWDLL_BUG)
void *itransport::sim::SIMIRList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::sim::SIMIRList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::structSIMIR* itransport::sim::SIMIRList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::structSIMIR[_nelems];
  }
  return (::itransport::structSIMIR *)NULL;
}

void itransport::sim::SIMIRList::freebuf(::itransport::structSIMIR *_data) {
  if (_data)
    delete[] _data;
}

itransport::sim::SIMIRList::SIMIRList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::sim::SIMIRList::SIMIRList(::CORBA::ULong _max,
                                      ::CORBA::ULong _len,
                                      ::itransport::structSIMIR *_data,
                                      ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::sim::SIMIRList::SIMIRList(const itransport::sim::SIMIRList& _seq) {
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

itransport::sim::SIMIRList::~SIMIRList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::sim::SIMIRList& itransport::sim::SIMIRList::operator=(const itransport::sim::SIMIRList& _seq) {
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

void itransport::sim::SIMIRList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::structSIMIR *temp = allocbuf(_newlen);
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

void itransport::sim::SIMIRList::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         structSIMIR *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::structSIMIR *itransport::sim::SIMIRList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::structSIMIR*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::structSIMIR* itransport::sim::SIMIRList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::structSIMIR*)(void*)_contents;
}

::itransport::structSIMIR& itransport::sim::SIMIRList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structSIMIR *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::structSIMIR& itransport::sim::SIMIRList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::structSIMIR *_null = 0; return (const ::itransport::structSIMIR&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::structSIMIR*)(void*)&_contents[_index];
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::sim::SIMIRList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::sim::SIMIRList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRList_ptr& _obj) {
  _obj = new itransport::sim::SIMIRList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_sim_SIMIRList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_sim_SIMIRList_AliasHelper(const itransport::sim::SIMIRList& _val);
    _itransport_sim_SIMIRList_AliasHelper(itransport::sim::SIMIRList *_val);
    _itransport_sim_SIMIRList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_sim_SIMIRList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_sim_SIMIRList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::sim::SIMIRList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_sim_SIMIRList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_sim_SIMIRList_AliasHelper*)helper;
      return (_itransport_sim_SIMIRList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_sim_SIMIRList_AliasHelper(tc);
    };

  private:
    itransport::sim::SIMIRList* _data;
    static const char* _helper_info;
};

_itransport_sim_SIMIRList_AliasHelper::_itransport_sim_SIMIRList_AliasHelper(const itransport::sim::SIMIRList& _val)
  : VISAnyHelper(itransport::sim::_tc_SIMIRList_get()),
    _data(new itransport::sim::SIMIRList(_val)) {}

_itransport_sim_SIMIRList_AliasHelper::_itransport_sim_SIMIRList_AliasHelper(itransport::sim::SIMIRList *_val)
  : VISAnyHelper(itransport::sim::_tc_SIMIRList_get()), _data(_val) {}

_itransport_sim_SIMIRList_AliasHelper::_itransport_sim_SIMIRList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::sim::_tc_SIMIRList_get()),
    _data(new itransport::sim::SIMIRList()) {}

_itransport_sim_SIMIRList_AliasHelper::~_itransport_sim_SIMIRList_AliasHelper() { delete _data; }

const char* _itransport_sim_SIMIRList_AliasHelper::_helper_info = "itransport::sim::SIMIRList";

void itransport::sim::_insert_into_any(::CORBA::Any& _a, const itransport::sim::SIMIRList& _val) {
  _a.replace(new _itransport_sim_SIMIRList_AliasHelper(_val));
}

::CORBA::Boolean itransport::sim::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::SIMIRList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::sim::_tc_SIMIRList_get()))
    return (::CORBA::Boolean)0;
  _itransport_sim_SIMIRList_AliasHelper* helper = _itransport_sim_SIMIRList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::sim::SIMIRList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::structSIMIR& itransport::sim::SIMIRList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::sim::SIMIRList _tmp;
  return _tmp[_index];
}

const ::itransport::structSIMIR& itransport::sim::SIMIRList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::sim::SIMIRList*)_ptr)[_index];
  static const itransport::sim::SIMIRList _tmp;
  return _tmp[_index];
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::sim::SIMIRList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace sim{ 
  ::CORBA::TypeCode_ptr _tc_SIMIRList = _tc_SIMIRList_get();
}}
::CORBA::TypeCode_ptr itransport::sim::_tc_SIMIRList_get() {
  if(itransport::sim::_tc_SIMIRList) return itransport::sim::_tc_SIMIRList;

  static VISBoundContentTypeCode m__tc_SIMIRList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_structSIMIR_get());
  VISAnyHelperManager::add(&m__tc_SIMIRList_elem,
                           _itransport_sim_SIMIRList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SIMIRList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/sim/SIMIRList:1.0",
   "SIMIRList", &m__tc_SIMIRList_elem);
  return &s__tc_SIMIRList;
}
class  _itransport_sim_structSIMIRIP_Helper : public VISAnyHelper {
  public:
    _itransport_sim_structSIMIRIP_Helper(const itransport::sim::structSIMIRIP& _val);
    _itransport_sim_structSIMIRIP_Helper(itransport::sim::structSIMIRIP *_val);
    _itransport_sim_structSIMIRIP_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_sim_structSIMIRIP_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_sim_structSIMIRIP_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::sim::structSIMIRIP); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_sim_structSIMIRIP_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_sim_structSIMIRIP_Helper*)helper;
      return (_itransport_sim_structSIMIRIP_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_sim_structSIMIRIP_Helper(tc);
    };

  private:
    itransport::sim::structSIMIRIP* _data;
    static const char* _helper_info;
};

_itransport_sim_structSIMIRIP_Helper::_itransport_sim_structSIMIRIP_Helper(const itransport::sim::structSIMIRIP& _val)
  : VISAnyHelper(itransport::sim::_tc_structSIMIRIP_get()),
    _data(new itransport::sim::structSIMIRIP(_val)) {}

_itransport_sim_structSIMIRIP_Helper::_itransport_sim_structSIMIRIP_Helper(itransport::sim::structSIMIRIP *_val)
  : VISAnyHelper(itransport::sim::_tc_structSIMIRIP_get()), _data(_val) {}

_itransport_sim_structSIMIRIP_Helper::_itransport_sim_structSIMIRIP_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::sim::_tc_structSIMIRIP_get()),
    _data(new itransport::sim::structSIMIRIP()) {}

_itransport_sim_structSIMIRIP_Helper::~_itransport_sim_structSIMIRIP_Helper() { delete _data; }

const char* _itransport_sim_structSIMIRIP_Helper::_helper_info = "itransport::sim::structSIMIRIP";

void itransport::sim::_insert_into_any(::CORBA::Any& _a, const itransport::sim::structSIMIRIP& _val) {
  _a.replace(new _itransport_sim_structSIMIRIP_Helper(_val));
}

::CORBA::Boolean itransport::sim::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::structSIMIRIP& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::sim::_tc_structSIMIRIP_get()))
    return (::CORBA::Boolean)0;
  _itransport_sim_structSIMIRIP_Helper* helper = _itransport_sim_structSIMIRIP_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::sim::structSIMIRIP*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace sim{ 
  ::CORBA::TypeCode_ptr _tc_structSIMIRIP = _tc_structSIMIRIP_get();
}}
::CORBA::TypeCode_ptr itransport::sim::_tc_structSIMIRIP_get() {
  if(itransport::sim::_tc_structSIMIRIP) return itransport::sim::_tc_structSIMIRIP;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/sim/structSIMIRIP:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_structSIMIRIP(2);
  m__tc_structSIMIRIP.length(2);

  m__tc_structSIMIRIP[0].name = (const char*)"ir_id";
  m__tc_structSIMIRIP[0].type = CORBA::_tc_long_get();
  m__tc_structSIMIRIP[1].name = (const char*)"ifm_ip";
  m__tc_structSIMIRIP[1].type = ::itransport::_tc_IPCmdList_get();

  static VISNamedContainerTypeCode s__tc_structSIMIRIP(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/sim/structSIMIRIP:1.0", "structSIMIRIP",
    &m__tc_structSIMIRIP);

  VISAnyHelperManager::add(&s__tc_structSIMIRIP, _itransport_sim_structSIMIRIP_Helper::factory);

  s_init = 0;
  itransport::sim::_tc_structSIMIRIP = &s__tc_structSIMIRIP;
  return itransport::sim::_tc_structSIMIRIP;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::sim::structSIMIRIP::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::sim::structSIMIRIP::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::structSIMIRIP& _s) {
    _strm << _s.ir_id;

    _strm << _s.ifm_ip;

  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::structSIMIRIP& _s) {
    _strm >> _s.ir_id;

    _strm >> _s.ifm_ip;

  return _strm;
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::structSIMIRIP* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::structSIMIRIP*& _obj) {
  _obj = new itransport::sim::structSIMIRIP();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::structSIMIRIP_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::structSIMIRIP_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::sim::structSIMIRIP;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::sim::structSIMIRIP_var& itransport::sim::structSIMIRIP_var::operator=(itransport::sim::structSIMIRIP* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::sim::structSIMIRIP_var& itransport::sim::structSIMIRIP_var::operator=(const itransport::sim::structSIMIRIP_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::sim::structSIMIRIP(*_var._ptr) : 
  (itransport::sim::structSIMIRIP*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::sim::SIMIRIPList::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::sim::SIMIRIPList::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::sim::structSIMIRIP* itransport::sim::SIMIRIPList::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::sim::structSIMIRIP[_nelems];
  }
  return (::itransport::sim::structSIMIRIP *)NULL;
}

void itransport::sim::SIMIRIPList::freebuf(::itransport::sim::structSIMIRIP *_data) {
  if (_data)
    delete[] _data;
}

itransport::sim::SIMIRIPList::SIMIRIPList(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::sim::SIMIRIPList::SIMIRIPList(::CORBA::ULong _max,
                                          ::CORBA::ULong _len,
                                          ::itransport::sim::structSIMIRIP *_data,
                                          ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::sim::SIMIRIPList::SIMIRIPList(const itransport::sim::SIMIRIPList& _seq) {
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

itransport::sim::SIMIRIPList::~SIMIRIPList() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::sim::SIMIRIPList& itransport::sim::SIMIRIPList::operator=(const itransport::sim::SIMIRIPList& _seq) {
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

void itransport::sim::SIMIRIPList::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::sim::structSIMIRIP *temp = allocbuf(_newlen);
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

void itransport::sim::SIMIRIPList::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           structSIMIRIP *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::sim::structSIMIRIP *itransport::sim::SIMIRIPList::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::sim::structSIMIRIP*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::sim::structSIMIRIP* itransport::sim::SIMIRIPList::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::sim::structSIMIRIP*)(void*)_contents;
}

::itransport::sim::structSIMIRIP& itransport::sim::SIMIRIPList::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::sim::structSIMIRIP *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::sim::structSIMIRIP& itransport::sim::SIMIRIPList::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::sim::structSIMIRIP *_null = 0; return (const ::itransport::sim::structSIMIRIP&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::sim::structSIMIRIP*)(void*)&_contents[_index];
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRIPList& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRIPList& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::sim::SIMIRIPList::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::sim::SIMIRIPList::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRIPList* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRIPList_ptr& _obj) {
  _obj = new itransport::sim::SIMIRIPList();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_sim_SIMIRIPList_AliasHelper : public VISAnyHelper {
  public:
    _itransport_sim_SIMIRIPList_AliasHelper(const itransport::sim::SIMIRIPList& _val);
    _itransport_sim_SIMIRIPList_AliasHelper(itransport::sim::SIMIRIPList *_val);
    _itransport_sim_SIMIRIPList_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_sim_SIMIRIPList_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_sim_SIMIRIPList_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::sim::SIMIRIPList); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_sim_SIMIRIPList_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_sim_SIMIRIPList_AliasHelper*)helper;
      return (_itransport_sim_SIMIRIPList_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_sim_SIMIRIPList_AliasHelper(tc);
    };

  private:
    itransport::sim::SIMIRIPList* _data;
    static const char* _helper_info;
};

_itransport_sim_SIMIRIPList_AliasHelper::_itransport_sim_SIMIRIPList_AliasHelper(const itransport::sim::SIMIRIPList& _val)
  : VISAnyHelper(itransport::sim::_tc_SIMIRIPList_get()),
    _data(new itransport::sim::SIMIRIPList(_val)) {}

_itransport_sim_SIMIRIPList_AliasHelper::_itransport_sim_SIMIRIPList_AliasHelper(itransport::sim::SIMIRIPList *_val)
  : VISAnyHelper(itransport::sim::_tc_SIMIRIPList_get()), _data(_val) {}

_itransport_sim_SIMIRIPList_AliasHelper::_itransport_sim_SIMIRIPList_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::sim::_tc_SIMIRIPList_get()),
    _data(new itransport::sim::SIMIRIPList()) {}

_itransport_sim_SIMIRIPList_AliasHelper::~_itransport_sim_SIMIRIPList_AliasHelper() { delete _data; }

const char* _itransport_sim_SIMIRIPList_AliasHelper::_helper_info = "itransport::sim::SIMIRIPList";

void itransport::sim::_insert_into_any(::CORBA::Any& _a, const itransport::sim::SIMIRIPList& _val) {
  _a.replace(new _itransport_sim_SIMIRIPList_AliasHelper(_val));
}

::CORBA::Boolean itransport::sim::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::SIMIRIPList& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::sim::_tc_SIMIRIPList_get()))
    return (::CORBA::Boolean)0;
  _itransport_sim_SIMIRIPList_AliasHelper* helper = _itransport_sim_SIMIRIPList_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::sim::SIMIRIPList*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::sim::structSIMIRIP& itransport::sim::SIMIRIPList_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::sim::SIMIRIPList _tmp;
  return _tmp[_index];
}

const ::itransport::sim::structSIMIRIP& itransport::sim::SIMIRIPList_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::sim::SIMIRIPList*)_ptr)[_index];
  static const itransport::sim::SIMIRIPList _tmp;
  return _tmp[_index];
}

VISostream& itransport::sim::_marshal_in(VISostream& _strm, const itransport::sim::SIMIRIPList_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::sim::_marshal_out(VISistream& _strm, itransport::sim::SIMIRIPList_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::sim::SIMIRIPList;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace sim{ 
  ::CORBA::TypeCode_ptr _tc_SIMIRIPList = _tc_SIMIRIPList_get();
}}
::CORBA::TypeCode_ptr itransport::sim::_tc_SIMIRIPList_get() {
  if(itransport::sim::_tc_SIMIRIPList) return itransport::sim::_tc_SIMIRIPList;

  static VISBoundContentTypeCode m__tc_SIMIRIPList_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::sim::_tc_structSIMIRIP_get());
  VISAnyHelperManager::add(&m__tc_SIMIRIPList_elem,
                           _itransport_sim_SIMIRIPList_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SIMIRIPList(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/sim/SIMIRIPList:1.0", "SIMIRIPList",
   &m__tc_SIMIRIPList_elem);
  return &s__tc_SIMIRIPList;
}

itransport::sim::corba::IFM_SIM_ptr itransport::sim::corba::IFM_SIM_var::_duplicate(itransport::sim::corba::IFM_SIM_ptr _p) {
  return itransport::sim::corba::IFM_SIM::_duplicate(_p);
}

void
itransport::sim::corba::IFM_SIM_var::_release(itransport::sim::corba::IFM_SIM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_p);
}

itransport::sim::corba::IFM_SIM_var::IFM_SIM_var()
  : _ptr(itransport::sim::corba::IFM_SIM::_nil()) {}

itransport::sim::corba::IFM_SIM_var::IFM_SIM_var(itransport::sim::corba::IFM_SIM_ptr _p)
  : _ptr(_p) {}

itransport::sim::corba::IFM_SIM_var::IFM_SIM_var(const itransport::sim::corba::IFM_SIM_var& _var)
  : _ptr(itransport::sim::corba::IFM_SIM::_duplicate((itransport::sim::corba::IFM_SIM_ptr) _var)) {}

itransport::sim::corba::IFM_SIM_var::~IFM_SIM_var() {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
}

itransport::sim::corba::IFM_SIM_var&
itransport::sim::corba::IFM_SIM_var::operator=(const itransport::sim::corba::IFM_SIM_var& _var) {
    _release(_ptr);
    _ptr = _duplicate(_var._ptr);
    return *this;
}

itransport::sim::corba::IFM_SIM_var&
itransport::sim::corba::IFM_SIM_var::operator=(itransport::sim::corba::IFM_SIM_ptr _p) {
  ::CORBA::release((::CORBA::Object_ptr)_ptr);
  _ptr = _p;
  return *this;
}

itransport::sim::corba::IFM_SIM_ptr& itransport::sim::corba::IFM_SIM_var::out() {
  _release(_ptr);
  _ptr = (itransport::sim::corba::IFM_SIM_ptr)NULL;
  return _ptr;
}

itransport::sim::corba::IFM_SIM_ptr itransport::sim::corba::IFM_SIM_var::_retn() {
  itransport::sim::corba::IFM_SIM_ptr _tmp_ptr = _ptr;
  _ptr = (itransport::sim::corba::IFM_SIM_ptr)NULL;
  return _tmp_ptr;
}

VISistream& itransport::sim::corba::_marshal_out(VISistream& _strm, itransport::sim::corba::IFM_SIM_var& _var) {
  _strm >> _var._ptr;
  return _strm;
}

VISostream& itransport::sim::corba::_marshal_in(VISostream& _strm, const itransport::sim::corba::IFM_SIM_var& _var) {
  _strm << _var._ptr;
  return _strm;
}

void itransport::sim::corba::_insert_into_any(::CORBA::Any& _a, const itransport::sim::corba::IFM_SIM_var& _val) {
  _a <<= _val._ptr;
}

::CORBA::Boolean itransport::sim::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::corba::IFM_SIM_var& _val) {
  return _a >>= _val.out();
}

// idl interface: itransport::sim::corba::IFM_SIM
namespace itransport{ namespace sim{ namespace corba{ 
  ::CORBA::TypeCode_ptr _tc_IFM_SIM = _tc_IFM_SIM_get();
}}}
::CORBA::TypeCode_ptr itransport::sim::corba::_tc_IFM_SIM_get() {
  if(itransport::sim::corba::_tc_IFM_SIM) return itransport::sim::corba::_tc_IFM_SIM;

  static VISNamedTypeCode s__tc_IFM_SIM(
   ::CORBA::tk_objref, (::CORBA::Boolean)1,
   "IDL:itransport/sim/corba/IFM_SIM:1.0", "IFM_SIM");
  return &s__tc_IFM_SIM;
}
void itransport::sim::corba::_insert_into_any(::CORBA::Any& _a, const itransport::sim::corba::IFM_SIM_ptr _val) {
_a <<= (const ::CORBA::Object_ptr)_val;
}

::CORBA::Boolean itransport::sim::corba::_extract_from_any(const ::CORBA::Any& _a, itransport::sim::corba::IFM_SIM_ptr& _val) {
  ::CORBA::Object_var _temp;
  ::CORBA::Boolean _result = (::CORBA::Boolean)0;
  if (_a >>= ::CORBA::Any::to_object(_temp.out())) {
    _val = itransport::sim::corba::IFM_SIM::_narrow(_temp);
    _result = (_val != itransport::sim::corba::IFM_SIM::_nil());
  }
  return _result;
}
itransport::sim::corba::IFM_SIM::IFM_SIM() {}
itransport::sim::corba::IFM_SIM::IFM_SIM(const IFM_SIM& ref) {}
itransport::sim::corba::IFM_SIM::~IFM_SIM() {}

// If dllimport is specified, you might probably want to
// disable these definitions
// disable the const definitions
const VISOps_Info itransport::sim::corba::IFM_SIM_ops::_ops_info("itransport::sim::corba::IFM_SIM_ops");
const VISOps_Info *itransport::sim::corba::IFM_SIM_ops::_desc() { return &_ops_info; }
itransport::sim::corba::IFM_SIM_ops_ptr itransport::sim::corba::IFM_SIM_ops::_downcast(PortableServer::ServantBase* _servant) {
  if (_servant == (PortableServer::ServantBase*)NULL)
    return itransport::sim::corba::IFM_SIM_ops::_nil();
  return (itransport::sim::corba::IFM_SIM_ops_ptr)_servant->_safe_downcast_ops(_ops_info);
}
const ::CORBA::TypeInfo
itransport::sim::corba::IFM_SIM::_class_info("itransport::sim::corba::IFM_SIM",
                                             "IDL:itransport/sim/corba/IFM_SIM:1.0",
                                             NULL,
                                             itransport::sim::corba::IFM_SIM::_factory,
                                             NULL, 0, NULL, 0,
                                             ::CORBA::Object::_desc(), 0L);

const ::CORBA::TypeInfo *itransport::sim::corba::IFM_SIM::_desc() { return &_class_info; }
const ::CORBA::TypeInfo *itransport::sim::corba::IFM_SIM::_type_info() const {
  return &_class_info;
}

VISistream& itransport::sim::corba::_marshal_out(VISistream& _strm, itransport::sim::corba::IFM_SIM_ptr& _obj) {
::CORBA::Object_var _var_obj(_obj);
_var_obj = ::CORBA::Object::_read(_strm, itransport::sim::corba::IFM_SIM::_desc());
   _obj = itransport::sim::corba::IFM_SIM::_narrow(_var_obj);
  return _strm;
}

VISostream& itransport::sim::corba::_marshal_in(VISostream& _strm, const itransport::sim::corba::IFM_SIM_ptr _obj) {
_strm << (::CORBA::Object_ptr)_obj;
  return _strm;
}
void* itransport::sim::corba::IFM_SIM::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _class_info)
    return (void *)this;
  return CORBA_Object::_safe_narrow(_info);
}

::CORBA::Object *itransport::sim::corba::IFM_SIM::_factory() {
  return new itransport::sim::corba::IFM_SIM;
}

itransport::sim::corba::IFM_SIM_ptr itransport::sim::corba::IFM_SIM::_this() {
  return itransport::sim::corba::IFM_SIM::_duplicate(this);
}

itransport::sim::corba::IFM_SIM_ptr itransport::sim::corba::IFM_SIM::_narrow(::CORBA::Object * _obj) {
  if (_obj == itransport::sim::corba::IFM_SIM::_nil())
    return itransport::sim::corba::IFM_SIM::_nil();
  else
    return itransport::sim::corba::IFM_SIM::_duplicate((itransport::sim::corba::IFM_SIM_ptr)_obj->_safe_narrow(_class_info));
}

itransport::sim::corba::IFM_SIM *itransport::sim::corba::IFM_SIM::_bind(const char *_object_name,
                                                                        const char *_host_name,
                                                                        const ::CORBA::BindOptions *_opt,
                                                                        ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
          "IDL:itransport/sim/corba/IFM_SIM:1.0", _object_name, _host_name,
_opt, _orb);
  return IFM_SIM::_narrow(_obj);
}

itransport::sim::corba::IFM_SIM *itransport::sim::corba::IFM_SIM::_bind(const char *_poa_name,
                                                                        const ::CORBA::OctetSequence& _id,
                                                                        const char *_host_name,
                                                                        const ::CORBA::BindOptions *_opt,
                                                                        ::CORBA::ORB_ptr _orb)
{
  VISCLEAR_EXCEP
  ::CORBA::Object_var _obj = ::CORBA::Object::_bind_to_object(
   "IDL:itransport/sim/corba/IFM_SIM:1.0", _poa_name, _id, _host_name, _opt,
   _orb);
  return IFM_SIM::_narrow(_obj);
}
::CORBA::Boolean itransport::sim::corba::IFM_SIM::IS_SIMRequest(::CORBA::Long _arg_req_id ,
                                                                const char* _arg_req_type ,
                                                                ::CORBA::LongLong _arg_start_time ,
                                                                ::CORBA::Long _arg_duration ,
                                                                ::CORBA::Long _arg_Range_length ,
                                                                const char* _arg_linkid_list ,
                                                                const char* _arg_irlength_list ,
                                                                const char* _arg_disttoupnode_list ,
                                                                const char* _arg_zoneid_list ,
                                                                const ::itransport::structSIMIR& _arg_inc ,
                                                                const ::itransport::IPCmdList& _arg_ifm_ip ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("IS_SIMRequest");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::corba::IFM_SIM_ops*  _ifm_sim = itransport::sim::corba::IFM_SIM_ops::_downcast(_servant);
      if (!_ifm_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "IS_SIMRequest");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _ifm_sim->IS_SIMRequest(_arg_req_id , _arg_req_type ,
                                        _arg_start_time , _arg_duration ,
                                        _arg_Range_length , _arg_linkid_list ,
                                        _arg_irlength_list ,
                                        _arg_disttoupnode_list ,
                                        _arg_zoneid_list , _arg_inc ,
                                        _arg_ifm_ip );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "IS_SIMRequest"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "IS_SIMRequest");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("IS_SIMRequest", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_req_id;
    _ostrm << _arg_req_type;
    _ostrm << _arg_start_time;
    _ostrm << _arg_duration;
    _ostrm << _arg_Range_length;
    _ostrm << _arg_linkid_list;
    _ostrm << _arg_irlength_list;
    _ostrm << _arg_disttoupnode_list;
    _ostrm << _arg_zoneid_list;
    _ostrm << _arg_inc;
    _ostrm << _arg_ifm_ip;

    VISTRY {
      _ibuf = _invoke(_obuf);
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

::CORBA::Boolean itransport::sim::corba::IFM_SIM::IS_MSIMRequest(::CORBA::Long _arg_req_id ,
                                                                 const char* _arg_req_type ,
                                                                 ::CORBA::LongLong _arg_start_time ,
                                                                 ::CORBA::Long _arg_duration ,
                                                                 ::CORBA::Long _arg_Range_length ,
                                                                 const char* _arg_linkid_list ,
                                                                 const char* _arg_irlength_list ,
                                                                 const char* _arg_disttoupnode_list ,
                                                                 const char* _arg_zoneid_list ,
                                                                 const ::itransport::sim::SIMIRList& _arg_inc_list ,
                                                                 const ::itransport::sim::SIMIRIPList& _arg_ifm_ip_list ) {
  ::CORBA::Boolean _ret = (::CORBA::Boolean) 0;
  CORBA_MarshalInBuffer_var _ibuf;

  while (1) {
    VISCLEAR_EXCEP 

    if (_is_local()) {
      PortableServer::ServantBase_ptr _servant;
      VISTRY {
        _servant = _preinvoke("IS_MSIMRequest");
      }
      VISCATCH(VISRemarshal, _vis_except) { continue; } 
      VISEND_CATCH

      itransport::sim::corba::IFM_SIM_ops*  _ifm_sim = itransport::sim::corba::IFM_SIM_ops::_downcast(_servant);
      if (!_ifm_sim) {
        if ((PortableServer::ServantBase*)_servant)
          _postinvoke(_servant, "IS_MSIMRequest");
        VISTHROW(::CORBA::BAD_OPERATION());
        VISRETURN(return _ret;)
      }

      VISTRY {
         _ret = _ifm_sim->IS_MSIMRequest(_arg_req_id , _arg_req_type ,
                                         _arg_start_time , _arg_duration ,
                                         _arg_Range_length ,
                                         _arg_linkid_list ,
                                         _arg_irlength_list ,
                                         _arg_disttoupnode_list ,
                                         _arg_zoneid_list , _arg_inc_list ,
                                         _arg_ifm_ip_list );
      }
      VISCATCH_ALL{
        _postinvoke(_servant, "IS_MSIMRequest"); 
        VISTHROW_LAST;
        VISRETURN(return _ret;)
      }
      VISEND_CATCH
      _postinvoke(_servant, "IS_MSIMRequest");
      return _ret;
    }

    ::CORBA::MarshalOutBuffer_var _obuf;
    _obuf = _request("IS_MSIMRequest", 1);
    VISIF_EXCEP(return _ret;)
    VISostream& _ostrm = *VISostream::_downcast(_obuf);
    _ostrm << _arg_req_id;
    _ostrm << _arg_req_type;
    _ostrm << _arg_start_time;
    _ostrm << _arg_duration;
    _ostrm << _arg_Range_length;
    _ostrm << _arg_linkid_list;
    _ostrm << _arg_irlength_list;
    _ostrm << _arg_disttoupnode_list;
    _ostrm << _arg_zoneid_list;
    _ostrm << _arg_inc_list;
    _ostrm << _arg_ifm_ip_list;

    VISTRY {
      _ibuf = _invoke(_obuf);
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

