package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.ri;

/* JADX INFO: loaded from: classes3.dex */
public class qi implements ri.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final oj f23113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final hj f23114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final el f23115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final bl f23116d;

    public qi(@NonNull oj ojVar, @NonNull hj hjVar, @Nullable bl blVar, @Nullable el elVar) {
        this.f23113a = ojVar;
        this.f23114b = hjVar;
        this.f23116d = blVar;
        this.f23115c = elVar;
    }

    @Override // com.kwai.network.a.ri.d
    public void a() {
        oj ojVar = this.f23113a;
        if (ojVar.f22950b == null || ojVar.f22949a != 3 || this.f23115c == null) {
            return;
        }
        u8.c(this.f23116d, "key =  " + this.f23114b.f22310a + " invalid action =  onUpSlide");
        this.f23115c.a(13, this.f23114b, this.f23113a.f22950b);
    }

    @Override // com.kwai.network.a.ri.d
    public void b() {
        oj ojVar = this.f23113a;
        if (ojVar.f22950b == null || ojVar.f22949a != 2 || this.f23115c == null) {
            return;
        }
        u8.c(this.f23116d, "key =  " + this.f23114b.f22310a + " invalid action =  onLeftSlide");
        this.f23115c.a(12, this.f23114b, this.f23113a.f22950b);
    }

    @Override // com.kwai.network.a.ri.d
    public void c() {
        oj ojVar = this.f23113a;
        if (ojVar.f22950b == null || ojVar.f22949a != 4 || this.f23115c == null) {
            return;
        }
        u8.c(this.f23116d, "key =  " + this.f23114b.f22310a + " invalid action =  onDownSlide");
        this.f23115c.a(15, this.f23114b, this.f23113a.f22950b);
    }

    @Override // com.kwai.network.a.ri.d
    public void d() {
        oj ojVar = this.f23113a;
        if (ojVar.f22950b == null || ojVar.f22949a != 1 || this.f23115c == null) {
            return;
        }
        u8.c(this.f23116d, "key =  " + this.f23114b.f22310a + " invalid action =  onRightSlide");
        this.f23115c.a(14, this.f23114b, this.f23113a.f22950b);
    }
}
