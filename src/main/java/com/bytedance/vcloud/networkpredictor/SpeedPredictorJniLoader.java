package com.bytedance.vcloud.networkpredictor;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedPredictorJniLoader {
    public static volatile String exception = "";
    public static volatile boolean isLibraryLoaded = false;
    private static LibraryLoaderProxy mLibraryLoader;

    public static class DefaultLoader implements LibraryLoaderProxy {
        private DefaultLoader() {
        }

        @Override // com.bytedance.vcloud.networkpredictor.LibraryLoaderProxy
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
            isLibraryLoaded = defaultLoader.loadLibrary("networkpredictor");
        }
        return isLibraryLoaded;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        mLibraryLoader = libraryLoaderProxy;
    }
}
