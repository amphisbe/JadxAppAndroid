package com.ss.ttm.player;

import android.annotation.SuppressLint;
import android.util.Log;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.vcshared.VCBaseKitLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class TTPlayerLibLoader {
    private static final int DEGRADED_VERSION = 2925;
    private static final String TAG = "TTPlayerLibLoader";
    private static ILibraryLoader mDebugLibraryLoader;
    private static ILibraryLoader mLibraryLoader;
    private static ILibraryLoader mDefaultLibLoader = new DefaultLibraryLoader();
    private static boolean mLibraryLoaded = false;
    private static boolean IsErrored = false;
    private static String mErrorInfo = null;
    private static int mVersion = 0;
    private static String playerLibName = "";

    public static class DefaultLibraryLoader implements ILibraryLoader {
        private DefaultLibraryLoader() {
        }

        @Override // com.ss.ttm.player.ILibraryLoader
        public boolean onLoadNativeLibs(List<String> list) {
            for (String str : list) {
                try {
                    System.loadLibrary(str);
                    Log.d(TTPlayerLibLoader.TAG, "load " + str + " done");
                } catch (Throwable th) {
                    String unused = TTPlayerLibLoader.mErrorInfo = th.getMessage();
                    String str2 = TTPlayerLibLoader.TAG;
                    StringBuilder sbK = e.k("load lib failed = ", str, ",error:");
                    sbK.append(TTPlayerLibLoader.mErrorInfo);
                    Log.d(str2, sbK.toString());
                    return false;
                }
            }
            return true;
        }
    }

    public static String getErrorInfo() {
        return mErrorInfo;
    }

    public static String getPlayerLibName() {
        return playerLibName;
    }

    public static boolean isError() {
        return IsErrored;
    }

    public static final synchronized void loadLibrary() {
        synchronized (TTPlayerLibLoader.class) {
            try {
                if (mVersion == 0) {
                    mVersion = TTPlayerConfiger.getValue(13, 0) / 1000;
                }
                VCBaseKitLoader.loadLibrary();
                boolean z3 = mVersion == DEGRADED_VERSION;
                if (TTPlayerConfiger.getValue(3, false)) {
                    if (!z3) {
                        TTPlayerConfiger.getValue(30, false);
                        if (!TTPlayerConfiger.getValue(28, false)) {
                            loadPlayerlibrary("ttcrypto");
                            loadPlayerlibrary("ttboringssl");
                        }
                        loadPlayerlibrary("ByteVC1_dec");
                        loadPlayerlibrary("ttffmpeg");
                    }
                    if (TTPlayerConfiger.getValue(29, false)) {
                        if (loadPlayerlibrary("ttmplayerbeta")) {
                            playerLibName = "ttmplayerbeta";
                        } else {
                            IsErrored = !loadPlayerlibrary("ttmplayer");
                        }
                    } else if (!loadPlayerlibrary("ttmplayer")) {
                        IsErrored = true;
                    }
                    if (!IsErrored && playerLibName.isEmpty()) {
                        playerLibName = "ttmplayer";
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (!z3) {
                        TTPlayerConfiger.getValue(30, false);
                        if (!TTPlayerConfiger.getValue(28, false)) {
                            arrayList.add("ttcrypto");
                            arrayList.add("ttboringssl");
                        }
                        arrayList.add("ByteVC1_dec");
                        arrayList.add("ttffmpeg");
                    }
                    if (TTPlayerConfiger.getValue(29, false)) {
                        boolean zLoadLibs = loadLibs(arrayList, false);
                        IsErrored = !zLoadLibs;
                        if (zLoadLibs) {
                            arrayList.clear();
                            arrayList.add("ttmplayerbeta");
                            boolean zLoadLibs2 = loadLibs(arrayList, true);
                            IsErrored = !zLoadLibs2;
                            if (zLoadLibs2) {
                                playerLibName = "ttmplayerbeta";
                            } else {
                                arrayList.clear();
                                arrayList.add("ttmplayer");
                                IsErrored = !loadLibs(arrayList, true);
                            }
                        }
                    } else {
                        arrayList.add("ttmplayer");
                        IsErrored = !loadLibs(arrayList, false);
                    }
                    if (!IsErrored && playerLibName.isEmpty()) {
                        playerLibName = "ttmplayer";
                    }
                }
            } finally {
            }
        }
    }

    private static boolean loadLibs(List<String> list, boolean z3) {
        boolean z7 = mLibraryLoaded;
        if ((!z3) && z7) {
            return z7;
        }
        ILibraryLoader iLibraryLoader = mLibraryLoader;
        if (iLibraryLoader != null) {
            try {
                mLibraryLoaded = iLibraryLoader.onLoadNativeLibs(list);
            } catch (Throwable th) {
                mErrorInfo = th.getMessage();
            }
        } else {
            mLibraryLoaded = mDefaultLibLoader.onLoadNativeLibs(list);
        }
        return mLibraryLoaded;
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    private static boolean loadPlayerlibrary(String str) {
        String playerLibraryPath;
        try {
            TTPlayerConfiger.setLibraryName(AbstractC4549a.g("lib", str, ".so"));
            TTPlayerConfiger.checkDebugTTPlayerLib();
            playerLibraryPath = TTPlayerConfiger.getPlayerLibraryPath();
            if (playerLibraryPath != null && !new File(playerLibraryPath).exists()) {
                playerLibraryPath = null;
            }
            if (playerLibraryPath != null) {
                if (mDebugLibraryLoader != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(playerLibraryPath);
                    Log.d(TAG, "load library path = ".concat(playerLibraryPath));
                    mDebugLibraryLoader.onLoadNativeLibs(arrayList);
                } else {
                    System.load(playerLibraryPath);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            mErrorInfo = "load path library error." + th.toString();
            playerLibraryPath = null;
        }
        if (playerLibraryPath == null) {
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                loadLibs(arrayList2, true);
                mErrorInfo = null;
            } catch (Throwable unused) {
                Log.e(TAG, "load lib failed name = " + str);
                return false;
            }
        }
        return true;
    }

    public static final void setDebugLibraryLoader(ILibraryLoader iLibraryLoader) {
        mDebugLibraryLoader = iLibraryLoader;
    }

    public static final void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        mLibraryLoader = iLibraryLoader;
    }
}
