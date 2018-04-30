/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig;

//import com.fig.MemberNode;
//import com.fig.Substitution;
import macro.FigureFile;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
//import java.util.ListIterator;

/**
 *
 * @author evnek
 * @param <T extends File>
 */
public class MemberList<T extends File> {
//    private final List<Substitution> substitutionList = new ArrayList<Substitution>();

    private final List<MemberNode> chain = new ArrayList<MemberNode>();
    private final List<T> files = new ArrayList<T>();

    private boolean doUpdate = true;

    public boolean addFileAll(Collection<T> files) {
        if (!this.chain.isEmpty()) {
//            System.out.println(this);
            boolean ans = this.chain.get(0).addFileAll(files);
//            System.out.println(this);
            if (!ans) {
                return ans;
            }
        }
        return this.files.addAll(files);
    }

    public boolean addFile(T file) {
        if (!this.chain.isEmpty()) {
            boolean ans = this.chain.get(0).addFile(file);
            if (!ans) {
                return ans;
            }
        }
        return this.files.add(file);
    }

    public boolean removeFile(T file) {
        if (!this.chain.isEmpty()) {
            boolean ans = this.chain.get(0).removeFile(file);
            if (!ans) {
                return ans;
            }
        }
        return this.files.remove(file);
    }

    public void clearFiles() {
        if (!this.chain.isEmpty()) {
            this.chain.get(0).clearFiles();
        }
        this.files.clear();
    }

    public List<T> getInputFiles() {
        return this.files;
    }

//    public List<T> getInputFor(){}
    public T getHead(T file) {
        if (!this.chain.isEmpty()) {
            return (T) this.chain.get(0).getHead(file);
        } else if (this.files.contains(file)) {
            return file;
//            return file;
//            try {
//                System.out.println(file.getClass());
//                System.out.println(((FigureFile) file).getOutputFile());
//                return ((FigureFile) file).getOutputFile();
//            } catch (ClassCastException exc) {
//                return file;
//            }
        } else {
            return null;
        }
    }

    public List<T> getOutputFiles() {
        if (!this.chain.isEmpty()) {
            return this.chain.get(this.chain.size() - 1).getOutputFiles();
        } else {
            return this.files;
        }
    }

    private void updateFrom(int index) {
        if (this.doUpdate) {
            for (int i = index; i < this.chain.size(); i++) {
                this.chain.get(i).update();
            }
        }
    }

    public int getNumberOfSubstitutions() {
        return this.chain.size();
    }
//    @Override

