public class ShipmentInfo
{
    private String shipmentId;
    private String packageType;
    private int ecoPriorityScore;
    private String dispatchDate;
    private String estimatedTransitTime;
    private double carbonTaxCost;

    // Constructor
    public ShipmentInfo(String shipmentId,
                        String packageType,
                        int ecoPriorityScore,
                        String dispatchDate,
                        String estimatedTransitTime,
                        double carbonTaxCost)
    {
        this.shipmentId = shipmentId;
        this.packageType = packageType;
        this.ecoPriorityScore = ecoPriorityScore;
        this.dispatchDate = dispatchDate;
        this.estimatedTransitTime = estimatedTransitTime;
        this.carbonTaxCost = carbonTaxCost;
    }

    // Getters
    public String getShipmentId()
    {
        return shipmentId;
    }

    public String getPackageType()
    {
        return packageType;
    }

    public int getEcoPriorityScore()
    {
        return ecoPriorityScore;
    }

    public String getDispatchDate()
    {
        return dispatchDate;
    }

    public String getEstimatedTransitTime()
    {
        return estimatedTransitTime;
    }

    public double getCarbonTaxCost()
    {
        return carbonTaxCost;
    }

    @Override
    public String toString()
    {
        return "Shipment ID          : " + shipmentId +
               "Package Type        : " + packageType +
               "Eco Priority Score  : " + ecoPriorityScore +
               "Dispatch Date       : " + dispatchDate +
               "Transit Time        : " + estimatedTransitTime +
               "Carbon Tax Cost     : RM " +
               String.format("%.2f", carbonTaxCost) +
               "\n";
    }
}