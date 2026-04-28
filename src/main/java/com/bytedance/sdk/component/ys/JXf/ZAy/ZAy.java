package com.bytedance.sdk.component.ys.JXf.ZAy;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bytedance.sdk.component.ys.ed, Cloneable {
    private static volatile com.bytedance.sdk.component.ys.ed HFI;
    private boolean JXf;
    private long ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18263pc;
    private File ys;

    public ZAy(int i7, long j, File file) {
        this(i7, j, i7 != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.ys.ed cMH() {
        return HFI;
    }

    private static long par() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public File CjQ() {
        return this.ys;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean HFI() {
        return false;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean JEb() {
        return true;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int JXf() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public long ZAy() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int ed() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int pc() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean qQ() {
        return this.f18263pc;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean ys() {
        return this.JXf;
    }

    public ZAy(int i7, long j, boolean z3, boolean z7, File file) {
        this.ZAy = j;
        this.ed = i7;
        this.JXf = z3;
        this.f18263pc = z7;
        this.ys = file;
    }

    public static void ZAy(Context context, com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar != null) {
            HFI = edVar;
        } else {
            HFI = ZAy(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.ys.ed ZAy(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (HFI == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(par() / 16, 41943040L);
        } else {
            iMin = Math.min(HFI.ed() / 2, 31457280);
            jMin = Math.min(HFI.ZAy() / 2, 41943040L);
        }
        return new ZAy(Math.max(iMin, 26214400), Math.max(jMin, ServiceProvider.HTTP_CACHE_DISK_SIZE), file);
    }
}
