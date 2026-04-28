package X1;

import a2.j;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Y1.d dVar, int i7) {
        super(dVar);
        this.f8280e = i7;
    }

    @Override // X1.b
    public final boolean a(j jVar) {
        switch (this.f8280e) {
            case 0:
                return jVar.j.f10367b;
            case 1:
                return jVar.j.f10369d;
            case 2:
                return jVar.j.f10366a == 2;
            case 3:
                int i7 = jVar.j.f10366a;
                return i7 == 3 || (Build.VERSION.SDK_INT >= 30 && i7 == 6);
            default:
                return jVar.j.f10370e;
        }
    }

    @Override // X1.b
    public final boolean b(Object obj) {
        switch (this.f8280e) {
            case 2:
                W1.a aVar = (W1.a) obj;
                if (!aVar.f8077a || !aVar.f8078b) {
                }
                break;
            case 3:
                W1.a aVar2 = (W1.a) obj;
                if (!aVar2.f8077a || aVar2.f8079c) {
                }
                break;
        }
        return !((Boolean) obj).booleanValue();
    }
}
