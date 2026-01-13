package androidx.lifecycle;

import androidx.lifecycle.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c {

    /* renamed from: c, reason: collision with root package name */
    static c f1085c = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Map f1086a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f1087b = new HashMap();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        final Map f1088a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f1089b;

        a(Map map) {
            this.f1089b = map;
            for (Map.Entry entry : map.entrySet()) {
                k.a aVar = (k.a) entry.getValue();
                List arrayList = (List) this.f1088a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f1088a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        private static void b(List list, o oVar, k.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(oVar, aVar, obj);
                }
            }
        }

        void a(o oVar, k.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            b((List) this.f1088a.get(aVar), oVar, aVar, obj);
            b((List) this.f1088a.get(k.a.ON_ANY), oVar, aVar, obj);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f1090a;

        /* renamed from: b, reason: collision with root package name */
        final Method f1091b;

        b(int i5, Method method) throws SecurityException {
            this.f1090a = i5;
            this.f1091b = method;
            method.setAccessible(true);
        }

        void a(o oVar, k.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i5 = this.f1090a;
                if (i5 == 0) {
                    this.f1091b.invoke(obj, null);
                } else if (i5 == 1) {
                    this.f1091b.invoke(obj, oVar);
                } else {
                    if (i5 != 2) {
                        return;
                    }
                    this.f1091b.invoke(obj, oVar, aVar);
                }
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException("Failed to call observer method", e6.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1090a == bVar.f1090a && this.f1091b.getName().equals(bVar.f1091b.getName());
        }

        public int hashCode() {
            return (this.f1090a * 31) + this.f1091b.getName().hashCode();
        }
    }

    c() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i5;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f1089b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f1089b.entrySet()) {
                e(map, (b) entry.getKey(), (k.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            u uVar = (u) method.getAnnotation(u.class);
            if (uVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i5 = 0;
                } else {
                    if (!o.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i5 = 1;
                }
                k.a aVarValue = uVar.value();
                if (parameterTypes.length > 1) {
                    if (!k.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != k.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i5 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i5, method), aVarValue, cls);
                z4 = true;
            }
        }
        a aVar = new a(map);
        this.f1086a.put(cls, aVar);
        this.f1087b.put(cls, Boolean.valueOf(z4));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e5) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
        }
    }

    private void e(Map map, b bVar, k.a aVar, Class cls) {
        k.a aVar2 = (k.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f1091b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f1086a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f1087b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((u) method.getAnnotation(u.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f1087b.put(cls, Boolean.FALSE);
        return false;
    }
}
