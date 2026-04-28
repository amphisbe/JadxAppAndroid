package com.bytedance.sdk.shortplay.a.b;

import Pb.AbstractC0616y;
import Pb.InterfaceC0602j;
import Pb.O;
import Pb.Q;
import Pb.X;
import Tb.j;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.d;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC0616y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f18759b = Pattern.compile("inner; dur=(\\d+).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18760a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f18762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f18763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IOException f18764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f18765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f18766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f18767i;
    private long j;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f18768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f18769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f18770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18771o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18772p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18773q = true;

    private void a() {
        if (this.f18771o) {
            return;
        }
        this.f18771o = true;
        if (TextUtils.isEmpty(this.f18760a)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f18760a);
            jSONObject.put("duration", SystemClock.elapsedRealtime() - this.f18761c);
            jSONObject.put("dns_used_time", this.f18763e);
            jSONObject.put("connect_used_time", this.j);
            jSONObject.put("request_body_size", this.f18765g);
            jSONObject.put("response_body_size", this.f18766h);
            jSONObject.put("wait_response_time", this.f18770n);
            jSONObject.put("server_inner_timing", this.k);
            jSONObject.put("response_body_read_used_time", this.f18769m);
            jSONObject.put("encrypt_type", this.f18772p);
            IOException iOException = this.f18764f;
            if (iOException != null) {
                jSONObject.put("error_msg", iOException.getMessage());
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -1);
            } else {
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 0);
                jSONObject.put("response_from", this.f18773q ? 1 : 0);
            }
        } catch (JSONException unused) {
        }
        d.a("request_monitor", jSONObject);
    }

    @Override // Pb.AbstractC0616y
    public final void callEnd(@NonNull InterfaceC0602j interfaceC0602j) {
        super.callEnd(interfaceC0602j);
        a();
    }

    @Override // Pb.AbstractC0616y
    public final void callFailed(@NonNull InterfaceC0602j interfaceC0602j, @NonNull IOException iOException) {
        super.callFailed(interfaceC0602j, iOException);
        this.f18764f = iOException;
        a();
    }

    @Override // Pb.AbstractC0616y
    public final void callStart(@NonNull InterfaceC0602j interfaceC0602j) {
        super.callStart(interfaceC0602j);
        Q q10 = ((j) interfaceC0602j).f7649b;
        if (TextUtils.isEmpty(q10.b("sdk-version"))) {
            return;
        }
        this.f18760a = q10.f6504a.f6421i;
        this.f18761c = SystemClock.elapsedRealtime();
    }

    @Override // Pb.AbstractC0616y
    public final void connectEnd(@NonNull InterfaceC0602j interfaceC0602j, @NonNull InetSocketAddress inetSocketAddress, @NonNull Proxy proxy, @Nullable O o9) {
        super.connectEnd(interfaceC0602j, inetSocketAddress, proxy, o9);
        this.j = SystemClock.elapsedRealtime() - this.f18767i;
    }

    @Override // Pb.AbstractC0616y
    public final void connectStart(@NonNull InterfaceC0602j interfaceC0602j, @NonNull InetSocketAddress inetSocketAddress, @NonNull Proxy proxy) {
        super.connectStart(interfaceC0602j, inetSocketAddress, proxy);
        this.f18767i = SystemClock.elapsedRealtime();
    }

    @Override // Pb.AbstractC0616y
    public final void dnsEnd(@NonNull InterfaceC0602j interfaceC0602j, @NonNull String str, @NonNull List<InetAddress> list) {
        super.dnsEnd(interfaceC0602j, str, list);
        this.f18763e = SystemClock.elapsedRealtime() - this.f18762d;
    }

    @Override // Pb.AbstractC0616y
    public final void dnsStart(@NonNull InterfaceC0602j interfaceC0602j, @NonNull String str) {
        super.dnsStart(interfaceC0602j, str);
        this.f18762d = SystemClock.elapsedRealtime();
    }

    @Override // Pb.AbstractC0616y
    public final void requestBodyEnd(@NonNull InterfaceC0602j interfaceC0602j, long j) {
        super.requestBodyEnd(interfaceC0602j, j);
        this.f18765g = j;
    }

    @Override // Pb.AbstractC0616y
    public final void requestHeadersEnd(@NonNull InterfaceC0602j interfaceC0602j, @NonNull Q q10) {
        super.requestHeadersEnd(interfaceC0602j, q10);
        try {
            this.f18772p = Integer.parseInt(q10.b("x-pgli18n"));
        } catch (NumberFormatException unused) {
            this.f18772p = 1;
        }
    }

    @Override // Pb.AbstractC0616y
    public final void responseBodyEnd(@NonNull InterfaceC0602j interfaceC0602j, long j) {
        super.responseBodyEnd(interfaceC0602j, j);
        this.f18766h = j;
        this.f18769m = SystemClock.elapsedRealtime() - this.f18768l;
    }

    @Override // Pb.AbstractC0616y
    public final void responseBodyStart(@NonNull InterfaceC0602j interfaceC0602j) {
        super.responseBodyStart(interfaceC0602j);
        this.f18768l = SystemClock.elapsedRealtime();
    }

    @Override // Pb.AbstractC0616y
    public final void responseHeadersEnd(@NonNull InterfaceC0602j interfaceC0602j, @NonNull X x3) {
        super.responseHeadersEnd(interfaceC0602j, x3);
        this.f18773q = false;
        this.f18770n = x3.f6537l - x3.k;
        try {
            Intrinsics.checkNotNullParameter("Server-Timing", "name");
            for (String str : x3.f6533f.k("Server-Timing")) {
                if (str.startsWith("inner")) {
                    Matcher matcher = f18759b.matcher(str);
                    if (!matcher.matches() || matcher.groupCount() <= 0) {
                        return;
                    }
                    this.k = Long.parseLong(matcher.group(1));
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }
}
