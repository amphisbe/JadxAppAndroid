package com.kwai.network.a;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import com.kwai.network.a.uf;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class nd implements jd, qd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f22843a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc f22845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qd<?, Path> f22846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public pd f22848f;

    public nd(pc pcVar, vf vfVar, sf sfVar) {
        this.f22844b = sfVar.a();
        this.f22845c = pcVar;
        qd<pf, Path> qdVarA = sfVar.b().a();
        this.f22846d = qdVarA;
        vfVar.a(qdVarA);
        qdVarA.a(this);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22847e = false;
        this.f22845c.invalidateSelf();
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        if (this.f22847e) {
            return this.f22843a;
        }
        this.f22843a.reset();
        this.f22843a.set(this.f22846d.f());
        this.f22843a.setFillType(Path.FillType.EVEN_ODD);
        xg.a(this.f22843a, this.f22848f);
        this.f22847e = true;
        return this.f22843a;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22844b;
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            ad adVar = list.get(i7);
            if (adVar instanceof pd) {
                pd pdVar = (pd) adVar;
                if (pdVar.f23023c == uf.a.Simultaneously) {
                    this.f22848f = pdVar;
                    pdVar.f23022b.add(this);
                }
            }
        }
    }
}
