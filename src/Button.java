import Core.GameObject;
import Core.Input;
import Core.RenderContext;
import processing.core.PImage;
import Core.Math.Vector2;

public class Button extends GameObject {
    public Vector2 position;
    public Vector2 extents;

    public PImage base;
    public PImage hover;

    public boolean hovered;

    @Override
    public void Draw(RenderContext context) {
        if(hovered)
            context.image(hover, position.x, position.y, extents.x, extents.y);
        else
            context.image(base, position.x, position.y, extents.x, extents.y);
    }

    @Override
    public void Update() {
        Vector2 mousePos = Input.mousePosition();

        if(mousePos.x > position.x && mousePos.x < position.x + extents.x){
            if(mousePos.y > position.y && mousePos.y < position.y + extents.y){
                hovered = true;

                if(Input.mouseButton(0))
                    OnClick();
            }
            else {
                hovered = false;
            }
        }
        else{
            hovered = false;
        }
    }

    public void OnClick(){

    }
}
