
package ui;

import java.awt.*;
import java.awt.print.PrinterException;
import java.io.ByteArrayOutputStream;
import java.io.*;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/**
 *
 * @author Martinz Luther
 */
public class policeManagement extends javax.swing.JFrame {

    Connection conn;
    PreparedStatement pst;
    ResultSet rs;
    public String gender;
    String ImgPath = null;
    int xx, xy;
    String path;
    byte [] photo=null;
    int pos=0;
    
    
    public policeManagement() {
        initComponents();
        firstCall();
    }
    
    
    private void firstCall(){
        setLocationRelativeTo(null);
        setResizable(false);
        getConnection();
        displayToTable();
        setIcon();
        setResizable(false);
        setRepQuery();
        setOffQuery();
        displayToTableR();
        sreport.setLineWrap(true);
        sreport.setWrapStyleWord(true);
        jrem.setLineWrap(true);
        jrem.setWrapStyleWord(true);
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        main = new javax.swing.JPanel();
        sidebar = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        home = new javax.swing.JPanel();
        dashboard = new javax.swing.JPanel();
        npft = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        record = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        off_tb = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        txt_id = new javax.swing.JTextField();
        btn_add = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jRadioButton_male = new javax.swing.JRadioButton();
        jRadioButton_female = new javax.swing.JRadioButton();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        txt_lname = new javax.swing.JTextField();
        txt_fname = new javax.swing.JTextField();
        txt_tel = new javax.swing.JTextField();
        jstatus = new javax.swing.JComboBox<>();
        jsoo = new javax.swing.JComboBox<>();
        txt_height = new javax.swing.JTextField();
        jdept = new javax.swing.JComboBox<>();
        jqual = new javax.swing.JComboBox<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        jrem = new javax.swing.JTextArea();
        jPanel7 = new javax.swing.JPanel();
        lbl_image = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jrank = new javax.swing.JComboBox<>();
        btn_prev = new javax.swing.JButton();
        btn_next = new javax.swing.JButton();
        lbl_id = new javax.swing.JLabel();
        jdob = new com.toedter.calendar.JDateChooser();
        jdr = new com.toedter.calendar.JDateChooser();
        queryPan = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        btn_offr1 = new javax.swing.JLabel();
        btn_rr1 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        offRepo = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jrep1 = new javax.swing.JTextArea();
        jLabel42 = new javax.swing.JLabel();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jComboBox2 = new javax.swing.JComboBox<>();
        RRepor = new javax.swing.JPanel();
        jButton8 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jrep = new javax.swing.JTextArea();
        jLabel41 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        addreport = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        offId = new javax.swing.JTextField();
        jScrollPane6 = new javax.swing.JScrollPane();
        sreport = new javax.swing.JTextArea();
        jLabel46 = new javax.swing.JLabel();
        fullName = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        rdate = new com.toedter.calendar.JDateChooser();
        database = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        btn_offr = new javax.swing.JLabel();
        btn_rr = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        offRecd = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        off_table = new javax.swing.JTable();
        Rrecd = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("NPF");
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        main.setBackground(new java.awt.Color(255, 255, 255));
        main.setLayout(null);

        sidebar.setBackground(new java.awt.Color(153, 153, 153));
        sidebar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                sidebarMouseDragged(evt);
            }
        });
        sidebar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sidebarMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                sidebarMouseReleased(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Nig police.png"))); // NOI18N
        jLabel2.setToolTipText("Nigeria Police Force");

        jLabel11.setBackground(new java.awt.Color(153, 153, 153));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Dashboard");
        jLabel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel11.setOpaque(true);
        jLabel11.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jLabel16MouseDragged(evt);
            }
        });
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel16MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel11MouseEntered(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Records");
        jLabel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Query");
        jLabel13.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel13MouseClicked(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Reports");
        jLabel14.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Database");
        jLabel15.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel15MouseClicked(evt);
            }
        });

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/dash_25px.png"))); // NOI18N
        jLabel16.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jLabel16MouseDragged(evt);
            }
        });
        jLabel16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel16MouseClicked(evt);
            }
        });

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Add User Group Man Man_25px.png"))); // NOI18N
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel17MouseClicked(evt);
            }
        });

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Report Card_25px.png"))); // NOI18N
        jLabel18.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel18MouseClicked(evt);
            }
        });

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Unit_25px.png"))); // NOI18N
        jLabel19.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel13MouseClicked(evt);
            }
        });

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Database View_25px.png"))); // NOI18N
        jLabel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel20MouseClicked(evt);
            }
        });

        jLabel21.setForeground(new java.awt.Color(204, 204, 204));
        jLabel21.setText("All copyrights © Da Silva Tech. ");

        javax.swing.GroupLayout sidebarLayout = new javax.swing.GroupLayout(sidebar);
        sidebar.setLayout(sidebarLayout);
        sidebarLayout.setHorizontalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel21))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel15))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel13))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(jLabel16)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel11))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel12))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel14)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sidebarLayout.setVerticalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(jLabel11))
                .addGap(28, 28, 28)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17)
                    .addComponent(jLabel12))
                .addGap(28, 28, 28)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel18)
                    .addComponent(jLabel14))
                .addGap(29, 29, 29)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addComponent(jLabel13))
                .addGap(33, 33, 33)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel20)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 94, Short.MAX_VALUE)
                .addComponent(jLabel21))
        );

        main.add(sidebar);
        sidebar.setBounds(0, 0, 192, 593);

        home.setLayout(new java.awt.CardLayout());

        dashboard.setBackground(new java.awt.Color(255, 255, 255));
        dashboard.setPreferredSize(new java.awt.Dimension(800, 700));

        npft.setBackground(new java.awt.Color(51, 51, 51));
        npft.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        npft.setText("Nigeria Police Force Information System");

        jPanel2.setBackground(new java.awt.Color(135, 205, 235));
        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Add Records");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Add User Group Man Man_100px.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(82, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addGap(66, 66, 66))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(61, 178, 110));
        jPanel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.setPreferredSize(new java.awt.Dimension(282, 191));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Add Reports");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Report Card_100px.png"))); // NOI18N
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(87, 87, 87)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(25, 34, 55));
        jPanel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel5.setPreferredSize(new java.awt.Dimension(282, 191));
        jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel5MouseClicked(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Query");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Unit_100px.png"))); // NOI18N

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel8)
                    .addComponent(jLabel7))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(71, 130, 177));
        jPanel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel6.setPreferredSize(new java.awt.Dimension(282, 191));
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("View Database");

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Database View_100px.png"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap(70, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel10)
                    .addComponent(jLabel9))
                .addGap(57, 57, 57))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Sign Out_30px.png"))); // NOI18N
        jLabel23.setToolTipText("Logout");
        jLabel23.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel23.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel23MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout dashboardLayout = new javax.swing.GroupLayout(dashboard);
        dashboard.setLayout(dashboardLayout);
        dashboardLayout.setHorizontalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardLayout.createSequentialGroup()
                .addGap(162, 162, 162)
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dashboardLayout.createSequentialGroup()
                        .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(69, 69, 69)
                        .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(200, 200, 200))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dashboardLayout.createSequentialGroup()
                        .addComponent(npft, javax.swing.GroupLayout.DEFAULT_SIZE, 696, Short.MAX_VALUE)
                        .addGap(132, 132, 132)
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        dashboardLayout.setVerticalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dashboardLayout.createSequentialGroup()
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dashboardLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(npft, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dashboardLayout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(dashboardLayout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(57, 57, 57))
        );

        home.add(dashboard, "card2");

        record.setBackground(new java.awt.Color(255, 255, 255));
        record.setPreferredSize(new java.awt.Dimension(1100, 700));

        off_tb.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        off_tb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "lastName", "firstName", "sex", "dob", "tel", "status", "SOO", "height", "rank", "department", "dateRecruited", "qualification", "remark", "image"
            }
        ));
        off_tb.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        off_tb.setGridColor(new java.awt.Color(255, 255, 255));
        off_tb.setSelectionBackground(new java.awt.Color(135, 205, 235));
        off_tb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                off_tbMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(off_tb);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Manage Records", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18))); // NOI18N

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel22.setText("First Name : ");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel24.setText("Contact: ");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel25.setText("Status:");

        txt_id.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_id.setText("NPF/");

        btn_add.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Add File_25px.png"))); // NOI18N
        btn_add.setMnemonic('A');
        btn_add.setText("Add Record");
        btn_add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_addActionPerformed(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel27.setText("Date of Birth:");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel28.setText("Sex:");

        jRadioButton_male.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton_male.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jRadioButton_male.setText("Male");
        jRadioButton_male.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_maleActionPerformed(evt);
            }
        });

        jRadioButton_female.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton_female.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jRadioButton_female.setText("Female");
        jRadioButton_female.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_femaleActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel29.setText("Last Name:");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel30.setText("Officer id :");

        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Update_25px.png"))); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/clear_25px.png"))); // NOI18N
        jButton3.setText("Clear");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Delete Row_25px.png"))); // NOI18N
        jButton4.setText("Delete");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel31.setText("State of Origin:");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel32.setText("Height:");

        jLabel33.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel33.setText("Rank: ");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel34.setText("Department:");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel35.setText("Date Recruited:");

        jLabel36.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel36.setText("Qualification:");

        jLabel37.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel37.setText("Remark:");

        txt_lname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txt_fname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txt_tel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jstatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "Single", "Married", "Divorced" }));
        jstatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jstatusActionPerformed(evt);
            }
        });

        jsoo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jsoo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "Abia", "Adamawa", "Akwa Ibom", "Anambra", "Bauchi", "Bayelsa", "Benue", "Borno", "Cross River", "Delta", "Ebonyi", "Edo", "Ekiti", "Enugu", "Gombe", "Imo", "Jigawa", "Kaduna", "Kano", "Katsina", "Kebbi", "Kogi", "Kwara", "Lagos", "Nasarawa", "Niger", "Ogun", "Ondo", "Osun", "Oyo", "Plateau", "Rivers", "Sokoto", "Taraba", "Yobe", "Zamfara", "FCT" }));

        txt_height.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jdept.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jdept.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "Finance & Adminstration", "Operations", "Logistics & Supply", "Investigation", "Traning", "Researh & Planning", "Information & Communication", "Force Secretary", "Force Inteligence Bureau" }));
        jdept.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdeptActionPerformed(evt);
            }
        });

        jqual.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jqual.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "FSLC", "Waec", "OND", "HND", "B.Sc", "M.Sc", "Phd" }));
        jqual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jqualActionPerformed(evt);
            }
        });

        jrem.setColumns(20);
        jrem.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jrem.setRows(5);
        jScrollPane3.setViewportView(jrem);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lbl_image.setBackground(new java.awt.Color(255, 255, 255));
        lbl_image.setForeground(new java.awt.Color(255, 255, 255));
        lbl_image.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_image.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/pic.png"))); // NOI18N
        lbl_image.setToolTipText("Passport");
        lbl_image.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_image, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_image, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
        );

        jButton1.setBackground(new java.awt.Color(153, 153, 153));
        jButton1.setText("Browse");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jrank.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jrank.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "Inspector General of Police", "Deputy Inspector General of Police", "Assistant Inspector General of Police", "Commissioner of Police", "Deputy Commissioner of Police", "Assistant Commissioner of Police", "Chief Superintendent of Police", "Deputy Superintendent of Police", "Assistant Superintendent of Police", "Inspector of Police", "Sergeant Major", "Sergeant", "Corporal", "Constable" }));
        jrank.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrankActionPerformed(evt);
            }
        });

        btn_prev.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Back_25px.png"))); // NOI18N
        btn_prev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_prevActionPerformed(evt);
            }
        });

        btn_next.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Forward_25px.png"))); // NOI18N
        btn_next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextActionPerformed(evt);
            }
        });

        lbl_id.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel30)
                            .addComponent(jLabel28)
                            .addComponent(jLabel29)
                            .addComponent(jLabel22)
                            .addComponent(jLabel25)
                            .addComponent(jLabel24)
                            .addComponent(jLabel32))
                        .addGap(25, 25, 25)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txt_fname, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txt_id, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                                .addComponent(txt_lname, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(txt_height, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jRadioButton_male)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButton_female))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel31)
                            .addComponent(jLabel27))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jstatus, 0, 186, Short.MAX_VALUE)
                            .addComponent(jsoo, 0, 186, Short.MAX_VALUE)
                            .addComponent(txt_tel, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                            .addComponent(jdob, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(67, 167, Short.MAX_VALUE)
                        .addComponent(btn_add, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2)
                        .addGap(10, 10, 10))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel35)
                                    .addComponent(jLabel34)
                                    .addComponent(jLabel33))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jrank, 0, 1, Short.MAX_VALUE)
                                    .addComponent(jdept, javax.swing.GroupLayout.Alignment.LEADING, 0, 186, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                        .addComponent(jdr, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(1, 1, 1))))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel36)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(lbl_id, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel37)))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(jqual, 0, 186, Short.MAX_VALUE))))
                        .addGap(8, 8, 8)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(74, 74, 74))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btn_prev)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_next, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addContainerGap())))
        );

        jPanel3Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btn_next, btn_prev, jButton2, jButton3, jButton4});

        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel30)
                            .addComponent(jLabel33)
                            .addComponent(jrank, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel29)
                            .addComponent(txt_lname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel34)
                            .addComponent(jdept, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel22)
                                            .addComponent(txt_fname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel35)
                                            .addComponent(jdr, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel28)
                                            .addComponent(jRadioButton_male)
                                            .addComponent(jRadioButton_female)
                                            .addComponent(jLabel36)
                                            .addComponent(jqual, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel27)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(jdob, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addComponent(jLabel37))
                                .addGap(21, 21, 21)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel24)
                                    .addComponent(txt_tel, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(21, 21, 21)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel25)
                                    .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel31)
                                    .addComponent(jsoo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(92, 92, 92)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(226, 226, 226)
                                .addComponent(btn_prev))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(jButton1)
                        .addGap(92, 92, 92)
                        .addComponent(btn_next)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txt_height, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel32))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_add)
                                .addComponent(jButton2)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton4)))
                        .addContainerGap(13, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_id, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        jPanel3Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btn_add, btn_next, btn_prev, jButton2, jButton3, jButton4});

        javax.swing.GroupLayout recordLayout = new javax.swing.GroupLayout(record);
        record.setLayout(recordLayout);
        recordLayout.setHorizontalGroup(
            recordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(recordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        recordLayout.setVerticalGroup(
            recordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recordLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                .addContainerGap())
        );

        home.add(record, "card3");

        queryPan.setBackground(new java.awt.Color(255, 255, 255));

        jPanel10.setBackground(new java.awt.Color(25, 34, 55));

        jLabel39.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("Query");

        jLabel40.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Unit_100px.png"))); // NOI18N

        btn_offr1.setBackground(new java.awt.Color(29, 49, 63));
        btn_offr1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_offr1.setForeground(new java.awt.Color(255, 255, 255));
        btn_offr1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_offr1.setText("Officer Record");
        btn_offr1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_offr1.setOpaque(true);
        btn_offr1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_offr1MouseClicked(evt);
            }
        });

        btn_rr1.setBackground(new java.awt.Color(25, 34, 55));
        btn_rr1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_rr1.setForeground(new java.awt.Color(255, 255, 255));
        btn_rr1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_rr1.setText("Report Records");
        btn_rr1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_rr1.setOpaque(true);
        btn_rr1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_rr1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btn_offr1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_rr1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel39)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel39)
                        .addGap(14, 14, 14)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_offr1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_rr1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel40)
                        .addGap(0, 11, Short.MAX_VALUE))))
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setLayout(new java.awt.CardLayout());

        offRepo.setBackground(new java.awt.Color(255, 255, 255));

        jButton10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/clear_25px.png"))); // NOI18N
        jButton10.setText("Clear");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jrep1.setEditable(false);
        jrep1.setColumns(20);
        jrep1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jrep1.setRows(5);
        jScrollPane5.setViewportView(jrep1);

        jLabel42.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel42.setText("Officer's ID:");

        jButton11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/query_30px.png"))); // NOI18N
        jButton11.setText("Query");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jButton12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Print_30px.png"))); // NOI18N
        jButton12.setText("Print");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select..." }));

        javax.swing.GroupLayout offRepoLayout = new javax.swing.GroupLayout(offRepo);
        offRepo.setLayout(offRepoLayout);
        offRepoLayout.setHorizontalGroup(
            offRepoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(offRepoLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel42)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(offRepoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(offRepoLayout.createSequentialGroup()
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 801, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(107, Short.MAX_VALUE))
        );
        offRepoLayout.setVerticalGroup(
            offRepoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(offRepoLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(offRepoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel11.add(offRepo, "card3");

        RRepor.setBackground(new java.awt.Color(255, 255, 255));

        jButton8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/clear_25px.png"))); // NOI18N
        jButton8.setText("Clear");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jrep.setEditable(false);
        jrep.setColumns(20);
        jrep.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jrep.setRows(5);
        jrep.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        jScrollPane4.setViewportView(jrep);

        jLabel41.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel41.setText("Officer's ID:");

        jButton9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/query_30px.png"))); // NOI18N
        jButton9.setText("Query");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Print_30px.png"))); // NOI18N
        jButton7.setText("Print");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select..." }));
        jComboBox1.setAlignmentX(8.0F);
        jComboBox1.setBorder(null);

        javax.swing.GroupLayout RReporLayout = new javax.swing.GroupLayout(RRepor);
        RRepor.setLayout(RReporLayout);
        RReporLayout.setHorizontalGroup(
            RReporLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RReporLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel41)
                .addGap(18, 18, 18)
                .addGroup(RReporLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RReporLayout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 801, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(99, Short.MAX_VALUE))
        );
        RReporLayout.setVerticalGroup(
            RReporLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RReporLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(RReporLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel41)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jPanel11.add(RRepor, "card2");

        javax.swing.GroupLayout queryPanLayout = new javax.swing.GroupLayout(queryPan);
        queryPan.setLayout(queryPanLayout);
        queryPanLayout.setHorizontalGroup(
            queryPanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        queryPanLayout.setVerticalGroup(
            queryPanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(queryPanLayout.createSequentialGroup()
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        home.add(queryPan, "card5");

        addreport.setBackground(new java.awt.Color(255, 255, 255));

        jPanel13.setBackground(new java.awt.Color(61, 178, 110));

        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Report Card_100px.png"))); // NOI18N

        jLabel44.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("Add Report");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel43)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel44)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel43)
                .addGap(0, 9, Short.MAX_VALUE))
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel44)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel45.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel45.setText("Officer's ID:");

        offId.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        sreport.setColumns(20);
        sreport.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        sreport.setRows(5);
        jScrollPane6.setViewportView(sreport);

        jLabel46.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel46.setText("Full Name:");

        fullName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        fullName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fullNameActionPerformed(evt);
            }
        });

        jLabel47.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel47.setText("Report:");

        jLabel48.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel48.setText("Date:");

        jButton13.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Add File_25px.png"))); // NOI18N
        jButton13.setText("Add Report");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jButton14.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/clear_25px.png"))); // NOI18N
        jButton14.setText("Clear");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jButton15.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Update_25px.png"))); // NOI18N
        jButton15.setText("Update");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout addreportLayout = new javax.swing.GroupLayout(addreport);
        addreport.setLayout(addreportLayout);
        addreportLayout.setHorizontalGroup(
            addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(addreportLayout.createSequentialGroup()
                .addGap(175, 175, 175)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel45)
                    .addComponent(jLabel46)
                    .addComponent(jLabel47)
                    .addComponent(jLabel48))
                .addGap(56, 56, 56)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(addreportLayout.createSequentialGroup()
                        .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(rdate, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 417, Short.MAX_VALUE)
                        .addComponent(fullName, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(offId, javax.swing.GroupLayout.Alignment.LEADING)))
                .addGap(95, 195, Short.MAX_VALUE))
        );
        addreportLayout.setVerticalGroup(
            addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addreportLayout.createSequentialGroup()
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(offId)
                    .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(fullName)
                    .addComponent(jLabel46, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel48, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(rdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(addreportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        home.add(addreport, "card6");

        database.setBackground(new java.awt.Color(255, 255, 255));

        jPanel8.setBackground(new java.awt.Color(71, 130, 177));

        btn_offr.setBackground(new java.awt.Color(54, 99, 136));
        btn_offr.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        btn_offr.setForeground(new java.awt.Color(255, 255, 255));
        btn_offr.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_offr.setText("Officer Records");
        btn_offr.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_offr.setOpaque(true);
        btn_offr.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_offrMouseClicked(evt);
            }
        });

        btn_rr.setBackground(new java.awt.Color(71, 130, 177));
        btn_rr.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        btn_rr.setForeground(new java.awt.Color(255, 255, 255));
        btn_rr.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_rr.setText("Report Records");
        btn_rr.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_rr.setOpaque(true);
        btn_rr.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_rrMouseClicked(evt);
            }
        });

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Database");

        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ui/img/Database View_100px.png"))); // NOI18N

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel38)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_offr, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_rr, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel26)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel26)
                        .addGap(14, 14, 14)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_offr, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_rr, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jLabel38)
                        .addGap(0, 9, Short.MAX_VALUE))))
        );

        jPanel12.setBackground(new java.awt.Color(255, 102, 102));
        jPanel12.setLayout(new java.awt.CardLayout());

        offRecd.setBackground(new java.awt.Color(255, 255, 255));

        off_table.setForeground(new java.awt.Color(51, 51, 51));
        off_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "lastName", "firstName", "sex", "dob", "tel", "status", "SOO", "height", "rank", "department", "dateRecruited", "qualification", "remark", "image"
            }
        ));
        off_table.setGridColor(new java.awt.Color(255, 255, 255));
        off_table.setSelectionBackground(new java.awt.Color(71, 130, 177));
        jScrollPane1.setViewportView(off_table);
        if (off_table.getColumnModel().getColumnCount() > 0) {
            off_table.getColumnModel().getColumn(3).setPreferredWidth(30);
            off_table.getColumnModel().getColumn(8).setPreferredWidth(30);
        }

        javax.swing.GroupLayout offRecdLayout = new javax.swing.GroupLayout(offRecd);
        offRecd.setLayout(offRecdLayout);
        offRecdLayout.setHorizontalGroup(
            offRecdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1030, Short.MAX_VALUE)
        );
        offRecdLayout.setVerticalGroup(
            offRecdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, offRecdLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 441, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel12.add(offRecd, "card2");

        Rrecd.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane7.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane7.setBorder(null);
        jScrollPane7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "offId", "name", "date", "sreport"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setGridColor(new java.awt.Color(255, 255, 255));
        jTable1.setSelectionBackground(new java.awt.Color(71, 130, 177));
        jScrollPane7.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(50);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(50);
            jTable1.getColumnModel().getColumn(1).setMinWidth(80);
            jTable1.getColumnModel().getColumn(1).setMaxWidth(80);
            jTable1.getColumnModel().getColumn(2).setMinWidth(150);
            jTable1.getColumnModel().getColumn(2).setMaxWidth(150);
            jTable1.getColumnModel().getColumn(3).setMinWidth(80);
            jTable1.getColumnModel().getColumn(3).setMaxWidth(80);
        }

        javax.swing.GroupLayout RrecdLayout = new javax.swing.GroupLayout(Rrecd);
        Rrecd.setLayout(RrecdLayout);
        RrecdLayout.setHorizontalGroup(
            RrecdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 1030, Short.MAX_VALUE)
        );
        RrecdLayout.setVerticalGroup(
            RrecdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RrecdLayout.createSequentialGroup()
                .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 441, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel12.add(Rrecd, "card3");

        javax.swing.GroupLayout databaseLayout = new javax.swing.GroupLayout(database);
        database.setLayout(databaseLayout);
        databaseLayout.setHorizontalGroup(
            databaseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        databaseLayout.setVerticalGroup(
            databaseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(databaseLayout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        home.add(database, "card4");

        main.add(home);
        home.setBounds(178, 0, 1030, 590);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main, javax.swing.GroupLayout.DEFAULT_SIZE, 1208, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1208, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 590, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel16MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel16MouseClicked
        home.removeAll();
        home.add(dashboard);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jLabel16MouseClicked

    private void jLabel16MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel16MouseDragged
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel16MouseDragged

    private void btn_addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addActionPerformed
        
        try {
            addBtn();
        } catch (FileNotFoundException ex) {
            System.out.println("Error in  adding");
        } catch (SQLException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }//GEN-LAST:event_btn_addActionPerformed

    private void jRadioButton_maleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_maleActionPerformed
        gender ="Male";
        jRadioButton_male.setSelected(true);
        jRadioButton_female.setSelected(false);
    }//GEN-LAST:event_jRadioButton_maleActionPerformed

    private void jRadioButton_femaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_femaleActionPerformed
        gender ="Female";
        jRadioButton_male.setSelected(false);
        jRadioButton_female.setSelected(true);
    }//GEN-LAST:event_jRadioButton_femaleActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        try {
            updateBtn();
        } catch (SQLException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
         
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        clear();

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
         
            if(!txt_id.getText().equals("")){
               int p = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete record?","Delete",JOptionPane.YES_NO_OPTION);
        if(p==0){
            try{
            String sql ="DELETE FROM `sms_user` WHERE `sms_user`.`id` =?";
            
            pst=conn.prepareStatement(sql);
            pst.setString(1, txt_id.getText());
            pst.execute();
            clear();
            
            DefaultTableModel model =(DefaultTableModel) off_tb.getModel();
             DefaultTableModel model1 =(DefaultTableModel) off_table.getModel();
            model1.setRowCount(0);
            model.setRowCount(0);
            displayToTable();
            
            JOptionPane.showMessageDialog(this, "Record Deleted");
            }catch(SQLException f){
                System.out.println(f);
            }
        }
            }else{
            JOptionPane.showMessageDialog(null, "Record Not Deleted : No Id To Delete");
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jstatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jstatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jstatusActionPerformed

    private void jdeptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdeptActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jdeptActionPerformed

    private void jqualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jqualActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jqualActionPerformed

    private void jrankActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrankActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrankActionPerformed

    private void jLabel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel15MouseClicked

        home.removeAll();
        home.add(database);
        home.validate();
        home.repaint();
        
    }//GEN-LAST:event_jLabel15MouseClicked

    private void jLabel20MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MouseClicked

        home.removeAll();
        home.add(database);
        home.validate();
        home.repaint();
        
    }//GEN-LAST:event_jLabel20MouseClicked

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
        home.removeAll();
        home.add(database);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jPanel6MouseClicked

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        home.removeAll();
        home.add(record);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jPanel2MouseClicked

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        home.removeAll();
        home.add(record);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jLabel12MouseClicked

    private void jLabel17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MouseClicked
        home.removeAll();
        home.add(record);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jLabel17MouseClicked

    private void btn_offrMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_offrMouseClicked
        setLblColor(btn_offr);
        resetLblColor(btn_rr);
        jPanel12.removeAll();
        jPanel12.add(offRecd);
        jPanel12.validate();
        jPanel12.repaint();
        
    }//GEN-LAST:event_btn_offrMouseClicked

    private void btn_rrMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_rrMouseClicked

        setLblColor(btn_rr);
        resetLblColor(btn_offr);
        jPanel12.removeAll();
        jPanel12.add(Rrecd);
        jPanel12.validate();
        jPanel12.repaint();
    }//GEN-LAST:event_btn_rrMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        
        JFileChooser file = new JFileChooser();
        file.setCurrentDirectory(new File(System.getProperty("user.home")));
        FileNameExtensionFilter filter = new FileNameExtensionFilter("*.images", "jpg","png");
        file.addChoosableFileFilter(filter);
        int result = file.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION)
        {
            lbl_image.setIcon(null);
            File selectedFile = file.getSelectedFile();
            path = selectedFile.getAbsolutePath();
            lbl_image.setIcon(ResizeImage(path, null));
            ImgPath = path;
            
            try {
            File image = new File(path);
            FileInputStream fis = new FileInputStream (image);
            ByteArrayOutputStream bos= new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            for(int readNum; (readNum=fis.read(buf))!=-1; ){
                bos.write(buf,0,readNum);
            }
            photo=bos.toByteArray();
        }

        catch(IOException e){
            JOptionPane.showMessageDialog(null,e);

        }
        }
        else{
            System.out.println("No File Selected");
        }
    }//GEN-LAST:event_jButton1MouseClicked

    private void jLabel23MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel23MouseClicked
       int a = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?","NPF", JOptionPane.YES_NO_OPTION);
        if(a==0){
           try {
               login lg=new login();
               dispose();
               lg.setVisible(true);
           } catch (Exception ex) {
               Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
           }
        }
    }//GEN-LAST:event_jLabel23MouseClicked

    private void sidebarMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sidebarMouseDragged
            
        int x=evt.getXOnScreen();
        int y=evt.getYOnScreen();
        this.setLocation(x-xx,y-xy);
        
    }//GEN-LAST:event_sidebarMouseDragged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void off_tbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_off_tbMouseClicked

          int index = off_tb.getSelectedRow();
          showItem(index);
        
    }//GEN-LAST:event_off_tbMouseClicked

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed

        
        jrep.setLineWrap(true);
        jrep.setWrapStyleWord(true);
        if(jComboBox1.getSelectedItem().toString().equals("Select...")){
            JOptionPane.showMessageDialog(this, "Select an Officer's ID","NPF",JOptionPane.WARNING_MESSAGE);
        }else{
        
        try {
            System.out.println(jComboBox1.getSelectedItem());
            String query="SELECT * FROM `sms_report`   WHERE `sms_report`.`offId` = ?";
            // create the java statement
           pst = conn.prepareStatement(query);
           pst.setString(1, jComboBox1.getSelectedItem().toString());
           

             // execute the query, and get a java resultset
             rs = pst.executeQuery();

            // iterate through the java resultset
            while (rs.next())
            {
             //   String id = rs.getString("id");
                String name = rs.getString("name");
                Date date = rs.getDate("date");
                String sreport1 = rs.getString("sreport");

                String set="\t \tNIGERIA POLICE FORCE\n"
                        +"\t \t      Officer's Report\n"+"\n"
                        +"  Officer's Name :    " + name +"\n"
                        +"  Date:                     " + date   +"\n"
                        +"  Report:                  " + sreport1
                        
                        ;

                jrep.setText(set);

            }
            pst.close();
        } catch (SQLException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
 
        
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        try {
            jrep.print();
        } catch (PrinterException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed

        jrep1.setLineWrap(true);
        jrep1.setWrapStyleWord(true);
        if (jComboBox2.getSelectedItem().toString().equals("Select...")){
            
            JOptionPane.showMessageDialog(this, "Select an Officer's ID","NPF",JOptionPane.WARNING_MESSAGE);
        }else{
         try {
            System.out.println(jComboBox1.getSelectedItem());
            String query="SELECT * FROM `sms_user`   WHERE `sms_user`.`id` = ?";
            // create the java statement
            pst = conn.prepareStatement(query);
            pst.setString(1, jComboBox2.getSelectedItem().toString());
            // execute the query, and get a java resultset
            rs = pst.executeQuery();

            // iterate through the java resultset
            while (rs.next())
            {
              String d=rs.getString("id");
                String d1=rs.getString("lastName");
                String d2=rs.getString("firstName");
                String d3=rs.getString("sex");
                String d4=rs.getString("dob");
                String d5=rs.getString("tel");
                String d6=rs.getString("status");
                String d7=rs.getString("stateOfOrigin");
                String d8=rs.getString("height");
                String d9=rs.getString("rank");
                String d10=rs.getString("department");
                String d11=rs.getString("dateRecruited");
                String d12=rs.getString("qualification");
                String d13=rs.getString("remark");

                String set="\t \t NIGERIA POLICE FORCE\n"
                        +"\t \t     Personal Information\n"+"\n"
                        +" Officer's ID :           " + d +"\n"
                        +" Name :                   " + d1 +" "+ d2 +"\n"
                        +" Sex:                        " + d3 +"\n"
                        +" DOB:                      " + d4 +"\n"
                        +" Tel :                        " + d5 +"\n"
                        +" Status :                   " + d6 +"\n"
                        +" State of Origin :      " + d7 +"\n"
                        +" Height :                   " + d8 +"\n"
                        +" Rank :                      " + d9 +"\n"
                        +" Department :           " + d10 +"\n"
                        +" Date Recruited :       " + d11 +"\n"
                        +" Qualification :          " + d12 +"\n"
                        +" Remark :                  " + d13 +"\n"
                        
                        
                        ;

                jrep1.setText(set);

            }
            pst.close();
        } catch (SQLException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
        }

       
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        try {
            jrep1.print();
        } catch (PrinterException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton12ActionPerformed

    private void btn_offr1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_offr1MouseClicked

        setLblColorq(btn_offr1);
        resetLblColorq(btn_rr1);
        
        jPanel11.removeAll();
        jPanel11.add(offRepo);
        jPanel11.validate();
        jPanel11.repaint();
        
        
    }//GEN-LAST:event_btn_offr1MouseClicked

    private void btn_rr1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_rr1MouseClicked

        setLblColorq(btn_rr1);
        resetLblColorq(btn_offr1);
        
        jPanel11.removeAll();
        jPanel11.add(RRepor);
        jPanel11.validate();
        jPanel11.repaint();
    }//GEN-LAST:event_btn_rr1MouseClicked

    private void jLabel13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel13MouseClicked
         home.removeAll();
         home.add(queryPan);
         home.validate();
         home.repaint();
         
    }//GEN-LAST:event_jLabel13MouseClicked

    private void jLabel18MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MouseClicked
        home.removeAll();
        home.add(addreport);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jLabel18MouseClicked

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
        
        home.removeAll();
        home.add(addreport);
        home.validate();
        home.repaint();
    }//GEN-LAST:event_jLabel14MouseClicked

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
         home.removeAll();
         home.add(addreport);
         home.validate();
         home.repaint();
    }//GEN-LAST:event_jPanel4MouseClicked

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
      
         home.removeAll();
         home.add(queryPan);
         home.validate();
         home.repaint();
    }//GEN-LAST:event_jPanel5MouseClicked

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                

        try {  
            conn=getConnection();
            String query = "INSERT INTO `sms_report` (`id`, `offId`, `name`, `date`, `sreport`) VALUES (?, ?, ?, ?, ?);";
            pst = conn.prepareStatement(query);
              
             
            pst.setString(1, null);
            pst.setString(2, offId.getText());
            pst.setString(3, fullName.getText());
            
            String addDate =sdf.format(rdate.getDate());
            pst.setString(4, addDate);

            pst.setString(5, sreport.getText());
            
            pst.execute();
            
            JOptionPane.showMessageDialog(this , "Report Added to Database");
            
             DefaultTableModel model =(DefaultTableModel) jTable1.getModel();
             model.setRowCount(0);
             displayToTableR();
            
        } catch (SQLException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                pst.close();
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed

        
        try {
            conn=getConnection();
        String query =  "UPDATE `sms_report` SET `offId` = ?, `name` = ?, `date` =?, `sreport` = ? WHERE `sms_report`.`offId` = ?";
         
        pst=conn.prepareStatement(query);
            
            SimpleDateFormat  sdf=  new  SimpleDateFormat("yyyy-MM-dd");
            
              pst.setString(1, offId.getText());
              
              pst.setString(2, fullName.getText());
            
            String addDate =sdf.format(rdate.getDate());
            pst.setString(3, addDate);
            
            pst.setString(4, sreport.getText());
            
            
            pst.setString(5, offId.getText());
            
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(this , "Report Updated");
            
             DefaultTableModel model =(DefaultTableModel) jTable1.getModel();
             model.setRowCount(0);
             displayToTableR();
            
        } catch (SQLException ex) {
            System.out.println("Could'nt  Update Report ");
        }finally{
            try {
                pst.close();
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        offId.setText("");
        fullName.setText("");
        rdate.setCalendar(null);
        sreport.setText("");
      
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed

        jrep.setText("");
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
       
        jrep1.setText("");
    }//GEN-LAST:event_jButton10ActionPerformed

    private void fullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fullNameActionPerformed

    private void btn_nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextActionPerformed

         pos++;
       
        if(pos >= getUsersList().size())
        {
            pos = getUsersList().size()-1;
        }
         System.out.println(getUsersList().size() + "  "+pos);
        showItem(pos);
        
    }//GEN-LAST:event_btn_nextActionPerformed

    private void btn_prevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_prevActionPerformed

         pos--;
       
        if(pos < 0)
        {
            pos = 0;
        }
       
        showItem(pos);
        
    }//GEN-LAST:event_btn_prevActionPerformed

    private void sidebarMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sidebarMousePressed

        setOpacity((float) 0.8);
        xx=evt.getX();
        xy=evt.getY();
    }//GEN-LAST:event_sidebarMousePressed

    private void sidebarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sidebarMouseReleased

        setOpacity((float ) 1.0);
    }//GEN-LAST:event_sidebarMouseReleased

    private void jLabel11MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseEntered
        setBackground(Color.GRAY);
    }//GEN-LAST:event_jLabel11MouseEntered

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])  {
       
        try {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ClassNotFoundException | UnsupportedLookAndFeelException ex) {
                Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            
            /* Create and display the form */
            java.awt.EventQueue.invokeLater(() -> {
                new policeManagement().setVisible(true);
            });
        } catch (InstantiationException | IllegalAccessException ex ) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel RRepor;
    private javax.swing.JPanel Rrecd;
    private javax.swing.JPanel addreport;
    private javax.swing.JButton btn_add;
    private javax.swing.JButton btn_next;
    private javax.swing.JLabel btn_offr;
    private javax.swing.JLabel btn_offr1;
    private javax.swing.JButton btn_prev;
    private javax.swing.JLabel btn_rr;
    private javax.swing.JLabel btn_rr1;
    private javax.swing.JPanel dashboard;
    private javax.swing.JPanel database;
    private javax.swing.JTextField fullName;
    private javax.swing.JPanel home;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JRadioButton jRadioButton_female;
    private javax.swing.JRadioButton jRadioButton_male;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> jdept;
    private com.toedter.calendar.JDateChooser jdob;
    private com.toedter.calendar.JDateChooser jdr;
    private javax.swing.JComboBox<String> jqual;
    private javax.swing.JComboBox<String> jrank;
    private javax.swing.JTextArea jrem;
    private javax.swing.JTextArea jrep;
    private javax.swing.JTextArea jrep1;
    private javax.swing.JComboBox<String> jsoo;
    private javax.swing.JComboBox<String> jstatus;
    private javax.swing.JLabel lbl_id;
    private javax.swing.JLabel lbl_image;
    private javax.swing.JPanel main;
    private javax.swing.JLabel npft;
    private javax.swing.JTextField offId;
    private javax.swing.JPanel offRecd;
    private javax.swing.JPanel offRepo;
    private javax.swing.JTable off_table;
    private javax.swing.JTable off_tb;
    private javax.swing.JPanel queryPan;
    private com.toedter.calendar.JDateChooser rdate;
    private javax.swing.JPanel record;
    private javax.swing.JPanel sidebar;
    private javax.swing.JTextArea sreport;
    private javax.swing.JTextField txt_fname;
    private javax.swing.JTextField txt_height;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_lname;
    private javax.swing.JTextField txt_tel;
    // End of variables declaration//GEN-END:variables

        private void setIcon() {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("img/Nig police.png")));
        }

      private Connection getConnection()
      {
          try{
          //DataBase Connection
         Class.forName("com.mysql.cj.jdbc.Driver");
         String db_url;
         db_url = "jdbc:mysql://localhost/sms";
         conn = DriverManager.getConnection(db_url, "root", "centre4UNG");
         
          }catch(ClassNotFoundException | SQLException ex){
               JOptionPane.showMessageDialog(null, "No Connection To Database Made.");
               System.exit(0);
              
          }
        return conn ;
    }

    private void clear() {
        
        txt_id.setText("");
        txt_lname.setText("");
        txt_fname.setText("");
        jdob.setCalendar(null);
        txt_tel.setText("");
        jstatus.setSelectedIndex(0);
        jsoo.setSelectedIndex(0);
        txt_height.setText("");
        jrank.setSelectedIndex(0);
        jdept.setSelectedIndex(0);
        jdr.setCalendar(null);
        jRadioButton_female.setSelected(false);
        jRadioButton_male.setSelected(false);
        jqual.setSelectedIndex(0);
        jrem.setText("");
       lbl_image.setIcon(ResizeImage("C:\\Users\\DELL\\Documents\\NetBeans\\loginUi\\src\\ui\\img\\pic.png", null));
    }

    public void setLblColor(JLabel lbl)
    {
        lbl.setBackground(new Color (54,99,136));
    }
    
    public void resetLblColor(JLabel lbl)
    {
        lbl.setBackground(new Color (71,130,177));
    }
    
    
    public final void displayToTable()  {
        
        DefaultTableModel model=(DefaultTableModel)off_table.getModel();
        DefaultTableModel model1=(DefaultTableModel)off_tb.getModel();
            try (
                    Statement stmt = conn.createStatement()){
                String query="Select * from sms_user";
            
                    rs = stmt.executeQuery(query);
            while(rs.next()){
                 String d=rs.getString("id");
                String d1=rs.getString("lastName");
                String d2=rs.getString("firstName");
                String d3=rs.getString("sex");
                String d4=rs.getString("dob");
                String d5=rs.getString("tel");
                String d6=rs.getString("status");
                String d7=rs.getString("stateOfOrigin");
                String d8=rs.getString("height");
                String d9=rs.getString("rank");
                String d10=rs.getString("department");
                String d11=rs.getString("dateRecruited");
                String d12=rs.getString("qualification");
                String d13=rs.getString("remark");
                
                 byte[] img = rs.getBytes("Image");
//                ImageIcon  g=  ImageIcon(img);
             //   String d14=rs.getString("image");
                
                model.addRow(new Object[]{d,d1,d2,d3,d4,d5,d6,d7,d8,d9,d10,d11,d12,d13,img});
                model1.addRow(new Object[]{d,d1,d2,d3,d4,d5,d6,d7,d8,d9,d10,d11,d12,d13,img});
            
            //rs.close();
        }
	}catch(SQLException e){
		JOptionPane.showMessageDialog(null,e);
	}
    }
    
     public final void displayToTableR()  {
        
        DefaultTableModel model=(DefaultTableModel)jTable1.getModel();
        
            try (
                    Statement stmt = conn.createStatement()){
                String query="Select * from sms_report";          
                    rs = stmt.executeQuery(query);
            while(rs.next()){
                 String d=rs.getString("id");
                String d1=rs.getString("offId");
                String d2=rs.getString("name");
                String d3=rs.getString("date");
                String d4=rs.getString("sreport");
                
                model.addRow(new Object[]{d,d1,d2,d3,d4,});
               
         
        }
	}catch(SQLException e){
		JOptionPane.showMessageDialog(null,e);
	}
    }
    
    private ArrayList<User> getUsersList(){
       ArrayList<User> userList = new ArrayList<>();
       
       String query="SELECT * FROM `sms_user`";
       Statement st;
       
       try {
           st=conn.createStatement();
           rs=st.executeQuery(query);
           
           User user;
           while(rs.next()){
               user =new User(rs.getString("id"),rs.getString("lastName"),rs.getString("firstName"),rs.getString("sex"),rs.getString("dob"),rs.getString("tel"),rs.getString("status"),rs.getString("stateOfOrigin"),rs.getString("height"),rs.getString("rank"),rs.getString("department"),rs.getString("dateRecruited"),rs.getString("qualification"),rs.getString("remark"),rs.getBytes("image"));
               userList.add(user);
           }
           
       } catch (SQLException e) {
       }
    return userList;
   }  

