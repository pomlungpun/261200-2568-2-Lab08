public class Square implements Runnable {
    String color;
    double x;
    double y;


    public Square(String color, double x , double y){
        this.color = color;
        this.x = x;
        this.y = y;


    }

    public void run(){
        Turtle onepen = new Turtle(this.x, this.y);
        onepen.penColor(color);
        onepen.width(5);
        onepen.speed(50);

        // วนลูป 6 ครั้ง สำหรับรูป 6 เหลี่ยม
        for (int i = 0; i < 6; i++) {
            onepen.forward(60);    // เดินหน้า 60 หน่วย (ความยาวด้าน)
            onepen.left(60);       // เลี้ยวซ้าย 60 องศา (360/6)
        }
    }

}
