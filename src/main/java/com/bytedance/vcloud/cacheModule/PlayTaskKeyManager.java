package com.bytedance.vcloud.cacheModule;

import com.applovin.impl.N;

/* JADX INFO: loaded from: classes2.dex */
public class PlayTaskKeyManager {
    private static final String TAG;

    public static class PlayTaskKeyManagerInner {
        private static final PlayTaskKeyManager sInstance = new PlayTaskKeyManager();

        private PlayTaskKeyManagerInner() {
        }
    }

    static {
        CacheModuleLoader.loadLibrary();
        TAG = "PlayTaskKeyManager";
    }

    private native void _removePlayTask(String str);

    private native void _savePlayNodeInfo(String str);

    public static PlayTaskKeyManager getInstance() {
        return PlayTaskKeyManagerInner.sInstance;
    }

    public void onPlayTaskOpen(String str) {
        if (CacheModuleLoader.inited) {
            try {
                _savePlayNodeInfo(str);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public void removePlayTask(String str) {
        if (CacheModuleLoader.inited) {
            try {
                _removePlayTask(str);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }
}
