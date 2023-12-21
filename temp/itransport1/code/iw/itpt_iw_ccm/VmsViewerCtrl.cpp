// VmsViewerCtrl.cpp : implementation file //

#include "stdafx.h"
#include "VmsViewerCtrl.h"
#include "VmsContainer.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "resource.h"
#include "PictogramSelectionDlg.h"
#include "ColorEditBoxPalette.h"
#include "Gdipluspixelformats.h"
#include "GdiplusHelperFunctions.h"
#include "VMSTextLine.h"

#include "Gdiplusheaders.h"
#include "IWErrorLog.h"

using namespace vms;

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// VmsViewerCtrl
#define VMSVIEWER_CLASSNAME _T("MFCVmsViewerCtrl")
const VmsViewerCtrl::EDIT_BOX = 0x76543;
const VmsViewerCtrl::BUTTON = 0x76544;

VmsViewerCtrl::VmsViewerCtrl() : m_mouse_posx(0), m_mouse_posy(0), m_enable(TRUE), m_its(""), m_eqtType("VMS")
{
	m_vmsContainer = NULL;
	if (!RegisterWindowClass())
		AfxMessageBox("Register window class for VmsViewerCtrl failed");
	try {
		m_vmsContainer = new VmsContainer(this);
	} 
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
	}
}

void VmsViewerCtrl::setContentFromString(const CString& encodedStr, bool padPage)
{
	int currPage = m_vmsContainer->getCurrentPageNo();
	VmsContainer* tempContainer = m_vmsContainer;

	try {
		m_vmsContainer = VmsContainer::createFromString(this, encodedStr, padPage);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
		m_vmsContainer = NULL;
	}

	if (m_vmsContainer == NULL) {
		CIWErrorLog log;
		log.Error("VmsViewerCtrl::setContentFromString()", "Failed to set content for vms control");
		//Restore back
		m_vmsContainer = tempContainer;
		throw VmsException("Failed to set content for vms control");
	}
	else {
		//Successfully set new content, discard the old object
		setModeAll(VMS_HARD_READ_ONLY);
		setCurrentPage(currPage);
		delete tempContainer;
	}
}

void VmsViewerCtrl::setContentFromStringEmas(const CString& encodedStr, CString defaultPage, bool padPage, bool export)
{
	//CIWErrorLog log;
	//log.Trace("VmsViewerCtrl::setContentFromStringEmas", "start.");

	int currPage = m_vmsContainer->getCurrentPageNo();
	VmsContainer* tempContainer = m_vmsContainer;
	
	try {
		m_vmsContainer = VmsContainer::createFromStringEmas(this, encodedStr, defaultPage, padPage, export);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
		m_vmsContainer = NULL;
	}

	if (m_vmsContainer == NULL) {
		CIWErrorLog log;
		log.Error("VmsViewerCtrl::setContentFromStringEmas()", "Failed to set content for vms control");
		//Restore back
		m_vmsContainer = tempContainer;
		throw VmsException("Failed to set content for vms control");
	}
	else {
		//Successfully set new content, discard the old object
		setModeAll(VMS_HARD_READ_ONLY);
		setCurrentPage(currPage);
		delete tempContainer;
	}

	//log.Trace("VmsViewerCtrl::setContentFromStringEmas", "end.");
}

void VmsViewerCtrl::setContentFromStringSGT(const CString& encodedStr, bool export)
{
	CIWErrorLog log;
	log.Trace("VmsViewerCtrl::setContentFromStringSGT", "start.");
	log.Message("VmsViewerCtrl::setContentFromStringSGT", encodedStr);
	
	int currPage = m_vmsContainer->getCurrentPageNo();
	VmsContainer* tempContainer = m_vmsContainer;
	
	try {
		m_vmsContainer = VmsContainer::createFromStringSGT(this, encodedStr, export);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
		m_vmsContainer = NULL;
	}
	
	if (m_vmsContainer == NULL) {
		CIWErrorLog log;
		log.Error("VmsViewerCtrl::setContentFromStringSGT()", "Failed to set content for vms control");
		//Restore back
		m_vmsContainer = tempContainer;
		throw VmsException("Failed to set content for vms control");
	}
	else {
		//Successfully set new content, discard the old object
		setModeAll(VMS_HARD_READ_ONLY);
		setCurrentPage(currPage);
		delete tempContainer;
	}
	
	//log.Trace("VmsViewerCtrl::setContentFromStringEmas", "end.");
}

