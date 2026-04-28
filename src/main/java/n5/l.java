package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AbstractC4023a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f34968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34976i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34977l;

    public l(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f34968a = num;
        this.f34969b = str;
        this.f34970c = str2;
        this.f34971d = str3;
        this.f34972e = str4;
        this.f34973f = str5;
        this.f34974g = str6;
        this.f34975h = str7;
        this.f34976i = str8;
        this.j = str9;
        this.k = str10;
        this.f34977l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4023a)) {
            return false;
        }
        AbstractC4023a abstractC4023a = (AbstractC4023a) obj;
        Integer num = this.f34968a;
        if (num != null ? num.equals(((l) abstractC4023a).f34968a) : ((l) abstractC4023a).f34968a == null) {
            String str = this.f34969b;
            if (str != null ? str.equals(((l) abstractC4023a).f34969b) : ((l) abstractC4023a).f34969b == null) {
                String str2 = this.f34970c;
                if (str2 != null ? str2.equals(((l) abstractC4023a).f34970c) : ((l) abstractC4023a).f34970c == null) {
                    String str3 = this.f34971d;
                    if (str3 != null ? str3.equals(((l) abstractC4023a).f34971d) : ((l) abstractC4023a).f34971d == null) {
                        String str4 = this.f34972e;
                        if (str4 != null ? str4.equals(((l) abstractC4023a).f34972e) : ((l) abstractC4023a).f34972e == null) {
                            String str5 = this.f34973f;
                            if (str5 != null ? str5.equals(((l) abstractC4023a).f34973f) : ((l) abstractC4023a).f34973f == null) {
                                String str6 = this.f34974g;
                                if (str6 != null ? str6.equals(((l) abstractC4023a).f34974g) : ((l) abstractC4023a).f34974g == null) {
                                    String str7 = this.f34975h;
                                    if (str7 != null ? str7.equals(((l) abstractC4023a).f34975h) : ((l) abstractC4023a).f34975h == null) {
                                        String str8 = this.f34976i;
                                        if (str8 != null ? str8.equals(((l) abstractC4023a).f34976i) : ((l) abstractC4023a).f34976i == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(((l) abstractC4023a).j) : ((l) abstractC4023a).j == null) {
                                                String str10 = this.k;
                                                if (str10 != null ? str10.equals(((l) abstractC4023a).k) : ((l) abstractC4023a).k == null) {
                                                    String str11 = this.f34977l;
                                                    if (str11 == null) {
                                                        if (((l) abstractC4023a).f34977l == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(((l) abstractC4023a).f34977l)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f34968a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f34969b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f34970c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f34971d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f34972e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f34973f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f34974g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f34975h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f34976i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f34977l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f34968a);
        sb2.append(", model=");
        sb2.append(this.f34969b);
        sb2.append(", hardware=");
        sb2.append(this.f34970c);
        sb2.append(", device=");
        sb2.append(this.f34971d);
        sb2.append(", product=");
        sb2.append(this.f34972e);
        sb2.append(", osBuild=");
        sb2.append(this.f34973f);
        sb2.append(", manufacturer=");
        sb2.append(this.f34974g);
        sb2.append(", fingerprint=");
        sb2.append(this.f34975h);
        sb2.append(", locale=");
        sb2.append(this.f34976i);
        sb2.append(", country=");
        sb2.append(this.j);
        sb2.append(", mccMnc=");
        sb2.append(this.k);
        sb2.append(", applicationBuild=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f34977l, "}");
    }
}
