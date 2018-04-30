/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author evnek
 */
public class FigureFile extends FactSageFile implements Calculable {

    private final List<FigureFile> childs = new ArrayList<FigureFile>();
    private FigureFile parent;
    private File outputFile;
    private File outputDir;
    private boolean isactive = true;

    public FigureFile(String pathname) {
        super(pathname);
//        this.outputFile = this;
    }

    public FigureFile(String parent, String child) {
        super(parent, child);
//        this.outputFile = this;
    }

    public FigureFile(URI uri) {
        super(uri);
//        this.outputFile = this;
    }

    public void setOutputFile(File file) {
        if (null != file) {
            this.outputFile = file;
        }
    }

    public void addChild(FigureFile child) {
        if (null != this.parent) {
            parent.addChild(child);
            return;
        }
        if (null == child || child == this || child.containsAsChild(this)) {
            return;
        }
        this.childs.add(child);
        if (!child.childs.isEmpty()) {
            this.addChildAll(child.getChilds());
            child.getChilds().clear();
        }
        if (null != child.parent) {
            child.parent.removeChild(child);
        }
        child.parent = this;

    }

    public void addChildAll(List<FigureFile> childs) {
        int size = childs.size();
        for (int i = 0; i < size; i++) {
            this.addChild(childs.get(i));
        }
    }

    public void removeChild(FigureFile child) {
        if (null == child || child == this) {
            return;
        }
        if (this.childs.remove(child)) {
            child.parent = null;
        }

    }

    public void removeChildAll(List<FigureFile> childs) {
        int size = childs.size();
        for (int i = size - 1; i >= 0; i--) {
            this.removeChild(childs.get(i));
        }
    }

    public void clearChilds() {
        removeChildAll(this.childs);
    }

    public boolean containsAsChild(FigureFile file) {
        int size = this.childs.size();
        for (int i = 0; i < size; i++) {
            if (this.childs.get(i) == file || this.childs.get(i).containsAsChild(file)) {
                return true;
            }
        }
        return false;
    }

    public List<FigureFile> getChilds() {
        return this.childs;
    }
/// true if it is the base file with which the non-leading will be superimposed

    public boolean isLeading() {
        return this.parent == null;
    }

    @Override
    public boolean isValid() {
        String extension = this.getExtension();
        return this.exists()
                && ("FIG".equals(extension) || "fig".equals(extension) || "Fig".equals(extension));
    }

    public static boolean isValidName(String name) {
        return name.endsWith(".FIG") || name.endsWith(".fig") || name.endsWith(".Fig");
    }

//    @Override
//    public String getOutputName() {
//        return this.getOutputFile().getName();
//    }
    @Override
    public void setOutputDir(File file) {
//        file = ((null!=file) && file.isFile()) ? file.getParentFile() : file;
        if (this.isLeading()) {
//            System.out.println("setOutputDir: " + file.getAbsolutePath());
//System.out.println("setOutputDir() file: " + file);
            this.outputDir = file;
        } else {
            this.parent.setOutputDir(file);
        }
    }

    @Override
    public File getOutputDir() {
        return this.outputDir;
    }

    @Override
    public File getOutputFile() {
//        StringBuilder string = new StringBuilder();
//        if (this.isLeading()){
//        string.append(this.getParent());
//        }
//        else {
//        string.append(this.parent.getParent());
//        }
//        string.append(File.separator);
//        string.append(this.getOutputName());
//        return new File(string.toString());
        if (this.isLeading()) {
//            return this.outputFile;
            File name = (null == this.outputFile) ? this : this.outputFile;
            if (null == this.outputDir) {
                return name.getAbsoluteFile();
            } else {
                String nameString = (name.isAbsolute()) ? name.getName() : name.getPath();
                return new File(this.outputDir, nameString).getAbsoluteFile();
            }
        } else {
//           return this.parent.outputFile;
            return this.parent.getOutputFile();
        }
    }

    @Override
    public String getMacroContent() {
        if (!(this.isActive() && this.isValid())) {
            return "";
        }
        StringBuilder string = new StringBuilder();
        string.append("%Dir = ");
        // changed from the previous
//        string.append(this.getParent());
        string.append(this.getAbsoluteFile().getParent());
        string.append("\r\n");
        string.append("FIGURE ");
        string.append(this.getName());
        if (!this.isLeading()) {
            string.append(" SUPERIMPOSE");
            string.append("\r\n");
        } else {
            string.append("\r\n");
            int size = this.childs.size();
            for (int i = 0; i < size; i++) {
                string.append(this.childs.get(i).getMacroContent());
            }
            string.append("%Dir = ");
            // changed from the previous
//            string.append(this.getOutputFile().getParent());
            string.append(this.getOutputFile().getAbsoluteFile().getParent());
            string.append("\r\n");
            string.append("SAVE ");
            string.append(this.getOutputFile().getName());
            string.append("\r\n\r\n");
        }
        return string.toString();
    }

//    @Override
//    public String toString() {
//        StringBuilder string = new StringBuilder();
//        string.append("Status: ");
//        string.append((this.isActive()) ? "active; " : "inactive; ");
//        string.append((this.isValid()) ? "valid; " : "invalid; ");
//        string.append("Name: ");
//        string.append(this.getName());
//        string.append("; ");
//        if (this.isLeading()) {
//            string.append("Childs: \r\n");
//            int size = this.childs.size();
//            for (int i = 0; i < size; i++) {
//                string.append(this.childs.get(i).toString());
//            }
//        } else {
//            string.append("Parent: ");
//            string.append(this.parent.getName());
//        }
//        string.append("\r\n");
//        return string.toString();
//    }
    /**
     * @param isactive if set to false, the file will be switched off from a
     * macro
     */
    @Override
    public void setActive(boolean isactive) {
        this.isactive = isactive;
    }

    /**
     * @return true if file is activated (i.e. will be included in a macro if
     * valid)
     * @see macro.Calculable
     */
    @Override
    public boolean isActive() {
        return this.isactive;
    }
}
