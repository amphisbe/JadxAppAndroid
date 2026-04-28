package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.cl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ki implements cl.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22533a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22534b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22535c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<cl.e> f22536d = new ArrayList();

    @Override // com.kwai.network.a.cl.e
    public void a(@NonNull cl clVar) {
        this.f22533a = true;
        Iterator<cl.e> it = this.f22536d.iterator();
        while (it.hasNext()) {
            it.next().a(clVar);
        }
        if (this.f22534b) {
            clVar.start();
            int i7 = this.f22535c;
            if (i7 > 0) {
                clVar.a(i7);
                this.f22535c = 0;
            }
        }
    }
}
