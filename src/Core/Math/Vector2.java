package Core.Math;

public class Vector2 {
    public float x;
    public float y;

    public Vector2(float x,float y){
        this.x = x;
        this.y = y;
    }

    public Vector2 add(Vector2 right){
        return new Vector2(this.x + right.x, this.y + right.y);
    }

    public Vector2 sub(Vector2 right){
        return new Vector2(this.x - right.x, this.y - right.y);
    }

    public Vector2 mul(Vector2 right){
        return new Vector2(this.x * right.x, this.y * right.y);
    }

    public Vector2 mul(float right){
        return new Vector2(this.x * right, this.y + right);
    }

    public void normalize(){
        float l = length();

        if(l == 0)
            return;

        x = x/l;
        y = y/l;
    }

    public Vector2 normalized(){
        Vector2 output = new Vector2(x, y);
        output.normalize();
        return output;
    }

    public void setXY(float x, float y){
        this.x = x;
        this.y = y;
    }

    public float length(){
        return Mathf.sqrt((x*x) + (y*y));
    }

    public float dot(Vector2 b){
        return ((this.x * b.x) + (this.y * b.y));
    }

    public Vector2 normal(){
        Vector2 output = new Vector2(x * 0 - y * 1, x * 1 + y * 0);
        output.normalize();
        return output;
    }

    public Vector2 reflect(Vector2 normal){
        return this.sub( normal.mul((1 + 1) * dot(normal)));
    }

    public Vector2 reflect(Vector2 normal, float bounciness){
        return this.sub( normal.mul((1 + bounciness) * dot(normal)));
    }

    public void setAngleRadians(float f){
        float l = length();
        x = Mathf.cos(f);
        y = Mathf.sin(f);
        normalize();
        mul(l);
    }

    public float getAngleRadians(){
        return Mathf.atan2(y,x);
    }

    public void rotateRadians(float f){
        float xo = x;
        x = x * Mathf.cos(f) - y * Mathf.sin(f);
        y = xo * Mathf.sin(f) + y * Mathf.cos(f);
    }

    public void rotateAroundRadians(Vector2 point, float angle){
        Vector2 dist = sub(point);
        dist.rotateRadians(angle);
        dist = dist.add(point);
        this.x = dist.x;
        this.y = dist.y;
    }
}
