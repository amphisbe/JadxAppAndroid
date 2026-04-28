package q1;

import A0.u;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: q1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4235a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f36121c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f36122d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f36123a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f36124b = new StringBuilder();

    public static String a(u uVar, StringBuilder sb2) {
        boolean z3 = false;
        sb2.setLength(0);
        int i7 = uVar.f68a;
        int i9 = uVar.f69b;
        while (i7 < i9 && !z3) {
            char c5 = (char) uVar.f70c[i7];
            if ((c5 < 'A' || c5 > 'Z') && ((c5 < 'a' || c5 > 'z') && !((c5 >= '0' && c5 <= '9') || c5 == '#' || c5 == '-' || c5 == '.' || c5 == '_'))) {
                z3 = true;
            } else {
                i7++;
                sb2.append(c5);
            }
        }
        uVar.z(i7 - uVar.f68a);
        return sb2.toString();
    }

    public static String b(u uVar, StringBuilder sb2) {
        c(uVar);
        if (uVar.a() == 0) {
            return null;
        }
        String strA = a(uVar, sb2);
        if (!"".equals(strA)) {
            return strA;
        }
        char cO = (char) uVar.o();
        StringBuilder sb3 = new StringBuilder(1);
        sb3.append(cO);
        return sb3.toString();
    }

    public static void c(u uVar) {
        while (true) {
            for (boolean z3 = true; uVar.a() > 0 && z3; z3 = false) {
                int i7 = uVar.f68a;
                byte[] bArr = uVar.f70c;
                byte b8 = bArr[i7];
                char c5 = (char) b8;
                if (c5 == '\t' || c5 == '\n' || c5 == '\f' || c5 == '\r' || c5 == ' ') {
                    uVar.z(1);
                } else {
                    int i9 = uVar.f69b;
                    int i10 = i7 + 2;
                    if (i10 <= i9) {
                        int i11 = i7 + 1;
                        if (b8 == 47 && bArr[i11] == 42) {
                            while (true) {
                                int i12 = i10 + 1;
                                if (i12 >= i9) {
                                    break;
                                }
                                if (((char) bArr[i10]) == '*' && ((char) bArr[i12]) == '/') {
                                    i10 += 2;
                                    i9 = i10;
                                } else {
                                    i10 = i12;
                                }
                            }
                            uVar.z(i9 - uVar.f68a);
                        }
                    }
                }
            }
            return;
        }
    }
}
