package com.kwai.network.a;

import android.graphics.Bitmap;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class la implements ka {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.CompressFormat f22589g = Bitmap.CompressFormat.PNG;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f22591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oa f22592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22593d = 32768;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap.CompressFormat f22594e = f22589g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22595f = 100;

    public la(File file, File file2, oa oaVar) {
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (oaVar == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        this.f22590a = file;
        this.f22591b = file2;
        this.f22592c = oaVar;
    }

    @Override // com.kwai.network.a.ka
    public File a(String str) {
        return b(str);
    }

    public File b(String str) {
        File file;
        String strA = this.f22592c.a(str);
        File file2 = this.f22590a;
        if (!file2.exists() && !this.f22590a.mkdirs() && (file = this.f22591b) != null && (file.exists() || this.f22591b.mkdirs())) {
            file2 = this.f22591b;
        }
        return new File(file2, strA);
    }

    @Override // com.kwai.network.a.ka
    public boolean a(String str, Bitmap bitmap) {
        File fileB = b(str);
        File file = new File(fileB.getAbsolutePath() + com.kuaishou.weapon.p0.bg.k);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.f22593d);
        try {
            boolean zCompress = bitmap.compress(this.f22594e, this.f22595f, bufferedOutputStream);
            C3139f.a(bufferedOutputStream);
            if (zCompress && !file.renameTo(fileB)) {
                zCompress = false;
            }
            if (!zCompress) {
                file.delete();
            }
            bitmap.recycle();
            return zCompress;
        } catch (Throwable th) {
            C3139f.a(bufferedOutputStream);
            file.delete();
            throw th;
        }
    }

    @Override // com.kwai.network.a.ka
    public boolean a(String str, InputStream inputStream, ja jaVar) throws Throwable {
        boolean zA;
        File fileB = b(str);
        File file = new File(fileB.getAbsolutePath() + com.kuaishou.weapon.p0.bg.k);
        try {
            try {
                zA = u8.a(inputStream, new BufferedOutputStream(new FileOutputStream(file), this.f22593d), jaVar, this.f22593d);
            } finally {
            }
        } catch (Throwable th) {
            th = th;
            zA = false;
        }
        try {
            boolean z3 = (!zA || file.renameTo(fileB)) ? zA : false;
            if (!z3) {
                file.delete();
            }
            return z3;
        } catch (Throwable th2) {
            th = th2;
            if (!((!zA || file.renameTo(fileB)) ? zA : false)) {
                file.delete();
            }
            throw th;
        }
    }
}
