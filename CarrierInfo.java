import java.util.ArrayList;
import java.util.List;

public class CarrierInfo 
{
    private String carrierId;
    private String carrierName;
    private String fleetType;
    private List<ShipmentInfo> shipmentList;
    
    //Constructor
    public CarrierInfo(String carrierId, String carrierName, String fleetType)
    {
        this.carrierId = carrierId;
        this.carrierName = carrierName;
        this.fleetType = fleetType;
        shipmentList = new ArrayList<>();
        
    }
    
    //Add shipment
    public void addShipment(ShipmentInfo shipment)
    {
        shipmentList.add(shipment);
    }
    
    //Getters
    public String getCarrierId()
    {
       return carrierId; 
    }
    
    public String getCarrierName()
    {
        return carrierName;
    }
    
    public String getFleetType()
    {
        return fleetType;
    }
    
    public List<ShipmentInfo> getShipmentList()
    {
        return shipmentList;
    }
    
    //Count total carbon tax
    public double calculateCarbonTax()
    {
        double totalTax = 0;
        
        for(ShipmentInfo shipment : shipmentList)
        {
            totalTax += shipment.getCarbonTaxCost();
        }
        
        return totalTax;
    }
    
    @Override
    public String toString()
    {
        return "\nCarrier ID : " + carrierId + 
               "\nCarrier Name : " + carrierName +
               "\nTotal Shipments : " + shipmentList.size() +
               "\nTotal Carbon Tax : RM " + calculateCarbonTax();
    }
}