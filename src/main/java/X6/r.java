package X6;

/* JADX INFO: loaded from: classes3.dex */
public enum r implements K6.f {
    /* JADX INFO: Fake field, exist only in values array */
    LOG_ENVIRONMENT_UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    LOG_ENVIRONMENT_AUTOPUSH(1),
    /* JADX INFO: Fake field, exist only in values array */
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8464a;

    r(int i7) {
        this.f8464a = i7;
    }

    @Override // K6.f
    public final int getNumber() {
        return this.f8464a;
    }
}
