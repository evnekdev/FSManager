/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig;

//import com.fig.Substitution;
//import com.fig.RegularExpression;
import macro.Calculable;
import macro.FigureFile;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
public class FigureMerger {

    public static final int SORT_NAMES = 1;
    public static final int SORT_GROUPS = 2;
    protected final MemberList<FigureFile> list;
    protected File outputDir = null;
    protected File chooseDir = null;
    private InversibleComparator<FigureFile> comparatorNames, comparatorGroups, comparatorCurrent;
    private final List<FigureFile> filesSorted;

    public FigureMerger() {
        this.list = new MemberList();
        comparatorNames = new NameComparator();
        comparatorGroups = new GroupComparator(comparatorNames);
        comparatorCurrent = comparatorNames;
        this.filesSorted = new ArrayList<FigureFile>();
//        this.refreshOrder();
    }

    public void setOutputDir(File file) {
        this.outputDir = file;
    }

    public File getOutputDir() {
        return this.outputDir;
    }

    public void setChooseDir(File file) {
        if ((null == file) || file.exists()) {
            this.chooseDir = file;
        }
    }

    public File getFileChooseDir() {
        return (null == this.chooseDir) ? getDefaultFileChooseDir() : this.chooseDir;
    }

    protected File getDefaultFileChooseDir() {
        return (this.getNumberOfFiles() == 0) ? null : this.getFileAt(0).getAbsoluteFile().getParentFile();
    }

    public void addFile(FigureFile file) {
        if (null != file) {
            file.setOutputDir(this.getOutputDir());
        }
        this.list.addFile(file);
        this.refreshOrder();
    }

    public void addFiles(List<FigureFile> files) {
        Iterator<FigureFile> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.addFile(iterator.next());
        }
//        this.list.addFileAll(files);
        this.refreshOrder();
//        System.out.println(this.getClass() + ": " + "addFiles\r\n" + this.list);
//        System.out.println("--------------------------------------------------");
//        this.listFiles.addAll(files);
//        FigureFile out;
//        for (int i = 0; i < files.size(); i++) {
//            out = applySubstitutions(files.get(i));
//            if (this.mapSubstitution.containsKey(out)) {
//                this.mapSubstitution.get(out).add(files.get(i));
//            } else {
//                List<FigureFile> list = new ArrayList<FigureFile>();
//                list.add(files.get(i));
//                this.mapSubstitution.put(out, list);
//            }
//        }
    }

//    private FigureFile applySubstitutions(FigureFile file) {
//        String name = file.getName();
//        for (int i = 0; i < this.listSubs.size(); i++) {
//            name = this.listSubs.get(i).apply(name);
//        }
//        return new FigureFile(file.getParent() + File.separator + name);
//    }
    public void removeFile(FigureFile file) {
        this.list.removeFile(file);
    }

    public void removeFiles(List<FigureFile> files) {
        Iterator<FigureFile> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.removeFile(iterator.next());
        }
        this.refreshOrder();
//        this.listFiles.removeAll(files);
//        Collection<List<FigureFile>> mapValues = this.mapSubstitution.values();
//        Iterator<List<FigureFile>> iterator = mapValues.iterator();
//        while (iterator.hasNext()) {
//            iterator.next().removeAll(files);
//        }
    }

    public void removeAllFiles() {
//        this.list.clearFiles();
        this.removeFiles(this.list.getInputFiles());
        this.refreshOrder();
//        this.listFiles.clear();
    }

