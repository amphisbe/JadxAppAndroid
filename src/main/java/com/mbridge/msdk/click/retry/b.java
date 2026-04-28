package com.mbridge.msdk.click.retry;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f24572l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet<String> f24575c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f24576d = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f24577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24581i;
    private int j;

    public b(String str, String str2) {
        this.f24573a = str;
        a(str2);
    }

    public void a(boolean z3) {
        this.f24580h = z3;
    }

    public void b(boolean z3) {
        this.f24581i = z3;
    }

    public long c() {
        return this.f24576d;
    }

    public int d() {
        return this.j;
    }

    public int e() {
        return this.f24574b;
    }

    public String f() {
        return this.f24578f;
    }

    public String g() {
        return this.f24573a;
    }

    public int h() {
        return this.f24579g;
    }

    public boolean i() {
        return this.f24580h;
    }

    public boolean j() {
        return this.f24581i;
    }

    public void a(int i7) {
        this.j = i7;
    }

    public void b(int i7) {
        this.f24579g = i7;
    }

    public CampaignEx a() {
        return this.f24577e;
    }

    public void b(String str) {
        this.f24578f = str;
    }

    public void a(CampaignEx campaignEx) {
        this.f24577e = campaignEx;
    }

    public HashSet<String> b() {
        return this.f24575c;
    }

    public void a(String str) {
        this.f24574b++;
        this.f24575c.add(str);
    }
}
