package B4;

import com.example.shortsky.modules.test.TestActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TestActivity f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TestActivity f526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f527f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(TestActivity testActivity, P9.c cVar) {
        super(cVar);
        this.f526e = testActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f525d = obj;
        this.f527f |= Integer.MIN_VALUE;
        int i7 = TestActivity.f19376e;
        return this.f526e.z(this, null, null, null);
    }
}
