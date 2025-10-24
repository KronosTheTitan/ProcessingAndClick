package Core;

import Core.Math.Vector2;

public class Input {
    private static RenderContext context;

    public static void start(RenderContext pContext){
        context = pContext;
    }

    public static Vector2 mousePosition(){
        return new Vector2(context.mouseX,context.mouseY);
    }

    public static boolean keyPressed(){
        return context.keyPressed;
    }

    public static boolean keyPressed(char key){
        return context.keyPressed && context.key == key;
    }

    public static boolean mouseButton(int button){
        return context.mouseButton == button && context.mousePressed;
    }
}
