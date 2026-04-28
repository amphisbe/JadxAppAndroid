package com.facebook.internal;

import java.util.EnumSet;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumSet f19754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3007n f19756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONArray f19759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19760i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f19761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final JSONArray f19762m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final JSONArray f19763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final JSONArray f19764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final JSONArray f19765p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final JSONArray f19766q;

    public x(boolean z3, String nuxContent, int i7, EnumSet smartLoginOptions, HashMap dialogConfigurations, boolean z7, C3007n errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z10, boolean z11, JSONArray jSONArray, String sdkUpdateMessage, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6) {
        Intrinsics.checkNotNullParameter(nuxContent, "nuxContent");
        Intrinsics.checkNotNullParameter(smartLoginOptions, "smartLoginOptions");
        Intrinsics.checkNotNullParameter(dialogConfigurations, "dialogConfigurations");
        Intrinsics.checkNotNullParameter(errorClassification, "errorClassification");
        Intrinsics.checkNotNullParameter(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        Intrinsics.checkNotNullParameter(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        Intrinsics.checkNotNullParameter(sdkUpdateMessage, "sdkUpdateMessage");
        this.f19752a = z3;
        this.f19753b = i7;
        this.f19754c = smartLoginOptions;
        this.f19755d = z7;
        this.f19756e = errorClassification;
        this.f19757f = z10;
        this.f19758g = z11;
        this.f19759h = jSONArray;
        this.f19760i = sdkUpdateMessage;
        this.j = str;
        this.k = str2;
        this.f19761l = str3;
        this.f19762m = jSONArray2;
        this.f19763n = jSONArray3;
        this.f19764o = jSONArray4;
        this.f19765p = jSONArray5;
        this.f19766q = jSONArray6;
    }
}
