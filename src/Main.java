import Core.Input;
import Core.RenderContext;
import Core.RenderThread;
import Core.UpdateThread;

public class Main {
    public static void main(String[] args) {
        RenderContext context = new RenderContext(1280,720);

        Input.start(context);

        CursorFollower follower = new CursorFollower();
        PerformanceOverlay overlay = new PerformanceOverlay();
        context.AddGameObject(follower);
        context.AddGameObject(overlay);

        Thread renderThread = new RenderThread(context);
        Thread updateThread = new UpdateThread(context);

        renderThread.start();
        updateThread.start();
    }
}