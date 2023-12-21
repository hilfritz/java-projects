/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __dem_simIDL_idl___server
#define __dem_simIDL_idl___server
#include "vpre.h"

#include "dem_simIDL_c.h"
#ifndef __itransportIDL_idl___server
# include "itransportIDL_s.h"
#endif
namespace POA_itransport {
}
namespace POA_itransport {
  namespace sim {
    namespace demsim {
      namespace corba {

        class  DEM_SIM : public itransport::sim::demsim::corba::DEM_SIM_ops ,public virtual PortableServer_ServantBase {
        protected:
          DEM_SIM();

          virtual ~DEM_SIM();

         public:
          static const ::CORBA::TypeInfo _skel_info;
          virtual const ::CORBA::TypeInfo *_type_info() const;

          itransport::sim::demsim::corba::DEM_SIM_ptr _this();

          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

          static DEM_SIM * _narrow(PortableServer_ServantBase *_obj);

          // The following operations need to be implemented
          virtual ::CORBA::Boolean DS_Activated_IP(::CORBA::Long _ir_id,
                                                   ::CORBA::Long _ip_id,
                                                   ::CORBA::LongLong _activated_date,
                                                   const ::itransport::IPCmdList& _ap_list) = 0;

          virtual ::CORBA::Boolean DS_IR_New(const ::itransport::structSIMIR& _inc) = 0;

          virtual ::CORBA::Boolean DS_IR_Update(const ::itransport::structSIMIR& _inc) = 0;

          virtual ::CORBA::Boolean DS_IR_Finish(::CORBA::Long _ir_id) = 0;

          virtual ::CORBA::Boolean DS_Ping() = 0;

          // Skeleton Operations implemented automatically
          virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
            if (_info == *::itransport::sim::demsim::corba::DEM_SIM_ops::_desc())
              return (void*)(::itransport::sim::demsim::corba::DEM_SIM_ops*)this;
            return (void*)NULL;
          }

          static void _DS_Activated_IP(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _DS_IR_New(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                                 const char *_oper, VISReplyHandler& handler);

          static void _DS_IR_Update(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _DS_IR_Finish(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _DS_Ping(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                               const char *_oper, VISReplyHandler& handler);

        };

      }
    }
  }
}

template <class T> class POA_itransport_sim_demsim_corba_DEM_SIM_tie : public ::POA_itransport::sim::demsim::corba::DEM_SIM {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_sim_demsim_corba_DEM_SIM_tie(const POA_itransport_sim_demsim_corba_DEM_SIM_tie <T>&) {}
   void operator=(const POA_itransport_sim_demsim_corba_DEM_SIM_tie <T>&) {}

  public:
   POA_itransport_sim_demsim_corba_DEM_SIM_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_sim_demsim_corba_DEM_SIM_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_sim_demsim_corba_DEM_SIM_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_sim_demsim_corba_DEM_SIM_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_sim_demsim_corba_DEM_SIM_tie() {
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

  ::CORBA::Boolean DS_Activated_IP(::CORBA::Long _ir_id, ::CORBA::Long _ip_id,
                                   ::CORBA::LongLong _activated_date,
                                   const ::itransport::IPCmdList& _ap_list) {
  return _ptr->DS_Activated_IP(_ir_id, _ip_id, _activated_date, _ap_list);
  }
  ::CORBA::Boolean DS_IR_New(const ::itransport::structSIMIR& _inc) {
  return _ptr->DS_IR_New(_inc);
  }
  ::CORBA::Boolean DS_IR_Update(const ::itransport::structSIMIR& _inc) {
  return _ptr->DS_IR_Update(_inc);
  }
  ::CORBA::Boolean DS_IR_Finish(::CORBA::Long _ir_id) {
  return _ptr->DS_IR_Finish(_ir_id);
  }
  ::CORBA::Boolean DS_Ping() {
  return _ptr->DS_Ping();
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
    namespace demsim {
      namespace corba {
      }
    }
  }
}
namespace _vis_std {
}

#include "vpost.h"
#endif  // __dem_simIDL_idl___server
