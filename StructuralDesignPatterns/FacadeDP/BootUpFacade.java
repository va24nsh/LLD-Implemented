package StructuralDesignPatterns.FacadeDP;

public class BootUpFacade {
    private PSU psu;
    private CPU cpu;
    private BIOS bios;
    private POST post;
    private BootLoader bl;
    private OSKernel osk;

    BootUpFacade() {
        this.psu = new PSU();
        this.cpu = new CPU();
        this.bios = new BIOS();
        this.post = new POST();
        this.bl = new BootLoader();
        this.osk = new OSKernel();
    }

    public void startSystem() {
        psu.init();
        cpu.reset();
        bios.startup();
        post.selfTest();
        bl.loader();
        osk.init();
    }
}
