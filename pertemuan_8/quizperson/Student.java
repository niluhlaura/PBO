// class turunan tingkat 2 ( mewarisi Person )
public class Student extends Person {
    String kampus;

    public void infoStudent() {
        infoPerson();
        System.out.println("Kampus  : " + kampus);
    }
}