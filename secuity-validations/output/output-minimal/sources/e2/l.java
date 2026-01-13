package e2;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import h2.f;
import i.c1;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class l extends q {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f1925b;

    /* renamed from: c, reason: collision with root package name */
    private static final Constructor f1926c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f1927d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f1928e;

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
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            method2 = null;
        }
        f1926c = constructor;
        f1925b = cls;
        f1927d = method2;
        f1928e = method;
    }

    l() {
    }

    private static boolean f(Object obj, ByteBuffer byteBuffer, int i5, int i6, boolean z4) {
        try {
            return ((Boolean) f1927d.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface g(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f1925b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f1928e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean h() {
        Method method = f1927d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object i() {
        try {
            return f1926c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // e2.q
    public Typeface a(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i5) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objI = i();
        if (objI == null) {
            return null;
        }
        c1 c1Var = new c1();
        for (f.b bVar : bVarArr) {
            Uri uriE = bVar.e();
            ByteBuffer byteBufferD = (ByteBuffer) c1Var.get(uriE);
            if (byteBufferD == null) {
                byteBufferD = r.d(context, cancellationSignal, uriE);
                c1Var.put(uriE, byteBufferD);
            }
            if (byteBufferD == null || !f(objI, byteBufferD, bVar.d(), bVar.g(), bVar.h())) {
                return null;
            }
        }
        Typeface typefaceG = g(objI);
        if (typefaceG == null) {
            return null;
        }
        return Typeface.create(typefaceG, i5);
    }
}
