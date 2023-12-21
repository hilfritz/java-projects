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
  // idl struct: itransport::KPEMCETrafficMeasure
  struct  KPEMCETrafficMeasure {

    ::CORBA::LongLong dateTime;
    ::CORBA::Long linkID;
    ::CORBA::Long speed;
    ::CORBA::Float occ;
    ::CORBA::Float headway;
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
    friend VISostream& _marshal_in(VISostream&, const KPEMCETrafficMeasure&);
    friend VISistream& _marshal_out(VISistream&, KPEMCETrafficMeasure&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPEMCETrafficMeasure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPEMCETrafficMeasure*& _obj);

  };
  typedef KPEMCETrafficMeasure * KPEMCETrafficMeasure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasure;
  extern  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasure_get();

   void _insert_into_any(::CORBA::Any& _a, const KPEMCETrafficMeasure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPEMCETrafficMeasure& _val);

  class  KPEMCETrafficMeasure_var {
  private:
    KPEMCETrafficMeasure_ptr _ptr;
  public:
    KPEMCETrafficMeasure_var() : _ptr((KPEMCETrafficMeasure*)NULL) {}
    KPEMCETrafficMeasure_var(KPEMCETrafficMeasure *_p) : _ptr(_p) {}

    KPEMCETrafficMeasure_var(const KPEMCETrafficMeasure_var& _var) {
      _ptr = _var._ptr ? (new KPEMCETrafficMeasure(*_var._ptr)) : (KPEMCETrafficMeasure*)NULL;
    }

    virtual ~KPEMCETrafficMeasure_var() { delete _ptr; }
    KPEMCETrafficMeasure_var& operator=(KPEMCETrafficMeasure* _p);
    KPEMCETrafficMeasure_var& operator=(const KPEMCETrafficMeasure_var& _var);
    operator KPEMCETrafficMeasure*() const { return _ptr; }

    KPEMCETrafficMeasure* operator->() { return _ptr; }
    const KPEMCETrafficMeasure* operator->() const { return _ptr; }

    operator KPEMCETrafficMeasure&() { return *_ptr; }
    operator const KPEMCETrafficMeasure&() const { return *_ptr; }

    const KPEMCETrafficMeasure& in() const { return *_ptr; }
    KPEMCETrafficMeasure& inout() { return *_ptr; }
    KPEMCETrafficMeasure& out() { return *_ptr; }
    KPEMCETrafficMeasure _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const KPEMCETrafficMeasure_var&);
    friend VISistream& _marshal_out(VISistream&, KPEMCETrafficMeasure_var&);
  };
  typedef KPEMCETrafficMeasure& KPEMCETrafficMeasure_out;
  class  KPEMCETrafficMeasureSeq;
  typedef KPEMCETrafficMeasureSeq* KPEMCETrafficMeasureSeq_ptr;

  class  KPEMCETrafficMeasureSeq : private VISResource {
  private:
    KPEMCETrafficMeasure *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static KPEMCETrafficMeasure *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(KPEMCETrafficMeasure* _data);

    KPEMCETrafficMeasureSeq(::CORBA::ULong _max = 0);
    KPEMCETrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                            KPEMCETrafficMeasure *_data,
                            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    KPEMCETrafficMeasureSeq(const KPEMCETrafficMeasureSeq&);
    virtual ~KPEMCETrafficMeasureSeq();

    KPEMCETrafficMeasureSeq& operator=(const KPEMCETrafficMeasureSeq&);
    KPEMCETrafficMeasureSeq& operator=(const KPEMCETrafficMeasureSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 KPEMCETrafficMeasure *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    KPEMCETrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const KPEMCETrafficMeasure* get_buffer() const;

    KPEMCETrafficMeasure& operator[](::CORBA::ULong _index);
    const KPEMCETrafficMeasure& operator[](::CORBA::ULong _index) const;

    static KPEMCETrafficMeasureSeq *_duplicate(KPEMCETrafficMeasureSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(KPEMCETrafficMeasureSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const KPEMCETrafficMeasureSeq&);
    friend VISistream& _marshal_out(VISistream&, KPEMCETrafficMeasureSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPEMCETrafficMeasureSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPEMCETrafficMeasureSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasureSeq;
  extern  ::CORBA::TypeCode_ptr _tc_KPEMCETrafficMeasureSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const KPEMCETrafficMeasureSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPEMCETrafficMeasureSeq& _val);
  class  KPEMCETrafficMeasureSeq_out;

  class  KPEMCETrafficMeasureSeq_var {
    friend class KPEMCETrafficMeasureSeq_out;
     private:
    KPEMCETrafficMeasureSeq *_ptr;
     public:
    KPEMCETrafficMeasureSeq_var() : _ptr((KPEMCETrafficMeasureSeq*)NULL) {}
    KPEMCETrafficMeasureSeq_var(KPEMCETrafficMeasureSeq *_p) : _ptr(_p) {}
    KPEMCETrafficMeasureSeq_var(const KPEMCETrafficMeasureSeq_var& _var) :_ptr(KPEMCETrafficMeasureSeq::_duplicate(_var._ptr)){}
    virtual ~KPEMCETrafficMeasureSeq_var() { KPEMCETrafficMeasureSeq::_release(_ptr); }
    KPEMCETrafficMeasureSeq_var& operator=(KPEMCETrafficMeasureSeq* _p) {
      KPEMCETrafficMeasureSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    KPEMCETrafficMeasureSeq_var& operator=(const KPEMCETrafficMeasureSeq_var& _var) {
      KPEMCETrafficMeasureSeq::_release(_ptr);
      _ptr = KPEMCETrafficMeasureSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator KPEMCETrafficMeasureSeq*() const { return _ptr; }

    KPEMCETrafficMeasureSeq* operator->() { return _ptr; }
    const KPEMCETrafficMeasureSeq* operator->() const { return _ptr; }

    operator KPEMCETrafficMeasureSeq&() { return *_ptr; }
    operator const KPEMCETrafficMeasureSeq&() const { return *_ptr; }

    const KPEMCETrafficMeasureSeq& in() const { return *_ptr; }
    KPEMCETrafficMeasureSeq& inout() { return *_ptr; }
    KPEMCETrafficMeasureSeq_ptr & out() {
      KPEMCETrafficMeasureSeq::_release(_ptr);
      _ptr = (KPEMCETrafficMeasureSeq *)NULL;
      return _ptr;
    }

    KPEMCETrafficMeasureSeq* _retn() {
      KPEMCETrafficMeasureSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (KPEMCETrafficMeasureSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const KPEMCETrafficMeasureSeq_var&);
    friend VISistream& _marshal_out(VISistream&, KPEMCETrafficMeasureSeq_var&);

    KPEMCETrafficMeasure& operator[](::CORBA::ULong _index);
    const KPEMCETrafficMeasure& operator[](::CORBA::ULong _index) const;

  };
  class  KPEMCETrafficMeasureSeq_out {
    private:
      KPEMCETrafficMeasureSeq_ptr& _ptr;
      static KPEMCETrafficMeasureSeq* _nil() { return (KPEMCETrafficMeasureSeq*)NULL; }

      void operator=(const KPEMCETrafficMeasureSeq_out&);
      void operator=(const KPEMCETrafficMeasureSeq_var&);
    public:
      KPEMCETrafficMeasureSeq_out(const KPEMCETrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
      KPEMCETrafficMeasureSeq_out(KPEMCETrafficMeasureSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      KPEMCETrafficMeasureSeq_out(KPEMCETrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      KPEMCETrafficMeasureSeq_out& operator=(KPEMCETrafficMeasureSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator KPEMCETrafficMeasureSeq_ptr&() { return _ptr; }
      KPEMCETrafficMeasureSeq_ptr& ptr() { return _ptr; }
      KPEMCETrafficMeasureSeq* operator->() { return _ptr; }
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
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasure& v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasure* v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasure*& v);
  void _insert_into_any(::CORBA::Any& a, const KPEMCETrafficMeasure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPEMCETrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasure_var& v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasure_var& v);
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasureSeq& v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasureSeq* v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasureSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const KPEMCETrafficMeasureSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPEMCETrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const KPEMCETrafficMeasureSeq_var& v);
  VISistream& _marshal_out(VISistream& s, KPEMCETrafficMeasureSeq_var& v);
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
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasure*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasureSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasureSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatus_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatus_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatus*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasure* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEEqtStatusSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEMCETrafficMeasureSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatus* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasureSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasureSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEMCETrafficMeasure& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEEqtStatus& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasureSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEEqtStatus& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasureSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEEqtStatusSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEMCETrafficMeasure& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEEqtStatusSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEMCETrafficMeasure& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEMCETrafficMeasure& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEMCETrafficMeasureSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEEqtStatusSeq_var& v) {
  return itransport::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __oi_kpe_data_idl___client
