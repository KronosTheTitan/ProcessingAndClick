package Core;

import processing.core.PImage;

public class FileHandling {
    private static RenderContext context;

    public static void start(RenderContext pContext){
        context = pContext;
    }

    public static PImage loadImage(String FileName){
        return context.loadImage(FileName);
    }
}
