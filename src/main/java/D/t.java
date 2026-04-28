package d;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class t extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f30926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(z zVar, int i7) {
        super(0);
        this.f30925e = i7;
        this.f30926f = zVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f30925e) {
            case 0:
                this.f30926f.b();
                break;
            case 1:
                this.f30926f.a();
                break;
            default:
                this.f30926f.b();
                break;
        }
        return J9.A.f4453a;
    }
}
