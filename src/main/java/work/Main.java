package work;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Согласно выводу информации на консоль:
//а) Экземпляр класса Person создается в момент создание context. По умолчанию lazy-init = false.
//б) Создается 1 экземпляр класса Person (scope по умолчанию - singleton) даже при нескольких вызовах бина - getBean.
public class Main {
    public static void main(String[] args) {
        System.out.println("===Старт===");

        System.out.println("===Старт: создать context===");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("===Финиш: создать context===");

        System.out.println("===Старт: 1 вызов getBean===");
        Person person = context.getBean(Person.class);
        System.out.println("===Финиш: 1 вызов getBean===");

        System.out.println("===Старт: 2 вызов getBean===");
        Person person2 = context.getBean(Person.class);
        System.out.println("===Финиш: 2 вызов getBean===");

        System.out.println("===Старт: печать результатов===");
        System.out.println(person.toString());
        System.out.println(person2.toString());
        System.out.println("===Финиш: печать результатов===");

        System.out.println("===Проверка, что экземпляр класса был создан только 1===");
        System.out.println(person==person2);

        System.out.println("===Финиш===");

    }
}