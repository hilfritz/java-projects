/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_emas2_data_idl___client
#define __oi_emas2_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::Tech_Alarm_EMAS
  struct  Tech_Alarm_EMAS {

    ::CORBA::String_var alarm_id;
    ::CORBA::String_var userId;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong detectDate;
    ::CORBA::LongLong ackDate;
    ::CORBA::LongLong clearDate;
    ::CORBA::String_var status;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var alarmCode;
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
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_EMAS&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_EMAS&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_EMAS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_EMAS*& _obj);

  };
  typedef Tech_Alarm_EMAS * Tech_Alarm_EMAS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_EMAS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_EMAS& _val);

  class  Tech_Alarm_EMAS_out;

  class  Tech_Alarm_EMAS_var {
    friend class Tech_Alarm_EMAS_out;
  private:
    Tech_Alarm_EMAS_ptr _ptr;
  public:
    Tech_Alarm_EMAS_var() : _ptr((Tech_Alarm_EMAS*)NULL) {}
    Tech_Alarm_EMAS_var(Tech_Alarm_EMAS *_p) : _ptr(_p) {}

    Tech_Alarm_EMAS_var(const Tech_Alarm_EMAS_var& _var) {
      _ptr = _var._ptr ? (new Tech_Alarm_EMAS(*_var._ptr)) : (Tech_Alarm_EMAS*)NULL;
    }

    virtual ~Tech_Alarm_EMAS_var() { delete _ptr; }
    Tech_Alarm_EMAS_var& operator=(Tech_Alarm_EMAS* _p);
    Tech_Alarm_EMAS_var& operator=(const Tech_Alarm_EMAS_var& _var);
    operator Tech_Alarm_EMAS*() const { return _ptr; }

    Tech_Alarm_EMAS* operator->() { return _ptr; }
    const Tech_Alarm_EMAS* operator->() const { return _ptr; }

    operator Tech_Alarm_EMAS&() { return *_ptr; }
    operator const Tech_Alarm_EMAS&() const { return *_ptr; }

    const Tech_Alarm_EMAS& in() const { return *_ptr; }
    Tech_Alarm_EMAS& inout() { return *_ptr; }
    Tech_Alarm_EMAS_ptr& out() {
      delete _ptr;
      _ptr = (Tech_Alarm_EMAS_ptr) NULL;
      return _ptr;
    }

    Tech_Alarm_EMAS_ptr _retn() {
      Tech_Alarm_EMAS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Tech_Alarm_EMAS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_EMAS_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_EMAS_var&);
  };
  class  Tech_Alarm_EMAS_out {
    private:
      Tech_Alarm_EMAS_ptr& _ptr;
      static Tech_Alarm_EMAS* _nil() { return (Tech_Alarm_EMAS*)NULL; }

      void operator=(const Tech_Alarm_EMAS_out&);
      void operator=(const Tech_Alarm_EMAS_var&);
    public:
      Tech_Alarm_EMAS_out(const Tech_Alarm_EMAS_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_EMAS_out(Tech_Alarm_EMAS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_EMAS_out(Tech_Alarm_EMAS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_EMAS_out& operator=(Tech_Alarm_EMAS* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_EMAS_ptr&() { return _ptr; }
      Tech_Alarm_EMAS_ptr& ptr() { return _ptr; }
      Tech_Alarm_EMAS* operator->() { return _ptr; }
  };
  class  Tech_Alarm_EMAS_Seq;
  typedef Tech_Alarm_EMAS_Seq* Tech_Alarm_EMAS_Seq_ptr;

  class  Tech_Alarm_EMAS_Seq : private VISResource {
  private:
    Tech_Alarm_EMAS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Tech_Alarm_EMAS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Tech_Alarm_EMAS* _data);

    Tech_Alarm_EMAS_Seq(::CORBA::ULong _max = 0);
    Tech_Alarm_EMAS_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                        Tech_Alarm_EMAS *_data,
                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Tech_Alarm_EMAS_Seq(const Tech_Alarm_EMAS_Seq&);
    virtual ~Tech_Alarm_EMAS_Seq();

    Tech_Alarm_EMAS_Seq& operator=(const Tech_Alarm_EMAS_Seq&);
    Tech_Alarm_EMAS_Seq& operator=(const Tech_Alarm_EMAS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Tech_Alarm_EMAS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Tech_Alarm_EMAS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Tech_Alarm_EMAS* get_buffer() const;

    Tech_Alarm_EMAS& operator[](::CORBA::ULong _index);
    const Tech_Alarm_EMAS& operator[](::CORBA::ULong _index) const;

    static Tech_Alarm_EMAS_Seq *_duplicate(Tech_Alarm_EMAS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Tech_Alarm_EMAS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_EMAS_Seq&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_EMAS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_EMAS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_EMAS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_EMAS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_EMAS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_EMAS_Seq& _val);
  class  Tech_Alarm_EMAS_Seq_out;

  class  Tech_Alarm_EMAS_Seq_var {
    friend class Tech_Alarm_EMAS_Seq_out;
     private:
    Tech_Alarm_EMAS_Seq *_ptr;
     public:
    Tech_Alarm_EMAS_Seq_var() : _ptr((Tech_Alarm_EMAS_Seq*)NULL) {}
    Tech_Alarm_EMAS_Seq_var(Tech_Alarm_EMAS_Seq *_p) : _ptr(_p) {}
    Tech_Alarm_EMAS_Seq_var(const Tech_Alarm_EMAS_Seq_var& _var) :_ptr(Tech_Alarm_EMAS_Seq::_duplicate(_var._ptr)){}
    virtual ~Tech_Alarm_EMAS_Seq_var() { Tech_Alarm_EMAS_Seq::_release(_ptr); }
    Tech_Alarm_EMAS_Seq_var& operator=(Tech_Alarm_EMAS_Seq* _p) {
      Tech_Alarm_EMAS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Tech_Alarm_EMAS_Seq_var& operator=(const Tech_Alarm_EMAS_Seq_var& _var) {
      Tech_Alarm_EMAS_Seq::_release(_ptr);
      _ptr = Tech_Alarm_EMAS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Tech_Alarm_EMAS_Seq*() const { return _ptr; }

    Tech_Alarm_EMAS_Seq* operator->() { return _ptr; }
    const Tech_Alarm_EMAS_Seq* operator->() const { return _ptr; }

    operator Tech_Alarm_EMAS_Seq&() { return *_ptr; }
    operator const Tech_Alarm_EMAS_Seq&() const { return *_ptr; }

    const Tech_Alarm_EMAS_Seq& in() const { return *_ptr; }
    Tech_Alarm_EMAS_Seq& inout() { return *_ptr; }
    Tech_Alarm_EMAS_Seq_ptr & out() {
      Tech_Alarm_EMAS_Seq::_release(_ptr);
      _ptr = (Tech_Alarm_EMAS_Seq *)NULL;
      return _ptr;
    }

    Tech_Alarm_EMAS_Seq* _retn() {
      Tech_Alarm_EMAS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Tech_Alarm_EMAS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_EMAS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_EMAS_Seq_var&);

    Tech_Alarm_EMAS& operator[](::CORBA::ULong _index);
    const Tech_Alarm_EMAS& operator[](::CORBA::ULong _index) const;

  };
  class  Tech_Alarm_EMAS_Seq_out {
    private:
      Tech_Alarm_EMAS_Seq_ptr& _ptr;
      static Tech_Alarm_EMAS_Seq* _nil() { return (Tech_Alarm_EMAS_Seq*)NULL; }

      void operator=(const Tech_Alarm_EMAS_Seq_out&);
      void operator=(const Tech_Alarm_EMAS_Seq_var&);
    public:
      Tech_Alarm_EMAS_Seq_out(const Tech_Alarm_EMAS_Seq_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_EMAS_Seq_out(Tech_Alarm_EMAS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_EMAS_Seq_out(Tech_Alarm_EMAS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_EMAS_Seq_out& operator=(Tech_Alarm_EMAS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_EMAS_Seq_ptr&() { return _ptr; }
      Tech_Alarm_EMAS_Seq_ptr& ptr() { return _ptr; }
      Tech_Alarm_EMAS_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Traffic_Alert_EMAS
  struct  Traffic_Alert_EMAS {

    ::CORBA::String_var alert_id;
    ::CORBA::String_var userId;
    ::CORBA::LongLong detectDate;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong ackDate;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var alertCode;
    ::CORBA::String_var alertDescription;
    ::CORBA::String_var imageFilename;
    ::CORBA::Char qualif;
    ::CORBA::String_var roadname;
    ::CORBA::Float km_mark;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_EMAS&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_EMAS&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_EMAS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_EMAS*& _obj);

  };
  typedef Traffic_Alert_EMAS * Traffic_Alert_EMAS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_EMAS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_EMAS& _val);

  class  Traffic_Alert_EMAS_out;

  class  Traffic_Alert_EMAS_var {
    friend class Traffic_Alert_EMAS_out;
  private:
    Traffic_Alert_EMAS_ptr _ptr;
  public:
    Traffic_Alert_EMAS_var() : _ptr((Traffic_Alert_EMAS*)NULL) {}
    Traffic_Alert_EMAS_var(Traffic_Alert_EMAS *_p) : _ptr(_p) {}

    Traffic_Alert_EMAS_var(const Traffic_Alert_EMAS_var& _var) {
      _ptr = _var._ptr ? (new Traffic_Alert_EMAS(*_var._ptr)) : (Traffic_Alert_EMAS*)NULL;
    }

    virtual ~Traffic_Alert_EMAS_var() { delete _ptr; }
    Traffic_Alert_EMAS_var& operator=(Traffic_Alert_EMAS* _p);
    Traffic_Alert_EMAS_var& operator=(const Traffic_Alert_EMAS_var& _var);
    operator Traffic_Alert_EMAS*() const { return _ptr; }

    Traffic_Alert_EMAS* operator->() { return _ptr; }
    const Traffic_Alert_EMAS* operator->() const { return _ptr; }

    operator Traffic_Alert_EMAS&() { return *_ptr; }
    operator const Traffic_Alert_EMAS&() const { return *_ptr; }

    const Traffic_Alert_EMAS& in() const { return *_ptr; }
    Traffic_Alert_EMAS& inout() { return *_ptr; }
    Traffic_Alert_EMAS_ptr& out() {
      delete _ptr;
      _ptr = (Traffic_Alert_EMAS_ptr) NULL;
      return _ptr;
    }

    Traffic_Alert_EMAS_ptr _retn() {
      Traffic_Alert_EMAS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Traffic_Alert_EMAS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_EMAS_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_EMAS_var&);
  };
  class  Traffic_Alert_EMAS_out {
    private:
      Traffic_Alert_EMAS_ptr& _ptr;
      static Traffic_Alert_EMAS* _nil() { return (Traffic_Alert_EMAS*)NULL; }

      void operator=(const Traffic_Alert_EMAS_out&);
      void operator=(const Traffic_Alert_EMAS_var&);
    public:
      Traffic_Alert_EMAS_out(const Traffic_Alert_EMAS_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_EMAS_out(Traffic_Alert_EMAS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_EMAS_out(Traffic_Alert_EMAS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_EMAS_out& operator=(Traffic_Alert_EMAS* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_EMAS_ptr&() { return _ptr; }
      Traffic_Alert_EMAS_ptr& ptr() { return _ptr; }
      Traffic_Alert_EMAS* operator->() { return _ptr; }
  };
  class  Traffic_Alert_EMAS_Seq;
  typedef Traffic_Alert_EMAS_Seq* Traffic_Alert_EMAS_Seq_ptr;

  class  Traffic_Alert_EMAS_Seq : private VISResource {
  private:
    Traffic_Alert_EMAS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Traffic_Alert_EMAS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Traffic_Alert_EMAS* _data);

    Traffic_Alert_EMAS_Seq(::CORBA::ULong _max = 0);
    Traffic_Alert_EMAS_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                           Traffic_Alert_EMAS *_data,
                           ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Traffic_Alert_EMAS_Seq(const Traffic_Alert_EMAS_Seq&);
    virtual ~Traffic_Alert_EMAS_Seq();

    Traffic_Alert_EMAS_Seq& operator=(const Traffic_Alert_EMAS_Seq&);
    Traffic_Alert_EMAS_Seq& operator=(const Traffic_Alert_EMAS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Traffic_Alert_EMAS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Traffic_Alert_EMAS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Traffic_Alert_EMAS* get_buffer() const;

    Traffic_Alert_EMAS& operator[](::CORBA::ULong _index);
    const Traffic_Alert_EMAS& operator[](::CORBA::ULong _index) const;

    static Traffic_Alert_EMAS_Seq *_duplicate(Traffic_Alert_EMAS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Traffic_Alert_EMAS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_EMAS_Seq&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_EMAS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_EMAS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_EMAS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_EMAS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_EMAS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_EMAS_Seq& _val);
  class  Traffic_Alert_EMAS_Seq_out;

  class  Traffic_Alert_EMAS_Seq_var {
    friend class Traffic_Alert_EMAS_Seq_out;
     private:
    Traffic_Alert_EMAS_Seq *_ptr;
     public:
    Traffic_Alert_EMAS_Seq_var() : _ptr((Traffic_Alert_EMAS_Seq*)NULL) {}
    Traffic_Alert_EMAS_Seq_var(Traffic_Alert_EMAS_Seq *_p) : _ptr(_p) {}
    Traffic_Alert_EMAS_Seq_var(const Traffic_Alert_EMAS_Seq_var& _var) :_ptr(Traffic_Alert_EMAS_Seq::_duplicate(_var._ptr)){}
    virtual ~Traffic_Alert_EMAS_Seq_var() { Traffic_Alert_EMAS_Seq::_release(_ptr); }
    Traffic_Alert_EMAS_Seq_var& operator=(Traffic_Alert_EMAS_Seq* _p) {
      Traffic_Alert_EMAS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Traffic_Alert_EMAS_Seq_var& operator=(const Traffic_Alert_EMAS_Seq_var& _var) {
      Traffic_Alert_EMAS_Seq::_release(_ptr);
      _ptr = Traffic_Alert_EMAS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Traffic_Alert_EMAS_Seq*() const { return _ptr; }

    Traffic_Alert_EMAS_Seq* operator->() { return _ptr; }
    const Traffic_Alert_EMAS_Seq* operator->() const { return _ptr; }

    operator Traffic_Alert_EMAS_Seq&() { return *_ptr; }
    operator const Traffic_Alert_EMAS_Seq&() const { return *_ptr; }

    const Traffic_Alert_EMAS_Seq& in() const { return *_ptr; }
    Traffic_Alert_EMAS_Seq& inout() { return *_ptr; }
    Traffic_Alert_EMAS_Seq_ptr & out() {
      Traffic_Alert_EMAS_Seq::_release(_ptr);
      _ptr = (Traffic_Alert_EMAS_Seq *)NULL;
      return _ptr;
    }

    Traffic_Alert_EMAS_Seq* _retn() {
      Traffic_Alert_EMAS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Traffic_Alert_EMAS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_EMAS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_EMAS_Seq_var&);

    Traffic_Alert_EMAS& operator[](::CORBA::ULong _index);
    const Traffic_Alert_EMAS& operator[](::CORBA::ULong _index) const;

  };
  class  Traffic_Alert_EMAS_Seq_out {
    private:
      Traffic_Alert_EMAS_Seq_ptr& _ptr;
      static Traffic_Alert_EMAS_Seq* _nil() { return (Traffic_Alert_EMAS_Seq*)NULL; }

      void operator=(const Traffic_Alert_EMAS_Seq_out&);
      void operator=(const Traffic_Alert_EMAS_Seq_var&);
    public:
      Traffic_Alert_EMAS_Seq_out(const Traffic_Alert_EMAS_Seq_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_EMAS_Seq_out(Traffic_Alert_EMAS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_EMAS_Seq_out(Traffic_Alert_EMAS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_EMAS_Seq_out& operator=(Traffic_Alert_EMAS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_EMAS_Seq_ptr&() { return _ptr; }
      Traffic_Alert_EMAS_Seq_ptr& ptr() { return _ptr; }
      Traffic_Alert_EMAS_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::EMASTrafficMeasure
  struct  EMASTrafficMeasure {

    ::CORBA::Long LinkId;
    ::CORBA::LongLong dateTime;
    ::CORBA::String_var countingStation;
    ::CORBA::UShort FlowForAllVehicles;
    ::CORBA::Float AverageOccupancyRate;
    ::CORBA::UShort AverageSpeed;
    ::CORBA::UShort AverageHeadway;
    ::CORBA::UShort AverageDelay;
    ::CORBA::UShort AverageVehicleLength;
    ::CORBA::UShort FlowOfClass1Vehicle;
    ::CORBA::UShort FlowOfClass2Vehicle;
    ::CORBA::UShort FlowOfClass3Vehicle;
    ::CORBA::UShort FlowOfClass4Vehicle;
    ::CORBA::UShort FlowOfClass5Vehicle;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const EMASTrafficMeasure&);
    friend VISistream& _marshal_out(VISistream&, EMASTrafficMeasure&);

    friend VISostream& _marshal_in(VISostream& _strm, const EMASTrafficMeasure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, EMASTrafficMeasure*& _obj);

  };
  typedef EMASTrafficMeasure * EMASTrafficMeasure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasure;
  extern  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasure_get();

   void _insert_into_any(::CORBA::Any& _a, const EMASTrafficMeasure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EMASTrafficMeasure& _val);

  class  EMASTrafficMeasure_out;

  class  EMASTrafficMeasure_var {
    friend class EMASTrafficMeasure_out;
  private:
    EMASTrafficMeasure_ptr _ptr;
  public:
    EMASTrafficMeasure_var() : _ptr((EMASTrafficMeasure*)NULL) {}
    EMASTrafficMeasure_var(EMASTrafficMeasure *_p) : _ptr(_p) {}

    EMASTrafficMeasure_var(const EMASTrafficMeasure_var& _var) {
      _ptr = _var._ptr ? (new EMASTrafficMeasure(*_var._ptr)) : (EMASTrafficMeasure*)NULL;
    }

    virtual ~EMASTrafficMeasure_var() { delete _ptr; }
    EMASTrafficMeasure_var& operator=(EMASTrafficMeasure* _p);
    EMASTrafficMeasure_var& operator=(const EMASTrafficMeasure_var& _var);
    operator EMASTrafficMeasure*() const { return _ptr; }

    EMASTrafficMeasure* operator->() { return _ptr; }
    const EMASTrafficMeasure* operator->() const { return _ptr; }

    operator EMASTrafficMeasure&() { return *_ptr; }
    operator const EMASTrafficMeasure&() const { return *_ptr; }

    const EMASTrafficMeasure& in() const { return *_ptr; }
    EMASTrafficMeasure& inout() { return *_ptr; }
    EMASTrafficMeasure_ptr& out() {
      delete _ptr;
      _ptr = (EMASTrafficMeasure_ptr) NULL;
      return _ptr;
    }

    EMASTrafficMeasure_ptr _retn() {
      EMASTrafficMeasure_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (EMASTrafficMeasure_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const EMASTrafficMeasure_var&);
    friend VISistream& _marshal_out(VISistream&, EMASTrafficMeasure_var&);
  };
  class  EMASTrafficMeasure_out {
    private:
      EMASTrafficMeasure_ptr& _ptr;
      static EMASTrafficMeasure* _nil() { return (EMASTrafficMeasure*)NULL; }

      void operator=(const EMASTrafficMeasure_out&);
      void operator=(const EMASTrafficMeasure_var&);
    public:
      EMASTrafficMeasure_out(const EMASTrafficMeasure_out& _o) : _ptr(_o._ptr) {}
      EMASTrafficMeasure_out(EMASTrafficMeasure_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      EMASTrafficMeasure_out(EMASTrafficMeasure_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      EMASTrafficMeasure_out& operator=(EMASTrafficMeasure* _p) {
        _ptr = _p;
        return *this;
      }
      operator EMASTrafficMeasure_ptr&() { return _ptr; }
      EMASTrafficMeasure_ptr& ptr() { return _ptr; }
      EMASTrafficMeasure* operator->() { return _ptr; }
  };
  class  EMASTrafficMeasureSeq;
  typedef EMASTrafficMeasureSeq* EMASTrafficMeasureSeq_ptr;

  class  EMASTrafficMeasureSeq : private VISResource {
  private:
    EMASTrafficMeasure *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static EMASTrafficMeasure *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(EMASTrafficMeasure* _data);

    EMASTrafficMeasureSeq(::CORBA::ULong _max = 0);
    EMASTrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                          EMASTrafficMeasure *_data,
                          ::CORBA::Boolean release = (::CORBA::Boolean)0);
    EMASTrafficMeasureSeq(const EMASTrafficMeasureSeq&);
    virtual ~EMASTrafficMeasureSeq();

    EMASTrafficMeasureSeq& operator=(const EMASTrafficMeasureSeq&);
    EMASTrafficMeasureSeq& operator=(const EMASTrafficMeasureSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 EMASTrafficMeasure *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    EMASTrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const EMASTrafficMeasure* get_buffer() const;

    EMASTrafficMeasure& operator[](::CORBA::ULong _index);
    const EMASTrafficMeasure& operator[](::CORBA::ULong _index) const;

    static EMASTrafficMeasureSeq *_duplicate(EMASTrafficMeasureSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(EMASTrafficMeasureSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const EMASTrafficMeasureSeq&);
    friend VISistream& _marshal_out(VISistream&, EMASTrafficMeasureSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const EMASTrafficMeasureSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, EMASTrafficMeasureSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasureSeq;
  extern  ::CORBA::TypeCode_ptr _tc_EMASTrafficMeasureSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const EMASTrafficMeasureSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EMASTrafficMeasureSeq& _val);
  class  EMASTrafficMeasureSeq_out;

  class  EMASTrafficMeasureSeq_var {
    friend class EMASTrafficMeasureSeq_out;
     private:
    EMASTrafficMeasureSeq *_ptr;
     public:
    EMASTrafficMeasureSeq_var() : _ptr((EMASTrafficMeasureSeq*)NULL) {}
    EMASTrafficMeasureSeq_var(EMASTrafficMeasureSeq *_p) : _ptr(_p) {}
    EMASTrafficMeasureSeq_var(const EMASTrafficMeasureSeq_var& _var) :_ptr(EMASTrafficMeasureSeq::_duplicate(_var._ptr)){}
    virtual ~EMASTrafficMeasureSeq_var() { EMASTrafficMeasureSeq::_release(_ptr); }
    EMASTrafficMeasureSeq_var& operator=(EMASTrafficMeasureSeq* _p) {
      EMASTrafficMeasureSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    EMASTrafficMeasureSeq_var& operator=(const EMASTrafficMeasureSeq_var& _var) {
      EMASTrafficMeasureSeq::_release(_ptr);
      _ptr = EMASTrafficMeasureSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator EMASTrafficMeasureSeq*() const { return _ptr; }

    EMASTrafficMeasureSeq* operator->() { return _ptr; }
    const EMASTrafficMeasureSeq* operator->() const { return _ptr; }

    operator EMASTrafficMeasureSeq&() { return *_ptr; }
    operator const EMASTrafficMeasureSeq&() const { return *_ptr; }

    const EMASTrafficMeasureSeq& in() const { return *_ptr; }
    EMASTrafficMeasureSeq& inout() { return *_ptr; }
    EMASTrafficMeasureSeq_ptr & out() {
      EMASTrafficMeasureSeq::_release(_ptr);
      _ptr = (EMASTrafficMeasureSeq *)NULL;
      return _ptr;
    }

    EMASTrafficMeasureSeq* _retn() {
      EMASTrafficMeasureSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (EMASTrafficMeasureSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const EMASTrafficMeasureSeq_var&);
    friend VISistream& _marshal_out(VISistream&, EMASTrafficMeasureSeq_var&);

    EMASTrafficMeasure& operator[](::CORBA::ULong _index);
    const EMASTrafficMeasure& operator[](::CORBA::ULong _index) const;

  };
  class  EMASTrafficMeasureSeq_out {
    private:
      EMASTrafficMeasureSeq_ptr& _ptr;
      static EMASTrafficMeasureSeq* _nil() { return (EMASTrafficMeasureSeq*)NULL; }

      void operator=(const EMASTrafficMeasureSeq_out&);
      void operator=(const EMASTrafficMeasureSeq_var&);
    public:
      EMASTrafficMeasureSeq_out(const EMASTrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
      EMASTrafficMeasureSeq_out(EMASTrafficMeasureSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      EMASTrafficMeasureSeq_out(EMASTrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      EMASTrafficMeasureSeq_out& operator=(EMASTrafficMeasureSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator EMASTrafficMeasureSeq_ptr&() { return _ptr; }
      EMASTrafficMeasureSeq_ptr& ptr() { return _ptr; }
      EMASTrafficMeasureSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::EMASLaneTrafficMeasure
  struct  EMASLaneTrafficMeasure {

    ::CORBA::Long LinkId;
    ::CORBA::LongLong dateTime;
    ::CORBA::String_var countingStation;
    ::CORBA::Short laneID;
    ::CORBA::UShort FlowForAllVehicles;
    ::CORBA::Float AverageOccupancyRate;
    ::CORBA::UShort AverageSpeed;
    ::CORBA::UShort AverageHeadway;
    ::CORBA::UShort AverageDelay;
    ::CORBA::UShort AverageVehicleLength;
    ::CORBA::UShort FlowOfClass1Vehicle;
    ::CORBA::UShort FlowOfClass2Vehicle;
    ::CORBA::UShort FlowOfClass3Vehicle;
    ::CORBA::UShort FlowOfClass4Vehicle;
    ::CORBA::UShort FlowOfClass5Vehicle;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const EMASLaneTrafficMeasure&);
    friend VISistream& _marshal_out(VISistream&, EMASLaneTrafficMeasure&);

    friend VISostream& _marshal_in(VISostream& _strm, const EMASLaneTrafficMeasure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, EMASLaneTrafficMeasure*& _obj);

  };
  typedef EMASLaneTrafficMeasure * EMASLaneTrafficMeasure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasure;
  extern  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasure_get();

   void _insert_into_any(::CORBA::Any& _a, const EMASLaneTrafficMeasure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EMASLaneTrafficMeasure& _val);

  class  EMASLaneTrafficMeasure_out;

  class  EMASLaneTrafficMeasure_var {
    friend class EMASLaneTrafficMeasure_out;
  private:
    EMASLaneTrafficMeasure_ptr _ptr;
  public:
    EMASLaneTrafficMeasure_var() : _ptr((EMASLaneTrafficMeasure*)NULL) {}
    EMASLaneTrafficMeasure_var(EMASLaneTrafficMeasure *_p) : _ptr(_p) {}

    EMASLaneTrafficMeasure_var(const EMASLaneTrafficMeasure_var& _var) {
      _ptr = _var._ptr ? (new EMASLaneTrafficMeasure(*_var._ptr)) : (EMASLaneTrafficMeasure*)NULL;
    }

    virtual ~EMASLaneTrafficMeasure_var() { delete _ptr; }
    EMASLaneTrafficMeasure_var& operator=(EMASLaneTrafficMeasure* _p);
    EMASLaneTrafficMeasure_var& operator=(const EMASLaneTrafficMeasure_var& _var);
    operator EMASLaneTrafficMeasure*() const { return _ptr; }

    EMASLaneTrafficMeasure* operator->() { return _ptr; }
    const EMASLaneTrafficMeasure* operator->() const { return _ptr; }

    operator EMASLaneTrafficMeasure&() { return *_ptr; }
    operator const EMASLaneTrafficMeasure&() const { return *_ptr; }

    const EMASLaneTrafficMeasure& in() const { return *_ptr; }
    EMASLaneTrafficMeasure& inout() { return *_ptr; }
    EMASLaneTrafficMeasure_ptr& out() {
      delete _ptr;
      _ptr = (EMASLaneTrafficMeasure_ptr) NULL;
      return _ptr;
    }

    EMASLaneTrafficMeasure_ptr _retn() {
      EMASLaneTrafficMeasure_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (EMASLaneTrafficMeasure_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const EMASLaneTrafficMeasure_var&);
    friend VISistream& _marshal_out(VISistream&, EMASLaneTrafficMeasure_var&);
  };
  class  EMASLaneTrafficMeasure_out {
    private:
      EMASLaneTrafficMeasure_ptr& _ptr;
      static EMASLaneTrafficMeasure* _nil() { return (EMASLaneTrafficMeasure*)NULL; }

      void operator=(const EMASLaneTrafficMeasure_out&);
      void operator=(const EMASLaneTrafficMeasure_var&);
    public:
      EMASLaneTrafficMeasure_out(const EMASLaneTrafficMeasure_out& _o) : _ptr(_o._ptr) {}
      EMASLaneTrafficMeasure_out(EMASLaneTrafficMeasure_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      EMASLaneTrafficMeasure_out(EMASLaneTrafficMeasure_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      EMASLaneTrafficMeasure_out& operator=(EMASLaneTrafficMeasure* _p) {
        _ptr = _p;
        return *this;
      }
      operator EMASLaneTrafficMeasure_ptr&() { return _ptr; }
      EMASLaneTrafficMeasure_ptr& ptr() { return _ptr; }
      EMASLaneTrafficMeasure* operator->() { return _ptr; }
  };
  class  EMASLaneTrafficMeasureSeq;
  typedef EMASLaneTrafficMeasureSeq* EMASLaneTrafficMeasureSeq_ptr;

  class  EMASLaneTrafficMeasureSeq : private VISResource {
  private:
    EMASLaneTrafficMeasure *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static EMASLaneTrafficMeasure *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(EMASLaneTrafficMeasure* _data);

    EMASLaneTrafficMeasureSeq(::CORBA::ULong _max = 0);
    EMASLaneTrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                              EMASLaneTrafficMeasure *_data,
                              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    EMASLaneTrafficMeasureSeq(const EMASLaneTrafficMeasureSeq&);
    virtual ~EMASLaneTrafficMeasureSeq();

    EMASLaneTrafficMeasureSeq& operator=(const EMASLaneTrafficMeasureSeq&);
    EMASLaneTrafficMeasureSeq& operator=(const EMASLaneTrafficMeasureSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 EMASLaneTrafficMeasure *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    EMASLaneTrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const EMASLaneTrafficMeasure* get_buffer() const;

    EMASLaneTrafficMeasure& operator[](::CORBA::ULong _index);
    const EMASLaneTrafficMeasure& operator[](::CORBA::ULong _index) const;

    static EMASLaneTrafficMeasureSeq *_duplicate(EMASLaneTrafficMeasureSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(EMASLaneTrafficMeasureSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const EMASLaneTrafficMeasureSeq&);
    friend VISistream& _marshal_out(VISistream&, EMASLaneTrafficMeasureSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const EMASLaneTrafficMeasureSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, EMASLaneTrafficMeasureSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasureSeq;
  extern  ::CORBA::TypeCode_ptr _tc_EMASLaneTrafficMeasureSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const EMASLaneTrafficMeasureSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EMASLaneTrafficMeasureSeq& _val);
  class  EMASLaneTrafficMeasureSeq_out;

  class  EMASLaneTrafficMeasureSeq_var {
    friend class EMASLaneTrafficMeasureSeq_out;
     private:
    EMASLaneTrafficMeasureSeq *_ptr;
     public:
    EMASLaneTrafficMeasureSeq_var() : _ptr((EMASLaneTrafficMeasureSeq*)NULL) {}
    EMASLaneTrafficMeasureSeq_var(EMASLaneTrafficMeasureSeq *_p) : _ptr(_p) {}
    EMASLaneTrafficMeasureSeq_var(const EMASLaneTrafficMeasureSeq_var& _var) :_ptr(EMASLaneTrafficMeasureSeq::_duplicate(_var._ptr)){}
    virtual ~EMASLaneTrafficMeasureSeq_var() { EMASLaneTrafficMeasureSeq::_release(_ptr); }
    EMASLaneTrafficMeasureSeq_var& operator=(EMASLaneTrafficMeasureSeq* _p) {
      EMASLaneTrafficMeasureSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    EMASLaneTrafficMeasureSeq_var& operator=(const EMASLaneTrafficMeasureSeq_var& _var) {
      EMASLaneTrafficMeasureSeq::_release(_ptr);
      _ptr = EMASLaneTrafficMeasureSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator EMASLaneTrafficMeasureSeq*() const { return _ptr; }

    EMASLaneTrafficMeasureSeq* operator->() { return _ptr; }
    const EMASLaneTrafficMeasureSeq* operator->() const { return _ptr; }

    operator EMASLaneTrafficMeasureSeq&() { return *_ptr; }
    operator const EMASLaneTrafficMeasureSeq&() const { return *_ptr; }

    const EMASLaneTrafficMeasureSeq& in() const { return *_ptr; }
    EMASLaneTrafficMeasureSeq& inout() { return *_ptr; }
    EMASLaneTrafficMeasureSeq_ptr & out() {
      EMASLaneTrafficMeasureSeq::_release(_ptr);
      _ptr = (EMASLaneTrafficMeasureSeq *)NULL;
      return _ptr;
    }

    EMASLaneTrafficMeasureSeq* _retn() {
      EMASLaneTrafficMeasureSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (EMASLaneTrafficMeasureSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const EMASLaneTrafficMeasureSeq_var&);
    friend VISistream& _marshal_out(VISistream&, EMASLaneTrafficMeasureSeq_var&);

    EMASLaneTrafficMeasure& operator[](::CORBA::ULong _index);
    const EMASLaneTrafficMeasure& operator[](::CORBA::ULong _index) const;

  };
  class  EMASLaneTrafficMeasureSeq_out {
    private:
      EMASLaneTrafficMeasureSeq_ptr& _ptr;
      static EMASLaneTrafficMeasureSeq* _nil() { return (EMASLaneTrafficMeasureSeq*)NULL; }

      void operator=(const EMASLaneTrafficMeasureSeq_out&);
      void operator=(const EMASLaneTrafficMeasureSeq_var&);
    public:
      EMASLaneTrafficMeasureSeq_out(const EMASLaneTrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
      EMASLaneTrafficMeasureSeq_out(EMASLaneTrafficMeasureSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      EMASLaneTrafficMeasureSeq_out(EMASLaneTrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      EMASLaneTrafficMeasureSeq_out& operator=(EMASLaneTrafficMeasureSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator EMASLaneTrafficMeasureSeq_ptr&() { return _ptr; }
      EMASLaneTrafficMeasureSeq_ptr& ptr() { return _ptr; }
      EMASLaneTrafficMeasureSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::PMCS
  struct  PMCS {

    ::CORBA::String_var equipmentId;
    ::CORBA::LongLong PMCSDT;
    ::CORBA::UShort PMCSType;
    ::CORBA::Float PMCSValue;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const PMCS&);
    friend VISistream& _marshal_out(VISistream&, PMCS&);

    friend VISostream& _marshal_in(VISostream& _strm, const PMCS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, PMCS*& _obj);

  };
  typedef PMCS * PMCS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_PMCS;
  extern  ::CORBA::TypeCode_ptr _tc_PMCS_get();

   void _insert_into_any(::CORBA::Any& _a, const PMCS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PMCS& _val);

  class  PMCS_out;

  class  PMCS_var {
    friend class PMCS_out;
  private:
    PMCS_ptr _ptr;
  public:
    PMCS_var() : _ptr((PMCS*)NULL) {}
    PMCS_var(PMCS *_p) : _ptr(_p) {}

    PMCS_var(const PMCS_var& _var) {
      _ptr = _var._ptr ? (new PMCS(*_var._ptr)) : (PMCS*)NULL;
    }

    virtual ~PMCS_var() { delete _ptr; }
    PMCS_var& operator=(PMCS* _p);
    PMCS_var& operator=(const PMCS_var& _var);
    operator PMCS*() const { return _ptr; }

    PMCS* operator->() { return _ptr; }
    const PMCS* operator->() const { return _ptr; }

    operator PMCS&() { return *_ptr; }
    operator const PMCS&() const { return *_ptr; }

    const PMCS& in() const { return *_ptr; }
    PMCS& inout() { return *_ptr; }
    PMCS_ptr& out() {
      delete _ptr;
      _ptr = (PMCS_ptr) NULL;
      return _ptr;
    }

    PMCS_ptr _retn() {
      PMCS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (PMCS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const PMCS_var&);
    friend VISistream& _marshal_out(VISistream&, PMCS_var&);
  };
  class  PMCS_out {
    private:
      PMCS_ptr& _ptr;
      static PMCS* _nil() { return (PMCS*)NULL; }

      void operator=(const PMCS_out&);
      void operator=(const PMCS_var&);
    public:
      PMCS_out(const PMCS_out& _o) : _ptr(_o._ptr) {}
      PMCS_out(PMCS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      PMCS_out(PMCS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      PMCS_out& operator=(PMCS* _p) {
        _ptr = _p;
        return *this;
      }
      operator PMCS_ptr&() { return _ptr; }
      PMCS_ptr& ptr() { return _ptr; }
      PMCS* operator->() { return _ptr; }
  };
  class  PMCSSeq;
  typedef PMCSSeq* PMCSSeq_ptr;

  class  PMCSSeq : private VISResource {
  private:
    PMCS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static PMCS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(PMCS* _data);

    PMCSSeq(::CORBA::ULong _max = 0);
    PMCSSeq(::CORBA::ULong max, ::CORBA::ULong length, PMCS *_data,
            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    PMCSSeq(const PMCSSeq&);
    virtual ~PMCSSeq();

    PMCSSeq& operator=(const PMCSSeq&);
    PMCSSeq& operator=(const PMCSSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, PMCS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    PMCS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const PMCS* get_buffer() const;

    PMCS& operator[](::CORBA::ULong _index);
    const PMCS& operator[](::CORBA::ULong _index) const;

    static PMCSSeq *_duplicate(PMCSSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(PMCSSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const PMCSSeq&);
    friend VISistream& _marshal_out(VISistream&, PMCSSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const PMCSSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, PMCSSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_PMCSSeq;
  extern  ::CORBA::TypeCode_ptr _tc_PMCSSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const PMCSSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PMCSSeq& _val);
  class  PMCSSeq_out;

  class  PMCSSeq_var {
    friend class PMCSSeq_out;
     private:
    PMCSSeq *_ptr;
     public:
    PMCSSeq_var() : _ptr((PMCSSeq*)NULL) {}
    PMCSSeq_var(PMCSSeq *_p) : _ptr(_p) {}
    PMCSSeq_var(const PMCSSeq_var& _var) :_ptr(PMCSSeq::_duplicate(_var._ptr)){}
    virtual ~PMCSSeq_var() { PMCSSeq::_release(_ptr); }
    PMCSSeq_var& operator=(PMCSSeq* _p) {
      PMCSSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    PMCSSeq_var& operator=(const PMCSSeq_var& _var) {
      PMCSSeq::_release(_ptr);
      _ptr = PMCSSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator PMCSSeq*() const { return _ptr; }

    PMCSSeq* operator->() { return _ptr; }
    const PMCSSeq* operator->() const { return _ptr; }

    operator PMCSSeq&() { return *_ptr; }
    operator const PMCSSeq&() const { return *_ptr; }

    const PMCSSeq& in() const { return *_ptr; }
    PMCSSeq& inout() { return *_ptr; }
    PMCSSeq_ptr & out() {
      PMCSSeq::_release(_ptr);
      _ptr = (PMCSSeq *)NULL;
      return _ptr;
    }

    PMCSSeq* _retn() {
      PMCSSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (PMCSSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const PMCSSeq_var&);
    friend VISistream& _marshal_out(VISistream&, PMCSSeq_var&);

    PMCS& operator[](::CORBA::ULong _index);
    const PMCS& operator[](::CORBA::ULong _index) const;

  };
  class  PMCSSeq_out {
    private:
      PMCSSeq_ptr& _ptr;
      static PMCSSeq* _nil() { return (PMCSSeq*)NULL; }

      void operator=(const PMCSSeq_out&);
      void operator=(const PMCSSeq_var&);
    public:
      PMCSSeq_out(const PMCSSeq_out& _o) : _ptr(_o._ptr) {}
      PMCSSeq_out(PMCSSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      PMCSSeq_out(PMCSSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      PMCSSeq_out& operator=(PMCSSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator PMCSSeq_ptr&() { return _ptr; }
      PMCSSeq_ptr& ptr() { return _ptr; }
      PMCSSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::SatusChange
  struct  SatusChange {

    ::CORBA::String_var equipmentId;
    ::CORBA::String_var Attr;
    ::CORBA::LongLong ChangeDT;
    ::CORBA::String_var Description;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const SatusChange&);
    friend VISistream& _marshal_out(VISistream&, SatusChange&);

    friend VISostream& _marshal_in(VISostream& _strm, const SatusChange* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SatusChange*& _obj);

  };
  typedef SatusChange * SatusChange_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_SatusChange;
  extern  ::CORBA::TypeCode_ptr _tc_SatusChange_get();

   void _insert_into_any(::CORBA::Any& _a, const SatusChange& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SatusChange& _val);

  class  SatusChange_out;

  class  SatusChange_var {
    friend class SatusChange_out;
  private:
    SatusChange_ptr _ptr;
  public:
    SatusChange_var() : _ptr((SatusChange*)NULL) {}
    SatusChange_var(SatusChange *_p) : _ptr(_p) {}

    SatusChange_var(const SatusChange_var& _var) {
      _ptr = _var._ptr ? (new SatusChange(*_var._ptr)) : (SatusChange*)NULL;
    }

    virtual ~SatusChange_var() { delete _ptr; }
    SatusChange_var& operator=(SatusChange* _p);
    SatusChange_var& operator=(const SatusChange_var& _var);
    operator SatusChange*() const { return _ptr; }

    SatusChange* operator->() { return _ptr; }
    const SatusChange* operator->() const { return _ptr; }

    operator SatusChange&() { return *_ptr; }
    operator const SatusChange&() const { return *_ptr; }

    const SatusChange& in() const { return *_ptr; }
    SatusChange& inout() { return *_ptr; }
    SatusChange_ptr& out() {
      delete _ptr;
      _ptr = (SatusChange_ptr) NULL;
      return _ptr;
    }

    SatusChange_ptr _retn() {
      SatusChange_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (SatusChange_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SatusChange_var&);
    friend VISistream& _marshal_out(VISistream&, SatusChange_var&);
  };
  class  SatusChange_out {
    private:
      SatusChange_ptr& _ptr;
      static SatusChange* _nil() { return (SatusChange*)NULL; }

      void operator=(const SatusChange_out&);
      void operator=(const SatusChange_var&);
    public:
      SatusChange_out(const SatusChange_out& _o) : _ptr(_o._ptr) {}
      SatusChange_out(SatusChange_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SatusChange_out(SatusChange_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SatusChange_out& operator=(SatusChange* _p) {
        _ptr = _p;
        return *this;
      }
      operator SatusChange_ptr&() { return _ptr; }
      SatusChange_ptr& ptr() { return _ptr; }
      SatusChange* operator->() { return _ptr; }
  };
  class  SatusChangeSeq;
  typedef SatusChangeSeq* SatusChangeSeq_ptr;

  class  SatusChangeSeq : private VISResource {
  private:
    SatusChange *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static SatusChange *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(SatusChange* _data);

    SatusChangeSeq(::CORBA::ULong _max = 0);
    SatusChangeSeq(::CORBA::ULong max, ::CORBA::ULong length,
                   SatusChange *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    SatusChangeSeq(const SatusChangeSeq&);
    virtual ~SatusChangeSeq();

    SatusChangeSeq& operator=(const SatusChangeSeq&);
    SatusChangeSeq& operator=(const SatusChangeSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, SatusChange *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    SatusChange *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const SatusChange* get_buffer() const;

    SatusChange& operator[](::CORBA::ULong _index);
    const SatusChange& operator[](::CORBA::ULong _index) const;

    static SatusChangeSeq *_duplicate(SatusChangeSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(SatusChangeSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const SatusChangeSeq&);
    friend VISistream& _marshal_out(VISistream&, SatusChangeSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const SatusChangeSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, SatusChangeSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_SatusChangeSeq;
  extern  ::CORBA::TypeCode_ptr _tc_SatusChangeSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const SatusChangeSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SatusChangeSeq& _val);
  class  SatusChangeSeq_out;

  class  SatusChangeSeq_var {
    friend class SatusChangeSeq_out;
     private:
    SatusChangeSeq *_ptr;
     public:
    SatusChangeSeq_var() : _ptr((SatusChangeSeq*)NULL) {}
    SatusChangeSeq_var(SatusChangeSeq *_p) : _ptr(_p) {}
    SatusChangeSeq_var(const SatusChangeSeq_var& _var) :_ptr(SatusChangeSeq::_duplicate(_var._ptr)){}
    virtual ~SatusChangeSeq_var() { SatusChangeSeq::_release(_ptr); }
    SatusChangeSeq_var& operator=(SatusChangeSeq* _p) {
      SatusChangeSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    SatusChangeSeq_var& operator=(const SatusChangeSeq_var& _var) {
      SatusChangeSeq::_release(_ptr);
      _ptr = SatusChangeSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator SatusChangeSeq*() const { return _ptr; }

    SatusChangeSeq* operator->() { return _ptr; }
    const SatusChangeSeq* operator->() const { return _ptr; }

    operator SatusChangeSeq&() { return *_ptr; }
    operator const SatusChangeSeq&() const { return *_ptr; }

    const SatusChangeSeq& in() const { return *_ptr; }
    SatusChangeSeq& inout() { return *_ptr; }
    SatusChangeSeq_ptr & out() {
      SatusChangeSeq::_release(_ptr);
      _ptr = (SatusChangeSeq *)NULL;
      return _ptr;
    }

    SatusChangeSeq* _retn() {
      SatusChangeSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (SatusChangeSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const SatusChangeSeq_var&);
    friend VISistream& _marshal_out(VISistream&, SatusChangeSeq_var&);

    SatusChange& operator[](::CORBA::ULong _index);
    const SatusChange& operator[](::CORBA::ULong _index) const;

  };
  class  SatusChangeSeq_out {
    private:
      SatusChangeSeq_ptr& _ptr;
      static SatusChangeSeq* _nil() { return (SatusChangeSeq*)NULL; }

      void operator=(const SatusChangeSeq_out&);
      void operator=(const SatusChangeSeq_var&);
    public:
      SatusChangeSeq_out(const SatusChangeSeq_out& _o) : _ptr(_o._ptr) {}
      SatusChangeSeq_out(SatusChangeSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      SatusChangeSeq_out(SatusChangeSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      SatusChangeSeq_out& operator=(SatusChangeSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator SatusChangeSeq_ptr&() { return _ptr; }
      SatusChangeSeq_ptr& ptr() { return _ptr; }
      SatusChangeSeq* operator->() { return _ptr; }
  };
  class  ANYSeq;
  typedef ANYSeq* ANYSeq_ptr;

  class  ANYSeq : private VISResource {
  private:
    ::CORBA::Any *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Any *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Any* _data);

    ANYSeq(::CORBA::ULong _max = 0);
    ANYSeq(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::Any *_data,
           ::CORBA::Boolean release = (::CORBA::Boolean)0);
    ANYSeq(const ANYSeq&);
    virtual ~ANYSeq();

    ANYSeq& operator=(const ANYSeq&);
    ANYSeq& operator=(const ANYSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Any *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Any *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Any* get_buffer() const;

    ::CORBA::Any& operator[](::CORBA::ULong _index);
    const ::CORBA::Any& operator[](::CORBA::ULong _index) const;

    static ANYSeq *_duplicate(ANYSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(ANYSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const ANYSeq&);
    friend VISistream& _marshal_out(VISistream&, ANYSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const ANYSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ANYSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_ANYSeq;
  extern  ::CORBA::TypeCode_ptr _tc_ANYSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const ANYSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ANYSeq& _val);
  class  ANYSeq_out;

  class  ANYSeq_var {
    friend class ANYSeq_out;
     private:
    ANYSeq *_ptr;
     public:
    ANYSeq_var() : _ptr((ANYSeq*)NULL) {}
    ANYSeq_var(ANYSeq *_p) : _ptr(_p) {}
    ANYSeq_var(const ANYSeq_var& _var) :_ptr(ANYSeq::_duplicate(_var._ptr)){}
    virtual ~ANYSeq_var() { ANYSeq::_release(_ptr); }
    ANYSeq_var& operator=(ANYSeq* _p) {
      ANYSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    ANYSeq_var& operator=(const ANYSeq_var& _var) {
      ANYSeq::_release(_ptr);
      _ptr = ANYSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator ANYSeq*() const { return _ptr; }

    ANYSeq* operator->() { return _ptr; }
    const ANYSeq* operator->() const { return _ptr; }

    operator ANYSeq&() { return *_ptr; }
    operator const ANYSeq&() const { return *_ptr; }

    const ANYSeq& in() const { return *_ptr; }
    ANYSeq& inout() { return *_ptr; }
    ANYSeq_ptr & out() {
      ANYSeq::_release(_ptr);
      _ptr = (ANYSeq *)NULL;
      return _ptr;
    }

    ANYSeq* _retn() {
      ANYSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (ANYSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ANYSeq_var&);
    friend VISistream& _marshal_out(VISistream&, ANYSeq_var&);

    ::CORBA::Any& operator[](::CORBA::ULong _index);
    const ::CORBA::Any& operator[](::CORBA::ULong _index) const;

  };
  class  ANYSeq_out {
    private:
      ANYSeq_ptr& _ptr;
      static ANYSeq* _nil() { return (ANYSeq*)NULL; }

      void operator=(const ANYSeq_out&);
      void operator=(const ANYSeq_var&);
    public:
      ANYSeq_out(const ANYSeq_out& _o) : _ptr(_o._ptr) {}
      ANYSeq_out(ANYSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ANYSeq_out(ANYSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ANYSeq_out& operator=(ANYSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator ANYSeq_ptr&() { return _ptr; }
      ANYSeq_ptr& ptr() { return _ptr; }
      ANYSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_Partner
  struct  T_ELS_Partner {

    ::CORBA::Long ELSID;
    ::CORBA::Long Type;
    ::CORBA::String_var Vehicle;
    ::CORBA::String_var Name;
    ::CORBA::LongLong NotifyDT;
    ::CORBA::LongLong ArriveDT;
    ::CORBA::LongLong DepartDT;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Partner&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Partner&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Partner* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Partner*& _obj);

  };
  typedef T_ELS_Partner * T_ELS_Partner_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Partner& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Partner& _val);

  class  T_ELS_Partner_out;

  class  T_ELS_Partner_var {
    friend class T_ELS_Partner_out;
  private:
    T_ELS_Partner_ptr _ptr;
  public:
    T_ELS_Partner_var() : _ptr((T_ELS_Partner*)NULL) {}
    T_ELS_Partner_var(T_ELS_Partner *_p) : _ptr(_p) {}

    T_ELS_Partner_var(const T_ELS_Partner_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Partner(*_var._ptr)) : (T_ELS_Partner*)NULL;
    }

    virtual ~T_ELS_Partner_var() { delete _ptr; }
    T_ELS_Partner_var& operator=(T_ELS_Partner* _p);
    T_ELS_Partner_var& operator=(const T_ELS_Partner_var& _var);
    operator T_ELS_Partner*() const { return _ptr; }

    T_ELS_Partner* operator->() { return _ptr; }
    const T_ELS_Partner* operator->() const { return _ptr; }

    operator T_ELS_Partner&() { return *_ptr; }
    operator const T_ELS_Partner&() const { return *_ptr; }

    const T_ELS_Partner& in() const { return *_ptr; }
    T_ELS_Partner& inout() { return *_ptr; }
    T_ELS_Partner_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_Partner_ptr) NULL;
      return _ptr;
    }

    T_ELS_Partner_ptr _retn() {
      T_ELS_Partner_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_Partner_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Partner_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Partner_var&);
  };
  class  T_ELS_Partner_out {
    private:
      T_ELS_Partner_ptr& _ptr;
      static T_ELS_Partner* _nil() { return (T_ELS_Partner*)NULL; }

      void operator=(const T_ELS_Partner_out&);
      void operator=(const T_ELS_Partner_var&);
    public:
      T_ELS_Partner_out(const T_ELS_Partner_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Partner_out(T_ELS_Partner_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Partner_out(T_ELS_Partner_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Partner_out& operator=(T_ELS_Partner* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Partner_ptr&() { return _ptr; }
      T_ELS_Partner_ptr& ptr() { return _ptr; }
      T_ELS_Partner* operator->() { return _ptr; }
  };
  class  T_ELS_Partner_Seq;
  typedef T_ELS_Partner_Seq* T_ELS_Partner_Seq_ptr;

  class  T_ELS_Partner_Seq : private VISResource {
  private:
    T_ELS_Partner *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_ELS_Partner *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_ELS_Partner* _data);

    T_ELS_Partner_Seq(::CORBA::ULong _max = 0);
    T_ELS_Partner_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                      T_ELS_Partner *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_ELS_Partner_Seq(const T_ELS_Partner_Seq&);
    virtual ~T_ELS_Partner_Seq();

    T_ELS_Partner_Seq& operator=(const T_ELS_Partner_Seq&);
    T_ELS_Partner_Seq& operator=(const T_ELS_Partner_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 T_ELS_Partner *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_ELS_Partner *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_ELS_Partner* get_buffer() const;

    T_ELS_Partner& operator[](::CORBA::ULong _index);
    const T_ELS_Partner& operator[](::CORBA::ULong _index) const;

    static T_ELS_Partner_Seq *_duplicate(T_ELS_Partner_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_ELS_Partner_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_ELS_Partner_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Partner_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Partner_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Partner_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Partner_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Partner_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Partner_Seq& _val);
  class  T_ELS_Partner_Seq_out;

  class  T_ELS_Partner_Seq_var {
    friend class T_ELS_Partner_Seq_out;
     private:
    T_ELS_Partner_Seq *_ptr;
     public:
    T_ELS_Partner_Seq_var() : _ptr((T_ELS_Partner_Seq*)NULL) {}
    T_ELS_Partner_Seq_var(T_ELS_Partner_Seq *_p) : _ptr(_p) {}
    T_ELS_Partner_Seq_var(const T_ELS_Partner_Seq_var& _var) :_ptr(T_ELS_Partner_Seq::_duplicate(_var._ptr)){}
    virtual ~T_ELS_Partner_Seq_var() { T_ELS_Partner_Seq::_release(_ptr); }
    T_ELS_Partner_Seq_var& operator=(T_ELS_Partner_Seq* _p) {
      T_ELS_Partner_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_ELS_Partner_Seq_var& operator=(const T_ELS_Partner_Seq_var& _var) {
      T_ELS_Partner_Seq::_release(_ptr);
      _ptr = T_ELS_Partner_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_ELS_Partner_Seq*() const { return _ptr; }

    T_ELS_Partner_Seq* operator->() { return _ptr; }
    const T_ELS_Partner_Seq* operator->() const { return _ptr; }

    operator T_ELS_Partner_Seq&() { return *_ptr; }
    operator const T_ELS_Partner_Seq&() const { return *_ptr; }

    const T_ELS_Partner_Seq& in() const { return *_ptr; }
    T_ELS_Partner_Seq& inout() { return *_ptr; }
    T_ELS_Partner_Seq_ptr & out() {
      T_ELS_Partner_Seq::_release(_ptr);
      _ptr = (T_ELS_Partner_Seq *)NULL;
      return _ptr;
    }

    T_ELS_Partner_Seq* _retn() {
      T_ELS_Partner_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_ELS_Partner_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Partner_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Partner_Seq_var&);

    T_ELS_Partner& operator[](::CORBA::ULong _index);
    const T_ELS_Partner& operator[](::CORBA::ULong _index) const;

  };
  class  T_ELS_Partner_Seq_out {
    private:
      T_ELS_Partner_Seq_ptr& _ptr;
      static T_ELS_Partner_Seq* _nil() { return (T_ELS_Partner_Seq*)NULL; }

      void operator=(const T_ELS_Partner_Seq_out&);
      void operator=(const T_ELS_Partner_Seq_var&);
    public:
      T_ELS_Partner_Seq_out(const T_ELS_Partner_Seq_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Partner_Seq_out(T_ELS_Partner_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Partner_Seq_out(T_ELS_Partner_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Partner_Seq_out& operator=(T_ELS_Partner_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Partner_Seq_ptr&() { return _ptr; }
      T_ELS_Partner_Seq_ptr& ptr() { return _ptr; }
      T_ELS_Partner_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_VehInfo
  struct  T_ELS_VehInfo {

    ::CORBA::Long ELSID;
    ::CORBA::LongLong VehNotifyDT;
    ::CORBA::LongLong VehArriveDT;
    ::CORBA::LongLong VehDepartureDT;
    ::CORBA::String_var VehOfficerName;
    ::CORBA::String_var VehIDTowed;
    ::CORBA::String_var VehIDTowing;
    ::CORBA::Long VehCatTowed;
    ::CORBA::Long VehCatTowing;
    ::CORBA::String_var VehTowingCom;
    ::CORBA::String_var VehEMASTCReport;
    ::CORBA::String_var VehCPBLLOT;
    ::CORBA::Long VehTowingType;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehInfo&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehInfo&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_VehInfo* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_VehInfo*& _obj);

  };
  typedef T_ELS_VehInfo * T_ELS_VehInfo_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_VehInfo& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_VehInfo& _val);

  class  T_ELS_VehInfo_out;

  class  T_ELS_VehInfo_var {
    friend class T_ELS_VehInfo_out;
  private:
    T_ELS_VehInfo_ptr _ptr;
  public:
    T_ELS_VehInfo_var() : _ptr((T_ELS_VehInfo*)NULL) {}
    T_ELS_VehInfo_var(T_ELS_VehInfo *_p) : _ptr(_p) {}

    T_ELS_VehInfo_var(const T_ELS_VehInfo_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_VehInfo(*_var._ptr)) : (T_ELS_VehInfo*)NULL;
    }

    virtual ~T_ELS_VehInfo_var() { delete _ptr; }
    T_ELS_VehInfo_var& operator=(T_ELS_VehInfo* _p);
    T_ELS_VehInfo_var& operator=(const T_ELS_VehInfo_var& _var);
    operator T_ELS_VehInfo*() const { return _ptr; }

    T_ELS_VehInfo* operator->() { return _ptr; }
    const T_ELS_VehInfo* operator->() const { return _ptr; }

    operator T_ELS_VehInfo&() { return *_ptr; }
    operator const T_ELS_VehInfo&() const { return *_ptr; }

    const T_ELS_VehInfo& in() const { return *_ptr; }
    T_ELS_VehInfo& inout() { return *_ptr; }
    T_ELS_VehInfo_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_VehInfo_ptr) NULL;
      return _ptr;
    }

    T_ELS_VehInfo_ptr _retn() {
      T_ELS_VehInfo_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_VehInfo_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehInfo_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehInfo_var&);
  };
  class  T_ELS_VehInfo_out {
    private:
      T_ELS_VehInfo_ptr& _ptr;
      static T_ELS_VehInfo* _nil() { return (T_ELS_VehInfo*)NULL; }

      void operator=(const T_ELS_VehInfo_out&);
      void operator=(const T_ELS_VehInfo_var&);
    public:
      T_ELS_VehInfo_out(const T_ELS_VehInfo_out& _o) : _ptr(_o._ptr) {}
      T_ELS_VehInfo_out(T_ELS_VehInfo_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_VehInfo_out(T_ELS_VehInfo_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_VehInfo_out& operator=(T_ELS_VehInfo* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_VehInfo_ptr&() { return _ptr; }
      T_ELS_VehInfo_ptr& ptr() { return _ptr; }
      T_ELS_VehInfo* operator->() { return _ptr; }
  };
  class  T_ELS_VehInfo_Seq;
  typedef T_ELS_VehInfo_Seq* T_ELS_VehInfo_Seq_ptr;

  class  T_ELS_VehInfo_Seq : private VISResource {
  private:
    T_ELS_VehInfo *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_ELS_VehInfo *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_ELS_VehInfo* _data);

    T_ELS_VehInfo_Seq(::CORBA::ULong _max = 0);
    T_ELS_VehInfo_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                      T_ELS_VehInfo *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_ELS_VehInfo_Seq(const T_ELS_VehInfo_Seq&);
    virtual ~T_ELS_VehInfo_Seq();

    T_ELS_VehInfo_Seq& operator=(const T_ELS_VehInfo_Seq&);
    T_ELS_VehInfo_Seq& operator=(const T_ELS_VehInfo_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 T_ELS_VehInfo *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_ELS_VehInfo *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_ELS_VehInfo* get_buffer() const;

    T_ELS_VehInfo& operator[](::CORBA::ULong _index);
    const T_ELS_VehInfo& operator[](::CORBA::ULong _index) const;

    static T_ELS_VehInfo_Seq *_duplicate(T_ELS_VehInfo_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_ELS_VehInfo_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehInfo_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehInfo_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_VehInfo_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_VehInfo_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehInfo_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_VehInfo_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_VehInfo_Seq& _val);
  class  T_ELS_VehInfo_Seq_out;

  class  T_ELS_VehInfo_Seq_var {
    friend class T_ELS_VehInfo_Seq_out;
     private:
    T_ELS_VehInfo_Seq *_ptr;
     public:
    T_ELS_VehInfo_Seq_var() : _ptr((T_ELS_VehInfo_Seq*)NULL) {}
    T_ELS_VehInfo_Seq_var(T_ELS_VehInfo_Seq *_p) : _ptr(_p) {}
    T_ELS_VehInfo_Seq_var(const T_ELS_VehInfo_Seq_var& _var) :_ptr(T_ELS_VehInfo_Seq::_duplicate(_var._ptr)){}
    virtual ~T_ELS_VehInfo_Seq_var() { T_ELS_VehInfo_Seq::_release(_ptr); }
    T_ELS_VehInfo_Seq_var& operator=(T_ELS_VehInfo_Seq* _p) {
      T_ELS_VehInfo_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_ELS_VehInfo_Seq_var& operator=(const T_ELS_VehInfo_Seq_var& _var) {
      T_ELS_VehInfo_Seq::_release(_ptr);
      _ptr = T_ELS_VehInfo_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_ELS_VehInfo_Seq*() const { return _ptr; }

    T_ELS_VehInfo_Seq* operator->() { return _ptr; }
    const T_ELS_VehInfo_Seq* operator->() const { return _ptr; }

    operator T_ELS_VehInfo_Seq&() { return *_ptr; }
    operator const T_ELS_VehInfo_Seq&() const { return *_ptr; }

    const T_ELS_VehInfo_Seq& in() const { return *_ptr; }
    T_ELS_VehInfo_Seq& inout() { return *_ptr; }
    T_ELS_VehInfo_Seq_ptr & out() {
      T_ELS_VehInfo_Seq::_release(_ptr);
      _ptr = (T_ELS_VehInfo_Seq *)NULL;
      return _ptr;
    }

    T_ELS_VehInfo_Seq* _retn() {
      T_ELS_VehInfo_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_ELS_VehInfo_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehInfo_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehInfo_Seq_var&);

    T_ELS_VehInfo& operator[](::CORBA::ULong _index);
    const T_ELS_VehInfo& operator[](::CORBA::ULong _index) const;

  };
  class  T_ELS_VehInfo_Seq_out {
    private:
      T_ELS_VehInfo_Seq_ptr& _ptr;
      static T_ELS_VehInfo_Seq* _nil() { return (T_ELS_VehInfo_Seq*)NULL; }

      void operator=(const T_ELS_VehInfo_Seq_out&);
      void operator=(const T_ELS_VehInfo_Seq_var&);
    public:
      T_ELS_VehInfo_Seq_out(const T_ELS_VehInfo_Seq_out& _o) : _ptr(_o._ptr) {}
      T_ELS_VehInfo_Seq_out(T_ELS_VehInfo_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_VehInfo_Seq_out(T_ELS_VehInfo_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_VehInfo_Seq_out& operator=(T_ELS_VehInfo_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_VehInfo_Seq_ptr&() { return _ptr; }
      T_ELS_VehInfo_Seq_ptr& ptr() { return _ptr; }
      T_ELS_VehInfo_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS
  struct  T_ELS {

    ::CORBA::Long ELSID;
    ::CORBA::Long Detector;
    ::CORBA::String_var OtherDetector;
    ::CORBA::Long Direction;
    ::CORBA::LongLong StartDT;
    ::CORBA::LongLong EndDT;
    ::CORBA::Float UpstreamRP;
    ::CORBA::Float DownstreamRP;
    ::CORBA::Float KBUpstreamRP;
    ::CORBA::Float KBDownstreamRP;
    ::CORBA::String_var Comment;
    ::CORBA::Long SHDir1;
    ::CORBA::Long Lane1Dir1;
    ::CORBA::Long Lane2Dir1;
    ::CORBA::Long Lane3Dir1;
    ::CORBA::Long Lane4Dir1;
    ::CORBA::Long Lane5Dir1;
    ::CORBA::Long SHDir2;
    ::CORBA::Long Lane1Dir2;
    ::CORBA::Long Lane2Dir2;
    ::CORBA::Long Lane3Dir2;
    ::CORBA::Long Lane4Dir2;
    ::CORBA::Long Lane5Dir2;
    ::CORBA::Long EventType;
    ::CORBA::Long EventQualif;
    ::CORBA::LongLong ExCode;
    ::CORBA::LongLong CauseELS;
    ::CORBA::Long LocType;
    ::CORBA::String_var LocEquip;
    ::CORBA::String_var LocCode;
    ::CORBA::Long Simulated;
    ::CORBA::String_var CaptureImage;
    ::CORBA::String_var PTZ;
    ::CORBA::Long Zone_ID;
    ::CORBA::Long IR_ID;
    ::CORBA::Float St_Pt_X;
    ::CORBA::Float St_Pt_Y;
    ::CORBA::Float End_Pt_X;
    ::CORBA::Float End_Pt_Y;
    T_ELS_Partner_Seq Partners;
    T_ELS_VehInfo_Seq Vehicles;
    ::CORBA::Any els_type;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS&);
    friend VISistream& _marshal_out(VISistream&, T_ELS&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS*& _obj);

  };
  typedef T_ELS * T_ELS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS& _val);

  class  T_ELS_out;

  class  T_ELS_var {
    friend class T_ELS_out;
  private:
    T_ELS_ptr _ptr;
  public:
    T_ELS_var() : _ptr((T_ELS*)NULL) {}
    T_ELS_var(T_ELS *_p) : _ptr(_p) {}

    T_ELS_var(const T_ELS_var& _var) {
      _ptr = _var._ptr ? (new T_ELS(*_var._ptr)) : (T_ELS*)NULL;
    }

    virtual ~T_ELS_var() { delete _ptr; }
    T_ELS_var& operator=(T_ELS* _p);
    T_ELS_var& operator=(const T_ELS_var& _var);
    operator T_ELS*() const { return _ptr; }

    T_ELS* operator->() { return _ptr; }
    const T_ELS* operator->() const { return _ptr; }

    operator T_ELS&() { return *_ptr; }
    operator const T_ELS&() const { return *_ptr; }

    const T_ELS& in() const { return *_ptr; }
    T_ELS& inout() { return *_ptr; }
    T_ELS_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_ptr) NULL;
      return _ptr;
    }

    T_ELS_ptr _retn() {
      T_ELS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_var&);
  };
  class  T_ELS_out {
    private:
      T_ELS_ptr& _ptr;
      static T_ELS* _nil() { return (T_ELS*)NULL; }

      void operator=(const T_ELS_out&);
      void operator=(const T_ELS_var&);
    public:
      T_ELS_out(const T_ELS_out& _o) : _ptr(_o._ptr) {}
      T_ELS_out(T_ELS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_out(T_ELS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_out& operator=(T_ELS* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_ptr&() { return _ptr; }
      T_ELS_ptr& ptr() { return _ptr; }
      T_ELS* operator->() { return _ptr; }
  };
  class  T_ELS_Seq;
  typedef T_ELS_Seq* T_ELS_Seq_ptr;

  class  T_ELS_Seq : private VISResource {
  private:
    T_ELS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_ELS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_ELS* _data);

    T_ELS_Seq(::CORBA::ULong _max = 0);
    T_ELS_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_ELS *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_ELS_Seq(const T_ELS_Seq&);
    virtual ~T_ELS_Seq();

    T_ELS_Seq& operator=(const T_ELS_Seq&);
    T_ELS_Seq& operator=(const T_ELS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_ELS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_ELS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_ELS* get_buffer() const;

    T_ELS& operator[](::CORBA::ULong _index);
    const T_ELS& operator[](::CORBA::ULong _index) const;

    static T_ELS_Seq *_duplicate(T_ELS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_ELS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_ELS_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Seq& _val);
  class  T_ELS_Seq_out;

  class  T_ELS_Seq_var {
    friend class T_ELS_Seq_out;
     private:
    T_ELS_Seq *_ptr;
     public:
    T_ELS_Seq_var() : _ptr((T_ELS_Seq*)NULL) {}
    T_ELS_Seq_var(T_ELS_Seq *_p) : _ptr(_p) {}
    T_ELS_Seq_var(const T_ELS_Seq_var& _var) :_ptr(T_ELS_Seq::_duplicate(_var._ptr)){}
    virtual ~T_ELS_Seq_var() { T_ELS_Seq::_release(_ptr); }
    T_ELS_Seq_var& operator=(T_ELS_Seq* _p) {
      T_ELS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_ELS_Seq_var& operator=(const T_ELS_Seq_var& _var) {
      T_ELS_Seq::_release(_ptr);
      _ptr = T_ELS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_ELS_Seq*() const { return _ptr; }

    T_ELS_Seq* operator->() { return _ptr; }
    const T_ELS_Seq* operator->() const { return _ptr; }

    operator T_ELS_Seq&() { return *_ptr; }
    operator const T_ELS_Seq&() const { return *_ptr; }

    const T_ELS_Seq& in() const { return *_ptr; }
    T_ELS_Seq& inout() { return *_ptr; }
    T_ELS_Seq_ptr & out() {
      T_ELS_Seq::_release(_ptr);
      _ptr = (T_ELS_Seq *)NULL;
      return _ptr;
    }

    T_ELS_Seq* _retn() {
      T_ELS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_ELS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Seq_var&);

    T_ELS& operator[](::CORBA::ULong _index);
    const T_ELS& operator[](::CORBA::ULong _index) const;

  };
  class  T_ELS_Seq_out {
    private:
      T_ELS_Seq_ptr& _ptr;
      static T_ELS_Seq* _nil() { return (T_ELS_Seq*)NULL; }

      void operator=(const T_ELS_Seq_out&);
      void operator=(const T_ELS_Seq_var&);
    public:
      T_ELS_Seq_out(const T_ELS_Seq_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Seq_out(T_ELS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Seq_out(T_ELS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Seq_out& operator=(T_ELS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Seq_ptr&() { return _ptr; }
      T_ELS_Seq_ptr& ptr() { return _ptr; }
      T_ELS_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_Accident
  struct  T_ELS_Accident {

    ::CORBA::Long ELSID;
    ::CORBA::Long RoadState;
    ::CORBA::Long AccType;
    ::CORBA::String_var AccTypeOther;
    ::CORBA::Long NumKilled;
    ::CORBA::Long NumSeriousInjury;
    ::CORBA::Long NumSlightInjury;
    ::CORBA::String_var DamageGov;
    ::CORBA::Long AccDangerType;
    ::CORBA::String_var AccDangerOTher;
    ::CORBA::LongLong DTRemShd;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Accident&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Accident&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Accident* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Accident*& _obj);

  };
  typedef T_ELS_Accident * T_ELS_Accident_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Accident;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Accident_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Accident& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Accident& _val);

  class  T_ELS_Accident_out;

  class  T_ELS_Accident_var {
    friend class T_ELS_Accident_out;
  private:
    T_ELS_Accident_ptr _ptr;
  public:
    T_ELS_Accident_var() : _ptr((T_ELS_Accident*)NULL) {}
    T_ELS_Accident_var(T_ELS_Accident *_p) : _ptr(_p) {}

    T_ELS_Accident_var(const T_ELS_Accident_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Accident(*_var._ptr)) : (T_ELS_Accident*)NULL;
    }

    virtual ~T_ELS_Accident_var() { delete _ptr; }
    T_ELS_Accident_var& operator=(T_ELS_Accident* _p);
    T_ELS_Accident_var& operator=(const T_ELS_Accident_var& _var);
    operator T_ELS_Accident*() const { return _ptr; }

    T_ELS_Accident* operator->() { return _ptr; }
    const T_ELS_Accident* operator->() const { return _ptr; }

    operator T_ELS_Accident&() { return *_ptr; }
    operator const T_ELS_Accident&() const { return *_ptr; }

    const T_ELS_Accident& in() const { return *_ptr; }
    T_ELS_Accident& inout() { return *_ptr; }
    T_ELS_Accident_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_Accident_ptr) NULL;
      return _ptr;
    }

    T_ELS_Accident_ptr _retn() {
      T_ELS_Accident_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_Accident_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Accident_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Accident_var&);
  };
  class  T_ELS_Accident_out {
    private:
      T_ELS_Accident_ptr& _ptr;
      static T_ELS_Accident* _nil() { return (T_ELS_Accident*)NULL; }

      void operator=(const T_ELS_Accident_out&);
      void operator=(const T_ELS_Accident_var&);
    public:
      T_ELS_Accident_out(const T_ELS_Accident_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Accident_out(T_ELS_Accident_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Accident_out(T_ELS_Accident_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Accident_out& operator=(T_ELS_Accident* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Accident_ptr&() { return _ptr; }
      T_ELS_Accident_ptr& ptr() { return _ptr; }
      T_ELS_Accident* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_Roadwork
  struct  T_ELS_Roadwork {

    ::CORBA::Long ELSID;
    ::CORBA::String_var Permit;
    ::CORBA::String_var Contractor;
    ::CORBA::String_var Supervisor;
    ::CORBA::String_var Handphone;
    ::CORBA::Long RoadworkType;
    ::CORBA::String_var MaintComment;
    ::CORBA::String_var RepairComment;
    ::CORBA::String_var TypeOther;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Roadwork&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Roadwork&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Roadwork* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Roadwork*& _obj);

  };
  typedef T_ELS_Roadwork * T_ELS_Roadwork_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadwork;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadwork_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Roadwork& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Roadwork& _val);

  class  T_ELS_Roadwork_out;

  class  T_ELS_Roadwork_var {
    friend class T_ELS_Roadwork_out;
  private:
    T_ELS_Roadwork_ptr _ptr;
  public:
    T_ELS_Roadwork_var() : _ptr((T_ELS_Roadwork*)NULL) {}
    T_ELS_Roadwork_var(T_ELS_Roadwork *_p) : _ptr(_p) {}

    T_ELS_Roadwork_var(const T_ELS_Roadwork_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Roadwork(*_var._ptr)) : (T_ELS_Roadwork*)NULL;
    }

    virtual ~T_ELS_Roadwork_var() { delete _ptr; }
    T_ELS_Roadwork_var& operator=(T_ELS_Roadwork* _p);
    T_ELS_Roadwork_var& operator=(const T_ELS_Roadwork_var& _var);
    operator T_ELS_Roadwork*() const { return _ptr; }

    T_ELS_Roadwork* operator->() { return _ptr; }
    const T_ELS_Roadwork* operator->() const { return _ptr; }

    operator T_ELS_Roadwork&() { return *_ptr; }
    operator const T_ELS_Roadwork&() const { return *_ptr; }

    const T_ELS_Roadwork& in() const { return *_ptr; }
    T_ELS_Roadwork& inout() { return *_ptr; }
    T_ELS_Roadwork_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_Roadwork_ptr) NULL;
      return _ptr;
    }

    T_ELS_Roadwork_ptr _retn() {
      T_ELS_Roadwork_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_Roadwork_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Roadwork_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Roadwork_var&);
  };
  class  T_ELS_Roadwork_out {
    private:
      T_ELS_Roadwork_ptr& _ptr;
      static T_ELS_Roadwork* _nil() { return (T_ELS_Roadwork*)NULL; }

      void operator=(const T_ELS_Roadwork_out&);
      void operator=(const T_ELS_Roadwork_var&);
    public:
      T_ELS_Roadwork_out(const T_ELS_Roadwork_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Roadwork_out(T_ELS_Roadwork_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Roadwork_out(T_ELS_Roadwork_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Roadwork_out& operator=(T_ELS_Roadwork* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Roadwork_ptr&() { return _ptr; }
      T_ELS_Roadwork_ptr& ptr() { return _ptr; }
      T_ELS_Roadwork* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_VehicleBreakdown
  struct  T_ELS_VehicleBreakdown {

    ::CORBA::Long ELSID;
    ::CORBA::Long BreakType;
    ::CORBA::String_var BreakTypeOther;
    ::CORBA::Long DangerType;
    ::CORBA::String_var DangerTypeOther;
    ::CORBA::String_var DamageVeh;
    ::CORBA::LongLong DTRemShd;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehicleBreakdown&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehicleBreakdown&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_VehicleBreakdown* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_VehicleBreakdown*& _obj);

  };
  typedef T_ELS_VehicleBreakdown * T_ELS_VehicleBreakdown_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehicleBreakdown;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_VehicleBreakdown_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_VehicleBreakdown& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_VehicleBreakdown& _val);

  class  T_ELS_VehicleBreakdown_out;

  class  T_ELS_VehicleBreakdown_var {
    friend class T_ELS_VehicleBreakdown_out;
  private:
    T_ELS_VehicleBreakdown_ptr _ptr;
  public:
    T_ELS_VehicleBreakdown_var() : _ptr((T_ELS_VehicleBreakdown*)NULL) {}
    T_ELS_VehicleBreakdown_var(T_ELS_VehicleBreakdown *_p) : _ptr(_p) {}

    T_ELS_VehicleBreakdown_var(const T_ELS_VehicleBreakdown_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_VehicleBreakdown(*_var._ptr)) : (T_ELS_VehicleBreakdown*)NULL;
    }

    virtual ~T_ELS_VehicleBreakdown_var() { delete _ptr; }
    T_ELS_VehicleBreakdown_var& operator=(T_ELS_VehicleBreakdown* _p);
    T_ELS_VehicleBreakdown_var& operator=(const T_ELS_VehicleBreakdown_var& _var);
    operator T_ELS_VehicleBreakdown*() const { return _ptr; }

    T_ELS_VehicleBreakdown* operator->() { return _ptr; }
    const T_ELS_VehicleBreakdown* operator->() const { return _ptr; }

    operator T_ELS_VehicleBreakdown&() { return *_ptr; }
    operator const T_ELS_VehicleBreakdown&() const { return *_ptr; }

    const T_ELS_VehicleBreakdown& in() const { return *_ptr; }
    T_ELS_VehicleBreakdown& inout() { return *_ptr; }
    T_ELS_VehicleBreakdown_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_VehicleBreakdown_ptr) NULL;
      return _ptr;
    }

    T_ELS_VehicleBreakdown_ptr _retn() {
      T_ELS_VehicleBreakdown_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_VehicleBreakdown_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_VehicleBreakdown_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_VehicleBreakdown_var&);
  };
  class  T_ELS_VehicleBreakdown_out {
    private:
      T_ELS_VehicleBreakdown_ptr& _ptr;
      static T_ELS_VehicleBreakdown* _nil() { return (T_ELS_VehicleBreakdown*)NULL; }

      void operator=(const T_ELS_VehicleBreakdown_out&);
      void operator=(const T_ELS_VehicleBreakdown_var&);
    public:
      T_ELS_VehicleBreakdown_out(const T_ELS_VehicleBreakdown_out& _o) : _ptr(_o._ptr) {}
      T_ELS_VehicleBreakdown_out(T_ELS_VehicleBreakdown_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_VehicleBreakdown_out(T_ELS_VehicleBreakdown_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_VehicleBreakdown_out& operator=(T_ELS_VehicleBreakdown* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_VehicleBreakdown_ptr&() { return _ptr; }
      T_ELS_VehicleBreakdown_ptr& ptr() { return _ptr; }
      T_ELS_VehicleBreakdown* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_UnattendedVehicle
  struct  T_ELS_UnattendedVehicle {

    ::CORBA::Long ELSID;
    ::CORBA::String_var Valuables;
    ::CORBA::Long Clearance;
    ::CORBA::String_var TPID;
    ::CORBA::Long DangerType;
    ::CORBA::String_var DangerTypeOther;
    ::CORBA::String_var Others;
    ::CORBA::String_var DamGov;
    ::CORBA::LongLong DTRemShd;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_UnattendedVehicle&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_UnattendedVehicle&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_UnattendedVehicle* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_UnattendedVehicle*& _obj);

  };
  typedef T_ELS_UnattendedVehicle * T_ELS_UnattendedVehicle_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_UnattendedVehicle;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_UnattendedVehicle_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_UnattendedVehicle& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_UnattendedVehicle& _val);

  class  T_ELS_UnattendedVehicle_out;

  class  T_ELS_UnattendedVehicle_var {
    friend class T_ELS_UnattendedVehicle_out;
  private:
    T_ELS_UnattendedVehicle_ptr _ptr;
  public:
    T_ELS_UnattendedVehicle_var() : _ptr((T_ELS_UnattendedVehicle*)NULL) {}
    T_ELS_UnattendedVehicle_var(T_ELS_UnattendedVehicle *_p) : _ptr(_p) {}

    T_ELS_UnattendedVehicle_var(const T_ELS_UnattendedVehicle_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_UnattendedVehicle(*_var._ptr)) : (T_ELS_UnattendedVehicle*)NULL;
    }

    virtual ~T_ELS_UnattendedVehicle_var() { delete _ptr; }
    T_ELS_UnattendedVehicle_var& operator=(T_ELS_UnattendedVehicle* _p);
    T_ELS_UnattendedVehicle_var& operator=(const T_ELS_UnattendedVehicle_var& _var);
    operator T_ELS_UnattendedVehicle*() const { return _ptr; }

    T_ELS_UnattendedVehicle* operator->() { return _ptr; }
    const T_ELS_UnattendedVehicle* operator->() const { return _ptr; }

    operator T_ELS_UnattendedVehicle&() { return *_ptr; }
    operator const T_ELS_UnattendedVehicle&() const { return *_ptr; }

    const T_ELS_UnattendedVehicle& in() const { return *_ptr; }
    T_ELS_UnattendedVehicle& inout() { return *_ptr; }
    T_ELS_UnattendedVehicle_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_UnattendedVehicle_ptr) NULL;
      return _ptr;
    }

    T_ELS_UnattendedVehicle_ptr _retn() {
      T_ELS_UnattendedVehicle_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_UnattendedVehicle_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_UnattendedVehicle_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_UnattendedVehicle_var&);
  };
  class  T_ELS_UnattendedVehicle_out {
    private:
      T_ELS_UnattendedVehicle_ptr& _ptr;
      static T_ELS_UnattendedVehicle* _nil() { return (T_ELS_UnattendedVehicle*)NULL; }

      void operator=(const T_ELS_UnattendedVehicle_out&);
      void operator=(const T_ELS_UnattendedVehicle_var&);
    public:
      T_ELS_UnattendedVehicle_out(const T_ELS_UnattendedVehicle_out& _o) : _ptr(_o._ptr) {}
      T_ELS_UnattendedVehicle_out(T_ELS_UnattendedVehicle_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_UnattendedVehicle_out(T_ELS_UnattendedVehicle_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_UnattendedVehicle_out& operator=(T_ELS_UnattendedVehicle* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_UnattendedVehicle_ptr&() { return _ptr; }
      T_ELS_UnattendedVehicle_ptr& ptr() { return _ptr; }
      T_ELS_UnattendedVehicle* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_Weather
  struct  T_ELS_Weather {

    ::CORBA::Long ELSID;
    ::CORBA::Long Condition;
    ::CORBA::Long Event;
    ::CORBA::Long Opinion;
    ::CORBA::Long Visibility;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Weather&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Weather&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Weather* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Weather*& _obj);

  };
  typedef T_ELS_Weather * T_ELS_Weather_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Weather;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Weather_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Weather& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Weather& _val);

  class  T_ELS_Weather_var {
  private:
    T_ELS_Weather_ptr _ptr;
  public:
    T_ELS_Weather_var() : _ptr((T_ELS_Weather*)NULL) {}
    T_ELS_Weather_var(T_ELS_Weather *_p) : _ptr(_p) {}

    T_ELS_Weather_var(const T_ELS_Weather_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Weather(*_var._ptr)) : (T_ELS_Weather*)NULL;
    }

    virtual ~T_ELS_Weather_var() { delete _ptr; }
    T_ELS_Weather_var& operator=(T_ELS_Weather* _p);
    T_ELS_Weather_var& operator=(const T_ELS_Weather_var& _var);
    operator T_ELS_Weather*() const { return _ptr; }

    T_ELS_Weather* operator->() { return _ptr; }
    const T_ELS_Weather* operator->() const { return _ptr; }

    operator T_ELS_Weather&() { return *_ptr; }
    operator const T_ELS_Weather&() const { return *_ptr; }

    const T_ELS_Weather& in() const { return *_ptr; }
    T_ELS_Weather& inout() { return *_ptr; }
    T_ELS_Weather& out() { return *_ptr; }
    T_ELS_Weather _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Weather_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Weather_var&);
  };
  typedef T_ELS_Weather& T_ELS_Weather_out;
  // idl struct: itransport::T_ELS_Obstacle
  struct  T_ELS_Obstacle {

    ::CORBA::Long ELSID;
    ::CORBA::Long ObjectType;
    ::CORBA::LongLong RemovalDT;
    ::CORBA::String_var Other;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Obstacle&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Obstacle&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Obstacle* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Obstacle*& _obj);

  };
  typedef T_ELS_Obstacle * T_ELS_Obstacle_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Obstacle;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Obstacle_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Obstacle& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Obstacle& _val);

  class  T_ELS_Obstacle_out;

  class  T_ELS_Obstacle_var {
    friend class T_ELS_Obstacle_out;
  private:
    T_ELS_Obstacle_ptr _ptr;
  public:
    T_ELS_Obstacle_var() : _ptr((T_ELS_Obstacle*)NULL) {}
    T_ELS_Obstacle_var(T_ELS_Obstacle *_p) : _ptr(_p) {}

    T_ELS_Obstacle_var(const T_ELS_Obstacle_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Obstacle(*_var._ptr)) : (T_ELS_Obstacle*)NULL;
    }

    virtual ~T_ELS_Obstacle_var() { delete _ptr; }
    T_ELS_Obstacle_var& operator=(T_ELS_Obstacle* _p);
    T_ELS_Obstacle_var& operator=(const T_ELS_Obstacle_var& _var);
    operator T_ELS_Obstacle*() const { return _ptr; }

    T_ELS_Obstacle* operator->() { return _ptr; }
    const T_ELS_Obstacle* operator->() const { return _ptr; }

    operator T_ELS_Obstacle&() { return *_ptr; }
    operator const T_ELS_Obstacle&() const { return *_ptr; }

    const T_ELS_Obstacle& in() const { return *_ptr; }
    T_ELS_Obstacle& inout() { return *_ptr; }
    T_ELS_Obstacle_ptr& out() {
      delete _ptr;
      _ptr = (T_ELS_Obstacle_ptr) NULL;
      return _ptr;
    }

    T_ELS_Obstacle_ptr _retn() {
      T_ELS_Obstacle_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_ELS_Obstacle_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Obstacle_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Obstacle_var&);
  };
  class  T_ELS_Obstacle_out {
    private:
      T_ELS_Obstacle_ptr& _ptr;
      static T_ELS_Obstacle* _nil() { return (T_ELS_Obstacle*)NULL; }

      void operator=(const T_ELS_Obstacle_out&);
      void operator=(const T_ELS_Obstacle_var&);
    public:
      T_ELS_Obstacle_out(const T_ELS_Obstacle_out& _o) : _ptr(_o._ptr) {}
      T_ELS_Obstacle_out(T_ELS_Obstacle_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_ELS_Obstacle_out(T_ELS_Obstacle_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_ELS_Obstacle_out& operator=(T_ELS_Obstacle* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_ELS_Obstacle_ptr&() { return _ptr; }
      T_ELS_Obstacle_ptr& ptr() { return _ptr; }
      T_ELS_Obstacle* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_ELS_SlowTraffic
  struct  T_ELS_SlowTraffic {

    ::CORBA::Long ELSID;
    ::CORBA::Long TrafficState;
    ::CORBA::Long CongestionLength;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_SlowTraffic&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_SlowTraffic&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_SlowTraffic* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_SlowTraffic*& _obj);

  };
  typedef T_ELS_SlowTraffic * T_ELS_SlowTraffic_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_SlowTraffic;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_SlowTraffic_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_SlowTraffic& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_SlowTraffic& _val);

  class  T_ELS_SlowTraffic_var {
  private:
    T_ELS_SlowTraffic_ptr _ptr;
  public:
    T_ELS_SlowTraffic_var() : _ptr((T_ELS_SlowTraffic*)NULL) {}
    T_ELS_SlowTraffic_var(T_ELS_SlowTraffic *_p) : _ptr(_p) {}

    T_ELS_SlowTraffic_var(const T_ELS_SlowTraffic_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_SlowTraffic(*_var._ptr)) : (T_ELS_SlowTraffic*)NULL;
    }

    virtual ~T_ELS_SlowTraffic_var() { delete _ptr; }
    T_ELS_SlowTraffic_var& operator=(T_ELS_SlowTraffic* _p);
    T_ELS_SlowTraffic_var& operator=(const T_ELS_SlowTraffic_var& _var);
    operator T_ELS_SlowTraffic*() const { return _ptr; }

    T_ELS_SlowTraffic* operator->() { return _ptr; }
    const T_ELS_SlowTraffic* operator->() const { return _ptr; }

    operator T_ELS_SlowTraffic&() { return *_ptr; }
    operator const T_ELS_SlowTraffic&() const { return *_ptr; }

    const T_ELS_SlowTraffic& in() const { return *_ptr; }
    T_ELS_SlowTraffic& inout() { return *_ptr; }
    T_ELS_SlowTraffic& out() { return *_ptr; }
    T_ELS_SlowTraffic _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_SlowTraffic_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_SlowTraffic_var&);
  };
  typedef T_ELS_SlowTraffic& T_ELS_SlowTraffic_out;
  // idl struct: itransport::T_ELS_Roadblock
  struct  T_ELS_Roadblock {

    ::CORBA::Long ELSID;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Roadblock&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Roadblock&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Roadblock* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Roadblock*& _obj);

  };
  typedef T_ELS_Roadblock * T_ELS_Roadblock_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadblock;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Roadblock_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Roadblock& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Roadblock& _val);

  class  T_ELS_Roadblock_var {
  private:
    T_ELS_Roadblock_ptr _ptr;
  public:
    T_ELS_Roadblock_var() : _ptr((T_ELS_Roadblock*)NULL) {}
    T_ELS_Roadblock_var(T_ELS_Roadblock *_p) : _ptr(_p) {}

    T_ELS_Roadblock_var(const T_ELS_Roadblock_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Roadblock(*_var._ptr)) : (T_ELS_Roadblock*)NULL;
    }

    virtual ~T_ELS_Roadblock_var() { delete _ptr; }
    T_ELS_Roadblock_var& operator=(T_ELS_Roadblock* _p);
    T_ELS_Roadblock_var& operator=(const T_ELS_Roadblock_var& _var);
    operator T_ELS_Roadblock*() const { return _ptr; }

    T_ELS_Roadblock* operator->() { return _ptr; }
    const T_ELS_Roadblock* operator->() const { return _ptr; }

    operator T_ELS_Roadblock&() { return *_ptr; }
    operator const T_ELS_Roadblock&() const { return *_ptr; }

    const T_ELS_Roadblock& in() const { return *_ptr; }
    T_ELS_Roadblock& inout() { return *_ptr; }
    T_ELS_Roadblock& out() { return *_ptr; }
    T_ELS_Roadblock _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Roadblock_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Roadblock_var&);
  };
  typedef T_ELS_Roadblock& T_ELS_Roadblock_out;
  // idl struct: itransport::T_ELS_Misc
  struct  T_ELS_Misc {

    ::CORBA::Long ELSID;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Misc&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Misc&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Misc* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Misc*& _obj);

  };
  typedef T_ELS_Misc * T_ELS_Misc_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Misc;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Misc_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Misc& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Misc& _val);

  class  T_ELS_Misc_var {
  private:
    T_ELS_Misc_ptr _ptr;
  public:
    T_ELS_Misc_var() : _ptr((T_ELS_Misc*)NULL) {}
    T_ELS_Misc_var(T_ELS_Misc *_p) : _ptr(_p) {}

    T_ELS_Misc_var(const T_ELS_Misc_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Misc(*_var._ptr)) : (T_ELS_Misc*)NULL;
    }

    virtual ~T_ELS_Misc_var() { delete _ptr; }
    T_ELS_Misc_var& operator=(T_ELS_Misc* _p);
    T_ELS_Misc_var& operator=(const T_ELS_Misc_var& _var);
    operator T_ELS_Misc*() const { return _ptr; }

    T_ELS_Misc* operator->() { return _ptr; }
    const T_ELS_Misc* operator->() const { return _ptr; }

    operator T_ELS_Misc&() { return *_ptr; }
    operator const T_ELS_Misc&() const { return *_ptr; }

    const T_ELS_Misc& in() const { return *_ptr; }
    T_ELS_Misc& inout() { return *_ptr; }
    T_ELS_Misc& out() { return *_ptr; }
    T_ELS_Misc _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Misc_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Misc_var&);
  };
  typedef T_ELS_Misc& T_ELS_Misc_out;
  // idl struct: itransport::T_ELS_Diversion
  struct  T_ELS_Diversion {

    ::CORBA::Long ELSID;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Diversion&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Diversion&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_ELS_Diversion* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_ELS_Diversion*& _obj);

  };
  typedef T_ELS_Diversion * T_ELS_Diversion_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Diversion;
  extern  ::CORBA::TypeCode_ptr _tc_T_ELS_Diversion_get();

   void _insert_into_any(::CORBA::Any& _a, const T_ELS_Diversion& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_ELS_Diversion& _val);

  class  T_ELS_Diversion_var {
  private:
    T_ELS_Diversion_ptr _ptr;
  public:
    T_ELS_Diversion_var() : _ptr((T_ELS_Diversion*)NULL) {}
    T_ELS_Diversion_var(T_ELS_Diversion *_p) : _ptr(_p) {}

    T_ELS_Diversion_var(const T_ELS_Diversion_var& _var) {
      _ptr = _var._ptr ? (new T_ELS_Diversion(*_var._ptr)) : (T_ELS_Diversion*)NULL;
    }

    virtual ~T_ELS_Diversion_var() { delete _ptr; }
    T_ELS_Diversion_var& operator=(T_ELS_Diversion* _p);
    T_ELS_Diversion_var& operator=(const T_ELS_Diversion_var& _var);
    operator T_ELS_Diversion*() const { return _ptr; }

    T_ELS_Diversion* operator->() { return _ptr; }
    const T_ELS_Diversion* operator->() const { return _ptr; }

    operator T_ELS_Diversion&() { return *_ptr; }
    operator const T_ELS_Diversion&() const { return *_ptr; }

    const T_ELS_Diversion& in() const { return *_ptr; }
    T_ELS_Diversion& inout() { return *_ptr; }
    T_ELS_Diversion& out() { return *_ptr; }
    T_ELS_Diversion _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_ELS_Diversion_var&);
    friend VISistream& _marshal_out(VISistream&, T_ELS_Diversion_var&);
  };
  typedef T_ELS_Diversion& T_ELS_Diversion_out;
  // idl struct: itransport::T_TID
  struct  T_TID {

    ::CORBA::Long expway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line1A;
    ::CORBA::String_var Line2A;
    ::CORBA::UShort GraphicCode;
    ::CORBA::UShort Flashing;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TID&);
    friend VISistream& _marshal_out(VISistream&, T_TID&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TID* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TID*& _obj);

  };
  typedef T_TID * T_TID_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TID;
  extern  ::CORBA::TypeCode_ptr _tc_T_TID_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TID& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TID& _val);

  class  T_TID_out;

  class  T_TID_var {
    friend class T_TID_out;
  private:
    T_TID_ptr _ptr;
  public:
    T_TID_var() : _ptr((T_TID*)NULL) {}
    T_TID_var(T_TID *_p) : _ptr(_p) {}

    T_TID_var(const T_TID_var& _var) {
      _ptr = _var._ptr ? (new T_TID(*_var._ptr)) : (T_TID*)NULL;
    }

    virtual ~T_TID_var() { delete _ptr; }
    T_TID_var& operator=(T_TID* _p);
    T_TID_var& operator=(const T_TID_var& _var);
    operator T_TID*() const { return _ptr; }

    T_TID* operator->() { return _ptr; }
    const T_TID* operator->() const { return _ptr; }

    operator T_TID&() { return *_ptr; }
    operator const T_TID&() const { return *_ptr; }

    const T_TID& in() const { return *_ptr; }
    T_TID& inout() { return *_ptr; }
    T_TID_ptr& out() {
      delete _ptr;
      _ptr = (T_TID_ptr) NULL;
      return _ptr;
    }

    T_TID_ptr _retn() {
      T_TID_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TID_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TID_var&);
    friend VISistream& _marshal_out(VISistream&, T_TID_var&);
  };
  class  T_TID_out {
    private:
      T_TID_ptr& _ptr;
      static T_TID* _nil() { return (T_TID*)NULL; }

      void operator=(const T_TID_out&);
      void operator=(const T_TID_var&);
    public:
      T_TID_out(const T_TID_out& _o) : _ptr(_o._ptr) {}
      T_TID_out(T_TID_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TID_out(T_TID_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TID_out& operator=(T_TID* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TID_ptr&() { return _ptr; }
      T_TID_ptr& ptr() { return _ptr; }
      T_TID* operator->() { return _ptr; }
  };
  class  T_TID_Seq;
  typedef T_TID_Seq* T_TID_Seq_ptr;

  class  T_TID_Seq : private VISResource {
  private:
    T_TID *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TID *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TID* _data);

    T_TID_Seq(::CORBA::ULong _max = 0);
    T_TID_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TID *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TID_Seq(const T_TID_Seq&);
    virtual ~T_TID_Seq();

    T_TID_Seq& operator=(const T_TID_Seq&);
    T_TID_Seq& operator=(const T_TID_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TID *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TID *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TID* get_buffer() const;

    T_TID& operator[](::CORBA::ULong _index);
    const T_TID& operator[](::CORBA::ULong _index) const;

    static T_TID_Seq *_duplicate(T_TID_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TID_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TID_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TID_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TID_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TID_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TID_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TID_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TID_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TID_Seq& _val);
  class  T_TID_Seq_out;

  class  T_TID_Seq_var {
    friend class T_TID_Seq_out;
     private:
    T_TID_Seq *_ptr;
     public:
    T_TID_Seq_var() : _ptr((T_TID_Seq*)NULL) {}
    T_TID_Seq_var(T_TID_Seq *_p) : _ptr(_p) {}
    T_TID_Seq_var(const T_TID_Seq_var& _var) :_ptr(T_TID_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TID_Seq_var() { T_TID_Seq::_release(_ptr); }
    T_TID_Seq_var& operator=(T_TID_Seq* _p) {
      T_TID_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TID_Seq_var& operator=(const T_TID_Seq_var& _var) {
      T_TID_Seq::_release(_ptr);
      _ptr = T_TID_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TID_Seq*() const { return _ptr; }

    T_TID_Seq* operator->() { return _ptr; }
    const T_TID_Seq* operator->() const { return _ptr; }

    operator T_TID_Seq&() { return *_ptr; }
    operator const T_TID_Seq&() const { return *_ptr; }

    const T_TID_Seq& in() const { return *_ptr; }
    T_TID_Seq& inout() { return *_ptr; }
    T_TID_Seq_ptr & out() {
      T_TID_Seq::_release(_ptr);
      _ptr = (T_TID_Seq *)NULL;
      return _ptr;
    }

    T_TID_Seq* _retn() {
      T_TID_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TID_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TID_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TID_Seq_var&);

    T_TID& operator[](::CORBA::ULong _index);
    const T_TID& operator[](::CORBA::ULong _index) const;

  };
  class  T_TID_Seq_out {
    private:
      T_TID_Seq_ptr& _ptr;
      static T_TID_Seq* _nil() { return (T_TID_Seq*)NULL; }

      void operator=(const T_TID_Seq_out&);
      void operator=(const T_TID_Seq_var&);
    public:
      T_TID_Seq_out(const T_TID_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TID_Seq_out(T_TID_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TID_Seq_out(T_TID_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TID_Seq_out& operator=(T_TID_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TID_Seq_ptr&() { return _ptr; }
      T_TID_Seq_ptr& ptr() { return _ptr; }
      T_TID_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TMD
  struct  T_TMD {

    ::CORBA::Long expway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line1A;
    ::CORBA::String_var Line2A;
    ::CORBA::UShort GraphicCode;
    ::CORBA::UShort Flashing;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TMD&);
    friend VISistream& _marshal_out(VISistream&, T_TMD&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TMD* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TMD*& _obj);

  };
  typedef T_TMD * T_TMD_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TMD;
  extern  ::CORBA::TypeCode_ptr _tc_T_TMD_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TMD& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TMD& _val);

  class  T_TMD_out;

  class  T_TMD_var {
    friend class T_TMD_out;
  private:
    T_TMD_ptr _ptr;
  public:
    T_TMD_var() : _ptr((T_TMD*)NULL) {}
    T_TMD_var(T_TMD *_p) : _ptr(_p) {}

    T_TMD_var(const T_TMD_var& _var) {
      _ptr = _var._ptr ? (new T_TMD(*_var._ptr)) : (T_TMD*)NULL;
    }

    virtual ~T_TMD_var() { delete _ptr; }
    T_TMD_var& operator=(T_TMD* _p);
    T_TMD_var& operator=(const T_TMD_var& _var);
    operator T_TMD*() const { return _ptr; }

    T_TMD* operator->() { return _ptr; }
    const T_TMD* operator->() const { return _ptr; }

    operator T_TMD&() { return *_ptr; }
    operator const T_TMD&() const { return *_ptr; }

    const T_TMD& in() const { return *_ptr; }
    T_TMD& inout() { return *_ptr; }
    T_TMD_ptr& out() {
      delete _ptr;
      _ptr = (T_TMD_ptr) NULL;
      return _ptr;
    }

    T_TMD_ptr _retn() {
      T_TMD_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TMD_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TMD_var&);
    friend VISistream& _marshal_out(VISistream&, T_TMD_var&);
  };
  class  T_TMD_out {
    private:
      T_TMD_ptr& _ptr;
      static T_TMD* _nil() { return (T_TMD*)NULL; }

      void operator=(const T_TMD_out&);
      void operator=(const T_TMD_var&);
    public:
      T_TMD_out(const T_TMD_out& _o) : _ptr(_o._ptr) {}
      T_TMD_out(T_TMD_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TMD_out(T_TMD_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TMD_out& operator=(T_TMD* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TMD_ptr&() { return _ptr; }
      T_TMD_ptr& ptr() { return _ptr; }
      T_TMD* operator->() { return _ptr; }
  };
  class  T_TMD_Seq;
  typedef T_TMD_Seq* T_TMD_Seq_ptr;

  class  T_TMD_Seq : private VISResource {
  private:
    T_TMD *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TMD *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TMD* _data);

    T_TMD_Seq(::CORBA::ULong _max = 0);
    T_TMD_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TMD *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TMD_Seq(const T_TMD_Seq&);
    virtual ~T_TMD_Seq();

    T_TMD_Seq& operator=(const T_TMD_Seq&);
    T_TMD_Seq& operator=(const T_TMD_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TMD *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TMD *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TMD* get_buffer() const;

    T_TMD& operator[](::CORBA::ULong _index);
    const T_TMD& operator[](::CORBA::ULong _index) const;

    static T_TMD_Seq *_duplicate(T_TMD_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TMD_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TMD_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TMD_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TMD_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TMD_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TMD_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TMD_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TMD_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TMD_Seq& _val);
  class  T_TMD_Seq_out;

  class  T_TMD_Seq_var {
    friend class T_TMD_Seq_out;
     private:
    T_TMD_Seq *_ptr;
     public:
    T_TMD_Seq_var() : _ptr((T_TMD_Seq*)NULL) {}
    T_TMD_Seq_var(T_TMD_Seq *_p) : _ptr(_p) {}
    T_TMD_Seq_var(const T_TMD_Seq_var& _var) :_ptr(T_TMD_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TMD_Seq_var() { T_TMD_Seq::_release(_ptr); }
    T_TMD_Seq_var& operator=(T_TMD_Seq* _p) {
      T_TMD_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TMD_Seq_var& operator=(const T_TMD_Seq_var& _var) {
      T_TMD_Seq::_release(_ptr);
      _ptr = T_TMD_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TMD_Seq*() const { return _ptr; }

    T_TMD_Seq* operator->() { return _ptr; }
    const T_TMD_Seq* operator->() const { return _ptr; }

    operator T_TMD_Seq&() { return *_ptr; }
    operator const T_TMD_Seq&() const { return *_ptr; }

    const T_TMD_Seq& in() const { return *_ptr; }
    T_TMD_Seq& inout() { return *_ptr; }
    T_TMD_Seq_ptr & out() {
      T_TMD_Seq::_release(_ptr);
      _ptr = (T_TMD_Seq *)NULL;
      return _ptr;
    }

    T_TMD_Seq* _retn() {
      T_TMD_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TMD_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TMD_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TMD_Seq_var&);

    T_TMD& operator[](::CORBA::ULong _index);
    const T_TMD& operator[](::CORBA::ULong _index) const;

  };
  class  T_TMD_Seq_out {
    private:
      T_TMD_Seq_ptr& _ptr;
      static T_TMD_Seq* _nil() { return (T_TMD_Seq*)NULL; }

      void operator=(const T_TMD_Seq_out&);
      void operator=(const T_TMD_Seq_var&);
    public:
      T_TMD_Seq_out(const T_TMD_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TMD_Seq_out(T_TMD_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TMD_Seq_out(T_TMD_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TMD_Seq_out& operator=(T_TMD_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TMD_Seq_ptr&() { return _ptr; }
      T_TMD_Seq_ptr& ptr() { return _ptr; }
      T_TMD_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TED
  struct  T_TED {

    ::CORBA::Long expway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line1A;
    ::CORBA::String_var Line2A;
    ::CORBA::String_var Line3A;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TED&);
    friend VISistream& _marshal_out(VISistream&, T_TED&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TED* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TED*& _obj);

  };
  typedef T_TED * T_TED_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TED;
  extern  ::CORBA::TypeCode_ptr _tc_T_TED_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TED& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TED& _val);

  class  T_TED_out;

  class  T_TED_var {
    friend class T_TED_out;
  private:
    T_TED_ptr _ptr;
  public:
    T_TED_var() : _ptr((T_TED*)NULL) {}
    T_TED_var(T_TED *_p) : _ptr(_p) {}

    T_TED_var(const T_TED_var& _var) {
      _ptr = _var._ptr ? (new T_TED(*_var._ptr)) : (T_TED*)NULL;
    }

    virtual ~T_TED_var() { delete _ptr; }
    T_TED_var& operator=(T_TED* _p);
    T_TED_var& operator=(const T_TED_var& _var);
    operator T_TED*() const { return _ptr; }

    T_TED* operator->() { return _ptr; }
    const T_TED* operator->() const { return _ptr; }

    operator T_TED&() { return *_ptr; }
    operator const T_TED&() const { return *_ptr; }

    const T_TED& in() const { return *_ptr; }
    T_TED& inout() { return *_ptr; }
    T_TED_ptr& out() {
      delete _ptr;
      _ptr = (T_TED_ptr) NULL;
      return _ptr;
    }

    T_TED_ptr _retn() {
      T_TED_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TED_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TED_var&);
    friend VISistream& _marshal_out(VISistream&, T_TED_var&);
  };
  class  T_TED_out {
    private:
      T_TED_ptr& _ptr;
      static T_TED* _nil() { return (T_TED*)NULL; }

      void operator=(const T_TED_out&);
      void operator=(const T_TED_var&);
    public:
      T_TED_out(const T_TED_out& _o) : _ptr(_o._ptr) {}
      T_TED_out(T_TED_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TED_out(T_TED_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TED_out& operator=(T_TED* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TED_ptr&() { return _ptr; }
      T_TED_ptr& ptr() { return _ptr; }
      T_TED* operator->() { return _ptr; }
  };
  class  T_TED_Seq;
  typedef T_TED_Seq* T_TED_Seq_ptr;

  class  T_TED_Seq : private VISResource {
  private:
    T_TED *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TED *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TED* _data);

    T_TED_Seq(::CORBA::ULong _max = 0);
    T_TED_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TED *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TED_Seq(const T_TED_Seq&);
    virtual ~T_TED_Seq();

    T_TED_Seq& operator=(const T_TED_Seq&);
    T_TED_Seq& operator=(const T_TED_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TED *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TED *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TED* get_buffer() const;

    T_TED& operator[](::CORBA::ULong _index);
    const T_TED& operator[](::CORBA::ULong _index) const;

    static T_TED_Seq *_duplicate(T_TED_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TED_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TED_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TED_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TED_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TED_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TED_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TED_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TED_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TED_Seq& _val);
  class  T_TED_Seq_out;

  class  T_TED_Seq_var {
    friend class T_TED_Seq_out;
     private:
    T_TED_Seq *_ptr;
     public:
    T_TED_Seq_var() : _ptr((T_TED_Seq*)NULL) {}
    T_TED_Seq_var(T_TED_Seq *_p) : _ptr(_p) {}
    T_TED_Seq_var(const T_TED_Seq_var& _var) :_ptr(T_TED_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TED_Seq_var() { T_TED_Seq::_release(_ptr); }
    T_TED_Seq_var& operator=(T_TED_Seq* _p) {
      T_TED_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TED_Seq_var& operator=(const T_TED_Seq_var& _var) {
      T_TED_Seq::_release(_ptr);
      _ptr = T_TED_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TED_Seq*() const { return _ptr; }

    T_TED_Seq* operator->() { return _ptr; }
    const T_TED_Seq* operator->() const { return _ptr; }

    operator T_TED_Seq&() { return *_ptr; }
    operator const T_TED_Seq&() const { return *_ptr; }

    const T_TED_Seq& in() const { return *_ptr; }
    T_TED_Seq& inout() { return *_ptr; }
    T_TED_Seq_ptr & out() {
      T_TED_Seq::_release(_ptr);
      _ptr = (T_TED_Seq *)NULL;
      return _ptr;
    }

    T_TED_Seq* _retn() {
      T_TED_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TED_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TED_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TED_Seq_var&);

    T_TED& operator[](::CORBA::ULong _index);
    const T_TED& operator[](::CORBA::ULong _index) const;

  };
  class  T_TED_Seq_out {
    private:
      T_TED_Seq_ptr& _ptr;
      static T_TED_Seq* _nil() { return (T_TED_Seq*)NULL; }

      void operator=(const T_TED_Seq_out&);
      void operator=(const T_TED_Seq_var&);
    public:
      T_TED_Seq_out(const T_TED_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TED_Seq_out(T_TED_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TED_Seq_out(T_TED_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TED_Seq_out& operator=(T_TED_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TED_Seq_ptr&() { return _ptr; }
      T_TED_Seq_ptr& ptr() { return _ptr; }
      T_TED_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TTD
  struct  T_TTD {

    ::CORBA::Long expway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line1A;
    ::CORBA::String_var Line1B;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TTD&);
    friend VISistream& _marshal_out(VISistream&, T_TTD&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TTD* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TTD*& _obj);

  };
  typedef T_TTD * T_TTD_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TTD;
  extern  ::CORBA::TypeCode_ptr _tc_T_TTD_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TTD& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TTD& _val);

  class  T_TTD_out;

  class  T_TTD_var {
    friend class T_TTD_out;
  private:
    T_TTD_ptr _ptr;
  public:
    T_TTD_var() : _ptr((T_TTD*)NULL) {}
    T_TTD_var(T_TTD *_p) : _ptr(_p) {}

    T_TTD_var(const T_TTD_var& _var) {
      _ptr = _var._ptr ? (new T_TTD(*_var._ptr)) : (T_TTD*)NULL;
    }

    virtual ~T_TTD_var() { delete _ptr; }
    T_TTD_var& operator=(T_TTD* _p);
    T_TTD_var& operator=(const T_TTD_var& _var);
    operator T_TTD*() const { return _ptr; }

    T_TTD* operator->() { return _ptr; }
    const T_TTD* operator->() const { return _ptr; }

    operator T_TTD&() { return *_ptr; }
    operator const T_TTD&() const { return *_ptr; }

    const T_TTD& in() const { return *_ptr; }
    T_TTD& inout() { return *_ptr; }
    T_TTD_ptr& out() {
      delete _ptr;
      _ptr = (T_TTD_ptr) NULL;
      return _ptr;
    }

    T_TTD_ptr _retn() {
      T_TTD_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TTD_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TTD_var&);
    friend VISistream& _marshal_out(VISistream&, T_TTD_var&);
  };
  class  T_TTD_out {
    private:
      T_TTD_ptr& _ptr;
      static T_TTD* _nil() { return (T_TTD*)NULL; }

      void operator=(const T_TTD_out&);
      void operator=(const T_TTD_var&);
    public:
      T_TTD_out(const T_TTD_out& _o) : _ptr(_o._ptr) {}
      T_TTD_out(T_TTD_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TTD_out(T_TTD_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TTD_out& operator=(T_TTD* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TTD_ptr&() { return _ptr; }
      T_TTD_ptr& ptr() { return _ptr; }
      T_TTD* operator->() { return _ptr; }
  };
  class  T_TTD_Seq;
  typedef T_TTD_Seq* T_TTD_Seq_ptr;

  class  T_TTD_Seq : private VISResource {
  private:
    T_TTD *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TTD *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TTD* _data);

    T_TTD_Seq(::CORBA::ULong _max = 0);
    T_TTD_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TTD *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TTD_Seq(const T_TTD_Seq&);
    virtual ~T_TTD_Seq();

    T_TTD_Seq& operator=(const T_TTD_Seq&);
    T_TTD_Seq& operator=(const T_TTD_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TTD *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TTD *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TTD* get_buffer() const;

    T_TTD& operator[](::CORBA::ULong _index);
    const T_TTD& operator[](::CORBA::ULong _index) const;

    static T_TTD_Seq *_duplicate(T_TTD_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TTD_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TTD_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TTD_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TTD_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TTD_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TTD_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TTD_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TTD_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TTD_Seq& _val);
  class  T_TTD_Seq_out;

  class  T_TTD_Seq_var {
    friend class T_TTD_Seq_out;
     private:
    T_TTD_Seq *_ptr;
     public:
    T_TTD_Seq_var() : _ptr((T_TTD_Seq*)NULL) {}
    T_TTD_Seq_var(T_TTD_Seq *_p) : _ptr(_p) {}
    T_TTD_Seq_var(const T_TTD_Seq_var& _var) :_ptr(T_TTD_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TTD_Seq_var() { T_TTD_Seq::_release(_ptr); }
    T_TTD_Seq_var& operator=(T_TTD_Seq* _p) {
      T_TTD_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TTD_Seq_var& operator=(const T_TTD_Seq_var& _var) {
      T_TTD_Seq::_release(_ptr);
      _ptr = T_TTD_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TTD_Seq*() const { return _ptr; }

    T_TTD_Seq* operator->() { return _ptr; }
    const T_TTD_Seq* operator->() const { return _ptr; }

    operator T_TTD_Seq&() { return *_ptr; }
    operator const T_TTD_Seq&() const { return *_ptr; }

    const T_TTD_Seq& in() const { return *_ptr; }
    T_TTD_Seq& inout() { return *_ptr; }
    T_TTD_Seq_ptr & out() {
      T_TTD_Seq::_release(_ptr);
      _ptr = (T_TTD_Seq *)NULL;
      return _ptr;
    }

    T_TTD_Seq* _retn() {
      T_TTD_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TTD_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TTD_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TTD_Seq_var&);

    T_TTD& operator[](::CORBA::ULong _index);
    const T_TTD& operator[](::CORBA::ULong _index) const;

  };
  class  T_TTD_Seq_out {
    private:
      T_TTD_Seq_ptr& _ptr;
      static T_TTD_Seq* _nil() { return (T_TTD_Seq*)NULL; }

      void operator=(const T_TTD_Seq_out&);
      void operator=(const T_TTD_Seq_var&);
    public:
      T_TTD_Seq_out(const T_TTD_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TTD_Seq_out(T_TTD_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TTD_Seq_out(T_TTD_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TTD_Seq_out& operator=(T_TTD_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TTD_Seq_ptr&() { return _ptr; }
      T_TTD_Seq_ptr& ptr() { return _ptr; }
      T_TTD_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_CMD
  struct  T_CMD {

    ::CORBA::Long SCNID;
    ::CORBA::String_var equipmentid;
    ::CORBA::String_var AttrCode;
    ::CORBA::String_var AttrValue;
    ::CORBA::Short Delay;
    ::CORBA::Short Confirm;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_CMD&);
    friend VISistream& _marshal_out(VISistream&, T_CMD&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_CMD* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_CMD*& _obj);

  };
  typedef T_CMD * T_CMD_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_CMD;
  extern  ::CORBA::TypeCode_ptr _tc_T_CMD_get();

   void _insert_into_any(::CORBA::Any& _a, const T_CMD& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_CMD& _val);

  class  T_CMD_out;

  class  T_CMD_var {
    friend class T_CMD_out;
  private:
    T_CMD_ptr _ptr;
  public:
    T_CMD_var() : _ptr((T_CMD*)NULL) {}
    T_CMD_var(T_CMD *_p) : _ptr(_p) {}

    T_CMD_var(const T_CMD_var& _var) {
      _ptr = _var._ptr ? (new T_CMD(*_var._ptr)) : (T_CMD*)NULL;
    }

    virtual ~T_CMD_var() { delete _ptr; }
    T_CMD_var& operator=(T_CMD* _p);
    T_CMD_var& operator=(const T_CMD_var& _var);
    operator T_CMD*() const { return _ptr; }

    T_CMD* operator->() { return _ptr; }
    const T_CMD* operator->() const { return _ptr; }

    operator T_CMD&() { return *_ptr; }
    operator const T_CMD&() const { return *_ptr; }

    const T_CMD& in() const { return *_ptr; }
    T_CMD& inout() { return *_ptr; }
    T_CMD_ptr& out() {
      delete _ptr;
      _ptr = (T_CMD_ptr) NULL;
      return _ptr;
    }

    T_CMD_ptr _retn() {
      T_CMD_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_CMD_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_CMD_var&);
    friend VISistream& _marshal_out(VISistream&, T_CMD_var&);
  };
  class  T_CMD_out {
    private:
      T_CMD_ptr& _ptr;
      static T_CMD* _nil() { return (T_CMD*)NULL; }

      void operator=(const T_CMD_out&);
      void operator=(const T_CMD_var&);
    public:
      T_CMD_out(const T_CMD_out& _o) : _ptr(_o._ptr) {}
      T_CMD_out(T_CMD_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_CMD_out(T_CMD_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_CMD_out& operator=(T_CMD* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_CMD_ptr&() { return _ptr; }
      T_CMD_ptr& ptr() { return _ptr; }
      T_CMD* operator->() { return _ptr; }
  };
  class  T_CMD_Seq;
  typedef T_CMD_Seq* T_CMD_Seq_ptr;

  class  T_CMD_Seq : private VISResource {
  private:
    T_CMD *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_CMD *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_CMD* _data);

    T_CMD_Seq(::CORBA::ULong _max = 0);
    T_CMD_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_CMD *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_CMD_Seq(const T_CMD_Seq&);
    virtual ~T_CMD_Seq();

    T_CMD_Seq& operator=(const T_CMD_Seq&);
    T_CMD_Seq& operator=(const T_CMD_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_CMD *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_CMD *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_CMD* get_buffer() const;

    T_CMD& operator[](::CORBA::ULong _index);
    const T_CMD& operator[](::CORBA::ULong _index) const;

    static T_CMD_Seq *_duplicate(T_CMD_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_CMD_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_CMD_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_CMD_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_CMD_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_CMD_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_CMD_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_CMD_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_CMD_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_CMD_Seq& _val);
  class  T_CMD_Seq_out;

  class  T_CMD_Seq_var {
    friend class T_CMD_Seq_out;
     private:
    T_CMD_Seq *_ptr;
     public:
    T_CMD_Seq_var() : _ptr((T_CMD_Seq*)NULL) {}
    T_CMD_Seq_var(T_CMD_Seq *_p) : _ptr(_p) {}
    T_CMD_Seq_var(const T_CMD_Seq_var& _var) :_ptr(T_CMD_Seq::_duplicate(_var._ptr)){}
    virtual ~T_CMD_Seq_var() { T_CMD_Seq::_release(_ptr); }
    T_CMD_Seq_var& operator=(T_CMD_Seq* _p) {
      T_CMD_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_CMD_Seq_var& operator=(const T_CMD_Seq_var& _var) {
      T_CMD_Seq::_release(_ptr);
      _ptr = T_CMD_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_CMD_Seq*() const { return _ptr; }

    T_CMD_Seq* operator->() { return _ptr; }
    const T_CMD_Seq* operator->() const { return _ptr; }

    operator T_CMD_Seq&() { return *_ptr; }
    operator const T_CMD_Seq&() const { return *_ptr; }

    const T_CMD_Seq& in() const { return *_ptr; }
    T_CMD_Seq& inout() { return *_ptr; }
    T_CMD_Seq_ptr & out() {
      T_CMD_Seq::_release(_ptr);
      _ptr = (T_CMD_Seq *)NULL;
      return _ptr;
    }

    T_CMD_Seq* _retn() {
      T_CMD_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_CMD_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_CMD_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_CMD_Seq_var&);

    T_CMD& operator[](::CORBA::ULong _index);
    const T_CMD& operator[](::CORBA::ULong _index) const;

  };
  class  T_CMD_Seq_out {
    private:
      T_CMD_Seq_ptr& _ptr;
      static T_CMD_Seq* _nil() { return (T_CMD_Seq*)NULL; }

      void operator=(const T_CMD_Seq_out&);
      void operator=(const T_CMD_Seq_var&);
    public:
      T_CMD_Seq_out(const T_CMD_Seq_out& _o) : _ptr(_o._ptr) {}
      T_CMD_Seq_out(T_CMD_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_CMD_Seq_out(T_CMD_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_CMD_Seq_out& operator=(T_CMD_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_CMD_Seq_ptr&() { return _ptr; }
      T_CMD_Seq_ptr& ptr() { return _ptr; }
      T_CMD_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_SCN
  struct  T_SCN {

    ::CORBA::Long SCNID;
    ::CORBA::String_var Description;
    ::CORBA::Long Inhibition;
    ::CORBA::Long Fire;
    ::CORBA::Long Deactivation;
    T_CMD_Seq CmdList;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_SCN&);
    friend VISistream& _marshal_out(VISistream&, T_SCN&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SCN* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SCN*& _obj);

  };
  typedef T_SCN * T_SCN_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_SCN;
  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SCN& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SCN& _val);

  class  T_SCN_out;

  class  T_SCN_var {
    friend class T_SCN_out;
  private:
    T_SCN_ptr _ptr;
  public:
    T_SCN_var() : _ptr((T_SCN*)NULL) {}
    T_SCN_var(T_SCN *_p) : _ptr(_p) {}

    T_SCN_var(const T_SCN_var& _var) {
      _ptr = _var._ptr ? (new T_SCN(*_var._ptr)) : (T_SCN*)NULL;
    }

    virtual ~T_SCN_var() { delete _ptr; }
    T_SCN_var& operator=(T_SCN* _p);
    T_SCN_var& operator=(const T_SCN_var& _var);
    operator T_SCN*() const { return _ptr; }

    T_SCN* operator->() { return _ptr; }
    const T_SCN* operator->() const { return _ptr; }

    operator T_SCN&() { return *_ptr; }
    operator const T_SCN&() const { return *_ptr; }

    const T_SCN& in() const { return *_ptr; }
    T_SCN& inout() { return *_ptr; }
    T_SCN_ptr& out() {
      delete _ptr;
      _ptr = (T_SCN_ptr) NULL;
      return _ptr;
    }

    T_SCN_ptr _retn() {
      T_SCN_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_SCN_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_SCN_var&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_var&);
  };
  class  T_SCN_out {
    private:
      T_SCN_ptr& _ptr;
      static T_SCN* _nil() { return (T_SCN*)NULL; }

      void operator=(const T_SCN_out&);
      void operator=(const T_SCN_var&);
    public:
      T_SCN_out(const T_SCN_out& _o) : _ptr(_o._ptr) {}
      T_SCN_out(T_SCN_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_SCN_out(T_SCN_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_SCN_out& operator=(T_SCN* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_SCN_ptr&() { return _ptr; }
      T_SCN_ptr& ptr() { return _ptr; }
      T_SCN* operator->() { return _ptr; }
  };
  class  T_SCN_Seq;
  typedef T_SCN_Seq* T_SCN_Seq_ptr;

  class  T_SCN_Seq : private VISResource {
  private:
    T_SCN *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_SCN *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_SCN* _data);

    T_SCN_Seq(::CORBA::ULong _max = 0);
    T_SCN_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_SCN *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_SCN_Seq(const T_SCN_Seq&);
    virtual ~T_SCN_Seq();

    T_SCN_Seq& operator=(const T_SCN_Seq&);
    T_SCN_Seq& operator=(const T_SCN_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_SCN *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_SCN *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_SCN* get_buffer() const;

    T_SCN& operator[](::CORBA::ULong _index);
    const T_SCN& operator[](::CORBA::ULong _index) const;

    static T_SCN_Seq *_duplicate(T_SCN_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_SCN_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_SCN_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SCN_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SCN_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SCN_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SCN_Seq& _val);
  class  T_SCN_Seq_out;

  class  T_SCN_Seq_var {
    friend class T_SCN_Seq_out;
     private:
    T_SCN_Seq *_ptr;
     public:
    T_SCN_Seq_var() : _ptr((T_SCN_Seq*)NULL) {}
    T_SCN_Seq_var(T_SCN_Seq *_p) : _ptr(_p) {}
    T_SCN_Seq_var(const T_SCN_Seq_var& _var) :_ptr(T_SCN_Seq::_duplicate(_var._ptr)){}
    virtual ~T_SCN_Seq_var() { T_SCN_Seq::_release(_ptr); }
    T_SCN_Seq_var& operator=(T_SCN_Seq* _p) {
      T_SCN_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_SCN_Seq_var& operator=(const T_SCN_Seq_var& _var) {
      T_SCN_Seq::_release(_ptr);
      _ptr = T_SCN_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_SCN_Seq*() const { return _ptr; }

    T_SCN_Seq* operator->() { return _ptr; }
    const T_SCN_Seq* operator->() const { return _ptr; }

    operator T_SCN_Seq&() { return *_ptr; }
    operator const T_SCN_Seq&() const { return *_ptr; }

    const T_SCN_Seq& in() const { return *_ptr; }
    T_SCN_Seq& inout() { return *_ptr; }
    T_SCN_Seq_ptr & out() {
      T_SCN_Seq::_release(_ptr);
      _ptr = (T_SCN_Seq *)NULL;
      return _ptr;
    }

    T_SCN_Seq* _retn() {
      T_SCN_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_SCN_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_SCN_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_Seq_var&);

    T_SCN& operator[](::CORBA::ULong _index);
    const T_SCN& operator[](::CORBA::ULong _index) const;

  };
  class  T_SCN_Seq_out {
    private:
      T_SCN_Seq_ptr& _ptr;
      static T_SCN_Seq* _nil() { return (T_SCN_Seq*)NULL; }

      void operator=(const T_SCN_Seq_out&);
      void operator=(const T_SCN_Seq_var&);
    public:
      T_SCN_Seq_out(const T_SCN_Seq_out& _o) : _ptr(_o._ptr) {}
      T_SCN_Seq_out(T_SCN_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_SCN_Seq_out(T_SCN_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_SCN_Seq_out& operator=(T_SCN_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_SCN_Seq_ptr&() { return _ptr; }
      T_SCN_Seq_ptr& ptr() { return _ptr; }
      T_SCN_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_SCN_PROG
  struct  T_SCN_PROG {

    ::CORBA::UShort PROGID;
    ::CORBA::UShort SCNID;
    ::CORBA::LongLong ScheduleDT;
    ::CORBA::UShort FreqType;
    ::CORBA::UShort Freq;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_SCN_PROG&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_PROG&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SCN_PROG* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SCN_PROG*& _obj);

  };
  typedef T_SCN_PROG * T_SCN_PROG_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG;
  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SCN_PROG& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SCN_PROG& _val);

  class  T_SCN_PROG_var {
  private:
    T_SCN_PROG_ptr _ptr;
  public:
    T_SCN_PROG_var() : _ptr((T_SCN_PROG*)NULL) {}
    T_SCN_PROG_var(T_SCN_PROG *_p) : _ptr(_p) {}

    T_SCN_PROG_var(const T_SCN_PROG_var& _var) {
      _ptr = _var._ptr ? (new T_SCN_PROG(*_var._ptr)) : (T_SCN_PROG*)NULL;
    }

    virtual ~T_SCN_PROG_var() { delete _ptr; }
    T_SCN_PROG_var& operator=(T_SCN_PROG* _p);
    T_SCN_PROG_var& operator=(const T_SCN_PROG_var& _var);
    operator T_SCN_PROG*() const { return _ptr; }

    T_SCN_PROG* operator->() { return _ptr; }
    const T_SCN_PROG* operator->() const { return _ptr; }

    operator T_SCN_PROG&() { return *_ptr; }
    operator const T_SCN_PROG&() const { return *_ptr; }

    const T_SCN_PROG& in() const { return *_ptr; }
    T_SCN_PROG& inout() { return *_ptr; }
    T_SCN_PROG& out() { return *_ptr; }
    T_SCN_PROG _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const T_SCN_PROG_var&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_PROG_var&);
  };
  typedef T_SCN_PROG& T_SCN_PROG_out;
  class  T_SCN_PROG_Seq;
  typedef T_SCN_PROG_Seq* T_SCN_PROG_Seq_ptr;

  class  T_SCN_PROG_Seq : private VISResource {
  private:
    T_SCN_PROG *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_SCN_PROG *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_SCN_PROG* _data);

    T_SCN_PROG_Seq(::CORBA::ULong _max = 0);
    T_SCN_PROG_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                   T_SCN_PROG *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_SCN_PROG_Seq(const T_SCN_PROG_Seq&);
    virtual ~T_SCN_PROG_Seq();

    T_SCN_PROG_Seq& operator=(const T_SCN_PROG_Seq&);
    T_SCN_PROG_Seq& operator=(const T_SCN_PROG_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_SCN_PROG *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_SCN_PROG *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_SCN_PROG* get_buffer() const;

    T_SCN_PROG& operator[](::CORBA::ULong _index);
    const T_SCN_PROG& operator[](::CORBA::ULong _index) const;

    static T_SCN_PROG_Seq *_duplicate(T_SCN_PROG_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_SCN_PROG_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_SCN_PROG_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_PROG_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_SCN_PROG_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_SCN_PROG_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_SCN_PROG_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_SCN_PROG_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_SCN_PROG_Seq& _val);
  class  T_SCN_PROG_Seq_out;

  class  T_SCN_PROG_Seq_var {
    friend class T_SCN_PROG_Seq_out;
     private:
    T_SCN_PROG_Seq *_ptr;
     public:
    T_SCN_PROG_Seq_var() : _ptr((T_SCN_PROG_Seq*)NULL) {}
    T_SCN_PROG_Seq_var(T_SCN_PROG_Seq *_p) : _ptr(_p) {}
    T_SCN_PROG_Seq_var(const T_SCN_PROG_Seq_var& _var) :_ptr(T_SCN_PROG_Seq::_duplicate(_var._ptr)){}
    virtual ~T_SCN_PROG_Seq_var() { T_SCN_PROG_Seq::_release(_ptr); }
    T_SCN_PROG_Seq_var& operator=(T_SCN_PROG_Seq* _p) {
      T_SCN_PROG_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_SCN_PROG_Seq_var& operator=(const T_SCN_PROG_Seq_var& _var) {
      T_SCN_PROG_Seq::_release(_ptr);
      _ptr = T_SCN_PROG_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_SCN_PROG_Seq*() const { return _ptr; }

    T_SCN_PROG_Seq* operator->() { return _ptr; }
    const T_SCN_PROG_Seq* operator->() const { return _ptr; }

    operator T_SCN_PROG_Seq&() { return *_ptr; }
    operator const T_SCN_PROG_Seq&() const { return *_ptr; }

    const T_SCN_PROG_Seq& in() const { return *_ptr; }
    T_SCN_PROG_Seq& inout() { return *_ptr; }
    T_SCN_PROG_Seq_ptr & out() {
      T_SCN_PROG_Seq::_release(_ptr);
      _ptr = (T_SCN_PROG_Seq *)NULL;
      return _ptr;
    }

    T_SCN_PROG_Seq* _retn() {
      T_SCN_PROG_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_SCN_PROG_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_SCN_PROG_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_SCN_PROG_Seq_var&);

    T_SCN_PROG& operator[](::CORBA::ULong _index);
    const T_SCN_PROG& operator[](::CORBA::ULong _index) const;

  };
  class  T_SCN_PROG_Seq_out {
    private:
      T_SCN_PROG_Seq_ptr& _ptr;
      static T_SCN_PROG_Seq* _nil() { return (T_SCN_PROG_Seq*)NULL; }

      void operator=(const T_SCN_PROG_Seq_out&);
      void operator=(const T_SCN_PROG_Seq_var&);
    public:
      T_SCN_PROG_Seq_out(const T_SCN_PROG_Seq_out& _o) : _ptr(_o._ptr) {}
      T_SCN_PROG_Seq_out(T_SCN_PROG_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_SCN_PROG_Seq_out(T_SCN_PROG_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_SCN_PROG_Seq_out& operator=(T_SCN_PROG_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_SCN_PROG_Seq_ptr&() { return _ptr; }
      T_SCN_PROG_Seq_ptr& ptr() { return _ptr; }
      T_SCN_PROG_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_Label_Struct
  struct  IR_Label_Struct {

    ::CORBA::Short label_id;
    ::CORBA::Short label_pos;
    ::CORBA::String_var label_desc;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Label_Struct&);
    friend VISistream& _marshal_out(VISistream&, IR_Label_Struct&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Label_Struct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Label_Struct*& _obj);

  };
  typedef IR_Label_Struct * IR_Label_Struct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Label_Struct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Label_Struct& _val);

  class  IR_Label_Struct_out;

  class  IR_Label_Struct_var {
    friend class IR_Label_Struct_out;
  private:
    IR_Label_Struct_ptr _ptr;
  public:
    IR_Label_Struct_var() : _ptr((IR_Label_Struct*)NULL) {}
    IR_Label_Struct_var(IR_Label_Struct *_p) : _ptr(_p) {}

    IR_Label_Struct_var(const IR_Label_Struct_var& _var) {
      _ptr = _var._ptr ? (new IR_Label_Struct(*_var._ptr)) : (IR_Label_Struct*)NULL;
    }

    virtual ~IR_Label_Struct_var() { delete _ptr; }
    IR_Label_Struct_var& operator=(IR_Label_Struct* _p);
    IR_Label_Struct_var& operator=(const IR_Label_Struct_var& _var);
    operator IR_Label_Struct*() const { return _ptr; }

    IR_Label_Struct* operator->() { return _ptr; }
    const IR_Label_Struct* operator->() const { return _ptr; }

    operator IR_Label_Struct&() { return *_ptr; }
    operator const IR_Label_Struct&() const { return *_ptr; }

    const IR_Label_Struct& in() const { return *_ptr; }
    IR_Label_Struct& inout() { return *_ptr; }
    IR_Label_Struct_ptr& out() {
      delete _ptr;
      _ptr = (IR_Label_Struct_ptr) NULL;
      return _ptr;
    }

    IR_Label_Struct_ptr _retn() {
      IR_Label_Struct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Label_Struct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Label_Struct_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Label_Struct_var&);
  };
  class  IR_Label_Struct_out {
    private:
      IR_Label_Struct_ptr& _ptr;
      static IR_Label_Struct* _nil() { return (IR_Label_Struct*)NULL; }

      void operator=(const IR_Label_Struct_out&);
      void operator=(const IR_Label_Struct_var&);
    public:
      IR_Label_Struct_out(const IR_Label_Struct_out& _o) : _ptr(_o._ptr) {}
      IR_Label_Struct_out(IR_Label_Struct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Label_Struct_out(IR_Label_Struct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Label_Struct_out& operator=(IR_Label_Struct* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Label_Struct_ptr&() { return _ptr; }
      IR_Label_Struct_ptr& ptr() { return _ptr; }
      IR_Label_Struct* operator->() { return _ptr; }
  };
  class  IR_Label_Struct_Seq;
  typedef IR_Label_Struct_Seq* IR_Label_Struct_Seq_ptr;

  class  IR_Label_Struct_Seq : private VISResource {
  private:
    IR_Label_Struct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static IR_Label_Struct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(IR_Label_Struct* _data);

    IR_Label_Struct_Seq(::CORBA::ULong _max = 0);
    IR_Label_Struct_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                        IR_Label_Struct *_data,
                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IR_Label_Struct_Seq(const IR_Label_Struct_Seq&);
    virtual ~IR_Label_Struct_Seq();

    IR_Label_Struct_Seq& operator=(const IR_Label_Struct_Seq&);
    IR_Label_Struct_Seq& operator=(const IR_Label_Struct_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 IR_Label_Struct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    IR_Label_Struct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const IR_Label_Struct* get_buffer() const;

    IR_Label_Struct& operator[](::CORBA::ULong _index);
    const IR_Label_Struct& operator[](::CORBA::ULong _index) const;

    static IR_Label_Struct_Seq *_duplicate(IR_Label_Struct_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IR_Label_Struct_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IR_Label_Struct_Seq&);
    friend VISistream& _marshal_out(VISistream&, IR_Label_Struct_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Label_Struct_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Label_Struct_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Label_Struct_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Label_Struct_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Label_Struct_Seq& _val);
  class  IR_Label_Struct_Seq_out;

  class  IR_Label_Struct_Seq_var {
    friend class IR_Label_Struct_Seq_out;
     private:
    IR_Label_Struct_Seq *_ptr;
     public:
    IR_Label_Struct_Seq_var() : _ptr((IR_Label_Struct_Seq*)NULL) {}
    IR_Label_Struct_Seq_var(IR_Label_Struct_Seq *_p) : _ptr(_p) {}
    IR_Label_Struct_Seq_var(const IR_Label_Struct_Seq_var& _var) :_ptr(IR_Label_Struct_Seq::_duplicate(_var._ptr)){}
    virtual ~IR_Label_Struct_Seq_var() { IR_Label_Struct_Seq::_release(_ptr); }
    IR_Label_Struct_Seq_var& operator=(IR_Label_Struct_Seq* _p) {
      IR_Label_Struct_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IR_Label_Struct_Seq_var& operator=(const IR_Label_Struct_Seq_var& _var) {
      IR_Label_Struct_Seq::_release(_ptr);
      _ptr = IR_Label_Struct_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator IR_Label_Struct_Seq*() const { return _ptr; }

    IR_Label_Struct_Seq* operator->() { return _ptr; }
    const IR_Label_Struct_Seq* operator->() const { return _ptr; }

    operator IR_Label_Struct_Seq&() { return *_ptr; }
    operator const IR_Label_Struct_Seq&() const { return *_ptr; }

    const IR_Label_Struct_Seq& in() const { return *_ptr; }
    IR_Label_Struct_Seq& inout() { return *_ptr; }
    IR_Label_Struct_Seq_ptr & out() {
      IR_Label_Struct_Seq::_release(_ptr);
      _ptr = (IR_Label_Struct_Seq *)NULL;
      return _ptr;
    }

    IR_Label_Struct_Seq* _retn() {
      IR_Label_Struct_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IR_Label_Struct_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Label_Struct_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Label_Struct_Seq_var&);

    IR_Label_Struct& operator[](::CORBA::ULong _index);
    const IR_Label_Struct& operator[](::CORBA::ULong _index) const;

  };
  class  IR_Label_Struct_Seq_out {
    private:
      IR_Label_Struct_Seq_ptr& _ptr;
      static IR_Label_Struct_Seq* _nil() { return (IR_Label_Struct_Seq*)NULL; }

      void operator=(const IR_Label_Struct_Seq_out&);
      void operator=(const IR_Label_Struct_Seq_var&);
    public:
      IR_Label_Struct_Seq_out(const IR_Label_Struct_Seq_out& _o) : _ptr(_o._ptr) {}
      IR_Label_Struct_Seq_out(IR_Label_Struct_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Label_Struct_Seq_out(IR_Label_Struct_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Label_Struct_Seq_out& operator=(IR_Label_Struct_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Label_Struct_Seq_ptr&() { return _ptr; }
      IR_Label_Struct_Seq_ptr& ptr() { return _ptr; }
      IR_Label_Struct_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::Recipient_Struct
  struct  Recipient_Struct {

    ::CORBA::Long mr;
    ::CORBA::String_var name;
    ::CORBA::String_var fname;
    ::CORBA::String_var nbfax;
    ::CORBA::String_var nbpager;
    ::CORBA::String_var nbtel1;
    ::CORBA::String_var nbtel2;
    ::CORBA::String_var nbtel3;
    ::CORBA::String_var grplabel;
    ::CORBA::String_var diflabel;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Recipient_Struct&);
    friend VISistream& _marshal_out(VISistream&, Recipient_Struct&);

    friend VISostream& _marshal_in(VISostream& _strm, const Recipient_Struct* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Recipient_Struct*& _obj);

  };
  typedef Recipient_Struct * Recipient_Struct_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Recipient_Struct;
  extern  ::CORBA::TypeCode_ptr _tc_Recipient_Struct_get();

   void _insert_into_any(::CORBA::Any& _a, const Recipient_Struct& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Recipient_Struct& _val);

  class  Recipient_Struct_out;

  class  Recipient_Struct_var {
    friend class Recipient_Struct_out;
  private:
    Recipient_Struct_ptr _ptr;
  public:
    Recipient_Struct_var() : _ptr((Recipient_Struct*)NULL) {}
    Recipient_Struct_var(Recipient_Struct *_p) : _ptr(_p) {}

    Recipient_Struct_var(const Recipient_Struct_var& _var) {
      _ptr = _var._ptr ? (new Recipient_Struct(*_var._ptr)) : (Recipient_Struct*)NULL;
    }

    virtual ~Recipient_Struct_var() { delete _ptr; }
    Recipient_Struct_var& operator=(Recipient_Struct* _p);
    Recipient_Struct_var& operator=(const Recipient_Struct_var& _var);
    operator Recipient_Struct*() const { return _ptr; }

    Recipient_Struct* operator->() { return _ptr; }
    const Recipient_Struct* operator->() const { return _ptr; }

    operator Recipient_Struct&() { return *_ptr; }
    operator const Recipient_Struct&() const { return *_ptr; }

    const Recipient_Struct& in() const { return *_ptr; }
    Recipient_Struct& inout() { return *_ptr; }
    Recipient_Struct_ptr& out() {
      delete _ptr;
      _ptr = (Recipient_Struct_ptr) NULL;
      return _ptr;
    }

    Recipient_Struct_ptr _retn() {
      Recipient_Struct_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Recipient_Struct_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Recipient_Struct_var&);
    friend VISistream& _marshal_out(VISistream&, Recipient_Struct_var&);
  };
  class  Recipient_Struct_out {
    private:
      Recipient_Struct_ptr& _ptr;
      static Recipient_Struct* _nil() { return (Recipient_Struct*)NULL; }

      void operator=(const Recipient_Struct_out&);
      void operator=(const Recipient_Struct_var&);
    public:
      Recipient_Struct_out(const Recipient_Struct_out& _o) : _ptr(_o._ptr) {}
      Recipient_Struct_out(Recipient_Struct_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Recipient_Struct_out(Recipient_Struct_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Recipient_Struct_out& operator=(Recipient_Struct* _p) {
        _ptr = _p;
        return *this;
      }
      operator Recipient_Struct_ptr&() { return _ptr; }
      Recipient_Struct_ptr& ptr() { return _ptr; }
      Recipient_Struct* operator->() { return _ptr; }
  };
  class  Recipient_Struct_Seq;
  typedef Recipient_Struct_Seq* Recipient_Struct_Seq_ptr;

  class  Recipient_Struct_Seq : private VISResource {
  private:
    Recipient_Struct *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Recipient_Struct *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Recipient_Struct* _data);

    Recipient_Struct_Seq(::CORBA::ULong _max = 0);
    Recipient_Struct_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                         Recipient_Struct *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Recipient_Struct_Seq(const Recipient_Struct_Seq&);
    virtual ~Recipient_Struct_Seq();

    Recipient_Struct_Seq& operator=(const Recipient_Struct_Seq&);
    Recipient_Struct_Seq& operator=(const Recipient_Struct_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Recipient_Struct *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Recipient_Struct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Recipient_Struct* get_buffer() const;

    Recipient_Struct& operator[](::CORBA::ULong _index);
    const Recipient_Struct& operator[](::CORBA::ULong _index) const;

    static Recipient_Struct_Seq *_duplicate(Recipient_Struct_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Recipient_Struct_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Recipient_Struct_Seq&);
    friend VISistream& _marshal_out(VISistream&, Recipient_Struct_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Recipient_Struct_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Recipient_Struct_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Recipient_Struct_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Recipient_Struct_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Recipient_Struct_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Recipient_Struct_Seq& _val);
  class  Recipient_Struct_Seq_out;

  class  Recipient_Struct_Seq_var {
    friend class Recipient_Struct_Seq_out;
     private:
    Recipient_Struct_Seq *_ptr;
     public:
    Recipient_Struct_Seq_var() : _ptr((Recipient_Struct_Seq*)NULL) {}
    Recipient_Struct_Seq_var(Recipient_Struct_Seq *_p) : _ptr(_p) {}
    Recipient_Struct_Seq_var(const Recipient_Struct_Seq_var& _var) :_ptr(Recipient_Struct_Seq::_duplicate(_var._ptr)){}
    virtual ~Recipient_Struct_Seq_var() { Recipient_Struct_Seq::_release(_ptr); }
    Recipient_Struct_Seq_var& operator=(Recipient_Struct_Seq* _p) {
      Recipient_Struct_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Recipient_Struct_Seq_var& operator=(const Recipient_Struct_Seq_var& _var) {
      Recipient_Struct_Seq::_release(_ptr);
      _ptr = Recipient_Struct_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Recipient_Struct_Seq*() const { return _ptr; }

    Recipient_Struct_Seq* operator->() { return _ptr; }
    const Recipient_Struct_Seq* operator->() const { return _ptr; }

    operator Recipient_Struct_Seq&() { return *_ptr; }
    operator const Recipient_Struct_Seq&() const { return *_ptr; }

    const Recipient_Struct_Seq& in() const { return *_ptr; }
    Recipient_Struct_Seq& inout() { return *_ptr; }
    Recipient_Struct_Seq_ptr & out() {
      Recipient_Struct_Seq::_release(_ptr);
      _ptr = (Recipient_Struct_Seq *)NULL;
      return _ptr;
    }

    Recipient_Struct_Seq* _retn() {
      Recipient_Struct_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Recipient_Struct_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Recipient_Struct_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Recipient_Struct_Seq_var&);

    Recipient_Struct& operator[](::CORBA::ULong _index);
    const Recipient_Struct& operator[](::CORBA::ULong _index) const;

  };
  class  Recipient_Struct_Seq_out {
    private:
      Recipient_Struct_Seq_ptr& _ptr;
      static Recipient_Struct_Seq* _nil() { return (Recipient_Struct_Seq*)NULL; }

      void operator=(const Recipient_Struct_Seq_out&);
      void operator=(const Recipient_Struct_Seq_var&);
    public:
      Recipient_Struct_Seq_out(const Recipient_Struct_Seq_out& _o) : _ptr(_o._ptr) {}
      Recipient_Struct_Seq_out(Recipient_Struct_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Recipient_Struct_Seq_out(Recipient_Struct_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Recipient_Struct_Seq_out& operator=(Recipient_Struct_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Recipient_Struct_Seq_ptr&() { return _ptr; }
      Recipient_Struct_Seq_ptr& ptr() { return _ptr; }
      Recipient_Struct_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::TestData
  struct  TestData {

    ::CORBA::String_var name;
    ::CORBA::Float salary;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const TestData&);
    friend VISistream& _marshal_out(VISistream&, TestData&);

    friend VISostream& _marshal_in(VISostream& _strm, const TestData* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, TestData*& _obj);

  };
  typedef TestData * TestData_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_TestData;
  extern  ::CORBA::TypeCode_ptr _tc_TestData_get();

   void _insert_into_any(::CORBA::Any& _a, const TestData& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TestData& _val);

  class  TestData_out;

  class  TestData_var {
    friend class TestData_out;
  private:
    TestData_ptr _ptr;
  public:
    TestData_var() : _ptr((TestData*)NULL) {}
    TestData_var(TestData *_p) : _ptr(_p) {}

    TestData_var(const TestData_var& _var) {
      _ptr = _var._ptr ? (new TestData(*_var._ptr)) : (TestData*)NULL;
    }

    virtual ~TestData_var() { delete _ptr; }
    TestData_var& operator=(TestData* _p);
    TestData_var& operator=(const TestData_var& _var);
    operator TestData*() const { return _ptr; }

    TestData* operator->() { return _ptr; }
    const TestData* operator->() const { return _ptr; }

    operator TestData&() { return *_ptr; }
    operator const TestData&() const { return *_ptr; }

    const TestData& in() const { return *_ptr; }
    TestData& inout() { return *_ptr; }
    TestData_ptr& out() {
      delete _ptr;
      _ptr = (TestData_ptr) NULL;
      return _ptr;
    }

    TestData_ptr _retn() {
      TestData_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (TestData_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const TestData_var&);
    friend VISistream& _marshal_out(VISistream&, TestData_var&);
  };
  class  TestData_out {
    private:
      TestData_ptr& _ptr;
      static TestData* _nil() { return (TestData*)NULL; }

      void operator=(const TestData_out&);
      void operator=(const TestData_var&);
    public:
      TestData_out(const TestData_out& _o) : _ptr(_o._ptr) {}
      TestData_out(TestData_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      TestData_out(TestData_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      TestData_out& operator=(TestData* _p) {
        _ptr = _p;
        return *this;
      }
      operator TestData_ptr&() { return _ptr; }
      TestData_ptr& ptr() { return _ptr; }
      TestData* operator->() { return _ptr; }
  };
  class  TestData_Seq;
  typedef TestData_Seq* TestData_Seq_ptr;

  class  TestData_Seq : private VISResource {
  private:
    TestData *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static TestData *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(TestData* _data);

    TestData_Seq(::CORBA::ULong _max = 0);
    TestData_Seq(::CORBA::ULong max, ::CORBA::ULong length, TestData *_data,
                 ::CORBA::Boolean release = (::CORBA::Boolean)0);
    TestData_Seq(const TestData_Seq&);
    virtual ~TestData_Seq();

    TestData_Seq& operator=(const TestData_Seq&);
    TestData_Seq& operator=(const TestData_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, TestData *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    TestData *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const TestData* get_buffer() const;

    TestData& operator[](::CORBA::ULong _index);
    const TestData& operator[](::CORBA::ULong _index) const;

    static TestData_Seq *_duplicate(TestData_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(TestData_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const TestData_Seq&);
    friend VISistream& _marshal_out(VISistream&, TestData_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const TestData_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, TestData_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_TestData_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_TestData_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const TestData_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TestData_Seq& _val);
  class  TestData_Seq_out;

  class  TestData_Seq_var {
    friend class TestData_Seq_out;
     private:
    TestData_Seq *_ptr;
     public:
    TestData_Seq_var() : _ptr((TestData_Seq*)NULL) {}
    TestData_Seq_var(TestData_Seq *_p) : _ptr(_p) {}
    TestData_Seq_var(const TestData_Seq_var& _var) :_ptr(TestData_Seq::_duplicate(_var._ptr)){}
    virtual ~TestData_Seq_var() { TestData_Seq::_release(_ptr); }
    TestData_Seq_var& operator=(TestData_Seq* _p) {
      TestData_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    TestData_Seq_var& operator=(const TestData_Seq_var& _var) {
      TestData_Seq::_release(_ptr);
      _ptr = TestData_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator TestData_Seq*() const { return _ptr; }

    TestData_Seq* operator->() { return _ptr; }
    const TestData_Seq* operator->() const { return _ptr; }

    operator TestData_Seq&() { return *_ptr; }
    operator const TestData_Seq&() const { return *_ptr; }

    const TestData_Seq& in() const { return *_ptr; }
    TestData_Seq& inout() { return *_ptr; }
    TestData_Seq_ptr & out() {
      TestData_Seq::_release(_ptr);
      _ptr = (TestData_Seq *)NULL;
      return _ptr;
    }

    TestData_Seq* _retn() {
      TestData_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (TestData_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const TestData_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, TestData_Seq_var&);

    TestData& operator[](::CORBA::ULong _index);
    const TestData& operator[](::CORBA::ULong _index) const;

  };
  class  TestData_Seq_out {
    private:
      TestData_Seq_ptr& _ptr;
      static TestData_Seq* _nil() { return (TestData_Seq*)NULL; }

      void operator=(const TestData_Seq_out&);
      void operator=(const TestData_Seq_var&);
    public:
      TestData_Seq_out(const TestData_Seq_out& _o) : _ptr(_o._ptr) {}
      TestData_Seq_out(TestData_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      TestData_Seq_out(TestData_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      TestData_Seq_out& operator=(TestData_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator TestData_Seq_ptr&() { return _ptr; }
      TestData_Seq_ptr& ptr() { return _ptr; }
      TestData_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TIP
  struct  T_TIP {

    ::CORBA::Long eway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::Long templateId;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line4;
    ::CORBA::String_var Line5;
    ::CORBA::String_var Line6;
    ::CORBA::String_var LineColor1;
    ::CORBA::String_var LineColor2;
    ::CORBA::String_var LineColor3;
    ::CORBA::String_var LineColor4;
    ::CORBA::String_var LineColor5;
    ::CORBA::String_var LineColor6;
    ::CORBA::Short PicCode1;
    ::CORBA::Short PicCode2;
    ::CORBA::Short PicCode3;
    ::CORBA::Short PicCode4;
    ::CORBA::Short PicCode5;
    ::CORBA::Short Flashing;
    ::CORBA::Octet DisplayMode;
    ::CORBA::Octet ToggleMode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TIP&);
    friend VISistream& _marshal_out(VISistream&, T_TIP&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TIP* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TIP*& _obj);

  };
  typedef T_TIP * T_TIP_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TIP;
  extern  ::CORBA::TypeCode_ptr _tc_T_TIP_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TIP& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TIP& _val);

  class  T_TIP_out;

  class  T_TIP_var {
    friend class T_TIP_out;
  private:
    T_TIP_ptr _ptr;
  public:
    T_TIP_var() : _ptr((T_TIP*)NULL) {}
    T_TIP_var(T_TIP *_p) : _ptr(_p) {}

    T_TIP_var(const T_TIP_var& _var) {
      _ptr = _var._ptr ? (new T_TIP(*_var._ptr)) : (T_TIP*)NULL;
    }

    virtual ~T_TIP_var() { delete _ptr; }
    T_TIP_var& operator=(T_TIP* _p);
    T_TIP_var& operator=(const T_TIP_var& _var);
    operator T_TIP*() const { return _ptr; }

    T_TIP* operator->() { return _ptr; }
    const T_TIP* operator->() const { return _ptr; }

    operator T_TIP&() { return *_ptr; }
    operator const T_TIP&() const { return *_ptr; }

    const T_TIP& in() const { return *_ptr; }
    T_TIP& inout() { return *_ptr; }
    T_TIP_ptr& out() {
      delete _ptr;
      _ptr = (T_TIP_ptr) NULL;
      return _ptr;
    }

    T_TIP_ptr _retn() {
      T_TIP_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TIP_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TIP_var&);
    friend VISistream& _marshal_out(VISistream&, T_TIP_var&);
  };
  class  T_TIP_out {
    private:
      T_TIP_ptr& _ptr;
      static T_TIP* _nil() { return (T_TIP*)NULL; }

      void operator=(const T_TIP_out&);
      void operator=(const T_TIP_var&);
    public:
      T_TIP_out(const T_TIP_out& _o) : _ptr(_o._ptr) {}
      T_TIP_out(T_TIP_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TIP_out(T_TIP_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TIP_out& operator=(T_TIP* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TIP_ptr&() { return _ptr; }
      T_TIP_ptr& ptr() { return _ptr; }
      T_TIP* operator->() { return _ptr; }
  };
  class  T_TIP_Seq;
  typedef T_TIP_Seq* T_TIP_Seq_ptr;

  class  T_TIP_Seq : private VISResource {
  private:
    T_TIP *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TIP *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TIP* _data);

    T_TIP_Seq(::CORBA::ULong _max = 0);
    T_TIP_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TIP *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TIP_Seq(const T_TIP_Seq&);
    virtual ~T_TIP_Seq();

    T_TIP_Seq& operator=(const T_TIP_Seq&);
    T_TIP_Seq& operator=(const T_TIP_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TIP *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TIP *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TIP* get_buffer() const;

    T_TIP& operator[](::CORBA::ULong _index);
    const T_TIP& operator[](::CORBA::ULong _index) const;

    static T_TIP_Seq *_duplicate(T_TIP_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TIP_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TIP_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TIP_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TIP_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TIP_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TIP_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TIP_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TIP_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TIP_Seq& _val);
  class  T_TIP_Seq_out;

  class  T_TIP_Seq_var {
    friend class T_TIP_Seq_out;
     private:
    T_TIP_Seq *_ptr;
     public:
    T_TIP_Seq_var() : _ptr((T_TIP_Seq*)NULL) {}
    T_TIP_Seq_var(T_TIP_Seq *_p) : _ptr(_p) {}
    T_TIP_Seq_var(const T_TIP_Seq_var& _var) :_ptr(T_TIP_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TIP_Seq_var() { T_TIP_Seq::_release(_ptr); }
    T_TIP_Seq_var& operator=(T_TIP_Seq* _p) {
      T_TIP_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TIP_Seq_var& operator=(const T_TIP_Seq_var& _var) {
      T_TIP_Seq::_release(_ptr);
      _ptr = T_TIP_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TIP_Seq*() const { return _ptr; }

    T_TIP_Seq* operator->() { return _ptr; }
    const T_TIP_Seq* operator->() const { return _ptr; }

    operator T_TIP_Seq&() { return *_ptr; }
    operator const T_TIP_Seq&() const { return *_ptr; }

    const T_TIP_Seq& in() const { return *_ptr; }
    T_TIP_Seq& inout() { return *_ptr; }
    T_TIP_Seq_ptr & out() {
      T_TIP_Seq::_release(_ptr);
      _ptr = (T_TIP_Seq *)NULL;
      return _ptr;
    }

    T_TIP_Seq* _retn() {
      T_TIP_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TIP_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TIP_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TIP_Seq_var&);

    T_TIP& operator[](::CORBA::ULong _index);
    const T_TIP& operator[](::CORBA::ULong _index) const;

  };
  class  T_TIP_Seq_out {
    private:
      T_TIP_Seq_ptr& _ptr;
      static T_TIP_Seq* _nil() { return (T_TIP_Seq*)NULL; }

      void operator=(const T_TIP_Seq_out&);
      void operator=(const T_TIP_Seq_var&);
    public:
      T_TIP_Seq_out(const T_TIP_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TIP_Seq_out(T_TIP_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TIP_Seq_out(T_TIP_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TIP_Seq_out& operator=(T_TIP_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TIP_Seq_ptr&() { return _ptr; }
      T_TIP_Seq_ptr& ptr() { return _ptr; }
      T_TIP_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TEP
  struct  T_TEP {

    ::CORBA::Long eway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::Long templateId;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line4;
    ::CORBA::String_var Line5;
    ::CORBA::String_var Line6;
    ::CORBA::String_var LineColor1;
    ::CORBA::String_var LineColor2;
    ::CORBA::String_var LineColor3;
    ::CORBA::String_var LineColor4;
    ::CORBA::String_var LineColor5;
    ::CORBA::String_var LineColor6;
    ::CORBA::Short PicCode1;
    ::CORBA::Short PicCode2;
    ::CORBA::Short PicCode3;
    ::CORBA::Short PicCode4;
    ::CORBA::Short PicCode5;
    ::CORBA::Short Flashing;
    ::CORBA::Octet DisplayMode;
    ::CORBA::Octet ToggleMode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TEP&);
    friend VISistream& _marshal_out(VISistream&, T_TEP&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TEP* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TEP*& _obj);

  };
  typedef T_TEP * T_TEP_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TEP;
  extern  ::CORBA::TypeCode_ptr _tc_T_TEP_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TEP& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TEP& _val);

  class  T_TEP_out;

  class  T_TEP_var {
    friend class T_TEP_out;
  private:
    T_TEP_ptr _ptr;
  public:
    T_TEP_var() : _ptr((T_TEP*)NULL) {}
    T_TEP_var(T_TEP *_p) : _ptr(_p) {}

    T_TEP_var(const T_TEP_var& _var) {
      _ptr = _var._ptr ? (new T_TEP(*_var._ptr)) : (T_TEP*)NULL;
    }

    virtual ~T_TEP_var() { delete _ptr; }
    T_TEP_var& operator=(T_TEP* _p);
    T_TEP_var& operator=(const T_TEP_var& _var);
    operator T_TEP*() const { return _ptr; }

    T_TEP* operator->() { return _ptr; }
    const T_TEP* operator->() const { return _ptr; }

    operator T_TEP&() { return *_ptr; }
    operator const T_TEP&() const { return *_ptr; }

    const T_TEP& in() const { return *_ptr; }
    T_TEP& inout() { return *_ptr; }
    T_TEP_ptr& out() {
      delete _ptr;
      _ptr = (T_TEP_ptr) NULL;
      return _ptr;
    }

    T_TEP_ptr _retn() {
      T_TEP_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TEP_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TEP_var&);
    friend VISistream& _marshal_out(VISistream&, T_TEP_var&);
  };
  class  T_TEP_out {
    private:
      T_TEP_ptr& _ptr;
      static T_TEP* _nil() { return (T_TEP*)NULL; }

      void operator=(const T_TEP_out&);
      void operator=(const T_TEP_var&);
    public:
      T_TEP_out(const T_TEP_out& _o) : _ptr(_o._ptr) {}
      T_TEP_out(T_TEP_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TEP_out(T_TEP_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TEP_out& operator=(T_TEP* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TEP_ptr&() { return _ptr; }
      T_TEP_ptr& ptr() { return _ptr; }
      T_TEP* operator->() { return _ptr; }
  };
  class  T_TEP_Seq;
  typedef T_TEP_Seq* T_TEP_Seq_ptr;

  class  T_TEP_Seq : private VISResource {
  private:
    T_TEP *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TEP *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TEP* _data);

    T_TEP_Seq(::CORBA::ULong _max = 0);
    T_TEP_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TEP *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TEP_Seq(const T_TEP_Seq&);
    virtual ~T_TEP_Seq();

    T_TEP_Seq& operator=(const T_TEP_Seq&);
    T_TEP_Seq& operator=(const T_TEP_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TEP *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TEP *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TEP* get_buffer() const;

    T_TEP& operator[](::CORBA::ULong _index);
    const T_TEP& operator[](::CORBA::ULong _index) const;

    static T_TEP_Seq *_duplicate(T_TEP_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TEP_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TEP_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TEP_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TEP_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TEP_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TEP_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TEP_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TEP_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TEP_Seq& _val);
  class  T_TEP_Seq_out;

  class  T_TEP_Seq_var {
    friend class T_TEP_Seq_out;
     private:
    T_TEP_Seq *_ptr;
     public:
    T_TEP_Seq_var() : _ptr((T_TEP_Seq*)NULL) {}
    T_TEP_Seq_var(T_TEP_Seq *_p) : _ptr(_p) {}
    T_TEP_Seq_var(const T_TEP_Seq_var& _var) :_ptr(T_TEP_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TEP_Seq_var() { T_TEP_Seq::_release(_ptr); }
    T_TEP_Seq_var& operator=(T_TEP_Seq* _p) {
      T_TEP_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TEP_Seq_var& operator=(const T_TEP_Seq_var& _var) {
      T_TEP_Seq::_release(_ptr);
      _ptr = T_TEP_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TEP_Seq*() const { return _ptr; }

    T_TEP_Seq* operator->() { return _ptr; }
    const T_TEP_Seq* operator->() const { return _ptr; }

    operator T_TEP_Seq&() { return *_ptr; }
    operator const T_TEP_Seq&() const { return *_ptr; }

    const T_TEP_Seq& in() const { return *_ptr; }
    T_TEP_Seq& inout() { return *_ptr; }
    T_TEP_Seq_ptr & out() {
      T_TEP_Seq::_release(_ptr);
      _ptr = (T_TEP_Seq *)NULL;
      return _ptr;
    }

    T_TEP_Seq* _retn() {
      T_TEP_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TEP_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TEP_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TEP_Seq_var&);

    T_TEP& operator[](::CORBA::ULong _index);
    const T_TEP& operator[](::CORBA::ULong _index) const;

  };
  class  T_TEP_Seq_out {
    private:
      T_TEP_Seq_ptr& _ptr;
      static T_TEP_Seq* _nil() { return (T_TEP_Seq*)NULL; }

      void operator=(const T_TEP_Seq_out&);
      void operator=(const T_TEP_Seq_var&);
    public:
      T_TEP_Seq_out(const T_TEP_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TEP_Seq_out(T_TEP_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TEP_Seq_out(T_TEP_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TEP_Seq_out& operator=(T_TEP_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TEP_Seq_ptr&() { return _ptr; }
      T_TEP_Seq_ptr& ptr() { return _ptr; }
      T_TEP_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TTP
  struct  T_TTP {

    ::CORBA::Long eway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::Long templateId;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line4;
    ::CORBA::String_var Line5;
    ::CORBA::String_var Line6;
    ::CORBA::String_var LineColor1;
    ::CORBA::String_var LineColor2;
    ::CORBA::String_var LineColor3;
    ::CORBA::String_var LineColor4;
    ::CORBA::String_var LineColor5;
    ::CORBA::String_var LineColor6;
    ::CORBA::Short PicCode1;
    ::CORBA::Short PicCode2;
    ::CORBA::Short PicCode3;
    ::CORBA::Short PicCode4;
    ::CORBA::Short PicCode5;
    ::CORBA::Short Flashing;
    ::CORBA::Octet DisplayMode;
    ::CORBA::Octet ToggleMode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TTP&);
    friend VISistream& _marshal_out(VISistream&, T_TTP&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TTP* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TTP*& _obj);

  };
  typedef T_TTP * T_TTP_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TTP;
  extern  ::CORBA::TypeCode_ptr _tc_T_TTP_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TTP& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TTP& _val);

  class  T_TTP_out;

  class  T_TTP_var {
    friend class T_TTP_out;
  private:
    T_TTP_ptr _ptr;
  public:
    T_TTP_var() : _ptr((T_TTP*)NULL) {}
    T_TTP_var(T_TTP *_p) : _ptr(_p) {}

    T_TTP_var(const T_TTP_var& _var) {
      _ptr = _var._ptr ? (new T_TTP(*_var._ptr)) : (T_TTP*)NULL;
    }

    virtual ~T_TTP_var() { delete _ptr; }
    T_TTP_var& operator=(T_TTP* _p);
    T_TTP_var& operator=(const T_TTP_var& _var);
    operator T_TTP*() const { return _ptr; }

    T_TTP* operator->() { return _ptr; }
    const T_TTP* operator->() const { return _ptr; }

    operator T_TTP&() { return *_ptr; }
    operator const T_TTP&() const { return *_ptr; }

    const T_TTP& in() const { return *_ptr; }
    T_TTP& inout() { return *_ptr; }
    T_TTP_ptr& out() {
      delete _ptr;
      _ptr = (T_TTP_ptr) NULL;
      return _ptr;
    }

    T_TTP_ptr _retn() {
      T_TTP_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TTP_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TTP_var&);
    friend VISistream& _marshal_out(VISistream&, T_TTP_var&);
  };
  class  T_TTP_out {
    private:
      T_TTP_ptr& _ptr;
      static T_TTP* _nil() { return (T_TTP*)NULL; }

      void operator=(const T_TTP_out&);
      void operator=(const T_TTP_var&);
    public:
      T_TTP_out(const T_TTP_out& _o) : _ptr(_o._ptr) {}
      T_TTP_out(T_TTP_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TTP_out(T_TTP_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TTP_out& operator=(T_TTP* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TTP_ptr&() { return _ptr; }
      T_TTP_ptr& ptr() { return _ptr; }
      T_TTP* operator->() { return _ptr; }
  };
  class  T_TTP_Seq;
  typedef T_TTP_Seq* T_TTP_Seq_ptr;

  class  T_TTP_Seq : private VISResource {
  private:
    T_TTP *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TTP *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TTP* _data);

    T_TTP_Seq(::CORBA::ULong _max = 0);
    T_TTP_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TTP *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TTP_Seq(const T_TTP_Seq&);
    virtual ~T_TTP_Seq();

    T_TTP_Seq& operator=(const T_TTP_Seq&);
    T_TTP_Seq& operator=(const T_TTP_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TTP *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TTP *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TTP* get_buffer() const;

    T_TTP& operator[](::CORBA::ULong _index);
    const T_TTP& operator[](::CORBA::ULong _index) const;

    static T_TTP_Seq *_duplicate(T_TTP_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TTP_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TTP_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TTP_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TTP_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TTP_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TTP_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TTP_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TTP_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TTP_Seq& _val);
  class  T_TTP_Seq_out;

  class  T_TTP_Seq_var {
    friend class T_TTP_Seq_out;
     private:
    T_TTP_Seq *_ptr;
     public:
    T_TTP_Seq_var() : _ptr((T_TTP_Seq*)NULL) {}
    T_TTP_Seq_var(T_TTP_Seq *_p) : _ptr(_p) {}
    T_TTP_Seq_var(const T_TTP_Seq_var& _var) :_ptr(T_TTP_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TTP_Seq_var() { T_TTP_Seq::_release(_ptr); }
    T_TTP_Seq_var& operator=(T_TTP_Seq* _p) {
      T_TTP_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TTP_Seq_var& operator=(const T_TTP_Seq_var& _var) {
      T_TTP_Seq::_release(_ptr);
      _ptr = T_TTP_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TTP_Seq*() const { return _ptr; }

    T_TTP_Seq* operator->() { return _ptr; }
    const T_TTP_Seq* operator->() const { return _ptr; }

    operator T_TTP_Seq&() { return *_ptr; }
    operator const T_TTP_Seq&() const { return *_ptr; }

    const T_TTP_Seq& in() const { return *_ptr; }
    T_TTP_Seq& inout() { return *_ptr; }
    T_TTP_Seq_ptr & out() {
      T_TTP_Seq::_release(_ptr);
      _ptr = (T_TTP_Seq *)NULL;
      return _ptr;
    }

    T_TTP_Seq* _retn() {
      T_TTP_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TTP_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TTP_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TTP_Seq_var&);

    T_TTP& operator[](::CORBA::ULong _index);
    const T_TTP& operator[](::CORBA::ULong _index) const;

  };
  class  T_TTP_Seq_out {
    private:
      T_TTP_Seq_ptr& _ptr;
      static T_TTP_Seq* _nil() { return (T_TTP_Seq*)NULL; }

      void operator=(const T_TTP_Seq_out&);
      void operator=(const T_TTP_Seq_var&);
    public:
      T_TTP_Seq_out(const T_TTP_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TTP_Seq_out(T_TTP_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TTP_Seq_out(T_TTP_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TTP_Seq_out& operator=(T_TTP_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TTP_Seq_ptr&() { return _ptr; }
      T_TTP_Seq_ptr& ptr() { return _ptr; }
      T_TTP_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TSP
  struct  T_TSP {

    ::CORBA::Long eway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::Long templateId;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line4;
    ::CORBA::String_var Line5;
    ::CORBA::String_var Line6;
    ::CORBA::String_var LineColor1;
    ::CORBA::String_var LineColor2;
    ::CORBA::String_var LineColor3;
    ::CORBA::String_var LineColor4;
    ::CORBA::String_var LineColor5;
    ::CORBA::String_var LineColor6;
    ::CORBA::Short PicCode1;
    ::CORBA::Short PicCode2;
    ::CORBA::Short PicCode3;
    ::CORBA::Short PicCode4;
    ::CORBA::Short PicCode5;
    ::CORBA::Short Flashing;
    ::CORBA::Octet DisplayMode;
    ::CORBA::Octet ToggleMode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TSP&);
    friend VISistream& _marshal_out(VISistream&, T_TSP&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TSP* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TSP*& _obj);

  };
  typedef T_TSP * T_TSP_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TSP;
  extern  ::CORBA::TypeCode_ptr _tc_T_TSP_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TSP& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TSP& _val);

  class  T_TSP_out;

  class  T_TSP_var {
    friend class T_TSP_out;
  private:
    T_TSP_ptr _ptr;
  public:
    T_TSP_var() : _ptr((T_TSP*)NULL) {}
    T_TSP_var(T_TSP *_p) : _ptr(_p) {}

    T_TSP_var(const T_TSP_var& _var) {
      _ptr = _var._ptr ? (new T_TSP(*_var._ptr)) : (T_TSP*)NULL;
    }

    virtual ~T_TSP_var() { delete _ptr; }
    T_TSP_var& operator=(T_TSP* _p);
    T_TSP_var& operator=(const T_TSP_var& _var);
    operator T_TSP*() const { return _ptr; }

    T_TSP* operator->() { return _ptr; }
    const T_TSP* operator->() const { return _ptr; }

    operator T_TSP&() { return *_ptr; }
    operator const T_TSP&() const { return *_ptr; }

    const T_TSP& in() const { return *_ptr; }
    T_TSP& inout() { return *_ptr; }
    T_TSP_ptr& out() {
      delete _ptr;
      _ptr = (T_TSP_ptr) NULL;
      return _ptr;
    }

    T_TSP_ptr _retn() {
      T_TSP_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TSP_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TSP_var&);
    friend VISistream& _marshal_out(VISistream&, T_TSP_var&);
  };
  class  T_TSP_out {
    private:
      T_TSP_ptr& _ptr;
      static T_TSP* _nil() { return (T_TSP*)NULL; }

      void operator=(const T_TSP_out&);
      void operator=(const T_TSP_var&);
    public:
      T_TSP_out(const T_TSP_out& _o) : _ptr(_o._ptr) {}
      T_TSP_out(T_TSP_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TSP_out(T_TSP_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TSP_out& operator=(T_TSP* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TSP_ptr&() { return _ptr; }
      T_TSP_ptr& ptr() { return _ptr; }
      T_TSP* operator->() { return _ptr; }
  };
  class  T_TSP_Seq;
  typedef T_TSP_Seq* T_TSP_Seq_ptr;

  class  T_TSP_Seq : private VISResource {
  private:
    T_TSP *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TSP *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TSP* _data);

    T_TSP_Seq(::CORBA::ULong _max = 0);
    T_TSP_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TSP *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TSP_Seq(const T_TSP_Seq&);
    virtual ~T_TSP_Seq();

    T_TSP_Seq& operator=(const T_TSP_Seq&);
    T_TSP_Seq& operator=(const T_TSP_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TSP *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TSP *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TSP* get_buffer() const;

    T_TSP& operator[](::CORBA::ULong _index);
    const T_TSP& operator[](::CORBA::ULong _index) const;

    static T_TSP_Seq *_duplicate(T_TSP_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TSP_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TSP_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TSP_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TSP_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TSP_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TSP_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TSP_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TSP_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TSP_Seq& _val);
  class  T_TSP_Seq_out;

  class  T_TSP_Seq_var {
    friend class T_TSP_Seq_out;
     private:
    T_TSP_Seq *_ptr;
     public:
    T_TSP_Seq_var() : _ptr((T_TSP_Seq*)NULL) {}
    T_TSP_Seq_var(T_TSP_Seq *_p) : _ptr(_p) {}
    T_TSP_Seq_var(const T_TSP_Seq_var& _var) :_ptr(T_TSP_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TSP_Seq_var() { T_TSP_Seq::_release(_ptr); }
    T_TSP_Seq_var& operator=(T_TSP_Seq* _p) {
      T_TSP_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TSP_Seq_var& operator=(const T_TSP_Seq_var& _var) {
      T_TSP_Seq::_release(_ptr);
      _ptr = T_TSP_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TSP_Seq*() const { return _ptr; }

    T_TSP_Seq* operator->() { return _ptr; }
    const T_TSP_Seq* operator->() const { return _ptr; }

    operator T_TSP_Seq&() { return *_ptr; }
    operator const T_TSP_Seq&() const { return *_ptr; }

    const T_TSP_Seq& in() const { return *_ptr; }
    T_TSP_Seq& inout() { return *_ptr; }
    T_TSP_Seq_ptr & out() {
      T_TSP_Seq::_release(_ptr);
      _ptr = (T_TSP_Seq *)NULL;
      return _ptr;
    }

    T_TSP_Seq* _retn() {
      T_TSP_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TSP_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TSP_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TSP_Seq_var&);

    T_TSP& operator[](::CORBA::ULong _index);
    const T_TSP& operator[](::CORBA::ULong _index) const;

  };
  class  T_TSP_Seq_out {
    private:
      T_TSP_Seq_ptr& _ptr;
      static T_TSP_Seq* _nil() { return (T_TSP_Seq*)NULL; }

      void operator=(const T_TSP_Seq_out&);
      void operator=(const T_TSP_Seq_var&);
    public:
      T_TSP_Seq_out(const T_TSP_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TSP_Seq_out(T_TSP_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TSP_Seq_out(T_TSP_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TSP_Seq_out& operator=(T_TSP_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TSP_Seq_ptr&() { return _ptr; }
      T_TSP_Seq_ptr& ptr() { return _ptr; }
      T_TSP_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::T_TIC
  struct  T_TIC {

    ::CORBA::Long eway_code;
    ::CORBA::Long category_label;
    ::CORBA::Long Inhibition;
    ::CORBA::Long seq_No;
    ::CORBA::Long templateId;
    ::CORBA::String_var Line1;
    ::CORBA::String_var Line2;
    ::CORBA::String_var Line3;
    ::CORBA::String_var Line4;
    ::CORBA::String_var Line5;
    ::CORBA::String_var Line6;
    ::CORBA::String_var LineColor1;
    ::CORBA::String_var LineColor2;
    ::CORBA::String_var LineColor3;
    ::CORBA::String_var LineColor4;
    ::CORBA::String_var LineColor5;
    ::CORBA::String_var LineColor6;
    ::CORBA::Short PicCode1;
    ::CORBA::Short PicCode2;
    ::CORBA::Short PicCode3;
    ::CORBA::Short PicCode4;
    ::CORBA::Short PicCode5;
    ::CORBA::Short Flashing;
    ::CORBA::Octet DisplayMode;
    ::CORBA::Octet ToggleMode;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const T_TIC&);
    friend VISistream& _marshal_out(VISistream&, T_TIC&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TIC* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TIC*& _obj);

  };
  typedef T_TIC * T_TIC_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_T_TIC;
  extern  ::CORBA::TypeCode_ptr _tc_T_TIC_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TIC& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TIC& _val);

  class  T_TIC_out;

  class  T_TIC_var {
    friend class T_TIC_out;
  private:
    T_TIC_ptr _ptr;
  public:
    T_TIC_var() : _ptr((T_TIC*)NULL) {}
    T_TIC_var(T_TIC *_p) : _ptr(_p) {}

    T_TIC_var(const T_TIC_var& _var) {
      _ptr = _var._ptr ? (new T_TIC(*_var._ptr)) : (T_TIC*)NULL;
    }

    virtual ~T_TIC_var() { delete _ptr; }
    T_TIC_var& operator=(T_TIC* _p);
    T_TIC_var& operator=(const T_TIC_var& _var);
    operator T_TIC*() const { return _ptr; }

    T_TIC* operator->() { return _ptr; }
    const T_TIC* operator->() const { return _ptr; }

    operator T_TIC&() { return *_ptr; }
    operator const T_TIC&() const { return *_ptr; }

    const T_TIC& in() const { return *_ptr; }
    T_TIC& inout() { return *_ptr; }
    T_TIC_ptr& out() {
      delete _ptr;
      _ptr = (T_TIC_ptr) NULL;
      return _ptr;
    }

    T_TIC_ptr _retn() {
      T_TIC_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (T_TIC_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TIC_var&);
    friend VISistream& _marshal_out(VISistream&, T_TIC_var&);
  };
  class  T_TIC_out {
    private:
      T_TIC_ptr& _ptr;
      static T_TIC* _nil() { return (T_TIC*)NULL; }

      void operator=(const T_TIC_out&);
      void operator=(const T_TIC_var&);
    public:
      T_TIC_out(const T_TIC_out& _o) : _ptr(_o._ptr) {}
      T_TIC_out(T_TIC_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TIC_out(T_TIC_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TIC_out& operator=(T_TIC* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TIC_ptr&() { return _ptr; }
      T_TIC_ptr& ptr() { return _ptr; }
      T_TIC* operator->() { return _ptr; }
  };
  class  T_TIC_Seq;
  typedef T_TIC_Seq* T_TIC_Seq_ptr;

  class  T_TIC_Seq : private VISResource {
  private:
    T_TIC *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static T_TIC *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(T_TIC* _data);

    T_TIC_Seq(::CORBA::ULong _max = 0);
    T_TIC_Seq(::CORBA::ULong max, ::CORBA::ULong length, T_TIC *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    T_TIC_Seq(const T_TIC_Seq&);
    virtual ~T_TIC_Seq();

    T_TIC_Seq& operator=(const T_TIC_Seq&);
    T_TIC_Seq& operator=(const T_TIC_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, T_TIC *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    T_TIC *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const T_TIC* get_buffer() const;

    T_TIC& operator[](::CORBA::ULong _index);
    const T_TIC& operator[](::CORBA::ULong _index) const;

    static T_TIC_Seq *_duplicate(T_TIC_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(T_TIC_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const T_TIC_Seq&);
    friend VISistream& _marshal_out(VISistream&, T_TIC_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const T_TIC_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, T_TIC_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_T_TIC_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_T_TIC_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const T_TIC_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, T_TIC_Seq& _val);
  class  T_TIC_Seq_out;

  class  T_TIC_Seq_var {
    friend class T_TIC_Seq_out;
     private:
    T_TIC_Seq *_ptr;
     public:
    T_TIC_Seq_var() : _ptr((T_TIC_Seq*)NULL) {}
    T_TIC_Seq_var(T_TIC_Seq *_p) : _ptr(_p) {}
    T_TIC_Seq_var(const T_TIC_Seq_var& _var) :_ptr(T_TIC_Seq::_duplicate(_var._ptr)){}
    virtual ~T_TIC_Seq_var() { T_TIC_Seq::_release(_ptr); }
    T_TIC_Seq_var& operator=(T_TIC_Seq* _p) {
      T_TIC_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    T_TIC_Seq_var& operator=(const T_TIC_Seq_var& _var) {
      T_TIC_Seq::_release(_ptr);
      _ptr = T_TIC_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator T_TIC_Seq*() const { return _ptr; }

    T_TIC_Seq* operator->() { return _ptr; }
    const T_TIC_Seq* operator->() const { return _ptr; }

    operator T_TIC_Seq&() { return *_ptr; }
    operator const T_TIC_Seq&() const { return *_ptr; }

    const T_TIC_Seq& in() const { return *_ptr; }
    T_TIC_Seq& inout() { return *_ptr; }
    T_TIC_Seq_ptr & out() {
      T_TIC_Seq::_release(_ptr);
      _ptr = (T_TIC_Seq *)NULL;
      return _ptr;
    }

    T_TIC_Seq* _retn() {
      T_TIC_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (T_TIC_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const T_TIC_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, T_TIC_Seq_var&);

    T_TIC& operator[](::CORBA::ULong _index);
    const T_TIC& operator[](::CORBA::ULong _index) const;

  };
  class  T_TIC_Seq_out {
    private:
      T_TIC_Seq_ptr& _ptr;
      static T_TIC_Seq* _nil() { return (T_TIC_Seq*)NULL; }

      void operator=(const T_TIC_Seq_out&);
      void operator=(const T_TIC_Seq_var&);
    public:
      T_TIC_Seq_out(const T_TIC_Seq_out& _o) : _ptr(_o._ptr) {}
      T_TIC_Seq_out(T_TIC_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      T_TIC_Seq_out(T_TIC_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      T_TIC_Seq_out& operator=(T_TIC_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator T_TIC_Seq_ptr&() { return _ptr; }
      T_TIC_Seq_ptr& ptr() { return _ptr; }
      T_TIC_Seq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS*& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_EMAS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_EMAS& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS_Seq& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS_Seq* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_EMAS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_EMAS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_EMAS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_EMAS_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS*& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_EMAS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_EMAS& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS_Seq& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS_Seq* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_EMAS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_EMAS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_EMAS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_EMAS_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasure& v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasure* v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasure*& v);
  void _insert_into_any(::CORBA::Any& a, const EMASTrafficMeasure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EMASTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasure_var& v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasure_var& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasureSeq& v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasureSeq* v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasureSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const EMASTrafficMeasureSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EMASTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const EMASTrafficMeasureSeq_var& v);
  VISistream& _marshal_out(VISistream& s, EMASTrafficMeasureSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasure& v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasure* v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasure*& v);
  void _insert_into_any(::CORBA::Any& a, const EMASLaneTrafficMeasure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EMASLaneTrafficMeasure& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasure_var& v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasure_var& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasureSeq& v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasureSeq* v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasureSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const EMASLaneTrafficMeasureSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EMASLaneTrafficMeasureSeq& v);
  VISostream& _marshal_in(VISostream& s, const EMASLaneTrafficMeasureSeq_var& v);
  VISistream& _marshal_out(VISistream& s, EMASLaneTrafficMeasureSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const PMCS& v);
  VISistream& _marshal_out(VISistream& s, PMCS& v);
  VISostream& _marshal_in(VISostream& s, const PMCS* v);
  VISistream& _marshal_out(VISistream& s, PMCS*& v);
  void _insert_into_any(::CORBA::Any& a, const PMCS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PMCS& v);
  VISostream& _marshal_in(VISostream& s, const PMCS_var& v);
  VISistream& _marshal_out(VISistream& s, PMCS_var& v);
  VISostream& _marshal_in(VISostream& s, const PMCSSeq& v);
  VISistream& _marshal_out(VISistream& s, PMCSSeq& v);
  VISostream& _marshal_in(VISostream& s, const PMCSSeq* v);
  VISistream& _marshal_out(VISistream& s, PMCSSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const PMCSSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PMCSSeq& v);
  VISostream& _marshal_in(VISostream& s, const PMCSSeq_var& v);
  VISistream& _marshal_out(VISistream& s, PMCSSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const SatusChange& v);
  VISistream& _marshal_out(VISistream& s, SatusChange& v);
  VISostream& _marshal_in(VISostream& s, const SatusChange* v);
  VISistream& _marshal_out(VISistream& s, SatusChange*& v);
  void _insert_into_any(::CORBA::Any& a, const SatusChange& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SatusChange& v);
  VISostream& _marshal_in(VISostream& s, const SatusChange_var& v);
  VISistream& _marshal_out(VISistream& s, SatusChange_var& v);
  VISostream& _marshal_in(VISostream& s, const SatusChangeSeq& v);
  VISistream& _marshal_out(VISistream& s, SatusChangeSeq& v);
  VISostream& _marshal_in(VISostream& s, const SatusChangeSeq* v);
  VISistream& _marshal_out(VISistream& s, SatusChangeSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const SatusChangeSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SatusChangeSeq& v);
  VISostream& _marshal_in(VISostream& s, const SatusChangeSeq_var& v);
  VISistream& _marshal_out(VISistream& s, SatusChangeSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const ANYSeq& v);
  VISistream& _marshal_out(VISistream& s, ANYSeq& v);
  VISostream& _marshal_in(VISostream& s, const ANYSeq* v);
  VISistream& _marshal_out(VISistream& s, ANYSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const ANYSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ANYSeq& v);
  VISostream& _marshal_in(VISostream& s, const ANYSeq_var& v);
  VISistream& _marshal_out(VISistream& s, ANYSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Partner& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Partner& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Partner_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Partner_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Partner_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Partner_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_VehInfo& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_VehInfo& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_VehInfo_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_VehInfo_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehInfo_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehInfo_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS& v);
  VISistream& _marshal_out(VISistream& s, T_ELS& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS* v);
  VISistream& _marshal_out(VISistream& s, T_ELS*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Accident& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Accident& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Accident* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Accident*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Accident& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Accident& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Accident_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Accident_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadwork& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadwork& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadwork* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadwork*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Roadwork& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Roadwork& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadwork_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadwork_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehicleBreakdown& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehicleBreakdown& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehicleBreakdown* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehicleBreakdown*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_VehicleBreakdown& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_VehicleBreakdown& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_VehicleBreakdown_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_VehicleBreakdown_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_UnattendedVehicle& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_UnattendedVehicle& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_UnattendedVehicle* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_UnattendedVehicle*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_UnattendedVehicle& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_UnattendedVehicle& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_UnattendedVehicle_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_UnattendedVehicle_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Weather& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Weather& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Weather* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Weather*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Weather& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Weather& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Weather_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Weather_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Obstacle& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Obstacle& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Obstacle* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Obstacle*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Obstacle& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Obstacle& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Obstacle_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Obstacle_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_SlowTraffic& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_SlowTraffic& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_SlowTraffic* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_SlowTraffic*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_SlowTraffic& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_SlowTraffic& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_SlowTraffic_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_SlowTraffic_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadblock& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadblock& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadblock* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadblock*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Roadblock& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Roadblock& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Roadblock_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Roadblock_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Misc& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Misc& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Misc* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Misc*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Misc& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Misc& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Misc_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Misc_var& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Diversion& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Diversion& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Diversion* v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Diversion*& v);
  void _insert_into_any(::CORBA::Any& a, const T_ELS_Diversion& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_ELS_Diversion& v);
  VISostream& _marshal_in(VISostream& s, const T_ELS_Diversion_var& v);
  VISistream& _marshal_out(VISistream& s, T_ELS_Diversion_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TID& v);
  VISistream& _marshal_out(VISistream& s, T_TID& v);
  VISostream& _marshal_in(VISostream& s, const T_TID* v);
  VISistream& _marshal_out(VISistream& s, T_TID*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TID& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TID& v);
  VISostream& _marshal_in(VISostream& s, const T_TID_var& v);
  VISistream& _marshal_out(VISistream& s, T_TID_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TID_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TID_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TID_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TID_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TID_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TID_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TID_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TID_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD& v);
  VISistream& _marshal_out(VISistream& s, T_TMD& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD* v);
  VISistream& _marshal_out(VISistream& s, T_TMD*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TMD& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TMD& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD_var& v);
  VISistream& _marshal_out(VISistream& s, T_TMD_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TMD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TMD_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TMD_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TMD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TMD_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TMD_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TED& v);
  VISistream& _marshal_out(VISistream& s, T_TED& v);
  VISostream& _marshal_in(VISostream& s, const T_TED* v);
  VISistream& _marshal_out(VISistream& s, T_TED*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TED& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TED& v);
  VISostream& _marshal_in(VISostream& s, const T_TED_var& v);
  VISistream& _marshal_out(VISistream& s, T_TED_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TED_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TED_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TED_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TED_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TED_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TED_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TED_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TED_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD& v);
  VISistream& _marshal_out(VISistream& s, T_TTD& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD* v);
  VISistream& _marshal_out(VISistream& s, T_TTD*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TTD& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TTD& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD_var& v);
  VISistream& _marshal_out(VISistream& s, T_TTD_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TTD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TTD_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TTD_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TTD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TTD_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TTD_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD& v);
  VISistream& _marshal_out(VISistream& s, T_CMD& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD* v);
  VISistream& _marshal_out(VISistream& s, T_CMD*& v);
  void _insert_into_any(::CORBA::Any& a, const T_CMD& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_CMD& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD_var& v);
  VISistream& _marshal_out(VISistream& s, T_CMD_var& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_CMD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_CMD_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_CMD_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_CMD_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_CMD_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_CMD_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN& v);
  VISistream& _marshal_out(VISistream& s, T_SCN& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN* v);
  VISistream& _marshal_out(VISistream& s, T_SCN*& v);
  void _insert_into_any(::CORBA::Any& a, const T_SCN& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SCN& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_var& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_SCN_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_SCN_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SCN_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG* v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG*& v);
  void _insert_into_any(::CORBA::Any& a, const T_SCN_PROG& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SCN_PROG& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG_var& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG_var& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_SCN_PROG_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_SCN_PROG_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_SCN_PROG_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_SCN_PROG_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct& v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct* v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Label_Struct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Label_Struct& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct_Seq& v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct_Seq* v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Label_Struct_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Label_Struct_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Label_Struct_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Label_Struct_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct& v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct* v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct*& v);
  void _insert_into_any(::CORBA::Any& a, const Recipient_Struct& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Recipient_Struct& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct_var& v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct_var& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct_Seq& v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct_Seq* v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Recipient_Struct_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Recipient_Struct_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Recipient_Struct_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Recipient_Struct_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const TestData& v);
  VISistream& _marshal_out(VISistream& s, TestData& v);
  VISostream& _marshal_in(VISostream& s, const TestData* v);
  VISistream& _marshal_out(VISistream& s, TestData*& v);
  void _insert_into_any(::CORBA::Any& a, const TestData& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TestData& v);
  VISostream& _marshal_in(VISostream& s, const TestData_var& v);
  VISistream& _marshal_out(VISistream& s, TestData_var& v);
  VISostream& _marshal_in(VISostream& s, const TestData_Seq& v);
  VISistream& _marshal_out(VISistream& s, TestData_Seq& v);
  VISostream& _marshal_in(VISostream& s, const TestData_Seq* v);
  VISistream& _marshal_out(VISistream& s, TestData_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const TestData_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TestData_Seq& v);
  VISostream& _marshal_in(VISostream& s, const TestData_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, TestData_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP& v);
  VISistream& _marshal_out(VISistream& s, T_TIP& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP* v);
  VISistream& _marshal_out(VISistream& s, T_TIP*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TIP& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TIP& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP_var& v);
  VISistream& _marshal_out(VISistream& s, T_TIP_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TIP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TIP_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TIP_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TIP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TIP_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TIP_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP& v);
  VISistream& _marshal_out(VISistream& s, T_TEP& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP* v);
  VISistream& _marshal_out(VISistream& s, T_TEP*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TEP& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TEP& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP_var& v);
  VISistream& _marshal_out(VISistream& s, T_TEP_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TEP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TEP_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TEP_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TEP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TEP_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TEP_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP& v);
  VISistream& _marshal_out(VISistream& s, T_TTP& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP* v);
  VISistream& _marshal_out(VISistream& s, T_TTP*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TTP& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TTP& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP_var& v);
  VISistream& _marshal_out(VISistream& s, T_TTP_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TTP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TTP_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TTP_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TTP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TTP_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TTP_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP& v);
  VISistream& _marshal_out(VISistream& s, T_TSP& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP* v);
  VISistream& _marshal_out(VISistream& s, T_TSP*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TSP& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TSP& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP_var& v);
  VISistream& _marshal_out(VISistream& s, T_TSP_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TSP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TSP_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TSP_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TSP_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TSP_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TSP_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC& v);
  VISistream& _marshal_out(VISistream& s, T_TIC& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC* v);
  VISistream& _marshal_out(VISistream& s, T_TIC*& v);
  void _insert_into_any(::CORBA::Any& a, const T_TIC& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TIC& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC_var& v);
  VISistream& _marshal_out(VISistream& s, T_TIC_var& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC_Seq& v);
  VISistream& _marshal_out(VISistream& s, T_TIC_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC_Seq* v);
  VISistream& _marshal_out(VISistream& s, T_TIC_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const T_TIC_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, T_TIC_Seq& v);
  VISostream& _marshal_in(VISostream& s, const T_TIC_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, T_TIC_Seq_var& v);
  // end of marshal operations decl.
}

inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TSP& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Roadwork& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Roadblock& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChangeSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_EMAS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_VehInfo& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadblock& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadblock* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadblock_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::TestData_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_SlowTraffic& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadwork& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadblock*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_SlowTraffic& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TIC_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Diversion& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Accident& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ANYSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::PMCS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCSSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Misc& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::TestData& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Misc& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Misc*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ANYSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TED_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::EMASLaneTrafficMeasure& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Obstacle& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TTP_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::EMASLaneTrafficMeasureSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_EMAS& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Misc& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Label_Struct_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::TestData_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChangeSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_EMAS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Recipient_Struct_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TED& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasure& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Roadwork& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SCN& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChange_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehicleBreakdown& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TTD& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_CMD& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasure* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TTP_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::EMASTrafficMeasureSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_EMAS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TIC& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TMD_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Diversion& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCSSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Diversion_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Obstacle_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Partner_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Accident_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ANYSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasure& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_SlowTraffic* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_UnattendedVehicle& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Accident& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::PMCS& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::EMASLaneTrafficMeasure& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCS*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TEP& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TIP_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Weather& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadblock_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasureSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Weather_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TID& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Partner& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadwork_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Misc_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SCN_PROG_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Weather* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Diversion*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasure*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasure& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TTP& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_UnattendedVehicle* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SCN_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChangeSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasureSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasureSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Obstacle* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCS& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Recipient_Struct& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::EMASTrafficMeasure& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::PMCSSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChangeSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::EMASTrafficMeasureSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Partner& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SCN_PROG& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_UnattendedVehicle& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TTD_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TIP_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasureSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Accident& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasure*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SCN_PROG_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TIP& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasureSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Diversion& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCSSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehicleBreakdown_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Recipient_Struct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadwork* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Partner_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasureSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TSP& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Diversion& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Diversion* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_EMAS& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SCN_PROG& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Label_Struct_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Misc* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Obstacle*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TTD_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::EMASLaneTrafficMeasureSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_UnattendedVehicle& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Label_Struct& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCSSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_EMAS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_EMAS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChange& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Weather& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehicleBreakdown* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Accident& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehicleBreakdown_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SatusChange& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Roadblock& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_UnattendedVehicle*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChangeSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChange_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TID_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_UnattendedVehicle& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Weather& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_VehicleBreakdown& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TMD_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasureSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCSSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehicleBreakdown*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TMD_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ANYSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TED*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_SlowTraffic_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TED& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_UnattendedVehicle_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_SCN& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_UnattendedVehicle_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TestData& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::EMASTrafficMeasure& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TEP_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIP_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Obstacle_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Accident*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCSSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_EMAS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIP_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TSP_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Recipient_Struct_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Obstacle& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ANYSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TTD& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_CMD& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_VehInfo_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PMCS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasure* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Partner_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TID_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SatusChange& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Accident* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TIC& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Label_Struct& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_VehInfo*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadwork_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_SlowTraffic_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::TestData& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TIC* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TSP_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChange*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasure& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TMD& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_EMAS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::SatusChange& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::SatusChangeSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TEP_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTD_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadwork& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Roadblock& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasureSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TED_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TSP_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASTrafficMeasureSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Weather_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TID& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_CMD_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PMCS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTP_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehicleBreakdown& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_VehInfo_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TEP& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Roadwork*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TTP& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_VehicleBreakdown& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TIC& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_SlowTraffic& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ANYSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_SlowTraffic& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASLaneTrafficMeasureSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_SlowTraffic*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::EMASLaneTrafficMeasureSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_EMAS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_Misc& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TEP_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_CMD_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Misc_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TTD*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TMD& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_CMD_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Partner*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ANYSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::SatusChangeSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ANYSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TSP*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Recipient_Struct_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_ELS_Obstacle& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Weather& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Label_Struct_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_CMD_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_EMAS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_SCN_PROG_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TestData_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChangeSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TID& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TEP& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Label_Struct_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TIC_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_ELS_VehInfo& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_SCN_PROG_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Obstacle& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_VehInfo_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_SCN_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_EMAS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Weather*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::T_TMD& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_TTP& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Recipient_Struct* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TIP& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::PMCSSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::T_ELS_Diversion_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::SatusChange* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::EMASTrafficMeasureSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::T_TED_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_TID_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::T_ELS_Accident_var& v) {
  return itransport::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __oi_emas2_data_idl___client
