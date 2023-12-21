/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "itransportIDL_ea_c.h"
class  _itransport_ea_EATrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_ea_EATrafficMeasure_Helper(const itransport::ea::EATrafficMeasure& _val);
    _itransport_ea_EATrafficMeasure_Helper(itransport::ea::EATrafficMeasure *_val);
    _itransport_ea_EATrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EATrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EATrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EATrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EATrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EATrafficMeasure_Helper*)helper;
      return (_itransport_ea_EATrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EATrafficMeasure_Helper(tc);
    };

  private:
    itransport::ea::EATrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_ea_EATrafficMeasure_Helper::_itransport_ea_EATrafficMeasure_Helper(const itransport::ea::EATrafficMeasure& _val)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasure_get()),
    _data(new itransport::ea::EATrafficMeasure(_val)) {}

_itransport_ea_EATrafficMeasure_Helper::_itransport_ea_EATrafficMeasure_Helper(itransport::ea::EATrafficMeasure *_val)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasure_get()), _data(_val) {}

_itransport_ea_EATrafficMeasure_Helper::_itransport_ea_EATrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasure_get()),
    _data(new itransport::ea::EATrafficMeasure()) {}

_itransport_ea_EATrafficMeasure_Helper::~_itransport_ea_EATrafficMeasure_Helper() { delete _data; }

const char* _itransport_ea_EATrafficMeasure_Helper::_helper_info = "itransport::ea::EATrafficMeasure";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EATrafficMeasure& _val) {
  _a.replace(new _itransport_ea_EATrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EATrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EATrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EATrafficMeasure_Helper* helper = _itransport_ea_EATrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EATrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EATrafficMeasure = _tc_EATrafficMeasure_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EATrafficMeasure_get() {
  if(itransport::ea::_tc_EATrafficMeasure) return itransport::ea::_tc_EATrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/EATrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EATrafficMeasure(15);
  m__tc_EATrafficMeasure.length(15);

  m__tc_EATrafficMeasure[0].name = (const char*)"equipId";
  m__tc_EATrafficMeasure[0].type = CORBA::_tc_string_get();
  m__tc_EATrafficMeasure[1].name = (const char*)"linkId";
  m__tc_EATrafficMeasure[1].type = CORBA::_tc_long_get();
  m__tc_EATrafficMeasure[2].name = (const char*)"detTime";
  m__tc_EATrafficMeasure[2].type = CORBA::_tc_longlong_get();
  m__tc_EATrafficMeasure[3].name = (const char*)"laneId";
  m__tc_EATrafficMeasure[3].type = CORBA::_tc_short_get();
  m__tc_EATrafficMeasure[4].name = (const char*)"laneType";
  m__tc_EATrafficMeasure[4].type = CORBA::_tc_short_get();
  m__tc_EATrafficMeasure[5].name = (const char*)"measureType";
  m__tc_EATrafficMeasure[5].type = CORBA::_tc_short_get();
  m__tc_EATrafficMeasure[6].name = (const char*)"averageSpeed";
  m__tc_EATrafficMeasure[6].type = CORBA::_tc_float_get();
  m__tc_EATrafficMeasure[7].name = (const char*)"averageOccupancy";
  m__tc_EATrafficMeasure[7].type = CORBA::_tc_ushort_get();
  m__tc_EATrafficMeasure[8].name = (const char*)"averageHeadway";
  m__tc_EATrafficMeasure[8].type = CORBA::_tc_float_get();
  m__tc_EATrafficMeasure[9].name = (const char*)"volume";
  m__tc_EATrafficMeasure[9].type = CORBA::_tc_ulong_get();
  m__tc_EATrafficMeasure[10].name = (const char*)"classCount1";
  m__tc_EATrafficMeasure[10].type = CORBA::_tc_ushort_get();
  m__tc_EATrafficMeasure[11].name = (const char*)"classCount2";
  m__tc_EATrafficMeasure[11].type = CORBA::_tc_ushort_get();
  m__tc_EATrafficMeasure[12].name = (const char*)"classCount3";
  m__tc_EATrafficMeasure[12].type = CORBA::_tc_ushort_get();
  m__tc_EATrafficMeasure[13].name = (const char*)"classCount4";
  m__tc_EATrafficMeasure[13].type = CORBA::_tc_ushort_get();
  m__tc_EATrafficMeasure[14].name = (const char*)"classCount5";
  m__tc_EATrafficMeasure[14].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_EATrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/EATrafficMeasure:1.0", "EATrafficMeasure",
    &m__tc_EATrafficMeasure);

  VISAnyHelperManager::add(&s__tc_EATrafficMeasure, _itransport_ea_EATrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_EATrafficMeasure = &s__tc_EATrafficMeasure;
  return itransport::ea::_tc_EATrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EATrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EATrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasure& _s) {
    _strm << _s.equipId;

    _strm << _s.linkId;

    _strm << _s.detTime;

    _strm << _s.laneId;

    _strm << _s.laneType;

    _strm << _s.measureType;

    _strm << _s.averageSpeed;

    _strm << _s.averageOccupancy;

    _strm << _s.averageHeadway;

    _strm << _s.volume;

    _strm << _s.classCount1;

    _strm << _s.classCount2;

    _strm << _s.classCount3;

    _strm << _s.classCount4;

    _strm << _s.classCount5;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasure& _s) {
    _strm >> _s.equipId;

    _strm >> _s.linkId;

    _strm >> _s.detTime;

    _strm >> _s.laneId;

    _strm >> _s.laneType;

    _strm >> _s.measureType;

    _strm >> _s.averageSpeed;

    _strm >> _s.averageOccupancy;

    _strm >> _s.averageHeadway;

    _strm >> _s.volume;

    _strm >> _s.classCount1;

    _strm >> _s.classCount2;

    _strm >> _s.classCount3;

    _strm >> _s.classCount4;

    _strm >> _s.classCount5;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasure*& _obj) {
  _obj = new itransport::ea::EATrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EATrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::EATrafficMeasure_var& itransport::ea::EATrafficMeasure_var::operator=(itransport::ea::EATrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::EATrafficMeasure_var& itransport::ea::EATrafficMeasure_var::operator=(const itransport::ea::EATrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::EATrafficMeasure(*_var._ptr) : 
  (itransport::ea::EATrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EATrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EATrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::EATrafficMeasure* itransport::ea::EATrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::EATrafficMeasure[_nelems];
  }
  return (::itransport::ea::EATrafficMeasure *)NULL;
}

void itransport::ea::EATrafficMeasureSeq::freebuf(::itransport::ea::EATrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::EATrafficMeasureSeq::EATrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::EATrafficMeasureSeq::EATrafficMeasureSeq(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         ::itransport::ea::EATrafficMeasure *_data,
                                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::EATrafficMeasureSeq::EATrafficMeasureSeq(const itransport::ea::EATrafficMeasureSeq& _seq) {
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

itransport::ea::EATrafficMeasureSeq::~EATrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::EATrafficMeasureSeq& itransport::ea::EATrafficMeasureSeq::operator=(const itransport::ea::EATrafficMeasureSeq& _seq) {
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

void itransport::ea::EATrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::EATrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::ea::EATrafficMeasureSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  EATrafficMeasure *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::EATrafficMeasure *itransport::ea::EATrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::EATrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::EATrafficMeasure* itransport::ea::EATrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::EATrafficMeasure*)(void*)_contents;
}

::itransport::ea::EATrafficMeasure& itransport::ea::EATrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EATrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::EATrafficMeasure& itransport::ea::EATrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EATrafficMeasure *_null = 0; return (const ::itransport::ea::EATrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::EATrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::EATrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::EATrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::ea::EATrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_EATrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_EATrafficMeasureSeq_AliasHelper(const itransport::ea::EATrafficMeasureSeq& _val);
    _itransport_ea_EATrafficMeasureSeq_AliasHelper(itransport::ea::EATrafficMeasureSeq *_val);
    _itransport_ea_EATrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EATrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EATrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EATrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EATrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EATrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_ea_EATrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EATrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::EATrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_EATrafficMeasureSeq_AliasHelper::_itransport_ea_EATrafficMeasureSeq_AliasHelper(const itransport::ea::EATrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasureSeq_get()),
    _data(new itransport::ea::EATrafficMeasureSeq(_val)) {}

_itransport_ea_EATrafficMeasureSeq_AliasHelper::_itransport_ea_EATrafficMeasureSeq_AliasHelper(itransport::ea::EATrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasureSeq_get()), _data(_val) {}

_itransport_ea_EATrafficMeasureSeq_AliasHelper::_itransport_ea_EATrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EATrafficMeasureSeq_get()),
    _data(new itransport::ea::EATrafficMeasureSeq()) {}

_itransport_ea_EATrafficMeasureSeq_AliasHelper::~_itransport_ea_EATrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_EATrafficMeasureSeq_AliasHelper::_helper_info = "itransport::ea::EATrafficMeasureSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EATrafficMeasureSeq& _val) {
  _a.replace(new _itransport_ea_EATrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EATrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EATrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EATrafficMeasureSeq_AliasHelper* helper = _itransport_ea_EATrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EATrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::EATrafficMeasure& itransport::ea::EATrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::EATrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::EATrafficMeasure& itransport::ea::EATrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::EATrafficMeasureSeq*)_ptr)[_index];
  static const itransport::ea::EATrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EATrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EATrafficMeasureSeq = _tc_EATrafficMeasureSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EATrafficMeasureSeq_get() {
  if(itransport::ea::_tc_EATrafficMeasureSeq) return itransport::ea::_tc_EATrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_EATrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_EATrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_EATrafficMeasureSeq_elem,
                           _itransport_ea_EATrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EATrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/EATrafficMeasureSeq:1.0", "EATrafficMeasureSeq",
   &m__tc_EATrafficMeasureSeq_elem);
  return &s__tc_EATrafficMeasureSeq;
}
class  _itransport_ea_EAAdjustedSpeedData_Helper : public VISAnyHelper {
  public:
    _itransport_ea_EAAdjustedSpeedData_Helper(const itransport::ea::EAAdjustedSpeedData& _val);
    _itransport_ea_EAAdjustedSpeedData_Helper(itransport::ea::EAAdjustedSpeedData *_val);
    _itransport_ea_EAAdjustedSpeedData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EAAdjustedSpeedData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EAAdjustedSpeedData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EAAdjustedSpeedData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EAAdjustedSpeedData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EAAdjustedSpeedData_Helper*)helper;
      return (_itransport_ea_EAAdjustedSpeedData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EAAdjustedSpeedData_Helper(tc);
    };

  private:
    itransport::ea::EAAdjustedSpeedData* _data;
    static const char* _helper_info;
};

_itransport_ea_EAAdjustedSpeedData_Helper::_itransport_ea_EAAdjustedSpeedData_Helper(const itransport::ea::EAAdjustedSpeedData& _val)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedData_get()),
    _data(new itransport::ea::EAAdjustedSpeedData(_val)) {}

_itransport_ea_EAAdjustedSpeedData_Helper::_itransport_ea_EAAdjustedSpeedData_Helper(itransport::ea::EAAdjustedSpeedData *_val)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedData_get()), _data(_val) {}

_itransport_ea_EAAdjustedSpeedData_Helper::_itransport_ea_EAAdjustedSpeedData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedData_get()),
    _data(new itransport::ea::EAAdjustedSpeedData()) {}

