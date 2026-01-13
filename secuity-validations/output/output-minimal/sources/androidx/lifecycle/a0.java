package androidx.lifecycle;

import a3.f;
import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f1080c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f1081a;

    /* renamed from: b, reason: collision with root package name */
    private u2.b f1082b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final a0 a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new a0();
            }
            ClassLoader classLoader = a0.class.getClassLoader();
            v3.n.b(classLoader);
            bundle.setClassLoader(classLoader);
            return new a0(a3.c.g(a3.c.a(bundle)));
        }

        private a() {
        }
    }

    public a0(Map map) {
        v3.n.e(map, "initialState");
        this.f1081a = new LinkedHashMap();
        this.f1082b = new u2.b(map);
    }

    public final f.b a() {
        return this.f1082b.b();
    }

    public a0() {
        this.f1081a = new LinkedHashMap();
        this.f1082b = new u2.b(null, 1, null);
    }
}
