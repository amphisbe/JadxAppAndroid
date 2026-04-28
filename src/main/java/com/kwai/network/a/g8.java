package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g8 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f22146i = UUID.randomUUID().toString();
    public static File j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c8 f22147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicInteger f22148b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f22149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f22150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f22151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f22152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f22153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p8 f22154h;

    public class a implements FileFilter {
        public a(g8 g8Var) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".dump");
        }
    }

    public void a() {
        File[] fileArrListFiles = this.f22149c.listFiles(new a(this));
        if (fileArrListFiles == null || fileArrListFiles.length <= 2) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(fileArrListFiles.length);
        a(fileArrListFiles, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            gc.b(e2);
        }
    }

    public abstract void a(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch);

    public void a(File file) throws Throwable {
        File file2 = j;
        if (file2 == null) {
            return;
        }
        if (!file2.exists()) {
            j.mkdirs();
        }
        try {
            h7.a(file.getParentFile().getParentFile(), j);
        } catch (IOException e2) {
            gc.b(e2);
        }
    }
}
