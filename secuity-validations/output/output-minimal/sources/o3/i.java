package o3;

import java.lang.reflect.Method;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3936a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final a f3937b = new a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static a f3938c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Method f3939a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f3940b;

        /* renamed from: c, reason: collision with root package name */
        public final Method f3941c;

        public a(Method method, Method method2, Method method3) {
            this.f3939a = method;
            this.f3940b = method2;
            this.f3941c = method3;
        }
    }

    private i() {
    }

    private final a a(o3.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f3938c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f3937b;
            f3938c = aVar3;
            return aVar3;
        }
    }

    public final String b(o3.a aVar) {
        n.e(aVar, "continuation");
        a aVarA = f3938c;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA == f3937b) {
            return null;
        }
        Method method = aVarA.f3939a;
        Object objInvoke = method != null ? method.invoke(aVar.getClass(), null) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f3940b;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.f3941c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
