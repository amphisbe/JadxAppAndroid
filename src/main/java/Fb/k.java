package Fb;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements W9.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f3111f = new k(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f3112g = new k(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f3113h = new k(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f3114i = new k(0, 3);
    public static final k j = new k(0, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i7, int i9) {
        super(i7);
        this.f3115e = i9;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f3115e) {
            case 0:
                return A.f3079b;
            case 1:
                return v.f3129b;
            case 2:
                return r.f3125b;
            case 3:
                return y.f3135b;
            default:
                return e.f3089b;
        }
    }
}
