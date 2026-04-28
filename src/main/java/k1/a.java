package k1;

import A0.u;
import i1.AbstractC3665a;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC3665a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f33664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f33665n;

    public a(List list) {
        this.f33664m = 0;
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        this.f33665n = new i(((bArr[0] & 255) << 8) | (bArr[1] & 255), (bArr[3] & 255) | ((bArr[2] & 255) << 8));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // i1.AbstractC3665a
    public final i1.b a(byte[] r48, int r49, boolean r50) {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.a.a(byte[], int, boolean):i1.b");
    }

    public a() {
        this.f33664m = 1;
        this.f33665n = new u();
    }
}
