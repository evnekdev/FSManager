/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig;

import java.util.Comparator;

/**
 *
 * @author evnek
 */
public interface InversibleComparator<T> extends Comparator<T> {

    public boolean isInverse();

    public void setInverse(boolean inverse);

}
