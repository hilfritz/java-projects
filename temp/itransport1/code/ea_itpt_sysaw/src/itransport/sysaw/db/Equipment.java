package itransport.sysaw.db;

public class Equipment implements Cloneable {

    private String equipmentId;
    private String system;
    private Integer linkId;

    /**
     * @return the equipmentId
     */
    public String getEquipmentId() {
        return equipmentId;
    }

    /**
     * @param equipmentId the equipmentId to set
     */
    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    /**
     * @return the system
     */
    public String getSystem() {
        return system;
    }

    /**
     * @param system the system to set
     */
    public void setSystem(String system) {
        this.system = system;
    }

    /**
     * @return the linkId
     */
    public Integer getLinkId() {
        return linkId;
    }

    /**
     * @param linkId the linkId to set
     */
    public void setLinkId(Integer linkId) {
        this.linkId = linkId;
    }

    @Override
    public Object clone() {
        Equipment equipment = new Equipment();
        equipment.setSystem(system);
        equipment.setLinkId(linkId);
        equipment.setEquipmentId(equipmentId);

        return equipment;
    }
}
