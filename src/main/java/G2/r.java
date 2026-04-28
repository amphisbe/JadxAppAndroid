package g2;

import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class r extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ref.BooleanRef f32203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f32204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f32205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32206e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar, P9.c cVar) {
        super(cVar);
        this.f32205d = vVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f32204c = obj;
        this.f32206e |= Integer.MIN_VALUE;
        return this.f32205d.a(this);
    }
}
