// FaxPdfWriter.h: interface for the FaxPdfWriter class.
// Created: 13/08/2010
// Author: Dinh Khac Thanh
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_FAXPDFWRITER_H__81AC9CE7_A43C_4C9C_8CB8_51574EB10F74__INCLUDED_)
#define AFX_FAXPDFWRITER_H__81AC9CE7_A43C_4C9C_8CB8_51574EB10F74__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CFaxTemplateForm;
//CFaxPdfWriter is CFaxTemplateForm's friend
class FaxPdfWriter  
{
public:
	FaxPdfWriter(CFaxTemplateForm* form);
	virtual ~FaxPdfWriter();
	int Export2Pdf(CString outfile);

private:
	CFaxTemplateForm* m_form;
};

#endif // !defined(AFX_FAXPDFWRITER_H__81AC9CE7_A43C_4C9C_8CB8_51574EB10F74__INCLUDED_)