void VmsViewerCtrl::setPageFromString(int pageNo, CString encodedStr)
{
	try {
		VmsPage* page = m_vmsContainer->getPage(pageNo);
		m_vmsContainer->setPageFromString(page, encodedStr);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
	}
}

void VmsViewerCtrl::setPageFromStringEmas(int pageNo, CString encodedStr)
{
	try {
		VmsPage* page = m_vmsContainer->getPage(pageNo);
		m_vmsContainer->setPageFromStringEmas(page, encodedStr);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
	}
}

void VmsViewerCtrl::setPageFromStringSGT(int pageNo, CString encodedStr)
{
	try {
		VmsPage* page = m_vmsContainer->getPage(pageNo);
		m_vmsContainer->setPageFromStringSGT(page, encodedStr);
	}
	catch (VmsException& e)
	{
		AfxMessageBox(e.getMessage());
	}
}

void VmsViewerCtrl::addPageFromString(CString encodedStr)
{
	if (m_vmsContainer != NULL)
		m_vmsContainer->addPageFromString(encodedStr, TRUE);
}

/** 
 * @brief Export the current Vms to bitmap, for displaying in IW GIS
 * 
 * @param fileName
 * @param down_scale
 */
void VmsViewerCtrl::exportToFile(CString fileName, int size, float down_scale, float test_mode)
{
	int pageNo = getCurrentPageNo();

	VmsPage* vmsPage = m_vmsContainer->getCurrentPage();
	int pageWidth = vmsPage->getScaledWidth()/down_scale;
	int pageHeight = vmsPage->getScaledHeight()/down_scale;
	//Bitmap bmp(pageWidth, pageHeight*3 + 2, PixelFormat24bppRGB);

	LPWSTR wc_path = new WCHAR[fileName.GetLength()+1];
	StringUtil::S2W(fileName, wc_path);

	RectF rectF(0,0,pageWidth, pageHeight*size+2);
	CDC *cdc = GetDC();	
	Metafile metafile (wc_path, cdc->m_hDC, rectF, MetafileFrameUnitPixel, EmfTypeEmfPlusDual);
	Graphics graphics(&metafile);

	graphics.SetInterpolationMode(InterpolationModeHighQualityBilinear);
	graphics.SetSmoothingMode(SmoothingModeAntiAlias);


	if(test_mode == 1)
		graphics.SetTextRenderingHint(TextRenderingHintSystemDefault);
	else if(test_mode == 2)
		graphics.SetTextRenderingHint(TextRenderingHintSingleBitPerPixelGridFit);
	else if(test_mode == 3)
		graphics.SetTextRenderingHint(TextRenderingHintSingleBitPerPixel);
	else if(test_mode == 4)
		graphics.SetTextRenderingHint(TextRenderingHintAntiAliasGridFit);
	else if(test_mode == 5)
		graphics.SetTextRenderingHint(TextRenderingHintAntiAlias);
	else if(test_mode == 6)
		graphics.SetTextRenderingHint(TextRenderingHintClearTypeGridFit);

	SolidBrush whiteSolid(Color(255,255,255,255));
	Pen whiteDashedPen(&whiteSolid, 1);
	whiteDashedPen.SetDashStyle(DashStyleDash);

	SolidBrush blackSolid(Color(255,0,0,0));
	Pen blackPen(&blackSolid, 1);

	for (int i = 1; i <= size; ++i)
	{
		if (setCurrentPage(i))
		{
			int pageMode = getCurrentMode();
			setModeCurrentPage(VMS_HARD_READ_ONLY);
			
			m_vmsContainer->DrawExportCurrentPage(graphics, down_scale, 0, (i-1)*(pageHeight+1)-1, vmsPage->getScaledWidth(), vmsPage->getScaledHeight());
			
			//Revert
			setModeCurrentPage(pageMode);
		}
		else
		{
			Rect rect(0, (i-1)*(pageHeight+1)+1, pageWidth, pageHeight);
			graphics.DrawRectangle(&blackPen,rect);
			graphics.FillRectangle(&blackSolid,rect);
		}
	}


	for (i = 1; i <= size; ++i)
	{
		if (i != size)
		{
			graphics.DrawLine(&whiteDashedPen, 0, i*(pageHeight+1)-1, pageWidth, i*(pageHeight+1)-1);
		}
	}

	CLSID emfClsid;
	GetEncoderClsid(L"image/emf", &emfClsid);

	metafile.Save(wc_path, &emfClsid, NULL);
	delete[] wc_path;

	//Revert
	setCurrentPage(pageNo);

	//must release otherwise
	//"A required resource was unavailable" will pop up
	if(cdc)
		ReleaseDC(cdc);
}

