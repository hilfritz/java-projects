/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_st_data_c.h"
class  _itransport_STTrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_STTrafficMeasure_Helper(const itransport::STTrafficMeasure& _val);
    _itransport_STTrafficMeasure_Helper(itransport::STTrafficMeasure *_val);
    _itransport_STTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_STTrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_STTrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::STTrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_STTrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_STTrafficMeasure_Helper*)helper;
      return (_itransport_STTrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_STTrafficMeasure_Helper(tc);
    };

  private:
    itransport::STTrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_STTrafficMeasure_Helper::_itransport_STTrafficMeasure_Helper(const itransport::STTrafficMeasure& _val)
  : VISAnyHelper(itransport::_tc_STTrafficMeasure_get()),
    _data(new itransport::STTrafficMeasure(_val)) {}

_itransport_STTrafficMeasure_Helper::_itransport_STTrafficMeasure_Helper(itransport::STTrafficMeasure *_val)
  : VISAnyHelper(itransport::_tc_STTrafficMeasure_get()), _data(_val) {}

_itransport_STTrafficMeasure_Helper::_itransport_STTrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_STTrafficMeasure_get()),
    _data(new itransport::STTrafficMeasure()) {}

_itransport_STTrafficMeasure_Helper::~_itransport_STTrafficMeasure_Helper() { delete _data; }

const char* _itransport_STTrafficMeasure_Helper::_helper_info = "itransport::STTrafficMeasure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::STTrafficMeasure& _val) {
  _a.replace(new _itransport_STTrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::STTrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_STTrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_STTrafficMeasure_Helper* helper = _itransport_STTrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::STTrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_STTrafficMeasure = _tc_STTrafficMeasure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_STTrafficMeasure_get() {
  if(itransport::_tc_STTrafficMeasure) return itransport::_tc_STTrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/STTrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_STTrafficMeasure(13);
  m__tc_STTrafficMeasure.length(13);

  m__tc_STTrafficMeasure[0].name = (const char*)"LinkId";
  m__tc_STTrafficMeasure[0].type = CORBA::_tc_long_get();
  m__tc_STTrafficMeasure[1].name = (const char*)"dateTime";
  m__tc_STTrafficMeasure[1].type = CORBA::_tc_longlong_get();
  m__tc_STTrafficMeasure[2].name = (const char*)"laneID";
  m__tc_STTrafficMeasure[2].type = CORBA::_tc_short_get();
  m__tc_STTrafficMeasure[3].name = (const char*)"averageSpeed";
  m__tc_STTrafficMeasure[3].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[4].name = (const char*)"averageOccupancy";
  m__tc_STTrafficMeasure[4].type = CORBA::_tc_float_get();
  m__tc_STTrafficMeasure[5].name = (const char*)"averageHeadway";
  m__tc_STTrafficMeasure[5].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[6].name = (const char*)"totalVolumn";
  m__tc_STTrafficMeasure[6].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[7].name = (const char*)"class1Volumn";
  m__tc_STTrafficMeasure[7].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[8].name = (const char*)"class2Volumn";
  m__tc_STTrafficMeasure[8].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[9].name = (const char*)"class3Volumn";
  m__tc_STTrafficMeasure[9].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[10].name = (const char*)"class4Volumn";
  m__tc_STTrafficMeasure[10].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[11].name = (const char*)"class5Volumn";
  m__tc_STTrafficMeasure[11].type = CORBA::_tc_ushort_get();
  m__tc_STTrafficMeasure[12].name = (const char*)"tunnelID";
  m__tc_STTrafficMeasure[12].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_STTrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/STTrafficMeasure:1.0", "STTrafficMeasure",
    &m__tc_STTrafficMeasure);

  VISAnyHelperManager::add(&s__tc_STTrafficMeasure, _itransport_STTrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::_tc_STTrafficMeasure = &s__tc_STTrafficMeasure;
  return itransport::_tc_STTrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::STTrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::STTrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasure& _s) {
    _strm << _s.LinkId;

    _strm << _s.dateTime;

    _strm << _s.laneID;

    _strm << _s.averageSpeed;

    _strm << _s.averageOccupancy;

    _strm << _s.averageHeadway;

    _strm << _s.totalVolumn;

    _strm << _s.class1Volumn;

    _strm << _s.class2Volumn;

    _strm << _s.class3Volumn;

    _strm << _s.class4Volumn;

    _strm << _s.class5Volumn;

    _strm << _s.tunnelID;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasure& _s) {
    _strm >> _s.LinkId;

    _strm >> _s.dateTime;

    _strm >> _s.laneID;

    _strm >> _s.averageSpeed;

    _strm >> _s.averageOccupancy;

    _strm >> _s.averageHeadway;

    _strm >> _s.totalVolumn;

    _strm >> _s.class1Volumn;

    _strm >> _s.class2Volumn;

    _strm >> _s.class3Volumn;

    _strm >> _s.class4Volumn;

    _strm >> _s.class5Volumn;

    _strm >> _s.tunnelID;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasure*& _obj) {
  _obj = new itransport::STTrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::STTrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::STTrafficMeasure_var& itransport::STTrafficMeasure_var::operator=(itransport::STTrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::STTrafficMeasure_var& itransport::STTrafficMeasure_var::operator=(const itransport::STTrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::STTrafficMeasure(*_var._ptr) : 
  (itransport::STTrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::STTrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::STTrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::STTrafficMeasure* itransport::STTrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::STTrafficMeasure[_nelems];
  }
  return (::itransport::STTrafficMeasure *)NULL;
}

void itransport::STTrafficMeasureSeq::freebuf(::itransport::STTrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::STTrafficMeasureSeq::STTrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::STTrafficMeasureSeq::STTrafficMeasureSeq(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     ::itransport::STTrafficMeasure *_data,
                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::STTrafficMeasureSeq::STTrafficMeasureSeq(const itransport::STTrafficMeasureSeq& _seq) {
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

itransport::STTrafficMeasureSeq::~STTrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::STTrafficMeasureSeq& itransport::STTrafficMeasureSeq::operator=(const itransport::STTrafficMeasureSeq& _seq) {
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

void itransport::STTrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::STTrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::STTrafficMeasureSeq::replace(::CORBA::ULong _max,
                                              ::CORBA::ULong _len,
                                              STTrafficMeasure *_data,
                                              ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::STTrafficMeasure *itransport::STTrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::STTrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::STTrafficMeasure* itransport::STTrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::STTrafficMeasure*)(void*)_contents;
}

::itransport::STTrafficMeasure& itransport::STTrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::STTrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::STTrafficMeasure& itransport::STTrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::STTrafficMeasure *_null = 0; return (const ::itransport::STTrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::STTrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::STTrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::STTrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::STTrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_STTrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_STTrafficMeasureSeq_AliasHelper(const itransport::STTrafficMeasureSeq& _val);
    _itransport_STTrafficMeasureSeq_AliasHelper(itransport::STTrafficMeasureSeq *_val);
    _itransport_STTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_STTrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_STTrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::STTrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_STTrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_STTrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_STTrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_STTrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::STTrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_STTrafficMeasureSeq_AliasHelper::_itransport_STTrafficMeasureSeq_AliasHelper(const itransport::STTrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::_tc_STTrafficMeasureSeq_get()),
    _data(new itransport::STTrafficMeasureSeq(_val)) {}

_itransport_STTrafficMeasureSeq_AliasHelper::_itransport_STTrafficMeasureSeq_AliasHelper(itransport::STTrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::_tc_STTrafficMeasureSeq_get()), _data(_val) {}

_itransport_STTrafficMeasureSeq_AliasHelper::_itransport_STTrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_STTrafficMeasureSeq_get()),
    _data(new itransport::STTrafficMeasureSeq()) {}

_itransport_STTrafficMeasureSeq_AliasHelper::~_itransport_STTrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_STTrafficMeasureSeq_AliasHelper::_helper_info = "itransport::STTrafficMeasureSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::STTrafficMeasureSeq& _val) {
  _a.replace(new _itransport_STTrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::STTrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_STTrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_STTrafficMeasureSeq_AliasHelper* helper = _itransport_STTrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::STTrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::STTrafficMeasure& itransport::STTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::STTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::STTrafficMeasure& itransport::STTrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::STTrafficMeasureSeq*)_ptr)[_index];
  static const itransport::STTrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STTrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::STTrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_STTrafficMeasureSeq = _tc_STTrafficMeasureSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_STTrafficMeasureSeq_get() {
  if(itransport::_tc_STTrafficMeasureSeq) return itransport::_tc_STTrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_STTrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_STTrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_STTrafficMeasureSeq_elem,
                           _itransport_STTrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_STTrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/STTrafficMeasureSeq:1.0", "STTrafficMeasureSeq",
   &m__tc_STTrafficMeasureSeq_elem);
  return &s__tc_STTrafficMeasureSeq;
}
class  _itransport_STEqtStatus_Helper : public VISAnyHelper {
  public:
    _itransport_STEqtStatus_Helper(const itransport::STEqtStatus& _val);
    _itransport_STEqtStatus_Helper(itransport::STEqtStatus *_val);
    _itransport_STEqtStatus_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_STEqtStatus_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_STEqtStatus_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::STEqtStatus); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_STEqtStatus_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_STEqtStatus_Helper*)helper;
      return (_itransport_STEqtStatus_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_STEqtStatus_Helper(tc);
    };

  private:
    itransport::STEqtStatus* _data;
    static const char* _helper_info;
};

_itransport_STEqtStatus_Helper::_itransport_STEqtStatus_Helper(const itransport::STEqtStatus& _val)
  : VISAnyHelper(itransport::_tc_STEqtStatus_get()),
    _data(new itransport::STEqtStatus(_val)) {}

_itransport_STEqtStatus_Helper::_itransport_STEqtStatus_Helper(itransport::STEqtStatus *_val)
  : VISAnyHelper(itransport::_tc_STEqtStatus_get()), _data(_val) {}

_itransport_STEqtStatus_Helper::_itransport_STEqtStatus_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_STEqtStatus_get()),
    _data(new itransport::STEqtStatus()) {}

_itransport_STEqtStatus_Helper::~_itransport_STEqtStatus_Helper() { delete _data; }

const char* _itransport_STEqtStatus_Helper::_helper_info = "itransport::STEqtStatus";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::STEqtStatus& _val) {
  _a.replace(new _itransport_STEqtStatus_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::STEqtStatus& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_STEqtStatus_get()))
    return (::CORBA::Boolean)0;
  _itransport_STEqtStatus_Helper* helper = _itransport_STEqtStatus_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::STEqtStatus*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_STEqtStatus = _tc_STEqtStatus_get();
}
::CORBA::TypeCode_ptr itransport::_tc_STEqtStatus_get() {
  if(itransport::_tc_STEqtStatus) return itransport::_tc_STEqtStatus;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/STEqtStatus:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_STEqtStatus(2);
  m__tc_STEqtStatus.length(2);

  m__tc_STEqtStatus[0].name = (const char*)"eqt_id";
  m__tc_STEqtStatus[0].type = CORBA::_tc_string_get();
  m__tc_STEqtStatus[1].name = (const char*)"detectTime";
  m__tc_STEqtStatus[1].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_STEqtStatus(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/STEqtStatus:1.0", "STEqtStatus",
    &m__tc_STEqtStatus);

  VISAnyHelperManager::add(&s__tc_STEqtStatus, _itransport_STEqtStatus_Helper::factory);

  s_init = 0;
  itransport::_tc_STEqtStatus = &s__tc_STEqtStatus;
  return itransport::_tc_STEqtStatus;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::STEqtStatus::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::STEqtStatus::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatus& _s) {
    _strm << _s.eqt_id;

    _strm << _s.detectTime;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatus& _s) {
    _strm >> _s.eqt_id;

    _strm >> _s.detectTime;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatus* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatus*& _obj) {
  _obj = new itransport::STEqtStatus();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatus_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatus_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::STEqtStatus;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::STEqtStatus_var& itransport::STEqtStatus_var::operator=(itransport::STEqtStatus* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::STEqtStatus_var& itransport::STEqtStatus_var::operator=(const itransport::STEqtStatus_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::STEqtStatus(*_var._ptr) : 
  (itransport::STEqtStatus*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::STEqtStatusSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::STEqtStatusSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::STEqtStatus* itransport::STEqtStatusSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::STEqtStatus[_nelems];
  }
  return (::itransport::STEqtStatus *)NULL;
}

void itransport::STEqtStatusSeq::freebuf(::itransport::STEqtStatus *_data) {
  if (_data)
    delete[] _data;
}

itransport::STEqtStatusSeq::STEqtStatusSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::STEqtStatusSeq::STEqtStatusSeq(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::STEqtStatus *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::STEqtStatusSeq::STEqtStatusSeq(const itransport::STEqtStatusSeq& _seq) {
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

itransport::STEqtStatusSeq::~STEqtStatusSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::STEqtStatusSeq& itransport::STEqtStatusSeq::operator=(const itransport::STEqtStatusSeq& _seq) {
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

void itransport::STEqtStatusSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::STEqtStatus *temp = allocbuf(_newlen);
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

void itransport::STEqtStatusSeq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         STEqtStatus *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::STEqtStatus *itransport::STEqtStatusSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::STEqtStatus*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::STEqtStatus* itransport::STEqtStatusSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::STEqtStatus*)(void*)_contents;
}

::itransport::STEqtStatus& itransport::STEqtStatusSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::STEqtStatus *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::STEqtStatus& itransport::STEqtStatusSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::STEqtStatus *_null = 0; return (const ::itransport::STEqtStatus&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::STEqtStatus*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatusSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatusSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::STEqtStatusSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::STEqtStatusSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatusSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatusSeq_ptr& _obj) {
  _obj = new itransport::STEqtStatusSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_STEqtStatusSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_STEqtStatusSeq_AliasHelper(const itransport::STEqtStatusSeq& _val);
    _itransport_STEqtStatusSeq_AliasHelper(itransport::STEqtStatusSeq *_val);
    _itransport_STEqtStatusSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_STEqtStatusSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_STEqtStatusSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::STEqtStatusSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_STEqtStatusSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_STEqtStatusSeq_AliasHelper*)helper;
      return (_itransport_STEqtStatusSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_STEqtStatusSeq_AliasHelper(tc);
    };

  private:
    itransport::STEqtStatusSeq* _data;
    static const char* _helper_info;
};

_itransport_STEqtStatusSeq_AliasHelper::_itransport_STEqtStatusSeq_AliasHelper(const itransport::STEqtStatusSeq& _val)
  : VISAnyHelper(itransport::_tc_STEqtStatusSeq_get()),
    _data(new itransport::STEqtStatusSeq(_val)) {}

_itransport_STEqtStatusSeq_AliasHelper::_itransport_STEqtStatusSeq_AliasHelper(itransport::STEqtStatusSeq *_val)
  : VISAnyHelper(itransport::_tc_STEqtStatusSeq_get()), _data(_val) {}

_itransport_STEqtStatusSeq_AliasHelper::_itransport_STEqtStatusSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_STEqtStatusSeq_get()),
    _data(new itransport::STEqtStatusSeq()) {}

_itransport_STEqtStatusSeq_AliasHelper::~_itransport_STEqtStatusSeq_AliasHelper() { delete _data; }

const char* _itransport_STEqtStatusSeq_AliasHelper::_helper_info = "itransport::STEqtStatusSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::STEqtStatusSeq& _val) {
  _a.replace(new _itransport_STEqtStatusSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::STEqtStatusSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_STEqtStatusSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_STEqtStatusSeq_AliasHelper* helper = _itransport_STEqtStatusSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::STEqtStatusSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::STEqtStatus& itransport::STEqtStatusSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::STEqtStatusSeq _tmp;
  return _tmp[_index];
}

const ::itransport::STEqtStatus& itransport::STEqtStatusSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::STEqtStatusSeq*)_ptr)[_index];
  static const itransport::STEqtStatusSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::STEqtStatusSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::STEqtStatusSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::STEqtStatusSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_STEqtStatusSeq = _tc_STEqtStatusSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_STEqtStatusSeq_get() {
  if(itransport::_tc_STEqtStatusSeq) return itransport::_tc_STEqtStatusSeq;

  static VISBoundContentTypeCode m__tc_STEqtStatusSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_STEqtStatus_get());
  VISAnyHelperManager::add(&m__tc_STEqtStatusSeq_elem,
                           _itransport_STEqtStatusSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_STEqtStatusSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/STEqtStatusSeq:1.0", "STEqtStatusSeq",
   &m__tc_STEqtStatusSeq_elem);
  return &s__tc_STEqtStatusSeq;
}
class  _itransport_Traffic_Alert_ST_Helper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_ST_Helper(const itransport::Traffic_Alert_ST& _val);
    _itransport_Traffic_Alert_ST_Helper(itransport::Traffic_Alert_ST *_val);
    _itransport_Traffic_Alert_ST_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_ST_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_ST_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_ST); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_ST_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_ST_Helper*)helper;
      return (_itransport_Traffic_Alert_ST_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_ST_Helper(tc);
    };

  private:
    itransport::Traffic_Alert_ST* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_ST_Helper::_itransport_Traffic_Alert_ST_Helper(const itransport::Traffic_Alert_ST& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_get()),
    _data(new itransport::Traffic_Alert_ST(_val)) {}

