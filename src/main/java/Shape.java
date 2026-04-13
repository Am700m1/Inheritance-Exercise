public class Shape {
    private String color;
    private boolean filled;

    public Shape(){
        this.color = "Green";
        this.filled = true;
    }

    public Shape(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public void setColor(String color){
        this.color = color;
    }

    public void setFilled(boolean filled){
        this.filled = filled;
    }

    public String getColor(){
        return color;
    }

    public boolean isFilled(){
        return filled;
    }

    public String toString(){
        if(filled) {
            return "A shape with color of " + color + " and filled";
        }
        else {
            return "A shape with color of " + color + " and Not filled";
        }
    }



}

