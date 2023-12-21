package dirUpload;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

import javax.swing.JTable;
import javax.swing.RepaintManager;
import javax.swing.table.JTableHeader;

/**
 * A simple utility class that lets you very simply print an arbitrary component. Just pass the component to the
 * PrintUtilities.printComponent. The component you want to print doesn't need a print method and doesn't have to
 * implement any interface or do anything special at all.
 * <P>
 * If you are going to be printing many times, it is marginally more efficient to first do the following:
 * 
 * <PRE>
 * PrintUtilities printHelper = new PrintUtilities(theComponent);
 * </PRE>
 * 
 * then later do printHelper.print(). But this is a very tiny difference, so in most cases just do the simpler
 * PrintUtilities.printComponent(componentToBePrinted).
 * 
 * 7/99 Marty Hall, http://www.apl.jhu.edu/~hall/java/ May be freely used or adapted.
 */

public class PrintUtilities implements Printable {
	private Component componentToBePrinted;
	private static JTable ftable;

	JTableHeader tableHeader;
	int[] subTableSplit = null;
	boolean pageinfoCalculated = false;
	int totalNumPages = 0;
	int prevPageIndex = 0;
	int subPageIndex = 0;
	int subTableSplitSize = 0;
	double tableHeightOnFullPage, headerHeight;
	double pageWidth, pageHeight;
	int fontHeight, fontDesent;
	double tableHeight, rowHeight;

	public static void printComponent(Component c, JTable table) {
		ftable = table;
		new PrintUtilities(c).print();
	}

	public PrintUtilities(Component componentToBePrinted) {
		this.componentToBePrinted = componentToBePrinted;
	}

	public void print() {
		PrinterJob printJob = PrinterJob.getPrinterJob();
		printJob.setPrintable(this);
		if (printJob.printDialog())
			try {
				printJob.print();
			} catch (PrinterException pe) {
				System.out.println("Error printing: " + pe);
			}
	}

