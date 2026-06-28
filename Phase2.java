import java.util.LinkedList;
import java.util.Queue;

public class Phase2
{
    public static LinkedList<CarrierInfo> carrierList = Phase1.carrierList;

    public static Queue<CarrierInfo> regionalQueue = new LinkedList<>();
    public static Queue<CarrierInfo> crossBorderQueue = new LinkedList<>();
    public static Queue<CarrierInfo> industrialQueue = new LinkedList<>();

    public static void distributeToQueues()
    {
        regionalQueue.clear();
        crossBorderQueue.clear();
        industrialQueue.clear();

        for (CarrierInfo c : carrierList)
        {
            String name = c.getCarrierName();

            if (name.equalsIgnoreCase("Pos Laju")
                    || name.equalsIgnoreCase("GDex")
                    || name.equalsIgnoreCase("BEST Express")
                    || name.equalsIgnoreCase("Shopee Express"))
            {
                regionalQueue.add(c);
            }
            else if (name.equalsIgnoreCase("DHL eCommerce")
                    || name.equalsIgnoreCase("J&T Express")
                    || name.equalsIgnoreCase("Flash Express")
                    || name.equalsIgnoreCase("Ninja Van"))
            {
                crossBorderQueue.add(c);
            }
            else
            {
                industrialQueue.add(c);
            }
        }
    }

    public static String displayQueue(String title,
                                      Queue<CarrierInfo> queue)
    {
        StringBuilder sb = new StringBuilder();

        if (queue.isEmpty())
        {
            sb.append("No carrier available.\n\n");
            return sb.toString();
        }

        for (CarrierInfo c : queue)
        {
            sb.append("Carrier : ")
              .append(c.getCarrierName())
              .append("\n");

            sb.append("Fleet Type : ")
              .append(c.getFleetType())
              .append("\n\n");

            sb.append("Shipment List\n");
            sb.append("--------------------------------------\n");

            if (c.getShipmentList().isEmpty())
            {
                sb.append("No shipment available.\n");
            }
            else
            {
                for (ShipmentInfo s : c.getShipmentList())
                {
                    sb.append(s.toString());
                    sb.append("\n");
                }
            }

            sb.append("\nCarbon Tax : RM ");
            sb.append(String.format("%.2f", c.calculateCarbonTax()));

            sb.append("\n");
            sb.append("--------------------------------------\n\n");
        }

        return sb.toString();
    }

    public static String displayAllQueues()
    {
        return displayQueue("QUEUE 1 : REGIONAL", regionalQueue)
                + displayQueue("QUEUE 2 : CROSS BORDER", crossBorderQueue)
                + displayQueue("QUEUE 3 : INDUSTRIAL", industrialQueue);
    }
}