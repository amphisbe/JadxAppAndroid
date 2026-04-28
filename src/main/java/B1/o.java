package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import m.AbstractC3879d;
import y0.AbstractC4653o;
import y0.B;

/* JADX INFO: loaded from: classes.dex */
public final class o extends k {
    public static final Parcelable.Creator<o> CREATOR = new C0827b(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10485c;

    public o(String str, String str2, String str3) {
        super(str);
        this.f10484b = str2;
        this.f10485c = str3;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // y0.E
    public final void K(B b8) {
        byte b10;
        String str = this.f10473a;
        str.getClass();
        String str2 = this.f10485c;
        switch (str.hashCode()) {
            case 82815:
                b10 = !str.equals("TAL") ? (byte) -1 : (byte) 0;
                break;
            case 82878:
                b10 = !str.equals("TCM") ? (byte) -1 : (byte) 1;
                break;
            case 82897:
                b10 = !str.equals("TDA") ? (byte) -1 : (byte) 2;
                break;
            case 83253:
                b10 = !str.equals("TP1") ? (byte) -1 : (byte) 3;
                break;
            case 83254:
                b10 = !str.equals("TP2") ? (byte) -1 : (byte) 4;
                break;
            case 83255:
                b10 = !str.equals("TP3") ? (byte) -1 : (byte) 5;
                break;
            case 83341:
                b10 = !str.equals("TRK") ? (byte) -1 : (byte) 6;
                break;
            case 83378:
                b10 = !str.equals("TT2") ? (byte) -1 : (byte) 7;
                break;
            case 83536:
                b10 = !str.equals("TXT") ? (byte) -1 : (byte) 8;
                break;
            case 83552:
                b10 = !str.equals("TYE") ? (byte) -1 : (byte) 9;
                break;
            case 2567331:
                b10 = !str.equals("TALB") ? (byte) -1 : (byte) 10;
                break;
            case 2569357:
                b10 = !str.equals("TCOM") ? (byte) -1 : (byte) 11;
                break;
            case 2569891:
                b10 = !str.equals("TDAT") ? (byte) -1 : (byte) 12;
                break;
            case 2570401:
                b10 = !str.equals("TDRC") ? (byte) -1 : (byte) 13;
                break;
            case 2570410:
                b10 = !str.equals("TDRL") ? (byte) -1 : (byte) 14;
                break;
            case 2571565:
                b10 = !str.equals("TEXT") ? (byte) -1 : (byte) 15;
                break;
            case 2575251:
                b10 = !str.equals("TIT2") ? (byte) -1 : (byte) 16;
                break;
            case 2581512:
                b10 = !str.equals("TPE1") ? (byte) -1 : (byte) 17;
                break;
            case 2581513:
                b10 = !str.equals("TPE2") ? (byte) -1 : (byte) 18;
                break;
            case 2581514:
                b10 = !str.equals("TPE3") ? (byte) -1 : (byte) 19;
                break;
            case 2583398:
                b10 = !str.equals("TRCK") ? (byte) -1 : (byte) 20;
                break;
            case 2590194:
                b10 = !str.equals("TYER") ? (byte) -1 : (byte) 21;
                break;
            default:
                b10 = -1;
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    b8.f38915c = str2;
                    break;
                case 1:
                case 11:
                    b8.f38935y = str2;
                    break;
                case 2:
                case 12:
                    int i7 = Integer.parseInt(str2.substring(2, 4));
                    int i9 = Integer.parseInt(str2.substring(0, 2));
                    b8.f38929s = Integer.valueOf(i7);
                    b8.f38930t = Integer.valueOf(i9);
                    break;
                case 3:
                case 17:
                    b8.f38914b = str2;
                    break;
                case 4:
                case 18:
                    b8.f38916d = str2;
                    break;
                case 5:
                case 19:
                    b8.f38936z = str2;
                    break;
                case 6:
                case 20:
                    int i10 = A.f7a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i11 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    b8.f38924n = Integer.valueOf(i11);
                    b8.f38925o = numValueOf;
                    break;
                case 7:
                case 16:
                    b8.f38913a = str2;
                    break;
                case 8:
                case 15:
                    b8.f38934x = str2;
                    break;
                case 9:
                case 21:
                    b8.f38928r = Integer.valueOf(Integer.parseInt(str2));
                    break;
                case 13:
                    ArrayList arrayListA = a(str2);
                    int size = arrayListA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                b8.f38930t = (Integer) arrayListA.get(2);
                            }
                        }
                        b8.f38929s = (Integer) arrayListA.get(1);
                    }
                    b8.f38928r = (Integer) arrayListA.get(0);
                    break;
                case 14:
                    ArrayList arrayListA2 = a(str2);
                    int size2 = arrayListA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                b8.f38933w = (Integer) arrayListA2.get(2);
                            }
                        }
                        b8.f38932v = (Integer) arrayListA2.get(1);
                    }
                    b8.f38931u = (Integer) arrayListA2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return A.a(this.f10473a, oVar.f10473a) && A.a(this.f10484b, oVar.f10484b) && A.a(this.f10485c, oVar.f10485c);
    }

    public final int hashCode() {
        int iF = AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f10473a);
        String str = this.f10484b;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10485c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(22, str);
        String str2 = this.f10484b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.f10485c;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG2, str3), str, ": description=", str2, ": value=");
        sbB.append(str3);
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10473a);
        parcel.writeString(this.f10484b);
        parcel.writeString(this.f10485c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        super(string);
        this.f10484b = parcel.readString();
        this.f10485c = parcel.readString();
    }
}
