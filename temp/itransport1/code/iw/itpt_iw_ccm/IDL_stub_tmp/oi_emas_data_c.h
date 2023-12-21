/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_emas_data_idl___client
#define __oi_emas_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::Tech_Alarm_TTDThreshold
  struct  Tech_Alarm_TTDThreshold {

    ::CORBA::String_var alarm_id;
    ::CORBA::String_var userId;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong detectDate;
    ::CORBA::LongLong ackTime;
    ::CORBA::LongLong clearDate;
    ::CORBA::String_var status;
    ::CORBA::String_var equipmentId;
    ::CORBA::String_var destination;
    ::CORBA::Long travelTime;
    ::CORBA::Long thresholdTime;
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
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_TTDThreshold&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_TTDThreshold&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_TTDThreshold* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_TTDThreshold*& _obj);

  };
  typedef Tech_Alarm_TTDThreshold * Tech_Alarm_TTDThreshold_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_TTDThreshold;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_TTDThreshold_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_TTDThreshold& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_TTDThreshold& _val);

  class  Tech_Alarm_TTDThreshold_out;

  class  Tech_Alarm_TTDThreshold_var {
    friend class Tech_Alarm_TTDThreshold_out;
  private:
    Tech_Alarm_TTDThreshold_ptr _ptr;
  public:
    Tech_Alarm_TTDThreshold_var() : _ptr((Tech_Alarm_TTDThreshold*)NULL) {}
    Tech_Alarm_TTDThreshold_var(Tech_Alarm_TTDThreshold *_p) : _ptr(_p) {}

    Tech_Alarm_TTDThreshold_var(const Tech_Alarm_TTDThreshold_var& _var) {
      _ptr = _var._ptr ? (new Tech_Alarm_TTDThreshold(*_var._ptr)) : (Tech_Alarm_TTDThreshold*)NULL;
    }

    virtual ~Tech_Alarm_TTDThreshold_var() { delete _ptr; }
    Tech_Alarm_TTDThreshold_var& operator=(Tech_Alarm_TTDThreshold* _p);
    Tech_Alarm_TTDThreshold_var& operator=(const Tech_Alarm_TTDThreshold_var& _var);
    operator Tech_Alarm_TTDThreshold*() const { return _ptr; }

    Tech_Alarm_TTDThreshold* operator->() { return _ptr; }
    const Tech_Alarm_TTDThreshold* operator->() const { return _ptr; }

    operator Tech_Alarm_TTDThreshold&() { return *_ptr; }
    operator const Tech_Alarm_TTDThreshold&() const { return *_ptr; }

    const Tech_Alarm_TTDThreshold& in() const { return *_ptr; }
    Tech_Alarm_TTDThreshold& inout() { return *_ptr; }
    Tech_Alarm_TTDThreshold_ptr& out() {
      delete _ptr;
      _ptr = (Tech_Alarm_TTDThreshold_ptr) NULL;
      return _ptr;
    }

    Tech_Alarm_TTDThreshold_ptr _retn() {
      Tech_Alarm_TTDThreshold_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Tech_Alarm_TTDThreshold_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_TTDThreshold_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_TTDThreshold_var&);
  };
  class  Tech_Alarm_TTDThreshold_out {
    private:
      Tech_Alarm_TTDThreshold_ptr& _ptr;
      static Tech_Alarm_TTDThreshold* _nil() { return (Tech_Alarm_TTDThreshold*)NULL; }

      void operator=(const Tech_Alarm_TTDThreshold_out&);
      void operator=(const Tech_Alarm_TTDThreshold_var&);
    public:
      Tech_Alarm_TTDThreshold_out(const Tech_Alarm_TTDThreshold_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_TTDThreshold_out(Tech_Alarm_TTDThreshold_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_TTDThreshold_out(Tech_Alarm_TTDThreshold_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_TTDThreshold_out& operator=(Tech_Alarm_TTDThreshold* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_TTDThreshold_ptr&() { return _ptr; }
      Tech_Alarm_TTDThreshold_ptr& ptr() { return _ptr; }
      Tech_Alarm_TTDThreshold* operator->() { return _ptr; }
  };
  // idl struct: itransport::Reading_Alarm_Fire
  struct  Reading_Alarm_Fire {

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
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_Fire&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_Fire&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm_Fire* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm_Fire*& _obj);

  };
  typedef Reading_Alarm_Fire * Reading_Alarm_Fire_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Fire;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Fire_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm_Fire& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm_Fire& _val);

  class  Reading_Alarm_Fire_out;

  class  Reading_Alarm_Fire_var {
    friend class Reading_Alarm_Fire_out;
  private:
    Reading_Alarm_Fire_ptr _ptr;
  public:
    Reading_Alarm_Fire_var() : _ptr((Reading_Alarm_Fire*)NULL) {}
    Reading_Alarm_Fire_var(Reading_Alarm_Fire *_p) : _ptr(_p) {}

    Reading_Alarm_Fire_var(const Reading_Alarm_Fire_var& _var) {
      _ptr = _var._ptr ? (new Reading_Alarm_Fire(*_var._ptr)) : (Reading_Alarm_Fire*)NULL;
    }

    virtual ~Reading_Alarm_Fire_var() { delete _ptr; }
    Reading_Alarm_Fire_var& operator=(Reading_Alarm_Fire* _p);
    Reading_Alarm_Fire_var& operator=(const Reading_Alarm_Fire_var& _var);
    operator Reading_Alarm_Fire*() const { return _ptr; }

    Reading_Alarm_Fire* operator->() { return _ptr; }
    const Reading_Alarm_Fire* operator->() const { return _ptr; }

    operator Reading_Alarm_Fire&() { return *_ptr; }
    operator const Reading_Alarm_Fire&() const { return *_ptr; }

    const Reading_Alarm_Fire& in() const { return *_ptr; }
    Reading_Alarm_Fire& inout() { return *_ptr; }
    Reading_Alarm_Fire_ptr& out() {
      delete _ptr;
      _ptr = (Reading_Alarm_Fire_ptr) NULL;
      return _ptr;
    }

    Reading_Alarm_Fire_ptr _retn() {
      Reading_Alarm_Fire_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Reading_Alarm_Fire_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_Fire_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_Fire_var&);
  };
  class  Reading_Alarm_Fire_out {
    private:
      Reading_Alarm_Fire_ptr& _ptr;
      static Reading_Alarm_Fire* _nil() { return (Reading_Alarm_Fire*)NULL; }

      void operator=(const Reading_Alarm_Fire_out&);
      void operator=(const Reading_Alarm_Fire_var&);
    public:
      Reading_Alarm_Fire_out(const Reading_Alarm_Fire_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_Fire_out(Reading_Alarm_Fire_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_Fire_out(Reading_Alarm_Fire_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_Fire_out& operator=(Reading_Alarm_Fire* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_Fire_ptr&() { return _ptr; }
      Reading_Alarm_Fire_ptr& ptr() { return _ptr; }
      Reading_Alarm_Fire* operator->() { return _ptr; }
  };
  // idl struct: itransport::Reading_Alarm_PMCS
  struct  Reading_Alarm_PMCS {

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
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_PMCS&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_PMCS&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm_PMCS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm_PMCS*& _obj);

  };
  typedef Reading_Alarm_PMCS * Reading_Alarm_PMCS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_PMCS;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_PMCS_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm_PMCS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm_PMCS& _val);

  class  Reading_Alarm_PMCS_out;

  class  Reading_Alarm_PMCS_var {
    friend class Reading_Alarm_PMCS_out;
  private:
    Reading_Alarm_PMCS_ptr _ptr;
  public:
    Reading_Alarm_PMCS_var() : _ptr((Reading_Alarm_PMCS*)NULL) {}
    Reading_Alarm_PMCS_var(Reading_Alarm_PMCS *_p) : _ptr(_p) {}

    Reading_Alarm_PMCS_var(const Reading_Alarm_PMCS_var& _var) {
      _ptr = _var._ptr ? (new Reading_Alarm_PMCS(*_var._ptr)) : (Reading_Alarm_PMCS*)NULL;
    }

    virtual ~Reading_Alarm_PMCS_var() { delete _ptr; }
    Reading_Alarm_PMCS_var& operator=(Reading_Alarm_PMCS* _p);
    Reading_Alarm_PMCS_var& operator=(const Reading_Alarm_PMCS_var& _var);
    operator Reading_Alarm_PMCS*() const { return _ptr; }

    Reading_Alarm_PMCS* operator->() { return _ptr; }
    const Reading_Alarm_PMCS* operator->() const { return _ptr; }

    operator Reading_Alarm_PMCS&() { return *_ptr; }
    operator const Reading_Alarm_PMCS&() const { return *_ptr; }

    const Reading_Alarm_PMCS& in() const { return *_ptr; }
    Reading_Alarm_PMCS& inout() { return *_ptr; }
    Reading_Alarm_PMCS_ptr& out() {
      delete _ptr;
      _ptr = (Reading_Alarm_PMCS_ptr) NULL;
      return _ptr;
    }

    Reading_Alarm_PMCS_ptr _retn() {
      Reading_Alarm_PMCS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Reading_Alarm_PMCS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_PMCS_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_PMCS_var&);
  };
  class  Reading_Alarm_PMCS_out {
    private:
      Reading_Alarm_PMCS_ptr& _ptr;
      static Reading_Alarm_PMCS* _nil() { return (Reading_Alarm_PMCS*)NULL; }

      void operator=(const Reading_Alarm_PMCS_out&);
      void operator=(const Reading_Alarm_PMCS_var&);
    public:
      Reading_Alarm_PMCS_out(const Reading_Alarm_PMCS_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_PMCS_out(Reading_Alarm_PMCS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_PMCS_out(Reading_Alarm_PMCS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_PMCS_out& operator=(Reading_Alarm_PMCS* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_PMCS_ptr&() { return _ptr; }
      Reading_Alarm_PMCS_ptr& ptr() { return _ptr; }
      Reading_Alarm_PMCS* operator->() { return _ptr; }
  };
  // idl struct: itransport::Reading_Alarm
  struct  Reading_Alarm {

    ::CORBA::Long class_id;
    ::CORBA::Any reading_alarm_value;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm*& _obj);

  };
  typedef Reading_Alarm * Reading_Alarm_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm& _val);

  class  Reading_Alarm_out;

  class  Reading_Alarm_var {
    friend class Reading_Alarm_out;
  private:
    Reading_Alarm_ptr _ptr;
  public:
    Reading_Alarm_var() : _ptr((Reading_Alarm*)NULL) {}
    Reading_Alarm_var(Reading_Alarm *_p) : _ptr(_p) {}

    Reading_Alarm_var(const Reading_Alarm_var& _var) {
      _ptr = _var._ptr ? (new Reading_Alarm(*_var._ptr)) : (Reading_Alarm*)NULL;
    }

    virtual ~Reading_Alarm_var() { delete _ptr; }
    Reading_Alarm_var& operator=(Reading_Alarm* _p);
    Reading_Alarm_var& operator=(const Reading_Alarm_var& _var);
    operator Reading_Alarm*() const { return _ptr; }

    Reading_Alarm* operator->() { return _ptr; }
    const Reading_Alarm* operator->() const { return _ptr; }

    operator Reading_Alarm&() { return *_ptr; }
    operator const Reading_Alarm&() const { return *_ptr; }

    const Reading_Alarm& in() const { return *_ptr; }
    Reading_Alarm& inout() { return *_ptr; }
    Reading_Alarm_ptr& out() {
      delete _ptr;
      _ptr = (Reading_Alarm_ptr) NULL;
      return _ptr;
    }

    Reading_Alarm_ptr _retn() {
      Reading_Alarm_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Reading_Alarm_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_var&);
  };
  class  Reading_Alarm_out {
    private:
      Reading_Alarm_ptr& _ptr;
      static Reading_Alarm* _nil() { return (Reading_Alarm*)NULL; }

      void operator=(const Reading_Alarm_out&);
      void operator=(const Reading_Alarm_var&);
    public:
      Reading_Alarm_out(const Reading_Alarm_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_out(Reading_Alarm_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_out(Reading_Alarm_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_out& operator=(Reading_Alarm* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_ptr&() { return _ptr; }
      Reading_Alarm_ptr& ptr() { return _ptr; }
      Reading_Alarm* operator->() { return _ptr; }
  };
  class  Reading_Alarm_Seq;
  typedef Reading_Alarm_Seq* Reading_Alarm_Seq_ptr;

  class  Reading_Alarm_Seq : private VISResource {
  private:
    Reading_Alarm *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Reading_Alarm *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Reading_Alarm* _data);

    Reading_Alarm_Seq(::CORBA::ULong _max = 0);
    Reading_Alarm_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                      Reading_Alarm *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Reading_Alarm_Seq(const Reading_Alarm_Seq&);
    virtual ~Reading_Alarm_Seq();

    Reading_Alarm_Seq& operator=(const Reading_Alarm_Seq&);
    Reading_Alarm_Seq& operator=(const Reading_Alarm_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Reading_Alarm *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Reading_Alarm *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Reading_Alarm* get_buffer() const;

    Reading_Alarm& operator[](::CORBA::ULong _index);
    const Reading_Alarm& operator[](::CORBA::ULong _index) const;

    static Reading_Alarm_Seq *_duplicate(Reading_Alarm_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Reading_Alarm_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_Seq&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Reading_Alarm_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Reading_Alarm_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Reading_Alarm_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Reading_Alarm_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Reading_Alarm_Seq& _val);
  class  Reading_Alarm_Seq_out;

  class  Reading_Alarm_Seq_var {
    friend class Reading_Alarm_Seq_out;
     private:
    Reading_Alarm_Seq *_ptr;
     public:
    Reading_Alarm_Seq_var() : _ptr((Reading_Alarm_Seq*)NULL) {}
    Reading_Alarm_Seq_var(Reading_Alarm_Seq *_p) : _ptr(_p) {}
    Reading_Alarm_Seq_var(const Reading_Alarm_Seq_var& _var) :_ptr(Reading_Alarm_Seq::_duplicate(_var._ptr)){}
    virtual ~Reading_Alarm_Seq_var() { Reading_Alarm_Seq::_release(_ptr); }
    Reading_Alarm_Seq_var& operator=(Reading_Alarm_Seq* _p) {
      Reading_Alarm_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Reading_Alarm_Seq_var& operator=(const Reading_Alarm_Seq_var& _var) {
      Reading_Alarm_Seq::_release(_ptr);
      _ptr = Reading_Alarm_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Reading_Alarm_Seq*() const { return _ptr; }

    Reading_Alarm_Seq* operator->() { return _ptr; }
    const Reading_Alarm_Seq* operator->() const { return _ptr; }

    operator Reading_Alarm_Seq&() { return *_ptr; }
    operator const Reading_Alarm_Seq&() const { return *_ptr; }

    const Reading_Alarm_Seq& in() const { return *_ptr; }
    Reading_Alarm_Seq& inout() { return *_ptr; }
    Reading_Alarm_Seq_ptr & out() {
      Reading_Alarm_Seq::_release(_ptr);
      _ptr = (Reading_Alarm_Seq *)NULL;
      return _ptr;
    }

    Reading_Alarm_Seq* _retn() {
      Reading_Alarm_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Reading_Alarm_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Reading_Alarm_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Reading_Alarm_Seq_var&);

    Reading_Alarm& operator[](::CORBA::ULong _index);
    const Reading_Alarm& operator[](::CORBA::ULong _index) const;

  };
  class  Reading_Alarm_Seq_out {
    private:
      Reading_Alarm_Seq_ptr& _ptr;
      static Reading_Alarm_Seq* _nil() { return (Reading_Alarm_Seq*)NULL; }

      void operator=(const Reading_Alarm_Seq_out&);
      void operator=(const Reading_Alarm_Seq_var&);
    public:
      Reading_Alarm_Seq_out(const Reading_Alarm_Seq_out& _o) : _ptr(_o._ptr) {}
      Reading_Alarm_Seq_out(Reading_Alarm_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Reading_Alarm_Seq_out(Reading_Alarm_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Reading_Alarm_Seq_out& operator=(Reading_Alarm_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Reading_Alarm_Seq_ptr&() { return _ptr; }
      Reading_Alarm_Seq_ptr& ptr() { return _ptr; }
      Reading_Alarm_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_Partner
  struct  IR_Partner {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong NOTIFY_DATE;
    ::CORBA::LongLong ARRI_DATE;
    ::CORBA::LongLong DEPART_DATE;
    ::CORBA::String_var OFFICER_NAME;
    ::CORBA::String_var VEH_NUM;
    ::CORBA::Octet TYPE;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Partner&);
    friend VISistream& _marshal_out(VISistream&, IR_Partner&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Partner* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Partner*& _obj);

  };
  typedef IR_Partner * IR_Partner_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Partner;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Partner_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Partner& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Partner& _val);

  class  IR_Partner_out;

  class  IR_Partner_var {
    friend class IR_Partner_out;
  private:
    IR_Partner_ptr _ptr;
  public:
    IR_Partner_var() : _ptr((IR_Partner*)NULL) {}
    IR_Partner_var(IR_Partner *_p) : _ptr(_p) {}

    IR_Partner_var(const IR_Partner_var& _var) {
      _ptr = _var._ptr ? (new IR_Partner(*_var._ptr)) : (IR_Partner*)NULL;
    }

    virtual ~IR_Partner_var() { delete _ptr; }
    IR_Partner_var& operator=(IR_Partner* _p);
    IR_Partner_var& operator=(const IR_Partner_var& _var);
    operator IR_Partner*() const { return _ptr; }

    IR_Partner* operator->() { return _ptr; }
    const IR_Partner* operator->() const { return _ptr; }

    operator IR_Partner&() { return *_ptr; }
    operator const IR_Partner&() const { return *_ptr; }

    const IR_Partner& in() const { return *_ptr; }
    IR_Partner& inout() { return *_ptr; }
    IR_Partner_ptr& out() {
      delete _ptr;
      _ptr = (IR_Partner_ptr) NULL;
      return _ptr;
    }

    IR_Partner_ptr _retn() {
      IR_Partner_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Partner_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Partner_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Partner_var&);
  };
  class  IR_Partner_out {
    private:
      IR_Partner_ptr& _ptr;
      static IR_Partner* _nil() { return (IR_Partner*)NULL; }

      void operator=(const IR_Partner_out&);
      void operator=(const IR_Partner_var&);
    public:
      IR_Partner_out(const IR_Partner_out& _o) : _ptr(_o._ptr) {}
      IR_Partner_out(IR_Partner_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Partner_out(IR_Partner_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Partner_out& operator=(IR_Partner* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Partner_ptr&() { return _ptr; }
      IR_Partner_ptr& ptr() { return _ptr; }
      IR_Partner* operator->() { return _ptr; }
  };
  class  IR_Partner_Seq;
  typedef IR_Partner_Seq* IR_Partner_Seq_ptr;

  class  IR_Partner_Seq : private VISResource {
  private:
    IR_Partner *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static IR_Partner *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(IR_Partner* _data);

    IR_Partner_Seq(::CORBA::ULong _max = 0);
    IR_Partner_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                   IR_Partner *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IR_Partner_Seq(const IR_Partner_Seq&);
    virtual ~IR_Partner_Seq();

    IR_Partner_Seq& operator=(const IR_Partner_Seq&);
    IR_Partner_Seq& operator=(const IR_Partner_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, IR_Partner *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    IR_Partner *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const IR_Partner* get_buffer() const;

    IR_Partner& operator[](::CORBA::ULong _index);
    const IR_Partner& operator[](::CORBA::ULong _index) const;

    static IR_Partner_Seq *_duplicate(IR_Partner_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IR_Partner_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IR_Partner_Seq&);
    friend VISistream& _marshal_out(VISistream&, IR_Partner_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Partner_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Partner_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IR_Partner_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Partner_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Partner_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Partner_Seq& _val);
  class  IR_Partner_Seq_out;

  class  IR_Partner_Seq_var {
    friend class IR_Partner_Seq_out;
     private:
    IR_Partner_Seq *_ptr;
     public:
    IR_Partner_Seq_var() : _ptr((IR_Partner_Seq*)NULL) {}
    IR_Partner_Seq_var(IR_Partner_Seq *_p) : _ptr(_p) {}
    IR_Partner_Seq_var(const IR_Partner_Seq_var& _var) :_ptr(IR_Partner_Seq::_duplicate(_var._ptr)){}
    virtual ~IR_Partner_Seq_var() { IR_Partner_Seq::_release(_ptr); }
    IR_Partner_Seq_var& operator=(IR_Partner_Seq* _p) {
      IR_Partner_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IR_Partner_Seq_var& operator=(const IR_Partner_Seq_var& _var) {
      IR_Partner_Seq::_release(_ptr);
      _ptr = IR_Partner_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator IR_Partner_Seq*() const { return _ptr; }

    IR_Partner_Seq* operator->() { return _ptr; }
    const IR_Partner_Seq* operator->() const { return _ptr; }

    operator IR_Partner_Seq&() { return *_ptr; }
    operator const IR_Partner_Seq&() const { return *_ptr; }

    const IR_Partner_Seq& in() const { return *_ptr; }
    IR_Partner_Seq& inout() { return *_ptr; }
    IR_Partner_Seq_ptr & out() {
      IR_Partner_Seq::_release(_ptr);
      _ptr = (IR_Partner_Seq *)NULL;
      return _ptr;
    }

    IR_Partner_Seq* _retn() {
      IR_Partner_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IR_Partner_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Partner_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Partner_Seq_var&);

    IR_Partner& operator[](::CORBA::ULong _index);
    const IR_Partner& operator[](::CORBA::ULong _index) const;

  };
  class  IR_Partner_Seq_out {
    private:
      IR_Partner_Seq_ptr& _ptr;
      static IR_Partner_Seq* _nil() { return (IR_Partner_Seq*)NULL; }

      void operator=(const IR_Partner_Seq_out&);
      void operator=(const IR_Partner_Seq_var&);
    public:
      IR_Partner_Seq_out(const IR_Partner_Seq_out& _o) : _ptr(_o._ptr) {}
      IR_Partner_Seq_out(IR_Partner_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Partner_Seq_out(IR_Partner_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Partner_Seq_out& operator=(IR_Partner_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Partner_Seq_ptr&() { return _ptr; }
      IR_Partner_Seq_ptr& ptr() { return _ptr; }
      IR_Partner_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_Tow
  struct  IR_Tow {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong NOTIFY_DATE;
    ::CORBA::LongLong ARRI_DATE;
    ::CORBA::LongLong DEPART_DATE;
    ::CORBA::String_var OFFICER_NAME;
    ::CORBA::String_var TOWED_VEH_NO;
    ::CORBA::String_var TOWING_VEH_NO;
    ::CORBA::Octet TOWED_VEH_CAT;
    ::CORBA::Octet TOWING_VEH_CAT;
    ::CORBA::String_var TOWING_COMPANY;
    ::CORBA::String_var TC_REPORT_NO;
    ::CORBA::String_var CAR_PARK_NO;
    ::CORBA::Octet TOWING_TYPE;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Tow&);
    friend VISistream& _marshal_out(VISistream&, IR_Tow&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Tow* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Tow*& _obj);

  };
  typedef IR_Tow * IR_Tow_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Tow;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Tow_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Tow& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Tow& _val);

  class  IR_Tow_out;

  class  IR_Tow_var {
    friend class IR_Tow_out;
  private:
    IR_Tow_ptr _ptr;
  public:
    IR_Tow_var() : _ptr((IR_Tow*)NULL) {}
    IR_Tow_var(IR_Tow *_p) : _ptr(_p) {}

    IR_Tow_var(const IR_Tow_var& _var) {
      _ptr = _var._ptr ? (new IR_Tow(*_var._ptr)) : (IR_Tow*)NULL;
    }

    virtual ~IR_Tow_var() { delete _ptr; }
    IR_Tow_var& operator=(IR_Tow* _p);
    IR_Tow_var& operator=(const IR_Tow_var& _var);
    operator IR_Tow*() const { return _ptr; }

    IR_Tow* operator->() { return _ptr; }
    const IR_Tow* operator->() const { return _ptr; }

    operator IR_Tow&() { return *_ptr; }
    operator const IR_Tow&() const { return *_ptr; }

    const IR_Tow& in() const { return *_ptr; }
    IR_Tow& inout() { return *_ptr; }
    IR_Tow_ptr& out() {
      delete _ptr;
      _ptr = (IR_Tow_ptr) NULL;
      return _ptr;
    }

    IR_Tow_ptr _retn() {
      IR_Tow_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Tow_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Tow_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Tow_var&);
  };
  class  IR_Tow_out {
    private:
      IR_Tow_ptr& _ptr;
      static IR_Tow* _nil() { return (IR_Tow*)NULL; }

      void operator=(const IR_Tow_out&);
      void operator=(const IR_Tow_var&);
    public:
      IR_Tow_out(const IR_Tow_out& _o) : _ptr(_o._ptr) {}
      IR_Tow_out(IR_Tow_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Tow_out(IR_Tow_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Tow_out& operator=(IR_Tow* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Tow_ptr&() { return _ptr; }
      IR_Tow_ptr& ptr() { return _ptr; }
      IR_Tow* operator->() { return _ptr; }
  };
  class  IR_Tow_Seq;
  typedef IR_Tow_Seq* IR_Tow_Seq_ptr;

  class  IR_Tow_Seq : private VISResource {
  private:
    IR_Tow *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static IR_Tow *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(IR_Tow* _data);

    IR_Tow_Seq(::CORBA::ULong _max = 0);
    IR_Tow_Seq(::CORBA::ULong max, ::CORBA::ULong length, IR_Tow *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IR_Tow_Seq(const IR_Tow_Seq&);
    virtual ~IR_Tow_Seq();

    IR_Tow_Seq& operator=(const IR_Tow_Seq&);
    IR_Tow_Seq& operator=(const IR_Tow_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, IR_Tow *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    IR_Tow *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const IR_Tow* get_buffer() const;

    IR_Tow& operator[](::CORBA::ULong _index);
    const IR_Tow& operator[](::CORBA::ULong _index) const;

    static IR_Tow_Seq *_duplicate(IR_Tow_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IR_Tow_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IR_Tow_Seq&);
    friend VISistream& _marshal_out(VISistream&, IR_Tow_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Tow_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Tow_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IR_Tow_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Tow_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Tow_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Tow_Seq& _val);
  class  IR_Tow_Seq_out;

  class  IR_Tow_Seq_var {
    friend class IR_Tow_Seq_out;
     private:
    IR_Tow_Seq *_ptr;
     public:
    IR_Tow_Seq_var() : _ptr((IR_Tow_Seq*)NULL) {}
    IR_Tow_Seq_var(IR_Tow_Seq *_p) : _ptr(_p) {}
    IR_Tow_Seq_var(const IR_Tow_Seq_var& _var) :_ptr(IR_Tow_Seq::_duplicate(_var._ptr)){}
    virtual ~IR_Tow_Seq_var() { IR_Tow_Seq::_release(_ptr); }
    IR_Tow_Seq_var& operator=(IR_Tow_Seq* _p) {
      IR_Tow_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IR_Tow_Seq_var& operator=(const IR_Tow_Seq_var& _var) {
      IR_Tow_Seq::_release(_ptr);
      _ptr = IR_Tow_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator IR_Tow_Seq*() const { return _ptr; }

    IR_Tow_Seq* operator->() { return _ptr; }
    const IR_Tow_Seq* operator->() const { return _ptr; }

    operator IR_Tow_Seq&() { return *_ptr; }
    operator const IR_Tow_Seq&() const { return *_ptr; }

    const IR_Tow_Seq& in() const { return *_ptr; }
    IR_Tow_Seq& inout() { return *_ptr; }
    IR_Tow_Seq_ptr & out() {
      IR_Tow_Seq::_release(_ptr);
      _ptr = (IR_Tow_Seq *)NULL;
      return _ptr;
    }

    IR_Tow_Seq* _retn() {
      IR_Tow_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IR_Tow_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Tow_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Tow_Seq_var&);

    IR_Tow& operator[](::CORBA::ULong _index);
    const IR_Tow& operator[](::CORBA::ULong _index) const;

  };
  class  IR_Tow_Seq_out {
    private:
      IR_Tow_Seq_ptr& _ptr;
      static IR_Tow_Seq* _nil() { return (IR_Tow_Seq*)NULL; }

      void operator=(const IR_Tow_Seq_out&);
      void operator=(const IR_Tow_Seq_var&);
    public:
      IR_Tow_Seq_out(const IR_Tow_Seq_out& _o) : _ptr(_o._ptr) {}
      IR_Tow_Seq_out(IR_Tow_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Tow_Seq_out(IR_Tow_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Tow_Seq_out& operator=(IR_Tow_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Tow_Seq_ptr&() { return _ptr; }
      IR_Tow_Seq_ptr& ptr() { return _ptr; }
      IR_Tow_Seq* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_Accident
  struct  IR_Accident {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::LongLong TIME_OF_REMOVAL;
    ::CORBA::Octet ACC_TYPE;
    ::CORBA::String_var ACC_TYPE_OTH;
    ::CORBA::Octet ROAD_STATE;
    ::CORBA::Short FATAL_NO;
    ::CORBA::Short SERIOUS_NO;
    ::CORBA::Short SLIGHT_NO;
    ::CORBA::String_var DAMAGE;
    ::CORBA::Octet DANGER_TYPE;
    ::CORBA::String_var DANGER_TYPE_OTH;
    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Accident&);
    friend VISistream& _marshal_out(VISistream&, IR_Accident&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Accident* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Accident*& _obj);

  };
  typedef IR_Accident * IR_Accident_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Accident;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Accident_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Accident& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Accident& _val);

  class  IR_Accident_out;

  class  IR_Accident_var {
    friend class IR_Accident_out;
  private:
    IR_Accident_ptr _ptr;
  public:
    IR_Accident_var() : _ptr((IR_Accident*)NULL) {}
    IR_Accident_var(IR_Accident *_p) : _ptr(_p) {}

    IR_Accident_var(const IR_Accident_var& _var) {
      _ptr = _var._ptr ? (new IR_Accident(*_var._ptr)) : (IR_Accident*)NULL;
    }

    virtual ~IR_Accident_var() { delete _ptr; }
    IR_Accident_var& operator=(IR_Accident* _p);
    IR_Accident_var& operator=(const IR_Accident_var& _var);
    operator IR_Accident*() const { return _ptr; }

    IR_Accident* operator->() { return _ptr; }
    const IR_Accident* operator->() const { return _ptr; }

    operator IR_Accident&() { return *_ptr; }
    operator const IR_Accident&() const { return *_ptr; }

    const IR_Accident& in() const { return *_ptr; }
    IR_Accident& inout() { return *_ptr; }
    IR_Accident_ptr& out() {
      delete _ptr;
      _ptr = (IR_Accident_ptr) NULL;
      return _ptr;
    }

    IR_Accident_ptr _retn() {
      IR_Accident_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Accident_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Accident_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Accident_var&);
  };
  class  IR_Accident_out {
    private:
      IR_Accident_ptr& _ptr;
      static IR_Accident* _nil() { return (IR_Accident*)NULL; }

      void operator=(const IR_Accident_out&);
      void operator=(const IR_Accident_var&);
    public:
      IR_Accident_out(const IR_Accident_out& _o) : _ptr(_o._ptr) {}
      IR_Accident_out(IR_Accident_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Accident_out(IR_Accident_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Accident_out& operator=(IR_Accident* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Accident_ptr&() { return _ptr; }
      IR_Accident_ptr& ptr() { return _ptr; }
      IR_Accident* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_RoadWork
  struct  IR_RoadWork {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::String_var WK_PERMIT_NO;
    ::CORBA::String_var CONTRACT_COMPANY;
    ::CORBA::String_var SITE_SUPER_NAME;
    ::CORBA::String_var SITE_SUPER_NO;
    ::CORBA::Octet RD_WK_TYPE;
    ::CORBA::String_var RD_WK_TYPE_DESC;
    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_RoadWork&);
    friend VISistream& _marshal_out(VISistream&, IR_RoadWork&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_RoadWork* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_RoadWork*& _obj);

  };
  typedef IR_RoadWork * IR_RoadWork_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_RoadWork;
  extern  ::CORBA::TypeCode_ptr _tc_IR_RoadWork_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_RoadWork& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_RoadWork& _val);

  class  IR_RoadWork_out;

  class  IR_RoadWork_var {
    friend class IR_RoadWork_out;
  private:
    IR_RoadWork_ptr _ptr;
  public:
    IR_RoadWork_var() : _ptr((IR_RoadWork*)NULL) {}
    IR_RoadWork_var(IR_RoadWork *_p) : _ptr(_p) {}

    IR_RoadWork_var(const IR_RoadWork_var& _var) {
      _ptr = _var._ptr ? (new IR_RoadWork(*_var._ptr)) : (IR_RoadWork*)NULL;
    }

    virtual ~IR_RoadWork_var() { delete _ptr; }
    IR_RoadWork_var& operator=(IR_RoadWork* _p);
    IR_RoadWork_var& operator=(const IR_RoadWork_var& _var);
    operator IR_RoadWork*() const { return _ptr; }

    IR_RoadWork* operator->() { return _ptr; }
    const IR_RoadWork* operator->() const { return _ptr; }

    operator IR_RoadWork&() { return *_ptr; }
    operator const IR_RoadWork&() const { return *_ptr; }

    const IR_RoadWork& in() const { return *_ptr; }
    IR_RoadWork& inout() { return *_ptr; }
    IR_RoadWork_ptr& out() {
      delete _ptr;
      _ptr = (IR_RoadWork_ptr) NULL;
      return _ptr;
    }

    IR_RoadWork_ptr _retn() {
      IR_RoadWork_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_RoadWork_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_RoadWork_var&);
    friend VISistream& _marshal_out(VISistream&, IR_RoadWork_var&);
  };
  class  IR_RoadWork_out {
    private:
      IR_RoadWork_ptr& _ptr;
      static IR_RoadWork* _nil() { return (IR_RoadWork*)NULL; }

      void operator=(const IR_RoadWork_out&);
      void operator=(const IR_RoadWork_var&);
    public:
      IR_RoadWork_out(const IR_RoadWork_out& _o) : _ptr(_o._ptr) {}
      IR_RoadWork_out(IR_RoadWork_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_RoadWork_out(IR_RoadWork_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_RoadWork_out& operator=(IR_RoadWork* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_RoadWork_ptr&() { return _ptr; }
      IR_RoadWork_ptr& ptr() { return _ptr; }
      IR_RoadWork* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_UnattendedVehicle
  struct  IR_UnattendedVehicle {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::LongLong TIME_OF_REMOVAL;
    ::CORBA::String_var DAMAGE;
    ::CORBA::Octet DANGER_TYPE;
    ::CORBA::String_var DANGER_TYPE_OTH;
    ::CORBA::String_var VALUABLE;
    ::CORBA::Octet CL_BY_TP;
    ::CORBA::String_var CL_TP_OFFICER;
    ::CORBA::String_var OTH;
    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_UnattendedVehicle&);
    friend VISistream& _marshal_out(VISistream&, IR_UnattendedVehicle&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_UnattendedVehicle* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_UnattendedVehicle*& _obj);

  };
  typedef IR_UnattendedVehicle * IR_UnattendedVehicle_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_UnattendedVehicle;
  extern  ::CORBA::TypeCode_ptr _tc_IR_UnattendedVehicle_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_UnattendedVehicle& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_UnattendedVehicle& _val);

  class  IR_UnattendedVehicle_out;

  class  IR_UnattendedVehicle_var {
    friend class IR_UnattendedVehicle_out;
  private:
    IR_UnattendedVehicle_ptr _ptr;
  public:
    IR_UnattendedVehicle_var() : _ptr((IR_UnattendedVehicle*)NULL) {}
    IR_UnattendedVehicle_var(IR_UnattendedVehicle *_p) : _ptr(_p) {}

    IR_UnattendedVehicle_var(const IR_UnattendedVehicle_var& _var) {
      _ptr = _var._ptr ? (new IR_UnattendedVehicle(*_var._ptr)) : (IR_UnattendedVehicle*)NULL;
    }

    virtual ~IR_UnattendedVehicle_var() { delete _ptr; }
    IR_UnattendedVehicle_var& operator=(IR_UnattendedVehicle* _p);
    IR_UnattendedVehicle_var& operator=(const IR_UnattendedVehicle_var& _var);
    operator IR_UnattendedVehicle*() const { return _ptr; }

    IR_UnattendedVehicle* operator->() { return _ptr; }
    const IR_UnattendedVehicle* operator->() const { return _ptr; }

    operator IR_UnattendedVehicle&() { return *_ptr; }
    operator const IR_UnattendedVehicle&() const { return *_ptr; }

    const IR_UnattendedVehicle& in() const { return *_ptr; }
    IR_UnattendedVehicle& inout() { return *_ptr; }
    IR_UnattendedVehicle_ptr& out() {
      delete _ptr;
      _ptr = (IR_UnattendedVehicle_ptr) NULL;
      return _ptr;
    }

    IR_UnattendedVehicle_ptr _retn() {
      IR_UnattendedVehicle_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_UnattendedVehicle_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_UnattendedVehicle_var&);
    friend VISistream& _marshal_out(VISistream&, IR_UnattendedVehicle_var&);
  };
  class  IR_UnattendedVehicle_out {
    private:
      IR_UnattendedVehicle_ptr& _ptr;
      static IR_UnattendedVehicle* _nil() { return (IR_UnattendedVehicle*)NULL; }

      void operator=(const IR_UnattendedVehicle_out&);
      void operator=(const IR_UnattendedVehicle_var&);
    public:
      IR_UnattendedVehicle_out(const IR_UnattendedVehicle_out& _o) : _ptr(_o._ptr) {}
      IR_UnattendedVehicle_out(IR_UnattendedVehicle_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_UnattendedVehicle_out(IR_UnattendedVehicle_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_UnattendedVehicle_out& operator=(IR_UnattendedVehicle* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_UnattendedVehicle_ptr&() { return _ptr; }
      IR_UnattendedVehicle_ptr& ptr() { return _ptr; }
      IR_UnattendedVehicle* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_VehicleBreakdown
  struct  IR_VehicleBreakdown {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::LongLong TIME_OF_REMOVAL;
    ::CORBA::String_var DAMAGE;
    ::CORBA::Octet DANGER_TYPE;
    ::CORBA::String_var DANGER_TYPE_OTH;
    ::CORBA::Octet BREAKDOWN_TYPE;
    ::CORBA::String_var BREAKDOWN_TYPE_OTH;
    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_VehicleBreakdown&);
    friend VISistream& _marshal_out(VISistream&, IR_VehicleBreakdown&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_VehicleBreakdown* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_VehicleBreakdown*& _obj);

  };
  typedef IR_VehicleBreakdown * IR_VehicleBreakdown_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_VehicleBreakdown;
  extern  ::CORBA::TypeCode_ptr _tc_IR_VehicleBreakdown_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_VehicleBreakdown& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_VehicleBreakdown& _val);

  class  IR_VehicleBreakdown_out;

  class  IR_VehicleBreakdown_var {
    friend class IR_VehicleBreakdown_out;
  private:
    IR_VehicleBreakdown_ptr _ptr;
  public:
    IR_VehicleBreakdown_var() : _ptr((IR_VehicleBreakdown*)NULL) {}
    IR_VehicleBreakdown_var(IR_VehicleBreakdown *_p) : _ptr(_p) {}

    IR_VehicleBreakdown_var(const IR_VehicleBreakdown_var& _var) {
      _ptr = _var._ptr ? (new IR_VehicleBreakdown(*_var._ptr)) : (IR_VehicleBreakdown*)NULL;
    }

    virtual ~IR_VehicleBreakdown_var() { delete _ptr; }
    IR_VehicleBreakdown_var& operator=(IR_VehicleBreakdown* _p);
    IR_VehicleBreakdown_var& operator=(const IR_VehicleBreakdown_var& _var);
    operator IR_VehicleBreakdown*() const { return _ptr; }

    IR_VehicleBreakdown* operator->() { return _ptr; }
    const IR_VehicleBreakdown* operator->() const { return _ptr; }

    operator IR_VehicleBreakdown&() { return *_ptr; }
    operator const IR_VehicleBreakdown&() const { return *_ptr; }

    const IR_VehicleBreakdown& in() const { return *_ptr; }
    IR_VehicleBreakdown& inout() { return *_ptr; }
    IR_VehicleBreakdown_ptr& out() {
      delete _ptr;
      _ptr = (IR_VehicleBreakdown_ptr) NULL;
      return _ptr;
    }

    IR_VehicleBreakdown_ptr _retn() {
      IR_VehicleBreakdown_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_VehicleBreakdown_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_VehicleBreakdown_var&);
    friend VISistream& _marshal_out(VISistream&, IR_VehicleBreakdown_var&);
  };
  class  IR_VehicleBreakdown_out {
    private:
      IR_VehicleBreakdown_ptr& _ptr;
      static IR_VehicleBreakdown* _nil() { return (IR_VehicleBreakdown*)NULL; }

      void operator=(const IR_VehicleBreakdown_out&);
      void operator=(const IR_VehicleBreakdown_var&);
    public:
      IR_VehicleBreakdown_out(const IR_VehicleBreakdown_out& _o) : _ptr(_o._ptr) {}
      IR_VehicleBreakdown_out(IR_VehicleBreakdown_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_VehicleBreakdown_out(IR_VehicleBreakdown_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_VehicleBreakdown_out& operator=(IR_VehicleBreakdown* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_VehicleBreakdown_ptr&() { return _ptr; }
      IR_VehicleBreakdown_ptr& ptr() { return _ptr; }
      IR_VehicleBreakdown* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_Obstacle
  struct  IR_Obstacle {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::LongLong TIME_OF_REMOVAL;
    ::CORBA::Short OBSTACLE_TYPE;
    ::CORBA::String_var OBSTACLE_TYPE_OTH;
    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Obstacle&);
    friend VISistream& _marshal_out(VISistream&, IR_Obstacle&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Obstacle* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Obstacle*& _obj);

  };
  typedef IR_Obstacle * IR_Obstacle_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Obstacle;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Obstacle_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Obstacle& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Obstacle& _val);

  class  IR_Obstacle_out;

  class  IR_Obstacle_var {
    friend class IR_Obstacle_out;
  private:
    IR_Obstacle_ptr _ptr;
  public:
    IR_Obstacle_var() : _ptr((IR_Obstacle*)NULL) {}
    IR_Obstacle_var(IR_Obstacle *_p) : _ptr(_p) {}

    IR_Obstacle_var(const IR_Obstacle_var& _var) {
      _ptr = _var._ptr ? (new IR_Obstacle(*_var._ptr)) : (IR_Obstacle*)NULL;
    }

    virtual ~IR_Obstacle_var() { delete _ptr; }
    IR_Obstacle_var& operator=(IR_Obstacle* _p);
    IR_Obstacle_var& operator=(const IR_Obstacle_var& _var);
    operator IR_Obstacle*() const { return _ptr; }

    IR_Obstacle* operator->() { return _ptr; }
    const IR_Obstacle* operator->() const { return _ptr; }

    operator IR_Obstacle&() { return *_ptr; }
    operator const IR_Obstacle&() const { return *_ptr; }

    const IR_Obstacle& in() const { return *_ptr; }
    IR_Obstacle& inout() { return *_ptr; }
    IR_Obstacle_ptr& out() {
      delete _ptr;
      _ptr = (IR_Obstacle_ptr) NULL;
      return _ptr;
    }

    IR_Obstacle_ptr _retn() {
      IR_Obstacle_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Obstacle_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Obstacle_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Obstacle_var&);
  };
  class  IR_Obstacle_out {
    private:
      IR_Obstacle_ptr& _ptr;
      static IR_Obstacle* _nil() { return (IR_Obstacle*)NULL; }

      void operator=(const IR_Obstacle_out&);
      void operator=(const IR_Obstacle_var&);
    public:
      IR_Obstacle_out(const IR_Obstacle_out& _o) : _ptr(_o._ptr) {}
      IR_Obstacle_out(IR_Obstacle_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Obstacle_out(IR_Obstacle_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Obstacle_out& operator=(IR_Obstacle* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Obstacle_ptr&() { return _ptr; }
      IR_Obstacle_ptr& ptr() { return _ptr; }
      IR_Obstacle* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_SlowTraffic
  struct  IR_SlowTraffic {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::Octet TRAFFIC_STATE;
    ::CORBA::Long CUMU_CONGT;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_SlowTraffic&);
    friend VISistream& _marshal_out(VISistream&, IR_SlowTraffic&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_SlowTraffic* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_SlowTraffic*& _obj);

  };
  typedef IR_SlowTraffic * IR_SlowTraffic_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_SlowTraffic;
  extern  ::CORBA::TypeCode_ptr _tc_IR_SlowTraffic_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_SlowTraffic& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_SlowTraffic& _val);

  class  IR_SlowTraffic_var {
  private:
    IR_SlowTraffic_ptr _ptr;
  public:
    IR_SlowTraffic_var() : _ptr((IR_SlowTraffic*)NULL) {}
    IR_SlowTraffic_var(IR_SlowTraffic *_p) : _ptr(_p) {}

    IR_SlowTraffic_var(const IR_SlowTraffic_var& _var) {
      _ptr = _var._ptr ? (new IR_SlowTraffic(*_var._ptr)) : (IR_SlowTraffic*)NULL;
    }

    virtual ~IR_SlowTraffic_var() { delete _ptr; }
    IR_SlowTraffic_var& operator=(IR_SlowTraffic* _p);
    IR_SlowTraffic_var& operator=(const IR_SlowTraffic_var& _var);
    operator IR_SlowTraffic*() const { return _ptr; }

    IR_SlowTraffic* operator->() { return _ptr; }
    const IR_SlowTraffic* operator->() const { return _ptr; }

    operator IR_SlowTraffic&() { return *_ptr; }
    operator const IR_SlowTraffic&() const { return *_ptr; }

    const IR_SlowTraffic& in() const { return *_ptr; }
    IR_SlowTraffic& inout() { return *_ptr; }
    IR_SlowTraffic& out() { return *_ptr; }
    IR_SlowTraffic _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_SlowTraffic_var&);
    friend VISistream& _marshal_out(VISistream&, IR_SlowTraffic_var&);
  };
  typedef IR_SlowTraffic& IR_SlowTraffic_out;
  // idl struct: itransport::IR_Weather
  struct  IR_Weather {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::Octet WEATHER_EVENT;
    ::CORBA::Octet WEATHER_DETAIL;
    ::CORBA::Octet OPINION;
    ::CORBA::Octet VISIBILITY;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Weather&);
    friend VISistream& _marshal_out(VISistream&, IR_Weather&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Weather* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Weather*& _obj);

  };
  typedef IR_Weather * IR_Weather_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Weather;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Weather_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Weather& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Weather& _val);

  class  IR_Weather_var {
  private:
    IR_Weather_ptr _ptr;
  public:
    IR_Weather_var() : _ptr((IR_Weather*)NULL) {}
    IR_Weather_var(IR_Weather *_p) : _ptr(_p) {}

    IR_Weather_var(const IR_Weather_var& _var) {
      _ptr = _var._ptr ? (new IR_Weather(*_var._ptr)) : (IR_Weather*)NULL;
    }

    virtual ~IR_Weather_var() { delete _ptr; }
    IR_Weather_var& operator=(IR_Weather* _p);
    IR_Weather_var& operator=(const IR_Weather_var& _var);
    operator IR_Weather*() const { return _ptr; }

    IR_Weather* operator->() { return _ptr; }
    const IR_Weather* operator->() const { return _ptr; }

    operator IR_Weather&() { return *_ptr; }
    operator const IR_Weather&() const { return *_ptr; }

    const IR_Weather& in() const { return *_ptr; }
    IR_Weather& inout() { return *_ptr; }
    IR_Weather& out() { return *_ptr; }
    IR_Weather _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_Weather_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Weather_var&);
  };
  typedef IR_Weather& IR_Weather_out;
  // idl struct: itransport::IR_Diversion
  struct  IR_Diversion {

    ::CORBA::Octet nouse;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Diversion&);
    friend VISistream& _marshal_out(VISistream&, IR_Diversion&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Diversion* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Diversion*& _obj);

  };
  typedef IR_Diversion * IR_Diversion_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Diversion;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Diversion_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Diversion& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Diversion& _val);

  class  IR_Diversion_var {
  private:
    IR_Diversion_ptr _ptr;
  public:
    IR_Diversion_var() : _ptr((IR_Diversion*)NULL) {}
    IR_Diversion_var(IR_Diversion *_p) : _ptr(_p) {}

    IR_Diversion_var(const IR_Diversion_var& _var) {
      _ptr = _var._ptr ? (new IR_Diversion(*_var._ptr)) : (IR_Diversion*)NULL;
    }

    virtual ~IR_Diversion_var() { delete _ptr; }
    IR_Diversion_var& operator=(IR_Diversion* _p);
    IR_Diversion_var& operator=(const IR_Diversion_var& _var);
    operator IR_Diversion*() const { return _ptr; }

    IR_Diversion* operator->() { return _ptr; }
    const IR_Diversion* operator->() const { return _ptr; }

    operator IR_Diversion&() { return *_ptr; }
    operator const IR_Diversion&() const { return *_ptr; }

    const IR_Diversion& in() const { return *_ptr; }
    IR_Diversion& inout() { return *_ptr; }
    IR_Diversion& out() { return *_ptr; }
    IR_Diversion _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_Diversion_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Diversion_var&);
  };
  typedef IR_Diversion& IR_Diversion_out;
  // idl struct: itransport::IR_Miscellaneous
  struct  IR_Miscellaneous {

    IR_Tow_Seq irtow;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Miscellaneous&);
    friend VISistream& _marshal_out(VISistream&, IR_Miscellaneous&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Miscellaneous* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Miscellaneous*& _obj);

  };
  typedef IR_Miscellaneous * IR_Miscellaneous_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Miscellaneous;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Miscellaneous_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Miscellaneous& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Miscellaneous& _val);

  class  IR_Miscellaneous_out;

  class  IR_Miscellaneous_var {
    friend class IR_Miscellaneous_out;
  private:
    IR_Miscellaneous_ptr _ptr;
  public:
    IR_Miscellaneous_var() : _ptr((IR_Miscellaneous*)NULL) {}
    IR_Miscellaneous_var(IR_Miscellaneous *_p) : _ptr(_p) {}

    IR_Miscellaneous_var(const IR_Miscellaneous_var& _var) {
      _ptr = _var._ptr ? (new IR_Miscellaneous(*_var._ptr)) : (IR_Miscellaneous*)NULL;
    }

    virtual ~IR_Miscellaneous_var() { delete _ptr; }
    IR_Miscellaneous_var& operator=(IR_Miscellaneous* _p);
    IR_Miscellaneous_var& operator=(const IR_Miscellaneous_var& _var);
    operator IR_Miscellaneous*() const { return _ptr; }

    IR_Miscellaneous* operator->() { return _ptr; }
    const IR_Miscellaneous* operator->() const { return _ptr; }

    operator IR_Miscellaneous&() { return *_ptr; }
    operator const IR_Miscellaneous&() const { return *_ptr; }

    const IR_Miscellaneous& in() const { return *_ptr; }
    IR_Miscellaneous& inout() { return *_ptr; }
    IR_Miscellaneous_ptr& out() {
      delete _ptr;
      _ptr = (IR_Miscellaneous_ptr) NULL;
      return _ptr;
    }

    IR_Miscellaneous_ptr _retn() {
      IR_Miscellaneous_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Miscellaneous_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Miscellaneous_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Miscellaneous_var&);
  };
  class  IR_Miscellaneous_out {
    private:
      IR_Miscellaneous_ptr& _ptr;
      static IR_Miscellaneous* _nil() { return (IR_Miscellaneous*)NULL; }

      void operator=(const IR_Miscellaneous_out&);
      void operator=(const IR_Miscellaneous_var&);
    public:
      IR_Miscellaneous_out(const IR_Miscellaneous_out& _o) : _ptr(_o._ptr) {}
      IR_Miscellaneous_out(IR_Miscellaneous_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Miscellaneous_out(IR_Miscellaneous_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Miscellaneous_out& operator=(IR_Miscellaneous* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Miscellaneous_ptr&() { return _ptr; }
      IR_Miscellaneous_ptr& ptr() { return _ptr; }
      IR_Miscellaneous* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR_RoadBlock
  struct  IR_RoadBlock {

    ::CORBA::Octet nouse;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_RoadBlock&);
    friend VISistream& _marshal_out(VISistream&, IR_RoadBlock&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_RoadBlock* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_RoadBlock*& _obj);

  };
  typedef IR_RoadBlock * IR_RoadBlock_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_RoadBlock;
  extern  ::CORBA::TypeCode_ptr _tc_IR_RoadBlock_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_RoadBlock& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_RoadBlock& _val);

  class  IR_RoadBlock_var {
  private:
    IR_RoadBlock_ptr _ptr;
  public:
    IR_RoadBlock_var() : _ptr((IR_RoadBlock*)NULL) {}
    IR_RoadBlock_var(IR_RoadBlock *_p) : _ptr(_p) {}

    IR_RoadBlock_var(const IR_RoadBlock_var& _var) {
      _ptr = _var._ptr ? (new IR_RoadBlock(*_var._ptr)) : (IR_RoadBlock*)NULL;
    }

    virtual ~IR_RoadBlock_var() { delete _ptr; }
    IR_RoadBlock_var& operator=(IR_RoadBlock* _p);
    IR_RoadBlock_var& operator=(const IR_RoadBlock_var& _var);
    operator IR_RoadBlock*() const { return _ptr; }

    IR_RoadBlock* operator->() { return _ptr; }
    const IR_RoadBlock* operator->() const { return _ptr; }

    operator IR_RoadBlock&() { return *_ptr; }
    operator const IR_RoadBlock&() const { return *_ptr; }

    const IR_RoadBlock& in() const { return *_ptr; }
    IR_RoadBlock& inout() { return *_ptr; }
    IR_RoadBlock& out() { return *_ptr; }
    IR_RoadBlock _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_RoadBlock_var&);
    friend VISistream& _marshal_out(VISistream&, IR_RoadBlock_var&);
  };
  typedef IR_RoadBlock& IR_RoadBlock_out;
  // idl struct: itransport::IR_Fire
  struct  IR_Fire {

    ::CORBA::Octet nouse;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Fire&);
    friend VISistream& _marshal_out(VISistream&, IR_Fire&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Fire* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Fire*& _obj);

  };
  typedef IR_Fire * IR_Fire_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Fire;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Fire_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Fire& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Fire& _val);

  class  IR_Fire_var {
  private:
    IR_Fire_ptr _ptr;
  public:
    IR_Fire_var() : _ptr((IR_Fire*)NULL) {}
    IR_Fire_var(IR_Fire *_p) : _ptr(_p) {}

    IR_Fire_var(const IR_Fire_var& _var) {
      _ptr = _var._ptr ? (new IR_Fire(*_var._ptr)) : (IR_Fire*)NULL;
    }

    virtual ~IR_Fire_var() { delete _ptr; }
    IR_Fire_var& operator=(IR_Fire* _p);
    IR_Fire_var& operator=(const IR_Fire_var& _var);
    operator IR_Fire*() const { return _ptr; }

    IR_Fire* operator->() { return _ptr; }
    const IR_Fire* operator->() const { return _ptr; }

    operator IR_Fire&() { return *_ptr; }
    operator const IR_Fire&() const { return *_ptr; }

    const IR_Fire& in() const { return *_ptr; }
    IR_Fire& inout() { return *_ptr; }
    IR_Fire& out() { return *_ptr; }
    IR_Fire _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_Fire_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Fire_var&);
  };
  typedef IR_Fire& IR_Fire_out;
  // idl struct: itransport::IR_PlantFailure
  struct  IR_PlantFailure {

    ::CORBA::Long IR_ID;
    ::CORBA::LongLong START_TIME;
    ::CORBA::Short failure_type;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_PlantFailure&);
    friend VISistream& _marshal_out(VISistream&, IR_PlantFailure&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_PlantFailure* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_PlantFailure*& _obj);

  };
  typedef IR_PlantFailure * IR_PlantFailure_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_PlantFailure;
  extern  ::CORBA::TypeCode_ptr _tc_IR_PlantFailure_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_PlantFailure& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_PlantFailure& _val);

  class  IR_PlantFailure_var {
  private:
    IR_PlantFailure_ptr _ptr;
  public:
    IR_PlantFailure_var() : _ptr((IR_PlantFailure*)NULL) {}
    IR_PlantFailure_var(IR_PlantFailure *_p) : _ptr(_p) {}

    IR_PlantFailure_var(const IR_PlantFailure_var& _var) {
      _ptr = _var._ptr ? (new IR_PlantFailure(*_var._ptr)) : (IR_PlantFailure*)NULL;
    }

    virtual ~IR_PlantFailure_var() { delete _ptr; }
    IR_PlantFailure_var& operator=(IR_PlantFailure* _p);
    IR_PlantFailure_var& operator=(const IR_PlantFailure_var& _var);
    operator IR_PlantFailure*() const { return _ptr; }

    IR_PlantFailure* operator->() { return _ptr; }
    const IR_PlantFailure* operator->() const { return _ptr; }

    operator IR_PlantFailure&() { return *_ptr; }
    operator const IR_PlantFailure&() const { return *_ptr; }

    const IR_PlantFailure& in() const { return *_ptr; }
    IR_PlantFailure& inout() { return *_ptr; }
    IR_PlantFailure& out() { return *_ptr; }
    IR_PlantFailure _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_PlantFailure_var&);
    friend VISistream& _marshal_out(VISistream&, IR_PlantFailure_var&);
  };
  typedef IR_PlantFailure& IR_PlantFailure_out;
  // idl struct: itransport::IR_ReverseFlow
  struct  IR_ReverseFlow {

    ::CORBA::Octet nouse;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_ReverseFlow&);
    friend VISistream& _marshal_out(VISistream&, IR_ReverseFlow&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_ReverseFlow* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_ReverseFlow*& _obj);

  };
  typedef IR_ReverseFlow * IR_ReverseFlow_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_ReverseFlow;
  extern  ::CORBA::TypeCode_ptr _tc_IR_ReverseFlow_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_ReverseFlow& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_ReverseFlow& _val);

  class  IR_ReverseFlow_var {
  private:
    IR_ReverseFlow_ptr _ptr;
  public:
    IR_ReverseFlow_var() : _ptr((IR_ReverseFlow*)NULL) {}
    IR_ReverseFlow_var(IR_ReverseFlow *_p) : _ptr(_p) {}

    IR_ReverseFlow_var(const IR_ReverseFlow_var& _var) {
      _ptr = _var._ptr ? (new IR_ReverseFlow(*_var._ptr)) : (IR_ReverseFlow*)NULL;
    }

    virtual ~IR_ReverseFlow_var() { delete _ptr; }
    IR_ReverseFlow_var& operator=(IR_ReverseFlow* _p);
    IR_ReverseFlow_var& operator=(const IR_ReverseFlow_var& _var);
    operator IR_ReverseFlow*() const { return _ptr; }

    IR_ReverseFlow* operator->() { return _ptr; }
    const IR_ReverseFlow* operator->() const { return _ptr; }

    operator IR_ReverseFlow&() { return *_ptr; }
    operator const IR_ReverseFlow&() const { return *_ptr; }

    const IR_ReverseFlow& in() const { return *_ptr; }
    IR_ReverseFlow& inout() { return *_ptr; }
    IR_ReverseFlow& out() { return *_ptr; }
    IR_ReverseFlow _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const IR_ReverseFlow_var&);
    friend VISistream& _marshal_out(VISistream&, IR_ReverseFlow_var&);
  };
  typedef IR_ReverseFlow& IR_ReverseFlow_out;
  // idl struct: itransport::IR_Main
  struct  IR_Main {

    ::CORBA::Long IR_ID;
    ::CORBA::Long ELS_ID1;
    ::CORBA::Long ELS_ID2;
    ::CORBA::Double tunnel_x;
    ::CORBA::Double tunnel_y;
    ::CORBA::Octet IFM_AP_STATUS;
    ::CORBA::Octet ZONE_ID;
    ::CORBA::Octet TYPE;
    ::CORBA::LongLong START_TIME;
    ::CORBA::String_var ROAD_NAME;
    ::CORBA::Float UP_POINT;
    ::CORBA::Float DN_POINT;
    ::CORBA::Long UP_LINK_ID;
    ::CORBA::Long DN_LINK_ID;
    ::CORBA::Float DIST_TO_LINK_UPNODE;
    ::CORBA::Double START_X_COOR;
    ::CORBA::Double START_Y_COOR;
    ::CORBA::Double END_X_COOR;
    ::CORBA::Double END_Y_COOR;
    ::CORBA::Octet LOC_TYPE;
    ::CORBA::Octet LOC_CODE;
    ::CORBA::Octet VERI_STATE;
    ::CORBA::String_var LANE_BLOCKAGE;
    ::CORBA::String_var CAM_ID;
    ::CORBA::Octet SOURCE;
    ::CORBA::String_var SOURCE_OTH;
    ::CORBA::String_var COMMENTS;
    ::CORBA::LongLong END_TIME;
    ::CORBA::Octet DIR;
    ::CORBA::Long CAUSE;
    ::CORBA::String_var LOC_DETAIL;
    ::CORBA::Long UP_NODE_ID;
    ::CORBA::Long DN_NODE_ID;
    ::CORBA::String_var UP_NODE_DESC;
    ::CORBA::String_var DN_NODE_DESC;
    ::CORBA::Long UP_NODE_SITE_ID;
    ::CORBA::Long DN_NODE_SITE_ID;
    ::CORBA::Long DIST_TO_UPNODE;
    ::CORBA::Octet CONGT_STATUS;
    ::CORBA::LongLong CONGT_START_TIME;
    ::CORBA::LongLong CONGT_END_TIME;
    ::CORBA::Float Q_END_POINT;
    ::CORBA::Double Q_END_X_COOR;
    ::CORBA::Double Q_END_Y_COOR;
    ::CORBA::Boolean simulated;
    IR_Partner_Seq Partner;
    ::CORBA::Boolean manual;
    ::CORBA::Boolean waiting_els;
    ::CORBA::String_var FAX_COMMENTS;
    ::CORBA::Boolean DISPATCHED_VRS;
    ::CORBA::Boolean DISPATCHED_LTM;
    ::CORBA::LongLong DISPATCH_VRS_TIME;
    ::CORBA::LongLong DISPATCH_LTM_TIME;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR_Main&);
    friend VISistream& _marshal_out(VISistream&, IR_Main&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Main* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Main*& _obj);

  };
  typedef IR_Main * IR_Main_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR_Main;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Main_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Main& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Main& _val);

  class  IR_Main_out;

  class  IR_Main_var {
    friend class IR_Main_out;
  private:
    IR_Main_ptr _ptr;
  public:
    IR_Main_var() : _ptr((IR_Main*)NULL) {}
    IR_Main_var(IR_Main *_p) : _ptr(_p) {}

    IR_Main_var(const IR_Main_var& _var) {
      _ptr = _var._ptr ? (new IR_Main(*_var._ptr)) : (IR_Main*)NULL;
    }

    virtual ~IR_Main_var() { delete _ptr; }
    IR_Main_var& operator=(IR_Main* _p);
    IR_Main_var& operator=(const IR_Main_var& _var);
    operator IR_Main*() const { return _ptr; }

    IR_Main* operator->() { return _ptr; }
    const IR_Main* operator->() const { return _ptr; }

    operator IR_Main&() { return *_ptr; }
    operator const IR_Main&() const { return *_ptr; }

    const IR_Main& in() const { return *_ptr; }
    IR_Main& inout() { return *_ptr; }
    IR_Main_ptr& out() {
      delete _ptr;
      _ptr = (IR_Main_ptr) NULL;
      return _ptr;
    }

    IR_Main_ptr _retn() {
      IR_Main_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_Main_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Main_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Main_var&);
  };
  class  IR_Main_out {
    private:
      IR_Main_ptr& _ptr;
      static IR_Main* _nil() { return (IR_Main*)NULL; }

      void operator=(const IR_Main_out&);
      void operator=(const IR_Main_var&);
    public:
      IR_Main_out(const IR_Main_out& _o) : _ptr(_o._ptr) {}
      IR_Main_out(IR_Main_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Main_out(IR_Main_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Main_out& operator=(IR_Main* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Main_ptr&() { return _ptr; }
      IR_Main_ptr& ptr() { return _ptr; }
      IR_Main* operator->() { return _ptr; }
  };
  // idl struct: itransport::IR
  struct  IR {

    IR_Main irmain;
    ::CORBA::Any irtype;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const IR&);
    friend VISistream& _marshal_out(VISistream&, IR&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR*& _obj);

  };
  typedef IR * IR_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_IR;
  extern  ::CORBA::TypeCode_ptr _tc_IR_get();

   void _insert_into_any(::CORBA::Any& _a, const IR& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR& _val);

  class  IR_out;

  class  IR_var {
    friend class IR_out;
  private:
    IR_ptr _ptr;
  public:
    IR_var() : _ptr((IR*)NULL) {}
    IR_var(IR *_p) : _ptr(_p) {}

    IR_var(const IR_var& _var) {
      _ptr = _var._ptr ? (new IR(*_var._ptr)) : (IR*)NULL;
    }

    virtual ~IR_var() { delete _ptr; }
    IR_var& operator=(IR* _p);
    IR_var& operator=(const IR_var& _var);
    operator IR*() const { return _ptr; }

    IR* operator->() { return _ptr; }
    const IR* operator->() const { return _ptr; }

    operator IR&() { return *_ptr; }
    operator const IR&() const { return *_ptr; }

    const IR& in() const { return *_ptr; }
    IR& inout() { return *_ptr; }
    IR_ptr& out() {
      delete _ptr;
      _ptr = (IR_ptr) NULL;
      return _ptr;
    }

    IR_ptr _retn() {
      IR_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (IR_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_var&);
    friend VISistream& _marshal_out(VISistream&, IR_var&);
  };
  class  IR_out {
    private:
      IR_ptr& _ptr;
      static IR* _nil() { return (IR*)NULL; }

      void operator=(const IR_out&);
      void operator=(const IR_var&);
    public:
      IR_out(const IR_out& _o) : _ptr(_o._ptr) {}
      IR_out(IR_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_out(IR_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_out& operator=(IR* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_ptr&() { return _ptr; }
      IR_ptr& ptr() { return _ptr; }
      IR* operator->() { return _ptr; }
  };
  class  IR_Seq;
  typedef IR_Seq* IR_Seq_ptr;

  class  IR_Seq : private VISResource {
  private:
    IR *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static IR *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(IR* _data);

    IR_Seq(::CORBA::ULong _max = 0);
    IR_Seq(::CORBA::ULong max, ::CORBA::ULong length, IR *_data,
           ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IR_Seq(const IR_Seq&);
    virtual ~IR_Seq();

    IR_Seq& operator=(const IR_Seq&);
    IR_Seq& operator=(const IR_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, IR *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    IR *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const IR* get_buffer() const;

    IR& operator[](::CORBA::ULong _index);
    const IR& operator[](::CORBA::ULong _index) const;

    static IR_Seq *_duplicate(IR_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IR_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IR_Seq&);
    friend VISistream& _marshal_out(VISistream&, IR_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const IR_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IR_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IR_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_IR_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const IR_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IR_Seq& _val);
  class  IR_Seq_out;

  class  IR_Seq_var {
    friend class IR_Seq_out;
     private:
    IR_Seq *_ptr;
     public:
    IR_Seq_var() : _ptr((IR_Seq*)NULL) {}
    IR_Seq_var(IR_Seq *_p) : _ptr(_p) {}
    IR_Seq_var(const IR_Seq_var& _var) :_ptr(IR_Seq::_duplicate(_var._ptr)){}
    virtual ~IR_Seq_var() { IR_Seq::_release(_ptr); }
    IR_Seq_var& operator=(IR_Seq* _p) {
      IR_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IR_Seq_var& operator=(const IR_Seq_var& _var) {
      IR_Seq::_release(_ptr);
      _ptr = IR_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator IR_Seq*() const { return _ptr; }

    IR_Seq* operator->() { return _ptr; }
    const IR_Seq* operator->() const { return _ptr; }

    operator IR_Seq&() { return *_ptr; }
    operator const IR_Seq&() const { return *_ptr; }

    const IR_Seq& in() const { return *_ptr; }
    IR_Seq& inout() { return *_ptr; }
    IR_Seq_ptr & out() {
      IR_Seq::_release(_ptr);
      _ptr = (IR_Seq *)NULL;
      return _ptr;
    }

    IR_Seq* _retn() {
      IR_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IR_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IR_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, IR_Seq_var&);

    IR& operator[](::CORBA::ULong _index);
    const IR& operator[](::CORBA::ULong _index) const;

  };
  class  IR_Seq_out {
    private:
      IR_Seq_ptr& _ptr;
      static IR_Seq* _nil() { return (IR_Seq*)NULL; }

      void operator=(const IR_Seq_out&);
      void operator=(const IR_Seq_var&);
    public:
      IR_Seq_out(const IR_Seq_out& _o) : _ptr(_o._ptr) {}
      IR_Seq_out(IR_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IR_Seq_out(IR_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IR_Seq_out& operator=(IR_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator IR_Seq_ptr&() { return _ptr; }
      IR_Seq_ptr& ptr() { return _ptr; }
      IR_Seq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_TTDThreshold& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_TTDThreshold& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_TTDThreshold* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_TTDThreshold*& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_TTDThreshold& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_TTDThreshold& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_TTDThreshold_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_TTDThreshold_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Fire& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Fire& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Fire* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Fire*& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm_Fire& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm_Fire& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Fire_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Fire_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_PMCS& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_PMCS& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_PMCS* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_PMCS*& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm_PMCS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm_PMCS& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_PMCS_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_PMCS_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm*& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_var& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Seq& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Seq* v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Reading_Alarm_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Reading_Alarm_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Reading_Alarm_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Reading_Alarm_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner& v);
  VISistream& _marshal_out(VISistream& s, IR_Partner& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner* v);
  VISistream& _marshal_out(VISistream& s, IR_Partner*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Partner& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Partner& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Partner_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner_Seq& v);
  VISistream& _marshal_out(VISistream& s, IR_Partner_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner_Seq* v);
  VISistream& _marshal_out(VISistream& s, IR_Partner_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Partner_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Partner_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Partner_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Partner_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow& v);
  VISistream& _marshal_out(VISistream& s, IR_Tow& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow* v);
  VISistream& _marshal_out(VISistream& s, IR_Tow*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Tow& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Tow& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Tow_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow_Seq& v);
  VISistream& _marshal_out(VISistream& s, IR_Tow_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow_Seq* v);
  VISistream& _marshal_out(VISistream& s, IR_Tow_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Tow_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Tow_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Tow_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Tow_Seq_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Accident& v);
  VISistream& _marshal_out(VISistream& s, IR_Accident& v);
  VISostream& _marshal_in(VISostream& s, const IR_Accident* v);
  VISistream& _marshal_out(VISistream& s, IR_Accident*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Accident& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Accident& v);
  VISostream& _marshal_in(VISostream& s, const IR_Accident_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Accident_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadWork& v);
  VISistream& _marshal_out(VISistream& s, IR_RoadWork& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadWork* v);
  VISistream& _marshal_out(VISistream& s, IR_RoadWork*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_RoadWork& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_RoadWork& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadWork_var& v);
  VISistream& _marshal_out(VISistream& s, IR_RoadWork_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_UnattendedVehicle& v);
  VISistream& _marshal_out(VISistream& s, IR_UnattendedVehicle& v);
  VISostream& _marshal_in(VISostream& s, const IR_UnattendedVehicle* v);
  VISistream& _marshal_out(VISistream& s, IR_UnattendedVehicle*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_UnattendedVehicle& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_UnattendedVehicle& v);
  VISostream& _marshal_in(VISostream& s, const IR_UnattendedVehicle_var& v);
  VISistream& _marshal_out(VISistream& s, IR_UnattendedVehicle_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_VehicleBreakdown& v);
  VISistream& _marshal_out(VISistream& s, IR_VehicleBreakdown& v);
  VISostream& _marshal_in(VISostream& s, const IR_VehicleBreakdown* v);
  VISistream& _marshal_out(VISistream& s, IR_VehicleBreakdown*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_VehicleBreakdown& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_VehicleBreakdown& v);
  VISostream& _marshal_in(VISostream& s, const IR_VehicleBreakdown_var& v);
  VISistream& _marshal_out(VISistream& s, IR_VehicleBreakdown_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Obstacle& v);
  VISistream& _marshal_out(VISistream& s, IR_Obstacle& v);
  VISostream& _marshal_in(VISostream& s, const IR_Obstacle* v);
  VISistream& _marshal_out(VISistream& s, IR_Obstacle*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Obstacle& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Obstacle& v);
  VISostream& _marshal_in(VISostream& s, const IR_Obstacle_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Obstacle_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_SlowTraffic& v);
  VISistream& _marshal_out(VISistream& s, IR_SlowTraffic& v);
  VISostream& _marshal_in(VISostream& s, const IR_SlowTraffic* v);
  VISistream& _marshal_out(VISistream& s, IR_SlowTraffic*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_SlowTraffic& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_SlowTraffic& v);
  VISostream& _marshal_in(VISostream& s, const IR_SlowTraffic_var& v);
  VISistream& _marshal_out(VISistream& s, IR_SlowTraffic_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Weather& v);
  VISistream& _marshal_out(VISistream& s, IR_Weather& v);
  VISostream& _marshal_in(VISostream& s, const IR_Weather* v);
  VISistream& _marshal_out(VISistream& s, IR_Weather*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Weather& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Weather& v);
  VISostream& _marshal_in(VISostream& s, const IR_Weather_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Weather_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Diversion& v);
  VISistream& _marshal_out(VISistream& s, IR_Diversion& v);
  VISostream& _marshal_in(VISostream& s, const IR_Diversion* v);
  VISistream& _marshal_out(VISistream& s, IR_Diversion*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Diversion& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Diversion& v);
  VISostream& _marshal_in(VISostream& s, const IR_Diversion_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Diversion_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Miscellaneous& v);
  VISistream& _marshal_out(VISistream& s, IR_Miscellaneous& v);
  VISostream& _marshal_in(VISostream& s, const IR_Miscellaneous* v);
  VISistream& _marshal_out(VISistream& s, IR_Miscellaneous*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Miscellaneous& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Miscellaneous& v);
  VISostream& _marshal_in(VISostream& s, const IR_Miscellaneous_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Miscellaneous_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadBlock& v);
  VISistream& _marshal_out(VISistream& s, IR_RoadBlock& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadBlock* v);
  VISistream& _marshal_out(VISistream& s, IR_RoadBlock*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_RoadBlock& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_RoadBlock& v);
  VISostream& _marshal_in(VISostream& s, const IR_RoadBlock_var& v);
  VISistream& _marshal_out(VISistream& s, IR_RoadBlock_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Fire& v);
  VISistream& _marshal_out(VISistream& s, IR_Fire& v);
  VISostream& _marshal_in(VISostream& s, const IR_Fire* v);
  VISistream& _marshal_out(VISistream& s, IR_Fire*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Fire& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Fire& v);
  VISostream& _marshal_in(VISostream& s, const IR_Fire_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Fire_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_PlantFailure& v);
  VISistream& _marshal_out(VISistream& s, IR_PlantFailure& v);
  VISostream& _marshal_in(VISostream& s, const IR_PlantFailure* v);
  VISistream& _marshal_out(VISistream& s, IR_PlantFailure*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_PlantFailure& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_PlantFailure& v);
  VISostream& _marshal_in(VISostream& s, const IR_PlantFailure_var& v);
  VISistream& _marshal_out(VISistream& s, IR_PlantFailure_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_ReverseFlow& v);
  VISistream& _marshal_out(VISistream& s, IR_ReverseFlow& v);
  VISostream& _marshal_in(VISostream& s, const IR_ReverseFlow* v);
  VISistream& _marshal_out(VISistream& s, IR_ReverseFlow*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_ReverseFlow& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_ReverseFlow& v);
  VISostream& _marshal_in(VISostream& s, const IR_ReverseFlow_var& v);
  VISistream& _marshal_out(VISistream& s, IR_ReverseFlow_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Main& v);
  VISistream& _marshal_out(VISistream& s, IR_Main& v);
  VISostream& _marshal_in(VISostream& s, const IR_Main* v);
  VISistream& _marshal_out(VISistream& s, IR_Main*& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Main& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Main& v);
  VISostream& _marshal_in(VISostream& s, const IR_Main_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Main_var& v);
  VISostream& _marshal_in(VISostream& s, const IR& v);
  VISistream& _marshal_out(VISistream& s, IR& v);
  VISostream& _marshal_in(VISostream& s, const IR* v);
  VISistream& _marshal_out(VISistream& s, IR*& v);
  void _insert_into_any(::CORBA::Any& a, const IR& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR& v);
  VISostream& _marshal_in(VISostream& s, const IR_var& v);
  VISistream& _marshal_out(VISistream& s, IR_var& v);
  VISostream& _marshal_in(VISostream& s, const IR_Seq& v);
  VISistream& _marshal_out(VISistream& s, IR_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Seq* v);
  VISistream& _marshal_out(VISistream& s, IR_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IR_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IR_Seq& v);
  VISostream& _marshal_in(VISostream& s, const IR_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, IR_Seq_var& v);
  // end of marshal operations decl.
}

inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_PMCS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_UnattendedVehicle& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_ReverseFlow& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Miscellaneous& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Obstacle& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Fire& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Main_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_ReverseFlow*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Weather& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_VehicleBreakdown& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Accident& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_TTDThreshold& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Fire*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_ReverseFlow& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_PMCS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_PlantFailure_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Main& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Fire& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_PlantFailure& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Diversion& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_TTDThreshold& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_VehicleBreakdown& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_PlantFailure*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_SlowTraffic*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_ReverseFlow_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_TTDThreshold_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_PlantFailure_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_VehicleBreakdown* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Main& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Main& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Obstacle& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Diversion& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Tow& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_ReverseFlow& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Diversion*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Main* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_ReverseFlow_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Fire_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Obstacle* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Diversion* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Partner& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_ReverseFlow* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadWork_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_TTDThreshold*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Main& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Partner_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_UnattendedVehicle_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Fire_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_RoadWork& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Weather& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Obstacle& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Fire*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Miscellaneous*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Fire_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Diversion_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Accident& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Diversion& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Miscellaneous_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_SlowTraffic& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_RoadBlock& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_PMCS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Fire_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_VehicleBreakdown_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_PlantFailure& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Obstacle_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Accident_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Accident& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_VehicleBreakdown*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm_Fire& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Accident* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Diversion_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_RoadWork& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Tow_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_TTDThreshold& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_PlantFailure& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_TTDThreshold* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Accident& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_UnattendedVehicle& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_TTDThreshold_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_PlantFailure* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_UnattendedVehicle*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_VehicleBreakdown& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Partner& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_UnattendedVehicle* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Reading_Alarm_PMCS& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadWork_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_SlowTraffic& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_RoadBlock& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadWork& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Weather& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Obstacle*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadWork*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadBlock_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadWork* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_TTDThreshold& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Fire& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm_Fire& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Partner_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_UnattendedVehicle& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadBlock& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Weather_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Fire* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Miscellaneous& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadBlock* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Fire& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadWork& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Accident*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_UnattendedVehicle_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_ReverseFlow& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Weather& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_PlantFailure& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Weather* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Obstacle_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Accident_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_RoadBlock_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_SlowTraffic& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Main*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_VehicleBreakdown& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_PMCS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IR_Tow& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Reading_Alarm_PMCS& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_VehicleBreakdown_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Miscellaneous& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Obstacle& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Diversion& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadBlock& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_PMCS* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_SlowTraffic_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Reading_Alarm_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Miscellaneous& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_PMCS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Partner& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Tow_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_UnattendedVehicle& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Tow_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Miscellaneous* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_SlowTraffic& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_SlowTraffic_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_SlowTraffic* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Reading_Alarm_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Main_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Partner_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Fire& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_Weather*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IR_Fire& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Weather_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Miscellaneous_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Tow& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IR_RoadBlock*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IR_Fire* v) {
  return itransport::_marshal_in(s, v);
}

#include "vpost.h"
#endif // __oi_emas_data_idl___client
