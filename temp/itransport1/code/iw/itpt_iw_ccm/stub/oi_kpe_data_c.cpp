/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_kpe_data_c.h"
class  _itransport_KPEMCETrafficMeasure_Helper : public VISAnyHelper {
  public:
    _itransport_KPEMCETrafficMeasure_Helper(const itransport::KPEMCETrafficMeasure& _val);
    _itransport_KPEMCETrafficMeasure_Helper(itransport::KPEMCETrafficMeasure *_val);
    _itransport_KPEMCETrafficMeasure_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPEMCETrafficMeasure_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_KPEMCETrafficMeasure_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPEMCETrafficMeasure); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPEMCETrafficMeasure_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPEMCETrafficMeasure_Helper*)helper;
      return (_itransport_KPEMCETrafficMeasure_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPEMCETrafficMeasure_Helper(tc);
    };

  private:
    itransport::KPEMCETrafficMeasure* _data;
    static const char* _helper_info;
};

_itransport_KPEMCETrafficMeasure_Helper::_itransport_KPEMCETrafficMeasure_Helper(const itransport::KPEMCETrafficMeasure& _val)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasure_get()),
    _data(new itransport::KPEMCETrafficMeasure(_val)) {}

_itransport_KPEMCETrafficMeasure_Helper::_itransport_KPEMCETrafficMeasure_Helper(itransport::KPEMCETrafficMeasure *_val)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasure_get()), _data(_val) {}

_itransport_KPEMCETrafficMeasure_Helper::_itransport_KPEMCETrafficMeasure_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasure_get()),
    _data(new itransport::KPEMCETrafficMeasure()) {}

_itransport_KPEMCETrafficMeasure_Helper::~_itransport_KPEMCETrafficMeasure_Helper() { delete _data; }

const char* _itransport_KPEMCETrafficMeasure_Helper::_helper_info = "itransport::KPEMCETrafficMeasure";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPEMCETrafficMeasure& _val) {
  _a.replace(new _itransport_KPEMCETrafficMeasure_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPEMCETrafficMeasure& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPEMCETrafficMeasure_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPEMCETrafficMeasure_Helper* helper = _itransport_KPEMCETrafficMeasure_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPEMCETrafficMeasure*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasure = _tc_KPEMCETrafficMeasure_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPEMCETrafficMeasure_get() {
  if(itransport::_tc_KPEMCETrafficMeasure) return itransport::_tc_KPEMCETrafficMeasure;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/KPEMCETrafficMeasure:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_KPEMCETrafficMeasure(11);
  m__tc_KPEMCETrafficMeasure.length(11);

  m__tc_KPEMCETrafficMeasure[0].name = (const char*)"dateTime";
  m__tc_KPEMCETrafficMeasure[0].type = CORBA::_tc_longlong_get();
  m__tc_KPEMCETrafficMeasure[1].name = (const char*)"linkID";
  m__tc_KPEMCETrafficMeasure[1].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[2].name = (const char*)"speed";
  m__tc_KPEMCETrafficMeasure[2].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[3].name = (const char*)"occ";
  m__tc_KPEMCETrafficMeasure[3].type = CORBA::_tc_float_get();
  m__tc_KPEMCETrafficMeasure[4].name = (const char*)"headway";
  m__tc_KPEMCETrafficMeasure[4].type = CORBA::_tc_float_get();
  m__tc_KPEMCETrafficMeasure[5].name = (const char*)"vol";
  m__tc_KPEMCETrafficMeasure[5].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[6].name = (const char*)"vol1";
  m__tc_KPEMCETrafficMeasure[6].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[7].name = (const char*)"vol2";
  m__tc_KPEMCETrafficMeasure[7].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[8].name = (const char*)"vol3";
  m__tc_KPEMCETrafficMeasure[8].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[9].name = (const char*)"vol4";
  m__tc_KPEMCETrafficMeasure[9].type = CORBA::_tc_long_get();
  m__tc_KPEMCETrafficMeasure[10].name = (const char*)"vol5";
  m__tc_KPEMCETrafficMeasure[10].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_KPEMCETrafficMeasure(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/KPEMCETrafficMeasure:1.0", "KPEMCETrafficMeasure",
    &m__tc_KPEMCETrafficMeasure);

  VISAnyHelperManager::add(&s__tc_KPEMCETrafficMeasure, _itransport_KPEMCETrafficMeasure_Helper::factory);

  s_init = 0;
  itransport::_tc_KPEMCETrafficMeasure = &s__tc_KPEMCETrafficMeasure;
  return itransport::_tc_KPEMCETrafficMeasure;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::KPEMCETrafficMeasure::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPEMCETrafficMeasure::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasure& _s) {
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

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasure& _s) {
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

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasure* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasure*& _obj) {
  _obj = new itransport::KPEMCETrafficMeasure();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasure_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasure_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPEMCETrafficMeasure;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::KPEMCETrafficMeasure_var& itransport::KPEMCETrafficMeasure_var::operator=(itransport::KPEMCETrafficMeasure* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::KPEMCETrafficMeasure_var& itransport::KPEMCETrafficMeasure_var::operator=(const itransport::KPEMCETrafficMeasure_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::KPEMCETrafficMeasure(*_var._ptr) : 
  (itransport::KPEMCETrafficMeasure*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::KPEMCETrafficMeasureSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::KPEMCETrafficMeasureSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::KPEMCETrafficMeasure* itransport::KPEMCETrafficMeasureSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::KPEMCETrafficMeasure[_nelems];
  }
  return (::itransport::KPEMCETrafficMeasure *)NULL;
}

void itransport::KPEMCETrafficMeasureSeq::freebuf(::itransport::KPEMCETrafficMeasure *_data) {
  if (_data)
    delete[] _data;
}

itransport::KPEMCETrafficMeasureSeq::KPEMCETrafficMeasureSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::KPEMCETrafficMeasureSeq::KPEMCETrafficMeasureSeq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::KPEMCETrafficMeasure *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::KPEMCETrafficMeasureSeq::KPEMCETrafficMeasureSeq(const itransport::KPEMCETrafficMeasureSeq& _seq) {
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

itransport::KPEMCETrafficMeasureSeq::~KPEMCETrafficMeasureSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::KPEMCETrafficMeasureSeq& itransport::KPEMCETrafficMeasureSeq::operator=(const itransport::KPEMCETrafficMeasureSeq& _seq) {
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

void itransport::KPEMCETrafficMeasureSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::KPEMCETrafficMeasure *temp = allocbuf(_newlen);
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

void itransport::KPEMCETrafficMeasureSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  KPEMCETrafficMeasure *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::KPEMCETrafficMeasure *itransport::KPEMCETrafficMeasureSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::KPEMCETrafficMeasure*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::KPEMCETrafficMeasure* itransport::KPEMCETrafficMeasureSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::KPEMCETrafficMeasure*)(void*)_contents;
}

::itransport::KPEMCETrafficMeasure& itransport::KPEMCETrafficMeasureSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPEMCETrafficMeasure *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::KPEMCETrafficMeasure& itransport::KPEMCETrafficMeasureSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::KPEMCETrafficMeasure *_null = 0; return (const ::itransport::KPEMCETrafficMeasure&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::KPEMCETrafficMeasure*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasureSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasureSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::KPEMCETrafficMeasureSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::KPEMCETrafficMeasureSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasureSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasureSeq_ptr& _obj) {
  _obj = new itransport::KPEMCETrafficMeasureSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_KPEMCETrafficMeasureSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_KPEMCETrafficMeasureSeq_AliasHelper(const itransport::KPEMCETrafficMeasureSeq& _val);
    _itransport_KPEMCETrafficMeasureSeq_AliasHelper(itransport::KPEMCETrafficMeasureSeq *_val);
    _itransport_KPEMCETrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_KPEMCETrafficMeasureSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_KPEMCETrafficMeasureSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::KPEMCETrafficMeasureSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_KPEMCETrafficMeasureSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_KPEMCETrafficMeasureSeq_AliasHelper*)helper;
      return (_itransport_KPEMCETrafficMeasureSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_KPEMCETrafficMeasureSeq_AliasHelper(tc);
    };

  private:
    itransport::KPEMCETrafficMeasureSeq* _data;
    static const char* _helper_info;
};

_itransport_KPEMCETrafficMeasureSeq_AliasHelper::_itransport_KPEMCETrafficMeasureSeq_AliasHelper(const itransport::KPEMCETrafficMeasureSeq& _val)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasureSeq_get()),
    _data(new itransport::KPEMCETrafficMeasureSeq(_val)) {}

_itransport_KPEMCETrafficMeasureSeq_AliasHelper::_itransport_KPEMCETrafficMeasureSeq_AliasHelper(itransport::KPEMCETrafficMeasureSeq *_val)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasureSeq_get()), _data(_val) {}

_itransport_KPEMCETrafficMeasureSeq_AliasHelper::_itransport_KPEMCETrafficMeasureSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_KPEMCETrafficMeasureSeq_get()),
    _data(new itransport::KPEMCETrafficMeasureSeq()) {}

