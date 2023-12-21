/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_iw_interface_idl___client
#define __oi_iw_interface_idl___client
#include "vpre.h"

#ifndef _corba_h_
# include "corba.h"
#endif   // _corba_h_
#ifndef __oi_emas2_data_idl___client
# include "oi_emas2_data_c.h"
#endif
#ifndef __oi_iw_data_idl___client
# include "oi_iw_data_c.h"
#endif
#ifndef __oi_glide_data_idl___client
# include "oi_glide_data_c.h"
#endif
#ifndef __oi_umh_data_idl___client
# include "oi_umh_data_c.h"
#endif
#ifndef __oi_kpe_data_idl___client
# include "oi_kpe_data_c.h"
#endif
#ifndef __oi_je3_data_idl___client
# include "oi_je3_data_c.h"
#endif
#ifndef __oi_st_data_idl___client
# include "oi_st_data_c.h"
#endif
#ifndef __oi_ers_data_idl___client
# include "oi_ers_data_c.h"
#endif
#ifndef __itransportIDL_ea_idl___client
# include "itransportIDL_ea_c.h"
#endif

namespace itransport {
}
namespace itransport {
  namespace oim {
    namespace corba {
      #ifndef itransport_oim_corba_IWOI_Constants_var_
      #define itransport_oim_corba_IWOI_Constants_var_

      class  IWOI_Constants;

      typedef IWOI_Constants* IWOI_Constants_ptr;
      typedef IWOI_Constants_ptr IWOI_ConstantsRef;
      // forward declare stream opeartions 
       VISistream& _marshal_out(VISistream&, IWOI_Constants_ptr&);
       VISostream& _marshal_in(VISostream&, const IWOI_Constants_ptr);
      class  IWOI_Constants_out;

      class  IWOI_Constants_var : public ::CORBA::_var {
      friend class IWOI_Constants_out;
       private:
        IWOI_Constants_ptr _ptr;

       public:
        IWOI_Constants_var();
        IWOI_Constants_var(IWOI_Constants_ptr);
        IWOI_Constants_var(const IWOI_Constants_var &);
        virtual ~IWOI_Constants_var();

        static IWOI_Constants_ptr _duplicate(IWOI_Constants_ptr);
        static void _release(IWOI_Constants_ptr);

        IWOI_Constants_var& operator=(const IWOI_Constants_var& _var);
        IWOI_Constants_var& operator=(IWOI_Constants_ptr);

        operator IWOI_Constants*() const { return _ptr; }
        IWOI_Constants* operator->() const { return _ptr; }

        IWOI_Constants_ptr in() const { return _ptr; }
        IWOI_Constants_ptr& inout() { return _ptr; }
        IWOI_Constants_ptr& out();
        IWOI_Constants_ptr _retn();

        friend VISostream& _marshal_in(VISostream&, const IWOI_Constants_var&);
        friend VISistream& _marshal_out(VISistream&, IWOI_Constants_var&);

      };
      class  IWOI_Constants_out {
        private:
          IWOI_Constants_ptr& _ptr;
          static IWOI_Constants* _nil() { return (IWOI_Constants*)NULL; }

          void operator=(const IWOI_Constants_out&);
          void operator=(const IWOI_Constants_var&);
        public:
          IWOI_Constants_out(const IWOI_Constants_out& _o) : _ptr(_o._ptr) {}
          IWOI_Constants_out(IWOI_Constants_ptr& _p) : _ptr(_p) {
            _ptr = _nil();
          }
          IWOI_Constants_out(IWOI_Constants_var& _v) : _ptr(_v._ptr) {
            _v = _nil();
          }
          IWOI_Constants_out& operator=(IWOI_Constants* _p) {
            _ptr = _p;
            return *this;
          }
          operator IWOI_Constants_ptr&() { return _ptr; }
          IWOI_Constants_ptr& ptr() { return _ptr; }
          IWOI_Constants* operator->() { return _ptr; }
      };

      #endif // itransport_oim_corba_IWOI_Constants_var_

      // idl interface: itransport::oim::corba::IWOI_Constants
      class  IWOI_Constants : public virtual CORBA_Object {
       private:
        static const ::CORBA::TypeInfo _class_info;
        void operator=(const IWOI_Constants&) {}

        protected:
        IWOI_Constants();
        IWOI_Constants(const IWOI_Constants& ref);

       public:
        typedef IWOI_Constants_ptr _ptr_type;
        typedef IWOI_Constants_var _var_type;

