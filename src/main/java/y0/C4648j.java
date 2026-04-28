package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: renamed from: y0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4648j implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39123c;

    public C4648j(int i7, int i9, int i10) {
        this.f39121a = i7;
        this.f39122b = i9;
        this.f39123c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4648j)) {
            return false;
        }
        C4648j c4648j = (C4648j) obj;
        return this.f39121a == c4648j.f39121a && this.f39122b == c4648j.f39122b && this.f39123c == c4648j.f39123c;
    }

    public final int hashCode() {
        return ((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f39121a) * 31) + this.f39122b) * 31) + this.f39123c;
    }
}
