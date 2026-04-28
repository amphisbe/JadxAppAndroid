package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f30647a = 504;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f30648b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f30649c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f30650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f30651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Context f30652f;

    public static void a(Context context, String str) {
        if (f30652f == null) {
            f30652f = context;
        }
        int i7 = f30647a;
        if (i7 == 102 || i7 == 202 || i7 == 200) {
            return;
        }
        f30651e = System.currentTimeMillis();
        f30650d = false;
        f30648b = str;
        f30647a = 102;
        r0.b(new o0(context, 301, null));
    }

    public static void b() {
        Context context = f30652f;
        if (context != null) {
            r0.b(new o0(context, 301, null));
            f30647a = 102;
            com.pgl.ssdk.ces.b.h().a();
            z.a();
        }
    }

    public static synchronized String a() {
        try {
            if (TextUtils.isEmpty(f30649c)) {
                f30649c = (String) com.pgl.ssdk.ces.a.meta(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN, f30652f, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f30649c;
    }

    public static synchronized Object a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return com.pgl.ssdk.ces.a.meta(302, f30652f, bArr);
    }
}
