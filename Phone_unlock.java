class Phone_unlock {
    void unlock() {
        System.out.println("Phone Unlocked");
    }
}

class Face extends Phone_unlock {
    @Override  // optional but recommended
    void unlock() {
        System.out.println("Phone Unlocked using Face Recognition");
    }
}

public class Main {
    public static void main(String[] args) {
        Phone_unlock phone1 = new Phone_unlock();
        phone1.unlock();  // Calls parent method

        Face phone2 = new Face();
        phone2.unlock();  // Calls overridden method
    }
}
