package b0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Object f1310a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f1311b;

    public a(Object obj, Object obj2) {
        this.f1310a = obj;
        this.f1311b = obj2;
    }

    public final boolean a() {
        return this.f1311b != c0.c.f1390a;
    }

    public final boolean b() {
        return this.f1310a != c0.c.f1390a;
    }

    public final Object c() {
        return this.f1311b;
    }

    public final Object d() {
        return this.f1310a;
    }

    public final a e(Object obj) {
        return new a(this.f1310a, obj);
    }

    public final a f(Object obj) {
        return new a(obj, this.f1311b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        c0.c cVar = c0.c.f1390a;
        this(cVar, cVar);
    }

    public a(Object obj) {
        this(obj, c0.c.f1390a);
    }
}
