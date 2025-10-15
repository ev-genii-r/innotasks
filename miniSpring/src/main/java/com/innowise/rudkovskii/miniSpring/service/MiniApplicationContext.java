package com.innowise.rudkovskii.miniSpring.service;

import com.innowise.rudkovskii.miniSpring.entity.customAnnotations.Autowired;
import com.innowise.rudkovskii.miniSpring.entity.customAnnotations.Component;
import com.innowise.rudkovskii.miniSpring.entity.InitializingBean;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Provides bean container
 * Creates beans automatically
 * To creat bean mark object with @Component
 */
public class MiniApplicationContext {

    //path to find beans
    private String directory;

    //map of beans and their classes
    private Map<Class<?>, Object> beans;

    /**
     * Runs bean manipulating mechanism
     * @param directory path to find beans
     */
    public MiniApplicationContext(String directory){
        this.directory = directory;
        beans = scanDirectory(directory);
        injectDependencies(beans);
        initializeBeans(beans);
    }

    /**
     * Get bean from bean container
     * @param type type of bean
     * @return current bean
     */
    public Object getBean(Class<?> type){
        return beans.get(type);
    }

    /**
     * Find all beans by path
     * @param directory path to find beans
     * @return collection of beans and their classes
     */
    private Map<Class<?>, Object> scanDirectory(String directory){
        Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .forPackages(directory)
                        .setScanners(Scanners.TypesAnnotated)
        );
        Set<Class<?>> annotated = reflections.getTypesAnnotatedWith(Component.class);
        return annotated.stream().collect(Collectors.toMap(type -> type, type -> {
            try{
                return type.getDeclaredConstructor().newInstance();
            }catch (Exception ex){
                return null;
            }
        }));
    }

    /**
     * Find all fields in beans marked as @Autowired
     * and inject dependencies from bean container
     * @param beans bean container
     */
    private void injectDependencies(Map<Class<?>, Object> beans){
        beans.values().forEach(bean -> {
            for(Field field: bean.getClass().getDeclaredFields()){
                if(field.isAnnotationPresent(Autowired.class)){
                    field.setAccessible(true);
                    Class<?> type = field.getType();
                    try {
                        field.set(bean, beans.get(type));
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }

                }
            }
        });
    }

    /**
     * Find beans in container that implements InitializingBean interface
     * and runs afterPropertiesSet method
     * @param beans bean container
     */
    private void initializeBeans(Map<Class<?>, Object> beans) {
        beans.values().forEach(bean -> {
            if (bean instanceof InitializingBean) {
                try {
                    ((InitializingBean) bean).afterPropertiesSet();
                } catch (Exception e) {
                    throw new RuntimeException("Failed to initialize bean: "
                            + bean.getClass().getName(), e);
                }
            }
        });
    }
}
