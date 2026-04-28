package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.ri;

/* JADX INFO: loaded from: classes3.dex */
public class oi implements ri.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ri.c f22946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final hj f22947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final bl f22948c;

    public oi(@Nullable bl blVar, @NonNull hj hjVar, @Nullable ri.c cVar) {
        this.f22947b = hjVar;
        this.f22948c = blVar;
        this.f22946a = cVar;
    }

    @Override // com.kwai.network.a.ri.c
    public void a(boolean z3) {
        if (this.f22946a != null) {
            u8.c(this.f22948c, "key = " + this.f22947b.f22310a + " invalid onPressStart");
            this.f22946a.a(z3);
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void b(boolean z3) {
        if (this.f22946a != null) {
            u8.c(this.f22948c, "key = " + this.f22947b.f22310a + " invalid onPressEnd");
            this.f22946a.b(z3);
        }
    }
}
