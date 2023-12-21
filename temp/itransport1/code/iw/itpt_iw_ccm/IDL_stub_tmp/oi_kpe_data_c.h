/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_kpe_data_idl___client
#define __oi_kpe_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::KPETrafficMeasure
  struct  KPETrafficMeasure {

    ::CORBA::LongLong dateTime;
    ::CORBA::Long linkID;
    ::CORBA::Long speed;
    ::CORBA::Long occ;
    ::CORBA::Long headway;
    ::CORBA::Long vol;
    ::CORBA::Long vol1;
    ::CORBA::Long vol2;
    ::CORBA::Long vol3;
    ::CORBA::Long vol4;
    ::CORBA::Long vol5;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const KPETrafficMeasure&);
    friend VISistream& _marshal_out(VISistream&, KPETrafficMeasure&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPETrafficMeasure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPETrafficMeasure*& _obj);

  };
  typedef KPETrafficMeasure * KPETrafficMeasure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasure;
  extern  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasure_get();

   void _insert_into_any(::CORBA::Any& _a, const KPETrafficMeasure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPETrafficMeasure& _val);

  class  KPETrafficMeasure_var {
  private:
    KPETrafficMeasure_ptr _ptr;
  public:
    KPETrafficMeasure_var() : _ptr((KPETrafficMeasure*)NULL) {}
    KPETrafficMeasure_var(KPETrafficMeasure *_p) : _ptr(_p) {}

    KPETrafficMeasure_var(const KPETrafficMeasure_var& _var) {
      _ptr = _var._ptr ? (new KPETrafficMeasure(*_var._ptr)) : (KPETrafficMeasure*)NULL;
    }

    virtual ~KPETrafficMeasure_var() { delete _ptr; }
    KPETrafficMeasure_var& operator=(KPETrafficMeasure* _p);
    KPETrafficMeasure_var& operator=(const KPETrafficMeasure_var& _var);
    operator KPETrafficMeasure*() const { return _ptr; }

    KPETrafficMeasure* operator->() { return _ptr; }
    const KPETrafficMeasure* operator->() const { return _ptr; }

    operator KPETrafficMeasure&() { return *_ptr; }
    operator const KPETrafficMeasure&() const { return *_ptr; }

    const KPETrafficMeasure& in() const { return *_ptr; }
    KPETrafficMeasure& inout() { return *_ptr; }
    KPETrafficMeasure& out() { return *_ptr; }
    KPETrafficMeasure _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const KPETrafficMeasure_var&);
    friend VISistream& _marshal_out(VISistream&, KPETrafficMeasure_var&);
  };
  typedef KPETrafficMeasure& KPETrafficMeasure_out;
  class  KPETrafficMeasureSeq;
  typedef KPETrafficMeasureSeq* KPETrafficMeasureSeq_ptr;

  class  KPETrafficMeasureSeq : private VISResource {
  private:
    KPETrafficMeasure *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static KPETrafficMeasure *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(KPETrafficMeasure* _data);

    KPETrafficMeasureSeq(::CORBA::ULong _max = 0);
    KPETrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                         KPETrafficMeasure *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    KPETrafficMeasureSeq(const KPETrafficMeasureSeq&);
    virtual ~KPETrafficMeasureSeq();

    KPETrafficMeasureSeq& operator=(const KPETrafficMeasureSeq&);
    KPETrafficMeasureSeq& operator=(const KPETrafficMeasureSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 KPETrafficMeasure *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    KPETrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const KPETrafficMeasure* get_buffer() const;

    KPETrafficMeasure& operator[](::CORBA::ULong _index);
    const KPETrafficMeasure& operator[](::CORBA::ULong _index) const;

    static KPETrafficMeasureSeq *_duplicate(KPETrafficMeasureSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(KPETrafficMeasureSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const KPETrafficMeasureSeq&);
    friend VISistream& _marshal_out(VISistream&, KPETrafficMeasureSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPETrafficMeasureSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPETrafficMeasureSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasureSeq;
  extern  ::CORBA::TypeCode_ptr _tc_KPETrafficMeasureSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const KPETrafficMeasureSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPETrafficMeasureSeq& _val);
  class  KPETrafficMeasureSeq_out;

  class  KPETrafficMeasureSeq_var {
    friend class KPETrafficMeasureSeq_out;
     private:
    KPETrafficMeasureSeq *_ptr;
     public:
    KPETrafficMeasureSeq_var() : _ptr((KPETrafficMeasureSeq*)NULL) {}
    KPETrafficMeasureSeq_var(KPETrafficMeasureSeq *_p) : _ptr(_p) {}
    KPETrafficMeasureSeq_var(const KPETrafficMeasureSeq_var& _var) :_ptr(KPETrafficMeasureSeq::_duplicate(_var._ptr)){}
    virtual ~KPETrafficMeasureSeq_var() { KPETrafficMeasureSeq::_release(_ptr); }
    KPETrafficMeasureSeq_var& operator=(KPETrafficMeasureSeq* _p) {
      KPETrafficMeasureSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    KPETrafficMeasureSeq_var& operator=(const KPETrafficMeasureSeq_var& _var) {
      KPETrafficMeasureSeq::_release(_ptr);
      _ptr = KPETrafficMeasureSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator KPETrafficMeasureSeq*() const { return _ptr; }

    KPETrafficMeasureSeq* operator->() { return _ptr; }
    const KPETrafficMeasureSeq* operator->() const { return _ptr; }

    operator KPETrafficMeasureSeq&() { return *_ptr; }
    operator const KPETrafficMeasureSeq&() const { return *_ptr; }

    const KPETrafficMeasureSeq& in() const { return *_ptr; }
    KPETrafficMeasureSeq& inout() { return *_ptr; }
    KPETrafficMeasureSeq_ptr & out() {
      KPETrafficMeasureSeq::_release(_ptr);
      _ptr = (KPETrafficMeasureSeq *)NULL;
      return _ptr;
    }

    KPETrafficMeasureSeq* _retn() {
      KPETrafficMeasureSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (KPETrafficMeasureSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const KPETrafficMeasureSeq_var&);
    friend VISistream& _marshal_out(VISistream&, KPETrafficMeasureSeq_var&);

    KPETrafficMeasure& operator[](::CORBA::ULong _index);
    const KPETrafficMeasure& operator[](::CORBA::ULong _index) const;

  };
  class  KPETrafficMeasureSeq_out {
    private:
      KPETrafficMeasureSeq_ptr& _ptr;
      static KPETrafficMeasureSeq* _nil() { return (KPETrafficMeasureSeq*)NULL; }

      void operator=(const KPETrafficMeasureSeq_out&);
      void operator=(const KPETrafficMeasureSeq_var&);
    public:
      KPETrafficMeasureSeq_out(const KPETrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
      KPETrafficMeasureSeq_out(KPETrafficMeasureSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      KPETrafficMeasureSeq_out(KPETrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      KPETrafficMeasureSeq_out& operator=(KPETrafficMeasureSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator KPETrafficMeasureSeq_ptr&() { return _ptr; }
      KPETrafficMeasureSeq_ptr& ptr() { return _ptr; }
      KPETrafficMeasureSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::KPEEqtStatus
  struct  KPEEqtStatus {

    ::CORBA::String_var eqt_id;
    ::CORBA::LongLong detectTime;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const KPEEqtStatus&);
    friend VISistream& _marshal_out(VISistream&, KPEEqtStatus&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPEEqtStatus* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPEEqtStatus*& _obj);

  };
  typedef KPEEqtStatus * KPEEqtStatus_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_KPEEqtStatus;
  extern  ::CORBA::TypeCode_ptr _tc_KPEEqtStatus_get();

   void _insert_into_any(::CORBA::Any& _a, const KPEEqtStatus& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPEEqtStatus& _val);

  class  KPEEqtStatus_out;

  class  KPEEqtStatus_var {
    friend class KPEEqtStatus_out;
  private:
    KPEEqtStatus_ptr _ptr;
  public:
    KPEEqtStatus_var() : _ptr((KPEEqtStatus*)NULL) {}
    KPEEqtStatus_var(KPEEqtStatus *_p) : _ptr(_p) {}

    KPEEqtStatus_var(const KPEEqtStatus_var& _var) {
      _ptr = _var._ptr ? (new KPEEqtStatus(*_var._ptr)) : (KPEEqtStatus*)NULL;
    }

    virtual ~KPEEqtStatus_var() { delete _ptr; }
    KPEEqtStatus_var& operator=(KPEEqtStatus* _p);
    KPEEqtStatus_var& operator=(const KPEEqtStatus_var& _var);
    operator KPEEqtStatus*() const { return _ptr; }

    KPEEqtStatus* operator->() { return _ptr; }
    const KPEEqtStatus* operator->() const { return _ptr; }

    operator KPEEqtStatus&() { return *_ptr; }
    operator const KPEEqtStatus&() const { return *_ptr; }

    const KPEEqtStatus& in() const { return *_ptr; }
    KPEEqtStatus& inout() { return *_ptr; }
    KPEEqtStatus_ptr& out() {
      delete _ptr;
      _ptr = (KPEEqtStatus_ptr) NULL;
      return _ptr;
    }

    KPEEqtStatus_ptr _retn() {
      KPEEqtStatus_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (KPEEqtStatus_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const KPEEqtStatus_var&);
    friend VISistream& _marshal_out(VISistream&, KPEEqtStatus_var&);
  };
  class  KPEEqtStatus_out {
    private:
      KPEEqtStatus_ptr& _ptr;
      static KPEEqtStatus* _nil() { return (KPEEqtStatus*)NULL; }

      void operator=(const KPEEqtStatus_out&);
      void operator=(const KPEEqtStatus_var&);
    public:
      KPEEqtStatus_out(const KPEEqtStatus_out& _o) : _ptr(_o._ptr) {}
      KPEEqtStatus_out(KPEEqtStatus_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      KPEEqtStatus_out(KPEEqtStatus_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      KPEEqtStatus_out& operator=(KPEEqtStatus* _p) {
        _ptr = _p;
        return *this;
      }
      operator KPEEqtStatus_ptr&() { return _ptr; }
      KPEEqtStatus_ptr& ptr() { return _ptr; }
      KPEEqtStatus* operator->() { return _ptr; }
  };
  class  KPEEqtStatusSeq;
  typedef KPEEqtStatusSeq* KPEEqtStatusSeq_ptr;

  class  KPEEqtStatusSeq : private VISResource {
  private:
    KPEEqtStatus *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static KPEEqtStatus *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(KPEEqtStatus* _data);

    KPEEqtStatusSeq(::CORBA::ULong _max = 0);
    KPEEqtStatusSeq(::CORBA::ULong max, ::CORBA::ULong length,
                    KPEEqtStatus *_data,
                    ::CORBA::Boolean release = (::CORBA::Boolean)0);
    KPEEqtStatusSeq(const KPEEqtStatusSeq&);
    virtual ~KPEEqtStatusSeq();

    KPEEqtStatusSeq& operator=(const KPEEqtStatusSeq&);
    KPEEqtStatusSeq& operator=(const KPEEqtStatusSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 KPEEqtStatus *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    KPEEqtStatus *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const KPEEqtStatus* get_buffer() const;

    KPEEqtStatus& operator[](::CORBA::ULong _index);
    const KPEEqtStatus& operator[](::CORBA::ULong _index) const;

    static KPEEqtStatusSeq *_duplicate(KPEEqtStatusSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(KPEEqtStatusSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const KPEEqtStatusSeq&);
    friend VISistream& _marshal_out(VISistream&, KPEEqtStatusSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPEEqtStatusSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPEEqtStatusSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_KPEEqtStatusSeq;
  extern  ::CORBA::TypeCode_ptr _tc_KPEEqtStatusSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const KPEEqtStatusSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPEEqtStatusSeq& _val);
  class  KPEEqtStatusSeq_out;

  class  KPEEqtStatusSeq_var {
    friend class KPEEqtStatusSeq_out;
     private:
    KPEEqtStatusSeq *_ptr;
     public:
    KPEEqtStatusSeq_var() : _ptr((KPEEqtStatusSeq*)NULL) {}
    KPEEqtStatusSeq_var(KPEEqtStatusSeq *_p) : _ptr(_p) {}
    KPEEqtStatusSeq_var(const KPEEqtStatusSeq_var& _var) :_ptr(KPEEqtStatusSeq::_duplicate(_var._ptr)){}
    virtual ~KPEEqtStatusSeq_var() { KPEEqtStatusSeq::_release(_ptr); }
    KPEEqtStatusSeq_var& operator=(KPEEqtStatusSeq* _p) {
      KPEEqtStatusSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    KPEEqtStatusSeq_var& operator=(const KPEEqtStatusSeq_var& _var) {
      KPEEqtStatusSeq::_release(_ptr);
      _ptr = KPEEqtStatusSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator KPEEqtStatusSeq*() const { return _ptr; }

    KPEEqtStatusSeq* operator->() { return _ptr; }
    const KPEEqtStatusSeq* operator->() const { return _ptr; }

    operator KPEEqtStatusSeq&() { return *_ptr; }
    operator const KPEEqtStatusSeq&() const { return *_ptr; }

    const KPEEqtStatusSeq& in() const { return *_ptr; }
    KPEEqtStatusSeq& inout() { return *_ptr; }
    KPEEqtStatusSeq_ptr & out() {
      KPEEqtStatusSeq::_release(_ptr);
      _ptr = (KPEEqtStatusSeq *)NULL;
      return _ptr;
    }

    KPEEqtStatusSeq* _retn() {
      KPEEqtStatusSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (KPEEqtStatusSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const KPEEqtStatusSeq_var&);
    friend VISistream& _marshal_out(VISistream&, KPEEqtStatusSeq_var&);

    KPEEqtStatus& operator[](::CORBA::ULong _index);
    const KPEEqtStatus& operator[](::CORBA::ULong _index) const;

  };
  class  KPEEqtStatusSeq_out {
    private:
      KPEEqtStatusSeq_ptr& _ptr;
      static KPEEqtStatusSeq* _nil() { return (KPEEqtStatusSeq*)NULL; }

      void operator=(const KPEEqtStatusSeq_out&);
      void operator=(const KPEEqtStatusSeq_var&);
    public:
      KPEEqtStatusSeq_out(const KPEEqtStatusSeq_out& _o) : _ptr(_o._ptr) {}
      KPEEqtStatusSeq_out(KPEEqtStatusSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      KPEEqtStatusSeq_out(KPEEqtStatusSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      KPEEqtStatusSeq_out& operator=(KPEEqtStatusSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator KPEEqtStatusSeq_ptr&() { return _ptr; }
      KPEEqtStatusSeq_ptr& ptr() { return _ptr; }
      KPEEqtStatusSeq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasure& v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasure* v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasure*& v);
  void _insert_into_any(::CORBA::Any& a, const KPETrafficMeasure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPETrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasure_var& v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasure_var& v);
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasureSeq& v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasureSeq* v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasureSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const KPETrafficMeasureSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPETrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPETrafficMeasureSeq_var& v);
  VISistream& _marshal_out(VISistream& s, KPETrafficMeasureSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatus& v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatus& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatus* v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatus*& v);
  void _insert_into_any(::CORBA::Any& a, const KPEEqtStatus& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPEEqtStatus& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatus_var& v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatus_var& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatusSeq& v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatusSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatusSeq* v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatusSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const KPEEqtStatusSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPEEqtStatusSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPEEqtStatusSeq_var& v);
  VISistream& _marshal_out(VISistream& s, KPEEqtStatusSeq_var& v);
  // end of marshal operations decl.
}

inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatus& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatus& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPETrafficMeasureSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatus_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatus_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasure*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatus*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasure& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPETrafficMeasureSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasureSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEEqtStatusSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatus* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasure& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasureSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEEqtStatus& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEEqtStatus& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEEqtStatusSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPETrafficMeasure& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasure* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPETrafficMeasure& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasureSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasureSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPETrafficMeasureSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPETrafficMeasureSeq_var& v) {
  return itransport::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __oi_kpe_data_idl___client
