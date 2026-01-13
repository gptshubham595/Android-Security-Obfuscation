package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static final List f1113a = j3.q.n(Application.class, a0.class);

    /* renamed from: b, reason: collision with root package name */
    private static final List f1114b = j3.q.e(a0.class);

    public static final Constructor c(Class cls, List list) throws SecurityException {
        v3.n.e(cls, "modelClass");
        v3.n.e(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        v3.n.d(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            v3.n.d(parameterTypes, "getParameterTypes(...)");
            List listK = j3.k.K(parameterTypes);
            if (v3.n.a(list, listK)) {
                v3.n.c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == listK.size() && listK.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final k0 d(Class cls, Constructor constructor, Object... objArr) {
        v3.n.e(cls, "modelClass");
        v3.n.e(constructor, "constructor");
        v3.n.e(objArr, "params");
        try {
            return (k0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Failed to access " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e7.getCause());
        }
    }
}
