/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import com.equi.EquiDATFrame;
import com.fig.gui.FigureMergerWithGUI;
import com.fig.gui.MergeFrame;
import com.phase.PhaseDATFrame;

/**
 *
 * @author evnek
 */
public class FactSageManagerWithGUI extends FactSageManagerWithSettings {

    public FactSageManagerWithGUI(){
//    this.merger = new MergeFrame(this).getMerger();
    }
    
    @Override
    protected void configureFigureMerger(){
//        System.out.println("FactSageManagerWithGUI.configureFigureMerger()");
    this.merger =  new MergeFrame(this).getMerger();
    super.configureFigureMerger();
//    new FigureMergerWithGUI();
    }
    @Override
    protected void actionEquilib() {
        // loads the Equilib Manager interface
        new EquiDATFrame(this);
    }

    @Override
    protected void actionPhaseDiagram() {
        // loads the Phase Diagram Manager interface
        new PhaseDATFrame(this);
    }

//    @Override
//    protected void actionFigure() {
//        // the action is already in the base class
//    }
}