_itransport_ea_EAAdjustedSpeedData_Helper::~_itransport_ea_EAAdjustedSpeedData_Helper() { delete _data; }

const char* _itransport_ea_EAAdjustedSpeedData_Helper::_helper_info = "itransport::ea::EAAdjustedSpeedData";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EAAdjustedSpeedData& _val) {
  _a.replace(new _itransport_ea_EAAdjustedSpeedData_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EAAdjustedSpeedData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EAAdjustedSpeedData_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EAAdjustedSpeedData_Helper* helper = _itransport_ea_EAAdjustedSpeedData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EAAdjustedSpeedData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedData = _tc_EAAdjustedSpeedData_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EAAdjustedSpeedData_get() {
  if(itransport::ea::_tc_EAAdjustedSpeedData) return itransport::ea::_tc_EAAdjustedSpeedData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/EAAdjustedSpeedData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EAAdjustedSpeedData(5);
  m__tc_EAAdjustedSpeedData.length(5);

  m__tc_EAAdjustedSpeedData[0].name = (const char*)"equipID";
  m__tc_EAAdjustedSpeedData[0].type = CORBA::_tc_string_get();
  m__tc_EAAdjustedSpeedData[1].name = (const char*)"linkId";
  m__tc_EAAdjustedSpeedData[1].type = CORBA::_tc_long_get();
  m__tc_EAAdjustedSpeedData[2].name = (const char*)"measureType";
  m__tc_EAAdjustedSpeedData[2].type = CORBA::_tc_short_get();
  m__tc_EAAdjustedSpeedData[3].name = (const char*)"adjustedSpeed";
  m__tc_EAAdjustedSpeedData[3].type = CORBA::_tc_float_get();
  m__tc_EAAdjustedSpeedData[4].name = (const char*)"timestamp";
  m__tc_EAAdjustedSpeedData[4].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_EAAdjustedSpeedData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/EAAdjustedSpeedData:1.0", "EAAdjustedSpeedData",
    &m__tc_EAAdjustedSpeedData);

  VISAnyHelperManager::add(&s__tc_EAAdjustedSpeedData, _itransport_ea_EAAdjustedSpeedData_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_EAAdjustedSpeedData = &s__tc_EAAdjustedSpeedData;
  return itransport::ea::_tc_EAAdjustedSpeedData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EAAdjustedSpeedData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EAAdjustedSpeedData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedData& _s) {
    _strm << _s.equipID;

    _strm << _s.linkId;

    _strm << _s.measureType;

    _strm << _s.adjustedSpeed;

    _strm << _s.timestamp;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedData& _s) {
    _strm >> _s.equipID;

    _strm >> _s.linkId;

    _strm >> _s.measureType;

    _strm >> _s.adjustedSpeed;

    _strm >> _s.timestamp;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedData*& _obj) {
  _obj = new itransport::ea::EAAdjustedSpeedData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EAAdjustedSpeedData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::EAAdjustedSpeedData_var& itransport::ea::EAAdjustedSpeedData_var::operator=(itransport::ea::EAAdjustedSpeedData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::EAAdjustedSpeedData_var& itransport::ea::EAAdjustedSpeedData_var::operator=(const itransport::ea::EAAdjustedSpeedData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::EAAdjustedSpeedData(*_var._ptr) : 
  (itransport::ea::EAAdjustedSpeedData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EAAdjustedSpeedDataSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EAAdjustedSpeedDataSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::EAAdjustedSpeedData* itransport::ea::EAAdjustedSpeedDataSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::EAAdjustedSpeedData[_nelems];
  }
  return (::itransport::ea::EAAdjustedSpeedData *)NULL;
}

void itransport::ea::EAAdjustedSpeedDataSeq::freebuf(::itransport::ea::EAAdjustedSpeedData *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::EAAdjustedSpeedDataSeq::EAAdjustedSpeedDataSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::EAAdjustedSpeedDataSeq::EAAdjustedSpeedDataSeq(::CORBA::ULong _max,
                                                               ::CORBA::ULong _len,
                                                               ::itransport::ea::EAAdjustedSpeedData *_data,
                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::EAAdjustedSpeedDataSeq::EAAdjustedSpeedDataSeq(const itransport::ea::EAAdjustedSpeedDataSeq& _seq) {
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

itransport::ea::EAAdjustedSpeedDataSeq::~EAAdjustedSpeedDataSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::EAAdjustedSpeedDataSeq& itransport::ea::EAAdjustedSpeedDataSeq::operator=(const itransport::ea::EAAdjustedSpeedDataSeq& _seq) {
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

void itransport::ea::EAAdjustedSpeedDataSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::EAAdjustedSpeedData *temp = allocbuf(_newlen);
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

void itransport::ea::EAAdjustedSpeedDataSeq::replace(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     EAAdjustedSpeedData *_data,
                                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::EAAdjustedSpeedData *itransport::ea::EAAdjustedSpeedDataSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::EAAdjustedSpeedData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::EAAdjustedSpeedData* itransport::ea::EAAdjustedSpeedDataSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::EAAdjustedSpeedData*)(void*)_contents;
}

::itransport::ea::EAAdjustedSpeedData& itransport::ea::EAAdjustedSpeedDataSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EAAdjustedSpeedData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::EAAdjustedSpeedData& itransport::ea::EAAdjustedSpeedDataSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EAAdjustedSpeedData *_null = 0; return (const ::itransport::ea::EAAdjustedSpeedData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::EAAdjustedSpeedData*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedDataSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedDataSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::EAAdjustedSpeedDataSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::EAAdjustedSpeedDataSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedDataSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedDataSeq_ptr& _obj) {
  _obj = new itransport::ea::EAAdjustedSpeedDataSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(const itransport::ea::EAAdjustedSpeedDataSeq& _val);
    _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(itransport::ea::EAAdjustedSpeedDataSeq *_val);
    _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EAAdjustedSpeedDataSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper*)helper;
      return (_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::EAAdjustedSpeedDataSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(const itransport::ea::EAAdjustedSpeedDataSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedDataSeq_get()),
    _data(new itransport::ea::EAAdjustedSpeedDataSeq(_val)) {}

_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(itransport::ea::EAAdjustedSpeedDataSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedDataSeq_get()),
    _data(_val) {}

_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EAAdjustedSpeedDataSeq_get()),
    _data(new itransport::ea::EAAdjustedSpeedDataSeq()) {}

_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::~_itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::_helper_info = "itransport::ea::EAAdjustedSpeedDataSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EAAdjustedSpeedDataSeq& _val) {
  _a.replace(new _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EAAdjustedSpeedDataSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EAAdjustedSpeedDataSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper* helper = _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EAAdjustedSpeedDataSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::EAAdjustedSpeedData& itransport::ea::EAAdjustedSpeedDataSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::EAAdjustedSpeedDataSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::EAAdjustedSpeedData& itransport::ea::EAAdjustedSpeedDataSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::EAAdjustedSpeedDataSeq*)_ptr)[_index];
  static const itransport::ea::EAAdjustedSpeedDataSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EAAdjustedSpeedDataSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EAAdjustedSpeedDataSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EAAdjustedSpeedDataSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedDataSeq = _tc_EAAdjustedSpeedDataSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EAAdjustedSpeedDataSeq_get() {
  if(itransport::ea::_tc_EAAdjustedSpeedDataSeq) return itransport::ea::_tc_EAAdjustedSpeedDataSeq;

  static VISBoundContentTypeCode m__tc_EAAdjustedSpeedDataSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_EAAdjustedSpeedData_get());
  VISAnyHelperManager::add(&m__tc_EAAdjustedSpeedDataSeq_elem,
                           _itransport_ea_EAAdjustedSpeedDataSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EAAdjustedSpeedDataSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/EAAdjustedSpeedDataSeq:1.0", "EAAdjustedSpeedDataSeq",
   &m__tc_EAAdjustedSpeedDataSeq_elem);
  return &s__tc_EAAdjustedSpeedDataSeq;
}
class  _itransport_ea_EATravelTimeData_Helper : public VISAnyHelper {
  public:
    _itransport_ea_EATravelTimeData_Helper(const itransport::ea::EATravelTimeData& _val);
    _itransport_ea_EATravelTimeData_Helper(itransport::ea::EATravelTimeData *_val);
    _itransport_ea_EATravelTimeData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EATravelTimeData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EATravelTimeData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EATravelTimeData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EATravelTimeData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EATravelTimeData_Helper*)helper;
      return (_itransport_ea_EATravelTimeData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EATravelTimeData_Helper(tc);
    };

  private:
    itransport::ea::EATravelTimeData* _data;
    static const char* _helper_info;
};

_itransport_ea_EATravelTimeData_Helper::_itransport_ea_EATravelTimeData_Helper(const itransport::ea::EATravelTimeData& _val)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeData_get()),
    _data(new itransport::ea::EATravelTimeData(_val)) {}

_itransport_ea_EATravelTimeData_Helper::_itransport_ea_EATravelTimeData_Helper(itransport::ea::EATravelTimeData *_val)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeData_get()), _data(_val) {}

_itransport_ea_EATravelTimeData_Helper::_itransport_ea_EATravelTimeData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeData_get()),
    _data(new itransport::ea::EATravelTimeData()) {}

_itransport_ea_EATravelTimeData_Helper::~_itransport_ea_EATravelTimeData_Helper() { delete _data; }

const char* _itransport_ea_EATravelTimeData_Helper::_helper_info = "itransport::ea::EATravelTimeData";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EATravelTimeData& _val) {
  _a.replace(new _itransport_ea_EATravelTimeData_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EATravelTimeData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EATravelTimeData_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EATravelTimeData_Helper* helper = _itransport_ea_EATravelTimeData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EATravelTimeData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EATravelTimeData = _tc_EATravelTimeData_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EATravelTimeData_get() {
  if(itransport::ea::_tc_EATravelTimeData) return itransport::ea::_tc_EATravelTimeData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/EATravelTimeData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EATravelTimeData(5);
  m__tc_EATravelTimeData.length(5);

  m__tc_EATravelTimeData[0].name = (const char*)"origin";
  m__tc_EATravelTimeData[0].type = CORBA::_tc_string_get();
  m__tc_EATravelTimeData[1].name = (const char*)"originLinkId";
  m__tc_EATravelTimeData[1].type = CORBA::_tc_long_get();
  m__tc_EATravelTimeData[2].name = (const char*)"destination";
  m__tc_EATravelTimeData[2].type = CORBA::_tc_string_get();
  m__tc_EATravelTimeData[3].name = (const char*)"destLinkId";
  m__tc_EATravelTimeData[3].type = CORBA::_tc_long_get();
  m__tc_EATravelTimeData[4].name = (const char*)"travelTime";
  m__tc_EATravelTimeData[4].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_EATravelTimeData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/EATravelTimeData:1.0", "EATravelTimeData",
    &m__tc_EATravelTimeData);

  VISAnyHelperManager::add(&s__tc_EATravelTimeData, _itransport_ea_EATravelTimeData_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_EATravelTimeData = &s__tc_EATravelTimeData;
  return itransport::ea::_tc_EATravelTimeData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EATravelTimeData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EATravelTimeData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeData& _s) {
    _strm << _s.origin;

    _strm << _s.originLinkId;

    _strm << _s.destination;

    _strm << _s.destLinkId;

    _strm << _s.travelTime;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeData& _s) {
    _strm >> _s.origin;

    _strm >> _s.originLinkId;

    _strm >> _s.destination;

    _strm >> _s.destLinkId;

    _strm >> _s.travelTime;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeData*& _obj) {
  _obj = new itransport::ea::EATravelTimeData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EATravelTimeData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::EATravelTimeData_var& itransport::ea::EATravelTimeData_var::operator=(itransport::ea::EATravelTimeData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::EATravelTimeData_var& itransport::ea::EATravelTimeData_var::operator=(const itransport::ea::EATravelTimeData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::EATravelTimeData(*_var._ptr) : 
  (itransport::ea::EATravelTimeData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EATravelTimeDataSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EATravelTimeDataSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::EATravelTimeData* itransport::ea::EATravelTimeDataSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::EATravelTimeData[_nelems];
  }
  return (::itransport::ea::EATravelTimeData *)NULL;
}

void itransport::ea::EATravelTimeDataSeq::freebuf(::itransport::ea::EATravelTimeData *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::EATravelTimeDataSeq::EATravelTimeDataSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::EATravelTimeDataSeq::EATravelTimeDataSeq(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         ::itransport::ea::EATravelTimeData *_data,
                                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::EATravelTimeDataSeq::EATravelTimeDataSeq(const itransport::ea::EATravelTimeDataSeq& _seq) {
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

itransport::ea::EATravelTimeDataSeq::~EATravelTimeDataSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::EATravelTimeDataSeq& itransport::ea::EATravelTimeDataSeq::operator=(const itransport::ea::EATravelTimeDataSeq& _seq) {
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

void itransport::ea::EATravelTimeDataSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::EATravelTimeData *temp = allocbuf(_newlen);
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

void itransport::ea::EATravelTimeDataSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  EATravelTimeData *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::EATravelTimeData *itransport::ea::EATravelTimeDataSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::EATravelTimeData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::EATravelTimeData* itransport::ea::EATravelTimeDataSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::EATravelTimeData*)(void*)_contents;
}

::itransport::ea::EATravelTimeData& itransport::ea::EATravelTimeDataSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EATravelTimeData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::EATravelTimeData& itransport::ea::EATravelTimeDataSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EATravelTimeData *_null = 0; return (const ::itransport::ea::EATravelTimeData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::EATravelTimeData*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeDataSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeDataSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::EATravelTimeDataSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::EATravelTimeDataSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeDataSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeDataSeq_ptr& _obj) {
  _obj = new itransport::ea::EATravelTimeDataSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_EATravelTimeDataSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_EATravelTimeDataSeq_AliasHelper(const itransport::ea::EATravelTimeDataSeq& _val);
    _itransport_ea_EATravelTimeDataSeq_AliasHelper(itransport::ea::EATravelTimeDataSeq *_val);
    _itransport_ea_EATravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EATravelTimeDataSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EATravelTimeDataSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EATravelTimeDataSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EATravelTimeDataSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EATravelTimeDataSeq_AliasHelper*)helper;
      return (_itransport_ea_EATravelTimeDataSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EATravelTimeDataSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::EATravelTimeDataSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_EATravelTimeDataSeq_AliasHelper::_itransport_ea_EATravelTimeDataSeq_AliasHelper(const itransport::ea::EATravelTimeDataSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeDataSeq_get()),
    _data(new itransport::ea::EATravelTimeDataSeq(_val)) {}

_itransport_ea_EATravelTimeDataSeq_AliasHelper::_itransport_ea_EATravelTimeDataSeq_AliasHelper(itransport::ea::EATravelTimeDataSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeDataSeq_get()), _data(_val) {}

_itransport_ea_EATravelTimeDataSeq_AliasHelper::_itransport_ea_EATravelTimeDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EATravelTimeDataSeq_get()),
    _data(new itransport::ea::EATravelTimeDataSeq()) {}

_itransport_ea_EATravelTimeDataSeq_AliasHelper::~_itransport_ea_EATravelTimeDataSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_EATravelTimeDataSeq_AliasHelper::_helper_info = "itransport::ea::EATravelTimeDataSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EATravelTimeDataSeq& _val) {
  _a.replace(new _itransport_ea_EATravelTimeDataSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EATravelTimeDataSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EATravelTimeDataSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EATravelTimeDataSeq_AliasHelper* helper = _itransport_ea_EATravelTimeDataSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EATravelTimeDataSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::EATravelTimeData& itransport::ea::EATravelTimeDataSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::EATravelTimeDataSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::EATravelTimeData& itransport::ea::EATravelTimeDataSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::EATravelTimeDataSeq*)_ptr)[_index];
  static const itransport::ea::EATravelTimeDataSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EATravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EATravelTimeDataSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EATravelTimeDataSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EATravelTimeDataSeq = _tc_EATravelTimeDataSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EATravelTimeDataSeq_get() {
  if(itransport::ea::_tc_EATravelTimeDataSeq) return itransport::ea::_tc_EATravelTimeDataSeq;

  static VISBoundContentTypeCode m__tc_EATravelTimeDataSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_EATravelTimeData_get());
  VISAnyHelperManager::add(&m__tc_EATravelTimeDataSeq_elem,
                           _itransport_ea_EATravelTimeDataSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EATravelTimeDataSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/EATravelTimeDataSeq:1.0", "EATravelTimeDataSeq",
   &m__tc_EATravelTimeDataSeq_elem);
  return &s__tc_EATravelTimeDataSeq;
}
class  _itransport_ea_PGSInfoData_Helper : public VISAnyHelper {
  public:
    _itransport_ea_PGSInfoData_Helper(const itransport::ea::PGSInfoData& _val);
    _itransport_ea_PGSInfoData_Helper(itransport::ea::PGSInfoData *_val);
    _itransport_ea_PGSInfoData_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_PGSInfoData_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_PGSInfoData_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::PGSInfoData); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_PGSInfoData_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_PGSInfoData_Helper*)helper;
      return (_itransport_ea_PGSInfoData_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_PGSInfoData_Helper(tc);
    };

  private:
    itransport::ea::PGSInfoData* _data;
    static const char* _helper_info;
};

_itransport_ea_PGSInfoData_Helper::_itransport_ea_PGSInfoData_Helper(const itransport::ea::PGSInfoData& _val)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoData_get()),
    _data(new itransport::ea::PGSInfoData(_val)) {}

_itransport_ea_PGSInfoData_Helper::_itransport_ea_PGSInfoData_Helper(itransport::ea::PGSInfoData *_val)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoData_get()), _data(_val) {}

