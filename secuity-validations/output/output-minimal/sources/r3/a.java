package r3;

import j3.k;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a extends q3.a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: r3.a$a, reason: collision with other inner class name */
    private static final class C0083a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0083a f4491a = new C0083a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f4492b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f4492b = num;
        }

        private C0083a() {
        }
    }

    private final boolean c(int i5) {
        Integer num = C0083a.f4492b;
        return num == null || num.intValue() >= i5;
    }

    @Override // q3.a
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        n.e(th, "cause");
        n.e(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }

    @Override // q3.a
    public List b(Throwable th) {
        n.e(th, "exception");
        if (!c(19)) {
            return super.b(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        n.d(suppressed, "getSuppressed(...)");
        return k.c(suppressed);
    }
}
