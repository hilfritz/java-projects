// ImageArea.cpp : implementation file
//

#include "stdafx.h"
#include "ImageArea.h"
//#include "thumbnailDlg.h"
#include "dib.h"
#include "IWErrorLog.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CImageArea

CImageArea::CImageArea():m_width(0),m_height(0)
{
	strBmpFileName= "";
}

CImageArea::~CImageArea()
{
}

BEGIN_MESSAGE_MAP(CImageArea, CStatic)
	//{{AFX_MSG_MAP(CImageArea)
	ON_WM_PAINT()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CImageArea message handlers

void CImageArea::OnPaint()
{
	CPaintDC dc(this); // device context for painting
	if (strBmpFileName != "") {
		DrawBmpImage(strBmpFileName, FALSE, TRUE); 
	}

	//if (strBmpFileName != "") {
		//DrawBmpImage(strBmpFileName, FALSE, TRUE);
	//}

	// Do not call CStatic::OnPaint() for painting messages
}

int CImageArea::IsBmpFile(CString strFileName)
{
	CFile	ImgFile;
	BYTE	data[8] = {'\0'};
	HANDLE					hFind = NULL;
	WIN32_FIND_DATA			FindFileData;

	hFind = ::FindFirstFile(strFileName, &FindFileData);
	if(hFind == INVALID_HANDLE_VALUE)
	{
		// close the search handle
		::FindClose(hFind);
		return FILE_NOT_EXIST;
	}

	// filter off the system files and directories
	if(!(FindFileData.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY)  &&
	   !(FindFileData.dwFileAttributes & FILE_ATTRIBUTE_SYSTEM)     &&
	   !(FindFileData.dwFileAttributes & FILE_ATTRIBUTE_HIDDEN)     &&
	   !(FindFileData.dwFileAttributes & FILE_ATTRIBUTE_TEMPORARY))
	{
		// open the file
		if(ImgFile.Open(strFileName, CFile::modeRead))
		{
			// read file mark
			ImgFile.Read(data, 2);
			ImgFile.Close();

			// test if the file is a bitmap file
			if(data[0] == 0x42 && data[1] == 0x4D) {
				// close the search handle
				::FindClose(hFind);
				return GOOD_PIC;
			}
		}
		else
			AfxMessageBox("CImageArea::IsBmpFile() - cannot open file");
	}

	// close the search handle
	::FindClose(hFind);
	return NOT_BMP_FILE;
}

int  CImageArea::DrawBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iFileStatus;

	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// got a good pic
	strBmpFileName = strFileName;
	return GOOD_PIC;
}

