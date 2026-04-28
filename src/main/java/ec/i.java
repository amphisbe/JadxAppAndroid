package ec;

import dc.A;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f31659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f31664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f31665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31666h;

    public /* synthetic */ i(A a3) {
        this(a3, true, "", -1L, -1L, -1, null, -1L);
    }

    public i(A canonicalPath, boolean z3, String comment, long j, long j9, int i7, Long l9, long j10) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.f31659a = canonicalPath;
        this.f31660b = z3;
        this.f31661c = j;
        this.f31662d = j9;
        this.f31663e = i7;
        this.f31664f = l9;
        this.f31665g = j10;
        this.f31666h = new ArrayList();
    }
}
