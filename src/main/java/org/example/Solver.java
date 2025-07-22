package org.example;

public class Solver {
    private final int target;
    private final Bucket bucket1;
    private final Bucket bucket2;
    private final Printer printer;
    private final WaterCounter waterCount;

    public void solve() {

        if (isSolver()) {
            while (bucket1.getCurrent() != target && bucket2.getCurrent() != target) {
                if (target == bucket1.getCapacity() + bucket2.getCapacity()) {
                    printer.print("С помощью двух ведер " + bucket1.getCapacity() + " л и " + bucket2.getCapacity() + "л можно получить цель (" + target + ")л сразу");
                    waterCount.addForCounting(target);
                    break;
                }
                if (target == bucket1.getCapacity() || target == bucket2.getCapacity()) {
                    printer.print("цель (" + target + ")л можно получить сразу из одного ведра");
                    waterCount.addForCounting(target);
                    break;
                }
                if (bucket1.getCurrent() == 0) {
                    bucket1.fill();
                    waterCount.addForCounting(bucket1.getCurrent());
                    printer.print("Наполнили " + bucket1.getCapacity() + "л ведро");
                }
                int perelitoVodichki;
                if (bucket1.getCurrent() < bucket2.getCapacity()) {
                    perelitoVodichki = bucket2.pourInto(bucket1);
                    printer.print("Перелили " + perelitoVodichki + "л из " + bucket1.getCapacity() + "л в " + bucket2.getCapacity() + "л");
                    printer.print(bucket1.getCurrent() + "/" + bucket1.getCapacity() + " | " + bucket2.getCurrent() + "/" + bucket2.getCapacity());
                } else {
                    perelitoVodichki = bucket1.pourInto(bucket2);
                    printer.print("Перелили " + perelitoVodichki + "л из " + bucket2.getCapacity() + "л в " + bucket1.getCapacity() + "л");

                    printer.print(bucket1.getCurrent() + "/" + bucket1.getCapacity() + " | " + bucket2.getCurrent() + "/" + bucket2.getCapacity());
                }
                if (bucket2.getCurrent() == bucket2.getCapacity()) {
                    bucket2.empty();
                    printer.print("Опустошили " + bucket2.getCapacity() + "л ведро");
                    printer.print(bucket1.getCurrent() + "/" + bucket1.getCapacity() + " | " + bucket2.getCurrent() + "/" + bucket2.getCapacity());
                }
            }
            printer.print("Решено!");
            printer.print("Воды использовано: " + waterCount.getWaterCount() + "л");
        } else {
            printer.print("Нет решения!");
        }
    }

    public boolean isSolver() {
        if (target == 0)
            return false;
        if (bucket1.getCapacity() + bucket2.getCapacity() < target)
            return false;
        return target % MathUtils.gcd(bucket1.getCapacity(), bucket2.getCapacity()) == 0;
    }

    public Solver(int target, int capacity1, int capacity2, Printer printer) {
        this.target = target;
        this.bucket1 = new Bucket(capacity1);
        this.bucket2 = new Bucket(capacity2);
        this.printer = printer;
        this.waterCount = new WaterCounter();
    }
}
