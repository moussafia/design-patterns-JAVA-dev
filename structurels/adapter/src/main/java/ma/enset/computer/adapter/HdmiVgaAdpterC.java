package ma.enset.computer.adapter;

import ma.enset.computer.Hdmi;
import ma.enset.computer.Vga;

public class HdmiVgaAdpterC implements Vga {

    private Hdmi hdmi;

    @Override
    public void print(String message) {
        System.out.println("______________ Adapter Hdmi to VGA Composition ____________");
        hdmi.view(message.getBytes());
        System.out.println("______________ Adapter Hdmi to VGA Composition ____________");

    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }
}
