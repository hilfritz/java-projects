/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_st_data_idl___client
#define __oi_st_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::STTrafficMeasure
  struct  STTrafficMeasure {

    ::CORBA::Long LinkId;
    ::CORBA::LongLong dateTime;
    ::CORBA::Short laneID;
    ::CORBA::UShort averageSpeed;
    ::CORBA::Float averageOccupancy;
    ::CORBA::UShort averageHeadway;
    ::CORBA::UShort totalVolumn;
    ::CORBA::UShort class1Volumn;
    ::CORBA::UShort class2Volumn;
    ::CORBA::UShort class3Volumn;
    ::CORBA::UShort class4Volumn;
    ::CORBA::UShort class5Volumn;
    ::CORBA::String_var tunnelID;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const STTrafficMeasure&);
    friend VISistream& _marshal_out(VISistream&, STTrafficMeasure&);

    friend VISostream& _marshal_in(VISostream& _strm, const STTrafficMeasure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, STTrafficMeasure*& _obj);

  };
  typedef STTrafficMeasure * STTrafficMeasure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_STTrafficMeasure;
  extern  ::CORBA::TypeCode_ptr _tc_STTrafficMeasure_get();

   void _insert_into_any(::CORBA::Any& _a, const STTrafficMeasure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, STTrafficMeasure& _val);

  class  STTrafficMeasure_out;

  class  STTrafficMeasure_var {
    friend class STTrafficMeasure_out;
  private:
    STTrafficMeasure_ptr _ptr;
  public:
    STTrafficMeasure_var() : _ptr((STTrafficMeasure*)NULL) {}
    STTrafficMeasure_var(STTrafficMeasure *_p) : _ptr(_p) {}

    STTrafficMeasure_var(const STTrafficMeasure_var& _var) {
      _ptr = _var._ptr ? (new STTrafficMeasure(*_var._ptr)) : (STTrafficMeasure*)NULL;
    }

    virtual ~STTrafficMeasure_var() { delete _ptr; }
    STTrafficMeasure_var& operator=(STTrafficMeasure* _p);
    STTrafficMeasure_var& operator=(const STTrafficMeasure_var& _var);
    operator STTrafficMeasure*() const { return _ptr; }

    STTrafficMeasure* operator->() { return _ptr; }
    const STTrafficMeasure* operator->() const { return _ptr; }

    operator STTrafficMeasure&() { return *_ptr; }
    operator const STTrafficMeasure&() const { return *_ptr; }

    const STTrafficMeasure& in() const { return *_ptr; }
    STTrafficMeasure& inout() { return *_ptr; }
    STTrafficMeasure_ptr& out() {
      delete _ptr;
      _ptr = (STTrafficMeasure_ptr) NULL;
      return _ptr;
    }

    STTrafficMeasure_ptr _retn() {
      STTrafficMeasure_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (STTrafficMeasure_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const STTrafficMeasure_var&);
    friend VISistream& _marshal_out(VISistream&, STTrafficMeasure_var&);
  };
  class  STTrafficMeasure_out {
    private:
      STTrafficMeasure_ptr& _ptr;
      static STTrafficMeasure* _nil() { return (STTrafficMeasure*)NULL; }

      void operator=(const STTrafficMeasure_out&);
      void operator=(const STTrafficMeasure_var&);
    public:
      STTrafficMeasure_out(const STTrafficMeasure_out& _o) : _ptr(_o._ptr) {}
      STTrafficMeasure_out(STTrafficMeasure_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      STTrafficMeasure_out(STTrafficMeasure_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      STTrafficMeasure_out& operator=(STTrafficMeasure* _p) {
        _ptr = _p;
        return *this;
      }
      operator STTrafficMeasure_ptr&() { return _ptr; }
      STTrafficMeasure_ptr& ptr() { return _ptr; }
      STTrafficMeasure* operator->() { return _ptr; }
  };
  class  STTrafficMeasureSeq;
  typedef STTrafficMeasureSeq* STTrafficMeasureSeq_ptr;

  class  STTrafficMeasureSeq : private VISResource {
  private:
    STTrafficMeasure *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static STTrafficMeasure *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(STTrafficMeasure* _data);

    STTrafficMeasureSeq(::CORBA::ULong _max = 0);
    STTrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                        STTrafficMeasure *_data,
                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
    STTrafficMeasureSeq(const STTrafficMeasureSeq&);
    virtual ~STTrafficMeasureSeq();

    STTrafficMeasureSeq& operator=(const STTrafficMeasureSeq&);
    STTrafficMeasureSeq& operator=(const STTrafficMeasureSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 STTrafficMeasure *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    STTrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const STTrafficMeasure* get_buffer() const;

    STTrafficMeasure& operator[](::CORBA::ULong _index);
    const STTrafficMeasure& operator[](::CORBA::ULong _index) const;

    static STTrafficMeasureSeq *_duplicate(STTrafficMeasureSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(STTrafficMeasureSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const STTrafficMeasureSeq&);
    friend VISistream& _marshal_out(VISistream&, STTrafficMeasureSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const STTrafficMeasureSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, STTrafficMeasureSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_STTrafficMeasureSeq;
  extern  ::CORBA::TypeCode_ptr _tc_STTrafficMeasureSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const STTrafficMeasureSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, STTrafficMeasureSeq& _val);
  class  STTrafficMeasureSeq_out;

  class  STTrafficMeasureSeq_var {
    friend class STTrafficMeasureSeq_out;
     private:
    STTrafficMeasureSeq *_ptr;
     public:
    STTrafficMeasureSeq_var() : _ptr((STTrafficMeasureSeq*)NULL) {}
    STTrafficMeasureSeq_var(STTrafficMeasureSeq *_p) : _ptr(_p) {}
    STTrafficMeasureSeq_var(const STTrafficMeasureSeq_var& _var) :_ptr(STTrafficMeasureSeq::_duplicate(_var._ptr)){}
    virtual ~STTrafficMeasureSeq_var() { STTrafficMeasureSeq::_release(_ptr); }
    STTrafficMeasureSeq_var& operator=(STTrafficMeasureSeq* _p) {
      STTrafficMeasureSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    STTrafficMeasureSeq_var& operator=(const STTrafficMeasureSeq_var& _var) {
      STTrafficMeasureSeq::_release(_ptr);
      _ptr = STTrafficMeasureSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator STTrafficMeasureSeq*() const { return _ptr; }

    STTrafficMeasureSeq* operator->() { return _ptr; }
    const STTrafficMeasureSeq* operator->() const { return _ptr; }

    operator STTrafficMeasureSeq&() { return *_ptr; }
    operator const STTrafficMeasureSeq&() const { return *_ptr; }

    const STTrafficMeasureSeq& in() const { return *_ptr; }
    STTrafficMeasureSeq& inout() { return *_ptr; }
    STTrafficMeasureSeq_ptr & out() {
      STTrafficMeasureSeq::_release(_ptr);
      _ptr = (STTrafficMeasureSeq *)NULL;
      return _ptr;
    }

    STTrafficMeasureSeq* _retn() {
      STTrafficMeasureSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (STTrafficMeasureSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const STTrafficMeasureSeq_var&);
    friend VISistream& _marshal_out(VISistream&, STTrafficMeasureSeq_var&);

    STTrafficMeasure& operator[](::CORBA::ULong _index);
    const STTrafficMeasure& operator[](::CORBA::ULong _index) const;

  };
  class  STTrafficMeasureSeq_out {
    private:
      STTrafficMeasureSeq_ptr& _ptr;
      static STTrafficMeasureSeq* _nil() { return (STTrafficMeasureSeq*)NULL; }

      void operator=(const STTrafficMeasureSeq_out&);
      void operator=(const STTrafficMeasureSeq_var&);
    public:
      STTrafficMeasureSeq_out(const STTrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
      STTrafficMeasureSeq_out(STTrafficMeasureSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      STTrafficMeasureSeq_out(STTrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      STTrafficMeasureSeq_out& operator=(STTrafficMeasureSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator STTrafficMeasureSeq_ptr&() { return _ptr; }
      STTrafficMeasureSeq_ptr& ptr() { return _ptr; }
      STTrafficMeasureSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::STEqtStatus
  struct  STEqtStatus {

    ::CORBA::String_var eqt_id;
    ::CORBA::LongLong detectTime;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const STEqtStatus&);
    friend VISistream& _marshal_out(VISistream&, STEqtStatus&);

    friend VISostream& _marshal_in(VISostream& _strm, const STEqtStatus* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, STEqtStatus*& _obj);

  };
  typedef STEqtStatus * STEqtStatus_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_STEqtStatus;
  extern  ::CORBA::TypeCode_ptr _tc_STEqtStatus_get();

   void _insert_into_any(::CORBA::Any& _a, const STEqtStatus& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, STEqtStatus& _val);

  class  STEqtStatus_out;

  class  STEqtStatus_var {
    friend class STEqtStatus_out;
  private:
    STEqtStatus_ptr _ptr;
  public:
    STEqtStatus_var() : _ptr((STEqtStatus*)NULL) {}
    STEqtStatus_var(STEqtStatus *_p) : _ptr(_p) {}

    STEqtStatus_var(const STEqtStatus_var& _var) {
      _ptr = _var._ptr ? (new STEqtStatus(*_var._ptr)) : (STEqtStatus*)NULL;
    }

    virtual ~STEqtStatus_var() { delete _ptr; }
    STEqtStatus_var& operator=(STEqtStatus* _p);
    STEqtStatus_var& operator=(const STEqtStatus_var& _var);
    operator STEqtStatus*() const { return _ptr; }

    STEqtStatus* operator->() { return _ptr; }
    const STEqtStatus* operator->() const { return _ptr; }

    operator STEqtStatus&() { return *_ptr; }
    operator const STEqtStatus&() const { return *_ptr; }

    const STEqtStatus& in() const { return *_ptr; }
    STEqtStatus& inout() { return *_ptr; }
    STEqtStatus_ptr& out() {
      delete _ptr;
      _ptr = (STEqtStatus_ptr) NULL;
      return _ptr;
    }

    STEqtStatus_ptr _retn() {
      STEqtStatus_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (STEqtStatus_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const STEqtStatus_var&);
    friend VISistream& _marshal_out(VISistream&, STEqtStatus_var&);
  };
  class  STEqtStatus_out {
    private:
      STEqtStatus_ptr& _ptr;
      static STEqtStatus* _nil() { return (STEqtStatus*)NULL; }

      void operator=(const STEqtStatus_out&);
      void operator=(const STEqtStatus_var&);
    public:
      STEqtStatus_out(const STEqtStatus_out& _o) : _ptr(_o._ptr) {}
      STEqtStatus_out(STEqtStatus_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      STEqtStatus_out(STEqtStatus_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      STEqtStatus_out& operator=(STEqtStatus* _p) {
        _ptr = _p;
        return *this;
      }
      operator STEqtStatus_ptr&() { return _ptr; }
      STEqtStatus_ptr& ptr() { return _ptr; }
      STEqtStatus* operator->() { return _ptr; }
  };
  class  STEqtStatusSeq;
  typedef STEqtStatusSeq* STEqtStatusSeq_ptr;

  class  STEqtStatusSeq : private VISResource {
  private:
    STEqtStatus *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static STEqtStatus *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(STEqtStatus* _data);

    STEqtStatusSeq(::CORBA::ULong _max = 0);
    STEqtStatusSeq(::CORBA::ULong max, ::CORBA::ULong length,
                   STEqtStatus *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    STEqtStatusSeq(const STEqtStatusSeq&);
    virtual ~STEqtStatusSeq();

    STEqtStatusSeq& operator=(const STEqtStatusSeq&);
    STEqtStatusSeq& operator=(const STEqtStatusSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, STEqtStatus *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    STEqtStatus *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const STEqtStatus* get_buffer() const;

    STEqtStatus& operator[](::CORBA::ULong _index);
    const STEqtStatus& operator[](::CORBA::ULong _index) const;

    static STEqtStatusSeq *_duplicate(STEqtStatusSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(STEqtStatusSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const STEqtStatusSeq&);
    friend VISistream& _marshal_out(VISistream&, STEqtStatusSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const STEqtStatusSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, STEqtStatusSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_STEqtStatusSeq;
  extern  ::CORBA::TypeCode_ptr _tc_STEqtStatusSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const STEqtStatusSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, STEqtStatusSeq& _val);
  class  STEqtStatusSeq_out;

  class  STEqtStatusSeq_var {
    friend class STEqtStatusSeq_out;
     private:
    STEqtStatusSeq *_ptr;
     public:
    STEqtStatusSeq_var() : _ptr((STEqtStatusSeq*)NULL) {}
    STEqtStatusSeq_var(STEqtStatusSeq *_p) : _ptr(_p) {}
    STEqtStatusSeq_var(const STEqtStatusSeq_var& _var) :_ptr(STEqtStatusSeq::_duplicate(_var._ptr)){}
    virtual ~STEqtStatusSeq_var() { STEqtStatusSeq::_release(_ptr); }
    STEqtStatusSeq_var& operator=(STEqtStatusSeq* _p) {
      STEqtStatusSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    STEqtStatusSeq_var& operator=(const STEqtStatusSeq_var& _var) {
      STEqtStatusSeq::_release(_ptr);
      _ptr = STEqtStatusSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator STEqtStatusSeq*() const { return _ptr; }

    STEqtStatusSeq* operator->() { return _ptr; }
    const STEqtStatusSeq* operator->() const { return _ptr; }

    operator STEqtStatusSeq&() { return *_ptr; }
    operator const STEqtStatusSeq&() const { return *_ptr; }

    const STEqtStatusSeq& in() const { return *_ptr; }
    STEqtStatusSeq& inout() { return *_ptr; }
    STEqtStatusSeq_ptr & out() {
      STEqtStatusSeq::_release(_ptr);
      _ptr = (STEqtStatusSeq *)NULL;
      return _ptr;
    }

    STEqtStatusSeq* _retn() {
      STEqtStatusSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (STEqtStatusSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const STEqtStatusSeq_var&);
    friend VISistream& _marshal_out(VISistream&, STEqtStatusSeq_var&);

    STEqtStatus& operator[](::CORBA::ULong _index);
    const STEqtStatus& operator[](::CORBA::ULong _index) const;

  };
  class  STEqtStatusSeq_out {
    private:
      STEqtStatusSeq_ptr& _ptr;
      static STEqtStatusSeq* _nil() { return (STEqtStatusSeq*)NULL; }

      void operator=(const STEqtStatusSeq_out&);
      void operator=(const STEqtStatusSeq_var&);
    public:
      STEqtStatusSeq_out(const STEqtStatusSeq_out& _o) : _ptr(_o._ptr) {}
      STEqtStatusSeq_out(STEqtStatusSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      STEqtStatusSeq_out(STEqtStatusSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      STEqtStatusSeq_out& operator=(STEqtStatusSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator STEqtStatusSeq_ptr&() { return _ptr; }
      STEqtStatusSeq_ptr& ptr() { return _ptr; }
      STEqtStatusSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Traffic_Alert_ST
  struct  Traffic_Alert_ST {

    ::CORBA::String_var alert_id;
    ::CORBA::String_var userId;
    ::CORBA::LongLong detectDate;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong ackDate;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var laneAffected;
    ::CORBA::String_var alertCode;
    ::CORBA::String_var alertDescription;
    ::CORBA::String_var incidentType;
    ::CORBA::Char qualif;
    ::CORBA::String_var tunnelID;
    ::CORBA::String_var roadName;
    ::CORBA::Float km_mark;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_ST&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_ST&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_ST* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_ST*& _obj);

  };
  typedef Traffic_Alert_ST * Traffic_Alert_ST_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_ST& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_ST& _val);

  class  Traffic_Alert_ST_out;

  class  Traffic_Alert_ST_var {
    friend class Traffic_Alert_ST_out;
  private:
    Traffic_Alert_ST_ptr _ptr;
  public:
    Traffic_Alert_ST_var() : _ptr((Traffic_Alert_ST*)NULL) {}
    Traffic_Alert_ST_var(Traffic_Alert_ST *_p) : _ptr(_p) {}

    Traffic_Alert_ST_var(const Traffic_Alert_ST_var& _var) {
      _ptr = _var._ptr ? (new Traffic_Alert_ST(*_var._ptr)) : (Traffic_Alert_ST*)NULL;
    }

    virtual ~Traffic_Alert_ST_var() { delete _ptr; }
    Traffic_Alert_ST_var& operator=(Traffic_Alert_ST* _p);
    Traffic_Alert_ST_var& operator=(const Traffic_Alert_ST_var& _var);
    operator Traffic_Alert_ST*() const { return _ptr; }

    Traffic_Alert_ST* operator->() { return _ptr; }
    const Traffic_Alert_ST* operator->() const { return _ptr; }

    operator Traffic_Alert_ST&() { return *_ptr; }
    operator const Traffic_Alert_ST&() const { return *_ptr; }

    const Traffic_Alert_ST& in() const { return *_ptr; }
    Traffic_Alert_ST& inout() { return *_ptr; }
    Traffic_Alert_ST_ptr& out() {
      delete _ptr;
      _ptr = (Traffic_Alert_ST_ptr) NULL;
      return _ptr;
    }

    Traffic_Alert_ST_ptr _retn() {
      Traffic_Alert_ST_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Traffic_Alert_ST_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_ST_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_ST_var&);
  };
  class  Traffic_Alert_ST_out {
    private:
      Traffic_Alert_ST_ptr& _ptr;
      static Traffic_Alert_ST* _nil() { return (Traffic_Alert_ST*)NULL; }

      void operator=(const Traffic_Alert_ST_out&);
      void operator=(const Traffic_Alert_ST_var&);
    public:
      Traffic_Alert_ST_out(const Traffic_Alert_ST_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_ST_out(Traffic_Alert_ST_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_ST_out(Traffic_Alert_ST_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_ST_out& operator=(Traffic_Alert_ST* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_ST_ptr&() { return _ptr; }
      Traffic_Alert_ST_ptr& ptr() { return _ptr; }
      Traffic_Alert_ST* operator->() { return _ptr; }
  };
  class  Traffic_Alert_ST_Seq;
  typedef Traffic_Alert_ST_Seq* Traffic_Alert_ST_Seq_ptr;

  class  Traffic_Alert_ST_Seq : private VISResource {
  private:
    Traffic_Alert_ST *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Traffic_Alert_ST *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Traffic_Alert_ST* _data);

    Traffic_Alert_ST_Seq(::CORBA::ULong _max = 0);
    Traffic_Alert_ST_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                         Traffic_Alert_ST *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Traffic_Alert_ST_Seq(const Traffic_Alert_ST_Seq&);
    virtual ~Traffic_Alert_ST_Seq();

    Traffic_Alert_ST_Seq& operator=(const Traffic_Alert_ST_Seq&);
    Traffic_Alert_ST_Seq& operator=(const Traffic_Alert_ST_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Traffic_Alert_ST *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Traffic_Alert_ST *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Traffic_Alert_ST* get_buffer() const;

    Traffic_Alert_ST& operator[](::CORBA::ULong _index);
    const Traffic_Alert_ST& operator[](::CORBA::ULong _index) const;

    static Traffic_Alert_ST_Seq *_duplicate(Traffic_Alert_ST_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Traffic_Alert_ST_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_ST_Seq&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_ST_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_ST_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_ST_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_ST_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_ST_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_ST_Seq& _val);
  class  Traffic_Alert_ST_Seq_out;

  class  Traffic_Alert_ST_Seq_var {
    friend class Traffic_Alert_ST_Seq_out;
     private:
    Traffic_Alert_ST_Seq *_ptr;
     public:
    Traffic_Alert_ST_Seq_var() : _ptr((Traffic_Alert_ST_Seq*)NULL) {}
    Traffic_Alert_ST_Seq_var(Traffic_Alert_ST_Seq *_p) : _ptr(_p) {}
    Traffic_Alert_ST_Seq_var(const Traffic_Alert_ST_Seq_var& _var) :_ptr(Traffic_Alert_ST_Seq::_duplicate(_var._ptr)){}
    virtual ~Traffic_Alert_ST_Seq_var() { Traffic_Alert_ST_Seq::_release(_ptr); }
    Traffic_Alert_ST_Seq_var& operator=(Traffic_Alert_ST_Seq* _p) {
      Traffic_Alert_ST_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Traffic_Alert_ST_Seq_var& operator=(const Traffic_Alert_ST_Seq_var& _var) {
      Traffic_Alert_ST_Seq::_release(_ptr);
      _ptr = Traffic_Alert_ST_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Traffic_Alert_ST_Seq*() const { return _ptr; }

    Traffic_Alert_ST_Seq* operator->() { return _ptr; }
    const Traffic_Alert_ST_Seq* operator->() const { return _ptr; }

    operator Traffic_Alert_ST_Seq&() { return *_ptr; }
    operator const Traffic_Alert_ST_Seq&() const { return *_ptr; }

    const Traffic_Alert_ST_Seq& in() const { return *_ptr; }
    Traffic_Alert_ST_Seq& inout() { return *_ptr; }
    Traffic_Alert_ST_Seq_ptr & out() {
      Traffic_Alert_ST_Seq::_release(_ptr);
      _ptr = (Traffic_Alert_ST_Seq *)NULL;
      return _ptr;
    }

    Traffic_Alert_ST_Seq* _retn() {
      Traffic_Alert_ST_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Traffic_Alert_ST_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_ST_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_ST_Seq_var&);

    Traffic_Alert_ST& operator[](::CORBA::ULong _index);
    const Traffic_Alert_ST& operator[](::CORBA::ULong _index) const;

  };
  class  Traffic_Alert_ST_Seq_out {
    private:
      Traffic_Alert_ST_Seq_ptr& _ptr;
      static Traffic_Alert_ST_Seq* _nil() { return (Traffic_Alert_ST_Seq*)NULL; }

      void operator=(const Traffic_Alert_ST_Seq_out&);
      void operator=(const Traffic_Alert_ST_Seq_var&);
    public:
      Traffic_Alert_ST_Seq_out(const Traffic_Alert_ST_Seq_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_ST_Seq_out(Traffic_Alert_ST_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_ST_Seq_out(Traffic_Alert_ST_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_ST_Seq_out& operator=(Traffic_Alert_ST_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_ST_Seq_ptr&() { return _ptr; }
      Traffic_Alert_ST_Seq_ptr& ptr() { return _ptr; }
      Traffic_Alert_ST_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Tech_Alarm_ST
  struct  Tech_Alarm_ST {

    ::CORBA::String_var alarm_id;
    ::CORBA::String_var userId;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong detectDate;
    ::CORBA::LongLong ackDate;
    ::CORBA::LongLong clearDate;
    ::CORBA::String_var status;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var alarmCode;
    ::CORBA::String_var failure_class;
    ::CORBA::String_var problem_code;
    ::CORBA::String_var freeText;
    ::CORBA::String_var desc;
    ::CORBA::String_var UMH_send_flag;
    ::CORBA::LongLong report_time;
    ::CORBA::Octet work_order_priority;
    ::CORBA::String_var reported_failure_class;
    ::CORBA::String_var remarks;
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
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ST&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ST&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_ST* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_ST*& _obj);

  };
  typedef Tech_Alarm_ST * Tech_Alarm_ST_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_ST& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_ST& _val);

  class  Tech_Alarm_ST_out;

  class  Tech_Alarm_ST_var {
    friend class Tech_Alarm_ST_out;
  private:
    Tech_Alarm_ST_ptr _ptr;
  public:
    Tech_Alarm_ST_var() : _ptr((Tech_Alarm_ST*)NULL) {}
    Tech_Alarm_ST_var(Tech_Alarm_ST *_p) : _ptr(_p) {}

    Tech_Alarm_ST_var(const Tech_Alarm_ST_var& _var) {
      _ptr = _var._ptr ? (new Tech_Alarm_ST(*_var._ptr)) : (Tech_Alarm_ST*)NULL;
    }

    virtual ~Tech_Alarm_ST_var() { delete _ptr; }
    Tech_Alarm_ST_var& operator=(Tech_Alarm_ST* _p);
    Tech_Alarm_ST_var& operator=(const Tech_Alarm_ST_var& _var);
    operator Tech_Alarm_ST*() const { return _ptr; }

    Tech_Alarm_ST* operator->() { return _ptr; }
    const Tech_Alarm_ST* operator->() const { return _ptr; }

    operator Tech_Alarm_ST&() { return *_ptr; }
    operator const Tech_Alarm_ST&() const { return *_ptr; }

    const Tech_Alarm_ST& in() const { return *_ptr; }
    Tech_Alarm_ST& inout() { return *_ptr; }
    Tech_Alarm_ST_ptr& out() {
      delete _ptr;
      _ptr = (Tech_Alarm_ST_ptr) NULL;
      return _ptr;
    }

    Tech_Alarm_ST_ptr _retn() {
      Tech_Alarm_ST_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Tech_Alarm_ST_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ST_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ST_var&);
  };
  class  Tech_Alarm_ST_out {
    private:
      Tech_Alarm_ST_ptr& _ptr;
      static Tech_Alarm_ST* _nil() { return (Tech_Alarm_ST*)NULL; }

      void operator=(const Tech_Alarm_ST_out&);
      void operator=(const Tech_Alarm_ST_var&);
    public:
      Tech_Alarm_ST_out(const Tech_Alarm_ST_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_ST_out(Tech_Alarm_ST_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_ST_out(Tech_Alarm_ST_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_ST_out& operator=(Tech_Alarm_ST* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_ST_ptr&() { return _ptr; }
      Tech_Alarm_ST_ptr& ptr() { return _ptr; }
      Tech_Alarm_ST* operator->() { return _ptr; }
  };
  class  Tech_Alarm_ST_Seq;
  typedef Tech_Alarm_ST_Seq* Tech_Alarm_ST_Seq_ptr;

  class  Tech_Alarm_ST_Seq : private VISResource {
  private:
    Tech_Alarm_ST *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Tech_Alarm_ST *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Tech_Alarm_ST* _data);

    Tech_Alarm_ST_Seq(::CORBA::ULong _max = 0);
    Tech_Alarm_ST_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                      Tech_Alarm_ST *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Tech_Alarm_ST_Seq(const Tech_Alarm_ST_Seq&);
    virtual ~Tech_Alarm_ST_Seq();

    Tech_Alarm_ST_Seq& operator=(const Tech_Alarm_ST_Seq&);
    Tech_Alarm_ST_Seq& operator=(const Tech_Alarm_ST_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Tech_Alarm_ST *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Tech_Alarm_ST *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Tech_Alarm_ST* get_buffer() const;

    Tech_Alarm_ST& operator[](::CORBA::ULong _index);
    const Tech_Alarm_ST& operator[](::CORBA::ULong _index) const;

    static Tech_Alarm_ST_Seq *_duplicate(Tech_Alarm_ST_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Tech_Alarm_ST_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ST_Seq&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ST_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_ST_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_ST_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ST_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_ST_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_ST_Seq& _val);
  class  Tech_Alarm_ST_Seq_out;

  class  Tech_Alarm_ST_Seq_var {
    friend class Tech_Alarm_ST_Seq_out;
     private:
    Tech_Alarm_ST_Seq *_ptr;
     public:
    Tech_Alarm_ST_Seq_var() : _ptr((Tech_Alarm_ST_Seq*)NULL) {}
    Tech_Alarm_ST_Seq_var(Tech_Alarm_ST_Seq *_p) : _ptr(_p) {}
    Tech_Alarm_ST_Seq_var(const Tech_Alarm_ST_Seq_var& _var) :_ptr(Tech_Alarm_ST_Seq::_duplicate(_var._ptr)){}
    virtual ~Tech_Alarm_ST_Seq_var() { Tech_Alarm_ST_Seq::_release(_ptr); }
    Tech_Alarm_ST_Seq_var& operator=(Tech_Alarm_ST_Seq* _p) {
      Tech_Alarm_ST_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Tech_Alarm_ST_Seq_var& operator=(const Tech_Alarm_ST_Seq_var& _var) {
      Tech_Alarm_ST_Seq::_release(_ptr);
      _ptr = Tech_Alarm_ST_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Tech_Alarm_ST_Seq*() const { return _ptr; }

    Tech_Alarm_ST_Seq* operator->() { return _ptr; }
    const Tech_Alarm_ST_Seq* operator->() const { return _ptr; }

    operator Tech_Alarm_ST_Seq&() { return *_ptr; }
    operator const Tech_Alarm_ST_Seq&() const { return *_ptr; }

    const Tech_Alarm_ST_Seq& in() const { return *_ptr; }
    Tech_Alarm_ST_Seq& inout() { return *_ptr; }
    Tech_Alarm_ST_Seq_ptr & out() {
      Tech_Alarm_ST_Seq::_release(_ptr);
      _ptr = (Tech_Alarm_ST_Seq *)NULL;
      return _ptr;
    }

    Tech_Alarm_ST_Seq* _retn() {
      Tech_Alarm_ST_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Tech_Alarm_ST_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ST_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ST_Seq_var&);

    Tech_Alarm_ST& operator[](::CORBA::ULong _index);
    const Tech_Alarm_ST& operator[](::CORBA::ULong _index) const;

  };
  class  Tech_Alarm_ST_Seq_out {
    private:
      Tech_Alarm_ST_Seq_ptr& _ptr;
      static Tech_Alarm_ST_Seq* _nil() { return (Tech_Alarm_ST_Seq*)NULL; }

      void operator=(const Tech_Alarm_ST_Seq_out&);
      void operator=(const Tech_Alarm_ST_Seq_var&);
    public:
      Tech_Alarm_ST_Seq_out(const Tech_Alarm_ST_Seq_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_ST_Seq_out(Tech_Alarm_ST_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_ST_Seq_out(Tech_Alarm_ST_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_ST_Seq_out& operator=(Tech_Alarm_ST_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_ST_Seq_ptr&() { return _ptr; }
      Tech_Alarm_ST_Seq_ptr& ptr() { return _ptr; }
      Tech_Alarm_ST_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Reading_Alarm_ST
  struct  Reading_Alarm_ST {

    ::CORBA::String_var alarm_id;
    ::CORBA::LongLong detectDate;
    ::CORBA::LongLong ackTime;
    ::CORBA::LongLong clearTime;
    ::CORBA::String_var userId;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var alarmCode;
    ::CORBA::String_var freeText;
    ::CORBA::String_var status;
    ::CORBA::String_var alarm_description;
    ::CORBA::String_var tunnelID;
    ::CORBA::Octet zoneId;
    ::CORBA::String_var UMH_send_flag;
    ::CORBA::LongLong report_time;
    ::CORBA::Octet work_order_priority;
    ::CORBA::String_var reported_failure_class;
    ::CORBA::String_var remarks;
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
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_ST&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_ST&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm_ST* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm_ST*& _obj);

  };
  typedef Reading_Alarm_ST * Reading_Alarm_ST_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm_ST& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm_ST& _val);

  class  Reading_Alarm_ST_out;

  class  Reading_Alarm_ST_var {
    friend class Reading_Alarm_ST_out;
  private:
    Reading_Alarm_ST_ptr _ptr;
  public:
    Reading_Alarm_ST_var() : _ptr((Reading_Alarm_ST*)NULL) {}
    Reading_Alarm_ST_var(Reading_Alarm_ST *_p) : _ptr(_p) {}

    Reading_Alarm_ST_var(const Reading_Alarm_ST_var& _var) {
      _ptr = _var._ptr ? (new Reading_Alarm_ST(*_var._ptr)) : (Reading_Alarm_ST*)NULL;
    }

    virtual ~Reading_Alarm_ST_var() { delete _ptr; }
    Reading_Alarm_ST_var& operator=(Reading_Alarm_ST* _p);
    Reading_Alarm_ST_var& operator=(const Reading_Alarm_ST_var& _var);
    operator Reading_Alarm_ST*() const { return _ptr; }

    Reading_Alarm_ST* operator->() { return _ptr; }
    const Reading_Alarm_ST* operator->() const { return _ptr; }

    operator Reading_Alarm_ST&() { return *_ptr; }
    operator const Reading_Alarm_ST&() const { return *_ptr; }

    const Reading_Alarm_ST& in() const { return *_ptr; }
    Reading_Alarm_ST& inout() { return *_ptr; }
    Reading_Alarm_ST_ptr& out() {
      delete _ptr;
      _ptr = (Reading_Alarm_ST_ptr) NULL;
      return _ptr;
    }

    Reading_Alarm_ST_ptr _retn() {
      Reading_Alarm_ST_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Reading_Alarm_ST_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_ST_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_ST_var&);
  };
  class  Reading_Alarm_ST_out {
    private:
      Reading_Alarm_ST_ptr& _ptr;
      static Reading_Alarm_ST* _nil() { return (Reading_Alarm_ST*)NULL; }

      void operator=(const Reading_Alarm_ST_out&);
      void operator=(const Reading_Alarm_ST_var&);
    public:
      Reading_Alarm_ST_out(const Reading_Alarm_ST_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_ST_out(Reading_Alarm_ST_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_ST_out(Reading_Alarm_ST_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_ST_out& operator=(Reading_Alarm_ST* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_ST_ptr&() { return _ptr; }
      Reading_Alarm_ST_ptr& ptr() { return _ptr; }
      Reading_Alarm_ST* operator->() { return _ptr; }
  };
  class  Reading_Alarm_ST_Seq;
  typedef Reading_Alarm_ST_Seq* Reading_Alarm_ST_Seq_ptr;

  class  Reading_Alarm_ST_Seq : private VISResource {
  private:
    Reading_Alarm_ST *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Reading_Alarm_ST *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Reading_Alarm_ST* _data);

    Reading_Alarm_ST_Seq(::CORBA::ULong _max = 0);
    Reading_Alarm_ST_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                         Reading_Alarm_ST *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Reading_Alarm_ST_Seq(const Reading_Alarm_ST_Seq&);
    virtual ~Reading_Alarm_ST_Seq();

    Reading_Alarm_ST_Seq& operator=(const Reading_Alarm_ST_Seq&);
    Reading_Alarm_ST_Seq& operator=(const Reading_Alarm_ST_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Reading_Alarm_ST *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Reading_Alarm_ST *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Reading_Alarm_ST* get_buffer() const;

    Reading_Alarm_ST& operator[](::CORBA::ULong _index);
    const Reading_Alarm_ST& operator[](::CORBA::ULong _index) const;

    static Reading_Alarm_ST_Seq *_duplicate(Reading_Alarm_ST_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Reading_Alarm_ST_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_ST_Seq&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_ST_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm_ST_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm_ST_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_ST_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm_ST_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm_ST_Seq& _val);
  class  Reading_Alarm_ST_Seq_out;

  class  Reading_Alarm_ST_Seq_var {
    friend class Reading_Alarm_ST_Seq_out;
     private:
    Reading_Alarm_ST_Seq *_ptr;
     public:
    Reading_Alarm_ST_Seq_var() : _ptr((Reading_Alarm_ST_Seq*)NULL) {}
    Reading_Alarm_ST_Seq_var(Reading_Alarm_ST_Seq *_p) : _ptr(_p) {}
    Reading_Alarm_ST_Seq_var(const Reading_Alarm_ST_Seq_var& _var) :_ptr(Reading_Alarm_ST_Seq::_duplicate(_var._ptr)){}
    virtual ~Reading_Alarm_ST_Seq_var() { Reading_Alarm_ST_Seq::_release(_ptr); }
    Reading_Alarm_ST_Seq_var& operator=(Reading_Alarm_ST_Seq* _p) {
      Reading_Alarm_ST_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Reading_Alarm_ST_Seq_var& operator=(const Reading_Alarm_ST_Seq_var& _var) {
      Reading_Alarm_ST_Seq::_release(_ptr);
      _ptr = Reading_Alarm_ST_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Reading_Alarm_ST_Seq*() const { return _ptr; }

    Reading_Alarm_ST_Seq* operator->() { return _ptr; }
    const Reading_Alarm_ST_Seq* operator->() const { return _ptr; }

    operator Reading_Alarm_ST_Seq&() { return *_ptr; }
    operator const Reading_Alarm_ST_Seq&() const { return *_ptr; }

    const Reading_Alarm_ST_Seq& in() const { return *_ptr; }
    Reading_Alarm_ST_Seq& inout() { return *_ptr; }
    Reading_Alarm_ST_Seq_ptr & out() {
      Reading_Alarm_ST_Seq::_release(_ptr);
      _ptr = (Reading_Alarm_ST_Seq *)NULL;
      return _ptr;
    }

    Reading_Alarm_ST_Seq* _retn() {
      Reading_Alarm_ST_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Reading_Alarm_ST_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_ST_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_ST_Seq_var&);

    Reading_Alarm_ST& operator[](::CORBA::ULong _index);
    const Reading_Alarm_ST& operator[](::CORBA::ULong _index) const;

  };
  class  Reading_Alarm_ST_Seq_out {
    private:
      Reading_Alarm_ST_Seq_ptr& _ptr;
      static Reading_Alarm_ST_Seq* _nil() { return (Reading_Alarm_ST_Seq*)NULL; }

      void operator=(const Reading_Alarm_ST_Seq_out&);
      void operator=(const Reading_Alarm_ST_Seq_var&);
    public:
      Reading_Alarm_ST_Seq_out(const Reading_Alarm_ST_Seq_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_ST_Seq_out(Reading_Alarm_ST_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_ST_Seq_out(Reading_Alarm_ST_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_ST_Seq_out& operator=(Reading_Alarm_ST_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_ST_Seq_ptr&() { return _ptr; }
      Reading_Alarm_ST_Seq_ptr& ptr() { return _ptr; }
      Reading_Alarm_ST_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::RemoteCtrlData_ST
  struct  RemoteCtrlData_ST {

    ::CORBA::String_var equipType;
    ::CORBA::String_var equipID;
    ::CORBA::String_var cmdCode;
    ::CORBA::String_var cmdValue;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const RemoteCtrlData_ST&);
    friend VISistream& _marshal_out(VISistream&, RemoteCtrlData_ST&);

    friend VISostream& _marshal_in(VISostream& _strm, const RemoteCtrlData_ST* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, RemoteCtrlData_ST*& _obj);

  };
  typedef RemoteCtrlData_ST * RemoteCtrlData_ST_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST;
  extern  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST_get();

   void _insert_into_any(::CORBA::Any& _a, const RemoteCtrlData_ST& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, RemoteCtrlData_ST& _val);

  class  RemoteCtrlData_ST_out;

  class  RemoteCtrlData_ST_var {
    friend class RemoteCtrlData_ST_out;
  private:
    RemoteCtrlData_ST_ptr _ptr;
  public:
    RemoteCtrlData_ST_var() : _ptr((RemoteCtrlData_ST*)NULL) {}
    RemoteCtrlData_ST_var(RemoteCtrlData_ST *_p) : _ptr(_p) {}

    RemoteCtrlData_ST_var(const RemoteCtrlData_ST_var& _var) {
      _ptr = _var._ptr ? (new RemoteCtrlData_ST(*_var._ptr)) : (RemoteCtrlData_ST*)NULL;
    }

    virtual ~RemoteCtrlData_ST_var() { delete _ptr; }
    RemoteCtrlData_ST_var& operator=(RemoteCtrlData_ST* _p);
    RemoteCtrlData_ST_var& operator=(const RemoteCtrlData_ST_var& _var);
    operator RemoteCtrlData_ST*() const { return _ptr; }

    RemoteCtrlData_ST* operator->() { return _ptr; }
    const RemoteCtrlData_ST* operator->() const { return _ptr; }

    operator RemoteCtrlData_ST&() { return *_ptr; }
    operator const RemoteCtrlData_ST&() const { return *_ptr; }

    const RemoteCtrlData_ST& in() const { return *_ptr; }
    RemoteCtrlData_ST& inout() { return *_ptr; }
    RemoteCtrlData_ST_ptr& out() {
      delete _ptr;
      _ptr = (RemoteCtrlData_ST_ptr) NULL;
      return _ptr;
    }

    RemoteCtrlData_ST_ptr _retn() {
      RemoteCtrlData_ST_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (RemoteCtrlData_ST_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const RemoteCtrlData_ST_var&);
    friend VISistream& _marshal_out(VISistream&, RemoteCtrlData_ST_var&);
  };
  class  RemoteCtrlData_ST_out {
    private:
      RemoteCtrlData_ST_ptr& _ptr;
      static RemoteCtrlData_ST* _nil() { return (RemoteCtrlData_ST*)NULL; }

      void operator=(const RemoteCtrlData_ST_out&);
      void operator=(const RemoteCtrlData_ST_var&);
    public:
      RemoteCtrlData_ST_out(const RemoteCtrlData_ST_out& _o) : _ptr(_o._ptr) {}
      RemoteCtrlData_ST_out(RemoteCtrlData_ST_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      RemoteCtrlData_ST_out(RemoteCtrlData_ST_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      RemoteCtrlData_ST_out& operator=(RemoteCtrlData_ST* _p) {
        _ptr = _p;
        return *this;
      }
      operator RemoteCtrlData_ST_ptr&() { return _ptr; }
      RemoteCtrlData_ST_ptr& ptr() { return _ptr; }
      RemoteCtrlData_ST* operator->() { return _ptr; }
  };
  class  RemoteCtrlData_ST_Seq;
  typedef RemoteCtrlData_ST_Seq* RemoteCtrlData_ST_Seq_ptr;

  class  RemoteCtrlData_ST_Seq : private VISResource {
  private:
    RemoteCtrlData_ST *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static RemoteCtrlData_ST *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(RemoteCtrlData_ST* _data);

    RemoteCtrlData_ST_Seq(::CORBA::ULong _max = 0);
    RemoteCtrlData_ST_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                          RemoteCtrlData_ST *_data,
                          ::CORBA::Boolean release = (::CORBA::Boolean)0);
    RemoteCtrlData_ST_Seq(const RemoteCtrlData_ST_Seq&);
    virtual ~RemoteCtrlData_ST_Seq();

    RemoteCtrlData_ST_Seq& operator=(const RemoteCtrlData_ST_Seq&);
    RemoteCtrlData_ST_Seq& operator=(const RemoteCtrlData_ST_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 RemoteCtrlData_ST *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    RemoteCtrlData_ST *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const RemoteCtrlData_ST* get_buffer() const;

    RemoteCtrlData_ST& operator[](::CORBA::ULong _index);
    const RemoteCtrlData_ST& operator[](::CORBA::ULong _index) const;

    static RemoteCtrlData_ST_Seq *_duplicate(RemoteCtrlData_ST_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(RemoteCtrlData_ST_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const RemoteCtrlData_ST_Seq&);
    friend VISistream& _marshal_out(VISistream&, RemoteCtrlData_ST_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const RemoteCtrlData_ST_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, RemoteCtrlData_ST_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_RemoteCtrlData_ST_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const RemoteCtrlData_ST_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, RemoteCtrlData_ST_Seq& _val);
  class  RemoteCtrlData_ST_Seq_out;

  class  RemoteCtrlData_ST_Seq_var {
    friend class RemoteCtrlData_ST_Seq_out;
     private:
    RemoteCtrlData_ST_Seq *_ptr;
     public:
    RemoteCtrlData_ST_Seq_var() : _ptr((RemoteCtrlData_ST_Seq*)NULL) {}
    RemoteCtrlData_ST_Seq_var(RemoteCtrlData_ST_Seq *_p) : _ptr(_p) {}
    RemoteCtrlData_ST_Seq_var(const RemoteCtrlData_ST_Seq_var& _var) :_ptr(RemoteCtrlData_ST_Seq::_duplicate(_var._ptr)){}
    virtual ~RemoteCtrlData_ST_Seq_var() { RemoteCtrlData_ST_Seq::_release(_ptr); }
    RemoteCtrlData_ST_Seq_var& operator=(RemoteCtrlData_ST_Seq* _p) {
      RemoteCtrlData_ST_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    RemoteCtrlData_ST_Seq_var& operator=(const RemoteCtrlData_ST_Seq_var& _var) {
      RemoteCtrlData_ST_Seq::_release(_ptr);
      _ptr = RemoteCtrlData_ST_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator RemoteCtrlData_ST_Seq*() const { return _ptr; }

    RemoteCtrlData_ST_Seq* operator->() { return _ptr; }
    const RemoteCtrlData_ST_Seq* operator->() const { return _ptr; }

    operator RemoteCtrlData_ST_Seq&() { return *_ptr; }
    operator const RemoteCtrlData_ST_Seq&() const { return *_ptr; }

    const RemoteCtrlData_ST_Seq& in() const { return *_ptr; }
    RemoteCtrlData_ST_Seq& inout() { return *_ptr; }
    RemoteCtrlData_ST_Seq_ptr & out() {
      RemoteCtrlData_ST_Seq::_release(_ptr);
      _ptr = (RemoteCtrlData_ST_Seq *)NULL;
      return _ptr;
    }

    RemoteCtrlData_ST_Seq* _retn() {
      RemoteCtrlData_ST_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (RemoteCtrlData_ST_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const RemoteCtrlData_ST_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, RemoteCtrlData_ST_Seq_var&);

    RemoteCtrlData_ST& operator[](::CORBA::ULong _index);
    const RemoteCtrlData_ST& operator[](::CORBA::ULong _index) const;

  };
  class  RemoteCtrlData_ST_Seq_out {
    private:
      RemoteCtrlData_ST_Seq_ptr& _ptr;
      static RemoteCtrlData_ST_Seq* _nil() { return (RemoteCtrlData_ST_Seq*)NULL; }

      void operator=(const RemoteCtrlData_ST_Seq_out&);
      void operator=(const RemoteCtrlData_ST_Seq_var&);
    public:
      RemoteCtrlData_ST_Seq_out(const RemoteCtrlData_ST_Seq_out& _o) : _ptr(_o._ptr) {}
      RemoteCtrlData_ST_Seq_out(RemoteCtrlData_ST_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      RemoteCtrlData_ST_Seq_out(RemoteCtrlData_ST_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      RemoteCtrlData_ST_Seq_out& operator=(RemoteCtrlData_ST_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator RemoteCtrlData_ST_Seq_ptr&() { return _ptr; }
      RemoteCtrlData_ST_Seq_ptr& ptr() { return _ptr; }
      RemoteCtrlData_ST_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::ActionPlan_ST
  struct  ActionPlan_ST {

    ::CORBA::String_var stIncidentID;
    ::CORBA::Short PlanID;
    RemoteCtrlData_ST_Seq cmdlist;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const ActionPlan_ST&);
    friend VISistream& _marshal_out(VISistream&, ActionPlan_ST&);

    friend VISostream& _marshal_in(VISostream& _strm, const ActionPlan_ST* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ActionPlan_ST*& _obj);

  };
  typedef ActionPlan_ST * ActionPlan_ST_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_ActionPlan_ST;
  extern  ::CORBA::TypeCode_ptr _tc_ActionPlan_ST_get();

   void _insert_into_any(::CORBA::Any& _a, const ActionPlan_ST& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ActionPlan_ST& _val);

  class  ActionPlan_ST_out;

  class  ActionPlan_ST_var {
    friend class ActionPlan_ST_out;
  private:
    ActionPlan_ST_ptr _ptr;
  public:
    ActionPlan_ST_var() : _ptr((ActionPlan_ST*)NULL) {}
    ActionPlan_ST_var(ActionPlan_ST *_p) : _ptr(_p) {}

    ActionPlan_ST_var(const ActionPlan_ST_var& _var) {
      _ptr = _var._ptr ? (new ActionPlan_ST(*_var._ptr)) : (ActionPlan_ST*)NULL;
    }

    virtual ~ActionPlan_ST_var() { delete _ptr; }
    ActionPlan_ST_var& operator=(ActionPlan_ST* _p);
    ActionPlan_ST_var& operator=(const ActionPlan_ST_var& _var);
    operator ActionPlan_ST*() const { return _ptr; }

    ActionPlan_ST* operator->() { return _ptr; }
    const ActionPlan_ST* operator->() const { return _ptr; }

    operator ActionPlan_ST&() { return *_ptr; }
    operator const ActionPlan_ST&() const { return *_ptr; }

    const ActionPlan_ST& in() const { return *_ptr; }
    ActionPlan_ST& inout() { return *_ptr; }
    ActionPlan_ST_ptr& out() {
      delete _ptr;
      _ptr = (ActionPlan_ST_ptr) NULL;
      return _ptr;
    }

    ActionPlan_ST_ptr _retn() {
      ActionPlan_ST_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (ActionPlan_ST_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ActionPlan_ST_var&);
    friend VISistream& _marshal_out(VISistream&, ActionPlan_ST_var&);
  };
  class  ActionPlan_ST_out {
    private:
      ActionPlan_ST_ptr& _ptr;
      static ActionPlan_ST* _nil() { return (ActionPlan_ST*)NULL; }

      void operator=(const ActionPlan_ST_out&);
      void operator=(const ActionPlan_ST_var&);
    public:
      ActionPlan_ST_out(const ActionPlan_ST_out& _o) : _ptr(_o._ptr) {}
      ActionPlan_ST_out(ActionPlan_ST_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ActionPlan_ST_out(ActionPlan_ST_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ActionPlan_ST_out& operator=(ActionPlan_ST* _p) {
        _ptr = _p;
        return *this;
      }
      operator ActionPlan_ST_ptr&() { return _ptr; }
      ActionPlan_ST_ptr& ptr() { return _ptr; }
      ActionPlan_ST* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_BVMS
  struct  T_BVMS {

    ::CORBA::Long Expway_Code;
    ::CORBA::Long Category_Label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long Seq_No;
    ::CORBA::String_var Page_Flag;
    ::CORBA::String_var Page_Msg;
    ::CORBA::String_var Flash_Mode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_BVMS&);
    friend VISistream& _marshal_out(VISistream&, T_BVMS&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_BVMS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_BVMS*& _obj);

  };
  typedef T_BVMS * T_BVMS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_BVMS;
  extern  ::CORBA::TypeCode_ptr _tc_T_BVMS_get();

   void _insert_into_any(::CORBA::Any& _a, const T_BVMS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_BVMS& _val);

  class  T_BVMS_out;

  class  T_BVMS_var {
    friend class T_BVMS_out;
  private:
    T_BVMS_ptr _ptr;
  public:
    T_BVMS_var() : _ptr((T_BVMS*)NULL) {}
    T_BVMS_var(T_BVMS *_p) : _ptr(_p) {}

    T_BVMS_var(const T_BVMS_var& _var) {
      _ptr = _var._ptr ? (new T_BVMS(*_var._ptr)) : (T_BVMS*)NULL;
    }

    virtual ~T_BVMS_var() { delete _ptr; }
    T_BVMS_var& operator=(T_BVMS* _p);
    T_BVMS_var& operator=(const T_BVMS_var& _var);
    operator T_BVMS*() const { return _ptr; }

    T_BVMS* operator->() { return _ptr; }
    const T_BVMS* operator->() const { return _ptr; }

    operator T_BVMS&() { return *_ptr; }
    operator const T_BVMS&() const { return *_ptr; }

    const T_BVMS& in() const { return *_ptr; }
    T_BVMS& inout() { return *_ptr; }
    T_BVMS_ptr& out() {
      delete _ptr;
      _ptr = (T_BVMS_ptr) NULL;
      return _ptr;
    }

    T_BVMS_ptr _retn() {
      T_BVMS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_BVMS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_BVMS_var&);
    friend VISistream& _marshal_out(VISistream&, T_BVMS_var&);
  };
  class  T_BVMS_out {
    private:
      T_BVMS_ptr& _ptr;
      static T_BVMS* _nil() { return (T_BVMS*)NULL; }

      void operator=(const T_BVMS_out&);
      void operator=(const T_BVMS_var&);
    public:
      T_BVMS_out(const T_BVMS_out& _o) : _ptr(_o._ptr) {}
      T_BVMS_out(T_BVMS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_BVMS_out(T_BVMS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_BVMS_out& operator=(T_BVMS* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_BVMS_ptr&() { return _ptr; }
      T_BVMS_ptr& ptr() { return _ptr; }
      T_BVMS* operator->() { return _ptr; }
  };
  class  T_BVMS_Seq;
  typedef T_BVMS_Seq* T_BVMS_Seq_ptr;

  class  T_BVMS_Seq : private VISResource {
  private:
    T_BVMS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_BVMS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_BVMS* _data);

    T_BVMS_Seq(::CORBA::ULong _max = 0);
    T_BVMS_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_BVMS *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_BVMS_Seq(const T_BVMS_Seq&);
    virtual ~T_BVMS_Seq();

    T_BVMS_Seq& operator=(const T_BVMS_Seq&);
    T_BVMS_Seq& operator=(const T_BVMS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_BVMS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_BVMS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_BVMS* get_buffer() const;

    T_BVMS& operator[](::CORBA::ULong _index);
    const T_BVMS& operator[](::CORBA::ULong _index) const;

    static T_BVMS_Seq *_duplicate(T_BVMS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_BVMS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_BVMS_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_BVMS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_BVMS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_BVMS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_BVMS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_BVMS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_BVMS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_BVMS_Seq& _val);
  class  T_BVMS_Seq_out;

  class  T_BVMS_Seq_var {
    friend class T_BVMS_Seq_out;
     private:
    T_BVMS_Seq *_ptr;
     public:
    T_BVMS_Seq_var() : _ptr((T_BVMS_Seq*)NULL) {}
    T_BVMS_Seq_var(T_BVMS_Seq *_p) : _ptr(_p) {}
    T_BVMS_Seq_var(const T_BVMS_Seq_var& _var) :_ptr(T_BVMS_Seq::_duplicate(_var._ptr)){}
    virtual ~T_BVMS_Seq_var() { T_BVMS_Seq::_release(_ptr); }
    T_BVMS_Seq_var& operator=(T_BVMS_Seq* _p) {
      T_BVMS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_BVMS_Seq_var& operator=(const T_BVMS_Seq_var& _var) {
      T_BVMS_Seq::_release(_ptr);
      _ptr = T_BVMS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_BVMS_Seq*() const { return _ptr; }

    T_BVMS_Seq* operator->() { return _ptr; }
    const T_BVMS_Seq* operator->() const { return _ptr; }

    operator T_BVMS_Seq&() { return *_ptr; }
    operator const T_BVMS_Seq&() const { return *_ptr; }

    const T_BVMS_Seq& in() const { return *_ptr; }
    T_BVMS_Seq& inout() { return *_ptr; }
    T_BVMS_Seq_ptr & out() {
      T_BVMS_Seq::_release(_ptr);
      _ptr = (T_BVMS_Seq *)NULL;
      return _ptr;
    }

    T_BVMS_Seq* _retn() {
      T_BVMS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_BVMS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_BVMS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_BVMS_Seq_var&);

    T_BVMS& operator[](::CORBA::ULong _index);
    const T_BVMS& operator[](::CORBA::ULong _index) const;

  };
  class  T_BVMS_Seq_out {
    private:
      T_BVMS_Seq_ptr& _ptr;
      static T_BVMS_Seq* _nil() { return (T_BVMS_Seq*)NULL; }

      void operator=(const T_BVMS_Seq_out&);
      void operator=(const T_BVMS_Seq_var&);
    public:
      T_BVMS_Seq_out(const T_BVMS_Seq_out& _o) : _ptr(_o._ptr) {}
      T_BVMS_Seq_out(T_BVMS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_BVMS_Seq_out(T_BVMS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_BVMS_Seq_out& operator=(T_BVMS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_BVMS_Seq_ptr&() { return _ptr; }
      T_BVMS_Seq_ptr& ptr() { return _ptr; }
      T_BVMS_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_SVMS
  struct  T_SVMS {

    ::CORBA::Long Expway_Code;
    ::CORBA::Long Category_Label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long Seq_No;
    ::CORBA::String_var Page_Flag;
    ::CORBA::String_var Page_Msg;
    ::CORBA::String_var Flash_Mode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_SVMS&);
    friend VISistream& _marshal_out(VISistream&, T_SVMS&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SVMS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SVMS*& _obj);

  };
  typedef T_SVMS * T_SVMS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_SVMS;
  extern  ::CORBA::TypeCode_ptr _tc_T_SVMS_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SVMS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SVMS& _val);

  class  T_SVMS_out;

  class  T_SVMS_var {
    friend class T_SVMS_out;
  private:
    T_SVMS_ptr _ptr;
  public:
    T_SVMS_var() : _ptr((T_SVMS*)NULL) {}
    T_SVMS_var(T_SVMS *_p) : _ptr(_p) {}

    T_SVMS_var(const T_SVMS_var& _var) {
      _ptr = _var._ptr ? (new T_SVMS(*_var._ptr)) : (T_SVMS*)NULL;
    }

    virtual ~T_SVMS_var() { delete _ptr; }
    T_SVMS_var& operator=(T_SVMS* _p);
    T_SVMS_var& operator=(const T_SVMS_var& _var);
    operator T_SVMS*() const { return _ptr; }

    T_SVMS* operator->() { return _ptr; }
    const T_SVMS* operator->() const { return _ptr; }

    operator T_SVMS&() { return *_ptr; }
    operator const T_SVMS&() const { return *_ptr; }

    const T_SVMS& in() const { return *_ptr; }
    T_SVMS& inout() { return *_ptr; }
    T_SVMS_ptr& out() {
      delete _ptr;
      _ptr = (T_SVMS_ptr) NULL;
      return _ptr;
    }

    T_SVMS_ptr _retn() {
      T_SVMS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_SVMS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_SVMS_var&);
    friend VISistream& _marshal_out(VISistream&, T_SVMS_var&);
  };
  class  T_SVMS_out {
    private:
      T_SVMS_ptr& _ptr;
      static T_SVMS* _nil() { return (T_SVMS*)NULL; }

      void operator=(const T_SVMS_out&);
      void operator=(const T_SVMS_var&);
    public:
      T_SVMS_out(const T_SVMS_out& _o) : _ptr(_o._ptr) {}
      T_SVMS_out(T_SVMS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_SVMS_out(T_SVMS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_SVMS_out& operator=(T_SVMS* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_SVMS_ptr&() { return _ptr; }
      T_SVMS_ptr& ptr() { return _ptr; }
      T_SVMS* operator->() { return _ptr; }
  };
  class  T_SVMS_Seq;
  typedef T_SVMS_Seq* T_SVMS_Seq_ptr;

  class  T_SVMS_Seq : private VISResource {
  private:
    T_SVMS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_SVMS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_SVMS* _data);

    T_SVMS_Seq(::CORBA::ULong _max = 0);
    T_SVMS_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_SVMS *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_SVMS_Seq(const T_SVMS_Seq&);
    virtual ~T_SVMS_Seq();

    T_SVMS_Seq& operator=(const T_SVMS_Seq&);
    T_SVMS_Seq& operator=(const T_SVMS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_SVMS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_SVMS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_SVMS* get_buffer() const;

    T_SVMS& operator[](::CORBA::ULong _index);
    const T_SVMS& operator[](::CORBA::ULong _index) const;

    static T_SVMS_Seq *_duplicate(T_SVMS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_SVMS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_SVMS_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_SVMS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SVMS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SVMS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_SVMS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_SVMS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SVMS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SVMS_Seq& _val);
  class  T_SVMS_Seq_out;

  class  T_SVMS_Seq_var {
    friend class T_SVMS_Seq_out;
     private:
    T_SVMS_Seq *_ptr;
     public:
    T_SVMS_Seq_var() : _ptr((T_SVMS_Seq*)NULL) {}
    T_SVMS_Seq_var(T_SVMS_Seq *_p) : _ptr(_p) {}
    T_SVMS_Seq_var(const T_SVMS_Seq_var& _var) :_ptr(T_SVMS_Seq::_duplicate(_var._ptr)){}
    virtual ~T_SVMS_Seq_var() { T_SVMS_Seq::_release(_ptr); }
    T_SVMS_Seq_var& operator=(T_SVMS_Seq* _p) {
      T_SVMS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_SVMS_Seq_var& operator=(const T_SVMS_Seq_var& _var) {
      T_SVMS_Seq::_release(_ptr);
      _ptr = T_SVMS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_SVMS_Seq*() const { return _ptr; }

    T_SVMS_Seq* operator->() { return _ptr; }
    const T_SVMS_Seq* operator->() const { return _ptr; }

    operator T_SVMS_Seq&() { return *_ptr; }
    operator const T_SVMS_Seq&() const { return *_ptr; }

    const T_SVMS_Seq& in() const { return *_ptr; }
    T_SVMS_Seq& inout() { return *_ptr; }
    T_SVMS_Seq_ptr & out() {
      T_SVMS_Seq::_release(_ptr);
      _ptr = (T_SVMS_Seq *)NULL;
      return _ptr;
    }

    T_SVMS_Seq* _retn() {
      T_SVMS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_SVMS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_SVMS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_SVMS_Seq_var&);

    T_SVMS& operator[](::CORBA::ULong _index);
    const T_SVMS& operator[](::CORBA::ULong _index) const;

  };
  class  T_SVMS_Seq_out {
    private:
      T_SVMS_Seq_ptr& _ptr;
      static T_SVMS_Seq* _nil() { return (T_SVMS_Seq*)NULL; }

      void operator=(const T_SVMS_Seq_out&);
      void operator=(const T_SVMS_Seq_var&);
    public:
      T_SVMS_Seq_out(const T_SVMS_Seq_out& _o) : _ptr(_o._ptr) {}
      T_SVMS_Seq_out(T_SVMS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_SVMS_Seq_out(T_SVMS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_SVMS_Seq_out& operator=(T_SVMS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_SVMS_Seq_ptr&() { return _ptr; }
      T_SVMS_Seq_ptr& ptr() { return _ptr; }
      T_SVMS_Seq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasure& v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasure* v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasure*& v);
  void _insert_into_any(::CORBA::Any& a, const STTrafficMeasure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, STTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasure_var& v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasure_var& v);
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasureSeq& v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasureSeq* v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasureSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const STTrafficMeasureSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, STTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const STTrafficMeasureSeq_var& v);
  VISistream& _marshal_out(VISistream& s, STTrafficMeasureSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatus& v);
  VISistream& _marshal_out(VISistream& s, STEqtStatus& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatus* v);
  VISistream& _marshal_out(VISistream& s, STEqtStatus*& v);
  void _insert_into_any(::CORBA::Any& a, const STEqtStatus& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, STEqtStatus& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatus_var& v);
  VISistream& _marshal_out(VISistream& s, STEqtStatus_var& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatusSeq& v);
  VISistream& _marshal_out(VISistream& s, STEqtStatusSeq& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatusSeq* v);
  VISistream& _marshal_out(VISistream& s, STEqtStatusSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const STEqtStatusSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, STEqtStatusSeq& v);
  VISostream& _marshal_in(VISostream& s, const STEqtStatusSeq_var& v);
  VISistream& _marshal_out(VISistream& s, STEqtStatusSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST*& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_ST& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_ST& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST_Seq& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST_Seq* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_ST_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_ST_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_ST_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST*& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_ST& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_ST& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST_Seq& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST_Seq* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_ST_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ST_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ST_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST*& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm_ST& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm_ST& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST_Seq& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST_Seq* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm_ST_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_ST_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_ST_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST& v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST* v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST*& v);
  void _insert_into_any(::CORBA::Any& a, const RemoteCtrlData_ST& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, RemoteCtrlData_ST& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST_var& v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST_var& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST_Seq& v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST_Seq* v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const RemoteCtrlData_ST_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, RemoteCtrlData_ST_Seq& v);
  VISostream& _marshal_in(VISostream& s, const RemoteCtrlData_ST_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, RemoteCtrlData_ST_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const ActionPlan_ST& v);
  VISistream& _marshal_out(VISistream& s, ActionPlan_ST& v);
  VISostream& _marshal_in(VISostream& s, const ActionPlan_ST* v);
  VISistream& _marshal_out(VISistream& s, ActionPlan_ST*& v);
  void _insert_into_any(::CORBA::Any& a, const ActionPlan_ST& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ActionPlan_ST& v);
  VISostream& _marshal_in(VISostream& s, const ActionPlan_ST_var& v);
  VISistream& _marshal_out(VISistream& s, ActionPlan_ST_var& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS& v);
  VISistream& _marshal_out(VISistream& s, T_BVMS& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS* v);
  VISistream& _marshal_out(VISistream& s, T_BVMS*& v);
  void _insert_into_any(::CORBA::Any& a, const T_BVMS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_BVMS& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS_var& v);
  VISistream& _marshal_out(VISistream& s, T_BVMS_var& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_BVMS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_BVMS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_BVMS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_BVMS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_BVMS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_BVMS_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS& v);
  VISistream& _marshal_out(VISistream& s, T_SVMS& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS* v);
  VISistream& _marshal_out(VISistream& s, T_SVMS*& v);
  void _insert_into_any(::CORBA::Any& a, const T_SVMS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SVMS& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS_var& v);
  VISistream& _marshal_out(VISistream& s, T_SVMS_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_SVMS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_SVMS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_SVMS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SVMS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SVMS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_SVMS_Seq_var& v);
  // end of marshal operations decl.
}

inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_ST& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatusSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_ST& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasure& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SVMS& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ActionPlan_ST_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasureSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::STEqtStatusSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasure& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_BVMS& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm_ST_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ActionPlan_ST* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::STTrafficMeasureSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatus& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ActionPlan_ST& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::STTrafficMeasureSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatus& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_ST_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ActionPlan_ST& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ActionPlan_ST_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::RemoteCtrlData_ST_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasureSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::RemoteCtrlData_ST_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatus*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm_ST& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatus_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::STTrafficMeasure& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasureSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatusSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatus_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_ST& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatusSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_ST& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SVMS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatusSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SVMS& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_BVMS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::STEqtStatusSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ActionPlan_ST& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm_ST_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatusSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasure*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_BVMS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_BVMS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::RemoteCtrlData_ST& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_ST_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_ST_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_ST_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasure* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_ST_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_ST_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::RemoteCtrlData_ST& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STEqtStatusSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SVMS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::RemoteCtrlData_ST& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_BVMS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STTrafficMeasureSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::STEqtStatus* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_ST_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm_ST& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::RemoteCtrlData_ST_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasureSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::STEqtStatus& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ActionPlan_ST& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::STTrafficMeasureSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::STTrafficMeasure& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::STEqtStatus& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ST_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SVMS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SVMS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_BVMS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ST_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_ST_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ActionPlan_ST*& v) {
  return itransport::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __oi_st_data_idl___client
