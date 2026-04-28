package B4;

import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.PageModel;
import com.example.shortsky.modules.test.TestActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TestActivity f508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LanguageModel f511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PageModel f513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f516i;
    public /* synthetic */ Object j;
    public final /* synthetic */ TestActivity k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f517l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TestActivity testActivity, P9.c cVar) {
        super(cVar);
        this.k = testActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.f517l |= Integer.MIN_VALUE;
        return TestActivity.t(this.k, this);
    }
}
