public class Animal {
    public static class Animal {
        void makesound() {
            System.out.println("Make sound");

        }
    }

    public static class dog extends Animal{
       @Override
        void makesound() {
            System.out.println("Bark");
        }
    }
    public static class cat extends Animal{
        @Override
        void makesound() {
            System.out.println("Meow");
        }
    }
    public static class cow extends Animal{
        @Override
        void makesound() {
            System.out.println("Moo");
        }
    }
    public static void main(String args[]){
        Animal [] animals = new Animal[3];
        animals[0] = new dog();
        animals[1] = new cat();
        animals[2] = new cow();
        for(Animal animal : animals){
            animal.makesound();
        }
    }
}
    


