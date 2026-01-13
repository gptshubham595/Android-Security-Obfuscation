package d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f1518a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f1519b;

    public final void a(b bVar) {
        n.e(bVar, "listener");
        Context context = this.f1519b;
        if (context != null) {
            bVar.a(context);
        }
        this.f1518a.add(bVar);
    }

    public final void b() {
        this.f1519b = null;
    }

    public final void c(Context context) {
        n.e(context, "context");
        this.f1519b = context;
        Iterator it = this.f1518a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }
}