_itransport_Traffic_Alert_ST_Helper::_itransport_Traffic_Alert_ST_Helper(itransport::Traffic_Alert_ST *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_get()), _data(_val) {}

_itransport_Traffic_Alert_ST_Helper::_itransport_Traffic_Alert_ST_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_get()),
    _data(new itransport::Traffic_Alert_ST()) {}

_itransport_Traffic_Alert_ST_Helper::~_itransport_Traffic_Alert_ST_Helper() { delete _data; }

const char* _itransport_Traffic_Alert_ST_Helper::_helper_info = "itransport::Traffic_Alert_ST";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_ST& _val) {
  _a.replace(new _itransport_Traffic_Alert_ST_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_ST& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_ST_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_ST_Helper* helper = _itransport_Traffic_Alert_ST_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_ST*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST = _tc_Traffic_Alert_ST_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_ST_get() {
  if(itransport::_tc_Traffic_Alert_ST) return itransport::_tc_Traffic_Alert_ST;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Traffic_Alert_ST:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Traffic_Alert_ST(14);
  m__tc_Traffic_Alert_ST.length(14);

  m__tc_Traffic_Alert_ST[0].name = (const char*)"alert_id";
  m__tc_Traffic_Alert_ST[0].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[1].name = (const char*)"userId";
  m__tc_Traffic_Alert_ST[1].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[2].name = (const char*)"detectDate";
  m__tc_Traffic_Alert_ST[2].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_ST[3].name = (const char*)"zoneId";
  m__tc_Traffic_Alert_ST[3].type = CORBA::_tc_octet_get();
  m__tc_Traffic_Alert_ST[4].name = (const char*)"ackDate";
  m__tc_Traffic_Alert_ST[4].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_ST[5].name = (const char*)"equipmentId";
  m__tc_Traffic_Alert_ST[5].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[6].name = (const char*)"laneAffected";
  m__tc_Traffic_Alert_ST[6].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[7].name = (const char*)"alertCode";
  m__tc_Traffic_Alert_ST[7].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[8].name = (const char*)"alertDescription";
  m__tc_Traffic_Alert_ST[8].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[9].name = (const char*)"incidentType";
  m__tc_Traffic_Alert_ST[9].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[10].name = (const char*)"qualif";
  m__tc_Traffic_Alert_ST[10].type = CORBA::_tc_char_get();
  m__tc_Traffic_Alert_ST[11].name = (const char*)"tunnelID";
  m__tc_Traffic_Alert_ST[11].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[12].name = (const char*)"roadName";
  m__tc_Traffic_Alert_ST[12].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_ST[13].name = (const char*)"km_mark";
  m__tc_Traffic_Alert_ST[13].type = CORBA::_tc_float_get();

  static VISNamedContainerTypeCode s__tc_Traffic_Alert_ST(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Traffic_Alert_ST:1.0", "Traffic_Alert_ST",
    &m__tc_Traffic_Alert_ST);

  VISAnyHelperManager::add(&s__tc_Traffic_Alert_ST, _itransport_Traffic_Alert_ST_Helper::factory);

  s_init = 0;
  itransport::_tc_Traffic_Alert_ST = &s__tc_Traffic_Alert_ST;
  return itransport::_tc_Traffic_Alert_ST;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_ST::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_ST::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST& _s) {
    _strm << _s.alert_id;

    _strm << _s.userId;

    _strm << _s.detectDate;

    _strm << _s.zoneId;

    _strm << _s.ackDate;

    _strm << _s.equipmentId;

    _strm << _s.laneAffected;

    _strm << _s.alertCode;

    _strm << _s.alertDescription;

    _strm << _s.incidentType;

    _strm << _s.qualif;

    _strm << _s.tunnelID;

    _strm << _s.roadName;

    _strm << _s.km_mark;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST& _s) {
    _strm >> _s.alert_id;

    _strm >> _s.userId;

    _strm >> _s.detectDate;

    _strm >> _s.zoneId;

    _strm >> _s.ackDate;

    _strm >> _s.equipmentId;

    _strm >> _s.laneAffected;

    _strm >> _s.alertCode;

    _strm >> _s.alertDescription;

    _strm >> _s.incidentType;

    _strm >> _s.qualif;

    _strm >> _s.tunnelID;

    _strm >> _s.roadName;

    _strm >> _s.km_mark;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST*& _obj) {
  _obj = new itransport::Traffic_Alert_ST();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_ST;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Traffic_Alert_ST_var& itransport::Traffic_Alert_ST_var::operator=(itransport::Traffic_Alert_ST* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Traffic_Alert_ST_var& itransport::Traffic_Alert_ST_var::operator=(const itransport::Traffic_Alert_ST_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Traffic_Alert_ST(*_var._ptr) : 
  (itransport::Traffic_Alert_ST*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_ST_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_ST_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Traffic_Alert_ST* itransport::Traffic_Alert_ST_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Traffic_Alert_ST[_nelems];
  }
  return (::itransport::Traffic_Alert_ST *)NULL;
}

void itransport::Traffic_Alert_ST_Seq::freebuf(::itransport::Traffic_Alert_ST *_data) {
  if (_data)
    delete[] _data;
}

itransport::Traffic_Alert_ST_Seq::Traffic_Alert_ST_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Traffic_Alert_ST_Seq::Traffic_Alert_ST_Seq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::Traffic_Alert_ST *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Traffic_Alert_ST_Seq::Traffic_Alert_ST_Seq(const itransport::Traffic_Alert_ST_Seq& _seq) {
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

itransport::Traffic_Alert_ST_Seq::~Traffic_Alert_ST_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Traffic_Alert_ST_Seq& itransport::Traffic_Alert_ST_Seq::operator=(const itransport::Traffic_Alert_ST_Seq& _seq) {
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

void itransport::Traffic_Alert_ST_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Traffic_Alert_ST *temp = allocbuf(_newlen);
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

void itransport::Traffic_Alert_ST_Seq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               Traffic_Alert_ST *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Traffic_Alert_ST *itransport::Traffic_Alert_ST_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Traffic_Alert_ST*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Traffic_Alert_ST* itransport::Traffic_Alert_ST_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Traffic_Alert_ST*)(void*)_contents;
}

::itransport::Traffic_Alert_ST& itransport::Traffic_Alert_ST_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_ST *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Traffic_Alert_ST& itransport::Traffic_Alert_ST_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_ST *_null = 0; return (const ::itransport::Traffic_Alert_ST&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Traffic_Alert_ST*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Traffic_Alert_ST_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Traffic_Alert_ST_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST_Seq_ptr& _obj) {
  _obj = new itransport::Traffic_Alert_ST_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Traffic_Alert_ST_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_ST_Seq_AliasHelper(const itransport::Traffic_Alert_ST_Seq& _val);
    _itransport_Traffic_Alert_ST_Seq_AliasHelper(itransport::Traffic_Alert_ST_Seq *_val);
    _itransport_Traffic_Alert_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_ST_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_ST_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_ST_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_ST_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_ST_Seq_AliasHelper*)helper;
      return (_itransport_Traffic_Alert_ST_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_ST_Seq_AliasHelper(tc);
    };

  private:
    itransport::Traffic_Alert_ST_Seq* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_ST_Seq_AliasHelper::_itransport_Traffic_Alert_ST_Seq_AliasHelper(const itransport::Traffic_Alert_ST_Seq& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_Seq_get()),
    _data(new itransport::Traffic_Alert_ST_Seq(_val)) {}

_itransport_Traffic_Alert_ST_Seq_AliasHelper::_itransport_Traffic_Alert_ST_Seq_AliasHelper(itransport::Traffic_Alert_ST_Seq *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_Seq_get()), _data(_val) {}

_itransport_Traffic_Alert_ST_Seq_AliasHelper::_itransport_Traffic_Alert_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_ST_Seq_get()),
    _data(new itransport::Traffic_Alert_ST_Seq()) {}

_itransport_Traffic_Alert_ST_Seq_AliasHelper::~_itransport_Traffic_Alert_ST_Seq_AliasHelper() { delete _data; }

const char* _itransport_Traffic_Alert_ST_Seq_AliasHelper::_helper_info = "itransport::Traffic_Alert_ST_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_ST_Seq& _val) {
  _a.replace(new _itransport_Traffic_Alert_ST_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_ST_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_ST_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_ST_Seq_AliasHelper* helper = _itransport_Traffic_Alert_ST_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_ST_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Traffic_Alert_ST& itransport::Traffic_Alert_ST_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Traffic_Alert_ST_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Traffic_Alert_ST& itransport::Traffic_Alert_ST_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Traffic_Alert_ST_Seq*)_ptr)[_index];
  static const itransport::Traffic_Alert_ST_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_ST_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_ST_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_ST_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST_Seq = _tc_Traffic_Alert_ST_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_ST_Seq_get() {
  if(itransport::_tc_Traffic_Alert_ST_Seq) return itransport::_tc_Traffic_Alert_ST_Seq;

  static VISBoundContentTypeCode m__tc_Traffic_Alert_ST_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Traffic_Alert_ST_get());
  VISAnyHelperManager::add(&m__tc_Traffic_Alert_ST_Seq_elem,
                           _itransport_Traffic_Alert_ST_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Traffic_Alert_ST_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Traffic_Alert_ST_Seq:1.0", "Traffic_Alert_ST_Seq",
   &m__tc_Traffic_Alert_ST_Seq_elem);
  return &s__tc_Traffic_Alert_ST_Seq;
}
class  _itransport_Tech_Alarm_ST_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_ST_Helper(const itransport::Tech_Alarm_ST& _val);
    _itransport_Tech_Alarm_ST_Helper(itransport::Tech_Alarm_ST *_val);
    _itransport_Tech_Alarm_ST_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_ST_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_ST_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_ST); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_ST_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_ST_Helper*)helper;
      return (_itransport_Tech_Alarm_ST_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_ST_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_ST* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_ST_Helper::_itransport_Tech_Alarm_ST_Helper(const itransport::Tech_Alarm_ST& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_get()),
    _data(new itransport::Tech_Alarm_ST(_val)) {}

_itransport_Tech_Alarm_ST_Helper::_itransport_Tech_Alarm_ST_Helper(itransport::Tech_Alarm_ST *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_get()), _data(_val) {}

_itransport_Tech_Alarm_ST_Helper::_itransport_Tech_Alarm_ST_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_get()),
    _data(new itransport::Tech_Alarm_ST()) {}

