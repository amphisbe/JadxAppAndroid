package Rb;

import dc.J;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f7100d;

    public f(h hVar, String key, long j, ArrayList sources, long[] lengths) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(lengths, "lengths");
        this.f7100d = hVar;
        this.f7097a = key;
        this.f7098b = j;
        this.f7099c = sources;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f7099c.iterator();
        while (it.hasNext()) {
            Qb.c.c((J) it.next());
        }
    }
}
