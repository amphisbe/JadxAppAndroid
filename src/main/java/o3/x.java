package o3;

import android.content.Context;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import d3.C3300a;
import dc.C3337h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpTransaction f35428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35429b;

    public x(HttpTransaction transaction, boolean z3) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.f35428a = transaction;
        this.f35429b = z3;
    }

    @Override // o3.p
    public final C3337h a(Context context) {
        String strJ0;
        String string;
        String string2;
        String strJ02;
        Intrinsics.checkNotNullParameter(context, "context");
        C3337h c3337h = new C3337h();
        String string3 = context.getString(R.string.chucker_url);
        HttpTransaction httpTransaction = this.f35428a;
        c3337h.c0(string3 + ": " + httpTransaction.getFormattedUrl(this.f35429b) + "\n");
        c3337h.c0(context.getString(R.string.chucker_method) + ": " + httpTransaction.getMethod() + "\n");
        c3337h.c0(context.getString(R.string.chucker_protocol) + ": " + httpTransaction.getProtocol() + "\n");
        c3337h.c0(context.getString(R.string.chucker_status) + ": " + httpTransaction.getStatus() + "\n");
        c3337h.c0(context.getString(R.string.chucker_response) + ": " + httpTransaction.getResponseSummaryText() + "\n");
        int i7 = httpTransaction.isSsl() ? R.string.chucker_yes : R.string.chucker_no;
        c3337h.c0(context.getString(R.string.chucker_ssl) + ": " + context.getString(i7) + "\n");
        c3337h.c0("\n");
        c3337h.c0(context.getString(R.string.chucker_request_time) + ": " + httpTransaction.getRequestDateString() + "\n");
        c3337h.c0(context.getString(R.string.chucker_response_time) + ": " + httpTransaction.getResponseDateString() + "\n");
        c3337h.c0(context.getString(R.string.chucker_duration) + ": " + httpTransaction.getDurationString() + "\n");
        c3337h.c0("\n");
        c3337h.c0(context.getString(R.string.chucker_request_size) + ": " + httpTransaction.getRequestSizeString() + "\n");
        c3337h.c0(context.getString(R.string.chucker_response_size) + ": " + httpTransaction.getResponseSizeString() + "\n");
        c3337h.c0(context.getString(R.string.chucker_total_size) + ": " + httpTransaction.getTotalSizeString() + "\n");
        c3337h.c0("\n");
        c3337h.c0("---------- " + context.getString(R.string.chucker_request) + " ----------\n\n");
        List<C3300a> parsedRequestHeaders = httpTransaction.getParsedRequestHeaders();
        String str = "";
        if (parsedRequestHeaders == null || (strJ0 = K9.t.J0(parsedRequestHeaders, "", null, null, new h(false), 30)) == null) {
            strJ0 = "";
        }
        if (!mb.u.R(strJ0)) {
            c3337h.c0(strJ0);
            c3337h.c0("\n");
        }
        String requestBody = httpTransaction.getRequestBody();
        int i9 = R.string.chucker_body_empty;
        if (requestBody == null || mb.u.R(requestBody)) {
            string = context.getString(httpTransaction.getIsResponseBodyEncoded() ? R.string.chucker_body_omitted : R.string.chucker_body_empty);
        } else {
            string = httpTransaction.getFormattedRequestBody();
        }
        Intrinsics.checkNotNull(string);
        c3337h.c0(string);
        c3337h.c0("\n\n");
        c3337h.c0("---------- " + context.getString(R.string.chucker_response) + " ----------\n\n");
        List<C3300a> parsedResponseHeaders = httpTransaction.getParsedResponseHeaders();
        if (parsedResponseHeaders != null && (strJ02 = K9.t.J0(parsedResponseHeaders, "", null, null, new h(false), 30)) != null) {
            str = strJ02;
        }
        if (!mb.u.R(str)) {
            c3337h.c0(str);
            c3337h.c0("\n");
        }
        String responseBody = httpTransaction.getResponseBody();
        if (responseBody == null || mb.u.R(responseBody)) {
            if (httpTransaction.getIsResponseBodyEncoded()) {
                i9 = R.string.chucker_body_omitted;
            }
            string2 = context.getString(i9);
        } else {
            string2 = httpTransaction.getFormattedResponseBody();
        }
        Intrinsics.checkNotNull(string2);
        c3337h.c0(string2);
        return c3337h;
    }
}
