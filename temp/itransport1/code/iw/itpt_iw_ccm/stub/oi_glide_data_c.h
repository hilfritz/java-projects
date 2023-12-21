/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_glide_data_idl___client
#define __oi_glide_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  class  WordSeq;
  typedef WordSeq* WordSeq_ptr;

  class  WordSeq : private VISResource {
  private:
    ::CORBA::UShort *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::UShort *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::UShort* _data);

    WordSeq(::CORBA::ULong _max = 0);
    WordSeq(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::UShort *_data,
            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    WordSeq(const WordSeq&);
    virtual ~WordSeq();

    WordSeq& operator=(const WordSeq&);
    WordSeq& operator=(const WordSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::UShort *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::UShort *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::UShort* get_buffer() const;

    ::CORBA::UShort& operator[](::CORBA::ULong _index);
    const ::CORBA::UShort& operator[](::CORBA::ULong _index) const;

    static WordSeq *_duplicate(WordSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(WordSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const WordSeq&);
    friend VISistream& _marshal_out(VISistream&, WordSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const WordSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, WordSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_WordSeq;
  extern  ::CORBA::TypeCode_ptr _tc_WordSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const WordSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, WordSeq& _val);
  class  WordSeq_out;

  class  WordSeq_var {
    friend class WordSeq_out;
     private:
    WordSeq *_ptr;
     public:
    WordSeq_var() : _ptr((WordSeq*)NULL) {}
    WordSeq_var(WordSeq *_p) : _ptr(_p) {}
    WordSeq_var(const WordSeq_var& _var) :_ptr(WordSeq::_duplicate(_var._ptr)){}
    virtual ~WordSeq_var() { WordSeq::_release(_ptr); }
    WordSeq_var& operator=(WordSeq* _p) {
      WordSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    WordSeq_var& operator=(const WordSeq_var& _var) {
      WordSeq::_release(_ptr);
      _ptr = WordSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator WordSeq*() const { return _ptr; }

    WordSeq* operator->() { return _ptr; }
    const WordSeq* operator->() const { return _ptr; }

    operator WordSeq&() { return *_ptr; }
    operator const WordSeq&() const { return *_ptr; }

    const WordSeq& in() const { return *_ptr; }
    WordSeq& inout() { return *_ptr; }
    WordSeq_ptr & out() {
      WordSeq::_release(_ptr);
      _ptr = (WordSeq *)NULL;
      return _ptr;
    }

    WordSeq* _retn() {
      WordSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (WordSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const WordSeq_var&);
    friend VISistream& _marshal_out(VISistream&, WordSeq_var&);

    ::CORBA::UShort& operator[](::CORBA::ULong _index);
    const ::CORBA::UShort& operator[](::CORBA::ULong _index) const;

  };
  class  WordSeq_out {
    private:
      WordSeq_ptr& _ptr;
      static WordSeq* _nil() { return (WordSeq*)NULL; }

      void operator=(const WordSeq_out&);
      void operator=(const WordSeq_var&);
    public:
      WordSeq_out(const WordSeq_out& _o) : _ptr(_o._ptr) {}
      WordSeq_out(WordSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      WordSeq_out(WordSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      WordSeq_out& operator=(WordSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator WordSeq_ptr&() { return _ptr; }
      WordSeq_ptr& ptr() { return _ptr; }
      WordSeq* operator->() { return _ptr; }
  };
  class  LongSeq;
  typedef LongSeq* LongSeq_ptr;

  class  LongSeq : private VISResource {
  private:
    ::CORBA::Long *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Long *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Long* _data);

    LongSeq(::CORBA::ULong _max = 0);
    LongSeq(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::Long *_data,
            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    LongSeq(const LongSeq&);
    virtual ~LongSeq();

    LongSeq& operator=(const LongSeq&);
    LongSeq& operator=(const LongSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Long *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Long *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Long* get_buffer() const;

    ::CORBA::Long& operator[](::CORBA::ULong _index);
    const ::CORBA::Long& operator[](::CORBA::ULong _index) const;

    static LongSeq *_duplicate(LongSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(LongSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const LongSeq&);
    friend VISistream& _marshal_out(VISistream&, LongSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const LongSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LongSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_LongSeq;
  extern  ::CORBA::TypeCode_ptr _tc_LongSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const LongSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LongSeq& _val);
  class  LongSeq_out;

  class  LongSeq_var {
    friend class LongSeq_out;
     private:
    LongSeq *_ptr;
     public:
    LongSeq_var() : _ptr((LongSeq*)NULL) {}
    LongSeq_var(LongSeq *_p) : _ptr(_p) {}
    LongSeq_var(const LongSeq_var& _var) :_ptr(LongSeq::_duplicate(_var._ptr)){}
    virtual ~LongSeq_var() { LongSeq::_release(_ptr); }
    LongSeq_var& operator=(LongSeq* _p) {
      LongSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    LongSeq_var& operator=(const LongSeq_var& _var) {
      LongSeq::_release(_ptr);
      _ptr = LongSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator LongSeq*() const { return _ptr; }

    LongSeq* operator->() { return _ptr; }
    const LongSeq* operator->() const { return _ptr; }

    operator LongSeq&() { return *_ptr; }
    operator const LongSeq&() const { return *_ptr; }

    const LongSeq& in() const { return *_ptr; }
    LongSeq& inout() { return *_ptr; }
    LongSeq_ptr & out() {
      LongSeq::_release(_ptr);
      _ptr = (LongSeq *)NULL;
      return _ptr;
    }

    LongSeq* _retn() {
      LongSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (LongSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const LongSeq_var&);
    friend VISistream& _marshal_out(VISistream&, LongSeq_var&);

    ::CORBA::Long& operator[](::CORBA::ULong _index);
    const ::CORBA::Long& operator[](::CORBA::ULong _index) const;

  };
  class  LongSeq_out {
    private:
      LongSeq_ptr& _ptr;
      static LongSeq* _nil() { return (LongSeq*)NULL; }

      void operator=(const LongSeq_out&);
      void operator=(const LongSeq_var&);
    public:
      LongSeq_out(const LongSeq_out& _o) : _ptr(_o._ptr) {}
      LongSeq_out(LongSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      LongSeq_out(LongSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      LongSeq_out& operator=(LongSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator LongSeq_ptr&() { return _ptr; }
      LongSeq_ptr& ptr() { return _ptr; }
      LongSeq* operator->() { return _ptr; }
  };
  class  ssBitmapSeq;
  typedef ssBitmapSeq* ssBitmapSeq_ptr;

  class  ssBitmapSeq : private VISResource {
  private:
    ::CORBA::ULong *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::ULong *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::ULong* _data);

    ssBitmapSeq();
    ssBitmapSeq(::CORBA::ULong length, ::CORBA::ULong *_data,
                ::CORBA::Boolean release = (::CORBA::Boolean)0);
    ssBitmapSeq(const ssBitmapSeq&);
    virtual ~ssBitmapSeq();

    ssBitmapSeq& operator=(const ssBitmapSeq&);
    ssBitmapSeq& operator=(const ssBitmapSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return 8; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _len, ::CORBA::ULong *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::ULong *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::ULong* get_buffer() const;

    ::CORBA::ULong& operator[](::CORBA::ULong _index);
    const ::CORBA::ULong& operator[](::CORBA::ULong _index) const;

    static ssBitmapSeq *_duplicate(ssBitmapSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(ssBitmapSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const ssBitmapSeq&);
    friend VISistream& _marshal_out(VISistream&, ssBitmapSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const ssBitmapSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ssBitmapSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_ssBitmapSeq;
  extern  ::CORBA::TypeCode_ptr _tc_ssBitmapSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const ssBitmapSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ssBitmapSeq& _val);
  class  ssBitmapSeq_out;

  class  ssBitmapSeq_var {
    friend class ssBitmapSeq_out;
     private:
    ssBitmapSeq *_ptr;
     public:
    ssBitmapSeq_var() : _ptr((ssBitmapSeq*)NULL) {}
    ssBitmapSeq_var(ssBitmapSeq *_p) : _ptr(_p) {}
    ssBitmapSeq_var(const ssBitmapSeq_var& _var) :_ptr(ssBitmapSeq::_duplicate(_var._ptr)){}
    virtual ~ssBitmapSeq_var() { ssBitmapSeq::_release(_ptr); }
    ssBitmapSeq_var& operator=(ssBitmapSeq* _p) {
      ssBitmapSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    ssBitmapSeq_var& operator=(const ssBitmapSeq_var& _var) {
      ssBitmapSeq::_release(_ptr);
      _ptr = ssBitmapSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator ssBitmapSeq*() const { return _ptr; }

    ssBitmapSeq* operator->() { return _ptr; }
    const ssBitmapSeq* operator->() const { return _ptr; }

    operator ssBitmapSeq&() { return *_ptr; }
    operator const ssBitmapSeq&() const { return *_ptr; }

    const ssBitmapSeq& in() const { return *_ptr; }
    ssBitmapSeq& inout() { return *_ptr; }
    ssBitmapSeq_ptr & out() {
      ssBitmapSeq::_release(_ptr);
      _ptr = (ssBitmapSeq *)NULL;
      return _ptr;
    }

    ssBitmapSeq* _retn() {
      ssBitmapSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (ssBitmapSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ssBitmapSeq_var&);
    friend VISistream& _marshal_out(VISistream&, ssBitmapSeq_var&);

    ::CORBA::ULong& operator[](::CORBA::ULong _index);
    const ::CORBA::ULong& operator[](::CORBA::ULong _index) const;

  };
  class  ssBitmapSeq_out {
    private:
      ssBitmapSeq_ptr& _ptr;
      static ssBitmapSeq* _nil() { return (ssBitmapSeq*)NULL; }

      void operator=(const ssBitmapSeq_out&);
      void operator=(const ssBitmapSeq_var&);
    public:
      ssBitmapSeq_out(const ssBitmapSeq_out& _o) : _ptr(_o._ptr) {}
      ssBitmapSeq_out(ssBitmapSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ssBitmapSeq_out(ssBitmapSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ssBitmapSeq_out& operator=(ssBitmapSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator ssBitmapSeq_ptr&() { return _ptr; }
      ssBitmapSeq_ptr& ptr() { return _ptr; }
      ssBitmapSeq* operator->() { return _ptr; }
  };
  class  octetSeq;
  typedef octetSeq* octetSeq_ptr;

  class  octetSeq : private VISResource {
  private:
    ::CORBA::Octet *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Octet *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Octet* _data);

    octetSeq(::CORBA::ULong _max = 0);
    octetSeq(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::Octet *_data,
             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    octetSeq(const octetSeq&);
    virtual ~octetSeq();

    octetSeq& operator=(const octetSeq&);
    octetSeq& operator=(const octetSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Octet *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Octet *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Octet* get_buffer() const;

    ::CORBA::Octet& operator[](::CORBA::ULong _index);
    const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

    static octetSeq *_duplicate(octetSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(octetSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const octetSeq&);
    friend VISistream& _marshal_out(VISistream&, octetSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const octetSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, octetSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_octetSeq;
  extern  ::CORBA::TypeCode_ptr _tc_octetSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const octetSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, octetSeq& _val);
  class  octetSeq_out;

  class  octetSeq_var {
    friend class octetSeq_out;
     private:
    octetSeq *_ptr;
     public:
    octetSeq_var() : _ptr((octetSeq*)NULL) {}
    octetSeq_var(octetSeq *_p) : _ptr(_p) {}
    octetSeq_var(const octetSeq_var& _var) :_ptr(octetSeq::_duplicate(_var._ptr)){}
    virtual ~octetSeq_var() { octetSeq::_release(_ptr); }
    octetSeq_var& operator=(octetSeq* _p) {
      octetSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    octetSeq_var& operator=(const octetSeq_var& _var) {
      octetSeq::_release(_ptr);
      _ptr = octetSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator octetSeq*() const { return _ptr; }

    octetSeq* operator->() { return _ptr; }
    const octetSeq* operator->() const { return _ptr; }

    operator octetSeq&() { return *_ptr; }
    operator const octetSeq&() const { return *_ptr; }

    const octetSeq& in() const { return *_ptr; }
    octetSeq& inout() { return *_ptr; }
    octetSeq_ptr & out() {
      octetSeq::_release(_ptr);
      _ptr = (octetSeq *)NULL;
      return _ptr;
    }

    octetSeq* _retn() {
      octetSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (octetSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const octetSeq_var&);
    friend VISistream& _marshal_out(VISistream&, octetSeq_var&);

    ::CORBA::Octet& operator[](::CORBA::ULong _index);
    const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

  };
  class  octetSeq_out {
    private:
      octetSeq_ptr& _ptr;
      static octetSeq* _nil() { return (octetSeq*)NULL; }

      void operator=(const octetSeq_out&);
      void operator=(const octetSeq_var&);
    public:
      octetSeq_out(const octetSeq_out& _o) : _ptr(_o._ptr) {}
      octetSeq_out(octetSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      octetSeq_out(octetSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      octetSeq_out& operator=(octetSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator octetSeq_ptr&() { return _ptr; }
      octetSeq_ptr& ptr() { return _ptr; }
      octetSeq* operator->() { return _ptr; }
  };
  class  StringSeq;
  typedef StringSeq* StringSeq_ptr;

  class  StringSeq : private VISResource {
  private:
    char* *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static char* *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(char** _data);
    static void freebuf_elems(char* *_data, ::CORBA::ULong _nelems);

    class  Sequence_StringSeq {
      friend class StringSeq;
       private:
      ::CORBA::Boolean _release_flag;
      char* &_ptr;

      void release() {
        if (_release_flag) {
          ::CORBA::string_free(_ptr);
          _ptr = (char *) NULL;
        }
      }

   public:
      Sequence_StringSeq(char* &_p, ::CORBA::Boolean _rel)
       : _ptr(_p), _release_flag(_rel) {}

      Sequence_StringSeq(const Sequence_StringSeq& _seq)
       : _ptr(_seq._ptr), _release_flag(_seq._release_flag) {}

      Sequence_StringSeq& operator=(const char *_p) {
        if (_ptr != _p) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_StringSeq& operator=(const ::CORBA::String_var &_p) {
        const char *ptr = _p;
        if (_ptr != ptr) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_StringSeq& operator=(char* _p) {
        if (_ptr != _p) {
          release();
          _ptr = _p;
        }
        return *this;
      }

      Sequence_StringSeq& operator=(const Sequence_StringSeq& _p) {
        if (_ptr != _p._ptr) {
          if (_release_flag) {
            release();
            _ptr = ::CORBA::string_dup(_p._ptr);
          } else
            _ptr = _p._ptr;
        }
        return *this;
      }

      operator const char* () const { return _ptr; }
      operator char* () { return _ptr; }
    };

    StringSeq(::CORBA::ULong _max = 0);
    StringSeq(::CORBA::ULong max, ::CORBA::ULong length, char* *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    StringSeq(const StringSeq&);
    virtual ~StringSeq();

    StringSeq& operator=(const StringSeq&);
    StringSeq& operator=(const StringSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, char* *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    char* *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const char* const * get_buffer() const;

    Sequence_StringSeq operator[](::CORBA::ULong _index);
    const Sequence_StringSeq operator[](::CORBA::ULong _index) const;

    static StringSeq *_duplicate(StringSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(StringSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const StringSeq&);
    friend VISistream& _marshal_out(VISistream&, StringSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const StringSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, StringSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_StringSeq;
  extern  ::CORBA::TypeCode_ptr _tc_StringSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const StringSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, StringSeq& _val);
  class  StringSeq_out;

  class  StringSeq_var {
    friend class StringSeq_out;
     private:
    StringSeq *_ptr;
     public:
    StringSeq_var() : _ptr((StringSeq*)NULL) {}
    StringSeq_var(StringSeq *_p) : _ptr(_p) {}
    StringSeq_var(const StringSeq_var& _var) :_ptr(StringSeq::_duplicate(_var._ptr)){}
    virtual ~StringSeq_var() { StringSeq::_release(_ptr); }
    StringSeq_var& operator=(StringSeq* _p) {
      StringSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    StringSeq_var& operator=(const StringSeq_var& _var) {
      StringSeq::_release(_ptr);
      _ptr = StringSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator StringSeq*() const { return _ptr; }

    StringSeq* operator->() { return _ptr; }
    const StringSeq* operator->() const { return _ptr; }

    operator StringSeq&() { return *_ptr; }
    operator const StringSeq&() const { return *_ptr; }

    const StringSeq& in() const { return *_ptr; }
    StringSeq& inout() { return *_ptr; }
    StringSeq_ptr & out() {
      StringSeq::_release(_ptr);
      _ptr = (StringSeq *)NULL;
      return _ptr;
    }

    StringSeq* _retn() {
      StringSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (StringSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const StringSeq_var&);
    friend VISistream& _marshal_out(VISistream&, StringSeq_var&);

    StringSeq::Sequence_StringSeq operator[](::CORBA::ULong _index);
    const StringSeq::Sequence_StringSeq operator[](::CORBA::ULong _index) const;

  };
  class  StringSeq_out {
    private:
      StringSeq_ptr& _ptr;
      static StringSeq* _nil() { return (StringSeq*)NULL; }

      void operator=(const StringSeq_out&);
      void operator=(const StringSeq_var&);
    public:
      StringSeq_out(const StringSeq_out& _o) : _ptr(_o._ptr) {}
      StringSeq_out(StringSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      StringSeq_out(StringSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      StringSeq_out& operator=(StringSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator StringSeq_ptr&() { return _ptr; }
      StringSeq_ptr& ptr() { return _ptr; }
      StringSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteSSStruct
  struct  SiteSSStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort ssNo;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteSSStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteSSStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSSStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSSStruct*& _obj);

  };
  typedef SiteSSStruct * SiteSSStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteSSStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSSStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSSStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSSStruct& _val);

  class  SiteSSStruct_var {
  private:
    SiteSSStruct_ptr _ptr;
  public:
    SiteSSStruct_var() : _ptr((SiteSSStruct*)NULL) {}
    SiteSSStruct_var(SiteSSStruct *_p) : _ptr(_p) {}

    SiteSSStruct_var(const SiteSSStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteSSStruct(*_var._ptr)) : (SiteSSStruct*)NULL;
    }

    virtual ~SiteSSStruct_var() { delete _ptr; }
    SiteSSStruct_var& operator=(SiteSSStruct* _p);
    SiteSSStruct_var& operator=(const SiteSSStruct_var& _var);
    operator SiteSSStruct*() const { return _ptr; }

    SiteSSStruct* operator->() { return _ptr; }
    const SiteSSStruct* operator->() const { return _ptr; }

    operator SiteSSStruct&() { return *_ptr; }
    operator const SiteSSStruct&() const { return *_ptr; }

    const SiteSSStruct& in() const { return *_ptr; }
    SiteSSStruct& inout() { return *_ptr; }
    SiteSSStruct& out() { return *_ptr; }
    SiteSSStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteSSStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSSStruct_var&);
  };
  typedef SiteSSStruct& SiteSSStruct_out;
  class  SiteSSStructSeq;
  typedef SiteSSStructSeq* SiteSSStructSeq_ptr;

  class  SiteSSStructSeq : private VISResource {
  private:
    SiteSSStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteSSStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteSSStruct* _data);

    SiteSSStructSeq(::CORBA::ULong _max = 0);
    SiteSSStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                    SiteSSStruct *_data,
                    ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteSSStructSeq(const SiteSSStructSeq&);
    virtual ~SiteSSStructSeq();

    SiteSSStructSeq& operator=(const SiteSSStructSeq&);
    SiteSSStructSeq& operator=(const SiteSSStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteSSStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteSSStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteSSStruct* get_buffer() const;

    SiteSSStruct& operator[](::CORBA::ULong _index);
    const SiteSSStruct& operator[](::CORBA::ULong _index) const;

    static SiteSSStructSeq *_duplicate(SiteSSStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteSSStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteSSStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteSSStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSSStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSSStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteSSStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSSStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSSStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSSStructSeq& _val);
  class  SiteSSStructSeq_out;

  class  SiteSSStructSeq_var {
    friend class SiteSSStructSeq_out;
     private:
    SiteSSStructSeq *_ptr;
     public:
    SiteSSStructSeq_var() : _ptr((SiteSSStructSeq*)NULL) {}
    SiteSSStructSeq_var(SiteSSStructSeq *_p) : _ptr(_p) {}
    SiteSSStructSeq_var(const SiteSSStructSeq_var& _var) :_ptr(SiteSSStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteSSStructSeq_var() { SiteSSStructSeq::_release(_ptr); }
    SiteSSStructSeq_var& operator=(SiteSSStructSeq* _p) {
      SiteSSStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteSSStructSeq_var& operator=(const SiteSSStructSeq_var& _var) {
      SiteSSStructSeq::_release(_ptr);
      _ptr = SiteSSStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteSSStructSeq*() const { return _ptr; }

    SiteSSStructSeq* operator->() { return _ptr; }
    const SiteSSStructSeq* operator->() const { return _ptr; }

    operator SiteSSStructSeq&() { return *_ptr; }
    operator const SiteSSStructSeq&() const { return *_ptr; }

    const SiteSSStructSeq& in() const { return *_ptr; }
    SiteSSStructSeq& inout() { return *_ptr; }
    SiteSSStructSeq_ptr & out() {
      SiteSSStructSeq::_release(_ptr);
      _ptr = (SiteSSStructSeq *)NULL;
      return _ptr;
    }

    SiteSSStructSeq* _retn() {
      SiteSSStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteSSStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteSSStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSSStructSeq_var&);

    SiteSSStruct& operator[](::CORBA::ULong _index);
    const SiteSSStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteSSStructSeq_out {
    private:
      SiteSSStructSeq_ptr& _ptr;
      static SiteSSStructSeq* _nil() { return (SiteSSStructSeq*)NULL; }

      void operator=(const SiteSSStructSeq_out&);
      void operator=(const SiteSSStructSeq_var&);
    public:
      SiteSSStructSeq_out(const SiteSSStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteSSStructSeq_out(SiteSSStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteSSStructSeq_out(SiteSSStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteSSStructSeq_out& operator=(SiteSSStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteSSStructSeq_ptr&() { return _ptr; }
      SiteSSStructSeq_ptr& ptr() { return _ptr; }
      SiteSSStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::GreenWindowReqStruct
  struct  GreenWindowReqStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort startTime;
    ::CORBA::UShort duration;
    ::CORBA::UShort phaseMask;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const GreenWindowReqStruct&);
    friend VISistream& _marshal_out(VISistream&, GreenWindowReqStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const GreenWindowReqStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, GreenWindowReqStruct*& _obj);

  };
  typedef GreenWindowReqStruct * GreenWindowReqStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStruct;
  extern  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const GreenWindowReqStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, GreenWindowReqStruct& _val);

  class  GreenWindowReqStruct_var {
  private:
    GreenWindowReqStruct_ptr _ptr;
  public:
    GreenWindowReqStruct_var() : _ptr((GreenWindowReqStruct*)NULL) {}
    GreenWindowReqStruct_var(GreenWindowReqStruct *_p) : _ptr(_p) {}

    GreenWindowReqStruct_var(const GreenWindowReqStruct_var& _var) {
      _ptr = _var._ptr ? (new GreenWindowReqStruct(*_var._ptr)) : (GreenWindowReqStruct*)NULL;
    }

    virtual ~GreenWindowReqStruct_var() { delete _ptr; }
    GreenWindowReqStruct_var& operator=(GreenWindowReqStruct* _p);
    GreenWindowReqStruct_var& operator=(const GreenWindowReqStruct_var& _var);
    operator GreenWindowReqStruct*() const { return _ptr; }

    GreenWindowReqStruct* operator->() { return _ptr; }
    const GreenWindowReqStruct* operator->() const { return _ptr; }

    operator GreenWindowReqStruct&() { return *_ptr; }
    operator const GreenWindowReqStruct&() const { return *_ptr; }

    const GreenWindowReqStruct& in() const { return *_ptr; }
    GreenWindowReqStruct& inout() { return *_ptr; }
    GreenWindowReqStruct& out() { return *_ptr; }
    GreenWindowReqStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const GreenWindowReqStruct_var&);
    friend VISistream& _marshal_out(VISistream&, GreenWindowReqStruct_var&);
  };
  typedef GreenWindowReqStruct& GreenWindowReqStruct_out;
  class  GreenWindowReqStructSeq;
  typedef GreenWindowReqStructSeq* GreenWindowReqStructSeq_ptr;

  class  GreenWindowReqStructSeq : private VISResource {
  private:
    GreenWindowReqStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static GreenWindowReqStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(GreenWindowReqStruct* _data);

    GreenWindowReqStructSeq(::CORBA::ULong _max = 0);
    GreenWindowReqStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                            GreenWindowReqStruct *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    GreenWindowReqStructSeq(const GreenWindowReqStructSeq&);
    virtual ~GreenWindowReqStructSeq();

    GreenWindowReqStructSeq& operator=(const GreenWindowReqStructSeq&);
    GreenWindowReqStructSeq& operator=(const GreenWindowReqStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 GreenWindowReqStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    GreenWindowReqStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const GreenWindowReqStruct* get_buffer() const;

    GreenWindowReqStruct& operator[](::CORBA::ULong _index);
    const GreenWindowReqStruct& operator[](::CORBA::ULong _index) const;

    static GreenWindowReqStructSeq *_duplicate(GreenWindowReqStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(GreenWindowReqStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const GreenWindowReqStructSeq&);
    friend VISistream& _marshal_out(VISistream&, GreenWindowReqStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const GreenWindowReqStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, GreenWindowReqStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_GreenWindowReqStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const GreenWindowReqStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, GreenWindowReqStructSeq& _val);
  class  GreenWindowReqStructSeq_out;

  class  GreenWindowReqStructSeq_var {
    friend class GreenWindowReqStructSeq_out;
     private:
    GreenWindowReqStructSeq *_ptr;
     public:
    GreenWindowReqStructSeq_var() : _ptr((GreenWindowReqStructSeq*)NULL) {}
    GreenWindowReqStructSeq_var(GreenWindowReqStructSeq *_p) : _ptr(_p) {}
    GreenWindowReqStructSeq_var(const GreenWindowReqStructSeq_var& _var) :_ptr(GreenWindowReqStructSeq::_duplicate(_var._ptr)){}
    virtual ~GreenWindowReqStructSeq_var() { GreenWindowReqStructSeq::_release(_ptr); }
    GreenWindowReqStructSeq_var& operator=(GreenWindowReqStructSeq* _p) {
      GreenWindowReqStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    GreenWindowReqStructSeq_var& operator=(const GreenWindowReqStructSeq_var& _var) {
      GreenWindowReqStructSeq::_release(_ptr);
      _ptr = GreenWindowReqStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator GreenWindowReqStructSeq*() const { return _ptr; }

    GreenWindowReqStructSeq* operator->() { return _ptr; }
    const GreenWindowReqStructSeq* operator->() const { return _ptr; }

    operator GreenWindowReqStructSeq&() { return *_ptr; }
    operator const GreenWindowReqStructSeq&() const { return *_ptr; }

    const GreenWindowReqStructSeq& in() const { return *_ptr; }
    GreenWindowReqStructSeq& inout() { return *_ptr; }
    GreenWindowReqStructSeq_ptr & out() {
      GreenWindowReqStructSeq::_release(_ptr);
      _ptr = (GreenWindowReqStructSeq *)NULL;
      return _ptr;
    }

    GreenWindowReqStructSeq* _retn() {
      GreenWindowReqStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (GreenWindowReqStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const GreenWindowReqStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, GreenWindowReqStructSeq_var&);

    GreenWindowReqStruct& operator[](::CORBA::ULong _index);
    const GreenWindowReqStruct& operator[](::CORBA::ULong _index) const;

  };
  class  GreenWindowReqStructSeq_out {
    private:
      GreenWindowReqStructSeq_ptr& _ptr;
      static GreenWindowReqStructSeq* _nil() { return (GreenWindowReqStructSeq*)NULL; }

      void operator=(const GreenWindowReqStructSeq_out&);
      void operator=(const GreenWindowReqStructSeq_var&);
    public:
      GreenWindowReqStructSeq_out(const GreenWindowReqStructSeq_out& _o) : _ptr(_o._ptr) {}
      GreenWindowReqStructSeq_out(GreenWindowReqStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      GreenWindowReqStructSeq_out(GreenWindowReqStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      GreenWindowReqStructSeq_out& operator=(GreenWindowReqStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator GreenWindowReqStructSeq_ptr&() { return _ptr; }
      GreenWindowReqStructSeq_ptr& ptr() { return _ptr; }
      GreenWindowReqStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Tech_Alarm_GLIDE
  struct  Tech_Alarm_GLIDE {

    ::CORBA::String_var alarm_id;
    ::CORBA::Long source_id;
    ::CORBA::Long node_id;
    ::CORBA::Long alarm_type;
    ::CORBA::String_var frn;
    ::CORBA::Octet zoneId;
    ::CORBA::String_var status;
    ::CORBA::LongLong ackDate;
    ::CORBA::LongLong detectDate;
    ::CORBA::LongLong clearDate;
    ::CORBA::Short count;
    ::CORBA::String_var userId;
    ::CORBA::Octet glid_userid;
    ::CORBA::ULong raw_alarm_id;
    ::CORBA::String_var remarks;
    ::CORBA::String_var desc;
    ::CORBA::String_var UMH_send_flag;
    ::CORBA::LongLong report_time;
    ::CORBA::Octet work_order_priority;
    ::CORBA::String_var reported_failure_class;
    ::CORBA::String_var UMH_remarks;
    ::CORBA::String_var reported_by;
    ::CORBA::String_var caller_name;
    ::CORBA::String_var caller_contact_no;
    ::CORBA::LongLong caller_time;
    ::CORBA::String_var cso_name;
    ::CORBA::Boolean dup;
    ::CORBA::UShort caller_Origin;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_GLIDE&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_GLIDE&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_GLIDE* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_GLIDE*& _obj);

  };
  typedef Tech_Alarm_GLIDE * Tech_Alarm_GLIDE_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_GLIDE& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_GLIDE& _val);

  class  Tech_Alarm_GLIDE_out;

  class  Tech_Alarm_GLIDE_var {
    friend class Tech_Alarm_GLIDE_out;
  private:
    Tech_Alarm_GLIDE_ptr _ptr;
  public:
    Tech_Alarm_GLIDE_var() : _ptr((Tech_Alarm_GLIDE*)NULL) {}
    Tech_Alarm_GLIDE_var(Tech_Alarm_GLIDE *_p) : _ptr(_p) {}

    Tech_Alarm_GLIDE_var(const Tech_Alarm_GLIDE_var& _var) {
      _ptr = _var._ptr ? (new Tech_Alarm_GLIDE(*_var._ptr)) : (Tech_Alarm_GLIDE*)NULL;
    }

    virtual ~Tech_Alarm_GLIDE_var() { delete _ptr; }
    Tech_Alarm_GLIDE_var& operator=(Tech_Alarm_GLIDE* _p);
    Tech_Alarm_GLIDE_var& operator=(const Tech_Alarm_GLIDE_var& _var);
    operator Tech_Alarm_GLIDE*() const { return _ptr; }

    Tech_Alarm_GLIDE* operator->() { return _ptr; }
    const Tech_Alarm_GLIDE* operator->() const { return _ptr; }

    operator Tech_Alarm_GLIDE&() { return *_ptr; }
    operator const Tech_Alarm_GLIDE&() const { return *_ptr; }

    const Tech_Alarm_GLIDE& in() const { return *_ptr; }
    Tech_Alarm_GLIDE& inout() { return *_ptr; }
    Tech_Alarm_GLIDE_ptr& out() {
      delete _ptr;
      _ptr = (Tech_Alarm_GLIDE_ptr) NULL;
      return _ptr;
    }

    Tech_Alarm_GLIDE_ptr _retn() {
      Tech_Alarm_GLIDE_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Tech_Alarm_GLIDE_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_GLIDE_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_GLIDE_var&);
  };
  class  Tech_Alarm_GLIDE_out {
    private:
      Tech_Alarm_GLIDE_ptr& _ptr;
      static Tech_Alarm_GLIDE* _nil() { return (Tech_Alarm_GLIDE*)NULL; }

      void operator=(const Tech_Alarm_GLIDE_out&);
      void operator=(const Tech_Alarm_GLIDE_var&);
    public:
      Tech_Alarm_GLIDE_out(const Tech_Alarm_GLIDE_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_GLIDE_out(Tech_Alarm_GLIDE_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_GLIDE_out(Tech_Alarm_GLIDE_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_GLIDE_out& operator=(Tech_Alarm_GLIDE* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_GLIDE_ptr&() { return _ptr; }
      Tech_Alarm_GLIDE_ptr& ptr() { return _ptr; }
      Tech_Alarm_GLIDE* operator->() { return _ptr; }
  };
  class  Tech_Alarm_GLIDE_Seq;
  typedef Tech_Alarm_GLIDE_Seq* Tech_Alarm_GLIDE_Seq_ptr;

  class  Tech_Alarm_GLIDE_Seq : private VISResource {
  private:
    Tech_Alarm_GLIDE *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Tech_Alarm_GLIDE *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Tech_Alarm_GLIDE* _data);

    Tech_Alarm_GLIDE_Seq(::CORBA::ULong _max = 0);
    Tech_Alarm_GLIDE_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                         Tech_Alarm_GLIDE *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Tech_Alarm_GLIDE_Seq(const Tech_Alarm_GLIDE_Seq&);
    virtual ~Tech_Alarm_GLIDE_Seq();

    Tech_Alarm_GLIDE_Seq& operator=(const Tech_Alarm_GLIDE_Seq&);
    Tech_Alarm_GLIDE_Seq& operator=(const Tech_Alarm_GLIDE_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Tech_Alarm_GLIDE *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Tech_Alarm_GLIDE *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Tech_Alarm_GLIDE* get_buffer() const;

    Tech_Alarm_GLIDE& operator[](::CORBA::ULong _index);
    const Tech_Alarm_GLIDE& operator[](::CORBA::ULong _index) const;

    static Tech_Alarm_GLIDE_Seq *_duplicate(Tech_Alarm_GLIDE_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Tech_Alarm_GLIDE_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_GLIDE_Seq&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_GLIDE_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_GLIDE_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_GLIDE_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_GLIDE_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_GLIDE_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_GLIDE_Seq& _val);
  class  Tech_Alarm_GLIDE_Seq_out;

  class  Tech_Alarm_GLIDE_Seq_var {
    friend class Tech_Alarm_GLIDE_Seq_out;
     private:
    Tech_Alarm_GLIDE_Seq *_ptr;
     public:
    Tech_Alarm_GLIDE_Seq_var() : _ptr((Tech_Alarm_GLIDE_Seq*)NULL) {}
    Tech_Alarm_GLIDE_Seq_var(Tech_Alarm_GLIDE_Seq *_p) : _ptr(_p) {}
    Tech_Alarm_GLIDE_Seq_var(const Tech_Alarm_GLIDE_Seq_var& _var) :_ptr(Tech_Alarm_GLIDE_Seq::_duplicate(_var._ptr)){}
    virtual ~Tech_Alarm_GLIDE_Seq_var() { Tech_Alarm_GLIDE_Seq::_release(_ptr); }
    Tech_Alarm_GLIDE_Seq_var& operator=(Tech_Alarm_GLIDE_Seq* _p) {
      Tech_Alarm_GLIDE_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Tech_Alarm_GLIDE_Seq_var& operator=(const Tech_Alarm_GLIDE_Seq_var& _var) {
      Tech_Alarm_GLIDE_Seq::_release(_ptr);
      _ptr = Tech_Alarm_GLIDE_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Tech_Alarm_GLIDE_Seq*() const { return _ptr; }

    Tech_Alarm_GLIDE_Seq* operator->() { return _ptr; }
    const Tech_Alarm_GLIDE_Seq* operator->() const { return _ptr; }

    operator Tech_Alarm_GLIDE_Seq&() { return *_ptr; }
    operator const Tech_Alarm_GLIDE_Seq&() const { return *_ptr; }

    const Tech_Alarm_GLIDE_Seq& in() const { return *_ptr; }
    Tech_Alarm_GLIDE_Seq& inout() { return *_ptr; }
    Tech_Alarm_GLIDE_Seq_ptr & out() {
      Tech_Alarm_GLIDE_Seq::_release(_ptr);
      _ptr = (Tech_Alarm_GLIDE_Seq *)NULL;
      return _ptr;
    }

    Tech_Alarm_GLIDE_Seq* _retn() {
      Tech_Alarm_GLIDE_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Tech_Alarm_GLIDE_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_GLIDE_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_GLIDE_Seq_var&);

    Tech_Alarm_GLIDE& operator[](::CORBA::ULong _index);
    const Tech_Alarm_GLIDE& operator[](::CORBA::ULong _index) const;

  };
  class  Tech_Alarm_GLIDE_Seq_out {
    private:
      Tech_Alarm_GLIDE_Seq_ptr& _ptr;
      static Tech_Alarm_GLIDE_Seq* _nil() { return (Tech_Alarm_GLIDE_Seq*)NULL; }

      void operator=(const Tech_Alarm_GLIDE_Seq_out&);
      void operator=(const Tech_Alarm_GLIDE_Seq_var&);
    public:
      Tech_Alarm_GLIDE_Seq_out(const Tech_Alarm_GLIDE_Seq_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_GLIDE_Seq_out(Tech_Alarm_GLIDE_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_GLIDE_Seq_out(Tech_Alarm_GLIDE_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_GLIDE_Seq_out& operator=(Tech_Alarm_GLIDE_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_GLIDE_Seq_ptr&() { return _ptr; }
      Tech_Alarm_GLIDE_Seq_ptr& ptr() { return _ptr; }
      Tech_Alarm_GLIDE_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::DetectorCountStruct
  struct  DetectorCountStruct {

    ::CORBA::Octet detId;
    ::CORBA::Short detCount;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const DetectorCountStruct&);
    friend VISistream& _marshal_out(VISistream&, DetectorCountStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const DetectorCountStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, DetectorCountStruct*& _obj);

  };
  typedef DetectorCountStruct * DetectorCountStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_DetectorCountStruct;
  extern  ::CORBA::TypeCode_ptr _tc_DetectorCountStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const DetectorCountStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, DetectorCountStruct& _val);

  class  DetectorCountStruct_var {
  private:
    DetectorCountStruct_ptr _ptr;
  public:
    DetectorCountStruct_var() : _ptr((DetectorCountStruct*)NULL) {}
    DetectorCountStruct_var(DetectorCountStruct *_p) : _ptr(_p) {}

    DetectorCountStruct_var(const DetectorCountStruct_var& _var) {
      _ptr = _var._ptr ? (new DetectorCountStruct(*_var._ptr)) : (DetectorCountStruct*)NULL;
    }

    virtual ~DetectorCountStruct_var() { delete _ptr; }
    DetectorCountStruct_var& operator=(DetectorCountStruct* _p);
    DetectorCountStruct_var& operator=(const DetectorCountStruct_var& _var);
    operator DetectorCountStruct*() const { return _ptr; }

    DetectorCountStruct* operator->() { return _ptr; }
    const DetectorCountStruct* operator->() const { return _ptr; }

    operator DetectorCountStruct&() { return *_ptr; }
    operator const DetectorCountStruct&() const { return *_ptr; }

    const DetectorCountStruct& in() const { return *_ptr; }
    DetectorCountStruct& inout() { return *_ptr; }
    DetectorCountStruct& out() { return *_ptr; }
    DetectorCountStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const DetectorCountStruct_var&);
    friend VISistream& _marshal_out(VISistream&, DetectorCountStruct_var&);
  };
  typedef DetectorCountStruct& DetectorCountStruct_out;
  class  DetectorCountSeq;
  typedef DetectorCountSeq* DetectorCountSeq_ptr;

  class  DetectorCountSeq : private VISResource {
  private:
    DetectorCountStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static DetectorCountStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(DetectorCountStruct* _data);

    DetectorCountSeq(::CORBA::ULong _max = 0);
    DetectorCountSeq(::CORBA::ULong max, ::CORBA::ULong length,
                     DetectorCountStruct *_data,
                     ::CORBA::Boolean release = (::CORBA::Boolean)0);
    DetectorCountSeq(const DetectorCountSeq&);
    virtual ~DetectorCountSeq();

    DetectorCountSeq& operator=(const DetectorCountSeq&);
    DetectorCountSeq& operator=(const DetectorCountSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 DetectorCountStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    DetectorCountStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const DetectorCountStruct* get_buffer() const;

    DetectorCountStruct& operator[](::CORBA::ULong _index);
    const DetectorCountStruct& operator[](::CORBA::ULong _index) const;

    static DetectorCountSeq *_duplicate(DetectorCountSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(DetectorCountSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const DetectorCountSeq&);
    friend VISistream& _marshal_out(VISistream&, DetectorCountSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const DetectorCountSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, DetectorCountSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_DetectorCountSeq;
  extern  ::CORBA::TypeCode_ptr _tc_DetectorCountSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const DetectorCountSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, DetectorCountSeq& _val);
  class  DetectorCountSeq_out;

  class  DetectorCountSeq_var {
    friend class DetectorCountSeq_out;
     private:
    DetectorCountSeq *_ptr;
     public:
    DetectorCountSeq_var() : _ptr((DetectorCountSeq*)NULL) {}
    DetectorCountSeq_var(DetectorCountSeq *_p) : _ptr(_p) {}
    DetectorCountSeq_var(const DetectorCountSeq_var& _var) :_ptr(DetectorCountSeq::_duplicate(_var._ptr)){}
    virtual ~DetectorCountSeq_var() { DetectorCountSeq::_release(_ptr); }
    DetectorCountSeq_var& operator=(DetectorCountSeq* _p) {
      DetectorCountSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    DetectorCountSeq_var& operator=(const DetectorCountSeq_var& _var) {
      DetectorCountSeq::_release(_ptr);
      _ptr = DetectorCountSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator DetectorCountSeq*() const { return _ptr; }

    DetectorCountSeq* operator->() { return _ptr; }
    const DetectorCountSeq* operator->() const { return _ptr; }

    operator DetectorCountSeq&() { return *_ptr; }
    operator const DetectorCountSeq&() const { return *_ptr; }

    const DetectorCountSeq& in() const { return *_ptr; }
    DetectorCountSeq& inout() { return *_ptr; }
    DetectorCountSeq_ptr & out() {
      DetectorCountSeq::_release(_ptr);
      _ptr = (DetectorCountSeq *)NULL;
      return _ptr;
    }

    DetectorCountSeq* _retn() {
      DetectorCountSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (DetectorCountSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const DetectorCountSeq_var&);
    friend VISistream& _marshal_out(VISistream&, DetectorCountSeq_var&);

    DetectorCountStruct& operator[](::CORBA::ULong _index);
    const DetectorCountStruct& operator[](::CORBA::ULong _index) const;

  };
  class  DetectorCountSeq_out {
    private:
      DetectorCountSeq_ptr& _ptr;
      static DetectorCountSeq* _nil() { return (DetectorCountSeq*)NULL; }

      void operator=(const DetectorCountSeq_out&);
      void operator=(const DetectorCountSeq_var&);
    public:
      DetectorCountSeq_out(const DetectorCountSeq_out& _o) : _ptr(_o._ptr) {}
      DetectorCountSeq_out(DetectorCountSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      DetectorCountSeq_out(DetectorCountSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      DetectorCountSeq_out& operator=(DetectorCountSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator DetectorCountSeq_ptr&() { return _ptr; }
      DetectorCountSeq_ptr& ptr() { return _ptr; }
      DetectorCountSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteDetectorCountStruct
  struct  SiteDetectorCountStruct {

    ::CORBA::Long siteId;
    DetectorCountSeq detCounts;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteDetectorCountStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteDetectorCountStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteDetectorCountStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteDetectorCountStruct*& _obj);

  };
  typedef SiteDetectorCountStruct * SiteDetectorCountStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteDetectorCountStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteDetectorCountStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteDetectorCountStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteDetectorCountStruct& _val);

  class  SiteDetectorCountStruct_out;

  class  SiteDetectorCountStruct_var {
    friend class SiteDetectorCountStruct_out;
  private:
    SiteDetectorCountStruct_ptr _ptr;
  public:
    SiteDetectorCountStruct_var() : _ptr((SiteDetectorCountStruct*)NULL) {}
    SiteDetectorCountStruct_var(SiteDetectorCountStruct *_p) : _ptr(_p) {}

    SiteDetectorCountStruct_var(const SiteDetectorCountStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteDetectorCountStruct(*_var._ptr)) : (SiteDetectorCountStruct*)NULL;
    }

    virtual ~SiteDetectorCountStruct_var() { delete _ptr; }
    SiteDetectorCountStruct_var& operator=(SiteDetectorCountStruct* _p);
    SiteDetectorCountStruct_var& operator=(const SiteDetectorCountStruct_var& _var);
    operator SiteDetectorCountStruct*() const { return _ptr; }

    SiteDetectorCountStruct* operator->() { return _ptr; }
    const SiteDetectorCountStruct* operator->() const { return _ptr; }

    operator SiteDetectorCountStruct&() { return *_ptr; }
    operator const SiteDetectorCountStruct&() const { return *_ptr; }

    const SiteDetectorCountStruct& in() const { return *_ptr; }
    SiteDetectorCountStruct& inout() { return *_ptr; }
    SiteDetectorCountStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteDetectorCountStruct_ptr) NULL;
      return _ptr;
    }

    SiteDetectorCountStruct_ptr _retn() {
      SiteDetectorCountStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteDetectorCountStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteDetectorCountStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteDetectorCountStruct_var&);
  };
  class  SiteDetectorCountStruct_out {
    private:
      SiteDetectorCountStruct_ptr& _ptr;
      static SiteDetectorCountStruct* _nil() { return (SiteDetectorCountStruct*)NULL; }

      void operator=(const SiteDetectorCountStruct_out&);
      void operator=(const SiteDetectorCountStruct_var&);
    public:
      SiteDetectorCountStruct_out(const SiteDetectorCountStruct_out& _o) : _ptr(_o._ptr) {}
      SiteDetectorCountStruct_out(SiteDetectorCountStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteDetectorCountStruct_out(SiteDetectorCountStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteDetectorCountStruct_out& operator=(SiteDetectorCountStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteDetectorCountStruct_ptr&() { return _ptr; }
      SiteDetectorCountStruct_ptr& ptr() { return _ptr; }
      SiteDetectorCountStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteVolStruct
  struct  SiteVolStruct {

    ::CORBA::Long linkId;
    ::CORBA::Long linkVol;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteVolStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteVolStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteVolStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteVolStruct*& _obj);

  };
  typedef SiteVolStruct * SiteVolStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteVolStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteVolStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteVolStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteVolStruct& _val);

  class  SiteVolStruct_var {
  private:
    SiteVolStruct_ptr _ptr;
  public:
    SiteVolStruct_var() : _ptr((SiteVolStruct*)NULL) {}
    SiteVolStruct_var(SiteVolStruct *_p) : _ptr(_p) {}

    SiteVolStruct_var(const SiteVolStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteVolStruct(*_var._ptr)) : (SiteVolStruct*)NULL;
    }

    virtual ~SiteVolStruct_var() { delete _ptr; }
    SiteVolStruct_var& operator=(SiteVolStruct* _p);
    SiteVolStruct_var& operator=(const SiteVolStruct_var& _var);
    operator SiteVolStruct*() const { return _ptr; }

    SiteVolStruct* operator->() { return _ptr; }
    const SiteVolStruct* operator->() const { return _ptr; }

    operator SiteVolStruct&() { return *_ptr; }
    operator const SiteVolStruct&() const { return *_ptr; }

    const SiteVolStruct& in() const { return *_ptr; }
    SiteVolStruct& inout() { return *_ptr; }
    SiteVolStruct& out() { return *_ptr; }
    SiteVolStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteVolStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteVolStruct_var&);
  };
  typedef SiteVolStruct& SiteVolStruct_out;
  class  SiteVolSeq;
  typedef SiteVolSeq* SiteVolSeq_ptr;

  class  SiteVolSeq : private VISResource {
  private:
    SiteVolStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteVolStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteVolStruct* _data);

    SiteVolSeq(::CORBA::ULong _max = 0);
    SiteVolSeq(::CORBA::ULong max, ::CORBA::ULong length,
               SiteVolStruct *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteVolSeq(const SiteVolSeq&);
    virtual ~SiteVolSeq();

    SiteVolSeq& operator=(const SiteVolSeq&);
    SiteVolSeq& operator=(const SiteVolSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteVolStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteVolStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteVolStruct* get_buffer() const;

    SiteVolStruct& operator[](::CORBA::ULong _index);
    const SiteVolStruct& operator[](::CORBA::ULong _index) const;

    static SiteVolSeq *_duplicate(SiteVolSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteVolSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteVolSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteVolSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteVolSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteVolSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteVolSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteVolSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteVolSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteVolSeq& _val);
  class  SiteVolSeq_out;

  class  SiteVolSeq_var {
    friend class SiteVolSeq_out;
     private:
    SiteVolSeq *_ptr;
     public:
    SiteVolSeq_var() : _ptr((SiteVolSeq*)NULL) {}
    SiteVolSeq_var(SiteVolSeq *_p) : _ptr(_p) {}
    SiteVolSeq_var(const SiteVolSeq_var& _var) :_ptr(SiteVolSeq::_duplicate(_var._ptr)){}
    virtual ~SiteVolSeq_var() { SiteVolSeq::_release(_ptr); }
    SiteVolSeq_var& operator=(SiteVolSeq* _p) {
      SiteVolSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteVolSeq_var& operator=(const SiteVolSeq_var& _var) {
      SiteVolSeq::_release(_ptr);
      _ptr = SiteVolSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteVolSeq*() const { return _ptr; }

    SiteVolSeq* operator->() { return _ptr; }
    const SiteVolSeq* operator->() const { return _ptr; }

    operator SiteVolSeq&() { return *_ptr; }
    operator const SiteVolSeq&() const { return *_ptr; }

    const SiteVolSeq& in() const { return *_ptr; }
    SiteVolSeq& inout() { return *_ptr; }
    SiteVolSeq_ptr & out() {
      SiteVolSeq::_release(_ptr);
      _ptr = (SiteVolSeq *)NULL;
      return _ptr;
    }

    SiteVolSeq* _retn() {
      SiteVolSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteVolSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteVolSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteVolSeq_var&);

    SiteVolStruct& operator[](::CORBA::ULong _index);
    const SiteVolStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteVolSeq_out {
    private:
      SiteVolSeq_ptr& _ptr;
      static SiteVolSeq* _nil() { return (SiteVolSeq*)NULL; }

      void operator=(const SiteVolSeq_out&);
      void operator=(const SiteVolSeq_var&);
    public:
      SiteVolSeq_out(const SiteVolSeq_out& _o) : _ptr(_o._ptr) {}
      SiteVolSeq_out(SiteVolSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteVolSeq_out(SiteVolSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteVolSeq_out& operator=(SiteVolSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteVolSeq_ptr&() { return _ptr; }
      SiteVolSeq_ptr& ptr() { return _ptr; }
      SiteVolSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::LinkSAVStruct
  struct  LinkSAVStruct {

    ::CORBA::Long linkId;
    ::CORBA::Octet saNo;
    ::CORBA::Long saLevelV;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const LinkSAVStruct&);
    friend VISistream& _marshal_out(VISistream&, LinkSAVStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const LinkSAVStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LinkSAVStruct*& _obj);

  };
  typedef LinkSAVStruct * LinkSAVStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_LinkSAVStruct;
  extern  ::CORBA::TypeCode_ptr _tc_LinkSAVStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const LinkSAVStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LinkSAVStruct& _val);

  class  LinkSAVStruct_var {
  private:
    LinkSAVStruct_ptr _ptr;
  public:
    LinkSAVStruct_var() : _ptr((LinkSAVStruct*)NULL) {}
    LinkSAVStruct_var(LinkSAVStruct *_p) : _ptr(_p) {}

    LinkSAVStruct_var(const LinkSAVStruct_var& _var) {
      _ptr = _var._ptr ? (new LinkSAVStruct(*_var._ptr)) : (LinkSAVStruct*)NULL;
    }

    virtual ~LinkSAVStruct_var() { delete _ptr; }
    LinkSAVStruct_var& operator=(LinkSAVStruct* _p);
    LinkSAVStruct_var& operator=(const LinkSAVStruct_var& _var);
    operator LinkSAVStruct*() const { return _ptr; }

    LinkSAVStruct* operator->() { return _ptr; }
    const LinkSAVStruct* operator->() const { return _ptr; }

    operator LinkSAVStruct&() { return *_ptr; }
    operator const LinkSAVStruct&() const { return *_ptr; }

    const LinkSAVStruct& in() const { return *_ptr; }
    LinkSAVStruct& inout() { return *_ptr; }
    LinkSAVStruct& out() { return *_ptr; }
    LinkSAVStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const LinkSAVStruct_var&);
    friend VISistream& _marshal_out(VISistream&, LinkSAVStruct_var&);
  };
  typedef LinkSAVStruct& LinkSAVStruct_out;
  class  LinkSAVSeq;
  typedef LinkSAVSeq* LinkSAVSeq_ptr;

  class  LinkSAVSeq : private VISResource {
  private:
    LinkSAVStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static LinkSAVStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(LinkSAVStruct* _data);

    LinkSAVSeq(::CORBA::ULong _max = 0);
    LinkSAVSeq(::CORBA::ULong max, ::CORBA::ULong length,
               LinkSAVStruct *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    LinkSAVSeq(const LinkSAVSeq&);
    virtual ~LinkSAVSeq();

    LinkSAVSeq& operator=(const LinkSAVSeq&);
    LinkSAVSeq& operator=(const LinkSAVSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 LinkSAVStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    LinkSAVStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const LinkSAVStruct* get_buffer() const;

    LinkSAVStruct& operator[](::CORBA::ULong _index);
    const LinkSAVStruct& operator[](::CORBA::ULong _index) const;

    static LinkSAVSeq *_duplicate(LinkSAVSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(LinkSAVSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const LinkSAVSeq&);
    friend VISistream& _marshal_out(VISistream&, LinkSAVSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const LinkSAVSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LinkSAVSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_LinkSAVSeq;
  extern  ::CORBA::TypeCode_ptr _tc_LinkSAVSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const LinkSAVSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LinkSAVSeq& _val);
  class  LinkSAVSeq_out;

  class  LinkSAVSeq_var {
    friend class LinkSAVSeq_out;
     private:
    LinkSAVSeq *_ptr;
     public:
    LinkSAVSeq_var() : _ptr((LinkSAVSeq*)NULL) {}
    LinkSAVSeq_var(LinkSAVSeq *_p) : _ptr(_p) {}
    LinkSAVSeq_var(const LinkSAVSeq_var& _var) :_ptr(LinkSAVSeq::_duplicate(_var._ptr)){}
    virtual ~LinkSAVSeq_var() { LinkSAVSeq::_release(_ptr); }
    LinkSAVSeq_var& operator=(LinkSAVSeq* _p) {
      LinkSAVSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    LinkSAVSeq_var& operator=(const LinkSAVSeq_var& _var) {
      LinkSAVSeq::_release(_ptr);
      _ptr = LinkSAVSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator LinkSAVSeq*() const { return _ptr; }

    LinkSAVSeq* operator->() { return _ptr; }
    const LinkSAVSeq* operator->() const { return _ptr; }

    operator LinkSAVSeq&() { return *_ptr; }
    operator const LinkSAVSeq&() const { return *_ptr; }

    const LinkSAVSeq& in() const { return *_ptr; }
    LinkSAVSeq& inout() { return *_ptr; }
    LinkSAVSeq_ptr & out() {
      LinkSAVSeq::_release(_ptr);
      _ptr = (LinkSAVSeq *)NULL;
      return _ptr;
    }

    LinkSAVSeq* _retn() {
      LinkSAVSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (LinkSAVSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const LinkSAVSeq_var&);
    friend VISistream& _marshal_out(VISistream&, LinkSAVSeq_var&);

    LinkSAVStruct& operator[](::CORBA::ULong _index);
    const LinkSAVStruct& operator[](::CORBA::ULong _index) const;

  };
  class  LinkSAVSeq_out {
    private:
      LinkSAVSeq_ptr& _ptr;
      static LinkSAVSeq* _nil() { return (LinkSAVSeq*)NULL; }

      void operator=(const LinkSAVSeq_out&);
      void operator=(const LinkSAVSeq_var&);
    public:
      LinkSAVSeq_out(const LinkSAVSeq_out& _o) : _ptr(_o._ptr) {}
      LinkSAVSeq_out(LinkSAVSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      LinkSAVSeq_out(LinkSAVSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      LinkSAVSeq_out& operator=(LinkSAVSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator LinkSAVSeq_ptr&() { return _ptr; }
      LinkSAVSeq_ptr& ptr() { return _ptr; }
      LinkSAVSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SADSStruct
  struct  SADSStruct {

    ::CORBA::Octet saNo;
    ::CORBA::Octet saDs;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SADSStruct&);
    friend VISistream& _marshal_out(VISistream&, SADSStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SADSStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SADSStruct*& _obj);

  };
  typedef SADSStruct * SADSStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SADSStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SADSStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SADSStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SADSStruct& _val);

  class  SADSStruct_var {
  private:
    SADSStruct_ptr _ptr;
  public:
    SADSStruct_var() : _ptr((SADSStruct*)NULL) {}
    SADSStruct_var(SADSStruct *_p) : _ptr(_p) {}

    SADSStruct_var(const SADSStruct_var& _var) {
      _ptr = _var._ptr ? (new SADSStruct(*_var._ptr)) : (SADSStruct*)NULL;
    }

    virtual ~SADSStruct_var() { delete _ptr; }
    SADSStruct_var& operator=(SADSStruct* _p);
    SADSStruct_var& operator=(const SADSStruct_var& _var);
    operator SADSStruct*() const { return _ptr; }

    SADSStruct* operator->() { return _ptr; }
    const SADSStruct* operator->() const { return _ptr; }

    operator SADSStruct&() { return *_ptr; }
    operator const SADSStruct&() const { return *_ptr; }

    const SADSStruct& in() const { return *_ptr; }
    SADSStruct& inout() { return *_ptr; }
    SADSStruct& out() { return *_ptr; }
    SADSStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SADSStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SADSStruct_var&);
  };
  typedef SADSStruct& SADSStruct_out;
  class  SADSSeq;
  typedef SADSSeq* SADSSeq_ptr;

  class  SADSSeq : private VISResource {
  private:
    SADSStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SADSStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SADSStruct* _data);

    SADSSeq(::CORBA::ULong _max = 0);
    SADSSeq(::CORBA::ULong max, ::CORBA::ULong length, SADSStruct *_data,
            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SADSSeq(const SADSSeq&);
    virtual ~SADSSeq();

    SADSSeq& operator=(const SADSSeq&);
    SADSSeq& operator=(const SADSSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SADSStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SADSStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SADSStruct* get_buffer() const;

    SADSStruct& operator[](::CORBA::ULong _index);
    const SADSStruct& operator[](::CORBA::ULong _index) const;

    static SADSSeq *_duplicate(SADSSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SADSSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SADSSeq&);
    friend VISistream& _marshal_out(VISistream&, SADSSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SADSSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SADSSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SADSSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SADSSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SADSSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SADSSeq& _val);
  class  SADSSeq_out;

  class  SADSSeq_var {
    friend class SADSSeq_out;
     private:
    SADSSeq *_ptr;
     public:
    SADSSeq_var() : _ptr((SADSSeq*)NULL) {}
    SADSSeq_var(SADSSeq *_p) : _ptr(_p) {}
    SADSSeq_var(const SADSSeq_var& _var) :_ptr(SADSSeq::_duplicate(_var._ptr)){}
    virtual ~SADSSeq_var() { SADSSeq::_release(_ptr); }
    SADSSeq_var& operator=(SADSSeq* _p) {
      SADSSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SADSSeq_var& operator=(const SADSSeq_var& _var) {
      SADSSeq::_release(_ptr);
      _ptr = SADSSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SADSSeq*() const { return _ptr; }

    SADSSeq* operator->() { return _ptr; }
    const SADSSeq* operator->() const { return _ptr; }

    operator SADSSeq&() { return *_ptr; }
    operator const SADSSeq&() const { return *_ptr; }

    const SADSSeq& in() const { return *_ptr; }
    SADSSeq& inout() { return *_ptr; }
    SADSSeq_ptr & out() {
      SADSSeq::_release(_ptr);
      _ptr = (SADSSeq *)NULL;
      return _ptr;
    }

    SADSSeq* _retn() {
      SADSSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SADSSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SADSSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SADSSeq_var&);

    SADSStruct& operator[](::CORBA::ULong _index);
    const SADSStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SADSSeq_out {
    private:
      SADSSeq_ptr& _ptr;
      static SADSSeq* _nil() { return (SADSSeq*)NULL; }

      void operator=(const SADSSeq_out&);
      void operator=(const SADSSeq_var&);
    public:
      SADSSeq_out(const SADSSeq_out& _o) : _ptr(_o._ptr) {}
      SADSSeq_out(SADSSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SADSSeq_out(SADSSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SADSSeq_out& operator=(SADSSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SADSSeq_ptr&() { return _ptr; }
      SADSSeq_ptr& ptr() { return _ptr; }
      SADSSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SSSMDStruct
  struct  SSSMDStruct {

    ::CORBA::Octet ssNo;
    ::CORBA::Octet spNo;
    ::CORBA::Octet lpNo;
    ::CORBA::UShort cycleTime;
    SADSSeq sadsInfo;
    LinkSAVSeq linksaInfo;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SSSMDStruct&);
    friend VISistream& _marshal_out(VISistream&, SSSMDStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SSSMDStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SSSMDStruct*& _obj);

  };
  typedef SSSMDStruct * SSSMDStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SSSMDStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SSSMDStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SSSMDStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SSSMDStruct& _val);

  class  SSSMDStruct_out;

  class  SSSMDStruct_var {
    friend class SSSMDStruct_out;
  private:
    SSSMDStruct_ptr _ptr;
  public:
    SSSMDStruct_var() : _ptr((SSSMDStruct*)NULL) {}
    SSSMDStruct_var(SSSMDStruct *_p) : _ptr(_p) {}

    SSSMDStruct_var(const SSSMDStruct_var& _var) {
      _ptr = _var._ptr ? (new SSSMDStruct(*_var._ptr)) : (SSSMDStruct*)NULL;
    }

    virtual ~SSSMDStruct_var() { delete _ptr; }
    SSSMDStruct_var& operator=(SSSMDStruct* _p);
    SSSMDStruct_var& operator=(const SSSMDStruct_var& _var);
    operator SSSMDStruct*() const { return _ptr; }

    SSSMDStruct* operator->() { return _ptr; }
    const SSSMDStruct* operator->() const { return _ptr; }

    operator SSSMDStruct&() { return *_ptr; }
    operator const SSSMDStruct&() const { return *_ptr; }

    const SSSMDStruct& in() const { return *_ptr; }
    SSSMDStruct& inout() { return *_ptr; }
    SSSMDStruct_ptr& out() {
      delete _ptr;
      _ptr = (SSSMDStruct_ptr) NULL;
      return _ptr;
    }

    SSSMDStruct_ptr _retn() {
      SSSMDStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SSSMDStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SSSMDStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SSSMDStruct_var&);
  };
  class  SSSMDStruct_out {
    private:
      SSSMDStruct_ptr& _ptr;
      static SSSMDStruct* _nil() { return (SSSMDStruct*)NULL; }

      void operator=(const SSSMDStruct_out&);
      void operator=(const SSSMDStruct_var&);
    public:
      SSSMDStruct_out(const SSSMDStruct_out& _o) : _ptr(_o._ptr) {}
      SSSMDStruct_out(SSSMDStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SSSMDStruct_out(SSSMDStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SSSMDStruct_out& operator=(SSSMDStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SSSMDStruct_ptr&() { return _ptr; }
      SSSMDStruct_ptr& ptr() { return _ptr; }
      SSSMDStruct* operator->() { return _ptr; }
  };
  class  SSSMDSeq;
  typedef SSSMDSeq* SSSMDSeq_ptr;

  class  SSSMDSeq : private VISResource {
  private:
    SSSMDStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SSSMDStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SSSMDStruct* _data);

    SSSMDSeq(::CORBA::ULong _max = 0);
    SSSMDSeq(::CORBA::ULong max, ::CORBA::ULong length, SSSMDStruct *_data,
             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SSSMDSeq(const SSSMDSeq&);
    virtual ~SSSMDSeq();

    SSSMDSeq& operator=(const SSSMDSeq&);
    SSSMDSeq& operator=(const SSSMDSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SSSMDStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SSSMDStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SSSMDStruct* get_buffer() const;

    SSSMDStruct& operator[](::CORBA::ULong _index);
    const SSSMDStruct& operator[](::CORBA::ULong _index) const;

    static SSSMDSeq *_duplicate(SSSMDSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SSSMDSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SSSMDSeq&);
    friend VISistream& _marshal_out(VISistream&, SSSMDSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SSSMDSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SSSMDSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SSSMDSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SSSMDSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SSSMDSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SSSMDSeq& _val);
  class  SSSMDSeq_out;

  class  SSSMDSeq_var {
    friend class SSSMDSeq_out;
     private:
    SSSMDSeq *_ptr;
     public:
    SSSMDSeq_var() : _ptr((SSSMDSeq*)NULL) {}
    SSSMDSeq_var(SSSMDSeq *_p) : _ptr(_p) {}
    SSSMDSeq_var(const SSSMDSeq_var& _var) :_ptr(SSSMDSeq::_duplicate(_var._ptr)){}
    virtual ~SSSMDSeq_var() { SSSMDSeq::_release(_ptr); }
    SSSMDSeq_var& operator=(SSSMDSeq* _p) {
      SSSMDSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SSSMDSeq_var& operator=(const SSSMDSeq_var& _var) {
      SSSMDSeq::_release(_ptr);
      _ptr = SSSMDSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SSSMDSeq*() const { return _ptr; }

    SSSMDSeq* operator->() { return _ptr; }
    const SSSMDSeq* operator->() const { return _ptr; }

    operator SSSMDSeq&() { return *_ptr; }
    operator const SSSMDSeq&() const { return *_ptr; }

    const SSSMDSeq& in() const { return *_ptr; }
    SSSMDSeq& inout() { return *_ptr; }
    SSSMDSeq_ptr & out() {
      SSSMDSeq::_release(_ptr);
      _ptr = (SSSMDSeq *)NULL;
      return _ptr;
    }

    SSSMDSeq* _retn() {
      SSSMDSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SSSMDSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SSSMDSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SSSMDSeq_var&);

    SSSMDStruct& operator[](::CORBA::ULong _index);
    const SSSMDStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SSSMDSeq_out {
    private:
      SSSMDSeq_ptr& _ptr;
      static SSSMDSeq* _nil() { return (SSSMDSeq*)NULL; }

      void operator=(const SSSMDSeq_out&);
      void operator=(const SSSMDSeq_var&);
    public:
      SSSMDSeq_out(const SSSMDSeq_out& _o) : _ptr(_o._ptr) {}
      SSSMDSeq_out(SSSMDSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SSSMDSeq_out(SSSMDSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SSSMDSeq_out& operator=(SSSMDSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SSSMDSeq_ptr&() { return _ptr; }
      SSSMDSeq_ptr& ptr() { return _ptr; }
      SSSMDSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::RegionSMDStruct
  struct  RegionSMDStruct {

    ::CORBA::String_var RegionName;
    ::CORBA::LongLong SMDDate;
    SSSMDSeq SS_SMD_List;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const RegionSMDStruct&);
    friend VISistream& _marshal_out(VISistream&, RegionSMDStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const RegionSMDStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, RegionSMDStruct*& _obj);

  };
  typedef RegionSMDStruct * RegionSMDStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_RegionSMDStruct;
  extern  ::CORBA::TypeCode_ptr _tc_RegionSMDStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const RegionSMDStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, RegionSMDStruct& _val);

  class  RegionSMDStruct_out;

  class  RegionSMDStruct_var {
    friend class RegionSMDStruct_out;
  private:
    RegionSMDStruct_ptr _ptr;
  public:
    RegionSMDStruct_var() : _ptr((RegionSMDStruct*)NULL) {}
    RegionSMDStruct_var(RegionSMDStruct *_p) : _ptr(_p) {}

    RegionSMDStruct_var(const RegionSMDStruct_var& _var) {
      _ptr = _var._ptr ? (new RegionSMDStruct(*_var._ptr)) : (RegionSMDStruct*)NULL;
    }

    virtual ~RegionSMDStruct_var() { delete _ptr; }
    RegionSMDStruct_var& operator=(RegionSMDStruct* _p);
    RegionSMDStruct_var& operator=(const RegionSMDStruct_var& _var);
    operator RegionSMDStruct*() const { return _ptr; }

    RegionSMDStruct* operator->() { return _ptr; }
    const RegionSMDStruct* operator->() const { return _ptr; }

    operator RegionSMDStruct&() { return *_ptr; }
    operator const RegionSMDStruct&() const { return *_ptr; }

    const RegionSMDStruct& in() const { return *_ptr; }
    RegionSMDStruct& inout() { return *_ptr; }
    RegionSMDStruct_ptr& out() {
      delete _ptr;
      _ptr = (RegionSMDStruct_ptr) NULL;
      return _ptr;
    }

    RegionSMDStruct_ptr _retn() {
      RegionSMDStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (RegionSMDStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const RegionSMDStruct_var&);
    friend VISistream& _marshal_out(VISistream&, RegionSMDStruct_var&);
  };
  class  RegionSMDStruct_out {
    private:
      RegionSMDStruct_ptr& _ptr;
      static RegionSMDStruct* _nil() { return (RegionSMDStruct*)NULL; }

      void operator=(const RegionSMDStruct_out&);
      void operator=(const RegionSMDStruct_var&);
    public:
      RegionSMDStruct_out(const RegionSMDStruct_out& _o) : _ptr(_o._ptr) {}
      RegionSMDStruct_out(RegionSMDStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      RegionSMDStruct_out(RegionSMDStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      RegionSMDStruct_out& operator=(RegionSMDStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator RegionSMDStruct_ptr&() { return _ptr; }
      RegionSMDStruct_ptr& ptr() { return _ptr; }
      RegionSMDStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::RegionSADSStruct
  struct  RegionSADSStruct {

    ::CORBA::String_var RegionName;
    SADSSeq sadsInfo;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const RegionSADSStruct&);
    friend VISistream& _marshal_out(VISistream&, RegionSADSStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const RegionSADSStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, RegionSADSStruct*& _obj);

  };
  typedef RegionSADSStruct * RegionSADSStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_RegionSADSStruct;
  extern  ::CORBA::TypeCode_ptr _tc_RegionSADSStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const RegionSADSStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, RegionSADSStruct& _val);

  class  RegionSADSStruct_out;

  class  RegionSADSStruct_var {
    friend class RegionSADSStruct_out;
  private:
    RegionSADSStruct_ptr _ptr;
  public:
    RegionSADSStruct_var() : _ptr((RegionSADSStruct*)NULL) {}
    RegionSADSStruct_var(RegionSADSStruct *_p) : _ptr(_p) {}

    RegionSADSStruct_var(const RegionSADSStruct_var& _var) {
      _ptr = _var._ptr ? (new RegionSADSStruct(*_var._ptr)) : (RegionSADSStruct*)NULL;
    }

    virtual ~RegionSADSStruct_var() { delete _ptr; }
    RegionSADSStruct_var& operator=(RegionSADSStruct* _p);
    RegionSADSStruct_var& operator=(const RegionSADSStruct_var& _var);
    operator RegionSADSStruct*() const { return _ptr; }

    RegionSADSStruct* operator->() { return _ptr; }
    const RegionSADSStruct* operator->() const { return _ptr; }

    operator RegionSADSStruct&() { return *_ptr; }
    operator const RegionSADSStruct&() const { return *_ptr; }

    const RegionSADSStruct& in() const { return *_ptr; }
    RegionSADSStruct& inout() { return *_ptr; }
    RegionSADSStruct_ptr& out() {
      delete _ptr;
      _ptr = (RegionSADSStruct_ptr) NULL;
      return _ptr;
    }

    RegionSADSStruct_ptr _retn() {
      RegionSADSStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (RegionSADSStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const RegionSADSStruct_var&);
    friend VISistream& _marshal_out(VISistream&, RegionSADSStruct_var&);
  };
  class  RegionSADSStruct_out {
    private:
      RegionSADSStruct_ptr& _ptr;
      static RegionSADSStruct* _nil() { return (RegionSADSStruct*)NULL; }

      void operator=(const RegionSADSStruct_out&);
      void operator=(const RegionSADSStruct_var&);
    public:
      RegionSADSStruct_out(const RegionSADSStruct_out& _o) : _ptr(_o._ptr) {}
      RegionSADSStruct_out(RegionSADSStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      RegionSADSStruct_out(RegionSADSStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      RegionSADSStruct_out& operator=(RegionSADSStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator RegionSADSStruct_ptr&() { return _ptr; }
      RegionSADSStruct_ptr& ptr() { return _ptr; }
      RegionSADSStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SMHeaderStruct
  struct  SMHeaderStruct {

    ::CORBA::Octet ssNo;
    ::CORBA::Octet ds;
    ::CORBA::UShort nomCL;
    ::CORBA::UShort actCL;
    ::CORBA::UShort rl;
    ::CORBA::UShort repSA;
    ::CORBA::Octet byte1;
    ::CORBA::Octet byte3;
    ::CORBA::Octet byte4;
    ::CORBA::Octet byte5;
    ::CORBA::Octet byte6;
    ::CORBA::Octet byte7;
    ::CORBA::Octet byte8;
    ::CORBA::Octet byte9;
    ::CORBA::Octet byte10;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SMHeaderStruct&);
    friend VISistream& _marshal_out(VISistream&, SMHeaderStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMHeaderStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMHeaderStruct*& _obj);

  };
  typedef SMHeaderStruct * SMHeaderStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SMHeaderStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SMHeaderStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SMHeaderStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMHeaderStruct& _val);

  class  SMHeaderStruct_var {
  private:
    SMHeaderStruct_ptr _ptr;
  public:
    SMHeaderStruct_var() : _ptr((SMHeaderStruct*)NULL) {}
    SMHeaderStruct_var(SMHeaderStruct *_p) : _ptr(_p) {}

    SMHeaderStruct_var(const SMHeaderStruct_var& _var) {
      _ptr = _var._ptr ? (new SMHeaderStruct(*_var._ptr)) : (SMHeaderStruct*)NULL;
    }

    virtual ~SMHeaderStruct_var() { delete _ptr; }
    SMHeaderStruct_var& operator=(SMHeaderStruct* _p);
    SMHeaderStruct_var& operator=(const SMHeaderStruct_var& _var);
    operator SMHeaderStruct*() const { return _ptr; }

    SMHeaderStruct* operator->() { return _ptr; }
    const SMHeaderStruct* operator->() const { return _ptr; }

    operator SMHeaderStruct&() { return *_ptr; }
    operator const SMHeaderStruct&() const { return *_ptr; }

    const SMHeaderStruct& in() const { return *_ptr; }
    SMHeaderStruct& inout() { return *_ptr; }
    SMHeaderStruct& out() { return *_ptr; }
    SMHeaderStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SMHeaderStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SMHeaderStruct_var&);
  };
  typedef SMHeaderStruct& SMHeaderStruct_out;
  // idl struct: itransport::SMLaneDataStruct
  struct  SMLaneDataStruct {

    ::CORBA::Octet ds;
    ::CORBA::UShort volume;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SMLaneDataStruct&);
    friend VISistream& _marshal_out(VISistream&, SMLaneDataStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMLaneDataStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMLaneDataStruct*& _obj);

  };
  typedef SMLaneDataStruct * SMLaneDataStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SMLaneDataStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SMLaneDataStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SMLaneDataStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMLaneDataStruct& _val);

  class  SMLaneDataStruct_var {
  private:
    SMLaneDataStruct_ptr _ptr;
  public:
    SMLaneDataStruct_var() : _ptr((SMLaneDataStruct*)NULL) {}
    SMLaneDataStruct_var(SMLaneDataStruct *_p) : _ptr(_p) {}

    SMLaneDataStruct_var(const SMLaneDataStruct_var& _var) {
      _ptr = _var._ptr ? (new SMLaneDataStruct(*_var._ptr)) : (SMLaneDataStruct*)NULL;
    }

    virtual ~SMLaneDataStruct_var() { delete _ptr; }
    SMLaneDataStruct_var& operator=(SMLaneDataStruct* _p);
    SMLaneDataStruct_var& operator=(const SMLaneDataStruct_var& _var);
    operator SMLaneDataStruct*() const { return _ptr; }

    SMLaneDataStruct* operator->() { return _ptr; }
    const SMLaneDataStruct* operator->() const { return _ptr; }

    operator SMLaneDataStruct&() { return *_ptr; }
    operator const SMLaneDataStruct&() const { return *_ptr; }

    const SMLaneDataStruct& in() const { return *_ptr; }
    SMLaneDataStruct& inout() { return *_ptr; }
    SMLaneDataStruct& out() { return *_ptr; }
    SMLaneDataStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SMLaneDataStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SMLaneDataStruct_var&);
  };
  typedef SMLaneDataStruct& SMLaneDataStruct_out;
  // idl struct: itransport::SMSALKDataStruct
  struct  SMSALKDataStruct {
    class  _VISanon_seq_0_itransport__SMLaneDataStruct;
    typedef _VISanon_seq_0_itransport__SMLaneDataStruct* _VISanon_seq_0_itransport__SMLaneDataStruct_ptr;

    class  _VISanon_seq_0_itransport__SMLaneDataStruct : private VISResource {
    private:
      SMLaneDataStruct *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static SMLaneDataStruct *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(SMLaneDataStruct* _data);

      _VISanon_seq_0_itransport__SMLaneDataStruct(::CORBA::ULong _max = 0);
      _VISanon_seq_0_itransport__SMLaneDataStruct(::CORBA::ULong max,
                                                  ::CORBA::ULong length,
                                                  SMLaneDataStruct *_data,
                                                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_itransport__SMLaneDataStruct(const _VISanon_seq_0_itransport__SMLaneDataStruct&);
      virtual ~_VISanon_seq_0_itransport__SMLaneDataStruct();

      _VISanon_seq_0_itransport__SMLaneDataStruct& operator=(const _VISanon_seq_0_itransport__SMLaneDataStruct&);
      _VISanon_seq_0_itransport__SMLaneDataStruct& operator=(const _VISanon_seq_0_itransport__SMLaneDataStruct* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   SMLaneDataStruct *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      SMLaneDataStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const SMLaneDataStruct* get_buffer() const;

      SMLaneDataStruct& operator[](::CORBA::ULong _index);
      const SMLaneDataStruct& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_itransport__SMLaneDataStruct *_duplicate(_VISanon_seq_0_itransport__SMLaneDataStruct* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_itransport__SMLaneDataStruct *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__SMLaneDataStruct&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__SMLaneDataStruct&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_itransport__SMLaneDataStruct* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_itransport__SMLaneDataStruct_ptr& _obj);

    };

    class  _VISanon_seq_0_itransport__SMLaneDataStruct_out;

    class  _VISanon_seq_0_itransport__SMLaneDataStruct_var {
      friend class _VISanon_seq_0_itransport__SMLaneDataStruct_out;
       private:
      _VISanon_seq_0_itransport__SMLaneDataStruct *_ptr;
       public:
      _VISanon_seq_0_itransport__SMLaneDataStruct_var() : _ptr((_VISanon_seq_0_itransport__SMLaneDataStruct*)NULL) {}
      _VISanon_seq_0_itransport__SMLaneDataStruct_var(_VISanon_seq_0_itransport__SMLaneDataStruct *_p) : _ptr(_p) {}
      _VISanon_seq_0_itransport__SMLaneDataStruct_var(const _VISanon_seq_0_itransport__SMLaneDataStruct_var& _var) :_ptr(_VISanon_seq_0_itransport__SMLaneDataStruct::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_itransport__SMLaneDataStruct_var() { _VISanon_seq_0_itransport__SMLaneDataStruct::_release(_ptr); }
      _VISanon_seq_0_itransport__SMLaneDataStruct_var& operator=(_VISanon_seq_0_itransport__SMLaneDataStruct* _p) {
        _VISanon_seq_0_itransport__SMLaneDataStruct::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_itransport__SMLaneDataStruct_var& operator=(const _VISanon_seq_0_itransport__SMLaneDataStruct_var& _var) {
        _VISanon_seq_0_itransport__SMLaneDataStruct::_release(_ptr);
        _ptr = _VISanon_seq_0_itransport__SMLaneDataStruct::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_itransport__SMLaneDataStruct*() const { return _ptr; }

      _VISanon_seq_0_itransport__SMLaneDataStruct* operator->() { return _ptr; }
      const _VISanon_seq_0_itransport__SMLaneDataStruct* operator->() const { return _ptr; }

      operator _VISanon_seq_0_itransport__SMLaneDataStruct&() { return *_ptr; }
      operator const _VISanon_seq_0_itransport__SMLaneDataStruct&() const { return *_ptr; }

      const _VISanon_seq_0_itransport__SMLaneDataStruct& in() const { return *_ptr; }
      _VISanon_seq_0_itransport__SMLaneDataStruct& inout() { return *_ptr; }
      _VISanon_seq_0_itransport__SMLaneDataStruct_ptr & out() {
        _VISanon_seq_0_itransport__SMLaneDataStruct::_release(_ptr);
        _ptr = (_VISanon_seq_0_itransport__SMLaneDataStruct *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_itransport__SMLaneDataStruct* _retn() {
        _VISanon_seq_0_itransport__SMLaneDataStruct* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_itransport__SMLaneDataStruct *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__SMLaneDataStruct_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__SMLaneDataStruct_var&);

      SMLaneDataStruct& operator[](::CORBA::ULong _index);
      const SMLaneDataStruct& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_itransport__SMLaneDataStruct_out {
      private:
        _VISanon_seq_0_itransport__SMLaneDataStruct_ptr& _ptr;
        static _VISanon_seq_0_itransport__SMLaneDataStruct* _nil() { return (_VISanon_seq_0_itransport__SMLaneDataStruct*)NULL; }

        void operator=(const _VISanon_seq_0_itransport__SMLaneDataStruct_out&);
        void operator=(const _VISanon_seq_0_itransport__SMLaneDataStruct_var&);
      public:
        _VISanon_seq_0_itransport__SMLaneDataStruct_out(const _VISanon_seq_0_itransport__SMLaneDataStruct_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_itransport__SMLaneDataStruct_out(_VISanon_seq_0_itransport__SMLaneDataStruct_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_itransport__SMLaneDataStruct_out(_VISanon_seq_0_itransport__SMLaneDataStruct_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_itransport__SMLaneDataStruct_out& operator=(_VISanon_seq_0_itransport__SMLaneDataStruct* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_itransport__SMLaneDataStruct_ptr&() { return _ptr; }
        _VISanon_seq_0_itransport__SMLaneDataStruct_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_itransport__SMLaneDataStruct* operator->() { return _ptr; }
    };

    ::CORBA::Long siteID;
    ::CORBA::UShort salkNo;
    ::CORBA::Octet phaseTime;
    ::CORBA::Octet voteValue;
    ::CORBA::Octet byte1;
    ::CORBA::Octet byte6;
    ::CORBA::Octet byte7;
    typedef _VISanon_seq_0_itransport__SMLaneDataStruct _laneData_seq;
    _laneData_seq laneData;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SMSALKDataStruct&);
    friend VISistream& _marshal_out(VISistream&, SMSALKDataStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMSALKDataStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMSALKDataStruct*& _obj);

  };
  typedef SMSALKDataStruct * SMSALKDataStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SMSALKDataStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SMSALKDataStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SMSALKDataStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMSALKDataStruct& _val);

  class  SMSALKDataStruct_out;

  class  SMSALKDataStruct_var {
    friend class SMSALKDataStruct_out;
  private:
    SMSALKDataStruct_ptr _ptr;
  public:
    SMSALKDataStruct_var() : _ptr((SMSALKDataStruct*)NULL) {}
    SMSALKDataStruct_var(SMSALKDataStruct *_p) : _ptr(_p) {}

    SMSALKDataStruct_var(const SMSALKDataStruct_var& _var) {
      _ptr = _var._ptr ? (new SMSALKDataStruct(*_var._ptr)) : (SMSALKDataStruct*)NULL;
    }

    virtual ~SMSALKDataStruct_var() { delete _ptr; }
    SMSALKDataStruct_var& operator=(SMSALKDataStruct* _p);
    SMSALKDataStruct_var& operator=(const SMSALKDataStruct_var& _var);
    operator SMSALKDataStruct*() const { return _ptr; }

    SMSALKDataStruct* operator->() { return _ptr; }
    const SMSALKDataStruct* operator->() const { return _ptr; }

    operator SMSALKDataStruct&() { return *_ptr; }
    operator const SMSALKDataStruct&() const { return *_ptr; }

    const SMSALKDataStruct& in() const { return *_ptr; }
    SMSALKDataStruct& inout() { return *_ptr; }
    SMSALKDataStruct_ptr& out() {
      delete _ptr;
      _ptr = (SMSALKDataStruct_ptr) NULL;
      return _ptr;
    }

    SMSALKDataStruct_ptr _retn() {
      SMSALKDataStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SMSALKDataStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SMSALKDataStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SMSALKDataStruct_var&);
  };
  class  SMSALKDataStruct_out {
    private:
      SMSALKDataStruct_ptr& _ptr;
      static SMSALKDataStruct* _nil() { return (SMSALKDataStruct*)NULL; }

      void operator=(const SMSALKDataStruct_out&);
      void operator=(const SMSALKDataStruct_var&);
    public:
      SMSALKDataStruct_out(const SMSALKDataStruct_out& _o) : _ptr(_o._ptr) {}
      SMSALKDataStruct_out(SMSALKDataStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SMSALKDataStruct_out(SMSALKDataStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SMSALKDataStruct_out& operator=(SMSALKDataStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SMSALKDataStruct_ptr&() { return _ptr; }
      SMSALKDataStruct_ptr& ptr() { return _ptr; }
      SMSALKDataStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SMPlan0DataStruct
  struct  SMPlan0DataStruct {
    class  _VISanon_seq_0_octet;
    typedef _VISanon_seq_0_octet* _VISanon_seq_0_octet_ptr;

    class  _VISanon_seq_0_octet : private VISResource {
    private:
      ::CORBA::Octet *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static ::CORBA::Octet *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(::CORBA::Octet* _data);

      _VISanon_seq_0_octet(::CORBA::ULong _max = 0);
      _VISanon_seq_0_octet(::CORBA::ULong max, ::CORBA::ULong length,
                           ::CORBA::Octet *_data,
                           ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_octet(const _VISanon_seq_0_octet&);
      virtual ~_VISanon_seq_0_octet();

      _VISanon_seq_0_octet& operator=(const _VISanon_seq_0_octet&);
      _VISanon_seq_0_octet& operator=(const _VISanon_seq_0_octet* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   ::CORBA::Octet *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      ::CORBA::Octet *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const ::CORBA::Octet* get_buffer() const;

      ::CORBA::Octet& operator[](::CORBA::ULong _index);
      const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_octet *_duplicate(_VISanon_seq_0_octet* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_octet *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_octet&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_octet&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_octet* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_octet_ptr& _obj);

    };

    class  _VISanon_seq_0_octet_out;

    class  _VISanon_seq_0_octet_var {
      friend class _VISanon_seq_0_octet_out;
       private:
      _VISanon_seq_0_octet *_ptr;
       public:
      _VISanon_seq_0_octet_var() : _ptr((_VISanon_seq_0_octet*)NULL) {}
      _VISanon_seq_0_octet_var(_VISanon_seq_0_octet *_p) : _ptr(_p) {}
      _VISanon_seq_0_octet_var(const _VISanon_seq_0_octet_var& _var) :_ptr(_VISanon_seq_0_octet::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_octet_var() { _VISanon_seq_0_octet::_release(_ptr); }
      _VISanon_seq_0_octet_var& operator=(_VISanon_seq_0_octet* _p) {
        _VISanon_seq_0_octet::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_octet_var& operator=(const _VISanon_seq_0_octet_var& _var) {
        _VISanon_seq_0_octet::_release(_ptr);
        _ptr = _VISanon_seq_0_octet::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_octet*() const { return _ptr; }

      _VISanon_seq_0_octet* operator->() { return _ptr; }
      const _VISanon_seq_0_octet* operator->() const { return _ptr; }

      operator _VISanon_seq_0_octet&() { return *_ptr; }
      operator const _VISanon_seq_0_octet&() const { return *_ptr; }

      const _VISanon_seq_0_octet& in() const { return *_ptr; }
      _VISanon_seq_0_octet& inout() { return *_ptr; }
      _VISanon_seq_0_octet_ptr & out() {
        _VISanon_seq_0_octet::_release(_ptr);
        _ptr = (_VISanon_seq_0_octet *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_octet* _retn() {
        _VISanon_seq_0_octet* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_octet *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_octet_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_octet_var&);

      ::CORBA::Octet& operator[](::CORBA::ULong _index);
      const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_octet_out {
      private:
        _VISanon_seq_0_octet_ptr& _ptr;
        static _VISanon_seq_0_octet* _nil() { return (_VISanon_seq_0_octet*)NULL; }

        void operator=(const _VISanon_seq_0_octet_out&);
        void operator=(const _VISanon_seq_0_octet_var&);
      public:
        _VISanon_seq_0_octet_out(const _VISanon_seq_0_octet_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_octet_out(_VISanon_seq_0_octet_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_octet_out(_VISanon_seq_0_octet_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_octet_out& operator=(_VISanon_seq_0_octet* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_octet_ptr&() { return _ptr; }
        _VISanon_seq_0_octet_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_octet* operator->() { return _ptr; }
    };

    typedef _VISanon_seq_0_octet _phaseTimes_seq;
    _phaseTimes_seq phaseTimes;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SMPlan0DataStruct&);
    friend VISistream& _marshal_out(VISistream&, SMPlan0DataStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMPlan0DataStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMPlan0DataStruct*& _obj);

  };
  typedef SMPlan0DataStruct * SMPlan0DataStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SMPlan0DataStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SMPlan0DataStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SMPlan0DataStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMPlan0DataStruct& _val);

  class  SMPlan0DataStruct_out;

  class  SMPlan0DataStruct_var {
    friend class SMPlan0DataStruct_out;
  private:
    SMPlan0DataStruct_ptr _ptr;
  public:
    SMPlan0DataStruct_var() : _ptr((SMPlan0DataStruct*)NULL) {}
    SMPlan0DataStruct_var(SMPlan0DataStruct *_p) : _ptr(_p) {}

    SMPlan0DataStruct_var(const SMPlan0DataStruct_var& _var) {
      _ptr = _var._ptr ? (new SMPlan0DataStruct(*_var._ptr)) : (SMPlan0DataStruct*)NULL;
    }

    virtual ~SMPlan0DataStruct_var() { delete _ptr; }
    SMPlan0DataStruct_var& operator=(SMPlan0DataStruct* _p);
    SMPlan0DataStruct_var& operator=(const SMPlan0DataStruct_var& _var);
    operator SMPlan0DataStruct*() const { return _ptr; }

    SMPlan0DataStruct* operator->() { return _ptr; }
    const SMPlan0DataStruct* operator->() const { return _ptr; }

    operator SMPlan0DataStruct&() { return *_ptr; }
    operator const SMPlan0DataStruct&() const { return *_ptr; }

    const SMPlan0DataStruct& in() const { return *_ptr; }
    SMPlan0DataStruct& inout() { return *_ptr; }
    SMPlan0DataStruct_ptr& out() {
      delete _ptr;
      _ptr = (SMPlan0DataStruct_ptr) NULL;
      return _ptr;
    }

    SMPlan0DataStruct_ptr _retn() {
      SMPlan0DataStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SMPlan0DataStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SMPlan0DataStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SMPlan0DataStruct_var&);
  };
  class  SMPlan0DataStruct_out {
    private:
      SMPlan0DataStruct_ptr& _ptr;
      static SMPlan0DataStruct* _nil() { return (SMPlan0DataStruct*)NULL; }

      void operator=(const SMPlan0DataStruct_out&);
      void operator=(const SMPlan0DataStruct_var&);
    public:
      SMPlan0DataStruct_out(const SMPlan0DataStruct_out& _o) : _ptr(_o._ptr) {}
      SMPlan0DataStruct_out(SMPlan0DataStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SMPlan0DataStruct_out(SMPlan0DataStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SMPlan0DataStruct_out& operator=(SMPlan0DataStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SMPlan0DataStruct_ptr&() { return _ptr; }
      SMPlan0DataStruct_ptr& ptr() { return _ptr; }
      SMPlan0DataStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SMStruct
  struct  SMStruct {
    class  _VISanon_seq_0_itransport__SMSALKDataStruct;
    typedef _VISanon_seq_0_itransport__SMSALKDataStruct* _VISanon_seq_0_itransport__SMSALKDataStruct_ptr;

    class  _VISanon_seq_0_itransport__SMSALKDataStruct : private VISResource {
    private:
      SMSALKDataStruct *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static SMSALKDataStruct *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(SMSALKDataStruct* _data);

      _VISanon_seq_0_itransport__SMSALKDataStruct(::CORBA::ULong _max = 0);
      _VISanon_seq_0_itransport__SMSALKDataStruct(::CORBA::ULong max,
                                                  ::CORBA::ULong length,
                                                  SMSALKDataStruct *_data,
                                                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_itransport__SMSALKDataStruct(const _VISanon_seq_0_itransport__SMSALKDataStruct&);
      virtual ~_VISanon_seq_0_itransport__SMSALKDataStruct();

      _VISanon_seq_0_itransport__SMSALKDataStruct& operator=(const _VISanon_seq_0_itransport__SMSALKDataStruct&);
      _VISanon_seq_0_itransport__SMSALKDataStruct& operator=(const _VISanon_seq_0_itransport__SMSALKDataStruct* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   SMSALKDataStruct *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      SMSALKDataStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const SMSALKDataStruct* get_buffer() const;

      SMSALKDataStruct& operator[](::CORBA::ULong _index);
      const SMSALKDataStruct& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_itransport__SMSALKDataStruct *_duplicate(_VISanon_seq_0_itransport__SMSALKDataStruct* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_itransport__SMSALKDataStruct *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__SMSALKDataStruct&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__SMSALKDataStruct&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_itransport__SMSALKDataStruct* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_itransport__SMSALKDataStruct_ptr& _obj);

    };

    class  _VISanon_seq_0_itransport__SMSALKDataStruct_out;

    class  _VISanon_seq_0_itransport__SMSALKDataStruct_var {
      friend class _VISanon_seq_0_itransport__SMSALKDataStruct_out;
       private:
      _VISanon_seq_0_itransport__SMSALKDataStruct *_ptr;
       public:
      _VISanon_seq_0_itransport__SMSALKDataStruct_var() : _ptr((_VISanon_seq_0_itransport__SMSALKDataStruct*)NULL) {}
      _VISanon_seq_0_itransport__SMSALKDataStruct_var(_VISanon_seq_0_itransport__SMSALKDataStruct *_p) : _ptr(_p) {}
      _VISanon_seq_0_itransport__SMSALKDataStruct_var(const _VISanon_seq_0_itransport__SMSALKDataStruct_var& _var) :_ptr(_VISanon_seq_0_itransport__SMSALKDataStruct::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_itransport__SMSALKDataStruct_var() { _VISanon_seq_0_itransport__SMSALKDataStruct::_release(_ptr); }
      _VISanon_seq_0_itransport__SMSALKDataStruct_var& operator=(_VISanon_seq_0_itransport__SMSALKDataStruct* _p) {
        _VISanon_seq_0_itransport__SMSALKDataStruct::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_itransport__SMSALKDataStruct_var& operator=(const _VISanon_seq_0_itransport__SMSALKDataStruct_var& _var) {
        _VISanon_seq_0_itransport__SMSALKDataStruct::_release(_ptr);
        _ptr = _VISanon_seq_0_itransport__SMSALKDataStruct::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_itransport__SMSALKDataStruct*() const { return _ptr; }

      _VISanon_seq_0_itransport__SMSALKDataStruct* operator->() { return _ptr; }
      const _VISanon_seq_0_itransport__SMSALKDataStruct* operator->() const { return _ptr; }

      operator _VISanon_seq_0_itransport__SMSALKDataStruct&() { return *_ptr; }
      operator const _VISanon_seq_0_itransport__SMSALKDataStruct&() const { return *_ptr; }

      const _VISanon_seq_0_itransport__SMSALKDataStruct& in() const { return *_ptr; }
      _VISanon_seq_0_itransport__SMSALKDataStruct& inout() { return *_ptr; }
      _VISanon_seq_0_itransport__SMSALKDataStruct_ptr & out() {
        _VISanon_seq_0_itransport__SMSALKDataStruct::_release(_ptr);
        _ptr = (_VISanon_seq_0_itransport__SMSALKDataStruct *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_itransport__SMSALKDataStruct* _retn() {
        _VISanon_seq_0_itransport__SMSALKDataStruct* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_itransport__SMSALKDataStruct *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__SMSALKDataStruct_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__SMSALKDataStruct_var&);

      SMSALKDataStruct& operator[](::CORBA::ULong _index);
      const SMSALKDataStruct& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_itransport__SMSALKDataStruct_out {
      private:
        _VISanon_seq_0_itransport__SMSALKDataStruct_ptr& _ptr;
        static _VISanon_seq_0_itransport__SMSALKDataStruct* _nil() { return (_VISanon_seq_0_itransport__SMSALKDataStruct*)NULL; }

        void operator=(const _VISanon_seq_0_itransport__SMSALKDataStruct_out&);
        void operator=(const _VISanon_seq_0_itransport__SMSALKDataStruct_var&);
      public:
        _VISanon_seq_0_itransport__SMSALKDataStruct_out(const _VISanon_seq_0_itransport__SMSALKDataStruct_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_itransport__SMSALKDataStruct_out(_VISanon_seq_0_itransport__SMSALKDataStruct_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_itransport__SMSALKDataStruct_out(_VISanon_seq_0_itransport__SMSALKDataStruct_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_itransport__SMSALKDataStruct_out& operator=(_VISanon_seq_0_itransport__SMSALKDataStruct* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_itransport__SMSALKDataStruct_ptr&() { return _ptr; }
        _VISanon_seq_0_itransport__SMSALKDataStruct_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_itransport__SMSALKDataStruct* operator->() { return _ptr; }
    };

    ::CORBA::String_var regionName;
    SMHeaderStruct header;
    typedef _VISanon_seq_0_itransport__SMSALKDataStruct _salkData_seq;
    _salkData_seq salkData;
    SMPlan0DataStruct plan0;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SMStruct&);
    friend VISistream& _marshal_out(VISistream&, SMStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMStruct*& _obj);

  };
  typedef SMStruct * SMStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SMStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SMStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SMStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMStruct& _val);

  class  SMStruct_out;

  class  SMStruct_var {
    friend class SMStruct_out;
  private:
    SMStruct_ptr _ptr;
  public:
    SMStruct_var() : _ptr((SMStruct*)NULL) {}
    SMStruct_var(SMStruct *_p) : _ptr(_p) {}

    SMStruct_var(const SMStruct_var& _var) {
      _ptr = _var._ptr ? (new SMStruct(*_var._ptr)) : (SMStruct*)NULL;
    }

    virtual ~SMStruct_var() { delete _ptr; }
    SMStruct_var& operator=(SMStruct* _p);
    SMStruct_var& operator=(const SMStruct_var& _var);
    operator SMStruct*() const { return _ptr; }

    SMStruct* operator->() { return _ptr; }
    const SMStruct* operator->() const { return _ptr; }

    operator SMStruct&() { return *_ptr; }
    operator const SMStruct&() const { return *_ptr; }

    const SMStruct& in() const { return *_ptr; }
    SMStruct& inout() { return *_ptr; }
    SMStruct_ptr& out() {
      delete _ptr;
      _ptr = (SMStruct_ptr) NULL;
      return _ptr;
    }

    SMStruct_ptr _retn() {
      SMStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SMStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SMStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SMStruct_var&);
  };
  class  SMStruct_out {
    private:
      SMStruct_ptr& _ptr;
      static SMStruct* _nil() { return (SMStruct*)NULL; }

      void operator=(const SMStruct_out&);
      void operator=(const SMStruct_var&);
    public:
      SMStruct_out(const SMStruct_out& _o) : _ptr(_o._ptr) {}
      SMStruct_out(SMStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SMStruct_out(SMStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SMStruct_out& operator=(SMStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SMStruct_ptr&() { return _ptr; }
      SMStruct_ptr& ptr() { return _ptr; }
      SMStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteSummaryStatusStruct
  struct  SiteSummaryStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort siteSts;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteSummaryStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteSummaryStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSummaryStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSummaryStatusStruct*& _obj);

  };
  typedef SiteSummaryStatusStruct * SiteSummaryStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSummaryStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSummaryStatusStruct& _val);

  class  SiteSummaryStatusStruct_var {
  private:
    SiteSummaryStatusStruct_ptr _ptr;
  public:
    SiteSummaryStatusStruct_var() : _ptr((SiteSummaryStatusStruct*)NULL) {}
    SiteSummaryStatusStruct_var(SiteSummaryStatusStruct *_p) : _ptr(_p) {}

    SiteSummaryStatusStruct_var(const SiteSummaryStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteSummaryStatusStruct(*_var._ptr)) : (SiteSummaryStatusStruct*)NULL;
    }

    virtual ~SiteSummaryStatusStruct_var() { delete _ptr; }
    SiteSummaryStatusStruct_var& operator=(SiteSummaryStatusStruct* _p);
    SiteSummaryStatusStruct_var& operator=(const SiteSummaryStatusStruct_var& _var);
    operator SiteSummaryStatusStruct*() const { return _ptr; }

    SiteSummaryStatusStruct* operator->() { return _ptr; }
    const SiteSummaryStatusStruct* operator->() const { return _ptr; }

    operator SiteSummaryStatusStruct&() { return *_ptr; }
    operator const SiteSummaryStatusStruct&() const { return *_ptr; }

    const SiteSummaryStatusStruct& in() const { return *_ptr; }
    SiteSummaryStatusStruct& inout() { return *_ptr; }
    SiteSummaryStatusStruct& out() { return *_ptr; }
    SiteSummaryStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteSummaryStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSummaryStatusStruct_var&);
  };
  typedef SiteSummaryStatusStruct& SiteSummaryStatusStruct_out;
  class  SiteSummaryStatusStructSeq;
  typedef SiteSummaryStatusStructSeq* SiteSummaryStatusStructSeq_ptr;

  class  SiteSummaryStatusStructSeq : private VISResource {
  private:
    SiteSummaryStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteSummaryStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteSummaryStatusStruct* _data);

    SiteSummaryStatusStructSeq(::CORBA::ULong _max = 0);
    SiteSummaryStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                               SiteSummaryStatusStruct *_data,
                               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteSummaryStatusStructSeq(const SiteSummaryStatusStructSeq&);
    virtual ~SiteSummaryStatusStructSeq();

    SiteSummaryStatusStructSeq& operator=(const SiteSummaryStatusStructSeq&);
    SiteSummaryStatusStructSeq& operator=(const SiteSummaryStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteSummaryStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteSummaryStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteSummaryStatusStruct* get_buffer() const;

    SiteSummaryStatusStruct& operator[](::CORBA::ULong _index);
    const SiteSummaryStatusStruct& operator[](::CORBA::ULong _index) const;

    static SiteSummaryStatusStructSeq *_duplicate(SiteSummaryStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteSummaryStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteSummaryStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteSummaryStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSummaryStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSummaryStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSummaryStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSummaryStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSummaryStatusStructSeq& _val);
  class  SiteSummaryStatusStructSeq_out;

  class  SiteSummaryStatusStructSeq_var {
    friend class SiteSummaryStatusStructSeq_out;
     private:
    SiteSummaryStatusStructSeq *_ptr;
     public:
    SiteSummaryStatusStructSeq_var() : _ptr((SiteSummaryStatusStructSeq*)NULL) {}
    SiteSummaryStatusStructSeq_var(SiteSummaryStatusStructSeq *_p) : _ptr(_p) {}
    SiteSummaryStatusStructSeq_var(const SiteSummaryStatusStructSeq_var& _var) :_ptr(SiteSummaryStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteSummaryStatusStructSeq_var() { SiteSummaryStatusStructSeq::_release(_ptr); }
    SiteSummaryStatusStructSeq_var& operator=(SiteSummaryStatusStructSeq* _p) {
      SiteSummaryStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteSummaryStatusStructSeq_var& operator=(const SiteSummaryStatusStructSeq_var& _var) {
      SiteSummaryStatusStructSeq::_release(_ptr);
      _ptr = SiteSummaryStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteSummaryStatusStructSeq*() const { return _ptr; }

    SiteSummaryStatusStructSeq* operator->() { return _ptr; }
    const SiteSummaryStatusStructSeq* operator->() const { return _ptr; }

    operator SiteSummaryStatusStructSeq&() { return *_ptr; }
    operator const SiteSummaryStatusStructSeq&() const { return *_ptr; }

    const SiteSummaryStatusStructSeq& in() const { return *_ptr; }
    SiteSummaryStatusStructSeq& inout() { return *_ptr; }
    SiteSummaryStatusStructSeq_ptr & out() {
      SiteSummaryStatusStructSeq::_release(_ptr);
      _ptr = (SiteSummaryStatusStructSeq *)NULL;
      return _ptr;
    }

    SiteSummaryStatusStructSeq* _retn() {
      SiteSummaryStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteSummaryStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteSummaryStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSummaryStatusStructSeq_var&);

    SiteSummaryStatusStruct& operator[](::CORBA::ULong _index);
    const SiteSummaryStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteSummaryStatusStructSeq_out {
    private:
      SiteSummaryStatusStructSeq_ptr& _ptr;
      static SiteSummaryStatusStructSeq* _nil() { return (SiteSummaryStatusStructSeq*)NULL; }

      void operator=(const SiteSummaryStatusStructSeq_out&);
      void operator=(const SiteSummaryStatusStructSeq_var&);
    public:
      SiteSummaryStatusStructSeq_out(const SiteSummaryStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteSummaryStatusStructSeq_out(SiteSummaryStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteSummaryStatusStructSeq_out(SiteSummaryStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteSummaryStatusStructSeq_out& operator=(SiteSummaryStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteSummaryStatusStructSeq_ptr&() { return _ptr; }
      SiteSummaryStatusStructSeq_ptr& ptr() { return _ptr; }
      SiteSummaryStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteAlarmStatusStruct
  struct  SiteAlarmStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::ULong almFlags;
    ::CORBA::ULong detAlmFlags;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteAlarmStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteAlarmStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteAlarmStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteAlarmStatusStruct*& _obj);

  };
  typedef SiteAlarmStatusStruct * SiteAlarmStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteAlarmStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteAlarmStatusStruct& _val);

  class  SiteAlarmStatusStruct_var {
  private:
    SiteAlarmStatusStruct_ptr _ptr;
  public:
    SiteAlarmStatusStruct_var() : _ptr((SiteAlarmStatusStruct*)NULL) {}
    SiteAlarmStatusStruct_var(SiteAlarmStatusStruct *_p) : _ptr(_p) {}

    SiteAlarmStatusStruct_var(const SiteAlarmStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteAlarmStatusStruct(*_var._ptr)) : (SiteAlarmStatusStruct*)NULL;
    }

    virtual ~SiteAlarmStatusStruct_var() { delete _ptr; }
    SiteAlarmStatusStruct_var& operator=(SiteAlarmStatusStruct* _p);
    SiteAlarmStatusStruct_var& operator=(const SiteAlarmStatusStruct_var& _var);
    operator SiteAlarmStatusStruct*() const { return _ptr; }

    SiteAlarmStatusStruct* operator->() { return _ptr; }
    const SiteAlarmStatusStruct* operator->() const { return _ptr; }

    operator SiteAlarmStatusStruct&() { return *_ptr; }
    operator const SiteAlarmStatusStruct&() const { return *_ptr; }

    const SiteAlarmStatusStruct& in() const { return *_ptr; }
    SiteAlarmStatusStruct& inout() { return *_ptr; }
    SiteAlarmStatusStruct& out() { return *_ptr; }
    SiteAlarmStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteAlarmStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteAlarmStatusStruct_var&);
  };
  typedef SiteAlarmStatusStruct& SiteAlarmStatusStruct_out;
  class  SiteAlarmStatusStructSeq;
  typedef SiteAlarmStatusStructSeq* SiteAlarmStatusStructSeq_ptr;

  class  SiteAlarmStatusStructSeq : private VISResource {
  private:
    SiteAlarmStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteAlarmStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteAlarmStatusStruct* _data);

    SiteAlarmStatusStructSeq(::CORBA::ULong _max = 0);
    SiteAlarmStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                             SiteAlarmStatusStruct *_data,
                             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteAlarmStatusStructSeq(const SiteAlarmStatusStructSeq&);
    virtual ~SiteAlarmStatusStructSeq();

    SiteAlarmStatusStructSeq& operator=(const SiteAlarmStatusStructSeq&);
    SiteAlarmStatusStructSeq& operator=(const SiteAlarmStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteAlarmStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteAlarmStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteAlarmStatusStruct* get_buffer() const;

    SiteAlarmStatusStruct& operator[](::CORBA::ULong _index);
    const SiteAlarmStatusStruct& operator[](::CORBA::ULong _index) const;

    static SiteAlarmStatusStructSeq *_duplicate(SiteAlarmStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteAlarmStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteAlarmStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteAlarmStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteAlarmStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteAlarmStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteAlarmStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteAlarmStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteAlarmStatusStructSeq& _val);
  class  SiteAlarmStatusStructSeq_out;

  class  SiteAlarmStatusStructSeq_var {
    friend class SiteAlarmStatusStructSeq_out;
     private:
    SiteAlarmStatusStructSeq *_ptr;
     public:
    SiteAlarmStatusStructSeq_var() : _ptr((SiteAlarmStatusStructSeq*)NULL) {}
    SiteAlarmStatusStructSeq_var(SiteAlarmStatusStructSeq *_p) : _ptr(_p) {}
    SiteAlarmStatusStructSeq_var(const SiteAlarmStatusStructSeq_var& _var) :_ptr(SiteAlarmStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteAlarmStatusStructSeq_var() { SiteAlarmStatusStructSeq::_release(_ptr); }
    SiteAlarmStatusStructSeq_var& operator=(SiteAlarmStatusStructSeq* _p) {
      SiteAlarmStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteAlarmStatusStructSeq_var& operator=(const SiteAlarmStatusStructSeq_var& _var) {
      SiteAlarmStatusStructSeq::_release(_ptr);
      _ptr = SiteAlarmStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteAlarmStatusStructSeq*() const { return _ptr; }

    SiteAlarmStatusStructSeq* operator->() { return _ptr; }
    const SiteAlarmStatusStructSeq* operator->() const { return _ptr; }

    operator SiteAlarmStatusStructSeq&() { return *_ptr; }
    operator const SiteAlarmStatusStructSeq&() const { return *_ptr; }

    const SiteAlarmStatusStructSeq& in() const { return *_ptr; }
    SiteAlarmStatusStructSeq& inout() { return *_ptr; }
    SiteAlarmStatusStructSeq_ptr & out() {
      SiteAlarmStatusStructSeq::_release(_ptr);
      _ptr = (SiteAlarmStatusStructSeq *)NULL;
      return _ptr;
    }

    SiteAlarmStatusStructSeq* _retn() {
      SiteAlarmStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteAlarmStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteAlarmStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteAlarmStatusStructSeq_var&);

    SiteAlarmStatusStruct& operator[](::CORBA::ULong _index);
    const SiteAlarmStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteAlarmStatusStructSeq_out {
    private:
      SiteAlarmStatusStructSeq_ptr& _ptr;
      static SiteAlarmStatusStructSeq* _nil() { return (SiteAlarmStatusStructSeq*)NULL; }

      void operator=(const SiteAlarmStatusStructSeq_out&);
      void operator=(const SiteAlarmStatusStructSeq_var&);
    public:
      SiteAlarmStatusStructSeq_out(const SiteAlarmStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteAlarmStatusStructSeq_out(SiteAlarmStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteAlarmStatusStructSeq_out(SiteAlarmStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteAlarmStatusStructSeq_out& operator=(SiteAlarmStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteAlarmStatusStructSeq_ptr&() { return _ptr; }
      SiteAlarmStatusStructSeq_ptr& ptr() { return _ptr; }
      SiteAlarmStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SitePhaseStatusStruct
  struct  SitePhaseStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort phaseData;
    ::CORBA::UShort phaseTimes;
    ::CORBA::UShort phaseSts;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SitePhaseStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SitePhaseStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SitePhaseStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SitePhaseStatusStruct*& _obj);

  };
  typedef SitePhaseStatusStruct * SitePhaseStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SitePhaseStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SitePhaseStatusStruct& _val);

  class  SitePhaseStatusStruct_var {
  private:
    SitePhaseStatusStruct_ptr _ptr;
  public:
    SitePhaseStatusStruct_var() : _ptr((SitePhaseStatusStruct*)NULL) {}
    SitePhaseStatusStruct_var(SitePhaseStatusStruct *_p) : _ptr(_p) {}

    SitePhaseStatusStruct_var(const SitePhaseStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SitePhaseStatusStruct(*_var._ptr)) : (SitePhaseStatusStruct*)NULL;
    }

    virtual ~SitePhaseStatusStruct_var() { delete _ptr; }
    SitePhaseStatusStruct_var& operator=(SitePhaseStatusStruct* _p);
    SitePhaseStatusStruct_var& operator=(const SitePhaseStatusStruct_var& _var);
    operator SitePhaseStatusStruct*() const { return _ptr; }

    SitePhaseStatusStruct* operator->() { return _ptr; }
    const SitePhaseStatusStruct* operator->() const { return _ptr; }

    operator SitePhaseStatusStruct&() { return *_ptr; }
    operator const SitePhaseStatusStruct&() const { return *_ptr; }

    const SitePhaseStatusStruct& in() const { return *_ptr; }
    SitePhaseStatusStruct& inout() { return *_ptr; }
    SitePhaseStatusStruct& out() { return *_ptr; }
    SitePhaseStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SitePhaseStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SitePhaseStatusStruct_var&);
  };
  typedef SitePhaseStatusStruct& SitePhaseStatusStruct_out;
  class  SitePhaseStatusStructSeq;
  typedef SitePhaseStatusStructSeq* SitePhaseStatusStructSeq_ptr;

  class  SitePhaseStatusStructSeq : private VISResource {
  private:
    SitePhaseStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SitePhaseStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SitePhaseStatusStruct* _data);

    SitePhaseStatusStructSeq(::CORBA::ULong _max = 0);
    SitePhaseStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                             SitePhaseStatusStruct *_data,
                             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SitePhaseStatusStructSeq(const SitePhaseStatusStructSeq&);
    virtual ~SitePhaseStatusStructSeq();

    SitePhaseStatusStructSeq& operator=(const SitePhaseStatusStructSeq&);
    SitePhaseStatusStructSeq& operator=(const SitePhaseStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SitePhaseStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SitePhaseStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SitePhaseStatusStruct* get_buffer() const;

    SitePhaseStatusStruct& operator[](::CORBA::ULong _index);
    const SitePhaseStatusStruct& operator[](::CORBA::ULong _index) const;

    static SitePhaseStatusStructSeq *_duplicate(SitePhaseStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SitePhaseStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SitePhaseStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SitePhaseStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SitePhaseStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SitePhaseStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SitePhaseStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SitePhaseStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SitePhaseStatusStructSeq& _val);
  class  SitePhaseStatusStructSeq_out;

  class  SitePhaseStatusStructSeq_var {
    friend class SitePhaseStatusStructSeq_out;
     private:
    SitePhaseStatusStructSeq *_ptr;
     public:
    SitePhaseStatusStructSeq_var() : _ptr((SitePhaseStatusStructSeq*)NULL) {}
    SitePhaseStatusStructSeq_var(SitePhaseStatusStructSeq *_p) : _ptr(_p) {}
    SitePhaseStatusStructSeq_var(const SitePhaseStatusStructSeq_var& _var) :_ptr(SitePhaseStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SitePhaseStatusStructSeq_var() { SitePhaseStatusStructSeq::_release(_ptr); }
    SitePhaseStatusStructSeq_var& operator=(SitePhaseStatusStructSeq* _p) {
      SitePhaseStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SitePhaseStatusStructSeq_var& operator=(const SitePhaseStatusStructSeq_var& _var) {
      SitePhaseStatusStructSeq::_release(_ptr);
      _ptr = SitePhaseStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SitePhaseStatusStructSeq*() const { return _ptr; }

    SitePhaseStatusStructSeq* operator->() { return _ptr; }
    const SitePhaseStatusStructSeq* operator->() const { return _ptr; }

    operator SitePhaseStatusStructSeq&() { return *_ptr; }
    operator const SitePhaseStatusStructSeq&() const { return *_ptr; }

    const SitePhaseStatusStructSeq& in() const { return *_ptr; }
    SitePhaseStatusStructSeq& inout() { return *_ptr; }
    SitePhaseStatusStructSeq_ptr & out() {
      SitePhaseStatusStructSeq::_release(_ptr);
      _ptr = (SitePhaseStatusStructSeq *)NULL;
      return _ptr;
    }

    SitePhaseStatusStructSeq* _retn() {
      SitePhaseStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SitePhaseStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SitePhaseStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SitePhaseStatusStructSeq_var&);

    SitePhaseStatusStruct& operator[](::CORBA::ULong _index);
    const SitePhaseStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SitePhaseStatusStructSeq_out {
    private:
      SitePhaseStatusStructSeq_ptr& _ptr;
      static SitePhaseStatusStructSeq* _nil() { return (SitePhaseStatusStructSeq*)NULL; }

      void operator=(const SitePhaseStatusStructSeq_out&);
      void operator=(const SitePhaseStatusStructSeq_var&);
    public:
      SitePhaseStatusStructSeq_out(const SitePhaseStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SitePhaseStatusStructSeq_out(SitePhaseStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SitePhaseStatusStructSeq_out(SitePhaseStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SitePhaseStatusStructSeq_out& operator=(SitePhaseStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SitePhaseStatusStructSeq_ptr&() { return _ptr; }
      SitePhaseStatusStructSeq_ptr& ptr() { return _ptr; }
      SitePhaseStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SitePlanStatusStruct
  struct  SitePlanStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::Octet planNos;
    ::CORBA::Octet specialFacilities;
    ::CORBA::Octet locks;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SitePlanStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SitePlanStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SitePlanStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SitePlanStatusStruct*& _obj);

  };
  typedef SitePlanStatusStruct * SitePlanStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SitePlanStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SitePlanStatusStruct& _val);

  class  SitePlanStatusStruct_var {
  private:
    SitePlanStatusStruct_ptr _ptr;
  public:
    SitePlanStatusStruct_var() : _ptr((SitePlanStatusStruct*)NULL) {}
    SitePlanStatusStruct_var(SitePlanStatusStruct *_p) : _ptr(_p) {}

    SitePlanStatusStruct_var(const SitePlanStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SitePlanStatusStruct(*_var._ptr)) : (SitePlanStatusStruct*)NULL;
    }

    virtual ~SitePlanStatusStruct_var() { delete _ptr; }
    SitePlanStatusStruct_var& operator=(SitePlanStatusStruct* _p);
    SitePlanStatusStruct_var& operator=(const SitePlanStatusStruct_var& _var);
    operator SitePlanStatusStruct*() const { return _ptr; }

    SitePlanStatusStruct* operator->() { return _ptr; }
    const SitePlanStatusStruct* operator->() const { return _ptr; }

    operator SitePlanStatusStruct&() { return *_ptr; }
    operator const SitePlanStatusStruct&() const { return *_ptr; }

    const SitePlanStatusStruct& in() const { return *_ptr; }
    SitePlanStatusStruct& inout() { return *_ptr; }
    SitePlanStatusStruct& out() { return *_ptr; }
    SitePlanStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SitePlanStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SitePlanStatusStruct_var&);
  };
  typedef SitePlanStatusStruct& SitePlanStatusStruct_out;
  class  SitePlanStatusStructSeq;
  typedef SitePlanStatusStructSeq* SitePlanStatusStructSeq_ptr;

  class  SitePlanStatusStructSeq : private VISResource {
  private:
    SitePlanStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SitePlanStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SitePlanStatusStruct* _data);

    SitePlanStatusStructSeq(::CORBA::ULong _max = 0);
    SitePlanStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                            SitePlanStatusStruct *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SitePlanStatusStructSeq(const SitePlanStatusStructSeq&);
    virtual ~SitePlanStatusStructSeq();

    SitePlanStatusStructSeq& operator=(const SitePlanStatusStructSeq&);
    SitePlanStatusStructSeq& operator=(const SitePlanStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SitePlanStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SitePlanStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SitePlanStatusStruct* get_buffer() const;

    SitePlanStatusStruct& operator[](::CORBA::ULong _index);
    const SitePlanStatusStruct& operator[](::CORBA::ULong _index) const;

    static SitePlanStatusStructSeq *_duplicate(SitePlanStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SitePlanStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SitePlanStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SitePlanStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SitePlanStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SitePlanStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SitePlanStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SitePlanStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SitePlanStatusStructSeq& _val);
  class  SitePlanStatusStructSeq_out;

  class  SitePlanStatusStructSeq_var {
    friend class SitePlanStatusStructSeq_out;
     private:
    SitePlanStatusStructSeq *_ptr;
     public:
    SitePlanStatusStructSeq_var() : _ptr((SitePlanStatusStructSeq*)NULL) {}
    SitePlanStatusStructSeq_var(SitePlanStatusStructSeq *_p) : _ptr(_p) {}
    SitePlanStatusStructSeq_var(const SitePlanStatusStructSeq_var& _var) :_ptr(SitePlanStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SitePlanStatusStructSeq_var() { SitePlanStatusStructSeq::_release(_ptr); }
    SitePlanStatusStructSeq_var& operator=(SitePlanStatusStructSeq* _p) {
      SitePlanStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SitePlanStatusStructSeq_var& operator=(const SitePlanStatusStructSeq_var& _var) {
      SitePlanStatusStructSeq::_release(_ptr);
      _ptr = SitePlanStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SitePlanStatusStructSeq*() const { return _ptr; }

    SitePlanStatusStructSeq* operator->() { return _ptr; }
    const SitePlanStatusStructSeq* operator->() const { return _ptr; }

    operator SitePlanStatusStructSeq&() { return *_ptr; }
    operator const SitePlanStatusStructSeq&() const { return *_ptr; }

    const SitePlanStatusStructSeq& in() const { return *_ptr; }
    SitePlanStatusStructSeq& inout() { return *_ptr; }
    SitePlanStatusStructSeq_ptr & out() {
      SitePlanStatusStructSeq::_release(_ptr);
      _ptr = (SitePlanStatusStructSeq *)NULL;
      return _ptr;
    }

    SitePlanStatusStructSeq* _retn() {
      SitePlanStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SitePlanStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SitePlanStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SitePlanStatusStructSeq_var&);

    SitePlanStatusStruct& operator[](::CORBA::ULong _index);
    const SitePlanStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SitePlanStatusStructSeq_out {
    private:
      SitePlanStatusStructSeq_ptr& _ptr;
      static SitePlanStatusStructSeq* _nil() { return (SitePlanStatusStructSeq*)NULL; }

      void operator=(const SitePlanStatusStructSeq_out&);
      void operator=(const SitePlanStatusStructSeq_var&);
    public:
      SitePlanStatusStructSeq_out(const SitePlanStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SitePlanStatusStructSeq_out(SitePlanStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SitePlanStatusStructSeq_out(SitePlanStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SitePlanStatusStructSeq_out& operator=(SitePlanStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SitePlanStatusStructSeq_ptr&() { return _ptr; }
      SitePlanStatusStructSeq_ptr& ptr() { return _ptr; }
      SitePlanStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteFlagsStatusStruct
  struct  SiteFlagsStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort xsfFlags;
    ::CORBA::UShort mssFlags;
    ::CORBA::UShort rsfFlags;
    ::CORBA::Octet zFlags;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteFlagsStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteFlagsStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteFlagsStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteFlagsStatusStruct*& _obj);

  };
  typedef SiteFlagsStatusStruct * SiteFlagsStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteFlagsStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteFlagsStatusStruct& _val);

  class  SiteFlagsStatusStruct_var {
  private:
    SiteFlagsStatusStruct_ptr _ptr;
  public:
    SiteFlagsStatusStruct_var() : _ptr((SiteFlagsStatusStruct*)NULL) {}
    SiteFlagsStatusStruct_var(SiteFlagsStatusStruct *_p) : _ptr(_p) {}

    SiteFlagsStatusStruct_var(const SiteFlagsStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteFlagsStatusStruct(*_var._ptr)) : (SiteFlagsStatusStruct*)NULL;
    }

    virtual ~SiteFlagsStatusStruct_var() { delete _ptr; }
    SiteFlagsStatusStruct_var& operator=(SiteFlagsStatusStruct* _p);
    SiteFlagsStatusStruct_var& operator=(const SiteFlagsStatusStruct_var& _var);
    operator SiteFlagsStatusStruct*() const { return _ptr; }

    SiteFlagsStatusStruct* operator->() { return _ptr; }
    const SiteFlagsStatusStruct* operator->() const { return _ptr; }

    operator SiteFlagsStatusStruct&() { return *_ptr; }
    operator const SiteFlagsStatusStruct&() const { return *_ptr; }

    const SiteFlagsStatusStruct& in() const { return *_ptr; }
    SiteFlagsStatusStruct& inout() { return *_ptr; }
    SiteFlagsStatusStruct& out() { return *_ptr; }
    SiteFlagsStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteFlagsStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteFlagsStatusStruct_var&);
  };
  typedef SiteFlagsStatusStruct& SiteFlagsStatusStruct_out;
  class  SiteFlagsStatusStructSeq;
  typedef SiteFlagsStatusStructSeq* SiteFlagsStatusStructSeq_ptr;

  class  SiteFlagsStatusStructSeq : private VISResource {
  private:
    SiteFlagsStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteFlagsStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteFlagsStatusStruct* _data);

    SiteFlagsStatusStructSeq(::CORBA::ULong _max = 0);
    SiteFlagsStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                             SiteFlagsStatusStruct *_data,
                             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteFlagsStatusStructSeq(const SiteFlagsStatusStructSeq&);
    virtual ~SiteFlagsStatusStructSeq();

    SiteFlagsStatusStructSeq& operator=(const SiteFlagsStatusStructSeq&);
    SiteFlagsStatusStructSeq& operator=(const SiteFlagsStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteFlagsStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteFlagsStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteFlagsStatusStruct* get_buffer() const;

    SiteFlagsStatusStruct& operator[](::CORBA::ULong _index);
    const SiteFlagsStatusStruct& operator[](::CORBA::ULong _index) const;

    static SiteFlagsStatusStructSeq *_duplicate(SiteFlagsStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteFlagsStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteFlagsStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteFlagsStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteFlagsStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteFlagsStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteFlagsStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteFlagsStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteFlagsStatusStructSeq& _val);
  class  SiteFlagsStatusStructSeq_out;

  class  SiteFlagsStatusStructSeq_var {
    friend class SiteFlagsStatusStructSeq_out;
     private:
    SiteFlagsStatusStructSeq *_ptr;
     public:
    SiteFlagsStatusStructSeq_var() : _ptr((SiteFlagsStatusStructSeq*)NULL) {}
    SiteFlagsStatusStructSeq_var(SiteFlagsStatusStructSeq *_p) : _ptr(_p) {}
    SiteFlagsStatusStructSeq_var(const SiteFlagsStatusStructSeq_var& _var) :_ptr(SiteFlagsStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteFlagsStatusStructSeq_var() { SiteFlagsStatusStructSeq::_release(_ptr); }
    SiteFlagsStatusStructSeq_var& operator=(SiteFlagsStatusStructSeq* _p) {
      SiteFlagsStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteFlagsStatusStructSeq_var& operator=(const SiteFlagsStatusStructSeq_var& _var) {
      SiteFlagsStatusStructSeq::_release(_ptr);
      _ptr = SiteFlagsStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteFlagsStatusStructSeq*() const { return _ptr; }

    SiteFlagsStatusStructSeq* operator->() { return _ptr; }
    const SiteFlagsStatusStructSeq* operator->() const { return _ptr; }

    operator SiteFlagsStatusStructSeq&() { return *_ptr; }
    operator const SiteFlagsStatusStructSeq&() const { return *_ptr; }

    const SiteFlagsStatusStructSeq& in() const { return *_ptr; }
    SiteFlagsStatusStructSeq& inout() { return *_ptr; }
    SiteFlagsStatusStructSeq_ptr & out() {
      SiteFlagsStatusStructSeq::_release(_ptr);
      _ptr = (SiteFlagsStatusStructSeq *)NULL;
      return _ptr;
    }

    SiteFlagsStatusStructSeq* _retn() {
      SiteFlagsStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteFlagsStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteFlagsStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteFlagsStatusStructSeq_var&);

    SiteFlagsStatusStruct& operator[](::CORBA::ULong _index);
    const SiteFlagsStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteFlagsStatusStructSeq_out {
    private:
      SiteFlagsStatusStructSeq_ptr& _ptr;
      static SiteFlagsStatusStructSeq* _nil() { return (SiteFlagsStatusStructSeq*)NULL; }

      void operator=(const SiteFlagsStatusStructSeq_out&);
      void operator=(const SiteFlagsStatusStructSeq_var&);
    public:
      SiteFlagsStatusStructSeq_out(const SiteFlagsStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteFlagsStatusStructSeq_out(SiteFlagsStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteFlagsStatusStructSeq_out(SiteFlagsStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteFlagsStatusStructSeq_out& operator=(SiteFlagsStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteFlagsStatusStructSeq_ptr&() { return _ptr; }
      SiteFlagsStatusStructSeq_ptr& ptr() { return _ptr; }
      SiteFlagsStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteSignalGroupStatusStruct
  struct  SiteSignalGroupStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::ULong signalGroupData;
    ::CORBA::Octet phaseDemands;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteSignalGroupStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteSignalGroupStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSignalGroupStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSignalGroupStatusStruct*& _obj);

  };
  typedef SiteSignalGroupStatusStruct * SiteSignalGroupStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSignalGroupStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSignalGroupStatusStruct& _val);

  class  SiteSignalGroupStatusStruct_var {
  private:
    SiteSignalGroupStatusStruct_ptr _ptr;
  public:
    SiteSignalGroupStatusStruct_var() : _ptr((SiteSignalGroupStatusStruct*)NULL) {}
    SiteSignalGroupStatusStruct_var(SiteSignalGroupStatusStruct *_p) : _ptr(_p) {}

    SiteSignalGroupStatusStruct_var(const SiteSignalGroupStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteSignalGroupStatusStruct(*_var._ptr)) : (SiteSignalGroupStatusStruct*)NULL;
    }

    virtual ~SiteSignalGroupStatusStruct_var() { delete _ptr; }
    SiteSignalGroupStatusStruct_var& operator=(SiteSignalGroupStatusStruct* _p);
    SiteSignalGroupStatusStruct_var& operator=(const SiteSignalGroupStatusStruct_var& _var);
    operator SiteSignalGroupStatusStruct*() const { return _ptr; }

    SiteSignalGroupStatusStruct* operator->() { return _ptr; }
    const SiteSignalGroupStatusStruct* operator->() const { return _ptr; }

    operator SiteSignalGroupStatusStruct&() { return *_ptr; }
    operator const SiteSignalGroupStatusStruct&() const { return *_ptr; }

    const SiteSignalGroupStatusStruct& in() const { return *_ptr; }
    SiteSignalGroupStatusStruct& inout() { return *_ptr; }
    SiteSignalGroupStatusStruct& out() { return *_ptr; }
    SiteSignalGroupStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteSignalGroupStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSignalGroupStatusStruct_var&);
  };
  typedef SiteSignalGroupStatusStruct& SiteSignalGroupStatusStruct_out;
  class  SiteSignalGroupStatusStructSeq;
  typedef SiteSignalGroupStatusStructSeq* SiteSignalGroupStatusStructSeq_ptr;

  class  SiteSignalGroupStatusStructSeq : private VISResource {
  private:
    SiteSignalGroupStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteSignalGroupStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteSignalGroupStatusStruct* _data);

    SiteSignalGroupStatusStructSeq(::CORBA::ULong _max = 0);
    SiteSignalGroupStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                                   SiteSignalGroupStatusStruct *_data,
                                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteSignalGroupStatusStructSeq(const SiteSignalGroupStatusStructSeq&);
    virtual ~SiteSignalGroupStatusStructSeq();

    SiteSignalGroupStatusStructSeq& operator=(const SiteSignalGroupStatusStructSeq&);
    SiteSignalGroupStatusStructSeq& operator=(const SiteSignalGroupStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteSignalGroupStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteSignalGroupStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteSignalGroupStatusStruct* get_buffer() const;

    SiteSignalGroupStatusStruct& operator[](::CORBA::ULong _index);
    const SiteSignalGroupStatusStruct& operator[](::CORBA::ULong _index) const;

    static SiteSignalGroupStatusStructSeq *_duplicate(SiteSignalGroupStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteSignalGroupStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteSignalGroupStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteSignalGroupStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSignalGroupStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSignalGroupStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSignalGroupStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSignalGroupStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSignalGroupStatusStructSeq& _val);
  class  SiteSignalGroupStatusStructSeq_out;

  class  SiteSignalGroupStatusStructSeq_var {
    friend class SiteSignalGroupStatusStructSeq_out;
     private:
    SiteSignalGroupStatusStructSeq *_ptr;
     public:
    SiteSignalGroupStatusStructSeq_var() : _ptr((SiteSignalGroupStatusStructSeq*)NULL) {}
    SiteSignalGroupStatusStructSeq_var(SiteSignalGroupStatusStructSeq *_p) : _ptr(_p) {}
    SiteSignalGroupStatusStructSeq_var(const SiteSignalGroupStatusStructSeq_var& _var) :_ptr(SiteSignalGroupStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteSignalGroupStatusStructSeq_var() { SiteSignalGroupStatusStructSeq::_release(_ptr); }
    SiteSignalGroupStatusStructSeq_var& operator=(SiteSignalGroupStatusStructSeq* _p) {
      SiteSignalGroupStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteSignalGroupStatusStructSeq_var& operator=(const SiteSignalGroupStatusStructSeq_var& _var) {
      SiteSignalGroupStatusStructSeq::_release(_ptr);
      _ptr = SiteSignalGroupStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteSignalGroupStatusStructSeq*() const { return _ptr; }

    SiteSignalGroupStatusStructSeq* operator->() { return _ptr; }
    const SiteSignalGroupStatusStructSeq* operator->() const { return _ptr; }

    operator SiteSignalGroupStatusStructSeq&() { return *_ptr; }
    operator const SiteSignalGroupStatusStructSeq&() const { return *_ptr; }

    const SiteSignalGroupStatusStructSeq& in() const { return *_ptr; }
    SiteSignalGroupStatusStructSeq& inout() { return *_ptr; }
    SiteSignalGroupStatusStructSeq_ptr & out() {
      SiteSignalGroupStatusStructSeq::_release(_ptr);
      _ptr = (SiteSignalGroupStatusStructSeq *)NULL;
      return _ptr;
    }

    SiteSignalGroupStatusStructSeq* _retn() {
      SiteSignalGroupStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteSignalGroupStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteSignalGroupStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSignalGroupStatusStructSeq_var&);

    SiteSignalGroupStatusStruct& operator[](::CORBA::ULong _index);
    const SiteSignalGroupStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteSignalGroupStatusStructSeq_out {
    private:
      SiteSignalGroupStatusStructSeq_ptr& _ptr;
      static SiteSignalGroupStatusStructSeq* _nil() { return (SiteSignalGroupStatusStructSeq*)NULL; }

      void operator=(const SiteSignalGroupStatusStructSeq_out&);
      void operator=(const SiteSignalGroupStatusStructSeq_var&);
    public:
      SiteSignalGroupStatusStructSeq_out(const SiteSignalGroupStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteSignalGroupStatusStructSeq_out(SiteSignalGroupStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteSignalGroupStatusStructSeq_out(SiteSignalGroupStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteSignalGroupStatusStructSeq_out& operator=(SiteSignalGroupStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteSignalGroupStatusStructSeq_ptr&() { return _ptr; }
      SiteSignalGroupStatusStructSeq_ptr& ptr() { return _ptr; }
      SiteSignalGroupStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteFullStatusStruct
  struct  SiteFullStatusStruct {

    ::CORBA::Long siteId;
    ::CORBA::UShort siteSts;
    ::CORBA::ULong almFlags;
    ::CORBA::ULong detAlmFlags;
    ::CORBA::UShort phaseData;
    ::CORBA::UShort phaseTimes;
    ::CORBA::UShort phaseSts;
    ::CORBA::Octet planNos;
    ::CORBA::Octet specialFacilities;
    ::CORBA::Octet locks;
    ::CORBA::UShort xsfFlags;
    ::CORBA::UShort mssFlags;
    ::CORBA::UShort rsfFlags;
    ::CORBA::Octet zFlags;
    ::CORBA::ULong signalGroupData;
    ::CORBA::Octet phaseDemands;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteFullStatusStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteFullStatusStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteFullStatusStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteFullStatusStruct*& _obj);

  };
  typedef SiteFullStatusStruct * SiteFullStatusStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteFullStatusStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteFullStatusStruct& _val);

  class  SiteFullStatusStruct_var {
  private:
    SiteFullStatusStruct_ptr _ptr;
  public:
    SiteFullStatusStruct_var() : _ptr((SiteFullStatusStruct*)NULL) {}
    SiteFullStatusStruct_var(SiteFullStatusStruct *_p) : _ptr(_p) {}

    SiteFullStatusStruct_var(const SiteFullStatusStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteFullStatusStruct(*_var._ptr)) : (SiteFullStatusStruct*)NULL;
    }

    virtual ~SiteFullStatusStruct_var() { delete _ptr; }
    SiteFullStatusStruct_var& operator=(SiteFullStatusStruct* _p);
    SiteFullStatusStruct_var& operator=(const SiteFullStatusStruct_var& _var);
    operator SiteFullStatusStruct*() const { return _ptr; }

    SiteFullStatusStruct* operator->() { return _ptr; }
    const SiteFullStatusStruct* operator->() const { return _ptr; }

    operator SiteFullStatusStruct&() { return *_ptr; }
    operator const SiteFullStatusStruct&() const { return *_ptr; }

    const SiteFullStatusStruct& in() const { return *_ptr; }
    SiteFullStatusStruct& inout() { return *_ptr; }
    SiteFullStatusStruct& out() { return *_ptr; }
    SiteFullStatusStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteFullStatusStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteFullStatusStruct_var&);
  };
  typedef SiteFullStatusStruct& SiteFullStatusStruct_out;
  class  SiteFullStatusStructSeq;
  typedef SiteFullStatusStructSeq* SiteFullStatusStructSeq_ptr;

  class  SiteFullStatusStructSeq : private VISResource {
  private:
    SiteFullStatusStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteFullStatusStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteFullStatusStruct* _data);

    SiteFullStatusStructSeq(::CORBA::ULong _max = 0);
    SiteFullStatusStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                            SiteFullStatusStruct *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteFullStatusStructSeq(const SiteFullStatusStructSeq&);
    virtual ~SiteFullStatusStructSeq();

    SiteFullStatusStructSeq& operator=(const SiteFullStatusStructSeq&);
    SiteFullStatusStructSeq& operator=(const SiteFullStatusStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteFullStatusStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteFullStatusStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteFullStatusStruct* get_buffer() const;

    SiteFullStatusStruct& operator[](::CORBA::ULong _index);
    const SiteFullStatusStruct& operator[](::CORBA::ULong _index) const;

    static SiteFullStatusStructSeq *_duplicate(SiteFullStatusStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteFullStatusStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteFullStatusStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteFullStatusStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteFullStatusStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteFullStatusStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteFullStatusStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteFullStatusStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteFullStatusStructSeq& _val);
  class  SiteFullStatusStructSeq_out;

  class  SiteFullStatusStructSeq_var {
    friend class SiteFullStatusStructSeq_out;
     private:
    SiteFullStatusStructSeq *_ptr;
     public:
    SiteFullStatusStructSeq_var() : _ptr((SiteFullStatusStructSeq*)NULL) {}
    SiteFullStatusStructSeq_var(SiteFullStatusStructSeq *_p) : _ptr(_p) {}
    SiteFullStatusStructSeq_var(const SiteFullStatusStructSeq_var& _var) :_ptr(SiteFullStatusStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteFullStatusStructSeq_var() { SiteFullStatusStructSeq::_release(_ptr); }
    SiteFullStatusStructSeq_var& operator=(SiteFullStatusStructSeq* _p) {
      SiteFullStatusStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteFullStatusStructSeq_var& operator=(const SiteFullStatusStructSeq_var& _var) {
      SiteFullStatusStructSeq::_release(_ptr);
      _ptr = SiteFullStatusStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteFullStatusStructSeq*() const { return _ptr; }

    SiteFullStatusStructSeq* operator->() { return _ptr; }
    const SiteFullStatusStructSeq* operator->() const { return _ptr; }

    operator SiteFullStatusStructSeq&() { return *_ptr; }
    operator const SiteFullStatusStructSeq&() const { return *_ptr; }

    const SiteFullStatusStructSeq& in() const { return *_ptr; }
    SiteFullStatusStructSeq& inout() { return *_ptr; }
    SiteFullStatusStructSeq_ptr & out() {
      SiteFullStatusStructSeq::_release(_ptr);
      _ptr = (SiteFullStatusStructSeq *)NULL;
      return _ptr;
    }

    SiteFullStatusStructSeq* _retn() {
      SiteFullStatusStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteFullStatusStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteFullStatusStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteFullStatusStructSeq_var&);

    SiteFullStatusStruct& operator[](::CORBA::ULong _index);
    const SiteFullStatusStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteFullStatusStructSeq_out {
    private:
      SiteFullStatusStructSeq_ptr& _ptr;
      static SiteFullStatusStructSeq* _nil() { return (SiteFullStatusStructSeq*)NULL; }

      void operator=(const SiteFullStatusStructSeq_out&);
      void operator=(const SiteFullStatusStructSeq_var&);
    public:
      SiteFullStatusStructSeq_out(const SiteFullStatusStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteFullStatusStructSeq_out(SiteFullStatusStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteFullStatusStructSeq_out(SiteFullStatusStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteFullStatusStructSeq_out& operator=(SiteFullStatusStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteFullStatusStructSeq_ptr&() { return _ptr; }
      SiteFullStatusStructSeq_ptr& ptr() { return _ptr; }
      SiteFullStatusStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::PhaseSplitDetailStruct
  struct  PhaseSplitDetailStruct {

    ::CORBA::Char phaseId;
    ::CORBA::UShort splitVal;
    ::CORBA::Octet features;
    ::CORBA::Char nextPhase;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const PhaseSplitDetailStruct&);
    friend VISistream& _marshal_out(VISistream&, PhaseSplitDetailStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const PhaseSplitDetailStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, PhaseSplitDetailStruct*& _obj);

  };
  typedef PhaseSplitDetailStruct * PhaseSplitDetailStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_PhaseSplitDetailStruct;
  extern  ::CORBA::TypeCode_ptr _tc_PhaseSplitDetailStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const PhaseSplitDetailStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PhaseSplitDetailStruct& _val);

  class  PhaseSplitDetailStruct_var {
  private:
    PhaseSplitDetailStruct_ptr _ptr;
  public:
    PhaseSplitDetailStruct_var() : _ptr((PhaseSplitDetailStruct*)NULL) {}
    PhaseSplitDetailStruct_var(PhaseSplitDetailStruct *_p) : _ptr(_p) {}

    PhaseSplitDetailStruct_var(const PhaseSplitDetailStruct_var& _var) {
      _ptr = _var._ptr ? (new PhaseSplitDetailStruct(*_var._ptr)) : (PhaseSplitDetailStruct*)NULL;
    }

    virtual ~PhaseSplitDetailStruct_var() { delete _ptr; }
    PhaseSplitDetailStruct_var& operator=(PhaseSplitDetailStruct* _p);
    PhaseSplitDetailStruct_var& operator=(const PhaseSplitDetailStruct_var& _var);
    operator PhaseSplitDetailStruct*() const { return _ptr; }

    PhaseSplitDetailStruct* operator->() { return _ptr; }
    const PhaseSplitDetailStruct* operator->() const { return _ptr; }

    operator PhaseSplitDetailStruct&() { return *_ptr; }
    operator const PhaseSplitDetailStruct&() const { return *_ptr; }

    const PhaseSplitDetailStruct& in() const { return *_ptr; }
    PhaseSplitDetailStruct& inout() { return *_ptr; }
    PhaseSplitDetailStruct& out() { return *_ptr; }
    PhaseSplitDetailStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const PhaseSplitDetailStruct_var&);
    friend VISistream& _marshal_out(VISistream&, PhaseSplitDetailStruct_var&);
  };
  typedef PhaseSplitDetailStruct& PhaseSplitDetailStruct_out;
  // idl struct: itransport::CyclePlanStruct
  struct  CyclePlanStruct {

    ::CORBA::UShort planNo;
    ::CORBA::UShort cl;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const CyclePlanStruct&);
    friend VISistream& _marshal_out(VISistream&, CyclePlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const CyclePlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, CyclePlanStruct*& _obj);

  };
  typedef CyclePlanStruct * CyclePlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_CyclePlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_CyclePlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const CyclePlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, CyclePlanStruct& _val);

  class  CyclePlanStruct_var {
  private:
    CyclePlanStruct_ptr _ptr;
  public:
    CyclePlanStruct_var() : _ptr((CyclePlanStruct*)NULL) {}
    CyclePlanStruct_var(CyclePlanStruct *_p) : _ptr(_p) {}

    CyclePlanStruct_var(const CyclePlanStruct_var& _var) {
      _ptr = _var._ptr ? (new CyclePlanStruct(*_var._ptr)) : (CyclePlanStruct*)NULL;
    }

    virtual ~CyclePlanStruct_var() { delete _ptr; }
    CyclePlanStruct_var& operator=(CyclePlanStruct* _p);
    CyclePlanStruct_var& operator=(const CyclePlanStruct_var& _var);
    operator CyclePlanStruct*() const { return _ptr; }

    CyclePlanStruct* operator->() { return _ptr; }
    const CyclePlanStruct* operator->() const { return _ptr; }

    operator CyclePlanStruct&() { return *_ptr; }
    operator const CyclePlanStruct&() const { return *_ptr; }

    const CyclePlanStruct& in() const { return *_ptr; }
    CyclePlanStruct& inout() { return *_ptr; }
    CyclePlanStruct& out() { return *_ptr; }
    CyclePlanStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const CyclePlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, CyclePlanStruct_var&);
  };
  typedef CyclePlanStruct& CyclePlanStruct_out;
  class  CyclePlanStructSeq;
  typedef CyclePlanStructSeq* CyclePlanStructSeq_ptr;

  class  CyclePlanStructSeq : private VISResource {
  private:
    CyclePlanStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static CyclePlanStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(CyclePlanStruct* _data);

    CyclePlanStructSeq(::CORBA::ULong _max = 0);
    CyclePlanStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                       CyclePlanStruct *_data,
                       ::CORBA::Boolean release = (::CORBA::Boolean)0);
    CyclePlanStructSeq(const CyclePlanStructSeq&);
    virtual ~CyclePlanStructSeq();

    CyclePlanStructSeq& operator=(const CyclePlanStructSeq&);
    CyclePlanStructSeq& operator=(const CyclePlanStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 CyclePlanStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    CyclePlanStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const CyclePlanStruct* get_buffer() const;

    CyclePlanStruct& operator[](::CORBA::ULong _index);
    const CyclePlanStruct& operator[](::CORBA::ULong _index) const;

    static CyclePlanStructSeq *_duplicate(CyclePlanStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(CyclePlanStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const CyclePlanStructSeq&);
    friend VISistream& _marshal_out(VISistream&, CyclePlanStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const CyclePlanStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, CyclePlanStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_CyclePlanStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_CyclePlanStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const CyclePlanStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, CyclePlanStructSeq& _val);
  class  CyclePlanStructSeq_out;

  class  CyclePlanStructSeq_var {
    friend class CyclePlanStructSeq_out;
     private:
    CyclePlanStructSeq *_ptr;
     public:
    CyclePlanStructSeq_var() : _ptr((CyclePlanStructSeq*)NULL) {}
    CyclePlanStructSeq_var(CyclePlanStructSeq *_p) : _ptr(_p) {}
    CyclePlanStructSeq_var(const CyclePlanStructSeq_var& _var) :_ptr(CyclePlanStructSeq::_duplicate(_var._ptr)){}
    virtual ~CyclePlanStructSeq_var() { CyclePlanStructSeq::_release(_ptr); }
    CyclePlanStructSeq_var& operator=(CyclePlanStructSeq* _p) {
      CyclePlanStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    CyclePlanStructSeq_var& operator=(const CyclePlanStructSeq_var& _var) {
      CyclePlanStructSeq::_release(_ptr);
      _ptr = CyclePlanStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator CyclePlanStructSeq*() const { return _ptr; }

    CyclePlanStructSeq* operator->() { return _ptr; }
    const CyclePlanStructSeq* operator->() const { return _ptr; }

    operator CyclePlanStructSeq&() { return *_ptr; }
    operator const CyclePlanStructSeq&() const { return *_ptr; }

    const CyclePlanStructSeq& in() const { return *_ptr; }
    CyclePlanStructSeq& inout() { return *_ptr; }
    CyclePlanStructSeq_ptr & out() {
      CyclePlanStructSeq::_release(_ptr);
      _ptr = (CyclePlanStructSeq *)NULL;
      return _ptr;
    }

    CyclePlanStructSeq* _retn() {
      CyclePlanStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (CyclePlanStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const CyclePlanStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, CyclePlanStructSeq_var&);

    CyclePlanStruct& operator[](::CORBA::ULong _index);
    const CyclePlanStruct& operator[](::CORBA::ULong _index) const;

  };
  class  CyclePlanStructSeq_out {
    private:
      CyclePlanStructSeq_ptr& _ptr;
      static CyclePlanStructSeq* _nil() { return (CyclePlanStructSeq*)NULL; }

      void operator=(const CyclePlanStructSeq_out&);
      void operator=(const CyclePlanStructSeq_var&);
    public:
      CyclePlanStructSeq_out(const CyclePlanStructSeq_out& _o) : _ptr(_o._ptr) {}
      CyclePlanStructSeq_out(CyclePlanStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      CyclePlanStructSeq_out(CyclePlanStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      CyclePlanStructSeq_out& operator=(CyclePlanStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator CyclePlanStructSeq_ptr&() { return _ptr; }
      CyclePlanStructSeq_ptr& ptr() { return _ptr; }
      CyclePlanStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SplitPlanStruct
  struct  SplitPlanStruct {
    class  _VISanon_seq_0_itransport__PhaseSplitDetailStruct;
    typedef _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr;

    class  _VISanon_seq_0_itransport__PhaseSplitDetailStruct : private VISResource {
    private:
      PhaseSplitDetailStruct *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static PhaseSplitDetailStruct *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(PhaseSplitDetailStruct* _data);

      _VISanon_seq_0_itransport__PhaseSplitDetailStruct(::CORBA::ULong _max = 0);
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct(::CORBA::ULong max,
                                                        ::CORBA::ULong length,
                                                        PhaseSplitDetailStruct *_data,
                                                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct&);
      virtual ~_VISanon_seq_0_itransport__PhaseSplitDetailStruct();

      _VISanon_seq_0_itransport__PhaseSplitDetailStruct& operator=(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct&);
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct& operator=(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   PhaseSplitDetailStruct *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      PhaseSplitDetailStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const PhaseSplitDetailStruct* get_buffer() const;

      PhaseSplitDetailStruct& operator[](::CORBA::ULong _index);
      const PhaseSplitDetailStruct& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_itransport__PhaseSplitDetailStruct *_duplicate(_VISanon_seq_0_itransport__PhaseSplitDetailStruct* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_itransport__PhaseSplitDetailStruct *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__PhaseSplitDetailStruct&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__PhaseSplitDetailStruct&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& _obj);

    };

    class  _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out;

    class  _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var {
      friend class _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out;
       private:
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct *_ptr;
       public:
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var() : _ptr((_VISanon_seq_0_itransport__PhaseSplitDetailStruct*)NULL) {}
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var(_VISanon_seq_0_itransport__PhaseSplitDetailStruct *_p) : _ptr(_p) {}
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& _var) :_ptr(_VISanon_seq_0_itransport__PhaseSplitDetailStruct::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var() { _VISanon_seq_0_itransport__PhaseSplitDetailStruct::_release(_ptr); }
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& operator=(_VISanon_seq_0_itransport__PhaseSplitDetailStruct* _p) {
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& operator=(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& _var) {
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct::_release(_ptr);
        _ptr = _VISanon_seq_0_itransport__PhaseSplitDetailStruct::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_itransport__PhaseSplitDetailStruct*() const { return _ptr; }

      _VISanon_seq_0_itransport__PhaseSplitDetailStruct* operator->() { return _ptr; }
      const _VISanon_seq_0_itransport__PhaseSplitDetailStruct* operator->() const { return _ptr; }

      operator _VISanon_seq_0_itransport__PhaseSplitDetailStruct&() { return *_ptr; }
      operator const _VISanon_seq_0_itransport__PhaseSplitDetailStruct&() const { return *_ptr; }

      const _VISanon_seq_0_itransport__PhaseSplitDetailStruct& in() const { return *_ptr; }
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct& inout() { return *_ptr; }
      _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr & out() {
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct::_release(_ptr);
        _ptr = (_VISanon_seq_0_itransport__PhaseSplitDetailStruct *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _retn() {
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_itransport__PhaseSplitDetailStruct *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var&);

      PhaseSplitDetailStruct& operator[](::CORBA::ULong _index);
      const PhaseSplitDetailStruct& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out {
      private:
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& _ptr;
        static _VISanon_seq_0_itransport__PhaseSplitDetailStruct* _nil() { return (_VISanon_seq_0_itransport__PhaseSplitDetailStruct*)NULL; }

        void operator=(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out&);
        void operator=(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_var&);
      public:
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out(const _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out(_VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out(_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_out& operator=(_VISanon_seq_0_itransport__PhaseSplitDetailStruct* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr&() { return _ptr; }
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_itransport__PhaseSplitDetailStruct* operator->() { return _ptr; }
    };

    ::CORBA::UShort planNo;
    ::CORBA::Octet flags;
    typedef _VISanon_seq_0_itransport__PhaseSplitDetailStruct _phaseSeq_seq;
    _phaseSeq_seq phaseSeq;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SplitPlanStruct&);
    friend VISistream& _marshal_out(VISistream&, SplitPlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SplitPlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SplitPlanStruct*& _obj);

  };
  typedef SplitPlanStruct * SplitPlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SplitPlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SplitPlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SplitPlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SplitPlanStruct& _val);

  class  SplitPlanStruct_out;

  class  SplitPlanStruct_var {
    friend class SplitPlanStruct_out;
  private:
    SplitPlanStruct_ptr _ptr;
  public:
    SplitPlanStruct_var() : _ptr((SplitPlanStruct*)NULL) {}
    SplitPlanStruct_var(SplitPlanStruct *_p) : _ptr(_p) {}

    SplitPlanStruct_var(const SplitPlanStruct_var& _var) {
      _ptr = _var._ptr ? (new SplitPlanStruct(*_var._ptr)) : (SplitPlanStruct*)NULL;
    }

    virtual ~SplitPlanStruct_var() { delete _ptr; }
    SplitPlanStruct_var& operator=(SplitPlanStruct* _p);
    SplitPlanStruct_var& operator=(const SplitPlanStruct_var& _var);
    operator SplitPlanStruct*() const { return _ptr; }

    SplitPlanStruct* operator->() { return _ptr; }
    const SplitPlanStruct* operator->() const { return _ptr; }

    operator SplitPlanStruct&() { return *_ptr; }
    operator const SplitPlanStruct&() const { return *_ptr; }

    const SplitPlanStruct& in() const { return *_ptr; }
    SplitPlanStruct& inout() { return *_ptr; }
    SplitPlanStruct_ptr& out() {
      delete _ptr;
      _ptr = (SplitPlanStruct_ptr) NULL;
      return _ptr;
    }

    SplitPlanStruct_ptr _retn() {
      SplitPlanStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SplitPlanStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SplitPlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SplitPlanStruct_var&);
  };
  class  SplitPlanStruct_out {
    private:
      SplitPlanStruct_ptr& _ptr;
      static SplitPlanStruct* _nil() { return (SplitPlanStruct*)NULL; }

      void operator=(const SplitPlanStruct_out&);
      void operator=(const SplitPlanStruct_var&);
    public:
      SplitPlanStruct_out(const SplitPlanStruct_out& _o) : _ptr(_o._ptr) {}
      SplitPlanStruct_out(SplitPlanStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SplitPlanStruct_out(SplitPlanStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SplitPlanStruct_out& operator=(SplitPlanStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SplitPlanStruct_ptr&() { return _ptr; }
      SplitPlanStruct_ptr& ptr() { return _ptr; }
      SplitPlanStruct* operator->() { return _ptr; }
  };
  class  SplitPlanStructSeq;
  typedef SplitPlanStructSeq* SplitPlanStructSeq_ptr;

  class  SplitPlanStructSeq : private VISResource {
  private:
    SplitPlanStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SplitPlanStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SplitPlanStruct* _data);

    SplitPlanStructSeq(::CORBA::ULong _max = 0);
    SplitPlanStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                       SplitPlanStruct *_data,
                       ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SplitPlanStructSeq(const SplitPlanStructSeq&);
    virtual ~SplitPlanStructSeq();

    SplitPlanStructSeq& operator=(const SplitPlanStructSeq&);
    SplitPlanStructSeq& operator=(const SplitPlanStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SplitPlanStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SplitPlanStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SplitPlanStruct* get_buffer() const;

    SplitPlanStruct& operator[](::CORBA::ULong _index);
    const SplitPlanStruct& operator[](::CORBA::ULong _index) const;

    static SplitPlanStructSeq *_duplicate(SplitPlanStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SplitPlanStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SplitPlanStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SplitPlanStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SplitPlanStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SplitPlanStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SplitPlanStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SplitPlanStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SplitPlanStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SplitPlanStructSeq& _val);
  class  SplitPlanStructSeq_out;

  class  SplitPlanStructSeq_var {
    friend class SplitPlanStructSeq_out;
     private:
    SplitPlanStructSeq *_ptr;
     public:
    SplitPlanStructSeq_var() : _ptr((SplitPlanStructSeq*)NULL) {}
    SplitPlanStructSeq_var(SplitPlanStructSeq *_p) : _ptr(_p) {}
    SplitPlanStructSeq_var(const SplitPlanStructSeq_var& _var) :_ptr(SplitPlanStructSeq::_duplicate(_var._ptr)){}
    virtual ~SplitPlanStructSeq_var() { SplitPlanStructSeq::_release(_ptr); }
    SplitPlanStructSeq_var& operator=(SplitPlanStructSeq* _p) {
      SplitPlanStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SplitPlanStructSeq_var& operator=(const SplitPlanStructSeq_var& _var) {
      SplitPlanStructSeq::_release(_ptr);
      _ptr = SplitPlanStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SplitPlanStructSeq*() const { return _ptr; }

    SplitPlanStructSeq* operator->() { return _ptr; }
    const SplitPlanStructSeq* operator->() const { return _ptr; }

    operator SplitPlanStructSeq&() { return *_ptr; }
    operator const SplitPlanStructSeq&() const { return *_ptr; }

    const SplitPlanStructSeq& in() const { return *_ptr; }
    SplitPlanStructSeq& inout() { return *_ptr; }
    SplitPlanStructSeq_ptr & out() {
      SplitPlanStructSeq::_release(_ptr);
      _ptr = (SplitPlanStructSeq *)NULL;
      return _ptr;
    }

    SplitPlanStructSeq* _retn() {
      SplitPlanStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SplitPlanStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SplitPlanStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SplitPlanStructSeq_var&);

    SplitPlanStruct& operator[](::CORBA::ULong _index);
    const SplitPlanStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SplitPlanStructSeq_out {
    private:
      SplitPlanStructSeq_ptr& _ptr;
      static SplitPlanStructSeq* _nil() { return (SplitPlanStructSeq*)NULL; }

      void operator=(const SplitPlanStructSeq_out&);
      void operator=(const SplitPlanStructSeq_var&);
    public:
      SplitPlanStructSeq_out(const SplitPlanStructSeq_out& _o) : _ptr(_o._ptr) {}
      SplitPlanStructSeq_out(SplitPlanStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SplitPlanStructSeq_out(SplitPlanStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SplitPlanStructSeq_out& operator=(SplitPlanStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SplitPlanStructSeq_ptr&() { return _ptr; }
      SplitPlanStructSeq_ptr& ptr() { return _ptr; }
      SplitPlanStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteSplitPlanStruct
  struct  SiteSplitPlanStruct {

    ::CORBA::Long siteNo;
    ::CORBA::UShort dcl;
    ::CORBA::UShort allowLateDemands;
    ::CORBA::UShort lateDemandThreshold;
    SplitPlanStructSeq planSeq;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteSplitPlanStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteSplitPlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteSplitPlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteSplitPlanStruct*& _obj);

  };
  typedef SiteSplitPlanStruct * SiteSplitPlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteSplitPlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteSplitPlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteSplitPlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteSplitPlanStruct& _val);

  class  SiteSplitPlanStruct_out;

  class  SiteSplitPlanStruct_var {
    friend class SiteSplitPlanStruct_out;
  private:
    SiteSplitPlanStruct_ptr _ptr;
  public:
    SiteSplitPlanStruct_var() : _ptr((SiteSplitPlanStruct*)NULL) {}
    SiteSplitPlanStruct_var(SiteSplitPlanStruct *_p) : _ptr(_p) {}

    SiteSplitPlanStruct_var(const SiteSplitPlanStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteSplitPlanStruct(*_var._ptr)) : (SiteSplitPlanStruct*)NULL;
    }

    virtual ~SiteSplitPlanStruct_var() { delete _ptr; }
    SiteSplitPlanStruct_var& operator=(SiteSplitPlanStruct* _p);
    SiteSplitPlanStruct_var& operator=(const SiteSplitPlanStruct_var& _var);
    operator SiteSplitPlanStruct*() const { return _ptr; }

    SiteSplitPlanStruct* operator->() { return _ptr; }
    const SiteSplitPlanStruct* operator->() const { return _ptr; }

    operator SiteSplitPlanStruct&() { return *_ptr; }
    operator const SiteSplitPlanStruct&() const { return *_ptr; }

    const SiteSplitPlanStruct& in() const { return *_ptr; }
    SiteSplitPlanStruct& inout() { return *_ptr; }
    SiteSplitPlanStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteSplitPlanStruct_ptr) NULL;
      return _ptr;
    }

    SiteSplitPlanStruct_ptr _retn() {
      SiteSplitPlanStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteSplitPlanStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteSplitPlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteSplitPlanStruct_var&);
  };
  class  SiteSplitPlanStruct_out {
    private:
      SiteSplitPlanStruct_ptr& _ptr;
      static SiteSplitPlanStruct* _nil() { return (SiteSplitPlanStruct*)NULL; }

      void operator=(const SiteSplitPlanStruct_out&);
      void operator=(const SiteSplitPlanStruct_var&);
    public:
      SiteSplitPlanStruct_out(const SiteSplitPlanStruct_out& _o) : _ptr(_o._ptr) {}
      SiteSplitPlanStruct_out(SiteSplitPlanStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteSplitPlanStruct_out(SiteSplitPlanStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteSplitPlanStruct_out& operator=(SiteSplitPlanStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteSplitPlanStruct_ptr&() { return _ptr; }
      SiteSplitPlanStruct_ptr& ptr() { return _ptr; }
      SiteSplitPlanStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::LinkPlanStruct
  struct  LinkPlanStruct {

    ::CORBA::UShort PlanNo;
    ::CORBA::UShort lcl;
    ::CORBA::UShort hcl;
    ::CORBA::Long siteId;
    ::CORBA::Char phaseId;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const LinkPlanStruct&);
    friend VISistream& _marshal_out(VISistream&, LinkPlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const LinkPlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LinkPlanStruct*& _obj);

  };
  typedef LinkPlanStruct * LinkPlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_LinkPlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_LinkPlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const LinkPlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LinkPlanStruct& _val);

  class  LinkPlanStruct_var {
  private:
    LinkPlanStruct_ptr _ptr;
  public:
    LinkPlanStruct_var() : _ptr((LinkPlanStruct*)NULL) {}
    LinkPlanStruct_var(LinkPlanStruct *_p) : _ptr(_p) {}

    LinkPlanStruct_var(const LinkPlanStruct_var& _var) {
      _ptr = _var._ptr ? (new LinkPlanStruct(*_var._ptr)) : (LinkPlanStruct*)NULL;
    }

    virtual ~LinkPlanStruct_var() { delete _ptr; }
    LinkPlanStruct_var& operator=(LinkPlanStruct* _p);
    LinkPlanStruct_var& operator=(const LinkPlanStruct_var& _var);
    operator LinkPlanStruct*() const { return _ptr; }

    LinkPlanStruct* operator->() { return _ptr; }
    const LinkPlanStruct* operator->() const { return _ptr; }

    operator LinkPlanStruct&() { return *_ptr; }
    operator const LinkPlanStruct&() const { return *_ptr; }

    const LinkPlanStruct& in() const { return *_ptr; }
    LinkPlanStruct& inout() { return *_ptr; }
    LinkPlanStruct& out() { return *_ptr; }
    LinkPlanStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const LinkPlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, LinkPlanStruct_var&);
  };
  typedef LinkPlanStruct& LinkPlanStruct_out;
  class  LinkPlanStructSeq;
  typedef LinkPlanStructSeq* LinkPlanStructSeq_ptr;

  class  LinkPlanStructSeq : private VISResource {
  private:
    LinkPlanStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static LinkPlanStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(LinkPlanStruct* _data);

    LinkPlanStructSeq(::CORBA::ULong _max = 0);
    LinkPlanStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                      LinkPlanStruct *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    LinkPlanStructSeq(const LinkPlanStructSeq&);
    virtual ~LinkPlanStructSeq();

    LinkPlanStructSeq& operator=(const LinkPlanStructSeq&);
    LinkPlanStructSeq& operator=(const LinkPlanStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 LinkPlanStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    LinkPlanStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const LinkPlanStruct* get_buffer() const;

    LinkPlanStruct& operator[](::CORBA::ULong _index);
    const LinkPlanStruct& operator[](::CORBA::ULong _index) const;

    static LinkPlanStructSeq *_duplicate(LinkPlanStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(LinkPlanStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const LinkPlanStructSeq&);
    friend VISistream& _marshal_out(VISistream&, LinkPlanStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const LinkPlanStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LinkPlanStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_LinkPlanStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_LinkPlanStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const LinkPlanStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LinkPlanStructSeq& _val);
  class  LinkPlanStructSeq_out;

  class  LinkPlanStructSeq_var {
    friend class LinkPlanStructSeq_out;
     private:
    LinkPlanStructSeq *_ptr;
     public:
    LinkPlanStructSeq_var() : _ptr((LinkPlanStructSeq*)NULL) {}
    LinkPlanStructSeq_var(LinkPlanStructSeq *_p) : _ptr(_p) {}
    LinkPlanStructSeq_var(const LinkPlanStructSeq_var& _var) :_ptr(LinkPlanStructSeq::_duplicate(_var._ptr)){}
    virtual ~LinkPlanStructSeq_var() { LinkPlanStructSeq::_release(_ptr); }
    LinkPlanStructSeq_var& operator=(LinkPlanStructSeq* _p) {
      LinkPlanStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    LinkPlanStructSeq_var& operator=(const LinkPlanStructSeq_var& _var) {
      LinkPlanStructSeq::_release(_ptr);
      _ptr = LinkPlanStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator LinkPlanStructSeq*() const { return _ptr; }

    LinkPlanStructSeq* operator->() { return _ptr; }
    const LinkPlanStructSeq* operator->() const { return _ptr; }

    operator LinkPlanStructSeq&() { return *_ptr; }
    operator const LinkPlanStructSeq&() const { return *_ptr; }

    const LinkPlanStructSeq& in() const { return *_ptr; }
    LinkPlanStructSeq& inout() { return *_ptr; }
    LinkPlanStructSeq_ptr & out() {
      LinkPlanStructSeq::_release(_ptr);
      _ptr = (LinkPlanStructSeq *)NULL;
      return _ptr;
    }

    LinkPlanStructSeq* _retn() {
      LinkPlanStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (LinkPlanStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const LinkPlanStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, LinkPlanStructSeq_var&);

    LinkPlanStruct& operator[](::CORBA::ULong _index);
    const LinkPlanStruct& operator[](::CORBA::ULong _index) const;

  };
  class  LinkPlanStructSeq_out {
    private:
      LinkPlanStructSeq_ptr& _ptr;
      static LinkPlanStructSeq* _nil() { return (LinkPlanStructSeq*)NULL; }

      void operator=(const LinkPlanStructSeq_out&);
      void operator=(const LinkPlanStructSeq_var&);
    public:
      LinkPlanStructSeq_out(const LinkPlanStructSeq_out& _o) : _ptr(_o._ptr) {}
      LinkPlanStructSeq_out(LinkPlanStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      LinkPlanStructSeq_out(LinkPlanStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      LinkPlanStructSeq_out& operator=(LinkPlanStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator LinkPlanStructSeq_ptr&() { return _ptr; }
      LinkPlanStructSeq_ptr& ptr() { return _ptr; }
      LinkPlanStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SSOffsetPlanStruct
  struct  SSOffsetPlanStruct {

    ::CORBA::UShort planNo;
    ::CORBA::UShort lclOffset;
    ::CORBA::UShort hclOffset;
    ::CORBA::Octet interpolate;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SSOffsetPlanStruct&);
    friend VISistream& _marshal_out(VISistream&, SSOffsetPlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SSOffsetPlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SSOffsetPlanStruct*& _obj);

  };
  typedef SSOffsetPlanStruct * SSOffsetPlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SSOffsetPlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SSOffsetPlanStruct& _val);

  class  SSOffsetPlanStruct_var {
  private:
    SSOffsetPlanStruct_ptr _ptr;
  public:
    SSOffsetPlanStruct_var() : _ptr((SSOffsetPlanStruct*)NULL) {}
    SSOffsetPlanStruct_var(SSOffsetPlanStruct *_p) : _ptr(_p) {}

    SSOffsetPlanStruct_var(const SSOffsetPlanStruct_var& _var) {
      _ptr = _var._ptr ? (new SSOffsetPlanStruct(*_var._ptr)) : (SSOffsetPlanStruct*)NULL;
    }

    virtual ~SSOffsetPlanStruct_var() { delete _ptr; }
    SSOffsetPlanStruct_var& operator=(SSOffsetPlanStruct* _p);
    SSOffsetPlanStruct_var& operator=(const SSOffsetPlanStruct_var& _var);
    operator SSOffsetPlanStruct*() const { return _ptr; }

    SSOffsetPlanStruct* operator->() { return _ptr; }
    const SSOffsetPlanStruct* operator->() const { return _ptr; }

    operator SSOffsetPlanStruct&() { return *_ptr; }
    operator const SSOffsetPlanStruct&() const { return *_ptr; }

    const SSOffsetPlanStruct& in() const { return *_ptr; }
    SSOffsetPlanStruct& inout() { return *_ptr; }
    SSOffsetPlanStruct& out() { return *_ptr; }
    SSOffsetPlanStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SSOffsetPlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SSOffsetPlanStruct_var&);
  };
  typedef SSOffsetPlanStruct& SSOffsetPlanStruct_out;
  class  SSOffsetPlanStructSeq;
  typedef SSOffsetPlanStructSeq* SSOffsetPlanStructSeq_ptr;

  class  SSOffsetPlanStructSeq : private VISResource {
  private:
    SSOffsetPlanStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SSOffsetPlanStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SSOffsetPlanStruct* _data);

    SSOffsetPlanStructSeq(::CORBA::ULong _max = 0);
    SSOffsetPlanStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                          SSOffsetPlanStruct *_data,
                          ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SSOffsetPlanStructSeq(const SSOffsetPlanStructSeq&);
    virtual ~SSOffsetPlanStructSeq();

    SSOffsetPlanStructSeq& operator=(const SSOffsetPlanStructSeq&);
    SSOffsetPlanStructSeq& operator=(const SSOffsetPlanStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SSOffsetPlanStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SSOffsetPlanStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SSOffsetPlanStruct* get_buffer() const;

    SSOffsetPlanStruct& operator[](::CORBA::ULong _index);
    const SSOffsetPlanStruct& operator[](::CORBA::ULong _index) const;

    static SSOffsetPlanStructSeq *_duplicate(SSOffsetPlanStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SSOffsetPlanStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SSOffsetPlanStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SSOffsetPlanStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SSOffsetPlanStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SSOffsetPlanStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SSOffsetPlanStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SSOffsetPlanStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SSOffsetPlanStructSeq& _val);
  class  SSOffsetPlanStructSeq_out;

  class  SSOffsetPlanStructSeq_var {
    friend class SSOffsetPlanStructSeq_out;
     private:
    SSOffsetPlanStructSeq *_ptr;
     public:
    SSOffsetPlanStructSeq_var() : _ptr((SSOffsetPlanStructSeq*)NULL) {}
    SSOffsetPlanStructSeq_var(SSOffsetPlanStructSeq *_p) : _ptr(_p) {}
    SSOffsetPlanStructSeq_var(const SSOffsetPlanStructSeq_var& _var) :_ptr(SSOffsetPlanStructSeq::_duplicate(_var._ptr)){}
    virtual ~SSOffsetPlanStructSeq_var() { SSOffsetPlanStructSeq::_release(_ptr); }
    SSOffsetPlanStructSeq_var& operator=(SSOffsetPlanStructSeq* _p) {
      SSOffsetPlanStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SSOffsetPlanStructSeq_var& operator=(const SSOffsetPlanStructSeq_var& _var) {
      SSOffsetPlanStructSeq::_release(_ptr);
      _ptr = SSOffsetPlanStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SSOffsetPlanStructSeq*() const { return _ptr; }

    SSOffsetPlanStructSeq* operator->() { return _ptr; }
    const SSOffsetPlanStructSeq* operator->() const { return _ptr; }

    operator SSOffsetPlanStructSeq&() { return *_ptr; }
    operator const SSOffsetPlanStructSeq&() const { return *_ptr; }

    const SSOffsetPlanStructSeq& in() const { return *_ptr; }
    SSOffsetPlanStructSeq& inout() { return *_ptr; }
    SSOffsetPlanStructSeq_ptr & out() {
      SSOffsetPlanStructSeq::_release(_ptr);
      _ptr = (SSOffsetPlanStructSeq *)NULL;
      return _ptr;
    }

    SSOffsetPlanStructSeq* _retn() {
      SSOffsetPlanStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SSOffsetPlanStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SSOffsetPlanStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SSOffsetPlanStructSeq_var&);

    SSOffsetPlanStruct& operator[](::CORBA::ULong _index);
    const SSOffsetPlanStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SSOffsetPlanStructSeq_out {
    private:
      SSOffsetPlanStructSeq_ptr& _ptr;
      static SSOffsetPlanStructSeq* _nil() { return (SSOffsetPlanStructSeq*)NULL; }

      void operator=(const SSOffsetPlanStructSeq_out&);
      void operator=(const SSOffsetPlanStructSeq_var&);
    public:
      SSOffsetPlanStructSeq_out(const SSOffsetPlanStructSeq_out& _o) : _ptr(_o._ptr) {}
      SSOffsetPlanStructSeq_out(SSOffsetPlanStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SSOffsetPlanStructSeq_out(SSOffsetPlanStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SSOffsetPlanStructSeq_out& operator=(SSOffsetPlanStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SSOffsetPlanStructSeq_ptr&() { return _ptr; }
      SSOffsetPlanStructSeq_ptr& ptr() { return _ptr; }
      SSOffsetPlanStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteOffsetPlanStruct
  struct  SiteOffsetPlanStruct {

    ::CORBA::UShort planNo;
    ::CORBA::UShort lclOffset;
    ::CORBA::UShort hclOffset;
    ::CORBA::Octet slaveIntersection;
    ::CORBA::Char coordinatedPhase;
    ::CORBA::Long masterSiteId;
    ::CORBA::UShort slaveOffset;
    ::CORBA::Char masterPhase;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteOffsetPlanStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteOffsetPlanStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteOffsetPlanStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteOffsetPlanStruct*& _obj);

  };
  typedef SiteOffsetPlanStruct * SiteOffsetPlanStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteOffsetPlanStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteOffsetPlanStruct& _val);

  class  SiteOffsetPlanStruct_var {
  private:
    SiteOffsetPlanStruct_ptr _ptr;
  public:
    SiteOffsetPlanStruct_var() : _ptr((SiteOffsetPlanStruct*)NULL) {}
    SiteOffsetPlanStruct_var(SiteOffsetPlanStruct *_p) : _ptr(_p) {}

    SiteOffsetPlanStruct_var(const SiteOffsetPlanStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteOffsetPlanStruct(*_var._ptr)) : (SiteOffsetPlanStruct*)NULL;
    }

    virtual ~SiteOffsetPlanStruct_var() { delete _ptr; }
    SiteOffsetPlanStruct_var& operator=(SiteOffsetPlanStruct* _p);
    SiteOffsetPlanStruct_var& operator=(const SiteOffsetPlanStruct_var& _var);
    operator SiteOffsetPlanStruct*() const { return _ptr; }

    SiteOffsetPlanStruct* operator->() { return _ptr; }
    const SiteOffsetPlanStruct* operator->() const { return _ptr; }

    operator SiteOffsetPlanStruct&() { return *_ptr; }
    operator const SiteOffsetPlanStruct&() const { return *_ptr; }

    const SiteOffsetPlanStruct& in() const { return *_ptr; }
    SiteOffsetPlanStruct& inout() { return *_ptr; }
    SiteOffsetPlanStruct& out() { return *_ptr; }
    SiteOffsetPlanStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteOffsetPlanStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteOffsetPlanStruct_var&);
  };
  typedef SiteOffsetPlanStruct& SiteOffsetPlanStruct_out;
  class  SiteOffsetPlanStructSeq;
  typedef SiteOffsetPlanStructSeq* SiteOffsetPlanStructSeq_ptr;

  class  SiteOffsetPlanStructSeq : private VISResource {
  private:
    SiteOffsetPlanStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteOffsetPlanStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteOffsetPlanStruct* _data);

    SiteOffsetPlanStructSeq(::CORBA::ULong _max = 0);
    SiteOffsetPlanStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                            SiteOffsetPlanStruct *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteOffsetPlanStructSeq(const SiteOffsetPlanStructSeq&);
    virtual ~SiteOffsetPlanStructSeq();

    SiteOffsetPlanStructSeq& operator=(const SiteOffsetPlanStructSeq&);
    SiteOffsetPlanStructSeq& operator=(const SiteOffsetPlanStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteOffsetPlanStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteOffsetPlanStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteOffsetPlanStruct* get_buffer() const;

    SiteOffsetPlanStruct& operator[](::CORBA::ULong _index);
    const SiteOffsetPlanStruct& operator[](::CORBA::ULong _index) const;

    static SiteOffsetPlanStructSeq *_duplicate(SiteOffsetPlanStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteOffsetPlanStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteOffsetPlanStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteOffsetPlanStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteOffsetPlanStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteOffsetPlanStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteOffsetPlanStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteOffsetPlanStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteOffsetPlanStructSeq& _val);
  class  SiteOffsetPlanStructSeq_out;

  class  SiteOffsetPlanStructSeq_var {
    friend class SiteOffsetPlanStructSeq_out;
     private:
    SiteOffsetPlanStructSeq *_ptr;
     public:
    SiteOffsetPlanStructSeq_var() : _ptr((SiteOffsetPlanStructSeq*)NULL) {}
    SiteOffsetPlanStructSeq_var(SiteOffsetPlanStructSeq *_p) : _ptr(_p) {}
    SiteOffsetPlanStructSeq_var(const SiteOffsetPlanStructSeq_var& _var) :_ptr(SiteOffsetPlanStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteOffsetPlanStructSeq_var() { SiteOffsetPlanStructSeq::_release(_ptr); }
    SiteOffsetPlanStructSeq_var& operator=(SiteOffsetPlanStructSeq* _p) {
      SiteOffsetPlanStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteOffsetPlanStructSeq_var& operator=(const SiteOffsetPlanStructSeq_var& _var) {
      SiteOffsetPlanStructSeq::_release(_ptr);
      _ptr = SiteOffsetPlanStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteOffsetPlanStructSeq*() const { return _ptr; }

    SiteOffsetPlanStructSeq* operator->() { return _ptr; }
    const SiteOffsetPlanStructSeq* operator->() const { return _ptr; }

    operator SiteOffsetPlanStructSeq&() { return *_ptr; }
    operator const SiteOffsetPlanStructSeq&() const { return *_ptr; }

    const SiteOffsetPlanStructSeq& in() const { return *_ptr; }
    SiteOffsetPlanStructSeq& inout() { return *_ptr; }
    SiteOffsetPlanStructSeq_ptr & out() {
      SiteOffsetPlanStructSeq::_release(_ptr);
      _ptr = (SiteOffsetPlanStructSeq *)NULL;
      return _ptr;
    }

    SiteOffsetPlanStructSeq* _retn() {
      SiteOffsetPlanStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteOffsetPlanStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteOffsetPlanStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteOffsetPlanStructSeq_var&);

    SiteOffsetPlanStruct& operator[](::CORBA::ULong _index);
    const SiteOffsetPlanStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteOffsetPlanStructSeq_out {
    private:
      SiteOffsetPlanStructSeq_ptr& _ptr;
      static SiteOffsetPlanStructSeq* _nil() { return (SiteOffsetPlanStructSeq*)NULL; }

      void operator=(const SiteOffsetPlanStructSeq_out&);
      void operator=(const SiteOffsetPlanStructSeq_var&);
    public:
      SiteOffsetPlanStructSeq_out(const SiteOffsetPlanStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteOffsetPlanStructSeq_out(SiteOffsetPlanStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteOffsetPlanStructSeq_out(SiteOffsetPlanStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteOffsetPlanStructSeq_out& operator=(SiteOffsetPlanStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteOffsetPlanStructSeq_ptr&() { return _ptr; }
      SiteOffsetPlanStructSeq_ptr& ptr() { return _ptr; }
      SiteOffsetPlanStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SIDetStruct
  struct  SIDetStruct {

    ::CORBA::UShort siNo;
    ::CORBA::Long siteId;
    ::CORBA::ULong detMask;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SIDetStruct&);
    friend VISistream& _marshal_out(VISistream&, SIDetStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SIDetStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SIDetStruct*& _obj);

  };
  typedef SIDetStruct * SIDetStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SIDetStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SIDetStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SIDetStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SIDetStruct& _val);

  class  SIDetStruct_var {
  private:
    SIDetStruct_ptr _ptr;
  public:
    SIDetStruct_var() : _ptr((SIDetStruct*)NULL) {}
    SIDetStruct_var(SIDetStruct *_p) : _ptr(_p) {}

    SIDetStruct_var(const SIDetStruct_var& _var) {
      _ptr = _var._ptr ? (new SIDetStruct(*_var._ptr)) : (SIDetStruct*)NULL;
    }

    virtual ~SIDetStruct_var() { delete _ptr; }
    SIDetStruct_var& operator=(SIDetStruct* _p);
    SIDetStruct_var& operator=(const SIDetStruct_var& _var);
    operator SIDetStruct*() const { return _ptr; }

    SIDetStruct* operator->() { return _ptr; }
    const SIDetStruct* operator->() const { return _ptr; }

    operator SIDetStruct&() { return *_ptr; }
    operator const SIDetStruct&() const { return *_ptr; }

    const SIDetStruct& in() const { return *_ptr; }
    SIDetStruct& inout() { return *_ptr; }
    SIDetStruct& out() { return *_ptr; }
    SIDetStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SIDetStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SIDetStruct_var&);
  };
  typedef SIDetStruct& SIDetStruct_out;
  class  SIDetStructSeq;
  typedef SIDetStructSeq* SIDetStructSeq_ptr;

  class  SIDetStructSeq : private VISResource {
  private:
    SIDetStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SIDetStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SIDetStruct* _data);

    SIDetStructSeq(::CORBA::ULong _max = 0);
    SIDetStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                   SIDetStruct *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SIDetStructSeq(const SIDetStructSeq&);
    virtual ~SIDetStructSeq();

    SIDetStructSeq& operator=(const SIDetStructSeq&);
    SIDetStructSeq& operator=(const SIDetStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SIDetStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SIDetStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SIDetStruct* get_buffer() const;

    SIDetStruct& operator[](::CORBA::ULong _index);
    const SIDetStruct& operator[](::CORBA::ULong _index) const;

    static SIDetStructSeq *_duplicate(SIDetStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SIDetStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SIDetStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SIDetStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SIDetStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SIDetStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SIDetStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SIDetStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SIDetStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SIDetStructSeq& _val);
  class  SIDetStructSeq_out;

  class  SIDetStructSeq_var {
    friend class SIDetStructSeq_out;
     private:
    SIDetStructSeq *_ptr;
     public:
    SIDetStructSeq_var() : _ptr((SIDetStructSeq*)NULL) {}
    SIDetStructSeq_var(SIDetStructSeq *_p) : _ptr(_p) {}
    SIDetStructSeq_var(const SIDetStructSeq_var& _var) :_ptr(SIDetStructSeq::_duplicate(_var._ptr)){}
    virtual ~SIDetStructSeq_var() { SIDetStructSeq::_release(_ptr); }
    SIDetStructSeq_var& operator=(SIDetStructSeq* _p) {
      SIDetStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SIDetStructSeq_var& operator=(const SIDetStructSeq_var& _var) {
      SIDetStructSeq::_release(_ptr);
      _ptr = SIDetStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SIDetStructSeq*() const { return _ptr; }

    SIDetStructSeq* operator->() { return _ptr; }
    const SIDetStructSeq* operator->() const { return _ptr; }

    operator SIDetStructSeq&() { return *_ptr; }
    operator const SIDetStructSeq&() const { return *_ptr; }

    const SIDetStructSeq& in() const { return *_ptr; }
    SIDetStructSeq& inout() { return *_ptr; }
    SIDetStructSeq_ptr & out() {
      SIDetStructSeq::_release(_ptr);
      _ptr = (SIDetStructSeq *)NULL;
      return _ptr;
    }

    SIDetStructSeq* _retn() {
      SIDetStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SIDetStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SIDetStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SIDetStructSeq_var&);

    SIDetStruct& operator[](::CORBA::ULong _index);
    const SIDetStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SIDetStructSeq_out {
    private:
      SIDetStructSeq_ptr& _ptr;
      static SIDetStructSeq* _nil() { return (SIDetStructSeq*)NULL; }

      void operator=(const SIDetStructSeq_out&);
      void operator=(const SIDetStructSeq_var&);
    public:
      SIDetStructSeq_out(const SIDetStructSeq_out& _o) : _ptr(_o._ptr) {}
      SIDetStructSeq_out(SIDetStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SIDetStructSeq_out(SIDetStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SIDetStructSeq_out& operator=(SIDetStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SIDetStructSeq_ptr&() { return _ptr; }
      SIDetStructSeq_ptr& ptr() { return _ptr; }
      SIDetStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SASIStruct
  struct  SASIStruct {

    ::CORBA::UShort saNo;
    ::CORBA::UShort siNo;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SASIStruct&);
    friend VISistream& _marshal_out(VISistream&, SASIStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SASIStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SASIStruct*& _obj);

  };
  typedef SASIStruct * SASIStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SASIStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SASIStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SASIStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SASIStruct& _val);

  class  SASIStruct_var {
  private:
    SASIStruct_ptr _ptr;
  public:
    SASIStruct_var() : _ptr((SASIStruct*)NULL) {}
    SASIStruct_var(SASIStruct *_p) : _ptr(_p) {}

    SASIStruct_var(const SASIStruct_var& _var) {
      _ptr = _var._ptr ? (new SASIStruct(*_var._ptr)) : (SASIStruct*)NULL;
    }

    virtual ~SASIStruct_var() { delete _ptr; }
    SASIStruct_var& operator=(SASIStruct* _p);
    SASIStruct_var& operator=(const SASIStruct_var& _var);
    operator SASIStruct*() const { return _ptr; }

    SASIStruct* operator->() { return _ptr; }
    const SASIStruct* operator->() const { return _ptr; }

    operator SASIStruct&() { return *_ptr; }
    operator const SASIStruct&() const { return *_ptr; }

    const SASIStruct& in() const { return *_ptr; }
    SASIStruct& inout() { return *_ptr; }
    SASIStruct& out() { return *_ptr; }
    SASIStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SASIStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SASIStruct_var&);
  };
  typedef SASIStruct& SASIStruct_out;
  class  SASIStructSeq;
  typedef SASIStructSeq* SASIStructSeq_ptr;

  class  SASIStructSeq : private VISResource {
  private:
    SASIStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SASIStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SASIStruct* _data);

    SASIStructSeq(::CORBA::ULong _max = 0);
    SASIStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                  SASIStruct *_data,
                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SASIStructSeq(const SASIStructSeq&);
    virtual ~SASIStructSeq();

    SASIStructSeq& operator=(const SASIStructSeq&);
    SASIStructSeq& operator=(const SASIStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SASIStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SASIStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SASIStruct* get_buffer() const;

    SASIStruct& operator[](::CORBA::ULong _index);
    const SASIStruct& operator[](::CORBA::ULong _index) const;

    static SASIStructSeq *_duplicate(SASIStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SASIStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SASIStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SASIStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SASIStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SASIStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SASIStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SASIStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SASIStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SASIStructSeq& _val);
  class  SASIStructSeq_out;

  class  SASIStructSeq_var {
    friend class SASIStructSeq_out;
     private:
    SASIStructSeq *_ptr;
     public:
    SASIStructSeq_var() : _ptr((SASIStructSeq*)NULL) {}
    SASIStructSeq_var(SASIStructSeq *_p) : _ptr(_p) {}
    SASIStructSeq_var(const SASIStructSeq_var& _var) :_ptr(SASIStructSeq::_duplicate(_var._ptr)){}
    virtual ~SASIStructSeq_var() { SASIStructSeq::_release(_ptr); }
    SASIStructSeq_var& operator=(SASIStructSeq* _p) {
      SASIStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SASIStructSeq_var& operator=(const SASIStructSeq_var& _var) {
      SASIStructSeq::_release(_ptr);
      _ptr = SASIStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SASIStructSeq*() const { return _ptr; }

    SASIStructSeq* operator->() { return _ptr; }
    const SASIStructSeq* operator->() const { return _ptr; }

    operator SASIStructSeq&() { return *_ptr; }
    operator const SASIStructSeq&() const { return *_ptr; }

    const SASIStructSeq& in() const { return *_ptr; }
    SASIStructSeq& inout() { return *_ptr; }
    SASIStructSeq_ptr & out() {
      SASIStructSeq::_release(_ptr);
      _ptr = (SASIStructSeq *)NULL;
      return _ptr;
    }

    SASIStructSeq* _retn() {
      SASIStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SASIStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SASIStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SASIStructSeq_var&);

    SASIStruct& operator[](::CORBA::ULong _index);
    const SASIStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SASIStructSeq_out {
    private:
      SASIStructSeq_ptr& _ptr;
      static SASIStructSeq* _nil() { return (SASIStructSeq*)NULL; }

      void operator=(const SASIStructSeq_out&);
      void operator=(const SASIStructSeq_var&);
    public:
      SASIStructSeq_out(const SASIStructSeq_out& _o) : _ptr(_o._ptr) {}
      SASIStructSeq_out(SASIStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SASIStructSeq_out(SASIStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SASIStructSeq_out& operator=(SASIStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SASIStructSeq_ptr&() { return _ptr; }
      SASIStructSeq_ptr& ptr() { return _ptr; }
      SASIStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::UCDStruct
  struct  UCDStruct {

    ::CORBA::Octet ssNo;
    ::CORBA::Octet saNo;
    ::CORBA::Long siteId;
    ::CORBA::Char direction;
    ::CORBA::Octet duration;
    ::CORBA::ULong minuteFlags;
    ::CORBA::ULong linkId;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const UCDStruct&);
    friend VISistream& _marshal_out(VISistream&, UCDStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const UCDStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UCDStruct*& _obj);

  };
  typedef UCDStruct * UCDStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_UCDStruct;
  extern  ::CORBA::TypeCode_ptr _tc_UCDStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const UCDStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UCDStruct& _val);

  class  UCDStruct_var {
  private:
    UCDStruct_ptr _ptr;
  public:
    UCDStruct_var() : _ptr((UCDStruct*)NULL) {}
    UCDStruct_var(UCDStruct *_p) : _ptr(_p) {}

    UCDStruct_var(const UCDStruct_var& _var) {
      _ptr = _var._ptr ? (new UCDStruct(*_var._ptr)) : (UCDStruct*)NULL;
    }

    virtual ~UCDStruct_var() { delete _ptr; }
    UCDStruct_var& operator=(UCDStruct* _p);
    UCDStruct_var& operator=(const UCDStruct_var& _var);
    operator UCDStruct*() const { return _ptr; }

    UCDStruct* operator->() { return _ptr; }
    const UCDStruct* operator->() const { return _ptr; }

    operator UCDStruct&() { return *_ptr; }
    operator const UCDStruct&() const { return *_ptr; }

    const UCDStruct& in() const { return *_ptr; }
    UCDStruct& inout() { return *_ptr; }
    UCDStruct& out() { return *_ptr; }
    UCDStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const UCDStruct_var&);
    friend VISistream& _marshal_out(VISistream&, UCDStruct_var&);
  };
  typedef UCDStruct& UCDStruct_out;
  class  UCDStructSeq;
  typedef UCDStructSeq* UCDStructSeq_ptr;

  class  UCDStructSeq : private VISResource {
  private:
    UCDStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static UCDStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(UCDStruct* _data);

    UCDStructSeq(::CORBA::ULong _max = 0);
    UCDStructSeq(::CORBA::ULong max, ::CORBA::ULong length, UCDStruct *_data,
                 ::CORBA::Boolean release = (::CORBA::Boolean)0);
    UCDStructSeq(const UCDStructSeq&);
    virtual ~UCDStructSeq();

    UCDStructSeq& operator=(const UCDStructSeq&);
    UCDStructSeq& operator=(const UCDStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, UCDStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    UCDStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const UCDStruct* get_buffer() const;

    UCDStruct& operator[](::CORBA::ULong _index);
    const UCDStruct& operator[](::CORBA::ULong _index) const;

    static UCDStructSeq *_duplicate(UCDStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(UCDStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const UCDStructSeq&);
    friend VISistream& _marshal_out(VISistream&, UCDStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const UCDStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UCDStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_UCDStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_UCDStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const UCDStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UCDStructSeq& _val);
  class  UCDStructSeq_out;

  class  UCDStructSeq_var {
    friend class UCDStructSeq_out;
     private:
    UCDStructSeq *_ptr;
     public:
    UCDStructSeq_var() : _ptr((UCDStructSeq*)NULL) {}
    UCDStructSeq_var(UCDStructSeq *_p) : _ptr(_p) {}
    UCDStructSeq_var(const UCDStructSeq_var& _var) :_ptr(UCDStructSeq::_duplicate(_var._ptr)){}
    virtual ~UCDStructSeq_var() { UCDStructSeq::_release(_ptr); }
    UCDStructSeq_var& operator=(UCDStructSeq* _p) {
      UCDStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    UCDStructSeq_var& operator=(const UCDStructSeq_var& _var) {
      UCDStructSeq::_release(_ptr);
      _ptr = UCDStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator UCDStructSeq*() const { return _ptr; }

    UCDStructSeq* operator->() { return _ptr; }
    const UCDStructSeq* operator->() const { return _ptr; }

    operator UCDStructSeq&() { return *_ptr; }
    operator const UCDStructSeq&() const { return *_ptr; }

    const UCDStructSeq& in() const { return *_ptr; }
    UCDStructSeq& inout() { return *_ptr; }
    UCDStructSeq_ptr & out() {
      UCDStructSeq::_release(_ptr);
      _ptr = (UCDStructSeq *)NULL;
      return _ptr;
    }

    UCDStructSeq* _retn() {
      UCDStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (UCDStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const UCDStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, UCDStructSeq_var&);

    UCDStruct& operator[](::CORBA::ULong _index);
    const UCDStruct& operator[](::CORBA::ULong _index) const;

  };
  class  UCDStructSeq_out {
    private:
      UCDStructSeq_ptr& _ptr;
      static UCDStructSeq* _nil() { return (UCDStructSeq*)NULL; }

      void operator=(const UCDStructSeq_out&);
      void operator=(const UCDStructSeq_var&);
    public:
      UCDStructSeq_out(const UCDStructSeq_out& _o) : _ptr(_o._ptr) {}
      UCDStructSeq_out(UCDStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      UCDStructSeq_out(UCDStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      UCDStructSeq_out& operator=(UCDStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator UCDStructSeq_ptr&() { return _ptr; }
      UCDStructSeq_ptr& ptr() { return _ptr; }
      UCDStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Traffic_Alert_GLIDE
  struct  Traffic_Alert_GLIDE {

    ::CORBA::String_var alert_id;
    ::CORBA::String_var userId;
    ::CORBA::LongLong detectDate;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong ackDate;
    ::CORBA::String_var region_Name;
    ::CORBA::Short ss_No;
    ::CORBA::Short sa_No;
    ::CORBA::Long site_Id;
    ::CORBA::Char dir;
    ::CORBA::Short duration;
    ::CORBA::String_var minutes_Flag;
    ::CORBA::Long link_id;
    ::CORBA::String_var roadname;
    ::CORBA::Char qualif;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_GLIDE&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_GLIDE&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_GLIDE* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_GLIDE*& _obj);

  };
  typedef Traffic_Alert_GLIDE * Traffic_Alert_GLIDE_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_GLIDE& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_GLIDE& _val);

  class  Traffic_Alert_GLIDE_out;

  class  Traffic_Alert_GLIDE_var {
    friend class Traffic_Alert_GLIDE_out;
  private:
    Traffic_Alert_GLIDE_ptr _ptr;
  public:
    Traffic_Alert_GLIDE_var() : _ptr((Traffic_Alert_GLIDE*)NULL) {}
    Traffic_Alert_GLIDE_var(Traffic_Alert_GLIDE *_p) : _ptr(_p) {}

    Traffic_Alert_GLIDE_var(const Traffic_Alert_GLIDE_var& _var) {
      _ptr = _var._ptr ? (new Traffic_Alert_GLIDE(*_var._ptr)) : (Traffic_Alert_GLIDE*)NULL;
    }

    virtual ~Traffic_Alert_GLIDE_var() { delete _ptr; }
    Traffic_Alert_GLIDE_var& operator=(Traffic_Alert_GLIDE* _p);
    Traffic_Alert_GLIDE_var& operator=(const Traffic_Alert_GLIDE_var& _var);
    operator Traffic_Alert_GLIDE*() const { return _ptr; }

    Traffic_Alert_GLIDE* operator->() { return _ptr; }
    const Traffic_Alert_GLIDE* operator->() const { return _ptr; }

    operator Traffic_Alert_GLIDE&() { return *_ptr; }
    operator const Traffic_Alert_GLIDE&() const { return *_ptr; }

    const Traffic_Alert_GLIDE& in() const { return *_ptr; }
    Traffic_Alert_GLIDE& inout() { return *_ptr; }
    Traffic_Alert_GLIDE_ptr& out() {
      delete _ptr;
      _ptr = (Traffic_Alert_GLIDE_ptr) NULL;
      return _ptr;
    }

    Traffic_Alert_GLIDE_ptr _retn() {
      Traffic_Alert_GLIDE_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Traffic_Alert_GLIDE_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_GLIDE_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_GLIDE_var&);
  };
  class  Traffic_Alert_GLIDE_out {
    private:
      Traffic_Alert_GLIDE_ptr& _ptr;
      static Traffic_Alert_GLIDE* _nil() { return (Traffic_Alert_GLIDE*)NULL; }

      void operator=(const Traffic_Alert_GLIDE_out&);
      void operator=(const Traffic_Alert_GLIDE_var&);
    public:
      Traffic_Alert_GLIDE_out(const Traffic_Alert_GLIDE_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_GLIDE_out(Traffic_Alert_GLIDE_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_GLIDE_out(Traffic_Alert_GLIDE_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_GLIDE_out& operator=(Traffic_Alert_GLIDE* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_GLIDE_ptr&() { return _ptr; }
      Traffic_Alert_GLIDE_ptr& ptr() { return _ptr; }
      Traffic_Alert_GLIDE* operator->() { return _ptr; }
  };
  class  Traffic_Alert_GLIDE_Seq;
  typedef Traffic_Alert_GLIDE_Seq* Traffic_Alert_GLIDE_Seq_ptr;

  class  Traffic_Alert_GLIDE_Seq : private VISResource {
  private:
    Traffic_Alert_GLIDE *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Traffic_Alert_GLIDE *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Traffic_Alert_GLIDE* _data);

    Traffic_Alert_GLIDE_Seq(::CORBA::ULong _max = 0);
    Traffic_Alert_GLIDE_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                            Traffic_Alert_GLIDE *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Traffic_Alert_GLIDE_Seq(const Traffic_Alert_GLIDE_Seq&);
    virtual ~Traffic_Alert_GLIDE_Seq();

    Traffic_Alert_GLIDE_Seq& operator=(const Traffic_Alert_GLIDE_Seq&);
    Traffic_Alert_GLIDE_Seq& operator=(const Traffic_Alert_GLIDE_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Traffic_Alert_GLIDE *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Traffic_Alert_GLIDE *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Traffic_Alert_GLIDE* get_buffer() const;

    Traffic_Alert_GLIDE& operator[](::CORBA::ULong _index);
    const Traffic_Alert_GLIDE& operator[](::CORBA::ULong _index) const;

    static Traffic_Alert_GLIDE_Seq *_duplicate(Traffic_Alert_GLIDE_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Traffic_Alert_GLIDE_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_GLIDE_Seq&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_GLIDE_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_GLIDE_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_GLIDE_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_GLIDE_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_GLIDE_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_GLIDE_Seq& _val);
  class  Traffic_Alert_GLIDE_Seq_out;

  class  Traffic_Alert_GLIDE_Seq_var {
    friend class Traffic_Alert_GLIDE_Seq_out;
     private:
    Traffic_Alert_GLIDE_Seq *_ptr;
     public:
    Traffic_Alert_GLIDE_Seq_var() : _ptr((Traffic_Alert_GLIDE_Seq*)NULL) {}
    Traffic_Alert_GLIDE_Seq_var(Traffic_Alert_GLIDE_Seq *_p) : _ptr(_p) {}
    Traffic_Alert_GLIDE_Seq_var(const Traffic_Alert_GLIDE_Seq_var& _var) :_ptr(Traffic_Alert_GLIDE_Seq::_duplicate(_var._ptr)){}
    virtual ~Traffic_Alert_GLIDE_Seq_var() { Traffic_Alert_GLIDE_Seq::_release(_ptr); }
    Traffic_Alert_GLIDE_Seq_var& operator=(Traffic_Alert_GLIDE_Seq* _p) {
      Traffic_Alert_GLIDE_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Traffic_Alert_GLIDE_Seq_var& operator=(const Traffic_Alert_GLIDE_Seq_var& _var) {
      Traffic_Alert_GLIDE_Seq::_release(_ptr);
      _ptr = Traffic_Alert_GLIDE_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Traffic_Alert_GLIDE_Seq*() const { return _ptr; }

    Traffic_Alert_GLIDE_Seq* operator->() { return _ptr; }
    const Traffic_Alert_GLIDE_Seq* operator->() const { return _ptr; }

    operator Traffic_Alert_GLIDE_Seq&() { return *_ptr; }
    operator const Traffic_Alert_GLIDE_Seq&() const { return *_ptr; }

    const Traffic_Alert_GLIDE_Seq& in() const { return *_ptr; }
    Traffic_Alert_GLIDE_Seq& inout() { return *_ptr; }
    Traffic_Alert_GLIDE_Seq_ptr & out() {
      Traffic_Alert_GLIDE_Seq::_release(_ptr);
      _ptr = (Traffic_Alert_GLIDE_Seq *)NULL;
      return _ptr;
    }

    Traffic_Alert_GLIDE_Seq* _retn() {
      Traffic_Alert_GLIDE_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Traffic_Alert_GLIDE_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_GLIDE_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_GLIDE_Seq_var&);

    Traffic_Alert_GLIDE& operator[](::CORBA::ULong _index);
    const Traffic_Alert_GLIDE& operator[](::CORBA::ULong _index) const;

  };
  class  Traffic_Alert_GLIDE_Seq_out {
    private:
      Traffic_Alert_GLIDE_Seq_ptr& _ptr;
      static Traffic_Alert_GLIDE_Seq* _nil() { return (Traffic_Alert_GLIDE_Seq*)NULL; }

      void operator=(const Traffic_Alert_GLIDE_Seq_out&);
      void operator=(const Traffic_Alert_GLIDE_Seq_var&);
    public:
      Traffic_Alert_GLIDE_Seq_out(const Traffic_Alert_GLIDE_Seq_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_GLIDE_Seq_out(Traffic_Alert_GLIDE_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_GLIDE_Seq_out(Traffic_Alert_GLIDE_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_GLIDE_Seq_out& operator=(Traffic_Alert_GLIDE_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_GLIDE_Seq_ptr&() { return _ptr; }
      Traffic_Alert_GLIDE_Seq_ptr& ptr() { return _ptr; }
      Traffic_Alert_GLIDE_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::RegionUCDStruct
  struct  RegionUCDStruct {
    class  _VISanon_seq_0_itransport__UCDStruct;
    typedef _VISanon_seq_0_itransport__UCDStruct* _VISanon_seq_0_itransport__UCDStruct_ptr;

    class  _VISanon_seq_0_itransport__UCDStruct : private VISResource {
    private:
      UCDStruct *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static UCDStruct *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(UCDStruct* _data);

      _VISanon_seq_0_itransport__UCDStruct(::CORBA::ULong _max = 0);
      _VISanon_seq_0_itransport__UCDStruct(::CORBA::ULong max,
                                           ::CORBA::ULong length,
                                           UCDStruct *_data,
                                           ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_itransport__UCDStruct(const _VISanon_seq_0_itransport__UCDStruct&);
      virtual ~_VISanon_seq_0_itransport__UCDStruct();

      _VISanon_seq_0_itransport__UCDStruct& operator=(const _VISanon_seq_0_itransport__UCDStruct&);
      _VISanon_seq_0_itransport__UCDStruct& operator=(const _VISanon_seq_0_itransport__UCDStruct* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len, UCDStruct *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      UCDStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const UCDStruct* get_buffer() const;

      UCDStruct& operator[](::CORBA::ULong _index);
      const UCDStruct& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_itransport__UCDStruct *_duplicate(_VISanon_seq_0_itransport__UCDStruct* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_itransport__UCDStruct *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__UCDStruct&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__UCDStruct&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_itransport__UCDStruct* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_itransport__UCDStruct_ptr& _obj);

    };

    class  _VISanon_seq_0_itransport__UCDStruct_out;

    class  _VISanon_seq_0_itransport__UCDStruct_var {
      friend class _VISanon_seq_0_itransport__UCDStruct_out;
       private:
      _VISanon_seq_0_itransport__UCDStruct *_ptr;
       public:
      _VISanon_seq_0_itransport__UCDStruct_var() : _ptr((_VISanon_seq_0_itransport__UCDStruct*)NULL) {}
      _VISanon_seq_0_itransport__UCDStruct_var(_VISanon_seq_0_itransport__UCDStruct *_p) : _ptr(_p) {}
      _VISanon_seq_0_itransport__UCDStruct_var(const _VISanon_seq_0_itransport__UCDStruct_var& _var) :_ptr(_VISanon_seq_0_itransport__UCDStruct::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_itransport__UCDStruct_var() { _VISanon_seq_0_itransport__UCDStruct::_release(_ptr); }
      _VISanon_seq_0_itransport__UCDStruct_var& operator=(_VISanon_seq_0_itransport__UCDStruct* _p) {
        _VISanon_seq_0_itransport__UCDStruct::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_itransport__UCDStruct_var& operator=(const _VISanon_seq_0_itransport__UCDStruct_var& _var) {
        _VISanon_seq_0_itransport__UCDStruct::_release(_ptr);
        _ptr = _VISanon_seq_0_itransport__UCDStruct::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_itransport__UCDStruct*() const { return _ptr; }

      _VISanon_seq_0_itransport__UCDStruct* operator->() { return _ptr; }
      const _VISanon_seq_0_itransport__UCDStruct* operator->() const { return _ptr; }

      operator _VISanon_seq_0_itransport__UCDStruct&() { return *_ptr; }
      operator const _VISanon_seq_0_itransport__UCDStruct&() const { return *_ptr; }

      const _VISanon_seq_0_itransport__UCDStruct& in() const { return *_ptr; }
      _VISanon_seq_0_itransport__UCDStruct& inout() { return *_ptr; }
      _VISanon_seq_0_itransport__UCDStruct_ptr & out() {
        _VISanon_seq_0_itransport__UCDStruct::_release(_ptr);
        _ptr = (_VISanon_seq_0_itransport__UCDStruct *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_itransport__UCDStruct* _retn() {
        _VISanon_seq_0_itransport__UCDStruct* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_itransport__UCDStruct *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_itransport__UCDStruct_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_itransport__UCDStruct_var&);

      UCDStruct& operator[](::CORBA::ULong _index);
      const UCDStruct& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_itransport__UCDStruct_out {
      private:
        _VISanon_seq_0_itransport__UCDStruct_ptr& _ptr;
        static _VISanon_seq_0_itransport__UCDStruct* _nil() { return (_VISanon_seq_0_itransport__UCDStruct*)NULL; }

        void operator=(const _VISanon_seq_0_itransport__UCDStruct_out&);
        void operator=(const _VISanon_seq_0_itransport__UCDStruct_var&);
      public:
        _VISanon_seq_0_itransport__UCDStruct_out(const _VISanon_seq_0_itransport__UCDStruct_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_itransport__UCDStruct_out(_VISanon_seq_0_itransport__UCDStruct_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_itransport__UCDStruct_out(_VISanon_seq_0_itransport__UCDStruct_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_itransport__UCDStruct_out& operator=(_VISanon_seq_0_itransport__UCDStruct* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_itransport__UCDStruct_ptr&() { return _ptr; }
        _VISanon_seq_0_itransport__UCDStruct_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_itransport__UCDStruct* operator->() { return _ptr; }
    };

    ::CORBA::String_var regionName;
    typedef _VISanon_seq_0_itransport__UCDStruct _ucdData_seq;
    _ucdData_seq ucdData;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const RegionUCDStruct&);
    friend VISistream& _marshal_out(VISistream&, RegionUCDStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const RegionUCDStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, RegionUCDStruct*& _obj);

  };
  typedef RegionUCDStruct * RegionUCDStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_RegionUCDStruct;
  extern  ::CORBA::TypeCode_ptr _tc_RegionUCDStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const RegionUCDStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, RegionUCDStruct& _val);

  class  RegionUCDStruct_out;

  class  RegionUCDStruct_var {
    friend class RegionUCDStruct_out;
  private:
    RegionUCDStruct_ptr _ptr;
  public:
    RegionUCDStruct_var() : _ptr((RegionUCDStruct*)NULL) {}
    RegionUCDStruct_var(RegionUCDStruct *_p) : _ptr(_p) {}

    RegionUCDStruct_var(const RegionUCDStruct_var& _var) {
      _ptr = _var._ptr ? (new RegionUCDStruct(*_var._ptr)) : (RegionUCDStruct*)NULL;
    }

    virtual ~RegionUCDStruct_var() { delete _ptr; }
    RegionUCDStruct_var& operator=(RegionUCDStruct* _p);
    RegionUCDStruct_var& operator=(const RegionUCDStruct_var& _var);
    operator RegionUCDStruct*() const { return _ptr; }

    RegionUCDStruct* operator->() { return _ptr; }
    const RegionUCDStruct* operator->() const { return _ptr; }

    operator RegionUCDStruct&() { return *_ptr; }
    operator const RegionUCDStruct&() const { return *_ptr; }

    const RegionUCDStruct& in() const { return *_ptr; }
    RegionUCDStruct& inout() { return *_ptr; }
    RegionUCDStruct_ptr& out() {
      delete _ptr;
      _ptr = (RegionUCDStruct_ptr) NULL;
      return _ptr;
    }

    RegionUCDStruct_ptr _retn() {
      RegionUCDStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (RegionUCDStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const RegionUCDStruct_var&);
    friend VISistream& _marshal_out(VISistream&, RegionUCDStruct_var&);
  };
  class  RegionUCDStruct_out {
    private:
      RegionUCDStruct_ptr& _ptr;
      static RegionUCDStruct* _nil() { return (RegionUCDStruct*)NULL; }

      void operator=(const RegionUCDStruct_out&);
      void operator=(const RegionUCDStruct_var&);
    public:
      RegionUCDStruct_out(const RegionUCDStruct_out& _o) : _ptr(_o._ptr) {}
      RegionUCDStruct_out(RegionUCDStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      RegionUCDStruct_out(RegionUCDStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      RegionUCDStruct_out& operator=(RegionUCDStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator RegionUCDStruct_ptr&() { return _ptr; }
      RegionUCDStruct_ptr& ptr() { return _ptr; }
      RegionUCDStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteInventStruct
  struct  SiteInventStruct {

    ::CORBA::Long siteId;
    ::CORBA::String_var mapRef;
    ::CORBA::String_var lineId;
    ::CORBA::String_var controllerType;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteInventStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteInventStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteInventStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteInventStruct*& _obj);

  };
  typedef SiteInventStruct * SiteInventStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteInventStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteInventStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteInventStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteInventStruct& _val);

  class  SiteInventStruct_out;

  class  SiteInventStruct_var {
    friend class SiteInventStruct_out;
  private:
    SiteInventStruct_ptr _ptr;
  public:
    SiteInventStruct_var() : _ptr((SiteInventStruct*)NULL) {}
    SiteInventStruct_var(SiteInventStruct *_p) : _ptr(_p) {}

    SiteInventStruct_var(const SiteInventStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteInventStruct(*_var._ptr)) : (SiteInventStruct*)NULL;
    }

    virtual ~SiteInventStruct_var() { delete _ptr; }
    SiteInventStruct_var& operator=(SiteInventStruct* _p);
    SiteInventStruct_var& operator=(const SiteInventStruct_var& _var);
    operator SiteInventStruct*() const { return _ptr; }

    SiteInventStruct* operator->() { return _ptr; }
    const SiteInventStruct* operator->() const { return _ptr; }

    operator SiteInventStruct&() { return *_ptr; }
    operator const SiteInventStruct&() const { return *_ptr; }

    const SiteInventStruct& in() const { return *_ptr; }
    SiteInventStruct& inout() { return *_ptr; }
    SiteInventStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteInventStruct_ptr) NULL;
      return _ptr;
    }

    SiteInventStruct_ptr _retn() {
      SiteInventStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteInventStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteInventStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteInventStruct_var&);
  };
  class  SiteInventStruct_out {
    private:
      SiteInventStruct_ptr& _ptr;
      static SiteInventStruct* _nil() { return (SiteInventStruct*)NULL; }

      void operator=(const SiteInventStruct_out&);
      void operator=(const SiteInventStruct_var&);
    public:
      SiteInventStruct_out(const SiteInventStruct_out& _o) : _ptr(_o._ptr) {}
      SiteInventStruct_out(SiteInventStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteInventStruct_out(SiteInventStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteInventStruct_out& operator=(SiteInventStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteInventStruct_ptr&() { return _ptr; }
      SiteInventStruct_ptr& ptr() { return _ptr; }
      SiteInventStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutLocationStruct
  struct  SiteLayoutLocationStruct {

    ::CORBA::String_var suburb;
    ::CORBA::String_var division;
    ::CORBA::String_var mapRef;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutLocationStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutLocationStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutLocationStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutLocationStruct*& _obj);

  };
  typedef SiteLayoutLocationStruct * SiteLayoutLocationStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutLocationStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutLocationStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutLocationStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutLocationStruct& _val);

  class  SiteLayoutLocationStruct_out;

  class  SiteLayoutLocationStruct_var {
    friend class SiteLayoutLocationStruct_out;
  private:
    SiteLayoutLocationStruct_ptr _ptr;
  public:
    SiteLayoutLocationStruct_var() : _ptr((SiteLayoutLocationStruct*)NULL) {}
    SiteLayoutLocationStruct_var(SiteLayoutLocationStruct *_p) : _ptr(_p) {}

    SiteLayoutLocationStruct_var(const SiteLayoutLocationStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutLocationStruct(*_var._ptr)) : (SiteLayoutLocationStruct*)NULL;
    }

    virtual ~SiteLayoutLocationStruct_var() { delete _ptr; }
    SiteLayoutLocationStruct_var& operator=(SiteLayoutLocationStruct* _p);
    SiteLayoutLocationStruct_var& operator=(const SiteLayoutLocationStruct_var& _var);
    operator SiteLayoutLocationStruct*() const { return _ptr; }

    SiteLayoutLocationStruct* operator->() { return _ptr; }
    const SiteLayoutLocationStruct* operator->() const { return _ptr; }

    operator SiteLayoutLocationStruct&() { return *_ptr; }
    operator const SiteLayoutLocationStruct&() const { return *_ptr; }

    const SiteLayoutLocationStruct& in() const { return *_ptr; }
    SiteLayoutLocationStruct& inout() { return *_ptr; }
    SiteLayoutLocationStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteLayoutLocationStruct_ptr) NULL;
      return _ptr;
    }

    SiteLayoutLocationStruct_ptr _retn() {
      SiteLayoutLocationStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteLayoutLocationStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutLocationStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutLocationStruct_var&);
  };
  class  SiteLayoutLocationStruct_out {
    private:
      SiteLayoutLocationStruct_ptr& _ptr;
      static SiteLayoutLocationStruct* _nil() { return (SiteLayoutLocationStruct*)NULL; }

      void operator=(const SiteLayoutLocationStruct_out&);
      void operator=(const SiteLayoutLocationStruct_var&);
    public:
      SiteLayoutLocationStruct_out(const SiteLayoutLocationStruct_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutLocationStruct_out(SiteLayoutLocationStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutLocationStruct_out(SiteLayoutLocationStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutLocationStruct_out& operator=(SiteLayoutLocationStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutLocationStruct_ptr&() { return _ptr; }
      SiteLayoutLocationStruct_ptr& ptr() { return _ptr; }
      SiteLayoutLocationStruct* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutCoordinatesStruct
  struct  SiteLayoutCoordinatesStruct {

    ::CORBA::UShort scale;
    ::CORBA::UShort centreX;
    ::CORBA::UShort centreY;
    ::CORBA::UShort sg1X;
    ::CORBA::UShort sg1Y;
    ::CORBA::UShort sg2X;
    ::CORBA::UShort sg2Y;
    ::CORBA::ULong coordX;
    ::CORBA::ULong coordY;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutCoordinatesStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutCoordinatesStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutCoordinatesStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutCoordinatesStruct*& _obj);

  };
  typedef SiteLayoutCoordinatesStruct * SiteLayoutCoordinatesStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutCoordinatesStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutCoordinatesStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutCoordinatesStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutCoordinatesStruct& _val);

  class  SiteLayoutCoordinatesStruct_var {
  private:
    SiteLayoutCoordinatesStruct_ptr _ptr;
  public:
    SiteLayoutCoordinatesStruct_var() : _ptr((SiteLayoutCoordinatesStruct*)NULL) {}
    SiteLayoutCoordinatesStruct_var(SiteLayoutCoordinatesStruct *_p) : _ptr(_p) {}

    SiteLayoutCoordinatesStruct_var(const SiteLayoutCoordinatesStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutCoordinatesStruct(*_var._ptr)) : (SiteLayoutCoordinatesStruct*)NULL;
    }

    virtual ~SiteLayoutCoordinatesStruct_var() { delete _ptr; }
    SiteLayoutCoordinatesStruct_var& operator=(SiteLayoutCoordinatesStruct* _p);
    SiteLayoutCoordinatesStruct_var& operator=(const SiteLayoutCoordinatesStruct_var& _var);
    operator SiteLayoutCoordinatesStruct*() const { return _ptr; }

    SiteLayoutCoordinatesStruct* operator->() { return _ptr; }
    const SiteLayoutCoordinatesStruct* operator->() const { return _ptr; }

    operator SiteLayoutCoordinatesStruct&() { return *_ptr; }
    operator const SiteLayoutCoordinatesStruct&() const { return *_ptr; }

    const SiteLayoutCoordinatesStruct& in() const { return *_ptr; }
    SiteLayoutCoordinatesStruct& inout() { return *_ptr; }
    SiteLayoutCoordinatesStruct& out() { return *_ptr; }
    SiteLayoutCoordinatesStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutCoordinatesStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutCoordinatesStruct_var&);
  };
  typedef SiteLayoutCoordinatesStruct& SiteLayoutCoordinatesStruct_out;
  // idl struct: itransport::SiteLayoutArmStruct
  struct  SiteLayoutArmStruct {

    ::CORBA::UShort armNo;
    ::CORBA::UShort streetIdx;
    ::CORBA::UShort angle;
    ::CORBA::UShort offset;
    ::CORBA::UShort laneConfig;
    ::CORBA::UShort pedType;
    ::CORBA::Char medianType;
    ::CORBA::Char _cxx_break;
    ::CORBA::UShort side1;
    ::CORBA::UShort side2;
    ::CORBA::UShort entry;
    ::CORBA::UShort exit;
    ::CORBA::UShort exitArm;
    ::CORBA::UShort slipPed;
    ::CORBA::UShort pedPos;
    ::CORBA::UShort laneArrows;
    ::CORBA::UShort nextSite;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutArmStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutArmStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutArmStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutArmStruct*& _obj);

  };
  typedef SiteLayoutArmStruct * SiteLayoutArmStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutArmStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutArmStruct& _val);

  class  SiteLayoutArmStruct_var {
  private:
    SiteLayoutArmStruct_ptr _ptr;
  public:
    SiteLayoutArmStruct_var() : _ptr((SiteLayoutArmStruct*)NULL) {}
    SiteLayoutArmStruct_var(SiteLayoutArmStruct *_p) : _ptr(_p) {}

    SiteLayoutArmStruct_var(const SiteLayoutArmStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutArmStruct(*_var._ptr)) : (SiteLayoutArmStruct*)NULL;
    }

    virtual ~SiteLayoutArmStruct_var() { delete _ptr; }
    SiteLayoutArmStruct_var& operator=(SiteLayoutArmStruct* _p);
    SiteLayoutArmStruct_var& operator=(const SiteLayoutArmStruct_var& _var);
    operator SiteLayoutArmStruct*() const { return _ptr; }

    SiteLayoutArmStruct* operator->() { return _ptr; }
    const SiteLayoutArmStruct* operator->() const { return _ptr; }

    operator SiteLayoutArmStruct&() { return *_ptr; }
    operator const SiteLayoutArmStruct&() const { return *_ptr; }

    const SiteLayoutArmStruct& in() const { return *_ptr; }
    SiteLayoutArmStruct& inout() { return *_ptr; }
    SiteLayoutArmStruct& out() { return *_ptr; }
    SiteLayoutArmStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutArmStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutArmStruct_var&);
  };
  typedef SiteLayoutArmStruct& SiteLayoutArmStruct_out;
  class  SiteLayoutArmStructSeq;
  typedef SiteLayoutArmStructSeq* SiteLayoutArmStructSeq_ptr;

  class  SiteLayoutArmStructSeq : private VISResource {
  private:
    SiteLayoutArmStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteLayoutArmStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteLayoutArmStruct* _data);

    SiteLayoutArmStructSeq(::CORBA::ULong _max = 0);
    SiteLayoutArmStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                           SiteLayoutArmStruct *_data,
                           ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteLayoutArmStructSeq(const SiteLayoutArmStructSeq&);
    virtual ~SiteLayoutArmStructSeq();

    SiteLayoutArmStructSeq& operator=(const SiteLayoutArmStructSeq&);
    SiteLayoutArmStructSeq& operator=(const SiteLayoutArmStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteLayoutArmStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteLayoutArmStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteLayoutArmStruct* get_buffer() const;

    SiteLayoutArmStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutArmStruct& operator[](::CORBA::ULong _index) const;

    static SiteLayoutArmStructSeq *_duplicate(SiteLayoutArmStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteLayoutArmStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteLayoutArmStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutArmStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutArmStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutArmStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutArmStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutArmStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutArmStructSeq& _val);
  class  SiteLayoutArmStructSeq_out;

  class  SiteLayoutArmStructSeq_var {
    friend class SiteLayoutArmStructSeq_out;
     private:
    SiteLayoutArmStructSeq *_ptr;
     public:
    SiteLayoutArmStructSeq_var() : _ptr((SiteLayoutArmStructSeq*)NULL) {}
    SiteLayoutArmStructSeq_var(SiteLayoutArmStructSeq *_p) : _ptr(_p) {}
    SiteLayoutArmStructSeq_var(const SiteLayoutArmStructSeq_var& _var) :_ptr(SiteLayoutArmStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteLayoutArmStructSeq_var() { SiteLayoutArmStructSeq::_release(_ptr); }
    SiteLayoutArmStructSeq_var& operator=(SiteLayoutArmStructSeq* _p) {
      SiteLayoutArmStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteLayoutArmStructSeq_var& operator=(const SiteLayoutArmStructSeq_var& _var) {
      SiteLayoutArmStructSeq::_release(_ptr);
      _ptr = SiteLayoutArmStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteLayoutArmStructSeq*() const { return _ptr; }

    SiteLayoutArmStructSeq* operator->() { return _ptr; }
    const SiteLayoutArmStructSeq* operator->() const { return _ptr; }

    operator SiteLayoutArmStructSeq&() { return *_ptr; }
    operator const SiteLayoutArmStructSeq&() const { return *_ptr; }

    const SiteLayoutArmStructSeq& in() const { return *_ptr; }
    SiteLayoutArmStructSeq& inout() { return *_ptr; }
    SiteLayoutArmStructSeq_ptr & out() {
      SiteLayoutArmStructSeq::_release(_ptr);
      _ptr = (SiteLayoutArmStructSeq *)NULL;
      return _ptr;
    }

    SiteLayoutArmStructSeq* _retn() {
      SiteLayoutArmStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteLayoutArmStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutArmStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutArmStructSeq_var&);

    SiteLayoutArmStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutArmStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteLayoutArmStructSeq_out {
    private:
      SiteLayoutArmStructSeq_ptr& _ptr;
      static SiteLayoutArmStructSeq* _nil() { return (SiteLayoutArmStructSeq*)NULL; }

      void operator=(const SiteLayoutArmStructSeq_out&);
      void operator=(const SiteLayoutArmStructSeq_var&);
    public:
      SiteLayoutArmStructSeq_out(const SiteLayoutArmStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutArmStructSeq_out(SiteLayoutArmStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutArmStructSeq_out(SiteLayoutArmStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutArmStructSeq_out& operator=(SiteLayoutArmStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutArmStructSeq_ptr&() { return _ptr; }
      SiteLayoutArmStructSeq_ptr& ptr() { return _ptr; }
      SiteLayoutArmStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutSigGrpStruct
  struct  SiteLayoutSigGrpStruct {

    ::CORBA::String_var sigGrpNo;
    ::CORBA::UShort grpDirnType;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutSigGrpStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutSigGrpStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutSigGrpStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutSigGrpStruct*& _obj);

  };
  typedef SiteLayoutSigGrpStruct * SiteLayoutSigGrpStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutSigGrpStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutSigGrpStruct& _val);

  class  SiteLayoutSigGrpStruct_out;

  class  SiteLayoutSigGrpStruct_var {
    friend class SiteLayoutSigGrpStruct_out;
  private:
    SiteLayoutSigGrpStruct_ptr _ptr;
  public:
    SiteLayoutSigGrpStruct_var() : _ptr((SiteLayoutSigGrpStruct*)NULL) {}
    SiteLayoutSigGrpStruct_var(SiteLayoutSigGrpStruct *_p) : _ptr(_p) {}

    SiteLayoutSigGrpStruct_var(const SiteLayoutSigGrpStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutSigGrpStruct(*_var._ptr)) : (SiteLayoutSigGrpStruct*)NULL;
    }

    virtual ~SiteLayoutSigGrpStruct_var() { delete _ptr; }
    SiteLayoutSigGrpStruct_var& operator=(SiteLayoutSigGrpStruct* _p);
    SiteLayoutSigGrpStruct_var& operator=(const SiteLayoutSigGrpStruct_var& _var);
    operator SiteLayoutSigGrpStruct*() const { return _ptr; }

    SiteLayoutSigGrpStruct* operator->() { return _ptr; }
    const SiteLayoutSigGrpStruct* operator->() const { return _ptr; }

    operator SiteLayoutSigGrpStruct&() { return *_ptr; }
    operator const SiteLayoutSigGrpStruct&() const { return *_ptr; }

    const SiteLayoutSigGrpStruct& in() const { return *_ptr; }
    SiteLayoutSigGrpStruct& inout() { return *_ptr; }
    SiteLayoutSigGrpStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteLayoutSigGrpStruct_ptr) NULL;
      return _ptr;
    }

    SiteLayoutSigGrpStruct_ptr _retn() {
      SiteLayoutSigGrpStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteLayoutSigGrpStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutSigGrpStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutSigGrpStruct_var&);
  };
  class  SiteLayoutSigGrpStruct_out {
    private:
      SiteLayoutSigGrpStruct_ptr& _ptr;
      static SiteLayoutSigGrpStruct* _nil() { return (SiteLayoutSigGrpStruct*)NULL; }

      void operator=(const SiteLayoutSigGrpStruct_out&);
      void operator=(const SiteLayoutSigGrpStruct_var&);
    public:
      SiteLayoutSigGrpStruct_out(const SiteLayoutSigGrpStruct_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutSigGrpStruct_out(SiteLayoutSigGrpStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutSigGrpStruct_out(SiteLayoutSigGrpStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutSigGrpStruct_out& operator=(SiteLayoutSigGrpStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutSigGrpStruct_ptr&() { return _ptr; }
      SiteLayoutSigGrpStruct_ptr& ptr() { return _ptr; }
      SiteLayoutSigGrpStruct* operator->() { return _ptr; }
  };
  class  SiteLayoutSigGrpStructSeq;
  typedef SiteLayoutSigGrpStructSeq* SiteLayoutSigGrpStructSeq_ptr;

  class  SiteLayoutSigGrpStructSeq : private VISResource {
  private:
    SiteLayoutSigGrpStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteLayoutSigGrpStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteLayoutSigGrpStruct* _data);

    SiteLayoutSigGrpStructSeq(::CORBA::ULong _max = 0);
    SiteLayoutSigGrpStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                              SiteLayoutSigGrpStruct *_data,
                              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteLayoutSigGrpStructSeq(const SiteLayoutSigGrpStructSeq&);
    virtual ~SiteLayoutSigGrpStructSeq();

    SiteLayoutSigGrpStructSeq& operator=(const SiteLayoutSigGrpStructSeq&);
    SiteLayoutSigGrpStructSeq& operator=(const SiteLayoutSigGrpStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteLayoutSigGrpStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteLayoutSigGrpStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteLayoutSigGrpStruct* get_buffer() const;

    SiteLayoutSigGrpStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutSigGrpStruct& operator[](::CORBA::ULong _index) const;

    static SiteLayoutSigGrpStructSeq *_duplicate(SiteLayoutSigGrpStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteLayoutSigGrpStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteLayoutSigGrpStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutSigGrpStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutSigGrpStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutSigGrpStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutSigGrpStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutSigGrpStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutSigGrpStructSeq& _val);
  class  SiteLayoutSigGrpStructSeq_out;

  class  SiteLayoutSigGrpStructSeq_var {
    friend class SiteLayoutSigGrpStructSeq_out;
     private:
    SiteLayoutSigGrpStructSeq *_ptr;
     public:
    SiteLayoutSigGrpStructSeq_var() : _ptr((SiteLayoutSigGrpStructSeq*)NULL) {}
    SiteLayoutSigGrpStructSeq_var(SiteLayoutSigGrpStructSeq *_p) : _ptr(_p) {}
    SiteLayoutSigGrpStructSeq_var(const SiteLayoutSigGrpStructSeq_var& _var) :_ptr(SiteLayoutSigGrpStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteLayoutSigGrpStructSeq_var() { SiteLayoutSigGrpStructSeq::_release(_ptr); }
    SiteLayoutSigGrpStructSeq_var& operator=(SiteLayoutSigGrpStructSeq* _p) {
      SiteLayoutSigGrpStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteLayoutSigGrpStructSeq_var& operator=(const SiteLayoutSigGrpStructSeq_var& _var) {
      SiteLayoutSigGrpStructSeq::_release(_ptr);
      _ptr = SiteLayoutSigGrpStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteLayoutSigGrpStructSeq*() const { return _ptr; }

    SiteLayoutSigGrpStructSeq* operator->() { return _ptr; }
    const SiteLayoutSigGrpStructSeq* operator->() const { return _ptr; }

    operator SiteLayoutSigGrpStructSeq&() { return *_ptr; }
    operator const SiteLayoutSigGrpStructSeq&() const { return *_ptr; }

    const SiteLayoutSigGrpStructSeq& in() const { return *_ptr; }
    SiteLayoutSigGrpStructSeq& inout() { return *_ptr; }
    SiteLayoutSigGrpStructSeq_ptr & out() {
      SiteLayoutSigGrpStructSeq::_release(_ptr);
      _ptr = (SiteLayoutSigGrpStructSeq *)NULL;
      return _ptr;
    }

    SiteLayoutSigGrpStructSeq* _retn() {
      SiteLayoutSigGrpStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteLayoutSigGrpStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutSigGrpStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutSigGrpStructSeq_var&);

    SiteLayoutSigGrpStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutSigGrpStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteLayoutSigGrpStructSeq_out {
    private:
      SiteLayoutSigGrpStructSeq_ptr& _ptr;
      static SiteLayoutSigGrpStructSeq* _nil() { return (SiteLayoutSigGrpStructSeq*)NULL; }

      void operator=(const SiteLayoutSigGrpStructSeq_out&);
      void operator=(const SiteLayoutSigGrpStructSeq_var&);
    public:
      SiteLayoutSigGrpStructSeq_out(const SiteLayoutSigGrpStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutSigGrpStructSeq_out(SiteLayoutSigGrpStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutSigGrpStructSeq_out(SiteLayoutSigGrpStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutSigGrpStructSeq_out& operator=(SiteLayoutSigGrpStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutSigGrpStructSeq_ptr&() { return _ptr; }
      SiteLayoutSigGrpStructSeq_ptr& ptr() { return _ptr; }
      SiteLayoutSigGrpStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutPhaseStruct
  struct  SiteLayoutPhaseStruct {
    class  _VISanon_seq_0_ushort;
    typedef _VISanon_seq_0_ushort* _VISanon_seq_0_ushort_ptr;

    class  _VISanon_seq_0_ushort : private VISResource {
    private:
      ::CORBA::UShort *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static ::CORBA::UShort *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(::CORBA::UShort* _data);

      _VISanon_seq_0_ushort(::CORBA::ULong _max = 0);
      _VISanon_seq_0_ushort(::CORBA::ULong max, ::CORBA::ULong length,
                            ::CORBA::UShort *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
      _VISanon_seq_0_ushort(const _VISanon_seq_0_ushort&);
      virtual ~_VISanon_seq_0_ushort();

      _VISanon_seq_0_ushort& operator=(const _VISanon_seq_0_ushort&);
      _VISanon_seq_0_ushort& operator=(const _VISanon_seq_0_ushort* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   ::CORBA::UShort *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      ::CORBA::UShort *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const ::CORBA::UShort* get_buffer() const;

      ::CORBA::UShort& operator[](::CORBA::ULong _index);
      const ::CORBA::UShort& operator[](::CORBA::ULong _index) const;

      static _VISanon_seq_0_ushort *_duplicate(_VISanon_seq_0_ushort* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(_VISanon_seq_0_ushort *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_ushort&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_ushort&);

      friend VISostream& _marshal_in(VISostream& _strm, const _VISanon_seq_0_ushort* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, _VISanon_seq_0_ushort_ptr& _obj);

    };

    class  _VISanon_seq_0_ushort_out;

    class  _VISanon_seq_0_ushort_var {
      friend class _VISanon_seq_0_ushort_out;
       private:
      _VISanon_seq_0_ushort *_ptr;
       public:
      _VISanon_seq_0_ushort_var() : _ptr((_VISanon_seq_0_ushort*)NULL) {}
      _VISanon_seq_0_ushort_var(_VISanon_seq_0_ushort *_p) : _ptr(_p) {}
      _VISanon_seq_0_ushort_var(const _VISanon_seq_0_ushort_var& _var) :_ptr(_VISanon_seq_0_ushort::_duplicate(_var._ptr)){}
      virtual ~_VISanon_seq_0_ushort_var() { _VISanon_seq_0_ushort::_release(_ptr); }
      _VISanon_seq_0_ushort_var& operator=(_VISanon_seq_0_ushort* _p) {
        _VISanon_seq_0_ushort::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      _VISanon_seq_0_ushort_var& operator=(const _VISanon_seq_0_ushort_var& _var) {
        _VISanon_seq_0_ushort::_release(_ptr);
        _ptr = _VISanon_seq_0_ushort::_duplicate(_var._ptr);
        return *this;
      }
      operator _VISanon_seq_0_ushort*() const { return _ptr; }

      _VISanon_seq_0_ushort* operator->() { return _ptr; }
      const _VISanon_seq_0_ushort* operator->() const { return _ptr; }

      operator _VISanon_seq_0_ushort&() { return *_ptr; }
      operator const _VISanon_seq_0_ushort&() const { return *_ptr; }

      const _VISanon_seq_0_ushort& in() const { return *_ptr; }
      _VISanon_seq_0_ushort& inout() { return *_ptr; }
      _VISanon_seq_0_ushort_ptr & out() {
        _VISanon_seq_0_ushort::_release(_ptr);
        _ptr = (_VISanon_seq_0_ushort *)NULL;
        return _ptr;
      }

      _VISanon_seq_0_ushort* _retn() {
        _VISanon_seq_0_ushort* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (_VISanon_seq_0_ushort *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const _VISanon_seq_0_ushort_var&);
      friend VISistream& _marshal_out(VISistream&, _VISanon_seq_0_ushort_var&);

      ::CORBA::UShort& operator[](::CORBA::ULong _index);
      const ::CORBA::UShort& operator[](::CORBA::ULong _index) const;

    };
    class  _VISanon_seq_0_ushort_out {
      private:
        _VISanon_seq_0_ushort_ptr& _ptr;
        static _VISanon_seq_0_ushort* _nil() { return (_VISanon_seq_0_ushort*)NULL; }

        void operator=(const _VISanon_seq_0_ushort_out&);
        void operator=(const _VISanon_seq_0_ushort_var&);
      public:
        _VISanon_seq_0_ushort_out(const _VISanon_seq_0_ushort_out& _o) : _ptr(_o._ptr) {}
        _VISanon_seq_0_ushort_out(_VISanon_seq_0_ushort_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        _VISanon_seq_0_ushort_out(_VISanon_seq_0_ushort_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        _VISanon_seq_0_ushort_out& operator=(_VISanon_seq_0_ushort* _p) {
          _ptr = _p;
          return *this;
        }
        operator _VISanon_seq_0_ushort_ptr&() { return _ptr; }
        _VISanon_seq_0_ushort_ptr& ptr() { return _ptr; }
        _VISanon_seq_0_ushort* operator->() { return _ptr; }
    };

    ::CORBA::String_var phaseName;
    typedef _VISanon_seq_0_ushort _sigGrpNos_seq;
    _sigGrpNos_seq sigGrpNos;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutPhaseStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutPhaseStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutPhaseStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutPhaseStruct*& _obj);

  };
  typedef SiteLayoutPhaseStruct * SiteLayoutPhaseStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutPhaseStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutPhaseStruct& _val);

  class  SiteLayoutPhaseStruct_out;

  class  SiteLayoutPhaseStruct_var {
    friend class SiteLayoutPhaseStruct_out;
  private:
    SiteLayoutPhaseStruct_ptr _ptr;
  public:
    SiteLayoutPhaseStruct_var() : _ptr((SiteLayoutPhaseStruct*)NULL) {}
    SiteLayoutPhaseStruct_var(SiteLayoutPhaseStruct *_p) : _ptr(_p) {}

    SiteLayoutPhaseStruct_var(const SiteLayoutPhaseStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutPhaseStruct(*_var._ptr)) : (SiteLayoutPhaseStruct*)NULL;
    }

    virtual ~SiteLayoutPhaseStruct_var() { delete _ptr; }
    SiteLayoutPhaseStruct_var& operator=(SiteLayoutPhaseStruct* _p);
    SiteLayoutPhaseStruct_var& operator=(const SiteLayoutPhaseStruct_var& _var);
    operator SiteLayoutPhaseStruct*() const { return _ptr; }

    SiteLayoutPhaseStruct* operator->() { return _ptr; }
    const SiteLayoutPhaseStruct* operator->() const { return _ptr; }

    operator SiteLayoutPhaseStruct&() { return *_ptr; }
    operator const SiteLayoutPhaseStruct&() const { return *_ptr; }

    const SiteLayoutPhaseStruct& in() const { return *_ptr; }
    SiteLayoutPhaseStruct& inout() { return *_ptr; }
    SiteLayoutPhaseStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteLayoutPhaseStruct_ptr) NULL;
      return _ptr;
    }

    SiteLayoutPhaseStruct_ptr _retn() {
      SiteLayoutPhaseStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteLayoutPhaseStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutPhaseStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutPhaseStruct_var&);
  };
  class  SiteLayoutPhaseStruct_out {
    private:
      SiteLayoutPhaseStruct_ptr& _ptr;
      static SiteLayoutPhaseStruct* _nil() { return (SiteLayoutPhaseStruct*)NULL; }

      void operator=(const SiteLayoutPhaseStruct_out&);
      void operator=(const SiteLayoutPhaseStruct_var&);
    public:
      SiteLayoutPhaseStruct_out(const SiteLayoutPhaseStruct_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutPhaseStruct_out(SiteLayoutPhaseStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutPhaseStruct_out(SiteLayoutPhaseStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutPhaseStruct_out& operator=(SiteLayoutPhaseStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutPhaseStruct_ptr&() { return _ptr; }
      SiteLayoutPhaseStruct_ptr& ptr() { return _ptr; }
      SiteLayoutPhaseStruct* operator->() { return _ptr; }
  };
  class  SiteLayoutPhaseStructSeq;
  typedef SiteLayoutPhaseStructSeq* SiteLayoutPhaseStructSeq_ptr;

  class  SiteLayoutPhaseStructSeq : private VISResource {
  private:
    SiteLayoutPhaseStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteLayoutPhaseStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteLayoutPhaseStruct* _data);

    SiteLayoutPhaseStructSeq(::CORBA::ULong _max = 0);
    SiteLayoutPhaseStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                             SiteLayoutPhaseStruct *_data,
                             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteLayoutPhaseStructSeq(const SiteLayoutPhaseStructSeq&);
    virtual ~SiteLayoutPhaseStructSeq();

    SiteLayoutPhaseStructSeq& operator=(const SiteLayoutPhaseStructSeq&);
    SiteLayoutPhaseStructSeq& operator=(const SiteLayoutPhaseStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteLayoutPhaseStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteLayoutPhaseStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteLayoutPhaseStruct* get_buffer() const;

    SiteLayoutPhaseStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutPhaseStruct& operator[](::CORBA::ULong _index) const;

    static SiteLayoutPhaseStructSeq *_duplicate(SiteLayoutPhaseStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteLayoutPhaseStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteLayoutPhaseStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutPhaseStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutPhaseStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutPhaseStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutPhaseStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutPhaseStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutPhaseStructSeq& _val);
  class  SiteLayoutPhaseStructSeq_out;

  class  SiteLayoutPhaseStructSeq_var {
    friend class SiteLayoutPhaseStructSeq_out;
     private:
    SiteLayoutPhaseStructSeq *_ptr;
     public:
    SiteLayoutPhaseStructSeq_var() : _ptr((SiteLayoutPhaseStructSeq*)NULL) {}
    SiteLayoutPhaseStructSeq_var(SiteLayoutPhaseStructSeq *_p) : _ptr(_p) {}
    SiteLayoutPhaseStructSeq_var(const SiteLayoutPhaseStructSeq_var& _var) :_ptr(SiteLayoutPhaseStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteLayoutPhaseStructSeq_var() { SiteLayoutPhaseStructSeq::_release(_ptr); }
    SiteLayoutPhaseStructSeq_var& operator=(SiteLayoutPhaseStructSeq* _p) {
      SiteLayoutPhaseStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteLayoutPhaseStructSeq_var& operator=(const SiteLayoutPhaseStructSeq_var& _var) {
      SiteLayoutPhaseStructSeq::_release(_ptr);
      _ptr = SiteLayoutPhaseStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteLayoutPhaseStructSeq*() const { return _ptr; }

    SiteLayoutPhaseStructSeq* operator->() { return _ptr; }
    const SiteLayoutPhaseStructSeq* operator->() const { return _ptr; }

    operator SiteLayoutPhaseStructSeq&() { return *_ptr; }
    operator const SiteLayoutPhaseStructSeq&() const { return *_ptr; }

    const SiteLayoutPhaseStructSeq& in() const { return *_ptr; }
    SiteLayoutPhaseStructSeq& inout() { return *_ptr; }
    SiteLayoutPhaseStructSeq_ptr & out() {
      SiteLayoutPhaseStructSeq::_release(_ptr);
      _ptr = (SiteLayoutPhaseStructSeq *)NULL;
      return _ptr;
    }

    SiteLayoutPhaseStructSeq* _retn() {
      SiteLayoutPhaseStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteLayoutPhaseStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutPhaseStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutPhaseStructSeq_var&);

    SiteLayoutPhaseStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutPhaseStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteLayoutPhaseStructSeq_out {
    private:
      SiteLayoutPhaseStructSeq_ptr& _ptr;
      static SiteLayoutPhaseStructSeq* _nil() { return (SiteLayoutPhaseStructSeq*)NULL; }

      void operator=(const SiteLayoutPhaseStructSeq_out&);
      void operator=(const SiteLayoutPhaseStructSeq_var&);
    public:
      SiteLayoutPhaseStructSeq_out(const SiteLayoutPhaseStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutPhaseStructSeq_out(SiteLayoutPhaseStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutPhaseStructSeq_out(SiteLayoutPhaseStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutPhaseStructSeq_out& operator=(SiteLayoutPhaseStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutPhaseStructSeq_ptr&() { return _ptr; }
      SiteLayoutPhaseStructSeq_ptr& ptr() { return _ptr; }
      SiteLayoutPhaseStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutStreetStruct
  struct  SiteLayoutStreetStruct {

    ::CORBA::UShort index;
    ::CORBA::String_var streetName;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutStreetStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutStreetStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutStreetStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutStreetStruct*& _obj);

  };
  typedef SiteLayoutStreetStruct * SiteLayoutStreetStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutStreetStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutStreetStruct& _val);

  class  SiteLayoutStreetStruct_out;

  class  SiteLayoutStreetStruct_var {
    friend class SiteLayoutStreetStruct_out;
  private:
    SiteLayoutStreetStruct_ptr _ptr;
  public:
    SiteLayoutStreetStruct_var() : _ptr((SiteLayoutStreetStruct*)NULL) {}
    SiteLayoutStreetStruct_var(SiteLayoutStreetStruct *_p) : _ptr(_p) {}

    SiteLayoutStreetStruct_var(const SiteLayoutStreetStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutStreetStruct(*_var._ptr)) : (SiteLayoutStreetStruct*)NULL;
    }

    virtual ~SiteLayoutStreetStruct_var() { delete _ptr; }
    SiteLayoutStreetStruct_var& operator=(SiteLayoutStreetStruct* _p);
    SiteLayoutStreetStruct_var& operator=(const SiteLayoutStreetStruct_var& _var);
    operator SiteLayoutStreetStruct*() const { return _ptr; }

    SiteLayoutStreetStruct* operator->() { return _ptr; }
    const SiteLayoutStreetStruct* operator->() const { return _ptr; }

    operator SiteLayoutStreetStruct&() { return *_ptr; }
    operator const SiteLayoutStreetStruct&() const { return *_ptr; }

    const SiteLayoutStreetStruct& in() const { return *_ptr; }
    SiteLayoutStreetStruct& inout() { return *_ptr; }
    SiteLayoutStreetStruct_ptr& out() {
      delete _ptr;
      _ptr = (SiteLayoutStreetStruct_ptr) NULL;
      return _ptr;
    }

    SiteLayoutStreetStruct_ptr _retn() {
      SiteLayoutStreetStruct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SiteLayoutStreetStruct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutStreetStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutStreetStruct_var&);
  };
  class  SiteLayoutStreetStruct_out {
    private:
      SiteLayoutStreetStruct_ptr& _ptr;
      static SiteLayoutStreetStruct* _nil() { return (SiteLayoutStreetStruct*)NULL; }

      void operator=(const SiteLayoutStreetStruct_out&);
      void operator=(const SiteLayoutStreetStruct_var&);
    public:
      SiteLayoutStreetStruct_out(const SiteLayoutStreetStruct_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutStreetStruct_out(SiteLayoutStreetStruct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutStreetStruct_out(SiteLayoutStreetStruct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutStreetStruct_out& operator=(SiteLayoutStreetStruct* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutStreetStruct_ptr&() { return _ptr; }
      SiteLayoutStreetStruct_ptr& ptr() { return _ptr; }
      SiteLayoutStreetStruct* operator->() { return _ptr; }
  };
  class  SiteLayoutStreetStructSeq;
  typedef SiteLayoutStreetStructSeq* SiteLayoutStreetStructSeq_ptr;

  class  SiteLayoutStreetStructSeq : private VISResource {
  private:
    SiteLayoutStreetStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteLayoutStreetStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteLayoutStreetStruct* _data);

    SiteLayoutStreetStructSeq(::CORBA::ULong _max = 0);
    SiteLayoutStreetStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                              SiteLayoutStreetStruct *_data,
                              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteLayoutStreetStructSeq(const SiteLayoutStreetStructSeq&);
    virtual ~SiteLayoutStreetStructSeq();

    SiteLayoutStreetStructSeq& operator=(const SiteLayoutStreetStructSeq&);
    SiteLayoutStreetStructSeq& operator=(const SiteLayoutStreetStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteLayoutStreetStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteLayoutStreetStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteLayoutStreetStruct* get_buffer() const;

    SiteLayoutStreetStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutStreetStruct& operator[](::CORBA::ULong _index) const;

    static SiteLayoutStreetStructSeq *_duplicate(SiteLayoutStreetStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteLayoutStreetStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteLayoutStreetStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutStreetStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutStreetStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutStreetStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutStreetStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutStreetStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutStreetStructSeq& _val);
  class  SiteLayoutStreetStructSeq_out;

  class  SiteLayoutStreetStructSeq_var {
    friend class SiteLayoutStreetStructSeq_out;
     private:
    SiteLayoutStreetStructSeq *_ptr;
     public:
    SiteLayoutStreetStructSeq_var() : _ptr((SiteLayoutStreetStructSeq*)NULL) {}
    SiteLayoutStreetStructSeq_var(SiteLayoutStreetStructSeq *_p) : _ptr(_p) {}
    SiteLayoutStreetStructSeq_var(const SiteLayoutStreetStructSeq_var& _var) :_ptr(SiteLayoutStreetStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteLayoutStreetStructSeq_var() { SiteLayoutStreetStructSeq::_release(_ptr); }
    SiteLayoutStreetStructSeq_var& operator=(SiteLayoutStreetStructSeq* _p) {
      SiteLayoutStreetStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteLayoutStreetStructSeq_var& operator=(const SiteLayoutStreetStructSeq_var& _var) {
      SiteLayoutStreetStructSeq::_release(_ptr);
      _ptr = SiteLayoutStreetStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteLayoutStreetStructSeq*() const { return _ptr; }

    SiteLayoutStreetStructSeq* operator->() { return _ptr; }
    const SiteLayoutStreetStructSeq* operator->() const { return _ptr; }

    operator SiteLayoutStreetStructSeq&() { return *_ptr; }
    operator const SiteLayoutStreetStructSeq&() const { return *_ptr; }

    const SiteLayoutStreetStructSeq& in() const { return *_ptr; }
    SiteLayoutStreetStructSeq& inout() { return *_ptr; }
    SiteLayoutStreetStructSeq_ptr & out() {
      SiteLayoutStreetStructSeq::_release(_ptr);
      _ptr = (SiteLayoutStreetStructSeq *)NULL;
      return _ptr;
    }

    SiteLayoutStreetStructSeq* _retn() {
      SiteLayoutStreetStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteLayoutStreetStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutStreetStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutStreetStructSeq_var&);

    SiteLayoutStreetStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutStreetStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteLayoutStreetStructSeq_out {
    private:
      SiteLayoutStreetStructSeq_ptr& _ptr;
      static SiteLayoutStreetStructSeq* _nil() { return (SiteLayoutStreetStructSeq*)NULL; }

      void operator=(const SiteLayoutStreetStructSeq_out&);
      void operator=(const SiteLayoutStreetStructSeq_var&);
    public:
      SiteLayoutStreetStructSeq_out(const SiteLayoutStreetStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutStreetStructSeq_out(SiteLayoutStreetStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutStreetStructSeq_out(SiteLayoutStreetStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutStreetStructSeq_out& operator=(SiteLayoutStreetStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutStreetStructSeq_ptr&() { return _ptr; }
      SiteLayoutStreetStructSeq_ptr& ptr() { return _ptr; }
      SiteLayoutStreetStructSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SiteLayoutDetectorStruct
  struct  SiteLayoutDetectorStruct {

    ::CORBA::UShort detNo;
    ::CORBA::UShort armNo;
    ::CORBA::UShort laneNo;
    ::CORBA::UShort detPos;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutDetectorStruct&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutDetectorStruct&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutDetectorStruct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutDetectorStruct*& _obj);

  };
  typedef SiteLayoutDetectorStruct * SiteLayoutDetectorStruct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStruct;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStruct_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutDetectorStruct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutDetectorStruct& _val);

  class  SiteLayoutDetectorStruct_var {
  private:
    SiteLayoutDetectorStruct_ptr _ptr;
  public:
    SiteLayoutDetectorStruct_var() : _ptr((SiteLayoutDetectorStruct*)NULL) {}
    SiteLayoutDetectorStruct_var(SiteLayoutDetectorStruct *_p) : _ptr(_p) {}

    SiteLayoutDetectorStruct_var(const SiteLayoutDetectorStruct_var& _var) {
      _ptr = _var._ptr ? (new SiteLayoutDetectorStruct(*_var._ptr)) : (SiteLayoutDetectorStruct*)NULL;
    }

    virtual ~SiteLayoutDetectorStruct_var() { delete _ptr; }
    SiteLayoutDetectorStruct_var& operator=(SiteLayoutDetectorStruct* _p);
    SiteLayoutDetectorStruct_var& operator=(const SiteLayoutDetectorStruct_var& _var);
    operator SiteLayoutDetectorStruct*() const { return _ptr; }

    SiteLayoutDetectorStruct* operator->() { return _ptr; }
    const SiteLayoutDetectorStruct* operator->() const { return _ptr; }

    operator SiteLayoutDetectorStruct&() { return *_ptr; }
    operator const SiteLayoutDetectorStruct&() const { return *_ptr; }

    const SiteLayoutDetectorStruct& in() const { return *_ptr; }
    SiteLayoutDetectorStruct& inout() { return *_ptr; }
    SiteLayoutDetectorStruct& out() { return *_ptr; }
    SiteLayoutDetectorStruct _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutDetectorStruct_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutDetectorStruct_var&);
  };
  typedef SiteLayoutDetectorStruct& SiteLayoutDetectorStruct_out;
  class  SiteLayoutDetectorStructSeq;
  typedef SiteLayoutDetectorStructSeq* SiteLayoutDetectorStructSeq_ptr;

  class  SiteLayoutDetectorStructSeq : private VISResource {
  private:
    SiteLayoutDetectorStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SiteLayoutDetectorStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SiteLayoutDetectorStruct* _data);

    SiteLayoutDetectorStructSeq(::CORBA::ULong _max = 0);
    SiteLayoutDetectorStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                                SiteLayoutDetectorStruct *_data,
                                ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SiteLayoutDetectorStructSeq(const SiteLayoutDetectorStructSeq&);
    virtual ~SiteLayoutDetectorStructSeq();

    SiteLayoutDetectorStructSeq& operator=(const SiteLayoutDetectorStructSeq&);
    SiteLayoutDetectorStructSeq& operator=(const SiteLayoutDetectorStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 SiteLayoutDetectorStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SiteLayoutDetectorStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SiteLayoutDetectorStruct* get_buffer() const;

    SiteLayoutDetectorStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutDetectorStruct& operator[](::CORBA::ULong _index) const;

    static SiteLayoutDetectorStructSeq *_duplicate(SiteLayoutDetectorStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SiteLayoutDetectorStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SiteLayoutDetectorStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutDetectorStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SiteLayoutDetectorStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SiteLayoutDetectorStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SiteLayoutDetectorStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SiteLayoutDetectorStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SiteLayoutDetectorStructSeq& _val);
  class  SiteLayoutDetectorStructSeq_out;

  class  SiteLayoutDetectorStructSeq_var {
    friend class SiteLayoutDetectorStructSeq_out;
     private:
    SiteLayoutDetectorStructSeq *_ptr;
     public:
    SiteLayoutDetectorStructSeq_var() : _ptr((SiteLayoutDetectorStructSeq*)NULL) {}
    SiteLayoutDetectorStructSeq_var(SiteLayoutDetectorStructSeq *_p) : _ptr(_p) {}
    SiteLayoutDetectorStructSeq_var(const SiteLayoutDetectorStructSeq_var& _var) :_ptr(SiteLayoutDetectorStructSeq::_duplicate(_var._ptr)){}
    virtual ~SiteLayoutDetectorStructSeq_var() { SiteLayoutDetectorStructSeq::_release(_ptr); }
    SiteLayoutDetectorStructSeq_var& operator=(SiteLayoutDetectorStructSeq* _p) {
      SiteLayoutDetectorStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SiteLayoutDetectorStructSeq_var& operator=(const SiteLayoutDetectorStructSeq_var& _var) {
      SiteLayoutDetectorStructSeq::_release(_ptr);
      _ptr = SiteLayoutDetectorStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SiteLayoutDetectorStructSeq*() const { return _ptr; }

    SiteLayoutDetectorStructSeq* operator->() { return _ptr; }
    const SiteLayoutDetectorStructSeq* operator->() const { return _ptr; }

    operator SiteLayoutDetectorStructSeq&() { return *_ptr; }
    operator const SiteLayoutDetectorStructSeq&() const { return *_ptr; }

    const SiteLayoutDetectorStructSeq& in() const { return *_ptr; }
    SiteLayoutDetectorStructSeq& inout() { return *_ptr; }
    SiteLayoutDetectorStructSeq_ptr & out() {
      SiteLayoutDetectorStructSeq::_release(_ptr);
      _ptr = (SiteLayoutDetectorStructSeq *)NULL;
      return _ptr;
    }

    SiteLayoutDetectorStructSeq* _retn() {
      SiteLayoutDetectorStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SiteLayoutDetectorStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SiteLayoutDetectorStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SiteLayoutDetectorStructSeq_var&);

    SiteLayoutDetectorStruct& operator[](::CORBA::ULong _index);
    const SiteLayoutDetectorStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SiteLayoutDetectorStructSeq_out {
    private:
      SiteLayoutDetectorStructSeq_ptr& _ptr;
      static SiteLayoutDetectorStructSeq* _nil() { return (SiteLayoutDetectorStructSeq*)NULL; }

      void operator=(const SiteLayoutDetectorStructSeq_out&);
      void operator=(const SiteLayoutDetectorStructSeq_var&);
    public:
      SiteLayoutDetectorStructSeq_out(const SiteLayoutDetectorStructSeq_out& _o) : _ptr(_o._ptr) {}
      SiteLayoutDetectorStructSeq_out(SiteLayoutDetectorStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SiteLayoutDetectorStructSeq_out(SiteLayoutDetectorStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SiteLayoutDetectorStructSeq_out& operator=(SiteLayoutDetectorStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SiteLayoutDetectorStructSeq_ptr&() { return _ptr; }
      SiteLayoutDetectorStructSeq_ptr& ptr() { return _ptr; }
      SiteLayoutDetectorStructSeq* operator->() { return _ptr; }
  };
  class  SMStructSeq;
  typedef SMStructSeq* SMStructSeq_ptr;

  class  SMStructSeq : private VISResource {
  private:
    SMStruct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SMStruct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SMStruct* _data);

    SMStructSeq(::CORBA::ULong _max = 0);
    SMStructSeq(::CORBA::ULong max, ::CORBA::ULong length, SMStruct *_data,
                ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SMStructSeq(const SMStructSeq&);
    virtual ~SMStructSeq();

    SMStructSeq& operator=(const SMStructSeq&);
    SMStructSeq& operator=(const SMStructSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SMStruct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SMStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SMStruct* get_buffer() const;

    SMStruct& operator[](::CORBA::ULong _index);
    const SMStruct& operator[](::CORBA::ULong _index) const;

    static SMStructSeq *_duplicate(SMStructSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SMStructSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SMStructSeq&);
    friend VISistream& _marshal_out(VISistream&, SMStructSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SMStructSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SMStructSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SMStructSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SMStructSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SMStructSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SMStructSeq& _val);
  class  SMStructSeq_out;

  class  SMStructSeq_var {
    friend class SMStructSeq_out;
     private:
    SMStructSeq *_ptr;
     public:
    SMStructSeq_var() : _ptr((SMStructSeq*)NULL) {}
    SMStructSeq_var(SMStructSeq *_p) : _ptr(_p) {}
    SMStructSeq_var(const SMStructSeq_var& _var) :_ptr(SMStructSeq::_duplicate(_var._ptr)){}
    virtual ~SMStructSeq_var() { SMStructSeq::_release(_ptr); }
    SMStructSeq_var& operator=(SMStructSeq* _p) {
      SMStructSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SMStructSeq_var& operator=(const SMStructSeq_var& _var) {
      SMStructSeq::_release(_ptr);
      _ptr = SMStructSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SMStructSeq*() const { return _ptr; }

    SMStructSeq* operator->() { return _ptr; }
    const SMStructSeq* operator->() const { return _ptr; }

    operator SMStructSeq&() { return *_ptr; }
    operator const SMStructSeq&() const { return *_ptr; }

    const SMStructSeq& in() const { return *_ptr; }
    SMStructSeq& inout() { return *_ptr; }
    SMStructSeq_ptr & out() {
      SMStructSeq::_release(_ptr);
      _ptr = (SMStructSeq *)NULL;
      return _ptr;
    }

    SMStructSeq* _retn() {
      SMStructSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SMStructSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SMStructSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SMStructSeq_var&);

    SMStruct& operator[](::CORBA::ULong _index);
    const SMStruct& operator[](::CORBA::ULong _index) const;

  };
  class  SMStructSeq_out {
    private:
      SMStructSeq_ptr& _ptr;
      static SMStructSeq* _nil() { return (SMStructSeq*)NULL; }

      void operator=(const SMStructSeq_out&);
      void operator=(const SMStructSeq_var&);
    public:
      SMStructSeq_out(const SMStructSeq_out& _o) : _ptr(_o._ptr) {}
      SMStructSeq_out(SMStructSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SMStructSeq_out(SMStructSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SMStructSeq_out& operator=(SMStructSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SMStructSeq_ptr&() { return _ptr; }
      SMStructSeq_ptr& ptr() { return _ptr; }
      SMStructSeq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const WordSeq& v);
  VISistream& _marshal_out(VISistream& s, WordSeq& v);
  VISostream& _marshal_in(VISostream& s, const WordSeq* v);
  VISistream& _marshal_out(VISistream& s, WordSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const WordSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, WordSeq& v);
  VISostream& _marshal_in(VISostream& s, const WordSeq_var& v);
  VISistream& _marshal_out(VISistream& s, WordSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const LongSeq& v);
  VISistream& _marshal_out(VISistream& s, LongSeq& v);
  VISostream& _marshal_in(VISostream& s, const LongSeq* v);
  VISistream& _marshal_out(VISistream& s, LongSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const LongSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LongSeq& v);
  VISostream& _marshal_in(VISostream& s, const LongSeq_var& v);
  VISistream& _marshal_out(VISistream& s, LongSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const ssBitmapSeq& v);
  VISistream& _marshal_out(VISistream& s, ssBitmapSeq& v);
  VISostream& _marshal_in(VISostream& s, const ssBitmapSeq* v);
  VISistream& _marshal_out(VISistream& s, ssBitmapSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const ssBitmapSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ssBitmapSeq& v);
  VISostream& _marshal_in(VISostream& s, const ssBitmapSeq_var& v);
  VISistream& _marshal_out(VISistream& s, ssBitmapSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const octetSeq& v);
  VISistream& _marshal_out(VISistream& s, octetSeq& v);
  VISostream& _marshal_in(VISostream& s, const octetSeq* v);
  VISistream& _marshal_out(VISistream& s, octetSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const octetSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, octetSeq& v);
  VISostream& _marshal_in(VISostream& s, const octetSeq_var& v);
  VISistream& _marshal_out(VISistream& s, octetSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const StringSeq& v);
  VISistream& _marshal_out(VISistream& s, StringSeq& v);
  VISostream& _marshal_in(VISostream& s, const StringSeq* v);
  VISistream& _marshal_out(VISistream& s, StringSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const StringSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, StringSeq& v);
  VISostream& _marshal_in(VISostream& s, const StringSeq_var& v);
  VISistream& _marshal_out(VISistream& s, StringSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteSSStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteSSStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSSStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSSStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSSStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteSSStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteSSStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSSStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSSStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSSStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSSStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStruct& v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStruct& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStruct* v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const GreenWindowReqStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, GreenWindowReqStruct& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStruct_var& v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStructSeq& v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStructSeq* v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const GreenWindowReqStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, GreenWindowReqStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const GreenWindowReqStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, GreenWindowReqStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE*& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_GLIDE& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_GLIDE& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE_Seq& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE_Seq* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_GLIDE_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_GLIDE_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_GLIDE_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_GLIDE_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountStruct& v);
  VISistream& _marshal_out(VISistream& s, DetectorCountStruct& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountStruct* v);
  VISistream& _marshal_out(VISistream& s, DetectorCountStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const DetectorCountStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, DetectorCountStruct& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountStruct_var& v);
  VISistream& _marshal_out(VISistream& s, DetectorCountStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountSeq& v);
  VISistream& _marshal_out(VISistream& s, DetectorCountSeq& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountSeq* v);
  VISistream& _marshal_out(VISistream& s, DetectorCountSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const DetectorCountSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, DetectorCountSeq& v);
  VISostream& _marshal_in(VISostream& s, const DetectorCountSeq_var& v);
  VISistream& _marshal_out(VISistream& s, DetectorCountSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteDetectorCountStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteDetectorCountStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteDetectorCountStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteDetectorCountStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteDetectorCountStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteDetectorCountStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteDetectorCountStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteDetectorCountStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteVolStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteVolStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteVolStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteVolStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteVolStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteVolSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteVolSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteVolSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteVolSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteVolSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteVolSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVStruct& v);
  VISistream& _marshal_out(VISistream& s, LinkSAVStruct& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVStruct* v);
  VISistream& _marshal_out(VISistream& s, LinkSAVStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const LinkSAVStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LinkSAVStruct& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVStruct_var& v);
  VISistream& _marshal_out(VISistream& s, LinkSAVStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVSeq& v);
  VISistream& _marshal_out(VISistream& s, LinkSAVSeq& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVSeq* v);
  VISistream& _marshal_out(VISistream& s, LinkSAVSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const LinkSAVSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LinkSAVSeq& v);
  VISostream& _marshal_in(VISostream& s, const LinkSAVSeq_var& v);
  VISistream& _marshal_out(VISistream& s, LinkSAVSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SADSStruct& v);
  VISistream& _marshal_out(VISistream& s, SADSStruct& v);
  VISostream& _marshal_in(VISostream& s, const SADSStruct* v);
  VISistream& _marshal_out(VISistream& s, SADSStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SADSStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SADSStruct& v);
  VISostream& _marshal_in(VISostream& s, const SADSStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SADSStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SADSSeq& v);
  VISistream& _marshal_out(VISistream& s, SADSSeq& v);
  VISostream& _marshal_in(VISostream& s, const SADSSeq* v);
  VISistream& _marshal_out(VISistream& s, SADSSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SADSSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SADSSeq& v);
  VISostream& _marshal_in(VISostream& s, const SADSSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SADSSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDStruct& v);
  VISistream& _marshal_out(VISistream& s, SSSMDStruct& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDStruct* v);
  VISistream& _marshal_out(VISistream& s, SSSMDStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SSSMDStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SSSMDStruct& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SSSMDStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDSeq& v);
  VISistream& _marshal_out(VISistream& s, SSSMDSeq& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDSeq* v);
  VISistream& _marshal_out(VISistream& s, SSSMDSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SSSMDSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SSSMDSeq& v);
  VISostream& _marshal_in(VISostream& s, const SSSMDSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SSSMDSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const RegionSMDStruct& v);
  VISistream& _marshal_out(VISistream& s, RegionSMDStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionSMDStruct* v);
  VISistream& _marshal_out(VISistream& s, RegionSMDStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const RegionSMDStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, RegionSMDStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionSMDStruct_var& v);
  VISistream& _marshal_out(VISistream& s, RegionSMDStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const RegionSADSStruct& v);
  VISistream& _marshal_out(VISistream& s, RegionSADSStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionSADSStruct* v);
  VISistream& _marshal_out(VISistream& s, RegionSADSStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const RegionSADSStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, RegionSADSStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionSADSStruct_var& v);
  VISistream& _marshal_out(VISistream& s, RegionSADSStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMHeaderStruct& v);
  VISistream& _marshal_out(VISistream& s, SMHeaderStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMHeaderStruct* v);
  VISistream& _marshal_out(VISistream& s, SMHeaderStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SMHeaderStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMHeaderStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMHeaderStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMHeaderStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMLaneDataStruct& v);
  VISistream& _marshal_out(VISistream& s, SMLaneDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMLaneDataStruct* v);
  VISistream& _marshal_out(VISistream& s, SMLaneDataStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SMLaneDataStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMLaneDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMLaneDataStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMLaneDataStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct* v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_ptr& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct& v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct* v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SMSALKDataStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMSALKDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMSALKDataStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMSALKDataStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct::_VISanon_seq_0_octet& v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct::_VISanon_seq_0_octet& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct::_VISanon_seq_0_octet* v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct::_VISanon_seq_0_octet_ptr& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct::_VISanon_seq_0_octet_var& v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct::_VISanon_seq_0_octet_var& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct& v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct* v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SMPlan0DataStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMPlan0DataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMPlan0DataStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMPlan0DataStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& v);
  VISistream& _marshal_out(VISistream& s, SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct* v);
  VISistream& _marshal_out(VISistream& s, SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_ptr& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct& v);
  VISistream& _marshal_out(VISistream& s, SMStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct* v);
  VISistream& _marshal_out(VISistream& s, SMStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SMStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMStruct& v);
  VISostream& _marshal_in(VISostream& s, const SMStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SMStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSummaryStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSummaryStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSummaryStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSummaryStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSummaryStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSummaryStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteAlarmStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteAlarmStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteAlarmStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteAlarmStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteAlarmStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteAlarmStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SitePhaseStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SitePhaseStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SitePhaseStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SitePhaseStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SitePhaseStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SitePhaseStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SitePlanStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SitePlanStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SitePlanStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SitePlanStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SitePlanStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SitePlanStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteFlagsStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteFlagsStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteFlagsStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteFlagsStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteFlagsStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteFlagsStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSignalGroupStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSignalGroupStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSignalGroupStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSignalGroupStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteSignalGroupStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSignalGroupStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteFullStatusStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteFullStatusStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteFullStatusStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteFullStatusStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteFullStatusStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteFullStatusStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const PhaseSplitDetailStruct& v);
  VISistream& _marshal_out(VISistream& s, PhaseSplitDetailStruct& v);
  VISostream& _marshal_in(VISostream& s, const PhaseSplitDetailStruct* v);
  VISistream& _marshal_out(VISistream& s, PhaseSplitDetailStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const PhaseSplitDetailStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PhaseSplitDetailStruct& v);
  VISostream& _marshal_in(VISostream& s, const PhaseSplitDetailStruct_var& v);
  VISistream& _marshal_out(VISistream& s, PhaseSplitDetailStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStruct& v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStruct* v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const CyclePlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, CyclePlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStructSeq& v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStructSeq* v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const CyclePlanStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, CyclePlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const CyclePlanStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, CyclePlanStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct* v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct* v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SplitPlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SplitPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SplitPlanStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SplitPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SplitPlanStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SplitPlanStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteSplitPlanStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteSplitPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSplitPlanStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteSplitPlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteSplitPlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteSplitPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteSplitPlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteSplitPlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStruct& v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStruct* v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const LinkPlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LinkPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStructSeq& v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStructSeq* v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const LinkPlanStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LinkPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const LinkPlanStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, LinkPlanStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStruct& v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStruct* v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SSOffsetPlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SSOffsetPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SSOffsetPlanStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SSOffsetPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SSOffsetPlanStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SSOffsetPlanStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteOffsetPlanStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteOffsetPlanStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteOffsetPlanStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteOffsetPlanStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteOffsetPlanStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteOffsetPlanStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStruct& v);
  VISistream& _marshal_out(VISistream& s, SIDetStruct& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStruct* v);
  VISistream& _marshal_out(VISistream& s, SIDetStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SIDetStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIDetStruct& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SIDetStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SIDetStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SIDetStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SIDetStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIDetStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SIDetStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SIDetStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SASIStruct& v);
  VISistream& _marshal_out(VISistream& s, SASIStruct& v);
  VISostream& _marshal_in(VISostream& s, const SASIStruct* v);
  VISistream& _marshal_out(VISistream& s, SASIStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SASIStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SASIStruct& v);
  VISostream& _marshal_in(VISostream& s, const SASIStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SASIStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SASIStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SASIStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SASIStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SASIStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SASIStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SASIStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SASIStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SASIStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const UCDStruct& v);
  VISistream& _marshal_out(VISistream& s, UCDStruct& v);
  VISostream& _marshal_in(VISostream& s, const UCDStruct* v);
  VISistream& _marshal_out(VISistream& s, UCDStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const UCDStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UCDStruct& v);
  VISostream& _marshal_in(VISostream& s, const UCDStruct_var& v);
  VISistream& _marshal_out(VISistream& s, UCDStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const UCDStructSeq& v);
  VISistream& _marshal_out(VISistream& s, UCDStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const UCDStructSeq* v);
  VISistream& _marshal_out(VISistream& s, UCDStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const UCDStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UCDStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const UCDStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, UCDStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE*& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_GLIDE& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_GLIDE& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE_Seq& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE_Seq* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_GLIDE_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_GLIDE_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_GLIDE_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_GLIDE_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct* v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_ptr& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct& v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct* v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const RegionUCDStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, RegionUCDStruct& v);
  VISostream& _marshal_in(VISostream& s, const RegionUCDStruct_var& v);
  VISistream& _marshal_out(VISistream& s, RegionUCDStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteInventStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteInventStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteInventStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteInventStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteInventStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteInventStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteInventStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteInventStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutLocationStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutLocationStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutLocationStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutLocationStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutLocationStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutLocationStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutLocationStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutLocationStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutCoordinatesStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutCoordinatesStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutCoordinatesStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutCoordinatesStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutCoordinatesStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutCoordinatesStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutCoordinatesStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutCoordinatesStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutArmStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutArmStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutArmStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutArmStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutArmStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutArmStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutSigGrpStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutSigGrpStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutSigGrpStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutSigGrpStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutSigGrpStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutSigGrpStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct::_VISanon_seq_0_ushort* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_ptr& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutPhaseStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutPhaseStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutPhaseStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutPhaseStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutPhaseStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutPhaseStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutStreetStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutStreetStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutStreetStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutStreetStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutStreetStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutStreetStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStruct& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStruct* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStruct*& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutDetectorStruct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutDetectorStruct& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStruct_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStruct_var& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SiteLayoutDetectorStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SiteLayoutDetectorStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SiteLayoutDetectorStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SiteLayoutDetectorStructSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SMStructSeq& v);
  VISistream& _marshal_out(VISistream& s, SMStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SMStructSeq* v);
  VISistream& _marshal_out(VISistream& s, SMStructSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SMStructSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SMStructSeq& v);
  VISostream& _marshal_in(VISostream& s, const SMStructSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SMStructSeq_var& v);
  // end of marshal operations decl.
}

inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSSStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SIDetStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::octetSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutCoordinatesStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SitePhaseStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMLaneDataStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSADSStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SSSMDStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::CyclePlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMPlan0DataStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSADSStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ssBitmapSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteFullStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LongSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMHeaderStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LinkPlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteAlarmStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSMDStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::DetectorCountStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteDetectorCountStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::DetectorCountStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LinkPlanStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteOffsetPlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSignalGroupStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::RegionUCDStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMLaneDataStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_GLIDE& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_GLIDE& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteDetectorCountStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSplitPlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteOffsetPlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SitePhaseStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SplitPlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteInventStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::WordSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSignalGroupStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSSStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::WordSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::GreenWindowReqStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteVolStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutSigGrpStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::WordSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ssBitmapSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_GLIDE_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMLaneDataStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSummaryStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutSigGrpStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutSigGrpStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteFullStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UCDStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteInventStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SASIStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PhaseSplitDetailStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutDetectorStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutLocationStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMHeaderStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SSOffsetPlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteInventStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMSALKDataStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::GreenWindowReqStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::octetSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::WordSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_GLIDE& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::PhaseSplitDetailStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::PhaseSplitDetailStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_GLIDE_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SplitPlanStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct::_VISanon_seq_0_octet_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PhaseSplitDetailStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteInventStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSSStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMHeaderStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutArmStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSSStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::GreenWindowReqStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SASIStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutCoordinatesStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutArmStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSummaryStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteFlagsStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutLocationStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutCoordinatesStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteFlagsStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::octetSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::RegionSADSStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutCoordinatesStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::CyclePlanStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SitePlanStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSplitPlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SSSMDSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSplitPlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SASIStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::CyclePlanStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMLaneDataStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteVolSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteAlarmStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UCDStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteDetectorCountStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UCDStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SIDetStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutLocationStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LinkSAVStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::octetSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteDetectorCountStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutStreetStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteSummaryStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSMDStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSADSStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSummaryStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ssBitmapSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSMDStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::WordSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SSOffsetPlanStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::DetectorCountSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutStreetStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutStreetStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::octetSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteFlagsStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SitePlanStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ssBitmapSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PhaseSplitDetailStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_GLIDE_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::WordSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SADSSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutDetectorStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSignalGroupStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutLocationStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SADSStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMLaneDataStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SplitPlanStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteVolSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSMDStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UCDStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::RegionSMDStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteOffsetPlanStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::GreenWindowReqStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMHeaderStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteDetectorCountStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutPhaseStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SADSStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSplitPlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSADSStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutLocationStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutArmStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutArmStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SSSMDStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteFlagsStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutLocationStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::CyclePlanStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SitePlanStatusStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutPhaseStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::octetSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMPlan0DataStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteSignalGroupStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SitePlanStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMSALKDataStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSMDStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::octetSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteFullStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_GLIDE& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GreenWindowReqStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PhaseSplitDetailStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteDetectorCountStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SSSMDSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ssBitmapSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutPhaseStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LinkSAVStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PhaseSplitDetailStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutDetectorStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteAlarmStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LinkSAVSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteVolSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSOffsetPlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SASIStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ssBitmapSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSADSStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_GLIDE_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMHeaderStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::RegionSADSStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteInventStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSplitPlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LinkSAVSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SitePhaseStatusStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStruct::_VISanon_seq_0_ushort* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CyclePlanStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionSADSStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSSStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePlanStatusStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PhaseSplitDetailStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteInventStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSummaryStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SplitPlanStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SADSSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::RegionUCDStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMLaneDataStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkPlanStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutStreetStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::StringSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::WordSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSignalGroupStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SSOffsetPlanStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SplitPlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DetectorCountSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ssBitmapSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SIDetStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutCoordinatesStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionSMDStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMLaneDataStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkSAVStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SMPlan0DataStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutSigGrpStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::WordSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SitePhaseStatusStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ssBitmapSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct::_VISanon_seq_0_itransport__PhaseSplitDetailStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CyclePlanStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LongSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStructSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutDetectorStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutCoordinatesStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutLocationStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStructSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteOffsetPlanStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteDetectorCountStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_GLIDE_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMPlan0DataStruct::_VISanon_seq_0_octet* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_GLIDE* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DetectorCountStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutStreetStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SitePhaseStatusStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSSStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::DetectorCountSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LinkPlanStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutCoordinatesStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMLaneDataStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SASIStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SiteLayoutStreetStructSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteOffsetPlanStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SADSStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutSigGrpStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SIDetStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStructSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSignalGroupStatusStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_GLIDE_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMHeaderStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SADSSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LinkPlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFlagsStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePlanStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutCoordinatesStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMHeaderStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SMHeaderStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutSigGrpStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UCDStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteVolStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutPhaseStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMStruct::_VISanon_seq_0_itransport__SMSALKDataStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SSSMDStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutPhaseStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_GLIDE_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SplitPlanStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LinkPlanStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SitePhaseStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::octetSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteDetectorCountStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutArmStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UCDStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteFullStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMSALKDataStruct::_VISanon_seq_0_itransport__SMLaneDataStruct_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::RegionSMDStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSplitPlanStruct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteFullStatusStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SMStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSSMDSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSplitPlanStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LinkSAVStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteInventStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteSplitPlanStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GreenWindowReqStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutLocationStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFlagsStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteLayoutDetectorStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::StringSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteAlarmStatusStructSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutDetectorStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteAlarmStatusStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteAlarmStatusStructSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SSOffsetPlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteInventStruct& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SASIStructSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SIDetStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteFullStatusStructSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SiteOffsetPlanStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SMSALKDataStruct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteLayoutArmStruct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SiteLayoutPhaseStruct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SSOffsetPlanStruct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RegionUCDStruct::_VISanon_seq_0_itransport__UCDStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteSummaryStatusStruct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SIDetStruct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SiteVolSeq& v) {
  return itransport::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __oi_glide_data_idl___client
