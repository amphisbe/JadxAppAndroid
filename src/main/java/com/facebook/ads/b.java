package com.facebook.ads;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.MotionEvent;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;
import z9.AbstractC4747a;
import z9.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements AudienceNetworkActivityApi, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f19468a;

    public b(A9.a indicatorOptions) {
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        b(indicatorOptions);
    }

    @Override // z9.d
    public void a(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        AbstractC4747a abstractC4747a = (AbstractC4747a) this.f19468a;
        if (abstractC4747a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIDrawer");
        }
        abstractC4747a.a(canvas);
    }

    public void b(A9.a indicatorOptions) {
        z9.c cVar;
        Object bVar;
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        int i7 = indicatorOptions.f254b;
        if (i7 == 2) {
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            cVar = new z9.c(indicatorOptions, 0);
        } else if (i7 != 4) {
            bVar = new z9.b(indicatorOptions);
            this.f19468a = bVar;
        } else {
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            cVar = new z9.c(indicatorOptions, 1);
        }
        bVar = cVar;
        this.f19468a = bVar;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super/*android.app.Activity*/.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void finish(int i7) {
        super/*android.app.Activity*/.finish();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onActivityResult(int i7, int i9, Intent intent) {
        super/*android.app.Activity*/.onActivityResult(i7, i9, intent);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onBackPressed() {
        super/*android.app.Activity*/.onBackPressed();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onConfigurationChanged(Configuration configuration) {
        super/*android.app.Activity*/.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onCreate(Bundle bundle) {
        super/*android.app.Activity*/.onCreate(bundle);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onDestroy() {
        super/*android.app.Activity*/.onDestroy();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onPause() {
        super/*android.app.Activity*/.onPause();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onResume() {
        super/*android.app.Activity*/.onResume();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onSaveInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onStart() {
        super/*android.app.Activity*/.onStart();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public void onStop() {
        super/*android.app.Activity*/.onStop();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.onTouchEvent(motionEvent);
    }
}