//    protected void update() {
//        this.mapSubstitution.clear();
//        this.addFiles(this.listFiles);
//    }
    public void addSubstitution(Substitution subs) {
        this.list.addSubstitution(subs);
        this.refreshOrder();
//        System.out.println(this.getClass() + ": " + "addSubstitution\r\n" + this.list);
//        System.out.println("--------------------------------------------------");
//        this.listSubs.add(subs);
//        update();
    }

    public void removeSubstitution(Substitution subs) {
        this.list.removeSubstitution(subs);
        this.refreshOrder();
//        this.listSubs.remove(subs);
//        update();
    }

    public void removeAllSubstitutions() {
        this.list.clearSubstitutions();
        this.refreshOrder();
//        this.listSubs.clear();
//        update();
    }

    public Substitution getSubstitution(int index) {
        return this.list.getSubstitution(index);
    }

    public int getNumberOfSubstitutions() {
        return this.list.getNumberOfSubstitutions();
    }

    public int getNumberOfFiles() {
        return this.list.getInputFiles().size();
    }

    public int getNumberOfGroups() {
        return this.list.getOutputFiles().size();
    }

    public int getGroupIndex(int fileIndex) {
        return this.list.getGroupIndex(this.getFileAt(fileIndex));
//        FigureFile out = this.getOutputFor(fileIndex);
//        return this.list.getOutputFiles().indexOf(out);
    }

    public synchronized FigureFile getFileAt(int fileIndex) {
// seems like here the synchronized keyword helps to avoid concurency problems. Not sure why it does
//        return this.list.getInputFiles().get(fileIndex);
//System.out.println("getFileAt() : fileIndex: " + fileIndex + " size() : " + this.filesSorted.size());
//return this.list.getInputFiles().get(fileIndex);
        return this.filesSorted.get(fileIndex);
    }

    public FigureFile getHead(int fileIndex) {
        FigureFile file = this.getFileAt(fileIndex);
        FigureFile res = this.list.getHead(file);
        if (null != file) {
            res.setOutputDir(file.getOutputDir());
        }
//        System.out.println("getHead() file: " + file.getPath() + " outputDir: " + file.getOutputDir());
//        System.out.println("getHead() res: " + res.getPath() + " outputDir: " + res.getOutputDir());
        return res;
//        return this.list.getHead(this.getFileAt(fileIndex));
    }

    protected synchronized void refreshOrder() {
        this.filesSorted.clear();
        this.filesSorted.addAll(this.list.getInputFiles());
        Collections.sort(filesSorted, this.comparatorCurrent);
//        this.filesSorted.sort(this.comparatorCurrent);
    }

    public void setInverseForCurrentComparator(boolean inverse) {
        this.comparatorCurrent.setInverse(inverse);
//        System.out.println("setInverseForCurrentComparator: " + inverse);
        this.refreshOrder();
    }

    public void setCurrentComparator(int index) {
        switch (index) {
            case FigureMerger.SORT_NAMES:
                this.comparatorCurrent = this.comparatorNames;
                break;
            case FigureMerger.SORT_GROUPS:
                this.comparatorCurrent = this.comparatorGroups;
                break;
            default:
        }
        this.refreshOrder();
    }
//    public void refresh() {
//    }
//    public void addSubs(List<Substitution> subs) {
//        this.listSubs.addAll(subs);
//    }
//
//    public void printSubs() {
//        System.out.println(this.listSubs);
//    }

    public List<Calculable> getMergeFiles() {
        List<Calculable> files = new ArrayList<Calculable>();
        Map<FigureFile, FigureFile> fileMap = new HashMap<FigureFile, FigureFile>();
        FigureFile current;
        FigureFile currentOutput;
        int size = this.getNumberOfFiles();
        for (int i = 0; i < size; i++) {
            current = this.getFileAt(i);
            currentOutput = this.list.getHead(current);
            current.clearChilds();
//            System.out.println("mergeFiles: " + current);
            if (fileMap.containsKey(currentOutput)) {
                fileMap.get(currentOutput).addChild(current);
            } else {
                fileMap.put(currentOutput, current);
                currentOutput.clearChilds();
                current.setOutputFile(currentOutput);
            }
        }
        files.addAll(fileMap.values());
        return files;
    }
//    public void mergeFiles() {
//        Calculable[] files = new Calculable[this.list.getOutputFiles().size()];
//        Map<FigureFile, FigureFile> fileMap = new HashMap<FigureFile, FigureFile>();
//        FigureFile current, currentOutput;
//        int size = this.getNumberOfFiles();
//        for (int i = 0; i < size; i++) {
//            current = this.getFileAt(i);
//            currentOutput = this.list.getOutputFor(current);
//            current.clearChilds();
////            System.out.println("mergeFiles: " + current);
//            if (fileMap.containsKey(currentOutput)) {
//                fileMap.get(currentOutput).addChild(current);
//            } else {
//                fileMap.put(currentOutput, current);
//                currentOutput.clearChilds();
//                current.setOutputFile(currentOutput);
//            }
//        }
//
//        files = fileMap.values().toArray(files);
//        for (int i = 0; i < files.length; i++) {
//            System.out.println(files[i]);
//        }
//        Calculable[] files = new Calculable[this.getNumberOfGroups()];
//        Set<FigureFile> keys = this.mapSubstitution.keySet();
//        Iterator<FigureFile> iterator = keys.iterator();
//        FigureFile current, output;
//        int count = 0;
//        while (iterator.hasNext()) {
//            output = iterator.next();
//            System.out.println("Output: " + output);
//            current = this.mapSubstitution.get(output).get(0);
//            current.addChildAll(this.mapSubstitution.get(output));
//            current.setOutputFile(output);
//            System.out.println("Current: " + current);
//            files[count++] = current;
//        }

