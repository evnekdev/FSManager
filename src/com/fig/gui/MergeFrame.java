/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import macro.FactSageManager;
import macro.FigureFile;
import com.GraphicsScaler;
import com.fig.FigureMerger;
//import com.fig.gui.HelpFrame;
//import com.fig.Substitution;
import com.fig.Substitution;
import java.awt.BorderLayout;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.FileSystem;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author evnek
 */
public class MergeFrame extends JFrame {

    public static final int FRAME_WIDTH = 800;
    public static final int FRAME_HEIGHT = 500;
    public static final String FRAME_TITLE = "*.FIG Merge Manager";

    private final JPanel panelTools, panelView, panelTable;
    private JScrollPane scrollView;
    private final JTable tableView;
    private final MaskPanel maskPanel;
    private final ActionPanel actionPanel;

    private final FigureMergerWithGUI merger;
    private final FactSageManager manager;
    private final JFileChooser chooser;

    public MergeFrame(FactSageManager manager) {
        super();
        this.manager = manager;
        this.setTitle(MergeFrame.FRAME_TITLE);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        this.setSize(new Dimension(MergeFrame.FRAME_WIDTH, MergeFrame.FRAME_HEIGHT));
        this.setResizable(true);
//        this.setLayout(new GridLayout(1, 3));
        this.setLayout(new BorderLayout());
//        this.setLocationRelativeTo(null);
        this.chooser = new JFileChooser();
//chooser.setCurrentDirectory(merger.getFileChooseDir());
        merger = new FigureMergerWithGUI(this);
//        tableView = new JTable(new DefaultTableModel());
        tableView = new SubstitutionTable(merger);
        panelTable = new JPanel();
        panelTable.setLayout(new BorderLayout());
//        panelTable.add(tableView.getTableHeader(), BorderLayout.NORTH);        
//        panelTable.add(tableView, BorderLayout.CENTER);
//        System.out.println("tableView.getPreferredSize() : " + tableView.getPreferredSize());
//        tableView = new JTable();
//        SubstitutionTableModel tableModel = new SubstitutionTableModel(merger);
//        SubstitutionCellRenderer renderer = new SubstitutionCellRenderer(merger);
//        tableView.setModel(tableModel);
//        merger.setTableModel(tableModel);
//        tableView.setDefaultRenderer(Object.class, renderer);
//        System.out.println(tableView.getColumnModel().getColumn(1).getHeaderRenderer());
//        scrollView = new JScrollPane(panelTable, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollView = new JScrollPane(tableView, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
//        tableView.getColumnModel().getColumn(0).setMinWidth(800);
//        tableView.getColumnModel().getColumn(1).setMinWidth(800);
//tableView.setPreferredSize(new Dimension(300, 300));
//        System.out.println(tableView.getColumnModel().getColumn(1).getMinWidth());
//        scrollView.setPreferredSize(new Dimension(300, 100));
        maskPanel = new MaskPanel();
        actionPanel = new ActionPanel();

        panelTools = new JPanel();
        panelTools.setLayout(new BorderLayout());
        panelTools.add(maskPanel, BorderLayout.WEST);
        panelTools.add(actionPanel, BorderLayout.EAST);

        panelView = new JPanel();
        panelView.setLayout(new BorderLayout());
//        panelView.add(panelTable);
        panelView.add(scrollView);
        this.getContentPane().add(panelTools, BorderLayout.NORTH);
        this.getContentPane().add(panelView, BorderLayout.CENTER);

        this.pack();
//        this.setMinimumSize(this.getPreferredSize());
//        GraphicsScaler.INSTANCE.scaleContainer(this);
        this.setVisible(true);
    }

//    @Override
//    public void setVisible(boolean visible){
//    if (visible){
////        System.out.println(this.getSize());        
//    GraphicsScaler.INSTANCE.scaleContainer(this);
//    GraphicsScaler.INSTANCE.scaleContainer(this.getContentPane());
////    System.out.println(this.getSize());
//    }
//    super.setVisible(visible);
//    }
    public FigureMerger getMerger() {
        System.out.println("getMerger: " + this.merger);
        return this.merger;
    }

//    public void setFiles(List<FigureFile> files) {
//        this.merger.addFiles(files);
////        System.out.println(this.tableView.getPreferredSize());
////        this.panelView.setPreferredSize(tableView.getPreferredScrollableViewportSize());
////        this.pack();
////        panelView.setPreferredSize(tableView.getPreferredSize());
//    }
    class MaskPanel extends JPanel {

