package com.bytedance.vcloud.abrmodule;

/* JADX INFO: loaded from: classes2.dex */
public class ABRJniLoader {
    public static volatile String exception = "";
    public static volatile boolean isLibraryLoaded = false;
    private static LibraryLoaderProxy mLibraryLoader;

    public static class DefaultLoader implements LibraryLoaderProxy {
        private DefaultLoader() {
        }

        @Override // com.bytedance.vcloud.abrmodule.LibraryLoaderProxy
        public boolean loadLibrary(String str) {
            try {
                System.loadLibrary(str);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    public static synchronized boolean loadLibrary() {
        try {
        } finally {
        }
        if (isLibraryLoaded) {
        } else {
            LibraryLoaderProxy defaultLoader = mLibraryLoader;
            if (defaultLoader == null) {
                defaultLoader = new DefaultLoader();
            }
            isLibraryLoaded = defaultLoader.loadLibrary("abrmodule");
        }
        return isLibraryLoaded;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        mLibraryLoader = libraryLoaderProxy;
    }
}
