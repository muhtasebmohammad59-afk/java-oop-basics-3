public class tester {
    public static void main (String[]args){
        trgilim a=new trgilim();
        System.out.println(a);
        a.setName("tyu");
        a.setEmail("tyuiop");
        a.setProfession("opop");
        a.setMarry("no");
        a.setWeight(123);
        a.setHeight(12345);
        a.setAddress("pppp");
        a.setId(234);
        a.setBirthday("20/12/2006");
        a.setPhonenumber(012345);
        System.out.println("name"+a.getName()+"email"+
                a.getEmail()+
                "profession"+a.getProfession()+"marry" +a.getMarry()+"wheigh"
                +a.getWeight()+"hight"+a.getHeight()+"address"
                +a.getAddress()+"id"
                +a.getId()+"birth"+a.getBirthday()+"phone"+a.getPhonenumber());
    }
}
