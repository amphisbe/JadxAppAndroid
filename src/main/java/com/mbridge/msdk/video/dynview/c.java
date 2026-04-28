package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f29338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f29341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f29342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f29345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<CampaignEx> f29346i;
    private int j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f29347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f29348m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f29349n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f29350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f29351p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f29352q;

    public static class b implements InterfaceC0285c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f29353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f29356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f29357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f29358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f29359g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View f29360h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<CampaignEx> f29361i;
        private int j;
        private boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<String> f29362l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f29363m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f29364n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f29365o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f29366p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f29367q;

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public c build() {
            return new c(this);
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c fileDirs(List<String> list) {
            this.f29362l = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c orientation(int i7) {
            this.f29358f = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(Context context) {
            this.f29353a = context.getApplicationContext();
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c b(int i7) {
            this.f29355c = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c c(String str) {
            this.f29354b = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c d(int i7) {
            this.f29363m = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c e(int i7) {
            this.f29366p = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c f(int i7) {
            this.f29365o = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(float f5) {
            this.f29357e = f5;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c b(float f5) {
            this.f29356d = f5;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c c(int i7) {
            this.f29359g = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(View view) {
            this.f29360h = view;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c b(String str) {
            this.f29367q = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(List<CampaignEx> list) {
            this.f29361i = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(int i7) {
            this.j = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(boolean z3) {
            this.k = z3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0285c
        public InterfaceC0285c a(String str) {
            this.f29364n = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.c$c, reason: collision with other inner class name */
    public interface InterfaceC0285c {
        InterfaceC0285c a(float f5);

        InterfaceC0285c a(int i7);

        InterfaceC0285c a(Context context);

        InterfaceC0285c a(View view);

        InterfaceC0285c a(String str);

        InterfaceC0285c a(List<CampaignEx> list);

        InterfaceC0285c a(boolean z3);

        InterfaceC0285c b(float f5);

        InterfaceC0285c b(int i7);

        InterfaceC0285c b(String str);

        c build();

        InterfaceC0285c c(int i7);

        InterfaceC0285c c(String str);

        InterfaceC0285c d(int i7);

        InterfaceC0285c e(int i7);

        InterfaceC0285c f(int i7);

        InterfaceC0285c fileDirs(List<String> list);

        InterfaceC0285c orientation(int i7);
    }

    public static b a() {
        return new b();
    }

    public List<CampaignEx> b() {
        return this.f29346i;
    }

    public Context c() {
        return this.f29338a;
    }

    public List<String> d() {
        return this.f29347l;
    }

    public int e() {
        return this.f29350o;
    }

    public String f() {
        return this.f29339b;
    }

    public int g() {
        return this.f29340c;
    }

    public int h() {
        return this.f29343f;
    }

    public View i() {
        return this.f29345h;
    }

    public int j() {
        return this.f29344g;
    }

    public float k() {
        return this.f29341d;
    }

    public int l() {
        return this.j;
    }

    public float m() {
        return this.f29342e;
    }

    public String n() {
        return this.f29352q;
    }

    public int o() {
        return this.f29351p;
    }

    public boolean p() {
        return this.k;
    }

    private c(b bVar) {
        this.f29342e = bVar.f29357e;
        this.f29341d = bVar.f29356d;
        this.f29343f = bVar.f29358f;
        this.f29344g = bVar.f29359g;
        this.f29338a = bVar.f29353a;
        this.f29339b = bVar.f29354b;
        this.f29340c = bVar.f29355c;
        this.f29345h = bVar.f29360h;
        this.f29346i = bVar.f29361i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.f29347l = bVar.f29362l;
        this.f29348m = bVar.f29363m;
        this.f29349n = bVar.f29364n;
        this.f29350o = bVar.f29365o;
        this.f29351p = bVar.f29366p;
        this.f29352q = bVar.f29367q;
    }
}
