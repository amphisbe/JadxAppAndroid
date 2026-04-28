package q6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f36368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f36369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7.h f36370d;

    public /* synthetic */ e(g gVar, Runnable runnable, o7.h hVar, int i7) {
        this.f36367a = i7;
        this.f36368b = gVar;
        this.f36369c = runnable;
        this.f36370d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36367a) {
            case 0:
                g gVar = this.f36368b;
                gVar.getClass();
                final Runnable runnable = this.f36369c;
                final o7.h hVar = this.f36370d;
                final int i7 = 0;
                gVar.f36374a.execute(new Runnable() { // from class: q6.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i7) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e2) {
                                    ((i) hVar.f35541b).j(e2);
                                    throw e2;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) hVar.f35541b).j(e10);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                i iVar = (i) hVar.f35541b;
                                try {
                                    runnable2.run();
                                    iVar.i(null);
                                    return;
                                } catch (Exception e11) {
                                    iVar.j(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                g gVar2 = this.f36368b;
                gVar2.getClass();
                final Runnable runnable2 = this.f36369c;
                final o7.h hVar2 = this.f36370d;
                final int i9 = 2;
                gVar2.f36374a.execute(new Runnable() { // from class: q6.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i9) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((i) hVar2.f35541b).j(e2);
                                    throw e2;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) hVar2.f35541b).j(e10);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                i iVar = (i) hVar2.f35541b;
                                try {
                                    runnable22.run();
                                    iVar.i(null);
                                    return;
                                } catch (Exception e11) {
                                    iVar.j(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                g gVar3 = this.f36368b;
                gVar3.getClass();
                final Runnable runnable3 = this.f36369c;
                final o7.h hVar3 = this.f36370d;
                final int i10 = 1;
                gVar3.f36374a.execute(new Runnable() { // from class: q6.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i10) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e2) {
                                    ((i) hVar3.f35541b).j(e2);
                                    throw e2;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) hVar3.f35541b).j(e10);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                i iVar = (i) hVar3.f35541b;
                                try {
                                    runnable22.run();
                                    iVar.i(null);
                                    return;
                                } catch (Exception e11) {
                                    iVar.j(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
