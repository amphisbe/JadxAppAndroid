package com.kuaishou.weapon.p0.jni;

import android.content.Context;
import com.kuaishou.weapon.p0.bo;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes3.dex */
public class Engine {
    public static volatile Engine instance = null;
    public static volatile int loadSoCount = 0;
    public static volatile boolean loadSuccess = false;
    public static volatile String soPath;
    public static volatile String soVersion;

    public static native String abc();

    public static native String bcd();

    public static synchronized Engine getInstance(Context context) {
        if (instance == null) {
            instance = new Engine();
        }
        try {
            System.loadLibrary(bo.f21128d);
            bcd();
            loadSuccess = true;
        } catch (Throwable unused) {
            loadSuccess = false;
        }
        return instance;
    }

    public static native int mmo(Member member, int i7, int i9);

    public static native int mqc(Member member, int i7);

    public static native int off();

    public static native String tao(int i7, long j, Object obj);

    public native byte[] ac(byte[] bArr, byte[] bArr2);

    public native byte[] ar(byte[] bArr, byte[] bArr2);

    public native String cde();

    public native byte[] dc(byte[] bArr, byte[] bArr2);

    public native String def();

    public native byte[] dr(byte[] bArr, byte[] bArr2);

    public native String efg();

    public native String eopq(int i7, int i9, int i10, String str);

    public native String fgh();

    public native String ghi();

    public native String hij();

    public native String klm(int i7, String str);

    public native String nop();

    public native String pqr(int i7, int i9, int i10, String str);

    public native String qrs();

    public native String stu(int i7, int i9, int i10, int i11, String str);
}
