public class class_object {

       public static void main(String[] args) {
        pen p1 = new pen();//obj created
        p1.setColor("Blue");
        System.out.println(p1.color);
 
       } 

class pen{
        String color;
        int tip;
        void setColor(String newColor){
                color =newColor;
        }
        void setTip(int newTip){
                tip =newTip;
        }
}
class student {
        String name;
        int age;
        float percentage;
        void calacPercentage(int phy,int chem,int main){
                percentage = (phy+chem+math)/3;
        }
}
}