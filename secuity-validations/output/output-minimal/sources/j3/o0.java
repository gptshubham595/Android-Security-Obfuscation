package j3;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o0 {
    public static Set a(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        v3.n.d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