        virtual ~IWOI_Constants();
        static const ::CORBA::Long IR_Change_MainIR; // 1
        static const ::CORBA::Long IR_Change_IRType; // 2
        static const ::CORBA::Long IR_Change_IRPartner; // 4
        static const ::CORBA::Long IR_Change_IRTow; // 8
        static  const ::CORBA::TypeInfo *_desc();
        virtual const ::CORBA::TypeInfo *_type_info() const;
        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
        static ::CORBA::Object*_factory();
        IWOI_Constants_ptr _this();
        static IWOI_Constants_ptr _duplicate(IWOI_Constants_ptr _obj) {
          if (_obj) _obj->_ref();
          return _obj;
        }
        static IWOI_Constants_ptr _nil() { return (IWOI_Constants_ptr)NULL; }
        static IWOI_Constants_ptr _narrow(::CORBA::Object* _obj);
        static IWOI_Constants_ptr _clone(IWOI_Constants_ptr _obj) {
          ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
          #if defined(_HPCC_BUG)
            return _narrow(_obj_var.operator ::CORBA::Object_ptr());
          #else
            return _narrow(_obj_var);
          #endif  // _HPCC_BUG
        }
        static IWOI_Constants_ptr _bind(const char *_object_name = (const char*)NULL,
                                        const char *_host_name = (const char*)NULL,
                                        const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                        ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        static IWOI_Constants_ptr _bind(const char *_poa_name,
                                        const ::CORBA::OctetSequence& _id,
                                        const char *_host_name = (const char*)NULL,
                                        const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                        ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        friend VISostream& _marshal_in(VISostream& _strm, const IWOI_Constants_ptr _obj);
        friend VISistream& _marshal_out(VISistream& _strm, IWOI_Constants_ptr& _obj);
      };

      class IWOI_Constants_ops;
      typedef IWOI_Constants_ops* IWOI_Constants_ops_ptr;

      class  IWOI_Constants_ops  {
       public:
        IWOI_Constants_ops() {}
        virtual ~IWOI_Constants_ops () {}

        static const VISOps_Info *_desc();
        static IWOI_Constants_ops_ptr _nil() { return (IWOI_Constants_ops_ptr)NULL; }
        static IWOI_Constants_ops_ptr _downcast(PortableServer::ServantBase* _servant);
      protected:
        static const VISOps_Info _ops_info;
      };

      #ifndef itransport_oim_corba_OIE_IW_Event_var_
      #define itransport_oim_corba_OIE_IW_Event_var_

      class  OIE_IW_Event;

      typedef OIE_IW_Event* OIE_IW_Event_ptr;
      typedef OIE_IW_Event_ptr OIE_IW_EventRef;
      // forward declare stream opeartions 
       VISistream& _marshal_out(VISistream&, OIE_IW_Event_ptr&);
       VISostream& _marshal_in(VISostream&, const OIE_IW_Event_ptr);
      class  OIE_IW_Event_out;

      class  OIE_IW_Event_var : public ::CORBA::_var {
      friend class OIE_IW_Event_out;
       private:
        OIE_IW_Event_ptr _ptr;

       public:
        OIE_IW_Event_var();
        OIE_IW_Event_var(OIE_IW_Event_ptr);
        OIE_IW_Event_var(const OIE_IW_Event_var &);
        virtual ~OIE_IW_Event_var();

        static OIE_IW_Event_ptr _duplicate(OIE_IW_Event_ptr);
        static void _release(OIE_IW_Event_ptr);

        OIE_IW_Event_var& operator=(const OIE_IW_Event_var& _var);
        OIE_IW_Event_var& operator=(OIE_IW_Event_ptr);

        operator OIE_IW_Event*() const { return _ptr; }
        OIE_IW_Event* operator->() const { return _ptr; }

        OIE_IW_Event_ptr in() const { return _ptr; }
        OIE_IW_Event_ptr& inout() { return _ptr; }
        OIE_IW_Event_ptr& out();
        OIE_IW_Event_ptr _retn();

        friend VISostream& _marshal_in(VISostream&, const OIE_IW_Event_var&);
        friend VISistream& _marshal_out(VISistream&, OIE_IW_Event_var&);

      };
      class  OIE_IW_Event_out {
        private:
          OIE_IW_Event_ptr& _ptr;
          static OIE_IW_Event* _nil() { return (OIE_IW_Event*)NULL; }

          void operator=(const OIE_IW_Event_out&);
          void operator=(const OIE_IW_Event_var&);
        public:
          OIE_IW_Event_out(const OIE_IW_Event_out& _o) : _ptr(_o._ptr) {}
          OIE_IW_Event_out(OIE_IW_Event_ptr& _p) : _ptr(_p) {
            _ptr = _nil();
          }
          OIE_IW_Event_out(OIE_IW_Event_var& _v) : _ptr(_v._ptr) {
            _v = _nil();
          }
          OIE_IW_Event_out& operator=(OIE_IW_Event* _p) {
            _ptr = _p;
            return *this;
          }
          operator OIE_IW_Event_ptr&() { return _ptr; }
          OIE_IW_Event_ptr& ptr() { return _ptr; }
          OIE_IW_Event* operator->() { return _ptr; }
      };

      #endif // itransport_oim_corba_OIE_IW_Event_var_

      // idl interface: itransport::oim::corba::OIE_IW_Event
      class  OIE_IW_Event : public virtual CORBA_Object {
       private:
        static const ::CORBA::TypeInfo _class_info;
        void operator=(const OIE_IW_Event&) {}

        protected:
        OIE_IW_Event();
        OIE_IW_Event(const OIE_IW_Event& ref);

       public:
        typedef OIE_IW_Event_ptr _ptr_type;
        typedef OIE_IW_Event_var _var_type;

        virtual ~OIE_IW_Event();
        static const ::CORBA::Long IW_USER_ADD; // 1
        static const ::CORBA::Long IW_USER_MODIFY; // 2
        static const ::CORBA::Long IW_USER_DELETE; // 3
        static const ::CORBA::Long IW_USER_PROFILE_ADD; // 5
        static const ::CORBA::Long IW_USER_PROFILE_MODIFY; // 6
        static const ::CORBA::Long IW_USER_PROFILE_DELETE; // 7
        static const ::CORBA::Long RECIPIENT_ADD; // 8
        static const ::CORBA::Long RECIPIENT_MODIFY; // 9
        static const ::CORBA::Long RECIPIENT_DELETE; // 10
        static const ::CORBA::Long RECIPIENT_ADD_GROUP; // 11
        static const ::CORBA::Long RECIPIENT_DELETE_GROUP; // 12
        static const ::CORBA::Long UPDATE_RGMAPPING; // 13
        static const ::CORBA::Long PIC_CODE_ADD; // 14
        static const ::CORBA::Long PIC_CODE_MODIFY; // 15
        static const ::CORBA::Long PIC_CODE_DELETE; // 16
        static const ::CORBA::Long VMS_LIB_CATE_CHANGE; // 17
        static const ::CORBA::Long VMS_LIB_MSG_CHANGE; // 18
        static const ::CORBA::Long UPDATE_ZONE_LIST; // 19
        static const ::CORBA::Long MAPPING_UPDATE_SA_DET; // 20
        static const ::CORBA::Long MAPPING_UPDATE_WCS_LINK; // 21
        static const ::CORBA::Long MAPPING_UPDATE_REGION_LIST; // 22
        static const ::CORBA::Long UPDATE_EWAY_LIST; // 23
        static const ::CORBA::Long UPDATE_IR_LABELS; // 24
        static const ::CORBA::Long UPDATE_FAX_TEMPLATE; // 25
        static const ::CORBA::Long PTZ_LOCK; // 26
        static const ::CORBA::Long TECH_ALARM_NEW_EMAS; // 32
        static const ::CORBA::Long TECH_ALARM_NEW_GLIDE; // 33
        static const ::CORBA::Long TECH_ALARM_NEW_JEYE; // 34
        static const ::CORBA::Long TECH_ALARM_REPLACE_EMAS; // 35
        static const ::CORBA::Long TECH_ALARM_REPLACE_GLIDE; // 36
        static const ::CORBA::Long TECH_ALARM_REPLACE_JEYE; // 37
        static const ::CORBA::Long TECH_ALARM_ACK_EMAS; // 38
        static const ::CORBA::Long TECH_ALARM_ACK_GLIDE; // 39
        static const ::CORBA::Long TECH_ALARM_ACK_JEYE; // 40
        static const ::CORBA::Long TECH_ALARM_UPDATE_GLIDE; // 41
        static const ::CORBA::Long TECH_ALARM_CLOSE_EMAS; // 42
        static const ::CORBA::Long TECH_ALARM_CLOSE_GLIDE; // 43
        static const ::CORBA::Long TECH_ALARM_CLOSE_JEYE; // 44
        static const ::CORBA::Long TECH_ALARM_FALSE; // 45
        static const ::CORBA::Long TECH_ALARM_CLOSE_EMAS_WITHOUT_ACK; // 46
        static const ::CORBA::Long TECH_ALARM_CLOSE_GLIDE_WITHOUT_ACK; // 47
        static const ::CORBA::Long TECH_ALARM_CLOSE_JEYE_WITHOUT_ACK; // 48
        static const ::CORBA::Long TECH_ALARM_CLOSE_TTDTHRESHOLD_WITHOUT_ACK; // 49
        static const ::CORBA::Long TECH_ALARM_NEW_TTDTHRESHOLD; // 50
        static const ::CORBA::Long TECH_ALARM_ACK_TTDTHRESHOLD; // 51
        static const ::CORBA::Long TECH_ALARM_CLOSE_TTDTHRESHOLD; // 52
        static const ::CORBA::Long TECH_ALARM_REPLACE_TTDTHRESHOLD; // 53
        static const ::CORBA::Long READING_ALARM_FIRE_NEW; // 143
        static const ::CORBA::Long READING_ALARM_PMCS_NEW; // 144
        static const ::CORBA::Long READING_ALARM_FIRE_ACK; // 146
        static const ::CORBA::Long READING_ALARM_PMCS_ACK; // 147
        static const ::CORBA::Long READING_ALARM_FIRE_CLOSE; // 149
        static const ::CORBA::Long READING_ALARM_PMCS_CLOSE; // 150
        static const ::CORBA::Long READING_ALARM_FIRE_CLOSE_WITHOUT_ACK; // 249
        static const ::CORBA::Long READING_ALARM_PMCS_CLOSE_WITHOUT_ACK; // 250
        static const ::CORBA::Long READING_ALARM_FIRE_REPLACE; // 251
        static const ::CORBA::Long READING_ALARM_PMCS_REPLACE; // 252
        static const ::CORBA::Long NOTIFY_ALARM_LIST; // 152
        static const ::CORBA::Long TRAFFIC_ALERT_NEW_EMAS; // 153
        static const ::CORBA::Long TRAFFIC_ALERT_NEW_GLIDE; // 154
        static const ::CORBA::Long TRAFFIC_ALERT_NEW_AID; // 155
        static const ::CORBA::Long TRAFFIC_ALERT_ACK_EMAS; // 156
        static const ::CORBA::Long TRAFFIC_ALERT_ACK_GLIDE; // 157
        static const ::CORBA::Long TRAFFIC_ALERT_ACK_AID; // 158
        static const ::CORBA::Long TRAFFIC_ALERT_UPDATE_EMAS; // 159
        static const ::CORBA::Long TRAFFIC_ALERT_UPDATE_GLIDE; // 160
        static const ::CORBA::Long TRAFFIC_ALERT_UPDATE_AID; // 161
        static const ::CORBA::Long TRAFFIC_ALERT_NEW_EA; // 162
        static const ::CORBA::Long TRAFFIC_ALERT_ACK_EA; // 163
        static const ::CORBA::Long TRAFFIC_ALERT_UPDATE_EA; // 164
        static const ::CORBA::Long NOTIFY_ALERT_LIST; // 62
        static const ::CORBA::Long IR_KEY; // 63
        static const ::CORBA::Long IR_CLOSURE; // 64
        static const ::CORBA::Long IR_FINISH; // 65
        static const ::CORBA::Long IR_ANTICIPATED_TIMER; // 66
        static const ::CORBA::Long IR_SPEED; // 166
        static const ::CORBA::Long PP_SCHEDULE_TIMER; // 67
        static const ::CORBA::Long NOTIFY_JET_FAN_THRESHOLD; // 800
        static const ::CORBA::Long PP_RESPONSE_TRIGGERED; // 68
        static const ::CORBA::Long UPDATE_SITE_LOCKLIST; // 69
        static const ::CORBA::Long UPDATE_ALL_LOCKLIST; // 70
        static const ::CORBA::Long EMAS_TRAFFIC_MEASURE; // 71
        static const ::CORBA::Long EMAS_EQT_STATUS_LIST; // 72
        static const ::CORBA::Long SYSTEM_PROBLEM; // 73
        static const ::CORBA::Long EMAS_SYSTEM_PROBLEM; // 173
        static const ::CORBA::Long SWITCH_TEM; // 74
        static const ::CORBA::Long SWITCH_IW_GIS; // 75
        static const ::CORBA::Long SWITCH_IW_GIS_DEM; // 175
        static const ::CORBA::Long SWITCH_TO_PCM; // 76
        static const ::CORBA::Long TTD_THRESHOLD_UPDATE; // 77
        static const ::CORBA::Long TAGGED_EQT_EXISTENCE; // 78
        static const ::CORBA::Long TRAFFICE_MEASURE_FUSED_NOTIFY; // 79
        static const ::CORBA::Long RTATTRIBUTE_INFO; // 80
        static const ::CORBA::Long RTATTRIBUTE_INFO_PCM; // 81
        static const ::CORBA::Long IRELSID; // 82
        static const ::CORBA::Long PMCS_MEASURE_INFO; // 83
        static const ::CORBA::Long FIRE_PROCESS_BEGIN; // 84
        static const ::CORBA::Long FIRE_PROCESS_END; // 85
        static const ::CORBA::Long REFRESH_GIS; // 86
        static const ::CORBA::Long HIS_IR_COMMENTS_UPDATE; // 87
        static const ::CORBA::Long NOTIFY_IR_LIST; // 88
        static const ::CORBA::Long NOTIFY_T3_TO_BEGIN; // 89
        static const ::CORBA::Long NOTIFY_T3_ENDED; // 90
        static const ::CORBA::Long NOTIFY_AID_STATUS_CHANGED; // 91
        static const ::CORBA::Long NOTIFY_IP_MANUAL; // 92
        static const ::CORBA::Long NOTIFY_AP_MANUAL; // 93
        static const ::CORBA::Long NOTIFY_IP_WithGlideCmd; // 94
        static const ::CORBA::Long EMAS_VMS_UPDATE; // 95
        static const ::CORBA::Long ST_COLOR_VMS_UPDATE; // 96
        static const ::CORBA::Long UMH_OPE_STATUS; // 501
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_EMAS; // 502
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_GLIDE; // 503
        static const ::CORBA::Long UMH_ALARM_SEND_WAIT_EMAS; // 504
        static const ::CORBA::Long UMH_ALARM_SEND_WAIT_GLIDE; // 505
        static const ::CORBA::Long UMH_ALARM_SEND_FAILED_EMAS; // 506
        static const ::CORBA::Long UMH_ALARM_SEND_FAILED_GLIDE; // 507
        static const ::CORBA::Long UMH_ALARM_SEND_CANCEL_EMAS; // 508
        static const ::CORBA::Long UMH_ALARM_SEND_CANCEL_GLIDE; // 509
        static const ::CORBA::Long UMH_STATIC_DATA_CHANGED; // 510
        static const ::CORBA::Long UMH_WORK_ORDER_NEW; // 511
        static const ::CORBA::Long UMH_WORK_ORDER_UPDATE; // 512
        static const ::CORBA::Long UMH_WORK_ORDER_REMOVE; // 513
        static const ::CORBA::Long UMH_WORK_ORDER_72hr_NEW; // 514
        static const ::CORBA::Long UMH_WORK_ORDER_72hr_UPDATE; // 515
        static const ::CORBA::Long UMH_WORK_ORDER_72hr_REMOVE; // 516
        static const ::CORBA::Long UMH_EMASCALLIN_NEW; // 517
        static const ::CORBA::Long UMH_EMASCALLIN_UPDATE; // 518
        static const ::CORBA::Long UMH_GLIDECALLIN_NEW; // 519
        static const ::CORBA::Long UMH_GLIDECALLIN_UPDATE; // 520
        static const ::CORBA::Long MCE_SIGNBOARD_IMAGE; // 529
        static const ::CORBA::Long KPE_IR_OPEN; // 530
        static const ::CORBA::Long KPE_Equipment_Refresh; // 531
        static const ::CORBA::Long UPDATE_SEND_EXT_LINK; // 532
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_JEYE; // 533
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_PMCS; // 534
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_FIRE; // 535
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_THRESHOLD; // 537
        static const ::CORBA::Long TECH_ALARM_JEYECALLIN_NEW; // 571
        static const ::CORBA::Long TECH_ALARM_JEYECALLIN_UPDATE; // 572
        static const ::CORBA::Long TECH_ALARM_THRESHOLDCALLIN_NEW; // 581
        static const ::CORBA::Long TECH_ALARM_THRESHOLDCALLIN_UPDATE; // 582
        static const ::CORBA::Long READING_ALARM_PMCSCALLIN_NEW; // 601
        static const ::CORBA::Long READING_ALARM_PMCSCALLIN_UPDATE; // 602
        static const ::CORBA::Long READING_ALARM_FIRECALLIN_NEW; // 611
        static const ::CORBA::Long READING_ALARM_FIRECALLIN_UPDATE; // 612
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_ST; // 633
        static const ::CORBA::Long TECH_ALARM_STCALLIN_NEW; // 634
        static const ::CORBA::Long TECH_ALARM_STCALLIN_UPDATE; // 635
        static const ::CORBA::Long TECH_ALARM_NEW_ST; // 636
        static const ::CORBA::Long TECH_ALARM_UPDATE_ST; // 637
        static const ::CORBA::Long TECH_ALARM_CLOSE_ST; // 638
        static const ::CORBA::Long TECH_ALARM_ACK_ST; // 639
        static const ::CORBA::Long TECH_ALARM_CLOSE_ST_WITHOUT_ACK; // 640
        static const ::CORBA::Long TRAFFIC_ALERT_NEW_ST; // 641
        static const ::CORBA::Long TRAFFIC_ALERT_ACK_ST; // 642
        static const ::CORBA::Long TRAFFIC_ALERT_UPDATE_ST; // 643
        static const ::CORBA::Long READING_ALARM_ST_NEW; // 644
        static const ::CORBA::Long READING_ALARM_ST_ACK; // 645
        static const ::CORBA::Long READING_ALARM_ST_CLOSE; // 646
        static const ::CORBA::Long READING_ALARM_ST_CLOSE_WITHOUT_ACK; // 647
        static const ::CORBA::Long READING_ALARM_ST_REPLACE; // 648
        static const ::CORBA::Long READING_ALARM_STCALLIN_NEW; // 649
        static const ::CORBA::Long READING_ALARM_STCALLIN_UPDATE; // 650
        static const ::CORBA::Long UMH_READING_ALARM_SEND_SUCCESS_ST; // 651
        static const ::CORBA::Long ST_Equipment_Refresh; // 655
        static const ::CORBA::Long ITS_PIC_CODE_ADD; // 660
        static const ::CORBA::Long ITS_PIC_CODE_MODIFY; // 661
        static const ::CORBA::Long ITS_PIC_CODE_DELETE; // 662
        static const ::CORBA::Long ERS_Equipment_Refresh; // 665
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_ERS; // 666
        static const ::CORBA::Long TECH_ALARM_NEW_ERS; // 667
        static const ::CORBA::Long TECH_ALARM_UPDATE_ERS; // 668
        static const ::CORBA::Long TECH_ALARM_CLOSE_ERS; // 669
        static const ::CORBA::Long TECH_ALARM_ACK_ERS; // 670
        static const ::CORBA::Long TECH_ALARM_CLOSE_ERS_WITHOUT_ACK; // 671
        static const ::CORBA::Long EMAS_NO_RT_NEW; // 675
        static const ::CORBA::Long UMH_ALARM_SEND_SUCCESS_EA; // 680
        static const ::CORBA::Long TECH_ALARM_EACALLIN_NEW; // 681
        static const ::CORBA::Long TECH_ALARM_EACALLIN_UPDATE; // 682
        static const ::CORBA::Long TECH_ALARM_NEW_EA; // 683
        static const ::CORBA::Long TECH_ALARM_UPDATE_EA; // 684
        static const ::CORBA::Long TECH_ALARM_CLOSE_EA; // 685
        static const ::CORBA::Long TECH_ALARM_ACK_EA; // 686
        static const ::CORBA::Long TECH_ALARM_CLOSE_EA_WITHOUT_ACK; // 687
        static const ::CORBA::Long TECH_ALARM_REPLACE_EA; // 688
        static const ::CORBA::Long VMS_MESSAGE_UPDATE_CVMS; // 690
        static const ::CORBA::Long VMS_MESSAGE_UPDATE_RVMS; // 691
        static const ::CORBA::Long VMS_MESSAGE_UPDATE_VMS1; // 692
        static const ::CORBA::Long VMS_MESSAGE_UPDATE_VMS2; // 693
        static const ::CORBA::Long TECH_ALARM_ITPTCALLIN_NEW; // 700
        static const ::CORBA::Long TECH_ALARM_ITPTCALLIN_UPDATE; // 701
        static const ::CORBA::Long TECH_ALARM_ITPTCALLIN_CLOSE; // 702
        static const ::CORBA::Long TECH_ALARM_ITPTCALLIN_ACK; // 703
        static  const ::CORBA::TypeInfo *_desc();
        virtual const ::CORBA::TypeInfo *_type_info() const;
        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
        static ::CORBA::Object*_factory();
        OIE_IW_Event_ptr _this();
        static OIE_IW_Event_ptr _duplicate(OIE_IW_Event_ptr _obj) {
          if (_obj) _obj->_ref();
          return _obj;
        }
        static OIE_IW_Event_ptr _nil() { return (OIE_IW_Event_ptr)NULL; }
        static OIE_IW_Event_ptr _narrow(::CORBA::Object* _obj);
        static OIE_IW_Event_ptr _clone(OIE_IW_Event_ptr _obj) {
          ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
          #if defined(_HPCC_BUG)
            return _narrow(_obj_var.operator ::CORBA::Object_ptr());
          #else
            return _narrow(_obj_var);
          #endif  // _HPCC_BUG
        }
        static OIE_IW_Event_ptr _bind(const char *_object_name = (const char*)NULL,
                                      const char *_host_name = (const char*)NULL,
                                      const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                      ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        static OIE_IW_Event_ptr _bind(const char *_poa_name,
                                      const ::CORBA::OctetSequence& _id,
                                      const char *_host_name = (const char*)NULL,
                                      const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                      ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

        friend VISostream& _marshal_in(VISostream& _strm, const OIE_IW_Event_ptr _obj);
        friend VISistream& _marshal_out(VISistream& _strm, OIE_IW_Event_ptr& _obj);
      };

      class OIE_IW_Event_ops;
      typedef OIE_IW_Event_ops* OIE_IW_Event_ops_ptr;

      class  OIE_IW_Event_ops  {
       public:
        OIE_IW_Event_ops() {}
        virtual ~OIE_IW_Event_ops () {}

        static const VISOps_Info *_desc();
        static OIE_IW_Event_ops_ptr _nil() { return (OIE_IW_Event_ops_ptr)NULL; }
        static OIE_IW_Event_ops_ptr _downcast(PortableServer::ServantBase* _servant);
      protected:
        static const VISOps_Info _ops_info;
      };

      // declare marshal operations
      VISistream& _marshal_out(VISistream& s, IWOI_Constants_ptr& v);
      VISostream& _marshal_in(VISostream& s, const IWOI_Constants_ptr v);
      VISostream& _marshal_in(VISostream& s, const IWOI_Constants_var& v);
      VISistream& _marshal_out(VISistream& s, IWOI_Constants_var& v);
      VISistream& _marshal_out(VISistream& s, OIE_IW_Event_ptr& v);
      VISostream& _marshal_in(VISostream& s, const OIE_IW_Event_ptr v);
      VISostream& _marshal_in(VISostream& s, const OIE_IW_Event_var& v);
      VISistream& _marshal_out(VISistream& s, OIE_IW_Event_var& v);
      // end of marshal operations decl.
    }
    namespace oie {
      namespace corba {
        #ifndef itransport_oim_oie_corba_IW_OIE_Interface_var_
        #define itransport_oim_oie_corba_IW_OIE_Interface_var_

        class  IW_OIE_Interface;

        typedef IW_OIE_Interface* IW_OIE_Interface_ptr;
        typedef IW_OIE_Interface_ptr IW_OIE_InterfaceRef;
        // forward declare stream opeartions 
         VISistream& _marshal_out(VISistream&, IW_OIE_Interface_ptr&);
         VISostream& _marshal_in(VISostream&, const IW_OIE_Interface_ptr);
        class  IW_OIE_Interface_out;

        class  IW_OIE_Interface_var : public ::CORBA::_var {
        friend class IW_OIE_Interface_out;
         private:
          IW_OIE_Interface_ptr _ptr;

         public:
          IW_OIE_Interface_var();
          IW_OIE_Interface_var(IW_OIE_Interface_ptr);
          IW_OIE_Interface_var(const IW_OIE_Interface_var &);
          virtual ~IW_OIE_Interface_var();

          static IW_OIE_Interface_ptr _duplicate(IW_OIE_Interface_ptr);
          static void _release(IW_OIE_Interface_ptr);

          IW_OIE_Interface_var& operator=(const IW_OIE_Interface_var& _var);
          IW_OIE_Interface_var& operator=(IW_OIE_Interface_ptr);

          operator IW_OIE_Interface*() const { return _ptr; }
          IW_OIE_Interface* operator->() const { return _ptr; }

          IW_OIE_Interface_ptr in() const { return _ptr; }
          IW_OIE_Interface_ptr& inout() { return _ptr; }
          IW_OIE_Interface_ptr& out();
          IW_OIE_Interface_ptr _retn();

          friend VISostream& _marshal_in(VISostream&, const IW_OIE_Interface_var&);
          friend VISistream& _marshal_out(VISistream&, IW_OIE_Interface_var&);

        };
        class  IW_OIE_Interface_out {
          private:
            IW_OIE_Interface_ptr& _ptr;
            static IW_OIE_Interface* _nil() { return (IW_OIE_Interface*)NULL; }

            void operator=(const IW_OIE_Interface_out&);
            void operator=(const IW_OIE_Interface_var&);
          public:
            IW_OIE_Interface_out(const IW_OIE_Interface_out& _o) : _ptr(_o._ptr) {}
            IW_OIE_Interface_out(IW_OIE_Interface_ptr& _p) : _ptr(_p) {
              _ptr = _nil();
            }
            IW_OIE_Interface_out(IW_OIE_Interface_var& _v) : _ptr(_v._ptr) {
              _v = _nil();
            }
            IW_OIE_Interface_out& operator=(IW_OIE_Interface* _p) {
              _ptr = _p;
              return *this;
            }
            operator IW_OIE_Interface_ptr&() { return _ptr; }
            IW_OIE_Interface_ptr& ptr() { return _ptr; }
            IW_OIE_Interface* operator->() { return _ptr; }
        };

        #endif // itransport_oim_oie_corba_IW_OIE_Interface_var_

        // idl interface: itransport::oim::oie::corba::IW_OIE_Interface
        class  IW_OIE_Interface : public virtual CORBA_Object {
         private:
          static const ::CORBA::TypeInfo _class_info;
          void operator=(const IW_OIE_Interface&) {}

          protected:
          IW_OIE_Interface();
          IW_OIE_Interface(const IW_OIE_Interface& ref);

         public:
          typedef IW_OIE_Interface_ptr _ptr_type;
          typedef IW_OIE_Interface_var _var_type;

          virtual ~IW_OIE_Interface();
          static  const ::CORBA::TypeInfo *_desc();
          virtual const ::CORBA::TypeInfo *_type_info() const;
          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
          static ::CORBA::Object*_factory();
          IW_OIE_Interface_ptr _this();
          static IW_OIE_Interface_ptr _duplicate(IW_OIE_Interface_ptr _obj) {
            if (_obj) _obj->_ref();
            return _obj;
          }
          static IW_OIE_Interface_ptr _nil() { return (IW_OIE_Interface_ptr)NULL; }
          static IW_OIE_Interface_ptr _narrow(::CORBA::Object* _obj);
          static IW_OIE_Interface_ptr _clone(IW_OIE_Interface_ptr _obj) {
            ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
            #if defined(_HPCC_BUG)
              return _narrow(_obj_var.operator ::CORBA::Object_ptr());
            #else
              return _narrow(_obj_var);
            #endif  // _HPCC_BUG
          }
          static IW_OIE_Interface_ptr _bind(const char *_object_name = (const char*)NULL,
                                            const char *_host_name = (const char*)NULL,
                                            const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                            ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          static IW_OIE_Interface_ptr _bind(const char *_poa_name,
                                            const ::CORBA::OctetSequence& _id,
                                            const char *_host_name = (const char*)NULL,
                                            const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                            ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          virtual ::CORBA::Long CO_GetConfig_IWUser(IWUserConfigStructSeq_out _iw_user_lst);
          virtual ::CORBA::Long CO_GetConfig_IWFunc(IWFuncConfigStructSeq_out _iw_func_lst);
          virtual ::CORBA::Long CO_GetConfig_IWUserProfile(IWUserProfileConfigStructSeq_out _profile_lst);
          virtual ::CORBA::Long CO_Add_IWUser(const char* _userid,
                                              const IWUserConfigStruct& _iw_user_info);
          virtual ::CORBA::Long CO_Modify_IWUser(const char* _userid,
                                                 const IWUserConfigStruct& _iw_user_info);
          virtual ::CORBA::Long CO_Delete_IWUser(const char* _userid,
                                                 const char* _iw_user_id);
          virtual ::CORBA::Long CO_Add_IWUserProfile(const char* _userid,
                                                     const IWUserProfileConfigStruct& _profile_info);
          virtual ::CORBA::Long CO_Modify_IWUserProfile(const char* _userid,
                                                        const IWUserProfileConfigStruct& _profile_info);
          virtual ::CORBA::Long CO_Delete_IWUserProfile(const char* _userid,
                                                        const char* _profile_id);
          virtual ::CORBA::Long CO_GetConfig_TTDThreshold(TTDThresholdStructSeq_out _thrd_lst);
          virtual ::CORBA::Long CO_Get_TTDThreshold(const char* _eqt_id,
                                                    TTDThresholdStruct_out _thrd_lst);
          virtual ::CORBA::Long CO_Modify_TTDThreshold(const char* _userid,
                                                       const char* _eqt_id,
                                                       const TTDThresholdStruct& _thrd);
          virtual ::CORBA::Long CO_GetFactor_TTDThreshold(::CORBA::Float_out _max_factor,
                                                          ::CORBA::Float_out _min_factor);
          virtual ::CORBA::Long CO_Get_VMSDefMsg(const char* _eqt_id,
                                                 ::CORBA::String_out _def_msg);
          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_Eway(const char* _vms_type,
                                                         ::CORBA::Short _eway_code,
                                                         StringList_out _eqt_id_lst,
                                                         StringList_out _def_msg_lst);
          virtual ::CORBA::Long CO_Modify_VMSDefMsg(const char* _userid,
                                                    const char* _eqt_id,
                                                    const char* _def_msg);
          virtual ::CORBA::Long CO_GetConfig_Recipients(RecipientStructSeq_out _recp_lst);
          virtual ::CORBA::Long CO_GetConfig_RecipientGroups(RecipientGroupStructSeq_out _grp_lst);
          virtual ::CORBA::Long CO_GetConfig_RGMappings(RGMappingStructSeq_out _rg_lst);
          virtual ::CORBA::Long CO_Add_Recipient(const char* _userid,
                                                 const RecipientStruct& _recp);
          virtual ::CORBA::Long CO_Modify_Recipient(const char* _userid,
                                                    const RecipientStruct& _recp);
          virtual ::CORBA::Long CO_Delete_Recipient(const char* _userid,
                                                    const char* _recp_name);
          virtual ::CORBA::Long CO_Add_RecipientGroup(const char* _userid,
                                                      const RecipientGroupStruct& _rg);
          virtual ::CORBA::Long CO_Delete_RecipientGroup(const char* _userid,
                                                         const char* _grp_id);
          virtual ::CORBA::Long CO_UpdateList_RGMapping(const char* _userid,
                                                        const RGMappingStructSeq& _rg_lst);
          virtual ::CORBA::Long CO_GetConfig_PicCode(PicCodeStructSeq_out _picc_lst);
          virtual ::CORBA::Long CO_Add_PicCode(const char* _userid,
                                               const PicCodeStruct& _picc);
          virtual ::CORBA::Long CO_Modify_PicCode(const char* _userid,
                                                  const PicCodeStruct& _picc);
          virtual ::CORBA::Long CO_Delete_PicCode(const char* _userid,
                                                  ::CORBA::Short _code_id);
          virtual ::CORBA::Long CO_GetConfig_VmsMsgCate(VMSMsgCateStructSeq_out _cate_lst);
          virtual ::CORBA::Long CO_Get_TIDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TID_Seq_out _tidseq);
          virtual ::CORBA::Long CO_Get_TMDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TMD_Seq_out _tmdseq);
          virtual ::CORBA::Long CO_Get_TEDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TED_Seq_out _tedseq);
          virtual ::CORBA::Long CO_Get_TTDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TTD_Seq_out _ttdseq);
          virtual ::CORBA::Long CO_Add_VMSCategory(const char* _userid,
                                                   const char* _cate_name,
                                                   ::CORBA::Long_out _cate_lbl);
          virtual ::CORBA::Long CO_Rename_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl,
                                                      const char* _cate_name);
          virtual ::CORBA::Long CO_Delete_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl);
          virtual ::CORBA::Long CO_UpdateList_TIDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TID_Seq& _tidseq);
          virtual ::CORBA::Long CO_UpdateList_TMDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TMD_Seq& _tmdseq);
          virtual ::CORBA::Long CO_UpdateList_TEDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TED_Seq& _tedseq);
          virtual ::CORBA::Long CO_UpdateList_TTDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TTD_Seq& _ttdseq);
          virtual ::CORBA::Long CO_Import_VMSLibrary(const char* _userid,
                                                     const StringSeq& _msg_lst);
          virtual ::CORBA::Long CO_Export_VMSLibrary(const char* _userid,
                                                     StringSeq_out _msg_lst);
          virtual ::CORBA::Long CO_GetConfig_Eway(EWayConfigStructSeq_out _eway_lst);
          virtual ::CORBA::Long CO_GetConfig_GlideRegion(RegionStructSeq_out _reg_lst);
          virtual ::CORBA::Long CO_GetConfig_GlideSite(GlideSiteStructSeq_out _site_lst);
          virtual ::CORBA::Long CO_GetConfig_EmasEquipMapping(EmasEqtLinkMappingStructSeq_out _wcs_link_lst);
          virtual ::CORBA::Long CO_Get_GlideDetLinkMapping(::CORBA::Long _site_id,
                                                           ::CORBA::Short _det_id,
                                                           ::CORBA::Long_out _link_id);
          virtual ::CORBA::Long CO_GetConfig_SaDetMapping(GlideSaDetMappingStructSeq_out _sa_det_lst);
          virtual ::CORBA::Long CO_GetConfig_Zone(ZoneStructSeq_out _zone_lst);
          virtual ::CORBA::Long CO_GetConfig_ZoneCoverage(ZoneCoverageSeq_out _zone_coverage_lst);
          virtual ::CORBA::Long CO_Get_EqtZone(const char* _eqt_id,
                                               ::CORBA::Octet_out _zone_id);
          virtual ::CORBA::Long CO_Get_NodeZone(::CORBA::Long _node_id,
                                                ::CORBA::Octet_out _zone_id);
          virtual ::CORBA::Long CO_GetConfig_FireAreaList(StringList_out _fire_area_lst);
          virtual ::CORBA::Long CO_GetConfig_FireAreaPlanMapping(FireAreaPlanMappingSeq_out _fire_area_plan_lst);
          virtual ::CORBA::Long CO_GetConfig_IrLabelData(IR_Label _lbl_type,
                                                         ::CORBA::Any_out _lbl_lst);
          virtual ::CORBA::Long CO_UpdateList_IrLabelData(const char* _userid,
                                                          IR_Label _lbl_type,
                                                          const ::CORBA::Any& _lbl_lst);
          virtual ::CORBA::Long CO_Get_FaxTempl(const char* _templ_type,
                                                FaxIrItemStructSeq_out _fax_itm_lst);
          virtual ::CORBA::Long CO_Update_FaxTempl(const char* _userid,
                                                   const char* _templ_type,
                                                   const FaxIrItemStructSeq& _fax_itm_lst);
          virtual ::CORBA::Long CO_GetConfig_PTZLockStatus(StringSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Set_PTZLockStatus(const char* _userid,
                                                     const char* _eqt_id,
                                                     ::CORBA::Short _lock_stat);
          virtual ::CORBA::Long CO_GetConfig_CyclePlans(const char* _region,
                                                        ::CORBA::UShort _ss_no,
                                                        CyclePlanStructSeq_out _cp_lst);
          virtual ::CORBA::Long CO_GetConfig_SplitPlans(::CORBA::UShort _site_id,
                                                        SiteSplitPlanStruct_out _sp_lst);
          virtual ::CORBA::Long CO_GetConfig_LinkPlans(const char* _region,
                                                       ::CORBA::UShort _ss_no,
                                                       LinkPlanStructSeq_out _lp_lst);
          virtual ::CORBA::Long CO_GetConfig_SiteOffsetPlans(::CORBA::UShort _site_id,
                                                             SiteOffsetPlanStructSeq_out _site_op_lst);
          virtual ::CORBA::Long CO_GetConfig_SSOffsetPlans(const char* _region,
                                                           ::CORBA::UShort _ss_no,
                                                           SSOffsetPlanStructSeq_out _ss_op_lst);
          virtual ::CORBA::Long CO_Get_JEyeCamList(JEyeCamInfoStructSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Get_EqtStatus(const char* _eqt_id,
                                                 ::CORBA::Any_out _status,
                                                 Equip_AckStatus_Seq_out _ackSeq);
          virtual ::CORBA::Long CO_Get_VideoMonitorList(VideoMonitorInfoStructSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Get_TaggedEqtList(EMASEqtInfoStructSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Get_EqtTaggingStatus(const char* _eqt_id,
                                                        Equip_Tagging_out _tagging_status);
          virtual ::CORBA::Long CO_Get_SitePlanStatus(::CORBA::Long _siteId,
                                                      SitePlan_Status_out _planStatus);
          virtual ::CORBA::Long CO_Get_SiteInventory(::CORBA::Long _siteId,
                                                     ::CORBA::String_out _tel_line_ref);
          virtual ::CORBA::Long CO_Get_SitePhaseTime(::CORBA::Long _siteId,
                                                     StringList_out _phaseId_lst,
                                                     LongList_out _phase_time);
          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl(const char* _User_ID,
                                                    const char* _Command_Id,
                                                    const char* _EquipmentId,
                                                    const char* _ControlTypeCode,
                                                    const char* _NewValue);
          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl_Tagging(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode,
                                                            ::CORBA::Short _NewValue,
                                                            const char* _Comments);
          virtual ::CORBA::Long CO_EMAS_Default_Remote_Ctrl(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode);
          virtual ::CORBA::Long CO_EMAS_Strategy_Ctrl(const char* _User_ID,
                                                      const char* _EquipmentId,
                                                      const char* _ControlTypeCode,
                                                      const char* _NewValue);
          virtual ::CORBA::Long CO_EMAS_Avalanche_Filter(const char* _User_Id,
                                                         const char* _Command_Id,
                                                         const AvalanchFilterStruct& _filter);
          virtual ::CORBA::Long CO_Get_AvalancheFilter(AvalanchFilterStruct_out _filter);
          virtual ::CORBA::UShort CO_GLIDE_SetCycleTime(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _cycleTime,
                                                        ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearCycleTimeLock(const char* _userid,
                                                              ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_SetSplitPlan(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _splitPlan,
                                                        ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearSplitPlanLock(const char* _userid,
                                                              ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_SetLinkPlan(const char* _userid,
                                                       ::CORBA::Long _siteId,
                                                       ::CORBA::UShort _linkPlan,
                                                       ::CORBA::UShort _offset,
                                                       ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearLinkPlanLock(const char* _userid,
                                                             ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_SetMD(const char* _userid,
                                                 ::CORBA::Long _siteId,
                                                 ::CORBA::UShort _select,
                                                 ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearMDLock(const char* _userid,
                                                       ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_SetActivePhaseSplit(const char* _userid,
                                                               ::CORBA::Long _siteId,
                                                               ::CORBA::Char _phaseId,
                                                               ::CORBA::Short _splitChange,
                                                               ::CORBA::UShort _changeType,
                                                               ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearActivePhaseSplitLock(const char* _userid,
                                                                     ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_SetOffsetPlan(const char* _userid,
                                                         ::CORBA::Long _siteId,
                                                         ::CORBA::UShort _offsetPlan,
                                                         ::CORBA::UShort _lockTime);
          virtual ::CORBA::UShort CO_GLIDE_ClearOffsetPlanLock(const char* _userid,
                                                               ::CORBA::Long _siteId);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteFullStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             SiteFullStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteSummaryStatus(const char* _userid,
                                                                ::CORBA::Long _siteId,
                                                                SiteSummaryStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteAlarmStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SiteAlarmStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSitePhaseStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SitePhaseStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSitePlanStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             SitePlanStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteFlagsStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SiteFlagsStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteSignalGroupStatus(const char* _userid,
                                                                    ::CORBA::Long _siteId,
                                                                    SiteSignalGroupStatusStruct_out _siteStatus);
          virtual ::CORBA::UShort CO_GLIDE_GetSiteCycleTimeStatus(const char* _userid,
                                                                  ::CORBA::Long _siteId,
                                                                  ::CORBA::UShort_out _nomCl,
                                                                  ::CORBA::UShort_out _reqCl);
          virtual ::CORBA::Long CO_Get_APS_Change_Limit(::CORBA::Short_out _limit);
          virtual ::CORBA::Long CO_Get_Lock_Duration(::CORBA::Short_out _minutes);
          virtual ::CORBA::Long CO_Get_Action_List(const char* _userid,
                                                   const char* _regionID,
                                                   StringSeq_out _act_list);
          virtual ::CORBA::Long CO_Get_Command_List(const char* _userid,
                                                    const char* _actionID,
                                                    StringSeq_out _cmd_list);
          virtual ::CORBA::Long CO_GetCurrentTechAlarms(Tech_Alarm_Seq_out _alarm_lst);
          virtual ::CORBA::Long CO_TechAlarm_Ack(const char* _userid,
                                                 const char* _alarmID);
          virtual ::CORBA::Long CO_TechAlarm_Clear(const char* _userid,
                                                   const char* _alarmID);
          virtual ::CORBA::Long CO_ReadingAlarm_Clear(const char* _userid,
                                                      const char* _alarmID);
          virtual ::CORBA::Long CO_TechAlarm_False(const char* _userid,
                                                   const char* _alarmID);
          virtual ::CORBA::Long CO_GetCurrentReadingAlarms(Reading_Alarm_Seq_out _alarm_lst);
          virtual ::CORBA::Long CO_Reading_Alarm_Ack(const char* _userid,
                                                     const char* _alarmID);
          virtual ::CORBA::Long CO_GetHistTechAlarms(const char* _AlarmSource,
                                                     ::CORBA::LongLong _StartDate,
                                                     ::CORBA::LongLong _EndDate,
                                                     Tech_Alarm_Seq_out _alarm_lst);
          virtual ::CORBA::Long CO_GetConfig_EmasTechAlarmDesc(EmasTechAlarmDescStructSeq_out _eta_desc_lst);
          virtual ::CORBA::Long CO_GetConfig_GlideTechAlarmDesc(GlideTechAlarmDescStructSeq_out _eta_desc_lst);
          virtual ::CORBA::Long CO_GetCurrentTrafficAlerts(Traffic_Alert_Seq_out _alert_lst);
          virtual ::CORBA::Long CO_TrafficAlert_Ack(const char* _userid,
                                                    const char* _alertID,
                                                    ::CORBA::Char _qualif);
          virtual ::CORBA::Long CO_GetHistTrafficAlerts(const char* _AlertSource,
                                                        ::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        Traffic_Alert_Seq_out _alert_lst);
          virtual ::CORBA::Long CO_ViewTrafficAlert(const char* _userid,
                                                    const char* _alertID,
                                                    const char* _monID);
          virtual ::CORBA::Long CO_IR_New(const char* _userid,
                                          const Itpt_IR& _ir);
          virtual ::CORBA::Long CO_IR_Hist_Update(const char* _userid,
                                                  const Itpt_IR& _ir);
          virtual ::CORBA::Long CO_IR_Update(const char* _userid,
                                             const Itpt_IR& _ir,
                                             ::CORBA::Short _changed_part);
          virtual ::CORBA::Long CO_IR_Closure(const char* _userid,
                                              const Itpt_IR& _ir,
                                              ::CORBA::Short _changed_part);
          virtual ::CORBA::Long CO_IR_Finish(const char* _userid,
                                             ::CORBA::Long _irID);
          virtual ::CORBA::Long CO_IR_Delete(const char* _userid,
                                             ::CORBA::Long _irID);
          virtual ::CORBA::Long CO_IR_RemoveFromWeb(const char* _userid,
                                                    ::CORBA::Long _irID);
          virtual ::CORBA::Long CO_IP_Activate(const char* _userid,
                                               ::CORBA::Long _irID,
                                               ::CORBA::Long _ipID,
                                               const char* _execID,
                                               const IPCmdList& _cmd_list);
          virtual ::CORBA::Long CO_GetIR(const char* _userid,
                                         ::CORBA::Long _irID, Itpt_IR_out _ir,
                                         ::CORBA::Boolean_out _edit_flag);
          virtual ::CORBA::Long CO_ReleaseIR(const char* _userid,
                                             ::CORBA::Long _irID);
          virtual ::CORBA::Long CO_GetCurrentIRList(Itpt_IR_Seq_out _ir_list);
          virtual ::CORBA::Long CO_GetCurrentIRUser(const char* _current_userid,
                                                    ::CORBA::Long _irID,
                                                    ::CORBA::String_out _old_userid,
                                                    ::CORBA::String_out _iwID);
          virtual ::CORBA::Long CO_GetHistIRList(::CORBA::LongLong _start_date,
                                                 ::CORBA::LongLong _end_date,
                                                 Itpt_IR_Seq_out _ir_list);
          virtual ::CORBA::Long CO_GetHistIRListByPlatNum(const char* _plat_num,
                                                          ::CORBA::LongLong _start_date,
                                                          ::CORBA::LongLong _end_date,
                                                          Itpt_IR_Seq_out _ir_list);
          virtual ::CORBA::Long CO_GetHistIR(const char* _userid,
                                             ::CORBA::Long _irID,
                                             Itpt_IR_out _ir);
          virtual ::CORBA::Long CO_GetHistJunctionIR(const char* _userid,
                                                     ::CORBA::Long _irID,
                                                     Itpt_IR_Seq_out _ir);
          virtual ::CORBA::Long CO_Get_HistIPList(const char* _userid,
                                                  ::CORBA::Long _ir_id,
                                                  IP_Struct_List_out _ip_list);
          virtual ::CORBA::Long CO_GetIRIDByELSID(const char* _userid,
                                                  ::CORBA::Long _els_id);
          virtual ::CORBA::Long CO_ViewIR(const char* _userid,
                                          ::CORBA::Long _IRID,
                                          const char* _monID);
          virtual ::CORBA::Long CO_GetConfig_PrdPlanList(::CORBA::Short _pp_type,
                                                         ::CORBA::Short _pp_zone,
                                                         ::CORBA::Short _fire_mode,
                                                         ::CORBA::Short _activation_flag,
                                                         PrdPlanHeaderStructSeq_out _pp_lst);
          virtual ::CORBA::Long CO_Get_PrdPlan(::CORBA::Long _PPId,
                                               PrdPlanStruct_out _pp);
          virtual ::CORBA::Long CO_Get_JetFanList(EMJetFanListSeq_out _jflist);
          virtual ::CORBA::Long CO_GetConfig_SchPrdPlanList(SchedulePrdPlanStructSeq_out _sch_pp_lst);
          virtual ::CORBA::Long CO_Get_SchPrdPlan(::CORBA::Long _PPId,
                                                  SchedulePrdPlanStructSeq_out _sch_pp_lst);
          virtual ::CORBA::Long CO_Get_ResPrdPlan(::CORBA::Long _PPId,
                                                  ResponsePrdPlanStructSeq_out _res_pp_lst);
          virtual ::CORBA::Long CO_Add_PrdPlan(const char* _userid,
                                               const PrdPlanStruct& _pp,
                                               ::CORBA::Long_out _pp_id,
                                               ::CORBA::Long_out _external_id);
          virtual ::CORBA::Long CO_Modify_PrdPlan(const char* _userid,
                                                  const PrdPlanStruct& _pp);
          virtual ::CORBA::Long CO_Delete_PrdPlan(const char* _userid,
                                                  ::CORBA::Long _PP_ID);
          virtual ::CORBA::Long CO_Add_SchedulePrdPlan(const char* _userid,
                                                       const SchedulePrdPlanStruct& _sch_pp,
                                                       ::CORBA::Long_out _sch_id);
          virtual ::CORBA::Long CO_Modify_SchedulePrdPlan(const char* _userid,
                                                          const SchedulePrdPlanStruct& _sch_pp);
          virtual ::CORBA::Long CO_Delete_SchedulePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ScheduleID);
          virtual ::CORBA::Long CO_Add_ResponsePrdPlan(const char* _userid,
                                                       const ResponsePrdPlanStruct& _res_pp,
                                                       ::CORBA::Long_out _res_id);
          virtual ::CORBA::Long CO_Modify_ResponsePrdPlan(const char* _userid,
                                                          const ResponsePrdPlanStruct& _res_pp);
          virtual ::CORBA::Long CO_Delete_ResponsePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ResponseID);
          virtual ::CORBA::Long CO_PrdPlan_Activate(const char* _userid,
                                                    const PrdPlanHeaderStruct& _plan,
                                                    const char* _execID,
                                                    ::CORBA::Long _fireAreaID);
          virtual ::CORBA::Long CO_PrdPlan_Release(const char* _userid,
                                                   const PrdPlanHeaderStruct& _plan,
                                                   const char* _execID);
          virtual ::CORBA::Long CO_Get_FirePlans(::CORBA::Short _fire_area_id,
                                                 ::CORBA::Short _activation_flag,
                                                 PrdPlanStructSeq_out _pp_lst);
          virtual ::CORBA::Long CO_Put_LockList(const char* _iwID,
                                                const LockListStructSeq& _lock_list);
          virtual ::CORBA::Long CO_View_Cmd_Log(::CORBA::LongLong _start_date,
                                                ::CORBA::LongLong _end_date,
                                                const char* _user_id,
                                                const char* _type,
                                                HistCmdLogForViewingSeq_out _cmd_log);
          virtual ::CORBA::Long CO_Upload_Ope_Cmd_Log(const HistOpeCmdLogStructSeq& _cmd_log);
          virtual ::CORBA::Long CO_Upload_Eqp_Cmd_Log(const HistEqpCmdLogStructSeq& _cmd_log);
          virtual ::CORBA::Long CO_Upload_Ir_Cmd_Log(const HistIrCmdLogStructSeq& _cmd_log);
          virtual ::CORBA::Long CO_Upload_PP_Cmd_Log(const HistPPCmdLogStructSeq& _cmd_log);
          virtual ::CORBA::Long CO_User_Login(const char* _iw_id,
                                              const char* _user_id,
                                              const OctetList& _zone_id,
                                              const char* _profile_id,
                                              const char* _profile_desc,
                                              ::CORBA::Short _training_flag);
          virtual ::CORBA::Long CO_User_Logout(const char* _iw_id,
                                               const char* _user_id);
          virtual ::CORBA::Long CO_Get_CurrentZoneIwUserInfo(ZoneIwUserInfoStructSeq_out _cur_ziu_lst);
          virtual ::CORBA::Long CO_Force_User_Logout(const char* _superuser_id,
                                                     const char* _user_id);
          virtual ::CORBA::Long CO_Switch_TEM(const char* _user_id,
                                              ::CORBA::Short _onoff);
          virtual ::CORBA::Long CO_Switch_IW_GIS(const char* _user_id,
                                                 ::CORBA::Short _onoff);
          virtual ::CORBA::Long CO_Switch_to_PCM(const char* _user_id);
          virtual ::CORBA::Long CO_Shutdown_OIM(const char* _userid);
          virtual ::CORBA::Long CO_Cmd_Log(const char* _userid,
                                           const char* _cmd_type,
                                           const char* _cmd_detail);
          virtual ::CORBA::Long CO_Reload_OIE_Prop(const char* _userid);
          virtual ::CORBA::Long CO_DEM_Status(const char* _userid);
          virtual ::CORBA::Long CO_System_Status(const char* _iw_id,
                                                 System_Status_out _system_status);
          virtual ::CORBA::Long CO_Generate_FaxNo(const char* _userid);
          virtual ::CORBA::Long CO_StartT3(const char* _userid,
                                           ::CORBA::Boolean _start);
          virtual ::CORBA::Long CO_Get_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag);
          virtual ::CORBA::Long CO_Set_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag,
                                                  ::CORBA::Boolean _status);
          virtual ::CORBA::Long CO_Get_Hist_EquipmentStatus(const char* _userid,
                                                            ::CORBA::LongLong _startTime,
                                                            ::CORBA::LongLong _endTime,
                                                            His_Equip_Status_Seq_out _status);
          virtual ::CORBA::Long CO_Get_IPList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              IP_Struct_List_out _ip_list);
          virtual ::CORBA::Long CO_Get_IPCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ip_id,
                                                 IPCmdList_out _cmd_list);
          virtual ::CORBA::Long CO_IPCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ip_id,
                                                      IPCmdList& _cmd_list);
          virtual ::CORBA::Long CO_Get_APList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              AP_Struct_List_out _ap_list1,
                                              AP_Struct_List_out _ap_list2);
          virtual ::CORBA::Long CO_Get_APCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ap_id1,
                                                 APCmdList_out _cmd_list1,
                                                 ::CORBA::Long _ap_id2,
                                                 APCmdList_out _cmd_list2);
          virtual ::CORBA::Long CO_APCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ap_id1,
                                                      APCmdList& _cmd_list1,
                                                      ::CORBA::Long _ap_id2,
                                                      APCmdList& _cmd_list2);
          virtual ::CORBA::Long CO_AP_Activate(const char* _userid,
                                               ::CORBA::Long _ir_id,
                                               const char* _exec_id,
                                               ::CORBA::Long _ap_id1,
                                               const APCmdList& _cmd_list1,
                                               ::CORBA::Long _ap_id2,
                                               const APCmdList& _cmd_list2);
          virtual ::CORBA::Long CO_IP_Manual(const char* _userid,
                                             ::CORBA::Long _ir_id,
                                             ::CORBA::Boolean _manul);
          virtual ::CORBA::Long CO_GetHistReadingAlarms(::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        Reading_Alarm_Seq_out _alarm_lst);
          virtual ::CORBA::Long CO_GetIWPwdPolicy(::CORBA::Long_out _expiry_period,
                                                  ::CORBA::Long_out _grace_period,
                                                  ::CORBA::Long_out _retry_count);
          virtual ::CORBA::Long CO_WriteIWPwdPolicy(const char* _userid,
                                                    ::CORBA::Long _expiry_period,
                                                    ::CORBA::Long _grace_period,
                                                    ::CORBA::Long _retry_count);
          virtual ::CORBA::Long CO_GetEway_Config_VMS_Lib(const char* _userid,
                                                          Eway_Config_VMS_Lib_Seq_out _config_list);
          virtual ::CORBA::Long CO_IW_MSG(const char* _iwid, const char* _msg);
          virtual ::CORBA::Long CO_GetLandmark(const char* _user_id,
                                               const Itpt_IR& _ir,
                                               StringList_out _landMarks);
          virtual ::CORBA::Long CO_UMH_SendEMASAlarm(const char* _user_id,
                                                     const Tech_Alarm_EMAS& _alarm);
          virtual ::CORBA::Long CO_UMH_SendGLIDEAlarm(const char* _user_id,
                                                      const Tech_Alarm_GLIDE& _alarm);
          virtual ::CORBA::Long CO_UMH_SendOPEAlarm(const char* _user_id,
                                                    const ITPT_UMH_ITSAlarmOpen& _alarm);
          virtual ::CORBA::Long CO_UMH_CancelSending(const char* _user_id,
                                                     const char* _alarm_id);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EMAS(const char* _user_id,
                                                            const Tech_Alarm_EMAS& _alarm,
                                                            ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_GLIDE(const char* _user_id,
                                                             const Tech_Alarm_GLIDE& _alarm,
                                                             ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_False(const char* _user_id,
                                                         const char* _alarm_id);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_Close(const char* _user_id,
                                                         const char* _alarm_id);
          virtual ::CORBA::Long CO_UMH_CurrentWorkOrder(const char* _user_id,
                                                        UMH_ITPT_WO_List_out _wo_list);
          virtual ::CORBA::Long CO_UMH_WorkOrderChildren(const char* _user_id,
                                                         const char* _wo_id,
                                                         UMH_ITPT_WO_List_out _children);
          virtual ::CORBA::Long CO_UMH_HistWorkOrder72hr(const char* _user_id,
                                                         UMH_ITPT_WO_List_out _wo_list);
          virtual ::CORBA::Long CO_UMH_AnyWorkOrder(const char* _user_id,
                                                    const char* _wo_id,
                                                    UMH_ITPT_WO_out _wo);
          virtual ::CORBA::Long CO_UMH_HistWorkOrder(const char* _user_id,
                                                     ::CORBA::LongLong _startTime,
                                                     ::CORBA::LongLong _endTime,
                                                     UMH_ITPT_WO_List_out _wo_list);
          virtual ::CORBA::Long CO_UMH_CurrentOPEStatus(const char* _user_id,
                                                        OPE_Status_List_out _ope_list);
          virtual ::CORBA::Long CO_UMH_Get_FailureClass(const char* _iw_id,
                                                        UMH_FailureClass_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_Get_ProblemCode(const char* _iw_id,
                                                       UMH_ProblemCode_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_Get_SignalInv(const char* _iw_id,
                                                     UMH_SignalInv_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_Get_LaborCode(const char* _iw_id,
                                                     UMH_LaborCode_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_Get_Contractor(const char* _iw_id,
                                                      UMH_Contractor_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_Get_WO_Status(const char* _iw_id,
                                                     UMH_WO_Status_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_WO_Priority(const char* _iw_id,
                                                   UMH_WO_Priority_Seq_out _list);
          virtual ::CORBA::Long CO_UMH_WO_Hierarchy(const char* _iw_id,
                                                    UMH_WO_Hierarchy_Seq_out _list);
          virtual ::CORBA::Long CO_CallinAlarm_Get_CallerOrigin(const char* _iw_id,
                                                                StringSeq_out _origin_lst);
          virtual ::CORBA::Long CO_Get_Eway_Ent_Ext_Desc(const char* _iw_id,
                                                         Eway_Ent_Ext_Desc_Seq_out _list);
          virtual ::CORBA::Long CO_Get_GLIDE_Tech_Alarm_Desc(const char* _iw_id,
                                                             GLIDE_Tech_Alarm_Desc_Seq_out _list);
          virtual ::CORBA::Long CO_ConfirmDuplicate_Alarm(const char* _user_id,
                                                          ::CORBA::Long _unique_id,
                                                          ::CORBA::Boolean _confirm);
          virtual ::CORBA::Long CO_GetDuplicate_Alarms(const char* _user_id,
                                                       UMH_Dup_Alarm_List_out _dup_alarm_list);
          virtual ::CORBA::Long CO_GetKPEEqtStatus(KPEEqtStatusSeq_out _statusList);
          virtual ::CORBA::Long CO_Get_KPECamList(KPECamInfoStructSeq_out _list);
          virtual ::CORBA::Long CO_CallinAlarm_New_JEye(const char* _user_id,
                                                        const Tech_Alarm_JEYE& _alarm,
                                                        ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_CallinAlarm_Update_PMCS(const char* _user_id,
                                                           const Reading_Alarm_PMCS& _alarm,
                                                           ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_CallinAlarm_Update_Fire(const char* _user_id,
                                                           const Reading_Alarm_Fire& _alarm,
                                                           ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_CallinAlarm_Update_Threshold(const char* _user_id,
                                                                const Tech_Alarm_TTDThreshold& _alarm,
                                                                ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_SendJEyeAlarm(const char* _user_id,
                                                     const Tech_Alarm_JEYE& _alarm);
          virtual ::CORBA::Long CO_UMH_SendPMCSAlarm(const char* _user_id,
                                                     const Reading_Alarm_PMCS& _alarm);
          virtual ::CORBA::Long CO_UMH_SendFireAlarm(const char* _user_id,
                                                     const Reading_Alarm_Fire& _alarm);
          virtual ::CORBA::Long CO_UMH_SendThresholdAlarm(const char* _user_id,
                                                          const Tech_Alarm_TTDThreshold& _alarm);
          virtual ::CORBA::Long CO_Config_SendExtLink(const char* _user_id,
                                                      const Interface_Status& _info);
          virtual ::CORBA::Long CO_Get_SendExtLink(const char* _user_id,
                                                   Interface_Status_Seq_out _infos);
          virtual ::CORBA::Long CO_GetJEyeEquipmentList(const char* _user_id,
                                                        JEyeEquipment_Seq_out _eqts);
          virtual ::CORBA::Long CO_GetIRIDByELSID_KPE(const char* _userid,
                                                      ::CORBA::Long _els_id);
          virtual ::CORBA::Long CO_CallinAlarm_New_ST(const char* _user_id,
                                                      const Tech_Alarm_ST& _alarm,
                                                      ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_SendSTAlarm(const char* _user_id,
                                                   const Tech_Alarm_ST& _alarm);
          virtual ::CORBA::Long CO_CallinAlarm_Update_ST(const char* _user_id,
                                                         const Reading_Alarm_ST& _alarm,
                                                         ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_SendSTReadingAlarm(const char* _user_id,
                                                          const Reading_Alarm_ST& _alarm);
          virtual ::CORBA::Long CO_GetEMASTunnelVMSEqtList(StringSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_GetConfig_ITSPicCode(const char* _its_id,
                                                        const char* _pic_type,
                                                        ITSPicCodeStructSeq_out _picc_lst);
          virtual ::CORBA::Long CO_Add_ITSPicCode(const char* _userid,
                                                  const ITSPicCodeStruct& _picc);
          virtual ::CORBA::Long CO_Modify_ITSPicCode(const char* _userid,
                                                     const ITSPicCodeStruct& _picc);
          virtual ::CORBA::Long CO_Delete_ITSPicCode(const char* _userid,
                                                     const ITSPicCodeStruct& _picc);
          virtual ::CORBA::Long CO_Get_EquipmentList(const char* _eqt_type,
                                                     const char* _its_id,
                                                     EMASEqtInfoStructSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Get_EqtStatus_ST(const char* _eqt_id,
                                                    ::CORBA::Any_out _status);
          virtual ::CORBA::Long CO_Get_ST_Default_VMS_Color(ST_VMS_Type _vmsType,
                                                            ::CORBA::String_out _value);
          virtual ::CORBA::Long CO_Get_VMSLibrary_ST(ST_VMS_Type _vmsType,
                                                     ::CORBA::Short _eway_code,
                                                     ::CORBA::Long _cate,
                                                     T_ST_VMS_Seq_out _vmsSeq);
          virtual ::CORBA::Long CO_UpdateList_VMSLibrary_ST(ST_VMS_Type _vmsType,
                                                            const char* _userid,
                                                            ::CORBA::Short _eway_code,
                                                            ::CORBA::Long _cate,
                                                            const T_ST_VMS_Seq& _vmsSeq);
          virtual ::CORBA::Long CO_Get_TaggedEqtList_ST(EMASEqtInfoStructSeq_out _eqt_lst);
          virtual ::CORBA::Long CO_Get_RBBIMessageList_ST(::CORBA::Short _zone_id,
                                                          RBBI_Message_StructSeq_out _rbbi_lst);
          virtual ::CORBA::Long CO_IR_ClearFirePlan(const char* _userid);
          virtual ::CORBA::Long CO_ST_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_Id,
                                                  const char* _EquipmentId,
                                                  const char* _ControlTypeCode,
                                                  const char* _NewValue);
          virtual ::CORBA::Long CO_ST_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode,
                                                          ::CORBA::Short _NewValue,
                                                          const char* _Comments);
          virtual ::CORBA::Long CO_ST_Default_Remote_Ctrl(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode);
          virtual ::CORBA::Long CO_GetConfig_EwayVmsCate(::CORBA::Short _eway_code,
                                                         VMSLibGeneralStructSeq_out _cate_list);
          virtual ::CORBA::Long CO_Get_FirePlans_ST(::CORBA::Short _fire_area_id,
                                                    ::CORBA::Short _activation_flag,
                                                    PrdPlanStructSeq_out _pp_lst);
          virtual ::CORBA::Long CO_GetEMASNoRTStatus(EMAS_NoRT_StructSeq_out _noRTList);
          virtual ::CORBA::Long CO_EMASNoRTAck(const char* _EquipmentId,
                                               const char* _attrCode);
          virtual ::CORBA::Long CO_JunctionIR_New(const char* _userid,
                                                  const Itpt_IR_Seq& _junction_ir);
          virtual ::CORBA::Long CO_JunctionIR_Update(const char* _userid,
                                                     const Itpt_IR_Seq& _junction_ir);
          virtual ::CORBA::Long CO_JunctionIR_Closure(const char* _userid,
                                                      const Itpt_IR_Seq& _junction_ir);
          virtual ::CORBA::Long CO_JunctionIR_Hist_Update(const char* _userid,
                                                          const Itpt_IR_Seq& _junction_ir);
          virtual ::CORBA::Long CO_JunctionIR_Get(const char* _userid,
                                                  ::CORBA::Long _irID,
                                                  Itpt_IR_Seq_out _ir,
                                                  ::CORBA::Boolean_out _edit_flag);
          virtual ::CORBA::Long CO_GetVMSTemplateList(const char* _system,
                                                      const char* _equipmentType,
                                                      StringSeq_out _templateName,
                                                      StringSeq_out _content);
          virtual ::CORBA::Long CO_GetEac_Config_VMS_Lib(const char* _userid,
                                                         Eac_Config_VMS_Lib_Seq_out _config_list);
          virtual ::CORBA::Long CO_GetPgs_Config_VMS_Lib(const char* _userid,
                                                         Pgs_Config_VMS_Lib_Seq_out _config_list);
          virtual ::CORBA::Long CO_GetVMS1Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_VMS1_Seq_out _vms1seq);
          virtual ::CORBA::Long CO_GetVMS2Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_VMS2_Seq_out _vms2seq);
          virtual ::CORBA::Long CO_GetCVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_CVMS_Seq_out _cvmsseq);
          virtual ::CORBA::Long CO_GetRVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_RVMS_Seq_out _rvmsseq);
          virtual ::CORBA::Long CO_UpdateListVMS1Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_VMS1_Seq& _vms1seq);
          virtual ::CORBA::Long CO_UpdateListVMS2Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_VMS2_Seq& _vms2seq);
          virtual ::CORBA::Long CO_UpdateListCVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_CVMS_Seq& _cvmsseq);
          virtual ::CORBA::Long CO_UpdateListRVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_RVMS_Seq& _rvmsseq);
          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_RoadCode(const char* _vms_type,
                                                             ::CORBA::Short _road_code,
                                                             StringList_out _eqt_id_lst,
                                                             StringList_out _def_msg_lst);
          virtual ::CORBA::Long CO_GetEAEquipmentList(const char* _equipmentType,
                                                      EAEqtInfoStructSeq_out _eaEquipList);
          virtual ::CORBA::Long CO_GetPGSEquipmentList(const char* _equipmentType,
                                                       PGSEqtInfoStructSeq_out _eaEquipList);
          virtual ::CORBA::Long CO_GetConfigEAEquipMapping(EaEqtLinkMappingStructSeq_out _wcs_link_lst);
          virtual ::CORBA::Long CO_GetEAEqtStatus(EAEqt_Status_Seq_out _opeStatusSeq);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EA(const char* _user_id,
                                                          const Tech_Alarm_EA& _alarm,
                                                          ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_UMH_SendEAAlarm(const char* _user_id,
                                                   const Tech_Alarm_EA& _alarm);
          virtual ::CORBA::Long CO_EA_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_ID,
                                                  const EARemoteCtrlData& _remoteCtrl);
          virtual ::CORBA::Long CO_EA_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _equipmentId,
                                                          ::CORBA::Short _mode);
          virtual ::CORBA::Long CO_GetAlertSnapshot(const char* _userID,
                                                    const char* _alertID);
          virtual ::CORBA::Long CO_GetEndPointCorridorID(const char* _road_name,
                                                         ::CORBA::Float _km_mark,
                                                         ::CORBA::Short _dir,
                                                         ::CORBA::Long_out _eac_id);
          virtual ::CORBA::Long CO_EA_Default_VMSMSG_Set(const char* _EquipmentId,
                                                         const char* _cmd);
          virtual ::CORBA::Long CO_GetItptEquipmentList(const char* _equipmentType,
                                                        ItptEqtInfoStructSeq_out _itptEquipList);
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_Itpt(const char* _user_id,
                                                            const Tech_Alarm_Itpt& _alarm,
                                                            ::CORBA::Boolean _send);
          virtual ::CORBA::Long CO_Messenger_GetOnlineUserList(StringSeq_out _userList);
          virtual ::CORBA::Long CO_Messenger_SendMessage(const char* _userId,
                                                         const StringSeq& _userList,
                                                         const char* _message);
          virtual ::CORBA::Long CO_Messenger_GetLog(const char* _userId,
                                                    ::CORBA::LongLong _startTime,
                                                    ::CORBA::LongLong _endTime,
                                                    MessengerLogItemSeq_out _log);
          virtual ::CORBA::Long CO_GetVmsTemplateConfig(VmsTemplateSeq_out _templateList);
          virtual ::CORBA::Long CO_Restart_Visinotify(const char* _userid);
          virtual ::CORBA::Long CO_GetEmasImageSnapshot(const char* _userid,
                                                        const char* _alertId,
                                                        byteSeq_out _snapshotFile);
          virtual ::CORBA::Long CO_GetTIPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TIP_Seq_out _tipSeq);
          virtual ::CORBA::Long CO_GetTEPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TEP_Seq_out _tepSeq);
          virtual ::CORBA::Long CO_GetTTPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TTP_Seq_out _ttpSeq);
          virtual ::CORBA::Long CO_GetTSPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TSP_Seq_out _tspSeq);
          virtual ::CORBA::Long CO_GetTICLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TIC_Seq_out _ticSeq);
          virtual ::CORBA::Long CO_UpdateListTIPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TIP_Seq& _tipSeq);
          virtual ::CORBA::Long CO_UpdateListTEPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TEP_Seq& _tepSeq);
          virtual ::CORBA::Long CO_UpdateListTTPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TTP_Seq& _ttpSeq);
          virtual ::CORBA::Long CO_UpdateListTSPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TSP_Seq& _tspSeq);
          virtual ::CORBA::Long CO_UpdateListTICLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TIC_Seq& _ticSeq);
          virtual ::CORBA::Long CO_GetEmasToggleDuration(const char* _equipmentType,
                                                         ::CORBA::Short_out _duration);
          virtual ::CORBA::Long CO_SetEmasToggleDuration(const char* _userid,
                                                         const char* _equipmentType,
                                                         ::CORBA::Short _duration);
          virtual ::CORBA::Long CO_EMAS_Full_Graphic_Remote_Ctrl(const char* _User_ID,
                                                                 const char* _Command_ID,
                                                                 const RemoteControl& _remoteCtrl);
          virtual ::CORBA::Long CO_Update_Event_Count(const char* _iw_id,
                                                      ::CORBA::Long _num_event);
          virtual ::CORBA::Long CO_Inform_Issue_Login(const char* _iw_id);
          virtual ::CORBA::Long CO_GetConfig_IRSpeedBand(IRSpeedBandListSeq_out _speed_band_lst);
          virtual ::CORBA::Long CO_GetConfig_IRSpeedPicCode(IRSpeedPicCodeListSeq_out _ir_speed_pic_lst);
          virtual ::CORBA::Long CO_Get_IRSpeed(::CORBA::Long _ir_id,
                                               IRSpeed_out _ir_speed);
          virtual ::CORBA::Long CO_Get_AllIRSpeed(IRSpeedSeq_out _all_ir_speed);

