/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import java.net.URI;

/**
 * The class representing an Equi*.DAT file.
 *
 * @author evnek
 */
public class EquilibFile extends FactSageFile implements Calculable {

    private static final String FILE_PREFIX = "Equi";
    private boolean isactive = true;
    private EquilibOutputType outputType = null;
    private File excelOutputFile = null;
    private File outputDir = null;

    public EquilibFile(String pathname) {
        super(pathname);
    }

    public EquilibFile(String parent, String child) {
        super(parent, child);
    }

    public EquilibFile(URI uri) {
        super(uri);
    }

    /**
     * sets the Excel file to which the result will be written if the output
     * type is chosen to be XLS, ignored for other output types. Output will be
     * written to a sheet with the same short name as the Equi*.DAT file
     * (without .DAT)
     *
     * @param excelOutputFile ignored if null or doesn't have .xls or .xlsx
     * extension
     * @see EquilibOutputType
     */
    public void setExcelOutputFile(File excelOutputFile) {
        // here, the file path can be relative.
        if (null == excelOutputFile) {
            return;
        }
        String name = excelOutputFile.getName();
        name = name.toLowerCase();
        if (name.endsWith(".xls") || name.endsWith(".xlsx")) {
            this.excelOutputFile = excelOutputFile;
        } else {
            throw new RuntimeException(excelOutputFile + " is not a valid Excel file name.");
        }

    }

    /**
     * @param type defines the type of output data, ignored if null
     * @see EquilibOutputType
     */
    public void setOutputType(EquilibOutputType type) {
        if (null != type) {
            this.outputType = type;
        }
    }

    /**
     * The default value is XLS
     *
     * @return defines the type of output data
     * @see EquilibOutputType
     */
    public EquilibOutputType getOutputType() {
        return (this.outputType == null) ? getDefaultOutputType() : this.outputType;
    }

    public EquilibOutputType getDefaultOutputType() {
        return DefaultValues.DEFAULT_EQUILIB_OUTPUT_TYPE;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public boolean isValid() {
        String extension = this.getExtension();
        String name = this.getNameWithoutExtension();
//        System.out.println("isValid(): exists() " + this.exists());
//        System.out.println("isValid(): isFile() " + this.isFile());
        return this.exists() && EquilibFile.isValidName(this.getName());
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public String getMacroContent() {
        if (!(this.isActive() && this.isValid())) {
            return "";
        }
        StringBuilder string = new StringBuilder();
        string.append("%Dir = ");
        // changed from the previous version to avoid null
//        string.append(this.getParent());
        string.append(this.getAbsoluteFile().getParent());
        string.append("\r\n");
        string.append("OPEN ");
        string.append(this.getName());
        string.append("\r\n");
        string.append("CALC\r\n");
        string.append("%Dir = ");
        // changed from the previous version to avoid null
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

    /**
     * @param file defines the directory to which the output files will be
     * written, can be null.
     */
    @Override
    public void setOutputDir(File file) {
//        if (null == file) {
//            return;
//        }
//        if ((null != file) && file.isFile()) {
//            throw new RuntimeException(file + " is not a directory");
//        }
//        file = ((null != file) && file.isFile()) ? file.getParentFile() : file;
/*There is no way for the system to tell you if a String represent a file or directory, if it does not exist in the file system*/
/*Therefore, no checks*/
        this.outputDir = file;
//    String fullName = file.getPath();
//    int index = fullName.lastIndexOf('.');
//    index = (index < 0) ? fullName.length() : index;
//    // we remove the extension because it changes according to the output file;
//    this.outputDir = new File(fullName.substring(0, index));
    }

    /**
     * @return defines the directory to which the output files will be written,
     * can be null
     */
    @Override
    public File getOutputDir() {
        return this.outputDir;
    }

    /**
     * If the value was not set ({@link #setExcelOutputFile(java.io.File) }),
     * the returned value is the same as for {@link #getDefaultExcelOutputFile()
     * }.
     *
     * @return custom Excel file for output.
     */
    public File getExcelOutputFile() {
        return (this.excelOutputFile == null) ? getDefaultExcelOutputFile() : this.excelOutputFile;
    }

    /**
     * @return default Excel file for output.
     */
    public File getDefaultExcelOutputFile() {
        return DefaultValues.DEFAULT_EXCEL_OUTPUT_FILE;
    }

    /**
     * @return the name of the output file (depends on the output type)
     * @see #getOutputType()
     * @see EquilibOutputType
     */
    @Override
    public File getOutputFile() {
        if (null == this.getOutputDir() && this.getOutputType().equals(EquilibOutputType.XLS)) {
//            if (this.getExcelOutputFile().isAbsolute()) {
            return this.getExcelOutputFile();
//            } else {
//                // changed from the previous version
////                return new File(this.getParentFile().getAbsoluteFile(), this.excelOutputFile.getPath());
//                return new File(this.getAbsoluteFile().getParentFile(), this.getExcelOutputFile().getPath());
//            }
        }
        if (null != this.getOutputDir() && this.getOutputType().equals(EquilibOutputType.XLS)) {
            if (this.getExcelOutputFile().isAbsolute()) {
                return this.getExcelOutputFile();
            } else {
                return new File(this.getOutputDir().getAbsoluteFile(), this.getExcelOutputFile().getPath());
            }
        }
        if (null == this.getOutputDir() && !this.getOutputType().equals(EquilibOutputType.XLS)) {
            return new File(this.getParentFile(), (this.getRelativePathWithoutExtension() + '.' + this.getOutputType()));
        }
        if (null != this.getOutputDir() && !this.getOutputType().equals(EquilibOutputType.XLS)) {
            return new File(this.getOutputDir().getAbsoluteFile(), (this.getRelativePathWithoutExtension() + '.' + this.getOutputType()));
        }
        return new File("");
    }

    /**
     * @param name name of a file
     * @return true if the input represents a valid Equi*.DAT name
     */
    public static boolean isValidName(String name) {
        String shortname = name.substring(name.lastIndexOf('\\') + 1);
        return shortname.startsWith(EquilibFile.FILE_PREFIX)
                && (shortname.endsWith("DAT") || shortname.endsWith("dat") || shortname.endsWith("Dat"));
    }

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

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 79 * hash + (this.isactive ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final EquilibFile other = (EquilibFile) obj;
        return (this.isActive() == other.isActive()) && super.equals(other);
    }

}
