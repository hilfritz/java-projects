/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_glide_data_c.h"

#if defined(MSVCNEWDLL_BUG)
void *itransport::WordSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::WordSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::UShort* itransport::WordSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::UShort[_nelems];
  }
  return (::CORBA::UShort *)NULL;
}

void itransport::WordSeq::freebuf(::CORBA::UShort *_data) {
  if (_data)
    delete[] _data;
}

itransport::WordSeq::WordSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::WordSeq::WordSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                             ::CORBA::UShort *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::WordSeq::WordSeq(const itransport::WordSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::UShort)));
  }
  _release_flag = 1;
}

itransport::WordSeq::~WordSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::WordSeq& itransport::WordSeq::operator=(const itransport::WordSeq& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::UShort)));
  }
  return *this;
}

void itransport::WordSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::UShort *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::UShort)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::WordSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                  ::CORBA::UShort *_data,
                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::UShort *itransport::WordSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::UShort*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::UShort* itransport::WordSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::UShort*)(void*)_contents;
}

::CORBA::UShort& itransport::WordSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::UShort *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::UShort& itransport::WordSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::UShort *_null = 0; return (const ::CORBA::UShort&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::UShort*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::WordSeq& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::WordSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::WordSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::WordSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::WordSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::WordSeq_ptr& _obj) {
  _obj = new itransport::WordSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_WordSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_WordSeq_AliasHelper(const itransport::WordSeq& _val);
    _itransport_WordSeq_AliasHelper(itransport::WordSeq *_val);
    _itransport_WordSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_WordSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_WordSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::WordSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_WordSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_WordSeq_AliasHelper*)helper;
      return (_itransport_WordSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_WordSeq_AliasHelper(tc);
    };

  private:
    itransport::WordSeq* _data;
    static const char* _helper_info;
};

_itransport_WordSeq_AliasHelper::_itransport_WordSeq_AliasHelper(const itransport::WordSeq& _val)
  : VISAnyHelper(itransport::_tc_WordSeq_get()),
    _data(new itransport::WordSeq(_val)) {}

_itransport_WordSeq_AliasHelper::_itransport_WordSeq_AliasHelper(itransport::WordSeq *_val)
  : VISAnyHelper(itransport::_tc_WordSeq_get()), _data(_val) {}

_itransport_WordSeq_AliasHelper::_itransport_WordSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_WordSeq_get()),
    _data(new itransport::WordSeq()) {}

_itransport_WordSeq_AliasHelper::~_itransport_WordSeq_AliasHelper() { delete _data; }

const char* _itransport_WordSeq_AliasHelper::_helper_info = "itransport::WordSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::WordSeq& _val) {
  _a.replace(new _itransport_WordSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::WordSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_WordSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_WordSeq_AliasHelper* helper = _itransport_WordSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::WordSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::UShort& itransport::WordSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::WordSeq _tmp;
  return _tmp[_index];
}

const ::CORBA::UShort& itransport::WordSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::WordSeq*)_ptr)[_index];
  static const itransport::WordSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::WordSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::WordSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::WordSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_WordSeq = _tc_WordSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_WordSeq_get() {
  if(itransport::_tc_WordSeq) return itransport::_tc_WordSeq;

  static VISBoundContentTypeCode m__tc_WordSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_ushort_get());
  VISAnyHelperManager::add(&m__tc_WordSeq_elem,
                           _itransport_WordSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_WordSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/WordSeq:1.0",
   "WordSeq", &m__tc_WordSeq_elem);
  return &s__tc_WordSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::LongSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LongSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Long* itransport::LongSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Long[_nelems];
  }
  return (::CORBA::Long *)NULL;
}

void itransport::LongSeq::freebuf(::CORBA::Long *_data) {
  if (_data)
    delete[] _data;
}

itransport::LongSeq::LongSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::LongSeq::LongSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                             ::CORBA::Long *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::LongSeq::LongSeq(const itransport::LongSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Long)));
  }
  _release_flag = 1;
}

itransport::LongSeq::~LongSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::LongSeq& itransport::LongSeq::operator=(const itransport::LongSeq& _seq) {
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

void itransport::LongSeq::length(::CORBA::ULong _newlen) {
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

void itransport::LongSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                  ::CORBA::Long *_data,
                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Long *itransport::LongSeq::get_buffer(::CORBA::Boolean orphan) {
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

const ::CORBA::Long* itransport::LongSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Long*)(void*)_contents;
}

::CORBA::Long& itransport::LongSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Long& itransport::LongSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Long *_null = 0; return (const ::CORBA::Long&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Long*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongSeq& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::LongSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::LongSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongSeq_ptr& _obj) {
  _obj = new itransport::LongSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_LongSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_LongSeq_AliasHelper(const itransport::LongSeq& _val);
    _itransport_LongSeq_AliasHelper(itransport::LongSeq *_val);
    _itransport_LongSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LongSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_LongSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LongSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LongSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LongSeq_AliasHelper*)helper;
      return (_itransport_LongSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LongSeq_AliasHelper(tc);
    };

  private:
    itransport::LongSeq* _data;
    static const char* _helper_info;
};

_itransport_LongSeq_AliasHelper::_itransport_LongSeq_AliasHelper(const itransport::LongSeq& _val)
  : VISAnyHelper(itransport::_tc_LongSeq_get()),
    _data(new itransport::LongSeq(_val)) {}

_itransport_LongSeq_AliasHelper::_itransport_LongSeq_AliasHelper(itransport::LongSeq *_val)
  : VISAnyHelper(itransport::_tc_LongSeq_get()), _data(_val) {}

_itransport_LongSeq_AliasHelper::_itransport_LongSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LongSeq_get()),
    _data(new itransport::LongSeq()) {}

_itransport_LongSeq_AliasHelper::~_itransport_LongSeq_AliasHelper() { delete _data; }

const char* _itransport_LongSeq_AliasHelper::_helper_info = "itransport::LongSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LongSeq& _val) {
  _a.replace(new _itransport_LongSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LongSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LongSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_LongSeq_AliasHelper* helper = _itransport_LongSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LongSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Long& itransport::LongSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::LongSeq _tmp;
  return _tmp[_index];
}

const ::CORBA::Long& itransport::LongSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::LongSeq*)_ptr)[_index];
  static const itransport::LongSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LongSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LongSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LongSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LongSeq = _tc_LongSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LongSeq_get() {
  if(itransport::_tc_LongSeq) return itransport::_tc_LongSeq;

  static VISBoundContentTypeCode m__tc_LongSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_long_get());
  VISAnyHelperManager::add(&m__tc_LongSeq_elem,
                           _itransport_LongSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_LongSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/LongSeq:1.0",
   "LongSeq", &m__tc_LongSeq_elem);
  return &s__tc_LongSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::ssBitmapSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::ssBitmapSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::ULong* itransport::ssBitmapSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::ULong[_nelems];
  }
  return (::CORBA::ULong *)NULL;
}

void itransport::ssBitmapSeq::freebuf(::CORBA::ULong *_data) {
  if (_data)
    delete[] _data;
}

itransport::ssBitmapSeq::ssBitmapSeq() {
  _num_allocated = 0;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::ssBitmapSeq::ssBitmapSeq( ::CORBA::ULong _len,
                                     ::CORBA::ULong *_data,
                                     ::CORBA::Boolean _release) {
  if (_len > 8) {
    _num_allocated = _count = 0;
    _contents = (::CORBA::ULong *) NULL;
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(return;)
  }
  _num_allocated = _len;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::ssBitmapSeq::ssBitmapSeq(const itransport::ssBitmapSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::ULong)));
  }
  _release_flag = 1;
}

itransport::ssBitmapSeq::~ssBitmapSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::ssBitmapSeq& itransport::ssBitmapSeq::operator=(const itransport::ssBitmapSeq& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::ULong)));
  }
  return *this;
}

void itransport::ssBitmapSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > 8) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(return;)
  }
  if (_newlen > _num_allocated) {
    ::CORBA::ULong *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::ULong)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::ssBitmapSeq::replace(::CORBA::ULong _len,
                                      ::CORBA::ULong *_data,
                                      ::CORBA::Boolean _release) {
  if (_len > 8) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(return;)
  }
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _len;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::ULong *itransport::ssBitmapSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::ULong*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::ULong* itransport::ssBitmapSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::ULong*)(void*)_contents;
}

::CORBA::ULong& itransport::ssBitmapSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::ULong *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::ULong& itransport::ssBitmapSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::ULong *_null = 0; return (const ::CORBA::ULong&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::ULong*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ssBitmapSeq& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ssBitmapSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;
  if (t_count > 8) {
    VISTHROW(::CORBA::MARSHAL())
    VISRETURN(return _strm;)
  }

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::ssBitmapSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::ssBitmapSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ssBitmapSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ssBitmapSeq_ptr& _obj) {
  _obj = new itransport::ssBitmapSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_ssBitmapSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_ssBitmapSeq_AliasHelper(const itransport::ssBitmapSeq& _val);
    _itransport_ssBitmapSeq_AliasHelper(itransport::ssBitmapSeq *_val);
    _itransport_ssBitmapSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_ssBitmapSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_ssBitmapSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::ssBitmapSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_ssBitmapSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_ssBitmapSeq_AliasHelper*)helper;
      return (_itransport_ssBitmapSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_ssBitmapSeq_AliasHelper(tc);
    };

  private:
    itransport::ssBitmapSeq* _data;
    static const char* _helper_info;
};

_itransport_ssBitmapSeq_AliasHelper::_itransport_ssBitmapSeq_AliasHelper(const itransport::ssBitmapSeq& _val)
  : VISAnyHelper(itransport::_tc_ssBitmapSeq_get()),
    _data(new itransport::ssBitmapSeq(_val)) {}

_itransport_ssBitmapSeq_AliasHelper::_itransport_ssBitmapSeq_AliasHelper(itransport::ssBitmapSeq *_val)
  : VISAnyHelper(itransport::_tc_ssBitmapSeq_get()), _data(_val) {}

_itransport_ssBitmapSeq_AliasHelper::_itransport_ssBitmapSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_ssBitmapSeq_get()),
    _data(new itransport::ssBitmapSeq()) {}

_itransport_ssBitmapSeq_AliasHelper::~_itransport_ssBitmapSeq_AliasHelper() { delete _data; }

const char* _itransport_ssBitmapSeq_AliasHelper::_helper_info = "itransport::ssBitmapSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::ssBitmapSeq& _val) {
  _a.replace(new _itransport_ssBitmapSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::ssBitmapSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_ssBitmapSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_ssBitmapSeq_AliasHelper* helper = _itransport_ssBitmapSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::ssBitmapSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::ULong& itransport::ssBitmapSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::ssBitmapSeq _tmp;
  return _tmp[_index];
}

const ::CORBA::ULong& itransport::ssBitmapSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::ssBitmapSeq*)_ptr)[_index];
  static const itransport::ssBitmapSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::ssBitmapSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::ssBitmapSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::ssBitmapSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_ssBitmapSeq = _tc_ssBitmapSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_ssBitmapSeq_get() {
  if(itransport::_tc_ssBitmapSeq) return itransport::_tc_ssBitmapSeq;

  static VISBoundContentTypeCode m__tc_ssBitmapSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 8, CORBA::_tc_ulong_get());
  VISAnyHelperManager::add(&m__tc_ssBitmapSeq_elem,
                           _itransport_ssBitmapSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_ssBitmapSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/ssBitmapSeq:1.0",
   "ssBitmapSeq", &m__tc_ssBitmapSeq_elem);
  return &s__tc_ssBitmapSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::octetSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::octetSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Octet* itransport::octetSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Octet[_nelems];
  }
  return (::CORBA::Octet *)NULL;
}

void itransport::octetSeq::freebuf(::CORBA::Octet *_data) {
  if (_data)
    delete[] _data;
}

itransport::octetSeq::octetSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::octetSeq::octetSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                               ::CORBA::Octet *_data,
                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::octetSeq::octetSeq(const itransport::octetSeq& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Octet)));
  }
  _release_flag = 1;
}

itransport::octetSeq::~octetSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::octetSeq& itransport::octetSeq::operator=(const itransport::octetSeq& _seq) {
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

void itransport::octetSeq::length(::CORBA::ULong _newlen) {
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

void itransport::octetSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::CORBA::Octet *_data,
                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Octet *itransport::octetSeq::get_buffer(::CORBA::Boolean orphan) {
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

const ::CORBA::Octet* itransport::octetSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Octet*)(void*)_contents;
}

::CORBA::Octet& itransport::octetSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Octet& itransport::octetSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return (const ::CORBA::Octet&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Octet*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::octetSeq& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::octetSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::octetSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::octetSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::octetSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::octetSeq_ptr& _obj) {
  _obj = new itransport::octetSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_octetSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_octetSeq_AliasHelper(const itransport::octetSeq& _val);
    _itransport_octetSeq_AliasHelper(itransport::octetSeq *_val);
    _itransport_octetSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_octetSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_octetSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::octetSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_octetSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_octetSeq_AliasHelper*)helper;
      return (_itransport_octetSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_octetSeq_AliasHelper(tc);
    };

  private:
    itransport::octetSeq* _data;
    static const char* _helper_info;
};

_itransport_octetSeq_AliasHelper::_itransport_octetSeq_AliasHelper(const itransport::octetSeq& _val)
  : VISAnyHelper(itransport::_tc_octetSeq_get()),
    _data(new itransport::octetSeq(_val)) {}

_itransport_octetSeq_AliasHelper::_itransport_octetSeq_AliasHelper(itransport::octetSeq *_val)
  : VISAnyHelper(itransport::_tc_octetSeq_get()), _data(_val) {}

_itransport_octetSeq_AliasHelper::_itransport_octetSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_octetSeq_get()),
    _data(new itransport::octetSeq()) {}

_itransport_octetSeq_AliasHelper::~_itransport_octetSeq_AliasHelper() { delete _data; }

const char* _itransport_octetSeq_AliasHelper::_helper_info = "itransport::octetSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::octetSeq& _val) {
  _a.replace(new _itransport_octetSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::octetSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_octetSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_octetSeq_AliasHelper* helper = _itransport_octetSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::octetSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::CORBA::Octet& itransport::octetSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::octetSeq _tmp;
  return _tmp[_index];
}

const ::CORBA::Octet& itransport::octetSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::octetSeq*)_ptr)[_index];
  static const itransport::octetSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::octetSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::octetSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::octetSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_octetSeq = _tc_octetSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_octetSeq_get() {
  if(itransport::_tc_octetSeq) return itransport::_tc_octetSeq;

  static VISBoundContentTypeCode m__tc_octetSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_octet_get());
  VISAnyHelperManager::add(&m__tc_octetSeq_elem,
                           _itransport_octetSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_octetSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/octetSeq:1.0",
   "octetSeq", &m__tc_octetSeq_elem);
  return &s__tc_octetSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::StringSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::StringSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

char** itransport::StringSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    char* *ret = new char*[_nelems];
    memset(ret, 0, size_t(_nelems) * sizeof(char*));
    return ret;
  }
  return (char* *)NULL;
}

void itransport::StringSeq::freebuf(char* *_data) {
  if (_data)
    delete[] _data;
}

void itransport::StringSeq::freebuf_elems(char* *_data, ::CORBA::ULong _nelems) {
  if (_data) {
    for (::CORBA::ULong i = 0; i < _nelems; i++) {
      ::CORBA::string_free(_data[i]);
      _data[i] = (char *) NULL;
    }
    delete[] _data;
  }
}

itransport::StringSeq::StringSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::StringSeq::StringSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                 char* *_data, ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::StringSeq::StringSeq(const itransport::StringSeq& _seq) {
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

itransport::StringSeq::~StringSeq() {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
}

itransport::StringSeq& itransport::StringSeq::operator=(const itransport::StringSeq& _seq) {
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

void itransport::StringSeq::length(::CORBA::ULong _newlen) {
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

void itransport::StringSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                    char* *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf_elems(_contents, _num_allocated);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

char* *itransport::StringSeq::get_buffer(::CORBA::Boolean orphan) {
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

const char* const * itransport::StringSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const char* const *)(void*)_contents;
}

itransport::StringSeq::Sequence_StringSeq itransport::StringSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::StringSeq::Sequence_StringSeq(_tmp, (::CORBA::Boolean) 0);)
  }
  return itransport::StringSeq::Sequence_StringSeq(_contents[_index], _release_flag);
}

const itransport::StringSeq::Sequence_StringSeq itransport::StringSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(char* _tmp = (char*)NULL; return itransport::StringSeq::Sequence_StringSeq(_tmp, (::CORBA::Boolean) 0);)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return itransport::StringSeq::Sequence_StringSeq(((StringSeq*)this)->_contents[_index], _release_flag);
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::StringSeq::freebuf_elems(_seq._contents, _seq._count);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::StringSeq::allocbuf(t_count);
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

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringSeq_ptr& _obj) {
  _obj = new itransport::StringSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_StringSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_StringSeq_AliasHelper(const itransport::StringSeq& _val);
    _itransport_StringSeq_AliasHelper(itransport::StringSeq *_val);
    _itransport_StringSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_StringSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_StringSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::StringSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_StringSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_StringSeq_AliasHelper*)helper;
      return (_itransport_StringSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_StringSeq_AliasHelper(tc);
    };

  private:
    itransport::StringSeq* _data;
    static const char* _helper_info;
};

_itransport_StringSeq_AliasHelper::_itransport_StringSeq_AliasHelper(const itransport::StringSeq& _val)
  : VISAnyHelper(itransport::_tc_StringSeq_get()),
    _data(new itransport::StringSeq(_val)) {}

_itransport_StringSeq_AliasHelper::_itransport_StringSeq_AliasHelper(itransport::StringSeq *_val)
  : VISAnyHelper(itransport::_tc_StringSeq_get()), _data(_val) {}

_itransport_StringSeq_AliasHelper::_itransport_StringSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_StringSeq_get()),
    _data(new itransport::StringSeq()) {}

_itransport_StringSeq_AliasHelper::~_itransport_StringSeq_AliasHelper() { delete _data; }

const char* _itransport_StringSeq_AliasHelper::_helper_info = "itransport::StringSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::StringSeq& _val) {
  _a.replace(new _itransport_StringSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::StringSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_StringSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_StringSeq_AliasHelper* helper = _itransport_StringSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::StringSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

itransport::StringSeq::Sequence_StringSeq itransport::StringSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::StringSeq::Sequence_StringSeq(_tmp, (::CORBA::Boolean)0);)
}

const itransport::StringSeq::Sequence_StringSeq itransport::StringSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::StringSeq*)_ptr)[_index];
  VISTHROW(::CORBA::BAD_PARAM())
  VISRETURN(static char* _tmp = (char*)NULL;
            return itransport::StringSeq::Sequence_StringSeq(_tmp, (::CORBA::Boolean) 0);)
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::StringSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::StringSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::StringSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_StringSeq = _tc_StringSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_StringSeq_get() {
  if(itransport::_tc_StringSeq) return itransport::_tc_StringSeq;

  static VISBoundContentTypeCode m__tc_StringSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_string_get());
  VISAnyHelperManager::add(&m__tc_StringSeq_elem,
                           _itransport_StringSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_StringSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/StringSeq:1.0",
   "StringSeq", &m__tc_StringSeq_elem);
  return &s__tc_StringSeq;
}
class  _itransport_SiteSSStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteSSStruct_Helper(const itransport::SiteSSStruct& _val);
    _itransport_SiteSSStruct_Helper(itransport::SiteSSStruct *_val);
    _itransport_SiteSSStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSSStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSSStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSSStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSSStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSSStruct_Helper*)helper;
      return (_itransport_SiteSSStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSSStruct_Helper(tc);
    };

  private:
    itransport::SiteSSStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteSSStruct_Helper::_itransport_SiteSSStruct_Helper(const itransport::SiteSSStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteSSStruct_get()),
    _data(new itransport::SiteSSStruct(_val)) {}

_itransport_SiteSSStruct_Helper::_itransport_SiteSSStruct_Helper(itransport::SiteSSStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteSSStruct_get()), _data(_val) {}

_itransport_SiteSSStruct_Helper::_itransport_SiteSSStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSSStruct_get()),
    _data(new itransport::SiteSSStruct()) {}

_itransport_SiteSSStruct_Helper::~_itransport_SiteSSStruct_Helper() { delete _data; }

const char* _itransport_SiteSSStruct_Helper::_helper_info = "itransport::SiteSSStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSSStruct& _val) {
  _a.replace(new _itransport_SiteSSStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSSStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSSStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSSStruct_Helper* helper = _itransport_SiteSSStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSSStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSSStruct = _tc_SiteSSStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSSStruct_get() {
  if(itransport::_tc_SiteSSStruct) return itransport::_tc_SiteSSStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteSSStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteSSStruct(2);
  m__tc_SiteSSStruct.length(2);

  m__tc_SiteSSStruct[0].name = (const char*)"siteId";
  m__tc_SiteSSStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteSSStruct[1].name = (const char*)"ssNo";
  m__tc_SiteSSStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SiteSSStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteSSStruct:1.0", "SiteSSStruct",
    &m__tc_SiteSSStruct);

  VISAnyHelperManager::add(&s__tc_SiteSSStruct, _itransport_SiteSSStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteSSStruct = &s__tc_SiteSSStruct;
  return itransport::_tc_SiteSSStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSSStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSSStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.ssNo;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.ssNo;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStruct*& _obj) {
  _obj = new itransport::SiteSSStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSSStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteSSStruct_var& itransport::SiteSSStruct_var::operator=(itransport::SiteSSStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteSSStruct_var& itransport::SiteSSStruct_var::operator=(const itransport::SiteSSStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteSSStruct(*_var._ptr) : 
  (itransport::SiteSSStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSSStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSSStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteSSStruct* itransport::SiteSSStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteSSStruct[_nelems];
  }
  return (::itransport::SiteSSStruct *)NULL;
}

void itransport::SiteSSStructSeq::freebuf(::itransport::SiteSSStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteSSStructSeq::SiteSSStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteSSStructSeq::SiteSSStructSeq(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             ::itransport::SiteSSStruct *_data,
                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteSSStructSeq::SiteSSStructSeq(const itransport::SiteSSStructSeq& _seq) {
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

itransport::SiteSSStructSeq::~SiteSSStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteSSStructSeq& itransport::SiteSSStructSeq::operator=(const itransport::SiteSSStructSeq& _seq) {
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

void itransport::SiteSSStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteSSStruct *temp = allocbuf(_newlen);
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

void itransport::SiteSSStructSeq::replace(::CORBA::ULong _max,
                                          ::CORBA::ULong _len,
                                          SiteSSStruct *_data,
                                          ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteSSStruct *itransport::SiteSSStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteSSStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteSSStruct* itransport::SiteSSStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteSSStruct*)(void*)_contents;
}

::itransport::SiteSSStruct& itransport::SiteSSStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSSStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteSSStruct& itransport::SiteSSStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSSStruct *_null = 0; return (const ::itransport::SiteSSStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteSSStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteSSStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteSSStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStructSeq_ptr& _obj) {
  _obj = new itransport::SiteSSStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteSSStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteSSStructSeq_AliasHelper(const itransport::SiteSSStructSeq& _val);
    _itransport_SiteSSStructSeq_AliasHelper(itransport::SiteSSStructSeq *_val);
    _itransport_SiteSSStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSSStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSSStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSSStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSSStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSSStructSeq_AliasHelper*)helper;
      return (_itransport_SiteSSStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSSStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteSSStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteSSStructSeq_AliasHelper::_itransport_SiteSSStructSeq_AliasHelper(const itransport::SiteSSStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteSSStructSeq_get()),
    _data(new itransport::SiteSSStructSeq(_val)) {}

_itransport_SiteSSStructSeq_AliasHelper::_itransport_SiteSSStructSeq_AliasHelper(itransport::SiteSSStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteSSStructSeq_get()), _data(_val) {}

_itransport_SiteSSStructSeq_AliasHelper::_itransport_SiteSSStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSSStructSeq_get()),
    _data(new itransport::SiteSSStructSeq()) {}

_itransport_SiteSSStructSeq_AliasHelper::~_itransport_SiteSSStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteSSStructSeq_AliasHelper::_helper_info = "itransport::SiteSSStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSSStructSeq& _val) {
  _a.replace(new _itransport_SiteSSStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSSStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSSStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSSStructSeq_AliasHelper* helper = _itransport_SiteSSStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSSStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteSSStruct& itransport::SiteSSStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteSSStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteSSStruct& itransport::SiteSSStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteSSStructSeq*)_ptr)[_index];
  static const itransport::SiteSSStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSSStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSSStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSSStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSSStructSeq = _tc_SiteSSStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSSStructSeq_get() {
  if(itransport::_tc_SiteSSStructSeq) return itransport::_tc_SiteSSStructSeq;

  static VISBoundContentTypeCode m__tc_SiteSSStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteSSStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteSSStructSeq_elem,
                           _itransport_SiteSSStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteSSStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteSSStructSeq:1.0", "SiteSSStructSeq",
   &m__tc_SiteSSStructSeq_elem);
  return &s__tc_SiteSSStructSeq;
}
class  _itransport_GreenWindowReqStruct_Helper : public VISAnyHelper {
  public:
    _itransport_GreenWindowReqStruct_Helper(const itransport::GreenWindowReqStruct& _val);
    _itransport_GreenWindowReqStruct_Helper(itransport::GreenWindowReqStruct *_val);
    _itransport_GreenWindowReqStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_GreenWindowReqStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_GreenWindowReqStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::GreenWindowReqStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_GreenWindowReqStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_GreenWindowReqStruct_Helper*)helper;
      return (_itransport_GreenWindowReqStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_GreenWindowReqStruct_Helper(tc);
    };

  private:
    itransport::GreenWindowReqStruct* _data;
    static const char* _helper_info;
};

_itransport_GreenWindowReqStruct_Helper::_itransport_GreenWindowReqStruct_Helper(const itransport::GreenWindowReqStruct& _val)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStruct_get()),
    _data(new itransport::GreenWindowReqStruct(_val)) {}

_itransport_GreenWindowReqStruct_Helper::_itransport_GreenWindowReqStruct_Helper(itransport::GreenWindowReqStruct *_val)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStruct_get()), _data(_val) {}

_itransport_GreenWindowReqStruct_Helper::_itransport_GreenWindowReqStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStruct_get()),
    _data(new itransport::GreenWindowReqStruct()) {}

_itransport_GreenWindowReqStruct_Helper::~_itransport_GreenWindowReqStruct_Helper() { delete _data; }

const char* _itransport_GreenWindowReqStruct_Helper::_helper_info = "itransport::GreenWindowReqStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::GreenWindowReqStruct& _val) {
  _a.replace(new _itransport_GreenWindowReqStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::GreenWindowReqStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_GreenWindowReqStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_GreenWindowReqStruct_Helper* helper = _itransport_GreenWindowReqStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::GreenWindowReqStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStruct = _tc_GreenWindowReqStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_GreenWindowReqStruct_get() {
  if(itransport::_tc_GreenWindowReqStruct) return itransport::_tc_GreenWindowReqStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/GreenWindowReqStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_GreenWindowReqStruct(4);
  m__tc_GreenWindowReqStruct.length(4);

  m__tc_GreenWindowReqStruct[0].name = (const char*)"siteId";
  m__tc_GreenWindowReqStruct[0].type = CORBA::_tc_long_get();
  m__tc_GreenWindowReqStruct[1].name = (const char*)"startTime";
  m__tc_GreenWindowReqStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_GreenWindowReqStruct[2].name = (const char*)"duration";
  m__tc_GreenWindowReqStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_GreenWindowReqStruct[3].name = (const char*)"phaseMask";
  m__tc_GreenWindowReqStruct[3].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_GreenWindowReqStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/GreenWindowReqStruct:1.0", "GreenWindowReqStruct",
    &m__tc_GreenWindowReqStruct);

  VISAnyHelperManager::add(&s__tc_GreenWindowReqStruct, _itransport_GreenWindowReqStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_GreenWindowReqStruct = &s__tc_GreenWindowReqStruct;
  return itransport::_tc_GreenWindowReqStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::GreenWindowReqStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::GreenWindowReqStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.startTime;

    _strm << _s.duration;

    _strm << _s.phaseMask;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.startTime;

    _strm >> _s.duration;

    _strm >> _s.phaseMask;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStruct*& _obj) {
  _obj = new itransport::GreenWindowReqStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::GreenWindowReqStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::GreenWindowReqStruct_var& itransport::GreenWindowReqStruct_var::operator=(itransport::GreenWindowReqStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::GreenWindowReqStruct_var& itransport::GreenWindowReqStruct_var::operator=(const itransport::GreenWindowReqStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::GreenWindowReqStruct(*_var._ptr) : 
  (itransport::GreenWindowReqStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::GreenWindowReqStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::GreenWindowReqStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::GreenWindowReqStruct* itransport::GreenWindowReqStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::GreenWindowReqStruct[_nelems];
  }
  return (::itransport::GreenWindowReqStruct *)NULL;
}

void itransport::GreenWindowReqStructSeq::freebuf(::itransport::GreenWindowReqStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::GreenWindowReqStructSeq::GreenWindowReqStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::GreenWindowReqStructSeq::GreenWindowReqStructSeq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::GreenWindowReqStruct *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::GreenWindowReqStructSeq::GreenWindowReqStructSeq(const itransport::GreenWindowReqStructSeq& _seq) {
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

itransport::GreenWindowReqStructSeq::~GreenWindowReqStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::GreenWindowReqStructSeq& itransport::GreenWindowReqStructSeq::operator=(const itransport::GreenWindowReqStructSeq& _seq) {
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

void itransport::GreenWindowReqStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::GreenWindowReqStruct *temp = allocbuf(_newlen);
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

void itransport::GreenWindowReqStructSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  GreenWindowReqStruct *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::GreenWindowReqStruct *itransport::GreenWindowReqStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::GreenWindowReqStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::GreenWindowReqStruct* itransport::GreenWindowReqStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::GreenWindowReqStruct*)(void*)_contents;
}

::itransport::GreenWindowReqStruct& itransport::GreenWindowReqStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::GreenWindowReqStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::GreenWindowReqStruct& itransport::GreenWindowReqStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::GreenWindowReqStruct *_null = 0; return (const ::itransport::GreenWindowReqStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::GreenWindowReqStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::GreenWindowReqStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::GreenWindowReqStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStructSeq_ptr& _obj) {
  _obj = new itransport::GreenWindowReqStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_GreenWindowReqStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_GreenWindowReqStructSeq_AliasHelper(const itransport::GreenWindowReqStructSeq& _val);
    _itransport_GreenWindowReqStructSeq_AliasHelper(itransport::GreenWindowReqStructSeq *_val);
    _itransport_GreenWindowReqStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_GreenWindowReqStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_GreenWindowReqStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::GreenWindowReqStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_GreenWindowReqStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_GreenWindowReqStructSeq_AliasHelper*)helper;
      return (_itransport_GreenWindowReqStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_GreenWindowReqStructSeq_AliasHelper(tc);
    };

  private:
    itransport::GreenWindowReqStructSeq* _data;
    static const char* _helper_info;
};

_itransport_GreenWindowReqStructSeq_AliasHelper::_itransport_GreenWindowReqStructSeq_AliasHelper(const itransport::GreenWindowReqStructSeq& _val)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStructSeq_get()),
    _data(new itransport::GreenWindowReqStructSeq(_val)) {}

_itransport_GreenWindowReqStructSeq_AliasHelper::_itransport_GreenWindowReqStructSeq_AliasHelper(itransport::GreenWindowReqStructSeq *_val)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStructSeq_get()), _data(_val) {}

_itransport_GreenWindowReqStructSeq_AliasHelper::_itransport_GreenWindowReqStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_GreenWindowReqStructSeq_get()),
    _data(new itransport::GreenWindowReqStructSeq()) {}

_itransport_GreenWindowReqStructSeq_AliasHelper::~_itransport_GreenWindowReqStructSeq_AliasHelper() { delete _data; }

const char* _itransport_GreenWindowReqStructSeq_AliasHelper::_helper_info = "itransport::GreenWindowReqStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::GreenWindowReqStructSeq& _val) {
  _a.replace(new _itransport_GreenWindowReqStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::GreenWindowReqStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_GreenWindowReqStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_GreenWindowReqStructSeq_AliasHelper* helper = _itransport_GreenWindowReqStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::GreenWindowReqStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::GreenWindowReqStruct& itransport::GreenWindowReqStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::GreenWindowReqStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::GreenWindowReqStruct& itransport::GreenWindowReqStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::GreenWindowReqStructSeq*)_ptr)[_index];
  static const itransport::GreenWindowReqStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::GreenWindowReqStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::GreenWindowReqStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::GreenWindowReqStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStructSeq = _tc_GreenWindowReqStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_GreenWindowReqStructSeq_get() {
  if(itransport::_tc_GreenWindowReqStructSeq) return itransport::_tc_GreenWindowReqStructSeq;

  static VISBoundContentTypeCode m__tc_GreenWindowReqStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_GreenWindowReqStruct_get());
  VISAnyHelperManager::add(&m__tc_GreenWindowReqStructSeq_elem,
                           _itransport_GreenWindowReqStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_GreenWindowReqStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/GreenWindowReqStructSeq:1.0", "GreenWindowReqStructSeq",
   &m__tc_GreenWindowReqStructSeq_elem);
  return &s__tc_GreenWindowReqStructSeq;
}
class  _itransport_Tech_Alarm_GLIDE_Helper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_GLIDE_Helper(const itransport::Tech_Alarm_GLIDE& _val);
    _itransport_Tech_Alarm_GLIDE_Helper(itransport::Tech_Alarm_GLIDE *_val);
    _itransport_Tech_Alarm_GLIDE_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_GLIDE_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_GLIDE_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_GLIDE); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_GLIDE_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_GLIDE_Helper*)helper;
      return (_itransport_Tech_Alarm_GLIDE_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_GLIDE_Helper(tc);
    };

  private:
    itransport::Tech_Alarm_GLIDE* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_GLIDE_Helper::_itransport_Tech_Alarm_GLIDE_Helper(const itransport::Tech_Alarm_GLIDE& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_get()),
    _data(new itransport::Tech_Alarm_GLIDE(_val)) {}

_itransport_Tech_Alarm_GLIDE_Helper::_itransport_Tech_Alarm_GLIDE_Helper(itransport::Tech_Alarm_GLIDE *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_get()), _data(_val) {}

_itransport_Tech_Alarm_GLIDE_Helper::_itransport_Tech_Alarm_GLIDE_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_get()),
    _data(new itransport::Tech_Alarm_GLIDE()) {}

_itransport_Tech_Alarm_GLIDE_Helper::~_itransport_Tech_Alarm_GLIDE_Helper() { delete _data; }

const char* _itransport_Tech_Alarm_GLIDE_Helper::_helper_info = "itransport::Tech_Alarm_GLIDE";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_GLIDE& _val) {
  _a.replace(new _itransport_Tech_Alarm_GLIDE_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_GLIDE& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_GLIDE_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_GLIDE_Helper* helper = _itransport_Tech_Alarm_GLIDE_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_GLIDE*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE = _tc_Tech_Alarm_GLIDE_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_GLIDE_get() {
  if(itransport::_tc_Tech_Alarm_GLIDE) return itransport::_tc_Tech_Alarm_GLIDE;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Tech_Alarm_GLIDE:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Tech_Alarm_GLIDE(28);
  m__tc_Tech_Alarm_GLIDE.length(28);

  m__tc_Tech_Alarm_GLIDE[0].name = (const char*)"alarm_id";
  m__tc_Tech_Alarm_GLIDE[0].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[1].name = (const char*)"source_id";
  m__tc_Tech_Alarm_GLIDE[1].type = CORBA::_tc_long_get();
  m__tc_Tech_Alarm_GLIDE[2].name = (const char*)"node_id";
  m__tc_Tech_Alarm_GLIDE[2].type = CORBA::_tc_long_get();
  m__tc_Tech_Alarm_GLIDE[3].name = (const char*)"alarm_type";
  m__tc_Tech_Alarm_GLIDE[3].type = CORBA::_tc_long_get();
  m__tc_Tech_Alarm_GLIDE[4].name = (const char*)"frn";
  m__tc_Tech_Alarm_GLIDE[4].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[5].name = (const char*)"zoneId";
  m__tc_Tech_Alarm_GLIDE[5].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_GLIDE[6].name = (const char*)"status";
  m__tc_Tech_Alarm_GLIDE[6].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[7].name = (const char*)"ackDate";
  m__tc_Tech_Alarm_GLIDE[7].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_GLIDE[8].name = (const char*)"detectDate";
  m__tc_Tech_Alarm_GLIDE[8].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_GLIDE[9].name = (const char*)"clearDate";
  m__tc_Tech_Alarm_GLIDE[9].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_GLIDE[10].name = (const char*)"count";
  m__tc_Tech_Alarm_GLIDE[10].type = CORBA::_tc_short_get();
  m__tc_Tech_Alarm_GLIDE[11].name = (const char*)"userId";
  m__tc_Tech_Alarm_GLIDE[11].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[12].name = (const char*)"glid_userid";
  m__tc_Tech_Alarm_GLIDE[12].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_GLIDE[13].name = (const char*)"raw_alarm_id";
  m__tc_Tech_Alarm_GLIDE[13].type = CORBA::_tc_ulong_get();
  m__tc_Tech_Alarm_GLIDE[14].name = (const char*)"remarks";
  m__tc_Tech_Alarm_GLIDE[14].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[15].name = (const char*)"desc";
  m__tc_Tech_Alarm_GLIDE[15].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[16].name = (const char*)"UMH_send_flag";
  m__tc_Tech_Alarm_GLIDE[16].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[17].name = (const char*)"report_time";
  m__tc_Tech_Alarm_GLIDE[17].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_GLIDE[18].name = (const char*)"work_order_priority";
  m__tc_Tech_Alarm_GLIDE[18].type = CORBA::_tc_octet_get();
  m__tc_Tech_Alarm_GLIDE[19].name = (const char*)"reported_failure_class";
  m__tc_Tech_Alarm_GLIDE[19].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[20].name = (const char*)"UMH_remarks";
  m__tc_Tech_Alarm_GLIDE[20].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[21].name = (const char*)"reported_by";
  m__tc_Tech_Alarm_GLIDE[21].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[22].name = (const char*)"caller_name";
  m__tc_Tech_Alarm_GLIDE[22].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[23].name = (const char*)"caller_contact_no";
  m__tc_Tech_Alarm_GLIDE[23].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[24].name = (const char*)"caller_time";
  m__tc_Tech_Alarm_GLIDE[24].type = CORBA::_tc_longlong_get();
  m__tc_Tech_Alarm_GLIDE[25].name = (const char*)"cso_name";
  m__tc_Tech_Alarm_GLIDE[25].type = CORBA::_tc_string_get();
  m__tc_Tech_Alarm_GLIDE[26].name = (const char*)"dup";
  m__tc_Tech_Alarm_GLIDE[26].type = CORBA::_tc_boolean_get();
  m__tc_Tech_Alarm_GLIDE[27].name = (const char*)"caller_Origin";
  m__tc_Tech_Alarm_GLIDE[27].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_Tech_Alarm_GLIDE(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Tech_Alarm_GLIDE:1.0", "Tech_Alarm_GLIDE",
    &m__tc_Tech_Alarm_GLIDE);

  VISAnyHelperManager::add(&s__tc_Tech_Alarm_GLIDE, _itransport_Tech_Alarm_GLIDE_Helper::factory);

  s_init = 0;
  itransport::_tc_Tech_Alarm_GLIDE = &s__tc_Tech_Alarm_GLIDE;
  return itransport::_tc_Tech_Alarm_GLIDE;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_GLIDE::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_GLIDE::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE& _s) {
    _strm << _s.alarm_id;

    _strm << _s.source_id;

    _strm << _s.node_id;

    _strm << _s.alarm_type;

    _strm << _s.frn;

    _strm << _s.zoneId;

    _strm << _s.status;

    _strm << _s.ackDate;

    _strm << _s.detectDate;

    _strm << _s.clearDate;

    _strm << _s.count;

    _strm << _s.userId;

    _strm << _s.glid_userid;

    _strm << _s.raw_alarm_id;

    _strm << _s.remarks;

    _strm << _s.desc;

    _strm << _s.UMH_send_flag;

    _strm << _s.report_time;

    _strm << _s.work_order_priority;

    _strm << _s.reported_failure_class;

    _strm << _s.UMH_remarks;

    _strm << _s.reported_by;

    _strm << _s.caller_name;

    _strm << _s.caller_contact_no;

    _strm << _s.caller_time;

    _strm << _s.cso_name;

    _strm << _s.dup;

    _strm << _s.caller_Origin;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE& _s) {
    _strm >> _s.alarm_id;

    _strm >> _s.source_id;

    _strm >> _s.node_id;

    _strm >> _s.alarm_type;

    _strm >> _s.frn;

    _strm >> _s.zoneId;

    _strm >> _s.status;

    _strm >> _s.ackDate;

    _strm >> _s.detectDate;

    _strm >> _s.clearDate;

    _strm >> _s.count;

    _strm >> _s.userId;

    _strm >> _s.glid_userid;

    _strm >> _s.raw_alarm_id;

    _strm >> _s.remarks;

    _strm >> _s.desc;

    _strm >> _s.UMH_send_flag;

    _strm >> _s.report_time;

    _strm >> _s.work_order_priority;

    _strm >> _s.reported_failure_class;

    _strm >> _s.UMH_remarks;

    _strm >> _s.reported_by;

    _strm >> _s.caller_name;

    _strm >> _s.caller_contact_no;

    _strm >> _s.caller_time;

    _strm >> _s.cso_name;

    _strm >> _s.dup;

    _strm >> _s.caller_Origin;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE*& _obj) {
  _obj = new itransport::Tech_Alarm_GLIDE();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_GLIDE;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Tech_Alarm_GLIDE_var& itransport::Tech_Alarm_GLIDE_var::operator=(itransport::Tech_Alarm_GLIDE* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Tech_Alarm_GLIDE_var& itransport::Tech_Alarm_GLIDE_var::operator=(const itransport::Tech_Alarm_GLIDE_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Tech_Alarm_GLIDE(*_var._ptr) : 
  (itransport::Tech_Alarm_GLIDE*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Tech_Alarm_GLIDE_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Tech_Alarm_GLIDE_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Tech_Alarm_GLIDE* itransport::Tech_Alarm_GLIDE_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Tech_Alarm_GLIDE[_nelems];
  }
  return (::itransport::Tech_Alarm_GLIDE *)NULL;
}

void itransport::Tech_Alarm_GLIDE_Seq::freebuf(::itransport::Tech_Alarm_GLIDE *_data) {
  if (_data)
    delete[] _data;
}

itransport::Tech_Alarm_GLIDE_Seq::Tech_Alarm_GLIDE_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Tech_Alarm_GLIDE_Seq::Tech_Alarm_GLIDE_Seq(::CORBA::ULong _max,
                                                       ::CORBA::ULong _len,
                                                       ::itransport::Tech_Alarm_GLIDE *_data,
                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Tech_Alarm_GLIDE_Seq::Tech_Alarm_GLIDE_Seq(const itransport::Tech_Alarm_GLIDE_Seq& _seq) {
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

itransport::Tech_Alarm_GLIDE_Seq::~Tech_Alarm_GLIDE_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Tech_Alarm_GLIDE_Seq& itransport::Tech_Alarm_GLIDE_Seq::operator=(const itransport::Tech_Alarm_GLIDE_Seq& _seq) {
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

void itransport::Tech_Alarm_GLIDE_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Tech_Alarm_GLIDE *temp = allocbuf(_newlen);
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

void itransport::Tech_Alarm_GLIDE_Seq::replace(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               Tech_Alarm_GLIDE *_data,
                                               ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Tech_Alarm_GLIDE *itransport::Tech_Alarm_GLIDE_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Tech_Alarm_GLIDE*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Tech_Alarm_GLIDE* itransport::Tech_Alarm_GLIDE_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Tech_Alarm_GLIDE*)(void*)_contents;
}

::itransport::Tech_Alarm_GLIDE& itransport::Tech_Alarm_GLIDE_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_GLIDE *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Tech_Alarm_GLIDE& itransport::Tech_Alarm_GLIDE_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Tech_Alarm_GLIDE *_null = 0; return (const ::itransport::Tech_Alarm_GLIDE&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Tech_Alarm_GLIDE*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Tech_Alarm_GLIDE_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Tech_Alarm_GLIDE_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE_Seq_ptr& _obj) {
  _obj = new itransport::Tech_Alarm_GLIDE_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(const itransport::Tech_Alarm_GLIDE_Seq& _val);
    _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(itransport::Tech_Alarm_GLIDE_Seq *_val);
    _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Tech_Alarm_GLIDE_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper*)helper;
      return (_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(tc);
    };

  private:
    itransport::Tech_Alarm_GLIDE_Seq* _data;
    static const char* _helper_info;
};

_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(const itransport::Tech_Alarm_GLIDE_Seq& _val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_Seq_get()),
    _data(new itransport::Tech_Alarm_GLIDE_Seq(_val)) {}

_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(itransport::Tech_Alarm_GLIDE_Seq *_val)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_Seq_get()), _data(_val) {}

_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Tech_Alarm_GLIDE_Seq_get()),
    _data(new itransport::Tech_Alarm_GLIDE_Seq()) {}

_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::~_itransport_Tech_Alarm_GLIDE_Seq_AliasHelper() { delete _data; }

const char* _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::_helper_info = "itransport::Tech_Alarm_GLIDE_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Tech_Alarm_GLIDE_Seq& _val) {
  _a.replace(new _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Tech_Alarm_GLIDE_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Tech_Alarm_GLIDE_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper* helper = _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Tech_Alarm_GLIDE_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Tech_Alarm_GLIDE& itransport::Tech_Alarm_GLIDE_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Tech_Alarm_GLIDE_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Tech_Alarm_GLIDE& itransport::Tech_Alarm_GLIDE_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Tech_Alarm_GLIDE_Seq*)_ptr)[_index];
  static const itransport::Tech_Alarm_GLIDE_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Tech_Alarm_GLIDE_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Tech_Alarm_GLIDE_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Tech_Alarm_GLIDE_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE_Seq = _tc_Tech_Alarm_GLIDE_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Tech_Alarm_GLIDE_Seq_get() {
  if(itransport::_tc_Tech_Alarm_GLIDE_Seq) return itransport::_tc_Tech_Alarm_GLIDE_Seq;

  static VISBoundContentTypeCode m__tc_Tech_Alarm_GLIDE_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Tech_Alarm_GLIDE_get());
  VISAnyHelperManager::add(&m__tc_Tech_Alarm_GLIDE_Seq_elem,
                           _itransport_Tech_Alarm_GLIDE_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Tech_Alarm_GLIDE_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Tech_Alarm_GLIDE_Seq:1.0", "Tech_Alarm_GLIDE_Seq",
   &m__tc_Tech_Alarm_GLIDE_Seq_elem);
  return &s__tc_Tech_Alarm_GLIDE_Seq;
}
class  _itransport_DetectorCountStruct_Helper : public VISAnyHelper {
  public:
    _itransport_DetectorCountStruct_Helper(const itransport::DetectorCountStruct& _val);
    _itransport_DetectorCountStruct_Helper(itransport::DetectorCountStruct *_val);
    _itransport_DetectorCountStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_DetectorCountStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_DetectorCountStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::DetectorCountStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_DetectorCountStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_DetectorCountStruct_Helper*)helper;
      return (_itransport_DetectorCountStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_DetectorCountStruct_Helper(tc);
    };

  private:
    itransport::DetectorCountStruct* _data;
    static const char* _helper_info;
};

_itransport_DetectorCountStruct_Helper::_itransport_DetectorCountStruct_Helper(const itransport::DetectorCountStruct& _val)
  : VISAnyHelper(itransport::_tc_DetectorCountStruct_get()),
    _data(new itransport::DetectorCountStruct(_val)) {}

_itransport_DetectorCountStruct_Helper::_itransport_DetectorCountStruct_Helper(itransport::DetectorCountStruct *_val)
  : VISAnyHelper(itransport::_tc_DetectorCountStruct_get()), _data(_val) {}

_itransport_DetectorCountStruct_Helper::_itransport_DetectorCountStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_DetectorCountStruct_get()),
    _data(new itransport::DetectorCountStruct()) {}

_itransport_DetectorCountStruct_Helper::~_itransport_DetectorCountStruct_Helper() { delete _data; }

const char* _itransport_DetectorCountStruct_Helper::_helper_info = "itransport::DetectorCountStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::DetectorCountStruct& _val) {
  _a.replace(new _itransport_DetectorCountStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::DetectorCountStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_DetectorCountStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_DetectorCountStruct_Helper* helper = _itransport_DetectorCountStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::DetectorCountStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_DetectorCountStruct = _tc_DetectorCountStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_DetectorCountStruct_get() {
  if(itransport::_tc_DetectorCountStruct) return itransport::_tc_DetectorCountStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/DetectorCountStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_DetectorCountStruct(2);
  m__tc_DetectorCountStruct.length(2);

  m__tc_DetectorCountStruct[0].name = (const char*)"detId";
  m__tc_DetectorCountStruct[0].type = CORBA::_tc_octet_get();
  m__tc_DetectorCountStruct[1].name = (const char*)"detCount";
  m__tc_DetectorCountStruct[1].type = CORBA::_tc_short_get();

  static VISNamedContainerTypeCode s__tc_DetectorCountStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/DetectorCountStruct:1.0", "DetectorCountStruct",
    &m__tc_DetectorCountStruct);

  VISAnyHelperManager::add(&s__tc_DetectorCountStruct, _itransport_DetectorCountStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_DetectorCountStruct = &s__tc_DetectorCountStruct;
  return itransport::_tc_DetectorCountStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::DetectorCountStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::DetectorCountStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountStruct& _s) {
    _strm << _s.detId;

    _strm << _s.detCount;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountStruct& _s) {
    _strm >> _s.detId;

    _strm >> _s.detCount;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountStruct*& _obj) {
  _obj = new itransport::DetectorCountStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::DetectorCountStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::DetectorCountStruct_var& itransport::DetectorCountStruct_var::operator=(itransport::DetectorCountStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::DetectorCountStruct_var& itransport::DetectorCountStruct_var::operator=(const itransport::DetectorCountStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::DetectorCountStruct(*_var._ptr) : 
  (itransport::DetectorCountStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::DetectorCountSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::DetectorCountSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::DetectorCountStruct* itransport::DetectorCountSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::DetectorCountStruct[_nelems];
  }
  return (::itransport::DetectorCountStruct *)NULL;
}

void itransport::DetectorCountSeq::freebuf(::itransport::DetectorCountStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::DetectorCountSeq::DetectorCountSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::DetectorCountSeq::DetectorCountSeq(::CORBA::ULong _max,
                                               ::CORBA::ULong _len,
                                               ::itransport::DetectorCountStruct *_data,
                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::DetectorCountSeq::DetectorCountSeq(const itransport::DetectorCountSeq& _seq) {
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

itransport::DetectorCountSeq::~DetectorCountSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::DetectorCountSeq& itransport::DetectorCountSeq::operator=(const itransport::DetectorCountSeq& _seq) {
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

void itransport::DetectorCountSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::DetectorCountStruct *temp = allocbuf(_newlen);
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

void itransport::DetectorCountSeq::replace(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           DetectorCountStruct *_data,
                                           ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::DetectorCountStruct *itransport::DetectorCountSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::DetectorCountStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::DetectorCountStruct* itransport::DetectorCountSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::DetectorCountStruct*)(void*)_contents;
}

::itransport::DetectorCountStruct& itransport::DetectorCountSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::DetectorCountStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::DetectorCountStruct& itransport::DetectorCountSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::DetectorCountStruct *_null = 0; return (const ::itransport::DetectorCountStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::DetectorCountStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::DetectorCountSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::DetectorCountSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountSeq_ptr& _obj) {
  _obj = new itransport::DetectorCountSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_DetectorCountSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_DetectorCountSeq_AliasHelper(const itransport::DetectorCountSeq& _val);
    _itransport_DetectorCountSeq_AliasHelper(itransport::DetectorCountSeq *_val);
    _itransport_DetectorCountSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_DetectorCountSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_DetectorCountSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::DetectorCountSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_DetectorCountSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_DetectorCountSeq_AliasHelper*)helper;
      return (_itransport_DetectorCountSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_DetectorCountSeq_AliasHelper(tc);
    };

  private:
    itransport::DetectorCountSeq* _data;
    static const char* _helper_info;
};

_itransport_DetectorCountSeq_AliasHelper::_itransport_DetectorCountSeq_AliasHelper(const itransport::DetectorCountSeq& _val)
  : VISAnyHelper(itransport::_tc_DetectorCountSeq_get()),
    _data(new itransport::DetectorCountSeq(_val)) {}

_itransport_DetectorCountSeq_AliasHelper::_itransport_DetectorCountSeq_AliasHelper(itransport::DetectorCountSeq *_val)
  : VISAnyHelper(itransport::_tc_DetectorCountSeq_get()), _data(_val) {}

_itransport_DetectorCountSeq_AliasHelper::_itransport_DetectorCountSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_DetectorCountSeq_get()),
    _data(new itransport::DetectorCountSeq()) {}

_itransport_DetectorCountSeq_AliasHelper::~_itransport_DetectorCountSeq_AliasHelper() { delete _data; }

const char* _itransport_DetectorCountSeq_AliasHelper::_helper_info = "itransport::DetectorCountSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::DetectorCountSeq& _val) {
  _a.replace(new _itransport_DetectorCountSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::DetectorCountSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_DetectorCountSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_DetectorCountSeq_AliasHelper* helper = _itransport_DetectorCountSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::DetectorCountSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::DetectorCountStruct& itransport::DetectorCountSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::DetectorCountSeq _tmp;
  return _tmp[_index];
}

const ::itransport::DetectorCountStruct& itransport::DetectorCountSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::DetectorCountSeq*)_ptr)[_index];
  static const itransport::DetectorCountSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::DetectorCountSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::DetectorCountSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::DetectorCountSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_DetectorCountSeq = _tc_DetectorCountSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_DetectorCountSeq_get() {
  if(itransport::_tc_DetectorCountSeq) return itransport::_tc_DetectorCountSeq;

  static VISBoundContentTypeCode m__tc_DetectorCountSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_DetectorCountStruct_get());
  VISAnyHelperManager::add(&m__tc_DetectorCountSeq_elem,
                           _itransport_DetectorCountSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_DetectorCountSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/DetectorCountSeq:1.0", "DetectorCountSeq",
   &m__tc_DetectorCountSeq_elem);
  return &s__tc_DetectorCountSeq;
}
class  _itransport_SiteDetectorCountStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteDetectorCountStruct_Helper(const itransport::SiteDetectorCountStruct& _val);
    _itransport_SiteDetectorCountStruct_Helper(itransport::SiteDetectorCountStruct *_val);
    _itransport_SiteDetectorCountStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteDetectorCountStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteDetectorCountStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteDetectorCountStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteDetectorCountStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteDetectorCountStruct_Helper*)helper;
      return (_itransport_SiteDetectorCountStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteDetectorCountStruct_Helper(tc);
    };

  private:
    itransport::SiteDetectorCountStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteDetectorCountStruct_Helper::_itransport_SiteDetectorCountStruct_Helper(const itransport::SiteDetectorCountStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteDetectorCountStruct_get()),
    _data(new itransport::SiteDetectorCountStruct(_val)) {}

_itransport_SiteDetectorCountStruct_Helper::_itransport_SiteDetectorCountStruct_Helper(itransport::SiteDetectorCountStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteDetectorCountStruct_get()), _data(_val) {}

_itransport_SiteDetectorCountStruct_Helper::_itransport_SiteDetectorCountStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteDetectorCountStruct_get()),
    _data(new itransport::SiteDetectorCountStruct()) {}

_itransport_SiteDetectorCountStruct_Helper::~_itransport_SiteDetectorCountStruct_Helper() { delete _data; }

const char* _itransport_SiteDetectorCountStruct_Helper::_helper_info = "itransport::SiteDetectorCountStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteDetectorCountStruct& _val) {
  _a.replace(new _itransport_SiteDetectorCountStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteDetectorCountStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteDetectorCountStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteDetectorCountStruct_Helper* helper = _itransport_SiteDetectorCountStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteDetectorCountStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteDetectorCountStruct = _tc_SiteDetectorCountStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteDetectorCountStruct_get() {
  if(itransport::_tc_SiteDetectorCountStruct) return itransport::_tc_SiteDetectorCountStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteDetectorCountStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteDetectorCountStruct(2);
  m__tc_SiteDetectorCountStruct.length(2);

  m__tc_SiteDetectorCountStruct[0].name = (const char*)"siteId";
  m__tc_SiteDetectorCountStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteDetectorCountStruct[1].name = (const char*)"detCounts";
  m__tc_SiteDetectorCountStruct[1].type = ::itransport::_tc_DetectorCountSeq_get();

  static VISNamedContainerTypeCode s__tc_SiteDetectorCountStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteDetectorCountStruct:1.0", "SiteDetectorCountStruct",
    &m__tc_SiteDetectorCountStruct);

  VISAnyHelperManager::add(&s__tc_SiteDetectorCountStruct, _itransport_SiteDetectorCountStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteDetectorCountStruct = &s__tc_SiteDetectorCountStruct;
  return itransport::_tc_SiteDetectorCountStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteDetectorCountStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteDetectorCountStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteDetectorCountStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.detCounts;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteDetectorCountStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.detCounts;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteDetectorCountStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteDetectorCountStruct*& _obj) {
  _obj = new itransport::SiteDetectorCountStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteDetectorCountStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteDetectorCountStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteDetectorCountStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteDetectorCountStruct_var& itransport::SiteDetectorCountStruct_var::operator=(itransport::SiteDetectorCountStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteDetectorCountStruct_var& itransport::SiteDetectorCountStruct_var::operator=(const itransport::SiteDetectorCountStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteDetectorCountStruct(*_var._ptr) : 
  (itransport::SiteDetectorCountStruct*)NULL;
  return *this;
}
class  _itransport_SiteVolStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteVolStruct_Helper(const itransport::SiteVolStruct& _val);
    _itransport_SiteVolStruct_Helper(itransport::SiteVolStruct *_val);
    _itransport_SiteVolStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteVolStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteVolStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteVolStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteVolStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteVolStruct_Helper*)helper;
      return (_itransport_SiteVolStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteVolStruct_Helper(tc);
    };

  private:
    itransport::SiteVolStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteVolStruct_Helper::_itransport_SiteVolStruct_Helper(const itransport::SiteVolStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteVolStruct_get()),
    _data(new itransport::SiteVolStruct(_val)) {}

_itransport_SiteVolStruct_Helper::_itransport_SiteVolStruct_Helper(itransport::SiteVolStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteVolStruct_get()), _data(_val) {}

_itransport_SiteVolStruct_Helper::_itransport_SiteVolStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteVolStruct_get()),
    _data(new itransport::SiteVolStruct()) {}

_itransport_SiteVolStruct_Helper::~_itransport_SiteVolStruct_Helper() { delete _data; }

const char* _itransport_SiteVolStruct_Helper::_helper_info = "itransport::SiteVolStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteVolStruct& _val) {
  _a.replace(new _itransport_SiteVolStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteVolStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteVolStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteVolStruct_Helper* helper = _itransport_SiteVolStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteVolStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteVolStruct = _tc_SiteVolStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteVolStruct_get() {
  if(itransport::_tc_SiteVolStruct) return itransport::_tc_SiteVolStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteVolStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteVolStruct(2);
  m__tc_SiteVolStruct.length(2);

  m__tc_SiteVolStruct[0].name = (const char*)"linkId";
  m__tc_SiteVolStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteVolStruct[1].name = (const char*)"linkVol";
  m__tc_SiteVolStruct[1].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_SiteVolStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteVolStruct:1.0", "SiteVolStruct",
    &m__tc_SiteVolStruct);

  VISAnyHelperManager::add(&s__tc_SiteVolStruct, _itransport_SiteVolStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteVolStruct = &s__tc_SiteVolStruct;
  return itransport::_tc_SiteVolStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteVolStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteVolStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolStruct& _s) {
    _strm << _s.linkId;

    _strm << _s.linkVol;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolStruct& _s) {
    _strm >> _s.linkId;

    _strm >> _s.linkVol;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolStruct*& _obj) {
  _obj = new itransport::SiteVolStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteVolStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteVolStruct_var& itransport::SiteVolStruct_var::operator=(itransport::SiteVolStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteVolStruct_var& itransport::SiteVolStruct_var::operator=(const itransport::SiteVolStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteVolStruct(*_var._ptr) : 
  (itransport::SiteVolStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteVolSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteVolSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteVolStruct* itransport::SiteVolSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteVolStruct[_nelems];
  }
  return (::itransport::SiteVolStruct *)NULL;
}

void itransport::SiteVolSeq::freebuf(::itransport::SiteVolStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteVolSeq::SiteVolSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteVolSeq::SiteVolSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::itransport::SiteVolStruct *_data,
                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteVolSeq::SiteVolSeq(const itransport::SiteVolSeq& _seq) {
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

itransport::SiteVolSeq::~SiteVolSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteVolSeq& itransport::SiteVolSeq::operator=(const itransport::SiteVolSeq& _seq) {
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

void itransport::SiteVolSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteVolStruct *temp = allocbuf(_newlen);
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

void itransport::SiteVolSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     SiteVolStruct *_data,
                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteVolStruct *itransport::SiteVolSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteVolStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteVolStruct* itransport::SiteVolSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteVolStruct*)(void*)_contents;
}

::itransport::SiteVolStruct& itransport::SiteVolSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteVolStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteVolStruct& itransport::SiteVolSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteVolStruct *_null = 0; return (const ::itransport::SiteVolStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteVolStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteVolSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteVolSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolSeq_ptr& _obj) {
  _obj = new itransport::SiteVolSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteVolSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteVolSeq_AliasHelper(const itransport::SiteVolSeq& _val);
    _itransport_SiteVolSeq_AliasHelper(itransport::SiteVolSeq *_val);
    _itransport_SiteVolSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteVolSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteVolSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteVolSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteVolSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteVolSeq_AliasHelper*)helper;
      return (_itransport_SiteVolSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteVolSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteVolSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteVolSeq_AliasHelper::_itransport_SiteVolSeq_AliasHelper(const itransport::SiteVolSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteVolSeq_get()),
    _data(new itransport::SiteVolSeq(_val)) {}

_itransport_SiteVolSeq_AliasHelper::_itransport_SiteVolSeq_AliasHelper(itransport::SiteVolSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteVolSeq_get()), _data(_val) {}

_itransport_SiteVolSeq_AliasHelper::_itransport_SiteVolSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteVolSeq_get()),
    _data(new itransport::SiteVolSeq()) {}

_itransport_SiteVolSeq_AliasHelper::~_itransport_SiteVolSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteVolSeq_AliasHelper::_helper_info = "itransport::SiteVolSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteVolSeq& _val) {
  _a.replace(new _itransport_SiteVolSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteVolSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteVolSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteVolSeq_AliasHelper* helper = _itransport_SiteVolSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteVolSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteVolStruct& itransport::SiteVolSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteVolSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteVolStruct& itransport::SiteVolSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteVolSeq*)_ptr)[_index];
  static const itransport::SiteVolSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteVolSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteVolSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteVolSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteVolSeq = _tc_SiteVolSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteVolSeq_get() {
  if(itransport::_tc_SiteVolSeq) return itransport::_tc_SiteVolSeq;

  static VISBoundContentTypeCode m__tc_SiteVolSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteVolStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteVolSeq_elem,
                           _itransport_SiteVolSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteVolSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/SiteVolSeq:1.0",
   "SiteVolSeq", &m__tc_SiteVolSeq_elem);
  return &s__tc_SiteVolSeq;
}
class  _itransport_LinkSAVStruct_Helper : public VISAnyHelper {
  public:
    _itransport_LinkSAVStruct_Helper(const itransport::LinkSAVStruct& _val);
    _itransport_LinkSAVStruct_Helper(itransport::LinkSAVStruct *_val);
    _itransport_LinkSAVStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LinkSAVStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_LinkSAVStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LinkSAVStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LinkSAVStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LinkSAVStruct_Helper*)helper;
      return (_itransport_LinkSAVStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LinkSAVStruct_Helper(tc);
    };

  private:
    itransport::LinkSAVStruct* _data;
    static const char* _helper_info;
};

_itransport_LinkSAVStruct_Helper::_itransport_LinkSAVStruct_Helper(const itransport::LinkSAVStruct& _val)
  : VISAnyHelper(itransport::_tc_LinkSAVStruct_get()),
    _data(new itransport::LinkSAVStruct(_val)) {}

_itransport_LinkSAVStruct_Helper::_itransport_LinkSAVStruct_Helper(itransport::LinkSAVStruct *_val)
  : VISAnyHelper(itransport::_tc_LinkSAVStruct_get()), _data(_val) {}

_itransport_LinkSAVStruct_Helper::_itransport_LinkSAVStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LinkSAVStruct_get()),
    _data(new itransport::LinkSAVStruct()) {}

_itransport_LinkSAVStruct_Helper::~_itransport_LinkSAVStruct_Helper() { delete _data; }

const char* _itransport_LinkSAVStruct_Helper::_helper_info = "itransport::LinkSAVStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LinkSAVStruct& _val) {
  _a.replace(new _itransport_LinkSAVStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LinkSAVStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LinkSAVStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_LinkSAVStruct_Helper* helper = _itransport_LinkSAVStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LinkSAVStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LinkSAVStruct = _tc_LinkSAVStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LinkSAVStruct_get() {
  if(itransport::_tc_LinkSAVStruct) return itransport::_tc_LinkSAVStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/LinkSAVStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_LinkSAVStruct(3);
  m__tc_LinkSAVStruct.length(3);

  m__tc_LinkSAVStruct[0].name = (const char*)"linkId";
  m__tc_LinkSAVStruct[0].type = CORBA::_tc_long_get();
  m__tc_LinkSAVStruct[1].name = (const char*)"saNo";
  m__tc_LinkSAVStruct[1].type = CORBA::_tc_octet_get();
  m__tc_LinkSAVStruct[2].name = (const char*)"saLevelV";
  m__tc_LinkSAVStruct[2].type = CORBA::_tc_long_get();

  static VISNamedContainerTypeCode s__tc_LinkSAVStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/LinkSAVStruct:1.0", "LinkSAVStruct",
    &m__tc_LinkSAVStruct);

  VISAnyHelperManager::add(&s__tc_LinkSAVStruct, _itransport_LinkSAVStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_LinkSAVStruct = &s__tc_LinkSAVStruct;
  return itransport::_tc_LinkSAVStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::LinkSAVStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LinkSAVStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVStruct& _s) {
    _strm << _s.linkId;

    _strm << _s.saNo;

    _strm << _s.saLevelV;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVStruct& _s) {
    _strm >> _s.linkId;

    _strm >> _s.saNo;

    _strm >> _s.saLevelV;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVStruct*& _obj) {
  _obj = new itransport::LinkSAVStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LinkSAVStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::LinkSAVStruct_var& itransport::LinkSAVStruct_var::operator=(itransport::LinkSAVStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::LinkSAVStruct_var& itransport::LinkSAVStruct_var::operator=(const itransport::LinkSAVStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::LinkSAVStruct(*_var._ptr) : 
  (itransport::LinkSAVStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::LinkSAVSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LinkSAVSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::LinkSAVStruct* itransport::LinkSAVSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::LinkSAVStruct[_nelems];
  }
  return (::itransport::LinkSAVStruct *)NULL;
}

void itransport::LinkSAVSeq::freebuf(::itransport::LinkSAVStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::LinkSAVSeq::LinkSAVSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::LinkSAVSeq::LinkSAVSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   ::itransport::LinkSAVStruct *_data,
                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::LinkSAVSeq::LinkSAVSeq(const itransport::LinkSAVSeq& _seq) {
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

itransport::LinkSAVSeq::~LinkSAVSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::LinkSAVSeq& itransport::LinkSAVSeq::operator=(const itransport::LinkSAVSeq& _seq) {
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

void itransport::LinkSAVSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::LinkSAVStruct *temp = allocbuf(_newlen);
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

void itransport::LinkSAVSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     LinkSAVStruct *_data,
                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::LinkSAVStruct *itransport::LinkSAVSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::LinkSAVStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::LinkSAVStruct* itransport::LinkSAVSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::LinkSAVStruct*)(void*)_contents;
}

::itransport::LinkSAVStruct& itransport::LinkSAVSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::LinkSAVStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::LinkSAVStruct& itransport::LinkSAVSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::LinkSAVStruct *_null = 0; return (const ::itransport::LinkSAVStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::LinkSAVStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::LinkSAVSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::LinkSAVSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVSeq_ptr& _obj) {
  _obj = new itransport::LinkSAVSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_LinkSAVSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_LinkSAVSeq_AliasHelper(const itransport::LinkSAVSeq& _val);
    _itransport_LinkSAVSeq_AliasHelper(itransport::LinkSAVSeq *_val);
    _itransport_LinkSAVSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LinkSAVSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_LinkSAVSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LinkSAVSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LinkSAVSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LinkSAVSeq_AliasHelper*)helper;
      return (_itransport_LinkSAVSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LinkSAVSeq_AliasHelper(tc);
    };

  private:
    itransport::LinkSAVSeq* _data;
    static const char* _helper_info;
};

_itransport_LinkSAVSeq_AliasHelper::_itransport_LinkSAVSeq_AliasHelper(const itransport::LinkSAVSeq& _val)
  : VISAnyHelper(itransport::_tc_LinkSAVSeq_get()),
    _data(new itransport::LinkSAVSeq(_val)) {}

_itransport_LinkSAVSeq_AliasHelper::_itransport_LinkSAVSeq_AliasHelper(itransport::LinkSAVSeq *_val)
  : VISAnyHelper(itransport::_tc_LinkSAVSeq_get()), _data(_val) {}

_itransport_LinkSAVSeq_AliasHelper::_itransport_LinkSAVSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LinkSAVSeq_get()),
    _data(new itransport::LinkSAVSeq()) {}

_itransport_LinkSAVSeq_AliasHelper::~_itransport_LinkSAVSeq_AliasHelper() { delete _data; }

const char* _itransport_LinkSAVSeq_AliasHelper::_helper_info = "itransport::LinkSAVSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LinkSAVSeq& _val) {
  _a.replace(new _itransport_LinkSAVSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LinkSAVSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LinkSAVSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_LinkSAVSeq_AliasHelper* helper = _itransport_LinkSAVSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LinkSAVSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::LinkSAVStruct& itransport::LinkSAVSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::LinkSAVSeq _tmp;
  return _tmp[_index];
}

const ::itransport::LinkSAVStruct& itransport::LinkSAVSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::LinkSAVSeq*)_ptr)[_index];
  static const itransport::LinkSAVSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkSAVSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkSAVSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LinkSAVSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LinkSAVSeq = _tc_LinkSAVSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LinkSAVSeq_get() {
  if(itransport::_tc_LinkSAVSeq) return itransport::_tc_LinkSAVSeq;

  static VISBoundContentTypeCode m__tc_LinkSAVSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_LinkSAVStruct_get());
  VISAnyHelperManager::add(&m__tc_LinkSAVSeq_elem,
                           _itransport_LinkSAVSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_LinkSAVSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/LinkSAVSeq:1.0",
   "LinkSAVSeq", &m__tc_LinkSAVSeq_elem);
  return &s__tc_LinkSAVSeq;
}
class  _itransport_SADSStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SADSStruct_Helper(const itransport::SADSStruct& _val);
    _itransport_SADSStruct_Helper(itransport::SADSStruct *_val);
    _itransport_SADSStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SADSStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SADSStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SADSStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SADSStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SADSStruct_Helper*)helper;
      return (_itransport_SADSStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SADSStruct_Helper(tc);
    };

  private:
    itransport::SADSStruct* _data;
    static const char* _helper_info;
};

_itransport_SADSStruct_Helper::_itransport_SADSStruct_Helper(const itransport::SADSStruct& _val)
  : VISAnyHelper(itransport::_tc_SADSStruct_get()),
    _data(new itransport::SADSStruct(_val)) {}

_itransport_SADSStruct_Helper::_itransport_SADSStruct_Helper(itransport::SADSStruct *_val)
  : VISAnyHelper(itransport::_tc_SADSStruct_get()), _data(_val) {}

_itransport_SADSStruct_Helper::_itransport_SADSStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SADSStruct_get()),
    _data(new itransport::SADSStruct()) {}

_itransport_SADSStruct_Helper::~_itransport_SADSStruct_Helper() { delete _data; }

const char* _itransport_SADSStruct_Helper::_helper_info = "itransport::SADSStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SADSStruct& _val) {
  _a.replace(new _itransport_SADSStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SADSStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SADSStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SADSStruct_Helper* helper = _itransport_SADSStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SADSStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SADSStruct = _tc_SADSStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SADSStruct_get() {
  if(itransport::_tc_SADSStruct) return itransport::_tc_SADSStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SADSStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SADSStruct(2);
  m__tc_SADSStruct.length(2);

  m__tc_SADSStruct[0].name = (const char*)"saNo";
  m__tc_SADSStruct[0].type = CORBA::_tc_octet_get();
  m__tc_SADSStruct[1].name = (const char*)"saDs";
  m__tc_SADSStruct[1].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SADSStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SADSStruct:1.0", "SADSStruct",
    &m__tc_SADSStruct);

  VISAnyHelperManager::add(&s__tc_SADSStruct, _itransport_SADSStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SADSStruct = &s__tc_SADSStruct;
  return itransport::_tc_SADSStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SADSStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SADSStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSStruct& _s) {
    _strm << _s.saNo;

    _strm << _s.saDs;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSStruct& _s) {
    _strm >> _s.saNo;

    _strm >> _s.saDs;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSStruct*& _obj) {
  _obj = new itransport::SADSStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SADSStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SADSStruct_var& itransport::SADSStruct_var::operator=(itransport::SADSStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SADSStruct_var& itransport::SADSStruct_var::operator=(const itransport::SADSStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SADSStruct(*_var._ptr) : 
  (itransport::SADSStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SADSSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SADSSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SADSStruct* itransport::SADSSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SADSStruct[_nelems];
  }
  return (::itransport::SADSStruct *)NULL;
}

void itransport::SADSSeq::freebuf(::itransport::SADSStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SADSSeq::SADSSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SADSSeq::SADSSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                             ::itransport::SADSStruct *_data,
                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SADSSeq::SADSSeq(const itransport::SADSSeq& _seq) {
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

itransport::SADSSeq::~SADSSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SADSSeq& itransport::SADSSeq::operator=(const itransport::SADSSeq& _seq) {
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

void itransport::SADSSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SADSStruct *temp = allocbuf(_newlen);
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

void itransport::SADSSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                  SADSStruct *_data, ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SADSStruct *itransport::SADSSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SADSStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SADSStruct* itransport::SADSSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SADSStruct*)(void*)_contents;
}

::itransport::SADSStruct& itransport::SADSSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SADSStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SADSStruct& itransport::SADSSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SADSStruct *_null = 0; return (const ::itransport::SADSStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SADSStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SADSSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SADSSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSSeq_ptr& _obj) {
  _obj = new itransport::SADSSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SADSSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SADSSeq_AliasHelper(const itransport::SADSSeq& _val);
    _itransport_SADSSeq_AliasHelper(itransport::SADSSeq *_val);
    _itransport_SADSSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SADSSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SADSSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SADSSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SADSSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SADSSeq_AliasHelper*)helper;
      return (_itransport_SADSSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SADSSeq_AliasHelper(tc);
    };

  private:
    itransport::SADSSeq* _data;
    static const char* _helper_info;
};

_itransport_SADSSeq_AliasHelper::_itransport_SADSSeq_AliasHelper(const itransport::SADSSeq& _val)
  : VISAnyHelper(itransport::_tc_SADSSeq_get()),
    _data(new itransport::SADSSeq(_val)) {}

_itransport_SADSSeq_AliasHelper::_itransport_SADSSeq_AliasHelper(itransport::SADSSeq *_val)
  : VISAnyHelper(itransport::_tc_SADSSeq_get()), _data(_val) {}

_itransport_SADSSeq_AliasHelper::_itransport_SADSSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SADSSeq_get()),
    _data(new itransport::SADSSeq()) {}

_itransport_SADSSeq_AliasHelper::~_itransport_SADSSeq_AliasHelper() { delete _data; }

const char* _itransport_SADSSeq_AliasHelper::_helper_info = "itransport::SADSSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SADSSeq& _val) {
  _a.replace(new _itransport_SADSSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SADSSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SADSSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SADSSeq_AliasHelper* helper = _itransport_SADSSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SADSSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SADSStruct& itransport::SADSSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SADSSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SADSStruct& itransport::SADSSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SADSSeq*)_ptr)[_index];
  static const itransport::SADSSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SADSSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SADSSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SADSSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SADSSeq = _tc_SADSSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SADSSeq_get() {
  if(itransport::_tc_SADSSeq) return itransport::_tc_SADSSeq;

  static VISBoundContentTypeCode m__tc_SADSSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SADSStruct_get());
  VISAnyHelperManager::add(&m__tc_SADSSeq_elem,
                           _itransport_SADSSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SADSSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/SADSSeq:1.0",
   "SADSSeq", &m__tc_SADSSeq_elem);
  return &s__tc_SADSSeq;
}
class  _itransport_SSSMDStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SSSMDStruct_Helper(const itransport::SSSMDStruct& _val);
    _itransport_SSSMDStruct_Helper(itransport::SSSMDStruct *_val);
    _itransport_SSSMDStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SSSMDStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SSSMDStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SSSMDStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SSSMDStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SSSMDStruct_Helper*)helper;
      return (_itransport_SSSMDStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SSSMDStruct_Helper(tc);
    };

  private:
    itransport::SSSMDStruct* _data;
    static const char* _helper_info;
};

_itransport_SSSMDStruct_Helper::_itransport_SSSMDStruct_Helper(const itransport::SSSMDStruct& _val)
  : VISAnyHelper(itransport::_tc_SSSMDStruct_get()),
    _data(new itransport::SSSMDStruct(_val)) {}

_itransport_SSSMDStruct_Helper::_itransport_SSSMDStruct_Helper(itransport::SSSMDStruct *_val)
  : VISAnyHelper(itransport::_tc_SSSMDStruct_get()), _data(_val) {}

_itransport_SSSMDStruct_Helper::_itransport_SSSMDStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SSSMDStruct_get()),
    _data(new itransport::SSSMDStruct()) {}

_itransport_SSSMDStruct_Helper::~_itransport_SSSMDStruct_Helper() { delete _data; }

const char* _itransport_SSSMDStruct_Helper::_helper_info = "itransport::SSSMDStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SSSMDStruct& _val) {
  _a.replace(new _itransport_SSSMDStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SSSMDStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SSSMDStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SSSMDStruct_Helper* helper = _itransport_SSSMDStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SSSMDStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SSSMDStruct = _tc_SSSMDStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SSSMDStruct_get() {
  if(itransport::_tc_SSSMDStruct) return itransport::_tc_SSSMDStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SSSMDStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SSSMDStruct(6);
  m__tc_SSSMDStruct.length(6);

  m__tc_SSSMDStruct[0].name = (const char*)"ssNo";
  m__tc_SSSMDStruct[0].type = CORBA::_tc_octet_get();
  m__tc_SSSMDStruct[1].name = (const char*)"spNo";
  m__tc_SSSMDStruct[1].type = CORBA::_tc_octet_get();
  m__tc_SSSMDStruct[2].name = (const char*)"lpNo";
  m__tc_SSSMDStruct[2].type = CORBA::_tc_octet_get();
  m__tc_SSSMDStruct[3].name = (const char*)"cycleTime";
  m__tc_SSSMDStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SSSMDStruct[4].name = (const char*)"sadsInfo";
  m__tc_SSSMDStruct[4].type = ::itransport::_tc_SADSSeq_get();
  m__tc_SSSMDStruct[5].name = (const char*)"linksaInfo";
  m__tc_SSSMDStruct[5].type = ::itransport::_tc_LinkSAVSeq_get();

  static VISNamedContainerTypeCode s__tc_SSSMDStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SSSMDStruct:1.0", "SSSMDStruct",
    &m__tc_SSSMDStruct);

  VISAnyHelperManager::add(&s__tc_SSSMDStruct, _itransport_SSSMDStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SSSMDStruct = &s__tc_SSSMDStruct;
  return itransport::_tc_SSSMDStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SSSMDStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SSSMDStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDStruct& _s) {
    _strm << _s.ssNo;

    _strm << _s.spNo;

    _strm << _s.lpNo;

    _strm << _s.cycleTime;

    _strm << _s.sadsInfo;

    _strm << _s.linksaInfo;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDStruct& _s) {
    _strm >> _s.ssNo;

    _strm >> _s.spNo;

    _strm >> _s.lpNo;

    _strm >> _s.cycleTime;

    _strm >> _s.sadsInfo;

    _strm >> _s.linksaInfo;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDStruct*& _obj) {
  _obj = new itransport::SSSMDStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SSSMDStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SSSMDStruct_var& itransport::SSSMDStruct_var::operator=(itransport::SSSMDStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SSSMDStruct_var& itransport::SSSMDStruct_var::operator=(const itransport::SSSMDStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SSSMDStruct(*_var._ptr) : 
  (itransport::SSSMDStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SSSMDSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SSSMDSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SSSMDStruct* itransport::SSSMDSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SSSMDStruct[_nelems];
  }
  return (::itransport::SSSMDStruct *)NULL;
}

void itransport::SSSMDSeq::freebuf(::itransport::SSSMDStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SSSMDSeq::SSSMDSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SSSMDSeq::SSSMDSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                               ::itransport::SSSMDStruct *_data,
                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SSSMDSeq::SSSMDSeq(const itransport::SSSMDSeq& _seq) {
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

itransport::SSSMDSeq::~SSSMDSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SSSMDSeq& itransport::SSSMDSeq::operator=(const itransport::SSSMDSeq& _seq) {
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

void itransport::SSSMDSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SSSMDStruct *temp = allocbuf(_newlen);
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

void itransport::SSSMDSeq::replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                                   SSSMDStruct *_data,
                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SSSMDStruct *itransport::SSSMDSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SSSMDStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SSSMDStruct* itransport::SSSMDSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SSSMDStruct*)(void*)_contents;
}

::itransport::SSSMDStruct& itransport::SSSMDSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SSSMDStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SSSMDStruct& itransport::SSSMDSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SSSMDStruct *_null = 0; return (const ::itransport::SSSMDStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SSSMDStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SSSMDSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SSSMDSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDSeq_ptr& _obj) {
  _obj = new itransport::SSSMDSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SSSMDSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SSSMDSeq_AliasHelper(const itransport::SSSMDSeq& _val);
    _itransport_SSSMDSeq_AliasHelper(itransport::SSSMDSeq *_val);
    _itransport_SSSMDSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SSSMDSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SSSMDSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SSSMDSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SSSMDSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SSSMDSeq_AliasHelper*)helper;
      return (_itransport_SSSMDSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SSSMDSeq_AliasHelper(tc);
    };

  private:
    itransport::SSSMDSeq* _data;
    static const char* _helper_info;
};

_itransport_SSSMDSeq_AliasHelper::_itransport_SSSMDSeq_AliasHelper(const itransport::SSSMDSeq& _val)
  : VISAnyHelper(itransport::_tc_SSSMDSeq_get()),
    _data(new itransport::SSSMDSeq(_val)) {}

_itransport_SSSMDSeq_AliasHelper::_itransport_SSSMDSeq_AliasHelper(itransport::SSSMDSeq *_val)
  : VISAnyHelper(itransport::_tc_SSSMDSeq_get()), _data(_val) {}

_itransport_SSSMDSeq_AliasHelper::_itransport_SSSMDSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SSSMDSeq_get()),
    _data(new itransport::SSSMDSeq()) {}

_itransport_SSSMDSeq_AliasHelper::~_itransport_SSSMDSeq_AliasHelper() { delete _data; }

const char* _itransport_SSSMDSeq_AliasHelper::_helper_info = "itransport::SSSMDSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SSSMDSeq& _val) {
  _a.replace(new _itransport_SSSMDSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SSSMDSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SSSMDSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SSSMDSeq_AliasHelper* helper = _itransport_SSSMDSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SSSMDSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SSSMDStruct& itransport::SSSMDSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SSSMDSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SSSMDStruct& itransport::SSSMDSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SSSMDSeq*)_ptr)[_index];
  static const itransport::SSSMDSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSSMDSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSSMDSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SSSMDSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SSSMDSeq = _tc_SSSMDSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SSSMDSeq_get() {
  if(itransport::_tc_SSSMDSeq) return itransport::_tc_SSSMDSeq;

  static VISBoundContentTypeCode m__tc_SSSMDSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SSSMDStruct_get());
  VISAnyHelperManager::add(&m__tc_SSSMDSeq_elem,
                           _itransport_SSSMDSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SSSMDSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/SSSMDSeq:1.0",
   "SSSMDSeq", &m__tc_SSSMDSeq_elem);
  return &s__tc_SSSMDSeq;
}
class  _itransport_RegionSMDStruct_Helper : public VISAnyHelper {
  public:
    _itransport_RegionSMDStruct_Helper(const itransport::RegionSMDStruct& _val);
    _itransport_RegionSMDStruct_Helper(itransport::RegionSMDStruct *_val);
    _itransport_RegionSMDStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RegionSMDStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_RegionSMDStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RegionSMDStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RegionSMDStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RegionSMDStruct_Helper*)helper;
      return (_itransport_RegionSMDStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RegionSMDStruct_Helper(tc);
    };

  private:
    itransport::RegionSMDStruct* _data;
    static const char* _helper_info;
};

_itransport_RegionSMDStruct_Helper::_itransport_RegionSMDStruct_Helper(const itransport::RegionSMDStruct& _val)
  : VISAnyHelper(itransport::_tc_RegionSMDStruct_get()),
    _data(new itransport::RegionSMDStruct(_val)) {}

_itransport_RegionSMDStruct_Helper::_itransport_RegionSMDStruct_Helper(itransport::RegionSMDStruct *_val)
  : VISAnyHelper(itransport::_tc_RegionSMDStruct_get()), _data(_val) {}

_itransport_RegionSMDStruct_Helper::_itransport_RegionSMDStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RegionSMDStruct_get()),
    _data(new itransport::RegionSMDStruct()) {}

_itransport_RegionSMDStruct_Helper::~_itransport_RegionSMDStruct_Helper() { delete _data; }

const char* _itransport_RegionSMDStruct_Helper::_helper_info = "itransport::RegionSMDStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RegionSMDStruct& _val) {
  _a.replace(new _itransport_RegionSMDStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RegionSMDStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RegionSMDStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_RegionSMDStruct_Helper* helper = _itransport_RegionSMDStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RegionSMDStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RegionSMDStruct = _tc_RegionSMDStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RegionSMDStruct_get() {
  if(itransport::_tc_RegionSMDStruct) return itransport::_tc_RegionSMDStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/RegionSMDStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_RegionSMDStruct(3);
  m__tc_RegionSMDStruct.length(3);

  m__tc_RegionSMDStruct[0].name = (const char*)"RegionName";
  m__tc_RegionSMDStruct[0].type = CORBA::_tc_string_get();
  m__tc_RegionSMDStruct[1].name = (const char*)"SMDDate";
  m__tc_RegionSMDStruct[1].type = CORBA::_tc_longlong_get();
  m__tc_RegionSMDStruct[2].name = (const char*)"SS_SMD_List";
  m__tc_RegionSMDStruct[2].type = ::itransport::_tc_SSSMDSeq_get();

  static VISNamedContainerTypeCode s__tc_RegionSMDStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/RegionSMDStruct:1.0", "RegionSMDStruct",
    &m__tc_RegionSMDStruct);

  VISAnyHelperManager::add(&s__tc_RegionSMDStruct, _itransport_RegionSMDStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_RegionSMDStruct = &s__tc_RegionSMDStruct;
  return itransport::_tc_RegionSMDStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::RegionSMDStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RegionSMDStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSMDStruct& _s) {
    _strm << _s.RegionName;

    _strm << _s.SMDDate;

    _strm << _s.SS_SMD_List;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSMDStruct& _s) {
    _strm >> _s.RegionName;

    _strm >> _s.SMDDate;

    _strm >> _s.SS_SMD_List;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSMDStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSMDStruct*& _obj) {
  _obj = new itransport::RegionSMDStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSMDStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSMDStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RegionSMDStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::RegionSMDStruct_var& itransport::RegionSMDStruct_var::operator=(itransport::RegionSMDStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::RegionSMDStruct_var& itransport::RegionSMDStruct_var::operator=(const itransport::RegionSMDStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::RegionSMDStruct(*_var._ptr) : 
  (itransport::RegionSMDStruct*)NULL;
  return *this;
}
class  _itransport_RegionSADSStruct_Helper : public VISAnyHelper {
  public:
    _itransport_RegionSADSStruct_Helper(const itransport::RegionSADSStruct& _val);
    _itransport_RegionSADSStruct_Helper(itransport::RegionSADSStruct *_val);
    _itransport_RegionSADSStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RegionSADSStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_RegionSADSStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RegionSADSStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RegionSADSStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RegionSADSStruct_Helper*)helper;
      return (_itransport_RegionSADSStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RegionSADSStruct_Helper(tc);
    };

  private:
    itransport::RegionSADSStruct* _data;
    static const char* _helper_info;
};

_itransport_RegionSADSStruct_Helper::_itransport_RegionSADSStruct_Helper(const itransport::RegionSADSStruct& _val)
  : VISAnyHelper(itransport::_tc_RegionSADSStruct_get()),
    _data(new itransport::RegionSADSStruct(_val)) {}

_itransport_RegionSADSStruct_Helper::_itransport_RegionSADSStruct_Helper(itransport::RegionSADSStruct *_val)
  : VISAnyHelper(itransport::_tc_RegionSADSStruct_get()), _data(_val) {}

_itransport_RegionSADSStruct_Helper::_itransport_RegionSADSStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RegionSADSStruct_get()),
    _data(new itransport::RegionSADSStruct()) {}

_itransport_RegionSADSStruct_Helper::~_itransport_RegionSADSStruct_Helper() { delete _data; }

const char* _itransport_RegionSADSStruct_Helper::_helper_info = "itransport::RegionSADSStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RegionSADSStruct& _val) {
  _a.replace(new _itransport_RegionSADSStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RegionSADSStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RegionSADSStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_RegionSADSStruct_Helper* helper = _itransport_RegionSADSStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RegionSADSStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RegionSADSStruct = _tc_RegionSADSStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RegionSADSStruct_get() {
  if(itransport::_tc_RegionSADSStruct) return itransport::_tc_RegionSADSStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/RegionSADSStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_RegionSADSStruct(2);
  m__tc_RegionSADSStruct.length(2);

  m__tc_RegionSADSStruct[0].name = (const char*)"RegionName";
  m__tc_RegionSADSStruct[0].type = CORBA::_tc_string_get();
  m__tc_RegionSADSStruct[1].name = (const char*)"sadsInfo";
  m__tc_RegionSADSStruct[1].type = ::itransport::_tc_SADSSeq_get();

  static VISNamedContainerTypeCode s__tc_RegionSADSStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/RegionSADSStruct:1.0", "RegionSADSStruct",
    &m__tc_RegionSADSStruct);

  VISAnyHelperManager::add(&s__tc_RegionSADSStruct, _itransport_RegionSADSStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_RegionSADSStruct = &s__tc_RegionSADSStruct;
  return itransport::_tc_RegionSADSStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::RegionSADSStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RegionSADSStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSADSStruct& _s) {
    _strm << _s.RegionName;

    _strm << _s.sadsInfo;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSADSStruct& _s) {
    _strm >> _s.RegionName;

    _strm >> _s.sadsInfo;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSADSStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSADSStruct*& _obj) {
  _obj = new itransport::RegionSADSStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionSADSStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionSADSStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RegionSADSStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::RegionSADSStruct_var& itransport::RegionSADSStruct_var::operator=(itransport::RegionSADSStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::RegionSADSStruct_var& itransport::RegionSADSStruct_var::operator=(const itransport::RegionSADSStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::RegionSADSStruct(*_var._ptr) : 
  (itransport::RegionSADSStruct*)NULL;
  return *this;
}
class  _itransport_SMHeaderStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SMHeaderStruct_Helper(const itransport::SMHeaderStruct& _val);
    _itransport_SMHeaderStruct_Helper(itransport::SMHeaderStruct *_val);
    _itransport_SMHeaderStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMHeaderStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SMHeaderStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMHeaderStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMHeaderStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMHeaderStruct_Helper*)helper;
      return (_itransport_SMHeaderStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMHeaderStruct_Helper(tc);
    };

  private:
    itransport::SMHeaderStruct* _data;
    static const char* _helper_info;
};

_itransport_SMHeaderStruct_Helper::_itransport_SMHeaderStruct_Helper(const itransport::SMHeaderStruct& _val)
  : VISAnyHelper(itransport::_tc_SMHeaderStruct_get()),
    _data(new itransport::SMHeaderStruct(_val)) {}

_itransport_SMHeaderStruct_Helper::_itransport_SMHeaderStruct_Helper(itransport::SMHeaderStruct *_val)
  : VISAnyHelper(itransport::_tc_SMHeaderStruct_get()), _data(_val) {}

_itransport_SMHeaderStruct_Helper::_itransport_SMHeaderStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMHeaderStruct_get()),
    _data(new itransport::SMHeaderStruct()) {}

_itransport_SMHeaderStruct_Helper::~_itransport_SMHeaderStruct_Helper() { delete _data; }

const char* _itransport_SMHeaderStruct_Helper::_helper_info = "itransport::SMHeaderStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMHeaderStruct& _val) {
  _a.replace(new _itransport_SMHeaderStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMHeaderStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMHeaderStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMHeaderStruct_Helper* helper = _itransport_SMHeaderStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMHeaderStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMHeaderStruct = _tc_SMHeaderStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMHeaderStruct_get() {
  if(itransport::_tc_SMHeaderStruct) return itransport::_tc_SMHeaderStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SMHeaderStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SMHeaderStruct(15);
  m__tc_SMHeaderStruct.length(15);

  m__tc_SMHeaderStruct[0].name = (const char*)"ssNo";
  m__tc_SMHeaderStruct[0].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[1].name = (const char*)"ds";
  m__tc_SMHeaderStruct[1].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[2].name = (const char*)"nomCL";
  m__tc_SMHeaderStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SMHeaderStruct[3].name = (const char*)"actCL";
  m__tc_SMHeaderStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SMHeaderStruct[4].name = (const char*)"rl";
  m__tc_SMHeaderStruct[4].type = CORBA::_tc_ushort_get();
  m__tc_SMHeaderStruct[5].name = (const char*)"repSA";
  m__tc_SMHeaderStruct[5].type = CORBA::_tc_ushort_get();
  m__tc_SMHeaderStruct[6].name = (const char*)"byte1";
  m__tc_SMHeaderStruct[6].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[7].name = (const char*)"byte3";
  m__tc_SMHeaderStruct[7].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[8].name = (const char*)"byte4";
  m__tc_SMHeaderStruct[8].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[9].name = (const char*)"byte5";
  m__tc_SMHeaderStruct[9].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[10].name = (const char*)"byte6";
  m__tc_SMHeaderStruct[10].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[11].name = (const char*)"byte7";
  m__tc_SMHeaderStruct[11].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[12].name = (const char*)"byte8";
  m__tc_SMHeaderStruct[12].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[13].name = (const char*)"byte9";
  m__tc_SMHeaderStruct[13].type = CORBA::_tc_octet_get();
  m__tc_SMHeaderStruct[14].name = (const char*)"byte10";
  m__tc_SMHeaderStruct[14].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SMHeaderStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SMHeaderStruct:1.0", "SMHeaderStruct",
    &m__tc_SMHeaderStruct);

  VISAnyHelperManager::add(&s__tc_SMHeaderStruct, _itransport_SMHeaderStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SMHeaderStruct = &s__tc_SMHeaderStruct;
  return itransport::_tc_SMHeaderStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SMHeaderStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMHeaderStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMHeaderStruct& _s) {
    _strm << _s.ssNo;

    _strm << _s.ds;

    _strm << _s.nomCL;

    _strm << _s.actCL;

    _strm << _s.rl;

    _strm << _s.repSA;

    _strm << _s.byte1;

    _strm << _s.byte3;

    _strm << _s.byte4;

    _strm << _s.byte5;

    _strm << _s.byte6;

    _strm << _s.byte7;

    _strm << _s.byte8;

    _strm << _s.byte9;

    _strm << _s.byte10;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMHeaderStruct& _s) {
    _strm >> _s.ssNo;

    _strm >> _s.ds;

    _strm >> _s.nomCL;

    _strm >> _s.actCL;

    _strm >> _s.rl;

    _strm >> _s.repSA;

    _strm >> _s.byte1;

    _strm >> _s.byte3;

    _strm >> _s.byte4;

    _strm >> _s.byte5;

    _strm >> _s.byte6;

    _strm >> _s.byte7;

    _strm >> _s.byte8;

    _strm >> _s.byte9;

    _strm >> _s.byte10;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMHeaderStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMHeaderStruct*& _obj) {
  _obj = new itransport::SMHeaderStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMHeaderStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMHeaderStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMHeaderStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SMHeaderStruct_var& itransport::SMHeaderStruct_var::operator=(itransport::SMHeaderStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SMHeaderStruct_var& itransport::SMHeaderStruct_var::operator=(const itransport::SMHeaderStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SMHeaderStruct(*_var._ptr) : 
  (itransport::SMHeaderStruct*)NULL;
  return *this;
}
class  _itransport_SMLaneDataStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SMLaneDataStruct_Helper(const itransport::SMLaneDataStruct& _val);
    _itransport_SMLaneDataStruct_Helper(itransport::SMLaneDataStruct *_val);
    _itransport_SMLaneDataStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMLaneDataStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SMLaneDataStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMLaneDataStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMLaneDataStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMLaneDataStruct_Helper*)helper;
      return (_itransport_SMLaneDataStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMLaneDataStruct_Helper(tc);
    };

  private:
    itransport::SMLaneDataStruct* _data;
    static const char* _helper_info;
};

_itransport_SMLaneDataStruct_Helper::_itransport_SMLaneDataStruct_Helper(const itransport::SMLaneDataStruct& _val)
  : VISAnyHelper(itransport::_tc_SMLaneDataStruct_get()),
    _data(new itransport::SMLaneDataStruct(_val)) {}

_itransport_SMLaneDataStruct_Helper::_itransport_SMLaneDataStruct_Helper(itransport::SMLaneDataStruct *_val)
  : VISAnyHelper(itransport::_tc_SMLaneDataStruct_get()), _data(_val) {}

_itransport_SMLaneDataStruct_Helper::_itransport_SMLaneDataStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMLaneDataStruct_get()),
    _data(new itransport::SMLaneDataStruct()) {}

_itransport_SMLaneDataStruct_Helper::~_itransport_SMLaneDataStruct_Helper() { delete _data; }

const char* _itransport_SMLaneDataStruct_Helper::_helper_info = "itransport::SMLaneDataStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMLaneDataStruct& _val) {
  _a.replace(new _itransport_SMLaneDataStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMLaneDataStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMLaneDataStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMLaneDataStruct_Helper* helper = _itransport_SMLaneDataStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMLaneDataStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMLaneDataStruct = _tc_SMLaneDataStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMLaneDataStruct_get() {
  if(itransport::_tc_SMLaneDataStruct) return itransport::_tc_SMLaneDataStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SMLaneDataStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SMLaneDataStruct(2);
  m__tc_SMLaneDataStruct.length(2);

  m__tc_SMLaneDataStruct[0].name = (const char*)"ds";
  m__tc_SMLaneDataStruct[0].type = CORBA::_tc_octet_get();
  m__tc_SMLaneDataStruct[1].name = (const char*)"volume";
  m__tc_SMLaneDataStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SMLaneDataStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SMLaneDataStruct:1.0", "SMLaneDataStruct",
    &m__tc_SMLaneDataStruct);

  VISAnyHelperManager::add(&s__tc_SMLaneDataStruct, _itransport_SMLaneDataStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SMLaneDataStruct = &s__tc_SMLaneDataStruct;
  return itransport::_tc_SMLaneDataStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SMLaneDataStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMLaneDataStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMLaneDataStruct& _s) {
    _strm << _s.ds;

    _strm << _s.volume;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMLaneDataStruct& _s) {
    _strm >> _s.ds;

    _strm >> _s.volume;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMLaneDataStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMLaneDataStruct*& _obj) {
  _obj = new itransport::SMLaneDataStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMLaneDataStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMLaneDataStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMLaneDataStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SMLaneDataStruct_var& itransport::SMLaneDataStruct_var::operator=(itransport::SMLaneDataStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SMLaneDataStruct_var& itransport::SMLaneDataStruct_var::operator=(const itransport::SMLaneDataStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SMLaneDataStruct(*_var._ptr) : 
  (itransport::SMLaneDataStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SMLaneDataStruct* itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SMLaneDataStruct[_nelems];
  }
  return (::itransport::SMLaneDataStruct *)NULL;
}

void itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::freebuf(::itransport::SMLaneDataStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct(::CORBA::ULong _max,
                                                                                                                       ::CORBA::ULong _len,
                                                                                                                       ::itransport::SMLaneDataStruct *_data,
                                                                                                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct(const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& _seq) {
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

itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::~_VISanon_seq_0_itransport__SMLaneDataStruct() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::operator=(const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& _seq) {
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

void itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SMLaneDataStruct *temp = allocbuf(_newlen);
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

void itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::replace(::CORBA::ULong _max,
                                                                                        ::CORBA::ULong _len,
                                                                                        SMLaneDataStruct *_data,
                                                                                        ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SMLaneDataStruct *itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SMLaneDataStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SMLaneDataStruct* itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SMLaneDataStruct*)(void*)_contents;
}

::itransport::SMLaneDataStruct& itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMLaneDataStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SMLaneDataStruct& itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMLaneDataStruct *_null = 0; return (const ::itransport::SMLaneDataStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SMLaneDataStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_ptr& _obj) {
  _obj = new itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct();
  _strm >> *_obj;
  return _strm;
}

::itransport::SMLaneDataStruct& itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct _tmp;
  return _tmp[_index];
}

const ::itransport::SMLaneDataStruct& itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct*)_ptr)[_index];
  static const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_SMSALKDataStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SMSALKDataStruct_Helper(const itransport::SMSALKDataStruct& _val);
    _itransport_SMSALKDataStruct_Helper(itransport::SMSALKDataStruct *_val);
    _itransport_SMSALKDataStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMSALKDataStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SMSALKDataStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMSALKDataStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMSALKDataStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMSALKDataStruct_Helper*)helper;
      return (_itransport_SMSALKDataStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMSALKDataStruct_Helper(tc);
    };

  private:
    itransport::SMSALKDataStruct* _data;
    static const char* _helper_info;
};

_itransport_SMSALKDataStruct_Helper::_itransport_SMSALKDataStruct_Helper(const itransport::SMSALKDataStruct& _val)
  : VISAnyHelper(itransport::_tc_SMSALKDataStruct_get()),
    _data(new itransport::SMSALKDataStruct(_val)) {}

_itransport_SMSALKDataStruct_Helper::_itransport_SMSALKDataStruct_Helper(itransport::SMSALKDataStruct *_val)
  : VISAnyHelper(itransport::_tc_SMSALKDataStruct_get()), _data(_val) {}

_itransport_SMSALKDataStruct_Helper::_itransport_SMSALKDataStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMSALKDataStruct_get()),
    _data(new itransport::SMSALKDataStruct()) {}

_itransport_SMSALKDataStruct_Helper::~_itransport_SMSALKDataStruct_Helper() { delete _data; }

const char* _itransport_SMSALKDataStruct_Helper::_helper_info = "itransport::SMSALKDataStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMSALKDataStruct& _val) {
  _a.replace(new _itransport_SMSALKDataStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMSALKDataStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMSALKDataStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMSALKDataStruct_Helper* helper = _itransport_SMSALKDataStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMSALKDataStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMSALKDataStruct = _tc_SMSALKDataStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMSALKDataStruct_get() {
  if(itransport::_tc_SMSALKDataStruct) return itransport::_tc_SMSALKDataStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SMSALKDataStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_SMSALKDataStruct_laneData_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SMLaneDataStruct_get());
  static VISMemberPairSequence m__tc_SMSALKDataStruct(8);
  m__tc_SMSALKDataStruct.length(8);

  m__tc_SMSALKDataStruct[0].name = (const char*)"siteID";
  m__tc_SMSALKDataStruct[0].type = CORBA::_tc_long_get();
  m__tc_SMSALKDataStruct[1].name = (const char*)"salkNo";
  m__tc_SMSALKDataStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SMSALKDataStruct[2].name = (const char*)"phaseTime";
  m__tc_SMSALKDataStruct[2].type = CORBA::_tc_octet_get();
  m__tc_SMSALKDataStruct[3].name = (const char*)"voteValue";
  m__tc_SMSALKDataStruct[3].type = CORBA::_tc_octet_get();
  m__tc_SMSALKDataStruct[4].name = (const char*)"byte1";
  m__tc_SMSALKDataStruct[4].type = CORBA::_tc_octet_get();
  m__tc_SMSALKDataStruct[5].name = (const char*)"byte6";
  m__tc_SMSALKDataStruct[5].type = CORBA::_tc_octet_get();
  m__tc_SMSALKDataStruct[6].name = (const char*)"byte7";
  m__tc_SMSALKDataStruct[6].type = CORBA::_tc_octet_get();
  m__tc_SMSALKDataStruct[7].name = (const char*)"laneData";
  m__tc_SMSALKDataStruct[7].type = &m__tc_SMSALKDataStruct_laneData_elem;

  static VISNamedContainerTypeCode s__tc_SMSALKDataStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SMSALKDataStruct:1.0", "SMSALKDataStruct",
    &m__tc_SMSALKDataStruct);

  VISAnyHelperManager::add(&s__tc_SMSALKDataStruct, _itransport_SMSALKDataStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SMSALKDataStruct = &s__tc_SMSALKDataStruct;
  return itransport::_tc_SMSALKDataStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SMSALKDataStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMSALKDataStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct& _s) {
    _strm << _s.siteID;

    _strm << _s.salkNo;

    _strm << _s.phaseTime;

    _strm << _s.voteValue;

    _strm << _s.byte1;

    _strm << _s.byte6;

    _strm << _s.byte7;

    _strm << _s.laneData;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct& _s) {
    _strm >> _s.siteID;

    _strm >> _s.salkNo;

    _strm >> _s.phaseTime;

    _strm >> _s.voteValue;

    _strm >> _s.byte1;

    _strm >> _s.byte6;

    _strm >> _s.byte7;

    _strm >> _s.laneData;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct*& _obj) {
  _obj = new itransport::SMSALKDataStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMSALKDataStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMSALKDataStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMSALKDataStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SMSALKDataStruct_var& itransport::SMSALKDataStruct_var::operator=(itransport::SMSALKDataStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SMSALKDataStruct_var& itransport::SMSALKDataStruct_var::operator=(const itransport::SMSALKDataStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SMSALKDataStruct(*_var._ptr) : 
  (itransport::SMSALKDataStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::Octet* itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::Octet[_nelems];
  }
  return (::CORBA::Octet *)NULL;
}

void itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::freebuf(::CORBA::Octet *_data) {
  if (_data)
    delete[] _data;
}

itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::_VISanon_seq_0_octet(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::_VISanon_seq_0_octet(::CORBA::ULong _max,
                                                                          ::CORBA::ULong _len,
                                                                          ::CORBA::Octet *_data,
                                                                          ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::_VISanon_seq_0_octet(const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::Octet)));
  }
  _release_flag = 1;
}

itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::~_VISanon_seq_0_octet() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::operator=(const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& _seq) {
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

void itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::length(::CORBA::ULong _newlen) {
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

void itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::replace(::CORBA::ULong _max,
                                                                  ::CORBA::ULong _len,
                                                                  ::CORBA::Octet *_data,
                                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::Octet *itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::get_buffer(::CORBA::Boolean orphan) {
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

const ::CORBA::Octet* itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::Octet*)(void*)_contents;
}

::CORBA::Octet& itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::Octet& itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::Octet *_null = 0; return (const ::CORBA::Octet&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::Octet*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SMPlan0DataStruct::_VISanon_seq_0_octet::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_ptr& _obj) {
  _obj = new itransport::SMPlan0DataStruct::_VISanon_seq_0_octet();
  _strm >> *_obj;
  return _strm;
}

::CORBA::Octet& itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SMPlan0DataStruct::_VISanon_seq_0_octet _tmp;
  return _tmp[_index];
}

const ::CORBA::Octet& itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet*)_ptr)[_index];
  static const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMPlan0DataStruct::_VISanon_seq_0_octet;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_SMPlan0DataStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SMPlan0DataStruct_Helper(const itransport::SMPlan0DataStruct& _val);
    _itransport_SMPlan0DataStruct_Helper(itransport::SMPlan0DataStruct *_val);
    _itransport_SMPlan0DataStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMPlan0DataStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SMPlan0DataStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMPlan0DataStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMPlan0DataStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMPlan0DataStruct_Helper*)helper;
      return (_itransport_SMPlan0DataStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMPlan0DataStruct_Helper(tc);
    };

  private:
    itransport::SMPlan0DataStruct* _data;
    static const char* _helper_info;
};

_itransport_SMPlan0DataStruct_Helper::_itransport_SMPlan0DataStruct_Helper(const itransport::SMPlan0DataStruct& _val)
  : VISAnyHelper(itransport::_tc_SMPlan0DataStruct_get()),
    _data(new itransport::SMPlan0DataStruct(_val)) {}

_itransport_SMPlan0DataStruct_Helper::_itransport_SMPlan0DataStruct_Helper(itransport::SMPlan0DataStruct *_val)
  : VISAnyHelper(itransport::_tc_SMPlan0DataStruct_get()), _data(_val) {}

_itransport_SMPlan0DataStruct_Helper::_itransport_SMPlan0DataStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMPlan0DataStruct_get()),
    _data(new itransport::SMPlan0DataStruct()) {}

_itransport_SMPlan0DataStruct_Helper::~_itransport_SMPlan0DataStruct_Helper() { delete _data; }

const char* _itransport_SMPlan0DataStruct_Helper::_helper_info = "itransport::SMPlan0DataStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMPlan0DataStruct& _val) {
  _a.replace(new _itransport_SMPlan0DataStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMPlan0DataStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMPlan0DataStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMPlan0DataStruct_Helper* helper = _itransport_SMPlan0DataStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMPlan0DataStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMPlan0DataStruct = _tc_SMPlan0DataStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMPlan0DataStruct_get() {
  if(itransport::_tc_SMPlan0DataStruct) return itransport::_tc_SMPlan0DataStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SMPlan0DataStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_SMPlan0DataStruct_phaseTimes_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_octet_get());
  static VISMemberPairSequence m__tc_SMPlan0DataStruct(1);
  m__tc_SMPlan0DataStruct.length(1);

  m__tc_SMPlan0DataStruct[0].name = (const char*)"phaseTimes";
  m__tc_SMPlan0DataStruct[0].type = &m__tc_SMPlan0DataStruct_phaseTimes_elem;

  static VISNamedContainerTypeCode s__tc_SMPlan0DataStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SMPlan0DataStruct:1.0", "SMPlan0DataStruct",
    &m__tc_SMPlan0DataStruct);

  VISAnyHelperManager::add(&s__tc_SMPlan0DataStruct, _itransport_SMPlan0DataStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SMPlan0DataStruct = &s__tc_SMPlan0DataStruct;
  return itransport::_tc_SMPlan0DataStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SMPlan0DataStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMPlan0DataStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct& _s) {
    _strm << _s.phaseTimes;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct& _s) {
    _strm >> _s.phaseTimes;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct*& _obj) {
  _obj = new itransport::SMPlan0DataStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMPlan0DataStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMPlan0DataStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMPlan0DataStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SMPlan0DataStruct_var& itransport::SMPlan0DataStruct_var::operator=(itransport::SMPlan0DataStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SMPlan0DataStruct_var& itransport::SMPlan0DataStruct_var::operator=(const itransport::SMPlan0DataStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SMPlan0DataStruct(*_var._ptr) : 
  (itransport::SMPlan0DataStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SMSALKDataStruct* itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SMSALKDataStruct[_nelems];
  }
  return (::itransport::SMSALKDataStruct *)NULL;
}

void itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::freebuf(::itransport::SMSALKDataStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::_VISanon_seq_0_itransport__SMSALKDataStruct(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::_VISanon_seq_0_itransport__SMSALKDataStruct(::CORBA::ULong _max,
                                                                                                               ::CORBA::ULong _len,
                                                                                                               ::itransport::SMSALKDataStruct *_data,
                                                                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::_VISanon_seq_0_itransport__SMSALKDataStruct(const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& _seq) {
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

itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::~_VISanon_seq_0_itransport__SMSALKDataStruct() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::operator=(const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& _seq) {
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

void itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SMSALKDataStruct *temp = allocbuf(_newlen);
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

void itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::replace(::CORBA::ULong _max,
                                                                                ::CORBA::ULong _len,
                                                                                SMSALKDataStruct *_data,
                                                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SMSALKDataStruct *itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SMSALKDataStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SMSALKDataStruct* itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SMSALKDataStruct*)(void*)_contents;
}

::itransport::SMSALKDataStruct& itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMSALKDataStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SMSALKDataStruct& itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMSALKDataStruct *_null = 0; return (const ::itransport::SMSALKDataStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SMSALKDataStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_ptr& _obj) {
  _obj = new itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct();
  _strm >> *_obj;
  return _strm;
}

::itransport::SMSALKDataStruct& itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct _tmp;
  return _tmp[_index];
}

const ::itransport::SMSALKDataStruct& itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct*)_ptr)[_index];
  static const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_SMStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SMStruct_Helper(const itransport::SMStruct& _val);
    _itransport_SMStruct_Helper(itransport::SMStruct *_val);
    _itransport_SMStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SMStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMStruct_Helper*)helper;
      return (_itransport_SMStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMStruct_Helper(tc);
    };

  private:
    itransport::SMStruct* _data;
    static const char* _helper_info;
};

_itransport_SMStruct_Helper::_itransport_SMStruct_Helper(const itransport::SMStruct& _val)
  : VISAnyHelper(itransport::_tc_SMStruct_get()),
    _data(new itransport::SMStruct(_val)) {}

_itransport_SMStruct_Helper::_itransport_SMStruct_Helper(itransport::SMStruct *_val)
  : VISAnyHelper(itransport::_tc_SMStruct_get()), _data(_val) {}

_itransport_SMStruct_Helper::_itransport_SMStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMStruct_get()),
    _data(new itransport::SMStruct()) {}

_itransport_SMStruct_Helper::~_itransport_SMStruct_Helper() { delete _data; }

const char* _itransport_SMStruct_Helper::_helper_info = "itransport::SMStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMStruct& _val) {
  _a.replace(new _itransport_SMStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMStruct_Helper* helper = _itransport_SMStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMStruct = _tc_SMStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMStruct_get() {
  if(itransport::_tc_SMStruct) return itransport::_tc_SMStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SMStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_SMStruct_salkData_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SMSALKDataStruct_get());
  static VISMemberPairSequence m__tc_SMStruct(4);
  m__tc_SMStruct.length(4);

  m__tc_SMStruct[0].name = (const char*)"regionName";
  m__tc_SMStruct[0].type = CORBA::_tc_string_get();
  m__tc_SMStruct[1].name = (const char*)"header";
  m__tc_SMStruct[1].type = ::itransport::_tc_SMHeaderStruct_get();
  m__tc_SMStruct[2].name = (const char*)"salkData";
  m__tc_SMStruct[2].type = &m__tc_SMStruct_salkData_elem;
  m__tc_SMStruct[3].name = (const char*)"plan0";
  m__tc_SMStruct[3].type = ::itransport::_tc_SMPlan0DataStruct_get();

  static VISNamedContainerTypeCode s__tc_SMStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SMStruct:1.0", "SMStruct",
    &m__tc_SMStruct);

  VISAnyHelperManager::add(&s__tc_SMStruct, _itransport_SMStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SMStruct = &s__tc_SMStruct;
  return itransport::_tc_SMStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SMStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct& _s) {
    _strm << _s.regionName;

    _strm << _s.header;

    _strm << _s.salkData;

    _strm << _s.plan0;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct& _s) {
    _strm >> _s.regionName;

    _strm >> _s.header;

    _strm >> _s.salkData;

    _strm >> _s.plan0;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct*& _obj) {
  _obj = new itransport::SMStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SMStruct_var& itransport::SMStruct_var::operator=(itransport::SMStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SMStruct_var& itransport::SMStruct_var::operator=(const itransport::SMStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SMStruct(*_var._ptr) : 
  (itransport::SMStruct*)NULL;
  return *this;
}
class  _itransport_SiteSummaryStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteSummaryStatusStruct_Helper(const itransport::SiteSummaryStatusStruct& _val);
    _itransport_SiteSummaryStatusStruct_Helper(itransport::SiteSummaryStatusStruct *_val);
    _itransport_SiteSummaryStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSummaryStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSummaryStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSummaryStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSummaryStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSummaryStatusStruct_Helper*)helper;
      return (_itransport_SiteSummaryStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSummaryStatusStruct_Helper(tc);
    };

  private:
    itransport::SiteSummaryStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteSummaryStatusStruct_Helper::_itransport_SiteSummaryStatusStruct_Helper(const itransport::SiteSummaryStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStruct_get()),
    _data(new itransport::SiteSummaryStatusStruct(_val)) {}

_itransport_SiteSummaryStatusStruct_Helper::_itransport_SiteSummaryStatusStruct_Helper(itransport::SiteSummaryStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStruct_get()), _data(_val) {}

_itransport_SiteSummaryStatusStruct_Helper::_itransport_SiteSummaryStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStruct_get()),
    _data(new itransport::SiteSummaryStatusStruct()) {}

_itransport_SiteSummaryStatusStruct_Helper::~_itransport_SiteSummaryStatusStruct_Helper() { delete _data; }

const char* _itransport_SiteSummaryStatusStruct_Helper::_helper_info = "itransport::SiteSummaryStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSummaryStatusStruct& _val) {
  _a.replace(new _itransport_SiteSummaryStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSummaryStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSummaryStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSummaryStatusStruct_Helper* helper = _itransport_SiteSummaryStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSummaryStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStruct = _tc_SiteSummaryStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSummaryStatusStruct_get() {
  if(itransport::_tc_SiteSummaryStatusStruct) return itransport::_tc_SiteSummaryStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteSummaryStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteSummaryStatusStruct(2);
  m__tc_SiteSummaryStatusStruct.length(2);

  m__tc_SiteSummaryStatusStruct[0].name = (const char*)"siteId";
  m__tc_SiteSummaryStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteSummaryStatusStruct[1].name = (const char*)"siteSts";
  m__tc_SiteSummaryStatusStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SiteSummaryStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteSummaryStatusStruct:1.0", "SiteSummaryStatusStruct",
    &m__tc_SiteSummaryStatusStruct);

  VISAnyHelperManager::add(&s__tc_SiteSummaryStatusStruct, _itransport_SiteSummaryStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteSummaryStatusStruct = &s__tc_SiteSummaryStatusStruct;
  return itransport::_tc_SiteSummaryStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSummaryStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSummaryStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.siteSts;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.siteSts;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStruct*& _obj) {
  _obj = new itransport::SiteSummaryStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSummaryStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteSummaryStatusStruct_var& itransport::SiteSummaryStatusStruct_var::operator=(itransport::SiteSummaryStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteSummaryStatusStruct_var& itransport::SiteSummaryStatusStruct_var::operator=(const itransport::SiteSummaryStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteSummaryStatusStruct(*_var._ptr) : 
  (itransport::SiteSummaryStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSummaryStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSummaryStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteSummaryStatusStruct* itransport::SiteSummaryStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteSummaryStatusStruct[_nelems];
  }
  return (::itransport::SiteSummaryStatusStruct *)NULL;
}

void itransport::SiteSummaryStatusStructSeq::freebuf(::itransport::SiteSummaryStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteSummaryStatusStructSeq::SiteSummaryStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteSummaryStatusStructSeq::SiteSummaryStatusStructSeq(::CORBA::ULong _max,
                                                                   ::CORBA::ULong _len,
                                                                   ::itransport::SiteSummaryStatusStruct *_data,
                                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteSummaryStatusStructSeq::SiteSummaryStatusStructSeq(const itransport::SiteSummaryStatusStructSeq& _seq) {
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

itransport::SiteSummaryStatusStructSeq::~SiteSummaryStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteSummaryStatusStructSeq& itransport::SiteSummaryStatusStructSeq::operator=(const itransport::SiteSummaryStatusStructSeq& _seq) {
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

void itransport::SiteSummaryStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteSummaryStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SiteSummaryStatusStructSeq::replace(::CORBA::ULong _max,
                                                     ::CORBA::ULong _len,
                                                     SiteSummaryStatusStruct *_data,
                                                     ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteSummaryStatusStruct *itransport::SiteSummaryStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteSummaryStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteSummaryStatusStruct* itransport::SiteSummaryStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteSummaryStatusStruct*)(void*)_contents;
}

::itransport::SiteSummaryStatusStruct& itransport::SiteSummaryStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSummaryStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteSummaryStatusStruct& itransport::SiteSummaryStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSummaryStatusStruct *_null = 0; return (const ::itransport::SiteSummaryStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteSummaryStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteSummaryStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteSummaryStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SiteSummaryStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteSummaryStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteSummaryStatusStructSeq_AliasHelper(const itransport::SiteSummaryStatusStructSeq& _val);
    _itransport_SiteSummaryStatusStructSeq_AliasHelper(itransport::SiteSummaryStatusStructSeq *_val);
    _itransport_SiteSummaryStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSummaryStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSummaryStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSummaryStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSummaryStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSummaryStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SiteSummaryStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSummaryStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteSummaryStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteSummaryStatusStructSeq_AliasHelper::_itransport_SiteSummaryStatusStructSeq_AliasHelper(const itransport::SiteSummaryStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStructSeq_get()),
    _data(new itransport::SiteSummaryStatusStructSeq(_val)) {}

_itransport_SiteSummaryStatusStructSeq_AliasHelper::_itransport_SiteSummaryStatusStructSeq_AliasHelper(itransport::SiteSummaryStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStructSeq_get()),
    _data(_val) {}

_itransport_SiteSummaryStatusStructSeq_AliasHelper::_itransport_SiteSummaryStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSummaryStatusStructSeq_get()),
    _data(new itransport::SiteSummaryStatusStructSeq()) {}

_itransport_SiteSummaryStatusStructSeq_AliasHelper::~_itransport_SiteSummaryStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteSummaryStatusStructSeq_AliasHelper::_helper_info = "itransport::SiteSummaryStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSummaryStatusStructSeq& _val) {
  _a.replace(new _itransport_SiteSummaryStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSummaryStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSummaryStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSummaryStatusStructSeq_AliasHelper* helper = _itransport_SiteSummaryStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSummaryStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteSummaryStatusStruct& itransport::SiteSummaryStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteSummaryStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteSummaryStatusStruct& itransport::SiteSummaryStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteSummaryStatusStructSeq*)_ptr)[_index];
  static const itransport::SiteSummaryStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSummaryStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSummaryStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSummaryStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStructSeq = _tc_SiteSummaryStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSummaryStatusStructSeq_get() {
  if(itransport::_tc_SiteSummaryStatusStructSeq) return itransport::_tc_SiteSummaryStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SiteSummaryStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteSummaryStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteSummaryStatusStructSeq_elem,
                           _itransport_SiteSummaryStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteSummaryStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteSummaryStatusStructSeq:1.0",
   "SiteSummaryStatusStructSeq", &m__tc_SiteSummaryStatusStructSeq_elem);
  return &s__tc_SiteSummaryStatusStructSeq;
}
class  _itransport_SiteAlarmStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteAlarmStatusStruct_Helper(const itransport::SiteAlarmStatusStruct& _val);
    _itransport_SiteAlarmStatusStruct_Helper(itransport::SiteAlarmStatusStruct *_val);
    _itransport_SiteAlarmStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteAlarmStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteAlarmStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteAlarmStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteAlarmStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteAlarmStatusStruct_Helper*)helper;
      return (_itransport_SiteAlarmStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteAlarmStatusStruct_Helper(tc);
    };

  private:
    itransport::SiteAlarmStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteAlarmStatusStruct_Helper::_itransport_SiteAlarmStatusStruct_Helper(const itransport::SiteAlarmStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStruct_get()),
    _data(new itransport::SiteAlarmStatusStruct(_val)) {}

_itransport_SiteAlarmStatusStruct_Helper::_itransport_SiteAlarmStatusStruct_Helper(itransport::SiteAlarmStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStruct_get()), _data(_val) {}

_itransport_SiteAlarmStatusStruct_Helper::_itransport_SiteAlarmStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStruct_get()),
    _data(new itransport::SiteAlarmStatusStruct()) {}

_itransport_SiteAlarmStatusStruct_Helper::~_itransport_SiteAlarmStatusStruct_Helper() { delete _data; }

const char* _itransport_SiteAlarmStatusStruct_Helper::_helper_info = "itransport::SiteAlarmStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteAlarmStatusStruct& _val) {
  _a.replace(new _itransport_SiteAlarmStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteAlarmStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteAlarmStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteAlarmStatusStruct_Helper* helper = _itransport_SiteAlarmStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteAlarmStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStruct = _tc_SiteAlarmStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteAlarmStatusStruct_get() {
  if(itransport::_tc_SiteAlarmStatusStruct) return itransport::_tc_SiteAlarmStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteAlarmStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteAlarmStatusStruct(3);
  m__tc_SiteAlarmStatusStruct.length(3);

  m__tc_SiteAlarmStatusStruct[0].name = (const char*)"siteId";
  m__tc_SiteAlarmStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteAlarmStatusStruct[1].name = (const char*)"almFlags";
  m__tc_SiteAlarmStatusStruct[1].type = CORBA::_tc_ulong_get();
  m__tc_SiteAlarmStatusStruct[2].name = (const char*)"detAlmFlags";
  m__tc_SiteAlarmStatusStruct[2].type = CORBA::_tc_ulong_get();

  static VISNamedContainerTypeCode s__tc_SiteAlarmStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteAlarmStatusStruct:1.0", "SiteAlarmStatusStruct",
    &m__tc_SiteAlarmStatusStruct);

  VISAnyHelperManager::add(&s__tc_SiteAlarmStatusStruct, _itransport_SiteAlarmStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteAlarmStatusStruct = &s__tc_SiteAlarmStatusStruct;
  return itransport::_tc_SiteAlarmStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteAlarmStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteAlarmStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.almFlags;

    _strm << _s.detAlmFlags;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.almFlags;

    _strm >> _s.detAlmFlags;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStruct*& _obj) {
  _obj = new itransport::SiteAlarmStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteAlarmStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteAlarmStatusStruct_var& itransport::SiteAlarmStatusStruct_var::operator=(itransport::SiteAlarmStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteAlarmStatusStruct_var& itransport::SiteAlarmStatusStruct_var::operator=(const itransport::SiteAlarmStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteAlarmStatusStruct(*_var._ptr) : 
  (itransport::SiteAlarmStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteAlarmStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteAlarmStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteAlarmStatusStruct* itransport::SiteAlarmStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteAlarmStatusStruct[_nelems];
  }
  return (::itransport::SiteAlarmStatusStruct *)NULL;
}

void itransport::SiteAlarmStatusStructSeq::freebuf(::itransport::SiteAlarmStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteAlarmStatusStructSeq::SiteAlarmStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteAlarmStatusStructSeq::SiteAlarmStatusStructSeq(::CORBA::ULong _max,
                                                               ::CORBA::ULong _len,
                                                               ::itransport::SiteAlarmStatusStruct *_data,
                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteAlarmStatusStructSeq::SiteAlarmStatusStructSeq(const itransport::SiteAlarmStatusStructSeq& _seq) {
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

itransport::SiteAlarmStatusStructSeq::~SiteAlarmStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteAlarmStatusStructSeq& itransport::SiteAlarmStatusStructSeq::operator=(const itransport::SiteAlarmStatusStructSeq& _seq) {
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

void itransport::SiteAlarmStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteAlarmStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SiteAlarmStatusStructSeq::replace(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   SiteAlarmStatusStruct *_data,
                                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteAlarmStatusStruct *itransport::SiteAlarmStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteAlarmStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteAlarmStatusStruct* itransport::SiteAlarmStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteAlarmStatusStruct*)(void*)_contents;
}

::itransport::SiteAlarmStatusStruct& itransport::SiteAlarmStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteAlarmStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteAlarmStatusStruct& itransport::SiteAlarmStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteAlarmStatusStruct *_null = 0; return (const ::itransport::SiteAlarmStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteAlarmStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteAlarmStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteAlarmStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SiteAlarmStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteAlarmStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteAlarmStatusStructSeq_AliasHelper(const itransport::SiteAlarmStatusStructSeq& _val);
    _itransport_SiteAlarmStatusStructSeq_AliasHelper(itransport::SiteAlarmStatusStructSeq *_val);
    _itransport_SiteAlarmStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteAlarmStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteAlarmStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteAlarmStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteAlarmStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteAlarmStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SiteAlarmStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteAlarmStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteAlarmStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteAlarmStatusStructSeq_AliasHelper::_itransport_SiteAlarmStatusStructSeq_AliasHelper(const itransport::SiteAlarmStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStructSeq_get()),
    _data(new itransport::SiteAlarmStatusStructSeq(_val)) {}

_itransport_SiteAlarmStatusStructSeq_AliasHelper::_itransport_SiteAlarmStatusStructSeq_AliasHelper(itransport::SiteAlarmStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStructSeq_get()), _data(_val) {}

_itransport_SiteAlarmStatusStructSeq_AliasHelper::_itransport_SiteAlarmStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteAlarmStatusStructSeq_get()),
    _data(new itransport::SiteAlarmStatusStructSeq()) {}

_itransport_SiteAlarmStatusStructSeq_AliasHelper::~_itransport_SiteAlarmStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteAlarmStatusStructSeq_AliasHelper::_helper_info = "itransport::SiteAlarmStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteAlarmStatusStructSeq& _val) {
  _a.replace(new _itransport_SiteAlarmStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteAlarmStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteAlarmStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteAlarmStatusStructSeq_AliasHelper* helper = _itransport_SiteAlarmStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteAlarmStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteAlarmStatusStruct& itransport::SiteAlarmStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteAlarmStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteAlarmStatusStruct& itransport::SiteAlarmStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteAlarmStatusStructSeq*)_ptr)[_index];
  static const itransport::SiteAlarmStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteAlarmStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteAlarmStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteAlarmStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStructSeq = _tc_SiteAlarmStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteAlarmStatusStructSeq_get() {
  if(itransport::_tc_SiteAlarmStatusStructSeq) return itransport::_tc_SiteAlarmStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SiteAlarmStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteAlarmStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteAlarmStatusStructSeq_elem,
                           _itransport_SiteAlarmStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteAlarmStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteAlarmStatusStructSeq:1.0", "SiteAlarmStatusStructSeq",
   &m__tc_SiteAlarmStatusStructSeq_elem);
  return &s__tc_SiteAlarmStatusStructSeq;
}
class  _itransport_SitePhaseStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SitePhaseStatusStruct_Helper(const itransport::SitePhaseStatusStruct& _val);
    _itransport_SitePhaseStatusStruct_Helper(itransport::SitePhaseStatusStruct *_val);
    _itransport_SitePhaseStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SitePhaseStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SitePhaseStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SitePhaseStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SitePhaseStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SitePhaseStatusStruct_Helper*)helper;
      return (_itransport_SitePhaseStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SitePhaseStatusStruct_Helper(tc);
    };

  private:
    itransport::SitePhaseStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SitePhaseStatusStruct_Helper::_itransport_SitePhaseStatusStruct_Helper(const itransport::SitePhaseStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStruct_get()),
    _data(new itransport::SitePhaseStatusStruct(_val)) {}

_itransport_SitePhaseStatusStruct_Helper::_itransport_SitePhaseStatusStruct_Helper(itransport::SitePhaseStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStruct_get()), _data(_val) {}

_itransport_SitePhaseStatusStruct_Helper::_itransport_SitePhaseStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStruct_get()),
    _data(new itransport::SitePhaseStatusStruct()) {}

_itransport_SitePhaseStatusStruct_Helper::~_itransport_SitePhaseStatusStruct_Helper() { delete _data; }

const char* _itransport_SitePhaseStatusStruct_Helper::_helper_info = "itransport::SitePhaseStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SitePhaseStatusStruct& _val) {
  _a.replace(new _itransport_SitePhaseStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SitePhaseStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SitePhaseStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SitePhaseStatusStruct_Helper* helper = _itransport_SitePhaseStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SitePhaseStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStruct = _tc_SitePhaseStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SitePhaseStatusStruct_get() {
  if(itransport::_tc_SitePhaseStatusStruct) return itransport::_tc_SitePhaseStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SitePhaseStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SitePhaseStatusStruct(4);
  m__tc_SitePhaseStatusStruct.length(4);

  m__tc_SitePhaseStatusStruct[0].name = (const char*)"siteId";
  m__tc_SitePhaseStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SitePhaseStatusStruct[1].name = (const char*)"phaseData";
  m__tc_SitePhaseStatusStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SitePhaseStatusStruct[2].name = (const char*)"phaseTimes";
  m__tc_SitePhaseStatusStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SitePhaseStatusStruct[3].name = (const char*)"phaseSts";
  m__tc_SitePhaseStatusStruct[3].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SitePhaseStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SitePhaseStatusStruct:1.0", "SitePhaseStatusStruct",
    &m__tc_SitePhaseStatusStruct);

  VISAnyHelperManager::add(&s__tc_SitePhaseStatusStruct, _itransport_SitePhaseStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SitePhaseStatusStruct = &s__tc_SitePhaseStatusStruct;
  return itransport::_tc_SitePhaseStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SitePhaseStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SitePhaseStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.phaseData;

    _strm << _s.phaseTimes;

    _strm << _s.phaseSts;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.phaseData;

    _strm >> _s.phaseTimes;

    _strm >> _s.phaseSts;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStruct*& _obj) {
  _obj = new itransport::SitePhaseStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SitePhaseStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SitePhaseStatusStruct_var& itransport::SitePhaseStatusStruct_var::operator=(itransport::SitePhaseStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SitePhaseStatusStruct_var& itransport::SitePhaseStatusStruct_var::operator=(const itransport::SitePhaseStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SitePhaseStatusStruct(*_var._ptr) : 
  (itransport::SitePhaseStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SitePhaseStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SitePhaseStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SitePhaseStatusStruct* itransport::SitePhaseStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SitePhaseStatusStruct[_nelems];
  }
  return (::itransport::SitePhaseStatusStruct *)NULL;
}

void itransport::SitePhaseStatusStructSeq::freebuf(::itransport::SitePhaseStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SitePhaseStatusStructSeq::SitePhaseStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SitePhaseStatusStructSeq::SitePhaseStatusStructSeq(::CORBA::ULong _max,
                                                               ::CORBA::ULong _len,
                                                               ::itransport::SitePhaseStatusStruct *_data,
                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SitePhaseStatusStructSeq::SitePhaseStatusStructSeq(const itransport::SitePhaseStatusStructSeq& _seq) {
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

itransport::SitePhaseStatusStructSeq::~SitePhaseStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SitePhaseStatusStructSeq& itransport::SitePhaseStatusStructSeq::operator=(const itransport::SitePhaseStatusStructSeq& _seq) {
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

void itransport::SitePhaseStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SitePhaseStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SitePhaseStatusStructSeq::replace(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   SitePhaseStatusStruct *_data,
                                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SitePhaseStatusStruct *itransport::SitePhaseStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SitePhaseStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SitePhaseStatusStruct* itransport::SitePhaseStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SitePhaseStatusStruct*)(void*)_contents;
}

::itransport::SitePhaseStatusStruct& itransport::SitePhaseStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SitePhaseStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SitePhaseStatusStruct& itransport::SitePhaseStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SitePhaseStatusStruct *_null = 0; return (const ::itransport::SitePhaseStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SitePhaseStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SitePhaseStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SitePhaseStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SitePhaseStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SitePhaseStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SitePhaseStatusStructSeq_AliasHelper(const itransport::SitePhaseStatusStructSeq& _val);
    _itransport_SitePhaseStatusStructSeq_AliasHelper(itransport::SitePhaseStatusStructSeq *_val);
    _itransport_SitePhaseStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SitePhaseStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SitePhaseStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SitePhaseStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SitePhaseStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SitePhaseStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SitePhaseStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SitePhaseStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SitePhaseStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SitePhaseStatusStructSeq_AliasHelper::_itransport_SitePhaseStatusStructSeq_AliasHelper(const itransport::SitePhaseStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStructSeq_get()),
    _data(new itransport::SitePhaseStatusStructSeq(_val)) {}

_itransport_SitePhaseStatusStructSeq_AliasHelper::_itransport_SitePhaseStatusStructSeq_AliasHelper(itransport::SitePhaseStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStructSeq_get()), _data(_val) {}

_itransport_SitePhaseStatusStructSeq_AliasHelper::_itransport_SitePhaseStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SitePhaseStatusStructSeq_get()),
    _data(new itransport::SitePhaseStatusStructSeq()) {}

_itransport_SitePhaseStatusStructSeq_AliasHelper::~_itransport_SitePhaseStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SitePhaseStatusStructSeq_AliasHelper::_helper_info = "itransport::SitePhaseStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SitePhaseStatusStructSeq& _val) {
  _a.replace(new _itransport_SitePhaseStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SitePhaseStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SitePhaseStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SitePhaseStatusStructSeq_AliasHelper* helper = _itransport_SitePhaseStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SitePhaseStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SitePhaseStatusStruct& itransport::SitePhaseStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SitePhaseStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SitePhaseStatusStruct& itransport::SitePhaseStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SitePhaseStatusStructSeq*)_ptr)[_index];
  static const itransport::SitePhaseStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePhaseStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePhaseStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SitePhaseStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStructSeq = _tc_SitePhaseStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SitePhaseStatusStructSeq_get() {
  if(itransport::_tc_SitePhaseStatusStructSeq) return itransport::_tc_SitePhaseStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SitePhaseStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SitePhaseStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SitePhaseStatusStructSeq_elem,
                           _itransport_SitePhaseStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SitePhaseStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SitePhaseStatusStructSeq:1.0", "SitePhaseStatusStructSeq",
   &m__tc_SitePhaseStatusStructSeq_elem);
  return &s__tc_SitePhaseStatusStructSeq;
}
class  _itransport_SitePlanStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SitePlanStatusStruct_Helper(const itransport::SitePlanStatusStruct& _val);
    _itransport_SitePlanStatusStruct_Helper(itransport::SitePlanStatusStruct *_val);
    _itransport_SitePlanStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SitePlanStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SitePlanStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SitePlanStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SitePlanStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SitePlanStatusStruct_Helper*)helper;
      return (_itransport_SitePlanStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SitePlanStatusStruct_Helper(tc);
    };

  private:
    itransport::SitePlanStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SitePlanStatusStruct_Helper::_itransport_SitePlanStatusStruct_Helper(const itransport::SitePlanStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStruct_get()),
    _data(new itransport::SitePlanStatusStruct(_val)) {}

_itransport_SitePlanStatusStruct_Helper::_itransport_SitePlanStatusStruct_Helper(itransport::SitePlanStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStruct_get()), _data(_val) {}

_itransport_SitePlanStatusStruct_Helper::_itransport_SitePlanStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStruct_get()),
    _data(new itransport::SitePlanStatusStruct()) {}

_itransport_SitePlanStatusStruct_Helper::~_itransport_SitePlanStatusStruct_Helper() { delete _data; }

const char* _itransport_SitePlanStatusStruct_Helper::_helper_info = "itransport::SitePlanStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SitePlanStatusStruct& _val) {
  _a.replace(new _itransport_SitePlanStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SitePlanStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SitePlanStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SitePlanStatusStruct_Helper* helper = _itransport_SitePlanStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SitePlanStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStruct = _tc_SitePlanStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SitePlanStatusStruct_get() {
  if(itransport::_tc_SitePlanStatusStruct) return itransport::_tc_SitePlanStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SitePlanStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SitePlanStatusStruct(4);
  m__tc_SitePlanStatusStruct.length(4);

  m__tc_SitePlanStatusStruct[0].name = (const char*)"siteId";
  m__tc_SitePlanStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SitePlanStatusStruct[1].name = (const char*)"planNos";
  m__tc_SitePlanStatusStruct[1].type = CORBA::_tc_octet_get();
  m__tc_SitePlanStatusStruct[2].name = (const char*)"specialFacilities";
  m__tc_SitePlanStatusStruct[2].type = CORBA::_tc_octet_get();
  m__tc_SitePlanStatusStruct[3].name = (const char*)"locks";
  m__tc_SitePlanStatusStruct[3].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SitePlanStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SitePlanStatusStruct:1.0", "SitePlanStatusStruct",
    &m__tc_SitePlanStatusStruct);

  VISAnyHelperManager::add(&s__tc_SitePlanStatusStruct, _itransport_SitePlanStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SitePlanStatusStruct = &s__tc_SitePlanStatusStruct;
  return itransport::_tc_SitePlanStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SitePlanStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SitePlanStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.planNos;

    _strm << _s.specialFacilities;

    _strm << _s.locks;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.planNos;

    _strm >> _s.specialFacilities;

    _strm >> _s.locks;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStruct*& _obj) {
  _obj = new itransport::SitePlanStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SitePlanStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SitePlanStatusStruct_var& itransport::SitePlanStatusStruct_var::operator=(itransport::SitePlanStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SitePlanStatusStruct_var& itransport::SitePlanStatusStruct_var::operator=(const itransport::SitePlanStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SitePlanStatusStruct(*_var._ptr) : 
  (itransport::SitePlanStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SitePlanStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SitePlanStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SitePlanStatusStruct* itransport::SitePlanStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SitePlanStatusStruct[_nelems];
  }
  return (::itransport::SitePlanStatusStruct *)NULL;
}

void itransport::SitePlanStatusStructSeq::freebuf(::itransport::SitePlanStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SitePlanStatusStructSeq::SitePlanStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SitePlanStatusStructSeq::SitePlanStatusStructSeq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::SitePlanStatusStruct *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SitePlanStatusStructSeq::SitePlanStatusStructSeq(const itransport::SitePlanStatusStructSeq& _seq) {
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

itransport::SitePlanStatusStructSeq::~SitePlanStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SitePlanStatusStructSeq& itransport::SitePlanStatusStructSeq::operator=(const itransport::SitePlanStatusStructSeq& _seq) {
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

void itransport::SitePlanStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SitePlanStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SitePlanStatusStructSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  SitePlanStatusStruct *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SitePlanStatusStruct *itransport::SitePlanStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SitePlanStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SitePlanStatusStruct* itransport::SitePlanStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SitePlanStatusStruct*)(void*)_contents;
}

::itransport::SitePlanStatusStruct& itransport::SitePlanStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SitePlanStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SitePlanStatusStruct& itransport::SitePlanStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SitePlanStatusStruct *_null = 0; return (const ::itransport::SitePlanStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SitePlanStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SitePlanStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SitePlanStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SitePlanStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SitePlanStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SitePlanStatusStructSeq_AliasHelper(const itransport::SitePlanStatusStructSeq& _val);
    _itransport_SitePlanStatusStructSeq_AliasHelper(itransport::SitePlanStatusStructSeq *_val);
    _itransport_SitePlanStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SitePlanStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SitePlanStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SitePlanStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SitePlanStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SitePlanStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SitePlanStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SitePlanStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SitePlanStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SitePlanStatusStructSeq_AliasHelper::_itransport_SitePlanStatusStructSeq_AliasHelper(const itransport::SitePlanStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStructSeq_get()),
    _data(new itransport::SitePlanStatusStructSeq(_val)) {}

_itransport_SitePlanStatusStructSeq_AliasHelper::_itransport_SitePlanStatusStructSeq_AliasHelper(itransport::SitePlanStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStructSeq_get()), _data(_val) {}

_itransport_SitePlanStatusStructSeq_AliasHelper::_itransport_SitePlanStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SitePlanStatusStructSeq_get()),
    _data(new itransport::SitePlanStatusStructSeq()) {}

_itransport_SitePlanStatusStructSeq_AliasHelper::~_itransport_SitePlanStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SitePlanStatusStructSeq_AliasHelper::_helper_info = "itransport::SitePlanStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SitePlanStatusStructSeq& _val) {
  _a.replace(new _itransport_SitePlanStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SitePlanStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SitePlanStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SitePlanStatusStructSeq_AliasHelper* helper = _itransport_SitePlanStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SitePlanStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SitePlanStatusStruct& itransport::SitePlanStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SitePlanStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SitePlanStatusStruct& itransport::SitePlanStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SitePlanStatusStructSeq*)_ptr)[_index];
  static const itransport::SitePlanStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SitePlanStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SitePlanStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SitePlanStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStructSeq = _tc_SitePlanStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SitePlanStatusStructSeq_get() {
  if(itransport::_tc_SitePlanStatusStructSeq) return itransport::_tc_SitePlanStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SitePlanStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SitePlanStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SitePlanStatusStructSeq_elem,
                           _itransport_SitePlanStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SitePlanStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SitePlanStatusStructSeq:1.0", "SitePlanStatusStructSeq",
   &m__tc_SitePlanStatusStructSeq_elem);
  return &s__tc_SitePlanStatusStructSeq;
}
class  _itransport_SiteFlagsStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteFlagsStatusStruct_Helper(const itransport::SiteFlagsStatusStruct& _val);
    _itransport_SiteFlagsStatusStruct_Helper(itransport::SiteFlagsStatusStruct *_val);
    _itransport_SiteFlagsStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteFlagsStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteFlagsStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteFlagsStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteFlagsStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteFlagsStatusStruct_Helper*)helper;
      return (_itransport_SiteFlagsStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteFlagsStatusStruct_Helper(tc);
    };

  private:
    itransport::SiteFlagsStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteFlagsStatusStruct_Helper::_itransport_SiteFlagsStatusStruct_Helper(const itransport::SiteFlagsStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStruct_get()),
    _data(new itransport::SiteFlagsStatusStruct(_val)) {}

_itransport_SiteFlagsStatusStruct_Helper::_itransport_SiteFlagsStatusStruct_Helper(itransport::SiteFlagsStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStruct_get()), _data(_val) {}

_itransport_SiteFlagsStatusStruct_Helper::_itransport_SiteFlagsStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStruct_get()),
    _data(new itransport::SiteFlagsStatusStruct()) {}

_itransport_SiteFlagsStatusStruct_Helper::~_itransport_SiteFlagsStatusStruct_Helper() { delete _data; }

const char* _itransport_SiteFlagsStatusStruct_Helper::_helper_info = "itransport::SiteFlagsStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteFlagsStatusStruct& _val) {
  _a.replace(new _itransport_SiteFlagsStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteFlagsStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteFlagsStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteFlagsStatusStruct_Helper* helper = _itransport_SiteFlagsStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteFlagsStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStruct = _tc_SiteFlagsStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteFlagsStatusStruct_get() {
  if(itransport::_tc_SiteFlagsStatusStruct) return itransport::_tc_SiteFlagsStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteFlagsStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteFlagsStatusStruct(5);
  m__tc_SiteFlagsStatusStruct.length(5);

  m__tc_SiteFlagsStatusStruct[0].name = (const char*)"siteId";
  m__tc_SiteFlagsStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteFlagsStatusStruct[1].name = (const char*)"xsfFlags";
  m__tc_SiteFlagsStatusStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteFlagsStatusStruct[2].name = (const char*)"mssFlags";
  m__tc_SiteFlagsStatusStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteFlagsStatusStruct[3].name = (const char*)"rsfFlags";
  m__tc_SiteFlagsStatusStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SiteFlagsStatusStruct[4].name = (const char*)"zFlags";
  m__tc_SiteFlagsStatusStruct[4].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SiteFlagsStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteFlagsStatusStruct:1.0", "SiteFlagsStatusStruct",
    &m__tc_SiteFlagsStatusStruct);

  VISAnyHelperManager::add(&s__tc_SiteFlagsStatusStruct, _itransport_SiteFlagsStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteFlagsStatusStruct = &s__tc_SiteFlagsStatusStruct;
  return itransport::_tc_SiteFlagsStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteFlagsStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteFlagsStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.xsfFlags;

    _strm << _s.mssFlags;

    _strm << _s.rsfFlags;

    _strm << _s.zFlags;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.xsfFlags;

    _strm >> _s.mssFlags;

    _strm >> _s.rsfFlags;

    _strm >> _s.zFlags;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStruct*& _obj) {
  _obj = new itransport::SiteFlagsStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteFlagsStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteFlagsStatusStruct_var& itransport::SiteFlagsStatusStruct_var::operator=(itransport::SiteFlagsStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteFlagsStatusStruct_var& itransport::SiteFlagsStatusStruct_var::operator=(const itransport::SiteFlagsStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteFlagsStatusStruct(*_var._ptr) : 
  (itransport::SiteFlagsStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteFlagsStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteFlagsStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteFlagsStatusStruct* itransport::SiteFlagsStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteFlagsStatusStruct[_nelems];
  }
  return (::itransport::SiteFlagsStatusStruct *)NULL;
}

void itransport::SiteFlagsStatusStructSeq::freebuf(::itransport::SiteFlagsStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteFlagsStatusStructSeq::SiteFlagsStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteFlagsStatusStructSeq::SiteFlagsStatusStructSeq(::CORBA::ULong _max,
                                                               ::CORBA::ULong _len,
                                                               ::itransport::SiteFlagsStatusStruct *_data,
                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteFlagsStatusStructSeq::SiteFlagsStatusStructSeq(const itransport::SiteFlagsStatusStructSeq& _seq) {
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

itransport::SiteFlagsStatusStructSeq::~SiteFlagsStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteFlagsStatusStructSeq& itransport::SiteFlagsStatusStructSeq::operator=(const itransport::SiteFlagsStatusStructSeq& _seq) {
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

void itransport::SiteFlagsStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteFlagsStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SiteFlagsStatusStructSeq::replace(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   SiteFlagsStatusStruct *_data,
                                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteFlagsStatusStruct *itransport::SiteFlagsStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteFlagsStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteFlagsStatusStruct* itransport::SiteFlagsStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteFlagsStatusStruct*)(void*)_contents;
}

::itransport::SiteFlagsStatusStruct& itransport::SiteFlagsStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteFlagsStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteFlagsStatusStruct& itransport::SiteFlagsStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteFlagsStatusStruct *_null = 0; return (const ::itransport::SiteFlagsStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteFlagsStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteFlagsStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteFlagsStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SiteFlagsStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteFlagsStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteFlagsStatusStructSeq_AliasHelper(const itransport::SiteFlagsStatusStructSeq& _val);
    _itransport_SiteFlagsStatusStructSeq_AliasHelper(itransport::SiteFlagsStatusStructSeq *_val);
    _itransport_SiteFlagsStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteFlagsStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteFlagsStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteFlagsStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteFlagsStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteFlagsStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SiteFlagsStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteFlagsStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteFlagsStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteFlagsStatusStructSeq_AliasHelper::_itransport_SiteFlagsStatusStructSeq_AliasHelper(const itransport::SiteFlagsStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStructSeq_get()),
    _data(new itransport::SiteFlagsStatusStructSeq(_val)) {}

_itransport_SiteFlagsStatusStructSeq_AliasHelper::_itransport_SiteFlagsStatusStructSeq_AliasHelper(itransport::SiteFlagsStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStructSeq_get()), _data(_val) {}

_itransport_SiteFlagsStatusStructSeq_AliasHelper::_itransport_SiteFlagsStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteFlagsStatusStructSeq_get()),
    _data(new itransport::SiteFlagsStatusStructSeq()) {}

_itransport_SiteFlagsStatusStructSeq_AliasHelper::~_itransport_SiteFlagsStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteFlagsStatusStructSeq_AliasHelper::_helper_info = "itransport::SiteFlagsStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteFlagsStatusStructSeq& _val) {
  _a.replace(new _itransport_SiteFlagsStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteFlagsStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteFlagsStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteFlagsStatusStructSeq_AliasHelper* helper = _itransport_SiteFlagsStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteFlagsStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteFlagsStatusStruct& itransport::SiteFlagsStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteFlagsStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteFlagsStatusStruct& itransport::SiteFlagsStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteFlagsStatusStructSeq*)_ptr)[_index];
  static const itransport::SiteFlagsStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFlagsStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFlagsStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteFlagsStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStructSeq = _tc_SiteFlagsStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteFlagsStatusStructSeq_get() {
  if(itransport::_tc_SiteFlagsStatusStructSeq) return itransport::_tc_SiteFlagsStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SiteFlagsStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteFlagsStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteFlagsStatusStructSeq_elem,
                           _itransport_SiteFlagsStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteFlagsStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteFlagsStatusStructSeq:1.0", "SiteFlagsStatusStructSeq",
   &m__tc_SiteFlagsStatusStructSeq_elem);
  return &s__tc_SiteFlagsStatusStructSeq;
}
class  _itransport_SiteSignalGroupStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteSignalGroupStatusStruct_Helper(const itransport::SiteSignalGroupStatusStruct& _val);
    _itransport_SiteSignalGroupStatusStruct_Helper(itransport::SiteSignalGroupStatusStruct *_val);
    _itransport_SiteSignalGroupStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSignalGroupStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSignalGroupStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSignalGroupStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSignalGroupStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSignalGroupStatusStruct_Helper*)helper;
      return (_itransport_SiteSignalGroupStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSignalGroupStatusStruct_Helper(tc);
    };

  private:
    itransport::SiteSignalGroupStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteSignalGroupStatusStruct_Helper::_itransport_SiteSignalGroupStatusStruct_Helper(const itransport::SiteSignalGroupStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStruct_get()),
    _data(new itransport::SiteSignalGroupStatusStruct(_val)) {}

_itransport_SiteSignalGroupStatusStruct_Helper::_itransport_SiteSignalGroupStatusStruct_Helper(itransport::SiteSignalGroupStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStruct_get()),
    _data(_val) {}

_itransport_SiteSignalGroupStatusStruct_Helper::_itransport_SiteSignalGroupStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStruct_get()),
    _data(new itransport::SiteSignalGroupStatusStruct()) {}

_itransport_SiteSignalGroupStatusStruct_Helper::~_itransport_SiteSignalGroupStatusStruct_Helper() { delete _data; }

const char* _itransport_SiteSignalGroupStatusStruct_Helper::_helper_info = "itransport::SiteSignalGroupStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSignalGroupStatusStruct& _val) {
  _a.replace(new _itransport_SiteSignalGroupStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSignalGroupStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSignalGroupStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSignalGroupStatusStruct_Helper* helper = _itransport_SiteSignalGroupStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSignalGroupStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStruct = _tc_SiteSignalGroupStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSignalGroupStatusStruct_get() {
  if(itransport::_tc_SiteSignalGroupStatusStruct) return itransport::_tc_SiteSignalGroupStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteSignalGroupStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteSignalGroupStatusStruct(3);
  m__tc_SiteSignalGroupStatusStruct.length(3);

  m__tc_SiteSignalGroupStatusStruct[0].name = (const char*)"siteId";
  m__tc_SiteSignalGroupStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteSignalGroupStatusStruct[1].name = (const char*)"signalGroupData";
  m__tc_SiteSignalGroupStatusStruct[1].type = CORBA::_tc_ulong_get();
  m__tc_SiteSignalGroupStatusStruct[2].name = (const char*)"phaseDemands";
  m__tc_SiteSignalGroupStatusStruct[2].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SiteSignalGroupStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteSignalGroupStatusStruct:1.0", "SiteSignalGroupStatusStruct",
    &m__tc_SiteSignalGroupStatusStruct);

  VISAnyHelperManager::add(&s__tc_SiteSignalGroupStatusStruct, _itransport_SiteSignalGroupStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteSignalGroupStatusStruct = &s__tc_SiteSignalGroupStatusStruct;
  return itransport::_tc_SiteSignalGroupStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSignalGroupStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSignalGroupStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.signalGroupData;

    _strm << _s.phaseDemands;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.signalGroupData;

    _strm >> _s.phaseDemands;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStruct*& _obj) {
  _obj = new itransport::SiteSignalGroupStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSignalGroupStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteSignalGroupStatusStruct_var& itransport::SiteSignalGroupStatusStruct_var::operator=(itransport::SiteSignalGroupStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteSignalGroupStatusStruct_var& itransport::SiteSignalGroupStatusStruct_var::operator=(const itransport::SiteSignalGroupStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteSignalGroupStatusStruct(*_var._ptr) : 
  (itransport::SiteSignalGroupStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSignalGroupStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSignalGroupStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteSignalGroupStatusStruct* itransport::SiteSignalGroupStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteSignalGroupStatusStruct[_nelems];
  }
  return (::itransport::SiteSignalGroupStatusStruct *)NULL;
}

void itransport::SiteSignalGroupStatusStructSeq::freebuf(::itransport::SiteSignalGroupStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteSignalGroupStatusStructSeq::SiteSignalGroupStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteSignalGroupStatusStructSeq::SiteSignalGroupStatusStructSeq(::CORBA::ULong _max,
                                                                           ::CORBA::ULong _len,
                                                                           ::itransport::SiteSignalGroupStatusStruct *_data,
                                                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteSignalGroupStatusStructSeq::SiteSignalGroupStatusStructSeq(const itransport::SiteSignalGroupStatusStructSeq& _seq) {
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

itransport::SiteSignalGroupStatusStructSeq::~SiteSignalGroupStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteSignalGroupStatusStructSeq& itransport::SiteSignalGroupStatusStructSeq::operator=(const itransport::SiteSignalGroupStatusStructSeq& _seq) {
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

void itransport::SiteSignalGroupStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteSignalGroupStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SiteSignalGroupStatusStructSeq::replace(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         SiteSignalGroupStatusStruct *_data,
                                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteSignalGroupStatusStruct *itransport::SiteSignalGroupStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteSignalGroupStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteSignalGroupStatusStruct* itransport::SiteSignalGroupStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteSignalGroupStatusStruct*)(void*)_contents;
}

::itransport::SiteSignalGroupStatusStruct& itransport::SiteSignalGroupStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSignalGroupStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteSignalGroupStatusStruct& itransport::SiteSignalGroupStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteSignalGroupStatusStruct *_null = 0; return (const ::itransport::SiteSignalGroupStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteSignalGroupStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteSignalGroupStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteSignalGroupStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SiteSignalGroupStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteSignalGroupStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(const itransport::SiteSignalGroupStatusStructSeq& _val);
    _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(itransport::SiteSignalGroupStatusStructSeq *_val);
    _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSignalGroupStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSignalGroupStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSignalGroupStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSignalGroupStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SiteSignalGroupStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteSignalGroupStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteSignalGroupStatusStructSeq_AliasHelper::_itransport_SiteSignalGroupStatusStructSeq_AliasHelper(const itransport::SiteSignalGroupStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStructSeq_get()),
    _data(new itransport::SiteSignalGroupStatusStructSeq(_val)) {}

_itransport_SiteSignalGroupStatusStructSeq_AliasHelper::_itransport_SiteSignalGroupStatusStructSeq_AliasHelper(itransport::SiteSignalGroupStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStructSeq_get()),
    _data(_val) {}

_itransport_SiteSignalGroupStatusStructSeq_AliasHelper::_itransport_SiteSignalGroupStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSignalGroupStatusStructSeq_get()),
    _data(new itransport::SiteSignalGroupStatusStructSeq()) {}

_itransport_SiteSignalGroupStatusStructSeq_AliasHelper::~_itransport_SiteSignalGroupStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteSignalGroupStatusStructSeq_AliasHelper::_helper_info = "itransport::SiteSignalGroupStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSignalGroupStatusStructSeq& _val) {
  _a.replace(new _itransport_SiteSignalGroupStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSignalGroupStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSignalGroupStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSignalGroupStatusStructSeq_AliasHelper* helper = _itransport_SiteSignalGroupStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSignalGroupStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteSignalGroupStatusStruct& itransport::SiteSignalGroupStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteSignalGroupStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteSignalGroupStatusStruct& itransport::SiteSignalGroupStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteSignalGroupStatusStructSeq*)_ptr)[_index];
  static const itransport::SiteSignalGroupStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSignalGroupStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSignalGroupStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSignalGroupStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStructSeq = _tc_SiteSignalGroupStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSignalGroupStatusStructSeq_get() {
  if(itransport::_tc_SiteSignalGroupStatusStructSeq) return itransport::_tc_SiteSignalGroupStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SiteSignalGroupStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteSignalGroupStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteSignalGroupStatusStructSeq_elem,
                           _itransport_SiteSignalGroupStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteSignalGroupStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteSignalGroupStatusStructSeq:1.0",
   "SiteSignalGroupStatusStructSeq",
   &m__tc_SiteSignalGroupStatusStructSeq_elem);
  return &s__tc_SiteSignalGroupStatusStructSeq;
}
class  _itransport_SiteFullStatusStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteFullStatusStruct_Helper(const itransport::SiteFullStatusStruct& _val);
    _itransport_SiteFullStatusStruct_Helper(itransport::SiteFullStatusStruct *_val);
    _itransport_SiteFullStatusStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteFullStatusStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteFullStatusStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteFullStatusStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteFullStatusStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteFullStatusStruct_Helper*)helper;
      return (_itransport_SiteFullStatusStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteFullStatusStruct_Helper(tc);
    };

  private:
    itransport::SiteFullStatusStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteFullStatusStruct_Helper::_itransport_SiteFullStatusStruct_Helper(const itransport::SiteFullStatusStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStruct_get()),
    _data(new itransport::SiteFullStatusStruct(_val)) {}

_itransport_SiteFullStatusStruct_Helper::_itransport_SiteFullStatusStruct_Helper(itransport::SiteFullStatusStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStruct_get()), _data(_val) {}

_itransport_SiteFullStatusStruct_Helper::_itransport_SiteFullStatusStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStruct_get()),
    _data(new itransport::SiteFullStatusStruct()) {}

_itransport_SiteFullStatusStruct_Helper::~_itransport_SiteFullStatusStruct_Helper() { delete _data; }

const char* _itransport_SiteFullStatusStruct_Helper::_helper_info = "itransport::SiteFullStatusStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteFullStatusStruct& _val) {
  _a.replace(new _itransport_SiteFullStatusStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteFullStatusStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteFullStatusStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteFullStatusStruct_Helper* helper = _itransport_SiteFullStatusStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteFullStatusStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStruct = _tc_SiteFullStatusStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteFullStatusStruct_get() {
  if(itransport::_tc_SiteFullStatusStruct) return itransport::_tc_SiteFullStatusStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteFullStatusStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteFullStatusStruct(16);
  m__tc_SiteFullStatusStruct.length(16);

  m__tc_SiteFullStatusStruct[0].name = (const char*)"siteId";
  m__tc_SiteFullStatusStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteFullStatusStruct[1].name = (const char*)"siteSts";
  m__tc_SiteFullStatusStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[2].name = (const char*)"almFlags";
  m__tc_SiteFullStatusStruct[2].type = CORBA::_tc_ulong_get();
  m__tc_SiteFullStatusStruct[3].name = (const char*)"detAlmFlags";
  m__tc_SiteFullStatusStruct[3].type = CORBA::_tc_ulong_get();
  m__tc_SiteFullStatusStruct[4].name = (const char*)"phaseData";
  m__tc_SiteFullStatusStruct[4].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[5].name = (const char*)"phaseTimes";
  m__tc_SiteFullStatusStruct[5].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[6].name = (const char*)"phaseSts";
  m__tc_SiteFullStatusStruct[6].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[7].name = (const char*)"planNos";
  m__tc_SiteFullStatusStruct[7].type = CORBA::_tc_octet_get();
  m__tc_SiteFullStatusStruct[8].name = (const char*)"specialFacilities";
  m__tc_SiteFullStatusStruct[8].type = CORBA::_tc_octet_get();
  m__tc_SiteFullStatusStruct[9].name = (const char*)"locks";
  m__tc_SiteFullStatusStruct[9].type = CORBA::_tc_octet_get();
  m__tc_SiteFullStatusStruct[10].name = (const char*)"xsfFlags";
  m__tc_SiteFullStatusStruct[10].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[11].name = (const char*)"mssFlags";
  m__tc_SiteFullStatusStruct[11].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[12].name = (const char*)"rsfFlags";
  m__tc_SiteFullStatusStruct[12].type = CORBA::_tc_ushort_get();
  m__tc_SiteFullStatusStruct[13].name = (const char*)"zFlags";
  m__tc_SiteFullStatusStruct[13].type = CORBA::_tc_octet_get();
  m__tc_SiteFullStatusStruct[14].name = (const char*)"signalGroupData";
  m__tc_SiteFullStatusStruct[14].type = CORBA::_tc_ulong_get();
  m__tc_SiteFullStatusStruct[15].name = (const char*)"phaseDemands";
  m__tc_SiteFullStatusStruct[15].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SiteFullStatusStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteFullStatusStruct:1.0", "SiteFullStatusStruct",
    &m__tc_SiteFullStatusStruct);

  VISAnyHelperManager::add(&s__tc_SiteFullStatusStruct, _itransport_SiteFullStatusStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteFullStatusStruct = &s__tc_SiteFullStatusStruct;
  return itransport::_tc_SiteFullStatusStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteFullStatusStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteFullStatusStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.siteSts;

    _strm << _s.almFlags;

    _strm << _s.detAlmFlags;

    _strm << _s.phaseData;

    _strm << _s.phaseTimes;

    _strm << _s.phaseSts;

    _strm << _s.planNos;

    _strm << _s.specialFacilities;

    _strm << _s.locks;

    _strm << _s.xsfFlags;

    _strm << _s.mssFlags;

    _strm << _s.rsfFlags;

    _strm << _s.zFlags;

    _strm << _s.signalGroupData;

    _strm << _s.phaseDemands;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.siteSts;

    _strm >> _s.almFlags;

    _strm >> _s.detAlmFlags;

    _strm >> _s.phaseData;

    _strm >> _s.phaseTimes;

    _strm >> _s.phaseSts;

    _strm >> _s.planNos;

    _strm >> _s.specialFacilities;

    _strm >> _s.locks;

    _strm >> _s.xsfFlags;

    _strm >> _s.mssFlags;

    _strm >> _s.rsfFlags;

    _strm >> _s.zFlags;

    _strm >> _s.signalGroupData;

    _strm >> _s.phaseDemands;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStruct*& _obj) {
  _obj = new itransport::SiteFullStatusStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteFullStatusStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteFullStatusStruct_var& itransport::SiteFullStatusStruct_var::operator=(itransport::SiteFullStatusStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteFullStatusStruct_var& itransport::SiteFullStatusStruct_var::operator=(const itransport::SiteFullStatusStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteFullStatusStruct(*_var._ptr) : 
  (itransport::SiteFullStatusStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteFullStatusStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteFullStatusStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteFullStatusStruct* itransport::SiteFullStatusStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteFullStatusStruct[_nelems];
  }
  return (::itransport::SiteFullStatusStruct *)NULL;
}

void itransport::SiteFullStatusStructSeq::freebuf(::itransport::SiteFullStatusStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteFullStatusStructSeq::SiteFullStatusStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteFullStatusStructSeq::SiteFullStatusStructSeq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::SiteFullStatusStruct *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteFullStatusStructSeq::SiteFullStatusStructSeq(const itransport::SiteFullStatusStructSeq& _seq) {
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

itransport::SiteFullStatusStructSeq::~SiteFullStatusStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteFullStatusStructSeq& itransport::SiteFullStatusStructSeq::operator=(const itransport::SiteFullStatusStructSeq& _seq) {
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

void itransport::SiteFullStatusStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteFullStatusStruct *temp = allocbuf(_newlen);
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

void itransport::SiteFullStatusStructSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  SiteFullStatusStruct *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteFullStatusStruct *itransport::SiteFullStatusStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteFullStatusStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteFullStatusStruct* itransport::SiteFullStatusStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteFullStatusStruct*)(void*)_contents;
}

::itransport::SiteFullStatusStruct& itransport::SiteFullStatusStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteFullStatusStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteFullStatusStruct& itransport::SiteFullStatusStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteFullStatusStruct *_null = 0; return (const ::itransport::SiteFullStatusStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteFullStatusStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteFullStatusStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteFullStatusStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStructSeq_ptr& _obj) {
  _obj = new itransport::SiteFullStatusStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteFullStatusStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteFullStatusStructSeq_AliasHelper(const itransport::SiteFullStatusStructSeq& _val);
    _itransport_SiteFullStatusStructSeq_AliasHelper(itransport::SiteFullStatusStructSeq *_val);
    _itransport_SiteFullStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteFullStatusStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteFullStatusStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteFullStatusStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteFullStatusStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteFullStatusStructSeq_AliasHelper*)helper;
      return (_itransport_SiteFullStatusStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteFullStatusStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteFullStatusStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteFullStatusStructSeq_AliasHelper::_itransport_SiteFullStatusStructSeq_AliasHelper(const itransport::SiteFullStatusStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStructSeq_get()),
    _data(new itransport::SiteFullStatusStructSeq(_val)) {}

_itransport_SiteFullStatusStructSeq_AliasHelper::_itransport_SiteFullStatusStructSeq_AliasHelper(itransport::SiteFullStatusStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStructSeq_get()), _data(_val) {}

_itransport_SiteFullStatusStructSeq_AliasHelper::_itransport_SiteFullStatusStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteFullStatusStructSeq_get()),
    _data(new itransport::SiteFullStatusStructSeq()) {}

_itransport_SiteFullStatusStructSeq_AliasHelper::~_itransport_SiteFullStatusStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteFullStatusStructSeq_AliasHelper::_helper_info = "itransport::SiteFullStatusStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteFullStatusStructSeq& _val) {
  _a.replace(new _itransport_SiteFullStatusStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteFullStatusStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteFullStatusStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteFullStatusStructSeq_AliasHelper* helper = _itransport_SiteFullStatusStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteFullStatusStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteFullStatusStruct& itransport::SiteFullStatusStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteFullStatusStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteFullStatusStruct& itransport::SiteFullStatusStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteFullStatusStructSeq*)_ptr)[_index];
  static const itransport::SiteFullStatusStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteFullStatusStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteFullStatusStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteFullStatusStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStructSeq = _tc_SiteFullStatusStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteFullStatusStructSeq_get() {
  if(itransport::_tc_SiteFullStatusStructSeq) return itransport::_tc_SiteFullStatusStructSeq;

  static VISBoundContentTypeCode m__tc_SiteFullStatusStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteFullStatusStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteFullStatusStructSeq_elem,
                           _itransport_SiteFullStatusStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteFullStatusStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteFullStatusStructSeq:1.0", "SiteFullStatusStructSeq",
   &m__tc_SiteFullStatusStructSeq_elem);
  return &s__tc_SiteFullStatusStructSeq;
}
class  _itransport_PhaseSplitDetailStruct_Helper : public VISAnyHelper {
  public:
    _itransport_PhaseSplitDetailStruct_Helper(const itransport::PhaseSplitDetailStruct& _val);
    _itransport_PhaseSplitDetailStruct_Helper(itransport::PhaseSplitDetailStruct *_val);
    _itransport_PhaseSplitDetailStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_PhaseSplitDetailStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_PhaseSplitDetailStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::PhaseSplitDetailStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_PhaseSplitDetailStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_PhaseSplitDetailStruct_Helper*)helper;
      return (_itransport_PhaseSplitDetailStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_PhaseSplitDetailStruct_Helper(tc);
    };

  private:
    itransport::PhaseSplitDetailStruct* _data;
    static const char* _helper_info;
};

_itransport_PhaseSplitDetailStruct_Helper::_itransport_PhaseSplitDetailStruct_Helper(const itransport::PhaseSplitDetailStruct& _val)
  : VISAnyHelper(itransport::_tc_PhaseSplitDetailStruct_get()),
    _data(new itransport::PhaseSplitDetailStruct(_val)) {}

_itransport_PhaseSplitDetailStruct_Helper::_itransport_PhaseSplitDetailStruct_Helper(itransport::PhaseSplitDetailStruct *_val)
  : VISAnyHelper(itransport::_tc_PhaseSplitDetailStruct_get()), _data(_val) {}

_itransport_PhaseSplitDetailStruct_Helper::_itransport_PhaseSplitDetailStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_PhaseSplitDetailStruct_get()),
    _data(new itransport::PhaseSplitDetailStruct()) {}

_itransport_PhaseSplitDetailStruct_Helper::~_itransport_PhaseSplitDetailStruct_Helper() { delete _data; }

const char* _itransport_PhaseSplitDetailStruct_Helper::_helper_info = "itransport::PhaseSplitDetailStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::PhaseSplitDetailStruct& _val) {
  _a.replace(new _itransport_PhaseSplitDetailStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::PhaseSplitDetailStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_PhaseSplitDetailStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_PhaseSplitDetailStruct_Helper* helper = _itransport_PhaseSplitDetailStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::PhaseSplitDetailStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_PhaseSplitDetailStruct = _tc_PhaseSplitDetailStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_PhaseSplitDetailStruct_get() {
  if(itransport::_tc_PhaseSplitDetailStruct) return itransport::_tc_PhaseSplitDetailStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/PhaseSplitDetailStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_PhaseSplitDetailStruct(4);
  m__tc_PhaseSplitDetailStruct.length(4);

  m__tc_PhaseSplitDetailStruct[0].name = (const char*)"phaseId";
  m__tc_PhaseSplitDetailStruct[0].type = CORBA::_tc_char_get();
  m__tc_PhaseSplitDetailStruct[1].name = (const char*)"splitVal";
  m__tc_PhaseSplitDetailStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_PhaseSplitDetailStruct[2].name = (const char*)"features";
  m__tc_PhaseSplitDetailStruct[2].type = CORBA::_tc_octet_get();
  m__tc_PhaseSplitDetailStruct[3].name = (const char*)"nextPhase";
  m__tc_PhaseSplitDetailStruct[3].type = CORBA::_tc_char_get();

  static VISNamedContainerTypeCode s__tc_PhaseSplitDetailStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/PhaseSplitDetailStruct:1.0", "PhaseSplitDetailStruct",
    &m__tc_PhaseSplitDetailStruct);

  VISAnyHelperManager::add(&s__tc_PhaseSplitDetailStruct, _itransport_PhaseSplitDetailStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_PhaseSplitDetailStruct = &s__tc_PhaseSplitDetailStruct;
  return itransport::_tc_PhaseSplitDetailStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::PhaseSplitDetailStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::PhaseSplitDetailStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PhaseSplitDetailStruct& _s) {
    _strm << _s.phaseId;

    _strm << _s.splitVal;

    _strm << _s.features;

    _strm << _s.nextPhase;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PhaseSplitDetailStruct& _s) {
    _strm >> _s.phaseId;

    _strm >> _s.splitVal;

    _strm >> _s.features;

    _strm >> _s.nextPhase;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PhaseSplitDetailStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PhaseSplitDetailStruct*& _obj) {
  _obj = new itransport::PhaseSplitDetailStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::PhaseSplitDetailStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::PhaseSplitDetailStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::PhaseSplitDetailStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::PhaseSplitDetailStruct_var& itransport::PhaseSplitDetailStruct_var::operator=(itransport::PhaseSplitDetailStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::PhaseSplitDetailStruct_var& itransport::PhaseSplitDetailStruct_var::operator=(const itransport::PhaseSplitDetailStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::PhaseSplitDetailStruct(*_var._ptr) : 
  (itransport::PhaseSplitDetailStruct*)NULL;
  return *this;
}
class  _itransport_CyclePlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_CyclePlanStruct_Helper(const itransport::CyclePlanStruct& _val);
    _itransport_CyclePlanStruct_Helper(itransport::CyclePlanStruct *_val);
    _itransport_CyclePlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_CyclePlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_CyclePlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::CyclePlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_CyclePlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_CyclePlanStruct_Helper*)helper;
      return (_itransport_CyclePlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_CyclePlanStruct_Helper(tc);
    };

  private:
    itransport::CyclePlanStruct* _data;
    static const char* _helper_info;
};

_itransport_CyclePlanStruct_Helper::_itransport_CyclePlanStruct_Helper(const itransport::CyclePlanStruct& _val)
  : VISAnyHelper(itransport::_tc_CyclePlanStruct_get()),
    _data(new itransport::CyclePlanStruct(_val)) {}

_itransport_CyclePlanStruct_Helper::_itransport_CyclePlanStruct_Helper(itransport::CyclePlanStruct *_val)
  : VISAnyHelper(itransport::_tc_CyclePlanStruct_get()), _data(_val) {}

_itransport_CyclePlanStruct_Helper::_itransport_CyclePlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_CyclePlanStruct_get()),
    _data(new itransport::CyclePlanStruct()) {}

_itransport_CyclePlanStruct_Helper::~_itransport_CyclePlanStruct_Helper() { delete _data; }

const char* _itransport_CyclePlanStruct_Helper::_helper_info = "itransport::CyclePlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::CyclePlanStruct& _val) {
  _a.replace(new _itransport_CyclePlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::CyclePlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_CyclePlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_CyclePlanStruct_Helper* helper = _itransport_CyclePlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::CyclePlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_CyclePlanStruct = _tc_CyclePlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_CyclePlanStruct_get() {
  if(itransport::_tc_CyclePlanStruct) return itransport::_tc_CyclePlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/CyclePlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_CyclePlanStruct(2);
  m__tc_CyclePlanStruct.length(2);

  m__tc_CyclePlanStruct[0].name = (const char*)"planNo";
  m__tc_CyclePlanStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_CyclePlanStruct[1].name = (const char*)"cl";
  m__tc_CyclePlanStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_CyclePlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/CyclePlanStruct:1.0", "CyclePlanStruct",
    &m__tc_CyclePlanStruct);

  VISAnyHelperManager::add(&s__tc_CyclePlanStruct, _itransport_CyclePlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_CyclePlanStruct = &s__tc_CyclePlanStruct;
  return itransport::_tc_CyclePlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::CyclePlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::CyclePlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStruct& _s) {
    _strm << _s.planNo;

    _strm << _s.cl;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStruct& _s) {
    _strm >> _s.planNo;

    _strm >> _s.cl;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStruct*& _obj) {
  _obj = new itransport::CyclePlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::CyclePlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::CyclePlanStruct_var& itransport::CyclePlanStruct_var::operator=(itransport::CyclePlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::CyclePlanStruct_var& itransport::CyclePlanStruct_var::operator=(const itransport::CyclePlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::CyclePlanStruct(*_var._ptr) : 
  (itransport::CyclePlanStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::CyclePlanStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::CyclePlanStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::CyclePlanStruct* itransport::CyclePlanStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::CyclePlanStruct[_nelems];
  }
  return (::itransport::CyclePlanStruct *)NULL;
}

void itransport::CyclePlanStructSeq::freebuf(::itransport::CyclePlanStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::CyclePlanStructSeq::CyclePlanStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::CyclePlanStructSeq::CyclePlanStructSeq(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   ::itransport::CyclePlanStruct *_data,
                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::CyclePlanStructSeq::CyclePlanStructSeq(const itransport::CyclePlanStructSeq& _seq) {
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

itransport::CyclePlanStructSeq::~CyclePlanStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::CyclePlanStructSeq& itransport::CyclePlanStructSeq::operator=(const itransport::CyclePlanStructSeq& _seq) {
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

void itransport::CyclePlanStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::CyclePlanStruct *temp = allocbuf(_newlen);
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

void itransport::CyclePlanStructSeq::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             CyclePlanStruct *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::CyclePlanStruct *itransport::CyclePlanStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::CyclePlanStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::CyclePlanStruct* itransport::CyclePlanStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::CyclePlanStruct*)(void*)_contents;
}

::itransport::CyclePlanStruct& itransport::CyclePlanStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::CyclePlanStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::CyclePlanStruct& itransport::CyclePlanStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::CyclePlanStruct *_null = 0; return (const ::itransport::CyclePlanStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::CyclePlanStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::CyclePlanStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::CyclePlanStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStructSeq_ptr& _obj) {
  _obj = new itransport::CyclePlanStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_CyclePlanStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_CyclePlanStructSeq_AliasHelper(const itransport::CyclePlanStructSeq& _val);
    _itransport_CyclePlanStructSeq_AliasHelper(itransport::CyclePlanStructSeq *_val);
    _itransport_CyclePlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_CyclePlanStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_CyclePlanStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::CyclePlanStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_CyclePlanStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_CyclePlanStructSeq_AliasHelper*)helper;
      return (_itransport_CyclePlanStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_CyclePlanStructSeq_AliasHelper(tc);
    };

  private:
    itransport::CyclePlanStructSeq* _data;
    static const char* _helper_info;
};

_itransport_CyclePlanStructSeq_AliasHelper::_itransport_CyclePlanStructSeq_AliasHelper(const itransport::CyclePlanStructSeq& _val)
  : VISAnyHelper(itransport::_tc_CyclePlanStructSeq_get()),
    _data(new itransport::CyclePlanStructSeq(_val)) {}

_itransport_CyclePlanStructSeq_AliasHelper::_itransport_CyclePlanStructSeq_AliasHelper(itransport::CyclePlanStructSeq *_val)
  : VISAnyHelper(itransport::_tc_CyclePlanStructSeq_get()), _data(_val) {}

_itransport_CyclePlanStructSeq_AliasHelper::_itransport_CyclePlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_CyclePlanStructSeq_get()),
    _data(new itransport::CyclePlanStructSeq()) {}

_itransport_CyclePlanStructSeq_AliasHelper::~_itransport_CyclePlanStructSeq_AliasHelper() { delete _data; }

const char* _itransport_CyclePlanStructSeq_AliasHelper::_helper_info = "itransport::CyclePlanStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::CyclePlanStructSeq& _val) {
  _a.replace(new _itransport_CyclePlanStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::CyclePlanStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_CyclePlanStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_CyclePlanStructSeq_AliasHelper* helper = _itransport_CyclePlanStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::CyclePlanStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::CyclePlanStruct& itransport::CyclePlanStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::CyclePlanStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::CyclePlanStruct& itransport::CyclePlanStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::CyclePlanStructSeq*)_ptr)[_index];
  static const itransport::CyclePlanStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::CyclePlanStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::CyclePlanStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::CyclePlanStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_CyclePlanStructSeq = _tc_CyclePlanStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_CyclePlanStructSeq_get() {
  if(itransport::_tc_CyclePlanStructSeq) return itransport::_tc_CyclePlanStructSeq;

  static VISBoundContentTypeCode m__tc_CyclePlanStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_CyclePlanStruct_get());
  VISAnyHelperManager::add(&m__tc_CyclePlanStructSeq_elem,
                           _itransport_CyclePlanStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_CyclePlanStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/CyclePlanStructSeq:1.0", "CyclePlanStructSeq",
   &m__tc_CyclePlanStructSeq_elem);
  return &s__tc_CyclePlanStructSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::PhaseSplitDetailStruct* itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::PhaseSplitDetailStruct[_nelems];
  }
  return (::itransport::PhaseSplitDetailStruct *)NULL;
}

void itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::freebuf(::itransport::PhaseSplitDetailStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct(::CORBA::ULong _max,
                                                                                                                                  ::CORBA::ULong _len,
                                                                                                                                  ::itransport::PhaseSplitDetailStruct *_data,
                                                                                                                                  ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct(const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& _seq) {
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

itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::~_VISanon_seq_0_itransport__PhaseSplitDetailStruct() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::operator=(const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& _seq) {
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

void itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::PhaseSplitDetailStruct *temp = allocbuf(_newlen);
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

void itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::replace(::CORBA::ULong _max,
                                                                                             ::CORBA::ULong _len,
                                                                                             PhaseSplitDetailStruct *_data,
                                                                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::PhaseSplitDetailStruct *itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::PhaseSplitDetailStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::PhaseSplitDetailStruct* itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::PhaseSplitDetailStruct*)(void*)_contents;
}

::itransport::PhaseSplitDetailStruct& itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::PhaseSplitDetailStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::PhaseSplitDetailStruct& itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::PhaseSplitDetailStruct *_null = 0; return (const ::itransport::PhaseSplitDetailStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::PhaseSplitDetailStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& _obj) {
  _obj = new itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct();
  _strm >> *_obj;
  return _strm;
}

::itransport::PhaseSplitDetailStruct& itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct _tmp;
  return _tmp[_index];
}

const ::itransport::PhaseSplitDetailStruct& itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct*)_ptr)[_index];
  static const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_SplitPlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SplitPlanStruct_Helper(const itransport::SplitPlanStruct& _val);
    _itransport_SplitPlanStruct_Helper(itransport::SplitPlanStruct *_val);
    _itransport_SplitPlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SplitPlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SplitPlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SplitPlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SplitPlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SplitPlanStruct_Helper*)helper;
      return (_itransport_SplitPlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SplitPlanStruct_Helper(tc);
    };

  private:
    itransport::SplitPlanStruct* _data;
    static const char* _helper_info;
};

_itransport_SplitPlanStruct_Helper::_itransport_SplitPlanStruct_Helper(const itransport::SplitPlanStruct& _val)
  : VISAnyHelper(itransport::_tc_SplitPlanStruct_get()),
    _data(new itransport::SplitPlanStruct(_val)) {}

_itransport_SplitPlanStruct_Helper::_itransport_SplitPlanStruct_Helper(itransport::SplitPlanStruct *_val)
  : VISAnyHelper(itransport::_tc_SplitPlanStruct_get()), _data(_val) {}

_itransport_SplitPlanStruct_Helper::_itransport_SplitPlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SplitPlanStruct_get()),
    _data(new itransport::SplitPlanStruct()) {}

_itransport_SplitPlanStruct_Helper::~_itransport_SplitPlanStruct_Helper() { delete _data; }

const char* _itransport_SplitPlanStruct_Helper::_helper_info = "itransport::SplitPlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SplitPlanStruct& _val) {
  _a.replace(new _itransport_SplitPlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SplitPlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SplitPlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SplitPlanStruct_Helper* helper = _itransport_SplitPlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SplitPlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SplitPlanStruct = _tc_SplitPlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SplitPlanStruct_get() {
  if(itransport::_tc_SplitPlanStruct) return itransport::_tc_SplitPlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SplitPlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_SplitPlanStruct_phaseSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_PhaseSplitDetailStruct_get());
  static VISMemberPairSequence m__tc_SplitPlanStruct(3);
  m__tc_SplitPlanStruct.length(3);

  m__tc_SplitPlanStruct[0].name = (const char*)"planNo";
  m__tc_SplitPlanStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SplitPlanStruct[1].name = (const char*)"flags";
  m__tc_SplitPlanStruct[1].type = CORBA::_tc_octet_get();
  m__tc_SplitPlanStruct[2].name = (const char*)"phaseSeq";
  m__tc_SplitPlanStruct[2].type = &m__tc_SplitPlanStruct_phaseSeq_elem;

  static VISNamedContainerTypeCode s__tc_SplitPlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SplitPlanStruct:1.0", "SplitPlanStruct",
    &m__tc_SplitPlanStruct);

  VISAnyHelperManager::add(&s__tc_SplitPlanStruct, _itransport_SplitPlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SplitPlanStruct = &s__tc_SplitPlanStruct;
  return itransport::_tc_SplitPlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SplitPlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SplitPlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct& _s) {
    _strm << _s.planNo;

    _strm << _s.flags;

    _strm << _s.phaseSeq;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct& _s) {
    _strm >> _s.planNo;

    _strm >> _s.flags;

    _strm >> _s.phaseSeq;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct*& _obj) {
  _obj = new itransport::SplitPlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SplitPlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SplitPlanStruct_var& itransport::SplitPlanStruct_var::operator=(itransport::SplitPlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SplitPlanStruct_var& itransport::SplitPlanStruct_var::operator=(const itransport::SplitPlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SplitPlanStruct(*_var._ptr) : 
  (itransport::SplitPlanStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SplitPlanStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SplitPlanStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SplitPlanStruct* itransport::SplitPlanStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SplitPlanStruct[_nelems];
  }
  return (::itransport::SplitPlanStruct *)NULL;
}

void itransport::SplitPlanStructSeq::freebuf(::itransport::SplitPlanStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SplitPlanStructSeq::SplitPlanStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SplitPlanStructSeq::SplitPlanStructSeq(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   ::itransport::SplitPlanStruct *_data,
                                                   ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SplitPlanStructSeq::SplitPlanStructSeq(const itransport::SplitPlanStructSeq& _seq) {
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

itransport::SplitPlanStructSeq::~SplitPlanStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SplitPlanStructSeq& itransport::SplitPlanStructSeq::operator=(const itransport::SplitPlanStructSeq& _seq) {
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

void itransport::SplitPlanStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SplitPlanStruct *temp = allocbuf(_newlen);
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

void itransport::SplitPlanStructSeq::replace(::CORBA::ULong _max,
                                             ::CORBA::ULong _len,
                                             SplitPlanStruct *_data,
                                             ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SplitPlanStruct *itransport::SplitPlanStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SplitPlanStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SplitPlanStruct* itransport::SplitPlanStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SplitPlanStruct*)(void*)_contents;
}

::itransport::SplitPlanStruct& itransport::SplitPlanStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SplitPlanStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SplitPlanStruct& itransport::SplitPlanStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SplitPlanStruct *_null = 0; return (const ::itransport::SplitPlanStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SplitPlanStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SplitPlanStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SplitPlanStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStructSeq_ptr& _obj) {
  _obj = new itransport::SplitPlanStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SplitPlanStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SplitPlanStructSeq_AliasHelper(const itransport::SplitPlanStructSeq& _val);
    _itransport_SplitPlanStructSeq_AliasHelper(itransport::SplitPlanStructSeq *_val);
    _itransport_SplitPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SplitPlanStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SplitPlanStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SplitPlanStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SplitPlanStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SplitPlanStructSeq_AliasHelper*)helper;
      return (_itransport_SplitPlanStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SplitPlanStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SplitPlanStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SplitPlanStructSeq_AliasHelper::_itransport_SplitPlanStructSeq_AliasHelper(const itransport::SplitPlanStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SplitPlanStructSeq_get()),
    _data(new itransport::SplitPlanStructSeq(_val)) {}

_itransport_SplitPlanStructSeq_AliasHelper::_itransport_SplitPlanStructSeq_AliasHelper(itransport::SplitPlanStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SplitPlanStructSeq_get()), _data(_val) {}

_itransport_SplitPlanStructSeq_AliasHelper::_itransport_SplitPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SplitPlanStructSeq_get()),
    _data(new itransport::SplitPlanStructSeq()) {}

_itransport_SplitPlanStructSeq_AliasHelper::~_itransport_SplitPlanStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SplitPlanStructSeq_AliasHelper::_helper_info = "itransport::SplitPlanStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SplitPlanStructSeq& _val) {
  _a.replace(new _itransport_SplitPlanStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SplitPlanStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SplitPlanStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SplitPlanStructSeq_AliasHelper* helper = _itransport_SplitPlanStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SplitPlanStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SplitPlanStruct& itransport::SplitPlanStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SplitPlanStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SplitPlanStruct& itransport::SplitPlanStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SplitPlanStructSeq*)_ptr)[_index];
  static const itransport::SplitPlanStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SplitPlanStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SplitPlanStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SplitPlanStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SplitPlanStructSeq = _tc_SplitPlanStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SplitPlanStructSeq_get() {
  if(itransport::_tc_SplitPlanStructSeq) return itransport::_tc_SplitPlanStructSeq;

  static VISBoundContentTypeCode m__tc_SplitPlanStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SplitPlanStruct_get());
  VISAnyHelperManager::add(&m__tc_SplitPlanStructSeq_elem,
                           _itransport_SplitPlanStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SplitPlanStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SplitPlanStructSeq:1.0", "SplitPlanStructSeq",
   &m__tc_SplitPlanStructSeq_elem);
  return &s__tc_SplitPlanStructSeq;
}
class  _itransport_SiteSplitPlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteSplitPlanStruct_Helper(const itransport::SiteSplitPlanStruct& _val);
    _itransport_SiteSplitPlanStruct_Helper(itransport::SiteSplitPlanStruct *_val);
    _itransport_SiteSplitPlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteSplitPlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteSplitPlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteSplitPlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteSplitPlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteSplitPlanStruct_Helper*)helper;
      return (_itransport_SiteSplitPlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteSplitPlanStruct_Helper(tc);
    };

  private:
    itransport::SiteSplitPlanStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteSplitPlanStruct_Helper::_itransport_SiteSplitPlanStruct_Helper(const itransport::SiteSplitPlanStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteSplitPlanStruct_get()),
    _data(new itransport::SiteSplitPlanStruct(_val)) {}

_itransport_SiteSplitPlanStruct_Helper::_itransport_SiteSplitPlanStruct_Helper(itransport::SiteSplitPlanStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteSplitPlanStruct_get()), _data(_val) {}

_itransport_SiteSplitPlanStruct_Helper::_itransport_SiteSplitPlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteSplitPlanStruct_get()),
    _data(new itransport::SiteSplitPlanStruct()) {}

_itransport_SiteSplitPlanStruct_Helper::~_itransport_SiteSplitPlanStruct_Helper() { delete _data; }

const char* _itransport_SiteSplitPlanStruct_Helper::_helper_info = "itransport::SiteSplitPlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteSplitPlanStruct& _val) {
  _a.replace(new _itransport_SiteSplitPlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteSplitPlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteSplitPlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteSplitPlanStruct_Helper* helper = _itransport_SiteSplitPlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteSplitPlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteSplitPlanStruct = _tc_SiteSplitPlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteSplitPlanStruct_get() {
  if(itransport::_tc_SiteSplitPlanStruct) return itransport::_tc_SiteSplitPlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteSplitPlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteSplitPlanStruct(5);
  m__tc_SiteSplitPlanStruct.length(5);

  m__tc_SiteSplitPlanStruct[0].name = (const char*)"siteNo";
  m__tc_SiteSplitPlanStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteSplitPlanStruct[1].name = (const char*)"dcl";
  m__tc_SiteSplitPlanStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteSplitPlanStruct[2].name = (const char*)"allowLateDemands";
  m__tc_SiteSplitPlanStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteSplitPlanStruct[3].name = (const char*)"lateDemandThreshold";
  m__tc_SiteSplitPlanStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SiteSplitPlanStruct[4].name = (const char*)"planSeq";
  m__tc_SiteSplitPlanStruct[4].type = ::itransport::_tc_SplitPlanStructSeq_get();

  static VISNamedContainerTypeCode s__tc_SiteSplitPlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteSplitPlanStruct:1.0", "SiteSplitPlanStruct",
    &m__tc_SiteSplitPlanStruct);

  VISAnyHelperManager::add(&s__tc_SiteSplitPlanStruct, _itransport_SiteSplitPlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteSplitPlanStruct = &s__tc_SiteSplitPlanStruct;
  return itransport::_tc_SiteSplitPlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteSplitPlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteSplitPlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSplitPlanStruct& _s) {
    _strm << _s.siteNo;

    _strm << _s.dcl;

    _strm << _s.allowLateDemands;

    _strm << _s.lateDemandThreshold;

    _strm << _s.planSeq;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSplitPlanStruct& _s) {
    _strm >> _s.siteNo;

    _strm >> _s.dcl;

    _strm >> _s.allowLateDemands;

    _strm >> _s.lateDemandThreshold;

    _strm >> _s.planSeq;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSplitPlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSplitPlanStruct*& _obj) {
  _obj = new itransport::SiteSplitPlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteSplitPlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteSplitPlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteSplitPlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteSplitPlanStruct_var& itransport::SiteSplitPlanStruct_var::operator=(itransport::SiteSplitPlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteSplitPlanStruct_var& itransport::SiteSplitPlanStruct_var::operator=(const itransport::SiteSplitPlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteSplitPlanStruct(*_var._ptr) : 
  (itransport::SiteSplitPlanStruct*)NULL;
  return *this;
}
class  _itransport_LinkPlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_LinkPlanStruct_Helper(const itransport::LinkPlanStruct& _val);
    _itransport_LinkPlanStruct_Helper(itransport::LinkPlanStruct *_val);
    _itransport_LinkPlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LinkPlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_LinkPlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LinkPlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LinkPlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LinkPlanStruct_Helper*)helper;
      return (_itransport_LinkPlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LinkPlanStruct_Helper(tc);
    };

  private:
    itransport::LinkPlanStruct* _data;
    static const char* _helper_info;
};

_itransport_LinkPlanStruct_Helper::_itransport_LinkPlanStruct_Helper(const itransport::LinkPlanStruct& _val)
  : VISAnyHelper(itransport::_tc_LinkPlanStruct_get()),
    _data(new itransport::LinkPlanStruct(_val)) {}

_itransport_LinkPlanStruct_Helper::_itransport_LinkPlanStruct_Helper(itransport::LinkPlanStruct *_val)
  : VISAnyHelper(itransport::_tc_LinkPlanStruct_get()), _data(_val) {}

_itransport_LinkPlanStruct_Helper::_itransport_LinkPlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LinkPlanStruct_get()),
    _data(new itransport::LinkPlanStruct()) {}

_itransport_LinkPlanStruct_Helper::~_itransport_LinkPlanStruct_Helper() { delete _data; }

const char* _itransport_LinkPlanStruct_Helper::_helper_info = "itransport::LinkPlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LinkPlanStruct& _val) {
  _a.replace(new _itransport_LinkPlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LinkPlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LinkPlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_LinkPlanStruct_Helper* helper = _itransport_LinkPlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LinkPlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LinkPlanStruct = _tc_LinkPlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LinkPlanStruct_get() {
  if(itransport::_tc_LinkPlanStruct) return itransport::_tc_LinkPlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/LinkPlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_LinkPlanStruct(5);
  m__tc_LinkPlanStruct.length(5);

  m__tc_LinkPlanStruct[0].name = (const char*)"PlanNo";
  m__tc_LinkPlanStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_LinkPlanStruct[1].name = (const char*)"lcl";
  m__tc_LinkPlanStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_LinkPlanStruct[2].name = (const char*)"hcl";
  m__tc_LinkPlanStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_LinkPlanStruct[3].name = (const char*)"siteId";
  m__tc_LinkPlanStruct[3].type = CORBA::_tc_long_get();
  m__tc_LinkPlanStruct[4].name = (const char*)"phaseId";
  m__tc_LinkPlanStruct[4].type = CORBA::_tc_char_get();

  static VISNamedContainerTypeCode s__tc_LinkPlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/LinkPlanStruct:1.0", "LinkPlanStruct",
    &m__tc_LinkPlanStruct);

  VISAnyHelperManager::add(&s__tc_LinkPlanStruct, _itransport_LinkPlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_LinkPlanStruct = &s__tc_LinkPlanStruct;
  return itransport::_tc_LinkPlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::LinkPlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LinkPlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStruct& _s) {
    _strm << _s.PlanNo;

    _strm << _s.lcl;

    _strm << _s.hcl;

    _strm << _s.siteId;

    _strm << _s.phaseId;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStruct& _s) {
    _strm >> _s.PlanNo;

    _strm >> _s.lcl;

    _strm >> _s.hcl;

    _strm >> _s.siteId;

    _strm >> _s.phaseId;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStruct*& _obj) {
  _obj = new itransport::LinkPlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LinkPlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::LinkPlanStruct_var& itransport::LinkPlanStruct_var::operator=(itransport::LinkPlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::LinkPlanStruct_var& itransport::LinkPlanStruct_var::operator=(const itransport::LinkPlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::LinkPlanStruct(*_var._ptr) : 
  (itransport::LinkPlanStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::LinkPlanStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::LinkPlanStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::LinkPlanStruct* itransport::LinkPlanStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::LinkPlanStruct[_nelems];
  }
  return (::itransport::LinkPlanStruct *)NULL;
}

void itransport::LinkPlanStructSeq::freebuf(::itransport::LinkPlanStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::LinkPlanStructSeq::LinkPlanStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::LinkPlanStructSeq::LinkPlanStructSeq(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 ::itransport::LinkPlanStruct *_data,
                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::LinkPlanStructSeq::LinkPlanStructSeq(const itransport::LinkPlanStructSeq& _seq) {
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

itransport::LinkPlanStructSeq::~LinkPlanStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::LinkPlanStructSeq& itransport::LinkPlanStructSeq::operator=(const itransport::LinkPlanStructSeq& _seq) {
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

void itransport::LinkPlanStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::LinkPlanStruct *temp = allocbuf(_newlen);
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

void itransport::LinkPlanStructSeq::replace(::CORBA::ULong _max,
                                            ::CORBA::ULong _len,
                                            LinkPlanStruct *_data,
                                            ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::LinkPlanStruct *itransport::LinkPlanStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::LinkPlanStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::LinkPlanStruct* itransport::LinkPlanStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::LinkPlanStruct*)(void*)_contents;
}

::itransport::LinkPlanStruct& itransport::LinkPlanStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::LinkPlanStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::LinkPlanStruct& itransport::LinkPlanStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::LinkPlanStruct *_null = 0; return (const ::itransport::LinkPlanStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::LinkPlanStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::LinkPlanStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::LinkPlanStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStructSeq_ptr& _obj) {
  _obj = new itransport::LinkPlanStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_LinkPlanStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_LinkPlanStructSeq_AliasHelper(const itransport::LinkPlanStructSeq& _val);
    _itransport_LinkPlanStructSeq_AliasHelper(itransport::LinkPlanStructSeq *_val);
    _itransport_LinkPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_LinkPlanStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_LinkPlanStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::LinkPlanStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_LinkPlanStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_LinkPlanStructSeq_AliasHelper*)helper;
      return (_itransport_LinkPlanStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_LinkPlanStructSeq_AliasHelper(tc);
    };

  private:
    itransport::LinkPlanStructSeq* _data;
    static const char* _helper_info;
};

_itransport_LinkPlanStructSeq_AliasHelper::_itransport_LinkPlanStructSeq_AliasHelper(const itransport::LinkPlanStructSeq& _val)
  : VISAnyHelper(itransport::_tc_LinkPlanStructSeq_get()),
    _data(new itransport::LinkPlanStructSeq(_val)) {}

_itransport_LinkPlanStructSeq_AliasHelper::_itransport_LinkPlanStructSeq_AliasHelper(itransport::LinkPlanStructSeq *_val)
  : VISAnyHelper(itransport::_tc_LinkPlanStructSeq_get()), _data(_val) {}

_itransport_LinkPlanStructSeq_AliasHelper::_itransport_LinkPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_LinkPlanStructSeq_get()),
    _data(new itransport::LinkPlanStructSeq()) {}

_itransport_LinkPlanStructSeq_AliasHelper::~_itransport_LinkPlanStructSeq_AliasHelper() { delete _data; }

const char* _itransport_LinkPlanStructSeq_AliasHelper::_helper_info = "itransport::LinkPlanStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::LinkPlanStructSeq& _val) {
  _a.replace(new _itransport_LinkPlanStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::LinkPlanStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_LinkPlanStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_LinkPlanStructSeq_AliasHelper* helper = _itransport_LinkPlanStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::LinkPlanStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::LinkPlanStruct& itransport::LinkPlanStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::LinkPlanStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::LinkPlanStruct& itransport::LinkPlanStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::LinkPlanStructSeq*)_ptr)[_index];
  static const itransport::LinkPlanStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::LinkPlanStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::LinkPlanStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::LinkPlanStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_LinkPlanStructSeq = _tc_LinkPlanStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_LinkPlanStructSeq_get() {
  if(itransport::_tc_LinkPlanStructSeq) return itransport::_tc_LinkPlanStructSeq;

  static VISBoundContentTypeCode m__tc_LinkPlanStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_LinkPlanStruct_get());
  VISAnyHelperManager::add(&m__tc_LinkPlanStructSeq_elem,
                           _itransport_LinkPlanStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_LinkPlanStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/LinkPlanStructSeq:1.0", "LinkPlanStructSeq",
   &m__tc_LinkPlanStructSeq_elem);
  return &s__tc_LinkPlanStructSeq;
}
class  _itransport_SSOffsetPlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SSOffsetPlanStruct_Helper(const itransport::SSOffsetPlanStruct& _val);
    _itransport_SSOffsetPlanStruct_Helper(itransport::SSOffsetPlanStruct *_val);
    _itransport_SSOffsetPlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SSOffsetPlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SSOffsetPlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SSOffsetPlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SSOffsetPlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SSOffsetPlanStruct_Helper*)helper;
      return (_itransport_SSOffsetPlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SSOffsetPlanStruct_Helper(tc);
    };

  private:
    itransport::SSOffsetPlanStruct* _data;
    static const char* _helper_info;
};

_itransport_SSOffsetPlanStruct_Helper::_itransport_SSOffsetPlanStruct_Helper(const itransport::SSOffsetPlanStruct& _val)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStruct_get()),
    _data(new itransport::SSOffsetPlanStruct(_val)) {}

_itransport_SSOffsetPlanStruct_Helper::_itransport_SSOffsetPlanStruct_Helper(itransport::SSOffsetPlanStruct *_val)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStruct_get()), _data(_val) {}

_itransport_SSOffsetPlanStruct_Helper::_itransport_SSOffsetPlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStruct_get()),
    _data(new itransport::SSOffsetPlanStruct()) {}

_itransport_SSOffsetPlanStruct_Helper::~_itransport_SSOffsetPlanStruct_Helper() { delete _data; }

const char* _itransport_SSOffsetPlanStruct_Helper::_helper_info = "itransport::SSOffsetPlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SSOffsetPlanStruct& _val) {
  _a.replace(new _itransport_SSOffsetPlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SSOffsetPlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SSOffsetPlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SSOffsetPlanStruct_Helper* helper = _itransport_SSOffsetPlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SSOffsetPlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStruct = _tc_SSOffsetPlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SSOffsetPlanStruct_get() {
  if(itransport::_tc_SSOffsetPlanStruct) return itransport::_tc_SSOffsetPlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SSOffsetPlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SSOffsetPlanStruct(4);
  m__tc_SSOffsetPlanStruct.length(4);

  m__tc_SSOffsetPlanStruct[0].name = (const char*)"planNo";
  m__tc_SSOffsetPlanStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SSOffsetPlanStruct[1].name = (const char*)"lclOffset";
  m__tc_SSOffsetPlanStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SSOffsetPlanStruct[2].name = (const char*)"hclOffset";
  m__tc_SSOffsetPlanStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SSOffsetPlanStruct[3].name = (const char*)"interpolate";
  m__tc_SSOffsetPlanStruct[3].type = CORBA::_tc_octet_get();

  static VISNamedContainerTypeCode s__tc_SSOffsetPlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SSOffsetPlanStruct:1.0", "SSOffsetPlanStruct",
    &m__tc_SSOffsetPlanStruct);

  VISAnyHelperManager::add(&s__tc_SSOffsetPlanStruct, _itransport_SSOffsetPlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SSOffsetPlanStruct = &s__tc_SSOffsetPlanStruct;
  return itransport::_tc_SSOffsetPlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SSOffsetPlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SSOffsetPlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStruct& _s) {
    _strm << _s.planNo;

    _strm << _s.lclOffset;

    _strm << _s.hclOffset;

    _strm << _s.interpolate;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStruct& _s) {
    _strm >> _s.planNo;

    _strm >> _s.lclOffset;

    _strm >> _s.hclOffset;

    _strm >> _s.interpolate;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStruct*& _obj) {
  _obj = new itransport::SSOffsetPlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SSOffsetPlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SSOffsetPlanStruct_var& itransport::SSOffsetPlanStruct_var::operator=(itransport::SSOffsetPlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SSOffsetPlanStruct_var& itransport::SSOffsetPlanStruct_var::operator=(const itransport::SSOffsetPlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SSOffsetPlanStruct(*_var._ptr) : 
  (itransport::SSOffsetPlanStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SSOffsetPlanStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SSOffsetPlanStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SSOffsetPlanStruct* itransport::SSOffsetPlanStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SSOffsetPlanStruct[_nelems];
  }
  return (::itransport::SSOffsetPlanStruct *)NULL;
}

void itransport::SSOffsetPlanStructSeq::freebuf(::itransport::SSOffsetPlanStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SSOffsetPlanStructSeq::SSOffsetPlanStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SSOffsetPlanStructSeq::SSOffsetPlanStructSeq(::CORBA::ULong _max,
                                                         ::CORBA::ULong _len,
                                                         ::itransport::SSOffsetPlanStruct *_data,
                                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SSOffsetPlanStructSeq::SSOffsetPlanStructSeq(const itransport::SSOffsetPlanStructSeq& _seq) {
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

itransport::SSOffsetPlanStructSeq::~SSOffsetPlanStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SSOffsetPlanStructSeq& itransport::SSOffsetPlanStructSeq::operator=(const itransport::SSOffsetPlanStructSeq& _seq) {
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

void itransport::SSOffsetPlanStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SSOffsetPlanStruct *temp = allocbuf(_newlen);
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

void itransport::SSOffsetPlanStructSeq::replace(::CORBA::ULong _max,
                                                ::CORBA::ULong _len,
                                                SSOffsetPlanStruct *_data,
                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SSOffsetPlanStruct *itransport::SSOffsetPlanStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SSOffsetPlanStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SSOffsetPlanStruct* itransport::SSOffsetPlanStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SSOffsetPlanStruct*)(void*)_contents;
}

::itransport::SSOffsetPlanStruct& itransport::SSOffsetPlanStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SSOffsetPlanStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SSOffsetPlanStruct& itransport::SSOffsetPlanStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SSOffsetPlanStruct *_null = 0; return (const ::itransport::SSOffsetPlanStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SSOffsetPlanStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SSOffsetPlanStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SSOffsetPlanStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStructSeq_ptr& _obj) {
  _obj = new itransport::SSOffsetPlanStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SSOffsetPlanStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SSOffsetPlanStructSeq_AliasHelper(const itransport::SSOffsetPlanStructSeq& _val);
    _itransport_SSOffsetPlanStructSeq_AliasHelper(itransport::SSOffsetPlanStructSeq *_val);
    _itransport_SSOffsetPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SSOffsetPlanStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SSOffsetPlanStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SSOffsetPlanStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SSOffsetPlanStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SSOffsetPlanStructSeq_AliasHelper*)helper;
      return (_itransport_SSOffsetPlanStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SSOffsetPlanStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SSOffsetPlanStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SSOffsetPlanStructSeq_AliasHelper::_itransport_SSOffsetPlanStructSeq_AliasHelper(const itransport::SSOffsetPlanStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStructSeq_get()),
    _data(new itransport::SSOffsetPlanStructSeq(_val)) {}

_itransport_SSOffsetPlanStructSeq_AliasHelper::_itransport_SSOffsetPlanStructSeq_AliasHelper(itransport::SSOffsetPlanStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStructSeq_get()), _data(_val) {}

_itransport_SSOffsetPlanStructSeq_AliasHelper::_itransport_SSOffsetPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SSOffsetPlanStructSeq_get()),
    _data(new itransport::SSOffsetPlanStructSeq()) {}

_itransport_SSOffsetPlanStructSeq_AliasHelper::~_itransport_SSOffsetPlanStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SSOffsetPlanStructSeq_AliasHelper::_helper_info = "itransport::SSOffsetPlanStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SSOffsetPlanStructSeq& _val) {
  _a.replace(new _itransport_SSOffsetPlanStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SSOffsetPlanStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SSOffsetPlanStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SSOffsetPlanStructSeq_AliasHelper* helper = _itransport_SSOffsetPlanStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SSOffsetPlanStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SSOffsetPlanStruct& itransport::SSOffsetPlanStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SSOffsetPlanStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SSOffsetPlanStruct& itransport::SSOffsetPlanStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SSOffsetPlanStructSeq*)_ptr)[_index];
  static const itransport::SSOffsetPlanStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SSOffsetPlanStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SSOffsetPlanStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SSOffsetPlanStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStructSeq = _tc_SSOffsetPlanStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SSOffsetPlanStructSeq_get() {
  if(itransport::_tc_SSOffsetPlanStructSeq) return itransport::_tc_SSOffsetPlanStructSeq;

  static VISBoundContentTypeCode m__tc_SSOffsetPlanStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SSOffsetPlanStruct_get());
  VISAnyHelperManager::add(&m__tc_SSOffsetPlanStructSeq_elem,
                           _itransport_SSOffsetPlanStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SSOffsetPlanStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SSOffsetPlanStructSeq:1.0", "SSOffsetPlanStructSeq",
   &m__tc_SSOffsetPlanStructSeq_elem);
  return &s__tc_SSOffsetPlanStructSeq;
}
class  _itransport_SiteOffsetPlanStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteOffsetPlanStruct_Helper(const itransport::SiteOffsetPlanStruct& _val);
    _itransport_SiteOffsetPlanStruct_Helper(itransport::SiteOffsetPlanStruct *_val);
    _itransport_SiteOffsetPlanStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteOffsetPlanStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteOffsetPlanStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteOffsetPlanStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteOffsetPlanStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteOffsetPlanStruct_Helper*)helper;
      return (_itransport_SiteOffsetPlanStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteOffsetPlanStruct_Helper(tc);
    };

  private:
    itransport::SiteOffsetPlanStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteOffsetPlanStruct_Helper::_itransport_SiteOffsetPlanStruct_Helper(const itransport::SiteOffsetPlanStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStruct_get()),
    _data(new itransport::SiteOffsetPlanStruct(_val)) {}

_itransport_SiteOffsetPlanStruct_Helper::_itransport_SiteOffsetPlanStruct_Helper(itransport::SiteOffsetPlanStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStruct_get()), _data(_val) {}

_itransport_SiteOffsetPlanStruct_Helper::_itransport_SiteOffsetPlanStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStruct_get()),
    _data(new itransport::SiteOffsetPlanStruct()) {}

_itransport_SiteOffsetPlanStruct_Helper::~_itransport_SiteOffsetPlanStruct_Helper() { delete _data; }

const char* _itransport_SiteOffsetPlanStruct_Helper::_helper_info = "itransport::SiteOffsetPlanStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteOffsetPlanStruct& _val) {
  _a.replace(new _itransport_SiteOffsetPlanStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteOffsetPlanStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteOffsetPlanStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteOffsetPlanStruct_Helper* helper = _itransport_SiteOffsetPlanStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteOffsetPlanStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStruct = _tc_SiteOffsetPlanStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteOffsetPlanStruct_get() {
  if(itransport::_tc_SiteOffsetPlanStruct) return itransport::_tc_SiteOffsetPlanStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteOffsetPlanStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteOffsetPlanStruct(8);
  m__tc_SiteOffsetPlanStruct.length(8);

  m__tc_SiteOffsetPlanStruct[0].name = (const char*)"planNo";
  m__tc_SiteOffsetPlanStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SiteOffsetPlanStruct[1].name = (const char*)"lclOffset";
  m__tc_SiteOffsetPlanStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteOffsetPlanStruct[2].name = (const char*)"hclOffset";
  m__tc_SiteOffsetPlanStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteOffsetPlanStruct[3].name = (const char*)"slaveIntersection";
  m__tc_SiteOffsetPlanStruct[3].type = CORBA::_tc_octet_get();
  m__tc_SiteOffsetPlanStruct[4].name = (const char*)"coordinatedPhase";
  m__tc_SiteOffsetPlanStruct[4].type = CORBA::_tc_char_get();
  m__tc_SiteOffsetPlanStruct[5].name = (const char*)"masterSiteId";
  m__tc_SiteOffsetPlanStruct[5].type = CORBA::_tc_long_get();
  m__tc_SiteOffsetPlanStruct[6].name = (const char*)"slaveOffset";
  m__tc_SiteOffsetPlanStruct[6].type = CORBA::_tc_ushort_get();
  m__tc_SiteOffsetPlanStruct[7].name = (const char*)"masterPhase";
  m__tc_SiteOffsetPlanStruct[7].type = CORBA::_tc_char_get();

  static VISNamedContainerTypeCode s__tc_SiteOffsetPlanStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteOffsetPlanStruct:1.0", "SiteOffsetPlanStruct",
    &m__tc_SiteOffsetPlanStruct);

  VISAnyHelperManager::add(&s__tc_SiteOffsetPlanStruct, _itransport_SiteOffsetPlanStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteOffsetPlanStruct = &s__tc_SiteOffsetPlanStruct;
  return itransport::_tc_SiteOffsetPlanStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteOffsetPlanStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteOffsetPlanStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStruct& _s) {
    _strm << _s.planNo;

    _strm << _s.lclOffset;

    _strm << _s.hclOffset;

    _strm << _s.slaveIntersection;

    _strm << _s.coordinatedPhase;

    _strm << _s.masterSiteId;

    _strm << _s.slaveOffset;

    _strm << _s.masterPhase;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStruct& _s) {
    _strm >> _s.planNo;

    _strm >> _s.lclOffset;

    _strm >> _s.hclOffset;

    _strm >> _s.slaveIntersection;

    _strm >> _s.coordinatedPhase;

    _strm >> _s.masterSiteId;

    _strm >> _s.slaveOffset;

    _strm >> _s.masterPhase;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStruct*& _obj) {
  _obj = new itransport::SiteOffsetPlanStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteOffsetPlanStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteOffsetPlanStruct_var& itransport::SiteOffsetPlanStruct_var::operator=(itransport::SiteOffsetPlanStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteOffsetPlanStruct_var& itransport::SiteOffsetPlanStruct_var::operator=(const itransport::SiteOffsetPlanStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteOffsetPlanStruct(*_var._ptr) : 
  (itransport::SiteOffsetPlanStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteOffsetPlanStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteOffsetPlanStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteOffsetPlanStruct* itransport::SiteOffsetPlanStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteOffsetPlanStruct[_nelems];
  }
  return (::itransport::SiteOffsetPlanStruct *)NULL;
}

void itransport::SiteOffsetPlanStructSeq::freebuf(::itransport::SiteOffsetPlanStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteOffsetPlanStructSeq::SiteOffsetPlanStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteOffsetPlanStructSeq::SiteOffsetPlanStructSeq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::SiteOffsetPlanStruct *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteOffsetPlanStructSeq::SiteOffsetPlanStructSeq(const itransport::SiteOffsetPlanStructSeq& _seq) {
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

itransport::SiteOffsetPlanStructSeq::~SiteOffsetPlanStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteOffsetPlanStructSeq& itransport::SiteOffsetPlanStructSeq::operator=(const itransport::SiteOffsetPlanStructSeq& _seq) {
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

void itransport::SiteOffsetPlanStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteOffsetPlanStruct *temp = allocbuf(_newlen);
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

void itransport::SiteOffsetPlanStructSeq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  SiteOffsetPlanStruct *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteOffsetPlanStruct *itransport::SiteOffsetPlanStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteOffsetPlanStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteOffsetPlanStruct* itransport::SiteOffsetPlanStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteOffsetPlanStruct*)(void*)_contents;
}

::itransport::SiteOffsetPlanStruct& itransport::SiteOffsetPlanStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteOffsetPlanStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteOffsetPlanStruct& itransport::SiteOffsetPlanStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteOffsetPlanStruct *_null = 0; return (const ::itransport::SiteOffsetPlanStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteOffsetPlanStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteOffsetPlanStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteOffsetPlanStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStructSeq_ptr& _obj) {
  _obj = new itransport::SiteOffsetPlanStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteOffsetPlanStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteOffsetPlanStructSeq_AliasHelper(const itransport::SiteOffsetPlanStructSeq& _val);
    _itransport_SiteOffsetPlanStructSeq_AliasHelper(itransport::SiteOffsetPlanStructSeq *_val);
    _itransport_SiteOffsetPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteOffsetPlanStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteOffsetPlanStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteOffsetPlanStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteOffsetPlanStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteOffsetPlanStructSeq_AliasHelper*)helper;
      return (_itransport_SiteOffsetPlanStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteOffsetPlanStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteOffsetPlanStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteOffsetPlanStructSeq_AliasHelper::_itransport_SiteOffsetPlanStructSeq_AliasHelper(const itransport::SiteOffsetPlanStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStructSeq_get()),
    _data(new itransport::SiteOffsetPlanStructSeq(_val)) {}

_itransport_SiteOffsetPlanStructSeq_AliasHelper::_itransport_SiteOffsetPlanStructSeq_AliasHelper(itransport::SiteOffsetPlanStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStructSeq_get()), _data(_val) {}

_itransport_SiteOffsetPlanStructSeq_AliasHelper::_itransport_SiteOffsetPlanStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteOffsetPlanStructSeq_get()),
    _data(new itransport::SiteOffsetPlanStructSeq()) {}

_itransport_SiteOffsetPlanStructSeq_AliasHelper::~_itransport_SiteOffsetPlanStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteOffsetPlanStructSeq_AliasHelper::_helper_info = "itransport::SiteOffsetPlanStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteOffsetPlanStructSeq& _val) {
  _a.replace(new _itransport_SiteOffsetPlanStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteOffsetPlanStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteOffsetPlanStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteOffsetPlanStructSeq_AliasHelper* helper = _itransport_SiteOffsetPlanStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteOffsetPlanStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteOffsetPlanStruct& itransport::SiteOffsetPlanStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteOffsetPlanStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteOffsetPlanStruct& itransport::SiteOffsetPlanStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteOffsetPlanStructSeq*)_ptr)[_index];
  static const itransport::SiteOffsetPlanStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteOffsetPlanStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteOffsetPlanStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteOffsetPlanStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStructSeq = _tc_SiteOffsetPlanStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteOffsetPlanStructSeq_get() {
  if(itransport::_tc_SiteOffsetPlanStructSeq) return itransport::_tc_SiteOffsetPlanStructSeq;

  static VISBoundContentTypeCode m__tc_SiteOffsetPlanStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteOffsetPlanStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteOffsetPlanStructSeq_elem,
                           _itransport_SiteOffsetPlanStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteOffsetPlanStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteOffsetPlanStructSeq:1.0", "SiteOffsetPlanStructSeq",
   &m__tc_SiteOffsetPlanStructSeq_elem);
  return &s__tc_SiteOffsetPlanStructSeq;
}
class  _itransport_SIDetStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SIDetStruct_Helper(const itransport::SIDetStruct& _val);
    _itransport_SIDetStruct_Helper(itransport::SIDetStruct *_val);
    _itransport_SIDetStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SIDetStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SIDetStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SIDetStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SIDetStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SIDetStruct_Helper*)helper;
      return (_itransport_SIDetStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SIDetStruct_Helper(tc);
    };

  private:
    itransport::SIDetStruct* _data;
    static const char* _helper_info;
};

_itransport_SIDetStruct_Helper::_itransport_SIDetStruct_Helper(const itransport::SIDetStruct& _val)
  : VISAnyHelper(itransport::_tc_SIDetStruct_get()),
    _data(new itransport::SIDetStruct(_val)) {}

_itransport_SIDetStruct_Helper::_itransport_SIDetStruct_Helper(itransport::SIDetStruct *_val)
  : VISAnyHelper(itransport::_tc_SIDetStruct_get()), _data(_val) {}

_itransport_SIDetStruct_Helper::_itransport_SIDetStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SIDetStruct_get()),
    _data(new itransport::SIDetStruct()) {}

_itransport_SIDetStruct_Helper::~_itransport_SIDetStruct_Helper() { delete _data; }

const char* _itransport_SIDetStruct_Helper::_helper_info = "itransport::SIDetStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SIDetStruct& _val) {
  _a.replace(new _itransport_SIDetStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SIDetStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SIDetStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SIDetStruct_Helper* helper = _itransport_SIDetStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SIDetStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SIDetStruct = _tc_SIDetStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SIDetStruct_get() {
  if(itransport::_tc_SIDetStruct) return itransport::_tc_SIDetStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SIDetStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SIDetStruct(3);
  m__tc_SIDetStruct.length(3);

  m__tc_SIDetStruct[0].name = (const char*)"siNo";
  m__tc_SIDetStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SIDetStruct[1].name = (const char*)"siteId";
  m__tc_SIDetStruct[1].type = CORBA::_tc_long_get();
  m__tc_SIDetStruct[2].name = (const char*)"detMask";
  m__tc_SIDetStruct[2].type = CORBA::_tc_ulong_get();

  static VISNamedContainerTypeCode s__tc_SIDetStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SIDetStruct:1.0", "SIDetStruct",
    &m__tc_SIDetStruct);

  VISAnyHelperManager::add(&s__tc_SIDetStruct, _itransport_SIDetStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SIDetStruct = &s__tc_SIDetStruct;
  return itransport::_tc_SIDetStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SIDetStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SIDetStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStruct& _s) {
    _strm << _s.siNo;

    _strm << _s.siteId;

    _strm << _s.detMask;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStruct& _s) {
    _strm >> _s.siNo;

    _strm >> _s.siteId;

    _strm >> _s.detMask;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStruct*& _obj) {
  _obj = new itransport::SIDetStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SIDetStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SIDetStruct_var& itransport::SIDetStruct_var::operator=(itransport::SIDetStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SIDetStruct_var& itransport::SIDetStruct_var::operator=(const itransport::SIDetStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SIDetStruct(*_var._ptr) : 
  (itransport::SIDetStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SIDetStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SIDetStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SIDetStruct* itransport::SIDetStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SIDetStruct[_nelems];
  }
  return (::itransport::SIDetStruct *)NULL;
}

void itransport::SIDetStructSeq::freebuf(::itransport::SIDetStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SIDetStructSeq::SIDetStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SIDetStructSeq::SIDetStructSeq(::CORBA::ULong _max,
                                           ::CORBA::ULong _len,
                                           ::itransport::SIDetStruct *_data,
                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SIDetStructSeq::SIDetStructSeq(const itransport::SIDetStructSeq& _seq) {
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

itransport::SIDetStructSeq::~SIDetStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SIDetStructSeq& itransport::SIDetStructSeq::operator=(const itransport::SIDetStructSeq& _seq) {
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

void itransport::SIDetStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SIDetStruct *temp = allocbuf(_newlen);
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

void itransport::SIDetStructSeq::replace(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         SIDetStruct *_data,
                                         ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SIDetStruct *itransport::SIDetStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SIDetStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SIDetStruct* itransport::SIDetStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SIDetStruct*)(void*)_contents;
}

::itransport::SIDetStruct& itransport::SIDetStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SIDetStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SIDetStruct& itransport::SIDetStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SIDetStruct *_null = 0; return (const ::itransport::SIDetStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SIDetStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SIDetStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SIDetStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStructSeq_ptr& _obj) {
  _obj = new itransport::SIDetStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SIDetStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SIDetStructSeq_AliasHelper(const itransport::SIDetStructSeq& _val);
    _itransport_SIDetStructSeq_AliasHelper(itransport::SIDetStructSeq *_val);
    _itransport_SIDetStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SIDetStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SIDetStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SIDetStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SIDetStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SIDetStructSeq_AliasHelper*)helper;
      return (_itransport_SIDetStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SIDetStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SIDetStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SIDetStructSeq_AliasHelper::_itransport_SIDetStructSeq_AliasHelper(const itransport::SIDetStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SIDetStructSeq_get()),
    _data(new itransport::SIDetStructSeq(_val)) {}

_itransport_SIDetStructSeq_AliasHelper::_itransport_SIDetStructSeq_AliasHelper(itransport::SIDetStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SIDetStructSeq_get()), _data(_val) {}

_itransport_SIDetStructSeq_AliasHelper::_itransport_SIDetStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SIDetStructSeq_get()),
    _data(new itransport::SIDetStructSeq()) {}

_itransport_SIDetStructSeq_AliasHelper::~_itransport_SIDetStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SIDetStructSeq_AliasHelper::_helper_info = "itransport::SIDetStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SIDetStructSeq& _val) {
  _a.replace(new _itransport_SIDetStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SIDetStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SIDetStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SIDetStructSeq_AliasHelper* helper = _itransport_SIDetStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SIDetStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SIDetStruct& itransport::SIDetStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SIDetStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SIDetStruct& itransport::SIDetStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SIDetStructSeq*)_ptr)[_index];
  static const itransport::SIDetStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SIDetStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SIDetStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SIDetStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SIDetStructSeq = _tc_SIDetStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SIDetStructSeq_get() {
  if(itransport::_tc_SIDetStructSeq) return itransport::_tc_SIDetStructSeq;

  static VISBoundContentTypeCode m__tc_SIDetStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SIDetStruct_get());
  VISAnyHelperManager::add(&m__tc_SIDetStructSeq_elem,
                           _itransport_SIDetStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SIDetStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SIDetStructSeq:1.0", "SIDetStructSeq",
   &m__tc_SIDetStructSeq_elem);
  return &s__tc_SIDetStructSeq;
}
class  _itransport_SASIStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SASIStruct_Helper(const itransport::SASIStruct& _val);
    _itransport_SASIStruct_Helper(itransport::SASIStruct *_val);
    _itransport_SASIStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SASIStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SASIStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SASIStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SASIStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SASIStruct_Helper*)helper;
      return (_itransport_SASIStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SASIStruct_Helper(tc);
    };

  private:
    itransport::SASIStruct* _data;
    static const char* _helper_info;
};

_itransport_SASIStruct_Helper::_itransport_SASIStruct_Helper(const itransport::SASIStruct& _val)
  : VISAnyHelper(itransport::_tc_SASIStruct_get()),
    _data(new itransport::SASIStruct(_val)) {}

_itransport_SASIStruct_Helper::_itransport_SASIStruct_Helper(itransport::SASIStruct *_val)
  : VISAnyHelper(itransport::_tc_SASIStruct_get()), _data(_val) {}

_itransport_SASIStruct_Helper::_itransport_SASIStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SASIStruct_get()),
    _data(new itransport::SASIStruct()) {}

_itransport_SASIStruct_Helper::~_itransport_SASIStruct_Helper() { delete _data; }

const char* _itransport_SASIStruct_Helper::_helper_info = "itransport::SASIStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SASIStruct& _val) {
  _a.replace(new _itransport_SASIStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SASIStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SASIStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SASIStruct_Helper* helper = _itransport_SASIStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SASIStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SASIStruct = _tc_SASIStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SASIStruct_get() {
  if(itransport::_tc_SASIStruct) return itransport::_tc_SASIStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SASIStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SASIStruct(2);
  m__tc_SASIStruct.length(2);

  m__tc_SASIStruct[0].name = (const char*)"saNo";
  m__tc_SASIStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SASIStruct[1].name = (const char*)"siNo";
  m__tc_SASIStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SASIStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SASIStruct:1.0", "SASIStruct",
    &m__tc_SASIStruct);

  VISAnyHelperManager::add(&s__tc_SASIStruct, _itransport_SASIStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SASIStruct = &s__tc_SASIStruct;
  return itransport::_tc_SASIStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SASIStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SASIStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStruct& _s) {
    _strm << _s.saNo;

    _strm << _s.siNo;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStruct& _s) {
    _strm >> _s.saNo;

    _strm >> _s.siNo;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStruct*& _obj) {
  _obj = new itransport::SASIStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SASIStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SASIStruct_var& itransport::SASIStruct_var::operator=(itransport::SASIStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SASIStruct_var& itransport::SASIStruct_var::operator=(const itransport::SASIStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SASIStruct(*_var._ptr) : 
  (itransport::SASIStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SASIStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SASIStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SASIStruct* itransport::SASIStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SASIStruct[_nelems];
  }
  return (::itransport::SASIStruct *)NULL;
}

void itransport::SASIStructSeq::freebuf(::itransport::SASIStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SASIStructSeq::SASIStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SASIStructSeq::SASIStructSeq(::CORBA::ULong _max,
                                         ::CORBA::ULong _len,
                                         ::itransport::SASIStruct *_data,
                                         ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SASIStructSeq::SASIStructSeq(const itransport::SASIStructSeq& _seq) {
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

itransport::SASIStructSeq::~SASIStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SASIStructSeq& itransport::SASIStructSeq::operator=(const itransport::SASIStructSeq& _seq) {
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

void itransport::SASIStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SASIStruct *temp = allocbuf(_newlen);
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

void itransport::SASIStructSeq::replace(::CORBA::ULong _max,
                                        ::CORBA::ULong _len,
                                        SASIStruct *_data,
                                        ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SASIStruct *itransport::SASIStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SASIStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SASIStruct* itransport::SASIStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SASIStruct*)(void*)_contents;
}

::itransport::SASIStruct& itransport::SASIStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SASIStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SASIStruct& itransport::SASIStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SASIStruct *_null = 0; return (const ::itransport::SASIStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SASIStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SASIStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SASIStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStructSeq_ptr& _obj) {
  _obj = new itransport::SASIStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SASIStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SASIStructSeq_AliasHelper(const itransport::SASIStructSeq& _val);
    _itransport_SASIStructSeq_AliasHelper(itransport::SASIStructSeq *_val);
    _itransport_SASIStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SASIStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SASIStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SASIStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SASIStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SASIStructSeq_AliasHelper*)helper;
      return (_itransport_SASIStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SASIStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SASIStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SASIStructSeq_AliasHelper::_itransport_SASIStructSeq_AliasHelper(const itransport::SASIStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SASIStructSeq_get()),
    _data(new itransport::SASIStructSeq(_val)) {}

_itransport_SASIStructSeq_AliasHelper::_itransport_SASIStructSeq_AliasHelper(itransport::SASIStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SASIStructSeq_get()), _data(_val) {}

_itransport_SASIStructSeq_AliasHelper::_itransport_SASIStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SASIStructSeq_get()),
    _data(new itransport::SASIStructSeq()) {}

_itransport_SASIStructSeq_AliasHelper::~_itransport_SASIStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SASIStructSeq_AliasHelper::_helper_info = "itransport::SASIStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SASIStructSeq& _val) {
  _a.replace(new _itransport_SASIStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SASIStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SASIStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SASIStructSeq_AliasHelper* helper = _itransport_SASIStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SASIStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SASIStruct& itransport::SASIStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SASIStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SASIStruct& itransport::SASIStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SASIStructSeq*)_ptr)[_index];
  static const itransport::SASIStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SASIStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SASIStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SASIStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SASIStructSeq = _tc_SASIStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SASIStructSeq_get() {
  if(itransport::_tc_SASIStructSeq) return itransport::_tc_SASIStructSeq;

  static VISBoundContentTypeCode m__tc_SASIStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SASIStruct_get());
  VISAnyHelperManager::add(&m__tc_SASIStructSeq_elem,
                           _itransport_SASIStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SASIStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/SASIStructSeq:1.0",
   "SASIStructSeq", &m__tc_SASIStructSeq_elem);
  return &s__tc_SASIStructSeq;
}
class  _itransport_UCDStruct_Helper : public VISAnyHelper {
  public:
    _itransport_UCDStruct_Helper(const itransport::UCDStruct& _val);
    _itransport_UCDStruct_Helper(itransport::UCDStruct *_val);
    _itransport_UCDStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UCDStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_UCDStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UCDStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UCDStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UCDStruct_Helper*)helper;
      return (_itransport_UCDStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UCDStruct_Helper(tc);
    };

  private:
    itransport::UCDStruct* _data;
    static const char* _helper_info;
};

_itransport_UCDStruct_Helper::_itransport_UCDStruct_Helper(const itransport::UCDStruct& _val)
  : VISAnyHelper(itransport::_tc_UCDStruct_get()),
    _data(new itransport::UCDStruct(_val)) {}

_itransport_UCDStruct_Helper::_itransport_UCDStruct_Helper(itransport::UCDStruct *_val)
  : VISAnyHelper(itransport::_tc_UCDStruct_get()), _data(_val) {}

_itransport_UCDStruct_Helper::_itransport_UCDStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UCDStruct_get()),
    _data(new itransport::UCDStruct()) {}

_itransport_UCDStruct_Helper::~_itransport_UCDStruct_Helper() { delete _data; }

const char* _itransport_UCDStruct_Helper::_helper_info = "itransport::UCDStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UCDStruct& _val) {
  _a.replace(new _itransport_UCDStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UCDStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UCDStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_UCDStruct_Helper* helper = _itransport_UCDStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UCDStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UCDStruct = _tc_UCDStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UCDStruct_get() {
  if(itransport::_tc_UCDStruct) return itransport::_tc_UCDStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/UCDStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_UCDStruct(7);
  m__tc_UCDStruct.length(7);

  m__tc_UCDStruct[0].name = (const char*)"ssNo";
  m__tc_UCDStruct[0].type = CORBA::_tc_octet_get();
  m__tc_UCDStruct[1].name = (const char*)"saNo";
  m__tc_UCDStruct[1].type = CORBA::_tc_octet_get();
  m__tc_UCDStruct[2].name = (const char*)"siteId";
  m__tc_UCDStruct[2].type = CORBA::_tc_long_get();
  m__tc_UCDStruct[3].name = (const char*)"direction";
  m__tc_UCDStruct[3].type = CORBA::_tc_char_get();
  m__tc_UCDStruct[4].name = (const char*)"duration";
  m__tc_UCDStruct[4].type = CORBA::_tc_octet_get();
  m__tc_UCDStruct[5].name = (const char*)"minuteFlags";
  m__tc_UCDStruct[5].type = CORBA::_tc_ulong_get();
  m__tc_UCDStruct[6].name = (const char*)"linkId";
  m__tc_UCDStruct[6].type = CORBA::_tc_ulong_get();

  static VISNamedContainerTypeCode s__tc_UCDStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/UCDStruct:1.0", "UCDStruct",
    &m__tc_UCDStruct);

  VISAnyHelperManager::add(&s__tc_UCDStruct, _itransport_UCDStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_UCDStruct = &s__tc_UCDStruct;
  return itransport::_tc_UCDStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::UCDStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UCDStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStruct& _s) {
    _strm << _s.ssNo;

    _strm << _s.saNo;

    _strm << _s.siteId;

    _strm << _s.direction;

    _strm << _s.duration;

    _strm << _s.minuteFlags;

    _strm << _s.linkId;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStruct& _s) {
    _strm >> _s.ssNo;

    _strm >> _s.saNo;

    _strm >> _s.siteId;

    _strm >> _s.direction;

    _strm >> _s.duration;

    _strm >> _s.minuteFlags;

    _strm >> _s.linkId;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStruct*& _obj) {
  _obj = new itransport::UCDStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UCDStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::UCDStruct_var& itransport::UCDStruct_var::operator=(itransport::UCDStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::UCDStruct_var& itransport::UCDStruct_var::operator=(const itransport::UCDStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::UCDStruct(*_var._ptr) : 
  (itransport::UCDStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::UCDStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::UCDStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::UCDStruct* itransport::UCDStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::UCDStruct[_nelems];
  }
  return (::itransport::UCDStruct *)NULL;
}

void itransport::UCDStructSeq::freebuf(::itransport::UCDStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::UCDStructSeq::UCDStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::UCDStructSeq::UCDStructSeq(::CORBA::ULong _max,
                                       ::CORBA::ULong _len,
                                       ::itransport::UCDStruct *_data,
                                       ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::UCDStructSeq::UCDStructSeq(const itransport::UCDStructSeq& _seq) {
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

itransport::UCDStructSeq::~UCDStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::UCDStructSeq& itransport::UCDStructSeq::operator=(const itransport::UCDStructSeq& _seq) {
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

void itransport::UCDStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::UCDStruct *temp = allocbuf(_newlen);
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

void itransport::UCDStructSeq::replace(::CORBA::ULong _max,
                                       ::CORBA::ULong _len, UCDStruct *_data,
                                       ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::UCDStruct *itransport::UCDStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::UCDStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::UCDStruct* itransport::UCDStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::UCDStruct*)(void*)_contents;
}

::itransport::UCDStruct& itransport::UCDStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UCDStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::UCDStruct& itransport::UCDStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UCDStruct *_null = 0; return (const ::itransport::UCDStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::UCDStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::UCDStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::UCDStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStructSeq_ptr& _obj) {
  _obj = new itransport::UCDStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_UCDStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_UCDStructSeq_AliasHelper(const itransport::UCDStructSeq& _val);
    _itransport_UCDStructSeq_AliasHelper(itransport::UCDStructSeq *_val);
    _itransport_UCDStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_UCDStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_UCDStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::UCDStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_UCDStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_UCDStructSeq_AliasHelper*)helper;
      return (_itransport_UCDStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_UCDStructSeq_AliasHelper(tc);
    };

  private:
    itransport::UCDStructSeq* _data;
    static const char* _helper_info;
};

_itransport_UCDStructSeq_AliasHelper::_itransport_UCDStructSeq_AliasHelper(const itransport::UCDStructSeq& _val)
  : VISAnyHelper(itransport::_tc_UCDStructSeq_get()),
    _data(new itransport::UCDStructSeq(_val)) {}

_itransport_UCDStructSeq_AliasHelper::_itransport_UCDStructSeq_AliasHelper(itransport::UCDStructSeq *_val)
  : VISAnyHelper(itransport::_tc_UCDStructSeq_get()), _data(_val) {}

_itransport_UCDStructSeq_AliasHelper::_itransport_UCDStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_UCDStructSeq_get()),
    _data(new itransport::UCDStructSeq()) {}

_itransport_UCDStructSeq_AliasHelper::~_itransport_UCDStructSeq_AliasHelper() { delete _data; }

const char* _itransport_UCDStructSeq_AliasHelper::_helper_info = "itransport::UCDStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::UCDStructSeq& _val) {
  _a.replace(new _itransport_UCDStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::UCDStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_UCDStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_UCDStructSeq_AliasHelper* helper = _itransport_UCDStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::UCDStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::UCDStruct& itransport::UCDStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::UCDStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::UCDStruct& itransport::UCDStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::UCDStructSeq*)_ptr)[_index];
  static const itransport::UCDStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::UCDStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::UCDStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::UCDStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_UCDStructSeq = _tc_UCDStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_UCDStructSeq_get() {
  if(itransport::_tc_UCDStructSeq) return itransport::_tc_UCDStructSeq;

  static VISBoundContentTypeCode m__tc_UCDStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_UCDStruct_get());
  VISAnyHelperManager::add(&m__tc_UCDStructSeq_elem,
                           _itransport_UCDStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_UCDStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/UCDStructSeq:1.0",
   "UCDStructSeq", &m__tc_UCDStructSeq_elem);
  return &s__tc_UCDStructSeq;
}
class  _itransport_Traffic_Alert_GLIDE_Helper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_GLIDE_Helper(const itransport::Traffic_Alert_GLIDE& _val);
    _itransport_Traffic_Alert_GLIDE_Helper(itransport::Traffic_Alert_GLIDE *_val);
    _itransport_Traffic_Alert_GLIDE_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_GLIDE_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_GLIDE_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_GLIDE); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_GLIDE_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_GLIDE_Helper*)helper;
      return (_itransport_Traffic_Alert_GLIDE_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_GLIDE_Helper(tc);
    };

  private:
    itransport::Traffic_Alert_GLIDE* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_GLIDE_Helper::_itransport_Traffic_Alert_GLIDE_Helper(const itransport::Traffic_Alert_GLIDE& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_get()),
    _data(new itransport::Traffic_Alert_GLIDE(_val)) {}

_itransport_Traffic_Alert_GLIDE_Helper::_itransport_Traffic_Alert_GLIDE_Helper(itransport::Traffic_Alert_GLIDE *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_get()), _data(_val) {}

_itransport_Traffic_Alert_GLIDE_Helper::_itransport_Traffic_Alert_GLIDE_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_get()),
    _data(new itransport::Traffic_Alert_GLIDE()) {}

_itransport_Traffic_Alert_GLIDE_Helper::~_itransport_Traffic_Alert_GLIDE_Helper() { delete _data; }

const char* _itransport_Traffic_Alert_GLIDE_Helper::_helper_info = "itransport::Traffic_Alert_GLIDE";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_GLIDE& _val) {
  _a.replace(new _itransport_Traffic_Alert_GLIDE_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_GLIDE& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_GLIDE_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_GLIDE_Helper* helper = _itransport_Traffic_Alert_GLIDE_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_GLIDE*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE = _tc_Traffic_Alert_GLIDE_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_GLIDE_get() {
  if(itransport::_tc_Traffic_Alert_GLIDE) return itransport::_tc_Traffic_Alert_GLIDE;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/Traffic_Alert_GLIDE:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_Traffic_Alert_GLIDE(15);
  m__tc_Traffic_Alert_GLIDE.length(15);

  m__tc_Traffic_Alert_GLIDE[0].name = (const char*)"alert_id";
  m__tc_Traffic_Alert_GLIDE[0].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_GLIDE[1].name = (const char*)"userId";
  m__tc_Traffic_Alert_GLIDE[1].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_GLIDE[2].name = (const char*)"detectDate";
  m__tc_Traffic_Alert_GLIDE[2].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_GLIDE[3].name = (const char*)"zoneId";
  m__tc_Traffic_Alert_GLIDE[3].type = CORBA::_tc_octet_get();
  m__tc_Traffic_Alert_GLIDE[4].name = (const char*)"ackDate";
  m__tc_Traffic_Alert_GLIDE[4].type = CORBA::_tc_longlong_get();
  m__tc_Traffic_Alert_GLIDE[5].name = (const char*)"region_Name";
  m__tc_Traffic_Alert_GLIDE[5].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_GLIDE[6].name = (const char*)"ss_No";
  m__tc_Traffic_Alert_GLIDE[6].type = CORBA::_tc_short_get();
  m__tc_Traffic_Alert_GLIDE[7].name = (const char*)"sa_No";
  m__tc_Traffic_Alert_GLIDE[7].type = CORBA::_tc_short_get();
  m__tc_Traffic_Alert_GLIDE[8].name = (const char*)"site_Id";
  m__tc_Traffic_Alert_GLIDE[8].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_GLIDE[9].name = (const char*)"dir";
  m__tc_Traffic_Alert_GLIDE[9].type = CORBA::_tc_char_get();
  m__tc_Traffic_Alert_GLIDE[10].name = (const char*)"duration";
  m__tc_Traffic_Alert_GLIDE[10].type = CORBA::_tc_short_get();
  m__tc_Traffic_Alert_GLIDE[11].name = (const char*)"minutes_Flag";
  m__tc_Traffic_Alert_GLIDE[11].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_GLIDE[12].name = (const char*)"link_id";
  m__tc_Traffic_Alert_GLIDE[12].type = CORBA::_tc_long_get();
  m__tc_Traffic_Alert_GLIDE[13].name = (const char*)"roadname";
  m__tc_Traffic_Alert_GLIDE[13].type = CORBA::_tc_string_get();
  m__tc_Traffic_Alert_GLIDE[14].name = (const char*)"qualif";
  m__tc_Traffic_Alert_GLIDE[14].type = CORBA::_tc_char_get();

  static VISNamedContainerTypeCode s__tc_Traffic_Alert_GLIDE(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/Traffic_Alert_GLIDE:1.0", "Traffic_Alert_GLIDE",
    &m__tc_Traffic_Alert_GLIDE);

  VISAnyHelperManager::add(&s__tc_Traffic_Alert_GLIDE, _itransport_Traffic_Alert_GLIDE_Helper::factory);

  s_init = 0;
  itransport::_tc_Traffic_Alert_GLIDE = &s__tc_Traffic_Alert_GLIDE;
  return itransport::_tc_Traffic_Alert_GLIDE;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_GLIDE::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_GLIDE::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE& _s) {
    _strm << _s.alert_id;

    _strm << _s.userId;

    _strm << _s.detectDate;

    _strm << _s.zoneId;

    _strm << _s.ackDate;

    _strm << _s.region_Name;

    _strm << _s.ss_No;

    _strm << _s.sa_No;

    _strm << _s.site_Id;

    _strm << _s.dir;

    _strm << _s.duration;

    _strm << _s.minutes_Flag;

    _strm << _s.link_id;

    _strm << _s.roadname;

    _strm << _s.qualif;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE& _s) {
    _strm >> _s.alert_id;

    _strm >> _s.userId;

    _strm >> _s.detectDate;

    _strm >> _s.zoneId;

    _strm >> _s.ackDate;

    _strm >> _s.region_Name;

    _strm >> _s.ss_No;

    _strm >> _s.sa_No;

    _strm >> _s.site_Id;

    _strm >> _s.dir;

    _strm >> _s.duration;

    _strm >> _s.minutes_Flag;

    _strm >> _s.link_id;

    _strm >> _s.roadname;

    _strm >> _s.qualif;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE*& _obj) {
  _obj = new itransport::Traffic_Alert_GLIDE();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_GLIDE;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::Traffic_Alert_GLIDE_var& itransport::Traffic_Alert_GLIDE_var::operator=(itransport::Traffic_Alert_GLIDE* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::Traffic_Alert_GLIDE_var& itransport::Traffic_Alert_GLIDE_var::operator=(const itransport::Traffic_Alert_GLIDE_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::Traffic_Alert_GLIDE(*_var._ptr) : 
  (itransport::Traffic_Alert_GLIDE*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::Traffic_Alert_GLIDE_Seq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::Traffic_Alert_GLIDE_Seq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::Traffic_Alert_GLIDE* itransport::Traffic_Alert_GLIDE_Seq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::Traffic_Alert_GLIDE[_nelems];
  }
  return (::itransport::Traffic_Alert_GLIDE *)NULL;
}

void itransport::Traffic_Alert_GLIDE_Seq::freebuf(::itransport::Traffic_Alert_GLIDE *_data) {
  if (_data)
    delete[] _data;
}

itransport::Traffic_Alert_GLIDE_Seq::Traffic_Alert_GLIDE_Seq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::Traffic_Alert_GLIDE_Seq::Traffic_Alert_GLIDE_Seq(::CORBA::ULong _max,
                                                             ::CORBA::ULong _len,
                                                             ::itransport::Traffic_Alert_GLIDE *_data,
                                                             ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::Traffic_Alert_GLIDE_Seq::Traffic_Alert_GLIDE_Seq(const itransport::Traffic_Alert_GLIDE_Seq& _seq) {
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

itransport::Traffic_Alert_GLIDE_Seq::~Traffic_Alert_GLIDE_Seq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::Traffic_Alert_GLIDE_Seq& itransport::Traffic_Alert_GLIDE_Seq::operator=(const itransport::Traffic_Alert_GLIDE_Seq& _seq) {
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

void itransport::Traffic_Alert_GLIDE_Seq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::Traffic_Alert_GLIDE *temp = allocbuf(_newlen);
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

void itransport::Traffic_Alert_GLIDE_Seq::replace(::CORBA::ULong _max,
                                                  ::CORBA::ULong _len,
                                                  Traffic_Alert_GLIDE *_data,
                                                  ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::Traffic_Alert_GLIDE *itransport::Traffic_Alert_GLIDE_Seq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::Traffic_Alert_GLIDE*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::Traffic_Alert_GLIDE* itransport::Traffic_Alert_GLIDE_Seq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::Traffic_Alert_GLIDE*)(void*)_contents;
}

::itransport::Traffic_Alert_GLIDE& itransport::Traffic_Alert_GLIDE_Seq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_GLIDE *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::Traffic_Alert_GLIDE& itransport::Traffic_Alert_GLIDE_Seq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::Traffic_Alert_GLIDE *_null = 0; return (const ::itransport::Traffic_Alert_GLIDE&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::Traffic_Alert_GLIDE*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE_Seq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE_Seq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::Traffic_Alert_GLIDE_Seq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::Traffic_Alert_GLIDE_Seq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE_Seq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE_Seq_ptr& _obj) {
  _obj = new itransport::Traffic_Alert_GLIDE_Seq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(const itransport::Traffic_Alert_GLIDE_Seq& _val);
    _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(itransport::Traffic_Alert_GLIDE_Seq *_val);
    _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::Traffic_Alert_GLIDE_Seq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper*)helper;
      return (_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(tc);
    };

  private:
    itransport::Traffic_Alert_GLIDE_Seq* _data;
    static const char* _helper_info;
};

_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(const itransport::Traffic_Alert_GLIDE_Seq& _val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_Seq_get()),
    _data(new itransport::Traffic_Alert_GLIDE_Seq(_val)) {}

_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(itransport::Traffic_Alert_GLIDE_Seq *_val)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_Seq_get()), _data(_val) {}

_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_Traffic_Alert_GLIDE_Seq_get()),
    _data(new itransport::Traffic_Alert_GLIDE_Seq()) {}

_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::~_itransport_Traffic_Alert_GLIDE_Seq_AliasHelper() { delete _data; }

const char* _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::_helper_info = "itransport::Traffic_Alert_GLIDE_Seq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::Traffic_Alert_GLIDE_Seq& _val) {
  _a.replace(new _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::Traffic_Alert_GLIDE_Seq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_Traffic_Alert_GLIDE_Seq_get()))
    return (::CORBA::Boolean)0;
  _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper* helper = _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::Traffic_Alert_GLIDE_Seq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::Traffic_Alert_GLIDE& itransport::Traffic_Alert_GLIDE_Seq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::Traffic_Alert_GLIDE_Seq _tmp;
  return _tmp[_index];
}

const ::itransport::Traffic_Alert_GLIDE& itransport::Traffic_Alert_GLIDE_Seq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::Traffic_Alert_GLIDE_Seq*)_ptr)[_index];
  static const itransport::Traffic_Alert_GLIDE_Seq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::Traffic_Alert_GLIDE_Seq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::Traffic_Alert_GLIDE_Seq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::Traffic_Alert_GLIDE_Seq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE_Seq = _tc_Traffic_Alert_GLIDE_Seq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_Traffic_Alert_GLIDE_Seq_get() {
  if(itransport::_tc_Traffic_Alert_GLIDE_Seq) return itransport::_tc_Traffic_Alert_GLIDE_Seq;

  static VISBoundContentTypeCode m__tc_Traffic_Alert_GLIDE_Seq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_Traffic_Alert_GLIDE_get());
  VISAnyHelperManager::add(&m__tc_Traffic_Alert_GLIDE_Seq_elem,
                           _itransport_Traffic_Alert_GLIDE_Seq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_Traffic_Alert_GLIDE_Seq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/Traffic_Alert_GLIDE_Seq:1.0", "Traffic_Alert_GLIDE_Seq",
   &m__tc_Traffic_Alert_GLIDE_Seq_elem);
  return &s__tc_Traffic_Alert_GLIDE_Seq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::UCDStruct* itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::UCDStruct[_nelems];
  }
  return (::itransport::UCDStruct *)NULL;
}

void itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::freebuf(::itransport::UCDStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::_VISanon_seq_0_itransport__UCDStruct(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::_VISanon_seq_0_itransport__UCDStruct(::CORBA::ULong _max,
                                                                                                        ::CORBA::ULong _len,
                                                                                                        ::itransport::UCDStruct *_data,
                                                                                                        ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::_VISanon_seq_0_itransport__UCDStruct(const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& _seq) {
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

itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::~_VISanon_seq_0_itransport__UCDStruct() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::operator=(const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& _seq) {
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

void itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::UCDStruct *temp = allocbuf(_newlen);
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

void itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::replace(::CORBA::ULong _max,
                                                                                ::CORBA::ULong _len,
                                                                                UCDStruct *_data,
                                                                                ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::UCDStruct *itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::UCDStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::UCDStruct* itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::UCDStruct*)(void*)_contents;
}

::itransport::UCDStruct& itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UCDStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::UCDStruct& itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::UCDStruct *_null = 0; return (const ::itransport::UCDStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::UCDStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_ptr& _obj) {
  _obj = new itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct();
  _strm >> *_obj;
  return _strm;
}

::itransport::UCDStruct& itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct _tmp;
  return _tmp[_index];
}

const ::itransport::UCDStruct& itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct*)_ptr)[_index];
  static const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_RegionUCDStruct_Helper : public VISAnyHelper {
  public:
    _itransport_RegionUCDStruct_Helper(const itransport::RegionUCDStruct& _val);
    _itransport_RegionUCDStruct_Helper(itransport::RegionUCDStruct *_val);
    _itransport_RegionUCDStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_RegionUCDStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_RegionUCDStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::RegionUCDStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_RegionUCDStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_RegionUCDStruct_Helper*)helper;
      return (_itransport_RegionUCDStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_RegionUCDStruct_Helper(tc);
    };

  private:
    itransport::RegionUCDStruct* _data;
    static const char* _helper_info;
};

_itransport_RegionUCDStruct_Helper::_itransport_RegionUCDStruct_Helper(const itransport::RegionUCDStruct& _val)
  : VISAnyHelper(itransport::_tc_RegionUCDStruct_get()),
    _data(new itransport::RegionUCDStruct(_val)) {}

_itransport_RegionUCDStruct_Helper::_itransport_RegionUCDStruct_Helper(itransport::RegionUCDStruct *_val)
  : VISAnyHelper(itransport::_tc_RegionUCDStruct_get()), _data(_val) {}

_itransport_RegionUCDStruct_Helper::_itransport_RegionUCDStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_RegionUCDStruct_get()),
    _data(new itransport::RegionUCDStruct()) {}

_itransport_RegionUCDStruct_Helper::~_itransport_RegionUCDStruct_Helper() { delete _data; }

const char* _itransport_RegionUCDStruct_Helper::_helper_info = "itransport::RegionUCDStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::RegionUCDStruct& _val) {
  _a.replace(new _itransport_RegionUCDStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::RegionUCDStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_RegionUCDStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_RegionUCDStruct_Helper* helper = _itransport_RegionUCDStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::RegionUCDStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_RegionUCDStruct = _tc_RegionUCDStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_RegionUCDStruct_get() {
  if(itransport::_tc_RegionUCDStruct) return itransport::_tc_RegionUCDStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/RegionUCDStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_RegionUCDStruct_ucdData_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_UCDStruct_get());
  static VISMemberPairSequence m__tc_RegionUCDStruct(2);
  m__tc_RegionUCDStruct.length(2);

  m__tc_RegionUCDStruct[0].name = (const char*)"regionName";
  m__tc_RegionUCDStruct[0].type = CORBA::_tc_string_get();
  m__tc_RegionUCDStruct[1].name = (const char*)"ucdData";
  m__tc_RegionUCDStruct[1].type = &m__tc_RegionUCDStruct_ucdData_elem;

  static VISNamedContainerTypeCode s__tc_RegionUCDStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/RegionUCDStruct:1.0", "RegionUCDStruct",
    &m__tc_RegionUCDStruct);

  VISAnyHelperManager::add(&s__tc_RegionUCDStruct, _itransport_RegionUCDStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_RegionUCDStruct = &s__tc_RegionUCDStruct;
  return itransport::_tc_RegionUCDStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::RegionUCDStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::RegionUCDStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct& _s) {
    _strm << _s.regionName;

    _strm << _s.ucdData;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct& _s) {
    _strm >> _s.regionName;

    _strm >> _s.ucdData;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct*& _obj) {
  _obj = new itransport::RegionUCDStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::RegionUCDStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::RegionUCDStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::RegionUCDStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::RegionUCDStruct_var& itransport::RegionUCDStruct_var::operator=(itransport::RegionUCDStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::RegionUCDStruct_var& itransport::RegionUCDStruct_var::operator=(const itransport::RegionUCDStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::RegionUCDStruct(*_var._ptr) : 
  (itransport::RegionUCDStruct*)NULL;
  return *this;
}
class  _itransport_SiteInventStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteInventStruct_Helper(const itransport::SiteInventStruct& _val);
    _itransport_SiteInventStruct_Helper(itransport::SiteInventStruct *_val);
    _itransport_SiteInventStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteInventStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteInventStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteInventStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteInventStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteInventStruct_Helper*)helper;
      return (_itransport_SiteInventStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteInventStruct_Helper(tc);
    };

  private:
    itransport::SiteInventStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteInventStruct_Helper::_itransport_SiteInventStruct_Helper(const itransport::SiteInventStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteInventStruct_get()),
    _data(new itransport::SiteInventStruct(_val)) {}

_itransport_SiteInventStruct_Helper::_itransport_SiteInventStruct_Helper(itransport::SiteInventStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteInventStruct_get()), _data(_val) {}

_itransport_SiteInventStruct_Helper::_itransport_SiteInventStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteInventStruct_get()),
    _data(new itransport::SiteInventStruct()) {}

_itransport_SiteInventStruct_Helper::~_itransport_SiteInventStruct_Helper() { delete _data; }

const char* _itransport_SiteInventStruct_Helper::_helper_info = "itransport::SiteInventStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteInventStruct& _val) {
  _a.replace(new _itransport_SiteInventStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteInventStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteInventStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteInventStruct_Helper* helper = _itransport_SiteInventStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteInventStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteInventStruct = _tc_SiteInventStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteInventStruct_get() {
  if(itransport::_tc_SiteInventStruct) return itransport::_tc_SiteInventStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteInventStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteInventStruct(4);
  m__tc_SiteInventStruct.length(4);

  m__tc_SiteInventStruct[0].name = (const char*)"siteId";
  m__tc_SiteInventStruct[0].type = CORBA::_tc_long_get();
  m__tc_SiteInventStruct[1].name = (const char*)"mapRef";
  m__tc_SiteInventStruct[1].type = CORBA::_tc_string_get();
  m__tc_SiteInventStruct[2].name = (const char*)"lineId";
  m__tc_SiteInventStruct[2].type = CORBA::_tc_string_get();
  m__tc_SiteInventStruct[3].name = (const char*)"controllerType";
  m__tc_SiteInventStruct[3].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_SiteInventStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteInventStruct:1.0", "SiteInventStruct",
    &m__tc_SiteInventStruct);

  VISAnyHelperManager::add(&s__tc_SiteInventStruct, _itransport_SiteInventStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteInventStruct = &s__tc_SiteInventStruct;
  return itransport::_tc_SiteInventStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteInventStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteInventStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteInventStruct& _s) {
    _strm << _s.siteId;

    _strm << _s.mapRef;

    _strm << _s.lineId;

    _strm << _s.controllerType;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteInventStruct& _s) {
    _strm >> _s.siteId;

    _strm >> _s.mapRef;

    _strm >> _s.lineId;

    _strm >> _s.controllerType;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteInventStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteInventStruct*& _obj) {
  _obj = new itransport::SiteInventStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteInventStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteInventStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteInventStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteInventStruct_var& itransport::SiteInventStruct_var::operator=(itransport::SiteInventStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteInventStruct_var& itransport::SiteInventStruct_var::operator=(const itransport::SiteInventStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteInventStruct(*_var._ptr) : 
  (itransport::SiteInventStruct*)NULL;
  return *this;
}
class  _itransport_SiteLayoutLocationStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutLocationStruct_Helper(const itransport::SiteLayoutLocationStruct& _val);
    _itransport_SiteLayoutLocationStruct_Helper(itransport::SiteLayoutLocationStruct *_val);
    _itransport_SiteLayoutLocationStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutLocationStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutLocationStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutLocationStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutLocationStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutLocationStruct_Helper*)helper;
      return (_itransport_SiteLayoutLocationStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutLocationStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutLocationStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutLocationStruct_Helper::_itransport_SiteLayoutLocationStruct_Helper(const itransport::SiteLayoutLocationStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutLocationStruct_get()),
    _data(new itransport::SiteLayoutLocationStruct(_val)) {}

_itransport_SiteLayoutLocationStruct_Helper::_itransport_SiteLayoutLocationStruct_Helper(itransport::SiteLayoutLocationStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutLocationStruct_get()), _data(_val) {}

_itransport_SiteLayoutLocationStruct_Helper::_itransport_SiteLayoutLocationStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutLocationStruct_get()),
    _data(new itransport::SiteLayoutLocationStruct()) {}

_itransport_SiteLayoutLocationStruct_Helper::~_itransport_SiteLayoutLocationStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutLocationStruct_Helper::_helper_info = "itransport::SiteLayoutLocationStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutLocationStruct& _val) {
  _a.replace(new _itransport_SiteLayoutLocationStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutLocationStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutLocationStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutLocationStruct_Helper* helper = _itransport_SiteLayoutLocationStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutLocationStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutLocationStruct = _tc_SiteLayoutLocationStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutLocationStruct_get() {
  if(itransport::_tc_SiteLayoutLocationStruct) return itransport::_tc_SiteLayoutLocationStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutLocationStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutLocationStruct(3);
  m__tc_SiteLayoutLocationStruct.length(3);

  m__tc_SiteLayoutLocationStruct[0].name = (const char*)"suburb";
  m__tc_SiteLayoutLocationStruct[0].type = CORBA::_tc_string_get();
  m__tc_SiteLayoutLocationStruct[1].name = (const char*)"division";
  m__tc_SiteLayoutLocationStruct[1].type = CORBA::_tc_string_get();
  m__tc_SiteLayoutLocationStruct[2].name = (const char*)"mapRef";
  m__tc_SiteLayoutLocationStruct[2].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutLocationStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutLocationStruct:1.0", "SiteLayoutLocationStruct",
    &m__tc_SiteLayoutLocationStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutLocationStruct, _itransport_SiteLayoutLocationStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutLocationStruct = &s__tc_SiteLayoutLocationStruct;
  return itransport::_tc_SiteLayoutLocationStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutLocationStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutLocationStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutLocationStruct& _s) {
    _strm << _s.suburb;

    _strm << _s.division;

    _strm << _s.mapRef;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutLocationStruct& _s) {
    _strm >> _s.suburb;

    _strm >> _s.division;

    _strm >> _s.mapRef;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutLocationStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutLocationStruct*& _obj) {
  _obj = new itransport::SiteLayoutLocationStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutLocationStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutLocationStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutLocationStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutLocationStruct_var& itransport::SiteLayoutLocationStruct_var::operator=(itransport::SiteLayoutLocationStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutLocationStruct_var& itransport::SiteLayoutLocationStruct_var::operator=(const itransport::SiteLayoutLocationStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutLocationStruct(*_var._ptr) : 
  (itransport::SiteLayoutLocationStruct*)NULL;
  return *this;
}
class  _itransport_SiteLayoutCoordinatesStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutCoordinatesStruct_Helper(const itransport::SiteLayoutCoordinatesStruct& _val);
    _itransport_SiteLayoutCoordinatesStruct_Helper(itransport::SiteLayoutCoordinatesStruct *_val);
    _itransport_SiteLayoutCoordinatesStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutCoordinatesStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutCoordinatesStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutCoordinatesStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutCoordinatesStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutCoordinatesStruct_Helper*)helper;
      return (_itransport_SiteLayoutCoordinatesStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutCoordinatesStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutCoordinatesStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutCoordinatesStruct_Helper::_itransport_SiteLayoutCoordinatesStruct_Helper(const itransport::SiteLayoutCoordinatesStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutCoordinatesStruct_get()),
    _data(new itransport::SiteLayoutCoordinatesStruct(_val)) {}

_itransport_SiteLayoutCoordinatesStruct_Helper::_itransport_SiteLayoutCoordinatesStruct_Helper(itransport::SiteLayoutCoordinatesStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutCoordinatesStruct_get()),
    _data(_val) {}

_itransport_SiteLayoutCoordinatesStruct_Helper::_itransport_SiteLayoutCoordinatesStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutCoordinatesStruct_get()),
    _data(new itransport::SiteLayoutCoordinatesStruct()) {}

_itransport_SiteLayoutCoordinatesStruct_Helper::~_itransport_SiteLayoutCoordinatesStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutCoordinatesStruct_Helper::_helper_info = "itransport::SiteLayoutCoordinatesStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutCoordinatesStruct& _val) {
  _a.replace(new _itransport_SiteLayoutCoordinatesStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutCoordinatesStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutCoordinatesStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutCoordinatesStruct_Helper* helper = _itransport_SiteLayoutCoordinatesStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutCoordinatesStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutCoordinatesStruct = _tc_SiteLayoutCoordinatesStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutCoordinatesStruct_get() {
  if(itransport::_tc_SiteLayoutCoordinatesStruct) return itransport::_tc_SiteLayoutCoordinatesStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutCoordinatesStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutCoordinatesStruct(9);
  m__tc_SiteLayoutCoordinatesStruct.length(9);

  m__tc_SiteLayoutCoordinatesStruct[0].name = (const char*)"scale";
  m__tc_SiteLayoutCoordinatesStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[1].name = (const char*)"centreX";
  m__tc_SiteLayoutCoordinatesStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[2].name = (const char*)"centreY";
  m__tc_SiteLayoutCoordinatesStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[3].name = (const char*)"sg1X";
  m__tc_SiteLayoutCoordinatesStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[4].name = (const char*)"sg1Y";
  m__tc_SiteLayoutCoordinatesStruct[4].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[5].name = (const char*)"sg2X";
  m__tc_SiteLayoutCoordinatesStruct[5].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[6].name = (const char*)"sg2Y";
  m__tc_SiteLayoutCoordinatesStruct[6].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutCoordinatesStruct[7].name = (const char*)"coordX";
  m__tc_SiteLayoutCoordinatesStruct[7].type = CORBA::_tc_ulong_get();
  m__tc_SiteLayoutCoordinatesStruct[8].name = (const char*)"coordY";
  m__tc_SiteLayoutCoordinatesStruct[8].type = CORBA::_tc_ulong_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutCoordinatesStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutCoordinatesStruct:1.0", "SiteLayoutCoordinatesStruct",
    &m__tc_SiteLayoutCoordinatesStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutCoordinatesStruct, _itransport_SiteLayoutCoordinatesStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutCoordinatesStruct = &s__tc_SiteLayoutCoordinatesStruct;
  return itransport::_tc_SiteLayoutCoordinatesStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutCoordinatesStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutCoordinatesStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutCoordinatesStruct& _s) {
    _strm << _s.scale;

    _strm << _s.centreX;

    _strm << _s.centreY;

    _strm << _s.sg1X;

    _strm << _s.sg1Y;

    _strm << _s.sg2X;

    _strm << _s.sg2Y;

    _strm << _s.coordX;

    _strm << _s.coordY;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutCoordinatesStruct& _s) {
    _strm >> _s.scale;

    _strm >> _s.centreX;

    _strm >> _s.centreY;

    _strm >> _s.sg1X;

    _strm >> _s.sg1Y;

    _strm >> _s.sg2X;

    _strm >> _s.sg2Y;

    _strm >> _s.coordX;

    _strm >> _s.coordY;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutCoordinatesStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutCoordinatesStruct*& _obj) {
  _obj = new itransport::SiteLayoutCoordinatesStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutCoordinatesStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutCoordinatesStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutCoordinatesStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutCoordinatesStruct_var& itransport::SiteLayoutCoordinatesStruct_var::operator=(itransport::SiteLayoutCoordinatesStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutCoordinatesStruct_var& itransport::SiteLayoutCoordinatesStruct_var::operator=(const itransport::SiteLayoutCoordinatesStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutCoordinatesStruct(*_var._ptr) : 
  (itransport::SiteLayoutCoordinatesStruct*)NULL;
  return *this;
}
class  _itransport_SiteLayoutArmStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutArmStruct_Helper(const itransport::SiteLayoutArmStruct& _val);
    _itransport_SiteLayoutArmStruct_Helper(itransport::SiteLayoutArmStruct *_val);
    _itransport_SiteLayoutArmStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutArmStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutArmStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutArmStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutArmStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutArmStruct_Helper*)helper;
      return (_itransport_SiteLayoutArmStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutArmStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutArmStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutArmStruct_Helper::_itransport_SiteLayoutArmStruct_Helper(const itransport::SiteLayoutArmStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStruct_get()),
    _data(new itransport::SiteLayoutArmStruct(_val)) {}

_itransport_SiteLayoutArmStruct_Helper::_itransport_SiteLayoutArmStruct_Helper(itransport::SiteLayoutArmStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStruct_get()), _data(_val) {}

_itransport_SiteLayoutArmStruct_Helper::_itransport_SiteLayoutArmStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStruct_get()),
    _data(new itransport::SiteLayoutArmStruct()) {}

_itransport_SiteLayoutArmStruct_Helper::~_itransport_SiteLayoutArmStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutArmStruct_Helper::_helper_info = "itransport::SiteLayoutArmStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutArmStruct& _val) {
  _a.replace(new _itransport_SiteLayoutArmStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutArmStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutArmStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutArmStruct_Helper* helper = _itransport_SiteLayoutArmStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutArmStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStruct = _tc_SiteLayoutArmStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutArmStruct_get() {
  if(itransport::_tc_SiteLayoutArmStruct) return itransport::_tc_SiteLayoutArmStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutArmStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutArmStruct(17);
  m__tc_SiteLayoutArmStruct.length(17);

  m__tc_SiteLayoutArmStruct[0].name = (const char*)"armNo";
  m__tc_SiteLayoutArmStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[1].name = (const char*)"streetIdx";
  m__tc_SiteLayoutArmStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[2].name = (const char*)"angle";
  m__tc_SiteLayoutArmStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[3].name = (const char*)"offset";
  m__tc_SiteLayoutArmStruct[3].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[4].name = (const char*)"laneConfig";
  m__tc_SiteLayoutArmStruct[4].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[5].name = (const char*)"pedType";
  m__tc_SiteLayoutArmStruct[5].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[6].name = (const char*)"medianType";
  m__tc_SiteLayoutArmStruct[6].type = CORBA::_tc_char_get();
  m__tc_SiteLayoutArmStruct[7].name = (const char*)"_cxx_break";
  m__tc_SiteLayoutArmStruct[7].type = CORBA::_tc_char_get();
  m__tc_SiteLayoutArmStruct[8].name = (const char*)"side1";
  m__tc_SiteLayoutArmStruct[8].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[9].name = (const char*)"side2";
  m__tc_SiteLayoutArmStruct[9].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[10].name = (const char*)"entry";
  m__tc_SiteLayoutArmStruct[10].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[11].name = (const char*)"exit";
  m__tc_SiteLayoutArmStruct[11].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[12].name = (const char*)"exitArm";
  m__tc_SiteLayoutArmStruct[12].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[13].name = (const char*)"slipPed";
  m__tc_SiteLayoutArmStruct[13].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[14].name = (const char*)"pedPos";
  m__tc_SiteLayoutArmStruct[14].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[15].name = (const char*)"laneArrows";
  m__tc_SiteLayoutArmStruct[15].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutArmStruct[16].name = (const char*)"nextSite";
  m__tc_SiteLayoutArmStruct[16].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutArmStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutArmStruct:1.0", "SiteLayoutArmStruct",
    &m__tc_SiteLayoutArmStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutArmStruct, _itransport_SiteLayoutArmStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutArmStruct = &s__tc_SiteLayoutArmStruct;
  return itransport::_tc_SiteLayoutArmStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutArmStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutArmStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStruct& _s) {
    _strm << _s.armNo;

    _strm << _s.streetIdx;

    _strm << _s.angle;

    _strm << _s.offset;

    _strm << _s.laneConfig;

    _strm << _s.pedType;

    _strm << _s.medianType;

    _strm << _s._cxx_break;

    _strm << _s.side1;

    _strm << _s.side2;

    _strm << _s.entry;

    _strm << _s.exit;

    _strm << _s.exitArm;

    _strm << _s.slipPed;

    _strm << _s.pedPos;

    _strm << _s.laneArrows;

    _strm << _s.nextSite;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStruct& _s) {
    _strm >> _s.armNo;

    _strm >> _s.streetIdx;

    _strm >> _s.angle;

    _strm >> _s.offset;

    _strm >> _s.laneConfig;

    _strm >> _s.pedType;

    _strm >> _s.medianType;

    _strm >> _s._cxx_break;

    _strm >> _s.side1;

    _strm >> _s.side2;

    _strm >> _s.entry;

    _strm >> _s.exit;

    _strm >> _s.exitArm;

    _strm >> _s.slipPed;

    _strm >> _s.pedPos;

    _strm >> _s.laneArrows;

    _strm >> _s.nextSite;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStruct*& _obj) {
  _obj = new itransport::SiteLayoutArmStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutArmStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutArmStruct_var& itransport::SiteLayoutArmStruct_var::operator=(itransport::SiteLayoutArmStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutArmStruct_var& itransport::SiteLayoutArmStruct_var::operator=(const itransport::SiteLayoutArmStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutArmStruct(*_var._ptr) : 
  (itransport::SiteLayoutArmStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutArmStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutArmStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteLayoutArmStruct* itransport::SiteLayoutArmStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteLayoutArmStruct[_nelems];
  }
  return (::itransport::SiteLayoutArmStruct *)NULL;
}

void itransport::SiteLayoutArmStructSeq::freebuf(::itransport::SiteLayoutArmStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutArmStructSeq::SiteLayoutArmStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutArmStructSeq::SiteLayoutArmStructSeq(::CORBA::ULong _max,
                                                           ::CORBA::ULong _len,
                                                           ::itransport::SiteLayoutArmStruct *_data,
                                                           ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutArmStructSeq::SiteLayoutArmStructSeq(const itransport::SiteLayoutArmStructSeq& _seq) {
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

itransport::SiteLayoutArmStructSeq::~SiteLayoutArmStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutArmStructSeq& itransport::SiteLayoutArmStructSeq::operator=(const itransport::SiteLayoutArmStructSeq& _seq) {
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

void itransport::SiteLayoutArmStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteLayoutArmStruct *temp = allocbuf(_newlen);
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

void itransport::SiteLayoutArmStructSeq::replace(::CORBA::ULong _max,
                                                 ::CORBA::ULong _len,
                                                 SiteLayoutArmStruct *_data,
                                                 ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteLayoutArmStruct *itransport::SiteLayoutArmStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteLayoutArmStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteLayoutArmStruct* itransport::SiteLayoutArmStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteLayoutArmStruct*)(void*)_contents;
}

::itransport::SiteLayoutArmStruct& itransport::SiteLayoutArmStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutArmStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteLayoutArmStruct& itransport::SiteLayoutArmStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutArmStruct *_null = 0; return (const ::itransport::SiteLayoutArmStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteLayoutArmStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutArmStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutArmStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStructSeq_ptr& _obj) {
  _obj = new itransport::SiteLayoutArmStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteLayoutArmStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutArmStructSeq_AliasHelper(const itransport::SiteLayoutArmStructSeq& _val);
    _itransport_SiteLayoutArmStructSeq_AliasHelper(itransport::SiteLayoutArmStructSeq *_val);
    _itransport_SiteLayoutArmStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutArmStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutArmStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutArmStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutArmStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutArmStructSeq_AliasHelper*)helper;
      return (_itransport_SiteLayoutArmStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutArmStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteLayoutArmStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutArmStructSeq_AliasHelper::_itransport_SiteLayoutArmStructSeq_AliasHelper(const itransport::SiteLayoutArmStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStructSeq_get()),
    _data(new itransport::SiteLayoutArmStructSeq(_val)) {}

_itransport_SiteLayoutArmStructSeq_AliasHelper::_itransport_SiteLayoutArmStructSeq_AliasHelper(itransport::SiteLayoutArmStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStructSeq_get()), _data(_val) {}

_itransport_SiteLayoutArmStructSeq_AliasHelper::_itransport_SiteLayoutArmStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutArmStructSeq_get()),
    _data(new itransport::SiteLayoutArmStructSeq()) {}

_itransport_SiteLayoutArmStructSeq_AliasHelper::~_itransport_SiteLayoutArmStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteLayoutArmStructSeq_AliasHelper::_helper_info = "itransport::SiteLayoutArmStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutArmStructSeq& _val) {
  _a.replace(new _itransport_SiteLayoutArmStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutArmStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutArmStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutArmStructSeq_AliasHelper* helper = _itransport_SiteLayoutArmStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutArmStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteLayoutArmStruct& itransport::SiteLayoutArmStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutArmStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteLayoutArmStruct& itransport::SiteLayoutArmStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutArmStructSeq*)_ptr)[_index];
  static const itransport::SiteLayoutArmStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutArmStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutArmStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutArmStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStructSeq = _tc_SiteLayoutArmStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutArmStructSeq_get() {
  if(itransport::_tc_SiteLayoutArmStructSeq) return itransport::_tc_SiteLayoutArmStructSeq;

  static VISBoundContentTypeCode m__tc_SiteLayoutArmStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteLayoutArmStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteLayoutArmStructSeq_elem,
                           _itransport_SiteLayoutArmStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteLayoutArmStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteLayoutArmStructSeq:1.0", "SiteLayoutArmStructSeq",
   &m__tc_SiteLayoutArmStructSeq_elem);
  return &s__tc_SiteLayoutArmStructSeq;
}
class  _itransport_SiteLayoutSigGrpStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutSigGrpStruct_Helper(const itransport::SiteLayoutSigGrpStruct& _val);
    _itransport_SiteLayoutSigGrpStruct_Helper(itransport::SiteLayoutSigGrpStruct *_val);
    _itransport_SiteLayoutSigGrpStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutSigGrpStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutSigGrpStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutSigGrpStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutSigGrpStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutSigGrpStruct_Helper*)helper;
      return (_itransport_SiteLayoutSigGrpStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutSigGrpStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutSigGrpStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutSigGrpStruct_Helper::_itransport_SiteLayoutSigGrpStruct_Helper(const itransport::SiteLayoutSigGrpStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStruct_get()),
    _data(new itransport::SiteLayoutSigGrpStruct(_val)) {}

_itransport_SiteLayoutSigGrpStruct_Helper::_itransport_SiteLayoutSigGrpStruct_Helper(itransport::SiteLayoutSigGrpStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStruct_get()), _data(_val) {}

_itransport_SiteLayoutSigGrpStruct_Helper::_itransport_SiteLayoutSigGrpStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStruct_get()),
    _data(new itransport::SiteLayoutSigGrpStruct()) {}

_itransport_SiteLayoutSigGrpStruct_Helper::~_itransport_SiteLayoutSigGrpStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutSigGrpStruct_Helper::_helper_info = "itransport::SiteLayoutSigGrpStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutSigGrpStruct& _val) {
  _a.replace(new _itransport_SiteLayoutSigGrpStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutSigGrpStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutSigGrpStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutSigGrpStruct_Helper* helper = _itransport_SiteLayoutSigGrpStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutSigGrpStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStruct = _tc_SiteLayoutSigGrpStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutSigGrpStruct_get() {
  if(itransport::_tc_SiteLayoutSigGrpStruct) return itransport::_tc_SiteLayoutSigGrpStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutSigGrpStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutSigGrpStruct(2);
  m__tc_SiteLayoutSigGrpStruct.length(2);

  m__tc_SiteLayoutSigGrpStruct[0].name = (const char*)"sigGrpNo";
  m__tc_SiteLayoutSigGrpStruct[0].type = CORBA::_tc_string_get();
  m__tc_SiteLayoutSigGrpStruct[1].name = (const char*)"grpDirnType";
  m__tc_SiteLayoutSigGrpStruct[1].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutSigGrpStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutSigGrpStruct:1.0", "SiteLayoutSigGrpStruct",
    &m__tc_SiteLayoutSigGrpStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutSigGrpStruct, _itransport_SiteLayoutSigGrpStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutSigGrpStruct = &s__tc_SiteLayoutSigGrpStruct;
  return itransport::_tc_SiteLayoutSigGrpStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutSigGrpStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutSigGrpStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStruct& _s) {
    _strm << _s.sigGrpNo;

    _strm << _s.grpDirnType;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStruct& _s) {
    _strm >> _s.sigGrpNo;

    _strm >> _s.grpDirnType;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStruct*& _obj) {
  _obj = new itransport::SiteLayoutSigGrpStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutSigGrpStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutSigGrpStruct_var& itransport::SiteLayoutSigGrpStruct_var::operator=(itransport::SiteLayoutSigGrpStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutSigGrpStruct_var& itransport::SiteLayoutSigGrpStruct_var::operator=(const itransport::SiteLayoutSigGrpStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutSigGrpStruct(*_var._ptr) : 
  (itransport::SiteLayoutSigGrpStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutSigGrpStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutSigGrpStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteLayoutSigGrpStruct* itransport::SiteLayoutSigGrpStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteLayoutSigGrpStruct[_nelems];
  }
  return (::itransport::SiteLayoutSigGrpStruct *)NULL;
}

void itransport::SiteLayoutSigGrpStructSeq::freebuf(::itransport::SiteLayoutSigGrpStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutSigGrpStructSeq::SiteLayoutSigGrpStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutSigGrpStructSeq::SiteLayoutSigGrpStructSeq(::CORBA::ULong _max,
                                                                 ::CORBA::ULong _len,
                                                                 ::itransport::SiteLayoutSigGrpStruct *_data,
                                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutSigGrpStructSeq::SiteLayoutSigGrpStructSeq(const itransport::SiteLayoutSigGrpStructSeq& _seq) {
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

itransport::SiteLayoutSigGrpStructSeq::~SiteLayoutSigGrpStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutSigGrpStructSeq& itransport::SiteLayoutSigGrpStructSeq::operator=(const itransport::SiteLayoutSigGrpStructSeq& _seq) {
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

void itransport::SiteLayoutSigGrpStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteLayoutSigGrpStruct *temp = allocbuf(_newlen);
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

void itransport::SiteLayoutSigGrpStructSeq::replace(::CORBA::ULong _max,
                                                    ::CORBA::ULong _len,
                                                    SiteLayoutSigGrpStruct *_data,
                                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteLayoutSigGrpStruct *itransport::SiteLayoutSigGrpStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteLayoutSigGrpStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteLayoutSigGrpStruct* itransport::SiteLayoutSigGrpStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteLayoutSigGrpStruct*)(void*)_contents;
}

::itransport::SiteLayoutSigGrpStruct& itransport::SiteLayoutSigGrpStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutSigGrpStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteLayoutSigGrpStruct& itransport::SiteLayoutSigGrpStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutSigGrpStruct *_null = 0; return (const ::itransport::SiteLayoutSigGrpStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteLayoutSigGrpStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutSigGrpStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutSigGrpStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStructSeq_ptr& _obj) {
  _obj = new itransport::SiteLayoutSigGrpStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteLayoutSigGrpStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(const itransport::SiteLayoutSigGrpStructSeq& _val);
    _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(itransport::SiteLayoutSigGrpStructSeq *_val);
    _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutSigGrpStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutSigGrpStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutSigGrpStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutSigGrpStructSeq_AliasHelper*)helper;
      return (_itransport_SiteLayoutSigGrpStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteLayoutSigGrpStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutSigGrpStructSeq_AliasHelper::_itransport_SiteLayoutSigGrpStructSeq_AliasHelper(const itransport::SiteLayoutSigGrpStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStructSeq_get()),
    _data(new itransport::SiteLayoutSigGrpStructSeq(_val)) {}

_itransport_SiteLayoutSigGrpStructSeq_AliasHelper::_itransport_SiteLayoutSigGrpStructSeq_AliasHelper(itransport::SiteLayoutSigGrpStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStructSeq_get()), _data(_val) {}

_itransport_SiteLayoutSigGrpStructSeq_AliasHelper::_itransport_SiteLayoutSigGrpStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutSigGrpStructSeq_get()),
    _data(new itransport::SiteLayoutSigGrpStructSeq()) {}

_itransport_SiteLayoutSigGrpStructSeq_AliasHelper::~_itransport_SiteLayoutSigGrpStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteLayoutSigGrpStructSeq_AliasHelper::_helper_info = "itransport::SiteLayoutSigGrpStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutSigGrpStructSeq& _val) {
  _a.replace(new _itransport_SiteLayoutSigGrpStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutSigGrpStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutSigGrpStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutSigGrpStructSeq_AliasHelper* helper = _itransport_SiteLayoutSigGrpStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutSigGrpStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteLayoutSigGrpStruct& itransport::SiteLayoutSigGrpStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutSigGrpStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteLayoutSigGrpStruct& itransport::SiteLayoutSigGrpStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutSigGrpStructSeq*)_ptr)[_index];
  static const itransport::SiteLayoutSigGrpStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutSigGrpStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutSigGrpStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutSigGrpStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStructSeq = _tc_SiteLayoutSigGrpStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutSigGrpStructSeq_get() {
  if(itransport::_tc_SiteLayoutSigGrpStructSeq) return itransport::_tc_SiteLayoutSigGrpStructSeq;

  static VISBoundContentTypeCode m__tc_SiteLayoutSigGrpStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteLayoutSigGrpStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteLayoutSigGrpStructSeq_elem,
                           _itransport_SiteLayoutSigGrpStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteLayoutSigGrpStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteLayoutSigGrpStructSeq:1.0",
   "SiteLayoutSigGrpStructSeq", &m__tc_SiteLayoutSigGrpStructSeq_elem);
  return &s__tc_SiteLayoutSigGrpStructSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::CORBA::UShort* itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::CORBA::UShort[_nelems];
  }
  return (::CORBA::UShort *)NULL;
}

void itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::freebuf(::CORBA::UShort *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::_VISanon_seq_0_ushort(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::_VISanon_seq_0_ushort(::CORBA::ULong _max,
                                                                                ::CORBA::ULong _len,
                                                                                ::CORBA::UShort *_data,
                                                                                ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::_VISanon_seq_0_ushort(const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& _seq) {
  _num_allocated = _seq._num_allocated;
  _count = _seq._count;
  _contents = allocbuf(_num_allocated);
  if (_num_allocated > 0) {
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::UShort)));
  }
  _release_flag = 1;
}

itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::~_VISanon_seq_0_ushort() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::operator=(const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& _seq) {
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
    memcpy(_contents, _seq._contents, (size_t(_count) * sizeof(::CORBA::UShort)));
  }
  return *this;
}

void itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::CORBA::UShort *temp = allocbuf(_newlen);
    memcpy(temp, _contents, (size_t(_count) * sizeof(::CORBA::UShort)));
    if (_release_flag) 
      freebuf(_contents);
    else
      _release_flag = (::CORBA::Boolean) 1;

    _num_allocated = _newlen;
    _contents = temp;
  }
  _count = _newlen;
}

void itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::replace(::CORBA::ULong _max,
                                                                       ::CORBA::ULong _len,
                                                                       ::CORBA::UShort *_data,
                                                                       ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::CORBA::UShort *itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::CORBA::UShort*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::CORBA::UShort* itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::CORBA::UShort*)(void*)_contents;
}

::CORBA::UShort& itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::UShort *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::CORBA::UShort& itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::CORBA::UShort *_null = 0; return (const ::CORBA::UShort&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::CORBA::UShort*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& _seq) {
  _strm << _seq._count;
  if (_seq._count > 0)
    _strm.put(_seq._contents, (unsigned int)_seq._count);
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  if (_seq._count > 0) {
    _strm.get(_seq._contents, (unsigned int)_seq._count);
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_ptr& _obj) {
  _obj = new itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort();
  _strm >> *_obj;
  return _strm;
}

::CORBA::UShort& itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort _tmp;
  return _tmp[_index];
}

const ::CORBA::UShort& itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort*)_ptr)[_index];
  static const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort;
  _strm >> *_var._ptr;
  return _strm;
}
class  _itransport_SiteLayoutPhaseStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutPhaseStruct_Helper(const itransport::SiteLayoutPhaseStruct& _val);
    _itransport_SiteLayoutPhaseStruct_Helper(itransport::SiteLayoutPhaseStruct *_val);
    _itransport_SiteLayoutPhaseStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutPhaseStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutPhaseStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutPhaseStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutPhaseStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutPhaseStruct_Helper*)helper;
      return (_itransport_SiteLayoutPhaseStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutPhaseStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutPhaseStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutPhaseStruct_Helper::_itransport_SiteLayoutPhaseStruct_Helper(const itransport::SiteLayoutPhaseStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStruct_get()),
    _data(new itransport::SiteLayoutPhaseStruct(_val)) {}

_itransport_SiteLayoutPhaseStruct_Helper::_itransport_SiteLayoutPhaseStruct_Helper(itransport::SiteLayoutPhaseStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStruct_get()), _data(_val) {}

_itransport_SiteLayoutPhaseStruct_Helper::_itransport_SiteLayoutPhaseStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStruct_get()),
    _data(new itransport::SiteLayoutPhaseStruct()) {}

_itransport_SiteLayoutPhaseStruct_Helper::~_itransport_SiteLayoutPhaseStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutPhaseStruct_Helper::_helper_info = "itransport::SiteLayoutPhaseStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutPhaseStruct& _val) {
  _a.replace(new _itransport_SiteLayoutPhaseStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutPhaseStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutPhaseStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutPhaseStruct_Helper* helper = _itransport_SiteLayoutPhaseStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutPhaseStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStruct = _tc_SiteLayoutPhaseStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutPhaseStruct_get() {
  if(itransport::_tc_SiteLayoutPhaseStruct) return itransport::_tc_SiteLayoutPhaseStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutPhaseStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISBoundContentTypeCode m__tc_SiteLayoutPhaseStruct_sigGrpNos_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0, CORBA::_tc_ushort_get());
  static VISMemberPairSequence m__tc_SiteLayoutPhaseStruct(2);
  m__tc_SiteLayoutPhaseStruct.length(2);

  m__tc_SiteLayoutPhaseStruct[0].name = (const char*)"phaseName";
  m__tc_SiteLayoutPhaseStruct[0].type = CORBA::_tc_string_get();
  m__tc_SiteLayoutPhaseStruct[1].name = (const char*)"sigGrpNos";
  m__tc_SiteLayoutPhaseStruct[1].type = &m__tc_SiteLayoutPhaseStruct_sigGrpNos_elem;

  static VISNamedContainerTypeCode s__tc_SiteLayoutPhaseStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutPhaseStruct:1.0", "SiteLayoutPhaseStruct",
    &m__tc_SiteLayoutPhaseStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutPhaseStruct, _itransport_SiteLayoutPhaseStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutPhaseStruct = &s__tc_SiteLayoutPhaseStruct;
  return itransport::_tc_SiteLayoutPhaseStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutPhaseStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutPhaseStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct& _s) {
    _strm << _s.phaseName;

    _strm << _s.sigGrpNos;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct& _s) {
    _strm >> _s.phaseName;

    _strm >> _s.sigGrpNos;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct*& _obj) {
  _obj = new itransport::SiteLayoutPhaseStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutPhaseStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutPhaseStruct_var& itransport::SiteLayoutPhaseStruct_var::operator=(itransport::SiteLayoutPhaseStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutPhaseStruct_var& itransport::SiteLayoutPhaseStruct_var::operator=(const itransport::SiteLayoutPhaseStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutPhaseStruct(*_var._ptr) : 
  (itransport::SiteLayoutPhaseStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutPhaseStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutPhaseStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteLayoutPhaseStruct* itransport::SiteLayoutPhaseStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteLayoutPhaseStruct[_nelems];
  }
  return (::itransport::SiteLayoutPhaseStruct *)NULL;
}

void itransport::SiteLayoutPhaseStructSeq::freebuf(::itransport::SiteLayoutPhaseStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutPhaseStructSeq::SiteLayoutPhaseStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutPhaseStructSeq::SiteLayoutPhaseStructSeq(::CORBA::ULong _max,
                                                               ::CORBA::ULong _len,
                                                               ::itransport::SiteLayoutPhaseStruct *_data,
                                                               ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutPhaseStructSeq::SiteLayoutPhaseStructSeq(const itransport::SiteLayoutPhaseStructSeq& _seq) {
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

itransport::SiteLayoutPhaseStructSeq::~SiteLayoutPhaseStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutPhaseStructSeq& itransport::SiteLayoutPhaseStructSeq::operator=(const itransport::SiteLayoutPhaseStructSeq& _seq) {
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

void itransport::SiteLayoutPhaseStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteLayoutPhaseStruct *temp = allocbuf(_newlen);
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

void itransport::SiteLayoutPhaseStructSeq::replace(::CORBA::ULong _max,
                                                   ::CORBA::ULong _len,
                                                   SiteLayoutPhaseStruct *_data,
                                                   ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteLayoutPhaseStruct *itransport::SiteLayoutPhaseStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteLayoutPhaseStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteLayoutPhaseStruct* itransport::SiteLayoutPhaseStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteLayoutPhaseStruct*)(void*)_contents;
}

::itransport::SiteLayoutPhaseStruct& itransport::SiteLayoutPhaseStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutPhaseStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteLayoutPhaseStruct& itransport::SiteLayoutPhaseStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutPhaseStruct *_null = 0; return (const ::itransport::SiteLayoutPhaseStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteLayoutPhaseStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutPhaseStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutPhaseStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStructSeq_ptr& _obj) {
  _obj = new itransport::SiteLayoutPhaseStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteLayoutPhaseStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutPhaseStructSeq_AliasHelper(const itransport::SiteLayoutPhaseStructSeq& _val);
    _itransport_SiteLayoutPhaseStructSeq_AliasHelper(itransport::SiteLayoutPhaseStructSeq *_val);
    _itransport_SiteLayoutPhaseStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutPhaseStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutPhaseStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutPhaseStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutPhaseStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutPhaseStructSeq_AliasHelper*)helper;
      return (_itransport_SiteLayoutPhaseStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutPhaseStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteLayoutPhaseStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutPhaseStructSeq_AliasHelper::_itransport_SiteLayoutPhaseStructSeq_AliasHelper(const itransport::SiteLayoutPhaseStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStructSeq_get()),
    _data(new itransport::SiteLayoutPhaseStructSeq(_val)) {}

_itransport_SiteLayoutPhaseStructSeq_AliasHelper::_itransport_SiteLayoutPhaseStructSeq_AliasHelper(itransport::SiteLayoutPhaseStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStructSeq_get()), _data(_val) {}

_itransport_SiteLayoutPhaseStructSeq_AliasHelper::_itransport_SiteLayoutPhaseStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutPhaseStructSeq_get()),
    _data(new itransport::SiteLayoutPhaseStructSeq()) {}

_itransport_SiteLayoutPhaseStructSeq_AliasHelper::~_itransport_SiteLayoutPhaseStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteLayoutPhaseStructSeq_AliasHelper::_helper_info = "itransport::SiteLayoutPhaseStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutPhaseStructSeq& _val) {
  _a.replace(new _itransport_SiteLayoutPhaseStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutPhaseStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutPhaseStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutPhaseStructSeq_AliasHelper* helper = _itransport_SiteLayoutPhaseStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutPhaseStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteLayoutPhaseStruct& itransport::SiteLayoutPhaseStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutPhaseStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteLayoutPhaseStruct& itransport::SiteLayoutPhaseStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutPhaseStructSeq*)_ptr)[_index];
  static const itransport::SiteLayoutPhaseStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutPhaseStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutPhaseStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutPhaseStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStructSeq = _tc_SiteLayoutPhaseStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutPhaseStructSeq_get() {
  if(itransport::_tc_SiteLayoutPhaseStructSeq) return itransport::_tc_SiteLayoutPhaseStructSeq;

  static VISBoundContentTypeCode m__tc_SiteLayoutPhaseStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteLayoutPhaseStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteLayoutPhaseStructSeq_elem,
                           _itransport_SiteLayoutPhaseStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteLayoutPhaseStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteLayoutPhaseStructSeq:1.0", "SiteLayoutPhaseStructSeq",
   &m__tc_SiteLayoutPhaseStructSeq_elem);
  return &s__tc_SiteLayoutPhaseStructSeq;
}
class  _itransport_SiteLayoutStreetStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutStreetStruct_Helper(const itransport::SiteLayoutStreetStruct& _val);
    _itransport_SiteLayoutStreetStruct_Helper(itransport::SiteLayoutStreetStruct *_val);
    _itransport_SiteLayoutStreetStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutStreetStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutStreetStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutStreetStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutStreetStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutStreetStruct_Helper*)helper;
      return (_itransport_SiteLayoutStreetStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutStreetStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutStreetStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutStreetStruct_Helper::_itransport_SiteLayoutStreetStruct_Helper(const itransport::SiteLayoutStreetStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStruct_get()),
    _data(new itransport::SiteLayoutStreetStruct(_val)) {}

_itransport_SiteLayoutStreetStruct_Helper::_itransport_SiteLayoutStreetStruct_Helper(itransport::SiteLayoutStreetStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStruct_get()), _data(_val) {}

_itransport_SiteLayoutStreetStruct_Helper::_itransport_SiteLayoutStreetStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStruct_get()),
    _data(new itransport::SiteLayoutStreetStruct()) {}

_itransport_SiteLayoutStreetStruct_Helper::~_itransport_SiteLayoutStreetStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutStreetStruct_Helper::_helper_info = "itransport::SiteLayoutStreetStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutStreetStruct& _val) {
  _a.replace(new _itransport_SiteLayoutStreetStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutStreetStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutStreetStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutStreetStruct_Helper* helper = _itransport_SiteLayoutStreetStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutStreetStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStruct = _tc_SiteLayoutStreetStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutStreetStruct_get() {
  if(itransport::_tc_SiteLayoutStreetStruct) return itransport::_tc_SiteLayoutStreetStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutStreetStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutStreetStruct(2);
  m__tc_SiteLayoutStreetStruct.length(2);

  m__tc_SiteLayoutStreetStruct[0].name = (const char*)"index";
  m__tc_SiteLayoutStreetStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutStreetStruct[1].name = (const char*)"streetName";
  m__tc_SiteLayoutStreetStruct[1].type = CORBA::_tc_string_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutStreetStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutStreetStruct:1.0", "SiteLayoutStreetStruct",
    &m__tc_SiteLayoutStreetStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutStreetStruct, _itransport_SiteLayoutStreetStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutStreetStruct = &s__tc_SiteLayoutStreetStruct;
  return itransport::_tc_SiteLayoutStreetStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutStreetStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutStreetStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStruct& _s) {
    _strm << _s.index;

    _strm << _s.streetName;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStruct& _s) {
    _strm >> _s.index;

    _strm >> _s.streetName;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStruct*& _obj) {
  _obj = new itransport::SiteLayoutStreetStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutStreetStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutStreetStruct_var& itransport::SiteLayoutStreetStruct_var::operator=(itransport::SiteLayoutStreetStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutStreetStruct_var& itransport::SiteLayoutStreetStruct_var::operator=(const itransport::SiteLayoutStreetStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutStreetStruct(*_var._ptr) : 
  (itransport::SiteLayoutStreetStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutStreetStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutStreetStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteLayoutStreetStruct* itransport::SiteLayoutStreetStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteLayoutStreetStruct[_nelems];
  }
  return (::itransport::SiteLayoutStreetStruct *)NULL;
}

void itransport::SiteLayoutStreetStructSeq::freebuf(::itransport::SiteLayoutStreetStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutStreetStructSeq::SiteLayoutStreetStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutStreetStructSeq::SiteLayoutStreetStructSeq(::CORBA::ULong _max,
                                                                 ::CORBA::ULong _len,
                                                                 ::itransport::SiteLayoutStreetStruct *_data,
                                                                 ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutStreetStructSeq::SiteLayoutStreetStructSeq(const itransport::SiteLayoutStreetStructSeq& _seq) {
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

itransport::SiteLayoutStreetStructSeq::~SiteLayoutStreetStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutStreetStructSeq& itransport::SiteLayoutStreetStructSeq::operator=(const itransport::SiteLayoutStreetStructSeq& _seq) {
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

void itransport::SiteLayoutStreetStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteLayoutStreetStruct *temp = allocbuf(_newlen);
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

void itransport::SiteLayoutStreetStructSeq::replace(::CORBA::ULong _max,
                                                    ::CORBA::ULong _len,
                                                    SiteLayoutStreetStruct *_data,
                                                    ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteLayoutStreetStruct *itransport::SiteLayoutStreetStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteLayoutStreetStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteLayoutStreetStruct* itransport::SiteLayoutStreetStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteLayoutStreetStruct*)(void*)_contents;
}

::itransport::SiteLayoutStreetStruct& itransport::SiteLayoutStreetStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutStreetStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteLayoutStreetStruct& itransport::SiteLayoutStreetStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutStreetStruct *_null = 0; return (const ::itransport::SiteLayoutStreetStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteLayoutStreetStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutStreetStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutStreetStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStructSeq_ptr& _obj) {
  _obj = new itransport::SiteLayoutStreetStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteLayoutStreetStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutStreetStructSeq_AliasHelper(const itransport::SiteLayoutStreetStructSeq& _val);
    _itransport_SiteLayoutStreetStructSeq_AliasHelper(itransport::SiteLayoutStreetStructSeq *_val);
    _itransport_SiteLayoutStreetStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutStreetStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutStreetStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutStreetStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutStreetStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutStreetStructSeq_AliasHelper*)helper;
      return (_itransport_SiteLayoutStreetStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutStreetStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteLayoutStreetStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutStreetStructSeq_AliasHelper::_itransport_SiteLayoutStreetStructSeq_AliasHelper(const itransport::SiteLayoutStreetStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStructSeq_get()),
    _data(new itransport::SiteLayoutStreetStructSeq(_val)) {}

_itransport_SiteLayoutStreetStructSeq_AliasHelper::_itransport_SiteLayoutStreetStructSeq_AliasHelper(itransport::SiteLayoutStreetStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStructSeq_get()), _data(_val) {}

_itransport_SiteLayoutStreetStructSeq_AliasHelper::_itransport_SiteLayoutStreetStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutStreetStructSeq_get()),
    _data(new itransport::SiteLayoutStreetStructSeq()) {}

_itransport_SiteLayoutStreetStructSeq_AliasHelper::~_itransport_SiteLayoutStreetStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteLayoutStreetStructSeq_AliasHelper::_helper_info = "itransport::SiteLayoutStreetStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutStreetStructSeq& _val) {
  _a.replace(new _itransport_SiteLayoutStreetStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutStreetStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutStreetStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutStreetStructSeq_AliasHelper* helper = _itransport_SiteLayoutStreetStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutStreetStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteLayoutStreetStruct& itransport::SiteLayoutStreetStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutStreetStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteLayoutStreetStruct& itransport::SiteLayoutStreetStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutStreetStructSeq*)_ptr)[_index];
  static const itransport::SiteLayoutStreetStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutStreetStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutStreetStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutStreetStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStructSeq = _tc_SiteLayoutStreetStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutStreetStructSeq_get() {
  if(itransport::_tc_SiteLayoutStreetStructSeq) return itransport::_tc_SiteLayoutStreetStructSeq;

  static VISBoundContentTypeCode m__tc_SiteLayoutStreetStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteLayoutStreetStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteLayoutStreetStructSeq_elem,
                           _itransport_SiteLayoutStreetStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteLayoutStreetStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteLayoutStreetStructSeq:1.0",
   "SiteLayoutStreetStructSeq", &m__tc_SiteLayoutStreetStructSeq_elem);
  return &s__tc_SiteLayoutStreetStructSeq;
}
class  _itransport_SiteLayoutDetectorStruct_Helper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutDetectorStruct_Helper(const itransport::SiteLayoutDetectorStruct& _val);
    _itransport_SiteLayoutDetectorStruct_Helper(itransport::SiteLayoutDetectorStruct *_val);
    _itransport_SiteLayoutDetectorStruct_Helper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutDetectorStruct_Helper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutDetectorStruct_Helper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutDetectorStruct); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutDetectorStruct_Helper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutDetectorStruct_Helper*)helper;
      return (_itransport_SiteLayoutDetectorStruct_Helper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutDetectorStruct_Helper(tc);
    };

  private:
    itransport::SiteLayoutDetectorStruct* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutDetectorStruct_Helper::_itransport_SiteLayoutDetectorStruct_Helper(const itransport::SiteLayoutDetectorStruct& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStruct_get()),
    _data(new itransport::SiteLayoutDetectorStruct(_val)) {}

_itransport_SiteLayoutDetectorStruct_Helper::_itransport_SiteLayoutDetectorStruct_Helper(itransport::SiteLayoutDetectorStruct *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStruct_get()), _data(_val) {}

_itransport_SiteLayoutDetectorStruct_Helper::_itransport_SiteLayoutDetectorStruct_Helper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStruct_get()),
    _data(new itransport::SiteLayoutDetectorStruct()) {}

_itransport_SiteLayoutDetectorStruct_Helper::~_itransport_SiteLayoutDetectorStruct_Helper() { delete _data; }

const char* _itransport_SiteLayoutDetectorStruct_Helper::_helper_info = "itransport::SiteLayoutDetectorStruct";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutDetectorStruct& _val) {
  _a.replace(new _itransport_SiteLayoutDetectorStruct_Helper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutDetectorStruct& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutDetectorStruct_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutDetectorStruct_Helper* helper = _itransport_SiteLayoutDetectorStruct_Helper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutDetectorStruct*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStruct = _tc_SiteLayoutDetectorStruct_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutDetectorStruct_get() {
  if(itransport::_tc_SiteLayoutDetectorStruct) return itransport::_tc_SiteLayoutDetectorStruct;
  static int s_init = 0;
  static VISRecursiveTypeCode s_rtc(1, "IDL:itransport/SiteLayoutDetectorStruct:1.0");
  if(s_init) return &s_rtc;
  s_init = 1;

  static VISMemberPairSequence m__tc_SiteLayoutDetectorStruct(4);
  m__tc_SiteLayoutDetectorStruct.length(4);

  m__tc_SiteLayoutDetectorStruct[0].name = (const char*)"detNo";
  m__tc_SiteLayoutDetectorStruct[0].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutDetectorStruct[1].name = (const char*)"armNo";
  m__tc_SiteLayoutDetectorStruct[1].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutDetectorStruct[2].name = (const char*)"laneNo";
  m__tc_SiteLayoutDetectorStruct[2].type = CORBA::_tc_ushort_get();
  m__tc_SiteLayoutDetectorStruct[3].name = (const char*)"detPos";
  m__tc_SiteLayoutDetectorStruct[3].type = CORBA::_tc_ushort_get();

  static VISNamedContainerTypeCode s__tc_SiteLayoutDetectorStruct(::CORBA::tk_struct, 
    (::CORBA::Boolean)1, "IDL:itransport/SiteLayoutDetectorStruct:1.0", "SiteLayoutDetectorStruct",
    &m__tc_SiteLayoutDetectorStruct);

  VISAnyHelperManager::add(&s__tc_SiteLayoutDetectorStruct, _itransport_SiteLayoutDetectorStruct_Helper::factory);

  s_init = 0;
  itransport::_tc_SiteLayoutDetectorStruct = &s__tc_SiteLayoutDetectorStruct;
  return itransport::_tc_SiteLayoutDetectorStruct;
}
#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutDetectorStruct::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutDetectorStruct::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStruct& _s) {
    _strm << _s.detNo;

    _strm << _s.armNo;

    _strm << _s.laneNo;

    _strm << _s.detPos;

  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStruct& _s) {
    _strm >> _s.detNo;

    _strm >> _s.armNo;

    _strm >> _s.laneNo;

    _strm >> _s.detPos;

  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStruct* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStruct*& _obj) {
  _obj = new itransport::SiteLayoutDetectorStruct();
  _strm >> *_obj;
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStruct_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStruct_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutDetectorStruct;
  _strm >> *_var._ptr;
  return _strm;
}

itransport::SiteLayoutDetectorStruct_var& itransport::SiteLayoutDetectorStruct_var::operator=(itransport::SiteLayoutDetectorStruct* _p) {
  delete _ptr;
  _ptr = _p;
  return *this;
}

itransport::SiteLayoutDetectorStruct_var& itransport::SiteLayoutDetectorStruct_var::operator=(const itransport::SiteLayoutDetectorStruct_var& _var) {
  delete _ptr;
  _ptr = _var._ptr ? new itransport::SiteLayoutDetectorStruct(*_var._ptr) : 
  (itransport::SiteLayoutDetectorStruct*)NULL;
  return *this;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SiteLayoutDetectorStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SiteLayoutDetectorStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SiteLayoutDetectorStruct* itransport::SiteLayoutDetectorStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SiteLayoutDetectorStruct[_nelems];
  }
  return (::itransport::SiteLayoutDetectorStruct *)NULL;
}

void itransport::SiteLayoutDetectorStructSeq::freebuf(::itransport::SiteLayoutDetectorStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SiteLayoutDetectorStructSeq::SiteLayoutDetectorStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SiteLayoutDetectorStructSeq::SiteLayoutDetectorStructSeq(::CORBA::ULong _max,
                                                                     ::CORBA::ULong _len,
                                                                     ::itransport::SiteLayoutDetectorStruct *_data,
                                                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SiteLayoutDetectorStructSeq::SiteLayoutDetectorStructSeq(const itransport::SiteLayoutDetectorStructSeq& _seq) {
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

itransport::SiteLayoutDetectorStructSeq::~SiteLayoutDetectorStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SiteLayoutDetectorStructSeq& itransport::SiteLayoutDetectorStructSeq::operator=(const itransport::SiteLayoutDetectorStructSeq& _seq) {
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

void itransport::SiteLayoutDetectorStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SiteLayoutDetectorStruct *temp = allocbuf(_newlen);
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

void itransport::SiteLayoutDetectorStructSeq::replace(::CORBA::ULong _max,
                                                      ::CORBA::ULong _len,
                                                      SiteLayoutDetectorStruct *_data,
                                                      ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SiteLayoutDetectorStruct *itransport::SiteLayoutDetectorStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SiteLayoutDetectorStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SiteLayoutDetectorStruct* itransport::SiteLayoutDetectorStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SiteLayoutDetectorStruct*)(void*)_contents;
}

::itransport::SiteLayoutDetectorStruct& itransport::SiteLayoutDetectorStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutDetectorStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SiteLayoutDetectorStruct& itransport::SiteLayoutDetectorStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SiteLayoutDetectorStruct *_null = 0; return (const ::itransport::SiteLayoutDetectorStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SiteLayoutDetectorStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SiteLayoutDetectorStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SiteLayoutDetectorStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStructSeq_ptr& _obj) {
  _obj = new itransport::SiteLayoutDetectorStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SiteLayoutDetectorStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SiteLayoutDetectorStructSeq_AliasHelper(const itransport::SiteLayoutDetectorStructSeq& _val);
    _itransport_SiteLayoutDetectorStructSeq_AliasHelper(itransport::SiteLayoutDetectorStructSeq *_val);
    _itransport_SiteLayoutDetectorStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SiteLayoutDetectorStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SiteLayoutDetectorStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SiteLayoutDetectorStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SiteLayoutDetectorStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SiteLayoutDetectorStructSeq_AliasHelper*)helper;
      return (_itransport_SiteLayoutDetectorStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SiteLayoutDetectorStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SiteLayoutDetectorStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SiteLayoutDetectorStructSeq_AliasHelper::_itransport_SiteLayoutDetectorStructSeq_AliasHelper(const itransport::SiteLayoutDetectorStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStructSeq_get()),
    _data(new itransport::SiteLayoutDetectorStructSeq(_val)) {}

_itransport_SiteLayoutDetectorStructSeq_AliasHelper::_itransport_SiteLayoutDetectorStructSeq_AliasHelper(itransport::SiteLayoutDetectorStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStructSeq_get()),
    _data(_val) {}

_itransport_SiteLayoutDetectorStructSeq_AliasHelper::_itransport_SiteLayoutDetectorStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SiteLayoutDetectorStructSeq_get()),
    _data(new itransport::SiteLayoutDetectorStructSeq()) {}

_itransport_SiteLayoutDetectorStructSeq_AliasHelper::~_itransport_SiteLayoutDetectorStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SiteLayoutDetectorStructSeq_AliasHelper::_helper_info = "itransport::SiteLayoutDetectorStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SiteLayoutDetectorStructSeq& _val) {
  _a.replace(new _itransport_SiteLayoutDetectorStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SiteLayoutDetectorStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SiteLayoutDetectorStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SiteLayoutDetectorStructSeq_AliasHelper* helper = _itransport_SiteLayoutDetectorStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SiteLayoutDetectorStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SiteLayoutDetectorStruct& itransport::SiteLayoutDetectorStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SiteLayoutDetectorStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SiteLayoutDetectorStruct& itransport::SiteLayoutDetectorStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SiteLayoutDetectorStructSeq*)_ptr)[_index];
  static const itransport::SiteLayoutDetectorStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SiteLayoutDetectorStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SiteLayoutDetectorStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SiteLayoutDetectorStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStructSeq = _tc_SiteLayoutDetectorStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SiteLayoutDetectorStructSeq_get() {
  if(itransport::_tc_SiteLayoutDetectorStructSeq) return itransport::_tc_SiteLayoutDetectorStructSeq;

  static VISBoundContentTypeCode m__tc_SiteLayoutDetectorStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SiteLayoutDetectorStruct_get());
  VISAnyHelperManager::add(&m__tc_SiteLayoutDetectorStructSeq_elem,
                           _itransport_SiteLayoutDetectorStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SiteLayoutDetectorStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1,
   "IDL:itransport/SiteLayoutDetectorStructSeq:1.0",
   "SiteLayoutDetectorStructSeq", &m__tc_SiteLayoutDetectorStructSeq_elem);
  return &s__tc_SiteLayoutDetectorStructSeq;
}

#if defined(MSVCNEWDLL_BUG)
void *itransport::SMStructSeq::operator new(size_t ts) {
  return ::operator new(ts);
}
void itransport::SMStructSeq::operator delete(void *p) {
  ::operator delete(p);
}
#endif // MSVCNEWDLL_BUG

::itransport::SMStruct* itransport::SMStructSeq::allocbuf(::CORBA::ULong _nelems) {
  if (_nelems) {
    return new ::itransport::SMStruct[_nelems];
  }
  return (::itransport::SMStruct *)NULL;
}

void itransport::SMStructSeq::freebuf(::itransport::SMStruct *_data) {
  if (_data)
    delete[] _data;
}

itransport::SMStructSeq::SMStructSeq(::CORBA::ULong _max) {
  _num_allocated = _max;
  _count = 0;
  _contents = allocbuf(_num_allocated);
  _release_flag = 1;
}

itransport::SMStructSeq::SMStructSeq(::CORBA::ULong _max, ::CORBA::ULong _len,
                                     ::itransport::SMStruct *_data,
                                     ::CORBA::Boolean _release) {
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

itransport::SMStructSeq::SMStructSeq(const itransport::SMStructSeq& _seq) {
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

itransport::SMStructSeq::~SMStructSeq() {
  if (_release_flag) 
    freebuf(_contents);
}

itransport::SMStructSeq& itransport::SMStructSeq::operator=(const itransport::SMStructSeq& _seq) {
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

void itransport::SMStructSeq::length(::CORBA::ULong _newlen) {
  if (_newlen > _num_allocated) {
    ::itransport::SMStruct *temp = allocbuf(_newlen);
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

void itransport::SMStructSeq::replace(::CORBA::ULong _max,
                                      ::CORBA::ULong _len, SMStruct *_data,
                                      ::CORBA::Boolean _release) {
  if (_release_flag) 
    freebuf(_contents);
  _num_allocated = _max;
  _count = _len;
  _contents = _data;
  _release_flag = _release;
}

::itransport::SMStruct *itransport::SMStructSeq::get_buffer(::CORBA::Boolean orphan) {
  if (orphan == (::CORBA::Boolean) 1) {
    if (_release_flag == (::CORBA::Boolean) 0)
      return (::itransport::SMStruct*)NULL;
    else {
      _release_flag = (::CORBA::Boolean) 0;
      return _contents;
    }
  } else
    return _contents;
}

const ::itransport::SMStruct* itransport::SMStructSeq::get_buffer() const {
  // Do not use const_cast here because it might not be supported by the compiler
  return (const ::itransport::SMStruct*)(void*)_contents;
}

::itransport::SMStruct& itransport::SMStructSeq::operator[](::CORBA::ULong _index) {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMStruct *_null = 0; return *_null;)
  }
  return _contents[_index];
}

const ::itransport::SMStruct& itransport::SMStructSeq::operator[](::CORBA::ULong _index) const {
  if (_index >= _count) {
    VISTHROW(::CORBA::BAD_PARAM())
    VISRETURN(static ::itransport::SMStruct *_null = 0; return (const ::itransport::SMStruct&)*_null;)
  }
  // Do not use const_cast here because it might not be supported by the compiler
  return *(const ::itransport::SMStruct*)(void*)&_contents[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStructSeq& _seq) {
  _strm << _seq._count;
  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm << _seq._contents[i];
  }
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStructSeq& _seq) {
  ::CORBA::ULong t_count;
  _strm >> t_count;

  if (t_count > _seq._count) {
    if (_seq._num_allocated < t_count) {
      if (_seq._release_flag)
        itransport::SMStructSeq::freebuf(_seq._contents);
      else
        _seq._release_flag = (::CORBA::Boolean) 1;
      _seq._contents = itransport::SMStructSeq::allocbuf(t_count);
      _seq._num_allocated = t_count;
    }
  }
  _seq._count = t_count;

  for (::CORBA::ULong i=0; i < _seq._count; i++) {
    _strm >> _seq._contents[i];
  }
  return _strm;
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStructSeq* _obj) {
  if (!_obj)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_obj;
  return _strm;
}
VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStructSeq_ptr& _obj) {
  _obj = new itransport::SMStructSeq();
  _strm >> *_obj;
  return _strm;
}

class  _itransport_SMStructSeq_AliasHelper : public VISAnyHelper {
  public:
    _itransport_SMStructSeq_AliasHelper(const itransport::SMStructSeq& _val);
    _itransport_SMStructSeq_AliasHelper(itransport::SMStructSeq *_val);
    _itransport_SMStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc);
    virtual ~_itransport_SMStructSeq_AliasHelper();

    VISAnyHelper* deep_copy() { return new _itransport_SMStructSeq_AliasHelper(*_data); }
    const void* value() { return (void*)_data; }
    ::CORBA::Long len() { return sizeof(itransport::SMStructSeq); }
    void print_value(VISostream& strm) { strm << *_data; }
    void write_value(VISostream& strm) const { strm << *_data; }
    void read_value(VISistream& strm) { strm >> *_data; }
    const char* helper_info() { return _helper_info; }

    static _itransport_SMStructSeq_AliasHelper* _downcast(VISAnyHelper* helper) {
      if (helper && helper->helper_info() == _helper_info)
        return (_itransport_SMStructSeq_AliasHelper*)helper;
      return (_itransport_SMStructSeq_AliasHelper*)NULL;
    }
    static VISAnyHelper* factory(::CORBA::TypeCode_ptr tc) {
      return new _itransport_SMStructSeq_AliasHelper(tc);
    };

  private:
    itransport::SMStructSeq* _data;
    static const char* _helper_info;
};

_itransport_SMStructSeq_AliasHelper::_itransport_SMStructSeq_AliasHelper(const itransport::SMStructSeq& _val)
  : VISAnyHelper(itransport::_tc_SMStructSeq_get()),
    _data(new itransport::SMStructSeq(_val)) {}

_itransport_SMStructSeq_AliasHelper::_itransport_SMStructSeq_AliasHelper(itransport::SMStructSeq *_val)
  : VISAnyHelper(itransport::_tc_SMStructSeq_get()), _data(_val) {}

_itransport_SMStructSeq_AliasHelper::_itransport_SMStructSeq_AliasHelper(::CORBA::TypeCode_ptr tc)
  : VISAnyHelper(itransport::_tc_SMStructSeq_get()),
    _data(new itransport::SMStructSeq()) {}

_itransport_SMStructSeq_AliasHelper::~_itransport_SMStructSeq_AliasHelper() { delete _data; }

const char* _itransport_SMStructSeq_AliasHelper::_helper_info = "itransport::SMStructSeq";

void itransport::_insert_into_any(::CORBA::Any& _a, const itransport::SMStructSeq& _val) {
  _a.replace(new _itransport_SMStructSeq_AliasHelper(_val));
}

::CORBA::Boolean itransport::_extract_from_any(const ::CORBA::Any& _a, itransport::SMStructSeq& _val){
  ::CORBA::TypeCode_var _tc(_a.type());
  if (!_tc->equivalent(itransport::_tc_SMStructSeq_get()))
    return (::CORBA::Boolean)0;
  _itransport_SMStructSeq_AliasHelper* helper = _itransport_SMStructSeq_AliasHelper::_downcast(_a.helper());
  if (helper) {
    _val = *(itransport::SMStructSeq*)helper->value();
    return (::CORBA::Boolean)1;
  }

  ::CORBA::MarshalOutBuffer obuf;
  _a.write_value(obuf);
  ::CORBA::MarshalInBuffer ibuf((char*)obuf.buffer(), obuf.length(), 1UL);
  ibuf >> _val;
  return (::CORBA::Boolean)1;
}

::itransport::SMStruct& itransport::SMStructSeq_var::operator[](::CORBA::ULong _index) {
  if (_ptr)
    return (*_ptr)[_index];
  static itransport::SMStructSeq _tmp;
  return _tmp[_index];
}

const ::itransport::SMStruct& itransport::SMStructSeq_var::operator[](::CORBA::ULong _index) const {
  if (_ptr)
    return (*(const itransport::SMStructSeq*)_ptr)[_index];
  static const itransport::SMStructSeq _tmp;
  return _tmp[_index];
}

VISostream& itransport::_marshal_in(VISostream& _strm, const itransport::SMStructSeq_var& _var) {
  if (!_var._ptr)
    VISTHROW(::CORBA::BAD_PARAM())
  else
    _strm << *_var._ptr;
  return _strm;
}

VISistream& itransport::_marshal_out(VISistream& _strm, itransport::SMStructSeq_var& _var) {
  if (!_var._ptr)
    _var._ptr = new itransport::SMStructSeq;
  _strm >> *_var._ptr;
  return _strm;
}
namespace itransport{ 
  ::CORBA::TypeCode_ptr _tc_SMStructSeq = _tc_SMStructSeq_get();
}
::CORBA::TypeCode_ptr itransport::_tc_SMStructSeq_get() {
  if(itransport::_tc_SMStructSeq) return itransport::_tc_SMStructSeq;

  static VISBoundContentTypeCode m__tc_SMStructSeq_elem(
   ::CORBA::tk_sequence, (::CORBA::Boolean)1, 0,
   ::itransport::_tc_SMStruct_get());
  VISAnyHelperManager::add(&m__tc_SMStructSeq_elem,
                           _itransport_SMStructSeq_AliasHelper::factory);

  static VISNamedContentTypeCode s__tc_SMStructSeq(
   ::CORBA::tk_alias, (::CORBA::Boolean)1, "IDL:itransport/SMStructSeq:1.0",
   "SMStructSeq", &m__tc_SMStructSeq_elem);
  return &s__tc_SMStructSeq;
}
