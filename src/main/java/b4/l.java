package B4;

import com.example.shortsky.modules.test.TestActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TestActivity f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TestActivity f520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TestActivity testActivity, P9.c cVar) {
        super(cVar);
        this.f520c = testActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f519b = obj;
        this.f521d |= Integer.MIN_VALUE;
        int i7 = TestActivity.f19376e;
        return this.f520c.y(null, null, this);
    }
}
