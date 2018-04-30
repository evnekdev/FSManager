/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package figure;

import com.fig.FigureMerger;
import com.fig.gui.MergeFrame;
import macro.FigureFile;
//import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;

/**
 *
 * @author evnek
 */
public class MergeFrameTest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
//                MergeFrame frame = new MergeFrame();
//                FigureMerger merger = frame.getMerger();
//                merger.addFiles(MergeFrameTest.generateFiles());
//                frame.setVisible(true);
            }
        });
    }

    public static List<FigureFile> generateFiles() {
        List<FigureFile> files = new ArrayList<FigureFile>();
        for (int i = 0; i < 10; i++) {
            files.add(new FigureFile("C://_TEST//file" + i + ".fig"));
        }
//        files.add(new FigureFile("file1.fig"));
//        files.add(new FigureFile("file2.fig"));
//        files.add(new FigureFile("file3.fig"));
        return files;
    }
}
