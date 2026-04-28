package V3;

import B.L;
import Pb.X;
import ba.InterfaceC0999d;
import com.adjust.sdk.Constants;
import com.bumptech.glide.d;
import com.example.shortsky.common.net.entity.AppParseException;
import com.example.shortsky.common.net.entity.Response;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"LV3/a;", "T", "LB/L;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class a<T> extends L {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // uc.a
    public final Object D(X response) throws AppParseException {
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC0999d rawType = Reflection.getOrCreateKotlinClass(Response.class);
        Type[] typeArr = (Type[]) this.f369a;
        Type[] types = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
        Intrinsics.checkNotNullParameter(response, "<this>");
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(types, "types");
        Class rawType2 = d.y(rawType);
        Type[] types2 = (Type[]) Arrays.copyOf(types, types.length);
        Intrinsics.checkNotNullParameter(response, "<this>");
        Intrinsics.checkNotNullParameter(rawType2, "rawType");
        Intrinsics.checkNotNullParameter(types2, "types");
        Type[] typeArr2 = (Type[]) Arrays.copyOf(types2, types2.length);
        int length = typeArr2.length;
        Type type = typeArr2[length - 1];
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                String name = cls.getName();
                switch (name.hashCode()) {
                    case -1325958191:
                        if (name.equals("double")) {
                            type = Double.class;
                        }
                        break;
                    case 104431:
                        if (name.equals("int")) {
                            type = Integer.class;
                        }
                        break;
                    case 3039496:
                        if (name.equals("byte")) {
                            type = Byte.class;
                        }
                        break;
                    case 3052374:
                        if (name.equals("char")) {
                            type = Character.class;
                        }
                        break;
                    case 3327612:
                        if (name.equals(Constants.LONG)) {
                            type = Long.class;
                        }
                        break;
                    case 3625364:
                        if (name.equals("void")) {
                            type = Void.class;
                        }
                        break;
                    case 64711720:
                        if (name.equals("boolean")) {
                            type = Boolean.class;
                        }
                        break;
                    case 97526364:
                        if (name.equals("float")) {
                            type = Float.class;
                        }
                        break;
                    case 109413500:
                        if (name.equals("short")) {
                            type = Short.class;
                        }
                        break;
                }
            }
        }
        int i7 = length - 2;
        while (i7 >= 0) {
            qc.d dVar = new qc.d(typeArr2[i7], type);
            i7--;
            type = dVar;
        }
        Response response2 = (Response) wc.d.a(response, new qc.d(rawType2, type));
        Object jieguo = response2.getJieguo();
        if (jieguo == null && typeArr[0] == String.class) {
            jieguo = response2.getXinxi();
        }
        if (Intrinsics.areEqual(response2.getZhuangtai(), TextureRenderKeys.KEY_IS_Y) && jieguo != null) {
            return jieguo;
        }
        String strValueOf = String.valueOf(response2.getCuowuma());
        String xinxi = response2.getXinxi();
        Object jieguo2 = response2.getJieguo();
        Intrinsics.checkNotNull(jieguo2, "null cannot be cast to non-null type kotlin.Any");
        throw new AppParseException(strValueOf, xinxi, response, jieguo2);
    }
}
