package states;

public class OutOfServiceState extends BaseATMState{
    public OutOfServiceState(){
        System.out.println("ATM is currently OUT OF SERVICE!!!");
        System.out.println("Please come back later.");
    }
}