_itransport_Tech_Alarm_ST_Helper::~_itransport_Tech_Alarm_ST_Helper() { delete _data; }

const char* _itransport_Tech_Alarm_ST_Helper::_helper_info = "itransport::Tech_Alarm_ST";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_ST& _val) {
  _a.replace(new _itransport_Tech_Alarm_ST_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_ST& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_ST_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_ST_Helper* helper = _itransport_Tech_Alarm_ST_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_ST*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST = _tc_Tech_Alarm_ST_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_ST_get() {
  if(itransport::_tc_Tech_Alarm_ST) return itransport::_tc_Tech_Alarm_ST;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_ST:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_ST(25);
  m__tc_Tech_Alarm_ST.length(25);

  m__tc_Tech_Alarm_ST[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_ST[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[1].name = (const char*)"userId";
  m__tc_Tech_Alarm_ST[1].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[2].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_ST[2].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_ST[3].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_ST[3].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ST[4].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_ST[4].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ST[5].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_ST[5].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ST[6].name = (const char*)"status";
  m__tc_Tech_Alarm_ST[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[7].name = (const char*)"equipmentId";
  m__tc_Tech_Alarm_ST[7].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[8].name = (const char*)"alarmCode";
  m__tc_Tech_Alarm_ST[8].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[9].name = (const char*)"failure_class";
  m__tc_Tech_Alarm_ST[9].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[10].name = (const char*)"problem_code";
  m__tc_Tech_Alarm_ST[10].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[11].name = (const char*)"freeText";
  m__tc_Tech_Alarm_ST[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[12].name = (const char*)"desc";
  m__tc_Tech_Alarm_ST[12].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[13].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_ST[13].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[14].name = (const char*)"report_time";
  m__tc_Tech_Alarm_ST[14].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ST[15].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_ST[15].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_ST[16].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_ST[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[17].name = (const char*)"remarks";
  m__tc_Tech_Alarm_ST[17].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[18].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_ST[18].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[19].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_ST[19].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[20].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_ST[20].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[21].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_ST[21].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_ST[22].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_ST[22].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_ST[23].name = (const char*)"dup";
  m__tc_Tech_Alarm_ST[23].type = CORBA::_tc_boolean_get();
  m__tc_Tech_Alarm_ST[24].name = (const char*)"caller_Origin";
  m__tc_Tech_Alarm_ST[24].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_ST(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_ST:1.0", "Tech_Alarm_ST",
    &m__tc_Tech_Alarm_ST);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_ST, _itransport_Tech_Alarm_ST_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_ST = &s__tc_Tech_Alarm_ST;
  return itransport::_tc_Tech_Alarm_ST;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_ST::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_ST::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST& _s) {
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

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST& _s) {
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

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST*& _obj) {
  _obj = new itransport::Tech_Alarm_ST();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_ST;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_ST_var& itransport::Tech_Alarm_ST_var::operator=(itransport::Tech_Alarm_ST* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_ST_var& itransport::Tech_Alarm_ST_var::operator=(const itransport::Tech_Alarm_ST_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Tech_Alarm_ST(*_var._ptr) : 
  (itransport::Tech_Alarm_ST*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_ST_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_ST_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_ST* itransport::Tech_Alarm_ST_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_ST[_nelems];
  }
  return (::itransport::Tech_Alarm_ST *)NULL;
}

void itransport::Tech_Alarm_ST_Seq::freebuf(::itransport::Tech_Alarm_ST *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_ST_Seq::Tech_Alarm_ST_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_ST_Seq::Tech_Alarm_ST_Seq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::Tech_Alarm_ST *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_ST_Seq::Tech_Alarm_ST_Seq(const itransport::Tech_Alarm_ST_Seq& _seq) {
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

itransport::Tech_Alarm_ST_Seq::~Tech_Alarm_ST_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_ST_Seq& itransport::Tech_Alarm_ST_Seq::operator=(const itransport::Tech_Alarm_ST_Seq& _seq) {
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

void itransport::Tech_Alarm_ST_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_ST *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_ST_Seq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            Tech_Alarm_ST *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_ST *itransport::Tech_Alarm_ST_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_ST*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_ST* itransport::Tech_Alarm_ST_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_ST*)(void*)_contents;
}

::itransport::Tech_Alarm_ST& itransport::Tech_Alarm_ST_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_ST *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_ST& itransport::Tech_Alarm_ST_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_ST *_null = 0; return (const ::itransport::Tech_Alarm_ST&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_ST*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_ST_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_ST_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_ST_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_ST_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_ST_Seq_AliasHelper(const itransport::Tech_Alarm_ST_Seq& _val);
    _itransport_Tech_Alarm_ST_Seq_AliasHelper(itransport::Tech_Alarm_ST_Seq *_val);
    _itransport_Tech_Alarm_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_ST_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_ST_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_ST_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_ST_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_ST_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_ST_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_ST_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_ST_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_ST_Seq_AliasHelper::_itransport_Tech_Alarm_ST_Seq_AliasHelper(const itransport::Tech_Alarm_ST_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_Seq_get()),
    _data(new itransport::Tech_Alarm_ST_Seq(_val)) {}

_itransport_Tech_Alarm_ST_Seq_AliasHelper::_itransport_Tech_Alarm_ST_Seq_AliasHelper(itransport::Tech_Alarm_ST_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_ST_Seq_AliasHelper::_itransport_Tech_Alarm_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_ST_Seq_get()),
    _data(new itransport::Tech_Alarm_ST_Seq()) {}

_itransport_Tech_Alarm_ST_Seq_AliasHelper::~_itransport_Tech_Alarm_ST_Seq_AliasHelper() { delete _data; }

const char* _itransport_Tech_Alarm_ST_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_ST_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_ST_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_ST_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_ST_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_ST_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_ST_Seq_AliasHelper* helper = _itransport_Tech_Alarm_ST_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_ST_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_ST& itransport::Tech_Alarm_ST_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_ST_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_ST& itransport::Tech_Alarm_ST_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_ST_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_ST_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_ST_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_ST_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_ST_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST_Seq = _tc_Tech_Alarm_ST_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_ST_Seq_get() {
  if(itransport::_tc_Tech_Alarm_ST_Seq) return itransport::_tc_Tech_Alarm_ST_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_ST_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_ST_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_ST_Seq_elem,
                           _itransport_Tech_Alarm_ST_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_ST_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_ST_Seq:1.0", "Tech_Alarm_ST_Seq",
   &m__tc_Tech_Alarm_ST_Seq_elem);
  return &s__tc_Tech_Alarm_ST_Seq;
}
class  _itransport_Reading_Alarm_ST_Helper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_ST_Helper(const itransport::Reading_Alarm_ST& _val);
    _itransport_Reading_Alarm_ST_Helper(itransport::Reading_Alarm_ST *_val);
    _itransport_Reading_Alarm_ST_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_ST_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_ST_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm_ST); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_ST_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_ST_Helper*)helper;
      return (_itransport_Reading_Alarm_ST_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_ST_Helper(tc);
    };

  private:
    itransport::Reading_Alarm_ST* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_ST_Helper::_itransport_Reading_Alarm_ST_Helper(const itransport::Reading_Alarm_ST& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_get()),
    _data(new itransport::Reading_Alarm_ST(_val)) {}

_itransport_Reading_Alarm_ST_Helper::_itransport_Reading_Alarm_ST_Helper(itransport::Reading_Alarm_ST *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_get()), _data(_val) {}

_itransport_Reading_Alarm_ST_Helper::_itransport_Reading_Alarm_ST_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_get()),
    _data(new itransport::Reading_Alarm_ST()) {}

_itransport_Reading_Alarm_ST_Helper::~_itransport_Reading_Alarm_ST_Helper() { delete _data; }

const char* _itransport_Reading_Alarm_ST_Helper::_helper_info = "itransport::Reading_Alarm_ST";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm_ST& _val) {
  _a.replace(new _itransport_Reading_Alarm_ST_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm_ST& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_ST_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_ST_Helper* helper = _itransport_Reading_Alarm_ST_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm_ST*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST = _tc_Reading_Alarm_ST_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_ST_get() {
  if(itransport::_tc_Reading_Alarm_ST) return itransport::_tc_Reading_Alarm_ST;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Reading_Alarm_ST:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Reading_Alarm_ST(24);
  m__tc_Reading_Alarm_ST.length(24);

  m__tc_Reading_Alarm_ST[0].name = (const char*)"alarm_id";
  m__tc_Reading_Alarm_ST[0].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[1].name = (const char*)"detectDate";
  m__tc_Reading_Alarm_ST[1].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_ST[2].name = (const char*)"ackTime";
  m__tc_Reading_Alarm_ST[2].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_ST[3].name = (const char*)"clearTime";
  m__tc_Reading_Alarm_ST[3].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_ST[4].name = (const char*)"userId";
  m__tc_Reading_Alarm_ST[4].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[5].name = (const char*)"equipmentId";
  m__tc_Reading_Alarm_ST[5].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[6].name = (const char*)"alarmCode";
  m__tc_Reading_Alarm_ST[6].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[7].name = (const char*)"freeText";
  m__tc_Reading_Alarm_ST[7].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[8].name = (const char*)"status";
  m__tc_Reading_Alarm_ST[8].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[9].name = (const char*)"alarm_description";
  m__tc_Reading_Alarm_ST[9].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[10].name = (const char*)"tunnelID";
  m__tc_Reading_Alarm_ST[10].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[11].name = (const char*)"zoneId";
  m__tc_Reading_Alarm_ST[11].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_ST[12].name = (const char*)"UMH_send_flag";
  m__tc_Reading_Alarm_ST[12].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[13].name = (const char*)"report_time";
  m__tc_Reading_Alarm_ST[13].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_ST[14].name = (const char*)"work_order_priority";
  m__tc_Reading_Alarm_ST[14].type = CORBA::_tc_octet_get();
  m__tc_Reading_Alarm_ST[15].name = (const char*)"reported_failure_class";
  m__tc_Reading_Alarm_ST[15].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[16].name = (const char*)"remarks";
  m__tc_Reading_Alarm_ST[16].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[17].name = (const char*)"reported_by";
  m__tc_Reading_Alarm_ST[17].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[18].name = (const char*)"caller_name";
  m__tc_Reading_Alarm_ST[18].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[19].name = (const char*)"caller_contact_no";
  m__tc_Reading_Alarm_ST[19].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[20].name = (const char*)"caller_time";
  m__tc_Reading_Alarm_ST[20].type = CORBA::_tc_longlong_get();
  m__tc_Reading_Alarm_ST[21].name = (const char*)"cso_name";
  m__tc_Reading_Alarm_ST[21].type = CORBA::_tc_string_get();
  m__tc_Reading_Alarm_ST[22].name = (const char*)"dup";
  m__tc_Reading_Alarm_ST[22].type = CORBA::_tc_boolean_get();
  m__tc_Reading_Alarm_ST[23].name = (const char*)"caller_Origin";
  m__tc_Reading_Alarm_ST[23].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Reading_Alarm_ST(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Reading_Alarm_ST:1.0", "Reading_Alarm_ST",
    &m__tc_Reading_Alarm_ST);

  VISAnyHelperManager::add(&s__tc_Reading_Alarm_ST, _itransport_Reading_Alarm_ST_Helper::factory);

  s_init = 0;
  itransport::_tc_Reading_Alarm_ST = &s__tc_Reading_Alarm_ST;
  return itransport::_tc_Reading_Alarm_ST;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm_ST::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm_ST::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST& _s) {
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

    _strm << _s.tunnelID;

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

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST& _s) {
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

    _strm >> _s.tunnelID;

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

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST*& _obj) {
  _obj = new itransport::Reading_Alarm_ST();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm_ST;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Reading_Alarm_ST_var& itransport::Reading_Alarm_ST_var::operator=(itransport::Reading_Alarm_ST* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Reading_Alarm_ST_var& itransport::Reading_Alarm_ST_var::operator=(const itransport::Reading_Alarm_ST_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Reading_Alarm_ST(*_var._ptr) : 
  (itransport::Reading_Alarm_ST*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Reading_Alarm_ST_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Reading_Alarm_ST_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Reading_Alarm_ST* itransport::Reading_Alarm_ST_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Reading_Alarm_ST[_nelems];
  }
  return (::itransport::Reading_Alarm_ST *)NULL;
}

void itransport::Reading_Alarm_ST_Seq::freebuf(::itransport::Reading_Alarm_ST *_data) {
  if (_data)
    delete[] _data;
}

itransport::Reading_Alarm_ST_Seq::Reading_Alarm_ST_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Reading_Alarm_ST_Seq::Reading_Alarm_ST_Seq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::Reading_Alarm_ST *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Reading_Alarm_ST_Seq::Reading_Alarm_ST_Seq(const itransport::Reading_Alarm_ST_Seq& _seq) {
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

itransport::Reading_Alarm_ST_Seq::~Reading_Alarm_ST_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Reading_Alarm_ST_Seq& itransport::Reading_Alarm_ST_Seq::operator=(const itransport::Reading_Alarm_ST_Seq& _seq) {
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

void itransport::Reading_Alarm_ST_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Reading_Alarm_ST *temp = allocbuf(_newlen);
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

void itransport::Reading_Alarm_ST_Seq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               Reading_Alarm_ST *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Reading_Alarm_ST *itransport::Reading_Alarm_ST_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Reading_Alarm_ST*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Reading_Alarm_ST* itransport::Reading_Alarm_ST_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Reading_Alarm_ST*)(void*)_contents;
}

::itransport::Reading_Alarm_ST& itransport::Reading_Alarm_ST_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Reading_Alarm_ST *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Reading_Alarm_ST& itransport::Reading_Alarm_ST_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Reading_Alarm_ST *_null = 0; return (const ::itransport::Reading_Alarm_ST&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Reading_Alarm_ST*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Reading_Alarm_ST_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Reading_Alarm_ST_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST_Seq_ptr& _obj) {
  _obj = new itransport::Reading_Alarm_ST_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Reading_Alarm_ST_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Reading_Alarm_ST_Seq_AliasHelper(const itransport::Reading_Alarm_ST_Seq& _val);
    _itransport_Reading_Alarm_ST_Seq_AliasHelper(itransport::Reading_Alarm_ST_Seq *_val);
    _itransport_Reading_Alarm_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Reading_Alarm_ST_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Reading_Alarm_ST_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Reading_Alarm_ST_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Reading_Alarm_ST_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Reading_Alarm_ST_Seq_AliasHelper*)helper;
      return (_itransport_Reading_Alarm_ST_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Reading_Alarm_ST_Seq_AliasHelper(tc);
    };

  private:
    itransport::Reading_Alarm_ST_Seq* _data;
    static const char* _helper_info;
};

_itransport_Reading_Alarm_ST_Seq_AliasHelper::_itransport_Reading_Alarm_ST_Seq_AliasHelper(const itransport::Reading_Alarm_ST_Seq& _val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_Seq_get()),
    _data(new itransport::Reading_Alarm_ST_Seq(_val)) {}

_itransport_Reading_Alarm_ST_Seq_AliasHelper::_itransport_Reading_Alarm_ST_Seq_AliasHelper(itransport::Reading_Alarm_ST_Seq *_val)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_Seq_get()), _data(_val) {}

_itransport_Reading_Alarm_ST_Seq_AliasHelper::_itransport_Reading_Alarm_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Reading_Alarm_ST_Seq_get()),
    _data(new itransport::Reading_Alarm_ST_Seq()) {}

_itransport_Reading_Alarm_ST_Seq_AliasHelper::~_itransport_Reading_Alarm_ST_Seq_AliasHelper() { delete _data; }

const char* _itransport_Reading_Alarm_ST_Seq_AliasHelper::_helper_info = "itransport::Reading_Alarm_ST_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Reading_Alarm_ST_Seq& _val) {
  _a.replace(new _itransport_Reading_Alarm_ST_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Reading_Alarm_ST_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Reading_Alarm_ST_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Reading_Alarm_ST_Seq_AliasHelper* helper = _itransport_Reading_Alarm_ST_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Reading_Alarm_ST_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Reading_Alarm_ST& itransport::Reading_Alarm_ST_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Reading_Alarm_ST_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Reading_Alarm_ST& itransport::Reading_Alarm_ST_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Reading_Alarm_ST_Seq*)_ptr)[_index];
  static const itransport::Reading_Alarm_ST_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Reading_Alarm_ST_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Reading_Alarm_ST_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Reading_Alarm_ST_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST_Seq = _tc_Reading_Alarm_ST_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Reading_Alarm_ST_Seq_get() {
  if(itransport::_tc_Reading_Alarm_ST_Seq) return itransport::_tc_Reading_Alarm_ST_Seq;

  static VISBoundContentTypeCode m__tc_Reading_Alarm_ST_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Reading_Alarm_ST_get());
  VISAnyHelperManager::add(&m__tc_Reading_Alarm_ST_Seq_elem,
                           _itransport_Reading_Alarm_ST_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Reading_Alarm_ST_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Reading_Alarm_ST_Seq:1.0", "Reading_Alarm_ST_Seq",
   &m__tc_Reading_Alarm_ST_Seq_elem);
  return &s__tc_Reading_Alarm_ST_Seq;
}
class  _itransport_RemoteCtrlData_ST_Helper : public VISAnyHelper {
  public:
    _itransport_RemoteCtrlData_ST_Helper(const itransport::RemoteCtrlData_ST& _val);
    _itransport_RemoteCtrlData_ST_Helper(itransport::RemoteCtrlData_ST *_val);
    _itransport_RemoteCtrlData_ST_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RemoteCtrlData_ST_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_RemoteCtrlData_ST_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RemoteCtrlData_ST); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RemoteCtrlData_ST_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RemoteCtrlData_ST_Helper*)helper;
      return (_itransport_RemoteCtrlData_ST_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RemoteCtrlData_ST_Helper(tc);
    };

  private:
    itransport::RemoteCtrlData_ST* _data;
    static const char* _helper_info;
};

_itransport_RemoteCtrlData_ST_Helper::_itransport_RemoteCtrlData_ST_Helper(const itransport::RemoteCtrlData_ST& _val)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_get()),
    _data(new itransport::RemoteCtrlData_ST(_val)) {}

_itransport_RemoteCtrlData_ST_Helper::_itransport_RemoteCtrlData_ST_Helper(itransport::RemoteCtrlData_ST *_val)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_get()), _data(_val) {}

_itransport_RemoteCtrlData_ST_Helper::_itransport_RemoteCtrlData_ST_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_get()),
    _data(new itransport::RemoteCtrlData_ST()) {}

