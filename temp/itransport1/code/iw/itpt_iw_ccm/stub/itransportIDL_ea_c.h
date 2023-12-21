/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __itransportIDL_ea_idl___client
#define __itransportIDL_ea_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  namespace ea {
    // idl struct: itransport::ea::EATrafficMeasure
    struct  EATrafficMeasure {

      ::CORBA::String_var equipId;
      ::CORBA::Long linkId;
      ::CORBA::LongLong detTime;
      ::CORBA::Short laneId;
      ::CORBA::Short laneType;
      ::CORBA::Short measureType;
      ::CORBA::Float averageSpeed;
      ::CORBA::UShort averageOccupancy;
      ::CORBA::Float averageHeadway;
      ::CORBA::ULong volume;
      ::CORBA::UShort classCount1;
      ::CORBA::UShort classCount2;
      ::CORBA::UShort classCount3;
      ::CORBA::UShort classCount4;
      ::CORBA::UShort classCount5;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const EATrafficMeasure&);
      friend VISistream& _marshal_out(VISistream&, EATrafficMeasure&);

      friend VISostream& _marshal_in(VISostream& _strm, const EATrafficMeasure* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EATrafficMeasure*& _obj);

    };
    typedef EATrafficMeasure * EATrafficMeasure_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_EATrafficMeasure;
    extern  ::CORBA::TypeCode_ptr _tc_EATrafficMeasure_get();

     void _insert_into_any(::CORBA::Any& _a, const EATrafficMeasure& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EATrafficMeasure& _val);

    class  EATrafficMeasure_out;

    class  EATrafficMeasure_var {
      friend class EATrafficMeasure_out;
    private:
      EATrafficMeasure_ptr _ptr;
    public:
      EATrafficMeasure_var() : _ptr((EATrafficMeasure*)NULL) {}
      EATrafficMeasure_var(EATrafficMeasure *_p) : _ptr(_p) {}

      EATrafficMeasure_var(const EATrafficMeasure_var& _var) {
        _ptr = _var._ptr ? (new EATrafficMeasure(*_var._ptr)) : (EATrafficMeasure*)NULL;
      }

      virtual ~EATrafficMeasure_var() { delete _ptr; }
      EATrafficMeasure_var& operator=(EATrafficMeasure* _p);
      EATrafficMeasure_var& operator=(const EATrafficMeasure_var& _var);
      operator EATrafficMeasure*() const { return _ptr; }

      EATrafficMeasure* operator->() { return _ptr; }
      const EATrafficMeasure* operator->() const { return _ptr; }

      operator EATrafficMeasure&() { return *_ptr; }
      operator const EATrafficMeasure&() const { return *_ptr; }

      const EATrafficMeasure& in() const { return *_ptr; }
      EATrafficMeasure& inout() { return *_ptr; }
      EATrafficMeasure_ptr& out() {
        delete _ptr;
        _ptr = (EATrafficMeasure_ptr) NULL;
        return _ptr;
      }

      EATrafficMeasure_ptr _retn() {
        EATrafficMeasure_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (EATrafficMeasure_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EATrafficMeasure_var&);
      friend VISistream& _marshal_out(VISistream&, EATrafficMeasure_var&);
    };
    class  EATrafficMeasure_out {
      private:
        EATrafficMeasure_ptr& _ptr;
        static EATrafficMeasure* _nil() { return (EATrafficMeasure*)NULL; }

        void operator=(const EATrafficMeasure_out&);
        void operator=(const EATrafficMeasure_var&);
      public:
        EATrafficMeasure_out(const EATrafficMeasure_out& _o) : _ptr(_o._ptr) {}
        EATrafficMeasure_out(EATrafficMeasure_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EATrafficMeasure_out(EATrafficMeasure_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EATrafficMeasure_out& operator=(EATrafficMeasure* _p) {
          _ptr = _p;
          return *this;
        }
        operator EATrafficMeasure_ptr&() { return _ptr; }
        EATrafficMeasure_ptr& ptr() { return _ptr; }
        EATrafficMeasure* operator->() { return _ptr; }
    };
    class  EATrafficMeasureSeq;
    typedef EATrafficMeasureSeq* EATrafficMeasureSeq_ptr;

    class  EATrafficMeasureSeq : private VISResource {
    private:
      EATrafficMeasure *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static EATrafficMeasure *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(EATrafficMeasure* _data);

      EATrafficMeasureSeq(::CORBA::ULong _max = 0);
      EATrafficMeasureSeq(::CORBA::ULong max, ::CORBA::ULong length,
                          EATrafficMeasure *_data,
                          ::CORBA::Boolean release = (::CORBA::Boolean)0);
      EATrafficMeasureSeq(const EATrafficMeasureSeq&);
      virtual ~EATrafficMeasureSeq();

      EATrafficMeasureSeq& operator=(const EATrafficMeasureSeq&);
      EATrafficMeasureSeq& operator=(const EATrafficMeasureSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   EATrafficMeasure *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      EATrafficMeasure *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const EATrafficMeasure* get_buffer() const;

      EATrafficMeasure& operator[](::CORBA::ULong _index);
      const EATrafficMeasure& operator[](::CORBA::ULong _index) const;

      static EATrafficMeasureSeq *_duplicate(EATrafficMeasureSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(EATrafficMeasureSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const EATrafficMeasureSeq&);
      friend VISistream& _marshal_out(VISistream&, EATrafficMeasureSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const EATrafficMeasureSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EATrafficMeasureSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_EATrafficMeasureSeq;
    extern  ::CORBA::TypeCode_ptr _tc_EATrafficMeasureSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const EATrafficMeasureSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EATrafficMeasureSeq& _val);
    class  EATrafficMeasureSeq_out;

    class  EATrafficMeasureSeq_var {
      friend class EATrafficMeasureSeq_out;
       private:
      EATrafficMeasureSeq *_ptr;
       public:
      EATrafficMeasureSeq_var() : _ptr((EATrafficMeasureSeq*)NULL) {}
      EATrafficMeasureSeq_var(EATrafficMeasureSeq *_p) : _ptr(_p) {}
      EATrafficMeasureSeq_var(const EATrafficMeasureSeq_var& _var) :_ptr(EATrafficMeasureSeq::_duplicate(_var._ptr)){}
      virtual ~EATrafficMeasureSeq_var() { EATrafficMeasureSeq::_release(_ptr); }
      EATrafficMeasureSeq_var& operator=(EATrafficMeasureSeq* _p) {
        EATrafficMeasureSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      EATrafficMeasureSeq_var& operator=(const EATrafficMeasureSeq_var& _var) {
        EATrafficMeasureSeq::_release(_ptr);
        _ptr = EATrafficMeasureSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator EATrafficMeasureSeq*() const { return _ptr; }

      EATrafficMeasureSeq* operator->() { return _ptr; }
      const EATrafficMeasureSeq* operator->() const { return _ptr; }

      operator EATrafficMeasureSeq&() { return *_ptr; }
      operator const EATrafficMeasureSeq&() const { return *_ptr; }

      const EATrafficMeasureSeq& in() const { return *_ptr; }
      EATrafficMeasureSeq& inout() { return *_ptr; }
      EATrafficMeasureSeq_ptr & out() {
        EATrafficMeasureSeq::_release(_ptr);
        _ptr = (EATrafficMeasureSeq *)NULL;
        return _ptr;
      }

      EATrafficMeasureSeq* _retn() {
        EATrafficMeasureSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (EATrafficMeasureSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EATrafficMeasureSeq_var&);
      friend VISistream& _marshal_out(VISistream&, EATrafficMeasureSeq_var&);

      EATrafficMeasure& operator[](::CORBA::ULong _index);
      const EATrafficMeasure& operator[](::CORBA::ULong _index) const;

    };
    class  EATrafficMeasureSeq_out {
      private:
        EATrafficMeasureSeq_ptr& _ptr;
        static EATrafficMeasureSeq* _nil() { return (EATrafficMeasureSeq*)NULL; }

        void operator=(const EATrafficMeasureSeq_out&);
        void operator=(const EATrafficMeasureSeq_var&);
      public:
        EATrafficMeasureSeq_out(const EATrafficMeasureSeq_out& _o) : _ptr(_o._ptr) {}
        EATrafficMeasureSeq_out(EATrafficMeasureSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EATrafficMeasureSeq_out(EATrafficMeasureSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EATrafficMeasureSeq_out& operator=(EATrafficMeasureSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator EATrafficMeasureSeq_ptr&() { return _ptr; }
        EATrafficMeasureSeq_ptr& ptr() { return _ptr; }
        EATrafficMeasureSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::EAAdjustedSpeedData
    struct  EAAdjustedSpeedData {

      ::CORBA::String_var equipID;
      ::CORBA::Long linkId;
      ::CORBA::Short measureType;
      ::CORBA::Float adjustedSpeed;
      ::CORBA::LongLong timestamp;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const EAAdjustedSpeedData&);
      friend VISistream& _marshal_out(VISistream&, EAAdjustedSpeedData&);

      friend VISostream& _marshal_in(VISostream& _strm, const EAAdjustedSpeedData* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EAAdjustedSpeedData*& _obj);

    };
    typedef EAAdjustedSpeedData * EAAdjustedSpeedData_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedData;
    extern  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedData_get();

     void _insert_into_any(::CORBA::Any& _a, const EAAdjustedSpeedData& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EAAdjustedSpeedData& _val);

    class  EAAdjustedSpeedData_out;

    class  EAAdjustedSpeedData_var {
      friend class EAAdjustedSpeedData_out;
    private:
      EAAdjustedSpeedData_ptr _ptr;
    public:
      EAAdjustedSpeedData_var() : _ptr((EAAdjustedSpeedData*)NULL) {}
      EAAdjustedSpeedData_var(EAAdjustedSpeedData *_p) : _ptr(_p) {}

      EAAdjustedSpeedData_var(const EAAdjustedSpeedData_var& _var) {
        _ptr = _var._ptr ? (new EAAdjustedSpeedData(*_var._ptr)) : (EAAdjustedSpeedData*)NULL;
      }

      virtual ~EAAdjustedSpeedData_var() { delete _ptr; }
      EAAdjustedSpeedData_var& operator=(EAAdjustedSpeedData* _p);
      EAAdjustedSpeedData_var& operator=(const EAAdjustedSpeedData_var& _var);
      operator EAAdjustedSpeedData*() const { return _ptr; }

      EAAdjustedSpeedData* operator->() { return _ptr; }
      const EAAdjustedSpeedData* operator->() const { return _ptr; }

      operator EAAdjustedSpeedData&() { return *_ptr; }
      operator const EAAdjustedSpeedData&() const { return *_ptr; }

      const EAAdjustedSpeedData& in() const { return *_ptr; }
      EAAdjustedSpeedData& inout() { return *_ptr; }
      EAAdjustedSpeedData_ptr& out() {
        delete _ptr;
        _ptr = (EAAdjustedSpeedData_ptr) NULL;
        return _ptr;
      }

      EAAdjustedSpeedData_ptr _retn() {
        EAAdjustedSpeedData_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (EAAdjustedSpeedData_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EAAdjustedSpeedData_var&);
      friend VISistream& _marshal_out(VISistream&, EAAdjustedSpeedData_var&);
    };
    class  EAAdjustedSpeedData_out {
      private:
        EAAdjustedSpeedData_ptr& _ptr;
        static EAAdjustedSpeedData* _nil() { return (EAAdjustedSpeedData*)NULL; }

        void operator=(const EAAdjustedSpeedData_out&);
        void operator=(const EAAdjustedSpeedData_var&);
      public:
        EAAdjustedSpeedData_out(const EAAdjustedSpeedData_out& _o) : _ptr(_o._ptr) {}
        EAAdjustedSpeedData_out(EAAdjustedSpeedData_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EAAdjustedSpeedData_out(EAAdjustedSpeedData_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EAAdjustedSpeedData_out& operator=(EAAdjustedSpeedData* _p) {
          _ptr = _p;
          return *this;
        }
        operator EAAdjustedSpeedData_ptr&() { return _ptr; }
        EAAdjustedSpeedData_ptr& ptr() { return _ptr; }
        EAAdjustedSpeedData* operator->() { return _ptr; }
    };
    class  EAAdjustedSpeedDataSeq;
    typedef EAAdjustedSpeedDataSeq* EAAdjustedSpeedDataSeq_ptr;

    class  EAAdjustedSpeedDataSeq : private VISResource {
    private:
      EAAdjustedSpeedData *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static EAAdjustedSpeedData *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(EAAdjustedSpeedData* _data);

      EAAdjustedSpeedDataSeq(::CORBA::ULong _max = 0);
      EAAdjustedSpeedDataSeq(::CORBA::ULong max, ::CORBA::ULong length,
                             EAAdjustedSpeedData *_data,
                             ::CORBA::Boolean release = (::CORBA::Boolean)0);
      EAAdjustedSpeedDataSeq(const EAAdjustedSpeedDataSeq&);
      virtual ~EAAdjustedSpeedDataSeq();

      EAAdjustedSpeedDataSeq& operator=(const EAAdjustedSpeedDataSeq&);
      EAAdjustedSpeedDataSeq& operator=(const EAAdjustedSpeedDataSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   EAAdjustedSpeedData *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      EAAdjustedSpeedData *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const EAAdjustedSpeedData* get_buffer() const;

      EAAdjustedSpeedData& operator[](::CORBA::ULong _index);
      const EAAdjustedSpeedData& operator[](::CORBA::ULong _index) const;

      static EAAdjustedSpeedDataSeq *_duplicate(EAAdjustedSpeedDataSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(EAAdjustedSpeedDataSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const EAAdjustedSpeedDataSeq&);
      friend VISistream& _marshal_out(VISistream&, EAAdjustedSpeedDataSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const EAAdjustedSpeedDataSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EAAdjustedSpeedDataSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedDataSeq;
    extern  ::CORBA::TypeCode_ptr _tc_EAAdjustedSpeedDataSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const EAAdjustedSpeedDataSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EAAdjustedSpeedDataSeq& _val);
    class  EAAdjustedSpeedDataSeq_out;

    class  EAAdjustedSpeedDataSeq_var {
      friend class EAAdjustedSpeedDataSeq_out;
       private:
      EAAdjustedSpeedDataSeq *_ptr;
       public:
      EAAdjustedSpeedDataSeq_var() : _ptr((EAAdjustedSpeedDataSeq*)NULL) {}
      EAAdjustedSpeedDataSeq_var(EAAdjustedSpeedDataSeq *_p) : _ptr(_p) {}
      EAAdjustedSpeedDataSeq_var(const EAAdjustedSpeedDataSeq_var& _var) :_ptr(EAAdjustedSpeedDataSeq::_duplicate(_var._ptr)){}
      virtual ~EAAdjustedSpeedDataSeq_var() { EAAdjustedSpeedDataSeq::_release(_ptr); }
      EAAdjustedSpeedDataSeq_var& operator=(EAAdjustedSpeedDataSeq* _p) {
        EAAdjustedSpeedDataSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      EAAdjustedSpeedDataSeq_var& operator=(const EAAdjustedSpeedDataSeq_var& _var) {
        EAAdjustedSpeedDataSeq::_release(_ptr);
        _ptr = EAAdjustedSpeedDataSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator EAAdjustedSpeedDataSeq*() const { return _ptr; }

      EAAdjustedSpeedDataSeq* operator->() { return _ptr; }
      const EAAdjustedSpeedDataSeq* operator->() const { return _ptr; }

      operator EAAdjustedSpeedDataSeq&() { return *_ptr; }
      operator const EAAdjustedSpeedDataSeq&() const { return *_ptr; }

      const EAAdjustedSpeedDataSeq& in() const { return *_ptr; }
      EAAdjustedSpeedDataSeq& inout() { return *_ptr; }
      EAAdjustedSpeedDataSeq_ptr & out() {
        EAAdjustedSpeedDataSeq::_release(_ptr);
        _ptr = (EAAdjustedSpeedDataSeq *)NULL;
        return _ptr;
      }

      EAAdjustedSpeedDataSeq* _retn() {
        EAAdjustedSpeedDataSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (EAAdjustedSpeedDataSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EAAdjustedSpeedDataSeq_var&);
      friend VISistream& _marshal_out(VISistream&, EAAdjustedSpeedDataSeq_var&);

      EAAdjustedSpeedData& operator[](::CORBA::ULong _index);
      const EAAdjustedSpeedData& operator[](::CORBA::ULong _index) const;

    };
    class  EAAdjustedSpeedDataSeq_out {
      private:
        EAAdjustedSpeedDataSeq_ptr& _ptr;
        static EAAdjustedSpeedDataSeq* _nil() { return (EAAdjustedSpeedDataSeq*)NULL; }

        void operator=(const EAAdjustedSpeedDataSeq_out&);
        void operator=(const EAAdjustedSpeedDataSeq_var&);
      public:
        EAAdjustedSpeedDataSeq_out(const EAAdjustedSpeedDataSeq_out& _o) : _ptr(_o._ptr) {}
        EAAdjustedSpeedDataSeq_out(EAAdjustedSpeedDataSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EAAdjustedSpeedDataSeq_out(EAAdjustedSpeedDataSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EAAdjustedSpeedDataSeq_out& operator=(EAAdjustedSpeedDataSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator EAAdjustedSpeedDataSeq_ptr&() { return _ptr; }
        EAAdjustedSpeedDataSeq_ptr& ptr() { return _ptr; }
        EAAdjustedSpeedDataSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::EATravelTimeData
    struct  EATravelTimeData {

      ::CORBA::String_var origin;
      ::CORBA::Long originLinkId;
      ::CORBA::String_var destination;
      ::CORBA::Long destLinkId;
      ::CORBA::Long travelTime;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const EATravelTimeData&);
      friend VISistream& _marshal_out(VISistream&, EATravelTimeData&);

      friend VISostream& _marshal_in(VISostream& _strm, const EATravelTimeData* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EATravelTimeData*& _obj);

    };
    typedef EATravelTimeData * EATravelTimeData_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_EATravelTimeData;
    extern  ::CORBA::TypeCode_ptr _tc_EATravelTimeData_get();

     void _insert_into_any(::CORBA::Any& _a, const EATravelTimeData& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EATravelTimeData& _val);

    class  EATravelTimeData_out;

    class  EATravelTimeData_var {
      friend class EATravelTimeData_out;
    private:
      EATravelTimeData_ptr _ptr;
    public:
      EATravelTimeData_var() : _ptr((EATravelTimeData*)NULL) {}
      EATravelTimeData_var(EATravelTimeData *_p) : _ptr(_p) {}

      EATravelTimeData_var(const EATravelTimeData_var& _var) {
        _ptr = _var._ptr ? (new EATravelTimeData(*_var._ptr)) : (EATravelTimeData*)NULL;
      }

      virtual ~EATravelTimeData_var() { delete _ptr; }
      EATravelTimeData_var& operator=(EATravelTimeData* _p);
      EATravelTimeData_var& operator=(const EATravelTimeData_var& _var);
      operator EATravelTimeData*() const { return _ptr; }

      EATravelTimeData* operator->() { return _ptr; }
      const EATravelTimeData* operator->() const { return _ptr; }

      operator EATravelTimeData&() { return *_ptr; }
      operator const EATravelTimeData&() const { return *_ptr; }

      const EATravelTimeData& in() const { return *_ptr; }
      EATravelTimeData& inout() { return *_ptr; }
      EATravelTimeData_ptr& out() {
        delete _ptr;
        _ptr = (EATravelTimeData_ptr) NULL;
        return _ptr;
      }

      EATravelTimeData_ptr _retn() {
        EATravelTimeData_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (EATravelTimeData_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EATravelTimeData_var&);
      friend VISistream& _marshal_out(VISistream&, EATravelTimeData_var&);
    };
    class  EATravelTimeData_out {
      private:
        EATravelTimeData_ptr& _ptr;
        static EATravelTimeData* _nil() { return (EATravelTimeData*)NULL; }

        void operator=(const EATravelTimeData_out&);
        void operator=(const EATravelTimeData_var&);
      public:
        EATravelTimeData_out(const EATravelTimeData_out& _o) : _ptr(_o._ptr) {}
        EATravelTimeData_out(EATravelTimeData_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EATravelTimeData_out(EATravelTimeData_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EATravelTimeData_out& operator=(EATravelTimeData* _p) {
          _ptr = _p;
          return *this;
        }
        operator EATravelTimeData_ptr&() { return _ptr; }
        EATravelTimeData_ptr& ptr() { return _ptr; }
        EATravelTimeData* operator->() { return _ptr; }
    };
    class  EATravelTimeDataSeq;
    typedef EATravelTimeDataSeq* EATravelTimeDataSeq_ptr;

    class  EATravelTimeDataSeq : private VISResource {
    private:
      EATravelTimeData *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static EATravelTimeData *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(EATravelTimeData* _data);

      EATravelTimeDataSeq(::CORBA::ULong _max = 0);
      EATravelTimeDataSeq(::CORBA::ULong max, ::CORBA::ULong length,
                          EATravelTimeData *_data,
                          ::CORBA::Boolean release = (::CORBA::Boolean)0);
      EATravelTimeDataSeq(const EATravelTimeDataSeq&);
      virtual ~EATravelTimeDataSeq();

      EATravelTimeDataSeq& operator=(const EATravelTimeDataSeq&);
      EATravelTimeDataSeq& operator=(const EATravelTimeDataSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   EATravelTimeData *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      EATravelTimeData *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const EATravelTimeData* get_buffer() const;

      EATravelTimeData& operator[](::CORBA::ULong _index);
      const EATravelTimeData& operator[](::CORBA::ULong _index) const;

      static EATravelTimeDataSeq *_duplicate(EATravelTimeDataSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(EATravelTimeDataSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const EATravelTimeDataSeq&);
      friend VISistream& _marshal_out(VISistream&, EATravelTimeDataSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const EATravelTimeDataSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EATravelTimeDataSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_EATravelTimeDataSeq;
    extern  ::CORBA::TypeCode_ptr _tc_EATravelTimeDataSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const EATravelTimeDataSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EATravelTimeDataSeq& _val);
    class  EATravelTimeDataSeq_out;

    class  EATravelTimeDataSeq_var {
      friend class EATravelTimeDataSeq_out;
       private:
      EATravelTimeDataSeq *_ptr;
       public:
      EATravelTimeDataSeq_var() : _ptr((EATravelTimeDataSeq*)NULL) {}
      EATravelTimeDataSeq_var(EATravelTimeDataSeq *_p) : _ptr(_p) {}
      EATravelTimeDataSeq_var(const EATravelTimeDataSeq_var& _var) :_ptr(EATravelTimeDataSeq::_duplicate(_var._ptr)){}
      virtual ~EATravelTimeDataSeq_var() { EATravelTimeDataSeq::_release(_ptr); }
      EATravelTimeDataSeq_var& operator=(EATravelTimeDataSeq* _p) {
        EATravelTimeDataSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      EATravelTimeDataSeq_var& operator=(const EATravelTimeDataSeq_var& _var) {
        EATravelTimeDataSeq::_release(_ptr);
        _ptr = EATravelTimeDataSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator EATravelTimeDataSeq*() const { return _ptr; }

      EATravelTimeDataSeq* operator->() { return _ptr; }
      const EATravelTimeDataSeq* operator->() const { return _ptr; }

      operator EATravelTimeDataSeq&() { return *_ptr; }
      operator const EATravelTimeDataSeq&() const { return *_ptr; }

      const EATravelTimeDataSeq& in() const { return *_ptr; }
      EATravelTimeDataSeq& inout() { return *_ptr; }
      EATravelTimeDataSeq_ptr & out() {
        EATravelTimeDataSeq::_release(_ptr);
        _ptr = (EATravelTimeDataSeq *)NULL;
        return _ptr;
      }

      EATravelTimeDataSeq* _retn() {
        EATravelTimeDataSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (EATravelTimeDataSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EATravelTimeDataSeq_var&);
      friend VISistream& _marshal_out(VISistream&, EATravelTimeDataSeq_var&);

      EATravelTimeData& operator[](::CORBA::ULong _index);
      const EATravelTimeData& operator[](::CORBA::ULong _index) const;

    };
    class  EATravelTimeDataSeq_out {
      private:
        EATravelTimeDataSeq_ptr& _ptr;
        static EATravelTimeDataSeq* _nil() { return (EATravelTimeDataSeq*)NULL; }

        void operator=(const EATravelTimeDataSeq_out&);
        void operator=(const EATravelTimeDataSeq_var&);
      public:
        EATravelTimeDataSeq_out(const EATravelTimeDataSeq_out& _o) : _ptr(_o._ptr) {}
        EATravelTimeDataSeq_out(EATravelTimeDataSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EATravelTimeDataSeq_out(EATravelTimeDataSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EATravelTimeDataSeq_out& operator=(EATravelTimeDataSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator EATravelTimeDataSeq_ptr&() { return _ptr; }
        EATravelTimeDataSeq_ptr& ptr() { return _ptr; }
        EATravelTimeDataSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::PGSInfoData
    struct  PGSInfoData {

      ::CORBA::String_var cmsID;
      ::CORBA::Long linkId;
      ::CORBA::String_var area;
      ::CORBA::String_var locationDesc;
      ::CORBA::Long capacity;
      ::CORBA::Long avaiLots;
      ::CORBA::LongLong detTime;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const PGSInfoData&);
      friend VISistream& _marshal_out(VISistream&, PGSInfoData&);

      friend VISostream& _marshal_in(VISostream& _strm, const PGSInfoData* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, PGSInfoData*& _obj);

    };
    typedef PGSInfoData * PGSInfoData_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_PGSInfoData;
    extern  ::CORBA::TypeCode_ptr _tc_PGSInfoData_get();

     void _insert_into_any(::CORBA::Any& _a, const PGSInfoData& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PGSInfoData& _val);

    class  PGSInfoData_out;

    class  PGSInfoData_var {
      friend class PGSInfoData_out;
    private:
      PGSInfoData_ptr _ptr;
    public:
      PGSInfoData_var() : _ptr((PGSInfoData*)NULL) {}
      PGSInfoData_var(PGSInfoData *_p) : _ptr(_p) {}

      PGSInfoData_var(const PGSInfoData_var& _var) {
        _ptr = _var._ptr ? (new PGSInfoData(*_var._ptr)) : (PGSInfoData*)NULL;
      }

      virtual ~PGSInfoData_var() { delete _ptr; }
      PGSInfoData_var& operator=(PGSInfoData* _p);
      PGSInfoData_var& operator=(const PGSInfoData_var& _var);
      operator PGSInfoData*() const { return _ptr; }

      PGSInfoData* operator->() { return _ptr; }
      const PGSInfoData* operator->() const { return _ptr; }

      operator PGSInfoData&() { return *_ptr; }
      operator const PGSInfoData&() const { return *_ptr; }

      const PGSInfoData& in() const { return *_ptr; }
      PGSInfoData& inout() { return *_ptr; }
      PGSInfoData_ptr& out() {
        delete _ptr;
        _ptr = (PGSInfoData_ptr) NULL;
        return _ptr;
      }

      PGSInfoData_ptr _retn() {
        PGSInfoData_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (PGSInfoData_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const PGSInfoData_var&);
      friend VISistream& _marshal_out(VISistream&, PGSInfoData_var&);
    };
    class  PGSInfoData_out {
      private:
        PGSInfoData_ptr& _ptr;
        static PGSInfoData* _nil() { return (PGSInfoData*)NULL; }

        void operator=(const PGSInfoData_out&);
        void operator=(const PGSInfoData_var&);
      public:
        PGSInfoData_out(const PGSInfoData_out& _o) : _ptr(_o._ptr) {}
        PGSInfoData_out(PGSInfoData_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        PGSInfoData_out(PGSInfoData_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        PGSInfoData_out& operator=(PGSInfoData* _p) {
          _ptr = _p;
          return *this;
        }
        operator PGSInfoData_ptr&() { return _ptr; }
        PGSInfoData_ptr& ptr() { return _ptr; }
        PGSInfoData* operator->() { return _ptr; }
    };
    class  PGSInfoDataSeq;
    typedef PGSInfoDataSeq* PGSInfoDataSeq_ptr;

    class  PGSInfoDataSeq : private VISResource {
    private:
      PGSInfoData *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static PGSInfoData *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(PGSInfoData* _data);

      PGSInfoDataSeq(::CORBA::ULong _max = 0);
      PGSInfoDataSeq(::CORBA::ULong max, ::CORBA::ULong length,
                     PGSInfoData *_data,
                     ::CORBA::Boolean release = (::CORBA::Boolean)0);
      PGSInfoDataSeq(const PGSInfoDataSeq&);
      virtual ~PGSInfoDataSeq();

      PGSInfoDataSeq& operator=(const PGSInfoDataSeq&);
      PGSInfoDataSeq& operator=(const PGSInfoDataSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   PGSInfoData *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      PGSInfoData *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const PGSInfoData* get_buffer() const;

      PGSInfoData& operator[](::CORBA::ULong _index);
      const PGSInfoData& operator[](::CORBA::ULong _index) const;

      static PGSInfoDataSeq *_duplicate(PGSInfoDataSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(PGSInfoDataSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const PGSInfoDataSeq&);
      friend VISistream& _marshal_out(VISistream&, PGSInfoDataSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const PGSInfoDataSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, PGSInfoDataSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_PGSInfoDataSeq;
    extern  ::CORBA::TypeCode_ptr _tc_PGSInfoDataSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const PGSInfoDataSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PGSInfoDataSeq& _val);
    class  PGSInfoDataSeq_out;

    class  PGSInfoDataSeq_var {
      friend class PGSInfoDataSeq_out;
       private:
      PGSInfoDataSeq *_ptr;
       public:
      PGSInfoDataSeq_var() : _ptr((PGSInfoDataSeq*)NULL) {}
      PGSInfoDataSeq_var(PGSInfoDataSeq *_p) : _ptr(_p) {}
      PGSInfoDataSeq_var(const PGSInfoDataSeq_var& _var) :_ptr(PGSInfoDataSeq::_duplicate(_var._ptr)){}
      virtual ~PGSInfoDataSeq_var() { PGSInfoDataSeq::_release(_ptr); }
      PGSInfoDataSeq_var& operator=(PGSInfoDataSeq* _p) {
        PGSInfoDataSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      PGSInfoDataSeq_var& operator=(const PGSInfoDataSeq_var& _var) {
        PGSInfoDataSeq::_release(_ptr);
        _ptr = PGSInfoDataSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator PGSInfoDataSeq*() const { return _ptr; }

      PGSInfoDataSeq* operator->() { return _ptr; }
      const PGSInfoDataSeq* operator->() const { return _ptr; }

      operator PGSInfoDataSeq&() { return *_ptr; }
      operator const PGSInfoDataSeq&() const { return *_ptr; }

      const PGSInfoDataSeq& in() const { return *_ptr; }
      PGSInfoDataSeq& inout() { return *_ptr; }
      PGSInfoDataSeq_ptr & out() {
        PGSInfoDataSeq::_release(_ptr);
        _ptr = (PGSInfoDataSeq *)NULL;
        return _ptr;
      }

      PGSInfoDataSeq* _retn() {
        PGSInfoDataSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (PGSInfoDataSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const PGSInfoDataSeq_var&);
      friend VISistream& _marshal_out(VISistream&, PGSInfoDataSeq_var&);

      PGSInfoData& operator[](::CORBA::ULong _index);
      const PGSInfoData& operator[](::CORBA::ULong _index) const;

    };
    class  PGSInfoDataSeq_out {
      private:
        PGSInfoDataSeq_ptr& _ptr;
        static PGSInfoDataSeq* _nil() { return (PGSInfoDataSeq*)NULL; }

        void operator=(const PGSInfoDataSeq_out&);
        void operator=(const PGSInfoDataSeq_var&);
      public:
        PGSInfoDataSeq_out(const PGSInfoDataSeq_out& _o) : _ptr(_o._ptr) {}
        PGSInfoDataSeq_out(PGSInfoDataSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        PGSInfoDataSeq_out(PGSInfoDataSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        PGSInfoDataSeq_out& operator=(PGSInfoDataSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator PGSInfoDataSeq_ptr&() { return _ptr; }
        PGSInfoDataSeq_ptr& ptr() { return _ptr; }
        PGSInfoDataSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::EaEqtLinkMappingStruct
    struct  EaEqtLinkMappingStruct {

      ::CORBA::String_var EQT_ID;
      ::CORBA::Long LINK_ID;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const EaEqtLinkMappingStruct&);
      friend VISistream& _marshal_out(VISistream&, EaEqtLinkMappingStruct&);

      friend VISostream& _marshal_in(VISostream& _strm, const EaEqtLinkMappingStruct* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EaEqtLinkMappingStruct*& _obj);

    };
    typedef EaEqtLinkMappingStruct * EaEqtLinkMappingStruct_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStruct;
    extern  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStruct_get();

     void _insert_into_any(::CORBA::Any& _a, const EaEqtLinkMappingStruct& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EaEqtLinkMappingStruct& _val);

    class  EaEqtLinkMappingStruct_out;

    class  EaEqtLinkMappingStruct_var {
      friend class EaEqtLinkMappingStruct_out;
    private:
      EaEqtLinkMappingStruct_ptr _ptr;
    public:
      EaEqtLinkMappingStruct_var() : _ptr((EaEqtLinkMappingStruct*)NULL) {}
      EaEqtLinkMappingStruct_var(EaEqtLinkMappingStruct *_p) : _ptr(_p) {}

      EaEqtLinkMappingStruct_var(const EaEqtLinkMappingStruct_var& _var) {
        _ptr = _var._ptr ? (new EaEqtLinkMappingStruct(*_var._ptr)) : (EaEqtLinkMappingStruct*)NULL;
      }

      virtual ~EaEqtLinkMappingStruct_var() { delete _ptr; }
      EaEqtLinkMappingStruct_var& operator=(EaEqtLinkMappingStruct* _p);
      EaEqtLinkMappingStruct_var& operator=(const EaEqtLinkMappingStruct_var& _var);
      operator EaEqtLinkMappingStruct*() const { return _ptr; }

      EaEqtLinkMappingStruct* operator->() { return _ptr; }
      const EaEqtLinkMappingStruct* operator->() const { return _ptr; }

      operator EaEqtLinkMappingStruct&() { return *_ptr; }
      operator const EaEqtLinkMappingStruct&() const { return *_ptr; }

      const EaEqtLinkMappingStruct& in() const { return *_ptr; }
      EaEqtLinkMappingStruct& inout() { return *_ptr; }
      EaEqtLinkMappingStruct_ptr& out() {
        delete _ptr;
        _ptr = (EaEqtLinkMappingStruct_ptr) NULL;
        return _ptr;
      }

      EaEqtLinkMappingStruct_ptr _retn() {
        EaEqtLinkMappingStruct_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (EaEqtLinkMappingStruct_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EaEqtLinkMappingStruct_var&);
      friend VISistream& _marshal_out(VISistream&, EaEqtLinkMappingStruct_var&);
    };
    class  EaEqtLinkMappingStruct_out {
      private:
        EaEqtLinkMappingStruct_ptr& _ptr;
        static EaEqtLinkMappingStruct* _nil() { return (EaEqtLinkMappingStruct*)NULL; }

        void operator=(const EaEqtLinkMappingStruct_out&);
        void operator=(const EaEqtLinkMappingStruct_var&);
      public:
        EaEqtLinkMappingStruct_out(const EaEqtLinkMappingStruct_out& _o) : _ptr(_o._ptr) {}
        EaEqtLinkMappingStruct_out(EaEqtLinkMappingStruct_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EaEqtLinkMappingStruct_out(EaEqtLinkMappingStruct_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EaEqtLinkMappingStruct_out& operator=(EaEqtLinkMappingStruct* _p) {
          _ptr = _p;
          return *this;
        }
        operator EaEqtLinkMappingStruct_ptr&() { return _ptr; }
        EaEqtLinkMappingStruct_ptr& ptr() { return _ptr; }
        EaEqtLinkMappingStruct* operator->() { return _ptr; }
    };
    class  EaEqtLinkMappingStructSeq;
    typedef EaEqtLinkMappingStructSeq* EaEqtLinkMappingStructSeq_ptr;

    class  EaEqtLinkMappingStructSeq : private VISResource {
    private:
      EaEqtLinkMappingStruct *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static EaEqtLinkMappingStruct *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(EaEqtLinkMappingStruct* _data);

      EaEqtLinkMappingStructSeq(::CORBA::ULong _max = 0);
      EaEqtLinkMappingStructSeq(::CORBA::ULong max, ::CORBA::ULong length,
                                EaEqtLinkMappingStruct *_data,
                                ::CORBA::Boolean release = (::CORBA::Boolean)0);
      EaEqtLinkMappingStructSeq(const EaEqtLinkMappingStructSeq&);
      virtual ~EaEqtLinkMappingStructSeq();

      EaEqtLinkMappingStructSeq& operator=(const EaEqtLinkMappingStructSeq&);
      EaEqtLinkMappingStructSeq& operator=(const EaEqtLinkMappingStructSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   EaEqtLinkMappingStruct *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      EaEqtLinkMappingStruct *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const EaEqtLinkMappingStruct* get_buffer() const;

      EaEqtLinkMappingStruct& operator[](::CORBA::ULong _index);
      const EaEqtLinkMappingStruct& operator[](::CORBA::ULong _index) const;

      static EaEqtLinkMappingStructSeq *_duplicate(EaEqtLinkMappingStructSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(EaEqtLinkMappingStructSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const EaEqtLinkMappingStructSeq&);
      friend VISistream& _marshal_out(VISistream&, EaEqtLinkMappingStructSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const EaEqtLinkMappingStructSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, EaEqtLinkMappingStructSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStructSeq;
    extern  ::CORBA::TypeCode_ptr _tc_EaEqtLinkMappingStructSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const EaEqtLinkMappingStructSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, EaEqtLinkMappingStructSeq& _val);
    class  EaEqtLinkMappingStructSeq_out;

    class  EaEqtLinkMappingStructSeq_var {
      friend class EaEqtLinkMappingStructSeq_out;
       private:
      EaEqtLinkMappingStructSeq *_ptr;
       public:
      EaEqtLinkMappingStructSeq_var() : _ptr((EaEqtLinkMappingStructSeq*)NULL) {}
      EaEqtLinkMappingStructSeq_var(EaEqtLinkMappingStructSeq *_p) : _ptr(_p) {}
      EaEqtLinkMappingStructSeq_var(const EaEqtLinkMappingStructSeq_var& _var) :_ptr(EaEqtLinkMappingStructSeq::_duplicate(_var._ptr)){}
      virtual ~EaEqtLinkMappingStructSeq_var() { EaEqtLinkMappingStructSeq::_release(_ptr); }
      EaEqtLinkMappingStructSeq_var& operator=(EaEqtLinkMappingStructSeq* _p) {
        EaEqtLinkMappingStructSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      EaEqtLinkMappingStructSeq_var& operator=(const EaEqtLinkMappingStructSeq_var& _var) {
        EaEqtLinkMappingStructSeq::_release(_ptr);
        _ptr = EaEqtLinkMappingStructSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator EaEqtLinkMappingStructSeq*() const { return _ptr; }

      EaEqtLinkMappingStructSeq* operator->() { return _ptr; }
      const EaEqtLinkMappingStructSeq* operator->() const { return _ptr; }

      operator EaEqtLinkMappingStructSeq&() { return *_ptr; }
      operator const EaEqtLinkMappingStructSeq&() const { return *_ptr; }

      const EaEqtLinkMappingStructSeq& in() const { return *_ptr; }
      EaEqtLinkMappingStructSeq& inout() { return *_ptr; }
      EaEqtLinkMappingStructSeq_ptr & out() {
        EaEqtLinkMappingStructSeq::_release(_ptr);
        _ptr = (EaEqtLinkMappingStructSeq *)NULL;
        return _ptr;
      }

      EaEqtLinkMappingStructSeq* _retn() {
        EaEqtLinkMappingStructSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (EaEqtLinkMappingStructSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const EaEqtLinkMappingStructSeq_var&);
      friend VISistream& _marshal_out(VISistream&, EaEqtLinkMappingStructSeq_var&);

      EaEqtLinkMappingStruct& operator[](::CORBA::ULong _index);
      const EaEqtLinkMappingStruct& operator[](::CORBA::ULong _index) const;

    };
    class  EaEqtLinkMappingStructSeq_out {
      private:
        EaEqtLinkMappingStructSeq_ptr& _ptr;
        static EaEqtLinkMappingStructSeq* _nil() { return (EaEqtLinkMappingStructSeq*)NULL; }

        void operator=(const EaEqtLinkMappingStructSeq_out&);
        void operator=(const EaEqtLinkMappingStructSeq_var&);
      public:
        EaEqtLinkMappingStructSeq_out(const EaEqtLinkMappingStructSeq_out& _o) : _ptr(_o._ptr) {}
        EaEqtLinkMappingStructSeq_out(EaEqtLinkMappingStructSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        EaEqtLinkMappingStructSeq_out(EaEqtLinkMappingStructSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        EaEqtLinkMappingStructSeq_out& operator=(EaEqtLinkMappingStructSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator EaEqtLinkMappingStructSeq_ptr&() { return _ptr; }
        EaEqtLinkMappingStructSeq_ptr& ptr() { return _ptr; }
        EaEqtLinkMappingStructSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::FusedLinkSpeed
    struct  FusedLinkSpeed {

      ::CORBA::Long linkID;
      ::CORBA::Float fusedSpeed;
      ::CORBA::LongLong timeStamp;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const FusedLinkSpeed&);
      friend VISistream& _marshal_out(VISistream&, FusedLinkSpeed&);

      friend VISostream& _marshal_in(VISostream& _strm, const FusedLinkSpeed* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, FusedLinkSpeed*& _obj);

    };
    typedef FusedLinkSpeed * FusedLinkSpeed_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeed;
    extern  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeed_get();

     void _insert_into_any(::CORBA::Any& _a, const FusedLinkSpeed& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, FusedLinkSpeed& _val);

    class  FusedLinkSpeed_var {
    private:
      FusedLinkSpeed_ptr _ptr;
    public:
      FusedLinkSpeed_var() : _ptr((FusedLinkSpeed*)NULL) {}
      FusedLinkSpeed_var(FusedLinkSpeed *_p) : _ptr(_p) {}

      FusedLinkSpeed_var(const FusedLinkSpeed_var& _var) {
        _ptr = _var._ptr ? (new FusedLinkSpeed(*_var._ptr)) : (FusedLinkSpeed*)NULL;
      }

      virtual ~FusedLinkSpeed_var() { delete _ptr; }
      FusedLinkSpeed_var& operator=(FusedLinkSpeed* _p);
      FusedLinkSpeed_var& operator=(const FusedLinkSpeed_var& _var);
      operator FusedLinkSpeed*() const { return _ptr; }

      FusedLinkSpeed* operator->() { return _ptr; }
      const FusedLinkSpeed* operator->() const { return _ptr; }

      operator FusedLinkSpeed&() { return *_ptr; }
      operator const FusedLinkSpeed&() const { return *_ptr; }

      const FusedLinkSpeed& in() const { return *_ptr; }
      FusedLinkSpeed& inout() { return *_ptr; }
      FusedLinkSpeed& out() { return *_ptr; }
      FusedLinkSpeed _retn() { return *_ptr; }
      friend VISostream& _marshal_in(VISostream&, const FusedLinkSpeed_var&);
      friend VISistream& _marshal_out(VISistream&, FusedLinkSpeed_var&);
    };
    typedef FusedLinkSpeed& FusedLinkSpeed_out;
    class  FusedLinkSpeedSeq;
    typedef FusedLinkSpeedSeq* FusedLinkSpeedSeq_ptr;

    class  FusedLinkSpeedSeq : private VISResource {
    private:
      FusedLinkSpeed *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static FusedLinkSpeed *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(FusedLinkSpeed* _data);

      FusedLinkSpeedSeq(::CORBA::ULong _max = 0);
      FusedLinkSpeedSeq(::CORBA::ULong max, ::CORBA::ULong length,
                        FusedLinkSpeed *_data,
                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
      FusedLinkSpeedSeq(const FusedLinkSpeedSeq&);
      virtual ~FusedLinkSpeedSeq();

      FusedLinkSpeedSeq& operator=(const FusedLinkSpeedSeq&);
      FusedLinkSpeedSeq& operator=(const FusedLinkSpeedSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   FusedLinkSpeed *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      FusedLinkSpeed *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const FusedLinkSpeed* get_buffer() const;

      FusedLinkSpeed& operator[](::CORBA::ULong _index);
      const FusedLinkSpeed& operator[](::CORBA::ULong _index) const;

      static FusedLinkSpeedSeq *_duplicate(FusedLinkSpeedSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(FusedLinkSpeedSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const FusedLinkSpeedSeq&);
      friend VISistream& _marshal_out(VISistream&, FusedLinkSpeedSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const FusedLinkSpeedSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, FusedLinkSpeedSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeedSeq;
    extern  ::CORBA::TypeCode_ptr _tc_FusedLinkSpeedSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const FusedLinkSpeedSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, FusedLinkSpeedSeq& _val);
    class  FusedLinkSpeedSeq_out;

    class  FusedLinkSpeedSeq_var {
      friend class FusedLinkSpeedSeq_out;
       private:
      FusedLinkSpeedSeq *_ptr;
       public:
      FusedLinkSpeedSeq_var() : _ptr((FusedLinkSpeedSeq*)NULL) {}
      FusedLinkSpeedSeq_var(FusedLinkSpeedSeq *_p) : _ptr(_p) {}
      FusedLinkSpeedSeq_var(const FusedLinkSpeedSeq_var& _var) :_ptr(FusedLinkSpeedSeq::_duplicate(_var._ptr)){}
      virtual ~FusedLinkSpeedSeq_var() { FusedLinkSpeedSeq::_release(_ptr); }
      FusedLinkSpeedSeq_var& operator=(FusedLinkSpeedSeq* _p) {
        FusedLinkSpeedSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      FusedLinkSpeedSeq_var& operator=(const FusedLinkSpeedSeq_var& _var) {
        FusedLinkSpeedSeq::_release(_ptr);
        _ptr = FusedLinkSpeedSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator FusedLinkSpeedSeq*() const { return _ptr; }

      FusedLinkSpeedSeq* operator->() { return _ptr; }
      const FusedLinkSpeedSeq* operator->() const { return _ptr; }

      operator FusedLinkSpeedSeq&() { return *_ptr; }
      operator const FusedLinkSpeedSeq&() const { return *_ptr; }

      const FusedLinkSpeedSeq& in() const { return *_ptr; }
      FusedLinkSpeedSeq& inout() { return *_ptr; }
      FusedLinkSpeedSeq_ptr & out() {
        FusedLinkSpeedSeq::_release(_ptr);
        _ptr = (FusedLinkSpeedSeq *)NULL;
        return _ptr;
      }

      FusedLinkSpeedSeq* _retn() {
        FusedLinkSpeedSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (FusedLinkSpeedSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const FusedLinkSpeedSeq_var&);
      friend VISistream& _marshal_out(VISistream&, FusedLinkSpeedSeq_var&);

      FusedLinkSpeed& operator[](::CORBA::ULong _index);
      const FusedLinkSpeed& operator[](::CORBA::ULong _index) const;

    };
    class  FusedLinkSpeedSeq_out {
      private:
        FusedLinkSpeedSeq_ptr& _ptr;
        static FusedLinkSpeedSeq* _nil() { return (FusedLinkSpeedSeq*)NULL; }

        void operator=(const FusedLinkSpeedSeq_out&);
        void operator=(const FusedLinkSpeedSeq_var&);
      public:
        FusedLinkSpeedSeq_out(const FusedLinkSpeedSeq_out& _o) : _ptr(_o._ptr) {}
        FusedLinkSpeedSeq_out(FusedLinkSpeedSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        FusedLinkSpeedSeq_out(FusedLinkSpeedSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        FusedLinkSpeedSeq_out& operator=(FusedLinkSpeedSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator FusedLinkSpeedSeq_ptr&() { return _ptr; }
        FusedLinkSpeedSeq_ptr& ptr() { return _ptr; }
        FusedLinkSpeedSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::TravelTime
    struct  TravelTime {

      ::CORBA::Long ODID;
      ::CORBA::Octet travelTimeValue;
      ::CORBA::Octet confidenceLevel;
      ::CORBA::Short measureType;
      ::CORBA::LongLong timeStamp;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const TravelTime&);
      friend VISistream& _marshal_out(VISistream&, TravelTime&);

      friend VISostream& _marshal_in(VISostream& _strm, const TravelTime* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, TravelTime*& _obj);

    };
    typedef TravelTime * TravelTime_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_TravelTime;
    extern  ::CORBA::TypeCode_ptr _tc_TravelTime_get();

     void _insert_into_any(::CORBA::Any& _a, const TravelTime& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TravelTime& _val);

    class  TravelTime_var {
    private:
      TravelTime_ptr _ptr;
    public:
      TravelTime_var() : _ptr((TravelTime*)NULL) {}
      TravelTime_var(TravelTime *_p) : _ptr(_p) {}

      TravelTime_var(const TravelTime_var& _var) {
        _ptr = _var._ptr ? (new TravelTime(*_var._ptr)) : (TravelTime*)NULL;
      }

      virtual ~TravelTime_var() { delete _ptr; }
      TravelTime_var& operator=(TravelTime* _p);
      TravelTime_var& operator=(const TravelTime_var& _var);
      operator TravelTime*() const { return _ptr; }

      TravelTime* operator->() { return _ptr; }
      const TravelTime* operator->() const { return _ptr; }

      operator TravelTime&() { return *_ptr; }
      operator const TravelTime&() const { return *_ptr; }

      const TravelTime& in() const { return *_ptr; }
      TravelTime& inout() { return *_ptr; }
      TravelTime& out() { return *_ptr; }
      TravelTime _retn() { return *_ptr; }
      friend VISostream& _marshal_in(VISostream&, const TravelTime_var&);
      friend VISistream& _marshal_out(VISistream&, TravelTime_var&);
    };
    typedef TravelTime& TravelTime_out;
    class  TravelTimeSeq;
    typedef TravelTimeSeq* TravelTimeSeq_ptr;

    class  TravelTimeSeq : private VISResource {
    private:
      TravelTime *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static TravelTime *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(TravelTime* _data);

      TravelTimeSeq(::CORBA::ULong _max = 0);
      TravelTimeSeq(::CORBA::ULong max, ::CORBA::ULong length,
                    TravelTime *_data,
                    ::CORBA::Boolean release = (::CORBA::Boolean)0);
      TravelTimeSeq(const TravelTimeSeq&);
      virtual ~TravelTimeSeq();

      TravelTimeSeq& operator=(const TravelTimeSeq&);
      TravelTimeSeq& operator=(const TravelTimeSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   TravelTime *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      TravelTime *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const TravelTime* get_buffer() const;

      TravelTime& operator[](::CORBA::ULong _index);
      const TravelTime& operator[](::CORBA::ULong _index) const;

      static TravelTimeSeq *_duplicate(TravelTimeSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(TravelTimeSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const TravelTimeSeq&);
      friend VISistream& _marshal_out(VISistream&, TravelTimeSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const TravelTimeSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, TravelTimeSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_TravelTimeSeq;
    extern  ::CORBA::TypeCode_ptr _tc_TravelTimeSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const TravelTimeSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TravelTimeSeq& _val);
    class  TravelTimeSeq_out;

    class  TravelTimeSeq_var {
      friend class TravelTimeSeq_out;
       private:
      TravelTimeSeq *_ptr;
       public:
      TravelTimeSeq_var() : _ptr((TravelTimeSeq*)NULL) {}
      TravelTimeSeq_var(TravelTimeSeq *_p) : _ptr(_p) {}
      TravelTimeSeq_var(const TravelTimeSeq_var& _var) :_ptr(TravelTimeSeq::_duplicate(_var._ptr)){}
      virtual ~TravelTimeSeq_var() { TravelTimeSeq::_release(_ptr); }
      TravelTimeSeq_var& operator=(TravelTimeSeq* _p) {
        TravelTimeSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      TravelTimeSeq_var& operator=(const TravelTimeSeq_var& _var) {
        TravelTimeSeq::_release(_ptr);
        _ptr = TravelTimeSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator TravelTimeSeq*() const { return _ptr; }

      TravelTimeSeq* operator->() { return _ptr; }
      const TravelTimeSeq* operator->() const { return _ptr; }

      operator TravelTimeSeq&() { return *_ptr; }
      operator const TravelTimeSeq&() const { return *_ptr; }

      const TravelTimeSeq& in() const { return *_ptr; }
      TravelTimeSeq& inout() { return *_ptr; }
      TravelTimeSeq_ptr & out() {
        TravelTimeSeq::_release(_ptr);
        _ptr = (TravelTimeSeq *)NULL;
        return _ptr;
      }

      TravelTimeSeq* _retn() {
        TravelTimeSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (TravelTimeSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const TravelTimeSeq_var&);
      friend VISistream& _marshal_out(VISistream&, TravelTimeSeq_var&);

      TravelTime& operator[](::CORBA::ULong _index);
      const TravelTime& operator[](::CORBA::ULong _index) const;

    };
    class  TravelTimeSeq_out {
      private:
        TravelTimeSeq_ptr& _ptr;
        static TravelTimeSeq* _nil() { return (TravelTimeSeq*)NULL; }

        void operator=(const TravelTimeSeq_out&);
        void operator=(const TravelTimeSeq_var&);
      public:
        TravelTimeSeq_out(const TravelTimeSeq_out& _o) : _ptr(_o._ptr) {}
        TravelTimeSeq_out(TravelTimeSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        TravelTimeSeq_out(TravelTimeSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        TravelTimeSeq_out& operator=(TravelTimeSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator TravelTimeSeq_ptr&() { return _ptr; }
        TravelTimeSeq_ptr& ptr() { return _ptr; }
        TravelTimeSeq* operator->() { return _ptr; }
    };
    // idl struct: itransport::ea::CMSInfo
    struct  CMSInfo {

      ::CORBA::String_var cmsID;
      ::CORBA::Long capacity;
      ::CORBA::Long avaiLots;
      ::CORBA::LongLong detTime;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const CMSInfo&);
      friend VISistream& _marshal_out(VISistream&, CMSInfo&);

      friend VISostream& _marshal_in(VISostream& _strm, const CMSInfo* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, CMSInfo*& _obj);

    };
    typedef CMSInfo * CMSInfo_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_CMSInfo;
    extern  ::CORBA::TypeCode_ptr _tc_CMSInfo_get();

     void _insert_into_any(::CORBA::Any& _a, const CMSInfo& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, CMSInfo& _val);

    class  CMSInfo_out;

    class  CMSInfo_var {
      friend class CMSInfo_out;
    private:
      CMSInfo_ptr _ptr;
    public:
      CMSInfo_var() : _ptr((CMSInfo*)NULL) {}
      CMSInfo_var(CMSInfo *_p) : _ptr(_p) {}

      CMSInfo_var(const CMSInfo_var& _var) {
        _ptr = _var._ptr ? (new CMSInfo(*_var._ptr)) : (CMSInfo*)NULL;
      }

      virtual ~CMSInfo_var() { delete _ptr; }
      CMSInfo_var& operator=(CMSInfo* _p);
      CMSInfo_var& operator=(const CMSInfo_var& _var);
      operator CMSInfo*() const { return _ptr; }

      CMSInfo* operator->() { return _ptr; }
      const CMSInfo* operator->() const { return _ptr; }

      operator CMSInfo&() { return *_ptr; }
      operator const CMSInfo&() const { return *_ptr; }

      const CMSInfo& in() const { return *_ptr; }
      CMSInfo& inout() { return *_ptr; }
      CMSInfo_ptr& out() {
        delete _ptr;
        _ptr = (CMSInfo_ptr) NULL;
        return _ptr;
      }

      CMSInfo_ptr _retn() {
        CMSInfo_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (CMSInfo_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const CMSInfo_var&);
      friend VISistream& _marshal_out(VISistream&, CMSInfo_var&);
    };
    class  CMSInfo_out {
      private:
        CMSInfo_ptr& _ptr;
        static CMSInfo* _nil() { return (CMSInfo*)NULL; }

        void operator=(const CMSInfo_out&);
        void operator=(const CMSInfo_var&);
      public:
        CMSInfo_out(const CMSInfo_out& _o) : _ptr(_o._ptr) {}
        CMSInfo_out(CMSInfo_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        CMSInfo_out(CMSInfo_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        CMSInfo_out& operator=(CMSInfo* _p) {
          _ptr = _p;
          return *this;
        }
        operator CMSInfo_ptr&() { return _ptr; }
        CMSInfo_ptr& ptr() { return _ptr; }
        CMSInfo* operator->() { return _ptr; }
    };
    class  CMSInfoSeq;
    typedef CMSInfoSeq* CMSInfoSeq_ptr;

    class  CMSInfoSeq : private VISResource {
    private:
      CMSInfo *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static CMSInfo *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(CMSInfo* _data);

      CMSInfoSeq(::CORBA::ULong _max = 0);
      CMSInfoSeq(::CORBA::ULong max, ::CORBA::ULong length, CMSInfo *_data,
                 ::CORBA::Boolean release = (::CORBA::Boolean)0);
      CMSInfoSeq(const CMSInfoSeq&);
      virtual ~CMSInfoSeq();

      CMSInfoSeq& operator=(const CMSInfoSeq&);
      CMSInfoSeq& operator=(const CMSInfoSeq* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len, CMSInfo *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      CMSInfo *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const CMSInfo* get_buffer() const;

      CMSInfo& operator[](::CORBA::ULong _index);
      const CMSInfo& operator[](::CORBA::ULong _index) const;

      static CMSInfoSeq *_duplicate(CMSInfoSeq* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(CMSInfoSeq *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const CMSInfoSeq&);
      friend VISistream& _marshal_out(VISistream&, CMSInfoSeq&);

      friend VISostream& _marshal_in(VISostream& _strm, const CMSInfoSeq* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, CMSInfoSeq_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_CMSInfoSeq;
    extern  ::CORBA::TypeCode_ptr _tc_CMSInfoSeq_get();

     void _insert_into_any(::CORBA::Any& _a, const CMSInfoSeq& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, CMSInfoSeq& _val);
    class  CMSInfoSeq_out;

    class  CMSInfoSeq_var {
      friend class CMSInfoSeq_out;
       private:
      CMSInfoSeq *_ptr;
       public:
      CMSInfoSeq_var() : _ptr((CMSInfoSeq*)NULL) {}
      CMSInfoSeq_var(CMSInfoSeq *_p) : _ptr(_p) {}
      CMSInfoSeq_var(const CMSInfoSeq_var& _var) :_ptr(CMSInfoSeq::_duplicate(_var._ptr)){}
      virtual ~CMSInfoSeq_var() { CMSInfoSeq::_release(_ptr); }
      CMSInfoSeq_var& operator=(CMSInfoSeq* _p) {
        CMSInfoSeq::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      CMSInfoSeq_var& operator=(const CMSInfoSeq_var& _var) {
        CMSInfoSeq::_release(_ptr);
        _ptr = CMSInfoSeq::_duplicate(_var._ptr);
        return *this;
      }
      operator CMSInfoSeq*() const { return _ptr; }

      CMSInfoSeq* operator->() { return _ptr; }
      const CMSInfoSeq* operator->() const { return _ptr; }

      operator CMSInfoSeq&() { return *_ptr; }
      operator const CMSInfoSeq&() const { return *_ptr; }

      const CMSInfoSeq& in() const { return *_ptr; }
      CMSInfoSeq& inout() { return *_ptr; }
      CMSInfoSeq_ptr & out() {
        CMSInfoSeq::_release(_ptr);
        _ptr = (CMSInfoSeq *)NULL;
        return _ptr;
      }

      CMSInfoSeq* _retn() {
        CMSInfoSeq* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (CMSInfoSeq *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const CMSInfoSeq_var&);
      friend VISistream& _marshal_out(VISistream&, CMSInfoSeq_var&);

      CMSInfo& operator[](::CORBA::ULong _index);
      const CMSInfo& operator[](::CORBA::ULong _index) const;

    };
    class  CMSInfoSeq_out {
      private:
        CMSInfoSeq_ptr& _ptr;
        static CMSInfoSeq* _nil() { return (CMSInfoSeq*)NULL; }

        void operator=(const CMSInfoSeq_out&);
        void operator=(const CMSInfoSeq_var&);
      public:
        CMSInfoSeq_out(const CMSInfoSeq_out& _o) : _ptr(_o._ptr) {}
        CMSInfoSeq_out(CMSInfoSeq_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        CMSInfoSeq_out(CMSInfoSeq_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        CMSInfoSeq_out& operator=(CMSInfoSeq* _p) {
          _ptr = _p;
          return *this;
        }
        operator CMSInfoSeq_ptr&() { return _ptr; }
        CMSInfoSeq_ptr& ptr() { return _ptr; }
        CMSInfoSeq* operator->() { return _ptr; }
    };

    // declare marshal operations
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasure& v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasure& v);
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasure* v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasure*& v);
    void _insert_into_any(::CORBA::Any& a, const EATrafficMeasure& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EATrafficMeasure& v);
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasure_var& v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasure_var& v);
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasureSeq& v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasureSeq& v);
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasureSeq* v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasureSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const EATrafficMeasureSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EATrafficMeasureSeq& v);
    VISostream& _marshal_in(VISostream& s, const EATrafficMeasureSeq_var& v);
    VISistream& _marshal_out(VISistream& s, EATrafficMeasureSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedData& v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedData& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedData* v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedData*& v);
    void _insert_into_any(::CORBA::Any& a, const EAAdjustedSpeedData& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EAAdjustedSpeedData& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedData_var& v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedData_var& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedDataSeq& v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedDataSeq* v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedDataSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const EAAdjustedSpeedDataSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EAAdjustedSpeedDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const EAAdjustedSpeedDataSeq_var& v);
    VISistream& _marshal_out(VISistream& s, EAAdjustedSpeedDataSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeData& v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeData& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeData* v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeData*& v);
    void _insert_into_any(::CORBA::Any& a, const EATravelTimeData& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EATravelTimeData& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeData_var& v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeData_var& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeDataSeq& v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeDataSeq* v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeDataSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const EATravelTimeDataSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EATravelTimeDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const EATravelTimeDataSeq_var& v);
    VISistream& _marshal_out(VISistream& s, EATravelTimeDataSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoData& v);
    VISistream& _marshal_out(VISistream& s, PGSInfoData& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoData* v);
    VISistream& _marshal_out(VISistream& s, PGSInfoData*& v);
    void _insert_into_any(::CORBA::Any& a, const PGSInfoData& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PGSInfoData& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoData_var& v);
    VISistream& _marshal_out(VISistream& s, PGSInfoData_var& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoDataSeq& v);
    VISistream& _marshal_out(VISistream& s, PGSInfoDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoDataSeq* v);
    VISistream& _marshal_out(VISistream& s, PGSInfoDataSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const PGSInfoDataSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PGSInfoDataSeq& v);
    VISostream& _marshal_in(VISostream& s, const PGSInfoDataSeq_var& v);
    VISistream& _marshal_out(VISistream& s, PGSInfoDataSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStruct& v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStruct& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStruct* v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStruct*& v);
    void _insert_into_any(::CORBA::Any& a, const EaEqtLinkMappingStruct& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EaEqtLinkMappingStruct& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStruct_var& v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStruct_var& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStructSeq& v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStructSeq& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStructSeq* v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStructSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const EaEqtLinkMappingStructSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, EaEqtLinkMappingStructSeq& v);
    VISostream& _marshal_in(VISostream& s, const EaEqtLinkMappingStructSeq_var& v);
    VISistream& _marshal_out(VISistream& s, EaEqtLinkMappingStructSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeed& v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeed& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeed* v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeed*& v);
    void _insert_into_any(::CORBA::Any& a, const FusedLinkSpeed& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, FusedLinkSpeed& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeed_var& v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeed_var& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeedSeq& v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeedSeq& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeedSeq* v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeedSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const FusedLinkSpeedSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, FusedLinkSpeedSeq& v);
    VISostream& _marshal_in(VISostream& s, const FusedLinkSpeedSeq_var& v);
    VISistream& _marshal_out(VISistream& s, FusedLinkSpeedSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const TravelTime& v);
    VISistream& _marshal_out(VISistream& s, TravelTime& v);
    VISostream& _marshal_in(VISostream& s, const TravelTime* v);
    VISistream& _marshal_out(VISistream& s, TravelTime*& v);
    void _insert_into_any(::CORBA::Any& a, const TravelTime& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TravelTime& v);
    VISostream& _marshal_in(VISostream& s, const TravelTime_var& v);
    VISistream& _marshal_out(VISistream& s, TravelTime_var& v);
    VISostream& _marshal_in(VISostream& s, const TravelTimeSeq& v);
    VISistream& _marshal_out(VISistream& s, TravelTimeSeq& v);
    VISostream& _marshal_in(VISostream& s, const TravelTimeSeq* v);
    VISistream& _marshal_out(VISistream& s, TravelTimeSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const TravelTimeSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TravelTimeSeq& v);
    VISostream& _marshal_in(VISostream& s, const TravelTimeSeq_var& v);
    VISistream& _marshal_out(VISistream& s, TravelTimeSeq_var& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfo& v);
    VISistream& _marshal_out(VISistream& s, CMSInfo& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfo* v);
    VISistream& _marshal_out(VISistream& s, CMSInfo*& v);
    void _insert_into_any(::CORBA::Any& a, const CMSInfo& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, CMSInfo& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfo_var& v);
    VISistream& _marshal_out(VISistream& s, CMSInfo_var& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfoSeq& v);
    VISistream& _marshal_out(VISistream& s, CMSInfoSeq& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfoSeq* v);
    VISistream& _marshal_out(VISistream& s, CMSInfoSeq_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const CMSInfoSeq& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, CMSInfoSeq& v);
    VISostream& _marshal_in(VISostream& s, const CMSInfoSeq_var& v);
    VISistream& _marshal_out(VISistream& s, CMSInfoSeq_var& v);
    // end of marshal operations decl.
  }
}

inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStructSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStructSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStructSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStruct* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EAAdjustedSpeedData& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeData_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTimeSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTime*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeDataSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::CMSInfoSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedData_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeDataSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::PGSInfoData& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfoSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedData& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasure_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::PGSInfoDataSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EaEqtLinkMappingStructSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EaEqtLinkMappingStruct& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTime& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeedSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedDataSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeed* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStruct& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoDataSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeed_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EATravelTimeData& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoData_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoData* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStruct_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTimeSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedData_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeDataSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::FusedLinkSpeed& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTime* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasure* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeed& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTimeSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedDataSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStruct& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EaEqtLinkMappingStructSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EaEqtLinkMappingStruct& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeedSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::TravelTime& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfoSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfo* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EATrafficMeasure& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoDataSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::CMSInfoSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasure_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedDataSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasureSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTimeSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedDataSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::TravelTimeSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeed& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::CMSInfo& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::CMSInfo& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoData& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasureSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasureSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasure& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EAAdjustedSpeedDataSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeedSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfoSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeed_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeData*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeDataSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeData* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStructSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoData& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasureSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedDataSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfo*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTime_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EaEqtLinkMappingStructSeq* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStruct_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeDataSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeData_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTimeSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EATrafficMeasureSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTime_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::TravelTimeSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EATravelTimeDataSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasureSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedData* v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::TravelTime& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasure& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfoSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStruct*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfoSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfoSeq_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::PGSInfoDataSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfo_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::TravelTimeSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::FusedLinkSpeedSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::FusedLinkSpeed& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeed*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoDataSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EATrafficMeasureSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeedSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfo& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedData*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATravelTimeData& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoDataSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::TravelTime& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EATravelTimeData& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EAAdjustedSpeedDataSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATrafficMeasureSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoDataSeq_var& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EaEqtLinkMappingStructSeq& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EAAdjustedSpeedData& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EAAdjustedSpeedDataSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::CMSInfo_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EATrafficMeasure& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::PGSInfoData_var& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::CMSInfo& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::EAAdjustedSpeedData& v) {
  itransport::ea::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::EATravelTimeDataSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::FusedLinkSpeedSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::PGSInfoData& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoData*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ea::FusedLinkSpeedSeq& v) {
  return itransport::ea::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::PGSInfoDataSeq_ptr& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ea::EATrafficMeasure*& v) {
  return itransport::ea::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeDataSeq& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ea::EATravelTimeData& v) {
  return itransport::ea::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ea::FusedLinkSpeedSeq& v) {
  itransport::ea::_insert_into_any(a, v);
}

#include "vpost.h"
#endif // __itransportIDL_ea_idl___client
