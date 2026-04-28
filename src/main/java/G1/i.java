package g1;

import A0.A;
import A0.u;
import L0.K;
import R0.AbstractC0619b;
import R0.E;
import R0.G;
import android.util.Log;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import n3.C4015c;
import y0.C4649k;
import y0.C4650l;
import y0.C4654p;
import y0.C4655q;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public final class i implements R0.n {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f32058E = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C4655q f32059F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f32063D;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f32069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f32070g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f32074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f32075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u f32077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f32079r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f32083v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f32084w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f32085x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f32086y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f32087z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32064a = Collections.unmodifiableList(Collections.emptyList());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4015c f32071h = new C4015c(28);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f32072i = new u(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f32066c = new u(AbstractC0619b.f6825t);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f32067d = new u(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f32068e = new u();
    public final ArrayDeque j = new ArrayDeque();
    public final ArrayDeque k = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f32065b = new SparseArray();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f32081t = -9223372036854775807L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f32080s = -9223372036854775807L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f32082u = -9223372036854775807L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public R0.p f32060A = R0.p.Z7;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public E[] f32061B = new E[0];

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public E[] f32062C = new E[0];

    static {
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.APPLICATION_EMSG;
        f32059F = new C4655q(c4654p);
    }

    public i() {
        byte[] bArr = new byte[16];
        this.f32069f = bArr;
        this.f32070g = new u(bArr);
    }

    public static C4650l a(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i7 = 0; i7 < size; i7++) {
            C3500b c3500b = (C3500b) arrayList.get(i7);
            if (c3500b.f827b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = c3500b.f32031c.f70c;
                G gD = j.d(bArr);
                UUID uuid = gD == null ? null : (UUID) gD.f6803b;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C4649k(uuid, null, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C4650l(null, false, (C4649k[]) arrayList2.toArray(new C4649k[0]));
    }

    public static void e(u uVar, int i7, q qVar) throws H {
        uVar.y(i7 + 8);
        int iD = uVar.d();
        if ((iD & 1) != 0) {
            throw H.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z3 = (iD & 2) != 0;
        int iR = uVar.r();
        if (iR == 0) {
            Arrays.fill(qVar.f32146m, 0, qVar.f32140e, false);
            return;
        }
        int i9 = qVar.f32140e;
        if (iR != i9) {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iR);
            sb2.append(" is different from fragment sample count");
            sb2.append(i9);
            throw H.a(sb2.toString(), null);
        }
        Arrays.fill(qVar.f32146m, 0, iR, z3);
        int iA = uVar.a();
        u uVar2 = qVar.f32148o;
        uVar2.v(iA);
        qVar.f32145l = true;
        qVar.f32149p = true;
        uVar.c(uVar2.f70c, 0, uVar2.f69b);
        uVar2.y(0);
        qVar.f32149p = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f6, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f8, code lost:
    
        r21 = r13;
        r13 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01fb, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01fc, code lost:
    
        r30.f32087z = r3;
        r30.f32085x += 5;
        r30.f32084w += r7;
        r3 = r18;
        r13 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0217, code lost:
    
        throw y0.H.a("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0218, code lost:
    
        r18 = r3;
        r21 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x021f, code lost:
    
        if (r30.f32087z == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0221, code lost:
    
        r3 = r30.f32068e;
        r3.v(r4);
        r22 = r7;
        r23 = r14;
        ((R0.k) r31).readFully(r3.f70c, 0, r30.f32086y, false);
        r11.c(r30.f32086y, r3);
        r4 = r30.f32086y;
        r7 = R0.AbstractC0619b.u(r3.f70c, r3.f69b);
        r3.y("video/hevc".equals(r6.f39178l) ? 1 : 0);
        r3.x(r7);
        R0.AbstractC0619b.e(r8, r3, r30.f32062C);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0256, code lost:
    
        r22 = r7;
        r23 = r14;
        r4 = r11.b(r31, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x025f, code lost:
    
        r30.f32085x += r4;
        r30.f32086y -= r4;
        r3 = r18;
        r13 = r21;
        r7 = r22;
        r14 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0273, code lost:
    
        r3 = r30.f32085x;
        r4 = r30.f32084w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0277, code lost:
    
        if (r3 >= r4) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0279, code lost:
    
        r30.f32085x += r11.b(r31, r4 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0287, code lost:
    
        if (r2.f32057l != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0289, code lost:
    
        r5 = r2.f32051d.f32158g[r2.f32053f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0298, code lost:
    
        if (r5.k[r2.f32053f] == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x029a, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x029c, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a1, code lost:
    
        if (r2.a() == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02a3, code lost:
    
        r24 = 1073741824 | r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02a9, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02ab, code lost:
    
        r0 = r2.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02af, code lost:
    
        if (r0 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b1, code lost:
    
        r27 = r0.f32133c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b6, code lost:
    
        r27 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02b8, code lost:
    
        r11.d(r8, r24, r30.f32084w, 0, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02c9, code lost:
    
        if (r12.isEmpty() != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02cb, code lost:
    
        r0 = (g1.g) r12.removeFirst();
        r30.f32079r -= r0.f32047b;
        r3 = r0.f32046a + r8;
        r5 = r30.f32061B;
        r6 = r5.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02df, code lost:
    
        if (r7 >= r6) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e1, code lost:
    
        r5[r7].d(r3, 1, r0.f32047b, r30.f32079r, null);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02fb, code lost:
    
        if (r2.b() != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02fd, code lost:
    
        r30.f32083v = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0300, code lost:
    
        r30.f32073l = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0304, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b8, code lost:
    
        r3 = r30.f32073l;
        r5 = r2.f32049b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00be, code lost:
    
        if (r3 != 3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c2, code lost:
    
        if (r2.f32057l != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c4, code lost:
    
        r3 = r2.f32051d.f32155d[r2.f32053f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        r3 = r5.f32143h[r2.f32053f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
    
        r30.f32084w = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d9, code lost:
    
        if (r2.f32053f >= r2.f32056i) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00db, code lost:
    
        ((R0.k) r31).skipFully(r3);
        r0 = r2.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e4, code lost:
    
        if (r0 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
    
        r3 = r5.f32148o;
        r0 = r0.f32134d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00eb, code lost:
    
        if (r0 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ed, code lost:
    
        r3.z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f0, code lost:
    
        r0 = r2.f32053f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f4, code lost:
    
        if (r5.f32145l == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fa, code lost:
    
        if (r5.f32146m[r0] == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fc, code lost:
    
        r3.z(r3.t() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0108, code lost:
    
        if (r2.b() != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010a, code lost:
    
        r30.f32083v = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010c, code lost:
    
        r30.f32073l = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0119, code lost:
    
        if (r2.f32051d.f32152a.f32128g != 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011b, code lost:
    
        r30.f32084w = r3 - 8;
        ((R0.k) r31).skipFully(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0134, code lost:
    
        if ("audio/ac4".equals(r2.f32051d.f32152a.f32127f.f39178l) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0136, code lost:
    
        r30.f32085x = r2.c(r30.f32084w, 7);
        r3 = r30.f32084w;
        r8 = r30.f32070g;
        R0.AbstractC0619b.i(r3, r8);
        r2.f32048a.c(7, r8);
        r30.f32085x += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0151, code lost:
    
        r30.f32085x = r2.c(r30.f32084w, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0159, code lost:
    
        r30.f32084w += r30.f32085x;
        r30.f32073l = 4;
        r30.f32086y = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0165, code lost:
    
        r3 = r2.f32051d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0169, code lost:
    
        if (r2.f32057l != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016b, code lost:
    
        r8 = r3.f32157f[r2.f32053f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0172, code lost:
    
        r7 = r2.f32053f;
        r8 = r5.j[r7] + ((long) r5.f32144i[r7]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017f, code lost:
    
        r3 = r3.f32152a;
        r7 = r3.j;
        r11 = r2.f32048a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0185, code lost:
    
        if (r7 == 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0187, code lost:
    
        r13 = r30.f32067d;
        r14 = r13.f70c;
        r14[0] = 0;
        r14[1] = 0;
        r14[2] = 0;
        r15 = r7 + 1;
        r7 = 4 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x019d, code lost:
    
        if (r30.f32085x >= r30.f32084w) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x019f, code lost:
    
        r4 = r30.f32086y;
        r6 = r3.f32127f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a5, code lost:
    
        if (r4 != 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a7, code lost:
    
        r18 = r3;
        ((R0.k) r31).readFully(r14, r7, r15, false);
        r13.y(0);
        r4 = r13.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b8, code lost:
    
        if (r4 < 1) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ba, code lost:
    
        r30.f32086y = r4 - 1;
        r4 = r30.f32066c;
        r4.y(0);
        r11.c(4, r4);
        r11.c(1, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cf, code lost:
    
        if (r30.f32062C.length <= 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d1, code lost:
    
        r4 = r6.f39178l;
        r6 = r14[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01db, code lost:
    
        if ("video/avc".equals(r4) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01dd, code lost:
    
        r21 = r13;
        r13 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e2, code lost:
    
        if ((r6 & 31) == 6) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e5, code lost:
    
        r21 = r13;
        r13 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ec, code lost:
    
        if ("video/hevc".equals(r4) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f4, code lost:
    
        if (((r6 & 126) >> 1) != 39) goto L102;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r31, R0.q r32) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 1915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.i.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        return j.h(oVar, true, false);
    }

    @Override // R0.n
    public final void d(K k) {
        this.f32060A = k;
        int i7 = 0;
        this.f32073l = 0;
        this.f32076o = 0;
        E[] eArr = new E[2];
        this.f32061B = eArr;
        E[] eArr2 = (E[]) A.x(eArr, 0);
        this.f32061B = eArr2;
        for (E e2 : eArr2) {
            e2.a(f32059F);
        }
        List list = this.f32064a;
        this.f32062C = new E[list.size()];
        int i9 = 100;
        while (i7 < this.f32062C.length) {
            int i10 = i9 + 1;
            E eTrack = this.f32060A.track(i9, 3);
            eTrack.a((C4655q) list.get(i7));
            this.f32062C[i7] = eTrack;
            i7++;
            i9 = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0792, code lost:
    
        r11 = r0;
        r11.f32073l = 0;
        r11.f32076o = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0798, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(long r48) throws y0.H {
        /*
            Method dump skipped, instruction units count: 1945
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.i.f(long):void");
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        SparseArray sparseArray = this.f32065b;
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) sparseArray.valueAt(i7)).d();
        }
        this.k.clear();
        this.f32079r = 0;
        this.f32080s = j9;
        this.j.clear();
        this.f32073l = 0;
        this.f32076o = 0;
    }
}
