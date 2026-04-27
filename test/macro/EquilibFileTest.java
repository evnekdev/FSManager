/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import static org.junit.Assert.*;
import org.junit.Test;

/**
 *
 * @author evnek
 */
public class EquilibFileTest {

//    String[] namesGood = {"EquiCustomName.DAT", "EquiCustomName.dat", "EquiCustomName.Dat"};
    final String[] namesGood = {"EquiCustomName.dat"};
    final String[] namesBad = {"EQUICustomName.DAT", "CustomName.dat", "EquiCustomName.txt"};
    final File excelFileGood = new File("CustomExcelFile.xls");
    final File excelFileBad = new File("BadName.frf");
    final File excelFileAbs = new File("C:\\Folder\\Equilib.xls");
    final File outputDirGood = new File("C:\\OutputFolder");
    final File outputDirBad = new File("C:\\OutputFolder\\file.txt");

    private EquilibFile getEquilibFileGood() {
        return new EquilibFile("EquiFile.DAT");
    }

    private EquilibFile getEquilibFileGoodAbs() {
        return new EquilibFile("C:\\Folder\\EquiFile.DAT");
    }

    private EquilibFile getEquilibFileBad() {
        return new EquilibFile("SomeName.txt");
    }

    @Test
    public void nameValid() {
        for (String name : namesGood) {
            assertTrue(EquilibFile.isValidName(name));
        }
    }

    @Test
    public void nameUnvalid() {
        for (String name : namesBad) {
            assertFalse(EquilibFile.isValidName(name));
        }
    }

    /**
     * test if the excel output file is the default file.
     */
    @Test
    public void defExcel() {
        EquilibFile file = getEquilibFileGood();
        assertEquals("Default Excel File Error", file.getExcelOutputFile(), DefaultValues.DEFAULT_EXCEL_OUTPUT_FILE);
    }

    /**
     * test if null is ignored.
     */
    @Test
    public void nullExcel() {
        EquilibFile file = getEquilibFileGood();
        file.setExcelOutputFile(null);
        assertEquals("null Excel File Error", file.getExcelOutputFile(), DefaultValues.DEFAULT_EXCEL_OUTPUT_FILE);
    }

    @Test
    public void goodExcel() {
        EquilibFile file = getEquilibFileGood();
        file.setExcelOutputFile(excelFileGood);
        assertEquals("good Excel File error", file.getExcelOutputFile(), excelFileGood);
    }

    @Test(expected = RuntimeException.class)
    public void badExcel() {
        EquilibFile file = getEquilibFileGood();
        File fileBefore = file.getExcelOutputFile();
        file.setExcelOutputFile(excelFileBad);
        assertEquals("bad Excel File error", file.getExcelOutputFile(), fileBefore);
    }

    @Test
    public void noMacro() {
        EquilibFile file = getEquilibFileBad();
        assertEquals("no Macro error", file.getMacroContent(), "");
    }

    @Test
    public void outNoDirXMLRel() {
        EquilibOutputType type = EquilibOutputType.XML;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        String name = file.getName().substring(0, file.getName().lastIndexOf("."));
        assertEquals("outNoDirXMLRel error", file.getOutputFile().getName(), name + "." + type.name());
    }

    @Test
    public void outNoDirXLSRel() {
        EquilibOutputType type = EquilibOutputType.XLS;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        assertEquals("outNoDirXMLAbs error", file.getExcelOutputFile(), file.getOutputFile());
    }

    @Test
    public void outNoDirXMLAbs() {
        EquilibOutputType type = EquilibOutputType.XML;
        EquilibFile file = getEquilibFileGoodAbs();
        file.setOutputType(type);
        String name = file.getName().substring(0, file.getName().lastIndexOf("."));
        assertEquals("outNoDirXMLAbs", file.getOutputFile().getName(), name + "." + type.name());
    }

    @Test
    public void outNoDirXLSAbs() {
        EquilibOutputType type = EquilibOutputType.XLS;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        File exlFile = excelFileAbs;
        file.setExcelOutputFile(exlFile);
        assertEquals("outNoDirXLSAbs", file.getOutputFile(), exlFile);

    }

    @Test
    public void outWithDirXMLRel() {
        EquilibOutputType type = EquilibOutputType.XML;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        file.setOutputDir(outputDirGood);
        String name = file.getName().substring(0, file.getName().lastIndexOf("."));
        assertEquals("outWithDirXMLRel", new File(outputDirGood, name + "." + type.name()), file.getOutputFile());
    }

    @Test
    public void outWithDirXLSRel() {
 EquilibOutputType type = EquilibOutputType.XLS;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        file.setOutputDir(outputDirGood);
        assertEquals("outWithDirXLSRel", new File(outputDirGood, file.getExcelOutputFile().getName()), file.getOutputFile());
    }
//
    @Test
    public void outWithDirXMLAbs() {
        EquilibOutputType type = EquilibOutputType.XML;
        EquilibFile file = getEquilibFileGoodAbs();
        file.setOutputType(type);
        file.setOutputDir(outputDirGood);
        String name = file.getName().substring(0, file.getName().lastIndexOf("."));
        assertEquals("outWithDirXMLAbs", new File(outputDirGood, name + "." + type.name()), file.getOutputFile());
    }
//
    @Test
    public void outWithDirXLSAbs() {
        EquilibOutputType type = EquilibOutputType.XLS;
        EquilibFile file = getEquilibFileGood();
        file.setOutputType(type);
        file.setOutputDir(outputDirGood);
        file.setExcelOutputFile(excelFileAbs);
        assertEquals("outWithDirXLSAbs", excelFileAbs, file.getOutputFile());
    }

//    @Test
//    public void outputDirGood() {
//        EquilibFile file = getEquilibFileGood();
//        assertNull(file.getOutputDir());
//        file.setOutputDir(outputDirGood);
//        assertEquals("outputDirGood", outputDirGood, file.getOutputDir());
//    }
//
//    @Test(expected = RuntimeException.class)
//    public void outputDirBad() {
//        EquilibFile file = getEquilibFileGood();
//        file.setOutputDir(outputDirBad);
////        assertNull(file.getOutputDir());
//    }

}