_itransport_RemoteCtrlData_ST_Helper::~_itransport_RemoteCtrlData_ST_Helper() { delete _data; }

const char* _itransport_RemoteCtrlData_ST_Helper::_helper_info = "itransport::RemoteCtrlData_ST";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RemoteCtrlData_ST& _val) {
  _a.replace(new _itransport_RemoteCtrlData_ST_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RemoteCtrlData_ST& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RemoteCtrlData_ST_get()))
    return (::CORBA::Boolean)0;
  _itransport_RemoteCtrlData_ST_Helper* helper = _itransport_RemoteCtrlData_ST_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RemoteCtrlData_ST*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST = _tc_RemoteCtrlData_ST_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RemoteCtrlData_ST_get() {
  if(itransport::_tc_RemoteCtrlData_ST) return itransport::_tc_RemoteCtrlData_ST;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/RemoteCtrlData_ST:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_RemoteCtrlData_ST(4);
  m__tc_RemoteCtrlData_ST.length(4);

  m__tc_RemoteCtrlData_ST[0].name = (const char*)"equipType";
  m__tc_RemoteCtrlData_ST[0].type = CORBA::_tc_string_get();
  m__tc_RemoteCtrlData_ST[1].name = (const char*)"equipID";
  m__tc_RemoteCtrlData_ST[1].type = CORBA::_tc_string_get();
  m__tc_RemoteCtrlData_ST[2].name = (const char*)"cmdCode";
  m__tc_RemoteCtrlData_ST[2].type = CORBA::_tc_string_get();
  m__tc_RemoteCtrlData_ST[3].name = (const char*)"cmdValue";
  m__tc_RemoteCtrlData_ST[3].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_RemoteCtrlData_ST(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/RemoteCtrlData_ST:1.0", "RemoteCtrlData_ST",
    &m__tc_RemoteCtrlData_ST);

  VISAnyHelperManager::add(&s__tc_RemoteCtrlData_ST, _itransport_RemoteCtrlData_ST_Helper::factory);

  s_init = 0;
  itransport::_tc_RemoteCtrlData_ST = &s__tc_RemoteCtrlData_ST;
  return itransport::_tc_RemoteCtrlData_ST;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::RemoteCtrlData_ST::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RemoteCtrlData_ST::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST& _s) {
    _strm << _s.equipType;

    _strm << _s.equipID;

    _strm << _s.cmdCode;

    _strm << _s.cmdValue;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST& _s) {
    _strm >> _s.equipType;

    _strm >> _s.equipID;

    _strm >> _s.cmdCode;

    _strm >> _s.cmdValue;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST*& _obj) {
  _obj = new itransport::RemoteCtrlData_ST();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RemoteCtrlData_ST;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::RemoteCtrlData_ST_var& itransport::RemoteCtrlData_ST_var::operator=(itransport::RemoteCtrlData_ST* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::RemoteCtrlData_ST_var& itransport::RemoteCtrlData_ST_var::operator=(const itransport::RemoteCtrlData_ST_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::RemoteCtrlData_ST(*_var._ptr) : 
  (itransport::RemoteCtrlData_ST*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::RemoteCtrlData_ST_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RemoteCtrlData_ST_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::RemoteCtrlData_ST* itransport::RemoteCtrlData_ST_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::RemoteCtrlData_ST[_nelems];
  }
  return (::itransport::RemoteCtrlData_ST *)NULL;
}

void itransport::RemoteCtrlData_ST_Seq::freebuf(::itransport::RemoteCtrlData_ST *_data) {
  if (_data)
    delete[] _data;
}

itransport::RemoteCtrlData_ST_Seq::RemoteCtrlData_ST_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::RemoteCtrlData_ST_Seq::RemoteCtrlData_ST_Seq(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         ::itransport::RemoteCtrlData_ST *_data,
                                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::RemoteCtrlData_ST_Seq::RemoteCtrlData_ST_Seq(const itransport::RemoteCtrlData_ST_Seq& _seq) {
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

itransport::RemoteCtrlData_ST_Seq::~RemoteCtrlData_ST_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::RemoteCtrlData_ST_Seq& itransport::RemoteCtrlData_ST_Seq::operator=(const itransport::RemoteCtrlData_ST_Seq& _seq) {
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

void itransport::RemoteCtrlData_ST_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::RemoteCtrlData_ST *temp = allocbuf(_newlen);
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

void itransport::RemoteCtrlData_ST_Seq::replace(::CORBA::ULong _max,
                                                ::CORBA::ULong _len,
                                                RemoteCtrlData_ST *_data,
                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::RemoteCtrlData_ST *itransport::RemoteCtrlData_ST_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::RemoteCtrlData_ST*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::RemoteCtrlData_ST* itransport::RemoteCtrlData_ST_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::RemoteCtrlData_ST*)(void*)_contents;
}

::itransport::RemoteCtrlData_ST& itransport::RemoteCtrlData_ST_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::RemoteCtrlData_ST *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::RemoteCtrlData_ST& itransport::RemoteCtrlData_ST_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::RemoteCtrlData_ST *_null = 0; return (const ::itransport::RemoteCtrlData_ST&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::RemoteCtrlData_ST*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::RemoteCtrlData_ST_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::RemoteCtrlData_ST_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST_Seq_ptr& _obj) {
  _obj = new itransport::RemoteCtrlData_ST_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_RemoteCtrlData_ST_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_RemoteCtrlData_ST_Seq_AliasHelper(const itransport::RemoteCtrlData_ST_Seq& _val);
    _itransport_RemoteCtrlData_ST_Seq_AliasHelper(itransport::RemoteCtrlData_ST_Seq *_val);
    _itransport_RemoteCtrlData_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RemoteCtrlData_ST_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_RemoteCtrlData_ST_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RemoteCtrlData_ST_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RemoteCtrlData_ST_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RemoteCtrlData_ST_Seq_AliasHelper*)helper;
      return (_itransport_RemoteCtrlData_ST_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RemoteCtrlData_ST_Seq_AliasHelper(tc);
    };

  private:
    itransport::RemoteCtrlData_ST_Seq* _data;
    static const char* _helper_info;
};

_itransport_RemoteCtrlData_ST_Seq_AliasHelper::_itransport_RemoteCtrlData_ST_Seq_AliasHelper(const itransport::RemoteCtrlData_ST_Seq& _val)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_Seq_get()),
    _data(new itransport::RemoteCtrlData_ST_Seq(_val)) {}

_itransport_RemoteCtrlData_ST_Seq_AliasHelper::_itransport_RemoteCtrlData_ST_Seq_AliasHelper(itransport::RemoteCtrlData_ST_Seq *_val)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_Seq_get()), _data(_val) {}

_itransport_RemoteCtrlData_ST_Seq_AliasHelper::_itransport_RemoteCtrlData_ST_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RemoteCtrlData_ST_Seq_get()),
    _data(new itransport::RemoteCtrlData_ST_Seq()) {}

