package G0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3147b;

    public /* synthetic */ d(x xVar, int i7) {
        this.f3146a = i7;
        this.f3147b = xVar;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3146a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar = this.f3147b;
                ((y) null).onDrmKeysRemoved();
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar2 = this.f3147b;
                ((y) null).onDrmKeysRestored();
                return;
            case 2:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar3 = this.f3147b;
                ((y) null).E();
                return;
            case 3:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar4 = this.f3147b;
                ((y) null).onSeekProcessed();
                return;
            case 4:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar5 = this.f3147b;
                ((y) null).onDrmKeysLoaded();
                return;
            case 5:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar6 = this.f3147b;
                ((y) null).m0();
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar7 = this.f3147b;
                ((y) null).Y();
                return;
        }
    }
}
