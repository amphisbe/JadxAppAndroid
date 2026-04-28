package androidx.core.graphics.drawable;

import M1.a;
import M1.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f9683a = aVar.f(iconCompat.f9683a, 1);
        byte[] bArr = iconCompat.f9685c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f5616e;
            int i7 = parcel.readInt();
            if (i7 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i7];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f9685c = bArr;
        iconCompat.f9686d = aVar.g(iconCompat.f9686d, 3);
        iconCompat.f9687e = aVar.f(iconCompat.f9687e, 4);
        iconCompat.f9688f = aVar.f(iconCompat.f9688f, 5);
        iconCompat.f9689g = (ColorStateList) aVar.g(iconCompat.f9689g, 6);
        String string = iconCompat.f9691i;
        if (aVar.e(7)) {
            string = ((b) aVar).f5616e.readString();
        }
        iconCompat.f9691i = string;
        String string2 = iconCompat.j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f5616e.readString();
        }
        iconCompat.j = string2;
        iconCompat.f9690h = PorterDuff.Mode.valueOf(iconCompat.f9691i);
        switch (iconCompat.f9683a) {
            case -1:
                Parcelable parcelable = iconCompat.f9686d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f9684b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f9686d;
                if (parcelable2 != null) {
                    iconCompat.f9684b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f9685c;
                    iconCompat.f9684b = bArr3;
                    iconCompat.f9683a = 3;
                    iconCompat.f9687e = 0;
                    iconCompat.f9688f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f9685c, Charset.forName(C.UTF16_NAME));
                iconCompat.f9684b = str;
                if (iconCompat.f9683a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f9684b = iconCompat.f9685c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f9691i = iconCompat.f9690h.name();
        switch (iconCompat.f9683a) {
            case -1:
                iconCompat.f9686d = (Parcelable) iconCompat.f9684b;
                break;
            case 1:
            case 5:
                iconCompat.f9686d = (Parcelable) iconCompat.f9684b;
                break;
            case 2:
                iconCompat.f9685c = ((String) iconCompat.f9684b).getBytes(Charset.forName(C.UTF16_NAME));
                break;
            case 3:
                iconCompat.f9685c = (byte[]) iconCompat.f9684b;
                break;
            case 4:
            case 6:
                iconCompat.f9685c = iconCompat.f9684b.toString().getBytes(Charset.forName(C.UTF16_NAME));
                break;
        }
        int i7 = iconCompat.f9683a;
        if (-1 != i7) {
            aVar.j(i7, 1);
        }
        byte[] bArr = iconCompat.f9685c;
        if (bArr != null) {
            aVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f5616e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f9686d;
        if (parcelable != null) {
            aVar.i(3);
            ((b) aVar).f5616e.writeParcelable(parcelable, 0);
        }
        int i9 = iconCompat.f9687e;
        if (i9 != 0) {
            aVar.j(i9, 4);
        }
        int i10 = iconCompat.f9688f;
        if (i10 != 0) {
            aVar.j(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f9689g;
        if (colorStateList != null) {
            aVar.i(6);
            ((b) aVar).f5616e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f9691i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f5616e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f5616e.writeString(str2);
        }
    }
}