_itransport_RemoteCtrlData_ST_Seq_AliasHelper::~_itransport_RemoteCtrlData_ST_Seq_AliasHelper() { delete _data; }

const char* _itransport_RemoteCtrlData_ST_Seq_AliasHelper::_helper_info = "itransport::RemoteCtrlData_ST_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RemoteCtrlData_ST_Seq& _val) {
  _a.replace(new _itransport_RemoteCtrlData_ST_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RemoteCtrlData_ST_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RemoteCtrlData_ST_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_RemoteCtrlData_ST_Seq_AliasHelper* helper = _itransport_RemoteCtrlData_ST_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RemoteCtrlData_ST_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::RemoteCtrlData_ST& itransport::RemoteCtrlData_ST_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::RemoteCtrlData_ST_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::RemoteCtrlData_ST& itransport::RemoteCtrlData_ST_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::RemoteCtrlData_ST_Seq*)_ptr)[_index];
  static const itransport::RemoteCtrlData_ST_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RemoteCtrlData_ST_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RemoteCtrlData_ST_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RemoteCtrlData_ST_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST_Seq = _tc_RemoteCtrlData_ST_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RemoteCtrlData_ST_Seq_get() {
  if(itransport::_tc_RemoteCtrlData_ST_Seq) return itransport::_tc_RemoteCtrlData_ST_Seq;

  static VISBoundContentTypeCode m__tc_RemoteCtrlData_ST_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_RemoteCtrlData_ST_get());
  VISAnyHelperManager::add(&m__tc_RemoteCtrlData_ST_Seq_elem,
                           _itransport_RemoteCtrlData_ST_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_RemoteCtrlData_ST_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/RemoteCtrlData_ST_Seq:1.0", "RemoteCtrlData_ST_Seq",
   &m__tc_RemoteCtrlData_ST_Seq_elem);
  return &s__tc_RemoteCtrlData_ST_Seq;
}
class  _itransport_ActionPlan_ST_Helper : public VISAnyHelper {
  public:
    _itransport_ActionPlan_ST_Helper(const itransport::ActionPlan_ST& _val);
    _itransport_ActionPlan_ST_Helper(itransport::ActionPlan_ST *_val);
    _itransport_ActionPlan_ST_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ActionPlan_ST_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_ActionPlan_ST_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ActionPlan_ST); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ActionPlan_ST_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ActionPlan_ST_Helper*)helper;
      return (_itransport_ActionPlan_ST_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ActionPlan_ST_Helper(tc);
    };

  private:
    itransport::ActionPlan_ST* _data;
    static const char* _helper_info;
};

