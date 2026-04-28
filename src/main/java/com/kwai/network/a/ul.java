package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f23417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final xm f23418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final om f23419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final vn f23420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dn f23421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ym f23422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final kn f23423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final rn f23424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public hn f23425i;

    @NonNull
    public final List<dn> j;

    public ul(@NonNull Context context, @NonNull xm xmVar, @NonNull om omVar, @NonNull b3 b3Var, @NonNull pn pnVar) {
        b bVar = new b();
        this.f23421e = bVar;
        this.j = new CopyOnWriteArrayList();
        this.f23417a = context;
        this.f23418b = xmVar;
        this.f23419c = omVar;
        this.f23422f = new ym().a(b3Var.f21766e);
        this.f23423g = new kn().a(b3Var.f21767f);
        rn rnVar = new rn(this, pnVar.b());
        this.f23424h = rnVar;
        this.f23420d = new vn(rnVar, pnVar.a(), new wn(omVar), new un(bVar, b3Var.f21770i), pnVar.a(context), pnVar.c());
    }

    @NonNull
    public xm a() {
        return this.f23418b;
    }

    @NonNull
    public Context b() {
        return this.f23417a;
    }

    public class b implements dn {
        public b() {
        }

        @Override // com.kwai.network.a.dn
        public void a(@NonNull w0 w0Var) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(w0Var);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void b(int i7) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.b(i7);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(@NonNull x0 x0Var) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(x0Var);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(@Nullable String str, @Nullable JSONObject jSONObject) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(str, jSONObject);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(int i7) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(i7);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(@NonNull t1 t1Var) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(t1Var);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(@NonNull z1 z1Var) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(z1Var);
                }
            }
        }

        @Override // com.kwai.network.a.dn
        public void a(@NonNull c2 c2Var) {
            for (dn dnVar : ul.this.j) {
                if (dnVar != null) {
                    dnVar.a(c2Var);
                }
            }
        }
    }
}
