

class box{
    int width;
    int heigth;
    int depth;
    
    box(int w,int h,int d){
        width=w;
        heigth=h;
        depth=d;
    }
    
    int volume(){
        return width*heigth*depth;
    }
    
}
class Main{
    public static void main(String args[]){
        box b=new box(5,6,7);
        int result=b.volume();
        System.out.println("Volume of the Box:"+result);
    }
}
