package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.ri;

/* JADX INFO: loaded from: classes3.dex */
public class ni implements ri.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ej f22855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final hj f22856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final el f22857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final bl f22858d;

    public ni(@NonNull ej ejVar, @NonNull hj hjVar, @Nullable bl blVar, @Nullable el elVar) {
        this.f22855a = ejVar;
        this.f22856b = hjVar;
        this.f22858d = blVar;
        this.f22857c = elVar;
    }

    public void a() {
        if (this.f22855a.f22027a == null || this.f22857c == null) {
            return;
        }
        u8.c(this.f22858d, "key =  " + this.f22856b.f22310a + " invalid action =  onClick");
        this.f22857c.a(0, this.f22856b, this.f22855a.f22027a);
    }
}
