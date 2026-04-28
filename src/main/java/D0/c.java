package D0;

import A0.A;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f1144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0.m f1147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f1149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OutputStream f1150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1152i;
    public s j;

    public c(u uVar) {
        uVar.getClass();
        this.f1144a = uVar;
        this.f1145b = 5242880L;
        this.f1146c = CacheDataSink.DEFAULT_BUFFER_SIZE;
    }

    public final void a() {
        OutputStream outputStream = this.f1150g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            A.h(this.f1150g);
            this.f1150g = null;
            File file = this.f1149f;
            this.f1149f = null;
            long j = this.f1151h;
            u uVar = this.f1144a;
            synchronized (uVar) {
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    v vVarB = v.b(file, j, -9223372036854775807L, uVar.f1218c);
                    vVarB.getClass();
                    k kVarS = uVar.f1218c.s(vVarB.f1175a);
                    kVarS.getClass();
                    A0.b.g(kVarS.c(vVarB.f1176b, vVarB.f1177c));
                    long jA = o.a(kVarS.f1194e);
                    if (jA != -1) {
                        A0.b.g(vVarB.f1176b + vVarB.f1177c <= jA);
                    }
                    if (uVar.f1219d == null) {
                        uVar.b(vVarB);
                        uVar.f1218c.K();
                        uVar.notifyAll();
                        return;
                    }
                    try {
                        uVar.f1219d.e(vVarB.f1177c, vVarB.f1180f, file.getName());
                        uVar.b(vVarB);
                        try {
                            uVar.f1218c.K();
                            uVar.notifyAll();
                            return;
                        } catch (IOException e2) {
                            throw new a(e2);
                        }
                    } catch (IOException e10) {
                        throw new a(e10);
                    }
                }
            }
        } catch (Throwable th) {
            A.h(this.f1150g);
            this.f1150g = null;
            File file2 = this.f1149f;
            this.f1149f = null;
            file2.delete();
            throw th;
        }
    }

    public final void b(C0.m mVar) {
        File fileC;
        long j = mVar.f693g;
        long jMin = j == -1 ? -1L : Math.min(j - this.f1152i, this.f1148e);
        u uVar = this.f1144a;
        String str = mVar.f694h;
        int i7 = A.f7a;
        long j9 = mVar.f692f + this.f1152i;
        synchronized (uVar) {
            try {
                uVar.d();
                k kVarS = uVar.f1218c.s(str);
                kVarS.getClass();
                A0.b.g(kVarS.c(j9, jMin));
                if (!uVar.f1216a.exists()) {
                    u.e(uVar.f1216a);
                    uVar.m();
                }
                r rVar = uVar.f1217b;
                if (jMin != -1) {
                    rVar.a(uVar, jMin);
                } else {
                    rVar.getClass();
                }
                File file = new File(uVar.f1216a, Integer.toString(uVar.f1221f.nextInt(10)));
                if (!file.exists()) {
                    u.e(file);
                }
                fileC = v.c(file, kVarS.f1190a, j9, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1149f = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f1149f);
        if (this.f1146c > 0) {
            s sVar = this.j;
            if (sVar == null) {
                this.j = new s(fileOutputStream, this.f1146c);
            } else {
                sVar.a(fileOutputStream);
            }
            this.f1150g = this.j;
        } else {
            this.f1150g = fileOutputStream;
        }
        this.f1151h = 0L;
    }
}
