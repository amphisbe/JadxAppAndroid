package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f25974a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f25975b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f25976c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f25977d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f25978e;

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            s0.b();
        }
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f25975b) {
                return;
            }
            f25975b = true;
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                f25974a = externalFilesDir.getAbsolutePath();
            }
            try {
                b(context);
            } catch (Exception unused) {
                b(context);
            }
        } catch (Exception e2) {
            p0.b("SameSDCardTool", e2.getMessage());
        }
    }

    private static void b(Context context) {
        File externalFilesDir;
        if (TextUtils.isEmpty(f25974a) && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
            f25974a = externalFilesDir.getAbsolutePath();
        }
        if (!TextUtils.isEmpty(f25974a)) {
            com.mbridge.msdk.foundation.same.directory.e.a(new com.mbridge.msdk.foundation.same.directory.d(f25974a));
            com.mbridge.msdk.foundation.same.directory.e.b().a();
        }
        b();
    }

    public static int c() {
        return f25977d;
    }

    public static int a() {
        if (System.currentTimeMillis() - f25978e > 1800000) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a());
        }
        return f25976c;
    }

    public static void b() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            long availableBlocks = statFs.getAvailableBlocks();
            f25977d = Long.valueOf(((((long) statFs.getBlockCount()) * blockSize) / 1000) / 1000).intValue();
            f25976c = Long.valueOf(((availableBlocks * blockSize) / 1000) / 1000).intValue();
            f25978e = System.currentTimeMillis();
        } catch (Exception e2) {
            p0.b("SameSDCardTool", e2.getMessage());
        }
    }
}
