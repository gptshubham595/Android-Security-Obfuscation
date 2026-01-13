package c2;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import i.o0;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends r3.a {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f980c;

    /* renamed from: d, reason: collision with root package name */
    public static final Constructor f981d;

    /* renamed from: e, reason: collision with root package name */
    public static final Method f982e;

    /* renamed from: f, reason: collision with root package name */
    public static final Method f983f;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi24Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            method2 = null;
        }
        f981d = constructor;
        f980c = cls;
        f982e = method2;
        f983f = method;
    }

    @Override // r3.a
    public final Typeface p(Context context, f2.d[] dVarArr) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        Typeface typeface;
        boolean zBooleanValue;
        try {
            objNewInstance = f981d.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            o0 o0Var = new o0();
            int length = dVarArr.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    f2.d dVar = dVarArr[i4];
                    Uri uri = dVar.f1261a;
                    Object objA = (ByteBuffer) o0Var.get(uri);
                    if (objA == null) {
                        objA = a.a.A(context, uri);
                        o0Var.put(uri, objA);
                    }
                    if (objA == null) {
                        break;
                    }
                    try {
                        zBooleanValue = ((Boolean) f982e.invoke(objNewInstance, objA, Integer.valueOf(dVar.f1262b), null, Integer.valueOf(dVar.f1263c), Boolean.valueOf(dVar.f1264d))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        zBooleanValue = false;
                    }
                    if (!zBooleanValue) {
                        break;
                    }
                    i4++;
                } else {
                    try {
                        Object objNewInstance2 = Array.newInstance((Class<?>) f980c, 1);
                        Array.set(objNewInstance2, 0, objNewInstance);
                        typeface = (Typeface) f983f.invoke(null, objNewInstance2);
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        typeface = null;
                    }
                    if (typeface != null) {
                        return Typeface.create(typeface, 0);
                    }
                }
            }
        }
        return null;
    }
}