VmsViewerCtrl::~VmsViewerCtrl()
{
	delete m_vmsContainer;
}

VmsViewerCtrl::Create(CWnd* pParentWnd, const RECT& rect, UINT nID, DWORD dwStyle)
{
	return CWnd::Create(VMSVIEWER_CLASSNAME, _T(""), dwStyle, rect, pParentWnd,
			nID);
}

BOOL VmsViewerCtrl::RegisterWindowClass()
{
	WNDCLASS wndcls;
	HINSTANCE hInst = AfxGetInstanceHandle();

	if (!(::GetClassInfo(hInst, VMSVIEWER_CLASSNAME, &wndcls))) {
		// otherwise we need to register a new class

		wndcls.style            =  CS_HREDRAW | CS_VREDRAW;
		wndcls.lpfnWndProc      = ::DefWindowProc;
		wndcls.cbClsExtra       = wndcls.cbWndExtra = 0;
		wndcls.hInstance        = hInst;
		wndcls.hIcon            = NULL;
		wndcls.hCursor          = AfxGetApp()->LoadStandardCursor(IDC_ARROW);
		wndcls.hbrBackground    = (HBRUSH) (COLOR_3DFACE + 1);
		wndcls.lpszMenuName     = NULL;
		wndcls.lpszClassName    = VMSVIEWER_CLASSNAME;

		if (!AfxRegisterClass(&wndcls)) {
			AfxThrowResourceException();
			return FALSE;
		}
	}

	return TRUE;
}
static UINT NEAR WM_CREATE_EDITBX = RegisterWindowMessage("CREATE_EDITBX");

BEGIN_MESSAGE_MAP(VmsViewerCtrl, CWnd)
	//{{AFX_MSG_MAP(VmsViewerCtrl)
	ON_WM_PAINT()
	ON_WM_LBUTTONDOWN()
	ON_COMMAND(ID_COLOR_AMBER, OnColorAmber)
	ON_WM_RBUTTONDOWN()
	ON_COMMAND(ID_COLOR_BLUE, OnColorBlue)
	ON_COMMAND(ID_COLOR_GREEN, OnColorGreen)
	ON_COMMAND(ID_COLOR_RED, OnColorRed)
	ON_COMMAND(ID_COLOR_WHITE, OnColorWhite)
	ON_REGISTERED_MESSAGE(WM_CREATE_EDITBX, OnCreateEditBox)
	ON_WM_ENABLE()
	ON_BN_CLICKED(BUTTON, OnButtonOk)
	ON_NOTIFY(NM_RETURN, EDIT_BOX, OnEditBoxEnterBtn)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()


	/////////////////////////////////////////////////////////////////////////////
	// VmsViewerCtrl message handlers

