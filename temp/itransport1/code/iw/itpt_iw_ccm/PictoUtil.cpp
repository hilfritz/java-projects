// PictoUtil.cpp: implementation of the PictoUtil class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "dib.h"
#include "PictoUtil.h"
#include "ImageArea.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

CImageArea PictoUtil::m_ImageArea;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

PictoUtil::PictoUtil()
{

}

PictoUtil::~PictoUtil()
{

}

/** 
 * @brief Filter pictoList based on width and height
 * 
 * @param pictoList
 * @param width
 * @param height
 *
 * @post pictoList stores only picto struct with specified width and height
 */
void PictoUtil::FilterImageHeaderList(PictoList& pictoList, int width, int height)
{
	CIWErrorLog log;
	log.TraceFormat("PictoUtil::FilterImageHeaderList", "PictoListSize - [%d], Width - [%d], Height - [%d]", pictoList.GetSize(), width, height);
	PictoList filteredList;
	for(int i = 0; i < pictoList.GetSize(); i++)
	{		
		CString strPath = pictoList[i].sPath;

		if (pictoList[i].rID != 0) {
			if (IsCorrectSize(strPath, width, height))
				filteredList.Add(pictoList[i]);
		}
	}
	pictoList.RemoveAll();
	pictoList.FreeExtra();
	pictoList.Copy(filteredList);
	log.TraceFormat("PictoUtil::FilterImageHeaderList", "end. Filtered list count - [%d]", pictoList.GetSize());
}

/** 
 * @brief Load images into imgList from info in pictoList
 * @note imgList should be newly created
 * 
 * @param imgList
 * @param pictoList
 * @param width
 * @param height
 *
 * @post imgList stores images from pictoList
 */
void PictoUtil::LoadImageList(CImageList* imgList, PictoList& pictoList, int width, int height)
{
	CIWErrorLog log;
	log.Trace("PictoUtil::LoadImageList", "start.");
	log.TraceFormat("PictoUtil::LoadImageList", "PictoListSize - [%d], Width - [%d],  Height - [%d]", pictoList.GetSize(), width, height);

	//Init image list
	int iImageNumber = pictoList.GetSize();
	imgList->Create(width, height, ILC_COLOR24, 0, 1);
	imgList->SetImageCount(iImageNumber);

	// make the image list
	for(int i = 0; i < iImageNumber; i++)
	{		
		// load the bitmap
		CString strPath = pictoList[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				//Open file and load into dib
				CFile ImgFile;
				ImgFile.Open(strPath, CFile::modeRead);
				CDib dib;
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				int nWidth = dib.m_pBMI->bmiHeader.biWidth;
				int nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = width;
				dib.m_pBMI->bmiHeader.biHeight = height;

				CString sDimension;
				sDimension.Format("%d x %d", nHeight, nWidth); 
				pictoList[i].sDimension = sDimension;

				// create thumbnail bitmap section
				HBITMAP hBitmap = ::CreateDIBSection(NULL, 
						dib.m_pBMI, 
						DIB_RGB_COLORS, 
						NULL, 
						NULL, 
						0); 

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				HDC	hMemDC = ::CreateCompatibleDC(NULL);	
				HGDIOBJ	hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				HPALETTE hPal = NULL;
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0, 
						width, height, 
						0, 0, 
						dib.m_pBMI->bmiHeader.biWidth, 
						dib.m_pBMI->bmiHeader.biHeight, 
						dib.m_pBits, 
						dib.m_pBMI, 
						DIB_RGB_COLORS, 
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				CBitmap* pImage = new CBitmap();		 
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				imgList->Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch (CString& ex) {
			//no picture file, use default 
			CBitmap* pImage = new CBitmap();		 
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			imgList->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

/** 
 * @brief Check if the size of the bitmap at specified path is correct
 * 
 * @param strPath
 * @param width
 * @param height
 * 
 * @return true if correct size
 */
bool PictoUtil::IsCorrectSize(CString strPath, int width, int height)
{
	try
	{
		CFile ImgFile;
		ImgFile.Open(strPath, CFile::modeRead);
		
		CDib dib;
		if (dib.Read(ImgFile) == 0) {
			ImgFile.Close();
			return false;
		}
		
		ImgFile.Close();
		if ((dib.m_pBMI->bmiHeader.biWidth == width) 
			&& (dib.m_pBMI->bmiHeader.biHeight == height))
			return true;
		else
		return false;
	}
	catch (CFileException* e)
	{
		CIWErrorLog log;
		TCHAR msg[255];
		e->GetErrorMessage(msg, 255);
		log.Error("PictoUtil::IsCorrectSize", msg);
		return false;
	}
	catch (CException* e)
	{
		CIWErrorLog log;
		TCHAR msg[255];
		e->GetErrorMessage(msg, 255);
		log.Error("PictoUtil::IsCorrectSize", msg);
		return false;
	}
	catch (...)
	{
		CIWErrorLog log;
		log.ErrorFormat("PictoUtil::IsCorrectSize", "Error to read file [%s]", strPath);
		return false;
	}
}

