package com.yy.mobile.rollingtextview.strategy;

import A0.f;
import J9.j;
import M4.l;
import Q9.a;
import S3.b;
import aa.C0710f;
import com.facebook.appevents.n;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJQ\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0016\u0010\u0014\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010j\u0002`\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/NormalAnimationStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "alignment", "<init>", "(Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;)V", "", MimeTypes.BASE_TYPE_TEXT, "", "maxLen", "Laa/f;", "getTextRange", "(Ljava/lang/CharSequence;I)Laa/f;", "sourceText", "targetText", TextureRenderKeys.KEY_IS_INDEX, "", "", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "getAlignment", "()Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "TextAlignment", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AlignAnimationStrategy extends NormalAnimationStrategy {
    private final TextAlignment alignment;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "Center", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TextAlignment {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ TextAlignment[] $VALUES;
        public static final TextAlignment Left = new TextAlignment("Left", 0);
        public static final TextAlignment Right = new TextAlignment("Right", 1);
        public static final TextAlignment Center = new TextAlignment("Center", 2);

        private static final /* synthetic */ TextAlignment[] $values() {
            return new TextAlignment[]{Left, Right, Center};
        }

        static {
            TextAlignment[] textAlignmentArr$values = $values();
            $VALUES = textAlignmentArr$values;
            $ENTRIES = n.m(textAlignmentArr$values);
        }

        private TextAlignment(String str, int i7) {
        }

        public static a getEntries() {
            return $ENTRIES;
        }

        public static TextAlignment valueOf(String str) {
            return (TextAlignment) Enum.valueOf(TextAlignment.class, str);
        }

        public static TextAlignment[] values() {
            return (TextAlignment[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextAlignment.values().length];
            try {
                iArr[TextAlignment.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextAlignment.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextAlignment.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AlignAnimationStrategy(TextAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.alignment = alignment;
    }

    private final C0710f getTextRange(CharSequence text, int maxLen) {
        int iB;
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.alignment.ordinal()];
        if (i7 == 1) {
            iB = 0;
        } else if (i7 == 2) {
            iB = l.B((maxLen - text.length()) / 2.0f);
        } else {
            if (i7 != 3) {
                throw new f();
            }
            iB = maxLen - text.length();
        }
        return b.O(iB, text.length() + iB);
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int iMax = Math.max(sourceText.length(), targetText.length());
        C0710f textRange = getTextRange(sourceText, iMax);
        C0710f textRange2 = getTextRange(targetText, iMax);
        int i7 = textRange.f9126a;
        char cCharAt = 0;
        char cCharAt2 = (index > textRange.f9127b || i7 > index) ? (char) 0 : sourceText.charAt(index - i7);
        int i9 = textRange2.f9126a;
        if (index <= textRange2.f9127b && i9 <= index) {
            cCharAt = targetText.charAt(index - i9);
        }
        return findCharOrder(cCharAt2, cCharAt, index, charPool);
    }

    public final TextAlignment getAlignment() {
        return this.alignment;
    }
}
