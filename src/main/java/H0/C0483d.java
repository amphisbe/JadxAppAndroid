package H0;

/* JADX INFO: renamed from: H0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0483d extends Exception {
    public C0483d(C0482c c0482c) {
        String strValueOf = String.valueOf(c0482c);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
        sb2.append("Unhandled format: ");
        sb2.append(strValueOf);
        super(sb2.toString());
    }
}
