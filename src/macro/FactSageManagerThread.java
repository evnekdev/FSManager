/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

/**
 *
 * @author evnek
 */
public class FactSageManagerThread extends Thread {

    private final FactSageManager manager;

    public FactSageManagerThread() {
        this.manager = new FactSageManager();
    }

    @Override
    public void run() {
        this.manager.performEquilibCalculation();
        this.manager.performPhaseDiagramCalculation();
    }

    public FactSageManager getManager() {
        return this.manager;
    }
}
