package R0;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import y0.C4654p;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6888i;
    public final long j;
    public final qc.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y0.F f6889l;

    public s(byte[] bArr, int i7) {
        A0.t tVar = new A0.t(bArr, bArr.length);
        tVar.n(i7 * 8);
        this.f6880a = tVar.h(16);
        this.f6881b = tVar.h(16);
        this.f6882c = tVar.h(24);
        this.f6883d = tVar.h(24);
        int iH = tVar.h(20);
        this.f6884e = iH;
        this.f6885f = e(iH);
        this.f6886g = tVar.h(3) + 1;
        int iH2 = tVar.h(5) + 1;
        this.f6887h = iH2;
        this.f6888i = b(iH2);
        int iH3 = tVar.h(4);
        int iH4 = tVar.h(32);
        int i9 = A0.A.f7a;
        this.j = ((((long) iH3) & 4294967295L) << 32) | (((long) iH4) & 4294967295L);
        this.k = null;
        this.f6889l = null;
    }

    public static y0.F a(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            String str = (String) list.get(i7);
            int i9 = A0.A.f7a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                Log.w("FlacStreamMetadata", str.length() != 0 ? "Failed to parse Vorbis comment: ".concat(str) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new Z0.b(strArrSplit[0], strArrSplit[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new y0.F(arrayList);
    }

    public static int b(int i7) {
        if (i7 == 8) {
            return 1;
        }
        if (i7 == 12) {
            return 2;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 != 20) {
            return i7 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int e(int i7) {
        switch (i7) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long c() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.f6884e);
    }

    public final C4655q d(byte[] bArr, y0.F f5) {
        bArr[4] = ByteCompanionObject.MIN_VALUE;
        int i7 = this.f6883d;
        if (i7 <= 0) {
            i7 = -1;
        }
        y0.F f10 = this.f6889l;
        if (f10 != null) {
            f5 = f5 == null ? f10 : f10.a(f5.f38973a);
        }
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.AUDIO_FLAC;
        c4654p.f39147l = i7;
        c4654p.f39159x = this.f6886g;
        c4654p.f39160y = this.f6884e;
        c4654p.f39148m = Collections.singletonList(bArr);
        c4654p.f39146i = f5;
        return new C4655q(c4654p);
    }

    public s(int i7, int i9, int i10, int i11, int i12, int i13, int i14, long j, qc.c cVar, y0.F f5) {
        this.f6880a = i7;
        this.f6881b = i9;
        this.f6882c = i10;
        this.f6883d = i11;
        this.f6884e = i12;
        this.f6885f = e(i12);
        this.f6886g = i13;
        this.f6887h = i14;
        this.f6888i = b(i14);
        this.j = j;
        this.k = cVar;
        this.f6889l = f5;
    }
}
