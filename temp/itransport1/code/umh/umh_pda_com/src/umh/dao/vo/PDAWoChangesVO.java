package umh.dao.vo;

import umh.dao.entity.PDAWoChanges;

public class PDAWoChangesVO extends PDAWoChanges implements InterfaceVO
{
	//Store temporary weather condition
	private String weathers;
	private Integer statusInt;

	public String getWeathers() {
		return weathers;
	}

	public void setWeathers(String weathers) {
		this.weathers = weathers;
	}

	public void setStatusInt(Integer statusInt) {
		this.statusInt = statusInt;
	}

	public Integer getStatusInt() {
		return statusInt;
	}
}
