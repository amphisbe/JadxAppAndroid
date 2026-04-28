package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.video.bt.component.e;
import java.io.Serializable;
import java.util.HashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Throwable f25399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f25400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBridgeIds f25401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25404i;
    private int j = -1;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HashMap<Object, Object> f25405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f25409p;

    public b(int i7) {
        this.f25396a = i7;
        this.f25397b = a.b(i7);
    }

    public void a(Throwable th) {
        this.f25399d = th;
    }

    public int b() {
        return this.f25396a;
    }

    public void c(String str) {
        this.f25398c = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public MBridgeIds e() {
        if (this.f25401f == null) {
            this.f25401f = new MBridgeIds();
        }
        return this.f25401f;
    }

    public String f() {
        return this.f25403h;
    }

    public String g() {
        int i7;
        String strA = !TextUtils.isEmpty(this.f25398c) ? this.f25398c : "";
        if (TextUtils.isEmpty(strA) && (i7 = this.f25396a) != -1) {
            strA = a.a(i7);
        }
        Throwable th = this.f25399d;
        if (th == null) {
            return strA;
        }
        String message = th.getMessage();
        return !TextUtils.isEmpty(message) ? AbstractC3879d.n(strA, " # ", message) : strA;
    }

    public String h() {
        return this.k;
    }

    public int i() {
        return this.j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MBFailureReason{errorCode=");
        sb2.append(this.f25396a);
        sb2.append(", errorSubType=");
        sb2.append(this.f25397b);
        sb2.append(", message='");
        sb2.append(this.f25398c);
        sb2.append("', cause=");
        sb2.append(this.f25399d);
        sb2.append(", campaign=");
        sb2.append(this.f25400e);
        sb2.append(", ids=");
        sb2.append(this.f25401f);
        sb2.append(", requestId='");
        sb2.append(this.f25402g);
        sb2.append("', localRequestId='");
        sb2.append(this.f25403h);
        sb2.append("', isHeaderBidding=");
        sb2.append(this.f25404i);
        sb2.append(", typeD=");
        sb2.append(this.j);
        sb2.append(", reasonD='");
        sb2.append(this.k);
        sb2.append("', extraMap=");
        sb2.append(this.f25405l);
        sb2.append(", serverErrorCode=");
        sb2.append(this.f25406m);
        sb2.append(", errorUrl='");
        sb2.append(this.f25407n);
        sb2.append("', serverErrorResponse='");
        return e.i(sb2, this.f25408o, "'}");
    }

    public CampaignEx a() {
        return this.f25400e;
    }

    public void b(String str) {
        this.f25403h = str;
    }

    public int c() {
        return this.f25397b;
    }

    public String d() {
        return this.f25409p;
    }

    public void a(CampaignEx campaignEx) {
        this.f25400e = campaignEx;
    }

    public void a(MBridgeIds mBridgeIds) {
        this.f25401f = mBridgeIds;
    }

    public b(int i7, String str) {
        this.f25396a = i7;
        if (!TextUtils.isEmpty(str)) {
            a("his_reason", str);
        }
        this.f25398c = str;
        this.f25397b = a.b(i7);
    }

    public void a(boolean z3) {
        this.f25404i = z3;
    }

    public void a(Object obj, Object obj2) {
        if (this.f25405l == null) {
            this.f25405l = new HashMap<>();
        }
        this.f25405l.put(obj, obj2);
    }

    public Object a(Object obj) {
        HashMap<Object, Object> map = this.f25405l;
        if (map != null && map.containsKey(obj)) {
            return this.f25405l.get(obj);
        }
        return null;
    }

    public void a(int i7) {
        this.j = i7;
    }

    public void a(String str) {
        this.f25409p = str;
    }
}
