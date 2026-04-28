package xb;

import java.util.concurrent.atomic.AtomicReferenceArray;
import tb.y;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f38903e;

    public k(long j, k kVar, int i7) {
        super(j, kVar, i7);
        this.f38903e = new AtomicReferenceArray(j.f38902f);
    }

    @Override // tb.y
    public final int g() {
        return j.f38902f;
    }

    @Override // tb.y
    public final void h(int i7, N9.i iVar) {
        this.f38903e.set(i7, j.f38901e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f37691c + ", hashCode=" + hashCode() + ']';
    }
}
