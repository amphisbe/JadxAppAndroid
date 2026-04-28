package j1;

import A0.A;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import z0.C4737b;

/* JADX INFO: renamed from: j1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3696b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f33296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33301h;

    public C3696b(int i7, int i9) {
        ArrayList arrayList = new ArrayList();
        this.f33294a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f33295b = arrayList2;
        StringBuilder sb2 = new StringBuilder();
        this.f33296c = sb2;
        this.f33300g = i7;
        arrayList.clear();
        arrayList2.clear();
        sb2.setLength(0);
        this.f33297d = 15;
        this.f33298e = 0;
        this.f33299f = 0;
        this.f33301h = i9;
    }

    public final void a(char c5) {
        StringBuilder sb2 = this.f33296c;
        if (sb2.length() < 32) {
            sb2.append(c5);
        }
    }

    public final void b() {
        StringBuilder sb2 = this.f33296c;
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - 1, length);
            ArrayList arrayList = this.f33294a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C3695a c3695a = (C3695a) arrayList.get(size);
                int i7 = c3695a.f33293c;
                if (i7 != length) {
                    return;
                }
                c3695a.f33293c = i7 - 1;
            }
        }
    }

    public final C4737b c(int i7) {
        float f5;
        int i9 = this.f33298e + this.f33299f;
        int i10 = 32 - i9;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f33295b;
            if (i11 >= arrayList.size()) {
                break;
            }
            CharSequence charSequenceSubSequence = (CharSequence) arrayList.get(i11);
            int i12 = A.f7a;
            if (charSequenceSubSequence.length() > i10) {
                charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i10);
            }
            spannableStringBuilder.append(charSequenceSubSequence);
            spannableStringBuilder.append('\n');
            i11++;
        }
        SpannableString spannableStringD = d();
        int i13 = A.f7a;
        int length = spannableStringD.length();
        SpannableString spannableStringSubSequence = spannableStringD;
        if (length > i10) {
            spannableStringSubSequence = spannableStringD.subSequence(0, i10);
        }
        spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int length2 = i10 - spannableStringBuilder.length();
        int i14 = i9 - length2;
        int i15 = i7 != Integer.MIN_VALUE ? i7 : (this.f33300g != 2 || (Math.abs(i14) >= 3 && length2 >= 0)) ? (this.f33300g != 2 || i14 <= 0) ? 0 : 2 : 1;
        if (i15 != 1) {
            if (i15 == 2) {
                i9 = 32 - length2;
            }
            f5 = ((i9 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f5 = 0.5f;
        }
        float f10 = f5;
        int i16 = this.f33297d;
        if (i16 > 7) {
            i16 -= 17;
        } else if (this.f33300g == 1) {
            i16 -= this.f33301h - 1;
        }
        return new C4737b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i16, 1, Integer.MIN_VALUE, f10, i15, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33296c);
        int length = spannableStringBuilder.length();
        int i7 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.f33294a;
            if (i12 >= arrayList.size()) {
                break;
            }
            C3695a c3695a = (C3695a) arrayList.get(i12);
            boolean z7 = c3695a.f33292b;
            int i14 = c3695a.f33291a;
            if (i14 != 8) {
                boolean z10 = i14 == 7;
                if (i14 != 7) {
                    i11 = c.f33302A[i14];
                }
                z3 = z10;
            }
            int i15 = c3695a.f33293c;
            i12++;
            if (i15 != (i12 < arrayList.size() ? ((C3695a) arrayList.get(i12)).f33293c : length)) {
                if (i7 != -1 && !z7) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i15, 33);
                    i7 = -1;
                } else if (i7 == -1 && z7) {
                    i7 = i15;
                }
                if (i9 != -1 && !z3) {
                    com.mbridge.msdk.video.bt.component.e.n(2, i9, i15, 33, spannableStringBuilder);
                    i9 = -1;
                } else if (i9 == -1 && z3) {
                    i9 = i15;
                }
                if (i11 != i10) {
                    if (i10 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), i13, i15, 33);
                    }
                    i10 = i11;
                    i13 = i15;
                }
            }
        }
        if (i7 != -1 && i7 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i7, length, 33);
        }
        if (i9 != -1 && i9 != length) {
            com.mbridge.msdk.video.bt.component.e.n(2, i9, length, 33, spannableStringBuilder);
        }
        if (i13 != length && i10 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), i13, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f33294a.isEmpty() && this.f33295b.isEmpty() && this.f33296c.length() == 0;
    }
}
