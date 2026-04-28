package M0;

import A0.A;
import F0.AbstractC0458e;
import F0.T;
import F0.V;
import I5.g;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Player$Listener;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import i1.e;
import j1.f;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l1.C3839b;
import m1.C3906a;
import p1.C4187a;
import q1.C4243i;
import y0.C4655q;
import y0.G;
import z0.C4737b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0458e implements Handler.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f5597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final T f5598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f5599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final qc.c f5600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5604s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C4655q f5605t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i1.c f5606u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f5607v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f5608w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f5609x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5610y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f5611z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(T t10, Looper looper) {
        Handler handler;
        super(3);
        c cVar = c.f5596a;
        this.f5598m = t10;
        if (looper == null) {
            handler = null;
        } else {
            int i7 = A.f7a;
            handler = new Handler(looper, this);
        }
        this.f5597l = handler;
        this.f5599n = cVar;
        this.f5600o = new qc.c((byte) 0, 11);
        this.f5611z = -9223372036854775807L;
    }

    @Override // F0.AbstractC0458e
    public final String d() {
        return "TextRenderer";
    }

    @Override // F0.AbstractC0458e
    public final boolean f() {
        return this.f5602q;
    }

    @Override // F0.AbstractC0458e
    public final boolean g() {
        return true;
    }

    @Override // F0.AbstractC0458e
    public final void h() {
        this.f5605t = null;
        this.f5611z = -9223372036854775807L;
        List<C4737b> listEmptyList = Collections.emptyList();
        Handler handler = this.f5597l;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            V v10 = this.f5598m.f2706a;
            v10.f2727v = listEmptyList;
            Iterator it = v10.f2713f.iterator();
            while (it.hasNext()) {
                ((Player$Listener) it.next()).onCues(listEmptyList);
            }
        }
        x();
        i1.c cVar = this.f5606u;
        cVar.getClass();
        cVar.release();
        this.f5606u = null;
        this.f5604s = 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        List<C4737b> list = (List) message.obj;
        V v10 = this.f5598m.f2706a;
        v10.f2727v = list;
        Iterator it = v10.f2713f.iterator();
        while (it.hasNext()) {
            ((Player$Listener) it.next()).onCues(list);
        }
        return true;
    }

    @Override // F0.AbstractC0458e
    public final void j(long j, boolean z3) {
        int i7;
        List list;
        i1.c aVar;
        List<C4737b> listEmptyList = Collections.emptyList();
        Handler handler = this.f5597l;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            V v10 = this.f5598m.f2706a;
            v10.f2727v = listEmptyList;
            Iterator it = v10.f2713f.iterator();
            while (it.hasNext()) {
                ((Player$Listener) it.next()).onCues(listEmptyList);
            }
        }
        this.f5601p = false;
        this.f5602q = false;
        this.f5611z = -9223372036854775807L;
        if (this.f5604s == 0) {
            x();
            i1.c cVar = this.f5606u;
            cVar.getClass();
            cVar.flush();
            return;
        }
        x();
        i1.c cVar2 = this.f5606u;
        cVar2.getClass();
        cVar2.release();
        this.f5606u = null;
        this.f5604s = 0;
        this.f5603r = true;
        C4655q c4655q = this.f5605t;
        c4655q.getClass();
        this.f5599n.getClass();
        String str = c4655q.f39178l;
        if (str != null) {
            i7 = c4655q.f39166D;
            list = c4655q.f39180n;
            switch (str) {
                case "application/dvbsubs":
                    aVar = new k1.a(list);
                    break;
                case "application/pgs":
                    aVar = new C3839b();
                    break;
                case "application/x-mp4-vtt":
                    aVar = new k1.a();
                    break;
                case "text/vtt":
                    aVar = new C4243i();
                    break;
                case "application/x-quicktime-tx3g":
                    aVar = new C4187a(list);
                    break;
                case "text/x-ssa":
                    aVar = new C3906a(list);
                    break;
                case "application/x-mp4-cea-608":
                case "application/cea-608":
                    aVar = new j1.c(str, i7);
                    break;
                case "text/x-exoplayer-cues":
                    aVar = new g();
                    break;
                case "application/cea-708":
                    aVar = new f(i7, list);
                    break;
                case "application/x-subrip":
                    aVar = new n1.a();
                    break;
                case "application/ttml+xml":
                    aVar = new o1.d();
                    break;
            }
            this.f5606u = aVar;
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    @Override // F0.AbstractC0458e
    public final void n(C4655q[] c4655qArr, long j, long j9) {
        int i7;
        List list;
        i1.c aVar;
        i1.c c3839b;
        C4655q c4655q = c4655qArr[0];
        this.f5605t = c4655q;
        if (this.f5606u != null) {
            this.f5604s = 1;
            return;
        }
        this.f5603r = true;
        c4655q.getClass();
        this.f5599n.getClass();
        String str = c4655q.f39178l;
        if (str != null) {
            i7 = c4655q.f39166D;
            list = c4655q.f39180n;
            switch (str) {
                case "application/dvbsubs":
                    aVar = new k1.a(list);
                    break;
                case "application/pgs":
                    c3839b = new C3839b();
                    this.f5606u = c3839b;
                    return;
                case "application/x-mp4-vtt":
                    c3839b = new k1.a();
                    this.f5606u = c3839b;
                    return;
                case "text/vtt":
                    c3839b = new C4243i();
                    this.f5606u = c3839b;
                    return;
                case "application/x-quicktime-tx3g":
                    aVar = new C4187a(list);
                    break;
                case "text/x-ssa":
                    aVar = new C3906a(list);
                    break;
                case "application/x-mp4-cea-608":
                case "application/cea-608":
                    c3839b = new j1.c(str, i7);
                    this.f5606u = c3839b;
                    return;
                case "text/x-exoplayer-cues":
                    c3839b = new g();
                    this.f5606u = c3839b;
                    return;
                case "application/cea-708":
                    aVar = new f(i7, list);
                    break;
                case "application/x-subrip":
                    c3839b = new n1.a();
                    this.f5606u = c3839b;
                    return;
                case "application/ttml+xml":
                    c3839b = new o1.d();
                    this.f5606u = c3839b;
                    return;
            }
            c3839b = aVar;
            this.f5606u = c3839b;
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    @Override // F0.AbstractC0458e
    public final void p(long j, long j9) {
        boolean z3;
        int i7;
        List list;
        i1.c aVar;
        i1.c c3839b;
        qc.c cVar = this.f5600o;
        if (this.j) {
            long j10 = this.f5611z;
            if (j10 != -9223372036854775807L && j >= j10) {
                x();
                this.f5602q = true;
            }
        }
        if (this.f5602q) {
            return;
        }
        if (this.f5609x == null) {
            i1.c cVar2 = this.f5606u;
            cVar2.getClass();
            cVar2.setPositionUs(j);
            try {
                i1.c cVar3 = this.f5606u;
                cVar3.getClass();
                this.f5609x = cVar3.dequeueOutputBuffer();
            } catch (i1.d e2) {
                w(e2);
                return;
            }
        }
        if (this.f2764e != 2) {
            return;
        }
        if (this.f5608w != null) {
            long jV = v();
            z3 = false;
            while (jV <= j) {
                this.f5610y++;
                jV = v();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        a aVar2 = this.f5609x;
        if (aVar2 != null) {
            if (aVar2.f(4)) {
                if (!z3 && v() == Long.MAX_VALUE) {
                    if (this.f5604s == 2) {
                        x();
                        i1.c cVar4 = this.f5606u;
                        cVar4.getClass();
                        cVar4.release();
                        this.f5606u = null;
                        this.f5604s = 0;
                        this.f5603r = true;
                        C4655q c4655q = this.f5605t;
                        c4655q.getClass();
                        this.f5599n.getClass();
                        String str = c4655q.f39178l;
                        if (str != null) {
                            i7 = c4655q.f39166D;
                            list = c4655q.f39180n;
                            switch (str) {
                                case "application/dvbsubs":
                                    aVar = new k1.a(list);
                                    c3839b = aVar;
                                    this.f5606u = c3839b;
                                    break;
                                case "application/pgs":
                                    c3839b = new C3839b();
                                    this.f5606u = c3839b;
                                    break;
                                case "application/x-mp4-vtt":
                                    c3839b = new k1.a();
                                    this.f5606u = c3839b;
                                    break;
                                case "text/vtt":
                                    c3839b = new C4243i();
                                    this.f5606u = c3839b;
                                    break;
                                case "application/x-quicktime-tx3g":
                                    aVar = new C4187a(list);
                                    c3839b = aVar;
                                    this.f5606u = c3839b;
                                    break;
                                case "text/x-ssa":
                                    aVar = new C3906a(list);
                                    c3839b = aVar;
                                    this.f5606u = c3839b;
                                    break;
                                case "application/x-mp4-cea-608":
                                case "application/cea-608":
                                    c3839b = new j1.c(str, i7);
                                    this.f5606u = c3839b;
                                    break;
                                case "text/x-exoplayer-cues":
                                    c3839b = new g();
                                    this.f5606u = c3839b;
                                    break;
                                case "application/cea-708":
                                    aVar = new f(i7, list);
                                    c3839b = aVar;
                                    this.f5606u = c3839b;
                                    break;
                                case "application/x-subrip":
                                    c3839b = new n1.a();
                                    this.f5606u = c3839b;
                                    break;
                                case "application/ttml+xml":
                                    c3839b = new o1.d();
                                    this.f5606u = c3839b;
                                    break;
                            }
                        }
                        String strValueOf = String.valueOf(str);
                        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
                    }
                    x();
                    this.f5602q = true;
                }
            } else if (aVar2.f5589c <= j) {
                a aVar3 = this.f5608w;
                if (aVar3 != null) {
                    aVar3.o();
                }
                this.f5610y = aVar2.getNextEventTimeIndex(j);
                this.f5608w = aVar2;
                this.f5609x = null;
                z3 = true;
            }
        }
        if (z3) {
            this.f5608w.getClass();
            List<C4737b> cues = this.f5608w.getCues(j);
            Handler handler = this.f5597l;
            if (handler != null) {
                handler.obtainMessage(0, cues).sendToTarget();
            } else {
                V v10 = this.f5598m.f2706a;
                v10.f2727v = cues;
                Iterator it = v10.f2713f.iterator();
                while (it.hasNext()) {
                    ((Player$Listener) it.next()).onCues(cues);
                }
            }
        }
        if (this.f5604s == 2) {
            return;
        }
        while (!this.f5601p) {
            try {
                e eVar = this.f5607v;
                if (eVar == null) {
                    i1.c cVar5 = this.f5606u;
                    cVar5.getClass();
                    eVar = (e) cVar5.dequeueInputBuffer();
                    if (eVar == null) {
                        return;
                    } else {
                        this.f5607v = eVar;
                    }
                }
                if (this.f5604s == 1) {
                    eVar.f827b = 4;
                    i1.c cVar6 = this.f5606u;
                    cVar6.getClass();
                    cVar6.b(eVar);
                    this.f5607v = null;
                    this.f5604s = 2;
                    return;
                }
                int iO = o(cVar, eVar, 0);
                if (iO == -4) {
                    if (eVar.f(4)) {
                        this.f5601p = true;
                        this.f5603r = false;
                    } else {
                        C4655q c4655q2 = (C4655q) cVar.f36530c;
                        if (c4655q2 == null) {
                            return;
                        }
                        eVar.f33167i = c4655q2.f39182p;
                        eVar.r();
                        this.f5603r &= !eVar.f(1);
                    }
                    if (!this.f5603r) {
                        i1.c cVar7 = this.f5606u;
                        cVar7.getClass();
                        cVar7.b(eVar);
                        this.f5607v = null;
                    }
                } else if (iO == -3) {
                    return;
                }
            } catch (i1.d e10) {
                w(e10);
                return;
            }
        }
    }

    @Override // F0.AbstractC0458e
    public final int t(C4655q c4655q) {
        this.f5599n.getClass();
        String str = c4655q.f39178l;
        return (MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str)) ? c4655q.f39167E == 0 ? 4 : 2 : G.f(c4655q.f39178l) ? 1 : 0;
    }

    public final long v() {
        if (this.f5610y == -1) {
            return Long.MAX_VALUE;
        }
        this.f5608w.getClass();
        if (this.f5610y >= this.f5608w.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f5608w.getEventTime(this.f5610y);
    }

    public final void w(i1.d dVar) {
        int i7;
        List list;
        i1.c aVar;
        i1.c c3839b;
        String strValueOf = String.valueOf(this.f5605t);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        A0.b.j("TextRenderer", sb2.toString(), dVar);
        List<C4737b> listEmptyList = Collections.emptyList();
        Handler handler = this.f5597l;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            V v10 = this.f5598m.f2706a;
            v10.f2727v = listEmptyList;
            Iterator it = v10.f2713f.iterator();
            while (it.hasNext()) {
                ((Player$Listener) it.next()).onCues(listEmptyList);
            }
        }
        x();
        i1.c cVar = this.f5606u;
        cVar.getClass();
        cVar.release();
        this.f5606u = null;
        this.f5604s = 0;
        this.f5603r = true;
        C4655q c4655q = this.f5605t;
        c4655q.getClass();
        this.f5599n.getClass();
        String str = c4655q.f39178l;
        if (str != null) {
            i7 = c4655q.f39166D;
            list = c4655q.f39180n;
            switch (str) {
                case "application/dvbsubs":
                    aVar = new k1.a(list);
                    break;
                case "application/pgs":
                    c3839b = new C3839b();
                    this.f5606u = c3839b;
                    return;
                case "application/x-mp4-vtt":
                    c3839b = new k1.a();
                    this.f5606u = c3839b;
                    return;
                case "text/vtt":
                    c3839b = new C4243i();
                    this.f5606u = c3839b;
                    return;
                case "application/x-quicktime-tx3g":
                    aVar = new C4187a(list);
                    break;
                case "text/x-ssa":
                    aVar = new C3906a(list);
                    break;
                case "application/x-mp4-cea-608":
                case "application/cea-608":
                    c3839b = new j1.c(str, i7);
                    this.f5606u = c3839b;
                    return;
                case "text/x-exoplayer-cues":
                    c3839b = new g();
                    this.f5606u = c3839b;
                    return;
                case "application/cea-708":
                    aVar = new f(i7, list);
                    break;
                case "application/x-subrip":
                    c3839b = new n1.a();
                    this.f5606u = c3839b;
                    return;
                case "application/ttml+xml":
                    c3839b = new o1.d();
                    this.f5606u = c3839b;
                    return;
            }
            c3839b = aVar;
            this.f5606u = c3839b;
            return;
        }
        String strValueOf2 = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf2) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final void x() {
        this.f5607v = null;
        this.f5610y = -1;
        a aVar = this.f5608w;
        if (aVar != null) {
            aVar.o();
            this.f5608w = null;
        }
        a aVar2 = this.f5609x;
        if (aVar2 != null) {
            aVar2.o();
            this.f5609x = null;
        }
    }
}
