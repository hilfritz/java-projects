package itransport.dissem.nea.client.web.task;

import java.util.List;

import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_4DAYS_OUTLOOK;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.convertor.DBEntityConverter_NEA_4DAYS_OUTLOOK;

public class NEAWebserviceAccessorJob_Outlook_4days
		extends
			NEAWebserviceAccessorJob {

	@Override
	protected String getDataSetKey() {
		return NEAIntfConstant.CONST_KEY_NEA_URL_DATASET_OUTLOOK_4DAYS;
	}

	@Override
	protected String getAccessorName() {
		return "4 Days outlook";
	}

	@Override
	protected void processRespond(String respond) throws Exception {
		DBEntityConverter_NEA_4DAYS_OUTLOOK converter = new DBEntityConverter_NEA_4DAYS_OUTLOOK();
		List<Entity_NEA_4DAYS_OUTLOOK> retrievedValue = converter
				.convert(respond);
		MySQLDAO<Entity_NEA_4DAYS_OUTLOOK> dao = new MySQLDAO<Entity_NEA_4DAYS_OUTLOOK>();
		dao.replace(retrievedValue
				.toArray(new Entity_NEA_4DAYS_OUTLOOK[retrievedValue.size()]));
	}

}