int  CImageArea::Draw16ColorBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iBitDepth;
	int		iFileStatus;
	
	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image color bit depth
	iBitDepth = dib.m_pBMI->bmiHeader.biBitCount;
	if (iBitDepth != ColorBitDepth) {
		CString strErr;
		strErr.Format("File <%s> image color depth is not correct (must be %d bits) !", strFileName, ColorBitDepth);
		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();
		
		SetWindowText("");
		return COLOR_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

void CImageArea::SetWindowText(CString sTitle)
{
	if(sTitle.Compare("")==0)
		CStatic::SetWindowText("");
	else
	{
		CStatic::SetWindowText(sTitle);
		if(DrawBmpImage(sTitle, TRUE, TRUE)!=GOOD_PIC)
		{
			CStatic::SetWindowText("");
			sTitle="";
		}
	}
	strBmpFileName= sTitle;
}

void CImageArea::Redraw()
{
	if(strBmpFileName.Compare("")!=0)
		DrawBmpImage(strBmpFileName, TRUE, TRUE);
}

int  CImageArea::Draw16ColorBmpImageSVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iFileStatus;
	long	heightSize, widthSize;

	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	if (strFileName.Find("Full")!=-1)
	{
		heightSize = ItemHeightSVMS_G;
		widthSize = ItemWidthSVMS_G;
	} else {
		heightSize = ItemHeightSVMS;
		widthSize = ItemWidthSVMS;
	}

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image size
	if ((SrcRect.right != widthSize) && (SrcRect.bottom != heightSize)) {
		CString strErr;
		strErr.Format("File <%s> image size is not correct (must be %d x %d pixels) !", strFileName, heightSize, widthSize);
		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();

		SetWindowText("");
		return SIZE_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

int  CImageArea::Draw16ColorBmpImageBVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iFileStatus;

	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image size
	if (SrcRect.right != ItemWidthBVMS_G && SrcRect.right != ItemWidthBVMS_C) {
		CString strErr;
		strErr.Format("File <%s> image size is not correct (must be %d x %d pixels or %d x %d pixels) !", strFileName, ItemHeightEVMS_G, ItemWidthBVMS_G, ItemHeightBVMS_C, ItemWidthEVMS_C);

		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();

		SetWindowText("");
		return SIZE_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

/*-------------------WangDa: Added for version WVT-----------------------*/

int  CImageArea::Draw16ColorBmpImageEVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)           
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iFileStatus;

	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image size
	if (SrcRect.right != ItemWidthEVMS_G && SrcRect.right != ItemWidthEVMS_C) {
		CString strErr;
		strErr.Format("File <%s> image size is not correct (must be %d x %d pixels or %d x %d pixels) !", strFileName, ItemHeightBVMS_G, ItemWidthBVMS_G, ItemHeightBVMS_C, ItemWidthBVMS_C);

		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();

		SetWindowText("");
		return SIZE_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

int  CImageArea::Draw16ColorBmpImageEA(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iBitDepth;
	int		iFileStatus;

	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image color bit depth
	iBitDepth = dib.m_pBMI->bmiHeader.biBitCount;
	if (iBitDepth != ColorBitDepth) {
		CString strErr;
		strErr.Format("File <%s> image color depth is not correct (must be %d bits) !", strFileName, ColorBitDepth);
		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();

		SetWindowText("");
		return COLOR_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

int  CImageArea::Draw16ColorBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw, int width, int height)
{
	CDib	dib;
	CFile	ImgFile;
	RECT	DesRect, SrcRect;
	int		iBitDepth;
	int		iFileStatus;
	
	strFileName.TrimLeft();
	strFileName.TrimRight();
	if (strFileName.GetLength() == 0) return FILE_NOT_EXIST;

	//double check the file exists
	iFileStatus = IsBmpFile(strFileName);
	if (iFileStatus != GOOD_PIC) {
		if (flgCheckAttribute == TRUE) {
			CString strErr;
			if (iFileStatus == FILE_NOT_EXIST) {
				if (flgDraw == TRUE) {
					strErr.Format("File <%s> does not exist !", strFileName);
					//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.DoModal();
					return FILE_NOT_EXIST;
				}
				else {
					strErr.Format("File <%s> does not exist ! Continue ? ", strFileName);
					//int ans = ::MessageBox(NULL, strErr, "Pictogram Error", MB_YESNO|MB_ICONSTOP);
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Error";
					ErrorDlg.m_sMsg = strErr;
					ErrorDlg.nType = 2;
					int ans = ErrorDlg.DoModal();

					if (ans == IDYES) {
						return FILE_NOT_EXIST;
					}
					else {
						return QUIT;
					}
				}
			}
			if (iFileStatus == NOT_BMP_FILE) {
				strErr.Format("File <%s> is not in Bitmap format !", strFileName);
				//::MessageBox(NULL, strErr, "Pictogram Error", MB_OK|MB_ICONSTOP);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Error";
				ErrorDlg.m_sMsg = strErr;
				ErrorDlg.DoModal();
				return NOT_BMP_FILE;
			}
		}
		else {
			return BAD_FILE;
		}
	}

	// suppose it is a good bmp pic first, check it later
	//	strBmpFileName = strFileName;

	// read the image file
	ImgFile.Open(strFileName, CFile::modeRead);
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return BAD_FILE;
	}
	ImgFile.Close();

	// set source rectangle
	SrcRect.left = 0;
	SrcRect.top = 0;
	SrcRect.right = dib.m_pBMI->bmiHeader.biWidth;
	SrcRect.bottom = dib.m_pBMI->bmiHeader.biHeight;

	// get destination rectangle
	GetClientRect(&DesRect);

	if (flgDraw == TRUE) {
		// draw the image
		CDC*  pDC = GetDC();
		dib.Paint(pDC->GetSafeHdc(), &DesRect, &SrcRect);
	}

	if (flgCheckAttribute != TRUE) {
		// just draw the pic, now quit
		// do not worry about the <strBmpFileName>, it is no issue :)
		return DRAW_ONLY;
	}

	// check image size
	if (SrcRect.right != height && SrcRect.right != width) {
		CString strErr;
		strErr.Format("File <%s> image size is not correct (must be %d x %d) !", strFileName, height, width);

		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();

		SetWindowText("");
		return SIZE_ERROR;
	}

	// check image color bit depth
	iBitDepth = dib.m_pBMI->bmiHeader.biBitCount;
	if (iBitDepth != ColorBitDepth) {
		CString strErr;
		strErr.Format("File <%s> image color depth is not correct (must be %d bits) !", strFileName, ColorBitDepth);
		//::MessageBox(NULL, strErr,	"Pictogram Error", MB_OK|MB_ICONSTOP);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Error";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();
		
		SetWindowText("");
		return COLOR_ERROR;
	}

	// got a good pic
	strBmpFileName = strFileName;
	m_width = SrcRect.right;
	m_height = SrcRect.bottom;
	return GOOD_PIC;
}

int CImageArea::Draw16ColorBmpImage(CString sITS, CString sPIC_TYPE, CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw)
{
	if (sITS == "ST" && sPIC_TYPE == "SVMS")
		return Draw16ColorBmpImageSVMS(strFileName, flgCheckAttribute, flgDraw);
	if (sITS == "ST" && sPIC_TYPE == "BVMS")
		return Draw16ColorBmpImageBVMS(strFileName, flgCheckAttribute, flgDraw);
	if (sITS == "ST" && sPIC_TYPE == "EVMS")
		return Draw16ColorBmpImageEVMS(strFileName, flgCheckAttribute, flgDraw);             //WangDa added for WVT version
	if (sITS == "EMAS" && (sPIC_TYPE == "VMS" || sPIC_TYPE == "FGVMS"))
		return Draw16ColorBmpImage(strFileName, flgCheckAttribute, flgDraw);
	if (sITS == "EA" && sPIC_TYPE == "VMS")
		return Draw16ColorBmpImageEA(strFileName, flgCheckAttribute, flgDraw);
	else
		return QUIT;
}
