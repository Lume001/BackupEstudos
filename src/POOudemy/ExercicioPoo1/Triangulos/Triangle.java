package POOudemy.ExercicioPoo1.Triangulos;

public class Triangle {

    double width;
    double height;

    public double area(){
        return width * height;
    }

    public double perimeter(){
        return 2 * (width+height);

    }

    public double diagonal(){
        double m = Math.sqrt(width*width+height*height);
        return m;

    }


}
