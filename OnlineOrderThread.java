class OnlineOrder extends Thread {
    public void run(){
        String orderTyping="Processing order....";
        System.out.println("Order Status: " );
        for (int i=0;i<3;i++){
            System.out.println(orderTyping);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }
        System.out.println("Order Completed!");
    }
}

public class OnlineOrderThread{
    public static void main(String[] args){
        OnlineOrder orderThread=new OnlineOrder();
        orderThread.start();    
    }
}