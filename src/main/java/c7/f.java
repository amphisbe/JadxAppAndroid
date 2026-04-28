package c7;

import com.google.gson.H;
import com.google.gson.internal.Excluder;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.C3520d;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile H f12179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f12180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.o f12182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3471a f12183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Excluder f12184f;

    public f(Excluder excluder, boolean z3, boolean z7, com.google.gson.o oVar, C3471a c3471a) {
        this.f12184f = excluder;
        this.f12180b = z3;
        this.f12181c = z7;
        this.f12182d = oVar;
        this.f12183e = c3471a;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) throws C3520d {
        if (this.f12180b) {
            c3517a.g0();
            return null;
        }
        H hE = this.f12179a;
        if (hE == null) {
            hE = this.f12182d.e(this.f12184f, this.f12183e);
            this.f12179a = hE;
        }
        return hE.read(c3517a);
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (this.f12181c) {
            c3519c.q();
            return;
        }
        H hE = this.f12179a;
        if (hE == null) {
            hE = this.f12182d.e(this.f12184f, this.f12183e);
            this.f12179a = hE;
        }
        hE.write(c3519c, obj);
    }
}
