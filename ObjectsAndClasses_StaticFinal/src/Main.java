
public class Main {
  public static void main(String[] args) {
    Processor processor1 = new Processor(2.4,4, "ASUS", 1300);
    RAM ram1= new RAM("DDR5", 16, 50);
    Storage storage1 = new Storage(Storage.Type.SDD, 512,105.3);
    Display display1 = new Display(15.8, Display.Type.IPS, 251.5);
    Keyboard keyboard1 = new Keyboard("ROG GAMING",true, 202);

    Computer computer1 = new Computer("ASUS", "Rog Strix G15");
    computer1.setProcessor(processor1);
    computer1.setRAM(ram1);
    computer1.setStorage(storage1);
    computer1.setDisplay(display1);
    computer1.setKeyboard(keyboard1);


    Processor processor2 = new Processor(3.5,8, "ASUS", 1000);
    RAM ram2 = new RAM("DDR4", 32, 59);
    Storage storage2 = new Storage(Storage.Type.HDD, 1024,100);
    Display display2 = new Display(16.2, Display.Type.TN, 240);
    Keyboard keyboard2 = new Keyboard("TUF",false, 100);

    Computer computer2 = new Computer("ASUS", "TUF GAMING");
    computer2.setProcessor(processor2);
    computer2.setRAM(ram2);
    computer2.setStorage(storage2);
    computer2.setDisplay(display2);
    computer2.setKeyboard(keyboard2);

    System.out.println(computer1);
    System.out.println();
    System.out.println(computer2);
  }
}