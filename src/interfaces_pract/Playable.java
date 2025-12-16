package interfaces_pract;

/*Write a Java program to create an interface Playable with a method play() 
 * that takes no arguments and returns void. 
 * Create three classes Football, Volleyball, that implement the Playable interface
 *  and override the play() method to play the respective sports.
*/
public interface Playable {
	
// method -1
      void Play();
      
//  public static String greet(); --This method requires a body instead of a semicolon
   
// method 2     
      public String Greet();

// method 3 - without default keyword error -Abstract methods do not specify a body    
      public default void Version() {
 System.out.println("From java version 8 we can use the normal methods in interface by using the default keyword");
      }
	

}
