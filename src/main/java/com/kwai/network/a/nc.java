package com.kwai.network.a;

import android.graphics.Rect;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xc f22833a = new xc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<String> f22834b = new HashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, List<yf>> f22835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, qc> f22836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, ke> f22837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r.l f22838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r.i f22839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<yf> f22840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f22841i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22842l;

    public float a() {
        return (long) ((b() / this.f22842l) * 1000.0f);
    }

    public float b() {
        return this.k - this.j;
    }

    public List<yf> c() {
        return this.f22840h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<yf> it = this.f22840h.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().a("\t"));
        }
        return sb2.toString();
    }

    public void a(String str) {
        Log.w("LOTTIE", str);
        this.f22834b.add(str);
    }

    public yf a(long j) {
        return (yf) this.f22839g.c(null, j);
    }
}
