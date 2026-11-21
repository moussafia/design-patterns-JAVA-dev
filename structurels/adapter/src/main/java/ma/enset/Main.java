package ma.enset;

import ma.enset.computer.*;
import ma.enset.computer.adapter.HdmiVgaAdpterC;
import ma.enset.computer.adapter.HdmiVgaAdpterH;

public class Main {
    public static void main(String[] args) {

        UniteCentral uniteCentral = new UniteCentral();
        uniteCentral.setVga(new Ecran());
        uniteCentral.print("hello mohammed");

        uniteCentral.setVga(new VideoProjecteur());
        uniteCentral.print("hello mohammed");


        //  Adapter Hdmi to VGA Composition
        HdmiVgaAdpterC hdmiVgaC = new HdmiVgaAdpterC();
        hdmiVgaC.setHdmi(new Tv());
        uniteCentral.setVga(hdmiVgaC);
        uniteCentral.print("hello HDMI TO VGA COMPOSITION");

        //  Adapter Hdmi to VGA Heritage
        HdmiVgaAdpterH hdmiVgaH = new HdmiVgaAdpterH();
        uniteCentral.setVga(hdmiVgaH);
        uniteCentral.print("hello HDMI TO VGA inheritance");

        //super vp vga
        uniteCentral.setVga(new SuperVP());
        uniteCentral.print("hello Super VP TO VGA");

        HdmiVgaAdpterC hdmiVgaVP = new HdmiVgaAdpterC();
        hdmiVgaVP.setHdmi(new SuperVP());
        uniteCentral.setVga(hdmiVgaVP);
        uniteCentral.print("Super vp with hdmi to vga");
    }
}