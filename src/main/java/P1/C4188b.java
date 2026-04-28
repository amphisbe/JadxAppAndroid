package p1;

import java.util.Collections;
import java.util.List;
import z0.C4737b;

/* JADX INFO: renamed from: p1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4188b implements i1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4188b f35823b = new C4188b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35824a;

    public C4188b(C4737b c4737b) {
        this.f35824a = Collections.singletonList(c4737b);
    }

    @Override // i1.b
    public final List getCues(long j) {
        return j >= 0 ? this.f35824a : Collections.emptyList();
    }

    @Override // i1.b
    public final long getEventTime(int i7) {
        A0.b.e(i7 == 0);
        return 0L;
    }

    @Override // i1.b
    public final int getEventTimeCount() {
        return 1;
    }

    @Override // i1.b
    public final int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public C4188b() {
        this.f35824a = Collections.emptyList();
    }
}