	public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
		if (pageIndex > 0) {
			return (NO_SUCH_PAGE);
		} else {
			Graphics2D g2d = (Graphics2D) g;
			g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
			disableDoubleBuffering(componentToBePrinted);
			componentToBePrinted.paint(g2d);
			enableDoubleBuffering(componentToBePrinted);
			return (PAGE_EXISTS);
		}
	}

	/*
	 * public int print(Graphics g, PageFormat pageFormat, int pageIndex) throws PrinterException { Graphics2D g2 =
	 * (Graphics2D) g; g2.setColor(Color.black); disableDoubleBuffering(componentToBePrinted); int
	 * fontHeight=g2.getFontMetrics().getHeight(); int fontDesent=g2.getFontMetrics().getDescent();
	 * 
	 * //leave room for page number double pageHeight = pageFormat.getImageableHeight()-fontHeight; double pageWidth =
	 * pageFormat.getImageableWidth(); double tableWidth = (double) ftable.getColumnModel().getTotalColumnWidth();
	 * double scale = 1; if (tableWidth >= pageWidth) { scale = pageWidth / tableWidth; }
	 * 
	 * double headerHeightOnPage= ftable.getTableHeader().getHeight()*scale; double tableWidthOnPage=tableWidth*scale;
	 * 
	 * double oneRowHeight=(ftable.getRowHeight()+ ftable.getRowMargin())*scale; int
	 * numRowsOnAPage=(int)((pageHeight-headerHeightOnPage)/oneRowHeight); double
	 * pageHeightForTable=oneRowHeight*numRowsOnAPage; int totalNumPages=
	 * (int)Math.ceil(((double)ftable.getRowCount())/numRowsOnAPage); if(pageIndex>=totalNumPages) { return
	 * NO_SUCH_PAGE; }
	 * 
	 * g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
	 * g2.drawString("Page: "+(pageIndex+1),(int)pageWidth/2-35, (int)(pageHeight+fontHeight-fontDesent));//bottom
	 * center
	 * 
	 * g2.translate(0f,headerHeightOnPage); g2.translate(0f,-pageIndex*pageHeightForTable);
	 * 
	 * //If this piece of the table is smaller than the size available, //clip to the appropriate bounds. if (pageIndex
	 * + 1 == totalNumPages) { int lastRowPrinted = numRowsOnAPage * pageIndex; int numRowsLeft = ftable.getRowCount() -
	 * lastRowPrinted; g2.setClip(0, (int)(pageHeightForTable * pageIndex), (int) Math.ceil(tableWidthOnPage), (int)
	 * Math.ceil(oneRowHeight * numRowsLeft)); } //else clip to the entire area available. else { g2.setClip(0,
	 * (int)(pageHeightForTable*pageIndex), (int) Math.ceil(tableWidthOnPage), (int) Math.ceil(pageHeightForTable)); }
	 * 
	 * g2.scale(scale,scale); ftable.paint(g2); g2.scale(1/scale,1/scale);
	 * g2.translate(0f,pageIndex*pageHeightForTable); g2.translate(0f, -headerHeightOnPage); g2.setClip(0, 0,(int)
	 * Math.ceil(tableWidthOnPage), (int)Math.ceil(headerHeightOnPage)); g2.scale(scale,scale);
	 * ftable.getTableHeader().paint(g2);//paint header at top
	 * 
	 * enableDoubleBuffering(componentToBePrinted);
	 * 
	 * return Printable.PAGE_EXISTS; }
	 */

	/*
	 * public int print(Graphics g, PageFormat pageFormat, int pageIndex) throws PrinterException { Graphics2D
	 * g2=(Graphics2D)g;
	 * 
	 * if(!pageinfoCalculated) { getPageInfo(g, pageFormat); }
	 * 
	 * g2.setColor(Color.black); if(pageIndex>=totalNumPages) { return NO_SUCH_PAGE; } if (prevPageIndex != pageIndex) {
	 * subPageIndex++; if( subPageIndex == subTableSplitSize -1) { subPageIndex=0; } }
	 * 
	 * g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
	 * 
	 * int rowIndex = pageIndex/ (subTableSplitSize -1);
	 * 
	 * printTablePart(g2, pageFormat, rowIndex, subPageIndex); prevPageIndex= pageIndex;
	 * 
	 * return Printable.PAGE_EXISTS; }
	 * 
	 * 
	 * public void getPageInfo(Graphics g, PageFormat pageFormat) { subTableSplit = null; subTableSplitSize = 0;
	 * subPageIndex = 0; prevPageIndex = 0;
	 * 
	 * fontHeight=g.getFontMetrics().getHeight(); fontDesent=g.getFontMetrics().getDescent();
	 * 
	 * tableHeader = ftable.getTableHeader(); double headerWidth = tableHeader.getWidth(); headerHeight =
	 * tableHeader.getHeight() + ftable.getRowMargin();
	 * 
	 * pageHeight = pageFormat.getImageableHeight(); pageWidth = pageFormat.getImageableWidth();
	 * 
	 * double tableWidth = ftable.getColumnModel().getTotalColumnWidth(); tableHeight = ftable.getHeight(); rowHeight =
	 * ftable.getRowHeight() + ftable.getRowMargin();
	 * 
	 * tableHeightOnFullPage = (int)(pageHeight - headerHeight - fontHeight*2); tableHeightOnFullPage =
	 * tableHeightOnFullPage/rowHeight * rowHeight;
	 * 
	 * TableColumnModel tableColumnModel = tableHeader.getColumnModel(); int columns =
	 * tableColumnModel.getColumnCount(); int columnMargin = tableColumnModel.getColumnMargin();
	 * 
	 * int [] temp = new int[columns]; int columnIndex = 0; temp[0] = 0; int columnWidth; int length = 0;
	 * subTableSplitSize = 0; while ( columnIndex < columns ) { columnWidth =
	 * tableColumnModel.getColumn(columnIndex).getWidth();
	 * 
	 * if ( length + columnWidth + columnMargin > pageWidth ) { temp[subTableSplitSize+1] = temp[subTableSplitSize] +
	 * length; length = columnWidth; subTableSplitSize++; } else { length += columnWidth + columnMargin; }
	 * columnIndex++; } //while
	 * 
	 * if ( length > 0 ) { // if are more columns left, part page temp[subTableSplitSize+1] = temp[subTableSplitSize] +
	 * length; subTableSplitSize++; }
	 * 
	 * subTableSplitSize++; subTableSplit = new int[subTableSplitSize]; for ( int i=0; i < subTableSplitSize; i++ ) {
	 * subTableSplit[i]= temp[i]; } totalNumPages = (int)(tableHeight/tableHeightOnFullPage); if (
	 * tableHeight%tableHeightOnFullPage >= rowHeight ) { // at least 1 more row left totalNumPages++; }
	 * 
	 * totalNumPages *= (subTableSplitSize-1); pageinfoCalculated = true; }
	 * 
	 * public void printTablePart(Graphics2D g2, PageFormat pageFormat, int rowIndex, int columnIndex) { String
	 * pageNumber = "Page: "+(rowIndex+1); if ( subTableSplitSize > 1 ) { pageNumber += "-" + (columnIndex+1); }
	 * 
	 * int pageLeft = subTableSplit[columnIndex]; int pageRight = subTableSplit[columnIndex + 1];
	 * 
	 * int pageWidth = pageRight-pageLeft; // page number message g2.drawString(pageNumber, pageWidth/2-35,
	 * (int)(pageHeight - fontHeight));
	 * 
	 * double clipHeight = Math.min(tableHeightOnFullPage, tableHeight - rowIndex*tableHeightOnFullPage);
	 * 
	 * g2.translate(-subTableSplit[columnIndex], 0); g2.setClip(pageLeft ,0, pageWidth, (int)headerHeight);
	 * 
	 * tableHeader.paint(g2); // draw the header on every page g2.translate(0, headerHeight); g2.translate(0,
	 * -tableHeightOnFullPage*rowIndex);
	 * 
	 * // cut table image and draw on the page
	 * 
	 * g2.setClip(pageLeft, (int)tableHeightOnFullPage*rowIndex, pageWidth, (int)clipHeight); ftable.paint(g2);
	 * 
	 * double pageTop = tableHeightOnFullPage*rowIndex - headerHeight; double pageBottom = pageTop + clipHeight +
	 * headerHeight; g2.drawRect(pageLeft, (int)pageTop, pageWidth, (int)(clipHeight+ headerHeight)); }
	 */

	/**
	 * The speed and quality of printing suffers dramatically if any of the containers have double buffering turned on.
	 * So this turns if off globally.
	 * 
	 * @see enableDoubleBuffering
	 */
	public static void disableDoubleBuffering(Component c) {
		RepaintManager currentManager = RepaintManager.currentManager(c);
		currentManager.setDoubleBufferingEnabled(false);
	}

	/** Re-enables double buffering globally. */
	public static void enableDoubleBuffering(Component c) {
		RepaintManager currentManager = RepaintManager.currentManager(c);
		currentManager.setDoubleBufferingEnabled(true);
	}
}
