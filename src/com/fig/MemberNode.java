/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig;

//import com.fig.SubstitutionListener;
//import com.fig.Substitution;
//import calc.FigureFile;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author evnek
 * @param <T extends File>
 */
public class MemberNode<T extends File> implements SubstitutionListener {

//    private MemberNode previous;
    private MemberNode next;
    private final List<Element> elements = new ArrayList<Element>();
    private Substitution subs;

    public MemberNode(Substitution subs) {
        this.setSubstitution(subs);
    }

//    public MemberNode(Substitution subs, MemberNode previous) {
////        this.previous = previous;
//        this.subs = subs;
////        this.update();
//    }
    public Substitution getSubstitution() {
        return this.subs;
    }

    public void setSubstitution(Substitution subs) {
        if (null == subs) {
            return;
        }
        this.subs = subs;
        this.subs.addSubstitutionListener(this);
        this.update();
    }

    public List<T> getInputFiles() {
        List<T> files = new ArrayList<T>();
        Iterator<Element> iterator = this.elements.iterator();
        while (iterator.hasNext()) {
            files.addAll(iterator.next().getFiles());
        }

        return files;
    }

    public List<T> getOutputFiles() {
        List<T> files = new ArrayList<T>();
        Iterator<Element> iterator = this.elements.iterator();
        while (iterator.hasNext()) {
            files.add((T) iterator.next().getOutput());
        }

        return files;
    }

    public T getHead(T file) {
        T out;
        for (int i = 0; i < this.elements.size(); i++) {
            if (this.elements.get(i).contains(file)) {
                out = (T) this.elements.get(i).getOutput();
                if (null != this.getNext()) {
                    return (T) this.getNext().getHead(out);
                } else {
                    return out;
                }
            }
        }
        return null;
    }

    public int getGroupIndex(T file) {
        int size = this.elements.size();
        for (int i = 0; i < size; i++) {
            if (this.elements.get(i).contains(file)) {
                if (null == this.getNext()) {
                    return i;
                } else {
                    return this.getNext().getGroupIndex(this.elements.get(i).getOutput());
                }
            }
        }

//        if (null != this.getNext()) {
//            return this.getNext().getGroupIndex(file);
//        } else {
//            int size = this.elements.size();
//            for (int i = 0; i < size; i++) {
//                if (this.elements.get(i).contains(file)) {
//                    return i;
//                }
//            }
//        }
        return -1;
    }

    public void update() {
        List<T> files = this.getInputFiles();
        this.elements.clear();
        this.addFileAll(files);
        if (null != this.getNext()) {
            this.getNext().update();
        }
    }
//    private void update() {
//        List<? extends File> files = new ArrayList<? extends File>();
//        if (null == this.getPrevious()) {
//            Iterator<Element> iterator = this.elements.iterator();
//            while (iterator.hasNext()) {
//                files.addAll(iterator.next().getFiles());
//            }
//
//        } else {
//            Iterator<Element> iterator = this.getPrevious().elements.iterator();
//            while (iterator.hasNext()) {
//                files.add(iterator.next().getOutput());
//            }
//        }
//        
//        if (null != this.getNext()){
//        this.getNext().update();
//        }
//    }
//    public void setPrevious(MemberNode previous){
//    this.previous = previous;
//    if (null != previous){
//    previous.next = this;
//    }
//    this.update();
//    }
//    

    public void setNext(MemberNode next) {
        this.next = next;
        if (null != next) {
            next.clearFiles();
            next.addFileAll(this.getOutputFiles());
//            next.update();
        }
    }
//    public MemberNode getPrevious() {
//        return this.previous;
//    }
//    