        final String helpFileName = "help_java_regexp.pdf";
//        private File helpFile;
        final String buttonAddText = "+";
        final String buttonHelpText = "Help";
        final String buttonMinusText = "-";
        final String buttonAddToolTipText = "Add new mask";
        final String buttonMinusToolTipText = "Remove the current mask";
        final String buttonHelpToolTipText = null;
        final Dimension buttonAddSize = new Dimension(20, 20);
        final Dimension buttonMinusSize = new Dimension(20, 20);
        final Dimension buttonHelpSize = new Dimension(60, 26);
        final Dimension comboMaskSize = new Dimension(400, 26);
        final Dimension panelSize = new Dimension(600, 40);
//        final String checkSelectedText = "Only among selected";
        private final JButton buttonAdd, buttonMinus, buttonHelp;
        private final JComboBox comboMask;
//        private final JCheckBox checkSelected;
//        private final JPanel panelCenter;

        public MaskPanel() {
            super();
//            this.setLayout(new BorderLayout());
//System.out.println(this.getClass().getResource(""));
//helpFile = new File (this.getClass().getResource("").getFile() + "//" + this.helpFileName);

            ActionListener listener = new CustomActionListener();
            buttonAdd = new JButton();
            buttonAdd.setText(this.buttonAddText);
            buttonAdd.setToolTipText(buttonAddToolTipText);
            buttonAdd.addActionListener(listener);

            buttonMinus = new JButton();
            buttonMinus.setText(this.buttonMinusText);
            buttonMinus.setToolTipText(buttonMinusToolTipText);
            buttonMinus.addActionListener(listener);

            buttonHelp = new JButton();
            buttonHelp.setText(this.buttonHelpText);
            buttonHelp.setToolTipText(this.buttonHelpToolTipText);
            buttonHelp.addActionListener(listener);

//            comboMask = new JComboBox();
//            comboMask.setEditable(true);
//            comboMask.setEditor(new CustomListCellEditor());
//            comboMask.setRenderer(new CustomListCellRenderer());
            comboMask = new MaskComboBox();
//            comboMask = new JComboBox();

//            comboMask.setEditor(new CustomListCellEditor());
//            comboMask.setRenderer(new CustomListCellRenderer());
            merger.setComboBox(comboMask);
            comboMask.setPreferredSize(this.comboMaskSize);
//            comboMask.setMinimumSize(this.comboMaskSize);
            comboMask.addActionListener(listener);

//            checkSelected = new JCheckBox();
//            checkSelected.setSelected(true);
//            checkSelected.setText(this.checkSelectedText);
//            checkSelected.addActionListener(listener);
//            panelCenter = new JPanel();
            this.setPreferredSize(this.panelSize);
            this.setLayout(new FlowLayout(FlowLayout.LEFT));
            this.add(buttonAdd);
            this.add(buttonMinus);
            this.add(comboMask);
            this.add(buttonHelp);

//            panelSouth = new JPanel();
//            panelSouth.setLayout(new FlowLayout(FlowLayout.LEFT));
//            panelSouth.add(checkSelected);
//            this.add(panelCenter, BorderLayout.CENTER);
//            this.add(panelSouth, BorderLayout.SOUTH);
        }

        class CustomActionListener implements ActionListener {

//            private JFrame help;
            public CustomActionListener() {
//                System.out.println(helpFile);
//                help = new HelpFrame(MergeFrame.this);
            }

