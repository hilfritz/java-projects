package itransport;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.mysqlbean.PubCCTVData;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CCTVImagesPUBServlet
 */
public class CCTVImagesPUBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONST_PARA_KEY_CCTV_ID = "CCTV_id";
	private static final String CONST_PARA_KEY_SIZE = "size";
	private static final String CONST_SIZE_THUMBNAIL = "small";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CCTVImagesPUBServlet() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Check Input
		String cctvId = request.getParameter(CONST_PARA_KEY_CCTV_ID);
		String size = request.getParameter(CONST_PARA_KEY_SIZE);
		//System.out.print(CONST_PARA_KEY_CCTV_ID+"="+cctvId);
		boolean invalidCCTVID = cctvId  == null || cctvId.isEmpty();
		if(invalidCCTVID){
			response.sendError(HttpServletResponse.SC_PRECONDITION_FAILED);
			return;
		}
		
		String workingDir = System.getProperty("user.dir");
		
		MySqlSvc mySqlSvc = new MySqlSvc();
		List<PubCCTVData> dataList = null;
		try{
			mySqlSvc.connect();
			dataList = mySqlSvc.retrievePUBOriginalCCTVInfo(cctvId, null);
		} catch (Exception e){
			System.out.println("Error Retrieving data...");
		} finally{
			mySqlSvc.disconnect();
		}
		if(dataList==null || dataList.isEmpty()){
			return;
		}

		PubCCTVData firstData = dataList.get(0);
		BufferedImage image = null;
		if(CONST_SIZE_THUMBNAIL.equalsIgnoreCase(size)){
			InputStream in = new ByteArrayInputStream(firstData.getIMG());
			image = ImageIO.read(in);
		}else{
			InputStream in = new ByteArrayInputStream(firstData.getIMG_SMALL());
			image = ImageIO.read(in);
		}
		
		// Forward image to caller
		response.setContentType("image/jpeg");
		OutputStream out = response.getOutputStream();
		ImageIO.write(image, "jpg", out);
		out.close();
	}

}
