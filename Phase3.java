import java.util.Queue;
import java.util.Stack;

public class Phase3
{
    public static Stack<CarrierInfo> dispatchedStack = new Stack<>();

    public static void processQueues()
    {
        move(Phase2.regionalQueue);
        move(Phase2.crossBorderQueue);
        move(Phase2.industrialQueue);
    }

    private static void move(Queue<CarrierInfo> queue)
    {
        while (!queue.isEmpty())
        {
            dispatchedStack.push(queue.poll());
        }
    }

    public static String displayDepartureLog()
    {
        StringBuilder sb = new StringBuilder();

        int totalCarrier = 0;
        int totalShipment = 0;
        double totalTax = 0;

        if (dispatchedStack.isEmpty())
        {
            sb.append("No dispatched carrier available.\n");
            return sb.toString();
        }

        while (!dispatchedStack.isEmpty())
        {
            CarrierInfo c = dispatchedStack.pop();

            totalCarrier++;

            sb.append(" Carrier : ");
            sb.append(c.getCarrierName());
            sb.append("\n");

            sb.append("Fleet Type : ");
            sb.append(c.getFleetType());
            sb.append("\n\n");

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
                    totalShipment++;

                    sb.append("• ");
                    sb.append(s.getShipmentId());
                    sb.append("\n");
                }
            }

            double tax = c.calculateCarbonTax();

            totalTax += tax;

            sb.append("\nCarbon Tax : RM ");
            sb.append(String.format("%.2f", tax));

            sb.append("\n");
            sb.append("--------------------------------------\n\n");
        }

        sb.append("SUMMARY\n");
        sb.append("--------------------------------------\n");

        sb.append("Total Carriers  : ");
        sb.append(totalCarrier);

        sb.append("\nTotal Shipments : ");
        sb.append(totalShipment);

        sb.append("\nTotal Tax       : RM ");
        sb.append(String.format("%.2f", totalTax));

        return sb.toString();
    }
}