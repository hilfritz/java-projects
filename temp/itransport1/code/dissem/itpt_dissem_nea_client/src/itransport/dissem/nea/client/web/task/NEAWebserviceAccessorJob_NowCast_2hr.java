package itransport.dissem.nea.client.web.task;

import java.util.List;

import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_2HR_NOW_CAST;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.convertor.DBEntityConverter_NEA_2HR_NOW_CAST;

public class NEAWebserviceAccessorJob_NowCast_2hr
		extends
			NEAWebserviceAccessorJob {

	@Override
	protected String getDataSetKey() {
		return NEAIntfConstant.CONST_KEY_NEA_URL_DATASET_NOWCAST_2HR;
	}

	@Override
	protected String getAccessorName() {
		return "2 Hours Now-Cast";
	}

	@Override
	protected void processRespond(String respond) throws Exception {
		DBEntityConverter_NEA_2HR_NOW_CAST converter = new DBEntityConverter_NEA_2HR_NOW_CAST();
		List<Entity_NEA_2HR_NOW_CAST> retrievedValue = converter
				.convert(respond);
		MySQLDAO<Entity_NEA_2HR_NOW_CAST> dao = new MySQLDAO<Entity_NEA_2HR_NOW_CAST>();
		dao.replace(retrievedValue
				.toArray(new Entity_NEA_2HR_NOW_CAST[retrievedValue.size()]));
	}

}
