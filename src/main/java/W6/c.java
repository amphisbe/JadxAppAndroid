package w6;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends Lambda implements W9.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f38550f = new c(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f38551g = new c(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f38552h = new c(0, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38553e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i7, int i9) {
        super(i7);
        this.f38553e = i9;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38553e) {
            case 0:
                return "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            case 1:
                return "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            default:
                return "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
        }
    }
}
