/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __ifm_simIDL_idl___server
#define __ifm_simIDL_idl___server
#include "vpre.h"

#include "ifm_simIDL_c.h"
#ifndef __itransportIDL_idl___server
# include "itransportIDL_s.h"
#endif
namespace POA_itransport {
}
namespace POA_itransport {
  namespace sim {
  }
}
namespace POA_itransport {
  namespace sim {
    namespace corba {

      class  IFM_SIM : public itransport::sim::corba::IFM_SIM_ops ,public virtual PortableServer_ServantBase {
      protected:
        IFM_SIM();

        virtual ~IFM_SIM();

       public:
        static const ::CORBA::TypeInfo _skel_info;
        virtual const ::CORBA::TypeInfo *_type_info() const;

        itransport::sim::corba::IFM_SIM_ptr _this();

        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

        static IFM_SIM * _narrow(PortableServer_ServantBase *_obj);

        // The following operations need to be implemented
        virtual ::CORBA::Boolean IS_SIMRequest(::CORBA::Long _req_id,
                                               const char* _req_type,
                                               ::CORBA::LongLong _start_time,
                                               ::CORBA::Long _duration,
                                               ::CORBA::Long _Range_length,
                                               const char* _linkid_list,
                                               const char* _irlength_list,
                                               const char* _disttoupnode_list,
                                               const char* _zoneid_list,
                                               const ::itransport::structSIMIR& _inc,
                                               const ::itransport::IPCmdList& _ifm_ip) = 0;

        virtual ::CORBA::Boolean IS_MSIMRequest(::CORBA::Long _req_id,
                                                const char* _req_type,
                                                ::CORBA::LongLong _start_time,
                                                ::CORBA::Long _duration,
                                                ::CORBA::Long _Range_length,
                                                const char* _linkid_list,
                                                const char* _irlength_list,
                                                const char* _disttoupnode_list,
                                                const char* _zoneid_list,
                                                const ::itransport::sim::SIMIRList& _inc_list,
                                                const ::itransport::sim::SIMIRIPList& _ifm_ip_list) = 0;

        // Skeleton Operations implemented automatically
        virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
          if (_info == *::itransport::sim::corba::IFM_SIM_ops::_desc())
            return (void*)(::itransport::sim::corba::IFM_SIM_ops*)this;
          return (void*)NULL;
        }

        static void _IS_SIMRequest(void *_obj,
                                   ::CORBA::MarshalInBuffer &_istrm,
                                   const char *_oper, VISReplyHandler& handler);

        static void _IS_MSIMRequest(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

      };

    }
  }
}

template <class T> class POA_itransport_sim_corba_IFM_SIM_tie : public ::POA_itransport::sim::corba::IFM_SIM {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_sim_corba_IFM_SIM_tie(const POA_itransport_sim_corba_IFM_SIM_tie <T>&) {}
   void operator=(const POA_itransport_sim_corba_IFM_SIM_tie <T>&) {}

  public:
   POA_itransport_sim_corba_IFM_SIM_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_sim_corba_IFM_SIM_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_sim_corba_IFM_SIM_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_sim_corba_IFM_SIM_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_sim_corba_IFM_SIM_tie() {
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

  ::CORBA::Boolean IS_SIMRequest(::CORBA::Long _req_id, const char* _req_type,
                                 ::CORBA::LongLong _start_time,
                                 ::CORBA::Long _duration,
                                 ::CORBA::Long _Range_length,
                                 const char* _linkid_list,
                                 const char* _irlength_list,
                                 const char* _disttoupnode_list,
                                 const char* _zoneid_list,
                                 const ::itransport::structSIMIR& _inc,
                                 const ::itransport::IPCmdList& _ifm_ip) {
  return _ptr->IS_SIMRequest(_req_id, _req_type, _start_time, _duration, _Range_length, 
                             _linkid_list, _irlength_list, _disttoupnode_list, 
                             _zoneid_list, _inc, _ifm_ip);
  }
  ::CORBA::Boolean IS_MSIMRequest(::CORBA::Long _req_id,
                                  const char* _req_type,
                                  ::CORBA::LongLong _start_time,
                                  ::CORBA::Long _duration,
                                  ::CORBA::Long _Range_length,
                                  const char* _linkid_list,
                                  const char* _irlength_list,
                                  const char* _disttoupnode_list,
                                  const char* _zoneid_list,
                                  const ::itransport::sim::SIMIRList& _inc_list,
                                  const ::itransport::sim::SIMIRIPList& _ifm_ip_list) {
  return _ptr->IS_MSIMRequest(_req_id, _req_type, _start_time, _duration, _Range_length, 
                              _linkid_list, _irlength_list, _disttoupnode_list, 
                              _zoneid_list, _inc_list, _ifm_ip_list);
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
  namespace sim {
  }
}
namespace POA_itransport {
  namespace sim {
    namespace corba {
    }
  }
}
namespace _vis_std {
}

#include "vpost.h"
#endif  // __ifm_simIDL_idl___server