_itransport_ea_PGSInfoData_Helper::_itransport_ea_PGSInfoData_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoData_get()),
    _data(new itransport::ea::PGSInfoData()) {}

_itransport_ea_PGSInfoData_Helper::~_itransport_ea_PGSInfoData_Helper() { delete _data; }

const char* _itransport_ea_PGSInfoData_Helper::_helper_info = "itransport::ea::PGSInfoData";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::PGSInfoData& _val) {
  _a.replace(new _itransport_ea_PGSInfoData_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::PGSInfoData& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_PGSInfoData_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_PGSInfoData_Helper* helper = _itransport_ea_PGSInfoData_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::PGSInfoData*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_PGSInfoData = _tc_PGSInfoData_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_PGSInfoData_get() {
  if(itransport::ea::_tc_PGSInfoData) return itransport::ea::_tc_PGSInfoData;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/PGSInfoData:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_PGSInfoData(7);
  m__tc_PGSInfoData.length(7);

  m__tc_PGSInfoData[0].name = (const char*)"cmsID";
  m__tc_PGSInfoData[0].type = CORBA::_tc_string_get();
  m__tc_PGSInfoData[1].name = (const char*)"linkId";
  m__tc_PGSInfoData[1].type = CORBA::_tc_long_get();
  m__tc_PGSInfoData[2].name = (const char*)"area";
  m__tc_PGSInfoData[2].type = CORBA::_tc_string_get();
  m__tc_PGSInfoData[3].name = (const char*)"locationDesc";
  m__tc_PGSInfoData[3].type = CORBA::_tc_string_get();
  m__tc_PGSInfoData[4].name = (const char*)"capacity";
  m__tc_PGSInfoData[4].type = CORBA::_tc_long_get();
  m__tc_PGSInfoData[5].name = (const char*)"avaiLots";
  m__tc_PGSInfoData[5].type = CORBA::_tc_long_get();
  m__tc_PGSInfoData[6].name = (const char*)"detTime";
  m__tc_PGSInfoData[6].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_PGSInfoData(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/PGSInfoData:1.0", "PGSInfoData",
    &m__tc_PGSInfoData);

  VISAnyHelperManager::add(&s__tc_PGSInfoData, _itransport_ea_PGSInfoData_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_PGSInfoData = &s__tc_PGSInfoData;
  return itransport::ea::_tc_PGSInfoData;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::PGSInfoData::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::PGSInfoData::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoData& _s) {
    _strm << _s.cmsID;

    _strm << _s.linkId;

    _strm << _s.area;

    _strm << _s.locationDesc;

    _strm << _s.capacity;

    _strm << _s.avaiLots;

    _strm << _s.detTime;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoData& _s) {
    _strm >> _s.cmsID;

    _strm >> _s.linkId;

    _strm >> _s.area;

    _strm >> _s.locationDesc;

    _strm >> _s.capacity;

    _strm >> _s.avaiLots;

    _strm >> _s.detTime;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoData* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoData*& _obj) {
  _obj = new itransport::ea::PGSInfoData();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoData_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoData_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::PGSInfoData;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::PGSInfoData_var& itransport::ea::PGSInfoData_var::operator=(itransport::ea::PGSInfoData* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::PGSInfoData_var& itransport::ea::PGSInfoData_var::operator=(const itransport::ea::PGSInfoData_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::PGSInfoData(*_var._ptr) : 
  (itransport::ea::PGSInfoData*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::PGSInfoDataSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::PGSInfoDataSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::PGSInfoData* itransport::ea::PGSInfoDataSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::PGSInfoData[_nelems];
  }
  return (::itransport::ea::PGSInfoData *)NULL;
}

void itransport::ea::PGSInfoDataSeq::freebuf(::itransport::ea::PGSInfoData *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::PGSInfoDataSeq::PGSInfoDataSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::PGSInfoDataSeq::PGSInfoDataSeq(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::ea::PGSInfoData *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::PGSInfoDataSeq::PGSInfoDataSeq(const itransport::ea::PGSInfoDataSeq& _seq) {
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

itransport::ea::PGSInfoDataSeq::~PGSInfoDataSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::PGSInfoDataSeq& itransport::ea::PGSInfoDataSeq::operator=(const itransport::ea::PGSInfoDataSeq& _seq) {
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

void itransport::ea::PGSInfoDataSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::PGSInfoData *temp = allocbuf(_newlen);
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

void itransport::ea::PGSInfoDataSeq::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             PGSInfoData *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::PGSInfoData *itransport::ea::PGSInfoDataSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::PGSInfoData*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::PGSInfoData* itransport::ea::PGSInfoDataSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::PGSInfoData*)(void*)_contents;
}

::itransport::ea::PGSInfoData& itransport::ea::PGSInfoDataSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::PGSInfoData *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::PGSInfoData& itransport::ea::PGSInfoDataSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::PGSInfoData *_null = 0; return (const ::itransport::ea::PGSInfoData&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::PGSInfoData*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoDataSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoDataSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::PGSInfoDataSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::PGSInfoDataSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoDataSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoDataSeq_ptr& _obj) {
  _obj = new itransport::ea::PGSInfoDataSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_PGSInfoDataSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_PGSInfoDataSeq_AliasHelper(const itransport::ea::PGSInfoDataSeq& _val);
    _itransport_ea_PGSInfoDataSeq_AliasHelper(itransport::ea::PGSInfoDataSeq *_val);
    _itransport_ea_PGSInfoDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_PGSInfoDataSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_PGSInfoDataSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::PGSInfoDataSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_PGSInfoDataSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_PGSInfoDataSeq_AliasHelper*)helper;
      return (_itransport_ea_PGSInfoDataSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_PGSInfoDataSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::PGSInfoDataSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_PGSInfoDataSeq_AliasHelper::_itransport_ea_PGSInfoDataSeq_AliasHelper(const itransport::ea::PGSInfoDataSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoDataSeq_get()),
    _data(new itransport::ea::PGSInfoDataSeq(_val)) {}

_itransport_ea_PGSInfoDataSeq_AliasHelper::_itransport_ea_PGSInfoDataSeq_AliasHelper(itransport::ea::PGSInfoDataSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoDataSeq_get()), _data(_val) {}

_itransport_ea_PGSInfoDataSeq_AliasHelper::_itransport_ea_PGSInfoDataSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_PGSInfoDataSeq_get()),
    _data(new itransport::ea::PGSInfoDataSeq()) {}

_itransport_ea_PGSInfoDataSeq_AliasHelper::~_itransport_ea_PGSInfoDataSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_PGSInfoDataSeq_AliasHelper::_helper_info = "itransport::ea::PGSInfoDataSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::PGSInfoDataSeq& _val) {
  _a.replace(new _itransport_ea_PGSInfoDataSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::PGSInfoDataSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_PGSInfoDataSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_PGSInfoDataSeq_AliasHelper* helper = _itransport_ea_PGSInfoDataSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::PGSInfoDataSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::PGSInfoData& itransport::ea::PGSInfoDataSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::PGSInfoDataSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::PGSInfoData& itransport::ea::PGSInfoDataSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::PGSInfoDataSeq*)_ptr)[_index];
  static const itransport::ea::PGSInfoDataSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::PGSInfoDataSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::PGSInfoDataSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::PGSInfoDataSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_PGSInfoDataSeq = _tc_PGSInfoDataSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_PGSInfoDataSeq_get() {
  if(itransport::ea::_tc_PGSInfoDataSeq) return itransport::ea::_tc_PGSInfoDataSeq;

  static VISBoundContentTypeCode m__tc_PGSInfoDataSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_PGSInfoData_get());
  VISAnyHelperManager::add(&m__tc_PGSInfoDataSeq_elem,
                           _itransport_ea_PGSInfoDataSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_PGSInfoDataSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/PGSInfoDataSeq:1.0", "PGSInfoDataSeq",
   &m__tc_PGSInfoDataSeq_elem);
  return &s__tc_PGSInfoDataSeq;
}
class  _itransport_ea_EaEqtLinkMappingStruct_Helper : public VISAnyHelper {
  public:
    _itransport_ea_EaEqtLinkMappingStruct_Helper(const itransport::ea::EaEqtLinkMappingStruct& _val);
    _itransport_ea_EaEqtLinkMappingStruct_Helper(itransport::ea::EaEqtLinkMappingStruct *_val);
    _itransport_ea_EaEqtLinkMappingStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EaEqtLinkMappingStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EaEqtLinkMappingStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EaEqtLinkMappingStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EaEqtLinkMappingStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EaEqtLinkMappingStruct_Helper*)helper;
      return (_itransport_ea_EaEqtLinkMappingStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EaEqtLinkMappingStruct_Helper(tc);
    };

  private:
    itransport::ea::EaEqtLinkMappingStruct* _data;
    static const char* _helper_info;
};

_itransport_ea_EaEqtLinkMappingStruct_Helper::_itransport_ea_EaEqtLinkMappingStruct_Helper(const itransport::ea::EaEqtLinkMappingStruct& _val)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStruct_get()),
    _data(new itransport::ea::EaEqtLinkMappingStruct(_val)) {}

_itransport_ea_EaEqtLinkMappingStruct_Helper::_itransport_ea_EaEqtLinkMappingStruct_Helper(itransport::ea::EaEqtLinkMappingStruct *_val)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStruct_get()),
    _data(_val) {}

_itransport_ea_EaEqtLinkMappingStruct_Helper::_itransport_ea_EaEqtLinkMappingStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStruct_get()),
    _data(new itransport::ea::EaEqtLinkMappingStruct()) {}

_itransport_ea_EaEqtLinkMappingStruct_Helper::~_itransport_ea_EaEqtLinkMappingStruct_Helper() { delete _data; }

const char* _itransport_ea_EaEqtLinkMappingStruct_Helper::_helper_info = "itransport::ea::EaEqtLinkMappingStruct";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EaEqtLinkMappingStruct& _val) {
  _a.replace(new _itransport_ea_EaEqtLinkMappingStruct_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EaEqtLinkMappingStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EaEqtLinkMappingStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EaEqtLinkMappingStruct_Helper* helper = _itransport_ea_EaEqtLinkMappingStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EaEqtLinkMappingStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStruct = _tc_EaEqtLinkMappingStruct_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EaEqtLinkMappingStruct_get() {
  if(itransport::ea::_tc_EaEqtLinkMappingStruct) return itransport::ea::_tc_EaEqtLinkMappingStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/EaEqtLinkMappingStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_EaEqtLinkMappingStruct(2);
  m__tc_EaEqtLinkMappingStruct.length(2);

  m__tc_EaEqtLinkMappingStruct[0].name = (const char*)"EQT_ID";
  m__tc_EaEqtLinkMappingStruct[0].type = CORBA::_tc_string_get();
  m__tc_EaEqtLinkMappingStruct[1].name = (const char*)"LINK_ID";
  m__tc_EaEqtLinkMappingStruct[1].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_EaEqtLinkMappingStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/EaEqtLinkMappingStruct:1.0", "EaEqtLinkMappingStruct",
    &m__tc_EaEqtLinkMappingStruct);

  VISAnyHelperManager::add(&s__tc_EaEqtLinkMappingStruct, _itransport_ea_EaEqtLinkMappingStruct_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_EaEqtLinkMappingStruct = &s__tc_EaEqtLinkMappingStruct;
  return itransport::ea::_tc_EaEqtLinkMappingStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EaEqtLinkMappingStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EaEqtLinkMappingStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStruct& _s) {
    _strm << _s.EQT_ID;

    _strm << _s.LINK_ID;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStruct& _s) {
    _strm >> _s.EQT_ID;

    _strm >> _s.LINK_ID;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStruct*& _obj) {
  _obj = new itransport::ea::EaEqtLinkMappingStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EaEqtLinkMappingStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::EaEqtLinkMappingStruct_var& itransport::ea::EaEqtLinkMappingStruct_var::operator=(itransport::ea::EaEqtLinkMappingStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::EaEqtLinkMappingStruct_var& itransport::ea::EaEqtLinkMappingStruct_var::operator=(const itransport::ea::EaEqtLinkMappingStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::EaEqtLinkMappingStruct(*_var._ptr) : 
  (itransport::ea::EaEqtLinkMappingStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::EaEqtLinkMappingStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::EaEqtLinkMappingStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::EaEqtLinkMappingStruct* itransport::ea::EaEqtLinkMappingStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::EaEqtLinkMappingStruct[_nelems];
  }
  return (::itransport::ea::EaEqtLinkMappingStruct *)NULL;
}

void itransport::ea::EaEqtLinkMappingStructSeq::freebuf(::itransport::ea::EaEqtLinkMappingStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::EaEqtLinkMappingStructSeq::EaEqtLinkMappingStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::EaEqtLinkMappingStructSeq::EaEqtLinkMappingStructSeq(::CORBA::ULong _max,
                                                                     ::CORBA::ULong _len,
                                                                     ::itransport::ea::EaEqtLinkMappingStruct *_data,
                                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::EaEqtLinkMappingStructSeq::EaEqtLinkMappingStructSeq(const itransport::ea::EaEqtLinkMappingStructSeq& _seq) {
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

itransport::ea::EaEqtLinkMappingStructSeq::~EaEqtLinkMappingStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::EaEqtLinkMappingStructSeq& itransport::ea::EaEqtLinkMappingStructSeq::operator=(const itransport::ea::EaEqtLinkMappingStructSeq& _seq) {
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

void itransport::ea::EaEqtLinkMappingStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::EaEqtLinkMappingStruct *temp = allocbuf(_newlen);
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

void itransport::ea::EaEqtLinkMappingStructSeq::replace(::CORBA::ULong _max,
                                                        ::CORBA::ULong _len,
                                                        EaEqtLinkMappingStruct *_data,
                                                        ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::EaEqtLinkMappingStruct *itransport::ea::EaEqtLinkMappingStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::EaEqtLinkMappingStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::EaEqtLinkMappingStruct* itransport::ea::EaEqtLinkMappingStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::EaEqtLinkMappingStruct*)(void*)_contents;
}

::itransport::ea::EaEqtLinkMappingStruct& itransport::ea::EaEqtLinkMappingStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EaEqtLinkMappingStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::EaEqtLinkMappingStruct& itransport::ea::EaEqtLinkMappingStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::EaEqtLinkMappingStruct *_null = 0; return (const ::itransport::ea::EaEqtLinkMappingStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::EaEqtLinkMappingStruct*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::EaEqtLinkMappingStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::EaEqtLinkMappingStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStructSeq_ptr& _obj) {
  _obj = new itransport::ea::EaEqtLinkMappingStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(const itransport::ea::EaEqtLinkMappingStructSeq& _val);
    _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(itransport::ea::EaEqtLinkMappingStructSeq *_val);
    _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::EaEqtLinkMappingStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper*)helper;
      return (_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::EaEqtLinkMappingStructSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(const itransport::ea::EaEqtLinkMappingStructSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStructSeq_get()),
    _data(new itransport::ea::EaEqtLinkMappingStructSeq(_val)) {}

_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(itransport::ea::EaEqtLinkMappingStructSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStructSeq_get()),
    _data(_val) {}

_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_EaEqtLinkMappingStructSeq_get()),
    _data(new itransport::ea::EaEqtLinkMappingStructSeq()) {}

_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::~_itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::_helper_info = "itransport::ea::EaEqtLinkMappingStructSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::EaEqtLinkMappingStructSeq& _val) {
  _a.replace(new _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::EaEqtLinkMappingStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_EaEqtLinkMappingStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper* helper = _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::EaEqtLinkMappingStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::EaEqtLinkMappingStruct& itransport::ea::EaEqtLinkMappingStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::EaEqtLinkMappingStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::EaEqtLinkMappingStruct& itransport::ea::EaEqtLinkMappingStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::EaEqtLinkMappingStructSeq*)_ptr)[_index];
  static const itransport::ea::EaEqtLinkMappingStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::EaEqtLinkMappingStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::EaEqtLinkMappingStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::EaEqtLinkMappingStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStructSeq = _tc_EaEqtLinkMappingStructSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_EaEqtLinkMappingStructSeq_get() {
  if(itransport::ea::_tc_EaEqtLinkMappingStructSeq) return itransport::ea::_tc_EaEqtLinkMappingStructSeq;

  static VISBoundContentTypeCode m__tc_EaEqtLinkMappingStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_EaEqtLinkMappingStruct_get());
  VISAnyHelperManager::add(&m__tc_EaEqtLinkMappingStructSeq_elem,
                           _itransport_ea_EaEqtLinkMappingStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_EaEqtLinkMappingStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/EaEqtLinkMappingStructSeq:1.0",
   "EaEqtLinkMappingStructSeq", &m__tc_EaEqtLinkMappingStructSeq_elem);
  return &s__tc_EaEqtLinkMappingStructSeq;
}
class  _itransport_ea_FusedLinkSpeed_Helper : public VISAnyHelper {
  public:
    _itransport_ea_FusedLinkSpeed_Helper(const itransport::ea::FusedLinkSpeed& _val);
    _itransport_ea_FusedLinkSpeed_Helper(itransport::ea::FusedLinkSpeed *_val);
    _itransport_ea_FusedLinkSpeed_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_FusedLinkSpeed_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_FusedLinkSpeed_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::FusedLinkSpeed); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_FusedLinkSpeed_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_FusedLinkSpeed_Helper*)helper;
      return (_itransport_ea_FusedLinkSpeed_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_FusedLinkSpeed_Helper(tc);
    };

  private:
    itransport::ea::FusedLinkSpeed* _data;
    static const char* _helper_info;
};

_itransport_ea_FusedLinkSpeed_Helper::_itransport_ea_FusedLinkSpeed_Helper(const itransport::ea::FusedLinkSpeed& _val)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeed_get()),
    _data(new itransport::ea::FusedLinkSpeed(_val)) {}

_itransport_ea_FusedLinkSpeed_Helper::_itransport_ea_FusedLinkSpeed_Helper(itransport::ea::FusedLinkSpeed *_val)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeed_get()), _data(_val) {}

_itransport_ea_FusedLinkSpeed_Helper::_itransport_ea_FusedLinkSpeed_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeed_get()),
    _data(new itransport::ea::FusedLinkSpeed()) {}

