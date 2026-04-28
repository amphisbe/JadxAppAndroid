package a1;

import A0.A;
import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;
import y0.AbstractC4653o;
import y0.E;

/* JADX INFO: renamed from: a1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0694b implements E {
    public static final Parcelable.Creator<C0694b> CREATOR = new f(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9062f;

    public C0694b(int i7, String str, String str2, String str3, boolean z3, int i9) {
        A0.b.e(i9 == -1 || i9 > 0);
        this.f9057a = i7;
        this.f9058b = str;
        this.f9059c = str2;
        this.f9060d = str3;
        this.f9061e = z3;
        this.f9062f = i9;
    }

    public static C0694b a(Map map) {
        boolean z3;
        int i7;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i9;
        List list = (List) map.get("icy-br");
        boolean z7 = true;
        int i10 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i9 = Integer.parseInt(str4) * 1000;
                if (i9 > 0) {
                    z3 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str4);
                        Log.w("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z3 = false;
                        i9 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str4);
                        Log.w("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        z3 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i9 = -1;
            }
            i7 = i9;
        } else {
            z3 = false;
            i7 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z3 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z3 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z3 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z3 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i11 = Integer.parseInt(str5);
                if (i11 > 0) {
                    i10 = i11;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z7 = z3;
                    } catch (NumberFormatException unused3) {
                        i10 = i11;
                        String strValueOf4 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z3 = z7;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z3) {
            return new C0694b(i7, str, str2, str3, zEquals, i10);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0694b.class != obj.getClass()) {
            return false;
        }
        C0694b c0694b = (C0694b) obj;
        return this.f9057a == c0694b.f9057a && A.a(this.f9058b, c0694b.f9058b) && A.a(this.f9059c, c0694b.f9059c) && A.a(this.f9060d, c0694b.f9060d) && this.f9061e == c0694b.f9061e && this.f9062f == c0694b.f9062f;
    }

    public final int hashCode() {
        int i7 = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f9057a) * 31;
        String str = this.f9058b;
        int iHashCode = (i7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9059c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9060d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f9061e ? 1 : 0)) * 31) + this.f9062f;
    }

    public final String toString() {
        String str = this.f9059c;
        int iG = AbstractC3879d.g(80, str);
        String str2 = this.f9058b;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG, str2), "IcyHeaders: name=\"", str, "\", genre=\"", str2);
        sbB.append("\", bitrate=");
        sbB.append(this.f9057a);
        sbB.append(", metadataInterval=");
        sbB.append(this.f9062f);
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f9057a);
        parcel.writeString(this.f9058b);
        parcel.writeString(this.f9059c);
        parcel.writeString(this.f9060d);
        int i9 = A.f7a;
        parcel.writeInt(this.f9061e ? 1 : 0);
        parcel.writeInt(this.f9062f);
    }

    public C0694b(Parcel parcel) {
        this.f9057a = parcel.readInt();
        this.f9058b = parcel.readString();
        this.f9059c = parcel.readString();
        this.f9060d = parcel.readString();
        int i7 = A.f7a;
        this.f9061e = parcel.readInt() != 0;
        this.f9062f = parcel.readInt();
    }
}
