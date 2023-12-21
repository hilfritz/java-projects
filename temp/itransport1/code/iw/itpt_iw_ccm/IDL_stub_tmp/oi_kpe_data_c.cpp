/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_kpe_data_c.h"
class  _itransport_KPETrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_KPETrafficMeasure_Helper(const itransport::KPETrafficMeasure& _val);
    _itransport_KPETrafficMeasure_Helper(itransport::KPETrafficMeasure *_val);
    _itransport_KPETrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPETrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_KPETrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPETrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPETrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPETrafficMeasure_Helper*)helper;
      return (_itransport_KPETrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPETrafficMeasure_Helper(tc);
    };

  private:
    itransport::KPETrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_KPETrafficMeasure_Helper::_itransport_KPETrafficMeasure_Helper(const itransport::KPETrafficMeasure& _val)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasure_get()),
    _data(new itransport::KPETrafficMeasure(_val)) {}

_itransport_KPETrafficMeasure_Helper::_itransport_KPETrafficMeasure_Helper(itransport::KPETrafficMeasure *_val)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasure_get()), _data(_val) {}

_itransport_KPETrafficMeasure_Helper::_itransport_KPETrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasure_get()),
    _data(new itransport::KPETrafficMeasure()) {}

_itransport_KPETrafficMeasure_Helper::~_itransport_KPETrafficMeasure_Helper() { delete _data; }

