import java.util.*;

public class Main {
    public static void main(String[] args) {
        long startTime, endTime;
        ArrayList<Student> students1 = new ArrayList<>();
        LinkedList<Student> students2 = new LinkedList<>();
        HashSet<Student> students3 = new HashSet<>();
        HashMap<Long, String> students4 = new HashMap<>();
        Deque<Student> students5=new ArrayDeque<>();
        for (long i = 1; i <= 10000000; i++) {
            Student newStudent = new Student(i, "meow" + i);
            students1.add(newStudent);
            students2.add(newStudent);
            students3.add(newStudent);
            students4.put(newStudent.getId(), newStudent.getName());
            students5.add(newStudent);
        }

        Student lastStudent = new Student(100000001, "meow100000001");
        Student firstStudent = new Student(0, "meow0");
//        ArrayLista

        System.out.println("ArrayList");
        startTime = System.nanoTime();
        students1.addLast(lastStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в конец:" + (endTime - startTime));
        startTime = System.nanoTime();
        students1.addFirst(firstStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в начало:" + (endTime - startTime));
        startTime = System.nanoTime();
        students1.removeFirst();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в начале:" + (endTime - startTime));
        startTime = System.nanoTime();
        students1.removeLast();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в конце:" + (endTime - startTime));
        startTime = System.nanoTime();
        startTime = System.nanoTime();
        students1.get(5000000).printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));
        startTime = System.nanoTime();
        students1.getLast().printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в конце:" + (endTime - startTime));

        System.out.println("\n");
//        LinkedList
        System.out.println("LinkedList");
        startTime = System.nanoTime();
        students2.addLast(lastStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в конец:" + (endTime - startTime));

        startTime = System.nanoTime();
        students2.addFirst(firstStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в начало:" + (endTime - startTime));

        startTime = System.nanoTime();
        students2.removeFirst();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в начале:" + (endTime - startTime));

        startTime = System.nanoTime();
        students2.removeLast();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в конце:" + (endTime - startTime));

        startTime = System.nanoTime();
        System.out.println("\n");

        startTime = System.nanoTime();
        students2.get(5000000).printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));

        startTime = System.nanoTime();
        students2.getLast().printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в конце:" + (endTime - startTime));

        System.out.println("\n");
//        HashSet
        System.out.println("HashSet");
        startTime = System.nanoTime();
        students3.add(lastStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в конец:" + (endTime - startTime));

        startTime = System.nanoTime();
        students3.add(firstStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в начало:" + (endTime - startTime));

        startTime = System.nanoTime();
        students3.remove(firstStudent);
        endTime = System.nanoTime();
        System.out.println("удаление элемента в начале:" + (endTime - startTime));
        startTime = System.nanoTime();
        students3.remove(lastStudent);
        endTime = System.nanoTime();
        System.out.println("удаление элемента в конце:" + (endTime - startTime));
        System.out.println("\n");
//        Student[] toArr=students3.toArray(new Student[students3.size()]);
//        System.out.println(students3.toArray(new Student[students3.size()])[5000000]);
        startTime = System.nanoTime();
        students3.toArray(new Student[students3.size()])[5000000].printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));
        startTime = System.nanoTime();
        students3.toArray(new Student[students3.size()])[10000000 - 1].printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));

        System.out.println("\n");
//        HashMap
        System.out.println("HashMap");
        startTime = System.nanoTime();
        students4.put(lastStudent.getId(), lastStudent.getName());
        endTime = System.nanoTime();
        System.out.println("добавление элемента в конец:" + (endTime - startTime));
        startTime = System.nanoTime();
        students4.put(firstStudent.getId(), firstStudent.getName());
        startTime = System.nanoTime();
        students4.remove(firstStudent.getId());
        endTime = System.nanoTime();
        System.out.println("удаление элемента в начале:" + (endTime - startTime));
        startTime = System.nanoTime();
        students4.remove(lastStudent.getId());
        endTime = System.nanoTime();
        System.out.println("удаление элемента в конце:" + (endTime - startTime));
//        students4.get(5000000);
//        students4.get(10000000);
        startTime = System.nanoTime();
        System.out.println("\n");
        startTime = System.nanoTime();
        System.out.print(students4.get(5000000l) + "\t");
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));
        startTime = System.nanoTime();
        System.out.println(students4.get(10000000l));
        endTime = System.nanoTime();
        System.out.println("взятие элемента в середине:" + (endTime - startTime));


//        System.out.println(students4);
//        for(Student el: students1){
//            el.printEl();
//        }

//        Deque students5=new
        System.out.println("\n");


        System.out.println("deque");
        startTime = System.nanoTime();
        students5.addLast(lastStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в конец:" + (endTime - startTime));
        startTime = System.nanoTime();
        students5.addFirst(firstStudent);
        endTime = System.nanoTime();
        System.out.println("добавление элемента в начало:" + (endTime - startTime));
        startTime = System.nanoTime();
        students5.removeFirst();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в начале:" + (endTime - startTime));
        startTime = System.nanoTime();
        students5.removeLast();
        endTime = System.nanoTime();
        System.out.println("удаление элемента в конце:" + (endTime - startTime));
        startTime = System.nanoTime();
        System.out.println("\n");
        startTime = System.nanoTime();
        students5.getLast().printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в конце:" + (endTime - startTime));
        startTime = System.nanoTime();
        students5.getFirst().printEl();
        endTime = System.nanoTime();
        System.out.println("взятие элемента в начале:" + (endTime - startTime));


    }
}