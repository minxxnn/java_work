public class EntryCheck {
    public static void main(String[] args) {

        int     age     =17;
        boolean hasTicket       =true;
        boolean isVIP   =false;

        boolean canEnter = hasTicket && (age >= 18 || isVIP);

        System.out.println("나이    :"+age);
        System.out.println("티켓 보유 : "+hasTicket);
        System.out.println("VIP  : "+isVIP);
        System.out.println("입장 가능  : "+ canEnter);
    }
}
