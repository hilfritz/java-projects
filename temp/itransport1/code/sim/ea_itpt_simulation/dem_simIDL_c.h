/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __dem_simIDL_idl___client
#define __dem_simIDL_idl___client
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
    namespace demsim {
      namespace corba {
        #ifndef itransport_sim_demsim_corba_DEM_SIM_var_
        #define itransport_sim_demsim_corba_DEM_SIM_var_

        class  DEM_SIM;

        typedef DEM_SIM* DEM_SIM_ptr;
        typedef DEM_SIM_ptr DEM_SIMRef;
        // forward declare stream opeartions 
         VISistream& _marshal_out(VISistream&, DEM_SIM_ptr&);
         VISostream& _marshal_in(VISostream&, const DEM_SIM_ptr);
         ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, DEM_SIM_ptr&);
         void _insert_into_any(::CORBA::Any&, const DEM_SIM_ptr);
        class  DEM_SIM_out;

        class  DEM_SIM_var : public ::CORBA::_var {
        friend class DEM_SIM_out;
         private:
          DEM_SIM_ptr _ptr;

         public:
          DEM_SIM_var();
          DEM_SIM_var(DEM_SIM_ptr);
          DEM_SIM_var(const DEM_SIM_var &);
          virtual ~DEM_SIM_var();

          static DEM_SIM_ptr _duplicate(DEM_SIM_ptr);
          static void _release(DEM_SIM_ptr);

          DEM_SIM_var& operator=(const DEM_SIM_var& _var);
          DEM_SIM_var& operator=(DEM_SIM_ptr);

          operator DEM_SIM*() const { return _ptr; }
          DEM_SIM* operator->() const { return _ptr; }

          DEM_SIM_ptr in() const { return _ptr; }
          DEM_SIM_ptr& inout() { return _ptr; }
          DEM_SIM_ptr& out();
          DEM_SIM_ptr _retn();

          friend VISostream& _marshal_in(VISostream&, const DEM_SIM_var&);
          friend VISistream& _marshal_out(VISistream&, DEM_SIM_var&);

          friend void _insert_into_any(::CORBA::Any&, const DEM_SIM_var&);
          friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, DEM_SIM_var&);
        };
        class  DEM_SIM_out {
          private:
            DEM_SIM_ptr& _ptr;
            static DEM_SIM* _nil() { return (DEM_SIM*)NULL; }

            void operator=(const DEM_SIM_out&);
            void operator=(const DEM_SIM_var&);
          public:
            DEM_SIM_out(const DEM_SIM_out& _o) : _ptr(_o._ptr) {}
            DEM_SIM_out(DEM_SIM_ptr& _p) : _ptr(_p) {
              _ptr = _nil();
            }
            DEM_SIM_out(DEM_SIM_var& _v) : _ptr(_v._ptr) {
              _v = _nil();
            }
            DEM_SIM_out& operator=(DEM_SIM* _p) {
              _ptr = _p;
              return *this;
            }
            operator DEM_SIM_ptr&() { return _ptr; }
            DEM_SIM_ptr& ptr() { return _ptr; }
            DEM_SIM* operator->() { return _ptr; }
        };
        extern  ::CORBA::TypeCode_ptr _tc_DEM_SIM;
        extern  ::CORBA::TypeCode_ptr _tc_DEM_SIM_get();

        #endif // itransport_sim_demsim_corba_DEM_SIM_var_

        // idl interface: itransport::sim::demsim::corba::DEM_SIM
        class  DEM_SIM : public virtual CORBA_Object {
         private:
          static const ::CORBA::TypeInfo _class_info;
          void operator=(const DEM_SIM&) {}

          protected:
          DEM_SIM();
          DEM_SIM(const DEM_SIM& ref);

         public:
          typedef DEM_SIM_ptr _ptr_type;
          typedef DEM_SIM_var _var_type;

          virtual ~DEM_SIM();
          static  const ::CORBA::TypeInfo *_desc();
          virtual const ::CORBA::TypeInfo *_type_info() const;
          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
          static ::CORBA::Object*_factory();
          DEM_SIM_ptr _this();
          static DEM_SIM_ptr _duplicate(DEM_SIM_ptr _obj) {
            if (_obj) _obj->_ref();
            return _obj;
          }
          static DEM_SIM_ptr _nil() { return (DEM_SIM_ptr)NULL; }
          static DEM_SIM_ptr _narrow(::CORBA::Object* _obj);
          static DEM_SIM_ptr _clone(DEM_SIM_ptr _obj) {
            ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
            #if defined(_HPCC_BUG)
              return _narrow(_obj_var.operator ::CORBA::Object_ptr());
            #else
              return _narrow(_obj_var);
            #endif  // _HPCC_BUG
          }
          static DEM_SIM_ptr _bind(const char *_object_name = (const char*)NULL,
                                   const char *_host_name = (const char*)NULL,
                                   const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                   ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          static DEM_SIM_ptr _bind(const char *_poa_name,
                                   const ::CORBA::OctetSequence& _id,
                                   const char *_host_name = (const char*)NULL,
                                   const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                   ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          virtual ::CORBA::Boolean DS_Activated_IP(::CORBA::Long _ir_id,
                                                   ::CORBA::Long _ip_id,
                                                   ::CORBA::LongLong _activated_date,
                                                   const IPCmdList& _ap_list);
          virtual ::CORBA::Boolean DS_IR_New(const structSIMIR& _inc);
          virtual ::CORBA::Boolean DS_IR_Update(const structSIMIR& _inc);
          virtual ::CORBA::Boolean DS_IR_Finish(::CORBA::Long _ir_id);
          virtual ::CORBA::Boolean DS_Ping();

          friend VISostream& _marshal_in(VISostream& _strm, const DEM_SIM_ptr _obj);
          friend VISistream& _marshal_out(VISistream& _strm, DEM_SIM_ptr& _obj);
          friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, DEM_SIM_ptr& _val);
          friend void _insert_into_any(::CORBA::Any& _a, const DEM_SIM_ptr _val);
        };

        class DEM_SIM_ops;
        typedef DEM_SIM_ops* DEM_SIM_ops_ptr;

        class  DEM_SIM_ops  {
         public:
          DEM_SIM_ops() {}
          virtual ~DEM_SIM_ops () {}

          virtual ::CORBA::Boolean DS_Activated_IP(::CORBA::Long _ir_id,
                                                   ::CORBA::Long _ip_id,
                                                   ::CORBA::LongLong _activated_date,
                                                   const IPCmdList& _ap_list) = 0;
          virtual ::CORBA::Boolean DS_IR_New(const structSIMIR& _inc) = 0;
          virtual ::CORBA::Boolean DS_IR_Update(const structSIMIR& _inc) = 0;
          virtual ::CORBA::Boolean DS_IR_Finish(::CORBA::Long _ir_id) = 0;
          virtual ::CORBA::Boolean DS_Ping() = 0;

          static const VISOps_Info *_desc();
          static DEM_SIM_ops_ptr _nil() { return (DEM_SIM_ops_ptr)NULL; }
          static DEM_SIM_ops_ptr _downcast(PortableServer::ServantBase* _servant);
        protected:
          static const VISOps_Info _ops_info;
        };

        // declare marshal operations
        VISistream& _marshal_out(VISistream& s, DEM_SIM_ptr& v);
        VISostream& _marshal_in(VISostream& s, const DEM_SIM_ptr v);
        ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, DEM_SIM_ptr& v);
        void _insert_into_any(::CORBA::Any& a, const DEM_SIM_ptr v);
        VISostream& _marshal_in(VISostream& s, const DEM_SIM_var& v);
        VISistream& _marshal_out(VISistream& s, DEM_SIM_var& v);
        void _insert_into_any(::CORBA::Any& a, const DEM_SIM_var& v);
        ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, DEM_SIM_var& v);
        // end of marshal operations decl.
      }
    }
  }
}

inline VISistream& operator>>(VISistream& s, itransport::sim::demsim::corba::DEM_SIM_var& v) {
  return itransport::sim::demsim::corba::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::demsim::corba::DEM_SIM_ptr& v) {
  return itransport::sim::demsim::corba::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::sim::demsim::corba::DEM_SIM_var& v) {
  return itransport::sim::demsim::corba::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::demsim::corba::DEM_SIM_var& v) {
  itransport::sim::demsim::corba::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::sim::demsim::corba::DEM_SIM_ptr v) {
  itransport::sim::demsim::corba::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::demsim::corba::DEM_SIM_ptr v) {
  return itransport::sim::demsim::corba::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::sim::demsim::corba::DEM_SIM_ptr& v) {
  return itransport::sim::demsim::corba::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::sim::demsim::corba::DEM_SIM_var& v) {
  return itransport::sim::demsim::corba::_marshal_in(s, v);
}

#include "vpost.h"
#endif // __dem_simIDL_idl___client
