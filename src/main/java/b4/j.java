package B4;

import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.modules.test.TestActivity;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TestActivity f502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LanguageModel f504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TestActivity f506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TestActivity testActivity, P9.c cVar) {
        super(cVar);
        this.f506e = testActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f505d = obj;
        this.f507f |= Integer.MIN_VALUE;
        return TestActivity.s(this.f506e, this);
    }
}
