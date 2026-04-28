package Pb;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6403a;

    public C(int i7) {
        switch (i7) {
            case 1:
                this.f6403a = new ArrayList();
                break;
            default:
                this.f6403a = new ArrayList(20);
                break;
        }
    }

    public void a(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        M4.l.c(name);
        M4.l.d(value, name);
        c(name, value);
    }

    public void b(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        int iO = mb.u.O(line, ':', 1, false, 4);
        if (iO != -1) {
            String strSubstring = line.substring(0, iO);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strSubstring2 = line.substring(iO + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            c(strSubstring, strSubstring2);
            return;
        }
        if (line.charAt(0) != ':') {
            c("", line);
            return;
        }
        String strSubstring3 = line.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
        c("", strSubstring3);
    }

    public void c(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = this.f6403a;
        arrayList.add(name);
        arrayList.add(mb.u.s0(value).toString());
    }

    public void d(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = name.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = name.charAt(i7);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(Qb.c.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i7), name).toString());
            }
        }
        c(name, value);
    }

    public D e() {
        return new D((String[]) this.f6403a.toArray(new String[0]));
    }

    public synchronized B2.k f(Class cls) {
        int size = this.f6403a.size();
        for (int i7 = 0; i7 < size; i7++) {
            S2.e eVar = (S2.e) this.f6403a.get(i7);
            if (eVar.f7249a.isAssignableFrom(cls)) {
                return eVar.f7250b;
            }
        }
        return null;
    }

    public String g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = this.f6403a;
        int size = arrayList.size() - 2;
        int iL = I4.d.l(size, 0, -2);
        if (iL > size) {
            return null;
        }
        while (!mb.u.J(name, (String) arrayList.get(size))) {
            if (size == iL) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public void h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6403a;
            if (i7 >= arrayList.size()) {
                return;
            }
            if (mb.u.J(name, (String) arrayList.get(i7))) {
                arrayList.remove(i7);
                arrayList.remove(i7);
                i7 -= 2;
            }
            i7 += 2;
        }
    }
}
