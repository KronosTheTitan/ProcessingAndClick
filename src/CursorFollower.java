import Core.GameObject;
import Core.Input;
import Core.Math.Vector2;
import Core.RenderContext;

public class CursorFollower extends GameObject {

    Vector2 position = new Vector2(0,0);

    @Override
    public void Draw(RenderContext context){
        context.circle(position,16);
    }

    @Override
    public void Update() {
        position = Input.mousePosition();
    }
}