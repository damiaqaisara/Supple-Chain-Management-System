import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class MainGUI extends JFrame implements ActionListener{
    private RoundedButton btnLoad, btnCarrier, btnDistribute,
                          btnQueue, btnProcess, btnLog, btnExit;

    private JTextPane outputPane;

    boolean loaded = false;
    boolean distributed = false;
    boolean processed = false;

    private final Color background = new Color(255,245,248);
    private final Color panelColor = new Color(255,228,236);
    private final Color buttonColor = new Color(255,182,193);
    private final Color hoverColor = new Color(255,105,180);
    private final Color textColor = Color.WHITE;

    public MainGUI()
    {
        setTitle("Supply Chain Management System");
        setSize(1000,650);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15,15));

        getContentPane().setBackground(background);

        //---------------- LEFT PANEL ----------------//

        JPanel left = new JPanel();
        left.setPreferredSize(new Dimension(240,650));
        left.setBackground(panelColor);
        left.setBorder(new EmptyBorder(20,20,20,20));
        left.setLayout(new GridLayout(8,1,12,12));

        JLabel title = new JLabel(
                "<html><center>SUPPLY CHAIN<br>MANAGEMENT</center></html>");

        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setForeground(new Color(199,21,133));

        left.add(title);

        btnLoad = createButton("Load Manifest");
        btnCarrier = createButton("Display Carrier");
        btnDistribute = createButton("Distribute");
        btnQueue = createButton("Display Queue");
        btnProcess = createButton("Process");
        btnLog = createButton("Departure Log");
        btnExit = createButton("Exit");

        left.add(btnLoad);
        left.add(btnCarrier);
        left.add(btnDistribute);
        left.add(btnQueue);
        left.add(btnProcess);
        left.add(btnLog);
        left.add(btnExit);


        outputPane = new JTextPane();
        outputPane.setContentType("text/html");
        outputPane.setEditable(false);
        outputPane.setBackground(Color.WHITE);
        outputPane.setBorder(new EmptyBorder(20,20,20,20));

        outputPane.putClientProperty(
        JEditorPane.HONOR_DISPLAY_PROPERTIES,
        true);

        JScrollPane scroll = new JScrollPane(outputPane);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255,182,193),2,true),
                "Output",
                0,
                0,
                new Font("Segoe UI",Font.BOLD,16),
                new Color(199,21,133)));

        add(left,BorderLayout.WEST);
        add(scroll,BorderLayout.CENTER);

        setVisible(true);
        
        addWindowListener(new WindowAdapter(){
           @Override
           public void windowClosing(WindowEvent e){
               int choice = JOptionPane.showConfirmDialog(
                      MainGUI.this,"Are you sure you want to exit the system?",
                      "Exit Confirmation",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

               if(choice == JOptionPane.YES_OPTION)
               {
                     System.exit(0);
               }
           }
        });
    }

    private RoundedButton createButton(String text)
    {
        RoundedButton btn = new RoundedButton(text);

        btn.setFont(new Font("Segoe UI",Font.BOLD,15));
        btn.setBackground(buttonColor);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(this);

        btn.addMouseListener(new MouseAdapter()
        {
            public void mouseEntered(MouseEvent e)
            {
                btn.setBackground(hoverColor);
            }

            public void mouseExited(MouseEvent e)
            {
                btn.setBackground(buttonColor);
            }
        });

        return btn;
    }
    
    private void showOutput(String title, String content){
    content = content.replace("&", "&amp;");
    content = content.replace("<", "&lt;");
    content = content.replace(">", "&gt;");
    content = content.replace("\n", "<br>");

    outputPane.setText(
        "<html>"
      + "<body style='font-family:Segoe UI;"
      + "font-size:14px;"
      + "padding:15px;'>"

      + "<h2 style='text-align:center;"
      + "color:#C2185B;"
      + "margin-bottom:20px;'>"
      + title
      + "</h2>"

      + "<div style='text-align:left;'>"
      + content
      + "</div>"

      + "</body></html>"
    );

    outputPane.setCaretPosition(0);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        Object source = e.getSource();

        if(source == btnLoad)
        {
           Phase1.carrierList.clear();

           Phase2.regionalQueue.clear();
           Phase2.crossBorderQueue.clear();
           Phase2.industrialQueue.clear();

           Phase3.dispatchedStack.clear();

           Phase1.loadFromFile("supply_chain_manifest.txt");

           loaded = true;
           distributed = false;
           processed = false;

           JOptionPane.showMessageDialog(
                this,
                "Manifest loaded successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

           showOutput(
                "MANIFEST LOADED",
                "Manifest loaded successfully.");
        }

        else if(source == btnCarrier)
        {
           if(!loaded)
           {
                JOptionPane.showMessageDialog(this,"Please load the manifest first!","Warning",JOptionPane.WARNING_MESSAGE);
           }else{
                showOutput("CARRIER INFORMATION",Phase1.displayCarrier());
        }
        }

        else if(source == btnDistribute)
        {
           if(!loaded)
           {
                JOptionPane.showMessageDialog(this,"Please load the manifest first!","Warning",JOptionPane.WARNING_MESSAGE);
           }else{
                Phase2.distributeToQueues();

                distributed = true;

                JOptionPane.showMessageDialog(this,"Carrier distribution completed!","Success",JOptionPane.INFORMATION_MESSAGE);

                showOutput("DISTRIBUTION","Carrier distribution completed successfully.");
           }
        }

        else if(source == btnQueue)
        {
           if(!distributed)
           {
                JOptionPane.showMessageDialog(this,"Please distribute the carriers first!","Warning",JOptionPane.WARNING_MESSAGE);
           }else{
                showOutput("QUEUE INFORMATION",Phase2.displayAllQueues());
           }
        }

        else if(source == btnProcess)
        {
           if(!distributed)
           {
                JOptionPane.showMessageDialog(this,"Please distribute the carriers first!","Warning",JOptionPane.WARNING_MESSAGE);
           }else{
                Phase3.processQueues();

                processed = true;

                JOptionPane.showMessageDialog(this,"Dispatch process completed!","Success",JOptionPane.INFORMATION_MESSAGE);

                showOutput("PROCESS COMPLETED","Dispatch process completed successfully.");
           }
        }

        else if(source == btnLog)
        {
           if(!processed)
           {
                JOptionPane.showMessageDialog(this,"Please process the carriers first!","Warning",JOptionPane.WARNING_MESSAGE);
           }else{
                showOutput("FINAL DEPARTURE LOG",Phase3.displayDepartureLog());
           }
        }

        else if(source == btnExit)
        {
           int choice = JOptionPane.showConfirmDialog(this,"Are you sure you want to exit the system?","Exit Confirmation",
                JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

           if(choice == JOptionPane.YES_OPTION)
           {
                JOptionPane.showMessageDialog(this,"Thank you for using the Supply Chain Management System!","Goodbye",
                    JOptionPane.INFORMATION_MESSAGE);

                System.exit(0);
           }
        }
  }
  public static void main(String[] args)
  {
    SwingUtilities.invokeLater(new Runnable()
    {
        public void run()
        {
            new MainGUI();
        }
    });
  }
}

class RoundedButton extends JButton
{
    public RoundedButton(String text)
    {
        super(text);

        setContentAreaFilled(false);
        setBorderPainted(false);
    }

    protected void paintComponent(Graphics g)
    {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0,0,getWidth(),getHeight(),25,25);

        super.paintComponent(g2);

        g2.dispose();
    }

    protected void paintBorder(Graphics g)
    {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground().darker());
        g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,25,25);

        g2.dispose();
    }
}