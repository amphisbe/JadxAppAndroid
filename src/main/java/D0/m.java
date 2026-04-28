package D0;

import A0.A;
import A0.C0323a;
import Pb.C0598f;
import Pb.C0599g;
import dc.H;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1205f;

    public m(lc.d dVar, G1.b bVar) {
        this.f1200a = 2;
        this.f1205f = dVar;
        this.f1202c = bVar;
        H hG = bVar.g(1);
        this.f1203d = hG;
        this.f1204e = new C0598f(this, hG, bVar);
    }

    public static int b(k kVar, int i7) {
        int iHashCode = kVar.f1191b.hashCode() + (kVar.f1190a * 31);
        if (i7 >= 2) {
            return (iHashCode * 31) + kVar.f1194e.hashCode();
        }
        long jA = o.a(kVar.f1194e);
        return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
    }

    public static k c(int i7, DataInputStream dataInputStream) throws IOException {
        p pVarI;
        int i9 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i7 < 2) {
            long j = dataInputStream.readLong();
            f fVar = new f();
            fVar.a(Long.valueOf(j), "exo_len");
            pVarI = p.f1206c.b(fVar);
        } else {
            pVarI = Ba.d.i(dataInputStream);
        }
        return new k(i9, utf, pVarI);
    }

    public void a() {
        switch (this.f1200a) {
            case 1:
                synchronized (((C0599g) this.f1205f)) {
                    if (this.f1201b) {
                        return;
                    }
                    this.f1201b = true;
                    Qb.c.c((H) this.f1203d);
                    try {
                        ((G1.b) this.f1202c).a();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            default:
                synchronized (((lc.d) this.f1205f)) {
                    try {
                        if (this.f1201b) {
                            return;
                        }
                        this.f1201b = true;
                        Qb.c.c((H) this.f1203d);
                        try {
                            ((G1.b) this.f1202c).a();
                            return;
                        } catch (IOException unused2) {
                            return;
                        }
                    } finally {
                    }
                }
        }
    }

    @Override // D0.n
    public void i() {
        C4015c c4015c = (C4015c) this.f1204e;
        ((File) c4015c.f34895b).delete();
        ((File) c4015c.f34896c).delete();
    }

    @Override // D0.n
    public boolean j() {
        C4015c c4015c = (C4015c) this.f1204e;
        return ((File) c4015c.f34895b).exists() || ((File) c4015c.f34896c).exists();
    }

    @Override // D0.n
    public void k(HashMap map) throws Throwable {
        if (this.f1201b) {
            n(map);
        }
    }

    @Override // D0.n
    public void l(long j) {
    }

    @Override // D0.n
    public void m(k kVar, boolean z3) {
        this.f1201b = true;
    }

    @Override // D0.n
    public void n(HashMap map) throws Throwable {
        C4015c c4015c = (C4015c) this.f1204e;
        DataOutputStream dataOutputStream = null;
        try {
            C0323a c0323aQ0 = c4015c.Q0();
            s sVar = (s) this.f1205f;
            if (sVar == null) {
                this.f1205f = new s(c0323aQ0);
            } else {
                sVar.a(c0323aQ0);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((s) this.f1205f);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(map.size());
                int iB = 0;
                for (k kVar : map.values()) {
                    dataOutputStream2.writeInt(kVar.f1190a);
                    dataOutputStream2.writeUTF(kVar.f1191b);
                    Ba.d.j(kVar.f1194e, dataOutputStream2);
                    iB += b(kVar, 2);
                }
                dataOutputStream2.writeInt(iB);
                dataOutputStream2.close();
                ((File) c4015c.f34896c).delete();
                int i7 = A.f7a;
                this.f1201b = false;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                A.h(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // D0.n
    public void o(k kVar) {
        this.f1201b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0093 A[Catch: all -> 0x007c, IOException -> 0x007f, TRY_LEAVE, TryCatch #4 {IOException -> 0x007f, all -> 0x007c, blocks: (B:11:0x003f, B:16:0x0049, B:23:0x005d, B:24:0x0067, B:25:0x0070, B:32:0x0084, B:33:0x0089, B:34:0x008a, B:36:0x0093, B:38:0x0099, B:39:0x00a8), top: B:61:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    @Override // D0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(java.util.HashMap r13, android.util.SparseArray r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.m.p(java.util.HashMap, android.util.SparseArray):void");
    }

    public m(C0599g c0599g, G1.b editor) {
        this.f1200a = 1;
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.f1205f = c0599g;
        this.f1202c = editor;
        H hG = editor.g(1);
        this.f1203d = hG;
        this.f1204e = new C0598f(c0599g, this, hG);
    }

    public m(File file) {
        this.f1200a = 0;
        this.f1202c = null;
        this.f1203d = null;
        this.f1204e = new C4015c(file);
    }
}
