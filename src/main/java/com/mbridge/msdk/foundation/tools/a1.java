package com.mbridge.msdk.foundation.tools;

import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a1 {

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        JSONArray f25843a = new JSONArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f25844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View.OnTouchListener f25846d;

        public a(View view, String str, View.OnTouchListener onTouchListener) {
            this.f25844b = view;
            this.f25845c = str;
            this.f25846d = onTouchListener;
        }

        private void a() {
            this.f25843a = new JSONArray();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                a1.b(this.f25843a, motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                a();
                a1.b(this.f25843a, motionEvent);
                a1.b(this.f25844b, motionEvent, this.f25843a, this.f25845c);
            } else if (actionMasked == 1) {
                a1.b(this.f25844b, motionEvent, this.f25843a, this.f25845c);
                a();
            } else if (actionMasked == 3) {
                a();
            }
            View.OnTouchListener onTouchListener = this.f25846d;
            if (onTouchListener == null) {
                return false;
            }
            onTouchListener.onTouch(view, motionEvent);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(View view, MotionEvent motionEvent, JSONArray jSONArray, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("targetView", a(view, motionEvent));
            jSONObject.put("eventList", jSONArray);
        } catch (JSONException e2) {
            Log.e("TouchEventReporter", "JSON build error", e2);
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(str);
        if (cVarB != null) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("eventList", jSONObject);
            cVarB.b("m_check_local_c", eVar);
        }
    }

    public static void a(View view, String str, int i7) {
        a(view, str, i7, (View.OnTouchListener) null);
    }

    public static void a(View view, String str, int i7, View.OnTouchListener onTouchListener) {
        if (i7 != 0) {
            if (view == null) {
                return;
            }
            view.setOnTouchListener(new a(view, str, onTouchListener));
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(str);
            if (cVarB != null) {
                cVarB.a(cVarB.o() + "m_check_local_c");
            }
        } catch (Exception e2) {
            p0.b("TouchEventReporter", e2.getMessage());
        }
        if (onTouchListener == null || view == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(JSONArray jSONArray, MotionEvent motionEvent) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", a(motionEvent));
            jSONObject.put("eventTime", String.valueOf(motionEvent.getEventTime()));
            jSONObject.put("downTime", String.valueOf(motionEvent.getDownTime()));
            JSONArray jSONArray2 = new JSONArray();
            for (int i7 = 0; i7 < motionEvent.getPointerCount(); i7++) {
                JSONObject jSONObject2 = new JSONObject();
                if (Build.VERSION.SDK_INT >= 29) {
                    jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(motionEvent.getRawX(i7)));
                    jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(motionEvent.getRawY(i7)));
                } else {
                    jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(motionEvent.getRawX()));
                    jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(motionEvent.getRawY()));
                }
                jSONObject2.put("pressure", String.valueOf(motionEvent.getPressure(i7)));
                jSONObject2.put("size", String.valueOf(motionEvent.getSize(i7)));
                jSONObject2.put("id", motionEvent.getPointerId(i7));
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("point", jSONArray2);
            jSONArray.put(jSONObject);
        } catch (Exception e2) {
            Log.e("TouchEventReporter", "collectEvent JSON error", e2);
        }
    }

    private static String a(View view, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (view instanceof ViewGroup) {
            view = a((ViewGroup) view, (int) rawX, (int) rawY);
        }
        return a(view);
    }

    private static String a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return "down";
        }
        if (actionMasked == 1) {
            return "up";
        }
        if (actionMasked == 2) {
            return "move";
        }
        if (actionMasked == 3) {
            return "cancel";
        }
        if (actionMasked == 5) {
            return "pointer_down_" + motionEvent.getPointerId(motionEvent.getActionIndex());
        }
        if (actionMasked != 6) {
            return "other_" + motionEvent.getActionMasked();
        }
        return "pointer_up_" + motionEvent.getPointerId(motionEvent.getActionIndex());
    }

    private static View a(ViewGroup viewGroup, int i7, int i9) {
        View viewA;
        int[] iArr = new int[2];
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                childAt.getLocationOnScreen(iArr);
                int i10 = iArr[0];
                int i11 = iArr[1];
                int width = childAt.getWidth() + i10;
                int height = childAt.getHeight() + i11;
                if (i7 >= i10 && i7 <= width && i9 >= i11 && i9 <= height) {
                    return (!(childAt instanceof ViewGroup) || (viewA = a((ViewGroup) childAt, i7, i9)) == null) ? childAt : viewA;
                }
            }
        }
        return viewGroup;
    }

    private static String a(View view) {
        if (view == null) {
            return "UnknownView";
        }
        String resourceEntryName = view.getId() != -1 ? view.getResources().getResourceEntryName(view.getId()) : "";
        return view.getClass().getSimpleName() + "#" + resourceEntryName + "#" + (view.getContentDescription() != null ? view.getContentDescription().toString() : "");
    }
}
