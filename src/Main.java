public class Main {
    public static void main(String[] args) {
        boolean startWithEgg = Math.random() < 0.5;
        EggOrChicken ec = new EggOrChicken(startWithEgg);

        Thread egg = new EggThread(ec);
        Thread chicken = new ChickenThread(ec);

        try {
            if (Math.random() < 0.5) {
                egg.start();
                Thread.sleep((int) (Math.random() * 200));
                chicken.start();
            } else {
                chicken.start();
                Thread.sleep((int) (Math.random() * 200));
                egg.start();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            egg.join();
            chicken.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if ("яйцо".equals(ec.getLast())) {
            System.out.println("Спор окончен. Победило яйцо");
        } else if ("курица".equals(ec.getLast())) {
            System.out.println("Спор окончен. Победила курица");
        } else {
            System.out.println("Ничья");
        }
    }
}

class EggThread extends Thread {
    private final EggOrChicken EOC;

    public EggThread(EggOrChicken EOC) {
        this.EOC = EOC;
    }

    @Override
    public void run() {
        EOC.sayEgg();
    }
}

class ChickenThread extends Thread {
    private final EggOrChicken EOC;

    public ChickenThread(EggOrChicken EOC) {
        this.EOC = EOC;
    }

    @Override
    public void run() {
        EOC.sayChicken();
    }
}

class EggOrChicken {
    private boolean egg;
    private String last = "";

    public EggOrChicken(boolean startWithEgg) {
        this.egg = startWithEgg;
    }

    public synchronized void sayEgg() {
        for (int i = 0; i < 5; i++) {
            while (!egg) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Яйцо");
            last = "яйцо";
            egg = false;

            try {
                Thread.sleep((int) (Math.random() * 300 + 100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            notify();
        }
    }

    public synchronized void sayChicken() {
        for (int i = 0; i < 5; i++) {
            while (egg) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Курица");
            last = "курица";
            egg = true;

            try {
                Thread.sleep((int) (Math.random() * 300 + 100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            notify();
        }
    }

    public String getLast() {
        return last;
    }
}

