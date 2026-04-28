package o3;

import android.content.Context;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import d3.C3300a;
import dc.C3337h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpTransaction f35425a;

    public v(HttpTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.f35425a = transaction;
    }

    @Override // o3.p
    public final C3337h a(Context context) {
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        C3337h c3337h = new C3337h();
        HttpTransaction httpTransaction = this.f35425a;
        c3337h.c0("curl -X " + httpTransaction.getMethod());
        List<C3300a> parsedRequestHeaders = httpTransaction.getParsedRequestHeaders();
        if (parsedRequestHeaders != null) {
            z3 = false;
            for (C3300a c3300a : parsedRequestHeaders) {
                if (("Accept-Encoding".equalsIgnoreCase(c3300a.getName()) && mb.u.F(com.kuaishou.weapon.p0.l.f21411a, c3300a.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), true)) || mb.u.F("br", c3300a.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), true)) {
                    z3 = true;
                }
                c3337h.c0(AbstractC4549a.i(" -H \"", c3300a.getName(), ": ", mb.u.a0(c3300a.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), "\"", "\\\""), "\""));
            }
        } else {
            z3 = false;
        }
        String requestBody = httpTransaction.getRequestBody();
        if (requestBody != null && requestBody.length() != 0) {
            c3337h.c0(" --data $'" + mb.u.a0(requestBody, "\n", "\\n") + "'");
        }
        String str = z3 ? " --compressed " : " ";
        c3337h.c0(str + httpTransaction.getFormattedUrl(false));
        return c3337h;
    }
}
