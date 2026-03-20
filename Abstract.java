/*
 * Abstract class concept
 * Abstract class can have abstract or non-abstract methods but interface has by default all abstract method
 *
abstract class Car
{
    public abstract void drive();
    public void playMusic()
    {
        System.out.println("Play Music");
    }
}

class WagonR extends Car
{
    public void drive()
    {
        System.out.println("Driving Car");
    }

    public void handBrake()
    {
        System.out.println("Applying hand brake");
    }
}
*/

/* Replace Abstract class with interface
 * Interface does not use class keyword. We also cant create object of this.
 *
 */
interface Car
{
    void drive();
    void playMusic();
}

class WagonR implements Car
{
    public void drive()
    {
        System.out.println("Driving Car");
    }

    public void playMusic()
    {
        System.out.println("Play Music");
    }

    public void handBrake()
    {
        System.out.println("Applying hand brake");
    }
}

class Abstract {
    public static void main(String arg[])
    {
        System.out.println("Abstract Class understanding");
        //Car c = new Car();//Cannot instantiate the abstract class
        WagonR c = new WagonR();
        c.drive();
        c.playMusic();
        c.handBrake();
    }
} 
