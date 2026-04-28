package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.j0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f25109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f25110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f25114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25117i;
    private long j;

    public void a(long j) {
        this.j = j;
    }

    public double b() {
        return this.f25110b;
    }

    public long c() {
        return this.j;
    }

    public String d() {
        return this.f25111c;
    }

    public String e() {
        return this.f25112d;
    }

    public int f() {
        return this.f25113e;
    }

    public int g() {
        return this.f25115g;
    }

    public long h() {
        return this.f25116h;
    }

    public CopyOnWriteArrayList<CampaignEx> a() {
        return this.f25109a;
    }

    public void b(String str) {
        this.f25111c = str;
    }

    public void c(String str) {
        this.f25112d = str;
    }

    public void d(String str) {
        this.f25117i = str;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f25109a = copyOnWriteArrayList;
    }

    public void b(int i7) {
        this.f25115g = i7;
    }

    public void c(long j) {
        this.f25116h = j;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strA = j0.a(str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            double d9 = Double.parseDouble(strA);
            if (d9 <= 0.0d) {
                return;
            }
            this.f25110b = d9;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b(long j) {
        this.f25114f = j;
    }

    public void a(int i7) {
        this.f25113e = i7;
    }
}
