package com.facebook.ads;

import android.content.res.Configuration;
import com.facebook.ads.internal.api.AdViewParentApi;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements AdViewParentApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdView f19467a;

    public a(AdView adView) {
        this.f19467a = adView;
    }

    @Override // com.facebook.ads.internal.api.AdViewParentApi
    public final void onConfigurationChanged(Configuration configuration) {
        super/*android.view.View*/.onConfigurationChanged(configuration);
    }
}
