package D2;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f1336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1337b;

    public /* synthetic */ n(Object obj) {
        this.f1337b = obj;
    }

    public F2.a a() {
        if (((F2.a) this.f1336a) == null) {
            synchronized (this) {
                try {
                    if (((F2.a) this.f1336a) == null) {
                        File cacheDir = ((F2.d) ((R1.q) this.f1337b).f6940b).f2909a.getCacheDir();
                        F2.c cVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            cVar = new F2.c(file);
                        }
                        this.f1336a = cVar;
                    }
                    if (((F2.a) this.f1336a) == null) {
                        this.f1336a = new Rb.c(6);
                    }
                } finally {
                }
            }
        }
        return (F2.a) this.f1336a;
    }

    public Object b(Object obj, ba.z property) {
        Object obj2;
        Intrinsics.checkNotNullParameter(property, "property");
        W9.p pVar = (W9.p) this.f1337b;
        synchronized (this) {
            try {
                if (this.f1336a == null) {
                    this.f1336a = pVar.invoke(obj, property);
                    obj2 = this.f1336a;
                } else {
                    obj2 = this.f1336a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj2;
    }
}
