package g1;

import A0.u;
import C1.w;
import R0.G;
import android.util.Log;
import b1.C0826a;
import b1.C0831f;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.UUID;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f32088a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f32089b = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static C0831f a(int i7, u uVar) {
        int iD = uVar.d();
        if (uVar.d() == 1684108385) {
            uVar.z(8);
            String strL = uVar.l(iD - 16);
            return new C0831f(C.LANGUAGE_UNDETERMINED, strL, strL);
        }
        String strValueOf = String.valueOf(w.e(i7));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    public static C0826a b(u uVar) {
        int iD = uVar.d();
        if (uVar.d() != 1684108385) {
            Log.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iD2 = uVar.d() & 16777215;
        String str = iD2 == 13 ? "image/jpeg" : iD2 == 14 ? "image/png" : null;
        if (str == null) {
            AbstractC4549a.m(41, iD2, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        uVar.z(4);
        int i7 = iD - 16;
        byte[] bArr = new byte[i7];
        uVar.c(bArr, 0, i7);
        return new C0826a(str, null, 3, bArr);
    }

    public static b1.o c(int i7, u uVar, String str) {
        int iD = uVar.d();
        if (uVar.d() == 1684108385 && iD >= 22) {
            uVar.z(10);
            int iT = uVar.t();
            if (iT > 0) {
                StringBuilder sb2 = new StringBuilder(11);
                sb2.append(iT);
                String string = sb2.toString();
                int iT2 = uVar.t();
                if (iT2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 12);
                    sb3.append(strValueOf);
                    sb3.append("/");
                    sb3.append(iT2);
                    string = sb3.toString();
                }
                return new b1.o(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(w.e(i7));
        Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    public static G d(byte[] bArr) {
        u uVar = new u(bArr);
        if (uVar.f69b < 32) {
            return null;
        }
        uVar.y(0);
        if (uVar.d() != uVar.a() + 4 || uVar.d() != 1886614376) {
            return null;
        }
        int iN = w.n(uVar.d());
        if (iN > 1) {
            AbstractC4549a.m(37, iN, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(uVar.j(), uVar.j());
        if (iN == 1) {
            uVar.z(uVar.r() * 16);
        }
        int iR = uVar.r();
        if (iR != uVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iR];
        uVar.c(bArr2, 0, iR);
        return new G(uuid, iN, bArr2);
    }

    public static b1.o e(int i7, u uVar, String str) {
        int iD = uVar.d();
        if (uVar.d() == 1684108385) {
            uVar.z(8);
            return new b1.o(str, null, uVar.l(iD - 16));
        }
        String strValueOf = String.valueOf(w.e(i7));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static b1.k f(int i7, String str, u uVar, boolean z3, boolean z7) {
        int iG = g(uVar);
        if (z7) {
            iG = Math.min(1, iG);
        }
        if (iG >= 0) {
            return z3 ? new b1.o(str, null, Integer.toString(iG)) : new C0831f(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iG));
        }
        String strValueOf = String.valueOf(w.e(i7));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static int g(u uVar) {
        uVar.z(4);
        if (uVar.d() == 1684108385) {
            uVar.z(8);
            return uVar.o();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static boolean h(R0.o oVar, boolean z3, boolean z7) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i7;
        boolean z13;
        long length = oVar.getLength();
        long j = -1;
        int i9 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j9 = 4096;
        if (i9 != 0 && length <= 4096) {
            j9 = length;
        }
        int i10 = (int) j9;
        u uVar = new u(64);
        boolean z14 = false;
        int i11 = 0;
        boolean z15 = false;
        while (i11 < i10) {
            uVar.v(8);
            if (!oVar.peekFully(uVar.f70c, z14 ? 1 : 0, 8, true)) {
                break;
            }
            long jP = uVar.p();
            int iD = uVar.d();
            if (jP == 1) {
                oVar.peekFully(uVar.f70c, 8, 8);
                uVar.x(16);
                i7 = 16;
                jP = uVar.j();
            } else {
                if (jP == 0) {
                    long length2 = oVar.getLength();
                    if (length2 != j) {
                        jP = (length2 - oVar.getPeekPosition()) + ((long) 8);
                    }
                }
                i7 = 8;
            }
            long j10 = i7;
            if (jP < j10) {
                return z14;
            }
            i11 += i7;
            if (iD == 1836019574) {
                i10 += (int) jP;
                if (i9 != 0 && i10 > length) {
                    i10 = (int) length;
                }
            } else {
                if (iD == 1836019558 || iD == 1836475768) {
                    z10 = z14 ? 1 : 0;
                    z11 = true;
                    z12 = true;
                    break;
                }
                int i12 = i9;
                if ((((long) i11) + jP) - j10 >= i10) {
                    z10 = false;
                    z11 = true;
                    break;
                }
                int i13 = (int) (jP - j10);
                i11 += i13;
                if (iD != 1718909296) {
                    z13 = false;
                    z15 = z15;
                    if (i13 != 0) {
                        oVar.advancePeekPosition(i13);
                        z15 = z15;
                    }
                } else {
                    if (i13 < 8) {
                        return false;
                    }
                    uVar.v(i13);
                    oVar.peekFully(uVar.f70c, 0, i13);
                    int i14 = i13 / 4;
                    for (int i15 = 0; i15 < i14; i15++) {
                        if (i15 != 1) {
                            int iD2 = uVar.d();
                            if ((iD2 >>> 8) != 3368816 && (iD2 != 1751476579 || !z7)) {
                                int[] iArr = f32089b;
                                for (int i16 = 0; i16 < 29; i16++) {
                                    if (iArr[i16] != iD2) {
                                    }
                                }
                            }
                            z15 = true;
                            break;
                        }
                        uVar.z(4);
                    }
                    if (!z15) {
                        return false;
                    }
                    z13 = false;
                    z15 = z15;
                }
                z14 = z13;
                i9 = i12;
            }
            j = -1;
            z15 = z15;
        }
        z10 = z14 ? 1 : 0;
        z11 = true;
        z12 = z10 ? 1 : 0;
        return (z15 && z3 == z12) ? z11 : z10;
    }
}
