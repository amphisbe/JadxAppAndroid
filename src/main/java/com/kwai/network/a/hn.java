package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class hn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ul f22316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<Integer, gn<?>> f22318c = new HashMap();

    public hn(@NonNull ul ulVar, @NonNull b1[] b1VarArr, @NonNull Map<Integer, ln> map) {
        this.f22316a = ulVar;
        this.f22317b = map;
        a(b1VarArr);
    }

    @Nullable
    public String a(int i7) {
        Object objA;
        if (!this.f22318c.containsKey(Integer.valueOf(i7)) || (objA = this.f22318c.get(Integer.valueOf(i7)).a()) == null) {
            return null;
        }
        return objA.toString();
    }

    public final void a(@Nullable b1[] b1VarArr) {
        Map<Integer, gn<?>> map;
        Integer numValueOf;
        gn<?> enVar;
        if (b1VarArr == null) {
            return;
        }
        for (b1 b1Var : b1VarArr) {
            i1 i1Var = b1Var.f21760a;
            if (i1Var != null) {
                map = this.f22318c;
                numValueOf = Integer.valueOf(i1Var.f22325a);
                enVar = new in(this.f22316a, b1Var.f21760a, this.f22317b);
            } else {
                l0 l0Var = b1Var.f21761b;
                if (l0Var != null) {
                    map = this.f22318c;
                    numValueOf = Integer.valueOf(l0Var.f22560a);
                    enVar = new en(this.f22316a, b1Var.f21761b);
                }
            }
            map.put(numValueOf, enVar);
        }
    }
}
