package Eb;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class S extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ab.c f2460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ab.c f2461g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(Ab.c cVar, Ab.c cVar2, int i7) {
        super(1);
        this.f2459e = i7;
        this.f2460f = cVar;
        this.f2461g = cVar2;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f2459e) {
            case 0:
                Cb.a buildSerialDescriptor = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                Cb.a.a(buildSerialDescriptor, "key", this.f2460f.getDescriptor());
                Cb.a.a(buildSerialDescriptor, AppMeasurementSdk.ConditionalUserProperty.VALUE, this.f2461g.getDescriptor());
                break;
            default:
                Cb.a buildClassSerialDescriptor = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                Cb.a.a(buildClassSerialDescriptor, "first", this.f2460f.getDescriptor());
                Cb.a.a(buildClassSerialDescriptor, "second", this.f2461g.getDescriptor());
                break;
        }
        return J9.A.f4453a;
    }
}
