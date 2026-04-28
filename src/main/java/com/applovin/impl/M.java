package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.d5;
import com.applovin.impl.r1;
import com.applovin.impl.y7;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13426b;

    public /* synthetic */ M(Object obj, int i7) {
        this.f13425a = i7;
        this.f13426b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13425a) {
            case 0:
                ((d5.c) this.f13426b).a();
                break;
            case 1:
                ((r1.g) this.f13426b).a();
                break;
            case 2:
                ((y7.a) this.f13426b).b();
                break;
            case 3:
                c1.b((Context) this.f13426b);
                break;
            case 4:
                ((e3) this.f13426b).notifyDataSetChanged();
                break;
            case 5:
                ((k2) this.f13426b).notifyDataSetChanged();
                break;
            case 6:
                ((SharedPreferences.Editor) this.f13426b).commit();
                break;
            case 7:
                ((q5) this.f13426b).e();
                break;
            case 8:
                ((s4) this.f13426b).c();
                break;
            case 9:
                ((t5) this.f13426b).e();
                break;
            case 10:
                ((C1083a) this.f13426b).b();
                break;
            case 11:
                ((C1131y0) this.f13426b).notifyDataSetChanged();
                break;
            case 12:
                ((y7) this.f13426b).a();
                break;
            default:
                ((z4) this.f13426b).h();
                break;
        }
    }
}
