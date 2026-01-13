package j;

import java.util.NoSuchElementException;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final void a(String str) {
        n.e(str, "message");
        throw new IllegalArgumentException(str);
    }

    public static final void b(String str) {
        n.e(str, "message");
        throw new IllegalStateException(str);
    }

    public static final void c(String str) {
        n.e(str, "message");
        throw new IndexOutOfBoundsException(str);
    }

    public static final void d(String str) {
        n.e(str, "message");
        throw new NoSuchElementException(str);
    }
}
