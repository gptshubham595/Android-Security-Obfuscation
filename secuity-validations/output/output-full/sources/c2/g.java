package c2;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: c, reason: collision with root package name */
    public final Class f984c;

    /* renamed from: d, reason: collision with root package name */
    public final Constructor f985d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f986e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f987f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f988g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f989h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f990i;

    public g() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method methodT;
        Constructor<?> constructor;
        Method methodS;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodS = S(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodT = T(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e4.getClass().getName()), e4);
            methodT = null;
            constructor = null;
            methodS = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f984c = cls;
        this.f985d = constructor;
        this.f986e = methodS;
        this.f987f = method;
        this.f988g = method2;
        this.f989h = method3;
        this.f990i = methodT;
    }

    public static Method S(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public Typeface R(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f984c, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f990i.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method T(Class cls) throws NoSuchMethodException, SecurityException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // c2.e, r3.a
    public final Typeface p(Context context, f2.d[] dVarArr) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        boolean zBooleanValue;
        Typeface typefaceR;
        boolean zBooleanValue2;
        if (dVarArr.length >= 1) {
            Method method = this.f986e;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (f2.d dVar : dVarArr) {
                        if (dVar.f1266f == 0) {
                            Uri uri = dVar.f1261a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, a.a.A(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f985d.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = dVarArr.length;
                        int i4 = 0;
                        boolean z4 = false;
                        while (true) {
                            Method method2 = this.f989h;
                            if (i4 < length) {
                                f2.d dVar2 = dVarArr[i4];
                                ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(dVar2.f1261a);
                                if (byteBuffer != null) {
                                    try {
                                        zBooleanValue2 = ((Boolean) this.f987f.invoke(objNewInstance, byteBuffer, Integer.valueOf(dVar2.f1262b), null, Integer.valueOf(dVar2.f1263c), Integer.valueOf(dVar2.f1264d ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        zBooleanValue2 = false;
                                    }
                                    if (!zBooleanValue2) {
                                        method2.invoke(objNewInstance, null);
                                        break;
                                    }
                                    z4 = true;
                                }
                                i4++;
                                z4 = z4;
                            } else if (z4) {
                                try {
                                    zBooleanValue = ((Boolean) this.f988g.invoke(objNewInstance, null)).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused3) {
                                    zBooleanValue = false;
                                }
                                if (zBooleanValue && (typefaceR = R(objNewInstance)) != null) {
                                    return Typeface.create(typefaceR, 0);
                                }
                            } else {
                                method2.invoke(objNewInstance, null);
                            }
                        }
                    }
                } else {
                    f2.d dVarT = t(dVarArr);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(dVarT.f1261a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(dVarT.f1263c).setItalic(dVarT.f1264d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } finally {
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused4) {
            }
        }
        return null;
    }
}
