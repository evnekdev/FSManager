/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import macro.FactSageManager;
import java.io.File;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/**
 *
 * @author evnek
 */
public class FactSageManagerWithSettings extends FactSageManager {

    private File propertyFile;

    public FactSageManagerWithSettings() {
//        this(new File("Settings.xml"));
        this.propertyFile = new File("Settings.xml");
    }

//    public FactSageManagerWithSettings(File propertyFile) {
//        this.propertyFile = propertyFile;
//        if (!this.propertyFile.exists()) {
//            this.writeProperties();
//        }
//        this.readProperties();
//    }
    public void setPropertyFile(File propertyFile) {
        if (null == propertyFile) {
            return;
        }
        this.propertyFile = propertyFile;
        if (!this.propertyFile.exists()) {
            this.writeProperties();
        }
        this.readProperties();
    }

    @Override
    public void setExcelOutputFile(File file) {
        File oldFile = this.getExcelOutputFile();
        super.setExcelOutputFile(file);
        if (!oldFile.equals(file) && this.getExcelOutputFile().equals(file)) {
            // the new file was different and it was accepted, overwrite it
            this.writeProperties();
        }
    }

    @Override
    public void setEquiFactSagePath(File file) {
        File oldFile = this.getEquiFactSagePath();
        super.setEquiFactSagePath(file);
        if (!oldFile.equals(file)) {
            this.writeProperties();
        }
    }

    @Override
    public void setPhaseFactSagePath(File file) {
        File oldFile = this.getPhaseFactSagePath();
        super.setPhaseFactSagePath(file);
        if (!oldFile.equals(file)) {
            this.writeProperties();
        }
    }

    @Override
    public void setFigureFactSagePath(File file) {
        File oldFile = this.getFigureFactSagePath();
        super.setFigureFactSagePath(file);
        if (!oldFile.equals(file)) {
            this.writeProperties();
        }
    }

    public void writeProperties() {
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            Element root = doc.createElement("Settings");
            doc.appendChild(root);

            Element engines = doc.createElement("Engines");
            root.appendChild(engines);
            Element equi = doc.createElement("Equilib");
            equi.appendChild(doc.createTextNode(this.getEquiFactSagePath().getAbsolutePath()));
            engines.appendChild(equi);

            Element pd = doc.createElement("PhaseDiagram");
            pd.appendChild(doc.createTextNode(this.getPhaseFactSagePath().getAbsolutePath()));
            engines.appendChild(pd);

            Element fig = doc.createElement("Figure");
            fig.appendChild(doc.createTextNode(this.getFigureFactSagePath().getAbsolutePath()));
            engines.appendChild(fig);

            Element excel = doc.createElement("ExcelOutput");
            excel.appendChild(doc.createTextNode(this.getExcelOutputFile().toString()));
            root.appendChild(excel);

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformer.transform(new DOMSource(doc), new StreamResult(this.propertyFile));
        } catch (ParserConfigurationException exc) {
            exc.printStackTrace(System.err);
        } catch (TransformerException exc) {
            exc.printStackTrace(System.err);
        }
    }

    public void readProperties() {
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(this.propertyFile);

            Node equi = doc.getElementsByTagName("Equilib").item(0).getFirstChild();
            Node pd = doc.getElementsByTagName("PhaseDiagram").item(0).getFirstChild();
            Node fig = doc.getElementsByTagName("Figure").item(0).getFirstChild();
            Node excel = doc.getElementsByTagName("ExcelOutput").item(0).getFirstChild();
//            System.out.println(equi.getNodeValue());
//            System.out.println(pd.getNodeValue());
//            System.out.println(fig.getNodeValue());
//            System.out.println(excel.getNodeValue());
            this.setEquiFactSagePath(new File(equi.getNodeValue()));
            this.setPhaseFactSagePath(new File(pd.getNodeValue()));
            this.setFigureFactSagePath(new File(fig.getNodeValue()));
            String fulldestination = excel.getNodeValue();
//            System.out.println("FactSageManagerWithSettings:readProperties " + fulldestination);
//            this.excelOutputFile = fulldestination.substring(fulldestination.lastIndexOf('\\')+1);
            this.setExcelOutputFile(new File(fulldestination));
// if the path does not exist, it will be created
//boolean created = this.excelOutputFile.getParentFile().mkdirs();
//System.out.println(this.excelOutputFile.getParentFile() + " created: " + created);
//this.excelOutputFile.getParentFile().createNewFile();

        } catch (ParserConfigurationException exc) {
            exc.printStackTrace(System.err);
        } catch (org.xml.sax.SAXException exc) {
            exc.printStackTrace(System.err);
        } catch (IOException exc) {
            exc.printStackTrace(System.err);
        }
    }

    @Override
    public String toString(){
    StringBuilder builder = new StringBuilder();
    builder.append(this.formattedEntry("Manager class", this.getClass().toString()));
    builder.append(this.formattedEntry("Property file", this.propertyFile.toString()));
    builder.append(this.formattedEntry("Equilib path", this.getEquiFactSagePath().toString()));
    builder.append(this.formattedEntry("Phase Diagram path", this.getPhaseFactSagePath().toString()));
    builder.append(this.formattedEntry("Figure path", this.getFigureFactSagePath().toString()));
    builder.append(this.formattedEntry("Equilib macro", this.getEquiMacroFile().toString()));
    builder.append(this.formattedEntry("Phase Diagram macro", this.getPhaseMacroFile().toString()));
    builder.append(this.formattedEntry("Figure macro", this.getFigureMacroFile().toString()));
    builder.append("List of Equilib files:\r\n");
    builder.append(this.listEqui);
    builder.append("\r\n");
    builder.append("List of Phase Diagram files:\r\n");
    builder.append(this.listPhase);
    builder.append("\r\n");
    builder.append("List of Figure files:\r\n");
    if (null != merger){
    builder.append(this.merger.getMergeFiles());
    }
    builder.append("\r\n");
    return builder.toString();
    }
    
    private String formattedEntry(String entry1, String entry2){
    return String.format("%-60s: %-60s\r\n", entry1, entry2);
    }
}