          friend VISostream& _marshal_in(VISostream& _strm, const IW_OIE_Interface_ptr _obj);
          friend VISistream& _marshal_out(VISistream& _strm, IW_OIE_Interface_ptr& _obj);
        };

        class IW_OIE_Interface_ops;
        typedef IW_OIE_Interface_ops* IW_OIE_Interface_ops_ptr;

        class  IW_OIE_Interface_ops  {
         public:
          IW_OIE_Interface_ops() {}
          virtual ~IW_OIE_Interface_ops () {}

          virtual ::CORBA::Long CO_GetConfig_IWUser(IWUserConfigStructSeq_out _iw_user_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_IWFunc(IWFuncConfigStructSeq_out _iw_func_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_IWUserProfile(IWUserProfileConfigStructSeq_out _profile_lst) = 0;
          virtual ::CORBA::Long CO_Add_IWUser(const char* _userid,
                                              const IWUserConfigStruct& _iw_user_info) = 0;
          virtual ::CORBA::Long CO_Modify_IWUser(const char* _userid,
                                                 const IWUserConfigStruct& _iw_user_info) = 0;
          virtual ::CORBA::Long CO_Delete_IWUser(const char* _userid,
                                                 const char* _iw_user_id) = 0;
          virtual ::CORBA::Long CO_Add_IWUserProfile(const char* _userid,
                                                     const IWUserProfileConfigStruct& _profile_info) = 0;
          virtual ::CORBA::Long CO_Modify_IWUserProfile(const char* _userid,
                                                        const IWUserProfileConfigStruct& _profile_info) = 0;
          virtual ::CORBA::Long CO_Delete_IWUserProfile(const char* _userid,
                                                        const char* _profile_id) = 0;
          virtual ::CORBA::Long CO_GetConfig_TTDThreshold(TTDThresholdStructSeq_out _thrd_lst) = 0;
          virtual ::CORBA::Long CO_Get_TTDThreshold(const char* _eqt_id,
                                                    TTDThresholdStruct_out _thrd_lst) = 0;
          virtual ::CORBA::Long CO_Modify_TTDThreshold(const char* _userid,
                                                       const char* _eqt_id,
                                                       const TTDThresholdStruct& _thrd) = 0;
          virtual ::CORBA::Long CO_GetFactor_TTDThreshold(::CORBA::Float_out _max_factor,
                                                          ::CORBA::Float_out _min_factor) = 0;
          virtual ::CORBA::Long CO_Get_VMSDefMsg(const char* _eqt_id,
                                                 ::CORBA::String_out _def_msg) = 0;
          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_Eway(const char* _vms_type,
                                                         ::CORBA::Short _eway_code,
                                                         StringList_out _eqt_id_lst,
                                                         StringList_out _def_msg_lst) = 0;
          virtual ::CORBA::Long CO_Modify_VMSDefMsg(const char* _userid,
                                                    const char* _eqt_id,
                                                    const char* _def_msg) = 0;
          virtual ::CORBA::Long CO_GetConfig_Recipients(RecipientStructSeq_out _recp_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_RecipientGroups(RecipientGroupStructSeq_out _grp_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_RGMappings(RGMappingStructSeq_out _rg_lst) = 0;
          virtual ::CORBA::Long CO_Add_Recipient(const char* _userid,
                                                 const RecipientStruct& _recp) = 0;
          virtual ::CORBA::Long CO_Modify_Recipient(const char* _userid,
                                                    const RecipientStruct& _recp) = 0;
          virtual ::CORBA::Long CO_Delete_Recipient(const char* _userid,
                                                    const char* _recp_name) = 0;
          virtual ::CORBA::Long CO_Add_RecipientGroup(const char* _userid,
                                                      const RecipientGroupStruct& _rg) = 0;
          virtual ::CORBA::Long CO_Delete_RecipientGroup(const char* _userid,
                                                         const char* _grp_id) = 0;
          virtual ::CORBA::Long CO_UpdateList_RGMapping(const char* _userid,
                                                        const RGMappingStructSeq& _rg_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_PicCode(PicCodeStructSeq_out _picc_lst) = 0;
          virtual ::CORBA::Long CO_Add_PicCode(const char* _userid,
                                               const PicCodeStruct& _picc) = 0;
          virtual ::CORBA::Long CO_Modify_PicCode(const char* _userid,
                                                  const PicCodeStruct& _picc) = 0;
          virtual ::CORBA::Long CO_Delete_PicCode(const char* _userid,
                                                  ::CORBA::Short _code_id) = 0;
          virtual ::CORBA::Long CO_GetConfig_VmsMsgCate(VMSMsgCateStructSeq_out _cate_lst) = 0;
          virtual ::CORBA::Long CO_Get_TIDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TID_Seq_out _tidseq) = 0;
          virtual ::CORBA::Long CO_Get_TMDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TMD_Seq_out _tmdseq) = 0;
          virtual ::CORBA::Long CO_Get_TEDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TED_Seq_out _tedseq) = 0;
          virtual ::CORBA::Long CO_Get_TTDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  T_TTD_Seq_out _ttdseq) = 0;
          virtual ::CORBA::Long CO_Add_VMSCategory(const char* _userid,
                                                   const char* _cate_name,
                                                   ::CORBA::Long_out _cate_lbl) = 0;
          virtual ::CORBA::Long CO_Rename_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl,
                                                      const char* _cate_name) = 0;
          virtual ::CORBA::Long CO_Delete_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl) = 0;
          virtual ::CORBA::Long CO_UpdateList_TIDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TID_Seq& _tidseq) = 0;
          virtual ::CORBA::Long CO_UpdateList_TMDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TMD_Seq& _tmdseq) = 0;
          virtual ::CORBA::Long CO_UpdateList_TEDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TED_Seq& _tedseq) = 0;
          virtual ::CORBA::Long CO_UpdateList_TTDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_TTD_Seq& _ttdseq) = 0;
          virtual ::CORBA::Long CO_Import_VMSLibrary(const char* _userid,
                                                     const StringSeq& _msg_lst) = 0;
          virtual ::CORBA::Long CO_Export_VMSLibrary(const char* _userid,
                                                     StringSeq_out _msg_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_Eway(EWayConfigStructSeq_out _eway_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_GlideRegion(RegionStructSeq_out _reg_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_GlideSite(GlideSiteStructSeq_out _site_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_EmasEquipMapping(EmasEqtLinkMappingStructSeq_out _wcs_link_lst) = 0;
          virtual ::CORBA::Long CO_Get_GlideDetLinkMapping(::CORBA::Long _site_id,
                                                           ::CORBA::Short _det_id,
                                                           ::CORBA::Long_out _link_id) = 0;
          virtual ::CORBA::Long CO_GetConfig_SaDetMapping(GlideSaDetMappingStructSeq_out _sa_det_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_Zone(ZoneStructSeq_out _zone_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_ZoneCoverage(ZoneCoverageSeq_out _zone_coverage_lst) = 0;
          virtual ::CORBA::Long CO_Get_EqtZone(const char* _eqt_id,
                                               ::CORBA::Octet_out _zone_id) = 0;
          virtual ::CORBA::Long CO_Get_NodeZone(::CORBA::Long _node_id,
                                                ::CORBA::Octet_out _zone_id) = 0;
          virtual ::CORBA::Long CO_GetConfig_FireAreaList(StringList_out _fire_area_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_FireAreaPlanMapping(FireAreaPlanMappingSeq_out _fire_area_plan_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_IrLabelData(IR_Label _lbl_type,
                                                         ::CORBA::Any_out _lbl_lst) = 0;
          virtual ::CORBA::Long CO_UpdateList_IrLabelData(const char* _userid,
                                                          IR_Label _lbl_type,
                                                          const ::CORBA::Any& _lbl_lst) = 0;
          virtual ::CORBA::Long CO_Get_FaxTempl(const char* _templ_type,
                                                FaxIrItemStructSeq_out _fax_itm_lst) = 0;
          virtual ::CORBA::Long CO_Update_FaxTempl(const char* _userid,
                                                   const char* _templ_type,
                                                   const FaxIrItemStructSeq& _fax_itm_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_PTZLockStatus(StringSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Set_PTZLockStatus(const char* _userid,
                                                     const char* _eqt_id,
                                                     ::CORBA::Short _lock_stat) = 0;
          virtual ::CORBA::Long CO_GetConfig_CyclePlans(const char* _region,
                                                        ::CORBA::UShort _ss_no,
                                                        CyclePlanStructSeq_out _cp_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_SplitPlans(::CORBA::UShort _site_id,
                                                        SiteSplitPlanStruct_out _sp_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_LinkPlans(const char* _region,
                                                       ::CORBA::UShort _ss_no,
                                                       LinkPlanStructSeq_out _lp_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_SiteOffsetPlans(::CORBA::UShort _site_id,
                                                             SiteOffsetPlanStructSeq_out _site_op_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_SSOffsetPlans(const char* _region,
                                                           ::CORBA::UShort _ss_no,
                                                           SSOffsetPlanStructSeq_out _ss_op_lst) = 0;
          virtual ::CORBA::Long CO_Get_JEyeCamList(JEyeCamInfoStructSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Get_EqtStatus(const char* _eqt_id,
                                                 ::CORBA::Any_out _status,
                                                 Equip_AckStatus_Seq_out _ackSeq) = 0;
          virtual ::CORBA::Long CO_Get_VideoMonitorList(VideoMonitorInfoStructSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Get_TaggedEqtList(EMASEqtInfoStructSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Get_EqtTaggingStatus(const char* _eqt_id,
                                                        Equip_Tagging_out _tagging_status) = 0;
          virtual ::CORBA::Long CO_Get_SitePlanStatus(::CORBA::Long _siteId,
                                                      SitePlan_Status_out _planStatus) = 0;
          virtual ::CORBA::Long CO_Get_SiteInventory(::CORBA::Long _siteId,
                                                     ::CORBA::String_out _tel_line_ref) = 0;
          virtual ::CORBA::Long CO_Get_SitePhaseTime(::CORBA::Long _siteId,
                                                     StringList_out _phaseId_lst,
                                                     LongList_out _phase_time) = 0;
          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl(const char* _User_ID,
                                                    const char* _Command_Id,
                                                    const char* _EquipmentId,
                                                    const char* _ControlTypeCode,
                                                    const char* _NewValue) = 0;
          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl_Tagging(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode,
                                                            ::CORBA::Short _NewValue,
                                                            const char* _Comments) = 0;
          virtual ::CORBA::Long CO_EMAS_Default_Remote_Ctrl(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode) = 0;
          virtual ::CORBA::Long CO_EMAS_Strategy_Ctrl(const char* _User_ID,
                                                      const char* _EquipmentId,
                                                      const char* _ControlTypeCode,
                                                      const char* _NewValue) = 0;
          virtual ::CORBA::Long CO_EMAS_Avalanche_Filter(const char* _User_Id,
                                                         const char* _Command_Id,
                                                         const AvalanchFilterStruct& _filter) = 0;
          virtual ::CORBA::Long CO_Get_AvalancheFilter(AvalanchFilterStruct_out _filter) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetCycleTime(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _cycleTime,
                                                        ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearCycleTimeLock(const char* _userid,
                                                              ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetSplitPlan(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _splitPlan,
                                                        ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearSplitPlanLock(const char* _userid,
                                                              ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetLinkPlan(const char* _userid,
                                                       ::CORBA::Long _siteId,
                                                       ::CORBA::UShort _linkPlan,
                                                       ::CORBA::UShort _offset,
                                                       ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearLinkPlanLock(const char* _userid,
                                                             ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetMD(const char* _userid,
                                                 ::CORBA::Long _siteId,
                                                 ::CORBA::UShort _select,
                                                 ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearMDLock(const char* _userid,
                                                       ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetActivePhaseSplit(const char* _userid,
                                                               ::CORBA::Long _siteId,
                                                               ::CORBA::Char _phaseId,
                                                               ::CORBA::Short _splitChange,
                                                               ::CORBA::UShort _changeType,
                                                               ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearActivePhaseSplitLock(const char* _userid,
                                                                     ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_SetOffsetPlan(const char* _userid,
                                                         ::CORBA::Long _siteId,
                                                         ::CORBA::UShort _offsetPlan,
                                                         ::CORBA::UShort _lockTime) = 0;
          virtual ::CORBA::UShort CO_GLIDE_ClearOffsetPlanLock(const char* _userid,
                                                               ::CORBA::Long _siteId) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteFullStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             SiteFullStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteSummaryStatus(const char* _userid,
                                                                ::CORBA::Long _siteId,
                                                                SiteSummaryStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteAlarmStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SiteAlarmStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSitePhaseStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SitePhaseStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSitePlanStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             SitePlanStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteFlagsStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              SiteFlagsStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteSignalGroupStatus(const char* _userid,
                                                                    ::CORBA::Long _siteId,
                                                                    SiteSignalGroupStatusStruct_out _siteStatus) = 0;
          virtual ::CORBA::UShort CO_GLIDE_GetSiteCycleTimeStatus(const char* _userid,
                                                                  ::CORBA::Long _siteId,
                                                                  ::CORBA::UShort_out _nomCl,
                                                                  ::CORBA::UShort_out _reqCl) = 0;
          virtual ::CORBA::Long CO_Get_APS_Change_Limit(::CORBA::Short_out _limit) = 0;
          virtual ::CORBA::Long CO_Get_Lock_Duration(::CORBA::Short_out _minutes) = 0;
          virtual ::CORBA::Long CO_Get_Action_List(const char* _userid,
                                                   const char* _regionID,
                                                   StringSeq_out _act_list) = 0;
          virtual ::CORBA::Long CO_Get_Command_List(const char* _userid,
                                                    const char* _actionID,
                                                    StringSeq_out _cmd_list) = 0;
          virtual ::CORBA::Long CO_GetCurrentTechAlarms(Tech_Alarm_Seq_out _alarm_lst) = 0;
          virtual ::CORBA::Long CO_TechAlarm_Ack(const char* _userid,
                                                 const char* _alarmID) = 0;
          virtual ::CORBA::Long CO_TechAlarm_Clear(const char* _userid,
                                                   const char* _alarmID) = 0;
          virtual ::CORBA::Long CO_ReadingAlarm_Clear(const char* _userid,
                                                      const char* _alarmID) = 0;
          virtual ::CORBA::Long CO_TechAlarm_False(const char* _userid,
                                                   const char* _alarmID) = 0;
          virtual ::CORBA::Long CO_GetCurrentReadingAlarms(Reading_Alarm_Seq_out _alarm_lst) = 0;
          virtual ::CORBA::Long CO_Reading_Alarm_Ack(const char* _userid,
                                                     const char* _alarmID) = 0;
          virtual ::CORBA::Long CO_GetHistTechAlarms(const char* _AlarmSource,
                                                     ::CORBA::LongLong _StartDate,
                                                     ::CORBA::LongLong _EndDate,
                                                     Tech_Alarm_Seq_out _alarm_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_EmasTechAlarmDesc(EmasTechAlarmDescStructSeq_out _eta_desc_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_GlideTechAlarmDesc(GlideTechAlarmDescStructSeq_out _eta_desc_lst) = 0;
          virtual ::CORBA::Long CO_GetCurrentTrafficAlerts(Traffic_Alert_Seq_out _alert_lst) = 0;
          virtual ::CORBA::Long CO_TrafficAlert_Ack(const char* _userid,
                                                    const char* _alertID,
                                                    ::CORBA::Char _qualif) = 0;
          virtual ::CORBA::Long CO_GetHistTrafficAlerts(const char* _AlertSource,
                                                        ::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        Traffic_Alert_Seq_out _alert_lst) = 0;
          virtual ::CORBA::Long CO_ViewTrafficAlert(const char* _userid,
                                                    const char* _alertID,
                                                    const char* _monID) = 0;
          virtual ::CORBA::Long CO_IR_New(const char* _userid,
                                          const Itpt_IR& _ir) = 0;
          virtual ::CORBA::Long CO_IR_Hist_Update(const char* _userid,
                                                  const Itpt_IR& _ir) = 0;
          virtual ::CORBA::Long CO_IR_Update(const char* _userid,
                                             const Itpt_IR& _ir,
                                             ::CORBA::Short _changed_part) = 0;
          virtual ::CORBA::Long CO_IR_Closure(const char* _userid,
                                              const Itpt_IR& _ir,
                                              ::CORBA::Short _changed_part) = 0;
          virtual ::CORBA::Long CO_IR_Finish(const char* _userid,
                                             ::CORBA::Long _irID) = 0;
          virtual ::CORBA::Long CO_IR_Delete(const char* _userid,
                                             ::CORBA::Long _irID) = 0;
          virtual ::CORBA::Long CO_IR_RemoveFromWeb(const char* _userid,
                                                    ::CORBA::Long _irID) = 0;
          virtual ::CORBA::Long CO_IP_Activate(const char* _userid,
                                               ::CORBA::Long _irID,
                                               ::CORBA::Long _ipID,
                                               const char* _execID,
                                               const IPCmdList& _cmd_list) = 0;
          virtual ::CORBA::Long CO_GetIR(const char* _userid,
                                         ::CORBA::Long _irID, Itpt_IR_out _ir,
                                         ::CORBA::Boolean_out _edit_flag) = 0;
          virtual ::CORBA::Long CO_ReleaseIR(const char* _userid,
                                             ::CORBA::Long _irID) = 0;
          virtual ::CORBA::Long CO_GetCurrentIRList(Itpt_IR_Seq_out _ir_list) = 0;
          virtual ::CORBA::Long CO_GetCurrentIRUser(const char* _current_userid,
                                                    ::CORBA::Long _irID,
                                                    ::CORBA::String_out _old_userid,
                                                    ::CORBA::String_out _iwID) = 0;
          virtual ::CORBA::Long CO_GetHistIRList(::CORBA::LongLong _start_date,
                                                 ::CORBA::LongLong _end_date,
                                                 Itpt_IR_Seq_out _ir_list) = 0;
          virtual ::CORBA::Long CO_GetHistIRListByPlatNum(const char* _plat_num,
                                                          ::CORBA::LongLong _start_date,
                                                          ::CORBA::LongLong _end_date,
                                                          Itpt_IR_Seq_out _ir_list) = 0;
          virtual ::CORBA::Long CO_GetHistIR(const char* _userid,
                                             ::CORBA::Long _irID,
                                             Itpt_IR_out _ir) = 0;
          virtual ::CORBA::Long CO_GetHistJunctionIR(const char* _userid,
                                                     ::CORBA::Long _irID,
                                                     Itpt_IR_Seq_out _ir) = 0;
          virtual ::CORBA::Long CO_Get_HistIPList(const char* _userid,
                                                  ::CORBA::Long _ir_id,
                                                  IP_Struct_List_out _ip_list) = 0;
          virtual ::CORBA::Long CO_GetIRIDByELSID(const char* _userid,
                                                  ::CORBA::Long _els_id) = 0;
          virtual ::CORBA::Long CO_ViewIR(const char* _userid,
                                          ::CORBA::Long _IRID,
                                          const char* _monID) = 0;
          virtual ::CORBA::Long CO_GetConfig_PrdPlanList(::CORBA::Short _pp_type,
                                                         ::CORBA::Short _pp_zone,
                                                         ::CORBA::Short _fire_mode,
                                                         ::CORBA::Short _activation_flag,
                                                         PrdPlanHeaderStructSeq_out _pp_lst) = 0;
          virtual ::CORBA::Long CO_Get_PrdPlan(::CORBA::Long _PPId,
                                               PrdPlanStruct_out _pp) = 0;
          virtual ::CORBA::Long CO_Get_JetFanList(EMJetFanListSeq_out _jflist) = 0;
          virtual ::CORBA::Long CO_GetConfig_SchPrdPlanList(SchedulePrdPlanStructSeq_out _sch_pp_lst) = 0;
          virtual ::CORBA::Long CO_Get_SchPrdPlan(::CORBA::Long _PPId,
                                                  SchedulePrdPlanStructSeq_out _sch_pp_lst) = 0;
          virtual ::CORBA::Long CO_Get_ResPrdPlan(::CORBA::Long _PPId,
                                                  ResponsePrdPlanStructSeq_out _res_pp_lst) = 0;
          virtual ::CORBA::Long CO_Add_PrdPlan(const char* _userid,
                                               const PrdPlanStruct& _pp,
                                               ::CORBA::Long_out _pp_id,
                                               ::CORBA::Long_out _external_id) = 0;
          virtual ::CORBA::Long CO_Modify_PrdPlan(const char* _userid,
                                                  const PrdPlanStruct& _pp) = 0;
          virtual ::CORBA::Long CO_Delete_PrdPlan(const char* _userid,
                                                  ::CORBA::Long _PP_ID) = 0;
          virtual ::CORBA::Long CO_Add_SchedulePrdPlan(const char* _userid,
                                                       const SchedulePrdPlanStruct& _sch_pp,
                                                       ::CORBA::Long_out _sch_id) = 0;
          virtual ::CORBA::Long CO_Modify_SchedulePrdPlan(const char* _userid,
                                                          const SchedulePrdPlanStruct& _sch_pp) = 0;
          virtual ::CORBA::Long CO_Delete_SchedulePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ScheduleID) = 0;
          virtual ::CORBA::Long CO_Add_ResponsePrdPlan(const char* _userid,
                                                       const ResponsePrdPlanStruct& _res_pp,
                                                       ::CORBA::Long_out _res_id) = 0;
          virtual ::CORBA::Long CO_Modify_ResponsePrdPlan(const char* _userid,
                                                          const ResponsePrdPlanStruct& _res_pp) = 0;
          virtual ::CORBA::Long CO_Delete_ResponsePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ResponseID) = 0;
          virtual ::CORBA::Long CO_PrdPlan_Activate(const char* _userid,
                                                    const PrdPlanHeaderStruct& _plan,
                                                    const char* _execID,
                                                    ::CORBA::Long _fireAreaID) = 0;
          virtual ::CORBA::Long CO_PrdPlan_Release(const char* _userid,
                                                   const PrdPlanHeaderStruct& _plan,
                                                   const char* _execID) = 0;
          virtual ::CORBA::Long CO_Get_FirePlans(::CORBA::Short _fire_area_id,
                                                 ::CORBA::Short _activation_flag,
                                                 PrdPlanStructSeq_out _pp_lst) = 0;
          virtual ::CORBA::Long CO_Put_LockList(const char* _iwID,
                                                const LockListStructSeq& _lock_list) = 0;
          virtual ::CORBA::Long CO_View_Cmd_Log(::CORBA::LongLong _start_date,
                                                ::CORBA::LongLong _end_date,
                                                const char* _user_id,
                                                const char* _type,
                                                HistCmdLogForViewingSeq_out _cmd_log) = 0;
          virtual ::CORBA::Long CO_Upload_Ope_Cmd_Log(const HistOpeCmdLogStructSeq& _cmd_log) = 0;
          virtual ::CORBA::Long CO_Upload_Eqp_Cmd_Log(const HistEqpCmdLogStructSeq& _cmd_log) = 0;
          virtual ::CORBA::Long CO_Upload_Ir_Cmd_Log(const HistIrCmdLogStructSeq& _cmd_log) = 0;
          virtual ::CORBA::Long CO_Upload_PP_Cmd_Log(const HistPPCmdLogStructSeq& _cmd_log) = 0;
          virtual ::CORBA::Long CO_User_Login(const char* _iw_id,
                                              const char* _user_id,
                                              const OctetList& _zone_id,
                                              const char* _profile_id,
                                              const char* _profile_desc,
                                              ::CORBA::Short _training_flag) = 0;
          virtual ::CORBA::Long CO_User_Logout(const char* _iw_id,
                                               const char* _user_id) = 0;
          virtual ::CORBA::Long CO_Get_CurrentZoneIwUserInfo(ZoneIwUserInfoStructSeq_out _cur_ziu_lst) = 0;
          virtual ::CORBA::Long CO_Force_User_Logout(const char* _superuser_id,
                                                     const char* _user_id) = 0;
          virtual ::CORBA::Long CO_Switch_TEM(const char* _user_id,
                                              ::CORBA::Short _onoff) = 0;
          virtual ::CORBA::Long CO_Switch_IW_GIS(const char* _user_id,
                                                 ::CORBA::Short _onoff) = 0;
          virtual ::CORBA::Long CO_Switch_to_PCM(const char* _user_id) = 0;
          virtual ::CORBA::Long CO_Shutdown_OIM(const char* _userid) = 0;
          virtual ::CORBA::Long CO_Cmd_Log(const char* _userid,
                                           const char* _cmd_type,
                                           const char* _cmd_detail) = 0;
          virtual ::CORBA::Long CO_Reload_OIE_Prop(const char* _userid) = 0;
          virtual ::CORBA::Long CO_DEM_Status(const char* _userid) = 0;
          virtual ::CORBA::Long CO_System_Status(const char* _iw_id,
                                                 System_Status_out _system_status) = 0;
          virtual ::CORBA::Long CO_Generate_FaxNo(const char* _userid) = 0;
          virtual ::CORBA::Long CO_StartT3(const char* _userid,
                                           ::CORBA::Boolean _start) = 0;
          virtual ::CORBA::Long CO_Get_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag) = 0;
          virtual ::CORBA::Long CO_Set_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag,
                                                  ::CORBA::Boolean _status) = 0;
          virtual ::CORBA::Long CO_Get_Hist_EquipmentStatus(const char* _userid,
                                                            ::CORBA::LongLong _startTime,
                                                            ::CORBA::LongLong _endTime,
                                                            His_Equip_Status_Seq_out _status) = 0;
          virtual ::CORBA::Long CO_Get_IPList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              IP_Struct_List_out _ip_list) = 0;
          virtual ::CORBA::Long CO_Get_IPCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ip_id,
                                                 IPCmdList_out _cmd_list) = 0;
          virtual ::CORBA::Long CO_IPCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ip_id,
                                                      IPCmdList& _cmd_list) = 0;
          virtual ::CORBA::Long CO_Get_APList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              AP_Struct_List_out _ap_list1,
                                              AP_Struct_List_out _ap_list2) = 0;
          virtual ::CORBA::Long CO_Get_APCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ap_id1,
                                                 APCmdList_out _cmd_list1,
                                                 ::CORBA::Long _ap_id2,
                                                 APCmdList_out _cmd_list2) = 0;
          virtual ::CORBA::Long CO_APCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ap_id1,
                                                      APCmdList& _cmd_list1,
                                                      ::CORBA::Long _ap_id2,
                                                      APCmdList& _cmd_list2) = 0;
          virtual ::CORBA::Long CO_AP_Activate(const char* _userid,
                                               ::CORBA::Long _ir_id,
                                               const char* _exec_id,
                                               ::CORBA::Long _ap_id1,
                                               const APCmdList& _cmd_list1,
                                               ::CORBA::Long _ap_id2,
                                               const APCmdList& _cmd_list2) = 0;
          virtual ::CORBA::Long CO_IP_Manual(const char* _userid,
                                             ::CORBA::Long _ir_id,
                                             ::CORBA::Boolean _manul) = 0;
          virtual ::CORBA::Long CO_GetHistReadingAlarms(::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        Reading_Alarm_Seq_out _alarm_lst) = 0;
          virtual ::CORBA::Long CO_GetIWPwdPolicy(::CORBA::Long_out _expiry_period,
                                                  ::CORBA::Long_out _grace_period,
                                                  ::CORBA::Long_out _retry_count) = 0;
          virtual ::CORBA::Long CO_WriteIWPwdPolicy(const char* _userid,
                                                    ::CORBA::Long _expiry_period,
                                                    ::CORBA::Long _grace_period,
                                                    ::CORBA::Long _retry_count) = 0;
          virtual ::CORBA::Long CO_GetEway_Config_VMS_Lib(const char* _userid,
                                                          Eway_Config_VMS_Lib_Seq_out _config_list) = 0;
          virtual ::CORBA::Long CO_IW_MSG(const char* _iwid, const char* _msg) = 0;
          virtual ::CORBA::Long CO_GetLandmark(const char* _user_id,
                                               const Itpt_IR& _ir,
                                               StringList_out _landMarks) = 0;
          virtual ::CORBA::Long CO_UMH_SendEMASAlarm(const char* _user_id,
                                                     const Tech_Alarm_EMAS& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_SendGLIDEAlarm(const char* _user_id,
                                                      const Tech_Alarm_GLIDE& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_SendOPEAlarm(const char* _user_id,
                                                    const ITPT_UMH_ITSAlarmOpen& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_CancelSending(const char* _user_id,
                                                     const char* _alarm_id) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EMAS(const char* _user_id,
                                                            const Tech_Alarm_EMAS& _alarm,
                                                            ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_GLIDE(const char* _user_id,
                                                             const Tech_Alarm_GLIDE& _alarm,
                                                             ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_False(const char* _user_id,
                                                         const char* _alarm_id) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_Close(const char* _user_id,
                                                         const char* _alarm_id) = 0;
          virtual ::CORBA::Long CO_UMH_CurrentWorkOrder(const char* _user_id,
                                                        UMH_ITPT_WO_List_out _wo_list) = 0;
          virtual ::CORBA::Long CO_UMH_WorkOrderChildren(const char* _user_id,
                                                         const char* _wo_id,
                                                         UMH_ITPT_WO_List_out _children) = 0;
          virtual ::CORBA::Long CO_UMH_HistWorkOrder72hr(const char* _user_id,
                                                         UMH_ITPT_WO_List_out _wo_list) = 0;
          virtual ::CORBA::Long CO_UMH_AnyWorkOrder(const char* _user_id,
                                                    const char* _wo_id,
                                                    UMH_ITPT_WO_out _wo) = 0;
          virtual ::CORBA::Long CO_UMH_HistWorkOrder(const char* _user_id,
                                                     ::CORBA::LongLong _startTime,
                                                     ::CORBA::LongLong _endTime,
                                                     UMH_ITPT_WO_List_out _wo_list) = 0;
          virtual ::CORBA::Long CO_UMH_CurrentOPEStatus(const char* _user_id,
                                                        OPE_Status_List_out _ope_list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_FailureClass(const char* _iw_id,
                                                        UMH_FailureClass_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_ProblemCode(const char* _iw_id,
                                                       UMH_ProblemCode_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_SignalInv(const char* _iw_id,
                                                     UMH_SignalInv_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_LaborCode(const char* _iw_id,
                                                     UMH_LaborCode_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_Contractor(const char* _iw_id,
                                                      UMH_Contractor_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_Get_WO_Status(const char* _iw_id,
                                                     UMH_WO_Status_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_WO_Priority(const char* _iw_id,
                                                   UMH_WO_Priority_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_UMH_WO_Hierarchy(const char* _iw_id,
                                                    UMH_WO_Hierarchy_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_Get_CallerOrigin(const char* _iw_id,
                                                                StringSeq_out _origin_lst) = 0;
          virtual ::CORBA::Long CO_Get_Eway_Ent_Ext_Desc(const char* _iw_id,
                                                         Eway_Ent_Ext_Desc_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_Get_GLIDE_Tech_Alarm_Desc(const char* _iw_id,
                                                             GLIDE_Tech_Alarm_Desc_Seq_out _list) = 0;
          virtual ::CORBA::Long CO_ConfirmDuplicate_Alarm(const char* _user_id,
                                                          ::CORBA::Long _unique_id,
                                                          ::CORBA::Boolean _confirm) = 0;
          virtual ::CORBA::Long CO_GetDuplicate_Alarms(const char* _user_id,
                                                       UMH_Dup_Alarm_List_out _dup_alarm_list) = 0;
          virtual ::CORBA::Long CO_GetKPEEqtStatus(KPEEqtStatusSeq_out _statusList) = 0;
          virtual ::CORBA::Long CO_Get_KPECamList(KPECamInfoStructSeq_out _list) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_New_JEye(const char* _user_id,
                                                        const Tech_Alarm_JEYE& _alarm,
                                                        ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_Update_PMCS(const char* _user_id,
                                                           const Reading_Alarm_PMCS& _alarm,
                                                           ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_Update_Fire(const char* _user_id,
                                                           const Reading_Alarm_Fire& _alarm,
                                                           ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_Update_Threshold(const char* _user_id,
                                                                const Tech_Alarm_TTDThreshold& _alarm,
                                                                ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_SendJEyeAlarm(const char* _user_id,
                                                     const Tech_Alarm_JEYE& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_SendPMCSAlarm(const char* _user_id,
                                                     const Reading_Alarm_PMCS& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_SendFireAlarm(const char* _user_id,
                                                     const Reading_Alarm_Fire& _alarm) = 0;
          virtual ::CORBA::Long CO_UMH_SendThresholdAlarm(const char* _user_id,
                                                          const Tech_Alarm_TTDThreshold& _alarm) = 0;
          virtual ::CORBA::Long CO_Config_SendExtLink(const char* _user_id,
                                                      const Interface_Status& _info) = 0;
          virtual ::CORBA::Long CO_Get_SendExtLink(const char* _user_id,
                                                   Interface_Status_Seq_out _infos) = 0;
          virtual ::CORBA::Long CO_GetJEyeEquipmentList(const char* _user_id,
                                                        JEyeEquipment_Seq_out _eqts) = 0;
          virtual ::CORBA::Long CO_GetIRIDByELSID_KPE(const char* _userid,
                                                      ::CORBA::Long _els_id) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_New_ST(const char* _user_id,
                                                      const Tech_Alarm_ST& _alarm,
                                                      ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_SendSTAlarm(const char* _user_id,
                                                   const Tech_Alarm_ST& _alarm) = 0;
          virtual ::CORBA::Long CO_CallinAlarm_Update_ST(const char* _user_id,
                                                         const Reading_Alarm_ST& _alarm,
                                                         ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_SendSTReadingAlarm(const char* _user_id,
                                                          const Reading_Alarm_ST& _alarm) = 0;
          virtual ::CORBA::Long CO_GetEMASTunnelVMSEqtList(StringSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_ITSPicCode(const char* _its_id,
                                                        const char* _pic_type,
                                                        ITSPicCodeStructSeq_out _picc_lst) = 0;
          virtual ::CORBA::Long CO_Add_ITSPicCode(const char* _userid,
                                                  const ITSPicCodeStruct& _picc) = 0;
          virtual ::CORBA::Long CO_Modify_ITSPicCode(const char* _userid,
                                                     const ITSPicCodeStruct& _picc) = 0;
          virtual ::CORBA::Long CO_Delete_ITSPicCode(const char* _userid,
                                                     const ITSPicCodeStruct& _picc) = 0;
          virtual ::CORBA::Long CO_Get_EquipmentList(const char* _eqt_type,
                                                     const char* _its_id,
                                                     EMASEqtInfoStructSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Get_EqtStatus_ST(const char* _eqt_id,
                                                    ::CORBA::Any_out _status) = 0;
          virtual ::CORBA::Long CO_Get_ST_Default_VMS_Color(ST_VMS_Type _vmsType,
                                                            ::CORBA::String_out _value) = 0;
          virtual ::CORBA::Long CO_Get_VMSLibrary_ST(ST_VMS_Type _vmsType,
                                                     ::CORBA::Short _eway_code,
                                                     ::CORBA::Long _cate,
                                                     T_ST_VMS_Seq_out _vmsSeq) = 0;
          virtual ::CORBA::Long CO_UpdateList_VMSLibrary_ST(ST_VMS_Type _vmsType,
                                                            const char* _userid,
                                                            ::CORBA::Short _eway_code,
                                                            ::CORBA::Long _cate,
                                                            const T_ST_VMS_Seq& _vmsSeq) = 0;
          virtual ::CORBA::Long CO_Get_TaggedEqtList_ST(EMASEqtInfoStructSeq_out _eqt_lst) = 0;
          virtual ::CORBA::Long CO_Get_RBBIMessageList_ST(::CORBA::Short _zone_id,
                                                          RBBI_Message_StructSeq_out _rbbi_lst) = 0;
          virtual ::CORBA::Long CO_IR_ClearFirePlan(const char* _userid) = 0;
          virtual ::CORBA::Long CO_ST_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_Id,
                                                  const char* _EquipmentId,
                                                  const char* _ControlTypeCode,
                                                  const char* _NewValue) = 0;
          virtual ::CORBA::Long CO_ST_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode,
                                                          ::CORBA::Short _NewValue,
                                                          const char* _Comments) = 0;
          virtual ::CORBA::Long CO_ST_Default_Remote_Ctrl(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode) = 0;
          virtual ::CORBA::Long CO_GetConfig_EwayVmsCate(::CORBA::Short _eway_code,
                                                         VMSLibGeneralStructSeq_out _cate_list) = 0;
          virtual ::CORBA::Long CO_Get_FirePlans_ST(::CORBA::Short _fire_area_id,
                                                    ::CORBA::Short _activation_flag,
                                                    PrdPlanStructSeq_out _pp_lst) = 0;
          virtual ::CORBA::Long CO_GetEMASNoRTStatus(EMAS_NoRT_StructSeq_out _noRTList) = 0;
          virtual ::CORBA::Long CO_EMASNoRTAck(const char* _EquipmentId,
                                               const char* _attrCode) = 0;
          virtual ::CORBA::Long CO_JunctionIR_New(const char* _userid,
                                                  const Itpt_IR_Seq& _junction_ir) = 0;
          virtual ::CORBA::Long CO_JunctionIR_Update(const char* _userid,
                                                     const Itpt_IR_Seq& _junction_ir) = 0;
          virtual ::CORBA::Long CO_JunctionIR_Closure(const char* _userid,
                                                      const Itpt_IR_Seq& _junction_ir) = 0;
          virtual ::CORBA::Long CO_JunctionIR_Hist_Update(const char* _userid,
                                                          const Itpt_IR_Seq& _junction_ir) = 0;
          virtual ::CORBA::Long CO_JunctionIR_Get(const char* _userid,
                                                  ::CORBA::Long _irID,
                                                  Itpt_IR_Seq_out _ir,
                                                  ::CORBA::Boolean_out _edit_flag) = 0;
          virtual ::CORBA::Long CO_GetVMSTemplateList(const char* _system,
                                                      const char* _equipmentType,
                                                      StringSeq_out _templateName,
                                                      StringSeq_out _content) = 0;
          virtual ::CORBA::Long CO_GetEac_Config_VMS_Lib(const char* _userid,
                                                         Eac_Config_VMS_Lib_Seq_out _config_list) = 0;
          virtual ::CORBA::Long CO_GetPgs_Config_VMS_Lib(const char* _userid,
                                                         Pgs_Config_VMS_Lib_Seq_out _config_list) = 0;
          virtual ::CORBA::Long CO_GetVMS1Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_VMS1_Seq_out _vms1seq) = 0;
          virtual ::CORBA::Long CO_GetVMS2Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_VMS2_Seq_out _vms2seq) = 0;
          virtual ::CORBA::Long CO_GetCVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_CVMS_Seq_out _cvmsseq) = 0;
          virtual ::CORBA::Long CO_GetRVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  T_RVMS_Seq_out _rvmsseq) = 0;
          virtual ::CORBA::Long CO_UpdateListVMS1Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_VMS1_Seq& _vms1seq) = 0;
          virtual ::CORBA::Long CO_UpdateListVMS2Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_VMS2_Seq& _vms2seq) = 0;
          virtual ::CORBA::Long CO_UpdateListCVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_CVMS_Seq& _cvmsseq) = 0;
          virtual ::CORBA::Long CO_UpdateListRVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const T_RVMS_Seq& _rvmsseq) = 0;
          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_RoadCode(const char* _vms_type,
                                                             ::CORBA::Short _road_code,
                                                             StringList_out _eqt_id_lst,
                                                             StringList_out _def_msg_lst) = 0;
          virtual ::CORBA::Long CO_GetEAEquipmentList(const char* _equipmentType,
                                                      EAEqtInfoStructSeq_out _eaEquipList) = 0;
          virtual ::CORBA::Long CO_GetPGSEquipmentList(const char* _equipmentType,
                                                       PGSEqtInfoStructSeq_out _eaEquipList) = 0;
          virtual ::CORBA::Long CO_GetConfigEAEquipMapping(EaEqtLinkMappingStructSeq_out _wcs_link_lst) = 0;
          virtual ::CORBA::Long CO_GetEAEqtStatus(EAEqt_Status_Seq_out _opeStatusSeq) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EA(const char* _user_id,
                                                          const Tech_Alarm_EA& _alarm,
                                                          ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_UMH_SendEAAlarm(const char* _user_id,
                                                   const Tech_Alarm_EA& _alarm) = 0;
          virtual ::CORBA::Long CO_EA_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_ID,
                                                  const EARemoteCtrlData& _remoteCtrl) = 0;
          virtual ::CORBA::Long CO_EA_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _equipmentId,
                                                          ::CORBA::Short _mode) = 0;
          virtual ::CORBA::Long CO_GetAlertSnapshot(const char* _userID,
                                                    const char* _alertID) = 0;
          virtual ::CORBA::Long CO_GetEndPointCorridorID(const char* _road_name,
                                                         ::CORBA::Float _km_mark,
                                                         ::CORBA::Short _dir,
                                                         ::CORBA::Long_out _eac_id) = 0;
          virtual ::CORBA::Long CO_EA_Default_VMSMSG_Set(const char* _EquipmentId,
                                                         const char* _cmd) = 0;
          virtual ::CORBA::Long CO_GetItptEquipmentList(const char* _equipmentType,
                                                        ItptEqtInfoStructSeq_out _itptEquipList) = 0;
          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_Itpt(const char* _user_id,
                                                            const Tech_Alarm_Itpt& _alarm,
                                                            ::CORBA::Boolean _send) = 0;
          virtual ::CORBA::Long CO_Messenger_GetOnlineUserList(StringSeq_out _userList) = 0;
          virtual ::CORBA::Long CO_Messenger_SendMessage(const char* _userId,
                                                         const StringSeq& _userList,
                                                         const char* _message) = 0;
          virtual ::CORBA::Long CO_Messenger_GetLog(const char* _userId,
                                                    ::CORBA::LongLong _startTime,
                                                    ::CORBA::LongLong _endTime,
                                                    MessengerLogItemSeq_out _log) = 0;
          virtual ::CORBA::Long CO_GetVmsTemplateConfig(VmsTemplateSeq_out _templateList) = 0;
          virtual ::CORBA::Long CO_Restart_Visinotify(const char* _userid) = 0;
          virtual ::CORBA::Long CO_GetEmasImageSnapshot(const char* _userid,
                                                        const char* _alertId,
                                                        byteSeq_out _snapshotFile) = 0;
          virtual ::CORBA::Long CO_GetTIPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TIP_Seq_out _tipSeq) = 0;
          virtual ::CORBA::Long CO_GetTEPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TEP_Seq_out _tepSeq) = 0;
          virtual ::CORBA::Long CO_GetTTPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TTP_Seq_out _ttpSeq) = 0;
          virtual ::CORBA::Long CO_GetTSPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TSP_Seq_out _tspSeq) = 0;
          virtual ::CORBA::Long CO_GetTICLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 T_TIC_Seq_out _ticSeq) = 0;
          virtual ::CORBA::Long CO_UpdateListTIPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TIP_Seq& _tipSeq) = 0;
          virtual ::CORBA::Long CO_UpdateListTEPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TEP_Seq& _tepSeq) = 0;
          virtual ::CORBA::Long CO_UpdateListTTPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TTP_Seq& _ttpSeq) = 0;
          virtual ::CORBA::Long CO_UpdateListTSPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TSP_Seq& _tspSeq) = 0;
          virtual ::CORBA::Long CO_UpdateListTICLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const T_TIC_Seq& _ticSeq) = 0;
          virtual ::CORBA::Long CO_GetEmasToggleDuration(const char* _equipmentType,
                                                         ::CORBA::Short_out _duration) = 0;
          virtual ::CORBA::Long CO_SetEmasToggleDuration(const char* _userid,
                                                         const char* _equipmentType,
                                                         ::CORBA::Short _duration) = 0;
          virtual ::CORBA::Long CO_EMAS_Full_Graphic_Remote_Ctrl(const char* _User_ID,
                                                                 const char* _Command_ID,
                                                                 const RemoteControl& _remoteCtrl) = 0;
          virtual ::CORBA::Long CO_Update_Event_Count(const char* _iw_id,
                                                      ::CORBA::Long _num_event) = 0;
          virtual ::CORBA::Long CO_Inform_Issue_Login(const char* _iw_id) = 0;
          virtual ::CORBA::Long CO_GetConfig_IRSpeedBand(IRSpeedBandListSeq_out _speed_band_lst) = 0;
          virtual ::CORBA::Long CO_GetConfig_IRSpeedPicCode(IRSpeedPicCodeListSeq_out _ir_speed_pic_lst) = 0;
          virtual ::CORBA::Long CO_Get_IRSpeed(::CORBA::Long _ir_id,
                                               IRSpeed_out _ir_speed) = 0;
          virtual ::CORBA::Long CO_Get_AllIRSpeed(IRSpeedSeq_out _all_ir_speed) = 0;

          static const VISOps_Info *_desc();
          static IW_OIE_Interface_ops_ptr _nil() { return (IW_OIE_Interface_ops_ptr)NULL; }
          static IW_OIE_Interface_ops_ptr _downcast(PortableServer::ServantBase* _servant);
        protected:
          static const VISOps_Info _ops_info;
        };

        // declare marshal operations
        VISistream& _marshal_out(VISistream& s, IW_OIE_Interface_ptr& v);
        VISostream& _marshal_in(VISostream& s, const IW_OIE_Interface_ptr v);
        VISostream& _marshal_in(VISostream& s, const IW_OIE_Interface_var& v);
        VISistream& _marshal_out(VISistream& s, IW_OIE_Interface_var& v);
        // end of marshal operations decl.
      }
    }
    namespace iw {
      namespace corba {
        #ifndef itransport_oim_iw_corba_OIE_IW_Interface_var_
        #define itransport_oim_iw_corba_OIE_IW_Interface_var_

        class  OIE_IW_Interface;

        typedef OIE_IW_Interface* OIE_IW_Interface_ptr;
        typedef OIE_IW_Interface_ptr OIE_IW_InterfaceRef;
        // forward declare stream opeartions 
         VISistream& _marshal_out(VISistream&, OIE_IW_Interface_ptr&);
         VISostream& _marshal_in(VISostream&, const OIE_IW_Interface_ptr);
        class  OIE_IW_Interface_out;

        class  OIE_IW_Interface_var : public ::CORBA::_var {
        friend class OIE_IW_Interface_out;
         private:
          OIE_IW_Interface_ptr _ptr;

         public:
          OIE_IW_Interface_var();
          OIE_IW_Interface_var(OIE_IW_Interface_ptr);
          OIE_IW_Interface_var(const OIE_IW_Interface_var &);
          virtual ~OIE_IW_Interface_var();

          static OIE_IW_Interface_ptr _duplicate(OIE_IW_Interface_ptr);
          static void _release(OIE_IW_Interface_ptr);

          OIE_IW_Interface_var& operator=(const OIE_IW_Interface_var& _var);
          OIE_IW_Interface_var& operator=(OIE_IW_Interface_ptr);

          operator OIE_IW_Interface*() const { return _ptr; }
          OIE_IW_Interface* operator->() const { return _ptr; }

          OIE_IW_Interface_ptr in() const { return _ptr; }
          OIE_IW_Interface_ptr& inout() { return _ptr; }
          OIE_IW_Interface_ptr& out();
          OIE_IW_Interface_ptr _retn();

          friend VISostream& _marshal_in(VISostream&, const OIE_IW_Interface_var&);
          friend VISistream& _marshal_out(VISistream&, OIE_IW_Interface_var&);

        };
        class  OIE_IW_Interface_out {
          private:
            OIE_IW_Interface_ptr& _ptr;
            static OIE_IW_Interface* _nil() { return (OIE_IW_Interface*)NULL; }

            void operator=(const OIE_IW_Interface_out&);
            void operator=(const OIE_IW_Interface_var&);
          public:
            OIE_IW_Interface_out(const OIE_IW_Interface_out& _o) : _ptr(_o._ptr) {}
            OIE_IW_Interface_out(OIE_IW_Interface_ptr& _p) : _ptr(_p) {
              _ptr = _nil();
            }
            OIE_IW_Interface_out(OIE_IW_Interface_var& _v) : _ptr(_v._ptr) {
              _v = _nil();
            }
            OIE_IW_Interface_out& operator=(OIE_IW_Interface* _p) {
              _ptr = _p;
              return *this;
            }
            operator OIE_IW_Interface_ptr&() { return _ptr; }
            OIE_IW_Interface_ptr& ptr() { return _ptr; }
            OIE_IW_Interface* operator->() { return _ptr; }
        };

        #endif // itransport_oim_iw_corba_OIE_IW_Interface_var_

        // idl interface: itransport::oim::iw::corba::OIE_IW_Interface
        class  OIE_IW_Interface : public virtual CORBA_Object {
         private:
          static const ::CORBA::TypeInfo _class_info;
          void operator=(const OIE_IW_Interface&) {}

          protected:
          OIE_IW_Interface();
          OIE_IW_Interface(const OIE_IW_Interface& ref);

         public:
          typedef OIE_IW_Interface_ptr _ptr_type;
          typedef OIE_IW_Interface_var _var_type;

          virtual ~OIE_IW_Interface();
          static  const ::CORBA::TypeInfo *_desc();
          virtual const ::CORBA::TypeInfo *_type_info() const;
          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;
          static ::CORBA::Object*_factory();
          OIE_IW_Interface_ptr _this();
          static OIE_IW_Interface_ptr _duplicate(OIE_IW_Interface_ptr _obj) {
            if (_obj) _obj->_ref();
            return _obj;
          }
          static OIE_IW_Interface_ptr _nil() { return (OIE_IW_Interface_ptr)NULL; }
          static OIE_IW_Interface_ptr _narrow(::CORBA::Object* _obj);
          static OIE_IW_Interface_ptr _clone(OIE_IW_Interface_ptr _obj) {
            ::CORBA::Object_var _obj_var(CORBA_Object::_clone(_obj));
            #if defined(_HPCC_BUG)
              return _narrow(_obj_var.operator ::CORBA::Object_ptr());
            #else
              return _narrow(_obj_var);
            #endif  // _HPCC_BUG
          }
          static OIE_IW_Interface_ptr _bind(const char *_object_name = (const char*)NULL,
                                            const char *_host_name = (const char*)NULL,
                                            const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                            ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          static OIE_IW_Interface_ptr _bind(const char *_poa_name,
                                            const ::CORBA::OctetSequence& _id,
                                            const char *_host_name = (const char*)NULL,
                                            const ::CORBA::BindOptions* _opt = (::CORBA::BindOptions*)NULL,
                                            ::CORBA::ORB_ptr _orb = (::CORBA::ORB_ptr)NULL);

          virtual ::CORBA::Long OC_EMAS_Reply_Command(const char* _command_id,
                                                      ::CORBA::Long _replyCode);
          virtual ::CORBA::Long OC_Reply_AP_Command(::CORBA::Long _els_id,
                                                    ::CORBA::Long _ap_id,
                                                    const char* _exec_id,
                                                    const char* _cmd_id,
                                                    ::CORBA::Long _replyCode);
          virtual ::CORBA::Long OC_Reply_IP_Command(::CORBA::Long _ir_id,
                                                    ::CORBA::Long _ip_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode);
          virtual ::CORBA::Long OC_Reply_PP_Command(::CORBA::Long _pp_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode);
          virtual ::CORBA::Long OC_IP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _ip_id,
                                      const IPCmdList& _cmd_list,
                                      ::CORBA::Long _glideRelatedIPFlag);
          virtual ::CORBA::Long OC_AP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _els_id1,
                                      ::CORBA::Long _ap_id1,
                                      const APCmdList& _cmd_list1,
                                      ::CORBA::Long _els_id2,
                                      ::CORBA::Long _ap_id2,
                                      const APCmdList& _cmd_list2);
          virtual ::CORBA::Long OC_Duplicate_Alarm(const UMH_Dup_Alarm& _dup_alarm);
          virtual ::CORBA::Boolean OC_Reload_Property_File();
          virtual ::CORBA::Boolean OC_Get_Property_File(OctetList_out _propertyFile);
          virtual ::CORBA::Boolean OC_Property_File(const OctetList& _propertyFile);
          virtual ::CORBA::Boolean OC_Get_System_Info(structSystemInfo_out _sysInfo);
          virtual ::CORBA::Long OC_ReturnImageSnapshot(const char* _alertId,
                                                       const byteSeq& _snapshotFile);
          virtual ::CORBA::Long OC_Messenger_SendMessage(const char* _fromUser,
                                                         const char* _message);
          virtual ::CORBA::Boolean OC_Reinit_Event_Channel();

          friend VISostream& _marshal_in(VISostream& _strm, const OIE_IW_Interface_ptr _obj);
          friend VISistream& _marshal_out(VISistream& _strm, OIE_IW_Interface_ptr& _obj);
        };

        class OIE_IW_Interface_ops;
        typedef OIE_IW_Interface_ops* OIE_IW_Interface_ops_ptr;

        class  OIE_IW_Interface_ops  {
         public:
          OIE_IW_Interface_ops() {}
          virtual ~OIE_IW_Interface_ops () {}

          virtual ::CORBA::Long OC_EMAS_Reply_Command(const char* _command_id,
                                                      ::CORBA::Long _replyCode) = 0;
          virtual ::CORBA::Long OC_Reply_AP_Command(::CORBA::Long _els_id,
                                                    ::CORBA::Long _ap_id,
                                                    const char* _exec_id,
                                                    const char* _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;
          virtual ::CORBA::Long OC_Reply_IP_Command(::CORBA::Long _ir_id,
                                                    ::CORBA::Long _ip_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;
          virtual ::CORBA::Long OC_Reply_PP_Command(::CORBA::Long _pp_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;
          virtual ::CORBA::Long OC_IP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _ip_id,
                                      const IPCmdList& _cmd_list,
                                      ::CORBA::Long _glideRelatedIPFlag) = 0;
          virtual ::CORBA::Long OC_AP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _els_id1,
                                      ::CORBA::Long _ap_id1,
                                      const APCmdList& _cmd_list1,
                                      ::CORBA::Long _els_id2,
                                      ::CORBA::Long _ap_id2,
                                      const APCmdList& _cmd_list2) = 0;
          virtual ::CORBA::Long OC_Duplicate_Alarm(const UMH_Dup_Alarm& _dup_alarm) = 0;
          virtual ::CORBA::Boolean OC_Reload_Property_File() = 0;
          virtual ::CORBA::Boolean OC_Get_Property_File(OctetList_out _propertyFile) = 0;
          virtual ::CORBA::Boolean OC_Property_File(const OctetList& _propertyFile) = 0;
          virtual ::CORBA::Boolean OC_Get_System_Info(structSystemInfo_out _sysInfo) = 0;
          virtual ::CORBA::Long OC_ReturnImageSnapshot(const char* _alertId,
                                                       const byteSeq& _snapshotFile) = 0;
          virtual ::CORBA::Long OC_Messenger_SendMessage(const char* _fromUser,
                                                         const char* _message) = 0;
          virtual ::CORBA::Boolean OC_Reinit_Event_Channel() = 0;

          static const VISOps_Info *_desc();
          static OIE_IW_Interface_ops_ptr _nil() { return (OIE_IW_Interface_ops_ptr)NULL; }
          static OIE_IW_Interface_ops_ptr _downcast(PortableServer::ServantBase* _servant);
        protected:
          static const VISOps_Info _ops_info;
        };

        // declare marshal operations
        VISistream& _marshal_out(VISistream& s, OIE_IW_Interface_ptr& v);
        VISostream& _marshal_in(VISostream& s, const OIE_IW_Interface_ptr v);
        VISostream& _marshal_in(VISostream& s, const OIE_IW_Interface_var& v);
        VISistream& _marshal_out(VISistream& s, OIE_IW_Interface_var& v);
        // end of marshal operations decl.
      }
    }
  }
}

inline VISostream& operator<<(VISostream& s, const itransport::oim::corba::OIE_IW_Event_var& v) {
  return itransport::oim::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::iw::corba::OIE_IW_Interface_ptr v) {
  return itransport::oim::iw::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::corba::OIE_IW_Event_ptr v) {
  return itransport::oim::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::corba::IWOI_Constants_var& v) {
  return itransport::oim::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::oie::corba::IW_OIE_Interface_var& v) {
  return itransport::oim::oie::corba::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::iw::corba::OIE_IW_Interface_var& v) {
  return itransport::oim::iw::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::corba::IWOI_Constants_var& v) {
  return itransport::oim::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::corba::OIE_IW_Event_ptr& v) {
  return itransport::oim::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::oie::corba::IW_OIE_Interface_var& v) {
  return itransport::oim::oie::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::iw::corba::OIE_IW_Interface_ptr& v) {
  return itransport::oim::iw::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::corba::IWOI_Constants_ptr& v) {
  return itransport::oim::corba::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::corba::OIE_IW_Event_var& v) {
  return itransport::oim::corba::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::iw::corba::OIE_IW_Interface_var& v) {
  return itransport::oim::iw::corba::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::oim::oie::corba::IW_OIE_Interface_ptr& v) {
  return itransport::oim::oie::corba::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::oie::corba::IW_OIE_Interface_ptr v) {
  return itransport::oim::oie::corba::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::oim::corba::IWOI_Constants_ptr v) {
  return itransport::oim::corba::_marshal_in(s, v);
}

#include "vpost.h"
#endif // __oi_iw_interface_idl___client