_itransport_ActionPlan_ST_Helper::_itransport_ActionPlan_ST_Helper(const itransport::ActionPlan_ST& _val)
  : VISAnyHelper(itransport::_tc_ActionPlan_ST_get()),
    _data(new itransport::ActionPlan_ST(_val)) {}

_itransport_ActionPlan_ST_Helper::_itransport_ActionPlan_ST_Helper(itransport::ActionPlan_ST *_val)
  : VISAnyHelper(itransport::_tc_ActionPlan_ST_get()), _data(_val) {}

_itransport_ActionPlan_ST_Helper::_itransport_ActionPlan_ST_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ActionPlan_ST_get()),
    _data(new itransport::ActionPlan_ST()) {}

_itransport_ActionPlan_ST_Helper::~_itransport_ActionPlan_ST_Helper() { delete _data; }

const char* _itransport_ActionPlan_ST_Helper::_helper_info = "itransport::ActionPlan_ST";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ActionPlan_ST& _val) {
  _a.replace(new _itransport_ActionPlan_ST_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ActionPlan_ST& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ActionPlan_ST_get()))
    return (::CORBA::Boolean)0;
  _itransport_ActionPlan_ST_Helper* helper = _itransport_ActionPlan_ST_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ActionPlan_ST*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ActionPlan_ST = _tc_ActionPlan_ST_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ActionPlan_ST_get() {
  if(itransport::_tc_ActionPlan_ST) return itransport::_tc_ActionPlan_ST;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/ActionPlan_ST:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_ActionPlan_ST(3);
  m__tc_ActionPlan_ST.length(3);

  m__tc_ActionPlan_ST[0].name = (const char*)"stIncidentID";
  m__tc_ActionPlan_ST[0].type = CORBA::_tc_string_get();
  m__tc_ActionPlan_ST[1].name = (const char*)"PlanID";
  m__tc_ActionPlan_ST[1].type = CORBA::_tc_short_get();
  m__tc_ActionPlan_ST[2].name = (const char*)"cmdlist";
  m__tc_ActionPlan_ST[2].type = ::itransport::_tc_RemoteCtrlData_ST_Seq_get();

  static VISNamedContainerTypeCode s__tc_ActionPlan_ST(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/ActionPlan_ST:1.0", "ActionPlan_ST",
    &m__tc_ActionPlan_ST);

  VISAnyHelperManager::add(&s__tc_ActionPlan_ST, _itransport_ActionPlan_ST_Helper::factory);

  s_init = 0;
  itransport::_tc_ActionPlan_ST = &s__tc_ActionPlan_ST;
  return itransport::_tc_ActionPlan_ST;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::ActionPlan_ST::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ActionPlan_ST::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ActionPlan_ST& _s) {
    _strm << _s.stIncidentID;

    _strm << _s.PlanID;

    _strm << _s.cmdlist;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ActionPlan_ST& _s) {
    _strm >> _s.stIncidentID;

    _strm >> _s.PlanID;

    _strm >> _s.cmdlist;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ActionPlan_ST* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ActionPlan_ST*& _obj) {
  _obj = new itransport::ActionPlan_ST();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ActionPlan_ST_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ActionPlan_ST_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ActionPlan_ST;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::ActionPlan_ST_var& itransport::ActionPlan_ST_var::operator=(itransport::ActionPlan_ST* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::ActionPlan_ST_var& itransport::ActionPlan_ST_var::operator=(const itransport::ActionPlan_ST_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::ActionPlan_ST(*_var._ptr) : 
  (itransport::ActionPlan_ST*)NULL;
  return *this;
}
class  _itransport_T_BVMS_Helper : public VISAnyHelper {
  public:
    _itransport_T_BVMS_Helper(const itransport::T_BVMS& _val);
    _itransport_T_BVMS_Helper(itransport::T_BVMS *_val);
    _itransport_T_BVMS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_BVMS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_BVMS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_BVMS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_BVMS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_BVMS_Helper*)helper;
      return (_itransport_T_BVMS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_BVMS_Helper(tc);
    };

  private:
    itransport::T_BVMS* _data;
    static const char* _helper_info;
};

_itransport_T_BVMS_Helper::_itransport_T_BVMS_Helper(const itransport::T_BVMS& _val)
  : VISAnyHelper(itransport::_tc_T_BVMS_get()),
    _data(new itransport::T_BVMS(_val)) {}

_itransport_T_BVMS_Helper::_itransport_T_BVMS_Helper(itransport::T_BVMS *_val)
  : VISAnyHelper(itransport::_tc_T_BVMS_get()), _data(_val) {}

_itransport_T_BVMS_Helper::_itransport_T_BVMS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_BVMS_get()),
    _data(new itransport::T_BVMS()) {}

