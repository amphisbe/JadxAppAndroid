package com.mbridge.msdk.foundation.same.webview;

import android.webkit.DownloadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public class a implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f25808b;

    public a(CampaignEx campaignEx) {
        this.f25808b = campaignEx;
    }

    public void a(String str) {
        this.f25807a = str;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
    }
}