//        FactSageManager manager = new FactSageManagerWithSettings();
    // TODO
//        manager.performCalculation(files);
//    }
//    class FigureComparator implements  Comparator<FigureFile> {
//    
//        @Override
//        public boolean compare(FigureFile file1, FigureFile file2){
//        return Arrays.so
//        }
//    }
    class NameComparator implements InversibleComparator<FigureFile> {

        private boolean inverse = false;
//        private final FigureMerger parent;

        public NameComparator() {
//        this.parent = merger;
        }

        @Override
        public boolean isInverse() {
            return inverse;
        }

        @Override
        public void setInverse(boolean inverse) {
            this.inverse = inverse;
//            this.parent.refreshOrder();
        }

        @Override
        public int compare(FigureFile file1, FigureFile file2) {
            int mult = this.inverse ? -1 : 1;
            return mult * file1.getPath().compareTo(file2.getPath());
        }
    }

    class GroupComparator implements InversibleComparator<FigureFile> {

        private Comparator<FigureFile> internal;
        private boolean inverse = false;
//        private final FigureMerger parent;

        public GroupComparator(Comparator internal) {
//            this.parent = merger;
            this.internal = internal;
        }

        @Override
        public boolean isInverse() {
            return inverse;
        }

        @Override
        public void setInverse(boolean inverse) {
            this.inverse = inverse;
//            this.parent.refreshOrder();
        }

        @Override
        public int compare(FigureFile file1, FigureFile file2) {
            if (FigureMerger.this.list.getGroupIndex(file1) == FigureMerger.this.list.getGroupIndex(file2)) {
                return internal.compare(file1, file2);
            } else {
                int mult = inverse ? -1 : 1;
                return mult * ((FigureMerger.this.list.getGroupIndex(file1) < FigureMerger.this.list.getGroupIndex(file2)) ? -1 : 1);
//                String s1 = FigureMerger.this.list.getOutputFor(file1).getPath();
//                String s2 = FigureMerger.this.list.getOutputFor(file2).getPath();
//                return mult * (s1.compareTo(s2));
            }
        }
    }

    public void readSettings(File configFile) {
        if (null == configFile) {
            return;
        }
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(configFile);
            NodeList subs = doc.getElementsByTagName("substitution");
            // it is more useful to add the substitutions to already existing ones; in that way, we are able to combine several files
//            this.removeAllSubstitutions();
            int length = subs.getLength();
            String regexp, output;
            NamedNodeMap attributes;

            Substitution current;

            for (int i = 0; i < length; i++) {
                attributes = subs.item(i).getAttributes();
                regexp = attributes.item(1).getNodeValue();
                output = attributes.item(2).getNodeValue();
                current = new Substitution(new RegularExpression(regexp), output);
                this.addSubstitution(current);
            }
        } catch (Exception exc) {
//            exc.printStackTrace(System.err);
            processIncorrectFile(configFile);
        }
    }

    protected void processIncorrectFile(File configFile) {
        System.err.println("Warning: " + configFile + " does not have the appropriate format\r\n");
    }

    public void writeSettings(File configFile, boolean writeInvalid) {
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            Element root = doc.createElement("SubstitutionSettings");
            doc.appendChild(root);

            Substitution current;
            for (int i = 0; i < this.list.sizeSubstitutions(); i++) {
                current = this.list.getSubstitution(i);
                if (!writeInvalid && !current.getExpression().isValid()) {
                    continue;
                }
                root.appendChild(current.getXMLElement(doc, i + 1));
            }
//            Iterator<Substitution> iterator = this.listSubs.iterator();
//            int index = 1;
//
//            while (iterator.hasNext()) {
//                current = iterator.next();
//                if (!writeInvalid && !current.getExpression().isValid()) {
//                    continue;
//                }
//                root.appendChild(current.getXMLElement(doc, index));
//                index++;
//            }

            Transformer trans = TransformerFactory.newInstance().newTransformer();
            trans.setOutputProperty(OutputKeys.INDENT, "yes");
            trans.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            trans.transform(new DOMSource(doc), new StreamResult(configFile));

        } catch (Exception exc) {
            exc.printStackTrace(System.err);
        }
    }
}
