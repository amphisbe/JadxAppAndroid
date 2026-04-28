package o3;

import d3.C3300a;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f35388a;

    @Override // W9.l
    public final Object invoke(Object obj) {
        C3300a header = (C3300a) obj;
        Intrinsics.checkNotNullParameter(header, "header");
        return this.f35388a ? AbstractC4549a.i("<b> ", header.getName(), ": </b>", header.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), " <br />") : AbstractC4549a.s(header.getName(), ": ", header.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), "\n");
    }
}