    public MemberNode getNext() {
        return this.next;
    }
//    public void addSubstitution(Substitution subs) {
//        MemberNode previousNew = new MemberNode(subs, this.previous);
//        previousNew.elements.addAll(this.elements);
//        this.update();
//    }
//    public boolean removeSubstitution(Substitution subs) {
//        if (this.subs == subs){
//        if (null == this.getPrevious()){}
//        else if (null == this.getNext()){
//        this = this.getPrevious();
//        }
//        else {
//        this.getNext().setPrevious(this.getPrevious());
//        }
//        }
//        else {
//        if (null == this.getPrevious()){
//        return false;
//        }
//        else {
//        return this.getPrevious().removeSubstitution(subs);
//        }
//        }
//        if (null == this.getPrevious()) {
//            if (this.subs == subs) {
//                if (null == this.getNext()){
//                // the only node in the chain
//                this.subs = new Substitution();
//                this.update();
//                }
//                else {
//                // it is the first node, there is at least another after
//                
//                }
//            } else {
//                return false;
//            }
//        } else {
//            return this.getPrevious().removeSubstitution(subs);
//        }

    public boolean addFileAll(Collection<T> files) {
        if (null == files) {
            return false;
        }
        boolean isAdded = true;
        Iterator<T> iterator = files.iterator();
        while (iterator.hasNext()) {
            isAdded &= this.addFile(iterator.next());
        }

        return isAdded;
    }

    public boolean addFile(File file) {
//        if (null == this.getPrevious()) {
        Iterator<Element> iterator = this.elements.iterator();
        boolean answer;
        while (iterator.hasNext()) {
            answer = iterator.next().addFile(file);
            if (answer) {
                return answer;
            }
        }
        Element elem = new Element(this.subs, this.subs.apply(file));
        elem.addFile(file);
        this.elements.add(elem);
        if (null != this.getNext()) {
            this.getNext().addFile(elem.getOutput());
//            this.getNext().update();
        }
        return true;
//        } else {
//            return this.getPrevious().addFile(file);
//        }
    }

    public boolean removeFile(File file) {
//        if (null == this.getPrevious()) {
        Iterator<Element> iterator = this.elements.iterator();
        boolean answer;
        Element current;
        while (iterator.hasNext()) {
            current = iterator.next();
            answer = current.removeFile(file);
            if (answer) {
                if (current.isEmpty()) {
                    this.elements.remove(current);
                    if (null != this.getNext()) {
                        this.getNext().removeFile(current.getOutput());
//                        this.getNext().update();
                    }
                }
                return answer;
            }
        }
        return false;
//        } else {
//            return this.getPrevious().removeFile(file);

//}
    }

    public void clearFiles() {
        this.elements.clear();
        if (null != this.getNext()) {
            this.getNext().clearFiles();
//            this.getNext().update();
        }
//        Iterator<Element> iterator = this.elements.iterator();        
//        while (iterator.hasNext()) {
//            iterator.next().clear();
//        }
    }

    @Override
    public void substitutionChanged(SubstitutionEvent event) {
//        System.out.println("substitutionChanged");
        this.update();
    }

    private String getIdentifier() {
        return super.toString();
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("MemberNode: ");
        string.append(this.getIdentifier());
        string.append("\r\n");
        string.append("Substitution: ");
        string.append(this.getSubstitution().toString());
        string.append("\r\n");
        string.append("Next: ");
        if (null != this.getNext()) {
            string.append(this.getNext().getIdentifier());
        } else {
            string.append("null");
        }
        string.append("\r\n");
        string.append("Output Files:\r\n");
        string.append(this.getOutputFiles().toString());
        string.append("\r\n");
        string.append("Input Files:\r\n");
        string.append(this.getInputFiles().toString());
        string.append("\r\n\r\n");
        return string.toString();
    }
}

class Element<T extends File> {

    private final List<T> input = new ArrayList<T>();
    private final T output;
    private final Substitution subs;

    public Element(Substitution subs, T outputFile) {
        this.subs = subs;
        this.output = outputFile;
    }

    public boolean addFile(T file) {
        if (this.output.equals(this.subs.apply(file))) {
            this.input.add(file);
            return true;
        }
        return false;
    }

    public boolean removeFile(T file) {
        return this.input.remove(file);
    }

    public boolean contains(T file) {
        return this.input.contains(file);
    }

    public List<T> getFiles() {
        return this.input;
    }

    public T getOutput() {
        return this.output;
    }

    public void clear() {
        this.input.clear();
    }

    public boolean isEmpty() {
        return this.input.isEmpty();
    }
}
