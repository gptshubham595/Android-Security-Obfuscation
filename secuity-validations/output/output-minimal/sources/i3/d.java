package i3;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static void a(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        v3.n.e(th, "<this>");
        v3.n.e(th2, "exception");
        if (th != th2) {
            q3.b.f4345a.a(th, th2);
        }
    }

    public static List b(Throwable th) {
        v3.n.e(th, "<this>");
        return q3.b.f4345a.b(th);
    }
}
