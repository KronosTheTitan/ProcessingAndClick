package Core.Math;

public class Mathf {
    public static float PI = (float)Math.PI;

    public static float abs(float f){
        return (float)Math.abs(f);
    }

    public static float log(float f){
        return (float)Math.log(f);
    }

    public static float cos(float f) {
        return (float)Math.cos(f);
    }

    public static float sin(float f){
        return (float)Math.sin(f);
    }

    public static float tan(float f){
        return (float)Math.tan(f);
    }

    public static float atan2(float y, float x){
        return (float)Math.atan2(y, x);
    }

    public static float min(float a, float b){
        return Math.min(a,b);
    }

    public static float max(float a, float b){
        return Math.max(a,b);
    }

    public static float sq(float f){
        return f*f;
    }
    public static float sqrt(float f){
        return (float)Math.sqrt(f);
    }
}