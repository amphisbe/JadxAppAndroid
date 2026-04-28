package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38972e;

    public D(D d9) {
        this.f38968a = d9.f38968a;
        this.f38969b = d9.f38969b;
        this.f38970c = d9.f38970c;
        this.f38971d = d9.f38971d;
        this.f38972e = d9.f38972e;
    }

    public final boolean a() {
        return this.f38969b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d9 = (D) obj;
        return this.f38968a.equals(d9.f38968a) && this.f38969b == d9.f38969b && this.f38970c == d9.f38970c && this.f38971d == d9.f38971d && this.f38972e == d9.f38972e;
    }

    public final int hashCode() {
        return ((((((((this.f38968a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.f38969b) * 31) + this.f38970c) * 31) + ((int) this.f38971d)) * 31) + this.f38972e;
    }

    public D(Object obj, int i7, int i9, long j, int i10) {
        this.f38968a = obj;
        this.f38969b = i7;
        this.f38970c = i9;
        this.f38971d = j;
        this.f38972e = i10;
    }
}
