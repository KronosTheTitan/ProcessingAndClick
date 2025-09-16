import Math.Vector2;

public class CursorFollower extends GameObject{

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