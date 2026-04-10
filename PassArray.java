package Arrays.CatClass;
import java.util.ArrayList;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class PassArray 
{
    public static void main(String[]args)
    {
        ArrayList<String> food = new ArrayList<>();
        food.add("dry food");
        food.add("cat chow");
        
        Cat stormy = new Cat ("Stormy", food);
        
        System.out.println(stormy.toString());
    }
}

class Cat
{
    ArrayList<String> food;
    String name;
    
    public Cat(String name, ArrayList<String> food)
    {
        this.name = name;
        this.food = food;
    }
    
    public String toString()
    {
        String foodNames = "";
        
        for (String foodname:food)
        {
            foodNames = foodNames + foodname + ", ";
        }
        
        return "I am " + name + " and i love " + foodNames;
    }
}
