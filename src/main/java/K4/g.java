package K4;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.internal.L;
import com.facebook.v;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f4702a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakReference f4703b = new WeakReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f4704c;

    public static final ArrayList a(View view) {
        int childCount;
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if ((view instanceof ViewGroup) && (childCount = ((ViewGroup) view).getChildCount()) > 0) {
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    arrayList.add(((ViewGroup) view).getChildAt(i7));
                    if (i9 >= childCount) {
                        break;
                    }
                    i7 = i9;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0050 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:16:0x0027, B:19:0x0030, B:28:0x0047, B:33:0x0050, B:41:0x0060, B:39:0x005b, B:26:0x0041, B:23:0x003b), top: B:84:0x0027, outer: #2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0060 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:16:0x0027, B:19:0x0030, B:28:0x0047, B:33:0x0050, B:41:0x0060, B:39:0x005b, B:26:0x0041, B:23:0x003b), top: B:84:0x0027, outer: #2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0088 A[PHI: r3
  0x0088: PHI (r3v15 int) = (r3v14 int), (r3v16 int) binds: [B:48:0x0074, B:53:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int b(android.view.View r8) {
        /*
            java.lang.Class<K4.g> r0 = K4.g.class
            boolean r1 = Y4.a.b(r0)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.lang.String r1 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)     // Catch: java.lang.Throwable -> L8a
            boolean r1 = r8 instanceof android.widget.ImageView     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L15
            r1 = 2
            goto L16
        L15:
            r1 = r2
        L16:
            boolean r3 = r8.isClickable()     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto L1e
            r1 = r1 | 32
        L1e:
            boolean r3 = Y4.a.b(r0)     // Catch: java.lang.Throwable -> L8a
            K4.g r4 = K4.g.f4702a
            if (r3 == 0) goto L27
            goto L6c
        L27:
            android.view.ViewParent r3 = r8.getParent()     // Catch: java.lang.Throwable -> L4e
            boolean r5 = r3 instanceof android.widget.AdapterView     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L30
            goto L66
        L30:
            java.lang.String r5 = "android.support.v4.view.NestedScrollingChild"
            boolean r6 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L4e
            r7 = 0
            if (r6 == 0) goto L3b
        L39:
            r5 = r7
            goto L45
        L3b:
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.ClassNotFoundException -> L39 java.lang.Throwable -> L40
            goto L45
        L40:
            r5 = move-exception
            Y4.a.a(r4, r5)     // Catch: java.lang.Throwable -> L4e
            goto L39
        L45:
            if (r5 == 0) goto L50
            boolean r5 = r5.isInstance(r3)     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L50
            goto L66
        L4e:
            r3 = move-exception
            goto L69
        L50:
            boolean r5 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L57
            goto L5e
        L57:
            java.lang.Class<M.t> r7 = M.InterfaceC0586t.class
            goto L5e
        L5a:
            r5 = move-exception
            Y4.a.a(r4, r5)     // Catch: java.lang.Throwable -> L4e
        L5e:
            if (r7 == 0) goto L6c
            boolean r3 = r7.isInstance(r3)     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L6c
        L66:
            r1 = r1 | 512(0x200, float:7.175E-43)
            goto L6c
        L69:
            Y4.a.a(r0, r3)     // Catch: java.lang.Throwable -> L8a
        L6c:
            boolean r3 = r8 instanceof android.widget.TextView     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto L93
            r3 = r1 | 1025(0x401, float:1.436E-42)
            boolean r4 = r8 instanceof android.widget.Button     // Catch: java.lang.Throwable -> L8a
            if (r4 == 0) goto L88
            r3 = r1 | 1029(0x405, float:1.442E-42)
            boolean r4 = r8 instanceof android.widget.Switch     // Catch: java.lang.Throwable -> L8a
            if (r4 == 0) goto L7f
            r1 = r1 | 9221(0x2405, float:1.2921E-41)
            goto L8c
        L7f:
            boolean r4 = r8 instanceof android.widget.CheckBox     // Catch: java.lang.Throwable -> L8a
            if (r4 == 0) goto L88
            r3 = 33797(0x8405, float:4.736E-41)
            r1 = r1 | r3
            goto L8c
        L88:
            r1 = r3
            goto L8c
        L8a:
            r8 = move-exception
            goto Lc3
        L8c:
            boolean r8 = r8 instanceof android.widget.EditText     // Catch: java.lang.Throwable -> L8a
            if (r8 == 0) goto Lc2
            r1 = r1 | 2048(0x800, float:2.87E-42)
            goto Lc2
        L93:
            boolean r3 = r8 instanceof android.widget.Spinner     // Catch: java.lang.Throwable -> L8a
            if (r3 != 0) goto Lc0
            boolean r3 = r8 instanceof android.widget.DatePicker     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto L9c
            goto Lc0
        L9c:
            boolean r3 = r8 instanceof android.widget.RatingBar     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto La4
            r8 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 | r8
            goto Lc2
        La4:
            boolean r3 = r8 instanceof android.widget.RadioGroup     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto Lab
            r1 = r1 | 16384(0x4000, float:2.2959E-41)
            goto Lc2
        Lab:
            boolean r3 = r8 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L8a
            if (r3 == 0) goto Lc2
            java.lang.ref.WeakReference r3 = K4.g.f4703b     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L8a
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L8a
            boolean r8 = r4.l(r8, r3)     // Catch: java.lang.Throwable -> L8a
            if (r8 == 0) goto Lc2
            r1 = r1 | 64
            goto Lc2
        Lc0:
            r1 = r1 | 4096(0x1000, float:5.74E-42)
        Lc2:
            return r1
        Lc3:
            Y4.a.a(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: K4.g.b(android.view.View):int");
    }

    public static final JSONObject c(View view) {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                f4703b = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListA = a(view);
                int size = arrayListA.size() - 1;
                if (size >= 0) {
                    int i7 = 0;
                    while (true) {
                        int i9 = i7 + 1;
                        jSONArray.put(c((View) arrayListA.get(i7)));
                        if (i9 > size) {
                            break;
                        }
                        i7 = i9;
                    }
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException e2) {
                Log.e("K4.g", "Failed to create JSONObject for view.", e2);
            }
            return jSONObject;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public static final View.OnClickListener e(View view) {
        Field declaredField;
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public static final View.OnTouchListener f(View view) {
        Field declaredField;
        try {
            if (Y4.a.b(g.class)) {
                return null;
            }
            try {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 != null) {
                        return (View.OnTouchListener) obj2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
                } catch (IllegalAccessException unused) {
                    v vVar = v.f19952a;
                    return null;
                } catch (NoSuchFieldException unused2) {
                    v vVar2 = v.f19952a;
                    return null;
                }
            } catch (ClassNotFoundException unused3) {
                v vVar3 = v.f19952a;
                return null;
            }
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public static final String g(View view) {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
            if (hint == null) {
                return "";
            }
            String string = hint.toString();
            return string == null ? "" : string;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public static final ViewGroup h(View view) {
        if (Y4.a.b(g.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[EDGE_INSN: B:41:0x00f4->B:47:0x0106 BREAK  A[LOOP:0: B:35:0x00d8->B:42:0x00f5]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String i(android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K4.g.i(android.view.View):java.lang.String");
    }

    public static final void m(View view, JSONObject json) {
        if (Y4.a.b(g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strI = i(view);
                String strG = g(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put("classname", view.getClass().getCanonicalName());
                json.put("classtypebitmask", b(view));
                json.put("id", view.getId());
                if (f.b(view)) {
                    json.put(MimeTypes.BASE_TYPE_TEXT, "");
                    json.put("is_user_input", true);
                } else {
                    json.put(MimeTypes.BASE_TYPE_TEXT, L.f(L.P(strI)));
                }
                json.put("hint", L.f(L.P(strG)));
                if (tag != null) {
                    json.put(ITTVideoEngineEventSource.KEY_TAG, L.f(L.P(tag.toString())));
                }
                if (contentDescription != null) {
                    json.put("description", L.f(L.P(contentDescription.toString())));
                }
                json.put("dimension", f4702a.d(view));
            } catch (JSONException unused) {
                v vVar = v.f19952a;
            }
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
        }
    }

    public final JSONObject d(View view) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put(TtmlNode.LEFT, view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
            } catch (JSONException e2) {
                Log.e("K4.g", "Failed to create JSONObject for dimension.", e2);
            }
            return jSONObject;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final View j(View view, float[] fArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            k();
            Method method = f4704c;
            if (method != null && view != null) {
                try {
                    try {
                        if (method == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        Object objInvoke = method.invoke(null, fArr, view);
                        if (objInvoke == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                        }
                        View view2 = (View) objInvoke;
                        if (view2.getId() > 0) {
                            Object parent = view2.getParent();
                            if (parent != null) {
                                return (View) parent;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                        }
                    } catch (IllegalAccessException unused) {
                        v vVar = v.f19952a;
                    }
                } catch (InvocationTargetException unused2) {
                    v vVar2 = v.f19952a;
                }
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void k() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (f4704c != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f4704c = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                v vVar = v.f19952a;
            } catch (NoSuchMethodException unused2) {
                v vVar2 = v.f19952a;
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final boolean l(View view, View view2) {
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup")) {
                return false;
            }
            float[] fArr = null;
            if (!Y4.a.b(this)) {
                try {
                    view.getLocationOnScreen(new int[2]);
                    fArr = new float[]{r2[0], r2[1]};
                } catch (Throwable th) {
                    Y4.a.a(this, th);
                }
            }
            View viewJ = j(view2, fArr);
            if (viewJ != null) {
                if (viewJ.getId() == view.getId()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return false;
        }
    }
}
