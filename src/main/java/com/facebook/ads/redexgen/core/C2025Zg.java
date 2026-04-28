package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.kuaishou.weapon.p0.t;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2025Zg {
    public static String[] A07 = {"MaUhfef1XHChQSOAsPU", "01oMUC4JT554rhL", "9TYVZPZrh7WqyaB", "ShOi1FYvFM9bF84GqYiu0GZZ4HOF35Af", t.f21490g, "YvdeaQsxQHJ3CZVDgFIjqRdATcpqYXuO", "b384kAccrLIUxrnk6NdGu", "f4PnsWwvvRSNWXAtteJ0H"};
    public final String A00 = C2025Zg.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<LH> A03;
    public final WeakReference<InterfaceC2026Zh> A04;
    public final WeakReference<C2322eX> A05;
    public final WeakReference<C1645Ki> A06;

    public C2025Zg(C1645Ki c1645Ki, InterfaceC2026Zh interfaceC2026Zh, C2322eX c2322eX, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C2249dL c2249dL) {
        this.A06 = new WeakReference<>(c1645Ki);
        this.A04 = new WeakReference<>(interfaceC2026Zh);
        this.A05 = new WeakReference<>(c2322eX);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(c2249dL.A0F());
    }

    private LH A00() {
        LH funnel = this.A03.get();
        if (funnel == null) {
            return new C2585j3();
        }
        return funnel;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return AbstractC1958Wr.A01(T5.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i7, String str) {
        A00().AK6(i7, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AK7();
        if (this.A06.get() != null && this.A01.get() != null && this.A02.get() != null && this.A02.get().get()) {
            this.A01.get().set(true);
            A00().AK8();
            if (this.A06.get().isShown()) {
                A00().AK9();
                new Handler(Looper.getMainLooper()).post(new C1651Ko(this.A05));
            }
            InterfaceC2026Zh interfaceC2026Zh = this.A04.get();
            if (interfaceC2026Zh != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC2024Zf(this, interfaceC2026Zh));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C1645Ki webView = this.A06.get();
        if (webView == null || webView.A0J()) {
            A00().AKA(true);
            return;
        }
        InterfaceC2026Zh interfaceC2026Zh = this.A04.get();
        if (interfaceC2026Zh == null) {
            A00().AKA(true);
            return;
        }
        LH lhA00 = A00();
        String[] strArr = A07;
        if (strArr[3].charAt(2) == strArr[5].charAt(2)) {
            throw new RuntimeException();
        }
        A07[6] = "MExJxptNjWm815DyzsGP1";
        lhA00.AKA(false);
        interfaceC2026Zh.AET();
    }
}
