package uk.co.poggs.test;

public class GetResource {
    
    public GetResource() {

        var res1 = this.getClass().getResource("resource.txt");
        System.out.println("this.getClass().getResource() will return " + res1);
        
    }
    
}
