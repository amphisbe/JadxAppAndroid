package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9431a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9437g;

    public a(a aVar, Object obj) {
        aVar.getClass();
        this.f9432b = aVar.f9432b;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.f9647d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i7 = 0;
        boolean z3 = false;
        Object objValueOf = null;
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            int i10 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z3 = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i7 = 6;
            } else {
                int i11 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i11 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i11 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i7 = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i10 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i7 = i10;
                            }
                        }
                        i7 = 7;
                    }
                }
                i7 = i11;
            }
        }
        if (string != null && objValueOf != null) {
            a aVar = new a();
            aVar.f9432b = i7;
            aVar.f9431a = z3;
            aVar.b(objValueOf);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (AbstractC4428f.d(this.f9432b)) {
            case 0:
            case 7:
                this.f9433c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f9434d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f9437g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f9435e = (String) obj;
                break;
            case 5:
                this.f9436f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f9434d = ((Float) obj).floatValue();
                break;
        }
    }
}
