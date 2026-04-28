package r1;

import R0.AbstractC0619b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: r1.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4310B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f36605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R0.E[] f36606c;

    public C4310B(List list, int i7) {
        this.f36604a = i7;
        switch (i7) {
            case 1:
                this.f36605b = list;
                this.f36606c = new R0.E[list.size()];
                break;
            default:
                this.f36605b = list;
                this.f36606c = new R0.E[list.size()];
                break;
        }
    }

    public void a(long j, A0.u uVar) {
        if (uVar.a() < 9) {
            return;
        }
        int iD = uVar.d();
        int iD2 = uVar.d();
        int iO = uVar.o();
        if (iD == 434 && iD2 == 1195456820 && iO == 3) {
            AbstractC0619b.f(j, uVar, this.f36606c);
        }
    }

    public final void b(R0.p pVar, C4313E c4313e) {
        switch (this.f36604a) {
            case 0:
                int i7 = 0;
                while (true) {
                    R0.E[] eArr = this.f36606c;
                    if (i7 < eArr.length) {
                        c4313e.a();
                        c4313e.b();
                        R0.E eTrack = pVar.track(c4313e.f36629d, 3);
                        C4655q c4655q = (C4655q) this.f36605b.get(i7);
                        String str = c4655q.f39178l;
                        boolean z3 = MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str);
                        String strValueOf = String.valueOf(str);
                        A0.b.d(strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "), z3);
                        String str2 = c4655q.f39169a;
                        if (str2 == null) {
                            c4313e.b();
                            str2 = c4313e.f36630e;
                        }
                        C4654p c4654p = new C4654p();
                        c4654p.f39138a = str2;
                        c4654p.k = str;
                        c4654p.f39141d = c4655q.f39172d;
                        c4654p.f39140c = c4655q.f39171c;
                        c4654p.f39136C = c4655q.f39166D;
                        c4654p.f39148m = c4655q.f39180n;
                        eTrack.a(new C4655q(c4654p));
                        eArr[i7] = eTrack;
                        i7++;
                    }
                    break;
                }
                break;
            default:
                int i9 = 0;
                while (true) {
                    R0.E[] eArr2 = this.f36606c;
                    if (i9 < eArr2.length) {
                        c4313e.a();
                        c4313e.b();
                        R0.E eTrack2 = pVar.track(c4313e.f36629d, 3);
                        C4655q c4655q2 = (C4655q) this.f36605b.get(i9);
                        String str3 = c4655q2.f39178l;
                        boolean z7 = MimeTypes.APPLICATION_CEA608.equals(str3) || MimeTypes.APPLICATION_CEA708.equals(str3);
                        String strValueOf2 = String.valueOf(str3);
                        A0.b.d(strValueOf2.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf2) : new String("Invalid closed caption mime type provided: "), z7);
                        C4654p c4654p2 = new C4654p();
                        c4313e.b();
                        c4654p2.f39138a = c4313e.f36630e;
                        c4654p2.k = str3;
                        c4654p2.f39141d = c4655q2.f39172d;
                        c4654p2.f39140c = c4655q2.f39171c;
                        c4654p2.f39136C = c4655q2.f39166D;
                        c4654p2.f39148m = c4655q2.f39180n;
                        eTrack2.a(new C4655q(c4654p2));
                        eArr2[i9] = eTrack2;
                        i9++;
                    }
                    break;
                }
                break;
        }
    }
}
