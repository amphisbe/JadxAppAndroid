package com.applovin.impl.sdk.ad;

import androidx.arch.core.util.Function;
import com.applovin.impl.v4;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f15602b;

    public /* synthetic */ e(b bVar, int i7) {
        this.f15601a = i7;
        this.f15602b = bVar;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        switch (this.f15601a) {
            case 0:
                return this.f15602b.p((v4) obj);
            case 1:
                return this.f15602b.a((v4) obj);
            case 2:
                return this.f15602b.i((v4) obj);
            case 3:
                return this.f15602b.e((v4) obj);
            case 4:
                return this.f15602b.d((v4) obj);
            case 5:
                return this.f15602b.l((v4) obj);
            case 6:
                return this.f15602b.q((v4) obj);
            case 7:
                return this.f15602b.f((v4) obj);
            case 8:
                return this.f15602b.j((v4) obj);
            case 9:
                return this.f15602b.b((v4) obj);
            case 10:
                return this.f15602b.a((JSONArray) obj);
            case 11:
                return this.f15602b.g((v4) obj);
            default:
                return this.f15602b.c((v4) obj);
        }
    }
}