const char* _itransport_KPETrafficMeasure_Helper::_helper_info = "itransport::KPETrafficMeasure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPETrafficMeasure& _val) {
  _a.replace(new _itransport_KPETrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPETrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPETrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPETrafficMeasure_Helper* helper = _itransport_KPETrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPETrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasure = _tc_KPETrafficMeasure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPETrafficMeasure_get() {
  if(itransport::_tc_KPETrafficMeasure) return itransport::_tc_KPETrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/KPETrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_KPETrafficMeasure(11);
  m__tc_KPETrafficMeasure.length(11);

  m__tc_KPETrafficMeasure[0].name = (const char*)"dateTime";
  m__tc_KPETrafficMeasure[0].type = CORBA::_tc_longlong_get();
  m__tc_KPETrafficMeasure[1].name = (const char*)"linkID";
  m__tc_KPETrafficMeasure[1].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[2].name = (const char*)"speed";
  m__tc_KPETrafficMeasure[2].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[3].name = (const char*)"occ";
  m__tc_KPETrafficMeasure[3].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[4].name = (const char*)"headway";
  m__tc_KPETrafficMeasure[4].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[5].name = (const char*)"vol";
  m__tc_KPETrafficMeasure[5].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[6].name = (const char*)"vol1";
  m__tc_KPETrafficMeasure[6].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[7].name = (const char*)"vol2";
  m__tc_KPETrafficMeasure[7].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[8].name = (const char*)"vol3";
  m__tc_KPETrafficMeasure[8].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[9].name = (const char*)"vol4";
  m__tc_KPETrafficMeasure[9].type = CORBA::_tc_long_get();
  m__tc_KPETrafficMeasure[10].name = (const char*)"vol5";
  m__tc_KPETrafficMeasure[10].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_KPETrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/KPETrafficMeasure:1.0", "KPETrafficMeasure",
    &m__tc_KPETrafficMeasure);

  VISAnyHelperManager::add(&s__tc_KPETrafficMeasure, _itransport_KPETrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::_tc_KPETrafficMeasure = &s__tc_KPETrafficMeasure;
  return itransport::_tc_KPETrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::KPETrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPETrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasure& _s) {
    _strm << _s.dateTime;

    _strm << _s.linkID;

    _strm << _s.speed;

    _strm << _s.occ;

    _strm << _s.headway;

    _strm << _s.vol;

    _strm << _s.vol1;

    _strm << _s.vol2;

    _strm << _s.vol3;

    _strm << _s.vol4;

    _strm << _s.vol5;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasure& _s) {
    _strm >> _s.dateTime;

    _strm >> _s.linkID;

    _strm >> _s.speed;

    _strm >> _s.occ;

    _strm >> _s.headway;

    _strm >> _s.vol;

    _strm >> _s.vol1;

    _strm >> _s.vol2;

    _strm >> _s.vol3;

    _strm >> _s.vol4;

    _strm >> _s.vol5;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasure*& _obj) {
  _obj = new itransport::KPETrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPETrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::KPETrafficMeasure_var& itransport::KPETrafficMeasure_var::operator=(itransport::KPETrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::KPETrafficMeasure_var& itransport::KPETrafficMeasure_var::operator=(const itransport::KPETrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::KPETrafficMeasure(*_var._ptr) : 
  (itransport::KPETrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::KPETrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPETrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::KPETrafficMeasure* itransport::KPETrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::KPETrafficMeasure[_nelems];
  }
  return (::itransport::KPETrafficMeasure *)NULL;
}

void itransport::KPETrafficMeasureSeq::freebuf(::itransport::KPETrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::KPETrafficMeasureSeq::KPETrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::KPETrafficMeasureSeq::KPETrafficMeasureSeq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::KPETrafficMeasure *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::KPETrafficMeasureSeq::KPETrafficMeasureSeq(const itransport::KPETrafficMeasureSeq& _seq) {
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

itransport::KPETrafficMeasureSeq::~KPETrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::KPETrafficMeasureSeq& itransport::KPETrafficMeasureSeq::operator=(const itransport::KPETrafficMeasureSeq& _seq) {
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

void itransport::KPETrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::KPETrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::KPETrafficMeasureSeq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               KPETrafficMeasure *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::KPETrafficMeasure *itransport::KPETrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::KPETrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::KPETrafficMeasure* itransport::KPETrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::KPETrafficMeasure*)(void*)_contents;
}

::itransport::KPETrafficMeasure& itransport::KPETrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPETrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::KPETrafficMeasure& itransport::KPETrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPETrafficMeasure *_null = 0; return (const ::itransport::KPETrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::KPETrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::KPETrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::KPETrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::KPETrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_KPETrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_KPETrafficMeasureSeq_AliasHelper(const itransport::KPETrafficMeasureSeq& _val);
    _itransport_KPETrafficMeasureSeq_AliasHelper(itransport::KPETrafficMeasureSeq *_val);
    _itransport_KPETrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPETrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_KPETrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPETrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPETrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPETrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_KPETrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPETrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::KPETrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_KPETrafficMeasureSeq_AliasHelper::_itransport_KPETrafficMeasureSeq_AliasHelper(const itransport::KPETrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasureSeq_get()),
    _data(new itransport::KPETrafficMeasureSeq(_val)) {}

_itransport_KPETrafficMeasureSeq_AliasHelper::_itransport_KPETrafficMeasureSeq_AliasHelper(itransport::KPETrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasureSeq_get()), _data(_val) {}

_itransport_KPETrafficMeasureSeq_AliasHelper::_itransport_KPETrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPETrafficMeasureSeq_get()),
    _data(new itransport::KPETrafficMeasureSeq()) {}

_itransport_KPETrafficMeasureSeq_AliasHelper::~_itransport_KPETrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_KPETrafficMeasureSeq_AliasHelper::_helper_info = "itransport::KPETrafficMeasureSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPETrafficMeasureSeq& _val) {
  _a.replace(new _itransport_KPETrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPETrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPETrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPETrafficMeasureSeq_AliasHelper* helper = _itransport_KPETrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPETrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::KPETrafficMeasure& itransport::KPETrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::KPETrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::KPETrafficMeasure& itransport::KPETrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::KPETrafficMeasureSeq*)_ptr)[_index];
  static const itransport::KPETrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPETrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPETrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPETrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasureSeq = _tc_KPETrafficMeasureSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPETrafficMeasureSeq_get() {
  if(itransport::_tc_KPETrafficMeasureSeq) return itransport::_tc_KPETrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_KPETrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_KPETrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_KPETrafficMeasureSeq_elem,
                           _itransport_KPETrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_KPETrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/KPETrafficMeasureSeq:1.0", "KPETrafficMeasureSeq",
   &m__tc_KPETrafficMeasureSeq_elem);
  return &s__tc_KPETrafficMeasureSeq;
}
class  _itransport_KPEEqtStatus_Helper : public VISAnyHelper {
  public:
    _itransport_KPEEqtStatus_Helper(const itransport::KPEEqtStatus& _val);
    _itransport_KPEEqtStatus_Helper(itransport::KPEEqtStatus *_val);
    _itransport_KPEEqtStatus_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPEEqtStatus_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_KPEEqtStatus_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPEEqtStatus); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPEEqtStatus_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPEEqtStatus_Helper*)helper;
      return (_itransport_KPEEqtStatus_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPEEqtStatus_Helper(tc);
    };

  private:
    itransport::KPEEqtStatus* _data;
    static const char* _helper_info;
};

