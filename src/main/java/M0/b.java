package M0;

import h6.I;
import h6.M;
import h6.l0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f5595b;

    public /* synthetic */ b(long j, l0 l0Var) {
        this.f5594a = j;
        this.f5595b = l0Var;
    }

    @Override // i1.b
    public List getCues(long j) {
        if (j >= this.f5594a) {
            return this.f5595b;
        }
        I i7 = M.f32673b;
        return l0.f32726e;
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 == 0);
        return this.f5594a;
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return 1;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        return this.f5594a > j ? 0 : -1;
    }
}
