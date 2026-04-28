package v4;

import com.example.shortsky.data.HelpCategoryListData;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f38145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HelpCategoryListData f38146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f38148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38149e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, P9.c cVar) {
        super(cVar);
        this.f38148d = mVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38147c = obj;
        this.f38149e |= Integer.MIN_VALUE;
        return this.f38148d.d(this);
    }
}
