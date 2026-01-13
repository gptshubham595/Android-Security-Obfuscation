package v3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d implements z3.a, Serializable {

    /* renamed from: s, reason: collision with root package name */
    public static final Object f5602s = a.f5609m;

    /* renamed from: m, reason: collision with root package name */
    private transient z3.a f5603m;

    /* renamed from: n, reason: collision with root package name */
    protected final Object f5604n;

    /* renamed from: o, reason: collision with root package name */
    private final Class f5605o;

    /* renamed from: p, reason: collision with root package name */
    private final String f5606p;

    /* renamed from: q, reason: collision with root package name */
    private final String f5607q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f5608r;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        private static final a f5609m = new a();

        private a() {
        }
    }

    protected d(Object obj, Class cls, String str, String str2, boolean z4) {
        this.f5604n = obj;
        this.f5605o = cls;
        this.f5606p = str;
        this.f5607q = str2;
        this.f5608r = z4;
    }

    public z3.a c() {
        z3.a aVar = this.f5603m;
        if (aVar != null) {
            return aVar;
        }
        z3.a aVarD = d();
        this.f5603m = aVarD;
        return aVarD;
    }

    protected abstract z3.a d();

    public Object g() {
        return this.f5604n;
    }

    public String j() {
        return this.f5606p;
    }

    public z3.c k() {
        Class cls = this.f5605o;
        if (cls == null) {
            return null;
        }
        return this.f5608r ? a0.c(cls) : a0.b(cls);
    }

    protected z3.a l() {
        z3.a aVarC = c();
        if (aVarC != this) {
            return aVarC;
        }
        throw new t3.b();
    }

    public String n() {
        return this.f5607q;
    }
}
