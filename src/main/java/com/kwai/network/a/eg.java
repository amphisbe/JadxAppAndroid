package com.kwai.network.a;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22021b;

    public eg(Context context, String str) {
        this.f22020a = context.getApplicationContext();
        this.f22021b = str;
    }

    public File a(InputStream inputStream, dg dgVar) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        File file = new File(this.f22020a.getCacheDir(), a(this.f22021b, dgVar, true));
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        fileOutputStream.flush();
                        C3139f.a(inputStream);
                        C3139f.a(fileOutputStream);
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i7);
                }
            } catch (Throwable th2) {
                th = th2;
                C3139f.a(inputStream);
                C3139f.a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static String a(String str, dg dgVar, boolean z3) {
        String str2;
        StringBuilder sb2 = new StringBuilder("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        if (z3) {
            str2 = dgVar.f21956a;
        } else {
            dgVar.getClass();
            str2 = ".temp" + dgVar.f21956a;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
