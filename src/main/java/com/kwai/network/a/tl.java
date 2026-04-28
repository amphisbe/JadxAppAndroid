package com.kwai.network.a;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class tl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public vl f23341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final xm f23342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final om f23343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ul f23344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final b3 f23345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final on f23346f;

    public tl(@NonNull Context context, @NonNull b3 b3Var, @NonNull xm xmVar, @NonNull pn pnVar, @Nullable on onVar) {
        om omVar = new om();
        this.f23343c = omVar;
        this.f23342b = xmVar;
        this.f23345e = b3Var;
        this.f23346f = onVar;
        ul ulVar = new ul(context, xmVar, omVar, b3Var, pnVar);
        this.f23344d = ulVar;
        this.f23341a = new vl(ulVar, b3Var, onVar);
        u8.a("ADBrowserRIAID_MODEL_NAME riaidModel.key:" + b3Var.f21770i);
    }

    @Nullable
    public static Pair<ln, View> a(@NonNull Map<Integer, ln> map, int i7) {
        View viewB;
        Iterator<Map.Entry<Integer, ln>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            ln value = it.next().getValue();
            if (value != null && value.j() != null && (viewB = value.b(i7)) != null) {
                return new Pair<>(value, viewB);
            }
        }
        return null;
    }

    public void b() {
        gc.a("ADBrowserLogger", "ADBrowser onDidAppear");
        vl vlVar = this.f23341a;
        o0 o0Var = vlVar.f23510a.f21762a;
        if (o0Var != null) {
            int[] iArr = o0Var.f22880a;
            if (iArr.length > 0) {
                for (int i7 : iArr) {
                    vlVar.f23514e.a(i7);
                }
            }
        }
    }

    public void c() {
        gc.a("ADBrowserLogger", "ADBrowser onDidDisappear");
        vl vlVar = this.f23341a;
        o0 o0Var = vlVar.f23510a.f21762a;
        if (o0Var != null) {
            int[] iArr = o0Var.f22881b;
            if (iArr.length > 0) {
                for (int i7 : iArr) {
                    vlVar.f23514e.a(i7);
                }
            }
        }
    }

    public void d() {
        gc.a("ADBrowserLogger", "ADBrowser onDidLoad");
        vl vlVar = this.f23341a;
        vlVar.getClass();
        gc.a("ADBrowserLogger", "ADDirector 首帧时长 onADEnter广告准备展示时间 ：" + System.currentTimeMillis());
        vlVar.f23512c.f23422f.a(vlVar.f23510a.f21766e);
        vlVar.f23512c.f23423g.a(vlVar.f23510a.f21767f);
        o0 o0Var = vlVar.f23510a.f21762a;
        if (o0Var != null) {
            int[] iArr = o0Var.f22882c;
            if (iArr.length > 0) {
                for (int i7 : iArr) {
                    vlVar.f23514e.a(i7);
                }
            }
        }
    }

    public void e() {
        gc.a("ADBrowserLogger", "ADBrowser onDidUnload");
        this.f23343c.f22955a.clear();
        vl vlVar = this.f23341a;
        o0 o0Var = vlVar.f23510a.f21762a;
        if (o0Var != null) {
            int[] iArr = o0Var.f22883d;
            if (iArr.length > 0) {
                for (int i7 : iArr) {
                    vlVar.f23514e.a(i7);
                }
            }
        }
        vlVar.b();
        this.f23341a = new vl(this.f23344d, this.f23345e, this.f23346f);
    }

    public void a(@Nullable dn dnVar) {
        if (dnVar != null) {
            this.f23344d.j.add(dnVar);
        }
    }

    public void a() {
        gc.a("ADBrowserLogger", "ADBrowser onDestroy");
        this.f23344d.j.clear();
        this.f23343c.f22955a.clear();
        this.f23341a.b();
    }
}
