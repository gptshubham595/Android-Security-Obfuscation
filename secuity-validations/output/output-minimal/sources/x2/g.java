package x2;

import i3.x;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final c f6101a = new c();

    /* renamed from: b, reason: collision with root package name */
    private final Map f6102b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Set f6103c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f6104d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                d.a(autoCloseable);
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public final void d(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        n.e(str, "key");
        n.e(autoCloseable, "closeable");
        if (this.f6104d) {
            f(autoCloseable);
            return;
        }
        synchronized (this.f6101a) {
            autoCloseable2 = (AutoCloseable) this.f6102b.put(str, autoCloseable);
        }
        f(autoCloseable2);
    }

    public final void e() {
        if (this.f6104d) {
            return;
        }
        this.f6104d = true;
        synchronized (this.f6101a) {
            try {
                Iterator it = this.f6102b.values().iterator();
                while (it.hasNext()) {
                    f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f6103c.iterator();
                while (it2.hasNext()) {
                    f((AutoCloseable) it2.next());
                }
                this.f6103c.clear();
                x xVar = x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable g(String str) {
        AutoCloseable autoCloseable;
        n.e(str, "key");
        synchronized (this.f6101a) {
            autoCloseable = (AutoCloseable) this.f6102b.get(str);
        }
        return autoCloseable;
    }
}
