package Eb;

import Gb.AbstractC0479a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0479a f2519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ab.c f2520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2521h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(AbstractC0479a abstractC0479a, Ab.c cVar, Object obj, int i7) {
        super(0);
        this.f2518e = i7;
        this.f2519f = abstractC0479a;
        this.f2520g = cVar;
        this.f2521h = obj;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f2518e) {
            case 0:
                AbstractC0479a abstractC0479a = this.f2519f;
                if (!abstractC0479a.B()) {
                    return null;
                }
                Ab.c deserializer = this.f2520g;
                Intrinsics.checkNotNullParameter(deserializer, "deserializer");
                return abstractC0479a.g(deserializer);
            default:
                AbstractC0479a abstractC0479a2 = this.f2519f;
                abstractC0479a2.getClass();
                Ab.c deserializer2 = this.f2520g;
                Intrinsics.checkNotNullParameter(deserializer2, "deserializer");
                return abstractC0479a2.g(deserializer2);
        }
    }
}
