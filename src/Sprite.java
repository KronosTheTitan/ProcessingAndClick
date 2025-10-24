import Core.FileHandling;
import Core.GameObject;
import Core.RenderContext;
import processing.core.PImage;
import Core.Math.Vector2;

public class Sprite extends GameObject {
    PImage image;
    Vector2 position;
    Vector2 extents;

    public Sprite(String filename, Vector2 position){
        image = FileHandling.loadImage(filename);
        this.position = position;
        this.extents = new Vector2(image.width, image.height);
    }

    public Sprite(String filename, Vector2 position, Vector2 extents){
        image = FileHandling.loadImage(filename);
        this.position = position;
        this.extents = extents;
    }

    @Override
    public void Draw(RenderContext context) {
        context.image(image,position.x, position.y, extents.x, extents.y);
    }
}
