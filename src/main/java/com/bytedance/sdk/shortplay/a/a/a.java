package com.bytedance.sdk.shortplay.a.a;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f18699a;

    public a(@NonNull FrameLayout frameLayout) {
        super(frameLayout);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a() {
        b bVar = this.f18699a;
        if (bVar == null || bVar.f18703d) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, this.f18699a.f18702c);
        } catch (JSONException unused) {
        }
        ShortPlay shortPlay = this.f18699a.f18701b;
        if (com.bytedance.sdk.shortplay.a.d.f18777a != null && shortPlay != null) {
            com.bytedance.sdk.shortplay.a.d.a("native_ad_show", (i) null, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.3

                /* JADX INFO: renamed from: a */
                final /* synthetic */ JSONObject f18780a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ ShortPlay f18781b;

                public AnonymousClass3(JSONObject jSONObject2, ShortPlay shortPlay2) {
                    jSONObject = jSONObject2;
                    shortPlay = shortPlay2;
                }

                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    try {
                        jSONObject2.put("category_id", d.a(shortPlay.categories));
                        jSONObject2.put("shortplay_id", shortPlay.id);
                        jSONObject2.put("shortplay_language", shortPlay.language);
                    } catch (JSONException unused2) {
                    }
                    return jSONObject2;
                }
            });
        }
        this.f18699a.f18703d = true;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void b() {
        super.b();
        if (this.f18699a != null) {
            this.f18699a = null;
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(c cVar, Object obj) {
        if (cVar instanceof b) {
            View view = this.itemView;
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
                View view2 = ((b) cVar).f18700a;
                ViewParent parent = view2.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view2);
                }
                ((ViewGroup) this.itemView).addView(view2, new ViewGroup.LayoutParams(-1, -1));
            }
            this.f18699a = (b) cVar;
        }
    }
}
