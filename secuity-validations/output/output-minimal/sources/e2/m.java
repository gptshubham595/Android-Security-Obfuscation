package e2;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import h2.f;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class m extends k {

    /* renamed from: b, reason: collision with root package name */
    protected final Class f1929b;

    /* renamed from: c, reason: collision with root package name */
    protected final Constructor f1930c;

    /* renamed from: d, reason: collision with root package name */
    protected final Method f1931d;

    /* renamed from: e, reason: collision with root package name */
    protected final Method f1932e;

    /* renamed from: f, reason: collision with root package name */
    protected final Method f1933f;

    /* renamed from: g, reason: collision with root package name */
    protected final Method f1934g;

    /* renamed from: h, reason: collision with root package name */
    protected final Method f1935h;

    public m() {
        Class clsQ;
        Constructor constructorR;
        Method methodN;
        Method methodO;
        Method methodS;
        Method methodM;
        Method methodP;
        try {
            clsQ = q();
            constructorR = r(clsQ);
            methodN = n(clsQ);
            methodO = o(clsQ);
            methodS = s(clsQ);
            methodM = m(clsQ);
            methodP = p(clsQ);
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e5.getClass().getName(), e5);
            clsQ = null;
            constructorR = null;
            methodN = null;
            methodO = null;
            methodS = null;
            methodM = null;
            methodP = null;
        }
        this.f1929b = clsQ;
        this.f1930c = constructorR;
        this.f1931d = methodN;
        this.f1932e = methodO;
        this.f1933f = methodS;
        this.f1934g = methodM;
        this.f1935h = methodP;
    }

    private void g(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f1934g.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean h(Object obj, ByteBuffer byteBuffer, int i5, int i6, int i7) {
        try {
            return ((Boolean) this.f1932e.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Integer.valueOf(i7))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean j(Object obj) {
        try {
            return ((Boolean) this.f1933f.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean k() {
        if (this.f1931d == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f1931d != null;
    }

    private Object l() {
        try {
            return this.f1930c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // e2.k, e2.q
    public Typeface a(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i5) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Typeface typefaceI;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (k()) {
            Map mapE = r.e(context, bVarArr, cancellationSignal);
            Object objL = l();
            if (objL == null) {
                return null;
            }
            int length = bVarArr.length;
            int i6 = 0;
            boolean z4 = false;
            while (i6 < length) {
                f.b bVar = bVarArr[i6];
                ByteBuffer byteBuffer = (ByteBuffer) mapE.get(bVar.e());
                if (byteBuffer == null) {
                    obj = objL;
                } else {
                    boolean zH = h(objL, byteBuffer, bVar.d(), bVar.g(), bVar.h() ? 1 : 0);
                    obj = objL;
                    if (!zH) {
                        g(obj);
                        return null;
                    }
                    z4 = true;
                }
                i6++;
                objL = obj;
                z4 = z4;
            }
            Object obj2 = objL;
            if (!z4) {
                g(obj2);
                return null;
            }
            if (j(obj2) && (typefaceI = i(obj2)) != null) {
                return Typeface.create(typefaceI, i5);
            }
            return null;
        }
        f.b bVarE = e(bVarArr, i5);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarE.e(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(bVarE.g()).setItalic(bVarE.h()).build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceBuild;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    protected Typeface i(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f1929b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f1935h.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method m(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    protected Method n(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    protected Method o(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method p(Class cls) throws NoSuchMethodException, SecurityException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class q() {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor r(Class cls) {
        return cls.getConstructor(null);
    }

    protected Method s(Class cls) {
        return cls.getMethod("freeze", null);
    }
}