public void executeSQLQuery(String query, String message){
       
       Statement st;
       try{
	st = conn.createStatement();
		if((st.executeUpdate(query))==1){
                    
                        DefaultTableModel model =(DefaultTableModel) off_tb.getModel();
                        model.setRowCount(0);
                        displayToTable();
                        JOptionPane.showMessageDialog(this,"Data "+message+" Successful");
                        
			}else{
				JOptionPane.showMessageDialog(this,"Data Not "+message);
			}
		}catch(HeadlessException | SQLException e){
                                            System.out.println(e);
		}
   }


 public ImageIcon ResizeImage(String imagePath, byte [] pic)
    {
        ImageIcon myImage = null;
        
        if(imagePath != null)
        {
            myImage = new ImageIcon(imagePath);
        }else{
            myImage = new ImageIcon(pic);
        }
        
        Image img = myImage.getImage();
        Image img2 = img.getScaledInstance(lbl_image.getWidth(), lbl_image.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(img2);
        return image;
        
    }
 
 
 public boolean checkInput(){
        return !(txt_id.getText() == null
                || txt_lname.getText() == null
                || txt_fname.getText() == null
                || jdob.getDate()== null
                || txt_tel.getText()== null
                || jstatus.getSelectedItem().equals("Select...")
                || jsoo.getSelectedItem().equals("Select...")
                || gender==null
                || txt_height.getText()==null
                || jrank.getSelectedItem().equals("Select...")
                || jdept.getSelectedItem().equals("Select...")
                || jdr.getDate() == null
                || jqual.getSelectedItem().equals("Select...")
                || jrem.getText()== null);
 }
 
 public void addBtn() throws FileNotFoundException, FileNotFoundException, SQLException{
           
     if(checkInput() && ImgPath != null ) {
        
        
        int p = JOptionPane.showConfirmDialog(null, "Are you sure you want to add record?","Add Record",JOptionPane.YES_NO_OPTION);
        if(p==0){
            
            try {
                
            conn=getConnection();
            
            String query="INSERT INTO sms_user ("
                    +"id,"
                    +"lastName,"
                    +"firstName,"
                    +"sex,"
                    +"dob,"
                    +"tel,"
                    +"status,"
                    +"stateOfOrigin,"
                    +"height,"
                    +"rank,"
                    +"department,"
                    +"dateRecruited, "
                    +"qualification,"
                    +"remark,"
                    +"image) VALUES ("
                    +"?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            
             pst=conn.prepareStatement(query);
             
             SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
             String addDob=sdf.format(jdob.getDate());
             String addDr=sdf.format(jdr.getDate());
             InputStream img = new FileInputStream(new File(ImgPath) );
      
            pst.setString(1, txt_id.getText());
            pst.setString(2, txt_lname.getText());
            pst.setString(3, txt_fname.getText());
            pst.setString(4, gender);
            pst.setString(5, addDob);
            pst.setString(6, (txt_tel.getText()));
            pst.setString(7, jstatus.getSelectedItem().toString());
            pst.setString(8, jsoo.getSelectedItem().toString());
            pst.setString(9, txt_height.getText());
            pst.setString(10, jrank.getSelectedItem().toString());
            pst.setString(11, jdept.getSelectedItem().toString());
            pst.setString(12, addDr);
            pst.setString(13, jqual.getSelectedItem().toString());
            pst.setString(14, jrem.getText()); 
            pst.setBlob(15, img);     
            pst.execute();
            JOptionPane.showMessageDialog(this, "Data Inserted  Successfully");
            
             DefaultTableModel model =(DefaultTableModel) off_tb.getModel();
              DefaultTableModel model1 =(DefaultTableModel) off_table.getModel();
              model1.setRowCount(0);
             model.setRowCount(0);
             displayToTable();
            
            } catch (FileNotFoundException | NumberFormatException | SQLException e) {
                System.out.println(e);
            }finally{
                pst.close();
                conn.close();
            }
        }
        
        }else{
            JOptionPane.showMessageDialog(this, "One Or More Field Are Empty ");
        }
    

 }
 
 
 public void updateBtn() throws SQLException{
      
          if(checkInput() && txt_id.getText() != null)
        {
           
            // update without image
            if(ImgPath == null)
            {
         
        int p = JOptionPane.showConfirmDialog(null, "Are you sure you want to Update record?","Update Record",JOptionPane.YES_NO_OPTION);
        if(p==0){
            
            try {
                
            conn=getConnection();
            
                     String query ="UPDATE `sms_user` SET `lastName` = ?, `firstName` = ? , `sex` = ? ,`dob` = ?, `tel` = ? , `status` = ? , `stateOfOrigin` = ? , `height` = ?, `rank` = ?, `department` = ?, `dateRecruited` = ?, `qualification` = ?, `remark` = ?  WHERE `id` =?";
            
             pst=conn.prepareStatement(query);
             
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            pst.setString(1, txt_lname.getText());
            pst.setString(2, txt_fname.getText());
            pst.setString(3, gender);
            
           
            String addDob=sdf.format(jdob.getDate());
            pst.setString(4, addDob);
            
            
            pst.setString(5, (txt_tel.getText()));
            pst.setString(6, jstatus.getSelectedItem().toString());
            pst.setString(7, jsoo.getSelectedItem().toString());
            pst.setString(8, txt_height.getText());
            pst.setString(9, jrank.getSelectedItem().toString());
            pst.setString(10, jdept.getSelectedItem().toString());
            
            String addDr=sdf.format(jdr.getDate());
            pst.setString(11, addDr);
            
            pst.setString(12, jqual.getSelectedItem().toString());
            pst.setString(13, jrem.getText());
            pst.setString(14,txt_id.getText());
                    
                    
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Update Successful");
            
            DefaultTableModel model =(DefaultTableModel) off_tb.getModel();
             DefaultTableModel model1 =(DefaultTableModel) off_table.getModel();
              model1.setRowCount(0);
            model.setRowCount(0);
            displayToTable();
            } catch (NumberFormatException | SQLException e) {
                System.out.println(e);
            }
        }
            }else{
                    try {
                
            conn=getConnection();
            
                     String query ="UPDATE `sms_user` SET `lastName` = ?, `firstName` = ? , `sex` = ? ,`dob` = ?, `tel` = ? , `status` = ? , `stateOfOrigin` = ? , `height` = ?, `rank` = ?, `department` = ?, `dateRecruited` = ?, `qualification` = ?, `remark` = ? , `image` = ? WHERE `id` =?";
            
             pst=conn.prepareStatement(query);
             
             SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
             
      
            //pst.setString(1, txt_id.getText());
            pst.setString(1, txt_lname.getText());
            pst.setString(2, txt_fname.getText());
            pst.setString(3, gender);
            
           
            String addDob=sdf.format(jdob.getDate());
            pst.setString(4, addDob);
            
            
            pst.setString(5, (txt_tel.getText()));
            pst.setString(6, jstatus.getSelectedItem().toString());
            pst.setString(7, jsoo.getSelectedItem().toString());
            pst.setString(8, txt_height.getText());
            pst.setString(9, jrank.getSelectedItem().toString());
            pst.setString(10, jdept.getSelectedItem().toString());
            
            String addDr=sdf.format(jdr.getDate());
            pst.setString(11, addDr);
            
            pst.setString(12, jqual.getSelectedItem().toString());
            pst.setString(13, jrem.getText());
            
            InputStream img = new FileInputStream(new File(ImgPath) );
            pst.setBlob(14, img);
            
            pst.setString(15,txt_id.getText());
                    
                    
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Update Successful");
            
            DefaultTableModel model =(DefaultTableModel) off_tb.getModel();
             DefaultTableModel model1 =(DefaultTableModel) off_table.getModel();
              model1.setRowCount(0);
            model.setRowCount(0);
            displayToTable();
            }   catch (SQLException | FileNotFoundException ex) {
                    Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
                }finally{
                        pst.close();
                        conn.close();
                    }
            
         }
        }
     
 }
 
 public void setLblColorq(JLabel lbl)
    {
        lbl.setBackground(new Color (29,49,63));
    }
    
    public void resetLblColorq(JLabel lbl)
    {
        lbl.setBackground(new Color (25,34,55));
    }
    
    
    
    public  void setRepQuery(){
        try{
        String sql = "SELECT offId FROM sms_report ";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            while(rs.next())
            {
                String joffId = rs.getString("offId");
                jComboBox1.addItem(joffId);
            }
        }catch(SQLException r){
            System.out.println("setQuery Error");
    }
    }
    
    public  void setOffQuery(){
        try{
        String sql = "SELECT id FROM sms_user ";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            while(rs.next())
            {
                String joffId = rs.getString("id");
                jComboBox2.addItem(joffId);
            }
        }catch(SQLException r){
            System.out.println("setOffQuery Error");
    }
    }
    
    public void showItem(int index){
        
                //Display Selected item in jtextf
                
                TableModel model =off_tb.getModel();
                txt_id.setText(getUsersList().get(index).getId());
                txt_lname.setText(getUsersList().get(index).getLastName());
                txt_fname.setText(getUsersList().get(index).getFirstName());
         if(getUsersList().get(index).getSex().equals("Male")){
                jRadioButton_male.setSelected(true);
                jRadioButton_female.setSelected(false);
        }else{
             jRadioButton_male.setSelected(false);
            jRadioButton_female.setSelected(true);
}
                 try{
                   
                    
                    java.util.Date   addDate =  new SimpleDateFormat("yyyy-MM-dd").parse((String)getUsersList().get(index).getDob());
                     jdob.setDate(addDate);
                 }catch(ParseException e){
                 }
                 
                 
                txt_tel.setText(getUsersList().get(index).getTel());

               
                   jstatus.setSelectedItem(getUsersList().get(index).getStatus());
                   
                 jsoo.setSelectedItem(getUsersList().get(index).getStateOfOrigin());
                
                txt_height.setText(getUsersList().get(index).getHeight());
                
                jrank.setSelectedItem(getUsersList().get(index).getRank());
                
                jdept.setSelectedItem(getUsersList().get(index).getDepartment());
              
           
        try {
                  
                    java.util.Date addDate1 = new SimpleDateFormat("yyyy-MM-dd").parse((String)getUsersList().get(index).getDateRecruited());
              jdr.setDate(addDate1);
        } catch (ParseException ex) {
            Logger.getLogger(policeManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
                   
                jqual.setSelectedItem(getUsersList().get(index).getQualification());
                
                jrem.setText(getUsersList().get(index).getRemark());
                
                  lbl_image.setIcon(ResizeImage(null, getUsersList().get(index).getImage()));
    }
    

 }
 
 
 
 

