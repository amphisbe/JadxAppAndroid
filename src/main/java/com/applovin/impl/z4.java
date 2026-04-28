package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.k3;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class z4 extends w4 implements k3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final com.applovin.impl.sdk.ad.b f16425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AppLovinAdLoadListener f16426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.applovin.impl.sdk.m f16427i;
    private final Collection j;
    private boolean k;

    public z4(String str, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        if (bVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.f16425g = bVar;
        this.f16426h = appLovinAdLoadListener;
        this.f16427i = kVar.H();
        this.j = g();
    }

    private Collection g() {
        HashSet hashSet = new HashSet();
        for (char c5 : ((String) this.f16225a.a(l4.f14293E0)).toCharArray()) {
            hashSet.add(Character.valueOf(c5));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f16426h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.f16425g);
            this.f16426h = null;
        }
    }

    @Override // com.applovin.impl.k3.a
    public void a(q2 q2Var) {
        if (q2Var.O().equalsIgnoreCase(this.f16425g.M())) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Updating flag for timeout...");
            }
            f();
        }
        this.f16225a.Z().b(this);
    }

    public Uri b(String str, List list, boolean z3) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Caching video " + str + "...");
        }
        String strA = this.f16427i.a(a(), str, this.f16425g.getCachePrefix(), list, z3, this.f16225a.H().a(str, this.f16425g), this.f16425g.i0(), a2.a((AppLovinAdImpl) this.f16425g));
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Failed to cache video: " + str);
            }
            this.f16225a.E().a(y1.f16347r0, "cacheVideo", CollectionUtils.hashMap("url", str));
            a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File fileA = this.f16427i.a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Unable to retrieve File from cached video filename = " + strA);
            }
            this.f16225a.E().a(y1.f16347r0, "retrieveVideoFile", CollectionUtils.hashMap("url", strA));
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Finish caching video for ad #" + this.f16425g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
            }
            return uriFromFile;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Unable to create URI from cached video file = " + fileA);
        }
        this.f16225a.E().a(y1.f16347r0, "extractUriFromVideoFile", CollectionUtils.hashMap("url", strA));
        return null;
    }

    public Uri c(String str) {
        return b(str, this.f16425g.c0(), true);
    }

    public void f() {
        this.k = true;
    }

    public void i() {
        if (AbstractC1104k0.d()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Caching mute images...");
        }
        Uri uriA = a(this.f16425g.Q(), "mute");
        if (uriA != null) {
            this.f16425g.b(uriA);
        }
        Uri uriA2 = a(this.f16425g.j0(), CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        if (uriA2 != null) {
            this.f16425g.c(uriA2);
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Ad updated with muteImageFilename = " + this.f16425g.Q() + ", unmuteImageFilename = " + this.f16425g.j0());
        }
    }

    public void j() {
        this.f16225a.Z().b(this);
        MaxAdFormat maxAdFormatD = this.f16425g.getAdZone().d();
        if (((Boolean) this.f16225a.a(l4.f14393T0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.f16225a.h().b(this.f16425g);
        }
    }

    public boolean k() {
        return this.k;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f16425g.k1()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Subscribing to timeout events...");
            }
            this.f16225a.Z().a(this);
        }
    }

    public String c(String str, List list, boolean z3) {
        try {
            InputStream inputStreamA = this.f16427i.a(str, list, z3, a2.a((AppLovinAdImpl) this.f16425g));
            if (inputStreamA == null) {
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                return null;
            }
            try {
                String strA = this.f16427i.a(inputStreamA);
                inputStreamA.close();
                return strA;
            } finally {
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unknown failure to read input stream.", th);
            }
            this.f16227c.a(this.f16226b, th);
            this.f16225a.E().a(this.f16226b, "readInputStreamAsString", th);
            return null;
        }
    }

    public void e() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Rendered new ad:" + this.f16425g);
        }
        AppLovinSdkUtils.runOnUiThread(new M(this, 13));
    }

    public Uri a(Uri uri, String str) {
        if (uri == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "No " + str + " image to cache");
            }
            return null;
        }
        String string = uri.toString();
        if (TextUtils.isEmpty(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Caching " + str + " image...");
        }
        return b(string);
    }

    public Uri a(String str, List list, boolean z3) {
        try {
            String strA = this.f16427i.a(a(), str, this.f16425g.getCachePrefix(), list, z3, this.f16225a.H().a(str, this.f16425g), this.f16425g.i0(), a2.a((AppLovinAdImpl) this.f16425g));
            if (StringUtils.isValidString(strA)) {
                File fileA = this.f16427i.a(strA, a());
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f16227c.b(this.f16226b, "Unable to extract Uri from image file");
                    }
                    this.f16225a.E().a(y1.f16347r0, "extractUriFromImageFile", CollectionUtils.hashMap("url", strA));
                    return null;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Unable to retrieve File from cached image filename = " + strA);
                }
                this.f16225a.E().a(y1.f16347r0, "retrieveImageFile", CollectionUtils.hashMap("url", strA));
                return null;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Failed to cache image: " + str);
            }
            this.f16225a.E().a(y1.f16347r0, "cacheImageResource", CollectionUtils.hashMap("url", str));
            return null;
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Failed to cache image at url = " + str, th);
            }
            this.f16225a.E().a(this.f16226b, "cacheImageResource", th, CollectionUtils.hashMap("url", str));
            return null;
        }
    }

    public Uri b(String str) {
        return a(str, this.f16425g.c0(), true);
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        String strL0 = bVar.l0();
        if (bVar.V0() && StringUtils.isValidString(strL0)) {
            String strA = a(strL0, bVar.c0(), bVar);
            bVar.c(strA);
            this.f16227c.f(this.f16226b, "Ad updated with video button HTML assets cached = " + strA);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0038, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r12, java.util.List r13, com.applovin.impl.sdk.ad.b r14) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z4.a(java.lang.String, java.util.List, com.applovin.impl.sdk.ad.b):java.lang.String");
    }

    private Uri a(String str, String str2) {
        File fileA = this.f16427i.a(a7.a(Uri.parse(str2), this.f16425g.getCachePrefix(), this.f16225a), com.applovin.impl.sdk.k.o());
        if (fileA == null) {
            return null;
        }
        if (!((Boolean) this.f16225a.a(l4.f14533m6)).booleanValue() && this.f16427i.a(fileA)) {
            return Uri.parse(AdPayload.FILE_SCHEME + fileA.getAbsolutePath());
        }
        String strM = AbstractC3879d.m(str, str2);
        if (!this.f16427i.a(fileA, strM, Arrays.asList(str), this.f16225a.H().a(strM, this.f16425g), this.f16425g.i0(), a2.a((AppLovinAdImpl) this.f16425g))) {
            return null;
        }
        return Uri.parse(AdPayload.FILE_SCHEME + fileA.getAbsolutePath());
    }

    public void a(int i7) {
        if (this.f16426h != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Calling back ad load failed with error code: " + i7);
            }
            this.f16426h.failedToReceiveAd(i7);
            this.f16426h = null;
        }
        f();
    }
}