    public boolean addSubstitution(Substitution subs) {
        MemberNode node = new MemberNode(subs);
//        node.getSubstitution().addSubstitutionListener(this);
        if (!this.chain.isEmpty()) {
            MemberNode previous = this.chain.get(this.chain.size() - 1);
//            System.out.println(this);
//            System.out.println("MemberList.add, previous = " + previous);
//            node.addFileAll(previous.getOutputFiles());
            previous.setNext(node);
        } else {
            node.addFileAll(this.files);
//            System.out.println(this.files);
//            System.out.println(node);
        }
        return this.chain.add(node);
    }

//    @Override
    public void addSubstitution(int index, Substitution subs) {
        MemberNode node = new MemberNode(subs);
//        node.getSubstitution().addSubstitutionListener(this);

        if (index > 0) {
            MemberNode previous = this.chain.get(index - 1);
//            node.addFileAll(previous.getOutputFiles());
            previous.setNext(node);
        } else {
            node.addFileAll(this.files);
        }
        MemberNode next = null;
        if (index < this.chain.size()) {
            next = this.chain.get(index);
//            System.out.println(next);
        }
//        System.out.println(this);
        node.setNext(next);
        this.chain.add(index, node);
//        this.updateFrom(index + 1);
    }

//    @Override
    public boolean addSubstitutionAll(Collection<? extends Substitution> c) {
        this.doUpdate = false;
        int initialSize = this.chain.size();
        boolean isAdded = true;
        Iterator<? extends Substitution> iterator = c.iterator();
        while (iterator.hasNext()) {
            isAdded &= this.addSubstitution(iterator.next());
        }

        this.doUpdate = true;
        this.updateFrom(initialSize);
        return isAdded;
    }

//    @Override
//    public boolean addAll(int index, Collection<? extends Substitution> c) {
//        System.out.println("Not implemented yet.");
//        return false;
//    }
//    @Override
    public void clearSubstitutions() {
        this.chain.clear();
    }

//    @Override
//    public boolean contains(Object o) {
//        System.out.println("Not implemented yet.");
//        return false;
//    }
//    @Override
//    public boolean containsAll(Collection<?> c) {
//        System.out.println("Not implemented yet.");
//        return false;
//    }
//    @Override
//    public boolean equals(Object o) {
//    }
//    @Override
    public Substitution getSubstitution(int index) {
        return this.chain.get(index).getSubstitution();
    }

//    @Override
    public int indexOfSubstitution(Substitution subs) {
        for (int i = 0; i < this.chain.size(); i++) {
            if (subs == this.chain.get(i).getSubstitution()) {
                return i;
            }
        }
        return -1;
    }

//    @Override
    public boolean isNoSubstitutions() {
        return this.chain.isEmpty();
    }

//    @Override
//    public Iterator<Substitution> iterator() {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
    public int lastIndexOfSubstitution(Substitution subs) {
        for (int i = this.chain.size() - 1; i >= 0; i--) {
            if (subs == this.chain.get(i).getSubstitution()) {
                return i;
            }
        }

        return -1;
    }

//    @Override
//    public ListIterator<Substitution> listIterator() {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
//    public ListIterator<Substitution> listIterator(int index) {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
    public void removeSubstitution(int index) {
        MemberNode previous, next;
        if (index == 0) {
            if (this.chain.size() > 1) {
                next = this.chain.get(index + 1);
                next.clearFiles();
                next.addFileAll(this.files);
                this.chain.remove(index);
                return;
            }
        } else if (index == this.chain.size() - 1) {
            previous = this.chain.get(index - 1);
            previous.setNext(null);
        } else {
            previous = this.chain.get(index - 1);
            next = this.chain.get(index + 1);
            previous.setNext(next);
        }
        this.chain.remove(index);

    }

//    @Override
    public boolean removeSubstitution(Substitution subs) {
        int size = this.chain.size();
        for (int index = 0; index < size; index++) {
            if (subs == this.chain.get(index).getSubstitution()) {
                this.removeSubstitution(index);
                return true;
            }
        }
        return false;
    }

//    @Override
//    public boolean removeAll(Collection<?> c) {
//        System.out.println("Not implemented yet.");
//        return false;
//    }
//    @Override
//    public boolean retainAll(Collection<?> c) {
//        System.out.println("Not implemented yet.");
//        return false;
//    }
//    @Override
//    public Substitution set(int index, Substitution subs) {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
    public int sizeSubstitutions() {
        return this.chain.size();
    }

    public int getGroupIndex(T file) {
        if (this.chain.isEmpty()) {
            return this.files.indexOf(file);

        } else {
            return this.chain.get(0).getGroupIndex(file);
        }
    }

//    @Override
//    public List<Substitution> subList(int fromIndex, int toIndex) {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
//    public Object[] toArray() {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
//    public <T> T[] toArray(T[] a) {
//        System.out.println("Not implemented yet.");
//        return null;
//    }
//    @Override
//    public void memberChanged(ChainEvent event) {
//        int index = this.indexOf(event.getSource());
//        this.updateFrom(index + 1);
//    }
    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("Global output:\r\n");
        string.append(this.getOutputFiles());
        string.append("\r\nGlobal input:\r\n");
        string.append(this.getInputFiles());
        string.append("\r\n\r\n");
        for (int i = this.sizeSubstitutions() - 1; i >= 0; i--) {
            string.append("Index: ");
            string.append(i);
            string.append("\r\n");
            string.append(this.chain.get(i).toString());
            string.append("\r\n");
        }
        return string.toString();
    }
}
