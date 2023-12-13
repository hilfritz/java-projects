package com.rtz.example.archi;
import android.util.Log;

import com.rtz.example.util.DateUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class SingletonManager {
    private static final String TAG = "SingletonManager";
    public static final long STATUS_SINGLETON_NOT_EXIST = -111000L;

    private static class SingletonInfo {
        private final Supplier<?> instanceSupplier;
        private final long creationTimestamp;
        private long lastAccessTimestamp;

        public SingletonInfo(Supplier<?> instanceSupplier, long creationTimestamp) {
            this.instanceSupplier = instanceSupplier;
            this.creationTimestamp = creationTimestamp;
            this.lastAccessTimestamp = creationTimestamp;
        }

        public Object getInstance() {
            // Update last access timestamp every time getInstance is called
            lastAccessTimestamp = System.currentTimeMillis();
            return instanceSupplier.get();
        }

        public long getCreationTimestamp() {
            return creationTimestamp;
        }

        public long getLastAccessTimestamp() {
            return lastAccessTimestamp;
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
        SingletonInfo singletonInfo = singletons.get(clazz);
        // Update last access timestamp every time getInstance is called
        singletonInfo.getInstance();

        return (T) singletonInfo.getInstance();
    }

    public synchronized long getCreationTimestamp(Class<?> clazz) {
        if (singletons.containsKey(clazz)) {
            return singletons.get(clazz).getCreationTimestamp();
        } else {
            return STATUS_SINGLETON_NOT_EXIST;
        }
    }

    public synchronized long getLastAccessTimestamp(Class<?> clazz) {
        if (singletons.containsKey(clazz)) {
            return singletons.get(clazz).getLastAccessTimestamp();
        } else {
            return STATUS_SINGLETON_NOT_EXIST;
        }
    }

    public synchronized void displayAllInstances() {
        Log.i(TAG, "displayAllInstances: START ------");
        List<Map.Entry<Class<?>, SingletonInfo>> entries = new ArrayList<>(singletons.entrySet());
        for (int i = 0; i < entries.size(); i++) {
            Map.Entry<Class<?>, SingletonInfo> entry = entries.get(i);
            Class<?> clazz = entry.getKey();
            SingletonInfo singletonInfo = entry.getValue();
            Log.i(TAG, String.format("displayAllInstances: [%s] Class: [%s]",i,clazz.getName()));
            Log.i(TAG, String.format("displayAllInstances: [%s] Creation Timestamp: [%s]",i, DateUtil.dateToString(singletonInfo.getCreationTimestamp())));
            Log.i(TAG, String.format("displayAllInstances: [%s] Last Access Timestamp: ",i,DateUtil.dateToString(singletonInfo.getLastAccessTimestamp())));
        }
        Log.i(TAG, "displayAllInstances: END ------");
    }
    public synchronized void displayAllInstances(String TAG) {
        Log.i(TAG, "displayAllInstances: START ------");
        List<Map.Entry<Class<?>, SingletonInfo>> entries = new ArrayList<>(singletons.entrySet());
        for (int i = 0; i < entries.size(); i++) {
            Map.Entry<Class<?>, SingletonInfo> entry = entries.get(i);
            Class<?> clazz = entry.getKey();
            SingletonInfo singletonInfo = entry.getValue();
            Log.i(TAG, String.format("displayAllInstances: [%s] Class: [%s]",i,clazz.getName()));
            Log.i(TAG, String.format("displayAllInstances: [%s] Creation Timestamp: [%s]",i, DateUtil.dateToString(singletonInfo.getCreationTimestamp())));
            Log.i(TAG, String.format("displayAllInstances: [%s] Last Access Timestamp: ",i,DateUtil.dateToString(singletonInfo.getLastAccessTimestamp())));
        }
        Log.i(TAG, "displayAllInstances: END ------");
    }

    // Other methods and properties
}
