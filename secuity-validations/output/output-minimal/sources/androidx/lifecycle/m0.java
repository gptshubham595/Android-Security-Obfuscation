package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f1143a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f1143a.values().iterator();
        while (it.hasNext()) {
            ((k0) it.next()).b();
        }
        this.f1143a.clear();
    }

    public final k0 b(String str) {
        v3.n.e(str, "key");
        return (k0) this.f1143a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f1143a.keySet());
    }

    public final void d(String str, k0 k0Var) {
        v3.n.e(str, "key");
        v3.n.e(k0Var, "viewModel");
        k0 k0Var2 = (k0) this.f1143a.put(str, k0Var);
        if (k0Var2 != null) {
            k0Var2.b();
        }
    }
}
