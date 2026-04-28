package h6;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements g6.i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32718a;

    public g0() {
        AbstractC3622t.d(2, "expectedValuesPerKey");
        this.f32718a = 2;
    }

    @Override // g6.i
    public final Object get() {
        return new ArrayList(this.f32718a);
    }
}
