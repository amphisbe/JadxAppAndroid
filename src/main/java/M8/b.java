package M8;

/* JADX INFO: loaded from: classes3.dex */
public enum b {
    None(0, false, false, false, false, false),
    PullDownToRefresh(1, true, false, false, false, false),
    PullUpToLoad(2, true, false, false, false, false),
    PullDownCanceled(1, false, false, false, false, false),
    PullUpCanceled(2, false, false, false, false, false),
    ReleaseToRefresh(1, true, false, false, false, true),
    ReleaseToLoad(2, true, false, false, false, true),
    ReleaseToTwoLevel(1, true, false, false, true, true),
    TwoLevelReleased(1, false, false, false, true, false),
    RefreshReleased(1, false, false, false, false, false),
    LoadReleased(2, false, false, false, false, false),
    Refreshing(1, false, true, false, false, false),
    Loading(2, false, true, false, false, false),
    TwoLevel(1, false, true, false, true, false),
    RefreshFinish(1, false, false, true, false, false),
    LoadFinish(2, false, false, true, false, false),
    TwoLevelFinish(1, false, false, true, true, false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5807g;

    b(int i7, boolean z3, boolean z7, boolean z10, boolean z11, boolean z12) {
        this.f5801a = i7 == 1;
        this.f5802b = i7 == 2;
        this.f5804d = z3;
        this.f5805e = z7;
        this.f5806f = z10;
        this.f5803c = z11;
        this.f5807g = z12;
    }
}
