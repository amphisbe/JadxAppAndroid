package D2;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.f f1347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f1348c;

    public /* synthetic */ p(s sVar, T2.f fVar, int i7) {
        this.f1346a = i7;
        this.f1348c = sVar;
        this.f1347b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0374d c0374d;
        switch (this.f1346a) {
            case 0:
                T2.f fVar = this.f1347b;
                fVar.f7463b.a();
                synchronized (fVar.f7464c) {
                    synchronized (this.f1348c) {
                        try {
                            r rVar = this.f1348c.f1353a;
                            T2.f fVar2 = this.f1347b;
                            rVar.getClass();
                            if (rVar.f1351a.contains(new q(fVar2, X2.g.f8296b))) {
                                s sVar = this.f1348c;
                                T2.f fVar3 = this.f1347b;
                                sVar.getClass();
                                try {
                                    fVar3.h(sVar.f1367q, 5);
                                } finally {
                                }
                            }
                            this.f1348c.d();
                        } finally {
                        }
                        break;
                    }
                }
                return;
            default:
                T2.f fVar4 = this.f1347b;
                fVar4.f7463b.a();
                synchronized (fVar4.f7464c) {
                    synchronized (this.f1348c) {
                        try {
                            r rVar2 = this.f1348c.f1353a;
                            T2.f fVar5 = this.f1347b;
                            rVar2.getClass();
                            if (rVar2.f1351a.contains(new q(fVar5, X2.g.f8296b))) {
                                this.f1348c.f1369s.a();
                                s sVar2 = this.f1348c;
                                T2.f fVar6 = this.f1347b;
                                sVar2.getClass();
                                try {
                                    fVar6.i(sVar2.f1369s, sVar2.f1365o, sVar2.f1372v);
                                    this.f1348c.h(this.f1347b);
                                } finally {
                                }
                            }
                            this.f1348c.d();
                        } finally {
                        }
                    }
                }
                return;
        }
    }
}
