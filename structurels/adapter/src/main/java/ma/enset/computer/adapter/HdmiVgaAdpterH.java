package ma.enset.computer.adapter;

import ma.enset.computer.Hdmi;
import ma.enset.computer.Tv;
import ma.enset.computer.Vga;

public class HdmiVgaAdpterH extends Tv implements Vga {


    @Override
    public void print(String message) {
        System.out.println("______________ Adapter Hdmi to VGA inheritance ____________");
        super.view(message.getBytes());
        System.out.println("______________ Adapter Hdmi to VGA inheritance ____________");

    }

}
