package v3;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d0 {
    public static Collection a(Object obj) {
        if ((obj instanceof w3.a) && !(obj instanceof w3.b)) {
            l(obj, "kotlin.collections.MutableCollection");
        }
        return d(obj);
    }

    public static Map b(Object obj) {
        if ((obj instanceof w3.a) && !(obj instanceof w3.d)) {
            l(obj, "kotlin.collections.MutableMap");
        }
        return e(obj);
    }

    public static Object c(Object obj, int i5) {
        if (obj != null && !g(obj, i5)) {
            l(obj, "kotlin.jvm.functions.Function" + i5);
        }
        return obj;
    }

    public static Collection d(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e5) {
            throw k(e5);
        }
    }

    public static Map e(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e5) {
            throw k(e5);
        }
    }

    public static int f(Object obj) {
        if (obj instanceof j) {
            return ((j) obj).b();
        }
        if (obj instanceof u3.a) {
            return 0;
        }
        if (obj instanceof u3.l) {
            return 1;
        }
        if (obj instanceof u3.p) {
            return 2;
        }
        if (obj instanceof u3.q) {
            return 3;
        }
        if (obj instanceof u3.r) {
            return 4;
        }
        if (obj instanceof u3.s) {
            return 5;
        }
        if (obj instanceof u3.t) {
            return 6;
        }
        if (obj instanceof u3.u) {
            return 7;
        }
        if (obj instanceof u3.v) {
            return 8;
        }
        if (obj instanceof u3.w) {
            return 9;
        }
        if (obj instanceof u3.b) {
            return 10;
        }
        if (obj instanceof u3.c) {
            return 11;
        }
        if (obj instanceof u3.e) {
            return 13;
        }
        if (obj instanceof u3.f) {
            return 14;
        }
        if (obj instanceof u3.g) {
            return 15;
        }
        if (obj instanceof u3.h) {
            return 16;
        }
        if (obj instanceof u3.i) {
            return 17;
        }
        if (obj instanceof u3.j) {
            return 18;
        }
        if (obj instanceof u3.k) {
            return 19;
        }
        if (obj instanceof u3.m) {
            return 20;
        }
        return obj instanceof u3.n ? 21 : -1;
    }

    public static boolean g(Object obj, int i5) {
        return (obj instanceof i3.e) && f(obj) == i5;
    }

    public static boolean h(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof w3.a) || (obj instanceof w3.c);
        }
        return false;
    }

    public static boolean i(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof w3.a) || (obj instanceof w3.e);
        }
        return false;
    }

    private static Throwable j(Throwable th) {
        return n.j(th, d0.class.getName());
    }

    public static ClassCastException k(ClassCastException classCastException) {
        throw ((ClassCastException) j(classCastException));
    }

    public static void l(Object obj, String str) {
        m((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void m(String str) {
        throw k(new ClassCastException(str));
    }
}
