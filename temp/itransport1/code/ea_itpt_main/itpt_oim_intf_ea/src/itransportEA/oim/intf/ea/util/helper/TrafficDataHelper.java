package itransportEA.oim.intf.ea.util.helper;

import java.util.List;

import itransportEA.TrafficMeasureData;
import itransportEA.oim.intf.ea.util.Constant;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class TrafficDataHelper {
	public TrafficDataHelper() {
	}

	private final static void dataFillter(TrafficMeasureData tmData, TrafficMeasureData data, int[] quantity) {

		if (data.averageSpeed != Constant.TRAFFICDATA_SPEED) {
			tmData.averageSpeed += data.averageSpeed;
			quantity[2] = quantity[2] + 1;
		}
		if (data.averageHeadway != Constant.TRAFFICDATA_NO_HEADWAY) {
			tmData.averageHeadway += data.averageHeadway;
			quantity[0] = quantity[0] + 1;
		}
		if (data.averageOccupancy != Constant.TRAFFICDATA_OCCUPANCY) {
			tmData.averageOccupancy += data.averageOccupancy;
			quantity[1] = quantity[1] + 1;
		}
		if (data.classCount1 != Constant.TRAFFICDATA_COUNT_CLASS1) {
			tmData.classCount1 += data.classCount1;
			quantity[3] = quantity[3] + 1;
		}
		if (data.classCount2 != Constant.TRAFFICDATA_COUNT_CLASS2) {
			tmData.classCount2 += data.classCount2;
			quantity[4] = quantity[4] + 1;
		}
		if (data.classCount3 != Constant.TRAFFICDATA_COUNT_CLASS3) {
			tmData.classCount3 += data.classCount3;
			quantity[5] = quantity[5] + 1;
		}
		if (data.classCount4 != Constant.TRAFFICDATA_COUNT_CLASS4) {
			tmData.classCount4 += data.classCount4;
			quantity[6] = quantity[6] + 1;
		}
		if (data.volume != Constant.TRAFFICDATA_VOLUME_TOTAL) {
			tmData.volume += data.volume;
			quantity[7] = quantity[7] + 1;
		}
	}

	public final static TrafficMeasureData calculate(List<TrafficMeasureData> list) {
		TrafficMeasureData tmData = new TrafficMeasureData();
		int[] quantity = new int[9];
		for (int j = 0; j < 8; j++) {
			quantity[j] = 0;
		}

		for (int i = 0; i < list.size(); i++) {
			TrafficMeasureData data = list.get(i);
			tmData.equipID = data.equipID;
			tmData.detTime = data.detTime;
			tmData.laneID = data.laneID;
			dataFillter(tmData, data, quantity);
		}
		// calculate average
		if (quantity[0] != 0)
			tmData.averageHeadway = (short) (tmData.averageHeadway / quantity[0]);
		else
			tmData.averageHeadway = Constant.TRAFFICDATA_NO_HEADWAY;

		if (quantity[1] != 0)
			tmData.averageOccupancy = (short) (tmData.averageOccupancy / quantity[1]);
		else
			tmData.averageOccupancy = Constant.TRAFFICDATA_OCCUPANCY;

		if (quantity[2] != 0)
			tmData.averageSpeed = (short) (tmData.averageSpeed / quantity[2]);
		else
			tmData.averageSpeed = Constant.TRAFFICDATA_SPEED;

		if (quantity[3] != 0)
			tmData.classCount1 = (short) (tmData.classCount1 / quantity[3]);
		else
			tmData.classCount1 = Constant.TRAFFICDATA_COUNT_CLASS1;

		if (quantity[4] != 0)
			tmData.classCount2 = (short) (tmData.classCount2 / quantity[4]);
		else
			tmData.classCount2 = Constant.TRAFFICDATA_COUNT_CLASS2;

		if (quantity[5] != 0)
			tmData.classCount3 = (short) (tmData.classCount3 / quantity[5]);
		else
			tmData.classCount3 = Constant.TRAFFICDATA_COUNT_CLASS3;

		if (quantity[6] != 0)
			tmData.classCount4 = (short) (tmData.classCount4 / quantity[6]);
		else
			tmData.classCount4 = Constant.TRAFFICDATA_COUNT_CLASS4;

		if (quantity[7] != 0) {
			tmData.volume = (short) (tmData.volume / quantity[8]);
		} else
			tmData.volume = Constant.TRAFFICDATA_VOLUME_TOTAL;

		// tmData.detTime = System.currentTimeMillis();
		return tmData;
	}

}
