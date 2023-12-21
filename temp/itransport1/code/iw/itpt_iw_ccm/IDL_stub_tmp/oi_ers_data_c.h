/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_ers_data_idl___client
#define __oi_ers_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::Tech_Alarm_ERS
  struct  Tech_Alarm_ERS {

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
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ERS&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ERS&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_ERS* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_ERS*& _obj);

  };
  typedef Tech_Alarm_ERS * Tech_Alarm_ERS_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_ERS& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_ERS& _val);

  class  Tech_Alarm_ERS_out;

  class  Tech_Alarm_ERS_var {
    friend class Tech_Alarm_ERS_out;
  private:
    Tech_Alarm_ERS_ptr _ptr;
  public:
    Tech_Alarm_ERS_var() : _ptr((Tech_Alarm_ERS*)NULL) {}
    Tech_Alarm_ERS_var(Tech_Alarm_ERS *_p) : _ptr(_p) {}

    Tech_Alarm_ERS_var(const Tech_Alarm_ERS_var& _var) {
      _ptr = _var._ptr ? (new Tech_Alarm_ERS(*_var._ptr)) : (Tech_Alarm_ERS*)NULL;
    }

    virtual ~Tech_Alarm_ERS_var() { delete _ptr; }
    Tech_Alarm_ERS_var& operator=(Tech_Alarm_ERS* _p);
    Tech_Alarm_ERS_var& operator=(const Tech_Alarm_ERS_var& _var);
    operator Tech_Alarm_ERS*() const { return _ptr; }

    Tech_Alarm_ERS* operator->() { return _ptr; }
    const Tech_Alarm_ERS* operator->() const { return _ptr; }

    operator Tech_Alarm_ERS&() { return *_ptr; }
    operator const Tech_Alarm_ERS&() const { return *_ptr; }

    const Tech_Alarm_ERS& in() const { return *_ptr; }
    Tech_Alarm_ERS& inout() { return *_ptr; }
    Tech_Alarm_ERS_ptr& out() {
      delete _ptr;
      _ptr = (Tech_Alarm_ERS_ptr) NULL;
      return _ptr;
    }

    Tech_Alarm_ERS_ptr _retn() {
      Tech_Alarm_ERS_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Tech_Alarm_ERS_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ERS_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ERS_var&);
  };
  class  Tech_Alarm_ERS_out {
    private:
      Tech_Alarm_ERS_ptr& _ptr;
      static Tech_Alarm_ERS* _nil() { return (Tech_Alarm_ERS*)NULL; }

      void operator=(const Tech_Alarm_ERS_out&);
      void operator=(const Tech_Alarm_ERS_var&);
    public:
      Tech_Alarm_ERS_out(const Tech_Alarm_ERS_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_ERS_out(Tech_Alarm_ERS_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_ERS_out(Tech_Alarm_ERS_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_ERS_out& operator=(Tech_Alarm_ERS* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_ERS_ptr&() { return _ptr; }
      Tech_Alarm_ERS_ptr& ptr() { return _ptr; }
      Tech_Alarm_ERS* operator->() { return _ptr; }
  };
  class  Tech_Alarm_ERS_Seq;
  typedef Tech_Alarm_ERS_Seq* Tech_Alarm_ERS_Seq_ptr;

  class  Tech_Alarm_ERS_Seq : private VISResource {
  private:
    Tech_Alarm_ERS *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static Tech_Alarm_ERS *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(Tech_Alarm_ERS* _data);

    Tech_Alarm_ERS_Seq(::CORBA::ULong _max = 0);
    Tech_Alarm_ERS_Seq(::CORBA::ULong max, ::CORBA::ULong length,
                       Tech_Alarm_ERS *_data,
                       ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Tech_Alarm_ERS_Seq(const Tech_Alarm_ERS_Seq&);
    virtual ~Tech_Alarm_ERS_Seq();

    Tech_Alarm_ERS_Seq& operator=(const Tech_Alarm_ERS_Seq&);
    Tech_Alarm_ERS_Seq& operator=(const Tech_Alarm_ERS_Seq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 Tech_Alarm_ERS *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    Tech_Alarm_ERS *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const Tech_Alarm_ERS* get_buffer() const;

    Tech_Alarm_ERS& operator[](::CORBA::ULong _index);
    const Tech_Alarm_ERS& operator[](::CORBA::ULong _index) const;

    static Tech_Alarm_ERS_Seq *_duplicate(Tech_Alarm_ERS_Seq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Tech_Alarm_ERS_Seq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ERS_Seq&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ERS_Seq&);

    friend VISostream& _marshal_in(VISostream& _strm, const Tech_Alarm_ERS_Seq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Tech_Alarm_ERS_Seq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS_Seq;
  extern  ::CORBA::TypeCode_ptr _tc_Tech_Alarm_ERS_Seq_get();

   void _insert_into_any(::CORBA::Any& _a, const Tech_Alarm_ERS_Seq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Tech_Alarm_ERS_Seq& _val);
  class  Tech_Alarm_ERS_Seq_out;

  class  Tech_Alarm_ERS_Seq_var {
    friend class Tech_Alarm_ERS_Seq_out;
     private:
    Tech_Alarm_ERS_Seq *_ptr;
     public:
    Tech_Alarm_ERS_Seq_var() : _ptr((Tech_Alarm_ERS_Seq*)NULL) {}
    Tech_Alarm_ERS_Seq_var(Tech_Alarm_ERS_Seq *_p) : _ptr(_p) {}
    Tech_Alarm_ERS_Seq_var(const Tech_Alarm_ERS_Seq_var& _var) :_ptr(Tech_Alarm_ERS_Seq::_duplicate(_var._ptr)){}
    virtual ~Tech_Alarm_ERS_Seq_var() { Tech_Alarm_ERS_Seq::_release(_ptr); }
    Tech_Alarm_ERS_Seq_var& operator=(Tech_Alarm_ERS_Seq* _p) {
      Tech_Alarm_ERS_Seq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Tech_Alarm_ERS_Seq_var& operator=(const Tech_Alarm_ERS_Seq_var& _var) {
      Tech_Alarm_ERS_Seq::_release(_ptr);
      _ptr = Tech_Alarm_ERS_Seq::_duplicate(_var._ptr);
      return *this;
    }
    operator Tech_Alarm_ERS_Seq*() const { return _ptr; }

    Tech_Alarm_ERS_Seq* operator->() { return _ptr; }
    const Tech_Alarm_ERS_Seq* operator->() const { return _ptr; }

    operator Tech_Alarm_ERS_Seq&() { return *_ptr; }
    operator const Tech_Alarm_ERS_Seq&() const { return *_ptr; }

    const Tech_Alarm_ERS_Seq& in() const { return *_ptr; }
    Tech_Alarm_ERS_Seq& inout() { return *_ptr; }
    Tech_Alarm_ERS_Seq_ptr & out() {
      Tech_Alarm_ERS_Seq::_release(_ptr);
      _ptr = (Tech_Alarm_ERS_Seq *)NULL;
      return _ptr;
    }

    Tech_Alarm_ERS_Seq* _retn() {
      Tech_Alarm_ERS_Seq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Tech_Alarm_ERS_Seq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Tech_Alarm_ERS_Seq_var&);
    friend VISistream& _marshal_out(VISistream&, Tech_Alarm_ERS_Seq_var&);

    Tech_Alarm_ERS& operator[](::CORBA::ULong _index);
    const Tech_Alarm_ERS& operator[](::CORBA::ULong _index) const;

  };
  class  Tech_Alarm_ERS_Seq_out {
    private:
      Tech_Alarm_ERS_Seq_ptr& _ptr;
      static Tech_Alarm_ERS_Seq* _nil() { return (Tech_Alarm_ERS_Seq*)NULL; }

      void operator=(const Tech_Alarm_ERS_Seq_out&);
      void operator=(const Tech_Alarm_ERS_Seq_var&);
    public:
      Tech_Alarm_ERS_Seq_out(const Tech_Alarm_ERS_Seq_out& _o) : _ptr(_o._ptr) {}
      Tech_Alarm_ERS_Seq_out(Tech_Alarm_ERS_Seq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Tech_Alarm_ERS_Seq_out(Tech_Alarm_ERS_Seq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Tech_Alarm_ERS_Seq_out& operator=(Tech_Alarm_ERS_Seq* _p) {
        _ptr = _p;
        return *this;
      }
      operator Tech_Alarm_ERS_Seq_ptr&() { return _ptr; }
      Tech_Alarm_ERS_Seq_ptr& ptr() { return _ptr; }
      Tech_Alarm_ERS_Seq* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS*& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_ERS& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_ERS& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS_var& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS_Seq& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS_Seq* v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS_Seq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Tech_Alarm_ERS_Seq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Tech_Alarm_ERS_Seq& v);
  VISostream& _marshal_in(VISostream& s, const Tech_Alarm_ERS_Seq_var& v);
  VISistream& _marshal_out(VISistream& s, Tech_Alarm_ERS_Seq_var& v);
  // end of marshal operations decl.
}

inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS_Seq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_ERS& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_ERS_Seq& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS_Seq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Tech_Alarm_ERS_Seq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS_Seq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS_Seq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Tech_Alarm_ERS_Seq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS_Seq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Tech_Alarm_ERS* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Tech_Alarm_ERS& v) {
  return itransport::_extract_from_any(a, v);
}

#include "vpost.h"
#endif // __oi_ers_data_idl___client
