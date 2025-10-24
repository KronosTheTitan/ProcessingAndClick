package Core;

import processing.core.PApplet;
import java.util.ArrayList;
import Core.Math.Vector2;

public class RenderContext extends PApplet {
    private int width;
    private int height;

    private final ArrayList<GameObject> objects = new ArrayList<GameObject>();

    public RenderContext(int width, int height){
        this.width = width;
        this.height = height;
    }

    @Override
    public void settings() {
        size(width,height);
    }

    public void draw() {
        background(0);

        for (GameObject object : objects) {
            object.Render(this);
        }
    }

    public void update() {
        for (GameObject object : objects) {
            object.UpdateMain();
        }
    }

    public void AddGameObject(GameObject gameObject){
        objects.add(gameObject);
    }

    public void arc(Vector2 eclipse, Vector2 extents, float start, float stop){
        this.arc(eclipse.x, eclipse.y, extents.x, extents.y, start, stop);
    }

    public void arc(Vector2 eclipse, Vector2 extents, float start, float stop, int mode){
        this.arc(eclipse.x, eclipse.y, extents.x, extents.y, start, stop, mode);
    }

    public void circle(Vector2 position, float extent){
        this.circle(position.x, position.y, extent);
    }

    public void ellipse(Vector2 position, Vector2 extents){
        this.ellipse(position.x, position.y, extents.x, extents.y);
    }

    public void line(Vector2 start, Vector2 end){
        this.line(start.x, start.y, end.x, end.y);
    }

    public void point(Vector2 position){
        this.point(position.x, position.y);

    }

    public void quad(Vector2 a, Vector2 b, Vector2 c, Vector2 d){
        this.quad(a.x,a.y,b.x,b.y,c.x,c.y,d.x,d.y);
    }

    public void rect(Vector2 positions, Vector2 extents){
        this.rect(positions.x, positions.y, extents.x, extents.y);
    }

    public void rect(Vector2 positions, Vector2 extents, float r){
        this.rect(positions.x, positions.y, extents.x, extents.y, r);
    }

    public void rect(Vector2 positions, Vector2 extents, float tl, float tr, float br, float bl){
        this.rect(positions.x, positions.y, extents.x, extents.y, tl, tr, br, bl);
    }

    public void square(Vector2 position, float extent){
        this.square(position.x, position.y, extent);
    }

    public void triangle(Vector2 a, Vector2 b, Vector2 c){
        this.triangle(a.x,a.y,b.x,b.y,c.x,c.y);
    }

    public Vector2 mousePosition(){
        return new Vector2(mouseX, mouseY);
    }
}