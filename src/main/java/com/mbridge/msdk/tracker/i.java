package com.mbridge.msdk.tracker;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class i implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f28811i = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_error_message TEXT,report_count INTEGER)";
    static String j = "DROP TABLE IF EXISTS %s";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f28812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f28816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28817f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28818g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f28819h;

    public i(e eVar) {
        this.f28812a = eVar;
        this.f28815d = eVar.i();
    }

    public void a(boolean z3) {
        this.f28818g = z3;
    }

    public void b(boolean z3) {
        this.f28817f = z3;
    }

    public int c() {
        return this.f28813b;
    }

    public String d() {
        return this.f28819h;
    }

    public int e() {
        return this.f28814c;
    }

    public String f() {
        return this.f28815d;
    }

    public boolean g() {
        return this.f28818g;
    }

    public boolean h() {
        return this.f28817f;
    }

    public e a() {
        return this.f28812a;
    }

    public void b(int i7) {
        this.f28814c = i7;
    }

    public void a(int i7) {
        this.f28813b = i7;
    }

    public long b() {
        return this.f28816e;
    }

    public void a(long j9) {
        this.f28816e = j9;
    }

    public void a(String str) {
        this.f28819h = str;
    }
}
