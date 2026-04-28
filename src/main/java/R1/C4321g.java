package r1;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: r1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4321g implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f36689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f36692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f36693g;

    public C4321g(List list) {
        this.f36687a = 0;
        this.f36692f = list;
        this.f36693g = new R0.E[list.size()];
        this.f36689c = -9223372036854775807L;
    }

    @Override // r1.InterfaceC4322h
    public final void a(A0.u uVar) {
        boolean z3;
        boolean z7;
        switch (this.f36687a) {
            case 0:
                if (this.f36688b) {
                    if (this.f36690d == 2) {
                        if (uVar.a() == 0) {
                            z7 = false;
                        } else {
                            if (uVar.o() != 32) {
                                this.f36688b = false;
                            }
                            this.f36690d--;
                            z7 = this.f36688b;
                        }
                        if (!z7) {
                        }
                    }
                    if (this.f36690d == 1) {
                        if (uVar.a() == 0) {
                            z3 = false;
                        } else {
                            if (uVar.o() != 0) {
                                this.f36688b = false;
                            }
                            this.f36690d--;
                            z3 = this.f36688b;
                        }
                        if (!z3) {
                        }
                    }
                    int i7 = uVar.f68a;
                    int iA = uVar.a();
                    for (R0.E e2 : (R0.E[]) this.f36693g) {
                        uVar.y(i7);
                        e2.c(iA, uVar);
                    }
                    this.f36691e += iA;
                }
                break;
            default:
                A0.b.h((R0.E) this.f36693g);
                if (this.f36688b) {
                    int iA2 = uVar.a();
                    int i9 = this.f36691e;
                    if (i9 < 10) {
                        int iMin = Math.min(iA2, 10 - i9);
                        byte[] bArr = uVar.f70c;
                        int i10 = uVar.f68a;
                        A0.u uVar2 = (A0.u) this.f36692f;
                        System.arraycopy(bArr, i10, uVar2.f70c, this.f36691e, iMin);
                        if (this.f36691e + iMin == 10) {
                            uVar2.y(0);
                            if (73 == uVar2.o() && 68 == uVar2.o() && 51 == uVar2.o()) {
                                uVar2.z(3);
                                this.f36690d = uVar2.n() + 10;
                            } else {
                                Log.w("Id3Reader", "Discarding invalid ID3 tag");
                                this.f36688b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.f36690d - this.f36691e);
                    ((R0.E) this.f36693g).c(iMin2, uVar);
                    this.f36691e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        switch (this.f36687a) {
            case 0:
                int i7 = 0;
                while (true) {
                    R0.E[] eArr = (R0.E[]) this.f36693g;
                    if (i7 < eArr.length) {
                        C4312D c4312d = (C4312D) ((List) this.f36692f).get(i7);
                        c4313e.a();
                        c4313e.b();
                        R0.E eTrack = pVar.track(c4313e.f36629d, 3);
                        C4654p c4654p = new C4654p();
                        c4313e.b();
                        c4654p.f39138a = c4313e.f36630e;
                        c4654p.k = MimeTypes.APPLICATION_DVBSUBS;
                        c4654p.f39148m = Collections.singletonList(c4312d.f36625b);
                        c4654p.f39140c = c4312d.f36624a;
                        eTrack.a(new C4655q(c4654p));
                        eArr[i7] = eTrack;
                        i7++;
                    }
                    break;
                }
                break;
            default:
                c4313e.a();
                c4313e.b();
                R0.E eTrack2 = pVar.track(c4313e.f36629d, 5);
                this.f36693g = eTrack2;
                C4654p c4654p2 = new C4654p();
                c4313e.b();
                c4654p2.f39138a = c4313e.f36630e;
                c4654p2.k = MimeTypes.APPLICATION_ID3;
                eTrack2.a(new C4655q(c4654p2));
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        switch (this.f36687a) {
            case 0:
                if ((i7 & 4) != 0) {
                    this.f36688b = true;
                    if (j != -9223372036854775807L) {
                        this.f36689c = j;
                    }
                    this.f36691e = 0;
                    this.f36690d = 2;
                    break;
                }
                break;
            default:
                if ((i7 & 4) != 0) {
                    this.f36688b = true;
                    if (j != -9223372036854775807L) {
                        this.f36689c = j;
                    }
                    this.f36690d = 0;
                    this.f36691e = 0;
                    break;
                }
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
        int i7;
        switch (this.f36687a) {
            case 0:
                if (this.f36688b) {
                    if (this.f36689c != -9223372036854775807L) {
                        for (R0.E e2 : (R0.E[]) this.f36693g) {
                            e2.d(this.f36689c, 1, this.f36691e, 0, null);
                        }
                    }
                    this.f36688b = false;
                }
                break;
            default:
                A0.b.h((R0.E) this.f36693g);
                if (this.f36688b && (i7 = this.f36690d) != 0 && this.f36691e == i7) {
                    long j = this.f36689c;
                    if (j != -9223372036854775807L) {
                        ((R0.E) this.f36693g).d(j, 1, i7, 0, null);
                    }
                    this.f36688b = false;
                    break;
                }
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        switch (this.f36687a) {
            case 0:
                this.f36688b = false;
                this.f36689c = -9223372036854775807L;
                break;
            default:
                this.f36688b = false;
                this.f36689c = -9223372036854775807L;
                break;
        }
    }

    public C4321g() {
        this.f36687a = 1;
        this.f36692f = new A0.u(10);
        this.f36689c = -9223372036854775807L;
    }
}