LRESULT VmsViewerCtrl::OnCreateEditBox(WPARAM wParam, LPARAM lParam)
{
	if (!m_editBox.Create(WS_CHILD , CRect(5,5,200,200), this, EDIT_BOX)) {
		AfxMessageBox("Create edit box failed");
		return (LRESULT)(FALSE);
	}
	if (!m_button.Create("OK", WS_CHILD, CRect(200,200,250,250), this, BUTTON)) {
		AfxMessageBox("Create button failed");
		return (LRESULT)(FALSE);
	}
	if (m_editBox.GetSafeHwnd()) {
		m_font.CreatePointFont(80, "Arial");
		m_editBox.SetFont(&m_font);
		return (LRESULT)(TRUE);
	}
	else
		return (LRESULT)(FALSE);
}

void VmsViewerCtrl::OnPaint() 
{
	CPaintDC dc(this); // device context for painting

	Graphics graphics(dc.m_hDC);
	if (m_enable) {
		m_vmsContainer->DrawCurrentPage(graphics);
	}
	else {
		int scale = 2;
		SolidBrush graySolid(Color(255,128,128,128));
		Pen grayPen(&graySolid, 1);
		Rect rect(0, 0, m_vmsContainer->getScaledWidth()-1, m_vmsContainer->getScaledHeight()-1);
		graphics.DrawRectangle(&grayPen,rect);
		graphics.FillRectangle(&graySolid,rect);
	}

	// Do not call CWnd::OnPaint() for painting messages
}

void VmsViewerCtrl::OnLButtonDown(UINT nFlags, CPoint point) 
{
	CWnd::OnLButtonDown(nFlags, point);

	if (m_enable && !m_editBox.IsWindowVisible()) {
		NotifyParent();

		if (!m_editBox.GetSafeHwnd())
			setFocus(TRUE);
		if ((getCurrentMode() == VMS_NORMAL_EDITABLE) 
				|| (getCurrentMode() == VMS_CUSTOM_EDITABLE)
				|| (getCurrentMode() == VMS_ALL_EDITABLE)){
			OnLClickEdit(point, getCurrentMode());
		}
	}
}

void VmsViewerCtrl::OnLClickEdit(CPoint point, int mode)
{
	VmsPage* vmsPage = NULL;
	if (m_vmsContainer != NULL) {
		vmsPage = m_vmsContainer->getCurrentPage();
	}
	if (vmsPage != NULL) {
		m_mouse_posx = point.x;
		m_mouse_posy = point.y;
		m_ctx_x = point.x;	
		m_ctx_y = point.y;	

		if ( ((mode == VMS_NORMAL_EDITABLE) && !(vmsPage->isEditableAt(m_mouse_posx, m_mouse_posy))) ||
		   ((mode == VMS_CUSTOM_EDITABLE) && (vmsPage->isEditableAt(m_mouse_posx, m_mouse_posy))) ||
		   (mode == VMS_ALL_EDITABLE) )
		{
			if (vmsPage->getTypeAt(m_mouse_posx, m_mouse_posy) == VMS_TEXT) {
				EditTextLine(vmsPage, point);
			}
			else if (vmsPage->getTypeAt(m_mouse_posx, m_mouse_posy) == VMS_BITMAP)
			{
				SelectPictogram(vmsPage, point);
			}
		}
	}
}

void VmsViewerCtrl::EditTextLine(VmsPage* vmsPage, CPoint point)
{
	CString text;
	CRect myRect = vmsPage->getScaledShapeSize(point);
	if (myRect != CRect(0,0,0,0)) {
		m_editBox.ShowWindow(FALSE);
		m_button.ShowWindow(FALSE);
		m_editBox.MoveWindow(myRect.left, myRect.top,myRect.Width(), myRect.Height());
		m_button.MoveWindow(myRect.left + myRect.Width(), myRect.top, 25, myRect.Height() + 2);
		Invalidate();
		UpdateWindow();
		text = vmsPage->getTextAt(m_mouse_posx, m_mouse_posy);
		int align = vmsPage->getTextAlignAt(m_mouse_posx, m_mouse_posy);
		int color = vmsPage->getColorTextAt(m_mouse_posx, m_mouse_posy);
		if (align == ALIGN_LEFT)
			text.TrimRight();
		if (align == ALIGN_RIGHT)
			text.TrimLeft();
		m_editBox.SetButtonColor(color);
		m_editBox.SetWindowText(text);
		m_editBox.SetLimitText(vmsPage->getLimitTextAt(point.x, point.y));
		m_editBox.SetSel(text.GetLength(), text.GetLength());
		m_editBox.ShowWindow(TRUE);
		m_button.ShowWindow(TRUE);
		m_editBox.SetFocus();
	}
}

