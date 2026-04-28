package n7;

import B.I;
import android.os.SystemClock;
import java.util.concurrent.Executors;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: n7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C4039a implements e, q5.b, InterfaceC4591a {
    public boolean a(CharSequence charSequence) {
        return charSequence instanceof K.f;
    }

    @Override // n7.e
    public void b(I i7) {
        int i9;
        int i10 = i7.f348b;
        String str = i7.f347a;
        int length = str.length();
        if (i10 < length) {
            char cCharAt = str.charAt(i10);
            i9 = 0;
            while (J4.i.o(cCharAt) && i10 < length) {
                i9++;
                i10++;
                if (i10 < length) {
                    cCharAt = str.charAt(i10);
                }
            }
        } else {
            i9 = 0;
        }
        if (i9 >= 2) {
            char cCharAt2 = str.charAt(i7.f348b);
            char cCharAt3 = str.charAt(i7.f348b + 1);
            if (J4.i.o(cCharAt2) && J4.i.o(cCharAt3)) {
                i7.e((char) ((cCharAt3 - '0') + ((cCharAt2 - '0') * 10) + 130));
                i7.f348b += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt2 + cCharAt3);
            }
        }
        char cA = i7.a();
        int iS = J4.i.s(str, i7.f348b, 0);
        if (iS == 0) {
            if (!J4.i.p(cA)) {
                i7.e((char) (cA + 1));
                i7.f348b++;
                return;
            } else {
                i7.e((char) 235);
                i7.e((char) (cA - 127));
                i7.f348b++;
                return;
            }
        }
        if (iS == 1) {
            i7.e((char) 230);
            i7.f349c = 1;
            return;
        }
        if (iS == 2) {
            i7.e((char) 239);
            i7.f349c = 2;
            return;
        }
        if (iS == 3) {
            i7.e((char) 238);
            i7.f349c = 3;
        } else if (iS == 4) {
            i7.e((char) 240);
            i7.f349c = 4;
        } else {
            if (iS != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iS)));
            }
            i7.e((char) 231);
            i7.f349c = 5;
        }
    }

    @Override // I9.a
    public Object get() {
        return new I.i(Executors.newSingleThreadExecutor(), 2);
    }

    @Override // x5.InterfaceC4591a
    public long getTime() {
        return SystemClock.elapsedRealtime();
    }
}
