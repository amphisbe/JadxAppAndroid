package c4;

import com.example.shortsky.model.PageModel;

/* JADX INFO: renamed from: c4.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1052Q implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageModel f12073b;

    public /* synthetic */ C1052Q(PageModel pageModel, int i7) {
        this.f12072a = i7;
        this.f12073b = pageModel;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f12072a) {
        }
        return Boolean.valueOf(this.f12073b.getHasMore());
    }
}
