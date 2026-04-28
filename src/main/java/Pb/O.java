package Pb;

/* JADX INFO: loaded from: classes4.dex */
public enum O {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6498a;

    O(String str) {
        this.f6498a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f6498a;
    }
}
