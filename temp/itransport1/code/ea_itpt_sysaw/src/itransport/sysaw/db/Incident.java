package itransport.sysaw.db;

import java.util.Date;

public class Incident {

    private int irId;
    private int zoneId;
    private int type;
    private Date startTime;
    private Date endTime;
    private String roadName;
    private double startXCoor;
    private double startYCoor;
    private double endXCoor;
    private double endYCoor;
    private float downPoint;
    private float upPoint;
    private int direction;

    /**
     * @return the irId
     */
    public int getIrId() {
        return irId;
    }

    /**
     * @param irId the irId to set
     */
    public void setIrId(int irId) {
        this.irId = irId;
    }

    /**
     * @return the zoneId
     */
    public int getZoneId() {
        return zoneId;
    }

    /**
     * @param zoneId the zoneId to set
     */
    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    /**
     * @return the type
     */
    public int getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(int type) {
        this.type = type;
    }

    /**
     * @return the startTime
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * @param startTime the startTime to set
     */
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    /**
     * @return the endTime
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     * @param endTime the endTime to set
     */
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    /**
     * @return the roadName
     */
    public String getRoadName() {
        return roadName;
    }

    /**
     * @param roadName the roadName to set
     */
    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    /**
     * @return the startXCoor
     */
    public double getStartXCoor() {
        return startXCoor;
    }

    /**
     * @param startXCoor the startXCoor to set
     */
    public void setStartXCoor(double startXCoor) {
        this.startXCoor = startXCoor;
    }

    /**
     * @return the startYCoor
     */
    public double getStartYCoor() {
        return startYCoor;
    }

    /**
     * @param startYCoor the startYCoor to set
     */
    public void setStartYCoor(double startYCoor) {
        this.startYCoor = startYCoor;
    }

    /**
     * @return the endXCoor
     */
    public double getEndXCoor() {
        return endXCoor;
    }

    /**
     * @param endXCoor the endXCoor to set
     */
    public void setEndXCoor(double endXCoor) {
        this.endXCoor = endXCoor;
    }

    /**
     * @return the endYCoor
     */
    public double getEndYCoor() {
        return endYCoor;
    }

    /**
     * @param endYCoor the endYCoor to set
     */
    public void setEndYCoor(double endYCoor) {
        this.endYCoor = endYCoor;
    }

    /**
     * @return the downPoint
     */
    public float getDownPoint() {
        return downPoint;
    }

    /**
     * @param downPoint the downPoint to set
     */
    public void setDownPoint(float downPoint) {
        this.downPoint = downPoint;
    }

    /**
     * @return the upPoint
     */
    public float getUpPoint() {
        return upPoint;
    }

    /**
     * @param upPoint the upPoint to set
     */
    public void setUpPoint(float upPoint) {
        this.upPoint = upPoint;
    }

    /**
     * @return the direction
     */
    public int getDirection() {
        return direction;
    }

    /**
     * @param direction the direction to set
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}
