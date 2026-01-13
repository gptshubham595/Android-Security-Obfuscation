package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import w2.a;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class l0 {

    /* renamed from: b, reason: collision with root package name */
    public static final b f1131b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final a.c f1132c;

    /* renamed from: a, reason: collision with root package name */
    private final x2.h f1133a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public static /* synthetic */ l0 b(b bVar, n0 n0Var, c cVar, w2.a aVar, int i5, Object obj) {
            if ((i5 & 2) != 0) {
                cVar = x2.j.f6109a.b(n0Var);
            }
            if ((i5 & 4) != 0) {
                aVar = x2.j.f6109a.a(n0Var);
            }
            return bVar.a(n0Var, cVar, aVar);
        }

        public final l0 a(n0 n0Var, c cVar, w2.a aVar) {
            v3.n.e(n0Var, "owner");
            v3.n.e(cVar, "factory");
            v3.n.e(aVar, "extras");
            return new l0(n0Var.e(), cVar, aVar);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface c {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1138a = a.f1139a;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f1139a = new a();

            private a() {
            }
        }

        default k0 a(Class cls) {
            v3.n.e(cls, "modelClass");
            return x2.j.f6109a.c();
        }

        k0 b(z3.b bVar, w2.a aVar);

        default k0 c(Class cls, w2.a aVar) {
            v3.n.e(cls, "modelClass");
            v3.n.e(aVar, "extras");
            return a(cls);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class d implements c {

        /* renamed from: c, reason: collision with root package name */
        private static d f1141c;

        /* renamed from: b, reason: collision with root package name */
        public static final a f1140b = new a(null);

        /* renamed from: d, reason: collision with root package name */
        public static final a.c f1142d = l0.f1132c;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a {
            public /* synthetic */ a(v3.h hVar) {
                this();
            }

            public final d a() {
                if (d.f1141c == null) {
                    d.f1141c = new d();
                }
                d dVar = d.f1141c;
                v3.n.b(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.l0.c
        public k0 a(Class cls) {
            v3.n.e(cls, "modelClass");
            return x2.b.f6100a.a(cls);
        }

        @Override // androidx.lifecycle.l0.c
        public k0 b(z3.b bVar, w2.a aVar) {
            v3.n.e(bVar, "modelClass");
            v3.n.e(aVar, "extras");
            return c(t3.a.a(bVar), aVar);
        }

        @Override // androidx.lifecycle.l0.c
        public k0 c(Class cls, w2.a aVar) {
            v3.n.e(cls, "modelClass");
            v3.n.e(aVar, "extras");
            return a(cls);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class e {
        public abstract void d(k0 k0Var);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f implements a.c {
    }

    static {
        a.C0093a c0093a = w2.a.f5850b;
        f1132c = new f();
    }

    private l0(x2.h hVar) {
        this.f1133a = hVar;
    }

    public final k0 a(String str, z3.b bVar) {
        v3.n.e(str, "key");
        v3.n.e(bVar, "modelClass");
        return this.f1133a.d(bVar, str);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class a extends d {

        /* renamed from: f, reason: collision with root package name */
        public static final C0021a f1134f = new C0021a(null);

        /* renamed from: g, reason: collision with root package name */
        private static a f1135g;

        /* renamed from: h, reason: collision with root package name */
        public static final a.c f1136h;

        /* renamed from: e, reason: collision with root package name */
        private final Application f1137e;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.lifecycle.l0$a$a, reason: collision with other inner class name */
        public static final class C0021a {
            public /* synthetic */ C0021a(v3.h hVar) {
                this();
            }

            public final a a(Application application) {
                v3.n.e(application, "application");
                if (a.f1135g == null) {
                    a.f1135g = new a(application);
                }
                a aVar = a.f1135g;
                v3.n.b(aVar);
                return aVar;
            }

            private C0021a() {
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class b implements a.c {
        }

        static {
            a.C0093a c0093a = w2.a.f5850b;
            f1136h = new b();
        }

        private a(Application application, int i5) {
            this.f1137e = application;
        }

        private final k0 h(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                k0 k0Var = (k0) cls.getConstructor(Application.class).newInstance(application);
                v3.n.b(k0Var);
                return k0Var;
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (NoSuchMethodException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            }
        }

        @Override // androidx.lifecycle.l0.d, androidx.lifecycle.l0.c
        public k0 a(Class cls) {
            v3.n.e(cls, "modelClass");
            Application application = this.f1137e;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.l0.d, androidx.lifecycle.l0.c
        public k0 c(Class cls, w2.a aVar) {
            v3.n.e(cls, "modelClass");
            v3.n.e(aVar, "extras");
            if (this.f1137e != null) {
                return a(cls);
            }
            Application application = (Application) aVar.a(f1136h);
            if (application != null) {
                return h(cls, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            v3.n.e(application, "application");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, c cVar, w2.a aVar) {
        this(new x2.h(m0Var, cVar, aVar));
        v3.n.e(m0Var, "store");
        v3.n.e(cVar, "factory");
        v3.n.e(aVar, "defaultCreationExtras");
    }
}
