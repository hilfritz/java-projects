/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __sim_ifmIDL_idl___server
#define __sim_ifmIDL_idl___server
#include "vpre.h"

#include "sim_ifmIDL_c.h"
#ifndef __itransportIDL_idl___server
# include "itransportIDL_s.h"
#endif
namespace POA_itransport {
}
namespace POA_itransport {
  namespace ifm {
    namespace ifmintf {
      namespace corba {

        class  SIM_IFM : public itransport::ifm::ifmintf::corba::SIM_IFM_ops ,public virtual PortableServer_ServantBase {
        protected:
          SIM_IFM();

          virtual ~SIM_IFM();

         public:
          static const ::CORBA::TypeInfo _skel_info;
          virtual const ::CORBA::TypeInfo *_type_info() const;

          itransport::ifm::ifmintf::corba::SIM_IFM_ptr _this();

          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

          static SIM_IFM * _narrow(PortableServer_ServantBase *_obj);

          // The following operations need to be implemented
          virtual ::CORBA::Boolean SI_EventImpact(::CORBA::Long _sim_id,
                                                  ::CORBA::LongLong _sim_end_time,
                                                  ::CORBA::Float _ave_speed,
                                                  ::CORBA::Long _ave_delay,
                                                  ::CORBA::Long _ave_density,
                                                  const ::itransport::StringList& _Road_Name,
                                                  const ::itransport::FloatList& _Q_Length) = 0;

          virtual ::CORBA::Boolean SI_ActionPlanMOE(::CORBA::Long _sim_id,
                                                    ::CORBA::LongLong _sim_end_time,
                                                    ::CORBA::Float _ave_speed,
                                                    ::CORBA::Long _ave_delay,
                                                    ::CORBA::Long _ave_density,
                                                    ::CORBA::Long _time_restore_los,
                                                    const ::itransport::StringList& _Road_Name) = 0;

          // Skeleton Operations implemented automatically
          virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
            if (_info == *::itransport::ifm::ifmintf::corba::SIM_IFM_ops::_desc())
              return (void*)(::itransport::ifm::ifmintf::corba::SIM_IFM_ops*)this;
            return (void*)NULL;
          }

          static void _SI_EventImpact(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _SI_ActionPlanMOE(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

        };

      }
    }
  }
}

template <class T> class POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie : public ::POA_itransport::ifm::ifmintf::corba::SIM_IFM {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie(const POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie <T>&) {}
   void operator=(const POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie <T>&) {}

  public:
   POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_ifm_ifmintf_corba_SIM_IFM_tie() {
   ::CORBA::release(_poa);
     if (_rel) {
     delete _ptr;
       }
     }

 T* _tied_object() { return _ptr; }
   void _tied_object(T& t) {
   if (_rel) {
     delete _ptr;
       }
     _ptr = &t;
     _rel = 0;
     }
   void _tied_object(T *p, ::CORBA::Boolean release=1) {
      if (_rel) { 
        delete _ptr;
      }
      _ptr = p;
      _rel = release;
       }

 ::CORBA::Boolean _is_owner() { return _rel; }
   void _is_owner(::CORBA::Boolean b) { _rel = b; }

  ::CORBA::Boolean SI_EventImpact(::CORBA::Long _sim_id,
                                  ::CORBA::LongLong _sim_end_time,
                                  ::CORBA::Float _ave_speed,
                                  ::CORBA::Long _ave_delay,
                                  ::CORBA::Long _ave_density,
                                  const ::itransport::StringList& _Road_Name,
                                  const ::itransport::FloatList& _Q_Length) {
  return _ptr->SI_EventImpact(_sim_id, _sim_end_time, _ave_speed, _ave_delay, _ave_density, 
                              _Road_Name, _Q_Length);
  }
  ::CORBA::Boolean SI_ActionPlanMOE(::CORBA::Long _sim_id,
                                    ::CORBA::LongLong _sim_end_time,
                                    ::CORBA::Float _ave_speed,
                                    ::CORBA::Long _ave_delay,
                                    ::CORBA::Long _ave_density,
                                    ::CORBA::Long _time_restore_los,
                                    const ::itransport::StringList& _Road_Name) {
  return _ptr->SI_ActionPlanMOE(_sim_id, _sim_end_time, _ave_speed, _ave_delay, 
                                _ave_density, _time_restore_los, _Road_Name);
  }
  PortableServer::POA_ptr _default_POA() {
    if ( !::CORBA::is_nil(_poa) ) {
      return _poa;
    } else {
      return PortableServer_ServantBase::_default_POA();
    }
  }

};

namespace POA_itransport {
}
namespace POA_itransport {
  namespace ifm {
    namespace ifmintf {
      namespace corba {
      }
    }
  }
}
namespace _vis_std {
}

#include "vpost.h"
#endif  // __sim_ifmIDL_idl___server
