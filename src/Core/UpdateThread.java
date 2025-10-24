package Core;

public class UpdateThread extends Thread {
    RenderContext context;
    public UpdateThread(RenderContext context){
        this.context = context;
    }

    public void run(){

        while (true) {
            context.update();

            if(Input.keyPressed('p'))
                break;
        }
    }
}
