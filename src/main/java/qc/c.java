package qc;

import A5.e;
import Aa.r;
import Aa.s;
import Aa.v;
import C1.z;
import Da.C0381d;
import Da.C0382e;
import Da.C0384g;
import Da.EnumC0380c;
import Eb.C0445q;
import Eb.W;
import J0.k;
import J0.n;
import J9.A;
import Ja.AbstractC0495b;
import Ja.AbstractC0504k;
import Ja.C0501h;
import Ja.C0505l;
import Ja.O;
import K2.o;
import K9.C;
import K9.F;
import K9.q;
import K9.t;
import K9.x;
import M.InterfaceC0592z;
import Na.j;
import Na.y;
import Pb.X;
import R0.G;
import Va.AbstractC0631c;
import Va.C0633e;
import Va.f;
import W9.p;
import X6.B;
import X6.E;
import Y1.h;
import Yb.l;
import Za.AbstractC0685y;
import a2.C0697b;
import aa.C0709e;
import aa.C0710f;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import androidx.view.MutableLiveData;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.w;
import ba.InterfaceC0999d;
import com.facebook.appevents.g;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import ha.i;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import jb.m;
import ka.EnumC3812g;
import ka.InterfaceC3787B;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import la.C3856c;
import m.AbstractC3879d;
import na.C4061Q;
import na.C4070h;
import org.json.JSONObject;
import pa.C4226b;
import pa.C4227c;
import qa.AbstractC4285c;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f, SuccessContinuation, E6.a, k, o, InterfaceC0592z, w, InterfaceC4368e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f36529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f36530c;

    public /* synthetic */ c(int i7, Object obj, Object obj2) {
        this.f36528a = i7;
        this.f36529b = obj;
        this.f36530c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static qc.c a(android.content.Context r5) {
        /*
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            java.io.File r5 = r5.getFilesDir()     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            r2.<init>(r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            java.lang.String r0 = "rw"
            r5.<init>(r2, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            java.nio.channels.FileChannel r5 = r5.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L30 java.lang.Error -> L34 java.io.IOException -> L36
            java.nio.channels.FileLock r0 = r5.lock()     // Catch: java.nio.channels.OverlappingFileLockException -> L29 java.lang.Error -> L2c java.io.IOException -> L2e
            qc.c r2 = new qc.c     // Catch: java.nio.channels.OverlappingFileLockException -> L23 java.lang.Error -> L25 java.io.IOException -> L27
            r3 = 18
            r2.<init>(r3, r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L23 java.lang.Error -> L25 java.io.IOException -> L27
            return r2
        L23:
            r2 = move-exception
            goto L38
        L25:
            r2 = move-exception
            goto L38
        L27:
            r2 = move-exception
            goto L38
        L29:
            r2 = move-exception
        L2a:
            r0 = r1
            goto L38
        L2c:
            r2 = move-exception
            goto L2a
        L2e:
            r2 = move-exception
            goto L2a
        L30:
            r2 = move-exception
        L31:
            r5 = r1
            r0 = r5
            goto L38
        L34:
            r2 = move-exception
            goto L31
        L36:
            r2 = move-exception
            goto L31
        L38:
            java.lang.String r3 = "CrossProcessLock"
            java.lang.String r4 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r3, r4, r2)
            if (r0 == 0) goto L44
            r0.release()     // Catch: java.io.IOException -> L44
        L44:
            if (r5 == 0) goto L49
            r5.close()     // Catch: java.io.IOException -> L49
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qc.c.a(android.content.Context):qc.c");
    }

    @Override // Va.f
    public C0633e b(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Ba.f fVar = (Ba.f) this.f36530c;
        C4226b c4226bN = g.n((C4227c) this.f36529b, classId, m.j(fVar.c().f7997c));
        if (c4226bN == null) {
            return null;
        }
        Intrinsics.areEqual(AbstractC4285c.a(c4226bN.f36091a), classId);
        return fVar.f(c4226bN);
    }

    public void c() {
        this.f36529b = null;
        this.f36530c = null;
    }

    @Override // rb.InterfaceC4368e
    public Object collect(InterfaceC4369f interfaceC4369f, N9.d dVar) {
        Object objCollect = ((androidx.viewpager.widget.b) this.f36529b).collect(new B(interfaceC4369f, (E) this.f36530c, 0), dVar);
        return objCollect == O9.a.f6161a ? objCollect : A.f4453a;
    }

    @Override // J0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public J0.c k(e eVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = ((n) eVar.f190b).f4230a;
        J0.c cVar = null;
        try {
            String strValueOf = String.valueOf(str);
            A0.b.b(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                J0.c cVar2 = new J0.c(mediaCodecCreateByCodecName, (HandlerThread) ((J0.b) this.f36529b).get(), (HandlerThread) ((J0.b) this.f36530c).get());
                try {
                    A0.b.k();
                    J0.c.a(cVar2, (MediaFormat) eVar.f191c, (Surface) eVar.f193e, (MediaCrypto) eVar.f194f);
                    return cVar2;
                } catch (Exception e2) {
                    e = e2;
                    cVar = cVar2;
                    if (cVar != null) {
                        cVar.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            mediaCodecCreateByCodecName = null;
        }
    }

    public C3856c f(C0384g proto, Fa.f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        InterfaceC3811f interfaceC3811fT = l.T((InterfaceC3787B) this.f36529b, com.bumptech.glide.e.o(nameResolver, proto.f1849c), (h) this.f36530c);
        F.x();
        Map mapH = x.f4883a;
        if (proto.f1850d.size() != 0 && !bb.l.f(interfaceC3811fT)) {
            int i7 = La.e.f5410a;
            if (La.e.n(interfaceC3811fT, EnumC3812g.f34006e)) {
                Collection collectionM = interfaceC3811fT.m();
                Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
                C4070h c4070h = (C4070h) t.U0(collectionM);
                if (c4070h != null) {
                    List listW = c4070h.w();
                    Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                    List list = listW;
                    int iA = F.A(q.k0(list, 10));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj : list) {
                        linkedHashMap.put(((C4061Q) obj).getName(), obj);
                    }
                    List<C0382e> list2 = proto.f1850d;
                    Intrinsics.checkNotNullExpressionValue(list2, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (C0382e c0382e : list2) {
                        Intrinsics.checkNotNull(c0382e);
                        C4061Q c4061q = (C4061Q) linkedHashMap.get(com.bumptech.glide.e.q(nameResolver, c0382e.f1829c));
                        if (c4061q != null) {
                            Ia.f fVarQ = com.bumptech.glide.e.q(nameResolver, c0382e.f1829c);
                            AbstractC0685y type = c4061q.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            C0381d c0381d = c0382e.f1830d;
                            Intrinsics.checkNotNullExpressionValue(c0381d, "getValue(...)");
                            Na.g gVarW = w(type, c0381d, nameResolver);
                            jVar = g(gVarW, type, c0381d) ? gVarW : null;
                            if (jVar == null) {
                                String message = "Unexpected argument value: actual type " + c0381d.f1804c + " != expected type " + type;
                                Intrinsics.checkNotNullParameter(message, "message");
                                jVar = new j(message);
                            }
                            jVar = new J9.j(fVarQ, jVar);
                        }
                        if (jVar != null) {
                            arrayList.add(jVar);
                        }
                    }
                    mapH = F.H(arrayList);
                }
            }
        }
        return new C3856c(interfaceC3811fT.f(), mapH, InterfaceC3803S.f33984a);
    }

    public boolean g(Na.g gVar, AbstractC0685y abstractC0685y, C0381d c0381d) {
        EnumC0380c enumC0380c = c0381d.f1804c;
        int i7 = enumC0380c == null ? -1 : AbstractC0631c.f7984a[enumC0380c.ordinal()];
        if (i7 != 10) {
            InterfaceC3787B interfaceC3787B = (InterfaceC3787B) this.f36529b;
            if (i7 != 13) {
                return Intrinsics.areEqual(gVar.a(interfaceC3787B), abstractC0685y);
            }
            if (gVar instanceof Na.b) {
                Na.b bVar = (Na.b) gVar;
                if (((List) bVar.f5978a).size() == c0381d.k.size()) {
                    AbstractC0685y abstractC0685yF = interfaceC3787B.c().f(abstractC0685y);
                    Intrinsics.checkNotNullExpressionValue(abstractC0685yF, "getArrayElementType(...)");
                    Collection collection = (Collection) bVar.f5978a;
                    Intrinsics.checkNotNullParameter(collection, "<this>");
                    Iterable c0710f = new C0710f(0, collection.size() - 1, 1);
                    if ((c0710f instanceof Collection) && ((Collection) c0710f).isEmpty()) {
                        return true;
                    }
                    Iterator it = c0710f.iterator();
                    while (((C0709e) it).f9131c) {
                        int iNextInt = ((C) it).nextInt();
                        Na.g gVar2 = (Na.g) ((List) bVar.f5978a).get(iNextInt);
                        C0381d c0381d2 = (C0381d) c0381d.k.get(iNextInt);
                        Intrinsics.checkNotNullExpressionValue(c0381d2, "getArrayElement(...)");
                        if (!g(gVar2, abstractC0685yF, c0381d2)) {
                        }
                    }
                    return true;
                }
            }
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
        }
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f == null) {
            return true;
        }
        Ia.f fVar = i.f32836e;
        if (i.b(interfaceC3811f, ha.o.f32877Q)) {
            return true;
        }
        return false;
    }

    public void h(String name, W9.l block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        LinkedHashMap linkedHashMap = ((s) this.f36530c).f309a;
        r rVar = new r(this, name);
        block.invoke(rVar);
        ArrayList arrayList = rVar.f307b;
        ArrayList parameters = new ArrayList(q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            parameters.add((String) ((J9.j) it.next()).f4471a);
        }
        String ret = (String) rVar.f308c.f4471a;
        String name2 = rVar.f306a;
        Intrinsics.checkNotNullParameter(name2, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(ret, "ret");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(name2);
        sb2.append('(');
        sb2.append(t.J0(parameters, "", null, null, Ba.r.f626a, 30));
        sb2.append(')');
        if (ret.length() > 1) {
            ret = com.mbridge.msdk.video.bt.component.e.f(';', "L", ret);
        }
        sb2.append(ret);
        String jvmDescriptor = sb2.toString();
        String internalName = (String) this.f36529b;
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        String str = internalName + '.' + jvmDescriptor;
        v vVar = (v) rVar.f308c.f4472b;
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add((v) ((J9.j) it2.next()).f4472b);
        }
        linkedHashMap.put(str, new Aa.o(vVar, arrayList2));
    }

    public Object i(E2.h hVar) {
        HashMap map = (HashMap) this.f36530c;
        E2.c cVar = (E2.c) map.get(hVar);
        if (cVar == null) {
            cVar = new E2.c(hVar);
            map.put(hVar, cVar);
        } else {
            hVar.offer();
        }
        E2.c cVar2 = cVar.f2094d;
        cVar2.f2093c = cVar.f2093c;
        cVar.f2093c.f2094d = cVar2;
        E2.c cVar3 = (E2.c) this.f36529b;
        cVar.f2094d = cVar3;
        E2.c cVar4 = cVar3.f2093c;
        cVar.f2093c = cVar4;
        cVar4.f2094d = cVar;
        cVar.f2094d.f2093c = cVar;
        ArrayList arrayList = cVar.f2092b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return cVar.f2092b.remove(size - 1);
        }
        return null;
    }

    @Override // E6.a
    public StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        E6.a[] aVarArr = (E6.a[]) this.f36529b;
        StackTraceElement[] stackTraceElementArrL = stackTraceElementArr;
        for (int i7 = 0; i7 < 1; i7++) {
            E6.a aVar = aVarArr[i7];
            if (stackTraceElementArrL.length <= 1024) {
                break;
            }
            stackTraceElementArrL = aVar.l(stackTraceElementArr);
        }
        return stackTraceElementArrL.length > 1024 ? ((Rb.c) this.f36530c).l(stackTraceElementArrL) : stackTraceElementArrL;
    }

    @Override // K2.o
    public void m() {
        K2.x xVar = (K2.x) this.f36529b;
        synchronized (xVar) {
            xVar.f4677c = xVar.f4675a.length;
        }
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [W9.p, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v6, types: [W9.p, kotlin.jvm.internal.Lambda] */
    public Object n(InterfaceC0999d key, ArrayList types) {
        Object objE;
        Object objE2;
        Object objPutIfAbsent;
        switch (this.f36528a) {
            case 9:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(types, "types");
                ConcurrentHashMap concurrentHashMap = ((W) ((C0445q) this.f36530c).get(com.bumptech.glide.d.y(key))).f2469a;
                Object lVar = concurrentHashMap.get(types);
                if (lVar == null) {
                    try {
                        objE = (Ab.c) ((Lambda) this.f36529b).invoke(key, types);
                    } catch (Throwable th) {
                        objE = I4.d.e(th);
                    }
                    lVar = new J9.l(objE);
                    Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(types, lVar);
                    if (objPutIfAbsent2 != null) {
                        lVar = objPutIfAbsent2;
                    }
                    break;
                }
                Intrinsics.checkNotNullExpressionValue(lVar, "serializers.getOrPut(typ… { producer() }\n        }");
                return ((J9.l) lVar).f4474a;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(types, "types");
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.f36530c;
                Class clsY = com.bumptech.glide.d.y(key);
                Object w9 = concurrentHashMap2.get(clsY);
                if (w9 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(clsY, (w9 = new W()))) != null) {
                    w9 = objPutIfAbsent;
                }
                ConcurrentHashMap concurrentHashMap3 = ((W) w9).f2469a;
                Object lVar2 = concurrentHashMap3.get(types);
                if (lVar2 == null) {
                    try {
                        objE2 = (Ab.c) ((Lambda) this.f36529b).invoke(key, types);
                    } catch (Throwable th2) {
                        objE2 = I4.d.e(th2);
                    }
                    lVar2 = new J9.l(objE2);
                    Object objPutIfAbsent3 = concurrentHashMap3.putIfAbsent(types, lVar2);
                    if (objPutIfAbsent3 != null) {
                        lVar2 = objPutIfAbsent3;
                    }
                    break;
                }
                Intrinsics.checkNotNullExpressionValue(lVar2, "serializers.getOrPut(typ… { producer() }\n        }");
                return ((J9.l) lVar2).f4474a;
        }
    }

    public ArrayList o(String str) {
        z zVarA = z.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            zVarA.O(1);
        } else {
            zVarA.g(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f36529b;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                arrayList.add(cursorS0.getString(0));
            }
            return arrayList;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    @Override // M.InterfaceC0592z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public M.L0 onApplyWindowInsets(android.view.View r17, M.L0 r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            java.lang.Object r3 = r0.f36530c
            P0.f r3 = (P0.f) r3
            int r4 = r3.f6200a
            java.lang.Object r5 = r0.f36529b
            D2.F r5 = (D2.F) r5
            M.J0 r6 = r2.f5489a
            r7 = 7
            E.d r7 = r6.g(r7)
            r8 = 32
            E.d r6 = r6.g(r8)
            int r8 = r7.f2031b
            java.lang.Object r9 = r5.f1255c
            com.google.android.material.bottomsheet.BottomSheetBehavior r9 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r9
            r9.f20145w = r8
            boolean r8 = R5.k.f(r17)
            int r10 = r17.getPaddingBottom()
            int r11 = r17.getPaddingLeft()
            int r12 = r17.getPaddingRight()
            boolean r13 = r9.f20137o
            if (r13 == 0) goto L42
            int r10 = r18.a()
            r9.f20144v = r10
            int r14 = r3.f6202c
            int r10 = r10 + r14
        L42:
            int r3 = r3.f6201b
            boolean r14 = r9.f20138p
            int r15 = r7.f2030a
            if (r14 == 0) goto L50
            if (r8 == 0) goto L4e
            r11 = r3
            goto L4f
        L4e:
            r11 = r4
        L4f:
            int r11 = r11 + r15
        L50:
            boolean r14 = r9.f20139q
            int r0 = r7.f2032c
            if (r14 == 0) goto L5c
            if (r8 == 0) goto L59
            goto L5a
        L59:
            r4 = r3
        L5a:
            int r12 = r4 + r0
        L5c:
            android.view.ViewGroup$LayoutParams r3 = r17.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            boolean r4 = r9.f20141s
            r8 = 1
            if (r4 == 0) goto L6f
            int r4 = r3.leftMargin
            if (r4 == r15) goto L6f
            r3.leftMargin = r15
            r4 = r8
            goto L70
        L6f:
            r4 = 0
        L70:
            boolean r14 = r9.f20142t
            if (r14 == 0) goto L7b
            int r14 = r3.rightMargin
            if (r14 == r0) goto L7b
            r3.rightMargin = r0
            r4 = r8
        L7b:
            boolean r0 = r9.f20143u
            if (r0 == 0) goto L88
            int r0 = r3.topMargin
            int r7 = r7.f2031b
            if (r0 == r7) goto L88
            r3.topMargin = r7
            goto L89
        L88:
            r8 = r4
        L89:
            if (r8 == 0) goto L8e
            r1.setLayoutParams(r3)
        L8e:
            int r0 = r17.getPaddingTop()
            r1.setPadding(r11, r0, r12, r10)
            boolean r0 = r5.f1254b
            if (r0 == 0) goto L9d
            int r1 = r6.f2033d
            r9.f20135m = r1
        L9d:
            if (r13 != 0) goto La1
            if (r0 == 0) goto La4
        La1:
            r9.P()
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: qc.c.onApplyWindowInsets(android.view.View, M.L0):M.L0");
    }

    public synchronized List p(String str) {
        List arrayList;
        if (!((ArrayList) this.f36529b).contains(str)) {
            ((ArrayList) this.f36529b).add(str);
        }
        arrayList = (List) ((HashMap) this.f36530c).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.f36530c).put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized ArrayList q(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f36529b).iterator();
        while (it.hasNext()) {
            List<S2.d> list = (List) ((HashMap) this.f36530c).get((String) it.next());
            if (list != null) {
                for (S2.d dVar : list) {
                    if ((dVar.f7246a.isAssignableFrom(cls) && cls2.isAssignableFrom(dVar.f7247b)) && !arrayList.contains(dVar.f7247b)) {
                        arrayList.add(dVar.f7247b);
                    }
                }
            }
        }
        return arrayList;
    }

    public String r(B2.e eVar) {
        String str;
        synchronized (((X2.j) this.f36529b)) {
            str = (String) ((X2.j) this.f36529b).a(eVar);
        }
        if (str == null) {
            F2.g gVar = (F2.g) ((com.facebook.applinks.a) this.f36530c).c();
            try {
                eVar.b(gVar.f2919a);
                byte[] bArrDigest = gVar.f2919a.digest();
                char[] cArr = X2.m.f8309b;
                synchronized (cArr) {
                    for (int i7 = 0; i7 < bArrDigest.length; i7++) {
                        byte b8 = bArrDigest[i7];
                        int i9 = i7 * 2;
                        char[] cArr2 = X2.m.f8308a;
                        cArr[i9] = cArr2[(b8 & 255) >>> 4];
                        cArr[i9 + 1] = cArr2[b8 & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                ((com.facebook.applinks.a) this.f36530c).a(gVar);
            }
        }
        synchronized (((X2.j) this.f36529b)) {
            ((X2.j) this.f36529b).d(eVar, str);
        }
        return str;
    }

    @Override // K2.o
    public void s(E2.a aVar, Bitmap bitmap) throws IOException {
        IOException iOException = ((X2.e) this.f36530c).f8293b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            aVar.c(bitmap);
            throw iOException;
        }
    }

    public void t(E2.h hVar, Object obj) {
        HashMap map = (HashMap) this.f36530c;
        E2.c cVar = (E2.c) map.get(hVar);
        if (cVar == null) {
            cVar = new E2.c(hVar);
            cVar.f2094d = cVar;
            E2.c cVar2 = (E2.c) this.f36529b;
            cVar.f2094d = cVar2.f2094d;
            cVar.f2093c = cVar2;
            cVar2.f2094d = cVar;
            cVar.f2094d.f2093c = cVar;
            map.put(hVar, cVar);
        } else {
            hVar.offer();
        }
        if (cVar.f2092b == null) {
            cVar.f2092b = new ArrayList();
        }
        cVar.f2092b.add(obj);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) throws Throwable {
        FileWriter fileWriter;
        JSONObject jSONObject = (JSONObject) ((w6.e) this.f36529b).f38557c.f38547a.submit(new D6.d(this, 0)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            D6.e eVar = (D6.e) this.f36530c;
            D6.c cVarT = ((A4.i) eVar.f1490c).t(jSONObject);
            long j = cVarT.f1482c;
            D6.a aVar = (D6.a) eVar.f1492e;
            aVar.getClass();
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter(aVar.f1477a);
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th) {
                th = th;
                v6.g.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            try {
                try {
                    fileWriter.write(jSONObject.toString());
                    fileWriter.flush();
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    v6.g.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
            }
            v6.g.b(fileWriter, "Failed to close settings writer.");
            D6.e.m("Loaded settings: ", jSONObject);
            String str = ((D6.g) eVar.f1489b).f1502f;
            SharedPreferences.Editor editorEdit = ((Context) eVar.f1488a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            ((AtomicReference) eVar.f1495h).set(cVarT);
            ((TaskCompletionSource) ((AtomicReference) eVar.f1496i).get()).trySetResult(cVarT);
        }
        return Tasks.forResult(null);
    }

    public String toString() {
        switch (this.f36528a) {
            case 0:
                return ((X) this.f36529b).toString();
            case 7:
                StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
                E2.c cVar = (E2.c) this.f36529b;
                E2.c cVar2 = cVar.f2093c;
                boolean z3 = false;
                while (!cVar2.equals(cVar)) {
                    sb2.append('{');
                    sb2.append(cVar2.f2091a);
                    sb2.append(':');
                    ArrayList arrayList = cVar2.f2092b;
                    sb2.append(arrayList != null ? arrayList.size() : 0);
                    sb2.append("}, ");
                    cVar2 = cVar2.f2093c;
                    z3 = true;
                }
                if (z3) {
                    sb2.delete(sb2.length() - 2, sb2.length());
                }
                sb2.append(" )");
                return sb2.toString();
            case 16:
                return "Bounds{lower=" + ((E.d) this.f36529b) + " upper=" + ((E.d) this.f36530c) + "}";
            default:
                return super.toString();
        }
    }

    public void u() {
        try {
            ((FileLock) this.f36530c).release();
            ((FileChannel) this.f36529b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public Object v() {
        E2.c cVar = (E2.c) this.f36529b;
        E2.c cVar2 = cVar.f2094d;
        while (true) {
            if (cVar2.equals(cVar)) {
                return null;
            }
            ArrayList arrayList = cVar2.f2092b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? cVar2.f2092b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            E2.c cVar3 = cVar2.f2094d;
            cVar3.f2093c = cVar2.f2093c;
            cVar2.f2093c.f2094d = cVar3;
            HashMap map = (HashMap) this.f36530c;
            E2.h hVar = cVar2.f2091a;
            map.remove(hVar);
            hVar.offer();
            cVar2 = cVar2.f2094d;
        }
    }

    public Na.g w(AbstractC0685y type, C0381d value, Fa.f nameResolver) {
        Na.g eVar;
        Intrinsics.checkNotNullParameter(type, "expectedType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        boolean zR = AbstractC4549a.r(Fa.e.f3049N, value.f1812m, "get(...)");
        EnumC0380c enumC0380c = value.f1804c;
        switch (enumC0380c == null ? -1 : AbstractC0631c.f7984a[enumC0380c.ordinal()]) {
            case 1:
                byte b8 = (byte) value.f1805d;
                return zR ? new y(b8) : new Na.d(b8);
            case 2:
                eVar = new Na.e(Character.valueOf((char) value.f1805d));
                break;
            case 3:
                short s3 = (short) value.f1805d;
                return zR ? new y(s3) : new Na.v(s3);
            case 4:
                int i7 = (int) value.f1805d;
                return zR ? new y(i7) : new Na.k(i7);
            case 5:
                long j = value.f1805d;
                return zR ? new y(j) : new Na.t(j);
            case 6:
                eVar = new Na.c(value.f1806e);
                break;
            case 7:
                eVar = new Na.c(value.f1807f);
                break;
            case 8:
                eVar = new Na.c(Boolean.valueOf(value.f1805d != 0));
                break;
            case 9:
                eVar = new Na.w(nameResolver.getString(value.f1808g));
                break;
            case 10:
                eVar = new Na.s(com.bumptech.glide.e.o(nameResolver, value.f1809h), value.f1811l);
                break;
            case 11:
                eVar = new Na.i(com.bumptech.glide.e.o(nameResolver, value.f1809h), com.bumptech.glide.e.q(nameResolver, value.f1810i));
                break;
            case 12:
                C0384g c0384g = value.j;
                Intrinsics.checkNotNullExpressionValue(c0384g, "getAnnotation(...)");
                C3856c value2 = f(c0384g, nameResolver);
                Intrinsics.checkNotNullParameter(value2, "value");
                eVar = new Na.a((Object) value2);
                break;
            case 13:
                List list = value.k;
                Intrinsics.checkNotNullExpressionValue(list, "getArrayElementList(...)");
                List<C0381d> list2 = list;
                ArrayList value3 = new ArrayList(q.k0(list2, 10));
                for (C0381d c0381d : list2) {
                    Za.B bE = ((InterfaceC3787B) this.f36529b).c().e();
                    Intrinsics.checkNotNullExpressionValue(bE, "getAnyType(...)");
                    Intrinsics.checkNotNull(c0381d);
                    value3.add(w(bE, c0381d, nameResolver));
                }
                Intrinsics.checkNotNullParameter(value3, "value");
                Intrinsics.checkNotNullParameter(type, "type");
                return new Na.x(value3, type);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f1804c + " (expected " + type + ')').toString());
        }
        return eVar;
    }

    public void x(C8.a aVar) {
        ((MutableLiveData) this.f36529b).postValue(aVar);
        boolean z3 = aVar instanceof androidx.work.v;
        c2.k kVar = (c2.k) this.f36530c;
        if (z3) {
            kVar.i((androidx.work.v) aVar);
        } else if (aVar instanceof androidx.work.t) {
            kVar.j(((androidx.work.t) aVar).f10433b);
        }
    }

    public h y(Ia.f name, String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        String name2 = name.b();
        Intrinsics.checkNotNullExpressionValue(name2, "asString(...)");
        Intrinsics.checkNotNullParameter(name2, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new h(this, new Ba.q(AbstractC3879d.m(name2, desc)));
    }

    public void z(int i7, A0.x xVar) throws IOException {
        while (true) {
            Map.Entry entry = (Map.Entry) this.f36530c;
            if (entry == null || ((C0505l) entry.getKey()).f4556a >= i7) {
                return;
            }
            C0505l c0505l = (C0505l) ((Map.Entry) this.f36530c).getKey();
            Object value = ((Map.Entry) this.f36530c).getValue();
            C0501h c0501h = C0501h.f4549c;
            O o9 = c0505l.f4557b;
            boolean z3 = c0505l.f4558c;
            int i9 = c0505l.f4556a;
            if (z3) {
                for (Object obj : (List) value) {
                    if (o9 == O.f4521e) {
                        xVar.D(i9, 3);
                        ((AbstractC0495b) obj).d(xVar);
                        xVar.D(i9, 4);
                    } else {
                        xVar.D(i9, o9.f4526b);
                        C0501h.k(xVar, o9, obj);
                    }
                }
            } else if (o9 == O.f4521e) {
                xVar.D(i9, 3);
                ((AbstractC0495b) value).d(xVar);
                xVar.D(i9, 4);
            } else {
                xVar.D(i9, o9.f4526b);
                C0501h.k(xVar, o9, value);
            }
            Iterator it = (Iterator) this.f36529b;
            if (it.hasNext()) {
                this.f36530c = (Map.Entry) it.next();
            } else {
                this.f36530c = null;
            }
        }
    }

    public c(byte b8, int i7) {
        this.f36528a = i7;
        switch (i7) {
            case 11:
                break;
            case 12:
                this.f36529b = new X2.j(1000L);
                this.f36530c = Y2.d.a(10, new Z5.e(6));
                break;
            case 21:
                this.f36529b = new MutableLiveData();
                this.f36530c = new c2.k();
                x(w.f10435g8);
                break;
            case 22:
                this.f36529b = new ArrayList();
                this.f36530c = new HashMap();
                break;
            case 23:
                G g10 = new G(3);
                this.f36529b = g10;
                this.f36530c = new A4.i(g10, 27);
                break;
            default:
                this.f36529b = new E2.c(null);
                this.f36530c = new HashMap();
                break;
        }
    }

    public c(WorkDatabase_Impl database, int i7) {
        this.f36528a = i7;
        switch (i7) {
            case 29:
                this.f36529b = database;
                Intrinsics.checkNotNullParameter(database, "database");
                this.f36530c = new C0697b(database, 3);
                break;
            default:
                this.f36529b = database;
                Intrinsics.checkNotNullParameter(database, "database");
                this.f36530c = new C0697b(database, 0);
                break;
        }
    }

    public c(Object obj) {
        this.f36528a = 27;
        this.f36530c = obj;
        this.f36529b = Thread.currentThread();
    }

    public c(Ba.f deserializedDescriptorResolver, C4227c kotlinClassFinder) {
        this.f36528a = 3;
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f36529b = kotlinClassFinder;
        this.f36530c = deserializedDescriptorResolver;
    }

    public c(E6.a[] aVarArr) {
        this.f36528a = 8;
        this.f36529b = aVarArr;
        this.f36530c = new Rb.c(5);
    }

    public c(C1.v database) {
        this.f36528a = 4;
        Intrinsics.checkNotNullParameter(database, "database");
        this.f36529b = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f36530c = setNewSetFromMap;
    }

    public c(InterfaceC3787B module, h notFoundClasses) {
        this.f36528a = 24;
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f36529b = module;
        this.f36530c = notFoundClasses;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(int i7, p compute) {
        this.f36528a = i7;
        switch (i7) {
            case 10:
                Intrinsics.checkNotNullParameter(compute, "compute");
                this.f36529b = (Lambda) compute;
                this.f36530c = new ConcurrentHashMap();
                break;
            default:
                Intrinsics.checkNotNullParameter(compute, "compute");
                this.f36529b = (Lambda) compute;
                this.f36530c = new C0445q();
                break;
        }
    }

    public c(int i7) {
        this.f36528a = 13;
        J0.b bVar = new J0.b(i7, 0);
        J0.b bVar2 = new J0.b(i7, 1);
        this.f36529b = bVar;
        this.f36530c = bVar2;
    }

    public c(Ba.d dVar, HashMap map, HashMap map2) {
        this.f36528a = 2;
        this.f36529b = dVar;
        this.f36530c = map;
    }

    public c(D6.e eVar, w6.e eVar2) {
        this.f36528a = 6;
        this.f36530c = eVar;
        this.f36529b = eVar2;
    }

    public c(s sVar, String className) {
        this.f36528a = 1;
        Intrinsics.checkNotNullParameter(className, "className");
        this.f36530c = sVar;
        this.f36529b = className;
    }

    public c(ArrayList arrayList, ArrayList arrayList2) {
        this.f36528a = 5;
        int size = arrayList.size();
        this.f36529b = new int[size];
        this.f36530c = new float[size];
        for (int i7 = 0; i7 < size; i7++) {
            ((int[]) this.f36529b)[i7] = ((Integer) arrayList.get(i7)).intValue();
            ((float[]) this.f36530c)[i7] = ((Float) arrayList2.get(i7)).floatValue();
        }
    }

    public c(int i7, int i9) {
        this.f36528a = 5;
        this.f36529b = new int[]{i7, i9};
        this.f36530c = new float[]{0.0f, 1.0f};
    }

    public c(int i7, int i9, int i10) {
        this.f36528a = 5;
        this.f36529b = new int[]{i7, i9, i10};
        this.f36530c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public c(AbstractC0504k abstractC0504k) {
        this.f36528a = 14;
        C0501h c0501h = abstractC0504k.f4555a;
        c0501h.getClass();
        Iterator it = ((Ja.G) c0501h.f4550a.entrySet()).iterator();
        this.f36529b = it;
        if (it.hasNext()) {
            this.f36530c = (Map.Entry) it.next();
        }
    }
}
