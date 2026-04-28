package F5;

import R5.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.formal.shortsky.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3000b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3007i;
    public final int j;
    public final int k;

    public c(Context context) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        b bVar = new b();
        int i7 = bVar.f2975a;
        if (i7 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i7);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
                attributeSet = attributeSetAsAttributeSet;
            } catch (IOException | XmlPullParserException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i7));
                notFoundException.initCause(e2);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayG = k.g(context, attributeSet, C5.a.f928c, R.attr.badgeStyle, styleAttribute == 0 ? 2131952671 : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f3001c = typedArrayG.getDimensionPixelSize(4, -1);
        this.f3007i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f3002d = typedArrayG.getDimensionPixelSize(14, -1);
        this.f3003e = typedArrayG.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f3005g = typedArrayG.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f3004f = typedArrayG.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f3006h = typedArrayG.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayG.getInt(24, 1);
        b bVar2 = this.f3000b;
        int i9 = bVar.f2983i;
        bVar2.f2983i = i9 == -2 ? 255 : i9;
        int i10 = bVar.k;
        if (i10 != -2) {
            bVar2.k = i10;
        } else if (typedArrayG.hasValue(23)) {
            this.f3000b.k = typedArrayG.getInt(23, 0);
        } else {
            this.f3000b.k = -1;
        }
        String str = bVar.j;
        if (str != null) {
            this.f3000b.j = str;
        } else if (typedArrayG.hasValue(7)) {
            this.f3000b.j = typedArrayG.getString(7);
        }
        b bVar3 = this.f3000b;
        bVar3.f2987o = bVar.f2987o;
        CharSequence charSequence = bVar.f2988p;
        bVar3.f2988p = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        b bVar4 = this.f3000b;
        int i11 = bVar.f2989q;
        bVar4.f2989q = i11 == 0 ? R.plurals.mtrl_badge_content_description : i11;
        int i12 = bVar.f2990r;
        bVar4.f2990r = i12 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i12;
        Boolean bool = bVar.f2992t;
        bVar4.f2992t = Boolean.valueOf(bool == null || bool.booleanValue());
        b bVar5 = this.f3000b;
        int i13 = bVar.f2984l;
        bVar5.f2984l = i13 == -2 ? typedArrayG.getInt(21, -2) : i13;
        b bVar6 = this.f3000b;
        int i14 = bVar.f2985m;
        bVar6.f2985m = i14 == -2 ? typedArrayG.getInt(22, -2) : i14;
        b bVar7 = this.f3000b;
        Integer num = bVar.f2979e;
        bVar7.f2979e = Integer.valueOf(num == null ? typedArrayG.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        b bVar8 = this.f3000b;
        Integer num2 = bVar.f2980f;
        bVar8.f2980f = Integer.valueOf(num2 == null ? typedArrayG.getResourceId(6, 0) : num2.intValue());
        b bVar9 = this.f3000b;
        Integer num3 = bVar.f2981g;
        bVar9.f2981g = Integer.valueOf(num3 == null ? typedArrayG.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        b bVar10 = this.f3000b;
        Integer num4 = bVar.f2982h;
        bVar10.f2982h = Integer.valueOf(num4 == null ? typedArrayG.getResourceId(16, 0) : num4.intValue());
        b bVar11 = this.f3000b;
        Integer num5 = bVar.f2976b;
        bVar11.f2976b = Integer.valueOf(num5 == null ? AbstractC4550a.l(context, typedArrayG, 1).getDefaultColor() : num5.intValue());
        b bVar12 = this.f3000b;
        Integer num6 = bVar.f2978d;
        bVar12.f2978d = Integer.valueOf(num6 == null ? typedArrayG.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = bVar.f2977c;
        if (num7 != null) {
            this.f3000b.f2977c = num7;
        } else if (typedArrayG.hasValue(9)) {
            this.f3000b.f2977c = Integer.valueOf(AbstractC4550a.l(context, typedArrayG, 9).getDefaultColor());
        } else {
            int iIntValue = this.f3000b.f2978d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, C5.a.f923F);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListL = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 3);
            AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 4);
            AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i15 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i15, 0);
            typedArrayObtainStyledAttributes.getString(i15);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, C5.a.f946w);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f3000b.f2977c = Integer.valueOf(colorStateListL.getDefaultColor());
        }
        b bVar13 = this.f3000b;
        Integer num8 = bVar.f2991s;
        bVar13.f2991s = Integer.valueOf(num8 == null ? typedArrayG.getInt(2, 8388661) : num8.intValue());
        b bVar14 = this.f3000b;
        Integer num9 = bVar.f2993u;
        bVar14.f2993u = Integer.valueOf(num9 == null ? typedArrayG.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        b bVar15 = this.f3000b;
        Integer num10 = bVar.f2994v;
        bVar15.f2994v = Integer.valueOf(num10 == null ? typedArrayG.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        b bVar16 = this.f3000b;
        Integer num11 = bVar.f2995w;
        bVar16.f2995w = Integer.valueOf(num11 == null ? typedArrayG.getDimensionPixelOffset(18, 0) : num11.intValue());
        b bVar17 = this.f3000b;
        Integer num12 = bVar.f2996x;
        bVar17.f2996x = Integer.valueOf(num12 == null ? typedArrayG.getDimensionPixelOffset(25, 0) : num12.intValue());
        b bVar18 = this.f3000b;
        Integer num13 = bVar.f2997y;
        bVar18.f2997y = Integer.valueOf(num13 == null ? typedArrayG.getDimensionPixelOffset(19, bVar18.f2995w.intValue()) : num13.intValue());
        b bVar19 = this.f3000b;
        Integer num14 = bVar.f2998z;
        bVar19.f2998z = Integer.valueOf(num14 == null ? typedArrayG.getDimensionPixelOffset(26, bVar19.f2996x.intValue()) : num14.intValue());
        b bVar20 = this.f3000b;
        Integer num15 = bVar.f2973C;
        bVar20.f2973C = Integer.valueOf(num15 == null ? typedArrayG.getDimensionPixelOffset(20, 0) : num15.intValue());
        b bVar21 = this.f3000b;
        Integer num16 = bVar.f2971A;
        bVar21.f2971A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        b bVar22 = this.f3000b;
        Integer num17 = bVar.f2972B;
        bVar22.f2972B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        b bVar23 = this.f3000b;
        Boolean bool2 = bVar.f2974D;
        bVar23.f2974D = Boolean.valueOf(bool2 == null ? typedArrayG.getBoolean(0, false) : bool2.booleanValue());
        typedArrayG.recycle();
        Locale locale = bVar.f2986n;
        if (locale == null) {
            this.f3000b.f2986n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f3000b.f2986n = locale;
        }
        this.f2999a = bVar;
    }
}
