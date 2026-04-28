package com.bumptech.glide;

import Da.EnumC0386i;
import K9.AbstractC0528l;
import K9.q;
import Sa.o;
import Va.v;
import Za.AbstractC0685y;
import Za.O;
import ab.C0715e;
import ab.C0716f;
import ab.C0723m;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.view.LifecycleOwner;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.model.ShapeViewModel;
import com.facebook.C;
import com.facebook.E;
import com.facebook.F;
import com.facebook.H;
import com.facebook.internal.L;
import com.facebook.p;
import com.facebook.t;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.layout.ShapeRadioGroup;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.hjq.shape.view.ShapeButton;
import com.hjq.shape.view.ShapeCheckBox;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeRadioButton;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dc.C3337h;
import dc.D;
import dc.J;
import ea.v0;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;
import la.InterfaceC3861h;
import mb.u;
import na.C4061Q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import pa.C4226b;
import pa.C4227c;
import w1.AbstractC4549a;
import xa.C4608C;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final String b(String str) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static r3.f c(int i7, RecyclerView.LayoutManager layoutManager, boolean z3) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int i9 = i7 + 1;
        int itemCount = layoutManager.getItemCount();
        r3.f fVar = new r3.f();
        fVar.f36907a = false;
        fVar.f36908b = false;
        fVar.f36909c = false;
        fVar.f36910d = false;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            View viewFindViewByPosition = layoutManager.findViewByPosition(i7);
            if (viewFindViewByPosition != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                }
                int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() + 1;
                if (staggeredGridLayoutManager.getOrientation() == 1) {
                    fVar.f36907a = spanIndex == 1;
                    fVar.f36909c = spanIndex == spanCount;
                    fVar.f36908b = !z3 ? i9 > spanCount : i9 <= itemCount - spanCount;
                    if (!z3 ? i9 > itemCount - spanCount : i9 <= spanCount) {
                        z = true;
                    }
                    fVar.f36910d = z;
                } else {
                    fVar.f36907a = i9 <= spanCount;
                    fVar.f36909c = i9 > itemCount - spanCount;
                    fVar.f36908b = !z3 ? spanIndex != 1 : spanIndex != spanCount;
                    if (!z3 ? spanIndex == spanCount : spanIndex == 1) {
                        z = true;
                    }
                    fVar.f36910d = z;
                }
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            int spanCount2 = gridLayoutManager.getSpanCount();
            int spanGroupIndex = spanSizeLookup.getSpanGroupIndex(i7, spanCount2);
            int spanGroupIndex2 = spanSizeLookup.getSpanGroupIndex(itemCount - 1, spanCount2);
            int spanIndex2 = spanSizeLookup.getSpanIndex(i7, spanCount2) + 1;
            int spanSize = spanSizeLookup.getSpanSize(i7);
            if (gridLayoutManager.getOrientation() == 1) {
                fVar.f36907a = spanIndex2 == 1;
                fVar.f36909c = (spanIndex2 + spanSize) - 1 == spanCount2;
                fVar.f36908b = !z3 ? i9 > spanCount2 || spanGroupIndex != spanSizeLookup.getSpanGroupIndex(i7 + (-1), spanCount2) : spanGroupIndex != spanGroupIndex2;
                if (!z3 ? spanGroupIndex == spanGroupIndex2 : !(i9 > spanCount2 || spanGroupIndex != spanSizeLookup.getSpanGroupIndex(i7 - 1, spanCount2))) {
                    z = true;
                }
                fVar.f36910d = z;
            } else {
                fVar.f36907a = spanGroupIndex == 0;
                fVar.f36909c = spanGroupIndex == spanGroupIndex2;
                fVar.f36908b = !z3 ? spanIndex2 != 1 : (spanIndex2 + spanSize) - 1 != spanCount2;
                if (!z3 ? (spanIndex2 + spanSize) - 1 == spanCount2 : spanIndex2 == 1) {
                    z = true;
                }
                fVar.f36910d = z;
            }
        } else if (layoutManager instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() == 1) {
                fVar.f36907a = true;
                fVar.f36909c = true;
                fVar.f36908b = !z3 ? i9 != 1 : i9 != itemCount;
                if (!z3 ? i9 == itemCount : i9 == 1) {
                    z = true;
                }
                fVar.f36910d = z;
            } else {
                fVar.f36907a = i9 == 1;
                fVar.f36909c = i9 == itemCount;
                fVar.f36908b = true;
                fVar.f36910d = true;
            }
        }
        return fVar;
    }

    public static ArrayList d(AbstractList requests, HttpURLConnection httpURLConnection, p pVar) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        ArrayList arrayList = new ArrayList(q.k0(requests, 10));
        Iterator it = requests.iterator();
        while (it.hasNext()) {
            arrayList.add(new F((C) it.next(), httpURLConnection, new t(pVar)));
        }
        return arrayList;
    }

    public static void e(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
            if (jSONObjectOptJSONObject != null) {
                String k = jSONObjectOptJSONObject.optString("k");
                String v10 = jSONObjectOptJSONObject.optString(com.kuaishou.weapon.p0.t.f21486c);
                Intrinsics.checkNotNullExpressionValue(k, "k");
                if (k.length() != 0) {
                    CopyOnWriteArraySet copyOnWriteArraySetA = H4.d.a();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    List listD0 = u.d0(k, new String[]{","}, 0, 6);
                    Intrinsics.checkNotNullExpressionValue(v10, "v");
                    copyOnWriteArraySetA.add(new H4.d(key, v10, listD0));
                }
            }
        }
    }

    public static final ArrayList f(List newValueParameterTypes, Collection oldValueParameters, InterfaceC3827v newOwner) {
        Intrinsics.checkNotNullParameter(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.checkNotNullParameter(oldValueParameters, "oldValueParameters");
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        ArrayList<J9.j> arrayListI1 = K9.t.i1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(q.k0(arrayListI1, 10));
        for (J9.j jVar : arrayListI1) {
            AbstractC0685y abstractC0685y = (AbstractC0685y) jVar.f4471a;
            C4061Q c4061q = (C4061Q) jVar.f4472b;
            int i7 = c4061q.f35088f;
            InterfaceC3861h annotations = c4061q.getAnnotations();
            Ia.f name = c4061q.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zG0 = c4061q.G0();
            AbstractC0685y abstractC0685yF = c4061q.j != null ? Pa.e.j(newOwner).c().f(abstractC0685y) : null;
            InterfaceC3803S source = c4061q.getSource();
            Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
            arrayList.add(new C4061Q(newOwner, null, i7, annotations, name, abstractC0685y, zG0, c4061q.f35090h, c4061q.f35091i, abstractC0685yF, source));
        }
        return arrayList;
    }

    public static O g(boolean z3, boolean z7, C0723m c0723m, C0715e c0715e, C0716f c0716f, int i7) {
        if ((i7 & 2) != 0) {
            z7 = true;
        }
        boolean z10 = z7;
        if ((i7 & 4) != 0) {
            c0723m = C0723m.f9156a;
        }
        C0723m typeSystemContext = c0723m;
        if ((i7 & 8) != 0) {
            c0715e = C0715e.f9137a;
        }
        C0715e kotlinTypePreparator = c0715e;
        if ((i7 & 16) != 0) {
            c0716f = C0716f.f9138a;
        }
        C0716f kotlinTypeRefiner = c0716f;
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new O(z3, z10, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.F h(com.facebook.C r22, java.net.HttpURLConnection r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.h(com.facebook.C, java.net.HttpURLConnection, java.lang.Object, java.lang.Object):com.facebook.F");
    }

    public static ArrayList i(InputStream inputStream, HttpURLConnection httpURLConnection, E requests) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(requests, "requests");
        String responseString = L.L(inputStream);
        B8.c cVar = com.facebook.internal.E.f19623c;
        B8.c.p(H.f19425c, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(responseString.length()), responseString);
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        Intrinsics.checkNotNullParameter(requests, "requests");
        Object resultObject = new JSONTokener(responseString).nextValue();
        Intrinsics.checkNotNullExpressionValue(resultObject, "resultObject");
        int size = requests.f19412c.size();
        ArrayList arrayList = new ArrayList(size);
        int i7 = 0;
        if (size == 1) {
            C c5 = (C) requests.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TtmlNode.TAG_BODY, resultObject);
                jSONObject.put(Module.ResponseKey.Code, httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e2) {
                arrayList.add(new F(c5, httpURLConnection, new t(e2)));
                obj = resultObject;
            } catch (JSONException e10) {
                arrayList.add(new F(c5, httpURLConnection, new t(e10)));
                obj = resultObject;
            }
        } else {
            obj = resultObject;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2.length() == size) {
                int length = jSONArray2.length();
                if (length > 0) {
                    while (true) {
                        int i9 = i7 + 1;
                        C c8 = (C) requests.get(i7);
                        try {
                            Object obj2 = ((JSONArray) obj).get(i7);
                            Intrinsics.checkNotNullExpressionValue(obj2, "obj");
                            arrayList.add(h(c8, httpURLConnection, obj2, resultObject));
                        } catch (p e11) {
                            arrayList.add(new F(c8, httpURLConnection, new t(e11)));
                        } catch (JSONException e12) {
                            arrayList.add(new F(c8, httpURLConnection, new t(e12)));
                        }
                        if (i9 >= length) {
                            break;
                        }
                        i7 = i9;
                    }
                }
                B8.c cVar2 = com.facebook.internal.E.f19623c;
                B8.c.p(H.f19423a, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.f19411b, Integer.valueOf(responseString.length()), arrayList);
                return arrayList;
            }
        }
        throw new p("Unexpected number of results");
    }

    public static int j(float f5, int i7, int i9) {
        return ((((i7 >> 24) & 255) + ((int) ((((i9 >> 24) & 255) - r0) * f5))) << 24) | ((((i7 >> 16) & 255) + ((int) ((((i9 >> 16) & 255) - r1) * f5))) << 16) | ((((i7 >> 8) & 255) + ((int) ((((i9 >> 8) & 255) - r2) * f5))) << 8) | ((i7 & 255) + ((int) (f5 * ((i9 & 255) - r7))));
    }

    public static InterfaceC3855b k(InterfaceC3861h interfaceC3861h, Ia.c fqName) {
        Object next;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = interfaceC3861h.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((InterfaceC3855b) next).b(), fqName)) {
                break;
            }
        }
        return (InterfaceC3855b) next;
    }

    public static View l(int i7, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View viewFindViewById = viewGroup.getChildAt(i9).findViewById(i7);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final int m(Cursor c5, String name) {
        String strZ0;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        int columnIndex = c5.getColumnIndex(name);
        if (columnIndex < 0) {
            columnIndex = c5.getColumnIndex("`" + name + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = c5.getColumnNames();
            Intrinsics.checkNotNullExpressionValue(columnNames, "c.columnNames");
            strZ0 = AbstractC0528l.z0(columnNames, null, null, null, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strZ0 = "unknown";
        }
        throw new IllegalArgumentException(AbstractC4549a.h("column '", name, "' does not exist. Available columns: ", strZ0));
    }

    public static final C4608C n(InterfaceC3811f interfaceC3811f) {
        InterfaceC3811f interfaceC3811f2;
        InterfaceC3814i interfaceC3814iD;
        Intrinsics.checkNotNullParameter(interfaceC3811f, "<this>");
        int i7 = Pa.e.f6396a;
        Intrinsics.checkNotNullParameter(interfaceC3811f, "<this>");
        Iterator it = interfaceC3811f.f().h0().e().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC3811f2 = null;
                break;
            }
            AbstractC0685y abstractC0685y = (AbstractC0685y) it.next();
            if (!ha.i.x(abstractC0685y)) {
                interfaceC3814iD = abstractC0685y.h0().d();
                int i9 = La.e.f5410a;
                if (La.e.n(interfaceC3814iD, EnumC3812g.f34002a) || La.e.n(interfaceC3814iD, EnumC3812g.f34004c)) {
                    break;
                }
            }
        }
        Intrinsics.checkNotNull(interfaceC3814iD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        interfaceC3811f2 = (InterfaceC3811f) interfaceC3814iD;
        if (interfaceC3811f2 == null) {
            return null;
        }
        o oVarX = interfaceC3811f2.X();
        C4608C c4608c = oVarX instanceof C4608C ? (C4608C) oVarX : null;
        return c4608c == null ? n(interfaceC3811f2) : c4608c;
    }

    public static C4226b o(C1.E container, boolean z3, boolean z7, Boolean bool, boolean z10, C4227c kotlinClassFinder, Ha.f jvmMetadataVersion) {
        Va.u uVar;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        EnumC0386i enumC0386i = EnumC0386i.INTERFACE;
        if (z3) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof Va.u) {
                Va.u uVar2 = (Va.u) container;
                if (uVar2.f8049h == enumC0386i) {
                    Ia.f fVarE = Ia.f.e("DefaultImpls");
                    Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
                    return com.facebook.appevents.g.n(kotlinClassFinder, uVar2.f8048g.d(fVarE), jvmMetadataVersion);
                }
            }
            if (bool.booleanValue() && (container instanceof v)) {
                InterfaceC3803S interfaceC3803S = (InterfaceC3803S) container.f742d;
                Ba.h hVar = interfaceC3803S instanceof Ba.h ? (Ba.h) interfaceC3803S : null;
                Qa.b bVar = hVar != null ? hVar.f610c : null;
                if (bVar != null) {
                    String strD = bVar.d();
                    Intrinsics.checkNotNullExpressionValue(strD, "getInternalName(...)");
                    Ia.c topLevelFqName = new Ia.c(u.Z(strD, '/', '.'));
                    Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
                    Ia.c cVarE = topLevelFqName.e();
                    return com.facebook.appevents.g.n(kotlinClassFinder, new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), jvmMetadataVersion);
                }
            }
        }
        if (z7 && (container instanceof Va.u)) {
            Va.u uVar3 = (Va.u) container;
            if (uVar3.f8049h == EnumC0386i.COMPANION_OBJECT && (uVar = uVar3.f8047f) != null) {
                EnumC0386i enumC0386i2 = EnumC0386i.CLASS;
                EnumC0386i enumC0386i3 = uVar.f8049h;
                if (enumC0386i3 == enumC0386i2 || enumC0386i3 == EnumC0386i.ENUM_CLASS || (z10 && (enumC0386i3 == enumC0386i || enumC0386i3 == EnumC0386i.ANNOTATION_CLASS))) {
                    InterfaceC3803S interfaceC3803S2 = (InterfaceC3803S) uVar.f742d;
                    Ba.p pVar = interfaceC3803S2 instanceof Ba.p ? (Ba.p) interfaceC3803S2 : null;
                    if (pVar != null) {
                        return pVar.f624b;
                    }
                    return null;
                }
            }
        }
        if (container instanceof v) {
            InterfaceC3803S interfaceC3803S3 = (InterfaceC3803S) container.f742d;
            if (interfaceC3803S3 instanceof Ba.h) {
                Intrinsics.checkNotNull(interfaceC3803S3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                Ba.h hVar2 = (Ba.h) interfaceC3803S3;
                C4226b c4226b = hVar2.f611d;
                return c4226b == null ? com.facebook.appevents.g.n(kotlinClassFinder, hVar2.b(), jvmMetadataVersion) : c4226b;
            }
        }
        return null;
    }

    public static boolean p(InterfaceC3861h interfaceC3861h, Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return interfaceC3861h.d(fqName) != null;
    }

    public static final boolean q(int i7, String str) {
        char cCharAt = str.charAt(i7);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static v0 r(InterfaceC3809d interfaceC3809d, W9.a aVar) {
        if (aVar != null) {
            return new v0(interfaceC3809d, aVar);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }

    public static final LifecycleOwner s(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            return fragment.getViewLifecycleOwner();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.content.Intent t(o3.p r8, android.app.Activity r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.t(o3.p, android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.lang.String):android.content.Intent");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object u(o3.p r5, android.app.Activity r6, java.lang.String r7, java.lang.String r8, P9.c r9) {
        /*
            boolean r0 = r9 instanceof o3.q
            if (r0 == 0) goto L13
            r0 = r9
            o3.q r0 = (o3.q) r0
            int r1 = r0.f35412e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35412e = r1
            goto L18
        L13:
            o3.q r0 = new o3.q
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f35411d
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f35412e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.String r8 = r0.f35410c
            java.lang.String r7 = r0.f35409b
            android.app.Activity r6 = r0.f35408a
            I4.d.u(r9)
            goto L4f
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            I4.d.u(r9)
            vb.e r9 = ob.M.f35587a
            o3.r r2 = new o3.r
            r2.<init>(r5, r6, r3)
            r0.f35408a = r6
            r0.f35409b = r7
            r0.f35410c = r8
            r0.f35412e = r4
            java.lang.Object r9 = ob.AbstractC4133C.G(r9, r2, r0)
            if (r9 != r1) goto L4f
            return r1
        L4f:
            java.lang.String r9 = (java.lang.String) r9
            r6.getClass()
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r0 = "android.intent.action.SEND"
            android.content.Intent r5 = r5.setAction(r0)
            java.lang.String r1 = "androidx.core.app.EXTRA_CALLING_PACKAGE"
            java.lang.String r2 = r6.getPackageName()
            r5.putExtra(r1, r2)
            java.lang.String r1 = "android.support.v4.app.EXTRA_CALLING_PACKAGE"
            java.lang.String r2 = r6.getPackageName()
            r5.putExtra(r1, r2)
            r1 = 524288(0x80000, float:7.34684E-40)
            r5.addFlags(r1)
        L76:
            boolean r1 = r6 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L88
            boolean r1 = r6 instanceof android.app.Activity
            if (r1 == 0) goto L81
            android.app.Activity r6 = (android.app.Activity) r6
            goto L89
        L81:
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            android.content.Context r6 = r6.getBaseContext()
            goto L76
        L88:
            r6 = r3
        L89:
            if (r6 == 0) goto L99
            android.content.ComponentName r6 = r6.getComponentName()
            java.lang.String r1 = "androidx.core.app.EXTRA_CALLING_ACTIVITY"
            r5.putExtra(r1, r6)
            java.lang.String r1 = "android.support.v4.app.EXTRA_CALLING_ACTIVITY"
            r5.putExtra(r1, r6)
        L99:
            java.lang.String r6 = "text/plain"
            r5.setType(r6)
            java.lang.String r6 = "android.intent.extra.SUBJECT"
            r5.putExtra(r6, r8)
            java.lang.String r6 = "android.intent.extra.TEXT"
            r5.putExtra(r6, r9)
            r5.setAction(r0)
            java.lang.String r6 = "android.intent.extra.STREAM"
            r5.removeExtra(r6)
            r5.setClipData(r3)
            int r6 = r5.getFlags()
            r6 = r6 & (-2)
            r5.setFlags(r6)
            android.content.Intent r5 = android.content.Intent.createChooser(r5, r7)
            java.lang.String r6 = "createChooserIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.u(o3.p, android.app.Activity, java.lang.String, java.lang.String, P9.c):java.lang.Object");
    }

    public static final String v(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String w(o3.p pVar, Context context) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        D d9 = U8.b.d(pVar.a(context));
        try {
            J j = d9.f31184a;
            C3337h c3337h = d9.f31185b;
            c3337h.B(j);
            String strY = c3337h.y();
            u0.e(d9, null);
            return strY;
        } finally {
        }
    }

    public static final void x(View view, ShapeViewModel shapeViewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (shapeViewModel == null) {
            return;
        }
        ShapeDrawableBuilder shapeDrawableBuilder = view instanceof ShapeConstraintLayout ? ((ShapeConstraintLayout) view).getShapeDrawableBuilder() : view instanceof ShapeFrameLayout ? ((ShapeFrameLayout) view).getShapeDrawableBuilder() : view instanceof ShapeLinearLayout ? ((ShapeLinearLayout) view).getShapeDrawableBuilder() : view instanceof ShapeRadioGroup ? ((ShapeRadioGroup) view).getShapeDrawableBuilder() : view instanceof ShapeRecyclerView ? ((ShapeRecyclerView) view).getShapeDrawableBuilder() : view instanceof ShapeRelativeLayout ? ((ShapeRelativeLayout) view).getShapeDrawableBuilder() : view instanceof ShapeButton ? ((ShapeButton) view).getShapeDrawableBuilder() : view instanceof ShapeCheckBox ? ((ShapeCheckBox) view).getShapeDrawableBuilder() : view instanceof ShapeEditText ? ((ShapeEditText) view).getShapeDrawableBuilder() : view instanceof ShapeRadioButton ? ((ShapeRadioButton) view).getShapeDrawableBuilder() : view instanceof ShapeTextView ? ((ShapeTextView) view).getShapeDrawableBuilder() : view instanceof ShapeView ? ((ShapeView) view).getShapeDrawableBuilder() : null;
        if (shapeDrawableBuilder != null) {
            Integer solidColor = shapeViewModel.getSolidColor();
            if (solidColor != null) {
                shapeDrawableBuilder.setSolidColor(solidColor.intValue());
            }
            if (shapeViewModel.getStartColor() != null && shapeViewModel.getEndColor() != null) {
                Integer startColor = shapeViewModel.getStartColor();
                Intrinsics.checkNotNull(startColor);
                int iIntValue = startColor.intValue();
                Integer endColor = shapeViewModel.getEndColor();
                Intrinsics.checkNotNull(endColor);
                shapeDrawableBuilder.setSolidGradientColors(iIntValue, endColor.intValue());
            }
            Integer strokeColor = shapeViewModel.getStrokeColor();
            if (strokeColor != null) {
                shapeDrawableBuilder.setStrokeColor(strokeColor.intValue());
            }
            Integer strokeWidth = shapeViewModel.getStrokeWidth();
            if (strokeWidth != null) {
                shapeDrawableBuilder.setStrokeWidth(strokeWidth.intValue());
            }
            shapeDrawableBuilder.intoBackground();
        }
    }

    public static final void y(View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ShapeDrawableBuilder shapeDrawableBuilder = view instanceof ShapeConstraintLayout ? ((ShapeConstraintLayout) view).getShapeDrawableBuilder() : view instanceof ShapeFrameLayout ? ((ShapeFrameLayout) view).getShapeDrawableBuilder() : view instanceof ShapeLinearLayout ? ((ShapeLinearLayout) view).getShapeDrawableBuilder() : view instanceof ShapeRadioGroup ? ((ShapeRadioGroup) view).getShapeDrawableBuilder() : view instanceof ShapeRecyclerView ? ((ShapeRecyclerView) view).getShapeDrawableBuilder() : view instanceof ShapeRelativeLayout ? ((ShapeRelativeLayout) view).getShapeDrawableBuilder() : view instanceof ShapeButton ? ((ShapeButton) view).getShapeDrawableBuilder() : view instanceof ShapeCheckBox ? ((ShapeCheckBox) view).getShapeDrawableBuilder() : view instanceof ShapeEditText ? ((ShapeEditText) view).getShapeDrawableBuilder() : view instanceof ShapeRadioButton ? ((ShapeRadioButton) view).getShapeDrawableBuilder() : view instanceof ShapeTextView ? ((ShapeTextView) view).getShapeDrawableBuilder() : view instanceof ShapeView ? ((ShapeView) view).getShapeDrawableBuilder() : null;
        if (shapeDrawableBuilder != null) {
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                shapeDrawableBuilder.setSolidGradientColors(Color.parseColor(str), Color.parseColor(str2));
            }
            shapeDrawableBuilder.intoBackground();
        }
    }
}
