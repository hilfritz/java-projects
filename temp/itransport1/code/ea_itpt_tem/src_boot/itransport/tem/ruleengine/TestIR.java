package itransport.tem.ruleengine;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMEvent;

public class TestIR {
	private static final Log LOG = LogFactory.getLog(TestIR.class);

	public static Vector getIRVector(final String ir_filename) {
		StringTokenizer st;
		TEMEvent event = null;
		final Vector v = new Vector();
		try {
			final BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(ir_filename)));

			int id = 0;
			int type = 0;
			long sdt_date = 0L;
			int dir = 0;
			String road_name = "";
			float up_point = 0.0F;
			float dn_point = 0.0F;
			int up_node_id = 0;
			int dn_node_id = 0;
			int loc_type = 0;
			int loc_code = 0;
			String loc_detail = "";
			int veri_state = 0;
			int congt_status = 0;
			String lane_blockage = "";
			float q_end_point = 0.0F;
			int cause = 0;
			int type_detail = 0;
			int display_ir_id = -1;
			int nbOfVeh = -1;

			String inline = br.readLine();
			while ((inline = br.readLine()) != null) {
				if (inline.indexOf("#") >= 0) {
					continue;
				}
				st = new StringTokenizer(inline, ",");

				id = Integer.parseInt(st.nextToken());
				type = Integer.parseInt(st.nextToken());
				final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd-HHmm");
				final Date udate = sdf.parse(st.nextToken());
				sdt_date = udate.getTime();

				dir = Integer.parseInt(st.nextToken());
				road_name = st.nextToken();
				up_point = Float.parseFloat(st.nextToken());
				dn_point = Float.parseFloat(st.nextToken());
				up_node_id = Integer.parseInt(st.nextToken());
				dn_node_id = Integer.parseInt(st.nextToken());
				loc_type = Integer.parseInt(st.nextToken());
				loc_code = Integer.parseInt(st.nextToken());
				loc_detail = st.nextToken();
				veri_state = Integer.parseInt(st.nextToken());
				lane_blockage = st.nextToken();
				if (Integer.parseInt(st.nextToken()) == 1) {
					congt_status = 1;
				} else {
					congt_status = 0;
				}
				q_end_point = Float.parseFloat(st.nextToken());
				cause = Integer.parseInt(st.nextToken());
				type_detail = Integer.parseInt(st.nextToken());
				display_ir_id = Integer.parseInt(st.nextToken());
				nbOfVeh = Integer.parseInt(st.nextToken());
				event = new TEMEvent(id, type, sdt_date, sdt_date, dir, road_name, up_point, dn_point, up_node_id,
						dn_node_id, 1, 1, loc_type, loc_code, loc_detail, veri_state, lane_blockage, congt_status,
						sdt_date, sdt_date, q_end_point, sdt_date, cause, type_detail, display_ir_id, nbOfVeh);

				v.add(event);
			}

			br.close();
		} catch (final Exception e) {
			LOG.error("Error in getIRVector " + e.getMessage(), e);
		}
		return v;
	}
}