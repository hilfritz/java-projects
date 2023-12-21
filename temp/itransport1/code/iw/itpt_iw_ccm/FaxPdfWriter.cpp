// FaxPdfWriter.cpp: implementation of the FaxPdfWriter class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "FaxPdfWriter.h"
#include "FaxTemplateForm.h"
#include "haru\hpdf.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
FaxPdfWriter::FaxPdfWriter(CFaxTemplateForm* form):m_form(form)
{
	
}

FaxPdfWriter::~FaxPdfWriter()
{

}

/** 
 * @brief Error handling function, required by LibHaru
 * 
 * @param error_no
 * @param detail_no
 * @param user_data
 * @see Libharu reference on Error Handling
 */
void pdf_error_handler (HPDF_STATUS   error_no,
               HPDF_STATUS   detail_no,
               void         *user_data) 
{
	CString str = "";
   	str.Format("LibHaru: error_no=0x%04X, detail_no=%u\n",(HPDF_UINT)error_no,
                (HPDF_UINT)detail_no);
	throw str; //A string is useful enough here
}

/** 
 * @brief Export the info from FaxTemplateForm m_form to pdf
 * @param outfile ouput file name
 * @return 0 = success; failure otherwise
 * @pre m_form must not be null
 */
int FaxPdfWriter::Export2Pdf(CString outfile)
{
	if (m_form == NULL)
		return -1;
	HPDF_Doc pdf;	
	HPDF_Font fontHelv;
	HPDF_Font fontHelvBold;
	HPDF_Page page;

	pdf = HPDF_New (pdf_error_handler, NULL);
	if (!pdf) {
		AfxMessageBox("LibHaru: Cannot create PdfDoc object");
		return -1;
	}

	try {
		HPDF_SetCompressionMode(pdf, HPDF_COMP_ALL);
		fontHelv = HPDF_GetFont(pdf, "Helvetica", NULL);
		fontHelvBold = HPDF_GetFont(pdf, "Helvetica-Bold", NULL);
		page = HPDF_AddPage(pdf);

		const float PXSTART = 50;
		const float PXEND = HPDF_Page_GetWidth(page) -50;
		const float PXCOL1 = 140;
		const float PXCOL2 = PXEND - 150;
		const float PXCOL3 = PXEND - 75;
		const float PXEVENT_COL = PXSTART + 250;
		const float PYSTART = HPDF_Page_GetHeight (page) - 40;
		const float PYEND = 0;
		const float PNEXTLINE = 15;


		HPDF_Page_SetFontAndSize(page, fontHelvBold, 16);

		//Drawing text
		HPDF_Page_BeginText(page);
		HPDF_Page_TextOut(page, PXSTART, PYSTART, "FACSIMILE");

		HPDF_Page_SetFontAndSize(page, fontHelv, 9);
		CString address =  "181 River Valley Road, ITS Centre, #02-00, Singapore 179034. Tel:(65) 6332 6945";
		HPDF_Page_TextOut(page, PXSTART, PYSTART - 15, address);
		HPDF_Page_EndText(page);

		//Draw line
		HPDF_Page_SetLineWidth(page, 1.0);
		HPDF_Page_MoveTo(page, PXSTART, PYSTART - 5);
		HPDF_Page_LineTo(page, PXEND, PYSTART - 5);
		HPDF_Page_Stroke(page);

		//Image
		HPDF_Image image;
		image = HPDF_LoadPngImageFromFile(pdf, "LTALogo.png");
		HPDF_Page_DrawImage(page, image, PXEND - 150, PYSTART, 150, 30); 

		//Draw header
		HPDF_Page_BeginText(page);
		HPDF_Page_SetFontAndSize(page, fontHelv, 10);
		float y = PYSTART - 3*PNEXTLINE;
		HPDF_Page_TextOut(page, PXSTART, y, "Reference No");
		HPDF_Page_TextOut(page, PXCOL1, y, ": " + m_form->m_ReferenceNo);

		y -= PNEXTLINE;
		HPDF_Page_TextOut(page, PXSTART, y, "Event Status");
		HPDF_Page_TextOut(page, PXCOL1, y, ": " + m_form->m_EventStatus);

		y -= PNEXTLINE;
		HPDF_Page_TextOut(page, PXSTART, y, "Sender");
		HPDF_Page_TextOut(page, PXCOL1, y, ": " + m_form->m_Sender);
		HPDF_Page_TextOut(page, PXCOL2, y, "Fax from");
		HPDF_Page_TextOut(page, PXCOL3, y, ": " + m_form->m_SenderNo);

		y -= PNEXTLINE;
		HPDF_Page_TextOut(page, PXSTART, y, "Recipient");

		// Recipient information
		MemberVector* tmpVector;
		for(int count=0;;count++)
		{
			CString recipient = m_form->m_FaxRecipientList.GetItemText(count, 0);
			CString faxNo	  = m_form->m_FaxRecipientList.GetItemText(count, 1);

			// No more recipient
			if(recipient=="") 
				break;

			// Get the data for the group recipient
			if(faxNo=="")
			{
				// Find the group from the group recipient name
				for(int i=0; i<m_form->m_GroupRecipients.size(); i++)
				{
					if(m_form->m_GroupRecipients[i].GetGroupName() == recipient)
					{
						tmpVector = m_form->m_GroupRecipients[i].GetGroupMembers();
						break;
					}
				}
				// Print out recipient in the group
				for(int j=0; j<tmpVector->size(); j++)
				{
					recipient	= (*tmpVector)[j];

					for(int k=0; k < m_form->m_Recipients.size(); k++)
					{
						if(m_form->m_Recipients[k].GetName() == recipient)
						{
							HPDF_Page_TextOut(page, PXCOL1, y, ": " + recipient);
							HPDF_Page_TextOut(page, PXCOL2, y, "Fax to");
							HPDF_Page_TextOut(page, PXCOL3, y, ": " + m_form->m_Recipients[k].GetFaxNo());
							y -= PNEXTLINE;
							break;
						}
					}
				}
				continue;
			}
			HPDF_Page_TextOut(page, PXCOL1, y, ": " + recipient);
			HPDF_Page_TextOut(page, PXCOL2, y, "Fax to");
			HPDF_Page_TextOut(page, PXCOL3, y, ": " + faxNo);
			y -= PNEXTLINE;
		}


		HPDF_Page_EndText(page);

		//Another line
		y -= PNEXTLINE;
		HPDF_Page_SetLineWidth(page, 0);
		HPDF_Page_MoveTo(page, PXSTART, y);
		HPDF_Page_LineTo(page, PXEND, y);
		HPDF_Page_Stroke(page);
		y -= PNEXTLINE;

		// Event Information
		HPDF_Page_BeginText(page);
		for(int count2=0;;count2++)
		{
			CString label = m_form->m_EventList.GetItemText(count2, 0);
			CString value = m_form->m_EventList.GetItemText(count2, 1);

			// Handle empty row.
			if(label=="" && value=="") 
				break;

			// Handle separator label
			if(label!="" && value=="")
			{
				// Change to label font
				HPDF_Page_SetFontAndSize(page, fontHelvBold, 11);
				y -= PNEXTLINE;
				HPDF_Page_TextOut(page, PXSTART, y, label);
				HPDF_Page_SetFontAndSize(page, fontHelv, 10);

			}
			else // Normal event information
			{
				HPDF_Page_TextOut(page, PXSTART, y, label);
			}
			// Value empty indicate separator label no value is required to display
			if(value!="")
			{
				// Become two rows if more than 40 characters
				if(value.GetLength()<40)
					HPDF_Page_TextOut(page, PXEVENT_COL, y, ": " + value);
				else
				{
					// space out road name
					for(int k=0; k<value.GetLength(); k++)
						if(value[k]== '/') 
							value.Insert(k+1, ' ');

					HPDF_Page_TextOut(page, PXEVENT_COL, y, ": ");

					while (value.GetLength() > 0)
					{
						HPDF_UINT length = HPDF_Page_MeasureText(page, value, PXEND - PXEVENT_COL, TRUE, NULL);
						HPDF_Page_TextOut(page, PXEVENT_COL, y, value.Left(length));
						value = value.Right(value.GetLength() - length);
						y -= PNEXTLINE;
					}
				}
			}

			y -= PNEXTLINE;

			// Prevent from overflow to next page
			if(y<=PYEND) throw(CString("Page overflow"));
		}
		HPDF_Page_EndText(page);

		//Another line
		y -= PNEXTLINE;
		HPDF_Page_SetLineWidth(page, 0);
		HPDF_Page_MoveTo(page, PXSTART, y);
		HPDF_Page_LineTo(page, PXEND, y);
		HPDF_Page_Stroke(page);

		//Remarks
		HPDF_Page_BeginText(page);
		if(m_form->m_RemarkChk==TRUE)
		{
			//Remarks header
			HPDF_Page_SetFontAndSize(page, fontHelvBold, 11);
			y -= PNEXTLINE;
			HPDF_Page_TextOut(page, PXSTART, y, "Remarks");

			// Content of Remark
			HPDF_Page_SetFontAndSize(page, fontHelv, 10);
			y -= PNEXTLINE;
			CString remarks = m_form->m_Remark;
			//Wrap text
			while (remarks.GetLength() > 0)
			{
				HPDF_UINT length = HPDF_Page_MeasureText(page, remarks, PXEND - PXSTART, TRUE, NULL);
				HPDF_Page_TextOut(page, PXSTART, y, remarks.Left(length));
				remarks = remarks.Right(remarks.GetLength() - length);
				y -= PNEXTLINE;
			}
		}

		HPDF_Page_EndText(page);

		//Ouput
		HPDF_SaveToFile(pdf, outfile);
		HPDF_Free(pdf);
		return 0;
	}
	catch (CString e)
	{
		AfxMessageBox(e);
		HPDF_Free(pdf);
		return -1;
	}
}
