package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.w2;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final lc f23710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<w2.b> f23711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final wi f23712c;

    public xi(@NonNull lc lcVar, List<w2.b> list, @Nullable wi wiVar) {
        this.f23710a = lcVar;
        this.f23711b = list;
        this.f23712c = wiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(nc ncVar) {
        final int iA;
        for (w2.b bVar : this.f23711b) {
            if (bVar != null && u8.a(bVar.f23561a) && (iA = u8.a(this.f23712c, bVar.f23562b, 0)) != 0) {
                me meVar = new me(bVar.f23561a);
                lc lcVar = this.f23710a;
                lcVar.f22603c.a(meVar, tc.f23301a, new mc(lcVar, new ch() { // from class: com.kwai.network.a.I
                    @Override // com.kwai.network.a.ch
                    public final Object a(zg zgVar) {
                        return Integer.valueOf(iA);
                    }
                }));
            }
        }
    }

    public void a() {
        if (u8.a(this.f23711b)) {
            lc lcVar = this.f23710a;
            lcVar.f22609i.add(new sc() { // from class: com.kwai.network.a.J
                @Override // com.kwai.network.a.sc
                public final void a(nc ncVar) {
                    this.f21698a.a(ncVar);
                }
            });
        }
    }
}
