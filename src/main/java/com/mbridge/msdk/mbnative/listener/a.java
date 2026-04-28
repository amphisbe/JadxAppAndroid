package com.mbridge.msdk.mbnative.listener;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class a implements NativeListener.NativeAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeListener.NativeAdListener f26572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26573b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f26575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26576e;

    public a() {
    }

    public void a(boolean z3) {
        this.f26576e = z3;
    }

    public void b() {
        this.f26573b = true;
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.f26572a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.f26572a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        this.f26573b = false;
        NativeListener.NativeAdListener nativeAdListener = this.f26572a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f26575d == null) {
                this.f26575d = c.m().d();
            }
            if (TextUtils.isEmpty(this.f26574c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.f26575d, str, this.f26574c, this.f26576e, (CampaignEx) null);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List<Campaign> list, int i7) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.f26573b = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.f26572a != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.f26572a.onAdLoaded(copyOnWriteArrayList, i7);
                } else {
                    this.f26572a.onAdLoaded(list, i7);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i7) {
        NativeListener.NativeAdListener nativeAdListener = this.f26572a;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i7);
        }
    }

    public void a(String str) {
        this.f26574c = str;
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.f26572a = nativeAdListener;
    }

    public boolean a() {
        return this.f26573b;
    }

    public void a(CampaignEx campaignEx, String str) {
        this.f26573b = false;
        NativeListener.NativeAdListener nativeAdListener = this.f26572a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f26575d == null) {
                this.f26575d = c.m().d();
            }
            if (TextUtils.isEmpty(this.f26574c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.f26575d, str, this.f26574c, this.f26576e, campaignEx);
        }
    }
}
