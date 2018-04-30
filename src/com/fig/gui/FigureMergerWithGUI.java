/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

//import com.fig.FigureMerger;
//import com.fig.Substitution;
import macro.FigureFile;
import com.fig.FigureMerger;
import com.fig.RegularExpression;
import com.fig.Substitution;
import com.fig.SubstitutionEvent;
import com.fig.SubstitutionListener;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.TableModelEvent;
import javax.swing.table.AbstractTableModel;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;

/**
 *
 * @author evnek
 */
public class FigureMergerWithGUI extends FigureMerger implements ActionListener, SubstitutionListener {

    private final Container parent;
    private SubstitutionTable table;
    private JComboBox combo;
    private AbstractTableModel model;

    public FigureMergerWithGUI(Container parent) {
        this.parent = parent;
        this.table = table;
    }

    public void setComboBox(JComboBox combo) {
        this.combo = combo;
        combo.addActionListener(this);
    }

    public void setTable(SubstitutionTable table) {
        this.table = table;
    }

    public void setTableModel(AbstractTableModel model) {
        this.model = model;
    }

    @Override
    public void addFile(FigureFile file) {
        super.addFile(file);
//    System.out.println("addFile() : table.getPreferredSize(): " + table.getPreferredSize());
        this.table.adjustColumns();
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
//    this.model.fireTableChanged(new TableModelEvent(this.model));
//    this.table.repaint();
//    this.parent.repaint();
    }

    @Override
    public void addFiles(List<FigureFile> files) {
        super.addFiles(files);
        this.table.adjustColumns();
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
//        this.model.fireTableChanged(new TableModelEvent(this.model));
//        this.table.repaint();
//        this.parent.repaint();

    }

    @Override
    public void removeFiles(List<FigureFile> files) {
        super.removeFiles(files);
        this.table.adjustColumns();
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
//        this.model.fireTableChanged(new TableModelEvent(this.model));
//        this.table.repaint();
//        this.parent.repaint();
    }

    @Override
    public void removeAllFiles() {
        super.removeAllFiles();
        this.table.adjustColumns();
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
//        this.model.fireTableChanged(new TableModelEvent(this.model));
//        this.table.repaint();
//        this.parent.repaint();
    }

    @Override
    public void addSubstitution(Substitution subs) {
        if (null != combo) {
            combo.insertItemAt(subs, 0);
        }

        super.addSubstitution(subs);
        subs.addSubstitutionListener(this);
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
    }

    @Override
    public void removeSubstitution(Substitution subs) {
        if (null != combo) {
            combo.removeItem(subs);
        }
        super.removeSubstitution(subs);
        subs.removeSubstitutionListener(this);
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
    }

    @Override
    public void removeAllSubstitutions() {
        if (null != combo) {
            combo.removeAllItems();
        }
        int nsubs = this.getNumberOfSubstitutions();
        for (int i = 0; i < nsubs; i++) {
            this.getSubstitution(i).removeSubstitutionListener(this);
        }
        super.removeAllSubstitutions();
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
//        update();
//        System.out.println(this.getClass() + ": " + "actionPerformed\r\n" + this.list);
//        System.out.println("--------------------------------------------------");
    }

    @Override
    public void substitutionChanged(SubstitutionEvent event) {
        this.model.fireTableDataChanged();
        this.model.fireTableStructureChanged();
    }

    @Override
    protected void processIncorrectFile(File configFile) {
        JOptionPane.showMessageDialog(this.parent, configFile + " does not have the appropriate format\r\n", "Settings load", JOptionPane.INFORMATION_MESSAGE);
    }
}
