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
public abstract class FactSageFile extends File {

    private boolean isactive = true;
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

    public void setSearchDir(File searchDir) {
        this.searchDir = searchDir;
    }

    public File getSearchDir() {
        return this.searchDir;
    }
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

    @Override
    public boolean exists() {
        if (!this.isAbsolute() && null != this.searchDir) {
            return new File(this.searchDir, this.getPath()).exists();
        } else {
            return super.exists();
        }
    }

    @Override
    public String getParent() {
        if (!this.isAbsolute() && null != this.searchDir) {
            return new File(this.searchDir, this.getPath()).getParent();
        } else {
            return super.getParent();
        }
    }

    @Override
    public boolean isFile(){
    if (!this.isAbsolute() && null != this.searchDir) {
    return new File(this.searchDir, this.getPath()).isFile();
    }
    else {
    return super.isFile();
    }
    }
    
    @Override
    public boolean isDirectory(){
    if (!this.isAbsolute() && null != this.searchDir) {
    return new File(this.searchDir, this.getPath()).isDirectory();
    }
    else {
    return super.isDirectory();
    }
    }
    
    private String detachExtension(String name) {
        int pos = name.lastIndexOf('.');
        if (pos == -1) {
            return name;
        } else {
            return name.substring(0, pos);
        }
    }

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

    public String getRelativePathWithoutExtension() {
        return detachExtension((this.isAbsolute()) ? this.getName() : this.getPath());
    }

    public String getExtension() {
        String name = this.getName();
        int pos = name.lastIndexOf('.');
        if (pos == -1) {
            return null;
        } else {
            return name.substring(pos + 1);
        }
    }

    public void setActive(boolean isactive) {
        this.isactive = isactive;
    }

    public boolean isActive() {
        return this.isactive;
    }
}
