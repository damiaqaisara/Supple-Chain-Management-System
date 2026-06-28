import java.io.*;
import java.util.LinkedList;

public class Phase1
{
    static LinkedList<CarrierInfo> carrierList =
            new LinkedList<>();

    public static void loadFromFile(String fileName)
    {
        try
        {
            BufferedReader br =
                    new BufferedReader(
                            new FileReader(fileName));

            br.readLine();

            String line;

            while((line=br.readLine())!=null)
            {
                line=line.trim();

                if(line.isEmpty())
                    continue;

                String[] data =
                        line.split("\\|");

                if(data.length!=9)
                    continue;

                String carrierId =
                        data[0];

                String carrierName =
                        data[1];

                String fleetType =
                        data[2];

                String shipmentId =
                        data[3];

                String packageType =
                        data[4];

                int eco =
                        Integer.parseInt(
                                data[5]);

                String dispatch =
                        data[6];

                String transit =
                        data[7];

                double tax =
                        Double.parseDouble(
                                data[8]);

                ShipmentInfo shipment =
                        new ShipmentInfo(
                                shipmentId,
                                packageType,
                                eco,
                                dispatch,
                                transit,
                                tax);

                CarrierInfo carrier =
                        findCarrier(
                                carrierId);

                if(carrier==null)
                {
                    carrier =
                            new CarrierInfo(
                                    carrierId,
                                    carrierName,
                                    fleetType);

                    carrierList.add(
                            carrier);
                }

                carrier.addShipment(
                        shipment);
            }

            br.close();
        }

        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static CarrierInfo findCarrier(
            String carrierId)
    {
        for(
                CarrierInfo c:
                carrierList)
        {
            if(
                    c.getCarrierId()
                            .equals(
                                    carrierId))
            {
                return c;
            }
        }

        return null;
    }

    public static String displayCarrier(){
       StringBuilder sb = new StringBuilder();

       for (CarrierInfo c : carrierList){
        sb.append(c.toString());
        sb.append("\n");
        sb.append("--------------------------------------\n\n");
       }

       sb.append("Total Carriers : ");
       sb.append(carrierList.size());

       return sb.toString();
    }
}