_itransport_KPEEqtStatus_Helper::_itransport_KPEEqtStatus_Helper(const itransport::KPEEqtStatus& _val)
  : VISAnyHelper(itransport::_tc_KPEEqtStatus_get()),
    _data(new itransport::KPEEqtStatus(_val)) {}

_itransport_KPEEqtStatus_Helper::_itransport_KPEEqtStatus_Helper(itransport::KPEEqtStatus *_val)
  : VISAnyHelper(itransport::_tc_KPEEqtStatus_get()), _data(_val) {}

_itransport_KPEEqtStatus_Helper::_itransport_KPEEqtStatus_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPEEqtStatus_get()),
    _data(new itransport::KPEEqtStatus()) {}

_itransport_KPEEqtStatus_Helper::~_itransport_KPEEqtStatus_Helper() { delete _data; }

const char* _itransport_KPEEqtStatus_Helper::_helper_info = "itransport::KPEEqtStatus";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPEEqtStatus& _val) {
  _a.replace(new _itransport_KPEEqtStatus_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPEEqtStatus& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPEEqtStatus_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPEEqtStatus_Helper* helper = _itransport_KPEEqtStatus_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPEEqtStatus*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPEEqtStatus = _tc_KPEEqtStatus_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPEEqtStatus_get() {
  if(itransport::_tc_KPEEqtStatus) return itransport::_tc_KPEEqtStatus;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/KPEEqtStatus:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_KPEEqtStatus(2);
  m__tc_KPEEqtStatus.length(2);

  m__tc_KPEEqtStatus[0].name = (const char*)"eqt_id";
  m__tc_KPEEqtStatus[0].type = CORBA::_tc_string_get();
  m__tc_KPEEqtStatus[1].name = (const char*)"detectTime";
  m__tc_KPEEqtStatus[1].type = CORBA::_tc_longlong_get();

  static VISNamedContainerTypeCode s__tc_KPEEqtStatus(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/KPEEqtStatus:1.0", "KPEEqtStatus",
    &m__tc_KPEEqtStatus);

  VISAnyHelperManager::add(&s__tc_KPEEqtStatus, _itransport_KPEEqtStatus_Helper::factory);

  s_init = 0;
  itransport::_tc_KPEEqtStatus = &s__tc_KPEEqtStatus;
  return itransport::_tc_KPEEqtStatus;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::KPEEqtStatus::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPEEqtStatus::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatus& _s) {
    _strm << _s.eqt_id;

    _strm << _s.detectTime;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatus& _s) {
    _strm >> _s.eqt_id;

    _strm >> _s.detectTime;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatus* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatus*& _obj) {
  _obj = new itransport::KPEEqtStatus();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatus_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatus_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPEEqtStatus;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::KPEEqtStatus_var& itransport::KPEEqtStatus_var::operator=(itransport::KPEEqtStatus* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::KPEEqtStatus_var& itransport::KPEEqtStatus_var::operator=(const itransport::KPEEqtStatus_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::KPEEqtStatus(*_var._ptr) : 
  (itransport::KPEEqtStatus*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::KPEEqtStatusSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPEEqtStatusSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::KPEEqtStatus* itransport::KPEEqtStatusSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::KPEEqtStatus[_nelems];
  }
  return (::itransport::KPEEqtStatus *)NULL;
}

void itransport::KPEEqtStatusSeq::freebuf(::itransport::KPEEqtStatus *_data) {
  if (_data)
    delete[] _data;
}

itransport::KPEEqtStatusSeq::KPEEqtStatusSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::KPEEqtStatusSeq::KPEEqtStatusSeq(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             ::itransport::KPEEqtStatus *_data,
                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::KPEEqtStatusSeq::KPEEqtStatusSeq(const itransport::KPEEqtStatusSeq& _seq) {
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

itransport::KPEEqtStatusSeq::~KPEEqtStatusSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::KPEEqtStatusSeq& itransport::KPEEqtStatusSeq::operator=(const itransport::KPEEqtStatusSeq& _seq) {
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

void itransport::KPEEqtStatusSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::KPEEqtStatus *temp = allocbuf(_newlen);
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

void itransport::KPEEqtStatusSeq::replace(::CORBA::ULong _max,
                                          ::CORBA::ULong _len,
                                          KPEEqtStatus *_data,
                                          ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::KPEEqtStatus *itransport::KPEEqtStatusSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::KPEEqtStatus*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::KPEEqtStatus* itransport::KPEEqtStatusSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::KPEEqtStatus*)(void*)_contents;
}

::itransport::KPEEqtStatus& itransport::KPEEqtStatusSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPEEqtStatus *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::KPEEqtStatus& itransport::KPEEqtStatusSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPEEqtStatus *_null = 0; return (const ::itransport::KPEEqtStatus&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::KPEEqtStatus*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatusSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatusSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::KPEEqtStatusSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::KPEEqtStatusSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatusSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatusSeq_ptr& _obj) {
  _obj = new itransport::KPEEqtStatusSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_KPEEqtStatusSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_KPEEqtStatusSeq_AliasHelper(const itransport::KPEEqtStatusSeq& _val);
    _itransport_KPEEqtStatusSeq_AliasHelper(itransport::KPEEqtStatusSeq *_val);
    _itransport_KPEEqtStatusSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPEEqtStatusSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_KPEEqtStatusSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPEEqtStatusSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPEEqtStatusSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPEEqtStatusSeq_AliasHelper*)helper;
      return (_itransport_KPEEqtStatusSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPEEqtStatusSeq_AliasHelper(tc);
    };

  private:
    itransport::KPEEqtStatusSeq* _data;
    static const char* _helper_info;
};

_itransport_KPEEqtStatusSeq_AliasHelper::_itransport_KPEEqtStatusSeq_AliasHelper(const itransport::KPEEqtStatusSeq& _val)
  : VISAnyHelper(itransport::_tc_KPEEqtStatusSeq_get()),
    _data(new itransport::KPEEqtStatusSeq(_val)) {}

_itransport_KPEEqtStatusSeq_AliasHelper::_itransport_KPEEqtStatusSeq_AliasHelper(itransport::KPEEqtStatusSeq *_val)
  : VISAnyHelper(itransport::_tc_KPEEqtStatusSeq_get()), _data(_val) {}

_itransport_KPEEqtStatusSeq_AliasHelper::_itransport_KPEEqtStatusSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPEEqtStatusSeq_get()),
    _data(new itransport::KPEEqtStatusSeq()) {}

_itransport_KPEEqtStatusSeq_AliasHelper::~_itransport_KPEEqtStatusSeq_AliasHelper() { delete _data; }

const char* _itransport_KPEEqtStatusSeq_AliasHelper::_helper_info = "itransport::KPEEqtStatusSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPEEqtStatusSeq& _val) {
  _a.replace(new _itransport_KPEEqtStatusSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPEEqtStatusSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPEEqtStatusSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPEEqtStatusSeq_AliasHelper* helper = _itransport_KPEEqtStatusSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPEEqtStatusSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::KPEEqtStatus& itransport::KPEEqtStatusSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::KPEEqtStatusSeq _tmp;
  return _tmp[_index];
}

const ::itransport::KPEEqtStatus& itransport::KPEEqtStatusSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::KPEEqtStatusSeq*)_ptr)[_index];
  static const itransport::KPEEqtStatusSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEEqtStatusSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEEqtStatusSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPEEqtStatusSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPEEqtStatusSeq = _tc_KPEEqtStatusSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPEEqtStatusSeq_get() {
  if(itransport::_tc_KPEEqtStatusSeq) return itransport::_tc_KPEEqtStatusSeq;

  static VISBoundContentTypeCode m__tc_KPEEqtStatusSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_KPEEqtStatus_get());
  VISAnyHelperManager::add(&m__tc_KPEEqtStatusSeq_elem,
                           _itransport_KPEEqtStatusSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_KPEEqtStatusSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/KPEEqtStatusSeq:1.0", "KPEEqtStatusSeq",
   &m__tc_KPEEqtStatusSeq_elem);
  return &s__tc_KPEEqtStatusSeq;
}
