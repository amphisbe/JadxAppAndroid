package com.kwai.network.a;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class qf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f23107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final qe f23109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final te f23110e;

    public qf(String str, boolean z3, Path.FillType fillType, @Nullable qe qeVar, @Nullable te teVar) {
        this.f23108c = str;
        this.f23106a = z3;
        this.f23107b = fillType;
        this.f23109d = qeVar;
        this.f23110e = teVar;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new ed(pcVar, vfVar, this);
    }

    public Path.FillType b() {
        return this.f23107b;
    }

    public String c() {
        return this.f23108c;
    }

    @Nullable
    public te d() {
        return this.f23110e;
    }

    public String toString() {
        return Z1.a.o(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f23106a, '}');
    }

    @Nullable
    public qe a() {
        return this.f23109d;
    }
}
