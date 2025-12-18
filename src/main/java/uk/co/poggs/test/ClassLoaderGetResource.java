package uk.co.poggs.test;

public class ClassLoaderGetResource {

    public ClassLoaderGetResource() {

        var res1 = this.getClass().getClassLoader().getResource("resource.txt");
        System.out.println("this.getClass().getClassLoader().getResource() will return " + res1);
        
    }
     
}