_itransport_KPEMCETrafficMeasureSeq_AliasHelper::~_itransport_KPEMCETrafficMeasureSeq_AliasHelper() { delete _data; }

const char* _itransport_KPEMCETrafficMeasureSeq_AliasHelper::_helper_info = "itransport::KPEMCETrafficMeasureSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::KPEMCETrafficMeasureSeq& _val) {
  _a.replace(new _itransport_KPEMCETrafficMeasureSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::KPEMCETrafficMeasureSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_KPEMCETrafficMeasureSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_KPEMCETrafficMeasureSeq_AliasHelper* helper = _itransport_KPEMCETrafficMeasureSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::KPEMCETrafficMeasureSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::KPEMCETrafficMeasure& itransport::KPEMCETrafficMeasureSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::KPEMCETrafficMeasureSeq _tmp;
  return _tmp[_index];
}

const ::itransport::KPEMCETrafficMeasure& itransport::KPEMCETrafficMeasureSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::KPEMCETrafficMeasureSeq*)_ptr)[_index];
  static const itransport::KPEMCETrafficMeasureSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::KPEMCETrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::KPEMCETrafficMeasureSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::KPEMCETrafficMeasureSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasureSeq = _tc_KPEMCETrafficMeasureSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_KPEMCETrafficMeasureSeq_get() {
  if(itransport::_tc_KPEMCETrafficMeasureSeq) return itransport::_tc_KPEMCETrafficMeasureSeq;

  static VISBoundContentTypeCode m__tc_KPEMCETrafficMeasureSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_KPEMCETrafficMeasure_get());
  VISAnyHelperManager::add(&m__tc_KPEMCETrafficMeasureSeq_elem,
                           _itransport_KPEMCETrafficMeasureSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_KPEMCETrafficMeasureSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/KPEMCETrafficMeasureSeq:1.0", "KPEMCETrafficMeasureSeq",
   &m__tc_KPEMCETrafficMeasureSeq_elem);
  return &s__tc_KPEMCETrafficMeasureSeq;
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
