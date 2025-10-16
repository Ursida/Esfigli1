class esThreadFigli1 implements Runnable {
    esThreadFigli1() {
        Thread Dad = Thread.currentThread();
        Dad.setName("Thread principale");
        Dad.setPriority(10); // alta priorità
        System.out.println("Primo thread: " + Dad);


        Thread FiglioA = new Thread(this, "Thread figlio");
        FiglioA.setPriority(7); // bassa priorità
        System.out.println("\tThread figlio: " + FiglioA);

        Thread FiglioB = new Thread(this, "Thread figlio 2");
        FiglioB.setPriority(2); // bassa priorità
        System.out.println("\tThread figlio2: " + FiglioB);
        FiglioA.start();
        FiglioB.start();



        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrotto");
        }
        System.out.println(Thread.currentThread().getName() + " Terminato");
    }
    public void run() {
        try {
            for (int i = 1; i < 5; i++) {
                System.out.println("\t" + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("\tThread figlio" + Thread.currentThread().getName() + "Interrotto");
        }
        System.out.println("\t thread figlio" + Thread.currentThread().getName() + " terminato");
    }

    public static void main(String[] args) {
        new esThreadFigli1();
    }
}