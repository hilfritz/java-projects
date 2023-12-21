package itransport.tem.ruleengine;

import java.util.ArrayList;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMEvent;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.constants.LocationType;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;

public class EventProcessor {
	private static final Log LOG = LogFactory.getLog(EventProcessor.class);
	
	private static ArrayList upgradedEway = new ArrayList();
	static {
		upgradedEway.add(ExpresswayName.CTE);
		upgradedEway.add(ExpresswayName.TUN);
		upgradedEway.add(ExpresswayName.ECP);
		upgradedEway.add(ExpresswayName.AYE);
		upgradedEway.add(ExpresswayName.KJE);
		upgradedEway.add(ExpresswayName.PIE);
		upgradedEway.add(ExpresswayName.BKE);
	}
	public boolean isEWAYStage2RoadName(String roadName){
		for(int i=0; i<upgradedEway.size(); i++){
			String eway = (String) upgradedEway.get(i);
			if(eway.equalsIgnoreCase(roadName)){
				return true;
			}
		}
		return false;
	}

	private TEMEventDetail event = null;
	private TEMEventDetail event1 = null;
	private TEMEventDetail event2 = null;
	private TEMEventDetail event3 = null;
	private TEMEventDetail dnStreamEvent = null;
	private TEMEventDetail upStreamEvent = null;
	private int irID;
	private int linkingScenarioNo = 0;

	private boolean singleEventHandled;
	private Vector eventVector = new Vector();
	private static DataConfig dataConfig = DataConfig.getDataConfig();

	public final TEMEventDetail getEvent1() {
		return this.event1;
	}

	public final void setEvent1(final TEMEventDetail event1) {
		this.event1 = event1;
	}

	public final TEMEventDetail getEvent2() {
		return this.event2;
	}

	public final void setEvent2(final TEMEventDetail event2) {
		this.event2 = event2;
	}

	public EventProcessor() {
		super();
		// empty constructor
	}

	public EventProcessor(final Vector eventVec, final int IRID) throws TEMException {
		LOG.debug("EventProcessor::IRID=" + IRID);

		setIRId(IRID);
		boolean finished = false;
		try {
			int index = 0;

			// Check for junction event
			int mainIRLocType = ((TEMEvent) eventVec.elementAt(index)).getLocType();
			int mainIRLocCode = ((TEMEvent) eventVec.elementAt(index)).getLocCode();
			int mainIRLinkIRID = ((TEMEvent) eventVec.elementAt(index)).getLinkIRID();
			int mainIRID = ((TEMEvent) eventVec.elementAt(index)).getIrId();

			while (!finished) {
				// Event type = 8 is Heavy Traffic (see value in table IR_TYPE)
				/**
				 * WangDa modified to fix bug for Heavy Traffic wrong reference road after the incident is over with
				 * congestion still set
				 */
				TEMEvent event = (TEMEvent) eventVec.elementAt(index);
				if (event.getType() == EventType.HEAVY_TRAFFIC) { 
					final float upKm = event.getUpPointKm();
					final float dnKm = event.getDnPointKm();

					// if dnPoint different from upPoint, it means there is a congestion
					if (dnKm != upKm) {
						event.setCongtStatus(1);
						event.setEwayCongtEndPointKm(upKm);
					} else {
						// For junction IR, the sub IR will be treated as Heavy Traffic and the congestion end
						// point will be put inside the CONGT_END_POINT column instead of UP_POINT/DN_POINT compared to
						// single IR
						int subIRLinkIRID = event.getLinkIRID();
						if (subIRLinkIRID != -1 && subIRLinkIRID == mainIRID && mainIRLinkIRID == -1) {
							if (mainIRLocType == LocationType.EMAS_ARTERIAL
									&& mainIRLocCode == LocationCode.EA_JUNCTION) {
								event.setCongtStatus(1);
								event.setEwayCongtEndPointKm(upKm);
							}
						} else {
							event.setCongtStatus(0);
						}
					}
				} else {
					if (event.getEndTime() != 0 && event.getCongtStatus() == 1) {
						event.setUpPointKm(event.getEwayCongtEndPointKm());
					}
				}

				// ST 06/03: ticket 7245: when the event is finished (end time is filled) but the congestion is still
				// ongoing,
				// change the type to Heavy traffic
				if ((event.getEndTime() > 0) && (event.getCongtStatus() == 1)) {
					event.setType(8);
				} else if (event.getCongtEndTime() > 0) {
					event.setCongtStatus(0);
				}

				// if the congestion end time has been set, it means the congestion is over
				if (event.getCongtEndTime() > 0) {
					event.setCongtStatus(0);
				}

				++index;
				if (index >= eventVec.size()) {
					finished = true;
				}
			}
		} catch (final Exception e) {
			LOG.error("EventProcessor(...): Exception caught: " + e.getMessage());
			throw new TEMException("Exception caught: " + e.getMessage(), e);
		}

		// initialise the events in the vector
		// 2 cases only: either it's a single event (eventVec.size() is 1),
		// either it's a multiple event (eventVec.size() is 2)
		initialise(eventVec);
	}

	public EventProcessor(final TEMEvent evnt1, final TEMEvent evnt2, final int irId) throws TEMException {
		this.irID = irId;
		boolean finished = false;

		final Vector eventVec = new Vector();
		eventVec.add(evnt1);
		eventVec.add(evnt2);
		try {
			int indx = 0;
			while (!finished) {

				// event type = 8 ==> Heavy traffic
				if (((TEMEvent) eventVec.elementAt(indx)).getType() == EventType.HEAVY_TRAFFIC) {
					final float upKm = ((TEMEvent) eventVec.elementAt(indx)).getUpPointKm();
					final float dnKm = ((TEMEvent) eventVec.elementAt(indx)).getDnPointKm();

					// if dnpPoint different from upPt, it means there is a congestion
					if (dnKm != upKm) {
						((TEMEvent) eventVec.elementAt(indx)).setCongtStatus(1);
						((TEMEvent) eventVec.elementAt(indx)).setEwayCongtEndPointKm(upKm);
					} else {
						((TEMEvent) eventVec.elementAt(indx)).setCongtStatus(0);
					}
				}

				++indx;
				if (indx >= eventVec.size()) {
					finished = true;
				}
			}

		} catch (final TEMException ex) {
			LOG.error("EventProcessor(...): Exception caught: " + ex.getMessage());
			throw ex;
		}
		initialise(eventVec);
	}

