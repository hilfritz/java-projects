package com.rtz.example.archi;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SingletonManager {
    public static final long STATUS_SINGLETON_NOT_EXIST = -111000L;
    private static class SingletonInfo {
        private final Supplier<?> instanceSupplier;
        private final long creationTimestamp;

        public SingletonInfo(Supplier<?> instanceSupplier, long creationTimestamp) {
            this.instanceSupplier = instanceSupplier;
            this.creationTimestamp = creationTimestamp;
        }

        public Object getInstance() {
            return instanceSupplier.get();
        }

        public long getCreationTimestamp() {
            return creationTimestamp;
        }
    }

    private Map<Class<?>, SingletonInfo> singletons = new HashMap<>();

    private static SingletonManager instance;

    private SingletonManager() {
        // Private constructor
    }

    public static synchronized SingletonManager getInstance() {
        if (instance == null) {
            instance = new SingletonManager();
        }
        return instance;
    }

    public synchronized <T> T registerSingleton(Class<T> clazz, Supplier<T> instanceSupplier) {
        long currentTimestamp = System.currentTimeMillis();
        SingletonInfo singletonInfo = new SingletonInfo(instanceSupplier, currentTimestamp);
        singletons.put(clazz, singletonInfo);
        return (T) singletonInfo.getInstance();
    }



    @SuppressWarnings("unchecked")
    public synchronized <T> T getSingleton(Class<T> clazz) {
        if (!singletons.containsKey(clazz) || singletons.get(clazz) == null) {
            throw new RuntimeException("Singleton not registered: " + clazz.getName());
        }
        return (T) singletons.get(clazz).getInstance();
    }

    public synchronized long getCreationTimestamp(Class<?> clazz) {
        if (singletons.containsKey(clazz)) {
            return singletons.get(clazz).getCreationTimestamp();
        } else {
            return STATUS_SINGLETON_NOT_EXIST; // Indicates that the singleton doesn't exist
        }
    }

    // Other methods and properties
}

