package Core;

import java.util.ArrayList;
import java.util.List;

public class GameObject {
    List<GameObject> children = new ArrayList<GameObject>();

    public final void Render(RenderContext context){

        Draw(context);

        context.fill(255,0,255);
        for(GameObject child : children){
            child.Render(context);
        }
    }

    public void Draw(RenderContext context) {

    }

    public final void UpdateMain(){
        Update();

        for (GameObject child : children)
            child.UpdateMain();
    }

    public void Update(){

    }
}
