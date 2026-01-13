package k2;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f3254a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f3255b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f3256c = new HashMap();

    public e(Runnable runnable) {
        this.f3254a = runnable;
    }

    public void a(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f3255b.iterator();
        if (it.hasNext()) {
            e.b.a(it.next());
            throw null;
        }
    }

    public void b(Menu menu) {
        Iterator it = this.f3255b.iterator();
        if (it.hasNext()) {
            e.b.a(it.next());
            throw null;
        }
    }

    public boolean c(MenuItem menuItem) {
        Iterator it = this.f3255b.iterator();
        if (!it.hasNext()) {
            return false;
        }
        e.b.a(it.next());
        throw null;
    }

    public void d(Menu menu) {
        Iterator it = this.f3255b.iterator();
        if (it.hasNext()) {
            e.b.a(it.next());
            throw null;
        }
    }
}
