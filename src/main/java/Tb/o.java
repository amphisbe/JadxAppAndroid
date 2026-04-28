package Tb;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7685b;

    public o() {
        this.f7684a = new ArrayList();
        this.f7685b = 128;
    }

    public boolean a() {
        return this.f7685b < this.f7684a.size();
    }

    public o(ArrayList routes) {
        Intrinsics.checkNotNullParameter(routes, "routes");
        this.f7684a = routes;
    }
}