            @Override
            public void actionPerformed(ActionEvent event) {
                if (event.getSource() == buttonAdd) {
                    Substitution subs = new Substitution();
//                    MaskPanel.this.comboMask.insertItemAt(subs, 0);
//                    MaskPanel.this.comboMask.addItem(subs);
                    MergeFrame.this.merger.addSubstitution(subs);
                }
                if (event.getSource() == buttonMinus) {
                    int index = MaskPanel.this.comboMask.getSelectedIndex();
                    if (index == -1) {
                        return;
                    }
                    Substitution subs = (Substitution) MaskPanel.this.comboMask.getItemAt(index);
//                    MaskPanel.this.comboMask.removeItemAt(index);
                    MergeFrame.this.merger.removeSubstitution(subs);
                }

                if (event.getSource() == buttonHelp) {
//                    String command = "cmd.exe /c " + helpFileName;
//                    String command = helpFileName;
//                    System.out.println(command);

                    try {
                        Desktop.getDesktop().open(new File(helpFileName));
//                        Runtime.getRuntime().exec("cmd.exe /c " + helpFileName);
                    } catch (Exception exc) {
                        exc.printStackTrace(System.err);
                    }
//                    this.help.setVisible(true);
                }
//                if (event.getSource() == comboMask) {
////                    System.out.println("comboMask action event");
//                    MergeFrame.this.merger.refresh();
//                }
//                if (event.getSource() == checkSelected) {
//                }
            }
        }
    }

    class ActionPanel extends JPanel {

        final String buttonPerformText = "Perform";
        final String buttonLoadText = "Load";
        final String buttonSaveText = "Save";
        final String buttonPerformToolTipText = "Superimpose figure files";
        final String buttonLoadToolTipText = "Load masks from a file";
        final String buttonSaveToolTipText = "Save masks to a file";
        final Dimension buttonSize = new Dimension(84, 26);
        final Dimension panelSize = new Dimension(300, 40);
        private final JButton buttonPerform, buttonLoad, buttonSave;

        public ActionPanel() {
            super();
//            this.setLayout(new GridLayout(3, 1, 5, 5));
            this.setLayout(new FlowLayout(FlowLayout.LEFT));
            this.setPreferredSize(this.panelSize);

            buttonPerform = createButton(this.buttonSize, this.buttonPerformText, this.buttonPerformToolTipText);
            buttonLoad = createButton(this.buttonSize, this.buttonLoadText, this.buttonLoadToolTipText);
            buttonSave = createButton(this.buttonSize, this.buttonSaveText, this.buttonSaveToolTipText);

            this.add(buttonPerform);
            this.add(buttonLoad);
            this.add(buttonSave);

            ActionListener listener = new CustomActionListener();
            buttonPerform.addActionListener(listener);
            buttonLoad.addActionListener(listener);
            buttonSave.addActionListener(listener);
        }

        private JButton createButton(Dimension size, String text, String toolTipText) {
            JButton btn = new JButton();
            btn.setSize(size);
            btn.setPreferredSize(size);
            btn.setText(text);
            btn.setToolTipText(toolTipText);
            return btn;
        }

        class CustomActionListener implements ActionListener {

//            private JFileChooser chooser;
            public CustomActionListener() {
//                System.out.println(this.getClass().getResource("/").getFile());
                try {
//                    chooser = new JFileChooser(this.getClass().getResource("/").getFile());
                } catch (NullPointerException exc) {
//                    chooser = new JFileChooser();
                }
                FileFilter filter = new FileNameExtensionFilter("Substitution files", "xml", "XML");
                chooser.setFileFilter(filter);
            }

            @Override
            public void actionPerformed(ActionEvent event) {
                //chooser.setCurrentDirectory(null); // null is accepted
                System.out.println("CustomActionListener() : currentDirectory: " + merger.getFileChooseDir());
                chooser.setCurrentDirectory(merger.getFileChooseDir());
                if (event.getSource() == ActionPanel.this.buttonPerform) {
                    MergeFrame.this.manager.performFigureCalculation();
//                    MergeFrame.this.merger.mergeFiles();
                }
                if (event.getSource() == ActionPanel.this.buttonLoad) {
                    int res = chooser.showOpenDialog(null);
                    if (res == JFileChooser.APPROVE_OPTION) {
                        MergeFrame.this.merger.readSettings(chooser.getSelectedFile());
                    }
                }
                if (event.getSource() == ActionPanel.this.buttonSave) {
                    int res = chooser.showSaveDialog(null);
                    if (res == JFileChooser.APPROVE_OPTION) {
                        File selected = chooser.getSelectedFile();
                        if (!selected.getName().endsWith(".XML") && !selected.getName().endsWith(".xml")) {
                            selected = new File(selected.getPath() + ".XML");
                        }
                        MergeFrame.this.merger.writeSettings(selected, false);
//                        System.out.println(chooser.getSelectedFile());
                    }
                }
            }
        }
    }
}
