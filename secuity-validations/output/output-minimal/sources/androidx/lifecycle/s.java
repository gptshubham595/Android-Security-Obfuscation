package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f1156a = new s();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f1157b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f1158c = new HashMap();

    private s() {
    }

    private final h a(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            v3.n.b(objNewInstance);
            e.b.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    private final Constructor b(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            v3.n.b(name);
            if (name.length() != 0) {
                v3.n.b(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                v3.n.d(canonicalName, "substring(...)");
            }
            v3.n.b(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            v3.n.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static final String c(String str) {
        v3.n.e(str, "className");
        return b4.e.p(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Map map = f1157b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && n.class.isAssignableFrom(cls);
    }

    public static final m f(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        v3.n.e(obj, "object");
        boolean z4 = obj instanceof m;
        boolean z5 = obj instanceof e;
        if (z4 && z5) {
            return new f((e) obj, (m) obj);
        }
        if (z5) {
            return new f((e) obj, null);
        }
        if (z4) {
            return (m) obj;
        }
        Class<?> cls = obj.getClass();
        s sVar = f1156a;
        if (sVar.d(cls) != 2) {
            return new x(obj);
        }
        Object obj2 = f1158c.get(cls);
        v3.n.b(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            sVar.a((Constructor) list.get(0), obj);
            return new j0(null);
        }
        int size = list.size();
        h[] hVarArr = new h[size];
        for (int i5 = 0; i5 < size; i5++) {
            f1156a.a((Constructor) list.get(i5), obj);
            hVarArr[i5] = null;
        }
        return new d(hVarArr);
    }

    private final int g(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f1158c.put(cls, j3.q.e(constructorB));
            return 2;
        }
        if (c.f1085c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            v3.n.b(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f1158c.get(superclass);
            v3.n.b(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        v3.n.d(interfaces, "getInterfaces(...)");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                v3.n.b(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f1158c.get(cls2);
                v3.n.b(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f1158c.put(cls, arrayList);
        return 2;
    }
}
