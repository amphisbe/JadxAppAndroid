package G1;

import C1.C0357c;
import C1.w;
import Rb.h;
import Rb.i;
import android.content.Context;
import dc.A;
import dc.C3335f;
import dc.H;
import dc.z;
import h2.C3588b;
import h2.C3590d;
import h2.C3592f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import u2.g;
import x6.C4595d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f3229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3230e;

    public b(B6.e eVar, boolean z3) {
        this.f3226a = 3;
        this.f3230e = eVar;
        this.f3229d = new AtomicReference(null);
        this.f3227b = z3;
        this.f3228c = new AtomicMarkableReference(new C4595d(z3 ? 8192 : 1024), false);
    }

    public void a() {
        switch (this.f3226a) {
            case 1:
                h hVar = (h) this.f3230e;
                synchronized (hVar) {
                    try {
                        if (this.f3227b) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (Intrinsics.areEqual(((Rb.e) this.f3228c).f7094g, this)) {
                            hVar.e(this, false);
                        }
                        this.f3227b = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                z2.c.a((z2.c) this.f3230e, this, false);
                return;
        }
    }

    public void b() {
        h hVar = (h) this.f3230e;
        synchronized (hVar) {
            try {
                if (this.f3227b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (Intrinsics.areEqual(((Rb.e) this.f3228c).f7094g, this)) {
                    hVar.e(this, true);
                }
                this.f3227b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(boolean z3) {
        C3592f c3592f = (C3592f) this.f3230e;
        synchronized (c3592f) {
            try {
                if (this.f3227b) {
                    throw new IllegalStateException("editor is closed");
                }
                if (Intrinsics.areEqual(((C3588b) this.f3228c).f32594g, this)) {
                    C3592f.a(c3592f, this, z3);
                }
                this.f3227b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        Rb.e eVar = (Rb.e) this.f3228c;
        if (Intrinsics.areEqual(eVar.f7094g, this)) {
            h hVar = (h) this.f3230e;
            if (hVar.f7119m) {
                hVar.e(this, false);
            } else {
                eVar.f7093f = true;
            }
        }
    }

    public A e(int i7) {
        A a3;
        C3592f c3592f = (C3592f) this.f3230e;
        synchronized (c3592f) {
            if (this.f3227b) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f3229d)[i7] = true;
            Object obj = ((C3588b) this.f3228c).f32591d.get(i7);
            C3590d c3590d = c3592f.f32616p;
            A file = (A) obj;
            if (!c3590d.c(file)) {
                Intrinsics.checkNotNullParameter(file, "file");
                g.a(c3590d.h(file));
            }
            a3 = (A) obj;
        }
        return a3;
    }

    public File f() {
        File file;
        synchronized (((z2.c) this.f3230e)) {
            try {
                z2.b bVar = (z2.b) this.f3228c;
                if (bVar.f39885f != this) {
                    throw new IllegalStateException();
                }
                if (!bVar.f39884e) {
                    ((boolean[]) this.f3229d)[0] = true;
                }
                file = bVar.f39883d[0];
                ((z2.c) this.f3230e).f39887a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public H g(int i7) {
        z zVarN;
        h hVar = (h) this.f3230e;
        synchronized (hVar) {
            try {
                if (this.f3227b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.areEqual(((Rb.e) this.f3228c).f7094g, this)) {
                    return new C3335f();
                }
                if (!((Rb.e) this.f3228c).f7092e) {
                    boolean[] zArr = (boolean[]) this.f3229d;
                    Intrinsics.checkNotNull(zArr);
                    zArr[i7] = true;
                }
                File file = (File) ((Rb.e) this.f3228c).f7091d.get(i7);
                try {
                    Intrinsics.checkNotNullParameter(file, "file");
                    try {
                        zVarN = U8.b.N(file);
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        zVarN = U8.b.N(file);
                    }
                    return new i(zVarN, new C0357c(1, hVar, this));
                } catch (FileNotFoundException unused2) {
                    return new C3335f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(Context context, String str, w callback, boolean z3) {
        this.f3226a = 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3228c = context;
        this.f3229d = str;
        this.f3230e = callback;
        this.f3227b = z3;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [boolean[], java.io.Serializable] */
    public b(C3592f c3592f, C3588b c3588b) {
        this.f3226a = 2;
        this.f3230e = c3592f;
        this.f3228c = c3588b;
        c3592f.getClass();
        this.f3229d = new boolean[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public b(z2.c cVar, z2.b bVar) {
        this.f3226a = 4;
        this.f3230e = cVar;
        this.f3228c = bVar;
        this.f3229d = bVar.f39884e ? 0 : new boolean[cVar.f39893g];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public b(h hVar, Rb.e entry) {
        this.f3226a = 1;
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.f3230e = hVar;
        this.f3228c = entry;
        this.f3229d = entry.f7092e ? 0 : new boolean[hVar.f7111c];
    }
}
