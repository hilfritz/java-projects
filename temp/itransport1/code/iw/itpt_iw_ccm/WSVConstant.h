#if !defined(_WSV_CONSTANT_H_)
#define _WSV_CONSTANT_H_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <vector>
namespace WSV {
	CString getStOpeStatusString(CString opeStatusCode);

	struct VMSPage {
		virtual CString GetMessage() const = 0;
		virtual bool AssertValid() const = 0;
		virtual void Reset() = 0;
	};

	/**
	 * EVMS structs
	 */
	CString getEvmsMsgTypeName(CString);
	CString getEvmsFlashName(int);
	CString getEvmsDimModeName(int);
	CString getEvmsDimLvlName(int);

	struct EVMSPage : public VMSPage {
		CString msgType; //G/T/C
		int graphicsCode;
		CString line1, line2, line3;
		short flashing; //0/1
		short duration; //Normally 3s
								
		EVMSPage():msgType("T"), graphicsCode(0), line1(""), line2(""), line3(""), 
		flashing(0), duration(3)  {}

		EVMSPage(CString _msgType, int _graphicsCode, CString _line1, CString
				_line2, CString _line3, short _flashing, short _duration)
			:msgType(_msgType),
			graphicsCode(_graphicsCode),
			line1(_line1),
			line2(_line2),
			line3(_line3),
			flashing(_flashing),
			duration(_duration) {}

		CString GetMessage() const;
		bool AssertValid() const;
		CString toString() const;
		void Reset();
	};

	struct TSDPage : public VMSPage {
		int picCode;
		short flashing; //0/1
		short duration; //Normally 3s
		
		TSDPage():picCode(0), flashing(0), duration(3) {}
		TSDPage(int _picCode, short _flashing, short _duration)
			:picCode(_picCode), flashing(_flashing), duration(_duration) {}
		
		CString GetMessage() const;
		bool AssertValid() const;
		void Reset();
	};

	CString getEVMSPageTemplate(const EVMSPage& page);

	struct EVMS {
		//Data
		CString alarm;
		short tagging;
		short dimMode;
		short dimLvl;
		std::vector<EVMSPage> pages;

		//Methods
		EVMS():alarm("0"), tagging(0), dimMode(0), dimLvl(0) {}
		void fromString(CString);
		CString toString(bool full = false) const;
		void Reset();
		bool AssertValid() const;
	};

	struct EVMSLibItem {
		long lCategoryLabel;
		long lSeq_No;
		EVMSPage page;
	};
	
	struct TSDLibItem{        //WangDa added for WVT version
		long lCategoryLabel;
		long lSeq_No;
		TSDPage page;
	};
	
	
	struct ST_T_EVMS 
	{
		long lExpwayCode;
		long lCategoryLabel;
		long lInhibition;
		long lSeq_No;
		CString sPage_Flag;
		CString sPage_Msg;
		CString sFlash_Mode;
	};
		
	struct ST_T_EVMS_PAGE : public VMSPage
	{
		long lExpwayCode;
		long lCategoryLabel;
		long lInhibition;
		long lSeq_No;
		CString sGraphicCode;
		CString sLine1;
		CString sLine2;
		CString sLine3;
		long iFlashMode;
		CString sPage_Flag;
	};

	struct ST_T_TSD               //WangDa added for WVT version
	{
		long lExpwayCode;
		long lCategoryLabel;
		long lInhibition;
		long lSeq_No;
		CString sPage_Flag;
		CString sPage_Msg;
		CString sFlash_Mode;
	};
	/**
	 * TSD structs
	 */


	CString getDefaultEVMS();
	CString getDefaultEVMSTemplateId();
}
#endif