void VmsViewerCtrl::NotifyParent()
{
	NMHDR nmhdr;
	nmhdr.code 		= NM_CLICK;
	nmhdr.idFrom 	= GetDlgCtrlID();
	nmhdr.hwndFrom 	= GetSafeHwnd();
	GetParent()->SendMessage(WM_NOTIFY, (WPARAM)GetDlgCtrlID(), (LPARAM)&nmhdr);
}

void VmsViewerCtrl::SelectPictogram(VmsPage* vmsPage, CPoint point)
{
	CRect myRect = vmsPage->getShapeSize(point);

	CPictogramSelectionDlg pictoSelectDlg;
	//Drawn vms is twice the real size of bitmap, thus we need to rescale

	pictoSelectDlg.SetFilterWidth(myRect.Width());
	pictoSelectDlg.SetFilterHeight(myRect.Height());
	pictoSelectDlg.SetITS(m_its);
	pictoSelectDlg.SetEquipmentType(m_eqtType);

	CIWErrorLog log;
	log.TraceFormat("VmsViewerCtrl::SelectPictogram", "ITS - [%s], Type - [%s], Width - [%d], Height - [%d]", m_its, m_eqtType, myRect.Width(), myRect.Height());
	if (pictoSelectDlg.DoModal() == IDOK) {
		log.TraceFormat("VmsViewerCtrl::SelectPictogram", "X - [%d], Y - [%d], PicCode - [%d]", m_mouse_posx, m_mouse_posy, pictoSelectDlg.GetSelectedPicCode());
		vmsPage->setPicCodeAt(m_mouse_posx, m_mouse_posy, pictoSelectDlg.GetSelectedPicCode());
		GetParent()->SendMessage(WM_COMMAND, MAKEWPARAM(GetDlgCtrlID(), VMS_CHANGED), (LPARAM)m_hWnd);
		Invalidate();
		log.TraceFormat("VmsViewerCtrl::SelectPictogram", "Invalidate");
		UpdateWindow();
		log.TraceFormat("VmsViewerCtrl::SelectPictogram", "UpdateWindow");
	}
}

void VmsViewerCtrl::PreSubclassWindow() 
{
	CWnd::PreSubclassWindow();
	//Workaround for MFC's limitation
	//Directly put creation code for the child edit box here does not work
	this->PostMessage(WM_CREATE_EDITBX);
}

BOOL VmsViewerCtrl::PreTranslateMessage(MSG* pMsg) 
{
	return CWnd::PreTranslateMessage(pMsg);
}

void VmsViewerCtrl::OnColorAmber() 
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
		page->setColorAt(m_ctx_x, m_ctx_y, AMBER);
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::OnRButtonDown(UINT nFlags, CPoint point) 
{
	CFunctionControl functionControl;
	if (functionControl.IsFunctionValid("DEV_DEBUG"))
	{
		m_ctx_x = point.x;
		m_ctx_y = point.y;
		CString out;
		out.Format("Mode = %d \nContent = %s", getCurrentMode(), m_vmsContainer->getStringContent()); 
		AfxMessageBox(out);

// 		exportToFile("vms.bmp");
// 		exportToFile("vms_s.bmp", 1.6);
		exportToFile("vms.emf", 1.6, 6);
		CWnd::OnRButtonDown(nFlags, point);
	}
}

