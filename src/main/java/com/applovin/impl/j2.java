package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes.dex */
public class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected c f14128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f14129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected SpannedString f14130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SpannedString f14131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f14132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f14133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f14134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f14135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f14136i;
    protected int j;
    protected int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f14137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f14138m;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f14139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f14140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SpannedString f14141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        SpannedString f14142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f14143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f14144f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f14145g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f14146h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f14147i = -16777216;
        int j = -16777216;
        int k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f14148l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f14149m;

        public b(c cVar) {
            this.f14139a = cVar;
        }

        public b a(boolean z3) {
            this.f14140b = z3;
            return this;
        }

        public b b(SpannedString spannedString) {
            this.f14141c = spannedString;
            return this;
        }

        public b c(String str) {
            return a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b d(String str) {
            return b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b a(SpannedString spannedString) {
            this.f14142d = spannedString;
            return this;
        }

        public b b(String str) {
            this.f14143e = str;
            return this;
        }

        public b a(String str) {
            this.f14144f = str;
            return this;
        }

        public b b(int i7) {
            this.f14148l = i7;
            return this;
        }

        public b c(int i7) {
            this.j = i7;
            return this;
        }

        public b d(int i7) {
            this.f14147i = i7;
            return this;
        }

        public b a(int i7) {
            this.f14146h = i7;
            return this;
        }

        public b b(boolean z3) {
            this.f14149m = z3;
            return this;
        }

        public b a(Context context) {
            this.f14146h = R.drawable.applovin_ic_disclosure_arrow;
            this.f14148l = AbstractC1100i0.a(R.color.applovin_sdk_disclosureButtonColor, context);
            return this;
        }

        public j2 a() {
            return new j2(this);
        }
    }

    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14157a;

        c(int i7) {
            this.f14157a = i7;
        }

        public int b() {
            return this == SECTION ? R.layout.mediation_debugger_list_section : this == SECTION_CENTERED ? R.layout.mediation_debugger_list_section_centered : this == SIMPLE ? android.R.layout.simple_list_item_1 : this == DETAIL ? R.layout.applovin_debugger_list_item_detail : R.layout.mediation_debugger_list_item_right_detail;
        }

        public int c() {
            return this.f14157a;
        }
    }

    public static b a() {
        return a(c.RIGHT_DETAIL);
    }

    public static int n() {
        return c.COUNT.c();
    }

    public String b() {
        return this.f14133f;
    }

    public String c() {
        return this.f14132e;
    }

    public int d() {
        return this.f14135h;
    }

    public int e() {
        return this.f14137l;
    }

    public SpannedString f() {
        return this.f14131d;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return this.f14134g;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.f14128a.b();
    }

    public SpannedString k() {
        return this.f14130c;
    }

    public int l() {
        return this.f14136i;
    }

    public int m() {
        return this.f14128a.c();
    }

    public boolean o() {
        return this.f14129b;
    }

    public boolean p() {
        return this.f14138m;
    }

    public j2(c cVar) {
        this.f14134g = 0;
        this.f14135h = 0;
        this.f14136i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.f14137l = 0;
        this.f14128a = cVar;
    }

    public static b a(c cVar) {
        return new b(cVar);
    }

    private j2(b bVar) {
        this.f14134g = 0;
        this.f14135h = 0;
        this.f14136i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.f14137l = 0;
        this.f14128a = bVar.f14139a;
        this.f14129b = bVar.f14140b;
        this.f14130c = bVar.f14141c;
        this.f14131d = bVar.f14142d;
        this.f14132e = bVar.f14143e;
        this.f14133f = bVar.f14144f;
        this.f14134g = bVar.f14145g;
        this.f14135h = bVar.f14146h;
        this.f14136i = bVar.f14147i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.f14137l = bVar.f14148l;
        this.f14138m = bVar.f14149m;
    }
}