	public EventProcessor(final TEMEventDetail evt1, final TEMEventDetail evt2) {
		this.event = null;
		this.eventVector = new Vector();

		event3 = null;
		this.linkingScenarioNo = 0;
		this.event1 = evt1;
		this.event2 = evt2;
		setDnUpEvent();
	}

	public final TEMEventDetail getEvent() {
		return this.event;
	}

	public final void setEvent(final TEMEventDetail event) {
		this.event = event;
	}

	public final TEMEventDetail getDummyEventOpenEway() {
		final TEMEventDetail dummyEvent = this.upStreamEvent;
		final int dir = this.upStreamEvent.getDir();
		final float dnPointKmDnIR = this.dnStreamEvent.getRealDnPointKm();
		final float dnPointKmUpIR = this.upStreamEvent.getRealDnPointKm();
		final float dummyDnPointKm = this.upStreamEvent.getDnPointKm();

		float dummyEventQend = 1748632.0F;
		if ((this.event1.getCongtStatus() != 0) || (this.event2.getCongtStatus() != 0)) {
			final float upEventQend = this.upStreamEvent.getEwayCongtEndPointKm();
			final float dnEventQend = this.dnStreamEvent.getEwayCongtEndPointKm();

			if (dir == 1) {
				dummyEventQend = Math.min(upEventQend, dnEventQend);
			} else {
				dummyEventQend = Math.max(upEventQend, dnEventQend);
			}
		}

		try {
			dummyEvent.setDnPointKm(dummyDnPointKm);
			dummyEvent.setDnPointKmOfDnEvent(dnPointKmDnIR);
			dummyEvent.setDnPointKmOfUpEvent(dnPointKmUpIR);
			boolean bothEWAYStage2Event = isEWAYStage2RoadName(this.upStreamEvent.getRoadName()) && isEWAYStage2RoadName(this.dnStreamEvent.getRoadName());
			boolean upstreamOnlyOnShoulder = Config.isOnShoulder(this.upStreamEvent) == 1 && Config.getProblemLane(this.upStreamEvent).length == 1;
			if(bothEWAYStage2Event && !(upstreamOnlyOnShoulder)){
				dummyEvent.setLaneBlockage(this.upStreamEvent.getLaneBlockage());
			}else{
				dummyEvent.setLaneBlockage(getDummyLaneBlockInfo(this.upStreamEvent, this.dnStreamEvent));
			}

			if ((this.event1.getCongtStatus() == 0) && (this.event2.getCongtStatus() == 0)) {
				dummyEvent.setCongtStatus(0);
				dummyEvent.setQLength(0.0F);
				return dummyEvent;
			}

			dummyEvent.setEwayCongtEndPointKm(dummyEventQend);
			dummyEvent.setQLength(Math.abs(dnPointKmDnIR - dummyEventQend));
		} catch (final Exception e) {
			LOG.error("EventProcessor.getDummyEventOpenEway(): Exception caught: " + e.getMessage(), e);
		}
		return dummyEvent;
	}

	public final String getDummyLaneBlockInfo(final TEMEventDetail event1, final TEMEventDetail event2) {
		final int totalNumberOfLaneEvent1 = event1.getTotalNumberOfLane();
		final int totalNumberOfLaneEvent2 = event2.getTotalNumberOfLane();

		char[] moreLaneChar = event1.getLaneBlockage().toCharArray();
		char[] lessLaneChar = event2.getLaneBlockage().toCharArray();

		if (totalNumberOfLaneEvent1 < totalNumberOfLaneEvent2) {
			moreLaneChar = event2.getLaneBlockage().toCharArray();
			lessLaneChar = event1.getLaneBlockage().toCharArray();
		}

		final char[] newLanInfo = moreLaneChar;
		for (int i = 0; i < moreLaneChar.length; ++i) {
			if (moreLaneChar[i] != '9') {
				if (moreLaneChar[i] != '1') {
					newLanInfo[i] = moreLaneChar[i];
				} else if ((lessLaneChar[i] != '1') && (lessLaneChar[i] != '9')) {
					newLanInfo[i] = lessLaneChar[i];
				}
			}
		}

		return new String(newLanInfo);
	}

	public final void setDnUpEvent() {
		final float dnPnt1 = this.event1.getRealDnPointKm();
		final float dnPnt2 = this.event2.getRealDnPointKm();
		float upPnt1 = this.event1.getRealUpPointKm();
		float upPnt2 = this.event2.getRealUpPointKm();

		if (this.event1.getRoadName().equals(this.event2.getRoadName())) {
			if (upPnt1 < 0.0F) {
				upPnt1 = dnPnt1;
			}
			if (upPnt2 < 0.0F) {
				upPnt2 = dnPnt2;
			}

			final int dir = this.event1.getDir();

			if (dir == 1) {
				if (upPnt2 < upPnt1) {
					this.upStreamEvent = this.event2;
				} else {
					this.upStreamEvent = this.event1;
				}

			} else if (upPnt2 < upPnt1) {
				this.upStreamEvent = this.event1;
			} else {
				this.upStreamEvent = this.event2;
			}

			if (dir == 1) {
				if (dnPnt2 < dnPnt1) {
					this.dnStreamEvent = this.event1;
				} else {
					this.dnStreamEvent = this.event2;
				}
			} else if (dnPnt2 < dnPnt1) {
				this.dnStreamEvent = this.event2;
			} else {
				this.dnStreamEvent = this.event1;
			}
		}
	}

	public final void setDnStreamEvent(final TEMEventDetail dnStreamEvent) {
		this.dnStreamEvent = dnStreamEvent;
	}

	public final TEMEventDetail getDnStreamEvent() {
		return this.dnStreamEvent;
	}

	public final void setIRId(final int iRId) {
		this.irID = iRId;
	}

	public final int getIRId() {
		return this.irID;
	}