_itransport_ea_FusedLinkSpeed_Helper::~_itransport_ea_FusedLinkSpeed_Helper() { delete _data; }

const char* _itransport_ea_FusedLinkSpeed_Helper::_helper_info = "itransport::ea::FusedLinkSpeed";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::FusedLinkSpeed& _val) {
  _a.replace(new _itransport_ea_FusedLinkSpeed_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::FusedLinkSpeed& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_FusedLinkSpeed_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_FusedLinkSpeed_Helper* helper = _itransport_ea_FusedLinkSpeed_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::FusedLinkSpeed*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeed = _tc_FusedLinkSpeed_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_FusedLinkSpeed_get() {
  if(itransport::ea::_tc_FusedLinkSpeed) return itransport::ea::_tc_FusedLinkSpeed;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/FusedLinkSpeed:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_FusedLinkSpeed(3);
  m__tc_FusedLinkSpeed.length(3);

  m__tc_FusedLinkSpeed[0].name = (const char*)"linkID";
  m__tc_FusedLinkSpeed[0].type = CORBA::_tc_long_get();
  m__tc_FusedLinkSpeed[1].name = (const char*)"fusedSpeed";
  m__tc_FusedLinkSpeed[1].type = CORBA::_tc_float_get();
  m__tc_FusedLinkSpeed[2].name = (const char*)"timeStamp";
  m__tc_FusedLinkSpeed[2].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_FusedLinkSpeed(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/FusedLinkSpeed:1.0", "FusedLinkSpeed",
    &m__tc_FusedLinkSpeed);

  VISAnyHelperManager::add(&s__tc_FusedLinkSpeed, _itransport_ea_FusedLinkSpeed_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_FusedLinkSpeed = &s__tc_FusedLinkSpeed;
  return itransport::ea::_tc_FusedLinkSpeed;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::FusedLinkSpeed::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::FusedLinkSpeed::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeed& _s) {
    _strm << _s.linkID;

    _strm << _s.fusedSpeed;

    _strm << _s.timeStamp;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeed& _s) {
    _strm >> _s.linkID;

    _strm >> _s.fusedSpeed;

    _strm >> _s.timeStamp;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeed* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeed*& _obj) {
  _obj = new itransport::ea::FusedLinkSpeed();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeed_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeed_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::FusedLinkSpeed;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::FusedLinkSpeed_var& itransport::ea::FusedLinkSpeed_var::operator=(itransport::ea::FusedLinkSpeed* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::FusedLinkSpeed_var& itransport::ea::FusedLinkSpeed_var::operator=(const itransport::ea::FusedLinkSpeed_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::FusedLinkSpeed(*_var._ptr) : 
  (itransport::ea::FusedLinkSpeed*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::FusedLinkSpeedSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::FusedLinkSpeedSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::FusedLinkSpeed* itransport::ea::FusedLinkSpeedSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::FusedLinkSpeed[_nelems];
  }
  return (::itransport::ea::FusedLinkSpeed *)NULL;
}

void itransport::ea::FusedLinkSpeedSeq::freebuf(::itransport::ea::FusedLinkSpeed *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::FusedLinkSpeedSeq::FusedLinkSpeedSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::FusedLinkSpeedSeq::FusedLinkSpeedSeq(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::ea::FusedLinkSpeed *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::FusedLinkSpeedSeq::FusedLinkSpeedSeq(const itransport::ea::FusedLinkSpeedSeq& _seq) {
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

itransport::ea::FusedLinkSpeedSeq::~FusedLinkSpeedSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::FusedLinkSpeedSeq& itransport::ea::FusedLinkSpeedSeq::operator=(const itransport::ea::FusedLinkSpeedSeq& _seq) {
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

void itransport::ea::FusedLinkSpeedSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::FusedLinkSpeed *temp = allocbuf(_newlen);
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

void itransport::ea::FusedLinkSpeedSeq::replace(::CORBA::ULong _max,
                                                ::CORBA::ULong _len,
                                                FusedLinkSpeed *_data,
                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::FusedLinkSpeed *itransport::ea::FusedLinkSpeedSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::FusedLinkSpeed*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::FusedLinkSpeed* itransport::ea::FusedLinkSpeedSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::FusedLinkSpeed*)(void*)_contents;
}

::itransport::ea::FusedLinkSpeed& itransport::ea::FusedLinkSpeedSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::FusedLinkSpeed *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::FusedLinkSpeed& itransport::ea::FusedLinkSpeedSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::FusedLinkSpeed *_null = 0; return (const ::itransport::ea::FusedLinkSpeed&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::FusedLinkSpeed*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeedSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeedSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::FusedLinkSpeedSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::FusedLinkSpeedSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeedSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeedSeq_ptr& _obj) {
  _obj = new itransport::ea::FusedLinkSpeedSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_FusedLinkSpeedSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_FusedLinkSpeedSeq_AliasHelper(const itransport::ea::FusedLinkSpeedSeq& _val);
    _itransport_ea_FusedLinkSpeedSeq_AliasHelper(itransport::ea::FusedLinkSpeedSeq *_val);
    _itransport_ea_FusedLinkSpeedSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_FusedLinkSpeedSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_FusedLinkSpeedSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::FusedLinkSpeedSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_FusedLinkSpeedSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_FusedLinkSpeedSeq_AliasHelper*)helper;
      return (_itransport_ea_FusedLinkSpeedSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_FusedLinkSpeedSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::FusedLinkSpeedSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_FusedLinkSpeedSeq_AliasHelper::_itransport_ea_FusedLinkSpeedSeq_AliasHelper(const itransport::ea::FusedLinkSpeedSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeedSeq_get()),
    _data(new itransport::ea::FusedLinkSpeedSeq(_val)) {}

_itransport_ea_FusedLinkSpeedSeq_AliasHelper::_itransport_ea_FusedLinkSpeedSeq_AliasHelper(itransport::ea::FusedLinkSpeedSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeedSeq_get()), _data(_val) {}

_itransport_ea_FusedLinkSpeedSeq_AliasHelper::_itransport_ea_FusedLinkSpeedSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_FusedLinkSpeedSeq_get()),
    _data(new itransport::ea::FusedLinkSpeedSeq()) {}

_itransport_ea_FusedLinkSpeedSeq_AliasHelper::~_itransport_ea_FusedLinkSpeedSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_FusedLinkSpeedSeq_AliasHelper::_helper_info = "itransport::ea::FusedLinkSpeedSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::FusedLinkSpeedSeq& _val) {
  _a.replace(new _itransport_ea_FusedLinkSpeedSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::FusedLinkSpeedSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_FusedLinkSpeedSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_FusedLinkSpeedSeq_AliasHelper* helper = _itransport_ea_FusedLinkSpeedSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::FusedLinkSpeedSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::FusedLinkSpeed& itransport::ea::FusedLinkSpeedSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::FusedLinkSpeedSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::FusedLinkSpeed& itransport::ea::FusedLinkSpeedSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::FusedLinkSpeedSeq*)_ptr)[_index];
  static const itransport::ea::FusedLinkSpeedSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::FusedLinkSpeedSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::FusedLinkSpeedSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::FusedLinkSpeedSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeedSeq = _tc_FusedLinkSpeedSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_FusedLinkSpeedSeq_get() {
  if(itransport::ea::_tc_FusedLinkSpeedSeq) return itransport::ea::_tc_FusedLinkSpeedSeq;

  static VISBoundContentTypeCode m__tc_FusedLinkSpeedSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_FusedLinkSpeed_get());
  VISAnyHelperManager::add(&m__tc_FusedLinkSpeedSeq_elem,
                           _itransport_ea_FusedLinkSpeedSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_FusedLinkSpeedSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/FusedLinkSpeedSeq:1.0", "FusedLinkSpeedSeq",
   &m__tc_FusedLinkSpeedSeq_elem);
  return &s__tc_FusedLinkSpeedSeq;
}
class  _itransport_ea_TravelTime_Helper : public VISAnyHelper {
  public:
    _itransport_ea_TravelTime_Helper(const itransport::ea::TravelTime& _val);
    _itransport_ea_TravelTime_Helper(itransport::ea::TravelTime *_val);
    _itransport_ea_TravelTime_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_TravelTime_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_TravelTime_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::TravelTime); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_TravelTime_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_TravelTime_Helper*)helper;
      return (_itransport_ea_TravelTime_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_TravelTime_Helper(tc);
    };

  private:
    itransport::ea::TravelTime* _data;
    static const char* _helper_info;
};

_itransport_ea_TravelTime_Helper::_itransport_ea_TravelTime_Helper(const itransport::ea::TravelTime& _val)
  : VISAnyHelper(itransport::ea::_tc_TravelTime_get()),
    _data(new itransport::ea::TravelTime(_val)) {}

_itransport_ea_TravelTime_Helper::_itransport_ea_TravelTime_Helper(itransport::ea::TravelTime *_val)
  : VISAnyHelper(itransport::ea::_tc_TravelTime_get()), _data(_val) {}

_itransport_ea_TravelTime_Helper::_itransport_ea_TravelTime_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_TravelTime_get()),
    _data(new itransport::ea::TravelTime()) {}

_itransport_ea_TravelTime_Helper::~_itransport_ea_TravelTime_Helper() { delete _data; }

const char* _itransport_ea_TravelTime_Helper::_helper_info = "itransport::ea::TravelTime";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::TravelTime& _val) {
  _a.replace(new _itransport_ea_TravelTime_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::TravelTime& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_TravelTime_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_TravelTime_Helper* helper = _itransport_ea_TravelTime_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::TravelTime*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_TravelTime = _tc_TravelTime_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_TravelTime_get() {
  if(itransport::ea::_tc_TravelTime) return itransport::ea::_tc_TravelTime;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/TravelTime:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_TravelTime(5);
  m__tc_TravelTime.length(5);

  m__tc_TravelTime[0].name = (const char*)"ODID";
  m__tc_TravelTime[0].type = CORBA::_tc_long_get();
  m__tc_TravelTime[1].name = (const char*)"travelTimeValue";
  m__tc_TravelTime[1].type = CORBA::_tc_octet_get();
  m__tc_TravelTime[2].name = (const char*)"confidenceLevel";
  m__tc_TravelTime[2].type = CORBA::_tc_octet_get();
  m__tc_TravelTime[3].name = (const char*)"measureType";
  m__tc_TravelTime[3].type = CORBA::_tc_short_get();
  m__tc_TravelTime[4].name = (const char*)"timeStamp";
  m__tc_TravelTime[4].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_TravelTime(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/TravelTime:1.0", "TravelTime",
    &m__tc_TravelTime);

  VISAnyHelperManager::add(&s__tc_TravelTime, _itransport_ea_TravelTime_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_TravelTime = &s__tc_TravelTime;
  return itransport::ea::_tc_TravelTime;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::TravelTime::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::TravelTime::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTime& _s) {
    _strm << _s.ODID;

    _strm << _s.travelTimeValue;

    _strm << _s.confidenceLevel;

    _strm << _s.measureType;

    _strm << _s.timeStamp;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTime& _s) {
    _strm >> _s.ODID;

    _strm >> _s.travelTimeValue;

    _strm >> _s.confidenceLevel;

    _strm >> _s.measureType;

    _strm >> _s.timeStamp;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTime* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTime*& _obj) {
  _obj = new itransport::ea::TravelTime();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTime_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTime_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::TravelTime;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::TravelTime_var& itransport::ea::TravelTime_var::operator=(itransport::ea::TravelTime* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::TravelTime_var& itransport::ea::TravelTime_var::operator=(const itransport::ea::TravelTime_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::TravelTime(*_var._ptr) : 
  (itransport::ea::TravelTime*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::TravelTimeSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::TravelTimeSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::TravelTime* itransport::ea::TravelTimeSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::TravelTime[_nelems];
  }
  return (::itransport::ea::TravelTime *)NULL;
}

void itransport::ea::TravelTimeSeq::freebuf(::itransport::ea::TravelTime *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::TravelTimeSeq::TravelTimeSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::TravelTimeSeq::TravelTimeSeq(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             ::itransport::ea::TravelTime *_data,
                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::TravelTimeSeq::TravelTimeSeq(const itransport::ea::TravelTimeSeq& _seq) {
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

itransport::ea::TravelTimeSeq::~TravelTimeSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::TravelTimeSeq& itransport::ea::TravelTimeSeq::operator=(const itransport::ea::TravelTimeSeq& _seq) {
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

void itransport::ea::TravelTimeSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::TravelTime *temp = allocbuf(_newlen);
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

void itransport::ea::TravelTimeSeq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            TravelTime *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::TravelTime *itransport::ea::TravelTimeSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::TravelTime*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::TravelTime* itransport::ea::TravelTimeSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::TravelTime*)(void*)_contents;
}

::itransport::ea::TravelTime& itransport::ea::TravelTimeSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::TravelTime *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::TravelTime& itransport::ea::TravelTimeSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::TravelTime *_null = 0; return (const ::itransport::ea::TravelTime&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::TravelTime*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTimeSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTimeSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::TravelTimeSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::TravelTimeSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTimeSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTimeSeq_ptr& _obj) {
  _obj = new itransport::ea::TravelTimeSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_TravelTimeSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_TravelTimeSeq_AliasHelper(const itransport::ea::TravelTimeSeq& _val);
    _itransport_ea_TravelTimeSeq_AliasHelper(itransport::ea::TravelTimeSeq *_val);
    _itransport_ea_TravelTimeSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_TravelTimeSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_TravelTimeSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::TravelTimeSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_TravelTimeSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_TravelTimeSeq_AliasHelper*)helper;
      return (_itransport_ea_TravelTimeSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_TravelTimeSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::TravelTimeSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_TravelTimeSeq_AliasHelper::_itransport_ea_TravelTimeSeq_AliasHelper(const itransport::ea::TravelTimeSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_TravelTimeSeq_get()),
    _data(new itransport::ea::TravelTimeSeq(_val)) {}

_itransport_ea_TravelTimeSeq_AliasHelper::_itransport_ea_TravelTimeSeq_AliasHelper(itransport::ea::TravelTimeSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_TravelTimeSeq_get()), _data(_val) {}

_itransport_ea_TravelTimeSeq_AliasHelper::_itransport_ea_TravelTimeSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_TravelTimeSeq_get()),
    _data(new itransport::ea::TravelTimeSeq()) {}

_itransport_ea_TravelTimeSeq_AliasHelper::~_itransport_ea_TravelTimeSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_TravelTimeSeq_AliasHelper::_helper_info = "itransport::ea::TravelTimeSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::TravelTimeSeq& _val) {
  _a.replace(new _itransport_ea_TravelTimeSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::TravelTimeSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_TravelTimeSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_TravelTimeSeq_AliasHelper* helper = _itransport_ea_TravelTimeSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::TravelTimeSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::TravelTime& itransport::ea::TravelTimeSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::TravelTimeSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::TravelTime& itransport::ea::TravelTimeSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::TravelTimeSeq*)_ptr)[_index];
  static const itransport::ea::TravelTimeSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::TravelTimeSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::TravelTimeSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::TravelTimeSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_TravelTimeSeq = _tc_TravelTimeSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_TravelTimeSeq_get() {
  if(itransport::ea::_tc_TravelTimeSeq) return itransport::ea::_tc_TravelTimeSeq;

  static VISBoundContentTypeCode m__tc_TravelTimeSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_TravelTime_get());
  VISAnyHelperManager::add(&m__tc_TravelTimeSeq_elem,
                           _itransport_ea_TravelTimeSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_TravelTimeSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/ea/TravelTimeSeq:1.0", "TravelTimeSeq",
   &m__tc_TravelTimeSeq_elem);
  return &s__tc_TravelTimeSeq;
}
class  _itransport_ea_CMSInfo_Helper : public VISAnyHelper {
  public:
    _itransport_ea_CMSInfo_Helper(const itransport::ea::CMSInfo& _val);
    _itransport_ea_CMSInfo_Helper(itransport::ea::CMSInfo *_val);
    _itransport_ea_CMSInfo_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_CMSInfo_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_CMSInfo_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::CMSInfo); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_CMSInfo_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_CMSInfo_Helper*)helper;
      return (_itransport_ea_CMSInfo_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_CMSInfo_Helper(tc);
    };

  private:
    itransport::ea::CMSInfo* _data;
    static const char* _helper_info;
};

_itransport_ea_CMSInfo_Helper::_itransport_ea_CMSInfo_Helper(const itransport::ea::CMSInfo& _val)
  : VISAnyHelper(itransport::ea::_tc_CMSInfo_get()),
    _data(new itransport::ea::CMSInfo(_val)) {}

_itransport_ea_CMSInfo_Helper::_itransport_ea_CMSInfo_Helper(itransport::ea::CMSInfo *_val)
  : VISAnyHelper(itransport::ea::_tc_CMSInfo_get()), _data(_val) {}

_itransport_ea_CMSInfo_Helper::_itransport_ea_CMSInfo_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_CMSInfo_get()),
    _data(new itransport::ea::CMSInfo()) {}

_itransport_ea_CMSInfo_Helper::~_itransport_ea_CMSInfo_Helper() { delete _data; }

const char* _itransport_ea_CMSInfo_Helper::_helper_info = "itransport::ea::CMSInfo";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::CMSInfo& _val) {
  _a.replace(new _itransport_ea_CMSInfo_Helper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::CMSInfo& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_CMSInfo_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_CMSInfo_Helper* helper = _itransport_ea_CMSInfo_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::CMSInfo*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_CMSInfo = _tc_CMSInfo_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_CMSInfo_get() {
  if(itransport::ea::_tc_CMSInfo) return itransport::ea::_tc_CMSInfo;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ea/CMSInfo:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_CMSInfo(4);
  m__tc_CMSInfo.length(4);

  m__tc_CMSInfo[0].name = (const char*)"cmsID";
  m__tc_CMSInfo[0].type = CORBA::_tc_string_get();
  m__tc_CMSInfo[1].name = (const char*)"capacity";
  m__tc_CMSInfo[1].type = CORBA::_tc_long_get();
  m__tc_CMSInfo[2].name = (const char*)"avaiLots";
  m__tc_CMSInfo[2].type = CORBA::_tc_long_get();
  m__tc_CMSInfo[3].name = (const char*)"detTime";
  m__tc_CMSInfo[3].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_CMSInfo(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ea/CMSInfo:1.0", "CMSInfo",
    &m__tc_CMSInfo);

  VISAnyHelperManager::add(&s__tc_CMSInfo, _itransport_ea_CMSInfo_Helper::factory);

  s_init = 0;
  itransport::ea::_tc_CMSInfo = &s__tc_CMSInfo;
  return itransport::ea::_tc_CMSInfo;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::CMSInfo::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::CMSInfo::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfo& _s) {
    _strm << _s.cmsID;

    _strm << _s.capacity;

    _strm << _s.avaiLots;

    _strm << _s.detTime;

  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfo& _s) {
    _strm >> _s.cmsID;

    _strm >> _s.capacity;

    _strm >> _s.avaiLots;

    _strm >> _s.detTime;

  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfo* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfo*& _obj) {
  _obj = new itransport::ea::CMSInfo();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfo_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfo_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::CMSInfo;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ea::CMSInfo_var& itransport::ea::CMSInfo_var::operator=(itransport::ea::CMSInfo* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ea::CMSInfo_var& itransport::ea::CMSInfo_var::operator=(const itransport::ea::CMSInfo_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ea::CMSInfo(*_var._ptr) : 
  (itransport::ea::CMSInfo*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ea::CMSInfoSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ea::CMSInfoSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::ea::CMSInfo* itransport::ea::CMSInfoSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::ea::CMSInfo[_nelems];
  }
  return (::itransport::ea::CMSInfo *)NULL;
}

void itransport::ea::CMSInfoSeq::freebuf(::itransport::ea::CMSInfo *_data) {
  if (_data)
    delete[] _data;
}

itransport::ea::CMSInfoSeq::CMSInfoSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ea::CMSInfoSeq::CMSInfoSeq(::CORBA::ULong _max,
                                       ::CORBA::ULong _len,
                                       ::itransport::ea::CMSInfo *_data,
                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ea::CMSInfoSeq::CMSInfoSeq(const itransport::ea::CMSInfoSeq& _seq) {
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

itransport::ea::CMSInfoSeq::~CMSInfoSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ea::CMSInfoSeq& itransport::ea::CMSInfoSeq::operator=(const itransport::ea::CMSInfoSeq& _seq) {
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

void itransport::ea::CMSInfoSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::ea::CMSInfo *temp = allocbuf(_newlen);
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

void itransport::ea::CMSInfoSeq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len, CMSInfo *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::ea::CMSInfo *itransport::ea::CMSInfoSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::ea::CMSInfo*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::ea::CMSInfo* itransport::ea::CMSInfoSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::ea::CMSInfo*)(void*)_contents;
}

::itransport::ea::CMSInfo& itransport::ea::CMSInfoSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::CMSInfo *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::ea::CMSInfo& itransport::ea::CMSInfoSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::ea::CMSInfo *_null = 0; return (const ::itransport::ea::CMSInfo&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::ea::CMSInfo*)(void*)&_contents[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfoSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfoSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ea::CMSInfoSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ea::CMSInfoSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfoSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfoSeq_ptr& _obj) {
  _obj = new itransport::ea::CMSInfoSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ea_CMSInfoSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ea_CMSInfoSeq_AliasHelper(const itransport::ea::CMSInfoSeq& _val);
    _itransport_ea_CMSInfoSeq_AliasHelper(itransport::ea::CMSInfoSeq *_val);
    _itransport_ea_CMSInfoSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ea_CMSInfoSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ea_CMSInfoSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ea::CMSInfoSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ea_CMSInfoSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ea_CMSInfoSeq_AliasHelper*)helper;
      return (_itransport_ea_CMSInfoSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ea_CMSInfoSeq_AliasHelper(tc);
    };

  private:
    itransport::ea::CMSInfoSeq* _data;
    static const char* _helper_info;
};

_itransport_ea_CMSInfoSeq_AliasHelper::_itransport_ea_CMSInfoSeq_AliasHelper(const itransport::ea::CMSInfoSeq& _val)
  : VISAnyHelper(itransport::ea::_tc_CMSInfoSeq_get()),
    _data(new itransport::ea::CMSInfoSeq(_val)) {}

_itransport_ea_CMSInfoSeq_AliasHelper::_itransport_ea_CMSInfoSeq_AliasHelper(itransport::ea::CMSInfoSeq *_val)
  : VISAnyHelper(itransport::ea::_tc_CMSInfoSeq_get()), _data(_val) {}

_itransport_ea_CMSInfoSeq_AliasHelper::_itransport_ea_CMSInfoSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::ea::_tc_CMSInfoSeq_get()),
    _data(new itransport::ea::CMSInfoSeq()) {}

_itransport_ea_CMSInfoSeq_AliasHelper::~_itransport_ea_CMSInfoSeq_AliasHelper() { delete _data; }

const char* _itransport_ea_CMSInfoSeq_AliasHelper::_helper_info = "itransport::ea::CMSInfoSeq";

void itransport::ea::_insert_into_any(::CORBA::Any& _a, const itransport::ea::CMSInfoSeq& _val) {
  _a.replace(new _itransport_ea_CMSInfoSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::ea::_extract_from_any(const ::CORBA::Any& _a, itransport::ea::CMSInfoSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::ea::_tc_CMSInfoSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ea_CMSInfoSeq_AliasHelper* helper = _itransport_ea_CMSInfoSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ea::CMSInfoSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::ea::CMSInfo& itransport::ea::CMSInfoSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ea::CMSInfoSeq _tmp;
  return _tmp[_index];
}

const ::itransport::ea::CMSInfo& itransport::ea::CMSInfoSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ea::CMSInfoSeq*)_ptr)[_index];
  static const itransport::ea::CMSInfoSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::ea::_marshal_in(VISostream& _strm, const itransport::ea::CMSInfoSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::ea::_marshal_out(VISistream& _strm, itransport::ea::CMSInfoSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ea::CMSInfoSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ namespace ea{ 
  ::CORBA::TypeCode_ptr _tc_CMSInfoSeq = _tc_CMSInfoSeq_get();
}}
::CORBA::TypeCode_ptr itransport::ea::_tc_CMSInfoSeq_get() {
  if(itransport::ea::_tc_CMSInfoSeq) return itransport::ea::_tc_CMSInfoSeq;

  static VISBoundContentTypeCode m__tc_CMSInfoSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::ea::_tc_CMSInfo_get());
  VISAnyHelperManager::add(&m__tc_CMSInfoSeq_elem,
                           _itransport_ea_CMSInfoSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_CMSInfoSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/ea/CMSInfoSeq:1.0",
   "CMSInfoSeq", &m__tc_CMSInfoSeq_elem);
  return &s__tc_CMSInfoSeq;
}
