import Core.GameObject;
import Core.Math.Vector2;
import Core.RenderContext;

public class PerformanceOverlay extends GameObject {

    @Override
    public void Draw(RenderContext context){
        context.fill(100,100,100,200);
        context.rect(new Vector2(32, 32), new Vector2(256,128), 16);
        context.fill(255,0,0);
        context.textSize(32);
        context.text("FPS: " + context.frameRate,48,64);

        long memoryUsed = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        String unit = "B";

        if(memoryUsed > 1024){
            unit = "KB";
            memoryUsed /= 1024;
        }

        if(memoryUsed > 1024){
            unit = "MB";
            memoryUsed /= 1024;
        }

        if(memoryUsed > 1024){
            unit = "GB";
            memoryUsed /= 1024;
        }

        context.text("Memory: " + memoryUsed + unit,48, 96);
    }
}
