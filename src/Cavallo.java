public class Cavallo extends Thread {
    private String name;
    private int lentezza;

    public Cavallo(String name, int lentezza) {
        super();
        this.name = name;
        this.lentezza = lentezza;
    }

    public int getLentezza() {
        return this.lentezza;
    }

    public void setLentezza(int lentezza) {
        this.lentezza = lentezza;
    }

    public void run() {
        System.out.println("Cavallo " + this.name + " comincia il suo galoppo.");

        for(int i = 1; i <= 10; ++i) {
            try {
                sleep(this.lentezza);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(this.name + " cavalca - passo " + i);
        }
        if(Main.getPrimo().equals("")){
            Main.setPrimo(this.name);
        }

    }
}