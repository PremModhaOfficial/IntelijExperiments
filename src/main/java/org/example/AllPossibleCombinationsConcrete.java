package org.example;

/**
 * A comprehensive Java concrete class demonstrating every valid and meaningful
 * combination of modifiers for a class and its members.
 *
 * Class-level Modifiers:
 * A concrete class can be `public` or package-private.
 * It can be `final` to prevent extension, or non-final to allow it.
 * It can also be `strictfp`.
 *
 * This example is declared as 'public', 'final', and 'strictfp' and implements
 * the AllPossibleCombinations interface.
 */
public class AllPossibleCombinationsConcrete implements InterfacePractice {

    // =========================================================================
    // 1. FIELDS (Instance and Static Variables)
    // Fields can have any access modifier and can be combined with `static`,
    // `final`, `transient`, and `volatile`.
    // =========================================================================

    // --- Access Modifiers ---
    public String publicField = "Accessible everywhere";
    protected int protectedField = 10; // Accessible in package and subclasses (if not final)
    double packagePrivateField = 20.0; // Accessible only within the package
    private boolean privateField = true; // Accessible only within this class

    // --- `static` Fields (Class variables) ---
    public static final String CONSTANT = "This is a class constant";
    protected static int protectedStaticCounter = 0;
    private static final long privateStaticFinalField = System.currentTimeMillis();

    // --- `final` Fields ---
    // Must be initialized here, in an initializer block, or in the constructor.
    public final String finalField;

    // --- `volatile` Field ---
    // Guarantees that changes to this field are always visible to other threads.
    public volatile boolean isProcessing = false;

    // --- `transient` Field ---
    // This field is excluded when the object is serialized.
    private transient String temporaryCache = "This data won't be saved.";

    // =========================================================================
    // 2. INITIALIZER BLOCKS
    // =========================================================================

    /** Static initializer: runs once when the class is first loaded by the JVM. */
    static {
        System.out.println("Concrete class static block executed.");
        protectedStaticCounter = 1;
    }

    /**
     * Instance initializer: runs every time an instance is created, right before
     * the constructor.
     */
    {
        System.out.println("Concrete class instance initializer executed.");
        // `final` fields can be initialized here.
        this.finalField = "Initialized in the instance block";
    }

    // =========================================================================
    // 3. CONSTRUCTORS
    // Constructors for a concrete class can be public, protected, or private.
    // =========================================================================

    /** Public constructor: allows anyone to create an instance of this class. */
    public AllPossibleCombinationsConcrete() {
        System.out.println("Public constructor executed.");
    }

    /**
     * Private constructor: prevents creating an instance from outside the class.
     * Often used in Singleton patterns or for factory methods.
     */
    private AllPossibleCombinationsConcrete(String privateInit) {
        System.out.println("Private constructor executed with: " + privateInit);
    }

    /** A static factory method that can call the private constructor. */
    public static AllPossibleCombinationsConcrete createWithPrivateConstructor() {
        return new AllPossibleCombinationsConcrete("FactoryInit");
    }

    // =========================================================================
    // 4. IMPLEMENTED METHODS FROM INTERFACE
    // This class must provide concrete implementations for all abstract methods
    // from the `AllPossibleCombinations` interface.
    // =========================================================================

    // =========================================================================
    // 5. CONCRETE METHODS
    // Methods specific to this class.
    // =========================================================================

    /**
     * A public final method cannot be overridden (since the class is final, this is
     * redundant).
     */
    public final void getInfo() {
        System.out.println("This is a final method in a final class.");
    }

    /** A static method belongs to the class itself. */
    public static void classUtility() {
        System.out.println("This is a static utility method in the concrete class.");
    }

    /**
     * A synchronized method ensures that only one thread can execute it at a time
     * on an instance.
     */
    public synchronized void threadSafeAction() {
        System.out.println("Executing a thread-safe instance method.");
    }

    /** A synchronized static method locks on the class object, not the instance. */
    public static synchronized void threadSafeStaticAction() {
        System.out.println("Executing a thread-safe static method.");
    }

    /** A private method is a helper only usable within this class. */
    private void internalProcessing() {
        System.out.println("Performing internal processing.");
    }

    /**
     * A native method's implementation is in a different language (e.g., C/C++).
     */
    public native long getSystemTime();

    @Override
    public void implicitAbstractMethod() {

    }

    @Override
    public void fullyExplicitAbstractMethod() {

    }

    @Override
    public void strictFpAbstractMethod(double a, double b) {

    }

    // =========================================================================
    // 6. NESTED AND INNER TYPES
    // =========================================================================

    /**
     * Static Nested Class: Does not have access to instance members of the outer
     * class.
     */
    public static class StaticNestedClass {
        public void show() {
            System.out.println("Inside static nested class.");
        }
    }

    /** Inner Class (non-static): Is tied to an instance of the outer class. */
    protected class InnerClass {
        public void show() {
            // Can access instance members of the outer class.
            System.out.println("Inside inner class. Outer field value: " + publicField);
        }
    }

    /** A concrete class can also contain enums and records. */
    public enum Status {
        PENDING, COMPLETE, FAILED
    }

    public record DataPacket(int id, String payload) {
    }
}
