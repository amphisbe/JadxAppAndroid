package h2;

import android.os.StatFs;
import dc.A;
import dc.v;
import java.io.File;
import vb.ExecutorC4544d;

/* JADX INFO: renamed from: h2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3587a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A f32582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f32583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f32584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ExecutorC4544d f32587f;

    public final C3594h a() {
        long j;
        A a3 = this.f32582a;
        if (a3 == null) {
            throw new IllegalStateException("directory == null");
        }
        double d9 = this.f32584c;
        if (d9 > 0.0d) {
            try {
                File fileE = a3.e();
                fileE.mkdir();
                StatFs statFs = new StatFs(fileE.getAbsolutePath());
                j = S3.b.j((long) (d9 * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f32585d, this.f32586e);
            } catch (Exception unused) {
                j = this.f32585d;
            }
        } else {
            j = 0;
        }
        return new C3594h(j, this.f32583b, a3, this.f32587f);
    }
}
