package A9;

import android.content.res.Resources;
import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f261i;
    public float j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f262l;

    public a() {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        float f5 = (int) ((8.0f * system.getDisplayMetrics().density) + 0.5f);
        this.f261i = f5;
        this.j = f5;
        this.f259g = f5;
        this.f257e = Color.parseColor("#8C18171C");
        this.f258f = Color.parseColor("#8C6C6D72");
        this.f255c = 0;
    }

    public final float a() {
        float f5 = this.f260h;
        return f5 > ((float) 0) ? f5 : this.f261i / 2;
    }
}