	public final void initialise(final Vector evtVector) {
		try {

			// multiple events
			int evtListSize = evtVector.size();
			if (evtListSize > 1) {
				LOG.debug("Process as multiple events.");

				String[] ecpRange = null;
				float maxEcpKm = 0.0f;

				String[] mceRange = null;
				float maxMceKm;

				TEMEvent exEvent1 = (TEMEvent) evtVector.elementAt(0);
				TEMEvent exEvent2 = (TEMEvent) evtVector.elementAt(1);

				// Entao: 07 May 2014
				// Congestion statuses of TEM event objects are updated in EventProcessor constructor,
				// thus the parameters should not be reset. 
				//
				//// reset the up and down point for both events
				//resetUpDnPointKm(exEvent1);
				//resetUpDnPointKm(exEvent2);

				setEvent1(new TEMEventDetail(exEvent1));
				setEvent2(new TEMEventDetail(exEvent2));

				// get the scenario case for the multiple events
				// see how there are linked (or not!)
				final int linkingScenarioNo = getLinkingScenario(evtVector.size());

				if (linkingScenarioNo == 21 || linkingScenarioNo == 22 || linkingScenarioNo == 23
						|| linkingScenarioNo == 25) {
					setSingleEventHandled(false);
					evtVector.add(event1);
					evtVector.add(event2);
				} else if (linkingScenarioNo == 35) {
					LOG.debug("EAC incident and EWAY Direct Exit.");
					setSingleEventHandled(false);

					// Entao: 07 May 2014
					// Event congestion status has already been set in the EventProcessor constructor.
					// Thus the congestion status will be set to 0, if comparing event upPointKm and dnPointKm. 
					// 
					//// Follow login in EventProcessor - Heavy Traffic
					//final float upKm = event2.getUpPointKm();
					//final float dnKm = event2.getDnPointKm();
	                //
					//// if dnPoint different from upPoint, it means there is a congestion
					//if (dnKm != upKm) {
					//	event2.setCongtStatus(1);
					//	event2.setEwayCongtEndPointKm(upKm);
					//} else {
					//	event2.setCongtStatus(0);
					//}

					getEventVector().add(getEvent1());
					getEventVector().add(getEvent2());
					return;
				} else if (linkingScenarioNo == 37 || linkingScenarioNo == 38) {
					if (linkingScenarioNo == 37) {
						LOG.debug("EAC main carriageway incident spreading through CN affecting adj EWAY.");
					} else if (linkingScenarioNo == 38) {
						LOG.debug("EAC connecting road incident with congestion spreading to EWAY.");
					}

					setSingleEventHandled(false);

					// Entao: 07 May 2014
					// Event congestion status has already been set in the EventProcessor constructor.
					// Thus the congestion status will be set to 0, if comparing event upPointKm and dnPointKm. 
					// 
					//getEvent1().setQLength();
					//// Expressway, Heavy Traffic and at Exit
					//if (getEvent2().getType() == EventType.HEAVY_TRAFFIC
					//		&& getEvent2().getLocCode() == LocationCode.EWAY_EXIT) {
					//	getEvent2().setUpPointKm(getEvent2().getRealUpPointKm());
					//	getEvent2().setDnPointKm(getEvent2().getRealDnPointKm());
					//	getEvent2().setCongtStatus(1);
	                //
					//	if (getEvent2().getDir() == 1) {
					//		getEvent2().setEwayCongtEndPointKm(getEvent2().getRealUpPointKm());
					//	} else {
					//		getEvent2().setEwayCongtEndPointKm(getEvent2().getRealDnPointKm());
					//	}
	                //
					//	getEvent2().setQLength();
					//}

					getEventVector().add(getEvent1());
					getEventVector().add(getEvent2());

					// LOG.debug("evtVector.size=" + evtVector.size());
					// // 3 events
					// if (evtVector.size() > 2) {
					// event3 = new TEMEventDetail((TEMEvent) evtVector.elementAt(2));
					// getEvent3().setQLength();
					// getEventVector().add(getEvent3());
					// }

					return;
				} else if (linkingScenarioNo == 24) {
					LOG.trace("Merging heavy traffic with incident or heavy traffic");
					event = event1;
					setSingleEventHandled(true);

					if (event2.getEwayCongtEndPointKm() == (float) -99) {
						if (event2.getUpPointKm() * (float) (2 * event2.getDir() - 3) > event1.getEwayCongtEndPointKm()
								* (float) (2 * event1.getDir() - 3)) {
							event.setEwayCongtEndPointKm(event2.getUpPointKm());
						}
					} else if (event2.getEwayCongtEndPointKm() * (float) (2 * event2.getDir() - 3) > event1
							.getEwayCongtEndPointKm() * (float) (2 * event1.getDir() - 3)) {
						event.setEwayCongtEndPointKm(event2.getEwayCongtEndPointKm());
					}

					event.setCongtStatus(1);
					event.setQLength();
				} else

				// linking scenario 1: event 1 is not heavy traffic
				if (linkingScenarioNo == 1) {
					// Suharman Fixed for MCE - 03 Nov 2013
					// if (ExpresswayName.ECP.equals(getEvent2().getRoadName())) {
					// ecpRange = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
					// maxEcpKm = Float.parseFloat(ecpRange[1]);
					// getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() - maxEcpKm);

					if (getEvent2().getRoadName().equals("MCE")) {
						mceRange = dataConfig.getMinMaxKmList("MCE", Boolean.FALSE);
						maxMceKm = Float.parseFloat(mceRange[1]);
						getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() - maxMceKm);

						setEvent(getEvent1());
						setSingleEventHandled(true);
						getEvent().setQLength();

						return;
					}

					if (ExpresswayName.AYE.equals(getEvent2().getRoadName())) {
						// ST: should we get range for AYE instead of ECP ???
						// ecpRange = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
						// maxEcpKm = Float.parseFloat(ecpRange[1]);
						// getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() + maxEcpKm);

						mceRange = dataConfig.getMinMaxKmList("MCE", Boolean.FALSE);
						maxMceKm = Float.parseFloat(mceRange[1]);
						getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() + maxMceKm);

						setEvent(getEvent1());
						setSingleEventHandled(true);
						// getEvent().setQLength();

						// Treated as single eway hence need to set the qLength
						if (getEvent().getCongtStatus() == 0) {
							getEvent().setQLength(0.0F);
						} else {
							getEvent().setQLength((getEvent().getEwayCongtEndPointKm() + getEvent().getDnPointKm()));
						}

						return;
					}

					setSingleEventHandled(false);
					getEventVector().add(getEvent1());
					getEventVector().add(getEvent2());
					return;
				}

				// linking scenario 4: event 1 is on AYE
				if (linkingScenarioNo == 4) {
					// Suharman Fixed for MCE - 03 Nov 2013
					// ecpRange = dataConfig.getMinMaxKmList("ECP", Boolean.FALSE);
					// maxEcpKm = Float.parseFloat(ecpRange[1]);
					// getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() - maxEcpKm);

					mceRange = dataConfig.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
					maxMceKm = Float.parseFloat(mceRange[1]);
					getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() - maxMceKm);

					setEvent(getEvent1());
					setSingleEventHandled(true);
					getEvent().setQLength();
					return;
				}

