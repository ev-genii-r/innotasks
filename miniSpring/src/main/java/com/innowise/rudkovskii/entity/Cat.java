    package com.innowise.rudkovskii.entity;

    import com.innowise.rudkovskii.miniSpring.entity.customAnnotations.Autowired;
    import com.innowise.rudkovskii.miniSpring.entity.customAnnotations.Component;
    import lombok.Getter;
    import lombok.Setter;

    @Component
    public class Cat {

        @Getter
        @Setter
        private String name;

        @Autowired
        private Dog enemy;

        public void say(){
            System.out.println("meow!! My enemy is " + enemy.getName());
        }
    }
