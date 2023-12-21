package itransport.dissem.nea.client.web.task;

import java.util.List;

import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_24HR_FORECAST;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.convertor.DBEntityConverter_NEA_24HR_FORECAST;

public class NEAWebserviceAccessorJob_Forecast_24hr
		extends
			NEAWebserviceAccessorJob {

	@Override
	protected String getDataSetKey() {
		return NEAIntfConstant.CONST_KEY_NEA_URL_DATASET_FORECAST_24HR;
	}

	@Override
	protected String getAccessorName() {
		return "24 Hours ForeCast";
	}

	@Override
	protected void processRespond(String respond) throws Exception {
		DBEntityConverter_NEA_24HR_FORECAST converter = new DBEntityConverter_NEA_24HR_FORECAST();
		List<Entity_NEA_24HR_FORECAST> retrievedValue = converter
				.convert(respond);
		MySQLDAO<Entity_NEA_24HR_FORECAST> dao = new MySQLDAO<Entity_NEA_24HR_FORECAST>();
		dao.replace(retrievedValue
				.toArray(new Entity_NEA_24HR_FORECAST[retrievedValue.size()]));
	}

}
