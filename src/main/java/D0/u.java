package D0;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import h6.B0;
import h6.W;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final HashSet j = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f1216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f1217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ba.d f1218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f1219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Random f1221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f1224i;

    public u(File file, r rVar, B0.b bVar) {
        boolean zAdd;
        Ba.d dVar = new Ba.d(bVar, file);
        f fVar = new f(bVar);
        synchronized (u.class) {
            zAdd = j.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 46);
            sb2.append("Another SimpleCache instance uses the folder: ");
            sb2.append(strValueOf);
            throw new IllegalStateException(sb2.toString());
        }
        this.f1216a = file;
        this.f1217b = rVar;
        this.f1218c = dVar;
        this.f1219d = fVar;
        this.f1220e = new HashMap();
        this.f1221f = new Random();
        this.f1222g = true;
        this.f1223h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new t(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void a(u uVar) {
        long j9;
        Ba.d dVar = uVar.f1218c;
        File file = uVar.f1216a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (a e2) {
                uVar.f1224i = e2;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
            sb2.append("Failed to list cache directory files: ");
            sb2.append(strValueOf);
            String string = sb2.toString();
            Log.e("SimpleCache", string);
            uVar.f1224i = new a(string);
            return;
        }
        int length = fileArrListFiles.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                j9 = -1;
                break;
            }
            File file2 = fileArrListFiles[i7];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j9 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    String strValueOf2 = String.valueOf(file2);
                    StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 20);
                    sb3.append("Malformed UID file: ");
                    sb3.append(strValueOf2);
                    Log.e("SimpleCache", sb3.toString());
                    file2.delete();
                }
            }
            i7++;
        }
        uVar.f1223h = j9;
        if (j9 == -1) {
            try {
                uVar.f1223h = f(file);
            } catch (IOException e10) {
                String strValueOf3 = String.valueOf(file);
                StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 28);
                sb4.append("Failed to create cache UID: ");
                sb4.append(strValueOf3);
                String string2 = sb4.toString();
                A0.b.j("SimpleCache", string2, e10);
                uVar.f1224i = new a(string2, e10);
                return;
            }
        }
        try {
            dVar.B(uVar.f1223h);
            f fVar = uVar.f1219d;
            if (fVar != null) {
                fVar.c(uVar.f1223h);
                HashMap mapB = fVar.b();
                uVar.j(file, true, fileArrListFiles, mapB);
                fVar.d(mapB.keySet());
            } else {
                uVar.j(file, true, fileArrListFiles, null);
            }
            B0 it = W.n(((HashMap) dVar.f592a).keySet()).iterator();
            while (it.hasNext()) {
                dVar.H((String) it.next());
            }
            try {
                dVar.K();
            } catch (IOException e11) {
                A0.b.j("SimpleCache", "Storing index file failed", e11);
            }
        } catch (IOException e12) {
            String strValueOf4 = String.valueOf(file);
            StringBuilder sb5 = new StringBuilder(strValueOf4.length() + 36);
            sb5.append("Failed to initialize cache indices: ");
            sb5.append(strValueOf4);
            String string3 = sb5.toString();
            A0.b.j("SimpleCache", string3, e12);
            uVar.f1224i = new a(string3, e12);
        }
    }

    public static void e(File file) throws a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 34);
        sb2.append("Failed to create cache directory: ");
        sb2.append(strValueOf);
        String string = sb2.toString();
        Log.e("SimpleCache", string);
        throw new a(string);
    }

    public static long f(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? strValueOf.concat(".uid") : new String(strValueOf));
        if (file2.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 27);
        sb2.append("Failed to create UID file: ");
        sb2.append(strValueOf2);
        throw new IOException(sb2.toString());
    }

    public final void b(v vVar) {
        Ba.d dVar = this.f1218c;
        String str = vVar.f1175a;
        dVar.v(str).f1192c.add(vVar);
        ArrayList arrayList = (ArrayList) this.f1220e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((r) arrayList.get(size)).b(this, vVar);
            }
        }
        this.f1217b.b(this, vVar);
    }

    public final synchronized void c(String str, f fVar) {
        d();
        Ba.d dVar = this.f1218c;
        k kVarV = dVar.v(str);
        p pVar = kVarV.f1194e;
        p pVarB = pVar.b(fVar);
        kVarV.f1194e = pVarB;
        if (!pVarB.equals(pVar)) {
            ((n) dVar.f596e).o(kVarV);
        }
        try {
            this.f1218c.K();
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    public final synchronized void d() {
        a aVar = this.f1224i;
        if (aVar != null) {
            throw aVar;
        }
    }

    public final synchronized long g(long j9, long j10, String str) {
        long j11;
        long j12 = j10 == -1 ? Long.MAX_VALUE : j9 + j10;
        long j13 = j12 < 0 ? Long.MAX_VALUE : j12;
        long j14 = j9;
        j11 = 0;
        while (j14 < j13) {
            long jH = h(str, j14, j13 - j14);
            if (jH > 0) {
                j11 += jH;
            } else {
                jH = -jH;
            }
            j14 += jH;
        }
        return j11;
    }

    public final synchronized long h(String str, long j9, long j10) {
        k kVarS;
        if (j10 == -1) {
            j10 = Long.MAX_VALUE;
        }
        kVarS = this.f1218c.s(str);
        return kVarS != null ? kVarS.a(j9, j10) : -j10;
    }

    public final synchronized p i(String str) {
        k kVarS;
        kVarS = this.f1218c.s(str);
        return kVarS != null ? kVarS.f1194e : p.f1206c;
    }

    public final void j(File file, boolean z3, File[] fileArr, HashMap map) {
        long j9;
        long j10;
        if (fileArr == null || fileArr.length == 0) {
            if (z3) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z3 && name.indexOf(46) == -1) {
                j(file2, false, file2.listFiles(), map);
            } else if (!z3 || (!name.startsWith(CachedContentIndex.FILE_NAME) && !name.endsWith(".uid"))) {
                e eVar = map != null ? (e) map.remove(name) : null;
                if (eVar != null) {
                    j10 = eVar.f1169a;
                    j9 = eVar.f1170b;
                } else {
                    j9 = -9223372036854775807L;
                    j10 = -1;
                }
                v vVarB = v.b(file2, j10, j9, this.f1218c);
                if (vVarB != null) {
                    b(vVarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void k(v vVar) {
        k kVarS = this.f1218c.s(vVar.f1175a);
        kVarS.getClass();
        long j9 = vVar.f1176b;
        int i7 = 0;
        while (true) {
            ArrayList arrayList = kVarS.f1193d;
            if (i7 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (((j) arrayList.get(i7)).f1188a == j9) {
                arrayList.remove(i7);
                this.f1218c.H(kVarS.f1191b);
                notifyAll();
            } else {
                i7++;
            }
        }
    }

    public final void l(h hVar) {
        String str = hVar.f1175a;
        Ba.d dVar = this.f1218c;
        k kVarS = dVar.s(str);
        if (kVarS == null || !kVarS.f1192c.remove(hVar)) {
            return;
        }
        File file = hVar.f1179e;
        if (file != null) {
            file.delete();
        }
        f fVar = this.f1219d;
        if (fVar != null) {
            String name = file.getName();
            try {
                ((String) fVar.f1173b).getClass();
                try {
                    ((B0.b) fVar.f1172a).getWritableDatabase().delete((String) fVar.f1173b, "name = ?", new String[]{name});
                } catch (SQLException e2) {
                    throw new B0.a(e2);
                }
            } catch (IOException unused) {
                String strValueOf = String.valueOf(name);
                Log.w("SimpleCache", strValueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(strValueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        dVar.H(kVarS.f1191b);
        ArrayList arrayList = (ArrayList) this.f1220e.get(hVar.f1175a);
        long j9 = hVar.f1177c;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                r rVar = (r) arrayList.get(size);
                rVar.f1210b.remove(hVar);
                rVar.f1211c -= j9;
            }
        }
        r rVar2 = this.f1217b;
        rVar2.f1210b.remove(hVar);
        rVar2.f1211c -= j9;
    }

    public final void m() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f1218c.f592a).values()).iterator();
        while (it.hasNext()) {
            for (h hVar : ((k) it.next()).f1192c) {
                if (hVar.f1179e.length() != hVar.f1177c) {
                    arrayList.add(hVar);
                }
            }
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            l((h) arrayList.get(i7));
        }
    }

    public final synchronized v n(long j9, long j10, String str) {
        v vVarB;
        v vVar;
        d();
        k kVarS = this.f1218c.s(str);
        if (kVarS == null) {
            vVar = new v(str, j9, j10, -9223372036854775807L, null);
        } else {
            while (true) {
                vVarB = kVarS.b(j9, j10);
                if (!vVarB.f1178d || vVarB.f1179e.length() == vVarB.f1177c) {
                    break;
                }
                m();
            }
            vVar = vVarB;
        }
        if (vVar.f1178d) {
            return o(str, vVar);
        }
        k kVarV = this.f1218c.v(str);
        long j11 = vVar.f1177c;
        int i7 = 0;
        while (true) {
            ArrayList arrayList = kVarV.f1193d;
            if (i7 >= arrayList.size()) {
                arrayList.add(new j(j9, j11));
                return vVar;
            }
            j jVar = (j) arrayList.get(i7);
            long j12 = jVar.f1188a;
            if (j12 <= j9) {
                long j13 = jVar.f1189b;
                if (j13 == -1 || j12 + j13 > j9) {
                    break;
                }
                i7++;
            } else {
                if (j11 == -1 || j9 + j11 > j12) {
                    break;
                }
                i7++;
            }
        }
        return null;
    }

    public final v o(String str, v vVar) {
        boolean z3;
        File file;
        if (!this.f1222g) {
            return vVar;
        }
        File file2 = vVar.f1179e;
        file2.getClass();
        String name = file2.getName();
        long j9 = vVar.f1177c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f1219d;
        if (fVar != null) {
            try {
                fVar.e(j9, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                Log.w("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z3 = false;
        } else {
            z3 = true;
        }
        k kVarS = this.f1218c.s(str);
        TreeSet treeSet = kVarS.f1192c;
        A0.b.g(treeSet.remove(vVar));
        file2.getClass();
        if (z3) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = v.c(parentFile, kVarS.f1190a, vVar.f1176b, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                String strValueOf = String.valueOf(file2);
                String strValueOf2 = String.valueOf(fileC);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 21);
                sb2.append("Failed to rename ");
                sb2.append(strValueOf);
                sb2.append(" to ");
                sb2.append(strValueOf2);
                Log.w("CachedContent", sb2.toString());
                file = file2;
            }
        } else {
            file = file2;
        }
        A0.b.g(vVar.f1178d);
        v vVar2 = new v(vVar.f1175a, vVar.f1176b, vVar.f1177c, jCurrentTimeMillis, file);
        treeSet.add(vVar2);
        ArrayList arrayList = (ArrayList) this.f1220e.get(vVar.f1175a);
        long j10 = vVar.f1177c;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                r rVar = (r) arrayList.get(size);
                rVar.f1210b.remove(vVar);
                rVar.f1211c -= j10;
                rVar.b(this, vVar2);
            }
        }
        r rVar2 = this.f1217b;
        rVar2.f1210b.remove(vVar);
        rVar2.f1211c -= j10;
        rVar2.b(this, vVar2);
        return vVar2;
    }
}
