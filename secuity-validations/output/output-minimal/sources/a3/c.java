package a3;

import android.os.Bundle;
import j3.g0;
import java.util.List;
import java.util.Map;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    public static Bundle a(Bundle bundle) {
        n.e(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        n.e(str, "key");
        return bundle.containsKey(str);
    }

    public static final Bundle c(Bundle bundle, String str) {
        n.e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        d.a(str);
        throw new i3.f();
    }

    public static final Bundle d(Bundle bundle, String str) {
        n.e(str, "key");
        return bundle.getBundle(str);
    }

    public static final List e(Bundle bundle, String str) {
        n.e(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean f(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final Map g(Bundle bundle) {
        Map mapC = g0.c(bundle.size());
        for (String str : bundle.keySet()) {
            n.b(str);
            mapC.put(str, bundle.get(str));
        }
        return g0.b(mapC);
    }
}
