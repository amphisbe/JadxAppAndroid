package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
class zzgbc extends zzgbd {
    private volatile zzgbd zza;
    final zzgay zzb;
    final Character zzc;

    public zzgbc(zzgay zzgayVar, Character ch) {
        this.zzb = zzgayVar;
        boolean z3 = true;
        if (ch != null && zzgayVar.zze('=')) {
            z3 = false;
        }
        zzfvp.zzi(z3, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgbc) {
            zzgbc zzgbcVar = (zzgbc) obj;
            if (this.zzb.equals(zzgbcVar.zzb) && Objects.equals(this.zzc, zzgbcVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzc;
        return Objects.hashCode(ch) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        zzgay zzgayVar = this.zzb;
        sb2.append(zzgayVar);
        if (8 % zzgayVar.zzb != 0) {
            Character ch = this.zzc;
            if (ch == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public int zza(byte[] bArr, CharSequence charSequence) throws zzgbb {
        int i7;
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzgay zzgayVar = this.zzb;
        if (!zzgayVar.zzd(length)) {
            throw new zzgbb(AbstractC3879d.k(charSequenceZzg.length(), "Invalid input length "));
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < charSequenceZzg.length()) {
            long jZzb = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                i7 = zzgayVar.zzc;
                if (i11 >= i7) {
                    break;
                }
                jZzb <<= zzgayVar.zzb;
                if (i9 + i11 < charSequenceZzg.length()) {
                    jZzb |= (long) zzgayVar.zzb(charSequenceZzg.charAt(i12 + i9));
                    i12++;
                }
                i11++;
            }
            int i13 = zzgayVar.zzd;
            int i14 = i12 * zzgayVar.zzb;
            int i15 = (i13 - 1) * 8;
            while (i15 >= (i13 * 8) - i14) {
                bArr[i10] = (byte) ((jZzb >>> i15) & 255);
                i15 -= 8;
                i10++;
            }
            i9 += i7;
        }
        return i10;
    }

    public zzgbd zzb(zzgay zzgayVar, Character ch) {
        return new zzgbc(zzgayVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public void zzc(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        zzfvp.zzk(0, i9, bArr.length);
        while (i10 < i9) {
            int i11 = this.zzb.zzd;
            zzh(appendable, bArr, i10, Math.min(i11, i9 - i10));
            i10 += i11;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public final int zzd(int i7) {
        return (int) (((((long) this.zzb.zzb) * ((long) i7)) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public final int zze(int i7) {
        zzgay zzgayVar = this.zzb;
        return zzgayVar.zzc * zzgbm.zzb(i7, zzgayVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public final zzgbd zzf() {
        zzgbd zzgbdVarZzb = this.zza;
        if (zzgbdVarZzb == null) {
            zzgay zzgayVar = this.zzb;
            zzgay zzgayVarZzc = zzgayVar.zzc();
            zzgbdVarZzb = zzgayVarZzc == zzgayVar ? this : zzb(zzgayVarZzc, this.zzc);
            this.zza = zzgbdVarZzb;
        }
        return zzgbdVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgbd
    public final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzc == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final void zzh(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        zzfvp.zzk(i7, i7 + i9, bArr.length);
        zzgay zzgayVar = this.zzb;
        int i10 = zzgayVar.zzd;
        int i11 = 0;
        zzfvp.zze(i9 <= i10);
        long j = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            j = (j | ((long) (bArr[i7 + i12] & 255))) << 8;
        }
        int i13 = (i9 + 1) * 8;
        int i14 = zzgayVar.zzb;
        while (i11 < i9 * 8) {
            appendable.append(zzgayVar.zza(zzgayVar.zza & ((int) (j >>> ((i13 - i14) - i11)))));
            i11 += i14;
        }
        if (this.zzc != null) {
            while (i11 < i10 * 8) {
                appendable.append('=');
                i11 += i14;
            }
        }
    }

    public zzgbc(String str, String str2, Character ch) {
        this(new zzgay(str, str2.toCharArray()), ch);
    }
}
