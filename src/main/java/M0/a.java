package M0;

import C1.w;
import I5.g;
import com.ss.ttvideoengine.strategy.f;
import i1.AbstractC3665a;
import j1.h;
import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends w implements i1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1.b f5590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5593g;

    public /* synthetic */ a() {
        this.f5592f = 2;
    }

    @Override // i1.b
    public final List getCues(long j) {
        i1.b bVar = this.f5590d;
        bVar.getClass();
        return bVar.getCues(j - this.f5591e);
    }

    @Override // i1.b
    public final long getEventTime(int i7) {
        i1.b bVar = this.f5590d;
        bVar.getClass();
        return bVar.getEventTime(i7) + this.f5591e;
    }

    @Override // i1.b
    public final int getEventTimeCount() {
        i1.b bVar = this.f5590d;
        bVar.getClass();
        return bVar.getEventTimeCount();
    }

    @Override // i1.b
    public final int getNextEventTimeIndex(long j) {
        i1.b bVar = this.f5590d;
        bVar.getClass();
        return bVar.getNextEventTimeIndex(j - this.f5591e);
    }

    public final void o() {
        switch (this.f5592f) {
            case 0:
                ArrayDeque arrayDeque = (ArrayDeque) ((g) this.f5593g).f4047e;
                A0.b.g(arrayDeque.size() < 2);
                A0.b.e(!arrayDeque.contains(this));
                this.f827b = 0;
                this.f5590d = null;
                arrayDeque.addFirst(this);
                return;
            case 1:
                AbstractC3665a abstractC3665a = (AbstractC3665a) this.f5593g;
                synchronized (abstractC3665a.f33158b) {
                    this.f827b = 0;
                    this.f5590d = null;
                    int i7 = abstractC3665a.f33164h;
                    abstractC3665a.f33164h = i7 + 1;
                    abstractC3665a.f33162f[i7] = this;
                    if (!abstractC3665a.f33159c.isEmpty() && abstractC3665a.f33164h > 0) {
                        abstractC3665a.f33158b.notify();
                    }
                    break;
                }
                return;
            default:
                f fVar = (f) this.f5593g;
                fVar.getClass();
                h hVar = (h) fVar.f30788b;
                hVar.getClass();
                this.f827b = 0;
                this.f5590d = null;
                hVar.f33368b.add(this);
                return;
        }
    }

    public final void p(long j, i1.b bVar, long j9) {
        this.f5589c = j;
        this.f5590d = bVar;
        if (j9 != Long.MAX_VALUE) {
            j = j9;
        }
        this.f5591e = j;
    }

    public /* synthetic */ a(i1.c cVar, int i7) {
        this.f5592f = i7;
        this.f5593g = cVar;
    }
}