_itransport_T_BVMS_Helper::~_itransport_T_BVMS_Helper() { delete _data; }

const char* _itransport_T_BVMS_Helper::_helper_info = "itransport::T_BVMS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_BVMS& _val) {
  _a.replace(new _itransport_T_BVMS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_BVMS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_BVMS_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_BVMS_Helper* helper = _itransport_T_BVMS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_BVMS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_BVMS = _tc_T_BVMS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_BVMS_get() {
  if(itransport::_tc_T_BVMS) return itransport::_tc_T_BVMS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_BVMS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_BVMS(7);
  m__tc_T_BVMS.length(7);

  m__tc_T_BVMS[0].name = (const char*)"Expway_Code";
  m__tc_T_BVMS[0].type = CORBA::_tc_long_get();
  m__tc_T_BVMS[1].name = (const char*)"Category_Label";
  m__tc_T_BVMS[1].type = CORBA::_tc_long_get();
  m__tc_T_BVMS[2].name = (const char*)"Inhibition";
  m__tc_T_BVMS[2].type = CORBA::_tc_long_get();
  m__tc_T_BVMS[3].name = (const char*)"Seq_No";
  m__tc_T_BVMS[3].type = CORBA::_tc_long_get();
  m__tc_T_BVMS[4].name = (const char*)"Page_Flag";
  m__tc_T_BVMS[4].type = CORBA::_tc_string_get();
  m__tc_T_BVMS[5].name = (const char*)"Page_Msg";
  m__tc_T_BVMS[5].type = CORBA::_tc_string_get();
  m__tc_T_BVMS[6].name = (const char*)"Flash_Mode";
  m__tc_T_BVMS[6].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_BVMS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_BVMS:1.0", "T_BVMS",
    &m__tc_T_BVMS);

  VISAnyHelperManager::add(&s__tc_T_BVMS, _itransport_T_BVMS_Helper::factory);

  s_init = 0;
  itransport::_tc_T_BVMS = &s__tc_T_BVMS;
  return itransport::_tc_T_BVMS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_BVMS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_BVMS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS& _s) {
    _strm << _s.Expway_Code;

    _strm << _s.Category_Label;

    _strm << _s.Inhibition;

    _strm << _s.Seq_No;

    _strm << _s.Page_Flag;

    _strm << _s.Page_Msg;

    _strm << _s.Flash_Mode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS& _s) {
    _strm >> _s.Expway_Code;

    _strm >> _s.Category_Label;

    _strm >> _s.Inhibition;

    _strm >> _s.Seq_No;

    _strm >> _s.Page_Flag;

    _strm >> _s.Page_Msg;

    _strm >> _s.Flash_Mode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS*& _obj) {
  _obj = new itransport::T_BVMS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_BVMS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_BVMS_var& itransport::T_BVMS_var::operator=(itransport::T_BVMS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_BVMS_var& itransport::T_BVMS_var::operator=(const itransport::T_BVMS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_BVMS(*_var._ptr) : 
  (itransport::T_BVMS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_BVMS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_BVMS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_BVMS* itransport::T_BVMS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_BVMS[_nelems];
  }
  return (::itransport::T_BVMS *)NULL;
}

void itransport::T_BVMS_Seq::freebuf(::itransport::T_BVMS *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_BVMS_Seq::T_BVMS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_BVMS_Seq::T_BVMS_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::itransport::T_BVMS *_data,
                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_BVMS_Seq::T_BVMS_Seq(const itransport::T_BVMS_Seq& _seq) {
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

itransport::T_BVMS_Seq::~T_BVMS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_BVMS_Seq& itransport::T_BVMS_Seq::operator=(const itransport::T_BVMS_Seq& _seq) {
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

void itransport::T_BVMS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_BVMS *temp = allocbuf(_newlen);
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

void itransport::T_BVMS_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     T_BVMS *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_BVMS *itransport::T_BVMS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_BVMS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_BVMS* itransport::T_BVMS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_BVMS*)(void*)_contents;
}

::itransport::T_BVMS& itransport::T_BVMS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_BVMS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_BVMS& itransport::T_BVMS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_BVMS *_null = 0; return (const ::itransport::T_BVMS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_BVMS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_BVMS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_BVMS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS_Seq_ptr& _obj) {
  _obj = new itransport::T_BVMS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_BVMS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_BVMS_Seq_AliasHelper(const itransport::T_BVMS_Seq& _val);
    _itransport_T_BVMS_Seq_AliasHelper(itransport::T_BVMS_Seq *_val);
    _itransport_T_BVMS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_BVMS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_BVMS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_BVMS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_BVMS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_BVMS_Seq_AliasHelper*)helper;
      return (_itransport_T_BVMS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_BVMS_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_BVMS_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_BVMS_Seq_AliasHelper::_itransport_T_BVMS_Seq_AliasHelper(const itransport::T_BVMS_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_BVMS_Seq_get()),
    _data(new itransport::T_BVMS_Seq(_val)) {}

_itransport_T_BVMS_Seq_AliasHelper::_itransport_T_BVMS_Seq_AliasHelper(itransport::T_BVMS_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_BVMS_Seq_get()), _data(_val) {}

_itransport_T_BVMS_Seq_AliasHelper::_itransport_T_BVMS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_BVMS_Seq_get()),
    _data(new itransport::T_BVMS_Seq()) {}

_itransport_T_BVMS_Seq_AliasHelper::~_itransport_T_BVMS_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_BVMS_Seq_AliasHelper::_helper_info = "itransport::T_BVMS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_BVMS_Seq& _val) {
  _a.replace(new _itransport_T_BVMS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_BVMS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_BVMS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_BVMS_Seq_AliasHelper* helper = _itransport_T_BVMS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_BVMS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_BVMS& itransport::T_BVMS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_BVMS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_BVMS& itransport::T_BVMS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_BVMS_Seq*)_ptr)[_index];
  static const itransport::T_BVMS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_BVMS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_BVMS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_BVMS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_BVMS_Seq = _tc_T_BVMS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_BVMS_Seq_get() {
  if(itransport::_tc_T_BVMS_Seq) return itransport::_tc_T_BVMS_Seq;

  static VISBoundContentTypeCode m__tc_T_BVMS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_BVMS_get());
  VISAnyHelperManager::add(&m__tc_T_BVMS_Seq_elem,
                           _itransport_T_BVMS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_BVMS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_BVMS_Seq:1.0",
   "T_BVMS_Seq", &m__tc_T_BVMS_Seq_elem);
  return &s__tc_T_BVMS_Seq;
}
class  _itransport_T_SVMS_Helper : public VISAnyHelper {
  public:
    _itransport_T_SVMS_Helper(const itransport::T_SVMS& _val);
    _itransport_T_SVMS_Helper(itransport::T_SVMS *_val);
    _itransport_T_SVMS_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SVMS_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SVMS_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SVMS); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SVMS_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SVMS_Helper*)helper;
      return (_itransport_T_SVMS_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SVMS_Helper(tc);
    };

  private:
    itransport::T_SVMS* _data;
    static const char* _helper_info;
};