				// linking scenario 5:
				// event 1 not on AYE, is heavy traffic, on eway, event 2 is heavy traffic, event 1 not in FCT,
				// event not on KPE, event 1 and event 2 on same road
				if (linkingScenarioNo == 5) {
					ecpRange = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
					maxEcpKm = Float.parseFloat(ecpRange[1]);
					getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm() + maxEcpKm);

					setEvent(getEvent1());
					setSingleEventHandled(true);
					getEvent().setQLength();
					return;
				}

				// linking scenario 7:
				// event 1 on arterial road
				// or event 2 in tunnel
				if (linkingScenarioNo == 7) {
					if (evtVector.size() == 2) {
						// 2 events
						event2.setType(event1.getType());
						event2.setTypeDetail(event1.getTypeDetail());
						evtVector.add(event1);
						evtVector.add(event2);
					} else if (evtVector.size() == 3) {
						// 3 events
						event3 = new TEMEventDetail((TEMEvent) evtVector.elementAt(2));
						event2.setType(event1.getType());
						event2.setTypeDetail(event1.getTypeDetail());
						event3.setType(event1.getType());
						event3.setTypeDetail(event1.getTypeDetail());
						event1 = event3;
						event3 = null;
						evtVector.add(event1);
						evtVector.add(event2);
					}
					return;
				}

				setSingleEventHandled(false);

				// 3 events
				if (linkingScenarioNo == 3) {
					getEvent1().setCongtStatus(1);
					getEvent2().setCongtStatus(1);
					setEvent3(new TEMEventDetail((TEMEvent) evtVector.elementAt(2)));

					// Suharman Fixed for MCE - 03 Nov 2013
					if (getEvent3().getRoadName().equals(ExpresswayName.MCE)) {
						// if (getEvent3().getRoadName().equals("ECP")) {
						// ecpRange = dataConfig.getMinMaxKmList("ECP", Boolean.FALSE);
						// maxEcpKm = Float.parseFloat(ecpRange[1]);

						// getEvent1().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() - maxEcpKm);
						// getEvent2().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() - maxEcpKm);

						// if (getEvent2().getRoadName().equals(ExpresswayName.ECP)) {
						// getEvent2().setDnPointKm(getEvent2().getDnPointKm() - maxEcpKm);
						// getEvent2().setRoadName(ExpresswayName.AYE);
						// }

						mceRange = dataConfig.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
						maxMceKm = Float.parseFloat(mceRange[1]);

						getEvent1().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() - maxMceKm);
						getEvent2().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() - maxMceKm);

						if (getEvent2().getRoadName().equals(ExpresswayName.MCE)) {
							getEvent2().setDnPointKm(getEvent2().getDnPointKm() - maxMceKm);
							getEvent2().setRoadName(ExpresswayName.MCE);
						}

					} else if (ExpresswayName.AYE.equals(getEvent3().getRoadName())) {
						// Suharman Fixed for MCE - 03 Nov 2013
						// ecpRange = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
						// maxEcpKm = Float.parseFloat(ecpRange[1]);
						// getEvent1().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() + maxEcpKm);
						// getEvent2().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() + maxEcpKm);

						mceRange = dataConfig.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
						maxMceKm = Float.parseFloat(mceRange[1]);
						getEvent1().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() + maxMceKm);
						getEvent2().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm() + maxMceKm);

						if (getEvent2().getRoadName().equals(ExpresswayName.AYE)) {
							// getEvent2().setDnPointKm(getEvent2().getDnPointKm() + maxEcpKm);
							// getEvent2().setRoadName("ECP");
							getEvent2().setDnPointKm(getEvent2().getDnPointKm() + maxMceKm);
							getEvent2().setRoadName(ExpresswayName.MCE);
						}
					} else {
						getEvent1().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm());
						getEvent2().setEwayCongtEndPointKm(getEvent3().getEwayCongtEndPointKm());
					}

					// event 2 is not heavy traffic and event 1 and event 2 are not on the same road
				} else if (linkingScenarioNo == 6) {
					// Suharman Fixed for MCE - 03 Nov 2013
					// ecpRange = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
					// maxEcpKm = Float.parseFloat(ecpRange[1]);
					//
					// if ((ExpresswayName.AYE.equals(getEvent1().getRoadName()))
					// && (ExpresswayName.ECP.equals(getEvent2().getRoadName()))) {
					// getEvent2().setDnPointKm(getEvent2().getDnPointKm() - maxEcpKm);
					// getEvent2().setRoadName(ExpresswayName.AYE);
					// } else if ((ExpresswayName.ECP.equals(getEvent1().getRoadName()))
					// && (ExpresswayName.AYE.equals(getEvent2().getRoadName()))) {
					// getEvent2().setDnPointKm(getEvent2().getDnPointKm() + maxEcpKm);
					// getEvent2().setRoadName(ExpresswayName.ECP);
					// }

					mceRange = dataConfig.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
					maxMceKm = Float.parseFloat(mceRange[1]);

					if ((getEvent1().getRoadName().equals(ExpresswayName.AYE))
							&& (getEvent2().getRoadName().equals(ExpresswayName.MCE))) {
						getEvent2().setDnPointKm(getEvent2().getDnPointKm() - maxMceKm);
						getEvent2().setRoadName(ExpresswayName.AYE);
					} else if ((getEvent1().getRoadName().equals(ExpresswayName.MCE))
							&& (getEvent2().getRoadName().equals(ExpresswayName.AYE))) {
						getEvent2().setDnPointKm(getEvent2().getDnPointKm() + maxMceKm);
						getEvent2().setRoadName(ExpresswayName.MCE);
					}
				}

				if (getEvent1().getLocType() != LocationType.EMAS_ARTERIAL
						&& getEvent2().getLocType() != LocationType.EMAS_ARTERIAL) {
					if (getEvent1().getLocType() == LocationType.EXPRESSWAY
							&& getEvent2().getLocType() == LocationType.EXPRESSWAY) {
						setDnUpPointKmfor2IRonSameWay();
					} else {
						setDnUpPointKmfor2IRonSameWay();
						setQendFor2IROnSameWay();
					}
				}

				getEvent1().setQLength();
				getEvent2().setQLength();
				getEventVector().add(getEvent1());
				getEventVector().add(getEvent2());

				// ST: added for EA junction IR
				if (evtListSize > 2) {
					TEMEventDetail temDetail = null;
					for (int i = 2; i < evtListSize; i++) {
						temDetail = new TEMEventDetail((TEMEvent) evtVector.elementAt(i));
						temDetail.setQLength();
						getEventVector().add(temDetail);
					}
				}

				return;
			}

			LOG.debug("Process as single event.");
			// Single event
			setSingleEventHandled(true);

			setEvent(new TEMEventDetail((TEMEvent) evtVector.elementAt(0)));
			getEvent().setQLength();

		} catch (final TEMException e) {
			LOG.error("EventProcessor.initialise(...): Exception caught: " + e.getMessage(), e);
		}

		// YL
		// LOG.trace("linkingScenarioNo111= " + linkingScenarioNo);
	}

	/**
	 * To put back the original upPoint and dnPoint
	 * 
	 */
	private void resetUpDnPointKm(TEMEvent event) throws TEMException {
		float realUpPointKm = 0.0f;
		float realDnPointKm = 0.0f;

		if (!ExpresswayName.TUN.equals(event.getRoadName())
				&& (event.getLocType() != LocationType.EMAS_ARTERIAL && event.getLocType() != LocationType.ARTERIAL_ROAD)
				&& event.getLocCode() == LocationCode.EWAY_EXIT) {

			if (event instanceof TEMEventDetail) {
				realUpPointKm = ((TEMEventDetail) event).getRealUpPointKm();
				realDnPointKm = ((TEMEventDetail) event).getRealDnPointKm();
				LOG.debug("resetUpDnPointKm IrID=" + event.getIrId() + ", realUpPointKm[" + realUpPointKm
						+ "], realDnPointKm[" + realDnPointKm + "]");

				event.setUpPointKm(realUpPointKm);
				event.setDnPointKm(realDnPointKm);
			}
		}
	}

	public final int getLinkingScenario(final int eventVectorSize) {

		int out = -99;

		// YL 15/06/2012: changed for EA full graphic design

		LOG.trace("Entering getLinkingScenario. eventVectorSize - ["+ eventVectorSize
				+ "], Event2 IRID = [" + this.getEvent2().getIrId() + "]"
				+ "], Event2 LinkIRID = [" + this.getEvent2().getLinkIRID() + "]");

		// ST 26/07/2010: changed for EA
		if (getEvent1().getLocType() != LocationType.EMAS_ARTERIAL
				&& getEvent2().getLocType() != LocationType.EMAS_ARTERIAL) {
			// linking IRs do not include EA IR

			if (eventVectorSize == 3) {
				// LOC CODE = 1: exit; LOC_CODE = 2 entrance
				if (getEvent1().getLocCode() == LocationCode.EWAY_ENTRANCE
						|| getEvent2().getLocCode() == LocationCode.EWAY_EXIT) {
					// if event 1 is at entrance OR event 2 is at exit
					out = 7;
				} else {
					out = 3;
				}

				// DataConfig.LOC_TYPE_ARTERIAL is equal to 2 (Arterial road)
			} else if (getEvent1().getLocType() == LocationType.ARTERIAL_ROAD
					&& getEvent2().getLocType() == LocationType.ARTERIAL_ROAD) {
				// Event 1 and event 2 are on arterial road
				out = 8;

			} else if (ExpresswayName.KPE.equals(getEvent1().getRoadName())
					&& !getEvent1().getRoadName().equals(getEvent2().getRoadName())) {
				// first event on KPE, second event is not
				out = 21;

			} else if (!getEvent1().getRoadName().equals(getEvent2().getRoadName())
					&& ExpresswayName.KPE.equals(getEvent2().getRoadName())) {
				// second event on KPE, first event is not
				out = 22;

			} else if (ExpresswayName.KPE.equals(getEvent1().getRoadName())
					&& ExpresswayName.KPE.equals(getEvent2().getRoadName())
					&& getEvent2().getType() != EventType.HEAVY_TRAFFIC) {
				// both events on KPE and event 2 is not HEAVY TRAFFIC
				out = 23;

				// ST 26/07/2010: modified for EA
			} else if (getEvent1().getLocCode() != LocationCode.EA_LEADING_ROAD
					&& getEvent1().getLocCode() != LocationCode.EA_JUNCTION
					&& getEvent2().getLocCode() != LocationCode.EA_LEADING_ROAD
					&& getEvent2().getLocCode() != LocationCode.EA_JUNCTION
					&& getEvent1().getRoadName().equals(getEvent2().getRoadName())
					&& getEvent2().getType() == EventType.HEAVY_TRAFFIC
					&& getEvent2().getDnPointKm() * (float) (2 * getEvent2().getDir() - 3) >= getEvent1()
							.getDnPointKm() * (float) (2 * getEvent1().getDir() - 3)) {
				// Event 1 and 2 are not on Arterial road nor EA roads
				// Event 1 and 2 happen on the same road
				// Event 2 is HEAVY TRAFFIC
				// event2.dnPt * (2*event2.dir - 3) >= event1.dnPt * (2*event1.dir - 3)
				out = 24;

			} else if ((ExpresswayName.FCT.equals(getEvent1().getRoadName()))
					|| (ExpresswayName.WVT.equals(getEvent1().getRoadName()))) {
				// YL FOR WVT
				// event 1 is on FCT OR WVT
				out = 25;

			} else if (getEvent2().getType() != EventType.HEAVY_TRAFFIC) {
				// when event 2 is not HEAVY TRAFFIC...
				if (getEvent1().getRoadName().equals(getEvent2().getRoadName())) {
					// and event 1 and event 2 are on the same road
					out = 2;
				} else {
					// event 1 and event 2 are NOT on the same road
					out = 6;
				}
			} else if (getEvent1().getLocCode() == 2 || getEvent2().getLocCode() == 1) {
				// Event 1 is on arterial road, event 2 is in Tunnel
				out = 7;
			} else if (getEvent1().getType() != EventType.HEAVY_TRAFFIC) {
				// event 1 is NOT HEAVY TRAFFIC
				out = 1;
			} else if (ExpresswayName.AYE.equals(getEvent1().getRoadName())) {
				// event 1 is on AYE
				out = 4;
			} else {
				out = 5;
			}
		}

		else if (getEvent1().getLocType() == LocationType.EMAS_ARTERIAL
				&& getEvent2().getLocType() == LocationType.EMAS_ARTERIAL) {

			int isFoUpAtgradeLinking = 0;
			int isEvent1AtGrade = 0;
			int isEvent2AtGrade = 0;
			int isOrrSpecialLinking = 0;

			if (event1.getLocDetail().equals("eac_50") && event2.getLocDetail().equals("eac_50")) {

				if ((event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91
						&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91
								&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						|| (event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91
								&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91
								&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77
								&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77
								&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77
								&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77
								&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18 && event1.getDir() == 2
								&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18 && event2.getDir() == 2
								&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18 && event2.getDir() == 2
								&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18 && event1.getDir() == 2
								&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31 && event1.getDir() == 1
								&& event1.getLocDetail().equals("eac_50") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31 && event2.getDir() == 1
								&& event2.getLocDetail().equals("eac_50") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31 && event2.getDir() == 1
								&& event2.getLocDetail().equals("eac_50") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31 && event1.getDir() == 1
								&& event1.getLocDetail().equals("eac_50") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))) {

					isFoUpAtgradeLinking = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_51") && event2.getLocDetail().equals("eac_51")) {
				if ((event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49
						&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49
								&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49
								&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49
								&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58
								&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58
								&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58
								&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58
								&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39
								&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39
								&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39
								&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39
								&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event1.getDnPointKm() >= 17.62 && event1.getDnPointKm() <= 18.12
								&& event1.getLocDetail().equals("eac_51") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 17.62 && event2.getDnPointKm() <= 18.12
								&& event2.getLocDetail().equals("eac_51") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 17.62 && event2.getDnPointKm() <= 18.12
								&& event2.getLocDetail().equals("eac_51") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 17.62 && event1.getDnPointKm() <= 18.12
								&& event1.getLocDetail().equals("eac_51") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))) {

					isFoUpAtgradeLinking = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_52") && event2.getLocDetail().equals("eac_52")) {
				if ((event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57
						&& event1.getLocDetail().equals("eac_52") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57
								&& event2.getLocDetail().equals("eac_52") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57
								&& event2.getLocDetail().equals("eac_52") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57
								&& event1.getLocDetail().equals("eac_52") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))) {

					isFoUpAtgradeLinking = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_56") && event2.getLocDetail().equals("eac_56")) {
				if ((event1.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.21
						&& event1.getLocDetail().equals("eac_56") && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event2.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.21
								&& event2.getLocDetail().equals("eac_56") && (event2.getLocCode() == LocationCode.EA_FLY_OVER || event2
								.getLocCode() == LocationCode.EA_UNDERPASS))
						||

						(event2.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.21
								&& event2.getLocDetail().equals("eac_56") && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
						&& (event1.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.21
								&& event1.getLocDetail().equals("eac_56") && (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1
								.getLocCode() == LocationCode.EA_UNDERPASS))) {
					isFoUpAtgradeLinking = 1;

				}
			}

			if (event1.getLocDetail().equals("eac_50") && event2.getLocDetail().equals("eac_50")) {

				if (((event1.getDnPointKm() >= 1.31 && event1.getDnPointKm() <= 1.91)
						|| (event1.getDnPointKm() >= 3.2 && event1.getDnPointKm() <= 3.77)
						|| ((event1.getDnPointKm() >= 4.51 && event1.getDnPointKm() <= 5.18) && event1.getDir() == 2) || ((event1
						.getDnPointKm() >= 4.52 && event1.getDnPointKm() <= 5.31) && event1.getDir() == 1))
						&& event1.getLocDetail().equals("eac_50")
						&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					LOG.trace("event1 at grade");
					isEvent1AtGrade = 1;
				}

				if (((event2.getDnPointKm() >= 1.31 && event2.getDnPointKm() <= 1.91)
						|| (event2.getDnPointKm() >= 3.2 && event2.getDnPointKm() <= 3.77)
						|| ((event2.getDnPointKm() >= 4.51 && event2.getDnPointKm() <= 5.18) && event2.getDir() == 2) || ((event2
						.getDnPointKm() >= 4.52 && event2.getDnPointKm() <= 5.31) && event2.getDir() == 1))
						&& event2.getLocDetail().equals("eac_50")
						&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					// LOG.trace("event2 at grade");

					isEvent2AtGrade = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_51") && event2.getLocDetail().equals("eac_51")) {
				if (((event1.getDnPointKm() >= 7.79 && event1.getDnPointKm() <= 8.49)
						|| (event1.getDnPointKm() >= 9 && event1.getDnPointKm() <= 9.58)
						|| (event1.getDnPointKm() >= 15.46 && event1.getDnPointKm() <= 16.39) || (event1.getDnPointKm() >= 17.62 && event1
						.getDnPointKm() <= 18.12)) && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent1AtGrade = 1;
				}

				if (((event2.getDnPointKm() >= 7.79 && event2.getDnPointKm() <= 8.49)
						|| (event2.getDnPointKm() >= 9 && event2.getDnPointKm() <= 9.58)
						|| (event2.getDnPointKm() >= 15.46 && event2.getDnPointKm() <= 16.39) || (event2.getDnPointKm() >= 17.62 && event2
						.getDnPointKm() <= 18.12)) && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent2AtGrade = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_52") && event2.getLocDetail().equals("eac_52")) {
				if ((event1.getDnPointKm() >= 4.62 && event1.getDnPointKm() <= 6.57)
						&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent1AtGrade = 1;
				}

				if ((event2.getDnPointKm() >= 4.62 && event2.getDnPointKm() <= 6.57)
						&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent2AtGrade = 1;
				}
			}

			if (event1.getLocDetail().equals("eac_56") && event2.getLocDetail().equals("eac_56")) {
				if ((event1.getDnPointKm() >= 2.03 && event1.getDnPointKm() <= 7.21)
						&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent1AtGrade = 1;
				}

				if ((event2.getDnPointKm() >= 2.03 && event2.getDnPointKm() <= 7.21)
						&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
					isEvent2AtGrade = 1;
				}
			}

			if ((event1.getLocDetail().equals("eac_51") && event1.getDir() == 1 && event1.getDnPointKm() >= 5.62)
					&& (event2.getLocDetail().equals("eac_51") && event2.getDir() == 1 && event2.getDnPointKm() <= 5.62)

					|| (event1.getLocDetail().equals("eac_51") && event1.getDir() == 1 && event1.getDnPointKm() <= 5.62)
					&& (event2.getLocDetail().equals("eac_51") && event2.getDir() == 1 && event2.getDnPointKm() >= 5.62)

					|| (event1.getLocDetail().equals("eac_51") && event1.getDir() == 2 && event1.getDnPointKm() >= 5.62)
					&& (event2.getLocDetail().equals("eac_51") && event2.getDir() == 2 && event2.getDnPointKm() <= 5.62)

					|| (event1.getLocDetail().equals("eac_51") && event1.getDir() == 2 && event1.getDnPointKm() <= 5.62)
					&& (event2.getLocDetail().equals("eac_51") && event2.getDir() == 2 && event2.getDnPointKm() >= 5.62)) {

				isOrrSpecialLinking = 1;
				LOG.trace("Linked IRs both on ORR, but on different sides of Hougang Ave 3 junction");
			}

			if ((event1.getLocType() == LocationType.EMAS_ARTERIAL && event2.getLocType() == LocationType.EMAS_ARTERIAL
					&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
					&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR && isEvent1AtGrade == 0
					&& isEvent2AtGrade == 0 && isOrrSpecialLinking == 0 && event1.getLocDetail().equals(
					event2.getLocDetail()))
					|| isFoUpAtgradeLinking == 1) {
				// 2 IRs on the same EAC main carriageway, shared equipment display 1 page
				// with the 2 IRs info on the same page

				out = 36;

			} else if (getEvent1().getType() == EventType.HEAVY_TRAFFIC
					&& getEvent2().getType() == EventType.HEAVY_TRAFFIC) {
				if (eventVectorSize > 2) {
					out = 34;
				} else {
					out = 31;
				}
			} else if ((getEvent1().getType() != EventType.HEAVY_TRAFFIC && getEvent2().getType() == EventType.HEAVY_TRAFFIC)) {
				// ------- TYPE 2 Multiple IR ------
				// Incident type/Heavy traffic
				getEvent1().setMultiEventType(1);
				getEvent2().setMultiEventType(2);

				if (eventVectorSize > 2) {
					// multiple events involving junction ir
					out = 30;
				} else {
					// multiple event involving normal EA IR
					out = 32;
				}

			} else if (getEvent1().getType() == EventType.HEAVY_TRAFFIC
					&& getEvent2().getType() != EventType.HEAVY_TRAFFIC) {
				getEvent1().setMultiEventType(2);
				getEvent2().setMultiEventType(1);

				if (eventVectorSize > 2) {
					// multiple events involving junction ir
					out = 30;
				} else {
					// multiple event involving normal EA IR
					out = 32;
				}
			} else if (event1.getLocCode() == LocationCode.EA_JUNCTION
					|| event2.getLocCode() == LocationCode.EA_JUNCTION) {
				// if (event1.getDisplayLinkIrId()==event2.getIrId() || event2.getDisplayLinkIrId()==event1.getIrId()){
				// out = 31;
				// } else{
				// Junction IR
				out = 33;
				// }
			} else {
				out = 31; // direct linking 2 pages, with msg toggling
			}
		}

		if (eventVectorSize > 1 && getEvent2().getLinkIRID() > 0) {
			// EAC incident and EWAY Direct Exit (new)

			// Need to do other check?
			boolean isEwayDirectExit = dataConfig.getEaEntExiDesc().containsKey(getEvent2().getLocDetail().trim());
			LOG.debug("isEwayDirectExit=" + isEwayDirectExit);

			if (getEvent1().getLocType() == LocationType.EMAS_ARTERIAL
					&& getEvent1().getLocCode() == LocationCode.EA_MAIN_CORRIDOR
					&& getEvent1().getCongtStatus() != 0
					&& ((getEvent2().getLocType() == LocationType.EXPRESSWAY || getEvent2().getLocType() == LocationType.TUNNEL) && getEvent2()
							.getLocCode() == LocationCode.EWAY_EXIT)) {
				getEvent1().setMultiEventType(1);
				getEvent2().setMultiEventType(2);

				if (isEwayDirectExit) {
					out = 35;
				} else {
					LOG.debug("EAC with congestion spreading to adjoining Eway through CN.");
					out = 37;
				}
			} else if (getEvent1().getLocType() == LocationType.EMAS_ARTERIAL
					&& getEvent1().getLocCode() == LocationCode.EA_CONNECTING_ROAD && getEvent1().getCongtStatus() != 0
					&& getEvent2().getLocType() == LocationType.EXPRESSWAY
					&& getEvent2().getLocCode() == LocationCode.EWAY_EXIT) {
				getEvent1().setMultiEventType(1);
				getEvent2().setMultiEventType(2);

				out = 38;
			}
		} else {
			out = 31;
		}

		LOG.trace("checking linking scenario:" + out);
		setLinkingScenarioNo(out);
		// LOG.trace("ScenarioNo= " + out);
		return out;
	}

	public final void setEventVector(final Vector eventVector) {
		this.eventVector = eventVector;
	}

	public final Vector getEventVector() {
		return this.eventVector;
	}

	public final void setSingleEventHandled(final boolean singleEventHandled) {
		this.singleEventHandled = singleEventHandled;
	}

	public final boolean isSingleEventHandled() {
		return this.singleEventHandled;
	}

	public final void setEvent3(final TEMEventDetail event3) {
		this.event3 = event3;
	}

	public final TEMEventDetail getEvent3() {
		return this.event3;
	}

	public final void setDnUpPointKmfor2IRonSameWay() {
		int dir = getEvent1().getDir();
		float qEndKm1 = -99F;
		float qEndKm2 = -99F;
		String rdName1 = getEvent1().getRoadName();
		String rdName2 = getEvent2().getRoadName();

		/*String ecpRange[] = null;
		DataConfig dataconf = DataConfig.getDataConfig();

		try {
			ecpRange = dataconf.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
		} catch (Exception e) {
			LOG.error("Error while getting min max km list: " + e.getMessage(), e);
		}

		float maxEcpKm = Float.parseFloat(ecpRange[1]);
		if (dir == 1) {
			qEndKm1 = getEvent1().getDnPointKm() - getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() - getEvent2().getQLength();
		} else {
			qEndKm1 = getEvent1().getDnPointKm() + getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() + getEvent2().getQLength();
		}

		if (dir == 1) {
			if (ExpresswayName.AYE.equals(rdName1) && ExpresswayName.ECP.equals(rdName2)) {
				getEvent1().setMultiEventLocType(1);
			} else if (ExpresswayName.ECP.equals(rdName1) && ExpresswayName.AYE.equals(rdName2)) {
				getEvent1().setMultiEventLocType(2);
			} else if (qEndKm1 > qEndKm2) {
				getEvent1().setMultiEventLocType(1);
			} else {
				getEvent1().setMultiEventLocType(2);
			}
		} else if (ExpresswayName.AYE.equals(rdName1) && ExpresswayName.ECP.equals(rdName2)) {
			getEvent1().setMultiEventLocType(2);
		} else if (ExpresswayName.ECP.equals(rdName1) && ExpresswayName.AYE.equals(rdName2)) {
			getEvent1().setMultiEventLocType(1);
		} else if (qEndKm1 > qEndKm2) {
			getEvent1().setMultiEventLocType(2);
		} else {
			getEvent1().setMultiEventLocType(1);
		}*/

		// Suharman Fixed for MCE - 03 Nov 2013
		/*String ecpRange[] = null;
		DataConfig dataconf = DataConfig.getDataConfig();
		try {
			ecpRange = dataconf.getMinMaxKmList("ECP", Boolean.FALSE);
		} catch (Exception e) {
			LOG.error("Error while getting min max km list: " + e.getMessage(), e);
		}
		float maxEcpKm = Float.parseFloat(ecpRange[1]);
		if (dir == 1) {
			qEndKm1 = getEvent1().getDnPointKm() - getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() - getEvent2().getQLength();
		} else {
			qEndKm1 = getEvent1().getDnPointKm() + getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() + getEvent2().getQLength();
		}
		if (dir == 1) {
			if (rdName1.equals("AYE") && rdName2.equals("ECP")) {
				getEvent1().setMultiEventLocType(1);
			} else if (rdName1.equals("ECP") && rdName2.equals("AYE")) {
				getEvent1().setMultiEventLocType(2);
			} else if (qEndKm1 > qEndKm2) {
				getEvent1().setMultiEventLocType(1);
			} else {
				getEvent1().setMultiEventLocType(2);
			}
		} else if (rdName1.equals("AYE") && rdName2.equals("ECP")) {
			getEvent1().setMultiEventLocType(2);
		} else if (rdName1.equals("ECP") && rdName2.equals("AYE")) {
			getEvent1().setMultiEventLocType(1);
		} else if (qEndKm1 > qEndKm2) {
			getEvent1().setMultiEventLocType(2);
		} else {
			getEvent1().setMultiEventLocType(1);
		}*/

		String mceRange[] = null;
		DataConfig dataconf = DataConfig.getDataConfig();
		try {
			mceRange = dataconf.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
		} catch (Exception e) {
			LOG.error("Error while getting min max km list: " + e.getMessage(), e);
		}
		float maxMceKm = Float.parseFloat(mceRange[1]);
		if (dir == 1) {
			qEndKm1 = getEvent1().getDnPointKm() - getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() - getEvent2().getQLength();
		} else {
			qEndKm1 = getEvent1().getDnPointKm() + getEvent1().getQLength();
			qEndKm2 = getEvent2().getDnPointKm() + getEvent2().getQLength();
		}
		if (dir == 1) {
			if (rdName1.equals(ExpresswayName.AYE) && rdName2.equals(ExpresswayName.MCE)) {
				getEvent1().setMultiEventLocType(1);
			} else if (rdName1.equals(ExpresswayName.MCE) && rdName2.equals(ExpresswayName.AYE)) {
				getEvent1().setMultiEventLocType(2);
			} else if (qEndKm1 > qEndKm2) {
				getEvent1().setMultiEventLocType(1);
			} else {
				getEvent1().setMultiEventLocType(2);
			}
		} else if (rdName1.equals(ExpresswayName.AYE) && rdName2.equals(ExpresswayName.MCE)) {
			getEvent1().setMultiEventLocType(2);
		} else if (rdName1.equals(ExpresswayName.MCE) && rdName2.equals(ExpresswayName.AYE)) {
			getEvent1().setMultiEventLocType(1);
		} else if (qEndKm1 > qEndKm2) {
			getEvent1().setMultiEventLocType(2);
		} else {
			getEvent1().setMultiEventLocType(1);
		}
	}

	public final void setQendFor2IROnSameWay() {
		final int dir = getEvent1().getDir();
		try {
			// YL
			// if ((getEvent1().getCongtStatus() == 0) && (getEvent2().getCongtStatus() == 0)) {
			// LOG.trace("both 2 linked IRs have no Q ");
			// return;
			// }
			if (getEvent1().getIrId() == getIRId()) {
				if (getEvent1().getCongtStatus() == 0) {
					if ((((dir != 1) || (getEvent1().getUpPointKm() <= getEvent2().getDnPointKm())))
							&& (((dir != 2) || (getEvent1().getUpPointKm() >= getEvent2().getDnPointKm())))) {
						return;
					}

					getEvent2().setCongtStatus(0);
					return;
				}

				getEvent2().setCongtStatus(1);
				getEvent2().setEwayCongtEndPointKm(getEvent1().getEwayCongtEndPointKm());
				return;
			}

			if (getEvent2().getIrId() == getIRId()) {
				if (getEvent2().getCongtStatus() == 0) {
					if ((((dir != 1) || (getEvent2().getUpPointKm() <= getEvent1().getDnPointKm())))
							&& (((dir != 2) || (getEvent2().getUpPointKm() >= getEvent1().getDnPointKm())))) {
						return;
					}

					getEvent1().setCongtStatus(0);
				} else {
					getEvent1().setCongtStatus(1);
					getEvent1().setEwayCongtEndPointKm(getEvent2().getEwayCongtEndPointKm());
				}
			}
		} catch (final TEMException e) {
			LOG.error("EventProcessor.setQendFor2IROnSameWay(): Exception caught: " + e.getMessage(), e);
		}
	}

	public final void setUpStreamEvent(final TEMEventDetail upStreamEvent) {
		this.upStreamEvent = upStreamEvent;
	}

	public final TEMEventDetail getUpStreamEvent() {
		return this.upStreamEvent;
	}

	public int getLinkingScenarioNo() {
		return this.linkingScenarioNo;
	}

	public static TEMEventDetail getMergedEventOnCTE(TEMEventDetail event1, TEMEventDetail event2) throws TEMException {
		event1.setEwayCongtEndPointKm(event2.getEwayCongtEndPointKm());
		return event1;
	}

	public void setLinkingScenarioNo(int newLinkingScenarioNo) {
		this.linkingScenarioNo = newLinkingScenarioNo;
	}

}