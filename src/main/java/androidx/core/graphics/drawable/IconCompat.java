package androidx.core.graphics.drawable;

import F.c;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f9685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f9686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f9689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f9690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9691i;
    public String j;

    public IconCompat() {
        this.f9683a = -1;
        this.f9685c = null;
        this.f9686d = null;
        this.f9687e = 0;
        this.f9688f = 0;
        this.f9689g = null;
        this.f9690h = k;
        this.f9691i = null;
    }

    public static IconCompat a(int i7, String str) {
        str.getClass();
        if (i7 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f9687e = i7;
        iconCompat.f9684b = str;
        iconCompat.j = str;
        return iconCompat;
    }

    public final int b() {
        int i7 = this.f9683a;
        if (i7 == -1) {
            return c.b(this.f9684b);
        }
        if (i7 == 2) {
            return this.f9687e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri c() {
        int i7 = this.f9683a;
        if (i7 == -1) {
            return c.e(this.f9684b);
        }
        if (i7 == 4 || i7 == 6) {
            return Uri.parse((String) this.f9684b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f9683a == -1) {
            return String.valueOf(this.f9684b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f9683a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f9683a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f9684b).getWidth());
                sb2.append(TextureRenderKeys.KEY_IS_X);
                sb2.append(((Bitmap) this.f9684b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f9687e);
                if (this.f9688f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f9688f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f9684b);
                break;
        }
        if (this.f9689g != null) {
            sb2.append(" tint=");
            sb2.append(this.f9689g);
        }
        if (this.f9690h != k) {
            sb2.append(" mode=");
            sb2.append(this.f9690h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i7) {
        this.f9685c = null;
        this.f9686d = null;
        this.f9687e = 0;
        this.f9688f = 0;
        this.f9689g = null;
        this.f9690h = k;
        this.f9691i = null;
        this.f9683a = i7;
    }
}
