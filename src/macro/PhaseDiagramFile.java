/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author evnek
 */
public class PhaseDiagramFile extends FactSageFile implements Calculable {

    public static final String OUTPUT_EXTENSION = "FIG";
    public static final String FILE_PREFIX = "Phas";
    private boolean isactive = true;
    private final String figureOpenToken = "<FIG>";
    private final String figureCloseToken = "</FIG>";
    private File outputDir = null;

    public PhaseDiagramFile(String pathname) {
        super(pathname);
    }

    public PhaseDiagramFile(String parent, String child) {
        super(parent, child);
    }

    public PhaseDiagramFile(URI uri) {
        super(uri);
    }

//    public String getAbsoluteOutputPath() {
//        return this.getParent() + '\\' + this.getOutputName();
//    }
//
//    @Override
//    public String getOutputName() {
//        return this.getNameWithoutExtension() + "." + PhaseDiagramFile.OUTPUT_EXTENSION;
//    }
    @Override
    public boolean isValid() {
        String extension = this.getExtension();
        String name = this.getNameWithoutExtension();
        return this.exists() && name.startsWith(PhaseDiagramFile.FILE_PREFIX)
                && ("DAT".equals(extension) || "dat".equals(extension) || "Dat".equals(extension));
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
        string.append("OPEN ");
        string.append(this.getName());
        string.append("\r\n");
        string.append("CALC\r\n");
        string.append("SAVE ");
        string.append(this.getOutputFile().getName());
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
        file = ((null != file) && file.isFile()) ? file.getParentFile() : file;
        this.outputDir = file;
    }

    @Override
    public File getOutputDir() {
        return this.outputDir;
    }

    @Override
    public File getOutputFile() {
//        return this.getNameWithoutExtension() + "." + PhaseDiagramFile.OUTPUT_EXTENSION;
        File base = (this.outputDir == null) ? this.getParentFile().getAbsoluteFile() : this.outputDir.getAbsoluteFile();
        return new File(base, (this.getRelativePathWithoutExtension() + '.' + PhaseDiagramFile.OUTPUT_EXTENSION));
//return new File(this.getParent() + '\\' + this.getNameWithoutExtension() + '.' + PhaseDiagramFile.OUTPUT_EXTENSION);
//        return new File(this.getAbsoluteOutputPath());
    }

    public static boolean isValidName(String name) {
        String shortname = name.substring(name.lastIndexOf('\\') + 1);
        return shortname.startsWith(PhaseDiagramFile.FILE_PREFIX)
                && (shortname.endsWith("DAT") || shortname.endsWith("dat") || shortname.endsWith("Dat"));
    }

//     returns true if the operation succeeded
    public boolean appendFigureFile(File figure) {
        if (!(figure.exists() && this.exists())) {
            return false;
        }
        removeFigureFile();
        try {
            BufferedReader figReader = new BufferedReader(new FileReader(figure));
            List<String> lines = new ArrayList<String>();
            String line;
            while ((line = figReader.readLine()) != null) {
                lines.add(line);
            }
            figReader.close();
            if (!lines.isEmpty()) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(this, true));
                writer.append(this.figureOpenToken);
                writer.newLine();
                Iterator<String> iter = lines.iterator();
                while (iter.hasNext()) {
                    writer.append(iter.next());
                    writer.newLine();
                }
                writer.append(this.figureCloseToken);
                writer.newLine();
                writer.flush();
                writer.close();
            } else {
                return false;
            }
        } catch (FileNotFoundException exc) {
            exc.printStackTrace(System.err);
            return false;
        } catch (IOException exc) {
            exc.printStackTrace(System.err);
            return false;
        }

        return true;
    }

    public boolean removeFigureFile() {
        if (!(this.exists() && this.canRead() && this.canWrite())) {
            return false;
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader(this));
            String line;
            List<String> lines = new ArrayList<String>();
            int counter = 0;
            int startline = 0;
            int endline = 0;
            while ((line = reader.readLine()) != null) {
                counter++;
                if (endline == 0 && line.contains(this.figureOpenToken)) {
                    startline = counter;
                }
                if (startline == 0 || endline != 0) {
                    lines.add(line);
                    continue;
                }
                if (line.contains(this.figureCloseToken)) {
                    endline = counter;
                }
            }
            reader.close();
            if (endline == 0) {
                return false;
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(this));
            for (int i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i));
                writer.newLine();
            }
            writer.flush();
            writer.close();

        } catch (FileNotFoundException exc) {
            exc.printStackTrace(System.err);
            return false;
        } catch (IOException exc) {
            exc.printStackTrace(System.err);
            return false;
        }
        return true;
    }

    public boolean extractFigureFile() {
        if (!(this.exists() && this.canRead() && this.canWrite())) {
            return false;
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader(this));
            String line;
            List<String> lines = new ArrayList<String>();
            boolean include = false;
            while ((line = reader.readLine()) != null) {
                if (line.contains(this.figureCloseToken)) {
                    break;
                }
                if (include) {
                    lines.add(line);
                }
                if (!include && line.contains(this.figureOpenToken)) {
                    include = true;
                }
            }
            reader.close();
            if (lines.isEmpty()) {
                return false;
            }
            if (null != this.getOutputFile().getParentFile()) {
                this.getOutputFile().getParentFile().mkdirs();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.getOutputFile()));
            for (int i = 0; i < lines.size(); i++) {
                if (i == 0) {
                    writer.write(lines.get(i));
                } else {
                    writer.append(lines.get(i));
                }
                if (i < lines.size() - 1) {
                    writer.newLine();
                }
            }
            writer.flush();
            writer.close();
        } catch (FileNotFoundException exc) {
            exc.printStackTrace(System.err);
            return false;
        } catch (IOException exc) {
            exc.printStackTrace(System.err);
            return false;
        }

        return true;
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
        final PhaseDiagramFile other = (PhaseDiagramFile) obj;
        return (this.isActive() == other.isActive()) && super.equals(other);
    }
}
