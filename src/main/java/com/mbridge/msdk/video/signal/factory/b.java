package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.a;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.impl.i;
import com.mbridge.msdk.video.signal.impl.j;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.impl.m;
import com.mbridge.msdk.video.signal.impl.n;
import com.mbridge.msdk.video.signal.impl.o;
import com.mbridge.msdk.video.signal.impl.q;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Activity f30267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WebView f30268i;
    private MBridgeVideoView j;
    private MBridgeContainerView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CampaignEx f30269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MBridgeBTContainer f30270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a.InterfaceC0299a f30271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f30272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<CampaignEx> f30273p;

    public b(Activity activity) {
        this.f30267h = activity;
    }

    public void a(k kVar) {
        this.f30261b = kVar;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        WebView webView = this.f30268i;
        if (webView == null) {
            return super.getActivityProxy();
        }
        if (this.f30260a == null) {
            this.f30260a = new i(webView);
        }
        return this.f30260a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.i getIJSRewardVideoV1() {
        Activity activity;
        MBridgeContainerView mBridgeContainerView = this.k;
        if (mBridgeContainerView == null || (activity = this.f30267h) == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.f30265f == null) {
            this.f30265f = new o(activity, mBridgeContainerView);
        }
        return this.f30265f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSBTModule() {
        if (this.f30267h == null || this.f30270m == null) {
            return super.getJSBTModule();
        }
        if (this.f30266g == null) {
            this.f30266g = new j(this.f30267h, this.f30270m);
        }
        return this.f30266g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        CampaignEx campaignEx;
        List<CampaignEx> list;
        Activity activity = this.f30267h;
        if (activity == null || (campaignEx = this.f30269l) == null) {
            return super.getJSCommon();
        }
        if (this.f30261b == null) {
            this.f30261b = new k(activity, campaignEx);
        }
        if (this.f30269l.getDynamicTempCode() == 5 && (list = this.f30273p) != null) {
            d dVar = this.f30261b;
            if (dVar instanceof k) {
                ((k) dVar).a(list);
            }
        }
        this.f30261b.setActivity(this.f30267h);
        this.f30261b.setUnitId(this.f30272o);
        this.f30261b.a(this.f30271n);
        return this.f30261b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSContainerModule() {
        MBridgeContainerView mBridgeContainerView = this.k;
        if (mBridgeContainerView == null) {
            return super.getJSContainerModule();
        }
        if (this.f30264e == null) {
            this.f30264e = new m(mBridgeContainerView);
        }
        return this.f30264e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        WebView webView = this.f30268i;
        if (webView == null) {
            return super.getJSNotifyProxy();
        }
        if (this.f30263d == null) {
            this.f30263d = new n(webView);
        }
        return this.f30263d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.j getJSVideoModule() {
        MBridgeVideoView mBridgeVideoView = this.j;
        if (mBridgeVideoView == null) {
            return super.getJSVideoModule();
        }
        if (this.f30262c == null) {
            this.f30262c = new q(mBridgeVideoView);
        }
        return this.f30262c;
    }

    public void a(List<CampaignEx> list) {
        this.f30273p = list;
    }

    public b(Activity activity, MBridgeBTContainer mBridgeBTContainer, WebView webView) {
        this.f30267h = activity;
        this.f30270m = mBridgeBTContainer;
        this.f30268i = webView;
    }

    public b(Activity activity, WebView webView, MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, a.InterfaceC0299a interfaceC0299a) {
        this.f30267h = activity;
        this.f30268i = webView;
        this.j = mBridgeVideoView;
        this.k = mBridgeContainerView;
        this.f30269l = campaignEx;
        this.f30271n = interfaceC0299a;
        this.f30272o = mBridgeVideoView.getUnitId();
    }
}
