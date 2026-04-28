package com.kwai.network.a;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class tf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final re f23325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<re> f23326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qe f23327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final te f23328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final re f23329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f23330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f23331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f23332i;

    public enum a {
        Butt,
        Round,
        Unknown;

        public Paint.Cap a() {
            int iOrdinal = ordinal();
            return iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum b {
        Miter,
        Round,
        Bevel;

        public Paint.Join a() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public tf(String str, @Nullable re reVar, List<re> list, qe qeVar, te teVar, re reVar2, a aVar, b bVar, float f5) {
        this.f23324a = str;
        this.f23325b = reVar;
        this.f23326c = list;
        this.f23327d = qeVar;
        this.f23328e = teVar;
        this.f23329f = reVar2;
        this.f23330g = aVar;
        this.f23331h = bVar;
        this.f23332i = f5;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new od(pcVar, vfVar, this);
    }

    public qe b() {
        return this.f23327d;
    }

    public re c() {
        return this.f23325b;
    }

    public b d() {
        return this.f23331h;
    }

    public List<re> e() {
        return this.f23326c;
    }

    public float f() {
        return this.f23332i;
    }

    public String g() {
        return this.f23324a;
    }

    public te h() {
        return this.f23328e;
    }

    public re i() {
        return this.f23329f;
    }

    public a a() {
        return this.f23330g;
    }
}
