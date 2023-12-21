/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __sim_ifmIDL_idl___client
#define __sim_ifmIDL_idl___client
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
  namespace ifm {
    namespace ifmintf {
      namespace corba {
        #ifndef itransport_ifm_ifmintf_corba_SIM_IFM_var_
        #define itransport_ifm_ifmintf_corba_SIM_IFM_var_

        class  SIM_IFM;

        typedef SIM_IFM* SIM_IFM_ptr;
        typedef SIM_IFM_ptr SIM_IFMRef;
        // forward declare stream opeartions 
         VISistream& _marshal_out(VISistream&, SIM_IFM_ptr&);
         VISostream& _marshal_in(VISostream&, const SIM_IFM_ptr);
         ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, SIM_IFM_ptr&);
         void _insert_into_any(::CORBA::Any&, const SIM_IFM_ptr);
        class  SIM_IFM_out;

        class  SIM_IFM_var : public ::CORBA::_var {
        friend class SIM_IFM_out;
         private:
          SIM_IFM_ptr _ptr;

         public:
          SIM_IFM_var();
          SIM_IFM_var(SIM_IFM_ptr);
          SIM_IFM_var(const SIM_IFM_var &);
          virtual ~SIM_IFM_var();

          static SIM_IFM_ptr _duplicate(SIM_IFM_ptr);
          static void _release(SIM_IFM_ptr);

          SIM_IFM_var& operator=(const SIM_IFM_var& _var);
          SIM_IFM_var& operator=(SIM_IFM_ptr);

          operator SIM_IFM*() const { return _ptr; }
          SIM_IFM* operator->() const { return _ptr; }

          SIM_IFM_ptr in() const { return _ptr; }
          SIM_IFM_ptr& inout() { return _ptr; }
          SIM_IFM_ptr& out();
          SIM_IFM_ptr _retn();

          friend VISostream& _marshal_in(VISostream&, const SIM_IFM_var&);
          friend VISistream& _marshal_out(VISistream&, SIM_IFM_var&);

          friend void _insert_into_any(::CORBA::Any&, const SIM_IFM_var&);
          friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any&, SIM_IFM_var&);
        };
        class  SIM_IFM_out {
          private:
            SIM_IFM_ptr& _ptr;
            static SIM_IFM* _nil() { return (SIM_IFM*)NULL; }

            void operator=(const SIM_IFM_out&);
            void operator=(const SIM_IFM_var&);
          public:
            SIM_IFM_out(const SIM_IFM_out& _o) : _ptr(_o._ptr) {}
            SIM_IFM_out(SIM_IFM_ptr& _p) : _ptr(_p) {
              _ptr = _nil();
            }
            SIM_IFM_out(SIM_IFM_var& _v) : _ptr(_v._ptr) {
              _v = _nil();
            }
            SIM_IFM_out& operator=(SIM_IFM* _p) {
              _ptr = _p;
              return *this;
            }
            operator SIM_IFM_ptr&() { return _ptr; }
            SIM_IFM_ptr& ptr() { return _ptr; }
            SIM_IFM* operator->() { return _ptr; }
        };
        extern  ::CORBA::TypeCode_ptr _tc_SIM_IFM;
        extern  ::CORBA::TypeCode_ptr _tc_SIM_IFM_get();

        #endif // itransport_ifm_ifmintf_corba_SIM_IFM_var_

        // idl interface: itransport::ifm::ifmintf::corba::SIM_IFM
        class  SIM_IFM : public virtual CORBA_Object {
         private:
          static const ::CORBA::TypeInfo _class_info;
          void operator=(const SIM_IFM&) {}

          protected:
          SIM_IFM();
          SIM_IFM(const SIM_IFM& ref);

         public:
          typedef SIM_IFM_ptr _ptr_type;
          typedef SIM_IFM_var _var_type;

          virtual ~SIM_IFM();
          static  const ::CORBA::TypeInfo *_desc();
          virtual const ::CORBA::TypeInfo *_type_info() const;
          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
          static ::CORBA::Object*_factory();
          SIM_IFM_ptr _this();
          static SIM_IFM_ptr _duplicate(SIM_IFM_ptr _obj) {
            if (_obj) _obj->_ref();
            return _obj;
          }
          static SIM_IFM_ptr _nil() { return (SIM_IFM_ptr)NULL; }
          static SIM_IFM_ptr _narrow(::CORBA::Object* _obj);
          static SIM_IFM_ptr _clone(SIM_IFM_ptr _obj) {
            ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
            #if defined(_HPCC_BUG)
              return _narrow(_obj_var.operator ::CORBA::Object_ptr());
            #else
              return _narrow(_obj_var);
            #endif  // _HPCC_BUG
          }
          static SIM_IFM_ptr _bind(const char *_object_name = (const char*)NULL,
                                   const char *_host_name = (const char*)NULL,
                                   const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                   ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          static SIM_IFM_ptr _bind(const char *_poa_name,
                                   const ::CORBA::OctetSequence& _id,
                                   const char *_host_name = (const char*)NULL,
                                   const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                   ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          virtual ::CORBA::Boolean SI_EventImpact(::CORBA::Long _sim_id,
                                                  ::CORBA::LongLong _sim_end_time,
                                                  ::CORBA::Float _ave_speed,
                                                  ::CORBA::Long _ave_delay,
                                                  ::CORBA::Long _ave_density,
                                                  const StringList& _Road_Name,
                                                  const FloatList& _Q_Length);
          virtual ::CORBA::Boolean SI_ActionPlanMOE(::CORBA::Long _sim_id,
                                                    ::CORBA::LongLong _sim_end_time,
                                                    ::CORBA::Float _ave_speed,
                                                    ::CORBA::Long _ave_delay,
                                                    ::CORBA::Long _ave_density,
                                                    ::CORBA::Long _time_restore_los,
                                                    const StringList& _Road_Name);

          friend VISostream& _marshal_in(VISostream& _strm, const SIM_IFM_ptr _obj);
          friend VISistream& _marshal_out(VISistream& _strm, SIM_IFM_ptr& _obj);
          friend ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, SIM_IFM_ptr& _val);
          friend void _insert_into_any(::CORBA::Any& _a, const SIM_IFM_ptr _val);
        };

        class SIM_IFM_ops;
        typedef SIM_IFM_ops* SIM_IFM_ops_ptr;

        class  SIM_IFM_ops  {
         public:
          SIM_IFM_ops() {}
          virtual ~SIM_IFM_ops () {}

          virtual ::CORBA::Boolean SI_EventImpact(::CORBA::Long _sim_id,
                                                  ::CORBA::LongLong _sim_end_time,
                                                  ::CORBA::Float _ave_speed,
                                                  ::CORBA::Long _ave_delay,
                                                  ::CORBA::Long _ave_density,
                                                  const StringList& _Road_Name,
                                                  const FloatList& _Q_Length) = 0;
          virtual ::CORBA::Boolean SI_ActionPlanMOE(::CORBA::Long _sim_id,
                                                    ::CORBA::LongLong _sim_end_time,
                                                    ::CORBA::Float _ave_speed,
                                                    ::CORBA::Long _ave_delay,
                                                    ::CORBA::Long _ave_density,
                                                    ::CORBA::Long _time_restore_los,
                                                    const StringList& _Road_Name) = 0;

          static const VISOps_Info *_desc();
          static SIM_IFM_ops_ptr _nil() { return (SIM_IFM_ops_ptr)NULL; }
          static SIM_IFM_ops_ptr _downcast(PortableServer::ServantBase* _servant);
        protected:
          static const VISOps_Info _ops_info;
        };

        // declare marshal operations
        VISistream& _marshal_out(VISistream& s, SIM_IFM_ptr& v);
        VISostream& _marshal_in(VISostream& s, const SIM_IFM_ptr v);
        ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIM_IFM_ptr& v);
        void _insert_into_any(::CORBA::Any& a, const SIM_IFM_ptr v);
        VISostream& _marshal_in(VISostream& s, const SIM_IFM_var& v);
        VISistream& _marshal_out(VISistream& s, SIM_IFM_var& v);
        void _insert_into_any(::CORBA::Any& a, const SIM_IFM_var& v);
        ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, SIM_IFM_var& v);
        // end of marshal operations decl.
      }
    }
  }
}

inline void operator<<=(::CORBA::Any& a, const itransport::ifm::ifmintf::corba::SIM_IFM_var& v) {
  itransport::ifm::ifmintf::corba::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ifm::ifmintf::corba::SIM_IFM_ptr& v) {
  return itransport::ifm::ifmintf::corba::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::ifm::ifmintf::corba::SIM_IFM_var& v) {
  return itransport::ifm::ifmintf::corba::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ifm::ifmintf::corba::SIM_IFM_var& v) {
  return itransport::ifm::ifmintf::corba::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ifm::ifmintf::corba::SIM_IFM_ptr v) {
  return itransport::ifm::ifmintf::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::ifm::ifmintf::corba::SIM_IFM_var& v) {
  return itransport::ifm::ifmintf::corba::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::ifm::ifmintf::corba::SIM_IFM_ptr v) {
  itransport::ifm::ifmintf::corba::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::ifm::ifmintf::corba::SIM_IFM_ptr& v) {
  return itransport::ifm::ifmintf::corba::_marshal_out(s, v);
}

#include "vpost.h"
#endif // __sim_ifmIDL_idl___client
