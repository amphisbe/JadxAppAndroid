package com.bytedance.vcloud.cacheModule;

import com.applovin.impl.N;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CacheSettings {
    private static final String TAG = "CacheSettings";
    private IExchangeUrlCallback mExchangeUrlCallback;
    private IGenerateFileKeyCallback mGenerateFileKeyCallback;
    private final Map<OptionKey, String> mStrOptionMap;

    public static class CacheSettingsHandler {
        public static CacheSettings sInstance = new CacheSettings();

        private CacheSettingsHandler() {
        }
    }

    public interface IExchangeUrlCallback {
        String exchangeUrl(String str);
    }

    public interface IGenerateFileKeyCallback {
        String generateFileKey(String str, String str2, Map<String, String> map);
    }

    public static class OptionKey {
        private int mValue;
        public static final OptionKey CACHE_DIR = new OptionKey(0);
        public static final OptionKey DOWNLOAD_DIR = new OptionKey(1);
        public static final OptionKey ENABLE_PRELOAD_FIRST_TS = new OptionKey(2);
        public static final OptionKey ENABLE_PRELOAD_ALL_TS = new OptionKey(3);

        private OptionKey(int i7) {
            this.mValue = i7;
        }

        public int value() {
            return this.mValue;
        }
    }

    static {
        CacheModuleLoader.loadLibrary();
    }

    private native void _setExchangeUrlCb(boolean z3);

    private native void _setGenerateFileKeyCb(boolean z3);

    private native void _setStringOption(int i7, String str);

    @CalledByNative
    public static String exchangeUrlCB(String str) {
        IExchangeUrlCallback iExchangeUrlCallback = getInstance().mExchangeUrlCallback;
        if (iExchangeUrlCallback == null) {
            return null;
        }
        return iExchangeUrlCallback.exchangeUrl(str);
    }

    @CalledByNative
    public static String generateFileKeyCB(String str, String str2, Object obj) {
        IGenerateFileKeyCallback iGenerateFileKeyCallback = getInstance().mGenerateFileKeyCallback;
        if (iGenerateFileKeyCallback == null) {
            return null;
        }
        return iGenerateFileKeyCallback.generateFileKey(str, str2, (Map) obj);
    }

    public static CacheSettings getInstance() {
        return CacheSettingsHandler.sInstance;
    }

    public String getStringOption(OptionKey optionKey) {
        return this.mStrOptionMap.get(optionKey);
    }

    public void setExchangeUrlCallback(IExchangeUrlCallback iExchangeUrlCallback) {
        this.mExchangeUrlCallback = iExchangeUrlCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setExchangeUrlCb(this.mExchangeUrlCallback != null);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public void setGenerateFileKeyCallback(IGenerateFileKeyCallback iGenerateFileKeyCallback) {
        this.mGenerateFileKeyCallback = iGenerateFileKeyCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setGenerateFileKeyCb(this.mGenerateFileKeyCallback != null);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public void setStringOption(OptionKey optionKey, String str) {
        this.mStrOptionMap.put(optionKey, str);
        if (CacheModuleLoader.inited) {
            try {
                _setStringOption(optionKey.value(), str);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    private CacheSettings() {
        this.mStrOptionMap = new HashMap();
        this.mGenerateFileKeyCallback = null;
        this.mExchangeUrlCallback = null;
    }
}
