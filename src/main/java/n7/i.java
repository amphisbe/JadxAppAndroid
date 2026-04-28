package n7;

import B.I;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends C4041c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35034a;

    public /* synthetic */ i(int i7) {
        this.f35034a = i7;
    }

    @Override // n7.C4041c, n7.e
    public void b(I i7) {
        switch (this.f35034a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    if (i7.b()) {
                        char cA = i7.a();
                        i7.f348b++;
                        g(cA, sb2);
                        if (sb2.length() % 3 == 0) {
                            C4041c.s(i7, sb2);
                            if (J4.i.s(i7.f347a, i7.f348b, 3) != 3) {
                                i7.f349c = 0;
                            }
                        }
                    }
                }
                k(i7, sb2);
                break;
            default:
                super.b(i7);
                break;
        }
    }

    @Override // n7.C4041c
    public final int g(char c5, StringBuilder sb2) {
        switch (this.f35034a) {
            case 0:
                if (c5 == ' ') {
                    sb2.append((char) 3);
                    return 1;
                }
                if (c5 >= '0' && c5 <= '9') {
                    sb2.append((char) (c5 - ','));
                    return 1;
                }
                if (c5 >= 'a' && c5 <= 'z') {
                    sb2.append((char) (c5 - 'S'));
                    return 1;
                }
                if (c5 < ' ') {
                    sb2.append((char) 0);
                    sb2.append(c5);
                } else if (c5 >= '!' && c5 <= '/') {
                    sb2.append((char) 1);
                    sb2.append((char) (c5 - '!'));
                } else if (c5 >= ':' && c5 <= '@') {
                    sb2.append((char) 1);
                    sb2.append((char) (c5 - '+'));
                } else if (c5 >= '[' && c5 <= '_') {
                    sb2.append((char) 1);
                    sb2.append((char) (c5 - 'E'));
                } else if (c5 == '`') {
                    sb2.append((char) 2);
                    sb2.append((char) (c5 - '`'));
                } else if (c5 >= 'A' && c5 <= 'Z') {
                    sb2.append((char) 2);
                    sb2.append((char) (c5 - '@'));
                } else {
                    if (c5 < '{' || c5 > 127) {
                        sb2.append("\u0001\u001e");
                        return g((char) (c5 - 128), sb2) + 2;
                    }
                    sb2.append((char) 2);
                    sb2.append((char) (c5 - '`'));
                }
                return 2;
            default:
                if (c5 == '\r') {
                    sb2.append((char) 0);
                } else if (c5 == ' ') {
                    sb2.append((char) 3);
                } else if (c5 == '*') {
                    sb2.append((char) 1);
                } else if (c5 == '>') {
                    sb2.append((char) 2);
                } else if (c5 >= '0' && c5 <= '9') {
                    sb2.append((char) (c5 - ','));
                } else {
                    if (c5 < 'A' || c5 > 'Z') {
                        J4.i.m(c5);
                        throw null;
                    }
                    sb2.append((char) (c5 - '3'));
                }
                return 1;
        }
    }

    @Override // n7.C4041c
    public final int h() {
        switch (this.f35034a) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // n7.C4041c
    public void k(I i7, StringBuilder sb2) {
        switch (this.f35034a) {
            case 1:
                StringBuilder sb3 = (StringBuilder) i7.f352f;
                i7.d(sb3.length());
                int length = ((g) i7.f353g).f35023b - sb3.length();
                i7.f348b -= sb2.length();
                String str = i7.f347a;
                if ((str.length() - i7.f350d) - i7.f348b > 1 || length > 1 || (str.length() - i7.f350d) - i7.f348b != length) {
                    i7.e((char) 254);
                }
                if (i7.f349c < 0) {
                    i7.f349c = 0;
                }
                break;
            default:
                super.k(i7, sb2);
                break;
        }
    }
}
