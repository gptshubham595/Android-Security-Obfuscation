package l3;

import java.lang.reflect.Method;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f2060a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f2061b;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        g.b(methods);
        int length = methods.length;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            method = null;
            if (i5 >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i5];
            if (g.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                g.d(parameterTypes, "getParameterTypes(...)");
                if (g.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    break;
                }
            }
            i5++;
        }
        f2060a = method2;
        int length2 = methods.length;
        while (true) {
            if (i4 >= length2) {
                break;
            }
            Method method3 = methods[i4];
            if (g.a(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
            i4++;
        }
        f2061b = method;
    }
}
