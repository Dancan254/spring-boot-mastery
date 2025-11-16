package com.javaguy.corespringconcepts.di;


import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Dependency Injection Demo Controller
 *
 * Demonstrates all three types of DI and their use cases
 */
@RestController
@RequestMapping("/demo/di")
@Slf4j
public class DIController {

    // Using constructor injection (best practice)
    private final OrderService orderService;
    private final NotificationService notificationService;
    private final BadPracticeService badPracticeService;
    private final ApplicationContext applicationContext;

    public DIController(OrderService orderService,
                        NotificationService notificationService,
                        BadPracticeService badPracticeService,
                        ApplicationContext applicationContext) {
        this.orderService = orderService;
        this.notificationService = notificationService;
        this.badPracticeService = badPracticeService;
        this.applicationContext = applicationContext;
        log.info("DIController created with constructor injection");
    }

    /**
     * Demo 1: Constructor Injection (BEST PRACTICE)
     * GET http://localhost:8080/demo/di/constructor
     */
    @GetMapping("/constructor")
    public Map<String, Object> demonstrateConstructorInjection() {
        log.info("=== Constructor Injection Demo ===");

        String result = orderService.processOrder(
                "ORDER-001",
                99.99,
                "customer@example.com"
        );

        orderService.demonstrateNonNullDependencies();

        Map<String, Object> response = new HashMap<>();
        response.put("injectionType", "Constructor Injection");
        response.put("description", "BEST PRACTICE - Use for required dependencies");
        response.put("result", result);
        response.put("advantages", new String[]{
                "✅ Immutable (final fields)",
                "✅ Required dependencies are clear",
                "✅ Easy to test",
                "✅ Prevents NullPointerException",
                "✅ Detects circular dependencies"
        });
        response.put("when", "Always use for required dependencies");

        return response;
    }

    /**
     * Demo 2: Setter Injection (OPTIONAL DEPENDENCIES)
     * GET http://localhost:8080/demo/di/setter
     */
    @GetMapping("/setter")
    public Map<String, Object> demonstrateSetterInjection() {
        log.info("=== Setter Injection Demo ===");

        notificationService.sendNotification("user123", "Your order is ready!");

        Map<String, Object> response = new HashMap<>();
        response.put("injectionType", "Setter Injection");
        response.put("description", "Use for optional dependencies");
        response.put("result", "Notification sent using available services");
        response.put("advantages", new String[]{
                "✅ Optional dependencies (won't fail if missing)",
                "✅ Can change dependencies at runtime",
                "✅ Helps with circular dependencies"
        });
        response.put("disadvantages", new String[]{
                "❌ Dependencies can be null",
                "❌ Not immutable",
                "❌ Object can be in invalid state"
        });
        response.put("when", "Only for truly optional dependencies");

        return response;
    }

    /**
     * Demo 3: Field Injection (ANTI-PATTERN - DON'T USE!)
     * GET http://localhost:8080/demo/di/field
     */
    @GetMapping("/field")
    public Map<String, Object> demonstrateFieldInjection() {
        log.info("=== Field Injection Demo (Anti-Pattern) ===");

        badPracticeService.doSomething();

        Map<String, Object> response = new HashMap<>();
        response.put("injectionType", "Field Injection");
        response.put("description", "⚠️ ANTI-PATTERN - Avoid in production!");
        response.put("result", "Works, but has many problems");
        response.put("disadvantages", new String[]{
                "❌ Cannot create instance without Spring",
                "❌ Hard to test",
                "❌ Dependencies are hidden",
                "❌ Can be null",
                "❌ Cannot use final",
                "❌ Harder to detect circular dependencies"
        });
        response.put("when", "NEVER in production code!");

        return response;
    }

    /**
     * Demo 4: Comparison of all three types
     * GET http://localhost:8080/demo/di/comparison
     */
    @GetMapping("/comparison")
    public Map<String, Object> compareInjectionTypes() {
        log.info("=== Comparing All Injection Types ===");

        Map<String, Object> response = new HashMap<>();

        Map<String, Object> constructor = new HashMap<>();
        constructor.put("usage", "Always (default choice)");
        constructor.put("testability", "Easy - just call constructor");
        constructor.put("immutability", "Yes (final fields)");
        constructor.put("nullSafety", "Yes");
        constructor.put("visibility", "Clear - in constructor signature");
        constructor.put("rating", "⭐⭐⭐⭐⭐");

        Map<String, Object> setter = new HashMap<>();
        setter.put("usage", "Optional dependencies only");
        setter.put("testability", "Medium - need to call setters");
        setter.put("immutability", "No");
        setter.put("nullSafety", "No - must check for null");
        setter.put("visibility", "Medium - in setter methods");
        setter.put("rating", "⭐⭐⭐");

        Map<String, Object> field = new HashMap<>();
        field.put("usage", "NEVER!");
        field.put("testability", "Hard - need mocking framework");
        field.put("immutability", "No");
        field.put("nullSafety", "No");
        field.put("visibility", "Poor - hidden in class");
        field.put("rating", "⭐");

        response.put("constructorInjection", constructor);
        response.put("setterInjection", setter);
        response.put("fieldInjection", field);
        response.put("recommendation", "Always use CONSTRUCTOR INJECTION for required dependencies!");

        return response;
    }

    /**
     * Demo 5: Show beans in IoC container
     * GET http://localhost:8080/demo/di/beans
     */
    @GetMapping("/beans")
    public Map<String, Object> showBeansInContainer() {
        log.info("=== Showing Beans in IoC Container ===");

        String[] beanNames = applicationContext.getBeanDefinitionNames();

        Map<String, Object> response = new HashMap<>();
        response.put("totalBeans", beanNames.length);
        response.put("containerType", applicationContext.getClass().getSimpleName());
        response.put("description", "Spring IoC Container manages all these beans");

        // Show our custom beans
        String[] ourBeans = java.util.Arrays.stream(beanNames)
                .filter(name -> name.contains("Service") || name.contains("Controller"))
                .filter(name -> !name.contains("spring"))
                .toArray(String[]::new);

        response.put("ourCustomBeans", ourBeans);
        response.put("explanation", "IoC Container created all these objects and injected dependencies");

        return response;
    }
}