/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import java.net.URI;

/**
 * <p>The class overrides some of the standard methods of java.io.File in order to better suit the needs of the package.
 * For example, if the full path of a file has not been set and the search directory was defined, the absolute 
 * path of the file will lie in this search directory, rather than be defined by the position of the library</p>
 *
 * @author evnek
 */
public abstract class FactSageFile extends File {

    private File searchDir = null;

    protected FactSageFile(String pathname) {
        super(pathname);
    }

    protected FactSageFile(String parent, String child) {
        super(parent, child);
    }

    protected FactSageFile(URI uri) {
        super(uri);
    }
    /** @param searchDir is the directory which will be appended if the FactSageFile is not absolute.
     * Overrides the default mechanism of {@link java.io.File} which appends the directory in which the code resides*/
    public void setSearchDir(File searchDir) {
        this.searchDir = searchDir;
    }
    /** @return the search directory, if set (can be null) */
    public File getSearchDir() {
        return this.searchDir;
    }
    /** Overriden method from {@link java.io.File}
     * @return the absolute path which includes the search directory (if it was set) and
     * if the object does not represent an absolute file itself */
// here and further some of the methods of java.io.File were overriden in order to preserve catalog structure of calculated files
    @Override
    public String getAbsolutePath() {
        if (!this.isAbsolute() && null != this.searchDir) {
            return new File(this.searchDir, this.getPath()).getAbsolutePath();
        } else {
            return super.getAbsolutePath();
        }
//        if (this.isAbsolute()) {
//            return super.getAbsolutePath();
//        }
//        if (null == this.searchDir) {
//            return super.getAbsolutePath();
//        } else {
//            return new File(this.searchDir, this.getPath()).getAbsolutePath();
//        }
    }
    /** Overriden method from the superclass
     * @return true if a file with the modified absolute path exists
     */
    @Override
    public boolean exists() {
        if (!this.isAbsolute() && null != this.searchDir) {
            return new File(this.searchDir, this.getPath()).exists();
        } else {
            return super.exists();
        }
    }
    
    /** Overriden method from the superclass
     * @return the parent directory in which the file resides
     */
    @Override
    public String getParent() {
        if (!this.isAbsolute() && null != this.searchDir) {
            return new File(this.searchDir, this.getPath()).getParent();
        } else {
            return super.getParent();
        }
    }
    /** Overriden method from the superclass
     * @return {@code true} if the object is a normal file and exists
     * @see java.io.File
     */
    @Override
    public boolean isFile(){
    if (!this.isAbsolute() && null != this.searchDir) {
    return new File(this.searchDir, this.getPath()).isFile();
    }
    else {
    return super.isFile();
    }
    }
    /** Overriden method from the superclass
     * @return {@code true} if the object is a directory (and exists?)
     * @see java.io.File
     */
    @Override
    public boolean isDirectory(){
    if (!this.isAbsolute() && null != this.searchDir) {
    return new File(this.searchDir, this.getPath()).isDirectory();
    }
    else {
    return super.isDirectory();
    }
    }
    /**
     * @param name file name with extension
     * @return file name without extension
     */
    private String detachExtension(String name) {
        int pos = name.lastIndexOf('.');
        if (pos == -1) {
            return name;
        } else {
            return name.substring(0, pos);
        }
    }
    
    /** 
     * @return file name without extension.
     */
    public String getNameWithoutExtension() {
        return detachExtension(this.getName());
//        String name = this.getName();
//        int pos = name.lastIndexOf('.');
//        if (pos == -1) {
//            return name;
//        } else {
//            return name.substring(0, pos);
//        }
    }

    /**
     * @return relative file path without extension
     */
    public String getRelativePathWithoutExtension() {
        return detachExtension((this.isAbsolute()) ? this.getName() : this.getPath());
    }

    /**
     * @return file extension
     */
    public String getExtension() {
        String name = this.getName();
        int pos = name.lastIndexOf('.');
        if (pos == -1) {
            return null;
        } else {
            return name.substring(pos + 1);
        }
    }

}
