package com.kwai.network.a;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ge {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AssetManager f22171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ic f22172e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pe<String> f22168a = new pe<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<pe<String>, Typeface> f22169b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Typeface> f22170c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22173f = ".ttf";

    public ge(Drawable.Callback callback, @Nullable ic icVar) {
        AssetManager assets;
        this.f22172e = icVar;
        if (callback instanceof View) {
            assets = ((View) callback).getContext().getAssets();
        } else {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            assets = null;
        }
        this.f22171d = assets;
    }
}
