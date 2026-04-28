package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.content.IntentFilter;
import com.mbridge.msdk.advanced.common.NetWorkStateReceiver;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import v7.AbstractC4530b;

/* JADX INFO: loaded from: classes3.dex */
public class MBNativeAdvancedWebview extends WindVaneWebView {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f24407t = "MBNativeAdvancedWebview";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AbstractC4530b f24408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private NetWorkStateReceiver f24409s;

    public MBNativeAdvancedWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
        try {
            AbstractC4530b abstractC4530b = this.f24408r;
            if (abstractC4530b != null) {
                abstractC4530b.c();
                this.f24408r = null;
                p0.a("OMSDK", "finish adSession");
            }
        } catch (Exception e2) {
            p0.a("OMSDK", e2.getMessage());
        }
    }

    public AbstractC4530b getAdSession() {
        return this.f24408r;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerNetWorkReceiver();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterNetWorkReceiver();
    }

    public void registerNetWorkReceiver() {
        try {
            if (this.f24409s == null) {
                this.f24409s = new NetWorkStateReceiver(this);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            getContext().registerReceiver(this.f24409s, intentFilter);
        } catch (Throwable th) {
            p0.a(f24407t, th.getMessage());
        }
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f24408r = abstractC4530b;
    }

    public void unregisterNetWorkReceiver() {
        try {
            NetWorkStateReceiver netWorkStateReceiver = this.f24409s;
            if (netWorkStateReceiver != null) {
                netWorkStateReceiver.a();
                getContext().unregisterReceiver(this.f24409s);
            }
        } catch (Throwable th) {
            p0.a(f24407t, th.getMessage());
        }
    }
}
