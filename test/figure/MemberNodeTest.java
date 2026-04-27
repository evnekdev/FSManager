///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package figure;
//
//import com.fig.MemberList;
//import com.fig.MemberNode;
//import com.fig.RegularExpression;
//import com.fig.Substitution;
//import macro.FigureFile;
//import java.io.File;
//import java.util.ArrayList;
//import java.util.List;
//
///**
// *
// * @author evnek
// */
//public class MemberNodeTest {
//
//    public static List<File> generateFiles() {
//        List<File> files = new ArrayList<File>();
//        for (int i = 0; i < 10; i++) {
//            files.add(new FigureFile("C:\\TEST\\" + "file" + i + ".dat"));
//        }
//        return files;
//    }
//
//    public static Substitution generateSubstitution() {
//        return new Substitution(new RegularExpression("[0-9]"), "out");
//    }
//
//    public static void testMemberNode() {
//        List<File> files = MemberNodeTest.generateFiles();
//        Substitution subs = MemberNodeTest.generateSubstitution();
////        System.out.println(files);
////        System.out.println(subs);
//
//        MemberNode node = new MemberNode(subs);
//        node.addFileAll(files);
////        node.removeFile(files.get(5));
////        node.removeFile(files.get(8));
//        node.getSubstitution().setOutput("OUT");
////        node.getSubstitution().setExpression(new RegularExpression("[3-8]"));
//        System.out.println(node.getInputFiles());
//        System.out.println(node.getOutputFiles());
//    }
//
//    public static void testMemberList() {
//        List<File> files = MemberNodeTest.generateFiles();
//        Substitution subs1 = new Substitution(new RegularExpression("[0,2,4,6,8]"), "even");
//        Substitution subs2 = new Substitution(new RegularExpression("[1,3,5,7,9]"), "odd");
//        Substitution subs3 = new Substitution(new RegularExpression("TEST"), "dir");
//        MemberList list = new MemberList();
//        list.addSubstitution(subs1);
//        list.addSubstitution(subs2);
////        list.addSubstitution(subs3);
//        list.addFileAll(files);
////    list.removeSubstitution(1);
////    list.removeFile(files.get(2));
////    list.addFile(files.get(2));
////    list.clearFiles();
//        System.out.println(list);
//        for (int i = 0; i < files.size(); i++){
//        System.out.println(list.getOutputFor(files.get(i)));
//        }
////    System.out.println(list.getInputFiles());
////    System.out.println(list.getOutputFiles());
//    }
//
//    public static void main(String[] args) {
////        testMemberNode();
//        testMemberList();
//    }
//
//}
