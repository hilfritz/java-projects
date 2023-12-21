// VMSBitmap.cpp: implementation of the VMSBitmap class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "VMSBitmap.h"
#include "VmsPage.h"
#include "VmsUtil.h"
#include "StringUtil.h"
#include "IWErrorLog.h"
using namespace vms;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
//#define new DEBUG_NEW
//This conflicts with GDI+ new operator
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VMSBitmap::VMSBitmap() : m_path(_T("")) 
{
	m_pImage = NULL;
	m_id = _T("");
	m_type = VMS_BITMAP;
	m_fixed = false;
}

VMSBitmap::VMSBitmap(CString _id, bool _editable, int _height, int _width, int
		_posx, int _posy, CString _path, float scale, bool fixed)
{
	init(_id, _editable, _height, _width, _posx, _posy, _path, scale, fixed);
}

void VMSBitmap::init(CString _id, bool _editable, int _height, int _width, int
					 _posx, int _posy, CString _path, float scale, bool fixed)
{
	m_id = _id;
	m_editable = _editable;
	m_scale = scale;
	m_height = _height;
	m_width = _width;
	m_posx = _posx;
	m_posy = _posy;
	m_path = _path;
	m_pImage = NULL;
	setPic(m_path);
	m_type = VMS_BITMAP;
	m_fixed = fixed;
}

/** 
 * @brief Draw the bitmap. Draw wire frame if no image is loaded.
 * 
 * @param graphics GDI+ Graphics object used to draw
 */
void VMSBitmap::Draw(Graphics& graphics, float down_scale, int x, int y) const
{
	if (m_pImage != NULL)
	{
		Rect rect(x + (m_scaledOffsetX + m_scaledPosx)/down_scale,
				y + (m_scaledOffsetY + m_scaledPosy)/down_scale,
				m_pImage->GetWidth()/down_scale,
				m_pImage->GetHeight()/down_scale);
		graphics.DrawImage(m_pImage,
				rect,
				0, 0,
				m_pImage->GetWidth(), m_pImage->GetHeight(),
				UnitPixel
				);
	}

	if (m_showWireFrame != 0)
	{
		if (!m_fixed)
		{
			DrawWireFrame(graphics, down_scale, x, y);
		}
	}
}

void VMSBitmap::DrawActual(Graphics& graphics, int x, int y) const
{
	if (m_pImage != NULL)
	{
		Rect rect(m_offsetx + x + m_posx,
			m_offsety + y + m_posy,
			m_width,
			m_height);
		graphics.DrawImage(m_pImage,
			rect,
			0, 0,
			m_pImage->GetWidth(), m_pImage->GetHeight(),
			UnitPixel
			);
	}

	if (m_showWireFrame != 0)
	{
		if (!m_fixed)
		{
			DrawActualWireFrame(graphics, x, y);
		}
	}
}

VMSBitmap::~VMSBitmap()
{
    delete m_pImage;
}

void VMSBitmap::setContent(VmsPage& page) {
	VMSShape::setContent(page);
	page.setContent(*this);
}

void VMSBitmap::setPic(int& picCode, CString eqtType)
{
	if (picCode == 0)
	{
		picCode = strtol(getBlankPictoId(m_width, m_height), NULL, 10);
		if (picCode == 0)
			AfxMessageBox("Can not find blank pictogram with size " 
					+ StringUtil::toString(m_width) + "x"
					+ StringUtil::toString(m_height) 
					+ ". Default pic code set to 0.");
	}
	CString filePath = getPicFileName(picCode, eqtType); 
	filePath.TrimLeft();
	filePath.TrimRight();
	if (filePath == "") {
		delete m_pImage;
		m_pImage = NULL;
	}
	else 
	{
		setPic(filePath);
	}
}

void VMSBitmap::setPic(CString picPath)
{
	picPath.TrimLeft();
	picPath.TrimRight();
	if (picPath == "")
	{
		//CIWErrorLog log;
		//log.Error("VMSBitmap::setPic(CString)", "image is null");
		delete m_pImage;
		m_pImage = NULL;
		return;
	}

	LPWSTR wc_path = new WCHAR[picPath.GetLength()+1];
	StringUtil::S2W(picPath, wc_path);

	//TODO: This method is ugly and not exception-safe
	//Need to refactor to encapsulate new/delete
	delete m_pImage;

	//Workaround for GDI+'s file locking behaviour
	//See MSDN Article ID: KB 814675
	//Load image from file
	Image* temp = new Image(wc_path);
	delete[] wc_path;

	//Resize
	m_pImage = new Bitmap(m_scaledWidth, m_scaledHeight, PixelFormat24bppRGB);
	Graphics* graphics = Graphics::FromImage(m_pImage);
	graphics->SetInterpolationMode(InterpolationModeNearestNeighbor);    //Low quality interpolation
	//graphics->SetInterpolationMode(InterpolationModeHighQualityBicubic); //High quality interpolation
    graphics->DrawImage(temp,                     // Source image
            Rect(0, 0, m_scaledWidth, m_scaledHeight),         // Destination rect
            0, 0,                                  // Upper left corner of temp2
            temp->GetWidth(), temp->GetHeight(), // Width and height of temp2
            UnitPixel,                              // Unit in pixel
			NULL,
			NULL,
			NULL
			);
	delete graphics;
	delete temp; //The file is unlocked
}

int VMSBitmap::getScaledX() const
{
	return m_posx * m_scale;
}

int VMSBitmap::getScaledY() const
{
	return m_posy * m_scale;
}

int VMSBitmap::getScaledHeight() const
{
	return m_height * m_scale;
}

int VMSBitmap::getScaledWidth() const
{
	return m_width * m_scale;
}

int VMSBitmap::getScaledOffsetX() const
{
	return m_offsetx * m_scale;
}

int VMSBitmap::getScaledOffsetY() const
{
	return m_offsety * m_scale;
}
