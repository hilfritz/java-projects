/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __ifm_simIDL_idl___client
#define __ifm_simIDL_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_
#ifndef __itransportIDL_idl___client
# include "itransportIDL_c.h"
#endif

namespace itransport {
}
namespace itransport {
  namespace sim {
    class  SIMIRList;
    typedef SIMIRList* SIMIRList_ptr;

    class  SIMIRList : private VISResource {
    private:
      structSIMIR *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static structSIMIR *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(structSIMIR* _data);

      SIMIRList(::CORBA::ULong _max = 0);
      SIMIRList(::CORBA::ULong max, ::CORBA::ULong length, structSIMIR *_data,
                ::CORBA::Boolean release = (::CORBA::Boolean)0);
      SIMIRList(const SIMIRList&);
      virtual ~SIMIRList();

      SIMIRList& operator=(const SIMIRList&);
      SIMIRList& operator=(const SIMIRList* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   structSIMIR *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      structSIMIR *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const structSIMIR* get_buffer() const;

      structSIMIR& operator[](::CORBA::ULong _index);
      const structSIMIR& operator[](::CORBA::ULong _index) const;

      static SIMIRList *_duplicate(SIMIRList* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(SIMIRList *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const SIMIRList&);
      friend VISistream& _marshal_out(VISistream&, SIMIRList&);

      friend VISostream& _marshal_in(VISostream& _strm, const SIMIRList* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, SIMIRList_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_SIMIRList;
    extern  ::CORBA::TypeCode_ptr _tc_SIMIRList_get();

     void _insert_into_any(::CORBA::Any& _a, const SIMIRList& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SIMIRList& _val);
    class  SIMIRList_out;

    class  SIMIRList_var {
      friend class SIMIRList_out;
       private:
      SIMIRList *_ptr;
       public:
      SIMIRList_var() : _ptr((SIMIRList*)NULL) {}
      SIMIRList_var(SIMIRList *_p) : _ptr(_p) {}
      SIMIRList_var(const SIMIRList_var& _var) :_ptr(SIMIRList::_duplicate(_var._ptr)){}
      virtual ~SIMIRList_var() { SIMIRList::_release(_ptr); }
      SIMIRList_var& operator=(SIMIRList* _p) {
        SIMIRList::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      SIMIRList_var& operator=(const SIMIRList_var& _var) {
        SIMIRList::_release(_ptr);
        _ptr = SIMIRList::_duplicate(_var._ptr);
        return *this;
      }
      operator SIMIRList*() const { return _ptr; }

      SIMIRList* operator->() { return _ptr; }
      const SIMIRList* operator->() const { return _ptr; }

      operator SIMIRList&() { return *_ptr; }
      operator const SIMIRList&() const { return *_ptr; }

      const SIMIRList& in() const { return *_ptr; }
      SIMIRList& inout() { return *_ptr; }
      SIMIRList_ptr & out() {
        SIMIRList::_release(_ptr);
        _ptr = (SIMIRList *)NULL;
        return _ptr;
      }

      SIMIRList* _retn() {
        SIMIRList* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (SIMIRList *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const SIMIRList_var&);
      friend VISistream& _marshal_out(VISistream&, SIMIRList_var&);

      structSIMIR& operator[](::CORBA::ULong _index);
      const structSIMIR& operator[](::CORBA::ULong _index) const;

    };
    class  SIMIRList_out {
      private:
        SIMIRList_ptr& _ptr;
        static SIMIRList* _nil() { return (SIMIRList*)NULL; }

        void operator=(const SIMIRList_out&);
        void operator=(const SIMIRList_var&);
      public:
        SIMIRList_out(const SIMIRList_out& _o) : _ptr(_o._ptr) {}
        SIMIRList_out(SIMIRList_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        SIMIRList_out(SIMIRList_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        SIMIRList_out& operator=(SIMIRList* _p) {
          _ptr = _p;
          return *this;
        }
        operator SIMIRList_ptr&() { return _ptr; }
        SIMIRList_ptr& ptr() { return _ptr; }
        SIMIRList* operator->() { return _ptr; }
    };
    // idl struct: itransport::sim::structSIMIRIP
    struct  structSIMIRIP {

      ::CORBA::Long ir_id;
      IPCmdList ifm_ip;
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG
      friend VISostream& _marshal_in(VISostream&, const structSIMIRIP&);
      friend VISistream& _marshal_out(VISistream&, structSIMIRIP&);

      friend VISostream& _marshal_in(VISostream& _strm, const structSIMIRIP* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, structSIMIRIP*& _obj);

    };
    typedef structSIMIRIP * structSIMIRIP_ptr;

    extern  ::CORBA::TypeCode_ptr _tc_structSIMIRIP;
    extern  ::CORBA::TypeCode_ptr _tc_structSIMIRIP_get();

     void _insert_into_any(::CORBA::Any& _a, const structSIMIRIP& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structSIMIRIP& _val);

    class  structSIMIRIP_out;

    class  structSIMIRIP_var {
      friend class structSIMIRIP_out;
    private:
      structSIMIRIP_ptr _ptr;
    public:
      structSIMIRIP_var() : _ptr((structSIMIRIP*)NULL) {}
      structSIMIRIP_var(structSIMIRIP *_p) : _ptr(_p) {}

      structSIMIRIP_var(const structSIMIRIP_var& _var) {
        _ptr = _var._ptr ? (new structSIMIRIP(*_var._ptr)) : (structSIMIRIP*)NULL;
      }

      virtual ~structSIMIRIP_var() { delete _ptr; }
      structSIMIRIP_var& operator=(structSIMIRIP* _p);
      structSIMIRIP_var& operator=(const structSIMIRIP_var& _var);
      operator structSIMIRIP*() const { return _ptr; }

      structSIMIRIP* operator->() { return _ptr; }
      const structSIMIRIP* operator->() const { return _ptr; }

      operator structSIMIRIP&() { return *_ptr; }
      operator const structSIMIRIP&() const { return *_ptr; }

      const structSIMIRIP& in() const { return *_ptr; }
      structSIMIRIP& inout() { return *_ptr; }
      structSIMIRIP_ptr& out() {
        delete _ptr;
        _ptr = (structSIMIRIP_ptr) NULL;
        return _ptr;
      }

      structSIMIRIP_ptr _retn() {
        structSIMIRIP_ptr temp_ptr;
        temp_ptr = _ptr;
        _ptr = (structSIMIRIP_ptr) NULL;
        return temp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const structSIMIRIP_var&);
      friend VISistream& _marshal_out(VISistream&, structSIMIRIP_var&);
    };
    class  structSIMIRIP_out {
      private:
        structSIMIRIP_ptr& _ptr;
        static structSIMIRIP* _nil() { return (structSIMIRIP*)NULL; }

        void operator=(const structSIMIRIP_out&);
        void operator=(const structSIMIRIP_var&);
      public:
        structSIMIRIP_out(const structSIMIRIP_out& _o) : _ptr(_o._ptr) {}
        structSIMIRIP_out(structSIMIRIP_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        structSIMIRIP_out(structSIMIRIP_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        structSIMIRIP_out& operator=(structSIMIRIP* _p) {
          _ptr = _p;
          return *this;
        }
        operator structSIMIRIP_ptr&() { return _ptr; }
        structSIMIRIP_ptr& ptr() { return _ptr; }
        structSIMIRIP* operator->() { return _ptr; }
    };
    class  SIMIRIPList;
    typedef SIMIRIPList* SIMIRIPList_ptr;

    class  SIMIRIPList : private VISResource {
    private:
      structSIMIRIP *_contents;
      ::CORBA::ULong _count;
      ::CORBA::ULong _num_allocated;
      ::CORBA::Boolean _release_flag;

    public:
      #if defined(MSVCNEWDLL_BUG)
        void *operator new(size_t ts);
        void *operator new(size_t ts, char*, int) {return operator new(ts);}
        void operator delete(void *p);
      #endif // MSVCNEWDLL_BUG

      static structSIMIRIP *allocbuf(::CORBA::ULong _nelems);
      static void freebuf(structSIMIRIP* _data);

      SIMIRIPList(::CORBA::ULong _max = 0);
      SIMIRIPList(::CORBA::ULong max, ::CORBA::ULong length,
                  structSIMIRIP *_data,
                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
      SIMIRIPList(const SIMIRIPList&);
      virtual ~SIMIRIPList();

      SIMIRIPList& operator=(const SIMIRIPList&);
      SIMIRIPList& operator=(const SIMIRIPList* _obj) {
        assert(_obj);
        return operator=(*_obj);
      }

      ::CORBA::ULong maximum() const { return _num_allocated; }

      void length(::CORBA::ULong _len);
      ::CORBA::ULong length() const { return _count; }

      void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                   structSIMIRIP *_data,
                   ::CORBA::Boolean _release = (::CORBA::Boolean)0);

      ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

      structSIMIRIP *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
      const structSIMIRIP* get_buffer() const;

      structSIMIRIP& operator[](::CORBA::ULong _index);
      const structSIMIRIP& operator[](::CORBA::ULong _index) const;

      static SIMIRIPList *_duplicate(SIMIRIPList* _ptr) {
        if (_ptr) _ptr->_ref();
        return _ptr;
      }

      static void _release(SIMIRIPList *_ptr) {
        if (_ptr && (_ptr->_deref() == 0L)) 
          delete _ptr;
      }

      friend VISostream& _marshal_in(VISostream&, const SIMIRIPList&);
      friend VISistream& _marshal_out(VISistream&, SIMIRIPList&);

      friend VISostream& _marshal_in(VISostream& _strm, const SIMIRIPList* _obj);
      friend VISistream& _marshal_out(VISistream& _strm, SIMIRIPList_ptr& _obj);

    };

    extern  ::CORBA::TypeCode_ptr _tc_SIMIRIPList;
    extern  ::CORBA::TypeCode_ptr _tc_SIMIRIPList_get();

     void _insert_into_any(::CORBA::Any& _a, const SIMIRIPList& _val);
     ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SIMIRIPList& _val);
    class  SIMIRIPList_out;

    class  SIMIRIPList_var {
      friend class SIMIRIPList_out;
       private:
      SIMIRIPList *_ptr;
       public:
      SIMIRIPList_var() : _ptr((SIMIRIPList*)NULL) {}
      SIMIRIPList_var(SIMIRIPList *_p) : _ptr(_p) {}
      SIMIRIPList_var(const SIMIRIPList_var& _var) :_ptr(SIMIRIPList::_duplicate(_var._ptr)){}
      virtual ~SIMIRIPList_var() { SIMIRIPList::_release(_ptr); }
      SIMIRIPList_var& operator=(SIMIRIPList* _p) {
        SIMIRIPList::_release(_ptr);
        _ptr = _p;
        return *this;
      }

      SIMIRIPList_var& operator=(const SIMIRIPList_var& _var) {
        SIMIRIPList::_release(_ptr);
        _ptr = SIMIRIPList::_duplicate(_var._ptr);
        return *this;
      }
      operator SIMIRIPList*() const { return _ptr; }

      SIMIRIPList* operator->() { return _ptr; }
      const SIMIRIPList* operator->() const { return _ptr; }

      operator SIMIRIPList&() { return *_ptr; }
      operator const SIMIRIPList&() const { return *_ptr; }

      const SIMIRIPList& in() const { return *_ptr; }
      SIMIRIPList& inout() { return *_ptr; }
      SIMIRIPList_ptr & out() {
        SIMIRIPList::_release(_ptr);
        _ptr = (SIMIRIPList *)NULL;
        return _ptr;
      }

      SIMIRIPList* _retn() {
        SIMIRIPList* _tmp_ptr;
        _tmp_ptr = _ptr;
        _ptr = (SIMIRIPList *)NULL;
        return _tmp_ptr;
      }
      friend VISostream& _marshal_in(VISostream&, const SIMIRIPList_var&);
      friend VISistream& _marshal_out(VISistream&, SIMIRIPList_var&);

      structSIMIRIP& operator[](::CORBA::ULong _index);
      const structSIMIRIP& operator[](::CORBA::ULong _index) const;

    };
    class  SIMIRIPList_out {
      private:
        SIMIRIPList_ptr& _ptr;
        static SIMIRIPList* _nil() { return (SIMIRIPList*)NULL; }

        void operator=(const SIMIRIPList_out&);
        void operator=(const SIMIRIPList_var&);
      public:
        SIMIRIPList_out(const SIMIRIPList_out& _o) : _ptr(_o._ptr) {}
        SIMIRIPList_out(SIMIRIPList_ptr& _p) : _ptr(_p) {
          _ptr = _nil();
        }
        SIMIRIPList_out(SIMIRIPList_var& _v) : _ptr(_v._ptr) {
          _v = _nil();
        }
        SIMIRIPList_out& operator=(SIMIRIPList* _p) {
          _ptr = _p;
          return *this;
        }
        operator SIMIRIPList_ptr&() { return _ptr; }
        SIMIRIPList_ptr& ptr() { return _ptr; }
        SIMIRIPList* operator->() { return _ptr; }
    };

    // declare marshal operations
    VISostream& _marshal_in(VISostream& s, const SIMIRList& v);
    VISistream& _marshal_out(VISistream& s, SIMIRList& v);
    VISostream& _marshal_in(VISostream& s, const SIMIRList* v);
    VISistream& _marshal_out(VISistream& s, SIMIRList_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const SIMIRList& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIMIRList& v);
    VISostream& _marshal_in(VISostream& s, const SIMIRList_var& v);
    VISistream& _marshal_out(VISistream& s, SIMIRList_var& v);
    VISostream& _marshal_in(VISostream& s, const structSIMIRIP& v);
    VISistream& _marshal_out(VISistream& s, structSIMIRIP& v);
    VISostream& _marshal_in(VISostream& s, const structSIMIRIP* v);
    VISistream& _marshal_out(VISistream& s, structSIMIRIP*& v);
    void _insert_into_any(::CORBA::Any& a, const structSIMIRIP& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structSIMIRIP& v);
    VISostream& _marshal_in(VISostream& s, const structSIMIRIP_var& v);
    VISistream& _marshal_out(VISistream& s, structSIMIRIP_var& v);
    VISostream& _marshal_in(VISostream& s, const SIMIRIPList& v);
    VISistream& _marshal_out(VISistream& s, SIMIRIPList& v);
    VISostream& _marshal_in(VISostream& s, const SIMIRIPList* v);
    VISistream& _marshal_out(VISistream& s, SIMIRIPList_ptr& v);
    void _insert_into_any(::CORBA::Any& a, const SIMIRIPList& v);
    ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIMIRIPList& v);
    VISostream& _marshal_in(VISostream& s, const SIMIRIPList_var& v);
    VISistream& _marshal_out(VISistream& s, SIMIRIPList_var& v);
    // end of marshal operations decl.
  }
}
namespace itransport {
  namespace sim {
    namespace corba {
      #ifndef itransport_sim_corba_IFM_SIM_var_
      #define itransport_sim_corba_IFM_SIM_var_

      class  IFM_SIM;

      typedef IFM_SIM* IFM_SIM_ptr;
      typedef IFM_SIM_ptr IFM_SIMRef;
      // forward declare stream opeartions 
       VISistream& _marshal_out(VISistream&, IFM_SIM_ptr&);
       VISostream& _marshal_in(VISostream&, const IFM_SIM_ptr);
       ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, IFM_SIM_ptr&);
       void _insert_into_any(::CORBA::Any&, const IFM_SIM_ptr);
      class  IFM_SIM_out;

      class  IFM_SIM_var : public ::CORBA::_var {
      friend class IFM_SIM_out;
       private:
        IFM_SIM_ptr _ptr;

       public:
        IFM_SIM_var();
        IFM_SIM_var(IFM_SIM_ptr);
        IFM_SIM_var(const IFM_SIM_var &);
        virtual ~IFM_SIM_var();

        static IFM_SIM_ptr _duplicate(IFM_SIM_ptr);
        static void _release(IFM_SIM_ptr);

        IFM_SIM_var& operator=(const IFM_SIM_var& _var);
        IFM_SIM_var& operator=(IFM_SIM_ptr);

        operator IFM_SIM*() const { return _ptr; }
        IFM_SIM* operator->() const { return _ptr; }

        IFM_SIM_ptr in() const { return _ptr; }
        IFM_SIM_ptr& inout() { return _ptr; }
        IFM_SIM_ptr& out();
        IFM_SIM_ptr _retn();

        friend VISostream& _marshal_in(VISostream&, const IFM_SIM_var&);
        friend VISistream& _marshal_out(VISistream&, IFM_SIM_var&);

        friend void _insert_into_any(::CORBA::Any&, const IFM_SIM_var&);
        friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, IFM_SIM_var&);
      };
      class  IFM_SIM_out {
        private:
          IFM_SIM_ptr& _ptr;
          static IFM_SIM* _nil() { return (IFM_SIM*)NULL; }

          void operator=(const IFM_SIM_out&);
          void operator=(const IFM_SIM_var&);
        public:
          IFM_SIM_out(const IFM_SIM_out& _o) : _ptr(_o._ptr) {}
          IFM_SIM_out(IFM_SIM_ptr& _p) : _ptr(_p) {
            _ptr = _nil();
          }
          IFM_SIM_out(IFM_SIM_var& _v) : _ptr(_v._ptr) {
            _v = _nil();
          }
          IFM_SIM_out& operator=(IFM_SIM* _p) {
            _ptr = _p;
            return *this;
          }
          operator IFM_SIM_ptr&() { return _ptr; }
          IFM_SIM_ptr& ptr() { return _ptr; }
          IFM_SIM* operator->() { return _ptr; }
      };
      extern  ::CORBA::TypeCode_ptr _tc_IFM_SIM;
      extern  ::CORBA::TypeCode_ptr _tc_IFM_SIM_get();

      #endif // itransport_sim_corba_IFM_SIM_var_

      // idl interface: itransport::sim::corba::IFM_SIM
      class  IFM_SIM : public virtual CORBA_Object {
       private:
        static const ::CORBA::TypeInfo _class_info;
        void operator=(const IFM_SIM&) {}

        protected:
        IFM_SIM();
        IFM_SIM(const IFM_SIM& ref);

       public:
        typedef IFM_SIM_ptr _ptr_type;
        typedef IFM_SIM_var _var_type;

        virtual ~IFM_SIM();
        static  const ::CORBA::TypeInfo *_desc();
        virtual const ::CORBA::TypeInfo *_type_info() const;
        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
        static ::CORBA::Object*_factory();
        IFM_SIM_ptr _this();
        static IFM_SIM_ptr _duplicate(IFM_SIM_ptr _obj) {
          if (_obj) _obj->_ref();
          return _obj;
        }
        static IFM_SIM_ptr _nil() { return (IFM_SIM_ptr)NULL; }
        static IFM_SIM_ptr _narrow(::CORBA::Object* _obj);
        static IFM_SIM_ptr _clone(IFM_SIM_ptr _obj) {
          ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
          #if defined(_HPCC_BUG)
            return _narrow(_obj_var.operator ::CORBA::Object_ptr());
          #else
            return _narrow(_obj_var);
          #endif  // _HPCC_BUG
        }
        static IFM_SIM_ptr _bind(const char *_object_name = (const char*)NULL,
                                 const char *_host_name = (const char*)NULL,
                                 const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                 ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        static IFM_SIM_ptr _bind(const char *_poa_name,
                                 const ::CORBA::OctetSequence& _id,
                                 const char *_host_name = (const char*)NULL,
                                 const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                 ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        virtual ::CORBA::Boolean IS_SIMRequest(::CORBA::Long _req_id,
                                               const char* _req_type,
                                               ::CORBA::LongLong _start_time,
                                               ::CORBA::Long _duration,
                                               ::CORBA::Long _Range_length,
                                               const char* _linkid_list,
                                               const char* _irlength_list,
                                               const char* _disttoupnode_list,
                                               const char* _zoneid_list,
                                               const structSIMIR& _inc,
                                               const IPCmdList& _ifm_ip);
        virtual ::CORBA::Boolean IS_MSIMRequest(::CORBA::Long _req_id,
                                                const char* _req_type,
                                                ::CORBA::LongLong _start_time,
                                                ::CORBA::Long _duration,
                                                ::CORBA::Long _Range_length,
                                                const char* _linkid_list,
                                                const char* _irlength_list,
                                                const char* _disttoupnode_list,
                                                const char* _zoneid_list,
                                                const SIMIRList& _inc_list,
                                                const SIMIRIPList& _ifm_ip_list);

        friend VISostream& _marshal_in(VISostream& _strm, const IFM_SIM_ptr _obj);
        friend VISistream& _marshal_out(VISistream& _strm, IFM_SIM_ptr& _obj);
        friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IFM_SIM_ptr& _val);
        friend void _insert_into_any(::CORBA::Any& _a, const IFM_SIM_ptr _val);
      };

      class IFM_SIM_ops;
      typedef IFM_SIM_ops* IFM_SIM_ops_ptr;

      class  IFM_SIM_ops  {
       public:
        IFM_SIM_ops() {}
        virtual ~IFM_SIM_ops () {}

        virtual ::CORBA::Boolean IS_SIMRequest(::CORBA::Long _req_id,
                                               const char* _req_type,
                                               ::CORBA::LongLong _start_time,
                                               ::CORBA::Long _duration,
                                               ::CORBA::Long _Range_length,
                                               const char* _linkid_list,
                                               const char* _irlength_list,
                                               const char* _disttoupnode_list,
                                               const char* _zoneid_list,
                                               const structSIMIR& _inc,
                                               const IPCmdList& _ifm_ip) = 0;
        virtual ::CORBA::Boolean IS_MSIMRequest(::CORBA::Long _req_id,
                                                const char* _req_type,
                                                ::CORBA::LongLong _start_time,
                                                ::CORBA::Long _duration,
                                                ::CORBA::Long _Range_length,
                                                const char* _linkid_list,
                                                const char* _irlength_list,
                                                const char* _disttoupnode_list,
                                                const char* _zoneid_list,
                                                const SIMIRList& _inc_list,
                                                const SIMIRIPList& _ifm_ip_list) = 0;

        static const VISOps_Info *_desc();
        static IFM_SIM_ops_ptr _nil() { return (IFM_SIM_ops_ptr)NULL; }
        static IFM_SIM_ops_ptr _downcast(PortableServer::ServantBase* _servant);
      protected:
        static const VISOps_Info _ops_info;
      };

      // declare marshal operations
      VISistream& _marshal_out(VISistream& s, IFM_SIM_ptr& v);
      VISostream& _marshal_in(VISostream& s, const IFM_SIM_ptr v);
      ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IFM_SIM_ptr& v);
      void _insert_into_any(::CORBA::Any& a, const IFM_SIM_ptr v);
      VISostream& _marshal_in(VISostream& s, const IFM_SIM_var& v);
      VISistream& _marshal_out(VISistream& s, IFM_SIM_var& v);
      void _insert_into_any(::CORBA::Any& a, const IFM_SIM_var& v);
      ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IFM_SIM_var& v);
      // end of marshal operations decl.
    }
  }
}

inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::SIMIRIPList& v) {
  return itransport::sim::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::corba::IFM_SIM_var& v) {
  return itransport::sim::corba::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::SIMIRList& v) {
  return itransport::sim::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::corba::IFM_SIM_var& v) {
  return itransport::sim::corba::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::corba::IFM_SIM_ptr& v) {
  return itransport::sim::corba::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRList& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::SIMIRList& v) {
  itransport::sim::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::structSIMIRIP* v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRList& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::corba::IFM_SIM_ptr v) {
  itransport::sim::corba::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRIPList& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRList_var& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRIPList& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::corba::IFM_SIM_var& v) {
  return itransport::sim::corba::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::SIMIRIPList& v) {
  itransport::sim::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::structSIMIRIP*& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::structSIMIRIP_var& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::structSIMIRIP_var& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::structSIMIRIP& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::corba::IFM_SIM_var& v) {
  itransport::sim::corba::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::corba::IFM_SIM_ptr v) {
  return itransport::sim::corba::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::corba::IFM_SIM_ptr& v) {
  return itransport::sim::corba::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRList_var& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::structSIMIRIP& v) {
  return itransport::sim::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::structSIMIRIP& v) {
  itransport::sim::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRList* v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRIPList_var& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRIPList_var& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::structSIMIRIP& v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::SIMIRIPList* v) {
  return itransport::sim::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRIPList_ptr& v) {
  return itransport::sim::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::SIMIRList_ptr& v) {
  return itransport::sim::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __ifm_simIDL_idl___client
