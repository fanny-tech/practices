package NotificationSrvice;

public class Main {
    public static void main(String[]args){
        NotificationService service =new NotificationService();

        service.sendnotification("welcame student");
        service.sendnotification(1000);
        service.sendnotification(20.3);
    }
}
