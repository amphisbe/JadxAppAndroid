package com.applovin.impl.sdk.nativeAd;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.a2;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.w4;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class a extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AppLovinNativeAdImpl f15820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0032a f15821h;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0032a {
        void a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public a(AppLovinNativeAdImpl appLovinNativeAdImpl, k kVar, InterfaceC0032a interfaceC0032a) {
        super("TaskCacheNativeAd", kVar);
        this.f15820g = appLovinNativeAdImpl;
        this.f15821h = interfaceC0032a;
    }

    private float a(Uri uri) {
        FileInputStream fileInputStream;
        int i7;
        int i9;
        File file = new File(uri.getPath());
        if (!file.exists()) {
            return -1.0f;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(fileInputStream, null, options);
                i7 = options.outWidth;
                i9 = options.outHeight;
            } finally {
            }
        } catch (IOException e2) {
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Failed to calculate aspect ratio", e2);
            }
        }
        if (i7 <= 0 || i9 <= 0) {
            fileInputStream.close();
            return -1.0f;
        }
        float f5 = i7 / i9;
        fileInputStream.close();
        return f5;
    }

    private Uri b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Attempting to cache resource: " + uri);
        }
        String strA = this.f16225a.H().a(a(), uri.toString(), this.f15820g.getCachePrefix(), Collections.emptyList(), false, false, 1, (String) this.f16225a.a(l4.f14517k4), a2.a(this.f15820g));
        if (TextUtils.isEmpty(strA)) {
            if (o.a()) {
                this.f16227c.b(this.f16226b, "Unable to cache resource for uri: " + uri);
            }
            return null;
        }
        File fileA = this.f16225a.H().a(strA, a());
        if (fileA != null) {
            Uri uriFromFile = Uri.fromFile(fileA);
            if (uriFromFile != null) {
                return uriFromFile;
            }
            if (o.a()) {
                this.f16227c.b(this.f16226b, "Unable to extract Uri from image file");
            }
            return null;
        }
        if (o.a()) {
            this.f16227c.b(this.f16226b, "Unable to retrieve File from cached image filename = " + strA);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Begin caching ad #" + this.f15820g.getAdIdNumber() + "...");
        }
        Uri uriB = b(this.f15820g.getIconUri());
        if (uriB != null) {
            this.f15820g.setIconUri(uriB);
        }
        Uri uriB2 = b(this.f15820g.getMainImageUri());
        if (uriB2 != null) {
            this.f15820g.setMainImageUri(uriB2);
            float fA = a(uriB2);
            if (fA > 0.0f) {
                this.f15820g.setMainImageAspectRatio(fA);
            }
        }
        Uri uriB3 = b(this.f15820g.getPrivacyIconUri());
        if (uriB3 != null) {
            this.f15820g.setPrivacyIconUri(uriB3);
        }
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Finished caching ad #" + this.f15820g.getAdIdNumber());
        }
        this.f15821h.a(this.f15820g);
    }
}
