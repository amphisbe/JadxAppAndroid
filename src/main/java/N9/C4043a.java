package n9;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: n9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4043a implements i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35038a;

    @Override // i1.b
    public List getCues(long j) {
        return j >= 0 ? this.f35038a : Collections.emptyList();
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 == 0);
        return 0L;
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return 1;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
