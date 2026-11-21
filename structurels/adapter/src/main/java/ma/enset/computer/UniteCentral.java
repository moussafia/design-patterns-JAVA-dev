package ma.enset.computer;

public class UniteCentral {

    private Vga vga;

    public void print(String message) {
        System.out.println("================== UC ====================");
        vga.print(message);
        System.out.println("================== UC ====================");
    }

    public void setVga(Vga vga) {
        this.vga = vga;
    }
}