void VmsViewerCtrl::OnColorBlue() 
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
		page->setColorAt(m_ctx_x, m_ctx_y, BLUE);
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::OnColorGreen() 
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
		page->setColorAt(m_ctx_x, m_ctx_y, GREEN);
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::OnColorRed() 
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
		page->setColorAt(m_ctx_x, m_ctx_y, RED);
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::OnColorWhite() 
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
		page->setColorAt(m_ctx_x, m_ctx_y, WHITE);
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::setPalette(const CColorEditBoxPalette& palette)
{
	m_palette = palette;
	m_editBox.SetMenu(palette);
}

void VmsViewerCtrl::setOffset(int x, int y)
{
	if (m_vmsContainer!= NULL)
		m_vmsContainer->setOffset(x, y);
}

void VmsViewerCtrl::setModeCurrentPage(int mode)
{
	if (m_vmsContainer!= NULL)
		m_vmsContainer->setModeCurrentPage(mode);
	m_editBox.ShowWindow(FALSE);
	m_button.ShowWindow(FALSE);
}

void VmsViewerCtrl::setMode(int pageNo, int mode)
{
	VmsPage* page = m_vmsContainer->getPage(pageNo);
	if (page != NULL)
		page->setMode(mode);
	m_editBox.ShowWindow(FALSE);
	m_button.ShowWindow(FALSE);
}

void VmsViewerCtrl::setModeAll(int mode)
{
	if (m_vmsContainer!= NULL)
		m_vmsContainer->setModeAll(mode);
	m_editBox.ShowWindow(FALSE);
	m_button.ShowWindow(FALSE);
}

void VmsViewerCtrl::setFocus(int focus)
{
	if (!focus)
		m_focus = focus;
}

bool VmsViewerCtrl::setCurrentPage(int pageNo) 
{ 
	if (m_vmsContainer != NULL) {
		try {
			m_vmsContainer->setCurrentPage(pageNo);
		}
		catch (VmsException& ex) {
			CIWErrorLog log;
			log.Error("VmsViewerCtrl::setCurrentPage()", "pageNo = " + StringUtil::toString(pageNo) + ex.getMessage());
			return false;
		}
		return true;
	}
	return false;
}

CString VmsViewerCtrl::exportToString() const
{
	return m_vmsContainer->getStringContent();
}

CString VmsViewerCtrl::getPicCodeString() const
{
	return m_vmsContainer->getPicCodeContent();
}

CString VmsViewerCtrl::exportToString(short toggleDuration) const
{
	return m_vmsContainer->getStringContent(toggleDuration);
}

void VmsViewerCtrl::OnEnable(BOOL bEnable) 
{
	CWnd::OnEnable(bEnable);

	m_enable = bEnable;
	if (!m_enable) {
		m_editBox.ShowWindow(FALSE);
		m_button.ShowWindow(FALSE);
	}
	Invalidate();
	UpdateWindow();
}

