/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_umh_data_idl___client
#define __oi_umh_data_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  // idl struct: itransport::ITPT_UMH_ITSAlarmOpen
  struct  ITPT_UMH_ITSAlarmOpen {

    ::CORBA::LongLong Report_time;
    ::CORBA::LongLong Alarm_Start_Time;
    ::CORBA::String_var Asset_Code;
    ::CORBA::String_var Reported_Failure_Class;
    ::CORBA::String_var Reported_Problem_Code;
    ::CORBA::String_var Alarm_ID;
    ::CORBA::String_var WO_Desc;
    ::CORBA::String_var Remarks;
    ::CORBA::String_var Reported_By;
    ::CORBA::Short Origin;
    ::CORBA::String_var Caller_Name;
    ::CORBA::String_var Caller_Contact_No;
    ::CORBA::LongLong Caller_Time;
    ::CORBA::String_var CSO_Name;
    ::CORBA::Boolean Confirm_Flag;
    ::CORBA::Short Work_Order_Priority;
    ::CORBA::Long unique_id;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_ITSAlarmOpen&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_ITSAlarmOpen&);

    friend VISostream& _marshal_in(VISostream& _strm, const ITPT_UMH_ITSAlarmOpen* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ITPT_UMH_ITSAlarmOpen*& _obj);

  };
  typedef ITPT_UMH_ITSAlarmOpen * ITPT_UMH_ITSAlarmOpen_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen;
  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen_get();

   void _insert_into_any(::CORBA::Any& _a, const ITPT_UMH_ITSAlarmOpen& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ITPT_UMH_ITSAlarmOpen& _val);

  class  ITPT_UMH_ITSAlarmOpen_out;

  class  ITPT_UMH_ITSAlarmOpen_var {
    friend class ITPT_UMH_ITSAlarmOpen_out;
  private:
    ITPT_UMH_ITSAlarmOpen_ptr _ptr;
  public:
    ITPT_UMH_ITSAlarmOpen_var() : _ptr((ITPT_UMH_ITSAlarmOpen*)NULL) {}
    ITPT_UMH_ITSAlarmOpen_var(ITPT_UMH_ITSAlarmOpen *_p) : _ptr(_p) {}

    ITPT_UMH_ITSAlarmOpen_var(const ITPT_UMH_ITSAlarmOpen_var& _var) {
      _ptr = _var._ptr ? (new ITPT_UMH_ITSAlarmOpen(*_var._ptr)) : (ITPT_UMH_ITSAlarmOpen*)NULL;
    }

    virtual ~ITPT_UMH_ITSAlarmOpen_var() { delete _ptr; }
    ITPT_UMH_ITSAlarmOpen_var& operator=(ITPT_UMH_ITSAlarmOpen* _p);
    ITPT_UMH_ITSAlarmOpen_var& operator=(const ITPT_UMH_ITSAlarmOpen_var& _var);
    operator ITPT_UMH_ITSAlarmOpen*() const { return _ptr; }

    ITPT_UMH_ITSAlarmOpen* operator->() { return _ptr; }
    const ITPT_UMH_ITSAlarmOpen* operator->() const { return _ptr; }

    operator ITPT_UMH_ITSAlarmOpen&() { return *_ptr; }
    operator const ITPT_UMH_ITSAlarmOpen&() const { return *_ptr; }

    const ITPT_UMH_ITSAlarmOpen& in() const { return *_ptr; }
    ITPT_UMH_ITSAlarmOpen& inout() { return *_ptr; }
    ITPT_UMH_ITSAlarmOpen_ptr& out() {
      delete _ptr;
      _ptr = (ITPT_UMH_ITSAlarmOpen_ptr) NULL;
      return _ptr;
    }

    ITPT_UMH_ITSAlarmOpen_ptr _retn() {
      ITPT_UMH_ITSAlarmOpen_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (ITPT_UMH_ITSAlarmOpen_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_ITSAlarmOpen_var&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_ITSAlarmOpen_var&);
  };
  class  ITPT_UMH_ITSAlarmOpen_out {
    private:
      ITPT_UMH_ITSAlarmOpen_ptr& _ptr;
      static ITPT_UMH_ITSAlarmOpen* _nil() { return (ITPT_UMH_ITSAlarmOpen*)NULL; }

      void operator=(const ITPT_UMH_ITSAlarmOpen_out&);
      void operator=(const ITPT_UMH_ITSAlarmOpen_var&);
    public:
      ITPT_UMH_ITSAlarmOpen_out(const ITPT_UMH_ITSAlarmOpen_out& _o) : _ptr(_o._ptr) {}
      ITPT_UMH_ITSAlarmOpen_out(ITPT_UMH_ITSAlarmOpen_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ITPT_UMH_ITSAlarmOpen_out(ITPT_UMH_ITSAlarmOpen_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ITPT_UMH_ITSAlarmOpen_out& operator=(ITPT_UMH_ITSAlarmOpen* _p) {
        _ptr = _p;
        return *this;
      }
      operator ITPT_UMH_ITSAlarmOpen_ptr&() { return _ptr; }
      ITPT_UMH_ITSAlarmOpen_ptr& ptr() { return _ptr; }
      ITPT_UMH_ITSAlarmOpen* operator->() { return _ptr; }
  };
  class  ITPT_UMH_ITSAlarmOpen_List;
  typedef ITPT_UMH_ITSAlarmOpen_List* ITPT_UMH_ITSAlarmOpen_List_ptr;

  class  ITPT_UMH_ITSAlarmOpen_List : private VISResource {
  private:
    ITPT_UMH_ITSAlarmOpen *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ITPT_UMH_ITSAlarmOpen *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(ITPT_UMH_ITSAlarmOpen* _data);

    ITPT_UMH_ITSAlarmOpen_List(::CORBA::ULong _max = 0);
    ITPT_UMH_ITSAlarmOpen_List(::CORBA::ULong max, ::CORBA::ULong length,
                               ITPT_UMH_ITSAlarmOpen *_data,
                               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    ITPT_UMH_ITSAlarmOpen_List(const ITPT_UMH_ITSAlarmOpen_List&);
    virtual ~ITPT_UMH_ITSAlarmOpen_List();

    ITPT_UMH_ITSAlarmOpen_List& operator=(const ITPT_UMH_ITSAlarmOpen_List&);
    ITPT_UMH_ITSAlarmOpen_List& operator=(const ITPT_UMH_ITSAlarmOpen_List* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ITPT_UMH_ITSAlarmOpen *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ITPT_UMH_ITSAlarmOpen *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ITPT_UMH_ITSAlarmOpen* get_buffer() const;

    ITPT_UMH_ITSAlarmOpen& operator[](::CORBA::ULong _index);
    const ITPT_UMH_ITSAlarmOpen& operator[](::CORBA::ULong _index) const;

    static ITPT_UMH_ITSAlarmOpen_List *_duplicate(ITPT_UMH_ITSAlarmOpen_List* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(ITPT_UMH_ITSAlarmOpen_List *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_ITSAlarmOpen_List&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_ITSAlarmOpen_List&);

    friend VISostream& _marshal_in(VISostream& _strm, const ITPT_UMH_ITSAlarmOpen_List* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ITPT_UMH_ITSAlarmOpen_List_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen_List;
  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_ITSAlarmOpen_List_get();

   void _insert_into_any(::CORBA::Any& _a, const ITPT_UMH_ITSAlarmOpen_List& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ITPT_UMH_ITSAlarmOpen_List& _val);
  class  ITPT_UMH_ITSAlarmOpen_List_out;

  class  ITPT_UMH_ITSAlarmOpen_List_var {
    friend class ITPT_UMH_ITSAlarmOpen_List_out;
     private:
    ITPT_UMH_ITSAlarmOpen_List *_ptr;
     public:
    ITPT_UMH_ITSAlarmOpen_List_var() : _ptr((ITPT_UMH_ITSAlarmOpen_List*)NULL) {}
    ITPT_UMH_ITSAlarmOpen_List_var(ITPT_UMH_ITSAlarmOpen_List *_p) : _ptr(_p) {}
    ITPT_UMH_ITSAlarmOpen_List_var(const ITPT_UMH_ITSAlarmOpen_List_var& _var) :_ptr(ITPT_UMH_ITSAlarmOpen_List::_duplicate(_var._ptr)){}
    virtual ~ITPT_UMH_ITSAlarmOpen_List_var() { ITPT_UMH_ITSAlarmOpen_List::_release(_ptr); }
    ITPT_UMH_ITSAlarmOpen_List_var& operator=(ITPT_UMH_ITSAlarmOpen_List* _p) {
      ITPT_UMH_ITSAlarmOpen_List::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    ITPT_UMH_ITSAlarmOpen_List_var& operator=(const ITPT_UMH_ITSAlarmOpen_List_var& _var) {
      ITPT_UMH_ITSAlarmOpen_List::_release(_ptr);
      _ptr = ITPT_UMH_ITSAlarmOpen_List::_duplicate(_var._ptr);
      return *this;
    }
    operator ITPT_UMH_ITSAlarmOpen_List*() const { return _ptr; }

    ITPT_UMH_ITSAlarmOpen_List* operator->() { return _ptr; }
    const ITPT_UMH_ITSAlarmOpen_List* operator->() const { return _ptr; }

    operator ITPT_UMH_ITSAlarmOpen_List&() { return *_ptr; }
    operator const ITPT_UMH_ITSAlarmOpen_List&() const { return *_ptr; }

    const ITPT_UMH_ITSAlarmOpen_List& in() const { return *_ptr; }
    ITPT_UMH_ITSAlarmOpen_List& inout() { return *_ptr; }
    ITPT_UMH_ITSAlarmOpen_List_ptr & out() {
      ITPT_UMH_ITSAlarmOpen_List::_release(_ptr);
      _ptr = (ITPT_UMH_ITSAlarmOpen_List *)NULL;
      return _ptr;
    }

    ITPT_UMH_ITSAlarmOpen_List* _retn() {
      ITPT_UMH_ITSAlarmOpen_List* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (ITPT_UMH_ITSAlarmOpen_List *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_ITSAlarmOpen_List_var&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_ITSAlarmOpen_List_var&);

    ITPT_UMH_ITSAlarmOpen& operator[](::CORBA::ULong _index);
    const ITPT_UMH_ITSAlarmOpen& operator[](::CORBA::ULong _index) const;

  };
  class  ITPT_UMH_ITSAlarmOpen_List_out {
    private:
      ITPT_UMH_ITSAlarmOpen_List_ptr& _ptr;
      static ITPT_UMH_ITSAlarmOpen_List* _nil() { return (ITPT_UMH_ITSAlarmOpen_List*)NULL; }

      void operator=(const ITPT_UMH_ITSAlarmOpen_List_out&);
      void operator=(const ITPT_UMH_ITSAlarmOpen_List_var&);
    public:
      ITPT_UMH_ITSAlarmOpen_List_out(const ITPT_UMH_ITSAlarmOpen_List_out& _o) : _ptr(_o._ptr) {}
      ITPT_UMH_ITSAlarmOpen_List_out(ITPT_UMH_ITSAlarmOpen_List_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ITPT_UMH_ITSAlarmOpen_List_out(ITPT_UMH_ITSAlarmOpen_List_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ITPT_UMH_ITSAlarmOpen_List_out& operator=(ITPT_UMH_ITSAlarmOpen_List* _p) {
        _ptr = _p;
        return *this;
      }
      operator ITPT_UMH_ITSAlarmOpen_List_ptr&() { return _ptr; }
      ITPT_UMH_ITSAlarmOpen_List_ptr& ptr() { return _ptr; }
      ITPT_UMH_ITSAlarmOpen_List* operator->() { return _ptr; }
  };
  class  String_Array;
  typedef String_Array* String_Array_ptr;

  class  String_Array : private VISResource {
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

    class  Sequence_String_Array {
      friend class String_Array;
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
      Sequence_String_Array(char* &_p, ::CORBA::Boolean _rel)
       : _ptr(_p), _release_flag(_rel) {}

      Sequence_String_Array(const Sequence_String_Array& _seq)
       : _ptr(_seq._ptr), _release_flag(_seq._release_flag) {}

      Sequence_String_Array& operator=(const char *_p) {
        if (_ptr != _p) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_String_Array& operator=(const ::CORBA::String_var &_p) {
        const char *ptr = _p;
        if (_ptr != ptr) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_String_Array& operator=(char* _p) {
        if (_ptr != _p) {
          release();
          _ptr = _p;
        }
        return *this;
      }

      Sequence_String_Array& operator=(const Sequence_String_Array& _p) {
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

    String_Array(::CORBA::ULong _max = 0);
    String_Array(::CORBA::ULong max, ::CORBA::ULong length, char* *_data,
                 ::CORBA::Boolean release = (::CORBA::Boolean)0);
    String_Array(const String_Array&);
    virtual ~String_Array();

    String_Array& operator=(const String_Array&);
    String_Array& operator=(const String_Array* _obj) {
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

    Sequence_String_Array operator[](::CORBA::ULong _index);
    const Sequence_String_Array operator[](::CORBA::ULong _index) const;

    static String_Array *_duplicate(String_Array* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(String_Array *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const String_Array&);
    friend VISistream& _marshal_out(VISistream&, String_Array&);

    friend VISostream& _marshal_in(VISostream& _strm, const String_Array* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, String_Array_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_String_Array;
  extern  ::CORBA::TypeCode_ptr _tc_String_Array_get();

   void _insert_into_any(::CORBA::Any& _a, const String_Array& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, String_Array& _val);
  class  String_Array_out;

  class  String_Array_var {
    friend class String_Array_out;
     private:
    String_Array *_ptr;
     public:
    String_Array_var() : _ptr((String_Array*)NULL) {}
    String_Array_var(String_Array *_p) : _ptr(_p) {}
    String_Array_var(const String_Array_var& _var) :_ptr(String_Array::_duplicate(_var._ptr)){}
    virtual ~String_Array_var() { String_Array::_release(_ptr); }
    String_Array_var& operator=(String_Array* _p) {
      String_Array::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    String_Array_var& operator=(const String_Array_var& _var) {
      String_Array::_release(_ptr);
      _ptr = String_Array::_duplicate(_var._ptr);
      return *this;
    }
    operator String_Array*() const { return _ptr; }

    String_Array* operator->() { return _ptr; }
    const String_Array* operator->() const { return _ptr; }

    operator String_Array&() { return *_ptr; }
    operator const String_Array&() const { return *_ptr; }

    const String_Array& in() const { return *_ptr; }
    String_Array& inout() { return *_ptr; }
    String_Array_ptr & out() {
      String_Array::_release(_ptr);
      _ptr = (String_Array *)NULL;
      return _ptr;
    }

    String_Array* _retn() {
      String_Array* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (String_Array *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const String_Array_var&);
    friend VISistream& _marshal_out(VISistream&, String_Array_var&);

    String_Array::Sequence_String_Array operator[](::CORBA::ULong _index);
    const String_Array::Sequence_String_Array operator[](::CORBA::ULong _index) const;

  };
  class  String_Array_out {
    private:
      String_Array_ptr& _ptr;
      static String_Array* _nil() { return (String_Array*)NULL; }

      void operator=(const String_Array_out&);
      void operator=(const String_Array_var&);
    public:
      String_Array_out(const String_Array_out& _o) : _ptr(_o._ptr) {}
      String_Array_out(String_Array_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      String_Array_out(String_Array_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      String_Array_out& operator=(String_Array* _p) {
        _ptr = _p;
        return *this;
      }
      operator String_Array_ptr&() { return _ptr; }
      String_Array_ptr& ptr() { return _ptr; }
      String_Array* operator->() { return _ptr; }
  };
  class  Int_Array;
  typedef Int_Array* Int_Array_ptr;

  class  Int_Array : private VISResource {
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

    Int_Array(::CORBA::ULong _max = 0);
    Int_Array(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::Long *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Int_Array(const Int_Array&);
    virtual ~Int_Array();

    Int_Array& operator=(const Int_Array&);
    Int_Array& operator=(const Int_Array* _obj) {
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

    static Int_Array *_duplicate(Int_Array* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Int_Array *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Int_Array&);
    friend VISistream& _marshal_out(VISistream&, Int_Array&);

    friend VISostream& _marshal_in(VISostream& _strm, const Int_Array* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Int_Array_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Int_Array;
  extern  ::CORBA::TypeCode_ptr _tc_Int_Array_get();

   void _insert_into_any(::CORBA::Any& _a, const Int_Array& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Int_Array& _val);
  class  Int_Array_out;

  class  Int_Array_var {
    friend class Int_Array_out;
     private:
    Int_Array *_ptr;
     public:
    Int_Array_var() : _ptr((Int_Array*)NULL) {}
    Int_Array_var(Int_Array *_p) : _ptr(_p) {}
    Int_Array_var(const Int_Array_var& _var) :_ptr(Int_Array::_duplicate(_var._ptr)){}
    virtual ~Int_Array_var() { Int_Array::_release(_ptr); }
    Int_Array_var& operator=(Int_Array* _p) {
      Int_Array::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Int_Array_var& operator=(const Int_Array_var& _var) {
      Int_Array::_release(_ptr);
      _ptr = Int_Array::_duplicate(_var._ptr);
      return *this;
    }
    operator Int_Array*() const { return _ptr; }

    Int_Array* operator->() { return _ptr; }
    const Int_Array* operator->() const { return _ptr; }

    operator Int_Array&() { return *_ptr; }
    operator const Int_Array&() const { return *_ptr; }

    const Int_Array& in() const { return *_ptr; }
    Int_Array& inout() { return *_ptr; }
    Int_Array_ptr & out() {
      Int_Array::_release(_ptr);
      _ptr = (Int_Array *)NULL;
      return _ptr;
    }

    Int_Array* _retn() {
      Int_Array* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Int_Array *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Int_Array_var&);
    friend VISistream& _marshal_out(VISistream&, Int_Array_var&);

    ::CORBA::Long& operator[](::CORBA::ULong _index);
    const ::CORBA::Long& operator[](::CORBA::ULong _index) const;

  };
  class  Int_Array_out {
    private:
      Int_Array_ptr& _ptr;
      static Int_Array* _nil() { return (Int_Array*)NULL; }

      void operator=(const Int_Array_out&);
      void operator=(const Int_Array_var&);
    public:
      Int_Array_out(const Int_Array_out& _o) : _ptr(_o._ptr) {}
      Int_Array_out(Int_Array_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Int_Array_out(Int_Array_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Int_Array_out& operator=(Int_Array* _p) {
        _ptr = _p;
        return *this;
      }
      operator Int_Array_ptr&() { return _ptr; }
      Int_Array_ptr& ptr() { return _ptr; }
      Int_Array* operator->() { return _ptr; }
  };
  // idl struct: itransport::ITPT_UMH_GLAlarmClose
  struct  ITPT_UMH_GLAlarmClose {

    String_Array Work_Order_ID;
    ::CORBA::LongLong Alarm_Cose_Time;
    ::CORBA::Long unique_id;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_GLAlarmClose&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_GLAlarmClose&);

    friend VISostream& _marshal_in(VISostream& _strm, const ITPT_UMH_GLAlarmClose* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ITPT_UMH_GLAlarmClose*& _obj);

  };
  typedef ITPT_UMH_GLAlarmClose * ITPT_UMH_GLAlarmClose_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose;
  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose_get();

   void _insert_into_any(::CORBA::Any& _a, const ITPT_UMH_GLAlarmClose& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ITPT_UMH_GLAlarmClose& _val);

  class  ITPT_UMH_GLAlarmClose_out;

  class  ITPT_UMH_GLAlarmClose_var {
    friend class ITPT_UMH_GLAlarmClose_out;
  private:
    ITPT_UMH_GLAlarmClose_ptr _ptr;
  public:
    ITPT_UMH_GLAlarmClose_var() : _ptr((ITPT_UMH_GLAlarmClose*)NULL) {}
    ITPT_UMH_GLAlarmClose_var(ITPT_UMH_GLAlarmClose *_p) : _ptr(_p) {}

    ITPT_UMH_GLAlarmClose_var(const ITPT_UMH_GLAlarmClose_var& _var) {
      _ptr = _var._ptr ? (new ITPT_UMH_GLAlarmClose(*_var._ptr)) : (ITPT_UMH_GLAlarmClose*)NULL;
    }

    virtual ~ITPT_UMH_GLAlarmClose_var() { delete _ptr; }
    ITPT_UMH_GLAlarmClose_var& operator=(ITPT_UMH_GLAlarmClose* _p);
    ITPT_UMH_GLAlarmClose_var& operator=(const ITPT_UMH_GLAlarmClose_var& _var);
    operator ITPT_UMH_GLAlarmClose*() const { return _ptr; }

    ITPT_UMH_GLAlarmClose* operator->() { return _ptr; }
    const ITPT_UMH_GLAlarmClose* operator->() const { return _ptr; }

    operator ITPT_UMH_GLAlarmClose&() { return *_ptr; }
    operator const ITPT_UMH_GLAlarmClose&() const { return *_ptr; }

    const ITPT_UMH_GLAlarmClose& in() const { return *_ptr; }
    ITPT_UMH_GLAlarmClose& inout() { return *_ptr; }
    ITPT_UMH_GLAlarmClose_ptr& out() {
      delete _ptr;
      _ptr = (ITPT_UMH_GLAlarmClose_ptr) NULL;
      return _ptr;
    }

    ITPT_UMH_GLAlarmClose_ptr _retn() {
      ITPT_UMH_GLAlarmClose_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (ITPT_UMH_GLAlarmClose_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_GLAlarmClose_var&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_GLAlarmClose_var&);
  };
  class  ITPT_UMH_GLAlarmClose_out {
    private:
      ITPT_UMH_GLAlarmClose_ptr& _ptr;
      static ITPT_UMH_GLAlarmClose* _nil() { return (ITPT_UMH_GLAlarmClose*)NULL; }

      void operator=(const ITPT_UMH_GLAlarmClose_out&);
      void operator=(const ITPT_UMH_GLAlarmClose_var&);
    public:
      ITPT_UMH_GLAlarmClose_out(const ITPT_UMH_GLAlarmClose_out& _o) : _ptr(_o._ptr) {}
      ITPT_UMH_GLAlarmClose_out(ITPT_UMH_GLAlarmClose_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ITPT_UMH_GLAlarmClose_out(ITPT_UMH_GLAlarmClose_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ITPT_UMH_GLAlarmClose_out& operator=(ITPT_UMH_GLAlarmClose* _p) {
        _ptr = _p;
        return *this;
      }
      operator ITPT_UMH_GLAlarmClose_ptr&() { return _ptr; }
      ITPT_UMH_GLAlarmClose_ptr& ptr() { return _ptr; }
      ITPT_UMH_GLAlarmClose* operator->() { return _ptr; }
  };
  class  ITPT_UMH_GLAlarmClose_List;
  typedef ITPT_UMH_GLAlarmClose_List* ITPT_UMH_GLAlarmClose_List_ptr;

  class  ITPT_UMH_GLAlarmClose_List : private VISResource {
  private:
    ITPT_UMH_GLAlarmClose *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ITPT_UMH_GLAlarmClose *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(ITPT_UMH_GLAlarmClose* _data);

    ITPT_UMH_GLAlarmClose_List(::CORBA::ULong _max = 0);
    ITPT_UMH_GLAlarmClose_List(::CORBA::ULong max, ::CORBA::ULong length,
                               ITPT_UMH_GLAlarmClose *_data,
                               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    ITPT_UMH_GLAlarmClose_List(const ITPT_UMH_GLAlarmClose_List&);
    virtual ~ITPT_UMH_GLAlarmClose_List();

    ITPT_UMH_GLAlarmClose_List& operator=(const ITPT_UMH_GLAlarmClose_List&);
    ITPT_UMH_GLAlarmClose_List& operator=(const ITPT_UMH_GLAlarmClose_List* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ITPT_UMH_GLAlarmClose *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ITPT_UMH_GLAlarmClose *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ITPT_UMH_GLAlarmClose* get_buffer() const;

    ITPT_UMH_GLAlarmClose& operator[](::CORBA::ULong _index);
    const ITPT_UMH_GLAlarmClose& operator[](::CORBA::ULong _index) const;

    static ITPT_UMH_GLAlarmClose_List *_duplicate(ITPT_UMH_GLAlarmClose_List* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(ITPT_UMH_GLAlarmClose_List *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_GLAlarmClose_List&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_GLAlarmClose_List&);

    friend VISostream& _marshal_in(VISostream& _strm, const ITPT_UMH_GLAlarmClose_List* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, ITPT_UMH_GLAlarmClose_List_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose_List;
  extern  ::CORBA::TypeCode_ptr _tc_ITPT_UMH_GLAlarmClose_List_get();

   void _insert_into_any(::CORBA::Any& _a, const ITPT_UMH_GLAlarmClose_List& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, ITPT_UMH_GLAlarmClose_List& _val);
  class  ITPT_UMH_GLAlarmClose_List_out;

  class  ITPT_UMH_GLAlarmClose_List_var {
    friend class ITPT_UMH_GLAlarmClose_List_out;
     private:
    ITPT_UMH_GLAlarmClose_List *_ptr;
     public:
    ITPT_UMH_GLAlarmClose_List_var() : _ptr((ITPT_UMH_GLAlarmClose_List*)NULL) {}
    ITPT_UMH_GLAlarmClose_List_var(ITPT_UMH_GLAlarmClose_List *_p) : _ptr(_p) {}
    ITPT_UMH_GLAlarmClose_List_var(const ITPT_UMH_GLAlarmClose_List_var& _var) :_ptr(ITPT_UMH_GLAlarmClose_List::_duplicate(_var._ptr)){}
    virtual ~ITPT_UMH_GLAlarmClose_List_var() { ITPT_UMH_GLAlarmClose_List::_release(_ptr); }
    ITPT_UMH_GLAlarmClose_List_var& operator=(ITPT_UMH_GLAlarmClose_List* _p) {
      ITPT_UMH_GLAlarmClose_List::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    ITPT_UMH_GLAlarmClose_List_var& operator=(const ITPT_UMH_GLAlarmClose_List_var& _var) {
      ITPT_UMH_GLAlarmClose_List::_release(_ptr);
      _ptr = ITPT_UMH_GLAlarmClose_List::_duplicate(_var._ptr);
      return *this;
    }
    operator ITPT_UMH_GLAlarmClose_List*() const { return _ptr; }

    ITPT_UMH_GLAlarmClose_List* operator->() { return _ptr; }
    const ITPT_UMH_GLAlarmClose_List* operator->() const { return _ptr; }

    operator ITPT_UMH_GLAlarmClose_List&() { return *_ptr; }
    operator const ITPT_UMH_GLAlarmClose_List&() const { return *_ptr; }

    const ITPT_UMH_GLAlarmClose_List& in() const { return *_ptr; }
    ITPT_UMH_GLAlarmClose_List& inout() { return *_ptr; }
    ITPT_UMH_GLAlarmClose_List_ptr & out() {
      ITPT_UMH_GLAlarmClose_List::_release(_ptr);
      _ptr = (ITPT_UMH_GLAlarmClose_List *)NULL;
      return _ptr;
    }

    ITPT_UMH_GLAlarmClose_List* _retn() {
      ITPT_UMH_GLAlarmClose_List* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (ITPT_UMH_GLAlarmClose_List *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const ITPT_UMH_GLAlarmClose_List_var&);
    friend VISistream& _marshal_out(VISistream&, ITPT_UMH_GLAlarmClose_List_var&);

    ITPT_UMH_GLAlarmClose& operator[](::CORBA::ULong _index);
    const ITPT_UMH_GLAlarmClose& operator[](::CORBA::ULong _index) const;

  };
  class  ITPT_UMH_GLAlarmClose_List_out {
    private:
      ITPT_UMH_GLAlarmClose_List_ptr& _ptr;
      static ITPT_UMH_GLAlarmClose_List* _nil() { return (ITPT_UMH_GLAlarmClose_List*)NULL; }

      void operator=(const ITPT_UMH_GLAlarmClose_List_out&);
      void operator=(const ITPT_UMH_GLAlarmClose_List_var&);
    public:
      ITPT_UMH_GLAlarmClose_List_out(const ITPT_UMH_GLAlarmClose_List_out& _o) : _ptr(_o._ptr) {}
      ITPT_UMH_GLAlarmClose_List_out(ITPT_UMH_GLAlarmClose_List_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      ITPT_UMH_GLAlarmClose_List_out(ITPT_UMH_GLAlarmClose_List_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      ITPT_UMH_GLAlarmClose_List_out& operator=(ITPT_UMH_GLAlarmClose_List* _p) {
        _ptr = _p;
        return *this;
      }
      operator ITPT_UMH_GLAlarmClose_List_ptr&() { return _ptr; }
      ITPT_UMH_GLAlarmClose_List_ptr& ptr() { return _ptr; }
      ITPT_UMH_GLAlarmClose_List* operator->() { return _ptr; }
  };
  // idl struct: itransport::UMH_ITPT_WO
  struct  UMH_ITPT_WO {

    ::CORBA::String_var Work_Order_ID;
    ::CORBA::String_var Parent_Work_Order_ID;
    ::CORBA::Short Work_Order_Hierarchy;
    ::CORBA::String_var Status;
    ::CORBA::LongLong Status_Time;
    ::CORBA::String_var Equipment_Code;
    ::CORBA::String_var Location_Code;
    ::CORBA::String_var Reported_Failure_Class;
    ::CORBA::String_var Reported_Problem_Code;
    ::CORBA::String_var Failure_Class;
    ::CORBA::String_var Problem_Code;
    ::CORBA::String_var WO_Description;
    ::CORBA::String_var Alarm_ID;
    ::CORBA::String_var Remarks;
    ::CORBA::LongLong Problem_Occurred_Time;
    ::CORBA::String_var Contractor_ID;
    ::CORBA::Short Work_Order_Priority;
    ::CORBA::Long Fault_Onsite_Indicator;
    ::CORBA::String_var Caller_Name;
    ::CORBA::String_var Caller_Contact_No;
    ::CORBA::LongLong Caller_Time;
    ::CORBA::String_var CSO_Name;
    ::CORBA::LongLong Alarm_Close_Time;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const UMH_ITPT_WO&);
    friend VISistream& _marshal_out(VISistream&, UMH_ITPT_WO&);

    friend VISostream& _marshal_in(VISostream& _strm, const UMH_ITPT_WO* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UMH_ITPT_WO*& _obj);

  };
  typedef UMH_ITPT_WO * UMH_ITPT_WO_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO;
  extern  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO_get();

   void _insert_into_any(::CORBA::Any& _a, const UMH_ITPT_WO& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UMH_ITPT_WO& _val);

  class  UMH_ITPT_WO_out;

  class  UMH_ITPT_WO_var {
    friend class UMH_ITPT_WO_out;
  private:
    UMH_ITPT_WO_ptr _ptr;
  public:
    UMH_ITPT_WO_var() : _ptr((UMH_ITPT_WO*)NULL) {}
    UMH_ITPT_WO_var(UMH_ITPT_WO *_p) : _ptr(_p) {}

    UMH_ITPT_WO_var(const UMH_ITPT_WO_var& _var) {
      _ptr = _var._ptr ? (new UMH_ITPT_WO(*_var._ptr)) : (UMH_ITPT_WO*)NULL;
    }

    virtual ~UMH_ITPT_WO_var() { delete _ptr; }
    UMH_ITPT_WO_var& operator=(UMH_ITPT_WO* _p);
    UMH_ITPT_WO_var& operator=(const UMH_ITPT_WO_var& _var);
    operator UMH_ITPT_WO*() const { return _ptr; }

    UMH_ITPT_WO* operator->() { return _ptr; }
    const UMH_ITPT_WO* operator->() const { return _ptr; }

    operator UMH_ITPT_WO&() { return *_ptr; }
    operator const UMH_ITPT_WO&() const { return *_ptr; }

    const UMH_ITPT_WO& in() const { return *_ptr; }
    UMH_ITPT_WO& inout() { return *_ptr; }
    UMH_ITPT_WO_ptr& out() {
      delete _ptr;
      _ptr = (UMH_ITPT_WO_ptr) NULL;
      return _ptr;
    }

    UMH_ITPT_WO_ptr _retn() {
      UMH_ITPT_WO_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (UMH_ITPT_WO_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const UMH_ITPT_WO_var&);
    friend VISistream& _marshal_out(VISistream&, UMH_ITPT_WO_var&);
  };
  class  UMH_ITPT_WO_out {
    private:
      UMH_ITPT_WO_ptr& _ptr;
      static UMH_ITPT_WO* _nil() { return (UMH_ITPT_WO*)NULL; }

      void operator=(const UMH_ITPT_WO_out&);
      void operator=(const UMH_ITPT_WO_var&);
    public:
      UMH_ITPT_WO_out(const UMH_ITPT_WO_out& _o) : _ptr(_o._ptr) {}
      UMH_ITPT_WO_out(UMH_ITPT_WO_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      UMH_ITPT_WO_out(UMH_ITPT_WO_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      UMH_ITPT_WO_out& operator=(UMH_ITPT_WO* _p) {
        _ptr = _p;
        return *this;
      }
      operator UMH_ITPT_WO_ptr&() { return _ptr; }
      UMH_ITPT_WO_ptr& ptr() { return _ptr; }
      UMH_ITPT_WO* operator->() { return _ptr; }
  };
  class  UMH_ITPT_WO_List;
  typedef UMH_ITPT_WO_List* UMH_ITPT_WO_List_ptr;

  class  UMH_ITPT_WO_List : private VISResource {
  private:
    UMH_ITPT_WO *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static UMH_ITPT_WO *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(UMH_ITPT_WO* _data);

    UMH_ITPT_WO_List(::CORBA::ULong _max = 0);
    UMH_ITPT_WO_List(::CORBA::ULong max, ::CORBA::ULong length,
                     UMH_ITPT_WO *_data,
                     ::CORBA::Boolean release = (::CORBA::Boolean)0);
    UMH_ITPT_WO_List(const UMH_ITPT_WO_List&);
    virtual ~UMH_ITPT_WO_List();

    UMH_ITPT_WO_List& operator=(const UMH_ITPT_WO_List&);
    UMH_ITPT_WO_List& operator=(const UMH_ITPT_WO_List* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, UMH_ITPT_WO *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    UMH_ITPT_WO *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const UMH_ITPT_WO* get_buffer() const;

    UMH_ITPT_WO& operator[](::CORBA::ULong _index);
    const UMH_ITPT_WO& operator[](::CORBA::ULong _index) const;

    static UMH_ITPT_WO_List *_duplicate(UMH_ITPT_WO_List* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(UMH_ITPT_WO_List *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const UMH_ITPT_WO_List&);
    friend VISistream& _marshal_out(VISistream&, UMH_ITPT_WO_List&);

    friend VISostream& _marshal_in(VISostream& _strm, const UMH_ITPT_WO_List* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UMH_ITPT_WO_List_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO_List;
  extern  ::CORBA::TypeCode_ptr _tc_UMH_ITPT_WO_List_get();

   void _insert_into_any(::CORBA::Any& _a, const UMH_ITPT_WO_List& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UMH_ITPT_WO_List& _val);
  class  UMH_ITPT_WO_List_out;

  class  UMH_ITPT_WO_List_var {
    friend class UMH_ITPT_WO_List_out;
     private:
    UMH_ITPT_WO_List *_ptr;
     public:
    UMH_ITPT_WO_List_var() : _ptr((UMH_ITPT_WO_List*)NULL) {}
    UMH_ITPT_WO_List_var(UMH_ITPT_WO_List *_p) : _ptr(_p) {}
    UMH_ITPT_WO_List_var(const UMH_ITPT_WO_List_var& _var) :_ptr(UMH_ITPT_WO_List::_duplicate(_var._ptr)){}
    virtual ~UMH_ITPT_WO_List_var() { UMH_ITPT_WO_List::_release(_ptr); }
    UMH_ITPT_WO_List_var& operator=(UMH_ITPT_WO_List* _p) {
      UMH_ITPT_WO_List::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    UMH_ITPT_WO_List_var& operator=(const UMH_ITPT_WO_List_var& _var) {
      UMH_ITPT_WO_List::_release(_ptr);
      _ptr = UMH_ITPT_WO_List::_duplicate(_var._ptr);
      return *this;
    }
    operator UMH_ITPT_WO_List*() const { return _ptr; }

    UMH_ITPT_WO_List* operator->() { return _ptr; }
    const UMH_ITPT_WO_List* operator->() const { return _ptr; }

    operator UMH_ITPT_WO_List&() { return *_ptr; }
    operator const UMH_ITPT_WO_List&() const { return *_ptr; }

    const UMH_ITPT_WO_List& in() const { return *_ptr; }
    UMH_ITPT_WO_List& inout() { return *_ptr; }
    UMH_ITPT_WO_List_ptr & out() {
      UMH_ITPT_WO_List::_release(_ptr);
      _ptr = (UMH_ITPT_WO_List *)NULL;
      return _ptr;
    }

    UMH_ITPT_WO_List* _retn() {
      UMH_ITPT_WO_List* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (UMH_ITPT_WO_List *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const UMH_ITPT_WO_List_var&);
    friend VISistream& _marshal_out(VISistream&, UMH_ITPT_WO_List_var&);

    UMH_ITPT_WO& operator[](::CORBA::ULong _index);
    const UMH_ITPT_WO& operator[](::CORBA::ULong _index) const;

  };
  class  UMH_ITPT_WO_List_out {
    private:
      UMH_ITPT_WO_List_ptr& _ptr;
      static UMH_ITPT_WO_List* _nil() { return (UMH_ITPT_WO_List*)NULL; }

      void operator=(const UMH_ITPT_WO_List_out&);
      void operator=(const UMH_ITPT_WO_List_var&);
    public:
      UMH_ITPT_WO_List_out(const UMH_ITPT_WO_List_out& _o) : _ptr(_o._ptr) {}
      UMH_ITPT_WO_List_out(UMH_ITPT_WO_List_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      UMH_ITPT_WO_List_out(UMH_ITPT_WO_List_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      UMH_ITPT_WO_List_out& operator=(UMH_ITPT_WO_List* _p) {
        _ptr = _p;
        return *this;
      }
      operator UMH_ITPT_WO_List_ptr&() { return _ptr; }
      UMH_ITPT_WO_List_ptr& ptr() { return _ptr; }
      UMH_ITPT_WO_List* operator->() { return _ptr; }
  };
  class  Boolean_Array;
  typedef Boolean_Array* Boolean_Array_ptr;

  class  Boolean_Array : private VISResource {
  private:
    ::CORBA::Boolean *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Boolean *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Boolean* _data);

    Boolean_Array(::CORBA::ULong _max = 0);
    Boolean_Array(::CORBA::ULong max, ::CORBA::ULong length,
                  ::CORBA::Boolean *_data,
                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
    Boolean_Array(const Boolean_Array&);
    virtual ~Boolean_Array();

    Boolean_Array& operator=(const Boolean_Array&);
    Boolean_Array& operator=(const Boolean_Array* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Boolean *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Boolean *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Boolean* get_buffer() const;

    ::CORBA::Boolean& operator[](::CORBA::ULong _index);
    const ::CORBA::Boolean& operator[](::CORBA::ULong _index) const;

    static Boolean_Array *_duplicate(Boolean_Array* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(Boolean_Array *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const Boolean_Array&);
    friend VISistream& _marshal_out(VISistream&, Boolean_Array&);

    friend VISostream& _marshal_in(VISostream& _strm, const Boolean_Array* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Boolean_Array_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_Boolean_Array;
  extern  ::CORBA::TypeCode_ptr _tc_Boolean_Array_get();

   void _insert_into_any(::CORBA::Any& _a, const Boolean_Array& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Boolean_Array& _val);
  class  Boolean_Array_out;

  class  Boolean_Array_var {
    friend class Boolean_Array_out;
     private:
    Boolean_Array *_ptr;
     public:
    Boolean_Array_var() : _ptr((Boolean_Array*)NULL) {}
    Boolean_Array_var(Boolean_Array *_p) : _ptr(_p) {}
    Boolean_Array_var(const Boolean_Array_var& _var) :_ptr(Boolean_Array::_duplicate(_var._ptr)){}
    virtual ~Boolean_Array_var() { Boolean_Array::_release(_ptr); }
    Boolean_Array_var& operator=(Boolean_Array* _p) {
      Boolean_Array::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    Boolean_Array_var& operator=(const Boolean_Array_var& _var) {
      Boolean_Array::_release(_ptr);
      _ptr = Boolean_Array::_duplicate(_var._ptr);
      return *this;
    }
    operator Boolean_Array*() const { return _ptr; }

    Boolean_Array* operator->() { return _ptr; }
    const Boolean_Array* operator->() const { return _ptr; }

    operator Boolean_Array&() { return *_ptr; }
    operator const Boolean_Array&() const { return *_ptr; }

    const Boolean_Array& in() const { return *_ptr; }
    Boolean_Array& inout() { return *_ptr; }
    Boolean_Array_ptr & out() {
      Boolean_Array::_release(_ptr);
      _ptr = (Boolean_Array *)NULL;
      return _ptr;
    }

    Boolean_Array* _retn() {
      Boolean_Array* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (Boolean_Array *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Boolean_Array_var&);
    friend VISistream& _marshal_out(VISistream&, Boolean_Array_var&);

    ::CORBA::Boolean& operator[](::CORBA::ULong _index);
    const ::CORBA::Boolean& operator[](::CORBA::ULong _index) const;

  };
  class  Boolean_Array_out {
    private:
      Boolean_Array_ptr& _ptr;
      static Boolean_Array* _nil() { return (Boolean_Array*)NULL; }

      void operator=(const Boolean_Array_out&);
      void operator=(const Boolean_Array_var&);
    public:
      Boolean_Array_out(const Boolean_Array_out& _o) : _ptr(_o._ptr) {}
      Boolean_Array_out(Boolean_Array_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Boolean_Array_out(Boolean_Array_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Boolean_Array_out& operator=(Boolean_Array* _p) {
        _ptr = _p;
        return *this;
      }
      operator Boolean_Array_ptr&() { return _ptr; }
      Boolean_Array_ptr& ptr() { return _ptr; }
      Boolean_Array* operator->() { return _ptr; }
  };
  // idl struct: itransport::OPE_Status
  struct  OPE_Status {

    ::CORBA::String_var equipID;
    ::CORBA::String_var opeValue;
    ::CORBA::LongLong detectTime;
    ::CORBA::Octet zoneId;
    ::CORBA::Long unique_id;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const OPE_Status&);
    friend VISistream& _marshal_out(VISistream&, OPE_Status&);

    friend VISostream& _marshal_in(VISostream& _strm, const OPE_Status* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, OPE_Status*& _obj);

  };
  typedef OPE_Status * OPE_Status_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_OPE_Status;
  extern  ::CORBA::TypeCode_ptr _tc_OPE_Status_get();

   void _insert_into_any(::CORBA::Any& _a, const OPE_Status& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, OPE_Status& _val);

  class  OPE_Status_out;

  class  OPE_Status_var {
    friend class OPE_Status_out;
  private:
    OPE_Status_ptr _ptr;
  public:
    OPE_Status_var() : _ptr((OPE_Status*)NULL) {}
    OPE_Status_var(OPE_Status *_p) : _ptr(_p) {}

    OPE_Status_var(const OPE_Status_var& _var) {
      _ptr = _var._ptr ? (new OPE_Status(*_var._ptr)) : (OPE_Status*)NULL;
    }

    virtual ~OPE_Status_var() { delete _ptr; }
    OPE_Status_var& operator=(OPE_Status* _p);
    OPE_Status_var& operator=(const OPE_Status_var& _var);
    operator OPE_Status*() const { return _ptr; }

    OPE_Status* operator->() { return _ptr; }
    const OPE_Status* operator->() const { return _ptr; }

    operator OPE_Status&() { return *_ptr; }
    operator const OPE_Status&() const { return *_ptr; }

    const OPE_Status& in() const { return *_ptr; }
    OPE_Status& inout() { return *_ptr; }
    OPE_Status_ptr& out() {
      delete _ptr;
      _ptr = (OPE_Status_ptr) NULL;
      return _ptr;
    }

    OPE_Status_ptr _retn() {
      OPE_Status_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (OPE_Status_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const OPE_Status_var&);
    friend VISistream& _marshal_out(VISistream&, OPE_Status_var&);
  };
  class  OPE_Status_out {
    private:
      OPE_Status_ptr& _ptr;
      static OPE_Status* _nil() { return (OPE_Status*)NULL; }

      void operator=(const OPE_Status_out&);
      void operator=(const OPE_Status_var&);
    public:
      OPE_Status_out(const OPE_Status_out& _o) : _ptr(_o._ptr) {}
      OPE_Status_out(OPE_Status_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      OPE_Status_out(OPE_Status_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      OPE_Status_out& operator=(OPE_Status* _p) {
        _ptr = _p;
        return *this;
      }
      operator OPE_Status_ptr&() { return _ptr; }
      OPE_Status_ptr& ptr() { return _ptr; }
      OPE_Status* operator->() { return _ptr; }
  };
  class  OPE_Status_List;
  typedef OPE_Status_List* OPE_Status_List_ptr;

  class  OPE_Status_List : private VISResource {
  private:
    OPE_Status *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static OPE_Status *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(OPE_Status* _data);

    OPE_Status_List(::CORBA::ULong _max = 0);
    OPE_Status_List(::CORBA::ULong max, ::CORBA::ULong length,
                    OPE_Status *_data,
                    ::CORBA::Boolean release = (::CORBA::Boolean)0);
    OPE_Status_List(const OPE_Status_List&);
    virtual ~OPE_Status_List();

    OPE_Status_List& operator=(const OPE_Status_List&);
    OPE_Status_List& operator=(const OPE_Status_List* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, OPE_Status *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    OPE_Status *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const OPE_Status* get_buffer() const;

    OPE_Status& operator[](::CORBA::ULong _index);
    const OPE_Status& operator[](::CORBA::ULong _index) const;

    static OPE_Status_List *_duplicate(OPE_Status_List* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(OPE_Status_List *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const OPE_Status_List&);
    friend VISistream& _marshal_out(VISistream&, OPE_Status_List&);

    friend VISostream& _marshal_in(VISostream& _strm, const OPE_Status_List* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, OPE_Status_List_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_OPE_Status_List;
  extern  ::CORBA::TypeCode_ptr _tc_OPE_Status_List_get();

   void _insert_into_any(::CORBA::Any& _a, const OPE_Status_List& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, OPE_Status_List& _val);
  class  OPE_Status_List_out;

  class  OPE_Status_List_var {
    friend class OPE_Status_List_out;
     private:
    OPE_Status_List *_ptr;
     public:
    OPE_Status_List_var() : _ptr((OPE_Status_List*)NULL) {}
    OPE_Status_List_var(OPE_Status_List *_p) : _ptr(_p) {}
    OPE_Status_List_var(const OPE_Status_List_var& _var) :_ptr(OPE_Status_List::_duplicate(_var._ptr)){}
    virtual ~OPE_Status_List_var() { OPE_Status_List::_release(_ptr); }
    OPE_Status_List_var& operator=(OPE_Status_List* _p) {
      OPE_Status_List::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    OPE_Status_List_var& operator=(const OPE_Status_List_var& _var) {
      OPE_Status_List::_release(_ptr);
      _ptr = OPE_Status_List::_duplicate(_var._ptr);
      return *this;
    }
    operator OPE_Status_List*() const { return _ptr; }

    OPE_Status_List* operator->() { return _ptr; }
    const OPE_Status_List* operator->() const { return _ptr; }

    operator OPE_Status_List&() { return *_ptr; }
    operator const OPE_Status_List&() const { return *_ptr; }

    const OPE_Status_List& in() const { return *_ptr; }
    OPE_Status_List& inout() { return *_ptr; }
    OPE_Status_List_ptr & out() {
      OPE_Status_List::_release(_ptr);
      _ptr = (OPE_Status_List *)NULL;
      return _ptr;
    }

    OPE_Status_List* _retn() {
      OPE_Status_List* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (OPE_Status_List *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const OPE_Status_List_var&);
    friend VISistream& _marshal_out(VISistream&, OPE_Status_List_var&);

    OPE_Status& operator[](::CORBA::ULong _index);
    const OPE_Status& operator[](::CORBA::ULong _index) const;

  };
  class  OPE_Status_List_out {
    private:
      OPE_Status_List_ptr& _ptr;
      static OPE_Status_List* _nil() { return (OPE_Status_List*)NULL; }

      void operator=(const OPE_Status_List_out&);
      void operator=(const OPE_Status_List_var&);
    public:
      OPE_Status_List_out(const OPE_Status_List_out& _o) : _ptr(_o._ptr) {}
      OPE_Status_List_out(OPE_Status_List_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      OPE_Status_List_out(OPE_Status_List_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      OPE_Status_List_out& operator=(OPE_Status_List* _p) {
        _ptr = _p;
        return *this;
      }
      operator OPE_Status_List_ptr&() { return _ptr; }
      OPE_Status_List_ptr& ptr() { return _ptr; }
      OPE_Status_List* operator->() { return _ptr; }
  };
  // idl struct: itransport::UMH_Dup_Alarm
  struct  UMH_Dup_Alarm {

    ITPT_UMH_ITSAlarmOpen alarm;
    String_Array wo_list;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const UMH_Dup_Alarm&);
    friend VISistream& _marshal_out(VISistream&, UMH_Dup_Alarm&);

    friend VISostream& _marshal_in(VISostream& _strm, const UMH_Dup_Alarm* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UMH_Dup_Alarm*& _obj);

  };
  typedef UMH_Dup_Alarm * UMH_Dup_Alarm_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm;
  extern  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm_get();

   void _insert_into_any(::CORBA::Any& _a, const UMH_Dup_Alarm& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UMH_Dup_Alarm& _val);

  class  UMH_Dup_Alarm_out;

  class  UMH_Dup_Alarm_var {
    friend class UMH_Dup_Alarm_out;
  private:
    UMH_Dup_Alarm_ptr _ptr;
  public:
    UMH_Dup_Alarm_var() : _ptr((UMH_Dup_Alarm*)NULL) {}
    UMH_Dup_Alarm_var(UMH_Dup_Alarm *_p) : _ptr(_p) {}

    UMH_Dup_Alarm_var(const UMH_Dup_Alarm_var& _var) {
      _ptr = _var._ptr ? (new UMH_Dup_Alarm(*_var._ptr)) : (UMH_Dup_Alarm*)NULL;
    }

    virtual ~UMH_Dup_Alarm_var() { delete _ptr; }
    UMH_Dup_Alarm_var& operator=(UMH_Dup_Alarm* _p);
    UMH_Dup_Alarm_var& operator=(const UMH_Dup_Alarm_var& _var);
    operator UMH_Dup_Alarm*() const { return _ptr; }

    UMH_Dup_Alarm* operator->() { return _ptr; }
    const UMH_Dup_Alarm* operator->() const { return _ptr; }

    operator UMH_Dup_Alarm&() { return *_ptr; }
    operator const UMH_Dup_Alarm&() const { return *_ptr; }

    const UMH_Dup_Alarm& in() const { return *_ptr; }
    UMH_Dup_Alarm& inout() { return *_ptr; }
    UMH_Dup_Alarm_ptr& out() {
      delete _ptr;
      _ptr = (UMH_Dup_Alarm_ptr) NULL;
      return _ptr;
    }

    UMH_Dup_Alarm_ptr _retn() {
      UMH_Dup_Alarm_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (UMH_Dup_Alarm_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const UMH_Dup_Alarm_var&);
    friend VISistream& _marshal_out(VISistream&, UMH_Dup_Alarm_var&);
  };
  class  UMH_Dup_Alarm_out {
    private:
      UMH_Dup_Alarm_ptr& _ptr;
      static UMH_Dup_Alarm* _nil() { return (UMH_Dup_Alarm*)NULL; }

      void operator=(const UMH_Dup_Alarm_out&);
      void operator=(const UMH_Dup_Alarm_var&);
    public:
      UMH_Dup_Alarm_out(const UMH_Dup_Alarm_out& _o) : _ptr(_o._ptr) {}
      UMH_Dup_Alarm_out(UMH_Dup_Alarm_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      UMH_Dup_Alarm_out(UMH_Dup_Alarm_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      UMH_Dup_Alarm_out& operator=(UMH_Dup_Alarm* _p) {
        _ptr = _p;
        return *this;
      }
      operator UMH_Dup_Alarm_ptr&() { return _ptr; }
      UMH_Dup_Alarm_ptr& ptr() { return _ptr; }
      UMH_Dup_Alarm* operator->() { return _ptr; }
  };
  class  UMH_Dup_Alarm_List;
  typedef UMH_Dup_Alarm_List* UMH_Dup_Alarm_List_ptr;

  class  UMH_Dup_Alarm_List : private VISResource {
  private:
    UMH_Dup_Alarm *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static UMH_Dup_Alarm *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(UMH_Dup_Alarm* _data);

    UMH_Dup_Alarm_List(::CORBA::ULong _max = 0);
    UMH_Dup_Alarm_List(::CORBA::ULong max, ::CORBA::ULong length,
                       UMH_Dup_Alarm *_data,
                       ::CORBA::Boolean release = (::CORBA::Boolean)0);
    UMH_Dup_Alarm_List(const UMH_Dup_Alarm_List&);
    virtual ~UMH_Dup_Alarm_List();

    UMH_Dup_Alarm_List& operator=(const UMH_Dup_Alarm_List&);
    UMH_Dup_Alarm_List& operator=(const UMH_Dup_Alarm_List* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 UMH_Dup_Alarm *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    UMH_Dup_Alarm *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const UMH_Dup_Alarm* get_buffer() const;

    UMH_Dup_Alarm& operator[](::CORBA::ULong _index);
    const UMH_Dup_Alarm& operator[](::CORBA::ULong _index) const;

    static UMH_Dup_Alarm_List *_duplicate(UMH_Dup_Alarm_List* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(UMH_Dup_Alarm_List *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const UMH_Dup_Alarm_List&);
    friend VISistream& _marshal_out(VISistream&, UMH_Dup_Alarm_List&);

    friend VISostream& _marshal_in(VISostream& _strm, const UMH_Dup_Alarm_List* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, UMH_Dup_Alarm_List_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm_List;
  extern  ::CORBA::TypeCode_ptr _tc_UMH_Dup_Alarm_List_get();

   void _insert_into_any(::CORBA::Any& _a, const UMH_Dup_Alarm_List& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, UMH_Dup_Alarm_List& _val);
  class  UMH_Dup_Alarm_List_out;

  class  UMH_Dup_Alarm_List_var {
    friend class UMH_Dup_Alarm_List_out;
     private:
    UMH_Dup_Alarm_List *_ptr;
     public:
    UMH_Dup_Alarm_List_var() : _ptr((UMH_Dup_Alarm_List*)NULL) {}
    UMH_Dup_Alarm_List_var(UMH_Dup_Alarm_List *_p) : _ptr(_p) {}
    UMH_Dup_Alarm_List_var(const UMH_Dup_Alarm_List_var& _var) :_ptr(UMH_Dup_Alarm_List::_duplicate(_var._ptr)){}
    virtual ~UMH_Dup_Alarm_List_var() { UMH_Dup_Alarm_List::_release(_ptr); }
    UMH_Dup_Alarm_List_var& operator=(UMH_Dup_Alarm_List* _p) {
      UMH_Dup_Alarm_List::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    UMH_Dup_Alarm_List_var& operator=(const UMH_Dup_Alarm_List_var& _var) {
      UMH_Dup_Alarm_List::_release(_ptr);
      _ptr = UMH_Dup_Alarm_List::_duplicate(_var._ptr);
      return *this;
    }
    operator UMH_Dup_Alarm_List*() const { return _ptr; }

    UMH_Dup_Alarm_List* operator->() { return _ptr; }
    const UMH_Dup_Alarm_List* operator->() const { return _ptr; }

    operator UMH_Dup_Alarm_List&() { return *_ptr; }
    operator const UMH_Dup_Alarm_List&() const { return *_ptr; }

    const UMH_Dup_Alarm_List& in() const { return *_ptr; }
    UMH_Dup_Alarm_List& inout() { return *_ptr; }
    UMH_Dup_Alarm_List_ptr & out() {
      UMH_Dup_Alarm_List::_release(_ptr);
      _ptr = (UMH_Dup_Alarm_List *)NULL;
      return _ptr;
    }

    UMH_Dup_Alarm_List* _retn() {
      UMH_Dup_Alarm_List* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (UMH_Dup_Alarm_List *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const UMH_Dup_Alarm_List_var&);
    friend VISistream& _marshal_out(VISistream&, UMH_Dup_Alarm_List_var&);

    UMH_Dup_Alarm& operator[](::CORBA::ULong _index);
    const UMH_Dup_Alarm& operator[](::CORBA::ULong _index) const;

  };
  class  UMH_Dup_Alarm_List_out {
    private:
      UMH_Dup_Alarm_List_ptr& _ptr;
      static UMH_Dup_Alarm_List* _nil() { return (UMH_Dup_Alarm_List*)NULL; }

      void operator=(const UMH_Dup_Alarm_List_out&);
      void operator=(const UMH_Dup_Alarm_List_var&);
    public:
      UMH_Dup_Alarm_List_out(const UMH_Dup_Alarm_List_out& _o) : _ptr(_o._ptr) {}
      UMH_Dup_Alarm_List_out(UMH_Dup_Alarm_List_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      UMH_Dup_Alarm_List_out(UMH_Dup_Alarm_List_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      UMH_Dup_Alarm_List_out& operator=(UMH_Dup_Alarm_List* _p) {
        _ptr = _p;
        return *this;
      }
      operator UMH_Dup_Alarm_List_ptr&() { return _ptr; }
      UMH_Dup_Alarm_List_ptr& ptr() { return _ptr; }
      UMH_Dup_Alarm_List* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen* v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen*& v);
  void _insert_into_any(::CORBA::Any& a, const ITPT_UMH_ITSAlarmOpen& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ITPT_UMH_ITSAlarmOpen& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen_var& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen_var& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen_List& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen_List& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen_List* v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen_List_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const ITPT_UMH_ITSAlarmOpen_List& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ITPT_UMH_ITSAlarmOpen_List& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_ITSAlarmOpen_List_var& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_ITSAlarmOpen_List_var& v);
  VISostream& _marshal_in(VISostream& s, const String_Array& v);
  VISistream& _marshal_out(VISistream& s, String_Array& v);
  VISostream& _marshal_in(VISostream& s, const String_Array* v);
  VISistream& _marshal_out(VISistream& s, String_Array_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const String_Array& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, String_Array& v);
  VISostream& _marshal_in(VISostream& s, const String_Array_var& v);
  VISistream& _marshal_out(VISistream& s, String_Array_var& v);
  VISostream& _marshal_in(VISostream& s, const Int_Array& v);
  VISistream& _marshal_out(VISistream& s, Int_Array& v);
  VISostream& _marshal_in(VISostream& s, const Int_Array* v);
  VISistream& _marshal_out(VISistream& s, Int_Array_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Int_Array& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Int_Array& v);
  VISostream& _marshal_in(VISostream& s, const Int_Array_var& v);
  VISistream& _marshal_out(VISistream& s, Int_Array_var& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose* v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose*& v);
  void _insert_into_any(::CORBA::Any& a, const ITPT_UMH_GLAlarmClose& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ITPT_UMH_GLAlarmClose& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose_var& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose_var& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose_List& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose_List& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose_List* v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose_List_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const ITPT_UMH_GLAlarmClose_List& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, ITPT_UMH_GLAlarmClose_List& v);
  VISostream& _marshal_in(VISostream& s, const ITPT_UMH_GLAlarmClose_List_var& v);
  VISistream& _marshal_out(VISistream& s, ITPT_UMH_GLAlarmClose_List_var& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO& v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO* v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO*& v);
  void _insert_into_any(::CORBA::Any& a, const UMH_ITPT_WO& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UMH_ITPT_WO& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO_var& v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO_var& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO_List& v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO_List& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO_List* v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO_List_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const UMH_ITPT_WO_List& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UMH_ITPT_WO_List& v);
  VISostream& _marshal_in(VISostream& s, const UMH_ITPT_WO_List_var& v);
  VISistream& _marshal_out(VISistream& s, UMH_ITPT_WO_List_var& v);
  VISostream& _marshal_in(VISostream& s, const Boolean_Array& v);
  VISistream& _marshal_out(VISistream& s, Boolean_Array& v);
  VISostream& _marshal_in(VISostream& s, const Boolean_Array* v);
  VISistream& _marshal_out(VISistream& s, Boolean_Array_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const Boolean_Array& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Boolean_Array& v);
  VISostream& _marshal_in(VISostream& s, const Boolean_Array_var& v);
  VISistream& _marshal_out(VISistream& s, Boolean_Array_var& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status& v);
  VISistream& _marshal_out(VISistream& s, OPE_Status& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status* v);
  VISistream& _marshal_out(VISistream& s, OPE_Status*& v);
  void _insert_into_any(::CORBA::Any& a, const OPE_Status& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, OPE_Status& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status_var& v);
  VISistream& _marshal_out(VISistream& s, OPE_Status_var& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status_List& v);
  VISistream& _marshal_out(VISistream& s, OPE_Status_List& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status_List* v);
  VISistream& _marshal_out(VISistream& s, OPE_Status_List_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const OPE_Status_List& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, OPE_Status_List& v);
  VISostream& _marshal_in(VISostream& s, const OPE_Status_List_var& v);
  VISistream& _marshal_out(VISistream& s, OPE_Status_List_var& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm& v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm* v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm*& v);
  void _insert_into_any(::CORBA::Any& a, const UMH_Dup_Alarm& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UMH_Dup_Alarm& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm_var& v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm_var& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm_List& v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm_List& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm_List* v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm_List_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const UMH_Dup_Alarm_List& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, UMH_Dup_Alarm_List& v);
  VISostream& _marshal_in(VISostream& s, const UMH_Dup_Alarm_List_var& v);
  VISistream& _marshal_out(VISistream& s, UMH_Dup_Alarm_List_var& v);
  // end of marshal operations decl.
}

inline void operator<<=(::CORBA::Any& a, const itransport::Boolean_Array& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::String_Array& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm_List& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen_List_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ITPT_UMH_ITSAlarmOpen_List& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO_List_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO_List_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Int_Array& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UMH_Dup_Alarm& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::String_Array_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen_List& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen_List_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose_List& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status_List* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::String_Array_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ITPT_UMH_GLAlarmClose_List& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose_List_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::String_Array_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ITPT_UMH_GLAlarmClose& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::String_Array* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ITPT_UMH_ITSAlarmOpen& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status_List_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Boolean_Array& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UMH_ITPT_WO_List& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO_List_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Int_Array_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::String_Array& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UMH_Dup_Alarm_List& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ITPT_UMH_GLAlarmClose& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO_List& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen_List& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Int_Array& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ITPT_UMH_ITSAlarmOpen_List& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Int_Array& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::OPE_Status& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm_List_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO_List& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Int_Array_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose_List_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status_List& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Boolean_Array_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UMH_ITPT_WO& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UMH_ITPT_WO& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm_List_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose_List_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status_List& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::String_Array& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::String_Array& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Boolean_Array& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::UMH_Dup_Alarm& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Int_Array_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm_List_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm_List* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Boolean_Array_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Boolean_Array_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Int_Array& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status_List_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::OPE_Status_List& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UMH_ITPT_WO_List& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_ITSAlarmOpen_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_Dup_Alarm& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose_List* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen_List_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OPE_Status_List_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OPE_Status* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Boolean_Array* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_ITPT_WO& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::OPE_Status_List& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ITPT_UMH_GLAlarmClose_List& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ITPT_UMH_GLAlarmClose_List& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen_List* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::OPE_Status& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Boolean_Array& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_ITSAlarmOpen& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::UMH_Dup_Alarm_List& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::UMH_Dup_Alarm_List& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ITPT_UMH_GLAlarmClose& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Int_Array* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ITPT_UMH_ITSAlarmOpen& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::UMH_ITPT_WO_List* v) {
  return itransport::_marshal_in(s, v);
}

#include "vpost.h"
#endif // __oi_umh_data_idl___client
