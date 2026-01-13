package q3;

import j3.k;
import j3.q;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: q3.a$a, reason: collision with other inner class name */
    private static final class C0080a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0080a f4342a = new C0080a();

        /* renamed from: b, reason: collision with root package name */
        public static final Method f4343b;

        /* renamed from: c, reason: collision with root package name */
        public static final Method f4344c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            n.b(methods);
            int length = methods.length;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                method = null;
                if (i6 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i6];
                if (n.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    n.d(parameterTypes, "getParameterTypes(...)");
                    if (n.a(k.J(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i6++;
            }
            f4343b = method2;
            int length2 = methods.length;
            while (true) {
                if (i5 >= length2) {
                    break;
                }
                Method method3 = methods[i5];
                if (n.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i5++;
            }
            f4344c = method;
        }

        private C0080a() {
        }
    }

    public void a(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        n.e(th, "cause");
        n.e(th2, "exception");
        Method method = C0080a.f4343b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public List b(Throwable th) {
        Object objInvoke;
        List listC;
        n.e(th, "exception");
        Method method = C0080a.f4344c;
        return (method == null || (objInvoke = method.invoke(th, null)) == null || (listC = k.c((Throwable[]) objInvoke)) == null) ? q.k() : listC;
    }
}
