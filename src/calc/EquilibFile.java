/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calc;

import java.io.File;
import java.net.URI;

/**
 *
 * @author evnek
 */
public class EquilibFile extends FactSageFile implements Calculable {

//    public static final String EXCEL_OUTPUT_NAME = "_OUTPUT.xls";
    public static final File EXCEL_OUTPUT_FILE = new File("Equilib.xls");
    public static final EquilibOutputType DEFAULT_OUTPUT_TYPE = EquilibOutputType.XLS;
    public static final String FILE_PREFIX = "Equi";
    private boolean isactive = true;
    private EquilibOutputType outputType = EquilibFile.DEFAULT_OUTPUT_TYPE;
//    private String excelOutputName = EquilibFile.EXCEL_OUTPUT_NAME;
    private File excelOutputFile = EquilibFile.EXCEL_OUTPUT_FILE;
    private File outputDir = null;

//    public void setExcelOutputName(String excelOutputName) {
//        this.excelOutputName = excelOutputName.substring(excelOutputName.lastIndexOf('\\') + 1);
//    }
    public void setExcelOutputFile(File excelOutputFile) {
        // here, the file path can be relative.
        if (null == excelOutputFile) {
            return;
        }
        String name = excelOutputFile.getName();
        name = name.toLowerCase();
        if (name.endsWith(".xls") || name.endsWith(".xlsx")) {
            this.excelOutputFile = excelOutputFile;
        }

    }

//    public String getExcelOutputName() {
//        return this.excelOutputName;
//    }
    public EquilibFile(String pathname) {
        super(pathname);
    }

    public EquilibFile(String parent, String child) {
        super(parent, child);
    }

    public EquilibFile(URI uri) {
        super(uri);
    }

    public void setOutputType(EquilibOutputType type) {
        if (null != type) {
            this.outputType = type;
        }
    }

    public EquilibOutputType getOutputType() {
        return this.outputType;
    }

//    @Override
//    public String getOutputName() {
//        if (this.getOutputType().equals(EquilibOutputType.XLS)) {
//            return this.excelOutputFile.getName();
//        }
//        return this.getNameWithoutExtension() + "." + this.outputType.toString();
//    }
//
//    public String getAbsoluteOutputPath() {
//        if (this.getOutputType().equals(EquilibOutputType.XLS)) {
//            if (this.excelOutputFile.isAbsolute()) {
//                return this.excelOutputFile.getAbsolutePath();
//            } else {
//                return (new File(this.getParentFile(), this.excelOutputFile.getParent())).getAbsolutePath();
//            }
//        }
//        return this.getParent() + '\\' + this.getOutputName();
//    }
    @Override
    public boolean isValid() {
        String extension = this.getExtension();
        String name = this.getNameWithoutExtension();
//        System.out.println("isValid(): exists() " + this.exists());
//        System.out.println("isValid(): isFile() " + this.isFile());
        return this.exists() && name.startsWith(EquilibFile.FILE_PREFIX)
                && ("DAT".equals(extension) || "dat".equals(extension) || "Dat".equals(extension));
    }

    @Override
    public String getMacroContent() {
        if (!(this.isActive() && this.isValid())) {
            return "";
        }
        StringBuilder string = new StringBuilder();
        string.append("%Dir = ");
        // changed from the previous version
//        string.append(this.getParent());
string.append(this.getAbsoluteFile().getParent());
        string.append("\r\n");
        string.append("OPEN ");
        string.append(this.getName());
        string.append("\r\n");
        string.append("CALC\r\n");
        string.append("%Dir = ");
        // changed from the previous version
//        string.append(this.getOutputFile().getParent());
        string.append(this.getOutputFile().getAbsoluteFile().getParent());
        string.append("\r\n");
        string.append("SAVE ");
        string.append(this.getOutputFile().getName());
        if (this.getOutputType().equals(EquilibOutputType.XLS)) {
//            string.append(this.getExcelOutputName());
            string.append(" [] [] ");
            string.append(this.getNameWithoutExtension());
        }
        string.append("\r\n\r\n");

        return string.toString();
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append(super.toString());
        string.append('\n');
        string.append("Valid: ");
        string.append(this.isValid());
        string.append('\n');
        string.append("Active: ");
        string.append(this.isActive());

        return string.toString();
    }

    @Override
    public void setOutputDir(File file) {
//        if (null == file) {
//            return;
//        }
        file = ((null != file) && file.isFile()) ? file.getParentFile() : file;
        this.outputDir = file;
//    String fullName = file.getPath();
//    int index = fullName.lastIndexOf('.');
//    index = (index < 0) ? fullName.length() : index;
//    // we remove the extension because it changes according to the output file;
//    this.outputDir = new File(fullName.substring(0, index));
    }

    @Override
    public File getOutputDir() {
        return this.outputDir;
    }

    @Override
    public File getOutputFile() {
//        if (this.getOutputType().equals(EquilibOutputType.XLS)) {
//            return null;
////            return new File(this.getParent() + '\\' + this.getOutputFile() + ".XLS");
//        } else {
//            return new File(this.getAbsoluteOutputPath());
//        }
        if (null == this.outputDir && this.outputType.equals(EquilibOutputType.XLS)) {
            if (this.excelOutputFile.isAbsolute()) {
                return this.excelOutputFile;
            } else {
//                System.out.println(this.getAbsoluteFile().getParentFile());
                // changed from the previous version
//                return new File(this.getParentFile().getAbsoluteFile(), this.excelOutputFile.getPath());
                return new File(this.getAbsoluteFile().getParentFile(), this.excelOutputFile.getPath());
            }
        }
        if (null != this.outputDir && this.outputType.equals(EquilibOutputType.XLS)) {
            if (this.excelOutputFile.isAbsolute()) {
                return this.excelOutputFile;
            } else {
                return new File(this.outputDir.getAbsoluteFile(), this.excelOutputFile.getPath());
            }
        }
        if (null == this.outputDir && !this.outputType.equals(EquilibOutputType.XLS)) {
            return new File(this.getParentFile(), (this.getRelativePathWithoutExtension() + '.' + this.getOutputType()));
        }
        if (null != this.outputDir && !this.outputType.equals(EquilibOutputType.XLS)) {
//            System.out.println("File: " + this.getPath());
//            System.out.println("Output file: " + new File(this.outputDir.getAbsoluteFile(), (this.getRelativePathWithoutExtension() + '.' + this.getOutputType())));
            return new File(this.outputDir.getAbsoluteFile(), (this.getRelativePathWithoutExtension() + '.' + this.getOutputType()));
        }
//        if (this.getOutputType().equals(EquilibOutputType.XLS)) {
//            if (this.excelOutputFile.isAbsolute()) {
//                return this.excelOutputFile;
//            } else {
//                return new File(this.getParentFile(), this.excelOutputFile.getPath());
//            }
//        } else {
//            return new File(this.getParent() + '\\' + this.getNameWithoutExtension() + '.' + this.getOutputType());
//        }
        return new File("");
    }

    public static boolean isValidName(String name) {
        String shortname = name.substring(name.lastIndexOf('\\') + 1);
        return shortname.startsWith(EquilibFile.FILE_PREFIX)
                && (shortname.endsWith("DAT") || shortname.endsWith("dat") || shortname.endsWith("Dat"));
    }
}