_itransport_T_SVMS_Helper::_itransport_T_SVMS_Helper(const itransport::T_SVMS& _val)
  : VISAnyHelper(itransport::_tc_T_SVMS_get()),
    _data(new itransport::T_SVMS(_val)) {}

_itransport_T_SVMS_Helper::_itransport_T_SVMS_Helper(itransport::T_SVMS *_val)
  : VISAnyHelper(itransport::_tc_T_SVMS_get()), _data(_val) {}

_itransport_T_SVMS_Helper::_itransport_T_SVMS_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SVMS_get()),
    _data(new itransport::T_SVMS()) {}

_itransport_T_SVMS_Helper::~_itransport_T_SVMS_Helper() { delete _data; }

const char* _itransport_T_SVMS_Helper::_helper_info = "itransport::T_SVMS";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SVMS& _val) {
  _a.replace(new _itransport_T_SVMS_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SVMS& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SVMS_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SVMS_Helper* helper = _itransport_T_SVMS_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SVMS*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SVMS = _tc_T_SVMS_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SVMS_get() {
  if(itransport::_tc_T_SVMS) return itransport::_tc_T_SVMS;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/T_SVMS:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_T_SVMS(7);
  m__tc_T_SVMS.length(7);

  m__tc_T_SVMS[0].name = (const char*)"Expway_Code";
  m__tc_T_SVMS[0].type = CORBA::_tc_long_get();
  m__tc_T_SVMS[1].name = (const char*)"Category_Label";
  m__tc_T_SVMS[1].type = CORBA::_tc_long_get();
  m__tc_T_SVMS[2].name = (const char*)"Inhibition";
  m__tc_T_SVMS[2].type = CORBA::_tc_long_get();
  m__tc_T_SVMS[3].name = (const char*)"Seq_No";
  m__tc_T_SVMS[3].type = CORBA::_tc_long_get();
  m__tc_T_SVMS[4].name = (const char*)"Page_Flag";
  m__tc_T_SVMS[4].type = CORBA::_tc_string_get();
  m__tc_T_SVMS[5].name = (const char*)"Page_Msg";
  m__tc_T_SVMS[5].type = CORBA::_tc_string_get();
  m__tc_T_SVMS[6].name = (const char*)"Flash_Mode";
  m__tc_T_SVMS[6].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_T_SVMS(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/T_SVMS:1.0", "T_SVMS",
    &m__tc_T_SVMS);

  VISAnyHelperManager::add(&s__tc_T_SVMS, _itransport_T_SVMS_Helper::factory);

  s_init = 0;
  itransport::_tc_T_SVMS = &s__tc_T_SVMS;
  return itransport::_tc_T_SVMS;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SVMS::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SVMS::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS& _s) {
    _strm << _s.Expway_Code;

    _strm << _s.Category_Label;

    _strm << _s.Inhibition;

    _strm << _s.Seq_No;

    _strm << _s.Page_Flag;

    _strm << _s.Page_Msg;

    _strm << _s.Flash_Mode;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS& _s) {
    _strm >> _s.Expway_Code;

    _strm >> _s.Category_Label;

    _strm >> _s.Inhibition;

    _strm >> _s.Seq_No;

    _strm >> _s.Page_Flag;

    _strm >> _s.Page_Msg;

    _strm >> _s.Flash_Mode;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS*& _obj) {
  _obj = new itransport::T_SVMS();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SVMS;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::T_SVMS_var& itransport::T_SVMS_var::operator=(itransport::T_SVMS* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::T_SVMS_var& itransport::T_SVMS_var::operator=(const itransport::T_SVMS_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::T_SVMS(*_var._ptr) : 
  (itransport::T_SVMS*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::T_SVMS_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::T_SVMS_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::T_SVMS* itransport::T_SVMS_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::T_SVMS[_nelems];
  }
  return (::itransport::T_SVMS *)NULL;
}

void itransport::T_SVMS_Seq::freebuf(::itransport::T_SVMS *_data) {
  if (_data)
    delete[] _data;
}

itransport::T_SVMS_Seq::T_SVMS_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::T_SVMS_Seq::T_SVMS_Seq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::itransport::T_SVMS *_data,
                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::T_SVMS_Seq::T_SVMS_Seq(const itransport::T_SVMS_Seq& _seq) {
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

itransport::T_SVMS_Seq::~T_SVMS_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::T_SVMS_Seq& itransport::T_SVMS_Seq::operator=(const itransport::T_SVMS_Seq& _seq) {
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

void itransport::T_SVMS_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::T_SVMS *temp = allocbuf(_newlen);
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

void itransport::T_SVMS_Seq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     T_SVMS *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::T_SVMS *itransport::T_SVMS_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::T_SVMS*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::T_SVMS* itransport::T_SVMS_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::T_SVMS*)(void*)_contents;
}

::itransport::T_SVMS& itransport::T_SVMS_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SVMS *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::T_SVMS& itransport::T_SVMS_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::T_SVMS *_null = 0; return (const ::itransport::T_SVMS&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::T_SVMS*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::T_SVMS_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::T_SVMS_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS_Seq_ptr& _obj) {
  _obj = new itransport::T_SVMS_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_T_SVMS_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_T_SVMS_Seq_AliasHelper(const itransport::T_SVMS_Seq& _val);
    _itransport_T_SVMS_Seq_AliasHelper(itransport::T_SVMS_Seq *_val);
    _itransport_T_SVMS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_T_SVMS_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_T_SVMS_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::T_SVMS_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_T_SVMS_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_T_SVMS_Seq_AliasHelper*)helper;
      return (_itransport_T_SVMS_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_T_SVMS_Seq_AliasHelper(tc);
    };

  private:
    itransport::T_SVMS_Seq* _data;
    static const char* _helper_info;
};

_itransport_T_SVMS_Seq_AliasHelper::_itransport_T_SVMS_Seq_AliasHelper(const itransport::T_SVMS_Seq& _val)
  : VISAnyHelper(itransport::_tc_T_SVMS_Seq_get()),
    _data(new itransport::T_SVMS_Seq(_val)) {}

_itransport_T_SVMS_Seq_AliasHelper::_itransport_T_SVMS_Seq_AliasHelper(itransport::T_SVMS_Seq *_val)
  : VISAnyHelper(itransport::_tc_T_SVMS_Seq_get()), _data(_val) {}

_itransport_T_SVMS_Seq_AliasHelper::_itransport_T_SVMS_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_T_SVMS_Seq_get()),
    _data(new itransport::T_SVMS_Seq()) {}

_itransport_T_SVMS_Seq_AliasHelper::~_itransport_T_SVMS_Seq_AliasHelper() { delete _data; }

const char* _itransport_T_SVMS_Seq_AliasHelper::_helper_info = "itransport::T_SVMS_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::T_SVMS_Seq& _val) {
  _a.replace(new _itransport_T_SVMS_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::T_SVMS_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_T_SVMS_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_T_SVMS_Seq_AliasHelper* helper = _itransport_T_SVMS_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::T_SVMS_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::T_SVMS& itransport::T_SVMS_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::T_SVMS_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::T_SVMS& itransport::T_SVMS_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::T_SVMS_Seq*)_ptr)[_index];
  static const itransport::T_SVMS_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::T_SVMS_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::T_SVMS_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::T_SVMS_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_T_SVMS_Seq = _tc_T_SVMS_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_T_SVMS_Seq_get() {
  if(itransport::_tc_T_SVMS_Seq) return itransport::_tc_T_SVMS_Seq;

  static VISBoundContentTypeCode m__tc_T_SVMS_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_T_SVMS_get());
  VISAnyHelperManager::add(&m__tc_T_SVMS_Seq_elem,
                           _itransport_T_SVMS_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_T_SVMS_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/T_SVMS_Seq:1.0",
   "T_SVMS_Seq", &m__tc_T_SVMS_Seq_elem);
  return &s__tc_T_SVMS_Seq;
}
