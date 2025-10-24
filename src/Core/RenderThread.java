package Core;

import processing.core.PApplet;

public class RenderThread extends Thread {
    RenderContext context;
    String[] processingArgs = {"ProcessingAndClick"};
    public RenderThread(RenderContext context){
        this.context = context;
    }

    public void run(){
        PApplet.runSketch(processingArgs,context);
    }
}
