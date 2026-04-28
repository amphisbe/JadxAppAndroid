package com.yxcorp.kuaishou.addfp.android;

import android.content.Context;
import android.text.TextUtils;
import com.kwai.network.a.st;

/* JADX INFO: loaded from: classes4.dex */
public class Orange {
    public static final int JNI_CONTROL_COMMAND_DIR_DETECT = 1114128;
    public static final int JNI_CONTROL_COMMAND_EGID = 1114139;
    public static final int JNI_CONTROL_COMMAND_GK_DETECT = 1114132;
    public static final int JNI_CONTROL_COMMAND_MANU_DETECT = 1114140;
    public static final int JNI_CONTROL_COMMAND_PROPS_DETECT = 1114131;
    public static final int JNI_CONTROL_COMMAND_RES_SOC_DETECT = 1245186;
    public static final int JNI_CONTROL_COMMAND_SERIAL_DETECT = 1179649;
    public static boolean sLibLoadFail = true;
    public static final String sdkVersion = "1.0.os.25.798c9d5b";
    public static volatile Orange singleton;
    public String mEgidJson = "";

    public Orange() {
        loadSoLib();
    }

    public static String gLs(int i7, String str) {
        try {
            if (st.f23276a != null) {
                return "";
            }
            throw null;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static native String getClock(Context context, byte[] bArr, int i7);

    public static Orange getInstance() {
        if (singleton == null) {
            synchronized (Orange.class) {
                try {
                    if (singleton == null) {
                        singleton = new Orange();
                    }
                } finally {
                }
            }
        }
        return singleton;
    }

    public static native byte[] getMagic(Context context, byte[] bArr, int i7, int i9);

    public static String getVersion() {
        return sdkVersion;
    }

    private boolean isReject() {
        return sLibLoadFail;
    }

    public static native Object jniCommand(int i7, Object obj, Object obj2, Object obj3);

    private void loadSoLib() {
        try {
            System.loadLibrary("sgcore");
            sLibLoadFail = false;
        } catch (Throwable th) {
            sLibLoadFail = true;
            th.printStackTrace();
        }
    }

    public byte[] dcc(byte[] bArr, byte[] bArr2) {
        try {
            isReject();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String gKpsd() {
        try {
            return isReject() ? "" : (String) jniCommand(JNI_CONTROL_COMMAND_GK_DETECT, null, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public String gManu(Context context, String str) {
        try {
            if (!isReject() && context != null) {
                return (String) jniCommand(JNI_CONTROL_COMMAND_MANU_DETECT, str, context.getPackageName(), null);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public String gProps() {
        try {
            return isReject() ? "" : (String) jniCommand(JNI_CONTROL_COMMAND_PROPS_DETECT, null, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public String gRdi() {
        try {
            return isReject() ? "" : (String) jniCommand(JNI_CONTROL_COMMAND_DIR_DETECT, null, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public String gSer() {
        try {
            return isReject() ? "" : (String) jniCommand(JNI_CONTROL_COMMAND_SERIAL_DETECT, null, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public synchronized String getClockWrapper(Context context, byte[] bArr, int i7) {
        if (isReject()) {
            return "";
        }
        return getClock(context, bArr, i7);
    }

    public synchronized byte[] getMagicWrapper(Context context, byte[] bArr, int i7, int i9) {
        if (isReject()) {
            return null;
        }
        return getMagic(context, bArr, i7, i9);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public synchronized String getResSoc(String str) {
        try {
            if (isReject()) {
                return "";
            }
            return (String) jniCommand(JNI_CONTROL_COMMAND_RES_SOC_DETECT, str, null, null);
        } catch (Throwable unused) {
            return "";
        }
    }

    public synchronized String sted(String str, boolean z3) {
        try {
            if (isReject()) {
                return "";
            }
            if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.mEgidJson)) {
                return this.mEgidJson;
            }
            if (!TextUtils.isEmpty(str)) {
                return (String) jniCommand(JNI_CONTROL_COMMAND_EGID, "", str, null);
            }
            String str2 = (String) jniCommand(JNI_CONTROL_COMMAND_EGID, "", str, null);
            this.mEgidJson = str2;
            return str2;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}
