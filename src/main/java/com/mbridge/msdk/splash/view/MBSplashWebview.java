package com.mbridge.msdk.splash.view;

import android.content.Context;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import v7.AbstractC4530b;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashWebview extends WindVaneWebView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f28002r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC4530b f28003s;

    public MBSplashWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
        try {
            AbstractC4530b abstractC4530b = this.f28003s;
            if (abstractC4530b != null) {
                abstractC4530b.c();
                this.f28003s = null;
                p0.a("OMSDK", "finish adSession");
            }
        } catch (Exception e2) {
            p0.a("OMSDK", e2.getMessage());
        }
    }

    public AbstractC4530b getAdSession() {
        return this.f28003s;
    }

    public String getRequestId() {
        return this.f28002r;
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f28003s = abstractC4530b;
    }

    public void setRequestId(String str) {
        this.f28002r = str;
    }
}