void VmsViewerCtrl::exportCurrentPage(CGlobeVar::ST_T_COLORVMS_PAGE& vmsStruct) const
{
	try {
		VmsPage* page = m_vmsContainer->getCurrentPage();
		page->exportContent(vmsStruct);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void VmsViewerCtrl::exportCurrentPage(CGlobeVar::ST_T_VMS_BASE& vmsStruct) const
{
	try {
		VmsPage* page = m_vmsContainer->getCurrentPage();
		page->exportContent(vmsStruct);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void VmsViewerCtrl::exportCurrentPage(CGlobeVar::ST_T_VMS_EMAS_BASE& vmsStruct) const
{
	try {
		VmsPage* page = m_vmsContainer->getCurrentPage();
		page->exportContent(vmsStruct);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void VmsViewerCtrl::exportCurrentPage(CGlobeVar::ST_T_VMS1& vmsStruct) const
{
	try {
		VmsPage* page = m_vmsContainer->getCurrentPage();
		page->exportContent(vmsStruct);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void VmsViewerCtrl::exportCurrentPage(CGlobeVar::ST_T_VMS2& vmsStruct) const
{
	try {
		VmsPage* page = m_vmsContainer->getCurrentPage();
		page->exportContent(vmsStruct);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void VmsViewerCtrl::OnButtonOk()
{
	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL) {
		CString text;
		m_editBox.GetWindowText(text);
		if ( IsTextValid(text, page->getTemplateType()) )
		{
			int nStart, nEnd, nLength;
			m_editBox.GetSel(nStart, nEnd);
			nLength = nEnd - nStart;

			page->setTextAt(m_mouse_posx, m_mouse_posy, text);
			//page->setColorAt(m_mouse_posx, m_mouse_posy, m_editBox.GetButtonColor());
			page->setColorAt(m_mouse_posx, m_mouse_posy, nStart, nLength, m_editBox.GetButtonColor());
			m_editBox.ShowWindow(FALSE);
			m_button.ShowWindow(FALSE);
			Invalidate();
			UpdateWindow();
			GetParent()->SendMessage(WM_COMMAND, MAKEWPARAM(GetDlgCtrlID(), VMS_CHANGED), (LPARAM)m_hWnd);
		}
		else
		{
			CString out;

			if( ( page->getTemplateType().CompareNoCase("SGT_EVMS") == 0 ) ||
				( page->getTemplateType().CompareNoCase("SGT_SVMS") == 0 ) )
			{
				out.Format("The following characters are not allowed: %c %c %c %c %c %c", vms::getLineDelimiter(), vms::getPageDelimiter(), vms::getTokenDelimiter(), vms::getSTTunnelLineDelimiter(), vms::getSTTunnelPageDelimiter(), vms::getSTColorVMSDimDelimiter());
			}
			else
			{
				out.Format("The following characters are not allowed: %c %c %c", vms::getLineDelimiter(), vms::getPageDelimiter(), vms::getTokenDelimiter());
			}

			AfxMessageBox(out);
		}
	}
}

bool VmsViewerCtrl::IsTextValid(CString text, CString type)
{

	int found = text.Find(vms::getLineDelimiter());
	if (found != -1)
		return false;

	found = text.Find(vms::getPageDelimiter());
	if (found != -1)
		return false;

	found = text.Find(vms::getTokenDelimiter());
	if (found != -1)
		return false;

	if( ( type.CompareNoCase("SGT_EVMS") == 0 ) ||
		( type.CompareNoCase("SGT_SVMS") == 0 ) )
	{
		found = text.Find(vms::getSTTunnelLineDelimiter());
		if (found != -1)
			return false;
		found = text.Find(vms::getSTTunnelPageDelimiter());
		if (found != -1)
			return false;
		found = text.Find(vms::getSTColorVMSDimDelimiter());
		if (found != -1)
			return false;
	}

	return true;
}

void VmsViewerCtrl::setTemplateIdCurrentPage(CString id)
{
	CIWErrorLog log;
	log.TraceFormat("VmsViewerCtrl::setTemplateIdCurrentPage", "start. TemplateId - [%s]", id);

	VmsPage* page = m_vmsContainer->getCurrentPage();
	if (page != NULL)
	{
		try 
		{
			if (id != "") {
				page->setTemplateId(id);
				page->LoadTemplate();
			}
		}
		catch (VmsException& ex)
		{
			AfxMessageBox(ex.getMessage());
		}
	}
	else
	{
		log.TraceFormat("VmsViewerCtrl::setTemplateIdCurrentPage", "current page is null");
		AfxMessageBox("VmsViewerCtrl::setTemplateIdCurrentPage - current page is null");
	}

	log.Trace("VmsViewerCtrl::setTemplateIdCurrentPage", "end.");
}

void VmsViewerCtrl::setTemplateId(int pageNo, CString id)
{
	CIWErrorLog log;
	log.TraceFormat("VmsViewerCtrl::setTemplateId", "PageNo - [%d], TemplateId - [%s]", pageNo, id);
	
	VmsPage* page = m_vmsContainer->getPage(pageNo);
	if (page != NULL)
	{
		try 
		{
			if (id != "") {
				page->setTemplateId(id);
				page->LoadTemplate();
			}
		}
		catch (VmsException& ex)
		{
			AfxMessageBox(ex.getMessage());
		}
	}
	else
	{
		CString msg;
		msg.Format("VmsViewerCtrl::setTemplateId() - page %d is null", pageNo);
		AfxMessageBox(msg);
	}
}

void VmsViewerCtrl::setCurrentPageEnable(BOOL enable)
{
	ASSERT(m_vmsContainer != NULL);
	m_vmsContainer->setEnable(getCurrentPageNo(), enable);
	ShowWindow(enable); Invalidate(); UpdateWindow(); 
}

void VmsViewerCtrl::setEnable(int pageNo, BOOL enable) 
{
	if (m_vmsContainer != NULL)
		m_vmsContainer->setEnable(pageNo, enable);
}

void VmsViewerCtrl::setEnableAll(BOOL enable) 
{ 
	if (m_vmsContainer != NULL)
		m_vmsContainer->setEnableAll(enable); 
}

void VmsViewerCtrl::reset() 
{ 
	if (m_vmsContainer != NULL)
		m_vmsContainer->resetAll();
}

int VmsViewerCtrl::getCurrentPageNo() const
{
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getCurrentPageNo(); 
	else 
		throw (VmsException("m_vmsContainer is null"));
}

int VmsViewerCtrl::getNoOfPage() const
{
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getSize(); 
	else 
		throw (VmsException("m_vmsContainer is null"));
}

int VmsViewerCtrl::getCurrentMode() const 
{ 
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getCurrentPage()->getCurrentMode(); 
	else 
		throw (VmsException("m_vmsContainer is null"));
}

int VmsViewerCtrl::getModeByPage(int pageNo) const 
{ 
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getPage(pageNo)->getCurrentMode();
	else 
		throw (VmsException("m_vmsContainer is null"));
}

int VmsViewerCtrl::getLastMode() const 
{ 
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getCurrentPage()->getLastMode(); 
	else 
		throw (VmsException("m_vmsContainer is null"));
}

CString VmsViewerCtrl::getCurrentTemplateId() const 
{
	if (m_vmsContainer != NULL)
		return m_vmsContainer->getCurrentPage()->getTemplateId(); 
	else 
		throw (VmsException("m_vmsContainer is null"));
}

CString VmsViewerCtrl::getTemplateId(int pageNo) const
{
	return m_vmsContainer->getTemplateId(pageNo);
}

BOOL VmsViewerCtrl::isCurrentPageEnabled() const 
{ 
	BOOL result = FALSE;
	try {
		result = m_vmsContainer->isPageEnabled(getCurrentPageNo()); 
	}
	catch (VmsException& ex)  {
		CIWErrorLog log;
		log.Error("VmsViewerCtrl::isCurrentPageEnabled()", ex.getMessage());
		return FALSE;
	}
	return result; 
}

BOOL VmsViewerCtrl::isPageEnabled(int pageNo) const 
{
	return m_vmsContainer->isPageEnabled(pageNo); 
}

ShapeColor VmsViewerCtrl::getColorFromPalette(int i) const
{
	return m_palette.GetColor(i);		
}

int VmsViewerCtrl::getPaletteSize()
{
	return m_palette.GetSize();
}

void VmsViewerCtrl::OnEditBoxEnterBtn(NMHDR* pNMHDR, LRESULT* pResult)
{
	OnButtonOk();
}

void VmsViewerCtrl::setITS(CString its)
{
	m_its = its;
}

CString VmsViewerCtrl::getITS() const
{
	return m_its;
}

void VmsViewerCtrl::setEqtType(CString eqtType)
{
	m_eqtType = eqtType;
}

CString VmsViewerCtrl::getEqtType() const
{
	return m_eqtType;
}